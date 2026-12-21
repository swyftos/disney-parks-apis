package p134k2;

import Q1.c;
import android.database.Cursor;
import androidx.room.b;
import androidx.room.i;

/* JADX INFO: compiled from: PreferenceDao_Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.room.f f47011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<d> f47012b;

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
        public void g(S1.f fVar, d dVar) {
            String str = dVar.f47009a;
            if (str == null) {
                fVar.O0(1);
            } else {
                fVar.n0(1, str);
            }
            Long l10 = dVar.f47010b;
            if (l10 == null) {
                fVar.O0(2);
            } else {
                fVar.w0(2, l10.longValue());
            }
        }
    }

    public f(androidx.room.f fVar) {
        this.f47011a = fVar;
        this.f47012b = new a(fVar);
    }

    @Override // p134k2.e
    public void a(d dVar) {
        this.f47011a.b();
        this.f47011a.c();
        try {
            this.f47012b.h(dVar);
            this.f47011a.t();
        } finally {
            this.f47011a.g();
        }
    }

    @Override // p134k2.e
    public Long b(String str) {
        i iVarH = i.h("SELECT long_value FROM Preference where `key`=?", 1);
        if (str == null) {
            iVarH.O0(1);
        } else {
            iVarH.n0(1, str);
        }
        this.f47011a.b();
        Long lValueOf = null;
        Cursor cursorB = c.b(this.f47011a, iVarH, false, null);
        try {
            if (cursorB.moveToFirst() && !cursorB.isNull(0)) {
                lValueOf = Long.valueOf(cursorB.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorB.close();
            iVarH.D();
        }
    }
}
