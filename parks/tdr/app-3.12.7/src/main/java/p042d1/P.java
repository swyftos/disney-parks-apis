package p042d1;

import M0.C1466a;
import java.io.IOException;

/* JADX INFO: compiled from: TrueHdSampleRechunker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f32522a = new byte[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f32523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f32524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f32525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f32526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f32527f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f32528g;

    public void a(O o10, O.a aVar) {
        if (this.f32524c > 0) {
            o10.c(this.f32525d, this.f32526e, this.f32527f, this.f32528g, aVar);
            this.f32524c = 0;
        }
    }

    public void b() {
        this.f32523b = false;
        this.f32524c = 0;
    }

    public void c(O o10, long j10, int i10, int i11, int i12, O.a aVar) {
        C1466a.h(this.f32528g <= i11 + i12, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.f32523b) {
            int i13 = this.f32524c;
            int i14 = i13 + 1;
            this.f32524c = i14;
            if (i13 == 0) {
                this.f32525d = j10;
                this.f32526e = i10;
                this.f32527f = 0;
            }
            this.f32527f += i11;
            this.f32528g = i12;
            if (i14 >= 16) {
                a(o10, aVar);
            }
        }
    }

    public void d(InterfaceC3282q interfaceC3282q) throws IOException {
        if (this.f32523b) {
            return;
        }
        interfaceC3282q.o(this.f32522a, 0, 10);
        interfaceC3282q.f();
        if (C3267b.j(this.f32522a) == 0) {
            return;
        }
        this.f32523b = true;
    }
}
