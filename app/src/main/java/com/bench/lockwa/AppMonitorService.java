package com.bench.lockwa;
import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;

public class AppMonitorService extends AccessibilityService {
    private static final String[] TARGETS = {"com.whatsapp", "com.whatsapp.w4b"};
    private static final long KICK_DELAY_MS = 150L;
    private LockOverlay overlay;
    private long lastKick = 0;
    @Override
    public void onServiceConnected() { overlay = new LockOverlay(this); }
    @Override
    public void onAccessibilityEvent(AccessibilityEvent e) {
        if (e.getEventType() != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) return;
        CharSequence pkg = e.getPackageName();
        if (pkg == null) return;
        String p = pkg.toString();
        boolean match = false;
        for (String t : TARGETS) if (p.equals(t)) { match = true; break; }
        if (!match) return;
        long now = System.currentTimeMillis();
        if (now - lastKick < KICK_DELAY_MS) return;
        lastKick = now;
        if (RootHelper.isRooted()) { RootHelper.forceStop(p); } 
        else { performGlobalAction(GLOBAL_ACTION_HOME); }
        if (overlay != null) overlay.show();
    }
    @Override
    public void onInterrupt() {}
    @Override
    public void onDestroy() {
        if (overlay != null) overlay.hide();
        super.onDestroy();
    }
}
