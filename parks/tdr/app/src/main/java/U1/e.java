package U1;

import T1.f;
import android.database.sqlite.SQLiteStatement;

/* JADX INFO: compiled from: FrameworkSQLiteStatement.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class e extends d implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SQLiteStatement f4487b;

    e(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f4487b = sQLiteStatement;
    }

    @Override // T1.f
    public long f0() {
        return this.f4487b.executeInsert();
    }

    @Override // T1.f
    public int t() {
        return this.f4487b.executeUpdateDelete();
    }
}
