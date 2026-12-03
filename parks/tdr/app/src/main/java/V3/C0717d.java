package V3;

import kotlin.Metadata;

/* JADX INFO: renamed from: V3.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OneIDDagger.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\n\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0005\u0010\tR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"LV3/d;", "", "<init>", "()V", "Lza/G;", "b", "LV3/c;", "a", "()LV3/c;", "LV3/c;", "component", "", "c", "Z", "testing", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class C0717d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0717d f4657a = new C0717d();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static InterfaceC0716c component;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static boolean testing;

    static {
        b();
    }

    private C0717d() {
    }

    public static final InterfaceC0716c a() {
        InterfaceC0716c interfaceC0716c = component;
        if (interfaceC0716c != null) {
            return interfaceC0716c;
        }
        kotlin.jvm.internal.t.w("component");
        return null;
    }

    public static final void b() {
        if (testing) {
            return;
        }
        InterfaceC0716c interfaceC0716cA = C0714a.a().b(new C0718e()).a();
        kotlin.jvm.internal.t.e(interfaceC0716cA, "builder()\n              …\n                .build()");
        component = interfaceC0716cA;
    }
}
