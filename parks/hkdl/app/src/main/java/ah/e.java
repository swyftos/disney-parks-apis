package ah;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class e<Model, Data> implements o<Model, Data> {
    private final a<Data> a;

    public interface a<Data> {
        Class<Data> a();

        void b(Data data) throws IOException;

        Data decode(String str) throws IllegalArgumentException;
    }

    private static final class b<Data> implements com.bumptech.glide.load.data.d<Data> {
        private final String a;
        private final a<Data> b;
        private Data c;

        b(String str, a<Data> aVar) {
            this.a = str;
            this.b = aVar;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<Data> a() {
            return this.b.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            try {
                this.b.b(this.c);
            } catch (IOException unused) {
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public ug.a c() {
            return ug.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [Data, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.d
        public void d(com.bumptech.glide.j jVar, com.bumptech.glide.load.data.d.a<? super Data> aVar) {
            try {
                Data dataDecode = this.b.decode(this.a);
                this.c = dataDecode;
                aVar.e(dataDecode);
            } catch (IllegalArgumentException e) {
                aVar.f(e);
            }
        }
    }

    public static final class c<Model> implements p<Model, InputStream> {
        private final a<InputStream> a = new a();

        class a implements a<InputStream> {
            a() {
            }

            @Override // ah.e.a
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // ah.e.a
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void b(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // ah.e.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public InputStream decode(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        }

        @Override // ah.p
        public void d() {
        }

        @Override // ah.p
        public o<Model, InputStream> e(s sVar) {
            return new e(this.a);
        }
    }

    public e(a<Data> aVar) {
        this.a = aVar;
    }

    @Override // ah.o
    public o.a<Data> a(Model model, int i, int i2, ug.i iVar) {
        return new o.a<>(new oh.d(model), new b(model.toString(), this.a));
    }

    @Override // ah.o
    public boolean b(Model model) {
        return model.toString().startsWith("data:image");
    }
}
