package p059l2;

import R1.c;
import android.database.Cursor;
import androidx.room.b;
import androidx.room.f;
import androidx.room.i;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: WorkNameDao_Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class l implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f18061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<j> f18062b;

    /* JADX INFO: compiled from: WorkNameDao_Impl.java */
    class a extends b<j> {
        a(f fVar) {
            super(fVar);
        }

        @Override // androidx.room.m
        public String d() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // androidx.room.b
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(T1.f fVar, j jVar) {
            String str = jVar.f18059a;
            if (str == null) {
                fVar.O0(1);
            } else {
                fVar.k0(1, str);
            }
            String str2 = jVar.f18060b;
            if (str2 == null) {
                fVar.O0(2);
            } else {
                fVar.k0(2, str2);
            }
        }
    }

    public l(f fVar) {
        this.f18061a = fVar;
        this.f18062b = new a(fVar);
    }

    @Override // p059l2.k
    public void a(j jVar) {
        this.f18061a.b();
        this.f18061a.c();
        try {
            this.f18062b.h(jVar);
            this.f18061a.t();
        } finally {
            this.f18061a.g();
        }
    }

    @Override // p059l2.k
    public List<String> b(String str) {
        i iVarH = i.h("SELECT name FROM workname WHERE work_spec_id=?", 1);
        if (str == null) {
            iVarH.O0(1);
        } else {
            iVarH.k0(1, str);
        }
        this.f18061a.b();
        Cursor cursorB = c.b(this.f18061a, iVarH, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                arrayList.add(cursorB.getString(0));
            }
            cursorB.close();
            iVarH.E();
            return arrayList;
        } catch (Throwable th) {
            cursorB.close();
            iVarH.E();
            throw th;
        }
    }
}
