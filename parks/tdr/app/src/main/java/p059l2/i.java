package p059l2;

import R1.c;
import android.database.Cursor;
import androidx.room.f;
import androidx.room.m;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: SystemIdInfoDao_Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class i implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f18054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.room.b<g> f18055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f18056c;

    /* JADX INFO: compiled from: SystemIdInfoDao_Impl.java */
    class a extends androidx.room.b<g> {
        a(f fVar) {
            super(fVar);
        }

        @Override // androidx.room.m
        public String d() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)";
        }

        @Override // androidx.room.b
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(T1.f fVar, g gVar) {
            String str = gVar.f18052a;
            if (str == null) {
                fVar.O0(1);
            } else {
                fVar.k0(1, str);
            }
            fVar.u0(2, gVar.f18053b);
        }
    }

    /* JADX INFO: compiled from: SystemIdInfoDao_Impl.java */
    class b extends m {
        b(f fVar) {
            super(fVar);
        }

        @Override // androidx.room.m
        public String d() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public i(f fVar) {
        this.f18054a = fVar;
        this.f18055b = new a(fVar);
        this.f18056c = new b(fVar);
    }

    @Override // p059l2.h
    public g a(String str) {
        androidx.room.i iVarH = androidx.room.i.h("SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?", 1);
        if (str == null) {
            iVarH.O0(1);
        } else {
            iVarH.k0(1, str);
        }
        this.f18054a.b();
        Cursor cursorB = c.b(this.f18054a, iVarH, false, null);
        try {
            return cursorB.moveToFirst() ? new g(cursorB.getString(R1.b.c(cursorB, "work_spec_id")), cursorB.getInt(R1.b.c(cursorB, "system_id"))) : null;
        } finally {
            cursorB.close();
            iVarH.E();
        }
    }

    @Override // p059l2.h
    public List<String> b() {
        androidx.room.i iVarH = androidx.room.i.h("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
        this.f18054a.b();
        Cursor cursorB = c.b(this.f18054a, iVarH, false, null);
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

    @Override // p059l2.h
    public void c(g gVar) {
        this.f18054a.b();
        this.f18054a.c();
        try {
            this.f18055b.h(gVar);
            this.f18054a.t();
        } finally {
            this.f18054a.g();
        }
    }

    @Override // p059l2.h
    public void d(String str) {
        this.f18054a.b();
        T1.f fVarA = this.f18056c.a();
        if (str == null) {
            fVarA.O0(1);
        } else {
            fVarA.k0(1, str);
        }
        this.f18054a.c();
        try {
            fVarA.t();
            this.f18054a.t();
        } finally {
            this.f18054a.g();
            this.f18056c.f(fVarA);
        }
    }
}
