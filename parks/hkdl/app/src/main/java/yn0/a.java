package yn0;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.OpenOption;
import java.util.Objects;
import yn0.a;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class a<T, B extends a<T, B>> extends e<T, B> {
    final T a;

    /* JADX INFO: renamed from: yn0.a$a, reason: collision with other inner class name */
    public static class C0178a extends a<byte[], C0178a> {
        public C0178a(byte[] bArr) {
            super(bArr);
        }

        @Override // yn0.a
        public byte[] c() {
            return b();
        }

        @Override // yn0.a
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
