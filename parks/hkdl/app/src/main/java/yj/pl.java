package yj;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.contentsquare.proto.replayproperties.v1.ReplayPropertiesV1$ReplayProperties;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nSessionReplayProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionReplayProperties.kt\ncom/contentsquare/android/internal/features/sessionreplay/SessionReplayProperties\n+ 2 ReplayPropertiesKt.kt\ncom/contentsquare/proto/replayproperties/v1/ReplayPropertiesKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n11#2:49\n1#3:50\n*S KotlinDebug\n*F\n+ 1 SessionReplayProperties.kt\ncom/contentsquare/android/internal/features/sessionreplay/SessionReplayProperties\n*L\n23#1:49\n23#1:50\n*E\n"})
public final class pl {
    public final bj.d a;
    public final xi.b b;

    public pl(bj.d dVar, xi.b bVar) {
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        this.a = dVar;
        this.b = bVar;
    }

    public final ReplayPropertiesV1$ReplayProperties a(long j) {
        uj.b bVarI = uj.b.i();
        cj.c cVarM = bVarI != null ? bVarI.m() : null;
        com.contentsquare.proto.replayproperties.v1.a.Companion companion = com.contentsquare.proto.replayproperties.v1.a.INSTANCE;
        ReplayPropertiesV1$ReplayProperties.a aVarK = ReplayPropertiesV1$ReplayProperties.k();
        Intrinsics.checkNotNullExpressionValue(aVarK, "newBuilder()");
        com.contentsquare.proto.replayproperties.v1.a aVarA = companion.a(aVarK);
        JsonConfig.ProjectConfiguration projectConfigurationB = this.b.b();
        aVarA.c(projectConfigurationB != null ? projectConfigurationB.getCsProjectId() : 0);
        String strA = cVarM != null ? cVarM.a() : null;
        if (strA == null) {
            strA = "";
        }
        aVarA.f(strA);
        aVarA.e(this.a.d(bj.c.SESSION_ID, 1));
        aVarA.b(this.a.d(bj.c.SCREEN_NUMBER, 0));
        long jE = this.a.e(bj.c.SCREEN_TIMESTAMP, 0L);
        aVarA.d(jE != 0 ? j - jE : 0L);
        return aVarA.a();
    }
}
