package com.snap.camerakit.internal;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.logging.Logger;
import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gy0 {
    public static final Logger d = Logger.getLogger(gy0.class.getName());
    public static gy0 e;
    public String a = "unknown";
    public final LinkedHashSet b = new LinkedHashSet();
    public wf c = wf.g;

    public final td0 a(String str) {
        wf wfVar;
        if (str == null) {
            return null;
        }
        synchronized (this) {
            wfVar = this.c;
        }
        return (td0) wfVar.get(str.toLowerCase(Locale.US));
    }

    public final synchronized void b() {
        try {
            HashMap map = new HashMap();
            String str = "unknown";
            byte b = UByte.MIN_VALUE;
            for (td0 td0Var : this.b) {
                td0Var.getClass();
                if (((td0) map.get("dns")) == null) {
                    map.put("dns", td0Var);
                }
                if (b < 5) {
                    str = "dns";
                    b = 5;
                }
            }
            this.c = wf.b(map);
            this.a = str;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(td0 td0Var) {
        td0Var.getClass();
        this.b.add(td0Var);
    }
}
