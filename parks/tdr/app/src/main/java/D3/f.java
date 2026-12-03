package D3;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: DirectResourceLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f<DataT> implements o<Integer, DataT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e<DataT> f690b;

    /* JADX INFO: compiled from: DirectResourceLoader.java */
    private static final class a implements p<Integer, AssetFileDescriptor>, e<AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f691a;

        a(Context context) {
            this.f691a = context;
        }

        @Override // D3.f.e
        public Class<AssetFileDescriptor> a() {
            return AssetFileDescriptor.class;
        }

        @Override // D3.p
        public o<Integer, AssetFileDescriptor> d(s sVar) {
            return new f(this.f691a, this);
        }

        @Override // D3.f.e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(AssetFileDescriptor assetFileDescriptor) throws IOException {
            assetFileDescriptor.close();
        }

        @Override // D3.f.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public AssetFileDescriptor c(Resources.Theme theme, Resources resources, int i5) {
            return resources.openRawResourceFd(i5);
        }
    }

    /* JADX INFO: compiled from: DirectResourceLoader.java */
    private static final class c implements p<Integer, InputStream>, e<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f693a;

        c(Context context) {
            this.f693a = context;
        }

        @Override // D3.f.e
        public Class<InputStream> a() {
            return InputStream.class;
        }

        @Override // D3.p
        public o<Integer, InputStream> d(s sVar) {
            return new f(this.f693a, this);
        }

        @Override // D3.f.e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(InputStream inputStream) throws IOException {
            inputStream.close();
        }

        @Override // D3.f.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public InputStream c(Resources.Theme theme, Resources resources, int i5) {
            return resources.openRawResource(i5);
        }
    }

    /* JADX INFO: compiled from: DirectResourceLoader.java */
    private interface e<DataT> {
        Class<DataT> a();

        void b(DataT datat) throws IOException;

        DataT c(Resources.Theme theme, Resources resources, int i5);
    }

    f(Context context, e<DataT> eVar) {
        this.f689a = context.getApplicationContext();
        this.f690b = eVar;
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

    @Override // D3.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public o.a<DataT> a(Integer num, int i5, int i6, p116x3.h hVar) {
        Resources.Theme theme = (Resources.Theme) hVar.c(H3.f.f1257b);
        return new o.a<>(new Q3.d(num), new d(theme, theme != null ? theme.getResources() : this.f689a.getResources(), this.f690b, num.intValue()));
    }

    @Override // D3.o
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean b(Integer num) {
        return true;
    }

    /* JADX INFO: compiled from: DirectResourceLoader.java */
    private static final class d<DataT> implements com.bumptech.glide.load.data.d<DataT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources.Theme f694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Resources f695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e<DataT> f696c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f697d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private DataT f698e;

        d(Resources.Theme theme, Resources resources, e<DataT> eVar, int i5) {
            this.f694a = theme;
            this.f695b = resources;
            this.f696c = eVar;
            this.f697d = i5;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<DataT> a() {
            return this.f696c.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            DataT datat = this.f698e;
            if (datat != null) {
                try {
                    this.f696c.b(datat);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public p116x3.a d() {
            return p116x3.a.LOCAL;
        }

        /* JADX WARN: Type inference failed for: r4v2, types: [DataT, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.d
        public void e(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a<? super DataT> aVar) {
            try {
                DataT datatC = this.f696c.c(this.f694a, this.f695b, this.f697d);
                this.f698e = datatC;
                aVar.f(datatC);
            } catch (Resources.NotFoundException e5) {
                aVar.c(e5);
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }

    /* JADX INFO: compiled from: DirectResourceLoader.java */
    private static final class b implements p<Integer, Drawable>, e<Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f692a;

        b(Context context) {
            this.f692a = context;
        }

        @Override // D3.f.e
        public Class<Drawable> a() {
            return Drawable.class;
        }

        @Override // D3.p
        public o<Integer, Drawable> d(s sVar) {
            return new f(this.f692a, this);
        }

        @Override // D3.f.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Drawable c(Resources.Theme theme, Resources resources, int i5) {
            return H3.b.a(this.f692a, i5, theme);
        }

        @Override // D3.f.e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(Drawable drawable) throws IOException {
        }
    }
}
