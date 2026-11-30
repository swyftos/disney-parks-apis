package pb0;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class n0 extends b {
    private final o0 a;
    private final dc0.a b;
    private final Integer c;

    private n0(o0 o0Var, dc0.a aVar, Integer num) {
        this.a = o0Var;
        this.b = aVar;
        this.c = num;
    }

    public static n0 c(o0 o0Var, Integer num) throws GeneralSecurityException {
        dc0.a aVarA;
        if (o0Var.d() == o0.a.b) {
            if (num == null) {
                throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
            }
            aVarA = dc0.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        } else {
            if (o0Var.d() != o0.a.c) {
                throw new GeneralSecurityException("Unknown Variant: " + o0Var.d());
            }
            if (num != null) {
                throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
            }
            aVarA = dc0.a.a(new byte[0]);
        }
        return new n0(o0Var, aVarA, num);
    }

    @Override // pb0.b
    public dc0.a b() {
        return this.b;
    }

    public Integer d() {
        return this.c;
    }

    @Override // ob0.g
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public o0 a() {
        return this.a;
    }
}
