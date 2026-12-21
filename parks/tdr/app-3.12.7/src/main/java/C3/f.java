package C3;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: DirectResourceLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f<DataT> implements o<Integer, DataT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e<DataT> f909b;

    /* JADX INFO: compiled from: DirectResourceLoader.java */
    private static final class a implements p<Integer, AssetFileDescriptor>, e<AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f910a;

        a(Context context) {
            this.f910a = context;
        }

        @Override // C3.f.e
        public Class<AssetFileDescriptor> a() {
            return AssetFileDescriptor.class;
        }

        @Override // C3.p
        public o<Integer, AssetFileDescriptor> d(s sVar) {
            return new f(this.f910a, this);
        }

        @Override // C3.f.e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(AssetFileDescriptor assetFileDescriptor) throws IOException {
            assetFileDescriptor.close();
        }

        @Override // C3.f.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public AssetFileDescriptor c(Resources.Theme theme, Resources resources, int i10) {
            return resources.openRawResourceFd(i10);
        }
    }

    /* JADX INFO: compiled from: DirectResourceLoader.java */
    private static final class c implements p<Integer, InputStream>, e<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f912a;

        c(Context context) {
            this.f912a = context;
        }

        @Override // C3.f.e
        public Class<InputStream> a() {
            return InputStream.class;
        }

        @Override // C3.p
        public o<Integer, InputStream> d(s sVar) {
            return new f(this.f912a, this);
        }

        @Override // C3.f.e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(InputStream inputStream) throws IOException {
            inputStream.close();
        }

        @Override // C3.f.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public InputStream c(Resources.Theme theme, Resources resources, int i10) {
            return resources.openRawResource(i10);
        }
    }

    /* JADX INFO: compiled from: DirectResourceLoader.java */
    private interface e<DataT> {
        Class<DataT> a();

        void b(DataT datat) throws IOException;

        DataT c(Resources.Theme theme, Resources resources, int i10);
    }

    f(Context context, e<DataT> eVar) {
        this.f908a = context.getApplicationContext();
        this.f909b = eVar;
    }

    public static p<Integer, AssetFileDescriptor> c(Context context) {
        return new a(context);
    }

    public static p<Integer, Drawable> e(Context context) {
        return new b(context);
    }

    public static p<Integer, InputStream> g(Context context) {
        return new c(context);
    }

    @Override // C3.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public o.a<DataT> b(Integer num, int i10, int i11, p291w3.h hVar) {
        Resources.Theme theme = (Resources.Theme) hVar.c(G3.f.f2321b);
        return new o.a<>(new P3.d(num), new d(theme, theme != null ? theme.getResources() : this.f908a.getResources(), this.f909b, num.intValue()));
    }

    @Override // C3.o
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean a(Integer num) {
        return true;
    }

    /* JADX INFO: compiled from: DirectResourceLoader.java */
    private static final class d<DataT> implements com.bumptech.glide.load.data.d<DataT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources.Theme f913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Resources f914b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e<DataT> f915c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f916d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private DataT f917e;

        d(Resources.Theme theme, Resources resources, e<DataT> eVar, int i10) {
            this.f913a = theme;
            this.f914b = resources;
            this.f915c = eVar;
            this.f916d = i10;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<DataT> a() {
            return this.f915c.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            DataT datat = this.f917e;
            if (datat != null) {
                try {
                    this.f915c.b(datat);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public p291w3.a d() {
            return p291w3.a.LOCAL;
        }

        /* JADX WARN: Type inference failed for: r4v2, types: [DataT, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.d
        public void e(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a<? super DataT> aVar) {
            try {
                DataT datatC = this.f915c.c(this.f913a, this.f914b, this.f916d);
                this.f917e = datatC;
                aVar.f(datatC);
            } catch (Resources.NotFoundException e10) {
                aVar.c(e10);
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }

    /* JADX INFO: compiled from: DirectResourceLoader.java */
    private static final class b implements p<Integer, Drawable>, e<Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f911a;

        b(Context context) {
            this.f911a = context;
        }

        @Override // C3.f.e
        public Class<Drawable> a() {
            return Drawable.class;
        }

        @Override // C3.p
        public o<Integer, Drawable> d(s sVar) {
            return new f(this.f911a, this);
        }

        @Override // C3.f.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Drawable c(Resources.Theme theme, Resources resources, int i10) {
            return G3.b.a(this.f911a, i10, theme);
        }

        @Override // C3.f.e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(Drawable drawable) throws IOException {
        }
    }
}
