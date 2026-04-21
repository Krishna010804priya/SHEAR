// package com.shear.ml4;

// public class FeatureExtractor {

//     public static double[] extractFeatures(String sliceCode) {

//         double commandExec = contains(sliceCode, "exec");
//         double networkCall = contains(sliceCode, "Socket");
//         double ioCall = contains(sliceCode, "File");
//         double cryptoCall = contains(sliceCode, "Cipher");
//         double dynamicCall = contains(sliceCode, "Class.forName");
//         double reflectionUsed = contains(sliceCode, "invoke");
//         double obfuscationScore = countObfuscation(sliceCode);
//         double externalURL = contains(sliceCode, "http");

//         return new double[]{
//                 commandExec,
//                 networkCall,
//                 ioCall,
//                 cryptoCall,
//                 dynamicCall,
//                 reflectionUsed,
//                 obfuscationScore,
//                 externalURL
//         };
//     }

//     private static double contains(String code, String keyword) {
//         return code.contains(keyword) ? 1.0 : 0.0;
//     }

//     private static double countObfuscation(String code) {
//         int count = 0;
//         if(code.contains("+")) count++;
//         if(code.contains("Base64")) count++;
//         if(code.contains("^")) count++;
//         return count;
//     }
// }

package com.shear.ml4;

public class FeatureExtractor {

    public static double[] extractFeatures(String sliceCode) {

        // Convert to lowercase once
        String code = sliceCode.toLowerCase();

        // Count-based features (NOT binary anymore)
        double commandExecCount = countOccurrences(code, "exec");
        double processBuilderCount = countOccurrences(code, "processbuilder");
        double networkCount = countOccurrences(code, "socket")
                            + countOccurrences(code, "url")
                            + countOccurrences(code, "http");
        double fileIOCount = countOccurrences(code, "file")
                           + countOccurrences(code, "filereader")
                           + countOccurrences(code, "filewriter")
                           + countOccurrences(code, "fileoutputstream");
        double cryptoCount = countOccurrences(code, "cipher")
                           + countOccurrences(code, "messagedigest");
        double reflectionCount = countOccurrences(code, "class.forname")
                               + countOccurrences(code, "invoke")
                               + countOccurrences(code, "getmethod");

        // Obfuscation signals
        double base64Count = countOccurrences(code, "base64");
        double stringConcatCount = countOccurrences(code, "+");
        double xorUsage = countOccurrences(code, "^");

        double obfuscationScore =
                base64Count + stringConcatCount + xorUsage;

        // Behavioral intensity features
        double totalSensitive =
                commandExecCount +
                processBuilderCount +
                networkCount +
                fileIOCount +
                cryptoCount +
                reflectionCount;

        double invokeCount = countOccurrences(code, "invoke");
        double sliceLength = code.length() / 100.0; // normalize length

        return new double[]{

                commandExecCount,
                processBuilderCount,
                networkCount,
                fileIOCount,
                cryptoCount,
                reflectionCount,
                obfuscationScore,
                totalSensitive,
                invokeCount,
                sliceLength
        };
    }

    // Count occurrences instead of binary contains
    private static double countOccurrences(String text, String keyword) {
        int count = 0;
        int index = 0;

        while ((index = text.indexOf(keyword, index)) != -1) {
            count++;
            index += keyword.length();
        }

        return count;
    }
}