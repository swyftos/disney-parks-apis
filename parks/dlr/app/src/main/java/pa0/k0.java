package pa0;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public class k0 implements na0.a {
    private final na0.a a;
    private final byte[] b;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ya0.o0.values().length];
            a = iArr;
            try {
                iArr[ya0.o0.RAW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ya0.o0.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ya0.o0.CRUNCHY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ya0.o0.TINK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private k0(na0.a aVar, byte[] bArr) {
        this.a = aVar;
        if (bArr.length != 0 && bArr.length != 5) {
            throw new IllegalArgumentException("identifier has an invalid length");
        }
        this.b = bArr;
    }

    public static na0.a c(com.google.crypto.tink.internal.j jVar) throws GeneralSecurityException {
        byte[] bArrD;
        com.google.crypto.tink.internal.f0 f0VarE = jVar.e(na0.f.a());
        na0.a aVar = (na0.a) com.google.crypto.tink.internal.e.d().a(f0VarE.f(), na0.a.class).c(f0VarE.g());
        ya0.o0 o0VarE = f0VarE.e();
        int i = a.a[o0VarE.ordinal()];
        if (i == 1) {
            bArrD = com.google.crypto.tink.internal.x.a.d();
        } else if (i == 2 || i == 3) {
            bArrD = com.google.crypto.tink.internal.x.a(jVar.c().intValue()).d();
        } else {
            if (i != 4) {
                throw new GeneralSecurityException("unknown output prefix type " + o0VarE);
            }
            bArrD = com.google.crypto.tink.internal.x.b(jVar.c().intValue()).d();
        }
        return new k0(aVar, bArrD);
    }

    public static na0.a d(na0.a aVar, cb0.a aVar2) {
        return new k0(aVar, aVar2.d());
    }

    @Override // na0.a
    public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.b;
        return bArr3.length == 0 ? this.a.a(bArr, bArr2) : bb0.h.a(new byte[][]{bArr3, this.a.a(bArr, bArr2)});
    }

    @Override // na0.a
    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.b;
        if (bArr3.length == 0) {
            return this.a.b(bArr, bArr2);
        }
        if (com.google.crypto.tink.internal.m0.e(bArr3, bArr)) {
            return this.a.b(Arrays.copyOfRange(bArr, 5, bArr.length), bArr2);
        }
        throw new GeneralSecurityException("wrong prefix");
    }
}
