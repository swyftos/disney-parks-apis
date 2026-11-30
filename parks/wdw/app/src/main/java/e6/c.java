package e6;

import android.annotation.SuppressLint;
import android.media.AudioAttributes;
import android.os.Build;
import h6.q0;

/* JADX INFO: loaded from: classes13.dex */
public final class c {
    public static final c i = new d().a();
    private static final String j = q0.F0(0);
    private static final String k = q0.F0(1);
    private static final String l = q0.F0(2);
    private static final String m = q0.F0(3);
    private static final String n = q0.F0(4);
    private static final String o = q0.F0(5);
    private static final String p = q0.F0(6);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;
    public final boolean g;
    private AudioAttributes h;

    private static final class b {
        @SuppressLint({"WrongConstant"})
        public static void b(AudioAttributes.Builder builder, int i) {
            builder.setAllowedCapturePolicy(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void c(AudioAttributes.Builder builder, boolean z) {
            builder.setHapticChannelsMuted(z);
        }
    }

    /* JADX INFO: renamed from: e6.c$c, reason: collision with other inner class name */
    private static final class C0187c {
        public static void a(AudioAttributes.Builder builder, boolean z) {
            builder.setIsContentSpatialized(z);
        }

        @SuppressLint({"WrongConstant"})
        public static void b(AudioAttributes.Builder builder, int i) {
            builder.setSpatializationBehavior(i);
        }
    }

    public static final class d {
        private int a = 0;
        private int b = 0;
        private int c = 1;
        private int d = 1;
        private int e = 0;
        private boolean f = false;
        private boolean g = true;

        public c a() {
            return new c(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
        }

        public d b(int i) {
            this.a = i;
            return this;
        }

        public d c(int i) {
            this.c = i;
            return this;
        }
    }

    public AudioAttributes a() {
        if (this.h == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.a).setFlags(this.b).setUsage(this.c);
            int i2 = Build.VERSION.SDK_INT;
            b.b(usage, this.d);
            b.c(usage, this.g);
            if (i2 >= 32) {
                C0187c.b(usage, this.e);
                C0187c.a(usage, this.f);
            }
            this.h = usage.build();
        }
        return this.h;
    }

    public int b() {
        if ((this.b & 1) == 1) {
            return 1;
        }
        switch (this.c) {
            case 2:
                return 0;
            case 3:
                return 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            case 11:
                return 10;
            case 12:
            default:
                return 3;
            case 13:
                return 1;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (this.a == cVar.a && this.b == cVar.b && this.c == cVar.c && this.d == cVar.d && this.e == cVar.e && this.f == cVar.f && this.g == cVar.g) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((527 + this.a) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0);
    }

    private c(int i2, int i3, int i4, int i5, int i10, boolean z, boolean z2) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = i5;
        this.e = i10;
        this.f = z;
        this.g = z2;
    }
}
