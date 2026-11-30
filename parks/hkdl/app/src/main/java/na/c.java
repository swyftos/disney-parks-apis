package na;

import android.database.Cursor;
import androidx.coroutines.f0;
import androidx.coroutines.r0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c implements b {
    private final f0 a;
    private final androidx.coroutines.k<na.a> b;

    class a extends androidx.coroutines.k<na.a> {
        a(f0 f0Var) {
            super(f0Var);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.coroutines.k
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(k9.g gVar, na.a aVar) {
            gVar.L(1, aVar.getWorkSpecId());
            gVar.L(2, aVar.getPrerequisiteId());
        }

        @Override // androidx.coroutines.v0
        protected String createQuery() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }
    }

    public c(f0 f0Var) {
        this.a = f0Var;
        this.b = new a(f0Var);
    }

    public static List<Class<?>> e() {
        return Collections.EMPTY_LIST;
    }

    @Override // na.b
    public List<String> a(String str) {
        r0 r0VarF = r0.f("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        r0VarF.L(1, str);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorG = f9.c.g(this.a, r0VarF, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorG.getCount());
            while (cursorG.moveToNext()) {
                arrayList.add(cursorG.getString(0));
            }
            cursorG.close();
            r0VarF.release();
            return arrayList;
        } catch (Throwable th2) {
            cursorG.close();
            r0VarF.release();
            throw th2;
        }
    }

    @Override // na.b
    public boolean b(String str) {
        r0 r0VarF = r0.f("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        r0VarF.L(1, str);
        this.a.assertNotSuspendingTransaction();
        boolean z = false;
        Cursor cursorG = f9.c.g(this.a, r0VarF, false, null);
        try {
            if (cursorG.moveToFirst()) {
                z = cursorG.getInt(0) != 0;
            }
            return z;
        } finally {
            cursorG.close();
            r0VarF.release();
        }
    }

    @Override // na.b
    public void c(na.a aVar) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(aVar);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // na.b
    public boolean d(String str) {
        r0 r0VarF = r0.f("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        r0VarF.L(1, str);
        this.a.assertNotSuspendingTransaction();
        boolean z = false;
        Cursor cursorG = f9.c.g(this.a, r0VarF, false, null);
        try {
            if (cursorG.moveToFirst()) {
                z = cursorG.getInt(0) != 0;
            }
            return z;
        } finally {
            cursorG.close();
            r0VarF.release();
        }
    }
}
