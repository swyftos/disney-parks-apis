package T1;

import S1.f;
import android.database.sqlite.SQLiteStatement;

/* JADX INFO: compiled from: FrameworkSQLiteStatement.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class e extends d implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SQLiteStatement f11281b;

    e(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f11281b = sQLiteStatement;
    }

    @Override // S1.f
    public long i0() {
        return this.f11281b.executeInsert();
    }

    @Override // S1.f
    public int u() {
        return this.f11281b.executeUpdateDelete();
    }
}
