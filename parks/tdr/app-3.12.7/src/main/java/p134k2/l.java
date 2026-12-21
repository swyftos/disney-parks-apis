package p134k2;

import Q1.c;
import android.database.Cursor;
import androidx.room.b;
import androidx.room.f;
import androidx.room.i;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: WorkNameDao_Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class l implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f47023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<j> f47024b;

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
        public void g(S1.f fVar, j jVar) {
            String str = jVar.f47021a;
            if (str == null) {
                fVar.O0(1);
            } else {
                fVar.n0(1, str);
            }
            String str2 = jVar.f47022b;
            if (str2 == null) {
                fVar.O0(2);
            } else {
                fVar.n0(2, str2);
            }
        }
    }

    public l(f fVar) {
        this.f47023a = fVar;
        this.f47024b = new a(fVar);
    }

    @Override // p134k2.k
    public void a(j jVar) {
        this.f47023a.b();
        this.f47023a.c();
        try {
            this.f47024b.h(jVar);
            this.f47023a.t();
        } finally {
            this.f47023a.g();
        }
    }

    @Override // p134k2.k
    public List<String> b(String str) {
        i iVarH = i.h("SELECT name FROM workname WHERE work_spec_id=?", 1);
        if (str == null) {
            iVarH.O0(1);
        } else {
            iVarH.n0(1, str);
        }
        this.f47023a.b();
        Cursor cursorB = c.b(this.f47023a, iVarH, false, null);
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
}
