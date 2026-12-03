package D3;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ByteArrayLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b<Data> implements o<byte[], Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0013b<Data> f677a;

    /* JADX INFO: compiled from: ByteArrayLoader.java */
    public static class a implements p<byte[], ByteBuffer> {

        /* JADX INFO: renamed from: D3.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ByteArrayLoader.java */
        class C0012a implements InterfaceC0013b<ByteBuffer> {
            C0012a() {
            }

            @Override // D3.b.InterfaceC0013b
            public Class<ByteBuffer> a() {
                return ByteBuffer.class;
            }

            @Override // D3.b.InterfaceC0013b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // D3.p
        public o<byte[], ByteBuffer> d(s sVar) {
            return new b(new C0012a());
        }
    }

    /* JADX INFO: renamed from: D3.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ByteArrayLoader.java */
    public interface InterfaceC0013b<Data> {
        Class<Data> a();

        Data b(byte[] bArr);
    }

    /* JADX INFO: compiled from: ByteArrayLoader.java */
    public static class d implements p<byte[], InputStream> {

        /* JADX INFO: compiled from: ByteArrayLoader.java */
        class a implements InterfaceC0013b<InputStream> {
            a() {
            }

            @Override // D3.b.InterfaceC0013b
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // D3.b.InterfaceC0013b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // D3.p
        public o<byte[], InputStream> d(s sVar) {
            return new b(new a());
        }
    }

    public b(InterfaceC0013b<Data> interfaceC0013b) {
        this.f677a = interfaceC0013b;
    }

    @Override // D3.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<Data> a(byte[] bArr, int i5, int i6, p116x3.h hVar) {
        return new o.a<>(new Q3.d(bArr), new c(bArr, this.f677a));
    }

    @Override // D3.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(byte[] bArr) {
        return true;
    }

    /* JADX INFO: compiled from: ByteArrayLoader.java */
    private static class c<Data> implements com.bumptech.glide.load.data.d<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f679a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InterfaceC0013b<Data> f680b;

        c(byte[] bArr, InterfaceC0013b<Data> interfaceC0013b) {
            this.f679a = bArr;
            this.f680b = interfaceC0013b;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<Data> a() {
            return this.f680b.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public p116x3.a d() {
            return p116x3.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a<? super Data> aVar) {
            aVar.f(this.f680b.b(this.f679a));
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }
}
