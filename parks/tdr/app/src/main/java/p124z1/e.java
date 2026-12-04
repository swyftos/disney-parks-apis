package p124z1;

import N0.C0574a;
import N0.v;
import java.io.IOException;
import java.util.Arrays;
import p023e1.C1163s;
import p023e1.InterfaceC1162q;

/* JADX INFO: compiled from: OggPacket.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f21819a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f21820b = new v(new byte[65025], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21821c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f21822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f21823e;

    e() {
    }

    private int a(int i5) {
        int i6;
        int i7 = 0;
        this.f21822d = 0;
        do {
            int i8 = this.f21822d;
            int i9 = i5 + i8;
            f fVar = this.f21819a;
            if (i9 >= fVar.f21830g) {
                break;
            }
            int[] iArr = fVar.f21833j;
            this.f21822d = i8 + 1;
            i6 = iArr[i8 + i5];
            i7 += i6;
        } while (i6 == 255);
        return i7;
    }

    public f b() {
        return this.f21819a;
    }

    public v c() {
        return this.f21820b;
    }

    public boolean d(InterfaceC1162q interfaceC1162q) throws IOException {
        int i5;
        C0574a.g(interfaceC1162q != null);
        if (this.f21823e) {
            this.f21823e = false;
            this.f21820b.Q(0);
        }
        while (!this.f21823e) {
            if (this.f21821c < 0) {
                if (!this.f21819a.c(interfaceC1162q) || !this.f21819a.a(interfaceC1162q, true)) {
                    return false;
                }
                f fVar = this.f21819a;
                int iA = fVar.f21831h;
                if ((fVar.f21825b & 1) == 1 && this.f21820b.g() == 0) {
                    iA += a(0);
                    i5 = this.f21822d;
                } else {
                    i5 = 0;
                }
                if (!C1163s.e(interfaceC1162q, iA)) {
                    return false;
                }
                this.f21821c = i5;
            }
            int iA2 = a(this.f21821c);
            int i6 = this.f21821c + this.f21822d;
            if (iA2 > 0) {
                v vVar = this.f21820b;
                vVar.c(vVar.g() + iA2);
                if (!C1163s.d(interfaceC1162q, this.f21820b.e(), this.f21820b.g(), iA2)) {
                    return false;
                }
                v vVar2 = this.f21820b;
                vVar2.T(vVar2.g() + iA2);
                this.f21823e = this.f21819a.f21833j[i6 + (-1)] != 255;
            }
            if (i6 == this.f21819a.f21830g) {
                i6 = -1;
            }
            this.f21821c = i6;
        }
        return true;
    }

    public void e() {
        this.f21819a.b();
        this.f21820b.Q(0);
        this.f21821c = -1;
        this.f21823e = false;
    }

    public void f() {
        if (this.f21820b.e().length == 65025) {
            return;
        }
        v vVar = this.f21820b;
        vVar.S(Arrays.copyOf(vVar.e(), Math.max(65025, this.f21820b.g())), this.f21820b.g());
    }
}
