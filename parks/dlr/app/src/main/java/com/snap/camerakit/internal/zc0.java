package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class zc0 {
    public static int a(int i) {
        ev2 ev2Var = new ev2(2, 36);
        if (2 <= i && i <= ev2Var.b) {
            return i;
        }
        StringBuilder sbA = k71.a("radix ", i, " was not in valid range ");
        sbA.append(new ev2(2, 36));
        throw new IllegalArgumentException(sbA.toString());
    }

    public static final boolean b(char c, char c2, boolean z) {
        if (c == c2) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c);
        char upperCase2 = Character.toUpperCase(c2);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }
}
