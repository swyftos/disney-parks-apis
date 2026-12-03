package androidx.media3.exoplayer.source;

import androidx.media3.exoplayer.T;
import java.io.IOException;

/* JADX INFO: compiled from: MediaPeriod.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface q extends G {

    /* JADX INFO: compiled from: MediaPeriod.java */
    public interface a extends G.a<q> {
        void f(q qVar);
    }

    @Override // androidx.media3.exoplayer.source.G
    boolean a(T t5);

    @Override // androidx.media3.exoplayer.source.G
    long b();

    @Override // androidx.media3.exoplayer.source.G
    boolean c();

    @Override // androidx.media3.exoplayer.source.G
    long d();

    @Override // androidx.media3.exoplayer.source.G
    void e(long j5);

    long g(long j5);

    long h();

    long k(long j5, R0.r rVar);

    long l(p002a1.x[] xVarArr, boolean[] zArr, Y0.q[] qVarArr, boolean[] zArr2, long j5);

    void m() throws IOException;

    void o(a aVar, long j5);

    Y0.v p();

    void t(long j5, boolean z4);
}
