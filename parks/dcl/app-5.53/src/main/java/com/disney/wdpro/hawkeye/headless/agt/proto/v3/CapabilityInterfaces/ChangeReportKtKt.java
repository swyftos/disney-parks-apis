package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChangeReportKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\n\u001a\u00020\u000b2\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0011\u001a)\u0010\u0012\u001a\u00020\u000b*\u00020\u000b2\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H\u0086\bø\u0001\u0000\u001a)\u0010\u0012\u001a\u00020\u0006*\u00020\u00062\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H\u0086\bø\u0001\u0000\u001a)\u0010\u0012\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H\u0086\bø\u0001\u0000\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0015"}, d2 = {"causeOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change$Cause;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$ChangeOrBuilder;", "getCauseOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$ChangeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change$Cause;", "changeOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReportOrBuilder;", "getChangeOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReportOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change;", "changeReport", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ChangeReportKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializechangeReport", "copy", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ChangeReportKt$ChangeKt$Dsl;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ChangeReportKt$ChangeKt$CauseKt$Dsl;", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ChangeReportKtKt {
    @JvmName(name = "-initializechangeReport")
    /* JADX INFO: renamed from: -initializechangeReport, reason: not valid java name */
    public static final Alexa.ChangeReport m8894initializechangeReport(Function1<? super ChangeReportKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ChangeReportKt.Dsl.Companion companion = ChangeReportKt.Dsl.INSTANCE;
        Alexa.ChangeReport.Builder builderNewBuilder = Alexa.ChangeReport.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        ChangeReportKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Alexa.ChangeReport copy(Alexa.ChangeReport changeReport, Function1<? super ChangeReportKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(changeReport, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        ChangeReportKt.Dsl.Companion companion = ChangeReportKt.Dsl.INSTANCE;
        Alexa.ChangeReport.Builder builderM5935toBuilder = changeReport.m5935toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM5935toBuilder, "this.toBuilder()");
        ChangeReportKt.Dsl dsl_create = companion._create(builderM5935toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Alexa.ChangeReport.Change copy(Alexa.ChangeReport.Change change, Function1<? super ChangeReportKt.ChangeKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(change, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        ChangeReportKt.ChangeKt.Dsl.Companion companion = ChangeReportKt.ChangeKt.Dsl.INSTANCE;
        Alexa.ChangeReport.Change.Builder builderM5979toBuilder = change.m5979toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM5979toBuilder, "this.toBuilder()");
        ChangeReportKt.ChangeKt.Dsl dsl_create = companion._create(builderM5979toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Alexa.ChangeReport.Change.Cause copy(Alexa.ChangeReport.Change.Cause cause, Function1<? super ChangeReportKt.ChangeKt.CauseKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(cause, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        ChangeReportKt.ChangeKt.CauseKt.Dsl.Companion companion = ChangeReportKt.ChangeKt.CauseKt.Dsl.INSTANCE;
        Alexa.ChangeReport.Change.Cause.Builder builderM6023toBuilder = cause.m6023toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM6023toBuilder, "this.toBuilder()");
        ChangeReportKt.ChangeKt.CauseKt.Dsl dsl_create = companion._create(builderM6023toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final Alexa.ChangeReport.Change.Cause getCauseOrNull(Alexa.ChangeReport.ChangeOrBuilder changeOrBuilder) {
        Intrinsics.checkNotNullParameter(changeOrBuilder, "<this>");
        if (changeOrBuilder.hasCause()) {
            return changeOrBuilder.getCause();
        }
        return null;
    }

    public static final Alexa.ChangeReport.Change getChangeOrNull(Alexa.ChangeReportOrBuilder changeReportOrBuilder) {
        Intrinsics.checkNotNullParameter(changeReportOrBuilder, "<this>");
        if (changeReportOrBuilder.hasChange()) {
            return changeReportOrBuilder.getChange();
        }
        return null;
    }
}
