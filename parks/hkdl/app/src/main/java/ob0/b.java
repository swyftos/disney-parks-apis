package ob0;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import zb0.i0;
import zb0.z;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class b implements n {
    private final InputStream a;

    private b(InputStream inputStream) {
        this.a = inputStream;
    }

    public static n b(byte[] bArr) {
        return new b(new ByteArrayInputStream(bArr));
    }

    @Override // ob0.n
    public z a() throws IOException {
        try {
            return z.V(this.a, com.google.crypto.tink.shaded.protobuf.p.b());
        } finally {
            this.a.close();
        }
    }

    @Override // ob0.n
    public i0 read() throws IOException {
        try {
            return i0.a0(this.a, com.google.crypto.tink.shaded.protobuf.p.b());
        } finally {
            this.a.close();
        }
    }
}
