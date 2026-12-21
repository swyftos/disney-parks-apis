package p134k2;

import Q1.c;
import android.database.Cursor;
import androidx.room.f;
import androidx.room.m;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: SystemIdInfoDao_Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class i implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f47016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.room.b<g> f47017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f47018c;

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
        public void g(S1.f fVar, g gVar) {
            String str = gVar.f47014a;
            if (str == null) {
                fVar.O0(1);
            } else {
                fVar.n0(1, str);
            }
            fVar.w0(2, gVar.f47015b);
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
        this.f47016a = fVar;
        this.f47017b = new a(fVar);
        this.f47018c = new b(fVar);
    }

    @Override // p134k2.h
    public g a(String str) {
        androidx.room.i iVarH = androidx.room.i.h("SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?", 1);
        if (str == null) {
            iVarH.O0(1);
        } else {
            iVarH.n0(1, str);
        }
        this.f47016a.b();
        Cursor cursorB = c.b(this.f47016a, iVarH, false, null);
        try {
            return cursorB.moveToFirst() ? new g(cursorB.getString(Q1.b.c(cursorB, "work_spec_id")), cursorB.getInt(Q1.b.c(cursorB, "system_id"))) : null;
        } finally {
            cursorB.close();
            iVarH.D();
        }
    }

    @Override // p134k2.h
    public void b(g gVar) {
        this.f47016a.b();
        this.f47016a.c();
        try {
            this.f47017b.h(gVar);
            this.f47016a.t();
        } finally {
            this.f47016a.g();
        }
    }

    @Override // p134k2.h
    public List<String> c() {
        androidx.room.i iVarH = androidx.room.i.h("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
        this.f47016a.b();
        Cursor cursorB = c.b(this.f47016a, iVarH, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                arrayList.add(cursorB.getString(0));
            }
            cursorB.close();
            iVarH.D();
            return arrayList;
        } catch (Throwable th) {
            cursorB.close();
            iVarH.D();
            throw th;
        }
    }

    @Override // p134k2.h
    public void d(String str) {
        this.f47016a.b();
        S1.f fVarA = this.f47018c.a();
        if (str == null) {
            fVarA.O0(1);
        } else {
            fVarA.n0(1, str);
        }
        this.f47016a.c();
        try {
            fVarA.u();
            this.f47016a.t();
        } finally {
            this.f47016a.g();
            this.f47018c.f(fVarA);
        }
    }
}
