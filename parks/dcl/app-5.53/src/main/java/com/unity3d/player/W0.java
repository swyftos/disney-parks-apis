package com.unity3d.player;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class W0 {
    private static boolean e = false;
    private boolean a = false;
    private boolean b = false;
    private boolean c = true;
    private boolean d = false;

    W0() {
    }

    static boolean d() {
        return e;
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

    final boolean a(boolean z) {
        if (e) {
            return ((!z && !this.a) || this.c || this.b) ? false : true;
        }
        return false;
    }

    final void b(boolean z) {
        this.a = z;
    }

    final boolean b() {
        return this.c;
    }

    final void c(boolean z) {
        this.b = z;
    }

    final boolean c() {
        return this.b;
    }

    final void d(boolean z) {
        this.d = z;
    }

    final void e(boolean z) {
        this.c = z;
    }

    public final String toString() {
        return super.toString();
    }
}
