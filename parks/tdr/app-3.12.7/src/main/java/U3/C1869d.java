package U3;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: U3.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OneIDDagger.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\n\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0005\u0010\tR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"LU3/d;", "", "<init>", "()V", "Lza/G;", "b", "LU3/c;", "a", "()LU3/c;", "LU3/c;", "component", "", "c", "Z", "testing", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class C1869d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1869d f11678a = new C1869d();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static InterfaceC1868c component;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static boolean testing;

    static {
        b();
    }

    private C1869d() {
    }

    public static final InterfaceC1868c a() {
        InterfaceC1868c interfaceC1868c = component;
        if (interfaceC1868c != null) {
            return interfaceC1868c;
        }
        C4448t.w("component");
        return null;
    }

    public static final void b() {
        if (testing) {
            return;
        }
        InterfaceC1868c interfaceC1868cA = C1866a.a().b(new C1870e()).a();
        C4448t.e(interfaceC1868cA, "builder()\n              …\n                .build()");
        component = interfaceC1868cA;
    }
}
