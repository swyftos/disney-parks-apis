package wa0;

import com.google.crypto.tink.internal.f0;
import com.google.crypto.tink.internal.x;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import na0.s;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class n implements s {
    private static final byte[] d = {0};
    private final s a;
    private final o0 b;
    private final byte[] c;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[o0.values().length];
            a = iArr;
            try {
                iArr[o0.RAW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[o0.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[o0.CRUNCHY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[o0.TINK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private n(s sVar, o0 o0Var, byte[] bArr) {
        this.a = sVar;
        this.b = o0Var;
        this.c = bArr;
    }

    public static s c(com.google.crypto.tink.internal.j jVar) throws GeneralSecurityException {
        byte[] bArrD;
        f0 f0VarE = jVar.e(na0.f.a());
        s sVar = (s) com.google.crypto.tink.internal.e.d().a(f0VarE.f(), s.class).c(f0VarE.g());
        o0 o0VarE = f0VarE.e();
        int i = a.a[o0VarE.ordinal()];
        if (i == 1) {
            bArrD = x.a.d();
        } else if (i == 2 || i == 3) {
            bArrD = x.a(jVar.c().intValue()).d();
        } else {
            if (i != 4) {
                throw new GeneralSecurityException("unknown output prefix type");
            }
            bArrD = x.b(jVar.c().intValue()).d();
        }
        return new n(sVar, o0VarE, bArrD);
    }

    @Override // na0.s
    public void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 10) {
            throw new GeneralSecurityException("tag too short");
        }
        if (this.b.equals(o0.LEGACY)) {
            bArr2 = bb0.h.a(new byte[][]{bArr2, d});
        }
        byte[] bArr3 = new byte[0];
        if (!this.b.equals(o0.RAW)) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
            bArr = Arrays.copyOfRange(bArr, 5, bArr.length);
            bArr3 = bArrCopyOf;
        }
        if (!Arrays.equals(this.c, bArr3)) {
            throw new GeneralSecurityException("wrong prefix");
        }
        this.a.a(bArr, bArr2);
    }

    @Override // na0.s
    public byte[] b(byte[] bArr) throws GeneralSecurityException {
        if (this.b.equals(o0.LEGACY)) {
            bArr = bb0.h.a(new byte[][]{bArr, d});
        }
        return bb0.h.a(new byte[][]{this.c, this.a.b(bArr)});
    }
}
