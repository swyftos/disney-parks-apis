package com.snap.camerakit.internal;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kp5 {
    public static final Logger g = Logger.getLogger(kp5.class.getName());
    public final long a;
    public final si4 b;
    public LinkedHashMap c = new LinkedHashMap();
    public boolean d;
    public yq2 e;
    public long f;

    public kp5(long j, si4 si4Var) {
        this.a = j;
        this.b = si4Var;
    }

    public final void a() {
        synchronized (this) {
            try {
                if (this.d) {
                    return;
                }
                this.d = true;
                si4 si4Var = this.b;
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                long jConvert = timeUnit.convert(si4Var.a(), timeUnit);
                this.f = jConvert;
                LinkedHashMap linkedHashMap = this.c;
                this.c = null;
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    try {
                        ((Executor) entry.getValue()).execute(new q55((zb4) entry.getKey(), jConvert));
                    } catch (Throwable th) {
                        g.log(Level.SEVERE, "Failed to execute PingCallback", th);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b(yq2 yq2Var) {
        synchronized (this) {
            try {
                if (this.d) {
                    return;
                }
                this.d = true;
                this.e = yq2Var;
                LinkedHashMap linkedHashMap = this.c;
                this.c = null;
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    try {
                        ((Executor) entry.getValue()).execute(new nf5((zb4) entry.getKey(), yq2Var));
                    } catch (Throwable th) {
                        g.log(Level.SEVERE, "Failed to execute PingCallback", th);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c(zb4 zb4Var, wc0 wc0Var) {
        synchronized (this) {
            try {
                if (!this.d) {
                    this.c.put(zb4Var, wc0Var);
                    return;
                }
                yq2 yq2Var = this.e;
                Runnable nf5Var = yq2Var != null ? new nf5(zb4Var, yq2Var) : new q55(zb4Var, this.f);
                try {
                    wc0Var.execute(nf5Var);
                } catch (Throwable th) {
                    g.log(Level.SEVERE, "Failed to execute PingCallback", th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
