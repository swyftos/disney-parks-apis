package net.zetetic.database.sqlcipher;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class SupportHelper implements r9.d {
    private SQLiteOpenHelper a;

    public SupportHelper(r9.d.b bVar, byte[] bArr, SQLiteDatabaseHook sQLiteDatabaseHook, boolean z) {
        this(bVar, bArr, sQLiteDatabaseHook, z, 0);
    }

    public void close() {
        this.a.close();
    }

    public String getDatabaseName() {
        return this.a.getDatabaseName();
    }

    public r9.c getReadableDatabase() {
        return this.a.getReadableDatabase();
    }

    public r9.c getWritableDatabase() {
        return this.a.getWritableDatabase();
    }

    public void setWriteAheadLoggingEnabled(boolean z) {
        this.a.setWriteAheadLoggingEnabled(z);
    }

    public SupportHelper(final r9.d.b bVar, byte[] bArr, SQLiteDatabaseHook sQLiteDatabaseHook, boolean z, int i) {
        this.a = new SQLiteOpenHelper(bVar.a, bVar.b, bArr, null, bVar.c.a, i, null, sQLiteDatabaseHook, z) { // from class: net.zetetic.database.sqlcipher.SupportHelper.1
            @Override // net.zetetic.database.sqlcipher.SQLiteOpenHelper
            public void D(SQLiteDatabase sQLiteDatabase) {
                bVar.c.d(sQLiteDatabase);
            }

            @Override // net.zetetic.database.sqlcipher.SQLiteOpenHelper
            public void H(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
                bVar.c.e(sQLiteDatabase, i2, i3);
            }

            @Override // net.zetetic.database.sqlcipher.SQLiteOpenHelper
            public void K(SQLiteDatabase sQLiteDatabase) {
                bVar.c.f(sQLiteDatabase);
            }

            @Override // net.zetetic.database.sqlcipher.SQLiteOpenHelper
            public void O(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
                bVar.c.g(sQLiteDatabase, i2, i3);
            }

            @Override // net.zetetic.database.sqlcipher.SQLiteOpenHelper
            public void w(SQLiteDatabase sQLiteDatabase) {
                bVar.c.b(sQLiteDatabase);
            }
        };
    }
}
