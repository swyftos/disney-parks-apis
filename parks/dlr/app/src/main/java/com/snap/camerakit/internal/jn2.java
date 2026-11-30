package com.snap.camerakit.internal;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jn2 extends ec2 implements hc {
    public static final jn2 b = new jn2();

    public jn2() {
        super(0);
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() throws IllegalAccessException, InvocationTargetException {
        try {
            String strA = os3.a(new File("/proc/self/cmdline"), hn0.b);
            int length = strA.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = vc0.a(strA.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            return strA.subSequence(i, length + 1).toString();
        } catch (IOException e) {
            fu0.a.d("AbuseMonitoring", e, "Failed to read process name from: /proc/self/cmdline", new Object[0]);
            return null;
        }
    }
}
