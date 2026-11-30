package mj;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.contentsquare.proto.mobilestacktrace.v1.MobileStacktrace$Context;
import com.contentsquare.proto.mobilestacktrace.v1.MobileStacktrace$Crash;
import com.contentsquare.proto.mobilestacktrace.v1.MobileStacktrace$ThreadReport;
import com.google.protobuf.GeneratedMessageLite;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lmj/b;", "", "<init>", "()V", "Lti/b;", "libraryInterface", "Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$ThreadReport;", "threadReport", "", "errorSource", "", "timestamp", "Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Crash;", "a", "(Lti/b;Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$ThreadReport;Ljava/lang/String;J)Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Crash;", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b {
    public static final b a = new b();

    private b() {
    }

    public final MobileStacktrace$Crash a(ti.b libraryInterface, MobileStacktrace$ThreadReport threadReport, String errorSource, long timestamp) {
        JsonConfig.ProjectConfiguration projectConfigurationB;
        Intrinsics.checkNotNullParameter(libraryInterface, "libraryInterface");
        Intrinsics.checkNotNullParameter(threadReport, "threadReport");
        Intrinsics.checkNotNullParameter(errorSource, "errorSource");
        MobileStacktrace$Crash.a aVarU = MobileStacktrace$Crash.k().u(UUID.randomUUID().getMostSignificantBits() & Long.MAX_VALUE);
        oi.a aVarG = libraryInterface.g();
        MobileStacktrace$Crash.a aVarV = aVarU.w(timestamp - (aVarG != null ? aVarG.b() : 0L)).x(threadReport).v(ck.a.OS_ANDROID);
        MobileStacktrace$Context.a aVarM = MobileStacktrace$Context.m();
        xi.b configuration = libraryInterface.getConfiguration();
        MobileStacktrace$Context.a aVarU2 = aVarM.u((configuration == null || (projectConfigurationB = configuration.b()) == null) ? 0 : projectConfigurationB.getCsProjectId());
        Integer sessionId = libraryInterface.getSessionId();
        MobileStacktrace$Context.a aVarV2 = aVarU2.v(sessionId != null ? sessionId.intValue() : 0);
        oi.a aVarG2 = libraryInterface.g();
        MobileStacktrace$Context.a aVarT = aVarV2.x(aVarG2 != null ? aVarG2.a() : 0).t(errorSource);
        String strA = libraryInterface.a();
        if (strA == null) {
            strA = "";
        }
        GeneratedMessageLite generatedMessageLiteG = aVarV.t((MobileStacktrace$Context) aVarT.w(strA).g()).g();
        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteG, "newBuilder()\n           …   )\n            .build()");
        return (MobileStacktrace$Crash) generatedMessageLiteG;
    }
}
