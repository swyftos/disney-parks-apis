package p119y1;

import K0.x;
import N0.v;
import androidx.media3.common.ParserException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p023e1.I;
import p023e1.InterfaceC1162q;
import p096t1.b;

/* JADX INFO: compiled from: SefReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final u5.p f21624d = u5.p.d(':');

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final u5.p f21625e = u5.p.d('*');

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a> f21626a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f21627b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21628c;

    /* JADX INFO: compiled from: SefReader.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f21629a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f21630b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f21631c;

        public a(int i5, long j5, int i6) {
            this.f21629a = i5;
            this.f21630b = j5;
            this.f21631c = i6;
        }
    }

    private void a(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        v vVar = new v(8);
        interfaceC1162q.readFully(vVar.e(), 0, 8);
        this.f21628c = vVar.u() + 8;
        if (vVar.q() != 1397048916) {
            i5.f16994a = 0L;
        } else {
            i5.f16994a = interfaceC1162q.getPosition() - ((long) (this.f21628c - 12));
            this.f21627b = 2;
        }
    }

    private static int b(String str) throws ParserException {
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
                throw ParserException.a("Invalid SEF name", null);
        }
    }

    private void d(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        long jB = interfaceC1162q.b();
        int i6 = this.f21628c - 20;
        v vVar = new v(i6);
        interfaceC1162q.readFully(vVar.e(), 0, i6);
        for (int i7 = 0; i7 < i6 / 12; i7++) {
            vVar.V(2);
            short sW = vVar.w();
            if (sW == 2192 || sW == 2816 || sW == 2817 || sW == 2819 || sW == 2820) {
                this.f21626a.add(new a(sW, (jB - ((long) this.f21628c)) - ((long) vVar.u()), vVar.u()));
            } else {
                vVar.V(8);
            }
        }
        if (this.f21626a.isEmpty()) {
            i5.f16994a = 0L;
        } else {
            this.f21627b = 3;
            i5.f16994a = this.f21626a.get(0).f21630b;
        }
    }

    private void e(InterfaceC1162q interfaceC1162q, List<x.b> list) throws IOException {
        long position = interfaceC1162q.getPosition();
        int iB = (int) ((interfaceC1162q.b() - interfaceC1162q.getPosition()) - ((long) this.f21628c));
        v vVar = new v(iB);
        interfaceC1162q.readFully(vVar.e(), 0, iB);
        for (int i5 = 0; i5 < this.f21626a.size(); i5++) {
            a aVar = this.f21626a.get(i5);
            vVar.U((int) (aVar.f21630b - position));
            vVar.V(4);
            int iU = vVar.u();
            int iB2 = b(vVar.E(iU));
            int i6 = aVar.f21631c - (iU + 8);
            if (iB2 == 2192) {
                list.add(f(vVar, i6));
            } else if (iB2 != 2816 && iB2 != 2817 && iB2 != 2819 && iB2 != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    private static b f(v vVar, int i5) throws ParserException {
        ArrayList arrayList = new ArrayList();
        List listF = f21625e.f(vVar.E(i5));
        for (int i6 = 0; i6 < listF.size(); i6++) {
            List listF2 = f21624d.f((CharSequence) listF.get(i6));
            if (listF2.size() != 3) {
                throw ParserException.a(null, null);
            }
            try {
                arrayList.add(new b.C0210b(Long.parseLong((String) listF2.get(0)), Long.parseLong((String) listF2.get(1)), 1 << (Integer.parseInt((String) listF2.get(2)) - 1)));
            } catch (NumberFormatException e5) {
                throw ParserException.a(null, e5);
            }
        }
        return new b(arrayList);
    }

    public int c(InterfaceC1162q interfaceC1162q, I i5, List<x.b> list) throws IOException {
        int i6 = this.f21627b;
        long j5 = 0;
        if (i6 == 0) {
            long jB = interfaceC1162q.b();
            if (jB != -1 && jB >= 8) {
                j5 = jB - 8;
            }
            i5.f16994a = j5;
            this.f21627b = 1;
        } else if (i6 == 1) {
            a(interfaceC1162q, i5);
        } else if (i6 == 2) {
            d(interfaceC1162q, i5);
        } else {
            if (i6 != 3) {
                throw new IllegalStateException();
            }
            e(interfaceC1162q, list);
            i5.f16994a = 0L;
        }
        return 1;
    }

    public void g() {
        this.f21626a.clear();
        this.f21627b = 0;
    }
}
