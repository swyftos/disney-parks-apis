package d8;

import h6.c0;
import j7.m0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
final class t {
    private static final com.google.common.base.w d = com.google.common.base.w.e(':');
    private static final com.google.common.base.w e = com.google.common.base.w.e('*');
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

    private void a(j7.r rVar, m0 m0Var) throws IOException {
        c0 c0Var = new c0(8);
        rVar.readFully(c0Var.f(), 0, 8);
        this.c = c0Var.D() + 8;
        if (c0Var.z() != 1397048916) {
            m0Var.a = 0L;
        } else {
            m0Var.a = rVar.getPosition() - ((long) (this.c - 12));
            this.b = 2;
        }
    }

    private static int b(String str) throws e6.w {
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
                throw e6.w.a("Invalid SEF name", null);
        }
    }

    private void d(j7.r rVar, m0 m0Var) throws IOException {
        long length = rVar.getLength();
        int i = this.c - 20;
        c0 c0Var = new c0(i);
        rVar.readFully(c0Var.f(), 0, i);
        for (int i2 = 0; i2 < i / 12; i2++) {
            c0Var.g0(2);
            short sF = c0Var.F();
            if (sF == 2192 || sF == 2816 || sF == 2817 || sF == 2819 || sF == 2820) {
                this.a.add(new a(sF, (length - ((long) this.c)) - ((long) c0Var.D()), c0Var.D()));
            } else {
                c0Var.g0(8);
            }
        }
        if (this.a.isEmpty()) {
            m0Var.a = 0L;
        } else {
            this.b = 3;
            m0Var.a = this.a.get(0).b;
        }
    }

    private void e(j7.r rVar, List<e6.u.a> list) throws IOException {
        long position = rVar.getPosition();
        int length = (int) ((rVar.getLength() - rVar.getPosition()) - ((long) this.c));
        c0 c0Var = new c0(length);
        rVar.readFully(c0Var.f(), 0, length);
        for (int i = 0; i < this.a.size(); i++) {
            a aVar = this.a.get(i);
            c0Var.f0((int) (aVar.b - position));
            c0Var.g0(4);
            int iD = c0Var.D();
            int iB = b(c0Var.N(iD));
            int i2 = aVar.c - (iD + 8);
            if (iB == 2192) {
                list.add(f(c0Var, i2));
            } else if (iB != 2816 && iB != 2817 && iB != 2819 && iB != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    private static y7.c f(c0 c0Var, int i) throws e6.w {
        ArrayList arrayList = new ArrayList();
        List listI = e.i(c0Var.N(i));
        for (int i2 = 0; i2 < listI.size(); i2++) {
            List listI2 = d.i((CharSequence) listI.get(i2));
            if (listI2.size() != 3) {
                throw e6.w.a(null, null);
            }
            try {
                arrayList.add(new y7.c.a(Long.parseLong((String) listI2.get(0)), Long.parseLong((String) listI2.get(1)), 1 << (Integer.parseInt((String) listI2.get(2)) - 1)));
            } catch (NumberFormatException e2) {
                throw e6.w.a(null, e2);
            }
        }
        return new y7.c(arrayList);
    }

    public int c(j7.r rVar, m0 m0Var, List<e6.u.a> list) throws IOException {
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
