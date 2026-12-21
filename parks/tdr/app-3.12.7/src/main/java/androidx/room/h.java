package androidx.room;

import android.database.Cursor;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: RoomOpenHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class h extends S1.c.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.room.a f21990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f21991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f21992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f21993e;

    /* JADX INFO: compiled from: RoomOpenHelper.java */
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f21994a;

        public a(int i10) {
            this.f21994a = i10;
        }

        protected abstract void a(S1.b bVar);

        protected abstract void b(S1.b bVar);

        protected abstract void c(S1.b bVar);

        protected abstract void d(S1.b bVar);

        protected abstract void e(S1.b bVar);

        protected abstract void f(S1.b bVar);

        protected abstract b g(S1.b bVar);
    }

    /* JADX INFO: compiled from: RoomOpenHelper.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f21995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f21996b;

        public b(boolean z10, String str) {
            this.f21995a = z10;
            this.f21996b = str;
        }
    }

    public h(androidx.room.a aVar, a aVar2, String str, String str2) {
        super(aVar2.f21994a);
        this.f21990b = aVar;
        this.f21991c = aVar2;
        this.f21992d = str;
        this.f21993e = str2;
    }

    private void h(S1.b bVar) {
        if (!k(bVar)) {
            b bVarG = this.f21991c.g(bVar);
            if (bVarG.f21995a) {
                this.f21991c.e(bVar);
                l(bVar);
                return;
            } else {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + bVarG.f21996b);
            }
        }
        Cursor cursorS0 = bVar.S0(new S1.a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
        try {
            String string = cursorS0.moveToFirst() ? cursorS0.getString(0) : null;
            cursorS0.close();
            if (!this.f21992d.equals(string) && !this.f21993e.equals(string)) {
                throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number.");
            }
        } catch (Throwable th) {
            cursorS0.close();
            throw th;
        }
    }

    private void i(S1.b bVar) {
        bVar.r("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    private static boolean j(S1.b bVar) {
        Cursor cursorD0 = bVar.D0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z10 = false;
            if (cursorD0.moveToFirst() && cursorD0.getInt(0) == 0) {
                z10 = true;
            }
            return z10;
        } finally {
            cursorD0.close();
        }
    }

    private static boolean k(S1.b bVar) {
        Cursor cursorD0 = bVar.D0("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z10 = false;
            if (cursorD0.moveToFirst() && cursorD0.getInt(0) != 0) {
                z10 = true;
            }
            return z10;
        } finally {
            cursorD0.close();
        }
    }

    private void l(S1.b bVar) {
        i(bVar);
        bVar.r(g.a(this.f21992d));
    }

    @Override // S1.c.a
    public void b(S1.b bVar) {
        super.b(bVar);
    }

    @Override // S1.c.a
    public void d(S1.b bVar) {
        boolean zJ = j(bVar);
        this.f21991c.a(bVar);
        if (!zJ) {
            b bVarG = this.f21991c.g(bVar);
            if (!bVarG.f21995a) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + bVarG.f21996b);
            }
        }
        l(bVar);
        this.f21991c.c(bVar);
    }

    @Override // S1.c.a
    public void e(S1.b bVar, int i10, int i11) {
        g(bVar, i10, i11);
    }

    @Override // S1.c.a
    public void f(S1.b bVar) {
        super.f(bVar);
        h(bVar);
        this.f21991c.d(bVar);
        this.f21990b = null;
    }

    @Override // S1.c.a
    public void g(S1.b bVar, int i10, int i11) {
        List<P1.a> listC;
        androidx.room.a aVar = this.f21990b;
        if (aVar == null || (listC = aVar.f21917d.c(i10, i11)) == null) {
            androidx.room.a aVar2 = this.f21990b;
            if (aVar2 != null && !aVar2.a(i10, i11)) {
                this.f21991c.b(bVar);
                this.f21991c.a(bVar);
                return;
            }
            throw new IllegalStateException("A migration from " + i10 + " to " + i11 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        this.f21991c.f(bVar);
        Iterator<P1.a> it = listC.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
        b bVarG = this.f21991c.g(bVar);
        if (bVarG.f21995a) {
            this.f21991c.e(bVar);
            l(bVar);
        } else {
            throw new IllegalStateException("Migration didn't properly handle: " + bVarG.f21996b);
        }
    }
}
