package net.zetetic.database.sqlcipher;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class SupportHelper implements k9.d {
    private SQLiteOpenHelper a;

    public SupportHelper(k9.d.b bVar, byte[] bArr, SQLiteDatabaseHook sQLiteDatabaseHook, boolean z) {
        this(bVar, bArr, sQLiteDatabaseHook, z, 0);
    }

    public void close() {
        this.a.close();
    }

    public String getDatabaseName() {
        return this.a.getDatabaseName();
    }

    public k9.c getReadableDatabase() {
        return this.a.getReadableDatabase();
    }

    public k9.c getWritableDatabase() {
        return this.a.getWritableDatabase();
    }

    public void setWriteAheadLoggingEnabled(boolean z) {
        this.a.setWriteAheadLoggingEnabled(z);
    }

    public SupportHelper(final k9.d.b bVar, byte[] bArr, SQLiteDatabaseHook sQLiteDatabaseHook, boolean z, int i) {
        this.a = new SQLiteOpenHelper(bVar.a, bVar.b, bArr, null, bVar.c.a, i, null, sQLiteDatabaseHook, z) { // from class: net.zetetic.database.sqlcipher.SupportHelper.1
            @Override // net.zetetic.database.sqlcipher.SQLiteOpenHelper
            public void A(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
                bVar.c.g(sQLiteDatabase, i2, i3);
            }

            @Override // net.zetetic.database.sqlcipher.SQLiteOpenHelper
            public void l(SQLiteDatabase sQLiteDatabase) {
                bVar.c.b(sQLiteDatabase);
            }

            @Override // net.zetetic.database.sqlcipher.SQLiteOpenHelper
            public void q(SQLiteDatabase sQLiteDatabase) {
                bVar.c.d(sQLiteDatabase);
            }

            @Override // net.zetetic.database.sqlcipher.SQLiteOpenHelper
            public void s(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
                bVar.c.e(sQLiteDatabase, i2, i3);
            }

            @Override // net.zetetic.database.sqlcipher.SQLiteOpenHelper
            public void y(SQLiteDatabase sQLiteDatabase) {
                bVar.c.f(sQLiteDatabase);
            }
        };
    }
}
