package com.unity3d.player;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
final class W0 {
    private static boolean e = false;
    private boolean a = false;
    private boolean b = false;
    private boolean c = true;
    private boolean d = false;

    W0() {
    }

    static void e() {
        e = true;
    }

    static void f() {
        e = false;
    }

    final boolean a() {
        return this.d;
    }

    final void b(boolean z) {
        this.a = z;
    }

    final void c(boolean z) {
        this.b = z;
    }

    final void d(boolean z) {
        this.d = z;
    }

    public final String toString() {
        return super.toString();
    }

    static boolean d() {
        return e;
    }

    final boolean a(boolean z) {
        if (e) {
            return ((!z && !this.a) || this.c || this.b) ? false : true;
        }
        return false;
    }

    final boolean b() {
        return this.c;
    }

    final boolean c() {
        return this.b;
    }

    final void e(boolean z) {
        this.c = z;
    }
}
