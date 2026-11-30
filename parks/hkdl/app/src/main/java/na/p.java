package na;

import android.database.Cursor;
import androidx.coroutines.f0;
import androidx.coroutines.r0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class p implements o {
    private final f0 a;
    private final androidx.coroutines.k<n> b;

    class a extends androidx.coroutines.k<n> {
        a(f0 f0Var) {
            super(f0Var);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.coroutines.k
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(k9.g gVar, n nVar) {
            gVar.L(1, nVar.getCom.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String());
            gVar.L(2, nVar.getWorkSpecId());
        }

        @Override // androidx.coroutines.v0
        protected String createQuery() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }
    }

    public p(f0 f0Var) {
        this.a = f0Var;
        this.b = new a(f0Var);
    }

    public static List<Class<?>> c() {
        return Collections.EMPTY_LIST;
    }

    @Override // na.o
    public List<String> a(String str) {
        r0 r0VarF = r0.f("SELECT name FROM workname WHERE work_spec_id=?", 1);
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

    @Override // na.o
    public void b(n nVar) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(nVar);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }
}
