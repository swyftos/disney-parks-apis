package oj;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.contentsquare.proto.mobilestacktrace.v1.MobileStacktrace$Context;
import com.contentsquare.proto.mobilestacktrace.v1.MobileStacktrace$Crash;
import com.contentsquare.proto.mobilestacktrace.v1.MobileStacktrace$ThreadReport;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.protobuf.GeneratedMessageLite;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Loj/b;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lvi/b;", "libraryInterface", "Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$ThreadReport;", "threadReport", ResidentOffersDataFactory.EMPTY_STRING, "errorSource", ResidentOffersDataFactory.EMPTY_STRING, "timestamp", "Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Crash;", "a", "(Lvi/b;Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$ThreadReport;Ljava/lang/String;J)Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Crash;", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b {

    @NotNull
    public static final b a = new b();

    private b() {
    }

    @NotNull
    public final MobileStacktrace$Crash a(vi.b libraryInterface, MobileStacktrace$ThreadReport threadReport, String errorSource, long timestamp) {
        JsonConfig.ProjectConfiguration projectConfigurationB;
        Intrinsics.checkNotNullParameter(libraryInterface, "libraryInterface");
        Intrinsics.checkNotNullParameter(threadReport, "threadReport");
        Intrinsics.checkNotNullParameter(errorSource, "errorSource");
        MobileStacktrace$Crash.a aVarV = MobileStacktrace$Crash.j().v(UUID.randomUUID().getMostSignificantBits() & Long.MAX_VALUE);
        qi.a aVarF = libraryInterface.f();
        MobileStacktrace$Crash.a aVarW = aVarV.x(timestamp - (aVarF != null ? aVarF.b() : 0L)).y(threadReport).w(ek.a.OS_ANDROID);
        MobileStacktrace$Context.a aVarK = MobileStacktrace$Context.k();
        zi.b configuration = libraryInterface.getConfiguration();
        MobileStacktrace$Context.a aVarV2 = aVarK.v((configuration == null || (projectConfigurationB = configuration.b()) == null) ? 0 : projectConfigurationB.getCsProjectId());
        Integer sessionId = libraryInterface.getSessionId();
        MobileStacktrace$Context.a aVarW2 = aVarV2.w(sessionId != null ? sessionId.intValue() : 0);
        qi.a aVarF2 = libraryInterface.f();
        MobileStacktrace$Context.a aVarU = aVarW2.y(aVarF2 != null ? aVarF2.a() : 0).u(errorSource);
        String userId = libraryInterface.getUserId();
        if (userId == null) {
            userId = ResidentOffersDataFactory.EMPTY_STRING;
        }
        GeneratedMessageLite generatedMessageLiteF = aVarW.u((MobileStacktrace$Context) aVarU.x(userId).f()).f();
        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteF, "newBuilder()\n           …   )\n            .build()");
        return (MobileStacktrace$Crash) generatedMessageLiteF;
    }
}
