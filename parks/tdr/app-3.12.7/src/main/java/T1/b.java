package T1;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.io.File;

/* JADX INFO: compiled from: FrameworkSQLiteOpenHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class b implements S1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f11268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final S1.c.a f11270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f11271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f11272e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f11273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f11274g;

    /* JADX INFO: compiled from: FrameworkSQLiteOpenHelper.java */
    static class a extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final T1.a[] f11275a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final S1.c.a f11276b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f11277c;

        /* JADX INFO: renamed from: T1.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FrameworkSQLiteOpenHelper.java */
        class C0124a implements DatabaseErrorHandler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ S1.c.a f11278a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ T1.a[] f11279b;

            C0124a(S1.c.a aVar, T1.a[] aVarArr) {
                this.f11278a = aVar;
                this.f11279b = aVarArr;
            }

            @Override // android.database.DatabaseErrorHandler
            public void onCorruption(SQLiteDatabase sQLiteDatabase) {
                this.f11278a.c(a.c(this.f11279b, sQLiteDatabase));
            }
        }

        a(Context context, String str, T1.a[] aVarArr, S1.c.a aVar) {
            super(context, str, null, aVar.f11043a, new C0124a(aVar, aVarArr));
            this.f11276b = aVar;
            this.f11275a = aVarArr;
        }

        static T1.a c(T1.a[] aVarArr, SQLiteDatabase sQLiteDatabase) {
            T1.a aVar = aVarArr[0];
            if (aVar == null || !aVar.a(sQLiteDatabase)) {
                aVarArr[0] = new T1.a(sQLiteDatabase);
            }
            return aVarArr[0];
        }

        T1.a a(SQLiteDatabase sQLiteDatabase) {
            return c(this.f11275a, sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public synchronized void close() {
            super.close();
            this.f11275a[0] = null;
        }

        synchronized S1.b h() {
            this.f11277c = false;
            SQLiteDatabase writableDatabase = super.getWritableDatabase();
            if (!this.f11277c) {
                return a(writableDatabase);
            }
            close();
            return h();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            this.f11276b.b(a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            this.f11276b.d(a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
            this.f11277c = true;
            this.f11276b.e(a(sQLiteDatabase), i10, i11);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            if (this.f11277c) {
                return;
            }
            this.f11276b.f(a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
            this.f11277c = true;
            this.f11276b.g(a(sQLiteDatabase), i10, i11);
        }
    }

    b(Context context, String str, S1.c.a aVar, boolean z10) {
        this.f11268a = context;
        this.f11269b = str;
        this.f11270c = aVar;
        this.f11271d = z10;
    }

    private a a() {
        a aVar;
        synchronized (this.f11272e) {
            try {
                if (this.f11273f == null) {
                    T1.a[] aVarArr = new T1.a[1];
                    if (this.f11269b == null || !this.f11271d) {
                        this.f11273f = new a(this.f11268a, this.f11269b, aVarArr, this.f11270c);
                    } else {
                        this.f11273f = new a(this.f11268a, new File(this.f11268a.getNoBackupFilesDir(), this.f11269b).getAbsolutePath(), aVarArr, this.f11270c);
                    }
                    this.f11273f.setWriteAheadLoggingEnabled(this.f11274g);
                }
                aVar = this.f11273f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    @Override // S1.c
    public S1.b B0() {
        return a().h();
    }

    @Override // S1.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a().close();
    }

    @Override // S1.c
    public String getDatabaseName() {
        return this.f11269b;
    }

    @Override // S1.c
    public void setWriteAheadLoggingEnabled(boolean z10) {
        synchronized (this.f11272e) {
            try {
                a aVar = this.f11273f;
                if (aVar != null) {
                    aVar.setWriteAheadLoggingEnabled(z10);
                }
                this.f11274g = z10;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
