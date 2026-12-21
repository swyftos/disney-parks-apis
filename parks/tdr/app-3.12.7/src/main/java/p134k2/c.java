package p134k2;

import android.database.Cursor;
import androidx.room.b;
import androidx.room.f;
import androidx.room.i;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DependencyDao_Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f47006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<p134k2.a> f47007b;

    /* JADX INFO: compiled from: DependencyDao_Impl.java */
    class a extends b<p134k2.a> {
        a(f fVar) {
            super(fVar);
        }

        @Override // androidx.room.m
        public String d() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        @Override // androidx.room.b
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(S1.f fVar, p134k2.a aVar) {
            String str = aVar.f47004a;
            if (str == null) {
                fVar.O0(1);
            } else {
                fVar.n0(1, str);
            }
            String str2 = aVar.f47005b;
            if (str2 == null) {
                fVar.O0(2);
            } else {
                fVar.n0(2, str2);
            }
        }
    }

    public c(f fVar) {
        this.f47006a = fVar;
        this.f47007b = new a(fVar);
    }

    @Override // p134k2.b
    public List<String> a(String str) {
        i iVarH = i.h("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            iVarH.O0(1);
        } else {
            iVarH.n0(1, str);
        }
        this.f47006a.b();
        Cursor cursorB = Q1.c.b(this.f47006a, iVarH, false, null);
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

    @Override // p134k2.b
    public boolean b(String str) {
        i iVarH = i.h("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if (str == null) {
            iVarH.O0(1);
        } else {
            iVarH.n0(1, str);
        }
        this.f47006a.b();
        boolean z10 = false;
        Cursor cursorB = Q1.c.b(this.f47006a, iVarH, false, null);
        try {
            if (cursorB.moveToFirst()) {
                z10 = cursorB.getInt(0) != 0;
            }
            return z10;
        } finally {
            cursorB.close();
            iVarH.D();
        }
    }

    @Override // p134k2.b
    public void c(p134k2.a aVar) {
        this.f47006a.b();
        this.f47006a.c();
        try {
            this.f47007b.h(aVar);
            this.f47006a.t();
        } finally {
            this.f47006a.g();
        }
    }

    @Override // p134k2.b
    public boolean d(String str) {
        i iVarH = i.h("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            iVarH.O0(1);
        } else {
            iVarH.n0(1, str);
        }
        this.f47006a.b();
        boolean z10 = false;
        Cursor cursorB = Q1.c.b(this.f47006a, iVarH, false, null);
        try {
            if (cursorB.moveToFirst()) {
                z10 = cursorB.getInt(0) != 0;
            }
            return z10;
        } finally {
            cursorB.close();
            iVarH.D();
        }
    }
}
