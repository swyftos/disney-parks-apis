package p059l2;

import R1.c;
import android.database.Cursor;
import androidx.room.b;
import androidx.room.f;
import androidx.room.i;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: WorkTagDao_Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class u implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f18124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<s> f18125b;

    /* JADX INFO: compiled from: WorkTagDao_Impl.java */
    class a extends b<s> {
        a(f fVar) {
            super(fVar);
        }

        @Override // androidx.room.m
        public String d() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // androidx.room.b
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(T1.f fVar, s sVar) {
            String str = sVar.f18122a;
            if (str == null) {
                fVar.O0(1);
            } else {
                fVar.k0(1, str);
            }
            String str2 = sVar.f18123b;
            if (str2 == null) {
                fVar.O0(2);
            } else {
                fVar.k0(2, str2);
            }
        }
    }

    public u(f fVar) {
        this.f18124a = fVar;
        this.f18125b = new a(fVar);
    }

    @Override // p059l2.t
    public void a(s sVar) {
        this.f18124a.b();
        this.f18124a.c();
        try {
            this.f18125b.h(sVar);
            this.f18124a.t();
        } finally {
            this.f18124a.g();
        }
    }

    @Override // p059l2.t
    public List<String> b(String str) {
        i iVarH = i.h("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        if (str == null) {
            iVarH.O0(1);
        } else {
            iVarH.k0(1, str);
        }
        this.f18124a.b();
        Cursor cursorB = c.b(this.f18124a, iVarH, false, null);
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
