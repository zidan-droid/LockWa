package com.bench.lockwa;
public class RootHelper {
    public static boolean isRooted() {
        try {
            Process p = Runtime.getRuntime().exec("su -c id");
            java.io.BufferedReader r = new java.io.BufferedReader(new java.io.InputStreamReader(p.getInputStream()));
            String line = r.readLine();
            p.waitFor();
            return line != null && line.contains("uid=0");
        } catch (Exception e) { return false; }
    }
    public static void forceStop(String pkg) {
        try { Runtime.getRuntime().exec(new String[]{"su", "-c", "am force-stop " + pkg}); } catch (Exception ignored) {}
    }
}
