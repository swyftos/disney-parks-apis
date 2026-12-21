package T1;

import S1.f;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class a implements S1.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f11261b = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f11262c = new String[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteDatabase f11263a;

    /* JADX INFO: renamed from: T1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FrameworkSQLiteDatabase.java */
    class C0123a implements SQLiteDatabase.CursorFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ S1.e f11264a;

        C0123a(S1.e eVar) {
            this.f11264a = eVar;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.f11264a.a(new d(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    /* JADX INFO: compiled from: FrameworkSQLiteDatabase.java */
    class b implements SQLiteDatabase.CursorFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ S1.e f11266a;

        b(S1.e eVar) {
            this.f11266a = eVar;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.f11266a.a(new d(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    a(SQLiteDatabase sQLiteDatabase) {
        this.f11263a = sQLiteDatabase;
    }

    @Override // S1.b
    public Cursor D0(String str) {
        return S0(new S1.a(str));
    }

    @Override // S1.b
    public void G() {
        this.f11263a.setTransactionSuccessful();
    }

    @Override // S1.b
    public void J(String str, Object[] objArr) throws SQLException {
        this.f11263a.execSQL(str, objArr);
    }

    @Override // S1.b
    public void N() {
        this.f11263a.endTransaction();
    }

    @Override // S1.b
    public boolean P0() {
        return this.f11263a.inTransaction();
    }

    @Override // S1.b
    public Cursor S0(S1.e eVar) {
        return this.f11263a.rawQueryWithFactory(new C0123a(eVar), eVar.c(), f11262c, null);
    }

    boolean a(SQLiteDatabase sQLiteDatabase) {
        return this.f11263a == sQLiteDatabase;
    }

    @Override // S1.b
    public void beginTransaction() {
        this.f11263a.beginTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f11263a.close();
    }

    @Override // S1.b
    public String getPath() {
        return this.f11263a.getPath();
    }

    @Override // S1.b
    public boolean isOpen() {
        return this.f11263a.isOpen();
    }

    @Override // S1.b
    public List<Pair<String, String>> p() {
        return this.f11263a.getAttachedDbs();
    }

    @Override // S1.b
    public f q0(String str) {
        return new e(this.f11263a.compileStatement(str));
    }

    @Override // S1.b
    public void r(String str) throws SQLException {
        this.f11263a.execSQL(str);
    }

    @Override // S1.b
    public Cursor s0(S1.e eVar, CancellationSignal cancellationSignal) {
        return this.f11263a.rawQueryWithFactory(new b(eVar), eVar.c(), f11262c, null, cancellationSignal);
    }
}
