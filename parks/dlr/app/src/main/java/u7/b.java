package u7;

import com.google.common.base.s;
import e6.u;
import h6.c0;
import java.nio.ByteBuffer;
import java.util.Arrays;
import s7.d;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class b extends d {
    @Override // s7.d
    protected u b(s7.b bVar, ByteBuffer byteBuffer) {
        return new u(c(new c0(byteBuffer.array(), byteBuffer.limit())));
    }

    public a c(c0 c0Var) {
        return new a((String) s.s(c0Var.K()), (String) s.s(c0Var.K()), c0Var.J(), c0Var.J(), Arrays.copyOfRange(c0Var.f(), c0Var.g(), c0Var.j()));
    }
}
