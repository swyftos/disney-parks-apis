package na0;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import ya0.i0;
import ya0.z;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class b implements n {
    private final InputStream a;

    private b(InputStream inputStream) {
        this.a = inputStream;
    }

    public static n b(byte[] bArr) {
        return new b(new ByteArrayInputStream(bArr));
    }

    @Override // na0.n
    public z a() throws IOException {
        try {
            return z.U(this.a, com.google.crypto.tink.shaded.protobuf.p.b());
        } finally {
            this.a.close();
        }
    }

    @Override // na0.n
    public i0 read() throws IOException {
        try {
            return i0.Z(this.a, com.google.crypto.tink.shaded.protobuf.p.b());
        } finally {
            this.a.close();
        }
    }
}
