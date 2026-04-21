package com.shear.util;

import java.util.*;

public class SensitiveAPIs {

    public enum Category {
        COMMAND_EXECUTION,
        NETWORK_CONNECTION,
        DYNAMIC_PROGRAMMING,
        IO_STREAM,
        CRYPTO_ENCODING
    }

    private static final Map<Category, List<String>> sensitiveMap =
            new HashMap<>();

    static {

        // 🔴 Command Execution
        sensitiveMap.put(Category.COMMAND_EXECUTION, Arrays.asList(
                "java.lang.Runtime: java.lang.Process exec",
                "java.lang.ProcessBuilder: java.lang.Process start"
        ));

        // 🌐 Network Connection
        sensitiveMap.put(Category.NETWORK_CONNECTION, Arrays.asList(
                "java.net.Socket",
                "java.net.ServerSocket",
                "java.net.URL: java.net.URLConnection openConnection",
                "java.net.HttpURLConnection"
        ));

        // 🔁 Dynamic Programming (Reflection)
        sensitiveMap.put(Category.DYNAMIC_PROGRAMMING, Arrays.asList(
                "java.lang.Class: java.lang.Class forName",
                "java.lang.reflect.Method: java.lang.Object invoke",
                "java.lang.reflect.Constructor: java.lang.Object newInstance"
        ));

        // 📁 I/O Streams
        sensitiveMap.put(Category.IO_STREAM, Arrays.asList(
                "java.io.FileInputStream",
                "java.io.FileOutputStream",
                "java.io.BufferedReader",
                "java.io.BufferedWriter",
                "java.io.PrintWriter"
        ));

        // 🔐 Cryptography & Encoding
        sensitiveMap.put(Category.CRYPTO_ENCODING, Arrays.asList(
                "javax.crypto.Cipher",
                "java.security.MessageDigest",
                "java.util.Base64",
                "javax.crypto.SecretKey"
        ));
    }

    public static boolean isSensitive(String signature) {

        for (List<String> methods : sensitiveMap.values()) {
            for (String method : methods) {
                if (signature.contains(method)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static Category getCategory(String signature) {

        for (Map.Entry<Category, List<String>> entry : sensitiveMap.entrySet()) {

            for (String method : entry.getValue()) {
                if (signature.contains(method)) {
                    return entry.getKey();
                }
            }
        }
        return null;
    }
}