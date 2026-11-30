package com.adobe.marketing.mobile.assurance.internal;

import android.os.Process;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class t implements q {
    private static final Pattern d = Pattern.compile("^\\[ \\d\\d-\\d\\d \\d\\d:\\d\\d:\\d\\d.\\d\\d\\d {1,}\\d+: {0,}\\d+ [VDIWEAF]/[^ ]+ {1,}]$");
    private volatile boolean a = false;
    private boolean b = false;
    private final AtomicReference<x> c = new AtomicReference<>(null);

    private final class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Process processStart = new ProcessBuilder(new String[0]).command("logcat", "-P", "").start();
                Process processStart2 = new ProcessBuilder(new String[0]).command("logcat", String.format("--pid=%s", Integer.valueOf(Process.myPid())), "-bmain", "-vlong").start();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processStart2.getInputStream()));
                StringBuilder sb2 = new StringBuilder();
                boolean z = true;
                while (t.this.b && !Thread.interrupted()) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null || !line.contains("Assurance")) {
                            if (line != null && t.this.m(line)) {
                                if (z) {
                                    z = false;
                                } else if (!t.this.n(sb2)) {
                                    HashMap map = new HashMap();
                                    map.put("logline", sb2.toString());
                                    k kVar = new k("log", map);
                                    x xVar = (x) t.this.c.get();
                                    if (xVar != null) {
                                        xVar.u(kVar);
                                    }
                                    sb2.setLength(0);
                                }
                            }
                            if (line != null && !line.isEmpty()) {
                                sb2.append(line);
                                sb2.append("\n");
                            }
                        }
                    } catch (Exception e) {
                        ed.t.b("Assurance", "AssurancePluginLogForwarder", String.format("Log forwarding error reading line: %s", e.getLocalizedMessage()), new Object[0]);
                    }
                }
                processStart.destroy();
                processStart2.destroy();
            } catch (Exception e2) {
                ed.t.b("Assurance", "AssurancePluginLogForwarder", String.format("Log forwarding error while sending logs: %s" + e2.getLocalizedMessage(), new Object[0]), new Object[0]);
            }
            t.this.a = false;
        }
    }

    t() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean m(String str) {
        return d.matcher(str).matches();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n(StringBuilder sb2) {
        String[] strArrSplit = sb2.toString().split("\n");
        if (strArrSplit.length < 2) {
            return true;
        }
        return strArrSplit[1].equals("");
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public void a() {
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public void b() {
        this.c.set(null);
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public String c() {
        return "logForwarding";
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public void d(k kVar) {
        HashMap<String, Object> mapA = kVar.a();
        if (e0.h(mapA)) {
            ed.t.f("Assurance", "AssurancePluginLogForwarder", "Invalid details in payload. Ignoring to enable/disable logs.", new Object[0]);
            return;
        }
        Object obj = mapA.get("enable");
        if (!(obj instanceof Boolean)) {
            ed.t.f("Assurance", "AssurancePluginLogForwarder", "Unable to forward the log, logForwardingValue is invalid", new Object[0]);
            return;
        }
        this.b = ((Boolean) obj).booleanValue();
        x xVar = this.c.get();
        if (!this.b) {
            if (xVar != null) {
                xVar.o(j.HIGH, "Received Assurance command to stop forwarding logs");
            }
        } else {
            if (xVar != null) {
                xVar.o(j.HIGH, "Received Assurance command to start forwarding logs");
            }
            if (this.a) {
                return;
            }
            this.a = true;
            new Thread(new b()).start();
        }
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public void e(x xVar) {
        this.c.set(xVar);
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public String f() {
        return "com.adobe.griffon.mobile";
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public void g(int i) {
        this.b = false;
    }
}
