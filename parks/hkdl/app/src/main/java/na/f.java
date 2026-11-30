package na;

import android.database.Cursor;
import androidx.coroutines.f0;
import androidx.coroutines.r0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f implements e {
    private final f0 a;
    private final androidx.coroutines.k<Preference> b;

    class a extends androidx.coroutines.k<Preference> {
        a(f0 f0Var) {
            super(f0Var);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.coroutines.k
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(k9.g gVar, Preference preference) {
            gVar.L(1, preference.getKey());
            if (preference.getValue() == null) {
                gVar.p(2);
            } else {
                gVar.d(2, preference.getValue().longValue());
            }
        }

        @Override // androidx.coroutines.v0
        protected String createQuery() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }
    }

    public f(f0 f0Var) {
        this.a = f0Var;
        this.b = new a(f0Var);
    }

    public static List<Class<?>> c() {
        return Collections.EMPTY_LIST;
    }

    @Override // na.e
    public void a(Preference preference) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(preference);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // na.e
    public Long b(String str) {
        r0 r0VarF = r0.f("SELECT long_value FROM Preference where `key`=?", 1);
        r0VarF.L(1, str);
        this.a.assertNotSuspendingTransaction();
        Long lValueOf = null;
        Cursor cursorG = f9.c.g(this.a, r0VarF, false, null);
        try {
            if (cursorG.moveToFirst() && !cursorG.isNull(0)) {
                lValueOf = Long.valueOf(cursorG.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorG.close();
            r0VarF.release();
        }
    }
}
