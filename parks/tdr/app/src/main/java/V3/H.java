package V3;

import com.disney.id.android.c0;

/* JADX INFO: compiled from: OneIDModule_ProvideSessionFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class H implements f7.d<c0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4622a;

    public H(C0718e c0718e) {
        this.f4622a = c0718e;
    }

    public static H a(C0718e c0718e) {
        return new H(c0718e);
    }

    public static c0 c(C0718e c0718e) {
        return (c0) f7.g.e(c0718e.C());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c0 get() {
        return c(this.f4622a);
    }
}
