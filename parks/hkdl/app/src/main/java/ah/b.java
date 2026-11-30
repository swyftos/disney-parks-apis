package ah;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b<Data> implements o<byte[], Data> {
    private final InterfaceC0010b<Data> a;

    public static class a implements p<byte[], ByteBuffer> {

        /* JADX INFO: renamed from: ah.b$a$a, reason: collision with other inner class name */
        class C0009a implements InterfaceC0010b<ByteBuffer> {
            C0009a() {
            }

            @Override // ah.b.InterfaceC0010b
            public Class<ByteBuffer> a() {
                return ByteBuffer.class;
            }

            @Override // ah.b.InterfaceC0010b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // ah.p
        public void d() {
        }

        @Override // ah.p
        public o<byte[], ByteBuffer> e(s sVar) {
            return new b(new C0009a());
        }
    }

    /* JADX INFO: renamed from: ah.b$b, reason: collision with other inner class name */
    public interface InterfaceC0010b<Data> {
        Class<Data> a();

        Data b(byte[] bArr);
    }

    private static class c<Data> implements com.bumptech.glide.load.data.d<Data> {
        private final byte[] a;
        private final InterfaceC0010b<Data> b;

        c(byte[] bArr, InterfaceC0010b<Data> interfaceC0010b) {
            this.a = bArr;
            this.b = interfaceC0010b;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<Data> a() {
            return this.b.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public ug.a c() {
            return ug.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void d(com.bumptech.glide.j jVar, com.bumptech.glide.load.data.d.a<? super Data> aVar) {
            aVar.e(this.b.b(this.a));
        }
    }

    public static class d implements p<byte[], InputStream> {

        class a implements InterfaceC0010b<InputStream> {
            a() {
            }

            @Override // ah.b.InterfaceC0010b
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // ah.b.InterfaceC0010b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // ah.p
        public void d() {
        }

        @Override // ah.p
        public o<byte[], InputStream> e(s sVar) {
            return new b(new a());
        }
    }

    public b(InterfaceC0010b<Data> interfaceC0010b) {
        this.a = interfaceC0010b;
    }

    @Override // ah.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<Data> a(byte[] bArr, int i, int i2, ug.i iVar) {
        return new o.a<>(new oh.d(bArr), new c(bArr, this.a));
    }

    @Override // ah.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(byte[] bArr) {
        return true;
    }
}
