package U1;

import T1.f;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.os.CancellationSignal;
import android.util.Pair;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: FrameworkSQLiteDatabase.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class a implements T1.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f4467b = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f4468c = new String[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteDatabase f4469a;

    /* JADX INFO: renamed from: U1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FrameworkSQLiteDatabase.java */
    class C0051a implements SQLiteDatabase.CursorFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ T1.e f4470a;

        C0051a(T1.e eVar) {
            this.f4470a = eVar;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.f4470a.a(new d(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    /* JADX INFO: compiled from: FrameworkSQLiteDatabase.java */
    class b implements SQLiteDatabase.CursorFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ T1.e f4472a;

        b(T1.e eVar) {
            this.f4472a = eVar;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.f4472a.a(new d(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    a(SQLiteDatabase sQLiteDatabase) {
        this.f4469a = sQLiteDatabase;
    }

    @Override // T1.b
    public void C() {
        this.f4469a.setTransactionSuccessful();
    }

    @Override // T1.b
    public Cursor D(T1.e eVar, CancellationSignal cancellationSignal) {
        return this.f4469a.rawQueryWithFactory(new b(eVar), eVar.c(), f4468c, null, cancellationSignal);
    }

    @Override // T1.b
    public void F(String str, Object[] objArr) throws SQLException {
        this.f4469a.execSQL(str, objArr);
    }

    @Override // T1.b
    public void K() {
        this.f4469a.endTransaction();
    }

    @Override // T1.b
    public boolean P0() {
        return this.f4469a.inTransaction();
    }

    boolean a(SQLiteDatabase sQLiteDatabase) {
        return this.f4469a == sQLiteDatabase;
    }

    @Override // T1.b
    public Cursor a0(T1.e eVar) {
        return this.f4469a.rawQueryWithFactory(new C0051a(eVar), eVar.c(), f4468c, null);
    }

    @Override // T1.b
    public void beginTransaction() {
        this.f4469a.beginTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f4469a.close();
    }

    @Override // T1.b
    public String getPath() {
        return this.f4469a.getPath();
    }

    @Override // T1.b
    public boolean isOpen() {
        return this.f4469a.isOpen();
    }

    @Override // T1.b
    public f n0(String str) {
        return new e(this.f4469a.compileStatement(str));
    }

    @Override // T1.b
    public List<Pair<String, String>> o() {
        return this.f4469a.getAttachedDbs();
    }

    @Override // T1.b
    public void q(String str) throws SQLException {
        this.f4469a.execSQL(str);
    }

    @Override // T1.b
    public Cursor z0(String str) {
        return a0(new T1.a(str));
    }
}
