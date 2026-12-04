package U1;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: compiled from: FrameworkSQLiteProgram.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class d implements T1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteProgram f4486a;

    d(SQLiteProgram sQLiteProgram) {
        this.f4486a = sQLiteProgram;
    }

    @Override // T1.d
    public void O0(int i5) {
        this.f4486a.bindNull(i5);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f4486a.close();
    }

    @Override // T1.d
    public void k0(int i5, String str) {
        this.f4486a.bindString(i5, str);
    }

    @Override // T1.d
    public void u0(int i5, long j5) {
        this.f4486a.bindLong(i5, j5);
    }

    @Override // T1.d
    public void v0(int i5, byte[] bArr) {
        this.f4486a.bindBlob(i5, bArr);
    }

    @Override // T1.d
    public void w(int i5, double d5) {
        this.f4486a.bindDouble(i5, d5);
    }
}
