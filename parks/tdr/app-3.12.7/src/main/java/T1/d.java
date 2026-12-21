package T1;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: compiled from: FrameworkSQLiteProgram.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class d implements S1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteProgram f11280a;

    d(SQLiteProgram sQLiteProgram) {
        this.f11280a = sQLiteProgram;
    }

    @Override // S1.d
    public void O0(int i10) {
        this.f11280a.bindNull(i10);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f11280a.close();
    }

    @Override // S1.d
    public void n0(int i10, String str) {
        this.f11280a.bindString(i10, str);
    }

    @Override // S1.d
    public void w0(int i10, long j10) {
        this.f11280a.bindLong(i10, j10);
    }

    @Override // S1.d
    public void x0(int i10, byte[] bArr) {
        this.f11280a.bindBlob(i10, bArr);
    }

    @Override // S1.d
    public void y(int i10, double d10) {
        this.f11280a.bindDouble(i10, d10);
    }
}
