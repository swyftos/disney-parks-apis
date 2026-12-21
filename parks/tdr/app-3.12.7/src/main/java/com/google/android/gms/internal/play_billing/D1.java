package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.C3093z1;
import com.google.android.gms.internal.play_billing.D1;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class D1<MessageType extends D1<MessageType, BuilderType>, BuilderType extends C3093z1<MessageType, BuilderType>> extends M0<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected C2 zzc = C2.c();

    protected static void A(Class cls, D1 d10) {
        d10.z();
        zzb.put(cls, d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j(D1 d10, boolean z10) {
        byte bByteValue = ((Byte) d10.l(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zG = C3030m2.a().b(d10.getClass()).g(d10);
        if (z10) {
            d10.l(2, true != zG ? null : d10, null);
        }
        return zG;
    }

    private final int m(InterfaceC3045p2 interfaceC3045p2) {
        return C3030m2.a().b(getClass()).c(this);
    }

    private static D1 n(D1 d10, byte[] bArr, int i10, int i11, C3039o1 c3039o1) throws zzfq {
        if (i11 == 0) {
            return d10;
        }
        D1 d1S = d10.s();
        try {
            InterfaceC3045p2 interfaceC3045p2B = C3030m2.a().b(d1S.getClass());
            interfaceC3045p2B.i(d1S, bArr, 0, i11, new Q0(c3039o1));
            interfaceC3045p2B.b(d1S);
            return d1S;
        } catch (zzfq e10) {
            throw e10;
        } catch (zzhg e11) {
            throw e11.a();
        } catch (IOException e12) {
            if (e12.getCause() instanceof zzfq) {
                throw ((zzfq) e12.getCause());
            }
            throw new zzfq(e12);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    static D1 r(Class cls) {
        Map map = zzb;
        D1 d10 = (D1) map.get(cls);
        if (d10 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                d10 = (D1) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (d10 != null) {
            return d10;
        }
        D1 d11 = (D1) ((D1) I2.j(cls)).l(6, null, null);
        if (d11 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, d11);
        return d11;
    }

    protected static D1 t(D1 d10, byte[] bArr, C3039o1 c3039o1) throws zzfq {
        D1 d1N = n(d10, bArr, 0, bArr.length, c3039o1);
        if (d1N == null || j(d1N, true)) {
            return d1N;
        }
        throw new zzhg(d1N).a();
    }

    protected static H1 u() {
        return E1.g();
    }

    protected static I1 v() {
        return C3035n2.d();
    }

    static Object w(Method method, Object obj, Object... objArr) {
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

    protected static Object x(InterfaceC2995f2 interfaceC2995f2, String str, Object[] objArr) {
        return new C3040o2(interfaceC2995f2, str, objArr);
    }

    final void B(int i10) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    final boolean D() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC3000g2
    public final /* synthetic */ InterfaceC2995f2 b() {
        return (D1) l(6, null, null);
    }

    @Override // com.google.android.gms.internal.play_billing.M0
    final int c(InterfaceC3045p2 interfaceC3045p2) {
        if (D()) {
            int iC = interfaceC3045p2.c(this);
            if (iC >= 0) {
                return iC;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iC);
        }
        int i10 = this.zzd & Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iC2 = interfaceC3045p2.c(this);
        if (iC2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iC2;
            return iC2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iC2);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2995f2
    public final /* synthetic */ InterfaceC2990e2 d() {
        return (C3093z1) l(5, null, null);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2995f2
    public final void e(AbstractC3014j1 abstractC3014j1) throws IOException {
        C3030m2.a().b(getClass()).h(this, C3019k1.L(abstractC3014j1));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C3030m2.a().b(getClass()).f(this, (D1) obj);
    }

    public final int hashCode() {
        if (D()) {
            return o();
        }
        int i10 = this.zza;
        if (i10 != 0) {
            return i10;
        }
        int iO = o();
        this.zza = iO;
        return iO;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2995f2
    public final int i() {
        if (D()) {
            int iM = m(null);
            if (iM >= 0) {
                return iM;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iM);
        }
        int i10 = this.zzd & Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iM2 = m(null);
        if (iM2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iM2;
            return iM2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iM2);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC3000g2
    public final boolean k() {
        return j(this, true);
    }

    protected abstract Object l(int i10, Object obj, Object obj2);

    final int o() {
        return C3030m2.a().b(getClass()).a(this);
    }

    protected final C3093z1 p() {
        return (C3093z1) l(5, null, null);
    }

    public final C3093z1 q() {
        C3093z1 c3093z1 = (C3093z1) l(5, null, null);
        c3093z1.l(this);
        return c3093z1;
    }

    final D1 s() {
        return (D1) l(4, null, null);
    }

    public final String toString() {
        return C3005h2.a(this, super.toString());
    }

    protected final void y() {
        C3030m2.a().b(getClass()).b(this);
        z();
    }

    final void z() {
        this.zzd &= Integer.MAX_VALUE;
    }
}
