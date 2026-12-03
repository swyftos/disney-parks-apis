package androidx.room;

import android.database.Cursor;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: RoomOpenHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class h extends T1.c.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.room.a f12638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f12639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f12640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f12641e;

    /* JADX INFO: compiled from: RoomOpenHelper.java */
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12642a;

        public a(int i5) {
            this.f12642a = i5;
        }

        protected abstract void a(T1.b bVar);

        protected abstract void b(T1.b bVar);

        protected abstract void c(T1.b bVar);

        protected abstract void d(T1.b bVar);

        protected abstract void e(T1.b bVar);

        protected abstract void f(T1.b bVar);

        protected abstract b g(T1.b bVar);
    }

    /* JADX INFO: compiled from: RoomOpenHelper.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f12643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f12644b;

        public b(boolean z4, String str) {
            this.f12643a = z4;
            this.f12644b = str;
        }
    }

    public h(androidx.room.a aVar, a aVar2, String str, String str2) {
        super(aVar2.f12642a);
        this.f12638b = aVar;
        this.f12639c = aVar2;
        this.f12640d = str;
        this.f12641e = str2;
    }

    private void h(T1.b bVar) {
        if (!k(bVar)) {
            b bVarG = this.f12639c.g(bVar);
            if (bVarG.f12643a) {
                this.f12639c.e(bVar);
                l(bVar);
                return;
            } else {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + bVarG.f12644b);
            }
        }
        Cursor cursorA0 = bVar.a0(new T1.a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
        try {
            String string = cursorA0.moveToFirst() ? cursorA0.getString(0) : null;
            cursorA0.close();
            if (!this.f12640d.equals(string) && !this.f12641e.equals(string)) {
                throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number.");
            }
        } catch (Throwable th) {
            cursorA0.close();
            throw th;
        }
    }

    private void i(T1.b bVar) {
        bVar.q("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    private static boolean j(T1.b bVar) {
        Cursor cursorZ0 = bVar.z0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z4 = false;
            if (cursorZ0.moveToFirst() && cursorZ0.getInt(0) == 0) {
                z4 = true;
            }
            return z4;
        } finally {
            cursorZ0.close();
        }
    }

    private static boolean k(T1.b bVar) {
        Cursor cursorZ0 = bVar.z0("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z4 = false;
            if (cursorZ0.moveToFirst() && cursorZ0.getInt(0) != 0) {
                z4 = true;
            }
            return z4;
        } finally {
            cursorZ0.close();
        }
    }

    private void l(T1.b bVar) {
        i(bVar);
        bVar.q(g.a(this.f12640d));
    }

    @Override // T1.c.a
    public void b(T1.b bVar) {
        super.b(bVar);
    }

    @Override // T1.c.a
    public void d(T1.b bVar) {
        boolean zJ = j(bVar);
        this.f12639c.a(bVar);
        if (!zJ) {
            b bVarG = this.f12639c.g(bVar);
            if (!bVarG.f12643a) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + bVarG.f12644b);
            }
        }
        l(bVar);
        this.f12639c.c(bVar);
    }

    @Override // T1.c.a
    public void e(T1.b bVar, int i5, int i6) {
        g(bVar, i5, i6);
    }

    @Override // T1.c.a
    public void f(T1.b bVar) {
        super.f(bVar);
        h(bVar);
        this.f12639c.d(bVar);
        this.f12638b = null;
    }

    @Override // T1.c.a
    public void g(T1.b bVar, int i5, int i6) {
        List<Q1.a> listC;
        androidx.room.a aVar = this.f12638b;
        if (aVar == null || (listC = aVar.f12565d.c(i5, i6)) == null) {
            androidx.room.a aVar2 = this.f12638b;
            if (aVar2 != null && !aVar2.a(i5, i6)) {
                this.f12639c.b(bVar);
                this.f12639c.a(bVar);
                return;
            }
            throw new IllegalStateException("A migration from " + i5 + " to " + i6 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        this.f12639c.f(bVar);
        Iterator<Q1.a> it = listC.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
        b bVarG = this.f12639c.g(bVar);
        if (bVarG.f12643a) {
            this.f12639c.e(bVar);
            l(bVar);
        } else {
            throw new IllegalStateException("Migration didn't properly handle: " + bVarG.f12644b);
        }
    }
}
