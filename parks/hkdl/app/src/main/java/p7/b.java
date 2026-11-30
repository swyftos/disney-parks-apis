package p7;

import com.google.common.base.p;
import java.nio.ByteBuffer;
import java.util.Arrays;
import n7.d;
import x5.u;
import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b extends d {
    @Override // n7.d
    protected u b(n7.b bVar, ByteBuffer byteBuffer) {
        return new u(new u.a[]{c(new e0(byteBuffer.array(), byteBuffer.limit()))});
    }

    public a c(e0 e0Var) {
        return new a((String) p.s(e0Var.K()), (String) p.s(e0Var.K()), e0Var.J(), e0Var.J(), Arrays.copyOfRange(e0Var.f(), e0Var.g(), e0Var.j()));
    }
}
