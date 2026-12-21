package p302x1;

import J0.x;
import M0.v;
import androidx.media3.common.ParserException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p042d1.I;
import p042d1.InterfaceC3282q;
import p237s1.b;

/* JADX INFO: compiled from: SefReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final p254t5.p f60268d = p254t5.p.d(':');

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final p254t5.p f60269e = p254t5.p.d('*');

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a> f60270a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f60271b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f60272c;

    /* JADX INFO: compiled from: SefReader.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f60273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f60274b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f60275c;

        public a(int i10, long j10, int i11) {
            this.f60273a = i10;
            this.f60274b = j10;
            this.f60275c = i11;
        }
    }

    private void a(InterfaceC3282q interfaceC3282q, I i10) throws IOException {
        v vVar = new v(8);
        interfaceC3282q.readFully(vVar.e(), 0, 8);
        this.f60272c = vVar.u() + 8;
        if (vVar.q() != 1397048916) {
            i10.f32501a = 0L;
        } else {
            i10.f32501a = interfaceC3282q.getPosition() - ((long) (this.f60272c - 12));
            this.f60271b = 2;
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

    private void d(InterfaceC3282q interfaceC3282q, I i10) throws IOException {
        long jB = interfaceC3282q.b();
        int i11 = this.f60272c - 20;
        v vVar = new v(i11);
        interfaceC3282q.readFully(vVar.e(), 0, i11);
        for (int i12 = 0; i12 < i11 / 12; i12++) {
            vVar.V(2);
            short sW = vVar.w();
            if (sW == 2192 || sW == 2816 || sW == 2817 || sW == 2819 || sW == 2820) {
                this.f60270a.add(new a(sW, (jB - ((long) this.f60272c)) - ((long) vVar.u()), vVar.u()));
            } else {
                vVar.V(8);
            }
        }
        if (this.f60270a.isEmpty()) {
            i10.f32501a = 0L;
        } else {
            this.f60271b = 3;
            i10.f32501a = this.f60270a.get(0).f60274b;
        }
    }

    private void e(InterfaceC3282q interfaceC3282q, List<x.b> list) throws IOException {
        long position = interfaceC3282q.getPosition();
        int iB = (int) ((interfaceC3282q.b() - interfaceC3282q.getPosition()) - ((long) this.f60272c));
        v vVar = new v(iB);
        interfaceC3282q.readFully(vVar.e(), 0, iB);
        for (int i10 = 0; i10 < this.f60270a.size(); i10++) {
            a aVar = this.f60270a.get(i10);
            vVar.U((int) (aVar.f60274b - position));
            vVar.V(4);
            int iU = vVar.u();
            int iB2 = b(vVar.E(iU));
            int i11 = aVar.f60275c - (iU + 8);
            if (iB2 == 2192) {
                list.add(f(vVar, i11));
            } else if (iB2 != 2816 && iB2 != 2817 && iB2 != 2819 && iB2 != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    private static b f(v vVar, int i10) throws ParserException {
        ArrayList arrayList = new ArrayList();
        List<String> listF = f60269e.f(vVar.E(i10));
        for (int i11 = 0; i11 < listF.size(); i11++) {
            List<String> listF2 = f60268d.f(listF.get(i11));
            if (listF2.size() != 3) {
                throw ParserException.a(null, null);
            }
            try {
                arrayList.add(new b.C0488b(Long.parseLong(listF2.get(0)), Long.parseLong(listF2.get(1)), 1 << (Integer.parseInt(listF2.get(2)) - 1)));
            } catch (NumberFormatException e10) {
                throw ParserException.a(null, e10);
            }
        }
        return new b(arrayList);
    }

    public int c(InterfaceC3282q interfaceC3282q, I i10, List<x.b> list) throws IOException {
        int i11 = this.f60271b;
        long j10 = 0;
        if (i11 == 0) {
            long jB = interfaceC3282q.b();
            if (jB != -1 && jB >= 8) {
                j10 = jB - 8;
            }
            i10.f32501a = j10;
            this.f60271b = 1;
        } else if (i11 == 1) {
            a(interfaceC3282q, i10);
        } else if (i11 == 2) {
            d(interfaceC3282q, i10);
        } else {
            if (i11 != 3) {
                throw new IllegalStateException();
            }
            e(interfaceC3282q, list);
            i10.f32501a = 0L;
        }
        return 1;
    }

    public void g() {
        this.f60270a.clear();
        this.f60271b = 0;
    }
}
