package ta0;

import bb0.h;
import com.google.crypto.tink.internal.f0;
import com.google.crypto.tink.internal.j;
import com.google.crypto.tink.internal.m0;
import com.google.crypto.tink.internal.x;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public class f implements na0.e {
    private final na0.e a;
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

    private f(na0.e eVar, o0 o0Var, byte[] bArr) {
        this.a = eVar;
        this.b = o0Var;
        this.c = bArr;
    }

    public static na0.e c(j jVar) throws GeneralSecurityException {
        byte[] bArrD;
        f0 f0VarE = jVar.e(na0.f.a());
        na0.e eVar = (na0.e) com.google.crypto.tink.internal.e.d().a(f0VarE.f(), na0.e.class).c(f0VarE.g());
        o0 o0VarE = f0VarE.e();
        int i = a.a[o0VarE.ordinal()];
        if (i == 1) {
            bArrD = x.a.d();
        } else if (i == 2 || i == 3) {
            bArrD = x.a(jVar.c().intValue()).d();
        } else {
            if (i != 4) {
                throw new GeneralSecurityException("unknown output prefix type " + o0VarE.getNumber());
            }
            bArrD = x.b(jVar.c().intValue()).d();
        }
        return new f(eVar, o0VarE, bArrD);
    }

    @Override // na0.e
    public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (this.b == o0.RAW) {
            return this.a.a(bArr, bArr2);
        }
        if (m0.e(this.c, bArr)) {
            return this.a.a(Arrays.copyOfRange(bArr, 5, bArr.length), bArr2);
        }
        throw new GeneralSecurityException("wrong prefix");
    }

    @Override // na0.e
    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        return this.b == o0.RAW ? this.a.b(bArr, bArr2) : h.a(new byte[][]{this.c, this.a.b(bArr, bArr2)});
    }
}
