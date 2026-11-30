package dh;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes13.dex */
public class b<Data> implements n<byte[], Data> {
    private final InterfaceC0182b<Data> a;

    public static class a implements o<byte[], ByteBuffer> {

        /* JADX INFO: renamed from: dh.b$a$a, reason: collision with other inner class name */
        class C0181a implements InterfaceC0182b<ByteBuffer> {
            C0181a() {
            }

            @Override // dh.b.InterfaceC0182b
            public Class<ByteBuffer> a() {
                return ByteBuffer.class;
            }

            @Override // dh.b.InterfaceC0182b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // dh.o
        public void b() {
        }

        @Override // dh.o
        public n<byte[], ByteBuffer> c(r rVar) {
            return new b(new C0181a());
        }
    }

    /* JADX INFO: renamed from: dh.b$b, reason: collision with other inner class name */
    public interface InterfaceC0182b<Data> {
        Class<Data> a();

        Data b(byte[] bArr);
    }

    private static class c<Data> implements com.bumptech.glide.load.data.d<Data> {
        private final byte[] a;
        private final InterfaceC0182b<Data> b;

        c(byte[] bArr, InterfaceC0182b<Data> interfaceC0182b) {
            this.a = bArr;
            this.b = interfaceC0182b;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<Data> a() {
            return this.b.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public xg.a c() {
            return xg.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void d(com.bumptech.glide.g gVar, com.bumptech.glide.load.data.d.a<? super Data> aVar) {
            aVar.e(this.b.b(this.a));
        }
    }

    public static class d implements o<byte[], InputStream> {

        class a implements InterfaceC0182b<InputStream> {
            a() {
            }

            @Override // dh.b.InterfaceC0182b
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // dh.b.InterfaceC0182b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // dh.o
        public void b() {
        }

        @Override // dh.o
        public n<byte[], InputStream> c(r rVar) {
            return new b(new a());
        }
    }

    public b(InterfaceC0182b<Data> interfaceC0182b) {
        this.a = interfaceC0182b;
    }

    @Override // dh.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<Data> a(byte[] bArr, int i, int i2, xg.h hVar) {
        return new n.a<>(new rh.d(bArr), new c(bArr, this.a));
    }

    @Override // dh.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(byte[] bArr) {
        return true;
    }
}
