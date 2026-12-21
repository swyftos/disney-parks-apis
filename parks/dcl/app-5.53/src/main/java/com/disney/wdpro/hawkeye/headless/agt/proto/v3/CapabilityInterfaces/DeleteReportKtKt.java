package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeleteReportKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0005\u001a\u00020\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0087\bø\u0001\u0000¢\u0006\u0002\b\f\u001a)\u0010\r\u001a\u00020\u0006*\u00020\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0086\bø\u0001\u0000\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"scopeOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$DeleteReportOrBuilder;", "getScopeOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$DeleteReportOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope;", "deleteReport", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$DeleteReport;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/DeleteReportKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializedeleteReport", "copy", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class DeleteReportKtKt {
    @JvmName(name = "-initializedeleteReport")
    /* JADX INFO: renamed from: -initializedeleteReport, reason: not valid java name */
    public static final AlexaDiscovery.DeleteReport m8905initializedeleteReport(Function1<? super DeleteReportKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        DeleteReportKt.Dsl.Companion companion = DeleteReportKt.Dsl.INSTANCE;
        AlexaDiscovery.DeleteReport.Builder builderNewBuilder = AlexaDiscovery.DeleteReport.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        DeleteReportKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaDiscovery.DeleteReport copy(AlexaDiscovery.DeleteReport deleteReport, Function1<? super DeleteReportKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(deleteReport, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        DeleteReportKt.Dsl.Companion companion = DeleteReportKt.Dsl.INSTANCE;
        AlexaDiscovery.DeleteReport.Builder builderM7040toBuilder = deleteReport.m7040toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7040toBuilder, "this.toBuilder()");
        DeleteReportKt.Dsl dsl_create = companion._create(builderM7040toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final ScopeOuterClass.Scope getScopeOrNull(AlexaDiscovery.DeleteReportOrBuilder deleteReportOrBuilder) {
        Intrinsics.checkNotNullParameter(deleteReportOrBuilder, "<this>");
        if (deleteReportOrBuilder.hasScope()) {
            return deleteReportOrBuilder.getScope();
        }
        return null;
    }
}
