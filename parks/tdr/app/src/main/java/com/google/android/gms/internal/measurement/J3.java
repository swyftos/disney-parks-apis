package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.G3;
import com.google.android.gms.internal.measurement.J3;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class J3<MessageType extends J3<MessageType, BuilderType>, BuilderType extends G3<MessageType, BuilderType>> extends S2<MessageType, BuilderType> {
    private static final Map zza = new ConcurrentHashMap();
    protected Q4 zzc = Q4.c();
    protected int zzd = -1;

    protected static N3 k() {
        return K3.g();
    }

    protected static O3 l() {
        return C0877c4.d();
    }

    protected static O3 m(O3 o3) {
        int size = o3.size();
        return o3.f(size == 0 ? 10 : size + size);
    }

    protected static P3 n() {
        return C1026w4.d();
    }

    protected static P3 o(P3 p3) {
        int size = p3.size();
        return p3.f(size == 0 ? 10 : size + size);
    }

    static Object p(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static Object q(InterfaceC0964n4 interfaceC0964n4, String str, Object[] objArr) {
        return new C1033x4(interfaceC0964n4, str, objArr);
    }

    protected static void r(Class cls, J3 j3) {
        zza.put(cls, j3);
    }

    static J3 u(Class cls) {
        Map map = zza;
        J3 j3 = (J3) map.get(cls);
        if (j3 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                j3 = (J3) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (j3 != null) {
            return j3;
        }
        J3 j4 = (J3) ((J3) Z4.j(cls)).v(6, null, null);
        if (j4 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, j4);
        return j4;
    }

    @Override // com.google.android.gms.internal.measurement.S2
    final int a() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0964n4
    public final /* synthetic */ InterfaceC0957m4 b() {
        return (G3) v(5, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0964n4
    public final /* synthetic */ InterfaceC0957m4 d() {
        G3 g3 = (G3) v(5, null, null);
        g3.q(this);
        return g3;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0964n4
    public final void e(AbstractC0984q3 abstractC0984q3) throws IOException {
        C1019v4.a().b(getClass()).h(this, C0990r3.K(abstractC0984q3));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return C1019v4.a().b(getClass()).f(this, (J3) obj);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0971o4
    public final /* synthetic */ InterfaceC0964n4 g() {
        return (J3) v(6, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.S2
    final void h(int i) {
        this.zzd = i;
    }

    public final int hashCode() {
        int i = this.zzb;
        if (i != 0) {
            return i;
        }
        int iA = C1019v4.a().b(getClass()).a(this);
        this.zzb = iA;
        return iA;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0964n4
    public final int j() {
        int i = this.zzd;
        if (i != -1) {
            return i;
        }
        int iC = C1019v4.a().b(getClass()).c(this);
        this.zzd = iC;
        return iC;
    }

    protected final G3 s() {
        return (G3) v(5, null, null);
    }

    public final G3 t() {
        G3 g3 = (G3) v(5, null, null);
        g3.q(this);
        return g3;
    }

    public final String toString() {
        return C0978p4.a(this, super.toString());
    }

    protected abstract Object v(int i, Object obj, Object obj2);
}
