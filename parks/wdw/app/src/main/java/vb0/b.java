package vb0;

import gc0.i0;
import gc0.z;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes34.dex */
public final class b implements n {
    private final InputStream a;

    private b(InputStream inputStream) {
        this.a = inputStream;
    }

    public static n b(byte[] bArr) {
        return new b(new ByteArrayInputStream(bArr));
    }

    @Override // vb0.n
    public z a() throws IOException {
        try {
            return z.U(this.a, com.google.crypto.tink.shaded.protobuf.p.b());
        } finally {
            this.a.close();
        }
    }

    @Override // vb0.n
    public i0 read() throws IOException {
        try {
            return i0.Z(this.a, com.google.crypto.tink.shaded.protobuf.p.b());
        } finally {
            this.a.close();
        }
    }
}
