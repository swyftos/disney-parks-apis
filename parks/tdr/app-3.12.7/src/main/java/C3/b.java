package C3;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ByteArrayLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b<Data> implements o<byte[], Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0018b<Data> f896a;

    /* JADX INFO: compiled from: ByteArrayLoader.java */
    public static class a implements p<byte[], ByteBuffer> {

        /* JADX INFO: renamed from: C3.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ByteArrayLoader.java */
        class C0017a implements InterfaceC0018b<ByteBuffer> {
            C0017a() {
            }

            @Override // C3.b.InterfaceC0018b
            public Class<ByteBuffer> a() {
                return ByteBuffer.class;
            }

            @Override // C3.b.InterfaceC0018b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // C3.p
        public o<byte[], ByteBuffer> d(s sVar) {
            return new b(new C0017a());
        }
    }

    /* JADX INFO: renamed from: C3.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ByteArrayLoader.java */
    public interface InterfaceC0018b<Data> {
        Class<Data> a();

        Data b(byte[] bArr);
    }

    /* JADX INFO: compiled from: ByteArrayLoader.java */
    public static class d implements p<byte[], InputStream> {

        /* JADX INFO: compiled from: ByteArrayLoader.java */
        class a implements InterfaceC0018b<InputStream> {
            a() {
            }

            @Override // C3.b.InterfaceC0018b
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // C3.b.InterfaceC0018b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // C3.p
        public o<byte[], InputStream> d(s sVar) {
            return new b(new a());
        }
    }

    public b(InterfaceC0018b<Data> interfaceC0018b) {
        this.f896a = interfaceC0018b;
    }

    @Override // C3.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<Data> b(byte[] bArr, int i10, int i11, p291w3.h hVar) {
        return new o.a<>(new P3.d(bArr), new c(bArr, this.f896a));
    }

    @Override // C3.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(byte[] bArr) {
        return true;
    }

    /* JADX INFO: compiled from: ByteArrayLoader.java */
    private static class c<Data> implements com.bumptech.glide.load.data.d<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InterfaceC0018b<Data> f899b;

        c(byte[] bArr, InterfaceC0018b<Data> interfaceC0018b) {
            this.f898a = bArr;
            this.f899b = interfaceC0018b;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<Data> a() {
            return this.f899b.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public p291w3.a d() {
            return p291w3.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a<? super Data> aVar) {
            aVar.f(this.f899b.b(this.f898a));
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }
}
