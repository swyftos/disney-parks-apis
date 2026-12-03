package p059l2;

import android.database.Cursor;
import androidx.room.b;
import androidx.room.f;
import androidx.room.i;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DependencyDao_Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f18044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<p059l2.a> f18045b;

    /* JADX INFO: compiled from: DependencyDao_Impl.java */
    class a extends b<p059l2.a> {
        a(f fVar) {
            super(fVar);
        }

        @Override // androidx.room.m
        public String d() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        @Override // androidx.room.b
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(T1.f fVar, p059l2.a aVar) {
            String str = aVar.f18042a;
            if (str == null) {
                fVar.O0(1);
            } else {
                fVar.k0(1, str);
            }
            String str2 = aVar.f18043b;
            if (str2 == null) {
                fVar.O0(2);
            } else {
                fVar.k0(2, str2);
            }
        }
    }

    public c(f fVar) {
        this.f18044a = fVar;
        this.f18045b = new a(fVar);
    }

    @Override // p059l2.b
    public List<String> a(String str) {
        i iVarH = i.h("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            iVarH.O0(1);
        } else {
            iVarH.k0(1, str);
        }
        this.f18044a.b();
        Cursor cursorB = R1.c.b(this.f18044a, iVarH, false, null);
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

    @Override // p059l2.b
    public boolean b(String str) {
        i iVarH = i.h("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if (str == null) {
            iVarH.O0(1);
        } else {
            iVarH.k0(1, str);
        }
        this.f18044a.b();
        boolean z4 = false;
        Cursor cursorB = R1.c.b(this.f18044a, iVarH, false, null);
        try {
            if (cursorB.moveToFirst()) {
                z4 = cursorB.getInt(0) != 0;
            }
            return z4;
        } finally {
            cursorB.close();
            iVarH.E();
        }
    }

    @Override // p059l2.b
    public void c(p059l2.a aVar) {
        this.f18044a.b();
        this.f18044a.c();
        try {
            this.f18045b.h(aVar);
            this.f18044a.t();
        } finally {
            this.f18044a.g();
        }
    }

    @Override // p059l2.b
    public boolean d(String str) {
        i iVarH = i.h("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            iVarH.O0(1);
        } else {
            iVarH.k0(1, str);
        }
        this.f18044a.b();
        boolean z4 = false;
        Cursor cursorB = R1.c.b(this.f18044a, iVarH, false, null);
        try {
            if (cursorB.moveToFirst()) {
                z4 = cursorB.getInt(0) != 0;
            }
            return z4;
        } finally {
            cursorB.close();
            iVarH.E();
        }
    }
}
