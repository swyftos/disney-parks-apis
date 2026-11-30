package ak;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.contentsquare.proto.replayproperties.v1.ReplayPropertiesV1$ReplayProperties;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nSessionReplayProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionReplayProperties.kt\ncom/contentsquare/android/internal/features/sessionreplay/SessionReplayProperties\n+ 2 ReplayPropertiesKt.kt\ncom/contentsquare/proto/replayproperties/v1/ReplayPropertiesKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n11#2:49\n1#3:50\n*S KotlinDebug\n*F\n+ 1 SessionReplayProperties.kt\ncom/contentsquare/android/internal/features/sessionreplay/SessionReplayProperties\n*L\n23#1:49\n23#1:50\n*E\n"})
public final class pl {

    @NotNull
    public final dj.d a;

    @NotNull
    public final zi.b b;

    public pl(@NotNull dj.d dVar, @NotNull zi.b bVar) {
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        this.a = dVar;
        this.b = bVar;
    }

    @NotNull
    public final ReplayPropertiesV1$ReplayProperties a(long j) {
        wj.b bVarI = wj.b.i();
        ej.c cVarM = bVarI != null ? bVarI.m() : null;
        com.contentsquare.proto.replayproperties.v1.a.Companion companion = com.contentsquare.proto.replayproperties.v1.a.INSTANCE;
        ReplayPropertiesV1$ReplayProperties.a aVarJ = ReplayPropertiesV1$ReplayProperties.j();
        Intrinsics.checkNotNullExpressionValue(aVarJ, "newBuilder()");
        com.contentsquare.proto.replayproperties.v1.a aVarA = companion.a(aVarJ);
        JsonConfig.ProjectConfiguration projectConfigurationB = this.b.b();
        aVarA.c(projectConfigurationB != null ? projectConfigurationB.getCsProjectId() : 0);
        String userId = cVarM != null ? cVarM.getUserId() : null;
        if (userId == null) {
            userId = ResidentOffersDataFactory.EMPTY_STRING;
        }
        aVarA.f(userId);
        aVarA.e(this.a.d(dj.c.SESSION_ID, 1));
        aVarA.b(this.a.d(dj.c.SCREEN_NUMBER, 0));
        long jE = this.a.e(dj.c.SCREEN_TIMESTAMP, 0L);
        aVarA.d(jE != 0 ? j - jE : 0L);
        return aVarA.a();
    }
}
