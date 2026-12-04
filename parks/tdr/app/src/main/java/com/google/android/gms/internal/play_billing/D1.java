package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.C1304z1;
import com.google.android.gms.internal.play_billing.D1;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class D1<MessageType extends D1<MessageType, BuilderType>, BuilderType extends C1304z1<MessageType, BuilderType>> extends M0<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected C2 zzc = C2.c();

    protected static void A(Class cls, D1 d1) {
        d1.z();
        zzb.put(cls, d1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j(D1 d1, boolean z) {
        byte bByteValue = ((Byte) d1.l(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zG = C1241m2.a().b(d1.getClass()).g(d1);
        if (z) {
            d1.l(2, true != zG ? null : d1, null);
        }
        return zG;
    }

    private final int m(InterfaceC1256p2 interfaceC1256p2) {
        return C1241m2.a().b(getClass()).c(this);
    }

    private static D1 n(D1 d1, byte[] bArr, int i, int i2, C1250o1 c1250o1) throws zzfq {
        if (i2 == 0) {
            return d1;
        }
        D1 d1S = d1.s();
        try {
            InterfaceC1256p2 interfaceC1256p2B = C1241m2.a().b(d1S.getClass());
            interfaceC1256p2B.i(d1S, bArr, 0, i2, new Q0(c1250o1));
            interfaceC1256p2B.b(d1S);
            return d1S;
        } catch (zzfq e) {
            throw e;
        } catch (zzhg e2) {
            throw e2.a();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzfq) {
                throw ((zzfq) e3.getCause());
            }
            throw new zzfq(e3);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    static D1 r(Class cls) {
        Map map = zzb;
        D1 d1 = (D1) map.get(cls);
        if (d1 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                d1 = (D1) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (d1 != null) {
            return d1;
        }
        D1 d2 = (D1) ((D1) I2.j(cls)).l(6, null, null);
        if (d2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, d2);
        return d2;
    }

    protected static D1 t(D1 d1, byte[] bArr, C1250o1 c1250o1) throws zzfq {
        D1 d1N = n(d1, bArr, 0, bArr.length, c1250o1);
        if (d1N == null || j(d1N, true)) {
            return d1N;
        }
        throw new zzhg(d1N).a();
    }

    protected static H1 u() {
        return E1.g();
    }

    protected static I1 v() {
        return C1246n2.d();
    }

    static Object w(Method method, Object obj, Object... objArr) {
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

    protected static Object x(InterfaceC1206f2 interfaceC1206f2, String str, Object[] objArr) {
        return new C1251o2(interfaceC1206f2, str, objArr);
    }

    final void B(int i) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    final boolean D() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1211g2
    public final /* synthetic */ InterfaceC1206f2 b() {
        return (D1) l(6, null, null);
    }

    @Override // com.google.android.gms.internal.play_billing.M0
    final int c(InterfaceC1256p2 interfaceC1256p2) {
        if (D()) {
            int iC = interfaceC1256p2.c(this);
            if (iC >= 0) {
                return iC;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iC);
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iC2 = interfaceC1256p2.c(this);
        if (iC2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iC2;
            return iC2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iC2);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1206f2
    public final /* synthetic */ InterfaceC1201e2 d() {
        return (C1304z1) l(5, null, null);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1206f2
    public final void e(AbstractC1225j1 abstractC1225j1) throws IOException {
        C1241m2.a().b(getClass()).h(this, C1230k1.L(abstractC1225j1));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C1241m2.a().b(getClass()).f(this, (D1) obj);
    }

    public final int hashCode() {
        if (D()) {
            return o();
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iO = o();
        this.zza = iO;
        return iO;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1206f2
    public final int i() {
        if (D()) {
            int iM = m(null);
            if (iM >= 0) {
                return iM;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iM);
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iM2 = m(null);
        if (iM2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iM2;
            return iM2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iM2);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1211g2
    public final boolean k() {
        return j(this, true);
    }

    protected abstract Object l(int i, Object obj, Object obj2);

    final int o() {
        return C1241m2.a().b(getClass()).a(this);
    }

    protected final C1304z1 p() {
        return (C1304z1) l(5, null, null);
    }

    public final C1304z1 q() {
        C1304z1 c1304z1 = (C1304z1) l(5, null, null);
        c1304z1.l(this);
        return c1304z1;
    }

    final D1 s() {
        return (D1) l(4, null, null);
    }

    public final String toString() {
        return C1216h2.a(this, super.toString());
    }

    protected final void y() {
        C1241m2.a().b(getClass()).b(this);
        z();
    }

    final void z() {
        this.zzd &= Integer.MAX_VALUE;
    }
}
