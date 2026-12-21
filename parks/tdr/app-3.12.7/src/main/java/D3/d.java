package D3;

import C3.o;
import C3.p;
import C3.s;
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
import p291w3.h;

/* JADX INFO: compiled from: QMediaStoreUriLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d<DataT> implements o<Uri, DataT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o<File, DataT> f1481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o<Uri, DataT> f1482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Class<DataT> f1483d;

    /* JADX INFO: compiled from: QMediaStoreUriLoader.java */
    private static abstract class a<DataT> implements p<Uri, DataT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f1484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<DataT> f1485b;

        a(Context context, Class<DataT> cls) {
            this.f1484a = context;
            this.f1485b = cls;
        }

        @Override // C3.p
        public final o<Uri, DataT> d(s sVar) {
            return new d(this.f1484a, sVar.d(File.class, this.f1485b), sVar.d(Uri.class, this.f1485b), this.f1485b);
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

    /* JADX INFO: renamed from: D3.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: QMediaStoreUriLoader.java */
    private static final class C0024d<DataT> implements com.bumptech.glide.load.data.d<DataT> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String[] f1486k = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f1487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final o<File, DataT> f1488b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final o<Uri, DataT> f1489c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Uri f1490d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f1491e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f1492f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final h f1493g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Class<DataT> f1494h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private volatile boolean f1495i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private volatile com.bumptech.glide.load.data.d<DataT> f1496j;

        C0024d(Context context, o<File, DataT> oVar, o<Uri, DataT> oVar2, Uri uri, int i10, int i11, h hVar, Class<DataT> cls) {
            this.f1487a = context.getApplicationContext();
            this.f1488b = oVar;
            this.f1489c = oVar2;
            this.f1490d = uri;
            this.f1491e = i10;
            this.f1492f = i11;
            this.f1493g = hVar;
            this.f1494h = cls;
        }

        private o.a<DataT> c() throws FileNotFoundException {
            if (Environment.isExternalStorageLegacy()) {
                return this.f1488b.b(h(this.f1490d), this.f1491e, this.f1492f, this.f1493g);
            }
            if (p304x3.b.a(this.f1490d)) {
                return this.f1489c.b(this.f1490d, this.f1491e, this.f1492f, this.f1493g);
            }
            return this.f1489c.b(g() ? MediaStore.setRequireOriginal(this.f1490d) : this.f1490d, this.f1491e, this.f1492f, this.f1493g);
        }

        private com.bumptech.glide.load.data.d<DataT> f() throws FileNotFoundException {
            o.a<DataT> aVarC = c();
            if (aVarC != null) {
                return aVarC.f953c;
            }
            return null;
        }

        private boolean g() {
            return this.f1487a.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        private File h(Uri uri) throws FileNotFoundException {
            Cursor cursor = null;
            try {
                Cursor cursorQuery = this.f1487a.getContentResolver().query(uri, f1486k, null, null, null);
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
            return this.f1494h;
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            com.bumptech.glide.load.data.d<DataT> dVar = this.f1496j;
            if (dVar != null) {
                dVar.b();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.f1495i = true;
            com.bumptech.glide.load.data.d<DataT> dVar = this.f1496j;
            if (dVar != null) {
                dVar.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public p291w3.a d() {
            return p291w3.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a<? super DataT> aVar) {
            try {
                com.bumptech.glide.load.data.d<DataT> dVarF = f();
                if (dVarF == null) {
                    aVar.c(new IllegalArgumentException("Failed to build fetcher for: " + this.f1490d));
                    return;
                }
                this.f1496j = dVarF;
                if (this.f1495i) {
                    cancel();
                } else {
                    dVarF.e(hVar, aVar);
                }
            } catch (FileNotFoundException e10) {
                aVar.c(e10);
            }
        }
    }

    d(Context context, o<File, DataT> oVar, o<Uri, DataT> oVar2, Class<DataT> cls) {
        this.f1480a = context.getApplicationContext();
        this.f1481b = oVar;
        this.f1482c = oVar2;
        this.f1483d = cls;
    }

    @Override // C3.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<DataT> b(Uri uri, int i10, int i11, h hVar) {
        return new o.a<>(new P3.d(uri), new C0024d(this.f1480a, this.f1481b, this.f1482c, uri, i10, i11, hVar, this.f1483d));
    }

    @Override // C3.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return p304x3.b.c(uri);
    }
}
