package ak;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes13.dex */
public final class x6 extends Lambda implements Function0<xj> {
    public final /* synthetic */ dj.d l;
    public final /* synthetic */ ah p;
    public final /* synthetic */ j6 q;
    public final /* synthetic */ ol r;
    public final /* synthetic */ boolean s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6(dj.d dVar, ah ahVar, j6 j6Var, ol olVar, boolean z) {
        super(0);
        this.l = dVar;
        this.p = ahVar;
        this.q = j6Var;
        this.r = olVar;
        this.s = z;
    }

    public final Object invoke() {
        boolean zC;
        JsonConfig.SessionReplay sessionReplay;
        dj.d dVar = this.l;
        ah ahVar = this.p;
        j6 j6Var = this.q;
        ol olVar = this.r;
        boolean z = this.s;
        JsonConfig.ProjectConfiguration projectConfigurationB = ahVar.b.b();
        float recordingRate = (projectConfigurationB == null || (sessionReplay = projectConfigurationB.getSessionReplay()) == null) ? 0.0f : sessionReplay.getRecordingRate();
        dj.c cVar = dj.c.RECORDING_RATE_CONFIG;
        float fC = dVar.c(cVar, -1.0f);
        if (recordingRate == 0.0f || fC == -1.0f || z) {
            dVar.i(cVar, recordingRate);
        } else {
            recordingRate = fC;
        }
        int iRoundToInt = MathKt.roundToInt(recordingRate * 100);
        dj.c cVar2 = dj.c.RECORDING_SEGMENT_SAMPLE;
        int iD = dVar.d(cVar2, -1);
        if (iD == -1 || z) {
            j6Var.getClass();
            iD = j6.a.nextInt(100);
            dVar.j(cVar2, iD);
        }
        boolean z2 = true;
        boolean z3 = iD < iRoundToInt;
        dj.d dVar2 = ahVar.a;
        dj.c cVar3 = dj.c.SESSION_REPLAY_ETR_ENABLED;
        if (!dVar2.a(cVar3) || z) {
            ahVar.a.h(cVar3, ahVar.c());
            zC = ahVar.c();
        } else {
            zC = ahVar.a.b(cVar3, false);
        }
        if (z3) {
            olVar.a = uk.RANDOM_SAMPLING;
        } else if (zC) {
            olVar.a = uk.ETR_SAMPLING;
        } else {
            z2 = false;
        }
        i7.a.f("recordingRate = " + iRoundToInt + ", randomSegmentSample = " + iD + ", isRandomlyDrawnForRecording = " + z3 + ", samplingMode = " + olVar.a.name() + "isDrawnForRecording = " + z2);
        return z2 ? xj.PROPAGATE_START : xj.PROPAGATE_STOP;
    }
}
