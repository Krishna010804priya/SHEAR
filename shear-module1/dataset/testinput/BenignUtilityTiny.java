
// ===============================================================================================================================
////////BENIGN code1........
// package test.benign;

// import java.io.*;
// import java.net.Socket;
// import java.security.MessageDigest;
// import javax.crypto.Cipher;
// import javax.crypto.spec.SecretKeySpec;
// import java.lang.reflect.Method;

// public class BenignTest {

//     // 1️⃣ BENIGN FILE LOGGING
//     public void writeLog() throws Exception {
//         FileWriter fw = new FileWriter("app.log");
//         fw.write("Application started");
//         fw.close();
//     }

//     // 2️⃣ BENIGN NETWORK (localhost communication)
//     public void connectLocalhost() throws Exception {
//         Socket socket = new Socket("127.0.0.1", 9090);
//         socket.close();
//     }

//     // 3️⃣ BENIGN HASHING
//     public void hashPassword() throws Exception {
//         MessageDigest md = MessageDigest.getInstance("SHA-256");
//         md.digest("password".getBytes());
//     }

//     // 4️⃣ BENIGN CRYPTO (normal encryption)
//     public void encryptConfig() throws Exception {
//         SecretKeySpec key = new SecretKeySpec("1234567890123456".getBytes(), "AES");
//         Cipher cipher = Cipher.getInstance("AES");
//         cipher.init(Cipher.ENCRYPT_MODE, key);
//         cipher.doFinal("configData".getBytes());
//     }

//     // 5️⃣ BENIGN REFLECTION (framework-style use)
//     public void reflectionExample() throws Exception {
//         Class<?> clazz = Class.forName("java.lang.String");
//         Method method = clazz.getMethod("toUpperCase");
//         method.invoke("hello");
//     }
// }


// ===============================================================================================================================
////////BENIGN code2........
// import java.io.*;
// import java.net.URL;
// import java.net.HttpURLConnection;
// import java.util.Base64;
// import java.lang.reflect.Method;

// public class BenignAdvanced {

//     // NORMAL CONFIG FILE WRITE
//     public void saveSettings() throws Exception {
//         FileWriter fw = new FileWriter("settings.txt");
//         fw.write("theme=dark");
//         fw.close();
//     }

//     // NORMAL WEBSITE CHECK
//     public void checkWebsite() throws Exception {
//         URL url = new URL("http://example.com");
//         HttpURLConnection conn = (HttpURLConnection) url.openConnection();
//         conn.getResponseCode();
//     }

//     // NORMAL BASE64 ENCODING
//     public void encodeData() {
//         String encoded = Base64.getEncoder().encodeToString("hello".getBytes());
//         Base64.getDecoder().decode(encoded);
//     }

//     // SAFE REFLECTION
//     public void reflectStringMethod() throws Exception {
//         Class<?> clazz = Class.forName("java.lang.String");
//         Method method = clazz.getMethod("toLowerCase");
//         method.invoke("HELLO");
//     }

//     // NORMAL FILE READ
//     public void readFile() throws Exception {
//         BufferedReader br = new BufferedReader(new FileReader("settings.txt"));
//         br.readLine();
//         br.close();
//     }
// }


// ===============================================================================================================================
////////BENIGN code3........
// package test.benign;

// import java.io.*;
// import java.net.*;
// import java.security.MessageDigest;
// import javax.crypto.Cipher;
// import javax.crypto.spec.SecretKeySpec;
// import java.lang.reflect.Method;
// import java.util.Base64;

// public class BenignComplex {

//     public void writeLog() throws Exception {
//         FileWriter fw = new FileWriter("app.log");
//         fw.write("Started");
//         fw.close();
//     }

//     public void readConfig() throws Exception {
//         BufferedReader br = new BufferedReader(new FileReader("config.txt"));
//         br.readLine();
//         br.close();
//     }

//     public void connectExample() throws Exception {
//         URL url = new URL("http://example.com");
//         HttpURLConnection conn = (HttpURLConnection) url.openConnection();
//         conn.getResponseCode();
//     }

//     public void localSocket() throws Exception {
//         Socket socket = new Socket("127.0.0.1", 8080);
//         socket.close();
//     }

//     public void encodeData() {
//         String encoded = Base64.getEncoder().encodeToString("hello".getBytes());
//         Base64.getDecoder().decode(encoded);
//     }

//     public void hashPassword() throws Exception {
//         MessageDigest md = MessageDigest.getInstance("SHA-256");
//         md.digest("password".getBytes());
//     }

//     public void encryptSettings() throws Exception {
//         SecretKeySpec key = new SecretKeySpec("1234567890123456".getBytes(), "AES");
//         Cipher cipher = Cipher.getInstance("AES");
//         cipher.init(Cipher.ENCRYPT_MODE, key);
//         cipher.doFinal("config".getBytes());
//     }

//     public void reflectString() throws Exception {
//         Class<?> clazz = Class.forName("java.lang.String");
//         Method method = clazz.getMethod("toUpperCase");
//         method.invoke("hello");
//     }

//     public void loopWrite() throws Exception {
//         for (int i = 0; i < 2; i++) {
//             FileWriter fw = new FileWriter("loop.txt");
//             fw.write("loop");
//             fw.close();
//         }
//     }

//     public void safeProcessing() {
//         int a = 10;
//         int b = 20;
//         int c = a + b;
//         System.out.println(c);
//     }
// }


// ===============================================================================================================================
////////BENIGN code4........
// import java.io.*;
// import java.net.*;
// import java.util.Base64;

// public class BenignUtility {

//     public void logSystemInfo() {
//         String os = System.getProperty("os.name");
//         System.out.println("OS: " + os);
//     }

//     public void safeDnsLookup() throws Exception {
//         InetAddress address = InetAddress.getByName("localhost");
//         address.getHostAddress();
//     }

//     public void backgroundLogger() {
//         new Thread(() -> {
//             System.out.println("Logging in background");
//         }).start();
//     }

//     public void saveConfig() throws Exception {
//         FileWriter fw = new FileWriter("config.txt");
//         fw.write("version=1.0");
//         fw.close();
//     }

//     public void loadConfig() throws Exception {
//         BufferedReader br = new BufferedReader(new FileReader("config.txt"));
//         br.readLine();
//         br.close();
//     }

//     public void encodeUtility() {
//         String encoded = Base64.getEncoder().encodeToString("utility".getBytes());
//         Base64.getDecoder().decode(encoded);
//     }

//     public void localhostConnection() throws Exception {
//         URL url = new URL("http://localhost");
//         HttpURLConnection conn = (HttpURLConnection) url.openConnection();
//         conn.getResponseCode();
//     }

//     public void copyFile() throws Exception {
//         ByteArrayInputStream in = new ByteArrayInputStream("data".getBytes());
//         ByteArrayOutputStream out = new ByteArrayOutputStream();
//         byte[] buffer = new byte[4];
//         while (in.read(buffer) != -1) {
//             out.write(buffer);
//         }
//         in.close();
//         out.close();
//     }
// }

// ===============================================================================================================================
////////BENIGN code5........
// package test.benign;

// import java.io.*;
// import java.net.*;
// import java.security.MessageDigest;
// import javax.crypto.Cipher;
// import javax.crypto.spec.SecretKeySpec;
// import java.lang.reflect.Method;
// import java.util.Base64;

// public class BenignEnterprise {

//     public void writeLog() throws Exception {
//         FileWriter fw = new FileWriter("log.txt");
//         fw.write("started");
//         fw.close();
//     }

//     public void readConfig() throws Exception {
//         BufferedReader br = new BufferedReader(new FileReader("config.txt"));
//         br.readLine();
//         br.close();
//     }

//     public void connectExample() throws Exception {
//         URL u = new URL("http://example.com");
//         HttpURLConnection c = (HttpURLConnection) u.openConnection();
//         c.getResponseCode();
//     }

//     public void localhostSocket() throws Exception {
//         Socket s = new Socket("127.0.0.1", 8080);
//         s.close();
//     }

//     public void encodeUtility() {
//         String e = Base64.getEncoder().encodeToString("hello".getBytes());
//         Base64.getDecoder().decode(e);
//     }

//     public void hashPassword() throws Exception {
//         MessageDigest md = MessageDigest.getInstance("SHA-256");
//         md.digest("password".getBytes());
//     }

//     public void encryptConfig() throws Exception {
//         SecretKeySpec key = new SecretKeySpec("1234567890123456".getBytes(), "AES");
//         Cipher c = Cipher.getInstance("AES");
//         c.init(Cipher.ENCRYPT_MODE, key);
//         c.doFinal("config".getBytes());
//     }

//     public void reflectionSafe() throws Exception {
//         Class<?> c = Class.forName("java.lang.String");
//         Method m = c.getMethod("toUpperCase");
//         m.invoke("hello");
//     }

//     public void backgroundLogger() {
//         new Thread(() -> System.out.println("background")).start();
//     }

//     public void mathUtility() {
//         int a = 10;
//         int b = 20;
//         System.out.println(a + b);
//     }

//     public void loopFileWrite() throws Exception {
//         for (int i = 0; i < 2; i++) {
//             FileWriter fw = new FileWriter("loop.txt");
//             fw.write("loop");
//             fw.close();
//         }
//     }
// }


// ===============================================================================================================================
////////BENIGN code6........

// package test.benign;

// import java.io.*;
// import java.net.*;
// import java.util.Base64;
// import java.security.MessageDigest;
// import javax.crypto.Cipher;
// import javax.crypto.spec.SecretKeySpec;
// import java.lang.reflect.Method;

// public class BenignExtended {

//     public void writeLog() throws Exception {
//         FileWriter fw = new FileWriter("log.txt");
//         fw.write("Application started");
//         fw.close();
//     }

//     public void readConfig() throws Exception {
//         BufferedReader br =
//                 new BufferedReader(new FileReader("config.txt"));
//         br.readLine();
//         br.close();
//     }

//     public void connectExample() throws Exception {
//         URL url = new URL("http://example.com");
//         HttpURLConnection conn =
//                 (HttpURLConnection) url.openConnection();
//         conn.getResponseCode();
//     }

//     public void localhostSocket() throws Exception {
//         Socket s = new Socket("127.0.0.1", 8080);
//         s.close();
//     }

//     public void dnsLookupLocal() throws Exception {
//         InetAddress.getByName("localhost");
//     }

//     public void encodeData() {
//         String encoded =
//                 Base64.getEncoder().encodeToString("hello".getBytes());
//         Base64.getDecoder().decode(encoded);
//     }

//     public void hashPassword() throws Exception {
//         MessageDigest md =
//                 MessageDigest.getInstance("SHA-256");
//         md.digest("password".getBytes());
//     }

//     public void encryptSettings() throws Exception {
//         SecretKeySpec key =
//                 new SecretKeySpec("1234567890123456".getBytes(), "AES");
//         Cipher cipher = Cipher.getInstance("AES");
//         cipher.init(Cipher.ENCRYPT_MODE, key);
//         cipher.doFinal("config".getBytes());
//     }

//     public void reflectionSafe() throws Exception {
//         Class<?> c = Class.forName("java.lang.String");
//         Method m = c.getMethod("toUpperCase");
//         m.invoke("hello");
//     }

//     public void backgroundLogger() {
//         new Thread(() -> System.out.println("Logging")).start();
//     }

//     public void mathOperation() {
//         int a = 5;
//         int b = 10;
//         System.out.println(a + b);
//     }

//     public void loopWrite() throws Exception {
//         for (int i = 0; i < 2; i++) {
//             FileWriter fw = new FileWriter("loop.txt");
//             fw.write("loop");
//             fw.close();
//         }
//     }
// }


// ===============================================================================================================================
////////BENIGN code7........

// package test.benign;

// import java.io.*;
// import java.net.*;
// import java.util.Base64;
// import java.security.MessageDigest;
// import javax.crypto.Cipher;
// import javax.crypto.spec.SecretKeySpec;
// import java.lang.reflect.Method;
// import java.time.LocalDateTime;
// import java.time.format.DateTimeFormatter;

// public class BenignEnterpriseExtended {

//     public void writeApplicationLog() throws Exception {
//         FileWriter fw = new FileWriter("app.log");
//         fw.write("Application started at "
//                 + LocalDateTime.now().toString());
//         fw.close();
//     }

//     public void readConfiguration() throws Exception {
//         BufferedReader br =
//                 new BufferedReader(new FileReader("config.txt"));
//         br.readLine();
//         br.close();
//     }

//     public void connectToExample() throws Exception {
//         URL url = new URL("http://example.com");
//         HttpURLConnection conn =
//                 (HttpURLConnection) url.openConnection();
//         conn.getResponseCode();
//     }

//     public void connectLocalhostSocket() throws Exception {
//         Socket socket = new Socket("127.0.0.1", 8080);
//         socket.close();
//     }

//     public void performDnsLookup() throws Exception {
//         InetAddress.getByName("localhost");
//     }

//     public void encodeBase64() {
//         String encoded =
//                 Base64.getEncoder().encodeToString("safe".getBytes());
//         Base64.getDecoder().decode(encoded);
//     }

//     public void hashPasswordSHA() throws Exception {
//         MessageDigest md =
//                 MessageDigest.getInstance("SHA-256");
//         md.digest("password".getBytes());
//     }

//     public void encryptConfiguration() throws Exception {
//         SecretKeySpec key =
//                 new SecretKeySpec("1234567890123456".getBytes(), "AES");
//         Cipher cipher = Cipher.getInstance("AES");
//         cipher.init(Cipher.ENCRYPT_MODE, key);
//         cipher.doFinal("configuration".getBytes());
//     }

//     public void reflectionOnString() throws Exception {
//         Class<?> clazz = Class.forName("java.lang.String");
//         Method method = clazz.getMethod("toUpperCase");
//         method.invoke("hello");
//     }

//     public void backgroundLoggerThread() {
//         new Thread(() ->
//                 System.out.println("Background log thread")).start();
//     }

//     public int calculateSum(int a, int b) {
//         return a + b;
//     }

//     public double calculateAverage(int[] arr) {
//         int sum = 0;
//         for (int n : arr) sum += n;
//         return arr.length == 0 ? 0 : (double) sum / arr.length;
//     }

//     public void stringManipulation() {
//         String text = "safe system";
//         text = text.replace("safe", "secure");
//         System.out.println(text.toUpperCase());
//     }

//     public void writeMultipleLogs() throws Exception {
//         for (int i = 0; i < 3; i++) {
//             FileWriter fw = new FileWriter("multi.log");
//             fw.write("Log entry " + i);
//             fw.close();
//         }
//     }

//     public void readMultipleLines() throws Exception {
//         BufferedReader br =
//                 new BufferedReader(new FileReader("data.txt"));
//         while (br.readLine() != null) {}
//         br.close();
//     }

//     public void formatCurrentTime() {
//         DateTimeFormatter formatter =
//                 DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
//         String formatted =
//                 LocalDateTime.now().format(formatter);
//         System.out.println(formatted);
//     }

//     public void byteStreamCopy() throws Exception {
//         ByteArrayInputStream in =
//                 new ByteArrayInputStream("data".getBytes());
//         ByteArrayOutputStream out =
//                 new ByteArrayOutputStream();

//         byte[] buffer = new byte[4];
//         while (in.read(buffer) != -1) {
//             out.write(buffer);
//         }

//         in.close();
//         out.close();
//     }

//     public void simpleLoopOperation() {
//         for (int i = 0; i < 5; i++) {
//             System.out.println("Iteration " + i);
//         }
//     }
// }


// ===============================================================================================================================
////////BENIGN code8........
// package test.benign;

// import java.io.*;
// import java.net.*;
// import java.util.*;
// import java.util.Base64;
// import java.security.MessageDigest;
// import javax.crypto.Cipher;
// import javax.crypto.spec.SecretKeySpec;
// import java.lang.reflect.Method;
// import java.time.LocalDateTime;
// import java.time.format.DateTimeFormatter;

// public class BenignUtilityExtended2 {

//     public void writeAuditLog() throws Exception {
//         FileWriter fw = new FileWriter("audit.log");
//         fw.write("Audit started\n");
//         fw.close();
//     }

//     public void readAuditLog() throws Exception {
//         BufferedReader br =
//                 new BufferedReader(new FileReader("audit.log"));
//         br.readLine();
//         br.close();
//     }

//     public void localhostHttpCheck() throws Exception {
//         URL url = new URL("http://localhost");
//         HttpURLConnection conn =
//                 (HttpURLConnection) url.openConnection();
//         conn.getResponseCode();
//     }

//     public void localhostSocketConnect() throws Exception {
//         Socket socket = new Socket("127.0.0.1", 9000);
//         socket.close();
//     }

//     public void dnsLocalLookup() throws Exception {
//         InetAddress.getByName("localhost");
//     }

//     public void encodeConfiguration() {
//         String encoded =
//                 Base64.getEncoder().encodeToString("config".getBytes());
//         Base64.getDecoder().decode(encoded);
//     }

//     public void hashConfigSHA() throws Exception {
//         MessageDigest md =
//                 MessageDigest.getInstance("SHA-256");
//         md.digest("config".getBytes());
//     }

//     public void encryptLocalData() throws Exception {
//         SecretKeySpec key =
//                 new SecretKeySpec("1234567890123456".getBytes(), "AES");
//         Cipher cipher = Cipher.getInstance("AES");
//         cipher.init(Cipher.ENCRYPT_MODE, key);
//         cipher.doFinal("localdata".getBytes());
//     }

//     public void reflectionOnInteger() throws Exception {
//         Class<?> clazz = Class.forName("java.lang.Integer");
//         Method method = clazz.getMethod("toString", int.class);
//         method.invoke(null, 100);
//     }

//     public void createPropertiesFile() throws Exception {
//         Properties props = new Properties();
//         props.setProperty("version", "1.0");
//         FileOutputStream fos =
//                 new FileOutputStream("app.properties");
//         props.store(fos, "App Properties");
//         fos.close();
//     }

//     public void readPropertiesFile() throws Exception {
//         Properties props = new Properties();
//         FileInputStream fis =
//                 new FileInputStream("app.properties");
//         props.load(fis);
//         fis.close();
//     }

//     public void streamCopyOperation() throws Exception {
//         ByteArrayInputStream in =
//                 new ByteArrayInputStream("data".getBytes());
//         ByteArrayOutputStream out =
//                 new ByteArrayOutputStream();

//         byte[] buffer = new byte[4];
//         while (in.read(buffer) != -1) {
//             out.write(buffer);
//         }

//         in.close();
//         out.close();
//     }

//     public void dateFormatting() {
//         DateTimeFormatter formatter =
//                 DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
//         String formatted =
//                 LocalDateTime.now().format(formatter);
//         System.out.println(formatted);
//     }

//     public void listProcessing() {
//         List<String> items =
//                 Arrays.asList("a", "b", "c");
//         for (String item : items) {
//             System.out.println(item.toUpperCase());
//         }
//     }

//     public void stringBuilderExample() {
//         StringBuilder sb = new StringBuilder();
//         sb.append("Safe");
//         sb.append("Application");
//         System.out.println(sb.toString());
//     }

//     public void backgroundMonitorThread() {
//         new Thread(() ->
//                 System.out.println("Monitoring...")).start();
//     }

//     public void safeLoopWrite() throws Exception {
//         for (int i = 0; i < 3; i++) {
//             FileWriter fw = new FileWriter("loop.log");
//             fw.write("Loop entry " + i);
//             fw.close();
//         }
//     }

//     public void safeMathOperation() {
//         int sum = 0;
//         for (int i = 1; i <= 10; i++) {
//             sum += i;
//         }
//         System.out.println(sum);
//     }
// }


// ===============================================================================================================================
////////BENIGN code9........
// package test.benign;

// import java.io.*;
// import java.net.*;
// import java.util.Base64;
// import java.util.Properties;
// import java.security.MessageDigest;
// import javax.crypto.Cipher;
// import javax.crypto.spec.SecretKeySpec;
// import java.lang.reflect.Method;

// public class BenignUtilityMini {

//     public void writeReport() throws Exception {
//         FileWriter fw = new FileWriter("report.txt");
//         fw.write("Monthly Report");
//         fw.close();
//     }

//     public void readReport() throws Exception {
//         BufferedReader br =
//                 new BufferedReader(new FileReader("report.txt"));
//         br.readLine();
//         br.close();
//     }

//     public void connectLocalhost() throws Exception {
//         URL url = new URL("http://localhost");
//         HttpURLConnection conn =
//                 (HttpURLConnection) url.openConnection();
//         conn.getResponseCode();
//     }

//     public void socketLocal() throws Exception {
//         Socket socket = new Socket("127.0.0.1", 8080);
//         socket.close();
//     }

//     public void encodeData() {
//         String encoded =
//                 Base64.getEncoder().encodeToString("safe".getBytes());
//         Base64.getDecoder().decode(encoded);
//     }

//     public void hashData() throws Exception {
//         MessageDigest md =
//                 MessageDigest.getInstance("SHA-256");
//         md.digest("safe".getBytes());
//     }

//     public void encryptData() throws Exception {
//         SecretKeySpec key =
//                 new SecretKeySpec("1234567890123456".getBytes(), "AES");
//         Cipher cipher = Cipher.getInstance("AES");
//         cipher.init(Cipher.ENCRYPT_MODE, key);
//         cipher.doFinal("data".getBytes());
//     }

//     public void reflectionOnString() throws Exception {
//         Class<?> clazz = Class.forName("java.lang.String");
//         Method method = clazz.getMethod("length");
//         method.invoke("hello");
//     }

//     public void propertiesExample() throws Exception {
//         Properties props = new Properties();
//         props.setProperty("name", "safeApp");
//         FileOutputStream fos =
//                 new FileOutputStream("app.properties");
//         props.store(fos, "Safe Properties");
//         fos.close();
//     }

//     public void streamExample() throws Exception {
//         ByteArrayInputStream in =
//                 new ByteArrayInputStream("data".getBytes());
//         ByteArrayOutputStream out =
//                 new ByteArrayOutputStream();

//         byte[] buffer = new byte[4];
//         while (in.read(buffer) != -1) {
//             out.write(buffer);
//         }

//         in.close();
//         out.close();
//     }

//     public void simpleLoop() {
//         for (int i = 0; i < 5; i++) {
//             System.out.println("Count: " + i);
//         }
//     }
// }



// ===============================================================================================================================
////////BENIGN code10........
// package test.benign;

// import java.io.FileWriter;
// import java.net.InetAddress;
// import java.security.MessageDigest;

// public class BenignUtilityTiny {

//     public void writeSummary() throws Exception {
//         FileWriter fw = new FileWriter("summary.txt");
//         fw.write("Safe summary");
//         fw.close();
//     }

//     public void localDnsCheck() throws Exception {
//         InetAddress.getByName("localhost");
//     }

//     public void hashSafeData() throws Exception {
//         MessageDigest md =
//                 MessageDigest.getInstance("SHA-256");
//         md.digest("safeData".getBytes());
//     }

//     public void simplePrint() {
//         System.out.println("Benign utility execution");
//     }
// }
