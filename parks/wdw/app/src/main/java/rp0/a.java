package rp0;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.OpenOption;
import java.util.Objects;
import rp0.a;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a<T, B extends a<T, B>> extends e<T, B> {
    final T a;

    /* JADX INFO: renamed from: rp0.a$a, reason: collision with other inner class name */
    public static class C0004a extends a<byte[], C0004a> {
        public C0004a(byte[] bArr) {
            super(bArr);
        }

        @Override // rp0.a
        public byte[] c() {
            return b();
        }

        @Override // rp0.a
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
