package U1;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.io.File;

/* JADX INFO: compiled from: FrameworkSQLiteOpenHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class b implements T1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final T1.c.a f4476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f4477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f4478e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f4479f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f4480g;

    /* JADX INFO: compiled from: FrameworkSQLiteOpenHelper.java */
    static class a extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final U1.a[] f4481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final T1.c.a f4482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f4483c;

        /* JADX INFO: renamed from: U1.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FrameworkSQLiteOpenHelper.java */
        class C0052a implements DatabaseErrorHandler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ T1.c.a f4484a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ U1.a[] f4485b;

            C0052a(T1.c.a aVar, U1.a[] aVarArr) {
                this.f4484a = aVar;
                this.f4485b = aVarArr;
            }

            @Override // android.database.DatabaseErrorHandler
            public void onCorruption(SQLiteDatabase sQLiteDatabase) {
                this.f4484a.c(a.c(this.f4485b, sQLiteDatabase));
            }
        }

        a(Context context, String str, U1.a[] aVarArr, T1.c.a aVar) {
            super(context, str, null, aVar.f4288a, new C0052a(aVar, aVarArr));
            this.f4482b = aVar;
            this.f4481a = aVarArr;
        }

        static U1.a c(U1.a[] aVarArr, SQLiteDatabase sQLiteDatabase) {
            U1.a aVar = aVarArr[0];
            if (aVar == null || !aVar.a(sQLiteDatabase)) {
                aVarArr[0] = new U1.a(sQLiteDatabase);
            }
            return aVarArr[0];
        }

        U1.a a(SQLiteDatabase sQLiteDatabase) {
            return c(this.f4481a, sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public synchronized void close() {
            super.close();
            this.f4481a[0] = null;
        }

        synchronized T1.b h() {
            this.f4483c = false;
            SQLiteDatabase writableDatabase = super.getWritableDatabase();
            if (!this.f4483c) {
                return a(writableDatabase);
            }
            close();
            return h();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            this.f4482b.b(a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            this.f4482b.d(a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i5, int i6) {
            this.f4483c = true;
            this.f4482b.e(a(sQLiteDatabase), i5, i6);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            if (this.f4483c) {
                return;
            }
            this.f4482b.f(a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i5, int i6) {
            this.f4483c = true;
            this.f4482b.g(a(sQLiteDatabase), i5, i6);
        }
    }

    b(Context context, String str, T1.c.a aVar, boolean z4) {
        this.f4474a = context;
        this.f4475b = str;
        this.f4476c = aVar;
        this.f4477d = z4;
    }

    private a a() {
        a aVar;
        synchronized (this.f4478e) {
            try {
                if (this.f4479f == null) {
                    U1.a[] aVarArr = new U1.a[1];
                    if (this.f4475b == null || !this.f4477d) {
                        this.f4479f = new a(this.f4474a, this.f4475b, aVarArr, this.f4476c);
                    } else {
                        this.f4479f = new a(this.f4474a, new File(this.f4474a.getNoBackupFilesDir(), this.f4475b).getAbsolutePath(), aVarArr, this.f4476c);
                    }
                    this.f4479f.setWriteAheadLoggingEnabled(this.f4480g);
                }
                aVar = this.f4479f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    @Override // T1.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a().close();
    }

    @Override // T1.c
    public String getDatabaseName() {
        return this.f4475b;
    }

    @Override // T1.c
    public void setWriteAheadLoggingEnabled(boolean z4) {
        synchronized (this.f4478e) {
            try {
                a aVar = this.f4479f;
                if (aVar != null) {
                    aVar.setWriteAheadLoggingEnabled(z4);
                }
                this.f4480g = z4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // T1.c
    public T1.b x0() {
        return a().h();
    }
}
