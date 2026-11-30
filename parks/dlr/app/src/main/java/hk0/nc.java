package hk0;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nc {
    public final go a;
    public final go b;
    public final ym c;
    public final va d;
    public final int e;
    public final File f;
    public final boolean g;
    public final g5 h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final u8 m;
    public final u7 n;
    public final u9 o;
    public final z9 p;
    public final long q;
    public final e0 r;
    public final int s;
    public final boolean t;

    public /* synthetic */ nc(go goVar, go goVar2, ym ymVar, ad adVar, File file) {
        this(goVar, goVar2, ymVar, adVar, file, false, new g5(), true, false, false, false, new u8(), new u7(), new u9(), z8.a, -1L, null, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nc)) {
            return false;
        }
        nc ncVar = (nc) obj;
        return Intrinsics.areEqual(this.a, ncVar.a) && Intrinsics.areEqual(this.b, ncVar.b) && Intrinsics.areEqual(this.c, ncVar.c) && Intrinsics.areEqual(this.d, ncVar.d) && this.e == ncVar.e && Intrinsics.areEqual(this.f, ncVar.f) && this.g == ncVar.g && Intrinsics.areEqual(this.h, ncVar.h) && this.i == ncVar.i && this.j == ncVar.j && this.k == ncVar.k && Intrinsics.areEqual((Object) null, (Object) null) && this.l == ncVar.l && Intrinsics.areEqual(this.m, ncVar.m) && Intrinsics.areEqual(this.n, ncVar.n) && Intrinsics.areEqual(this.o, ncVar.o) && Intrinsics.areEqual(this.p, ncVar.p) && this.q == ncVar.q && Intrinsics.areEqual(this.r, ncVar.r) && this.s == ncVar.s;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    /* JADX WARN: Type inference failed for: r0v18, types: [int] */
    /* JADX WARN: Type inference failed for: r0v20, types: [int] */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r1v14, types: [int] */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        go goVar = this.b;
        int iHashCode2 = (iHashCode + (goVar == null ? 0 : goVar.hashCode())) * 31;
        ym ymVar = this.c;
        int iHashCode3 = (iHashCode2 + (ymVar == null ? 0 : ymVar.hashCode())) * 31;
        va vaVar = this.d;
        int iHashCode4 = (this.f.hashCode() + ((Integer.hashCode(this.e) + ((iHashCode3 + (vaVar == null ? 0 : vaVar.hashCode())) * 31)) * 31)) * 31;
        boolean z = this.g;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int iHashCode5 = (this.h.hashCode() + ((iHashCode4 + r1) * 31)) * 31;
        boolean z2 = this.i;
        ?? r0 = z2;
        if (z2) {
            r0 = 1;
        }
        int i = (iHashCode5 + r0) * 31;
        boolean z3 = this.j;
        ?? r2 = z3;
        if (z3) {
            r2 = 1;
        }
        int i2 = (i + r2) * 31;
        boolean z4 = this.k;
        ?? r3 = z4;
        if (z4) {
            r3 = 1;
        }
        int i3 = (i2 + r3) * 961;
        boolean z5 = this.l;
        int iHashCode6 = (Long.hashCode(this.q) + ((this.p.hashCode() + ((Integer.hashCode(this.o.a) + ((this.n.hashCode() + ((this.m.hashCode() + ((i3 + (z5 ? 1 : z5)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        e0 e0Var = this.r;
        return Integer.hashCode(this.s) + ((iHashCode6 + (e0Var != null ? e0Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "RecorderConfiguration(videoConfiguration=" + this.a + ", audioConfiguration=" + this.b + ", audioRecorderConfiguration=" + this.c + ", audioFrameProcessingPass=" + this.d + ", playbackRotationHint=" + this.e + ", outputFile=" + this.f + ", isNoiseSuppressorEnabled=" + this.g + ", asyncRecordingConfig=" + this.h + ", asyncModeVerifyEOSFrame=" + this.i + ", shouldEarlyInitRecorder=" + this.j + ", shouldStartEncoderWhenEarlyInitRecorder=" + this.k + ", deviceInfo=null, shouldStopCodecFirstly=" + this.l + ", setupThreadConfig=" + this.m + ", runningThreadConfig=" + this.n + ", warmUpThreadConfig=" + this.o + ", audioRecordingStrategyProvider=" + this.p + ", maximumRecordingDurationUs=" + this.q + ", externalAudioSource=" + this.r + ", warmUpVideoEncoderFrameCount=" + this.s + ')';
    }

    public nc(go videoConfiguration, go goVar, ym ymVar, ad adVar, File outputFile, boolean z, g5 asyncRecordingConfig, boolean z2, boolean z3, boolean z4, boolean z5, u8 setupThreadConfig, u7 runningThreadConfig, u9 warmUpThreadConfig, z9 audioRecordingStrategyProvider, long j, e0 e0Var, int i) {
        Intrinsics.checkNotNullParameter(videoConfiguration, "videoConfiguration");
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        Intrinsics.checkNotNullParameter(asyncRecordingConfig, "asyncRecordingConfig");
        Intrinsics.checkNotNullParameter(setupThreadConfig, "setupThreadConfig");
        Intrinsics.checkNotNullParameter(runningThreadConfig, "runningThreadConfig");
        Intrinsics.checkNotNullParameter(warmUpThreadConfig, "warmUpThreadConfig");
        Intrinsics.checkNotNullParameter(audioRecordingStrategyProvider, "audioRecordingStrategyProvider");
        this.a = videoConfiguration;
        this.b = goVar;
        this.c = ymVar;
        this.d = adVar;
        boolean z6 = false;
        this.e = 0;
        this.f = outputFile;
        this.g = z;
        this.h = asyncRecordingConfig;
        this.i = z2;
        this.j = z3;
        this.k = z4;
        this.l = z5;
        this.m = setupThreadConfig;
        this.n = runningThreadConfig;
        this.o = warmUpThreadConfig;
        this.p = audioRecordingStrategyProvider;
        this.q = j;
        this.r = e0Var;
        this.s = i;
        if (goVar != null && ymVar != null) {
            z6 = true;
        }
        this.t = z6;
    }
}
