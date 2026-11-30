package com.contentsquare.android.api.bridge.flutter;

import android.app.Application;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.contentsquare.proto.mobilestacktrace.v1.MobileStacktrace$Context;
import com.contentsquare.proto.mobilestacktrace.v1.MobileStacktrace$Crash;
import com.contentsquare.proto.mobilestacktrace.v1.MobileStacktrace$FlutterThreadReport;
import com.contentsquare.proto.mobilestacktrace.v1.MobileStacktrace$ThreadReport;
import com.contentsquare.proto.mobilestacktrace.v1.f;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/contentsquare/android/api/bridge/flutter/d;", ResidentOffersDataFactory.EMPTY_STRING, "Lqi/a;", "screenViewTracker", "Lwj/b;", "csApplicationModule", "<init>", "(Lqi/a;Lwj/b;)V", "Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Context;", "b", "()Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Context;", "Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$FlutterThreadReport;", "report", "Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Crash;", "a", "(Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$FlutterThreadReport;)Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Crash;", "Lqi/a;", "Lwj/b;", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlutterCrashBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlutterCrashBuilder.kt\ncom/contentsquare/android/api/bridge/flutter/FlutterCrashBuilder\n+ 2 CrashKt.kt\ncom/contentsquare/proto/mobilestacktrace/v1/CrashKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ThreadReportKt.kt\ncom/contentsquare/proto/mobilestacktrace/v1/ThreadReportKtKt\n+ 5 ContextKt.kt\ncom/contentsquare/proto/mobilestacktrace/v1/ContextKtKt\n*L\n1#1,40:1\n11#2:41\n1#3:42\n1#3:44\n1#3:46\n11#4:43\n11#5:45\n*S KotlinDebug\n*F\n+ 1 FlutterCrashBuilder.kt\ncom/contentsquare/android/api/bridge/flutter/FlutterCrashBuilder\n*L\n18#1:41\n18#1:42\n23#1:44\n32#1:46\n23#1:43\n32#1:45\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final qi.a screenViewTracker;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final wj.b csApplicationModule;

    public d(@NotNull qi.a aVar, @NotNull wj.b bVar) {
        Intrinsics.checkNotNullParameter(aVar, "screenViewTracker");
        Intrinsics.checkNotNullParameter(bVar, "csApplicationModule");
        this.screenViewTracker = aVar;
        this.csApplicationModule = bVar;
    }

    private final MobileStacktrace$Context b() {
        pi.a.Companion companion = pi.a.INSTANCE;
        Application applicationB = this.csApplicationModule.b();
        Intrinsics.checkNotNullExpressionValue(applicationB, "csApplicationModule.application");
        zi.b configuration = companion.c(applicationB).getConfiguration();
        com.contentsquare.proto.mobilestacktrace.v1.c.Companion companion2 = com.contentsquare.proto.mobilestacktrace.v1.c.INSTANCE;
        MobileStacktrace$Context.a aVarK = MobileStacktrace$Context.k();
        Intrinsics.checkNotNullExpressionValue(aVarK, "newBuilder()");
        com.contentsquare.proto.mobilestacktrace.v1.c cVarA = companion2.a(aVarK);
        JsonConfig.ProjectConfiguration projectConfigurationB = configuration.b();
        cVarA.c(projectConfigurationB != null ? projectConfigurationB.getCsProjectId() : 0);
        cVarA.d(this.csApplicationModule.m().getSessionId());
        cVarA.f(this.screenViewTracker.a());
        String userId = this.csApplicationModule.m().getUserId();
        if (userId == null) {
            userId = ResidentOffersDataFactory.EMPTY_STRING;
        }
        cVarA.e(userId);
        cVarA.b("flutter");
        return cVarA.a();
    }

    @NotNull
    public final MobileStacktrace$Crash a(@NotNull MobileStacktrace$FlutterThreadReport report) {
        Intrinsics.checkNotNullParameter(report, "report");
        com.contentsquare.proto.mobilestacktrace.v1.d.Companion companion = com.contentsquare.proto.mobilestacktrace.v1.d.INSTANCE;
        MobileStacktrace$Crash.a aVarJ = MobileStacktrace$Crash.j();
        Intrinsics.checkNotNullExpressionValue(aVarJ, "newBuilder()");
        com.contentsquare.proto.mobilestacktrace.v1.d dVarA = companion.a(aVarJ);
        dVarA.b(b());
        dVarA.d(ek.a.OS_ANDROID);
        dVarA.c(UUID.randomUUID().getMostSignificantBits() & Long.MAX_VALUE);
        dVarA.e(report.b() - this.screenViewTracker.b());
        f.Companion companion2 = f.INSTANCE;
        MobileStacktrace$ThreadReport.a aVarD = MobileStacktrace$ThreadReport.d();
        Intrinsics.checkNotNullExpressionValue(aVarD, "newBuilder()");
        f fVarA = companion2.a(aVarD);
        fVarA.b(report);
        dVarA.f(fVarA.a());
        return dVarA.a();
    }
}
