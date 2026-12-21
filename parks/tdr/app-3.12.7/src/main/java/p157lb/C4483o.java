package p157lb;

import Ka.l;
import Ka.p;
import Qa.d;
import Qa.q;
import java.util.List;
import p104hb.b;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: lb.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Caching.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a;\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u001e\u0010\u0004\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00030\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aI\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u00002,\u0010\u0004\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00030\bH\u0000¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010¨\u0006\u0012"}, d2 = {"T", "Lkotlin/Function1;", "LQa/d;", "Lhb/b;", "factory", "Llb/S0;", "a", "(LKa/l;)Llb/S0;", "Lkotlin/Function2;", "", "", "LQa/q;", "Llb/z0;", "b", "(LKa/p;)Llb/z0;", "", "Z", "useClassValue", "kotlinx-serialization-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C4483o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f47617a;

    static {
        boolean z10;
        try {
            Class.forName("java.lang.ClassValue");
            z10 = true;
        } catch (Throwable unused) {
            z10 = false;
        }
        f47617a = z10;
    }

    public static final <T> S0<T> a(l<? super d<?>, ? extends b<T>> factory) {
        C4448t.f(factory, "factory");
        return f47617a ? new C4492t(factory) : new C4502y(factory);
    }

    public static final <T> InterfaceC4505z0<T> b(p<? super d<Object>, ? super List<? extends q>, ? extends b<T>> factory) {
        C4448t.f(factory, "factory");
        return f47617a ? new C4494u(factory) : new C4504z(factory);
    }
}
