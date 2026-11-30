package com.snap.camerakit.internal;

import java.util.EnumMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class oh4 {
    public final Logger a;
    public final Level b;

    public oh4(Level level) {
        Logger logger = Logger.getLogger(qk3.class.getName());
        this.b = (Level) gt0.a(level, "level");
        this.a = (Logger) gt0.a(logger, "logger");
    }

    public final void a(mu3 mu3Var, int i, aw2 aw2Var, yn3 yn3Var) {
        String strI;
        if (this.a.isLoggable(this.b)) {
            Logger logger = this.a;
            Level level = this.b;
            StringBuilder sb = new StringBuilder();
            sb.append(mu3Var);
            sb.append(" GO_AWAY: lastStreamId=");
            sb.append(i);
            sb.append(" errorCode=");
            sb.append(aw2Var);
            sb.append(" length=");
            sb.append(yn3Var.h());
            sb.append(" bytes=");
            ox3 ox3Var = new ox3();
            yn3Var.e(ox3Var, yn3Var.h());
            long j = ox3Var.b;
            if (j > 64) {
                strI = ox3Var.n((int) Math.min(j, 64L)).i() + "...";
            } else {
                if (j > 2147483647L) {
                    throw new IllegalStateException(("size > Int.MAX_VALUE: " + ox3Var.b).toString());
                }
                strI = ox3Var.n((int) j).i();
            }
            sb.append(strI);
            logger.log(level, sb.toString());
        }
    }

    public final void b(mu3 mu3Var, int i, ox3 ox3Var, int i2, boolean z) {
        String strI;
        if (this.a.isLoggable(this.b)) {
            Logger logger = this.a;
            Level level = this.b;
            StringBuilder sb = new StringBuilder();
            sb.append(mu3Var);
            sb.append(" DATA: streamId=");
            sb.append(i);
            sb.append(" endStream=");
            sb.append(z);
            sb.append(" length=");
            sb.append(i2);
            sb.append(" bytes=");
            long j = ox3Var.b;
            if (j > 64) {
                strI = ox3Var.n((int) Math.min(j, 64L)).i() + "...";
            } else {
                if (j > 2147483647L) {
                    throw new IllegalStateException(("size > Int.MAX_VALUE: " + ox3Var.b).toString());
                }
                strI = ox3Var.n((int) j).i();
            }
            sb.append(strI);
            logger.log(level, sb.toString());
        }
    }

    public final void c(mu3 mu3Var, v0 v0Var) {
        if (this.a.isLoggable(this.b)) {
            Logger logger = this.a;
            Level level = this.b;
            StringBuilder sb = new StringBuilder();
            sb.append(mu3Var);
            sb.append(" SETTINGS: ack=false settings=");
            EnumMap enumMap = new EnumMap(n54.class);
            for (n54 n54Var : n54.values()) {
                if (v0Var.b(n54Var.a())) {
                    enumMap.put(n54Var, Integer.valueOf(v0Var.b[n54Var.a()]));
                }
            }
            sb.append(enumMap.toString());
            logger.log(level, sb.toString());
        }
    }
}
