package y7;

import e7.m0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class t {
    private static final com.google.common.base.t d = com.google.common.base.t.e(':');
    private static final com.google.common.base.t e = com.google.common.base.t.e('*');
    private final List<a> a = new ArrayList();
    private int b = 0;
    private int c;

    private static final class a {
        public final int a;
        public final long b;
        public final int c;

        public a(int i, long j, int i2) {
            this.a = i;
            this.b = j;
            this.c = i2;
        }
    }

    private void a(e7.r rVar, m0 m0Var) throws IOException {
        e0 e0Var = new e0(8);
        rVar.readFully(e0Var.f(), 0, 8);
        this.c = e0Var.D() + 8;
        if (e0Var.z() != 1397048916) {
            m0Var.a = 0L;
        } else {
            m0Var.a = rVar.getPosition() - ((long) (this.c - 12));
            this.b = 2;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static int b(String str) throws x5.w {
        str.getClass();
        switch (str) {
            case "SlowMotion_Data":
                return 2192;
            case "Super_SlowMotion_Edit_Data":
                return 2819;
            case "Super_SlowMotion_Data":
                return 2816;
            case "Super_SlowMotion_Deflickering_On":
                return 2820;
            case "Super_SlowMotion_BGM":
                return 2817;
            default:
                throw x5.w.a("Invalid SEF name", (Throwable) null);
        }
    }

    private void d(e7.r rVar, m0 m0Var) throws IOException {
        long length = rVar.getLength();
        int i = this.c - 20;
        e0 e0Var = new e0(i);
        rVar.readFully(e0Var.f(), 0, i);
        for (int i2 = 0; i2 < i / 12; i2++) {
            e0Var.g0(2);
            short sF = e0Var.F();
            if (sF == 2192 || sF == 2816 || sF == 2817 || sF == 2819 || sF == 2820) {
                this.a.add(new a(sF, (length - ((long) this.c)) - ((long) e0Var.D()), e0Var.D()));
            } else {
                e0Var.g0(8);
            }
        }
        if (this.a.isEmpty()) {
            m0Var.a = 0L;
        } else {
            this.b = 3;
            m0Var.a = this.a.get(0).b;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void e(e7.r rVar, List<x5.u.a> list) throws x5.w, IOException {
        long position = rVar.getPosition();
        int length = (int) ((rVar.getLength() - rVar.getPosition()) - ((long) this.c));
        e0 e0Var = new e0(length);
        rVar.readFully(e0Var.f(), 0, length);
        for (int i = 0; i < this.a.size(); i++) {
            a aVar = this.a.get(i);
            e0Var.f0((int) (aVar.b - position));
            e0Var.g0(4);
            int iD = e0Var.D();
            int iB = b(e0Var.N(iD));
            int i2 = aVar.c - (iD + 8);
            if (iB == 2192) {
                list.add(f(e0Var, i2));
            } else if (iB != 2816 && iB != 2817 && iB != 2819 && iB != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static t7.c f(e0 e0Var, int i) throws x5.w {
        ArrayList arrayList = new ArrayList();
        List listI = e.i(e0Var.N(i));
        for (int i2 = 0; i2 < listI.size(); i2++) {
            List listI2 = d.i((CharSequence) listI.get(i2));
            if (listI2.size() != 3) {
                throw x5.w.a((String) null, (Throwable) null);
            }
            try {
                arrayList.add(new t7.c.a(Long.parseLong((String) listI2.get(0)), Long.parseLong((String) listI2.get(1)), 1 << (Integer.parseInt((String) listI2.get(2)) - 1)));
            } catch (NumberFormatException e2) {
                throw x5.w.a((String) null, e2);
            }
        }
        return new t7.c(arrayList);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    public int c(e7.r rVar, m0 m0Var, List<x5.u.a> list) throws x5.w, IOException {
        int i = this.b;
        long j = 0;
        if (i == 0) {
            long length = rVar.getLength();
            if (length != -1 && length >= 8) {
                j = length - 8;
            }
            m0Var.a = j;
            this.b = 1;
        } else if (i == 1) {
            a(rVar, m0Var);
        } else if (i == 2) {
            d(rVar, m0Var);
        } else {
            if (i != 3) {
                throw new IllegalStateException();
            }
            e(rVar, list);
            m0Var.a = 0L;
        }
        return 1;
    }

    public void g() {
        this.a.clear();
        this.b = 0;
    }
}
