package p063v5;

import p059u5.m;

/* JADX INFO: renamed from: v5.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CollectPreconditions.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1914h {
    static void a(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        }
        if (obj2 != null) {
            return;
        }
        throw new NullPointerException("null value in entry: " + obj + "=null");
    }

    static int b(int i, String str) {
        if (i >= 0) {
            return i;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i);
    }

    static void c(boolean z) {
        m.p(z, "no calls to next() since the last call to remove()");
    }
}
