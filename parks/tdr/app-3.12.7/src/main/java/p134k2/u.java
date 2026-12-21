package p134k2;

import Q1.c;
import android.database.Cursor;
import androidx.room.b;
import androidx.room.f;
import androidx.room.i;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: WorkTagDao_Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class u implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f47086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<s> f47087b;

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
        public void g(S1.f fVar, s sVar) {
            String str = sVar.f47084a;
            if (str == null) {
                fVar.O0(1);
            } else {
                fVar.n0(1, str);
            }
            String str2 = sVar.f47085b;
            if (str2 == null) {
                fVar.O0(2);
            } else {
                fVar.n0(2, str2);
            }
        }
    }

    public u(f fVar) {
        this.f47086a = fVar;
        this.f47087b = new a(fVar);
    }

    @Override // p134k2.t
    public List<String> a(String str) {
        i iVarH = i.h("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        if (str == null) {
            iVarH.O0(1);
        } else {
            iVarH.n0(1, str);
        }
        this.f47086a.b();
        Cursor cursorB = c.b(this.f47086a, iVarH, false, null);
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

    @Override // p134k2.t
    public void b(s sVar) {
        this.f47086a.b();
        this.f47086a.c();
        try {
            this.f47087b.h(sVar);
            this.f47086a.t();
        } finally {
            this.f47086a.g();
        }
    }
}
