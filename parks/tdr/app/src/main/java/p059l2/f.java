package p059l2;

import R1.c;
import android.database.Cursor;
import androidx.room.b;
import androidx.room.i;

/* JADX INFO: compiled from: PreferenceDao_Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.room.f f18049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<d> f18050b;

    /* JADX INFO: compiled from: PreferenceDao_Impl.java */
    class a extends b<d> {
        a(androidx.room.f fVar) {
            super(fVar);
        }

        @Override // androidx.room.m
        public String d() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }

        @Override // androidx.room.b
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(T1.f fVar, d dVar) {
            String str = dVar.f18047a;
            if (str == null) {
                fVar.O0(1);
            } else {
                fVar.k0(1, str);
            }
            Long l5 = dVar.f18048b;
            if (l5 == null) {
                fVar.O0(2);
            } else {
                fVar.u0(2, l5.longValue());
            }
        }
    }

    public f(androidx.room.f fVar) {
        this.f18049a = fVar;
        this.f18050b = new a(fVar);
    }

    @Override // p059l2.e
    public void a(d dVar) {
        this.f18049a.b();
        this.f18049a.c();
        try {
            this.f18050b.h(dVar);
            this.f18049a.t();
        } finally {
            this.f18049a.g();
        }
    }

    @Override // p059l2.e
    public Long b(String str) {
        i iVarH = i.h("SELECT long_value FROM Preference where `key`=?", 1);
        if (str == null) {
            iVarH.O0(1);
        } else {
            iVarH.k0(1, str);
        }
        this.f18049a.b();
        Long lValueOf = null;
        Cursor cursorB = c.b(this.f18049a, iVarH, false, null);
        try {
            if (cursorB.moveToFirst() && !cursorB.isNull(0)) {
                lValueOf = Long.valueOf(cursorB.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorB.close();
            iVarH.E();
        }
    }
}
