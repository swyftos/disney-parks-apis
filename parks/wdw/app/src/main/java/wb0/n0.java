package wb0;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes34.dex */
public final class n0 extends b {
    private final o0 a;
    private final kc0.a b;
    private final Integer c;

    private n0(o0 o0Var, kc0.a aVar, Integer num) {
        this.a = o0Var;
        this.b = aVar;
        this.c = num;
    }

    public static n0 c(o0 o0Var, Integer num) throws GeneralSecurityException {
        kc0.a aVarA;
        if (o0Var.d() == o0.a.b) {
            if (num == null) {
                throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
            }
            aVarA = kc0.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        } else {
            if (o0Var.d() != o0.a.c) {
                throw new GeneralSecurityException("Unknown Variant: " + o0Var.d());
            }
            if (num != null) {
                throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
            }
            aVarA = kc0.a.a(new byte[0]);
        }
        return new n0(o0Var, aVarA, num);
    }

    @Override // wb0.b
    public kc0.a b() {
        return this.b;
    }

    public Integer d() {
        return this.c;
    }

    @Override // vb0.g
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public o0 a() {
        return this.a;
    }
}
