package E3;

import D3.o;
import D3.p;
import D3.s;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import p116x3.h;

/* JADX INFO: compiled from: QMediaStoreUriLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d<DataT> implements o<Uri, DataT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o<File, DataT> f845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o<Uri, DataT> f846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Class<DataT> f847d;

    /* JADX INFO: compiled from: QMediaStoreUriLoader.java */
    private static abstract class a<DataT> implements p<Uri, DataT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<DataT> f849b;

        a(Context context, Class<DataT> cls) {
            this.f848a = context;
            this.f849b = cls;
        }

        @Override // D3.p
        public final o<Uri, DataT> d(s sVar) {
            return new d(this.f848a, sVar.d(File.class, this.f849b), sVar.d(Uri.class, this.f849b), this.f849b);
        }
    }

    /* JADX INFO: compiled from: QMediaStoreUriLoader.java */
    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* JADX INFO: compiled from: QMediaStoreUriLoader.java */
    public static final class c extends a<InputStream> {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* JADX INFO: renamed from: E3.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: QMediaStoreUriLoader.java */
    private static final class C0018d<DataT> implements com.bumptech.glide.load.data.d<DataT> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String[] f850k = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final o<File, DataT> f852b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final o<Uri, DataT> f853c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Uri f854d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f855e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f856f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final h f857g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Class<DataT> f858h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private volatile boolean f859i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private volatile com.bumptech.glide.load.data.d<DataT> f860j;

        C0018d(Context context, o<File, DataT> oVar, o<Uri, DataT> oVar2, Uri uri, int i5, int i6, h hVar, Class<DataT> cls) {
            this.f851a = context.getApplicationContext();
            this.f852b = oVar;
            this.f853c = oVar2;
            this.f854d = uri;
            this.f855e = i5;
            this.f856f = i6;
            this.f857g = hVar;
            this.f858h = cls;
        }

        private o.a<DataT> c() throws FileNotFoundException {
            if (Environment.isExternalStorageLegacy()) {
                return this.f852b.a(h(this.f854d), this.f855e, this.f856f, this.f857g);
            }
            if (p121y3.b.a(this.f854d)) {
                return this.f853c.a(this.f854d, this.f855e, this.f856f, this.f857g);
            }
            return this.f853c.a(g() ? MediaStore.setRequireOriginal(this.f854d) : this.f854d, this.f855e, this.f856f, this.f857g);
        }

        private com.bumptech.glide.load.data.d<DataT> f() throws FileNotFoundException {
            o.a<DataT> aVarC = c();
            if (aVarC != null) {
                return aVarC.f734c;
            }
            return null;
        }

        private boolean g() {
            return this.f851a.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        private File h(Uri uri) throws FileNotFoundException {
            Cursor cursor = null;
            try {
                Cursor cursorQuery = this.f851a.getContentResolver().query(uri, f850k, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string)) {
                    File file = new File(string);
                    cursorQuery.close();
                    return file;
                }
                throw new FileNotFoundException("File path was empty in media store for: " + uri);
            } catch (Throwable th) {
                if (0 == 0) {
                    throw th;
                }
                cursor.close();
                throw th;
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<DataT> a() {
            return this.f858h;
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            com.bumptech.glide.load.data.d<DataT> dVar = this.f860j;
            if (dVar != null) {
                dVar.b();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.f859i = true;
            com.bumptech.glide.load.data.d<DataT> dVar = this.f860j;
            if (dVar != null) {
                dVar.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public p116x3.a d() {
            return p116x3.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a<? super DataT> aVar) {
            try {
                com.bumptech.glide.load.data.d<DataT> dVarF = f();
                if (dVarF == null) {
                    aVar.c(new IllegalArgumentException("Failed to build fetcher for: " + this.f854d));
                    return;
                }
                this.f860j = dVarF;
                if (this.f859i) {
                    cancel();
                } else {
                    dVarF.e(hVar, aVar);
                }
            } catch (FileNotFoundException e5) {
                aVar.c(e5);
            }
        }
    }

    d(Context context, o<File, DataT> oVar, o<Uri, DataT> oVar2, Class<DataT> cls) {
        this.f844a = context.getApplicationContext();
        this.f845b = oVar;
        this.f846c = oVar2;
        this.f847d = cls;
    }

    @Override // D3.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<DataT> a(Uri uri, int i5, int i6, h hVar) {
        return new o.a<>(new Q3.d(uri), new C0018d(this.f844a, this.f845b, this.f846c, uri, i5, i6, hVar, this.f847d));
    }

    @Override // D3.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return p121y3.b.c(uri);
    }
}
