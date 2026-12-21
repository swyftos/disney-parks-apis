package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.Z0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC2860e1<MessageType extends AbstractC2860e1<MessageType, BuilderType>, BuilderType extends Z0<MessageType, BuilderType>> extends AbstractC2904n0<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected C2916p2 zzc = C2916p2.c();

    protected static void C(Class cls, AbstractC2860e1 abstractC2860e1) {
        abstractC2860e1.B();
        zzb.put(cls, abstractC2860e1);
    }

    protected static final boolean E(AbstractC2860e1 abstractC2860e1, boolean z10) {
        byte bByteValue = ((Byte) abstractC2860e1.I(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zG = Q1.a().b(abstractC2860e1.getClass()).g(abstractC2860e1);
        if (z10) {
            abstractC2860e1.I(2, true != zG ? null : abstractC2860e1, null);
        }
        return zG;
    }

    private final int G(InterfaceC2846b2 interfaceC2846b2) {
        return Q1.a().b(getClass()).c(this);
    }

    private static AbstractC2860e1 H(AbstractC2860e1 abstractC2860e1, byte[] bArr, int i10, int i11, P0 p10) throws zzer {
        if (i11 == 0) {
            return abstractC2860e1;
        }
        AbstractC2860e1 abstractC2860e1R = abstractC2860e1.r();
        try {
            InterfaceC2846b2 interfaceC2846b2B = Q1.a().b(abstractC2860e1R.getClass());
            interfaceC2846b2B.i(abstractC2860e1R, bArr, 0, i11, new C2923r0(p10));
            interfaceC2846b2B.b(abstractC2860e1R);
            return abstractC2860e1R;
        } catch (zzer e10) {
            throw e10;
        } catch (zzgr e11) {
            throw e11.a();
        } catch (IOException e12) {
            if (e12.getCause() instanceof zzer) {
                throw ((zzer) e12.getCause());
            }
            throw new zzer(e12);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public static C2855d1 o(I1 i10, Object obj, I1 i11, InterfaceC2875h1 interfaceC2875h1, int i12, C2 c10, Class cls) {
        return new C2855d1(i10, obj, i11, new C2850c1(null, i12, c10, false, false), cls);
    }

    static AbstractC2860e1 q(Class cls) {
        Map map = zzb;
        AbstractC2860e1 abstractC2860e1 = (AbstractC2860e1) map.get(cls);
        if (abstractC2860e1 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC2860e1 = (AbstractC2860e1) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (abstractC2860e1 != null) {
            return abstractC2860e1;
        }
        AbstractC2860e1 abstractC2860e2 = (AbstractC2860e1) ((AbstractC2860e1) C2945v2.j(cls)).I(6, null, null);
        if (abstractC2860e2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, abstractC2860e2);
        return abstractC2860e2;
    }

    protected static AbstractC2860e1 s(AbstractC2860e1 abstractC2860e1, byte[] bArr, P0 p10) throws zzer {
        AbstractC2860e1 abstractC2860e1H = H(abstractC2860e1, bArr, 0, bArr.length, p10);
        if (abstractC2860e1H == null || E(abstractC2860e1H, true)) {
            return abstractC2860e1H;
        }
        throw new zzgr(abstractC2860e1H).a();
    }

    protected static InterfaceC2885j1 t() {
        return W0.g();
    }

    protected static InterfaceC2885j1 u(InterfaceC2885j1 interfaceC2885j1) {
        int size = interfaceC2885j1.size();
        return interfaceC2885j1.f(size == 0 ? 10 : size + size);
    }

    protected static InterfaceC2890k1 v() {
        return C2865f1.g();
    }

    protected static InterfaceC2895l1 w() {
        return R1.d();
    }

    protected static InterfaceC2895l1 x(InterfaceC2895l1 interfaceC2895l1) {
        int size = interfaceC2895l1.size();
        return interfaceC2895l1.f(size == 0 ? 10 : size + size);
    }

    static Object y(Method method, Object obj, Object... objArr) {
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

    protected static Object z(I1 i10, String str, Object[] objArr) {
        return new S1(i10, str, objArr);
    }

    protected final void A() {
        Q1.a().b(getClass()).b(this);
        B();
    }

    final void B() {
        this.zzd &= Integer.MAX_VALUE;
    }

    final void D(int i10) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    final boolean F() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    protected abstract Object I(int i10, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2904n0
    final int a(InterfaceC2846b2 interfaceC2846b2) {
        if (F()) {
            int iC = interfaceC2846b2.c(this);
            if (iC >= 0) {
                return iC;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iC);
        }
        int i10 = this.zzd & Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iC2 = interfaceC2846b2.c(this);
        if (iC2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iC2;
            return iC2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iC2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.I1
    public final void b(K0 k10) throws IOException {
        Q1.a().b(getClass()).h(this, L0.L(k10));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.I1
    public final /* synthetic */ H1 d() {
        return (Z0) I(5, null, null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1
    public final /* synthetic */ I1 e() {
        return (AbstractC2860e1) I(6, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Q1.a().b(getClass()).f(this, (AbstractC2860e1) obj);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1
    public final boolean f() {
        return E(this, true);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.I1
    public final /* synthetic */ H1 g() {
        Z0 z10 = (Z0) I(5, null, null);
        z10.n(this);
        return z10;
    }

    public final int hashCode() {
        if (F()) {
            return j();
        }
        int i10 = this.zza;
        if (i10 != 0) {
            return i10;
        }
        int iJ = j();
        this.zza = iJ;
        return iJ;
    }

    final int j() {
        return Q1.a().b(getClass()).a(this);
    }

    protected final Z0 m() {
        return (Z0) I(5, null, null);
    }

    public final Z0 n() {
        Z0 z10 = (Z0) I(5, null, null);
        z10.n(this);
        return z10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.I1
    public final int p() {
        if (F()) {
            int iG = G(null);
            if (iG >= 0) {
                return iG;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iG);
        }
        int i10 = this.zzd & Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iG2 = G(null);
        if (iG2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iG2;
            return iG2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iG2);
    }

    final AbstractC2860e1 r() {
        return (AbstractC2860e1) I(4, null, null);
    }

    public final String toString() {
        return K1.a(this, super.toString());
    }
}
