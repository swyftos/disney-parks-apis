package ua;

import android.database.Cursor;
import androidx.coroutines.f0;
import androidx.coroutines.r0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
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
        public void bind(r9.g gVar, Preference preference) {
            gVar.N(1, preference.getKey());
            if (preference.getValue() == null) {
                gVar.h(2);
            } else {
                gVar.f(2, preference.getValue().longValue());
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

    @Override // ua.e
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

    @Override // ua.e
    public Long b(String str) {
        r0 r0VarA = r0.a("SELECT long_value FROM Preference where `key`=?", 1);
        r0VarA.N(1, str);
        this.a.assertNotSuspendingTransaction();
        Long lValueOf = null;
        Cursor cursorH = m9.c.h(this.a, r0VarA, false, null);
        try {
            if (cursorH.moveToFirst() && !cursorH.isNull(0)) {
                lValueOf = Long.valueOf(cursorH.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorH.close();
            r0VarA.release();
        }
    }
}
