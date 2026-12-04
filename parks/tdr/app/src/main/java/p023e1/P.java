package p023e1;

import N0.C0574a;
import java.io.IOException;

/* JADX INFO: compiled from: TrueHdSampleRechunker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f17015a = new byte[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f17016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f17018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17020f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17021g;

    public void a(O o5, O.a aVar) {
        if (this.f17017c > 0) {
            o5.b(this.f17018d, this.f17019e, this.f17020f, this.f17021g, aVar);
            this.f17017c = 0;
        }
    }

    public void b() {
        this.f17016b = false;
        this.f17017c = 0;
    }

    public void c(O o5, long j5, int i5, int i6, int i7, O.a aVar) {
        C0574a.h(this.f17021g <= i6 + i7, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.f17016b) {
            int i8 = this.f17017c;
            int i9 = i8 + 1;
            this.f17017c = i9;
            if (i8 == 0) {
                this.f17018d = j5;
                this.f17019e = i5;
                this.f17020f = 0;
            }
            this.f17020f += i6;
            this.f17021g = i7;
            if (i9 >= 16) {
                a(o5, aVar);
            }
        }
    }

    public void d(InterfaceC1162q interfaceC1162q) throws IOException {
        if (this.f17016b) {
            return;
        }
        interfaceC1162q.o(this.f17015a, 0, 10);
        interfaceC1162q.g();
        if (C1147b.j(this.f17015a) == 0) {
            return;
        }
        this.f17016b = true;
    }
}
