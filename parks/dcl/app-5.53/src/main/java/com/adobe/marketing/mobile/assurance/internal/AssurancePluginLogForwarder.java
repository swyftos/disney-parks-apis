package com.adobe.marketing.mobile.assurance.internal;

import android.os.Process;
import com.adobe.marketing.mobile.services.Log;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class AssurancePluginLogForwarder implements AssurancePlugin {
    private static final Pattern HEADER_MESSAGE = Pattern.compile("^\\[ \\d\\d-\\d\\d \\d\\d:\\d\\d:\\d\\d.\\d\\d\\d {1,}\\d+: {0,}\\d+ [VDIWEAF]/[^ ]+ {1,}]$");
    private static final String LOG_TAG = "AssurancePluginLogForwarder";
    private volatile boolean backgroundThreadRunning = false;
    private boolean logEnabled = false;
    private final AtomicReference<AssuranceSession> parentSession = new AtomicReference<>(null);

    @Override // com.adobe.marketing.mobile.assurance.internal.AssurancePlugin
    public void onSessionConnected() {
    }

    AssurancePluginLogForwarder() {
    }

    boolean isBackgroundThreadRunning() {
        return this.backgroundThreadRunning;
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.AssurancePlugin
    public String getVendor() {
        return AssuranceConstants.VENDOR_ASSURANCE_MOBILE;
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.AssurancePlugin
    public String getControlType() {
        return AssuranceConstants.ControlType.LOG_FORWARDING;
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.AssurancePlugin
    public void onEventReceived(AssuranceEvent assuranceEvent) {
        HashMap<String, Object> controlDetail = assuranceEvent.getControlDetail();
        if (AssuranceUtil.isNullOrEmpty(controlDetail)) {
            Log.warning("Assurance", LOG_TAG, "Invalid details in payload. Ignoring to enable/disable logs.", new Object[0]);
            return;
        }
        Object obj = controlDetail.get("enable");
        if (!(obj instanceof Boolean)) {
            Log.warning("Assurance", LOG_TAG, "Unable to forward the log, logForwardingValue is invalid", new Object[0]);
            return;
        }
        this.logEnabled = ((Boolean) obj).booleanValue();
        AssuranceSession assuranceSession = this.parentSession.get();
        if (!this.logEnabled) {
            if (assuranceSession != null) {
                assuranceSession.logLocalUI(AssuranceConstants.UILogColorVisibility.HIGH, "Received Assurance command to stop forwarding logs");
            }
        } else {
            if (assuranceSession != null) {
                assuranceSession.logLocalUI(AssuranceConstants.UILogColorVisibility.HIGH, "Received Assurance command to start forwarding logs");
            }
            if (this.backgroundThreadRunning) {
                return;
            }
            this.backgroundThreadRunning = true;
            new Thread(new LogForwardThread()).start();
        }
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.AssurancePlugin
    public void onRegistered(AssuranceSession assuranceSession) {
        this.parentSession.set(assuranceSession);
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.AssurancePlugin
    public void onSessionDisconnected(int i) {
        this.logEnabled = false;
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.AssurancePlugin
    public void onSessionTerminated() {
        this.parentSession.set(null);
    }

    private final class LogForwardThread implements Runnable {
        private LogForwardThread() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Process processStart = new ProcessBuilder(new String[0]).command("logcat", "-P", "").start();
                Process processStart2 = new ProcessBuilder(new String[0]).command("logcat", String.format("--pid=%s", Integer.valueOf(Process.myPid())), "-bmain", "-vlong").start();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processStart2.getInputStream()));
                StringBuilder sb = new StringBuilder();
                boolean z = true;
                while (AssurancePluginLogForwarder.this.logEnabled && !Thread.interrupted()) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null || !line.contains("Assurance")) {
                            if (line != null && AssurancePluginLogForwarder.this.checkIfHeader(line)) {
                                if (z) {
                                    z = false;
                                } else if (!AssurancePluginLogForwarder.this.checkIfLogLinesAreEmpty(sb)) {
                                    HashMap map = new HashMap();
                                    map.put("logline", sb.toString());
                                    AssuranceEvent assuranceEvent = new AssuranceEvent(AssuranceConstants.AssuranceEventType.LOG, map);
                                    AssuranceSession assuranceSession = (AssuranceSession) AssurancePluginLogForwarder.this.parentSession.get();
                                    if (assuranceSession != null) {
                                        assuranceSession.queueOutboundEvent(assuranceEvent);
                                    }
                                    sb.setLength(0);
                                }
                            }
                            if (line != null && !line.isEmpty()) {
                                sb.append(line);
                                sb.append("\n");
                            }
                        }
                    } catch (Exception e) {
                        Log.error("Assurance", AssurancePluginLogForwarder.LOG_TAG, String.format("Log forwarding error reading line: %s", e.getLocalizedMessage()), new Object[0]);
                    }
                }
                processStart.destroy();
                processStart2.destroy();
            } catch (Exception e2) {
                Log.error("Assurance", AssurancePluginLogForwarder.LOG_TAG, String.format("Log forwarding error while sending logs: %s" + e2.getLocalizedMessage(), new Object[0]), new Object[0]);
            }
            AssurancePluginLogForwarder.this.backgroundThreadRunning = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkIfHeader(String str) {
        return HEADER_MESSAGE.matcher(str).matches();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkIfLogLinesAreEmpty(StringBuilder sb) {
        String[] strArrSplit = sb.toString().split("\n");
        if (strArrSplit.length < 2) {
            return true;
        }
        return strArrSplit[1].equals("");
    }
}
