package com.example.javavisualizer.service;

import com.example.javavisualizer.model.ExecutionStep;
import org.springframework.stereotype.Service;

import javax.tools.JavaCompiler;
import javax.tools.ToolProvider;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

@Service
public class JavaExecutionService {
    
    private final ConcurrentLinkedQueue<ExecutionStep> executionSteps = new ConcurrentLinkedQueue<>();
    
    public List<ExecutionStep> executeJavaCode(String code) {
        executionSteps.clear();
        List<ExecutionStep> steps = new ArrayList<>();
        
        try {
            // Add initial step
            steps.add(new ExecutionStep(1, "Starting code execution", code, "{}"));
            
            // Compile and execute the code
            String className = "DynamicCode";
            String fileName = className + ".java";
            
            // Write code to file
            try (FileWriter writer = new FileWriter(fileName)) {
                writer.write("public class " + className + " {\n");
                writer.write("    public static void main(String[] args) {\n");
                writer.write("        try {\n");
                writer.write("            // User code starts here\n");
                writer.write(code);
                writer.write("\n            // User code ends here\n");
                writer.write("        } catch (Exception e) {\n");
                writer.write("            System.err.println(\"Error: \" + e.getMessage());\n");
                writer.write("        }\n");
                writer.write("    }\n");
                writer.write("}\n");
            }
            
            // Compile the code
            JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
            int compilationResult = compiler.run(null, null, null, fileName);
            
            if (compilationResult == 0) {
                steps.add(new ExecutionStep(2, "Code compiled successfully", fileName, "{}"));
                
                // Execute the code
                ProcessBuilder pb = new ProcessBuilder("java", className);
                Process process = pb.start();
                
                BufferedReader outputReader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                BufferedReader errorReader = new BufferedReader(new InputStreamReader(process.getErrorStream()));
                
                String line;
                int stepCount = 3;
                while ((line = outputReader.readLine()) != null) {
                    steps.add(new ExecutionStep(stepCount++, "Output: " + line, "", "{}"));
                }
                
                while ((line = errorReader.readLine()) != null) {
                    steps.add(new ExecutionStep(stepCount++, "Error: " + line, "", "{}"));
                }
                
                process.waitFor();
                steps.add(new ExecutionStep(stepCount, "Execution completed", "", "{}"));
                
            } else {
                steps.add(new ExecutionStep(2, "Compilation failed", fileName, "{}"));
            }
            
            // Clean up
            new File(fileName).delete();
            new File(className + ".class").delete();
            
        } catch (Exception e) {
            steps.add(new ExecutionStep(steps.size() + 1, "Exception: " + e.getMessage(), "", "{}"));
        }
        
        return steps;
    }
    
    public List<ExecutionStep> getExecutionSteps() {
        return new ArrayList<>(executionSteps);
    }
}
