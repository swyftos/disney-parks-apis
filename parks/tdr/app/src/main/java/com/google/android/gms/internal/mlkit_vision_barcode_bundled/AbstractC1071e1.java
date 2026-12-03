package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.Z0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1071e1<MessageType extends AbstractC1071e1<MessageType, BuilderType>, BuilderType extends Z0<MessageType, BuilderType>> extends AbstractC1115n0<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected C1127p2 zzc = C1127p2.c();

    protected static void C(Class cls, AbstractC1071e1 abstractC1071e1) {
        abstractC1071e1.B();
        zzb.put(cls, abstractC1071e1);
    }

    protected static final boolean E(AbstractC1071e1 abstractC1071e1, boolean z) {
        byte bByteValue = ((Byte) abstractC1071e1.I(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zG = Q1.a().b(abstractC1071e1.getClass()).g(abstractC1071e1);
        if (z) {
            abstractC1071e1.I(2, true != zG ? null : abstractC1071e1, null);
        }
        return zG;
    }

    private final int G(InterfaceC1057b2 interfaceC1057b2) {
        return Q1.a().b(getClass()).c(this);
    }

    private static AbstractC1071e1 H(AbstractC1071e1 abstractC1071e1, byte[] bArr, int i, int i2, P0 p0) throws zzer {
        if (i2 == 0) {
            return abstractC1071e1;
        }
        AbstractC1071e1 abstractC1071e1R = abstractC1071e1.r();
        try {
            InterfaceC1057b2 interfaceC1057b2B = Q1.a().b(abstractC1071e1R.getClass());
            interfaceC1057b2B.i(abstractC1071e1R, bArr, 0, i2, new C1134r0(p0));
            interfaceC1057b2B.b(abstractC1071e1R);
            return abstractC1071e1R;
        } catch (zzer e) {
            throw e;
        } catch (zzgr e2) {
            throw e2.a();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzer) {
                throw ((zzer) e3.getCause());
            }
            throw new zzer(e3);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public static C1066d1 o(I1 i1, Object obj, I1 i2, InterfaceC1086h1 interfaceC1086h1, int i, C2 c2, Class cls) {
        return new C1066d1(i1, obj, i2, new C1061c1(null, i, c2, false, false), cls);
    }

    static AbstractC1071e1 q(Class cls) {
        Map map = zzb;
        AbstractC1071e1 abstractC1071e1 = (AbstractC1071e1) map.get(cls);
        if (abstractC1071e1 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC1071e1 = (AbstractC1071e1) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (abstractC1071e1 != null) {
            return abstractC1071e1;
        }
        AbstractC1071e1 abstractC1071e2 = (AbstractC1071e1) ((AbstractC1071e1) C1156v2.j(cls)).I(6, null, null);
        if (abstractC1071e2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, abstractC1071e2);
        return abstractC1071e2;
    }

    protected static AbstractC1071e1 s(AbstractC1071e1 abstractC1071e1, byte[] bArr, P0 p0) throws zzer {
        AbstractC1071e1 abstractC1071e1H = H(abstractC1071e1, bArr, 0, bArr.length, p0);
        if (abstractC1071e1H == null || E(abstractC1071e1H, true)) {
            return abstractC1071e1H;
        }
        throw new zzgr(abstractC1071e1H).a();
    }

    protected static InterfaceC1096j1 t() {
        return W0.g();
    }

    protected static InterfaceC1096j1 u(InterfaceC1096j1 interfaceC1096j1) {
        int size = interfaceC1096j1.size();
        return interfaceC1096j1.f(size == 0 ? 10 : size + size);
    }

    protected static InterfaceC1101k1 v() {
        return C1076f1.g();
    }

    protected static InterfaceC1106l1 w() {
        return R1.d();
    }

    protected static InterfaceC1106l1 x(InterfaceC1106l1 interfaceC1106l1) {
        int size = interfaceC1106l1.size();
        return interfaceC1106l1.f(size == 0 ? 10 : size + size);
    }

    static Object y(Method method, Object obj, Object... objArr) {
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

    protected static Object z(I1 i1, String str, Object[] objArr) {
        return new S1(i1, str, objArr);
    }

    protected final void A() {
        Q1.a().b(getClass()).b(this);
        B();
    }

    final void B() {
        this.zzd &= Integer.MAX_VALUE;
    }

    final void D(int i) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    final boolean F() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    protected abstract Object I(int i, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1115n0
    final int a(InterfaceC1057b2 interfaceC1057b2) {
        if (F()) {
            int iC = interfaceC1057b2.c(this);
            if (iC >= 0) {
                return iC;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iC);
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iC2 = interfaceC1057b2.c(this);
        if (iC2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iC2;
            return iC2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iC2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.I1
    public final void b(K0 k0) throws IOException {
        Q1.a().b(getClass()).h(this, L0.L(k0));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.I1
    public final /* synthetic */ H1 d() {
        return (Z0) I(5, null, null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1
    public final /* synthetic */ I1 e() {
        return (AbstractC1071e1) I(6, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Q1.a().b(getClass()).f(this, (AbstractC1071e1) obj);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1
    public final boolean f() {
        return E(this, true);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.I1
    public final /* synthetic */ H1 g() {
        Z0 z0 = (Z0) I(5, null, null);
        z0.n(this);
        return z0;
    }

    public final int hashCode() {
        if (F()) {
            return j();
        }
        int i = this.zza;
        if (i != 0) {
            return i;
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
        Z0 z0 = (Z0) I(5, null, null);
        z0.n(this);
        return z0;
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
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iG2 = G(null);
        if (iG2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iG2;
            return iG2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iG2);
    }

    final AbstractC1071e1 r() {
        return (AbstractC1071e1) I(4, null, null);
    }

    public final String toString() {
        return K1.a(this, super.toString());
    }
}
