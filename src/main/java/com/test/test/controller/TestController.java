//package com.test.test.controller;
//
//import java.lang.reflect.InvocationTargetException;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import io.github.classgraph.ClassGraph;
//import io.github.classgraph.ScanResult;
//import javassist.ClassPool;
//import javassist.CtClass;
//import javassist.CtMethod;
//import javassist.CtNewMethod;
//
//
//@RestController
//@RequestMapping("test")
//public class TestController {
//	@Value("${app.name}")
//    private String appName;
//
//	@GetMapping("value")
//	public ResponseEntity<String> value() {
//		return new ResponseEntity<>("Properties value is "+ appName, HttpStatus.OK);
//	}
//	
//
//	@GetMapping("health")
//	public ResponseEntity<String> health() {
//		return new ResponseEntity<>("Test Project working Fine", HttpStatus.OK);
//	}
//
////    @GetMapping("/dynamic-class")
////    public  ResponseEntity<String> createDynamicClass() throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchMethodException, SecurityException {
////    	 try (ScanResult scanResult = new ClassGraph()
////                 .enableAllInfo()        // Enable scanning
////                 .acceptPackages("com.test.test.servies")  // Specify package
////                 .scan()) {
////
////             scanResult.getAllClasses().forEach(classInfo -> {
////                 System.out.println(classInfo.getName());
////             });
////         }
////    	 try {
////    		    // Create a ClassPool
////    		    ClassPool pool = ClassPool.getDefault();
////
////    		    // Create a new class
////    		    CtClass dynamicClass = pool.makeClass("com.example.DynamicClass");
////
////    		    // Add a private field: Map<String, Object> fieldMap
////    		    CtField fieldMapField = new CtField(
////    		        pool.get("java.util.Map"),
////    		        "fieldMap",
////    		        dynamicClass
////    		    );
////    		    fieldMapField.setModifiers(Modifier.PRIVATE);
////    		    dynamicClass.addField(fieldMapField, CtField.Initializer.byExpr("new java.util.HashMap<>()"));
////
////    		    // Add the constructor
////    		    CtConstructor constructor = new CtConstructor(
////    		        new CtClass[]{pool.get("java.util.Map")},
////    		        dynamicClass
////    		    );
////    		    constructor.setBody("{ " +
////    		        "$1.forEach((k, v) -> {" +
////    		        "    if (v instanceof String && isDate((String) v, java.time.format.DateTimeFormatter.ISO_INSTANT)) {" +
////    		        "        $1.put(k, java.time.Instant.parse((String) v));" +
////    		        "    }" +
////    		        "});" +
////    		        "this.fieldMap = $1;" +
////    		    "}");
////    		    dynamicClass.addConstructor(constructor);
////
////    		    // Add the getter for fieldMap
////    		    CtMethod getFieldMapMethod = new CtMethod(
////    		        pool.get("java.util.Map"),
////    		        "getFieldMap",
////    		        null,
////    		        dynamicClass
////    		    );
////    		    getFieldMapMethod.setModifiers(Modifier.PUBLIC);
////    		    getFieldMapMethod.setBody("return this.fieldMap;");
////    		    dynamicClass.addMethod(getFieldMapMethod);
////
////    		    // Add the setter for fieldMap
////    		    CtMethod setFieldMapMethod = new CtMethod(
////    		        CtClass.voidType,
////    		        "setFieldMap",
////    		        new CtClass[]{pool.get("java.util.Map")},
////    		        dynamicClass
////    		    );
////    		    setFieldMapMethod.setModifiers(Modifier.PUBLIC);
////    		    setFieldMapMethod.setBody("this.fieldMap = $1;");
////    		    dynamicClass.addMethod(setFieldMapMethod);
////
////    		    // Add the method to set field value
////    		    CtMethod setFieldValueMethod = new CtMethod(
////    		        CtClass.voidType,
////    		        "setFieldValue",
////    		        new CtClass[]{pool.get("java.lang.String"), pool.get("java.lang.Object")},
////    		        dynamicClass
////    		    );
////    		    setFieldValueMethod.setModifiers(Modifier.PUBLIC);
////    		    setFieldValueMethod.setBody("this.fieldMap.put($1, $2);");
////    		    dynamicClass.addMethod(setFieldValueMethod);
////
////    		    // Add the isDate helper method
////    		    CtMethod isDateMethod = new CtMethod(
////    		        CtClass.booleanType,
////    		        "isDate",
////    		        new CtClass[]{pool.get("java.lang.String"), pool.get("java.time.format.DateTimeFormatter")},
////    		        dynamicClass
////    		    );
////    		    isDateMethod.setModifiers(Modifier.PRIVATE);
////    		    isDateMethod.setBody(
////    		        "try {" +
////    		        "    $2.parse($1);" +
////    		        "} catch (java.time.format.DateTimeParseException e) {" +
////    		        "    return false;" +
////    		        "}" +
////    		        "return true;"
////    		    );
////    		    dynamicClass.addMethod(isDateMethod);
////
////    		    // Load and use the dynamic class
////    		    Class<?> clazz = dynamicClass.toClass();
////    		    Object instance = clazz.getDeclaredConstructor().newInstance();
////
////    		    // Example of setting field values dynamically
////    		    Map<String, Object> inputMap = new HashMap<>();
////    		    inputMap.put("dateField", "2023-12-18T12:34:56Z");
////    		    inputMap.put("stringField", "Hello World");
////
////    		    clazz.getDeclaredConstructor(Map.class).newInstance(inputMap);
////
////    		    System.out.println("Dynamic class created and used successfully!");
////    		} catch (Exception e) {
////    		    e.printStackTrace();
////    		}
////
////     
////         try (ScanResult scanResult = new ClassGraph()
////                 .enableAllInfo()        // Enable scanning
////                 .acceptPackages("com.test.test.servies")  // Specify package
////                 .scan()) {
////
////             scanResult.getAllClasses().forEach(classInfo -> {
////                 System.out.println(classInfo.getName());
////             });
////         }
////    	
////          return new ResponseEntity<>("Test Project working Fine", HttpStatus.OK);
////    }
//
//
//    @GetMapping("/dynamic-class")
//    public  ResponseEntity<String> createDynamicClass() throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchMethodException, SecurityException {
//    	 try (ScanResult scanResult = new ClassGraph()
//                 .enableAllInfo()        // Enable scanning
//                 .acceptPackages("com.test.test.servies")  // Specify package
//                 .scan()) {
//
//             scanResult.getAllClasses().forEach(classInfo -> {
//                 System.out.println(classInfo.getName());
//             });
//         }
//    	 
//    	  try {
//              // Create a new ClassPool
//              ClassPool pool = ClassPool.getDefault();
//
//              // Create a new class called "com.example.DynamicClass"
//              CtClass dynamicClass = pool.makeClass("com.test.test.servies.DynamicClass");
//
//              // Add a method 'displayMessage' to the class
//              CtMethod displayMessageMethod = CtNewMethod.make(
//                  "public void displayMessage() { System.out.println(\"Hello from dynamically created DynamicClass!\"); }",
//                  dynamicClass
//              );
//              dynamicClass.addMethod(displayMessageMethod);
//
//              // Load the class using the context class loader
//              Class<?> clazz = dynamicClass.toClass();
//
//
//              // Create an instance of the dynamically created class
//              Object instance = clazz.getDeclaredConstructor().newInstance();
//
//              // Call the dynamically added method
//              clazz.getMethod("displayMessage").invoke(instance);
//          } catch (Exception e) {
//              e.printStackTrace();
//          }
//       
//     
//         try (ScanResult scanResult = new ClassGraph()
//                 .enableAllInfo()        // Enable scanning
//                 .acceptPackages("com.test.test.servies")  // Specify package
//                 .scan()) {
//
//             scanResult.getAllClasses().forEach(classInfo -> {
//                 System.out.println(classInfo.getName());
//             });
//         }
//    	
//          return new ResponseEntity<>("Test Project working Fine", HttpStatus.OK);
//    }
//    
//
////    @GetMapping("/dynamic-class")
////    public  ResponseEntity<String> createDynamicClass() throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchMethodException, SecurityException {
////    	 try (ScanResult scanResult = new ClassGraph()
////                 .enableAllInfo()        // Enable scanning
////                 .acceptPackages("com.test.test.servies")  // Specify package
////                 .scan()) {
////
////             scanResult.getAllClasses().forEach(classInfo -> {
////                 System.out.println(classInfo.getName());
////             });
////         }
////    	 
////    	 Class<?> dynamicClass = new ByteBuddy()
////                 .subclass(Object.class)  // Set Object as the superclass
////                 .name("com.test.test.servies.Dynimically")  // Name the class
////                 .method(named("toString"))  // Match the "toString" method
////                 .intercept(FixedValue.value("Hello from Byte Buddy!"))  // Provide method behavior
////                 .make()  // Build the class
////                 .load(TestApplication.class.getClassLoader(), ClassLoadingStrategy.Default.INJECTION)
////                 .getLoaded();  // Load the dynamically created class
////
////         // Create an instance of the dynamically created class
////         Object instance = dynamicClass.getDeclaredConstructor().newInstance();
////
////         // Call the overridden 'toString' method
////         System.out.println(instance.toString());  // O
////     
////         try (ScanResult scanResult = new ClassGraph()
////                 .enableAllInfo()        // Enable scanning
////                 .acceptPackages("com.test.test.servies")  // Specify package
////                 .scan()) {
////
////             scanResult.getAllClasses().forEach(classInfo -> {
////                 System.out.println(classInfo.getName());
////             });
////         }
////    	
////          return new ResponseEntity<>("Test Project working Fine", HttpStatus.OK);
////    }
//}
