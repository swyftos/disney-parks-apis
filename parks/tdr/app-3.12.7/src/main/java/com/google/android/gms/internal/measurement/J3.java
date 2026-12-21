package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.G3;
import com.google.android.gms.internal.measurement.J3;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class J3<MessageType extends J3<MessageType, BuilderType>, BuilderType extends G3<MessageType, BuilderType>> extends S2<MessageType, BuilderType> {
    private static final Map zza = new ConcurrentHashMap();
    protected Q4 zzc = Q4.c();
    protected int zzd = -1;

    protected static N3 k() {
        return K3.g();
    }

    protected static O3 l() {
        return C2666c4.d();
    }

    protected static O3 m(O3 o10) {
        int size = o10.size();
        return o10.f(size == 0 ? 10 : size + size);
    }

    protected static P3 n() {
        return C2815w4.d();
    }

    protected static P3 o(P3 p10) {
        int size = p10.size();
        return p10.f(size == 0 ? 10 : size + size);
    }

    static Object p(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static Object q(InterfaceC2753n4 interfaceC2753n4, String str, Object[] objArr) {
        return new C2822x4(interfaceC2753n4, str, objArr);
    }

    protected static void r(Class cls, J3 j10) {
        zza.put(cls, j10);
    }

    static J3 u(Class cls) {
        Map map = zza;
        J3 j10 = (J3) map.get(cls);
        if (j10 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                j10 = (J3) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (j10 != null) {
            return j10;
        }
        J3 j11 = (J3) ((J3) Z4.j(cls)).v(6, null, null);
        if (j11 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, j11);
        return j11;
    }

    @Override // com.google.android.gms.internal.measurement.S2
    final int a() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2753n4
    public final /* synthetic */ InterfaceC2746m4 b() {
        return (G3) v(5, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2753n4
    public final /* synthetic */ InterfaceC2746m4 d() {
        G3 g10 = (G3) v(5, null, null);
        g10.q(this);
        return g10;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2753n4
    public final void e(AbstractC2773q3 abstractC2773q3) throws IOException {
        C2808v4.a().b(getClass()).h(this, C2779r3.K(abstractC2773q3));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return C2808v4.a().b(getClass()).f(this, (J3) obj);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2760o4
    public final /* synthetic */ InterfaceC2753n4 g() {
        return (J3) v(6, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.S2
    final void h(int i10) {
        this.zzd = i10;
    }

    public final int hashCode() {
        int i10 = this.zzb;
        if (i10 != 0) {
            return i10;
        }
        int iA = C2808v4.a().b(getClass()).a(this);
        this.zzb = iA;
        return iA;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2753n4
    public final int j() {
        int i10 = this.zzd;
        if (i10 != -1) {
            return i10;
        }
        int iC = C2808v4.a().b(getClass()).c(this);
        this.zzd = iC;
        return iC;
    }

    protected final G3 s() {
        return (G3) v(5, null, null);
    }

    public final G3 t() {
        G3 g10 = (G3) v(5, null, null);
        g10.q(this);
        return g10;
    }

    public final String toString() {
        return C2767p4.a(this, super.toString());
    }

    protected abstract Object v(int i10, Object obj, Object obj2);
}
