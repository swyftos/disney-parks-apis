package bo0;

import bo0.a;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.OpenOption;
import java.util.Objects;

/* JADX INFO: loaded from: classes34.dex */
public abstract class a<T, B extends a<T, B>> extends e<T, B> {
    final T a;

    /* JADX INFO: renamed from: bo0.a$a, reason: collision with other inner class name */
    public static class C0000a extends a<byte[], C0000a> {
        public C0000a(byte[] bArr) {
            super(bArr);
        }

        @Override // bo0.a
        public byte[] c() {
            return b();
        }

        @Override // bo0.a
        public InputStream d(OpenOption... openOptionArr) throws IOException {
            return new ByteArrayInputStream((byte[]) this.a);
        }
    }

    protected a(T t) {
        Objects.requireNonNull(t, "origin");
        this.a = t;
    }

    private String e() {
        return getClass().getSimpleName();
    }

    public T b() {
        return this.a;
    }

    public abstract byte[] c() throws IOException;

    public abstract InputStream d(OpenOption... openOptionArr) throws IOException;

    public String toString() {
        return e() + "[" + this.a.toString() + "]";
    }
}
