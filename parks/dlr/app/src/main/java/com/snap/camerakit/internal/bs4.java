package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bs4 {
    public final b64 a;
    public final g03 b;
    public int c = 65535;
    public final av3 d = new av3(this, 0, 65535, null);

    public bs4(qk3 qk3Var, qg3 qg3Var) {
        this.a = qk3Var;
        this.b = qg3Var;
    }

    /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final void a() {
        /*
            r11 = this;
            com.snap.camerakit.internal.b64 r0 = r11.a
            com.snap.camerakit.internal.qk3 r0 = (com.snap.camerakit.internal.qk3) r0
            com.snap.camerakit.internal.av3[] r0 = r0.p()
            java.util.List r1 = java.util.Arrays.asList(r0)
            java.util.Collections.shuffle(r1)
            com.snap.camerakit.internal.av3 r1 = r11.d
            int r1 = r1.c
            int r2 = r0.length
        L14:
            r3 = 0
            if (r2 <= 0) goto L6a
            if (r1 <= 0) goto L6a
            float r4 = (float) r1
            float r5 = (float) r2
            float r4 = r4 / r5
            double r4 = (double) r4
            double r4 = java.lang.Math.ceil(r4)
            int r4 = (int) r4
            r5 = r3
            r6 = r5
        L24:
            if (r6 >= r2) goto L68
            if (r1 <= 0) goto L68
            r7 = r0[r6]
            int r8 = r7.c
            com.snap.camerakit.internal.ox3 r9 = r7.a
            long r9 = r9.b
            int r9 = (int) r9
            int r8 = java.lang.Math.min(r8, r9)
            int r8 = java.lang.Math.max(r3, r8)
            int r9 = r7.d
            int r8 = r8 - r9
            int r8 = java.lang.Math.min(r8, r4)
            int r8 = java.lang.Math.min(r1, r8)
            if (r8 <= 0) goto L4c
            int r9 = r7.d
            int r9 = r9 + r8
            r7.d = r9
            int r1 = r1 - r8
        L4c:
            int r8 = r7.c
            com.snap.camerakit.internal.ox3 r9 = r7.a
            long r9 = r9.b
            int r9 = (int) r9
            int r8 = java.lang.Math.min(r8, r9)
            int r8 = java.lang.Math.max(r3, r8)
            int r9 = r7.d
            int r8 = r8 - r9
            if (r8 <= 0) goto L65
            int r8 = r5 + 1
            r0[r5] = r7
            r5 = r8
        L65:
            int r6 = r6 + 1
            goto L24
        L68:
            r2 = r5
            goto L14
        L6a:
            com.snap.camerakit.internal.ci4 r0 = new com.snap.camerakit.internal.ci4
            r0.<init>()
            com.snap.camerakit.internal.b64 r1 = r11.a
            com.snap.camerakit.internal.qk3 r1 = (com.snap.camerakit.internal.qk3) r1
            com.snap.camerakit.internal.av3[] r1 = r1.p()
            int r2 = r1.length
            r4 = r3
        L79:
            if (r4 >= r2) goto L87
            r5 = r1[r4]
            int r6 = r5.d
            r5.c(r6, r0)
            r5.d = r3
            int r4 = r4 + 1
            goto L79
        L87:
            int r0 = r0.a
            if (r0 <= 0) goto L98
            com.snap.camerakit.internal.g03 r11 = r11.b     // Catch: java.io.IOException -> L91
            r11.flush()     // Catch: java.io.IOException -> L91
            return
        L91:
            r11 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r11)
            throw r0
        L98:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snap.camerakit.internal.bs4.a():void");
    }

    public final void b(boolean z, av3 av3Var, ox3 ox3Var, boolean z2) {
        gt0.a(ox3Var, "source");
        int iMin = Math.min(av3Var.c, av3Var.g.d.c);
        boolean z3 = av3Var.a.b > 0;
        int i = (int) ox3Var.b;
        if (z3 || iMin < i) {
            if (!z3 && iMin > 0) {
                av3Var.b(iMin, ox3Var, false);
            }
            av3Var.a.Z1((int) ox3Var.b, ox3Var);
            av3Var.f = z | av3Var.f;
        } else {
            av3Var.b(i, ox3Var, z);
        }
        if (z2) {
            try {
                this.b.flush();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
