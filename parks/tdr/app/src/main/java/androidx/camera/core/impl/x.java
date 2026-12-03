package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import p098u.C1402x;

/* JADX INFO: compiled from: StreamSpec.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Range<Integer> f7566a = new Range<>(0, 0);

    /* JADX INFO: compiled from: StreamSpec.java */
    public static abstract class a {
        a() {
        }

        public abstract x a();

        public abstract a b(C1402x c1402x);

        public abstract a c(Range<Integer> range);

        public abstract a d(k kVar);

        public abstract a e(Size size);

        public abstract a f(boolean z4);
    }

    public static a a(Size size) {
        return new C0803e.b().e(size).c(f7566a).b(C1402x.f20154d).f(false);
    }

    public abstract C1402x b();

    public abstract Range<Integer> c();

    public abstract k d();

    public abstract Size e();

    public abstract boolean f();

    public abstract a g();
}
