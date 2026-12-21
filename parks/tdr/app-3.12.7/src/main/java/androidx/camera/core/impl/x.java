package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import p261u.C5151x;

/* JADX INFO: compiled from: StreamSpec.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Range<Integer> f16918a = new Range<>(0, 0);

    /* JADX INFO: compiled from: StreamSpec.java */
    public static abstract class a {
        a() {
        }

        public abstract x a();

        public abstract a b(C5151x c5151x);

        public abstract a c(Range<Integer> range);

        public abstract a d(k kVar);

        public abstract a e(Size size);

        public abstract a f(boolean z10);
    }

    public static a a(Size size) {
        return new C2276e.b().e(size).c(f16918a).b(C5151x.f54835d).f(false);
    }

    public abstract C5151x b();

    public abstract Range<Integer> c();

    public abstract k d();

    public abstract Size e();

    public abstract boolean f();

    public abstract a g();
}
