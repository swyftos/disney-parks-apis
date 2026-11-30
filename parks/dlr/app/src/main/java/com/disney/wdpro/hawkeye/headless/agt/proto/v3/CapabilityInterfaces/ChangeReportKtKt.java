package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\t*\u00020\t2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\u000b*\u00020\u000b2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\"\u0017\u0010\r\u001a\u0004\u0018\u00010\u000b*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0017\u0010\u0011\u001a\u0004\u0018\u00010\t*\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0015"}, d2 = {"changeReport", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ChangeReportKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializechangeReport", "copy", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ChangeReportKt$ChangeKt$Dsl;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change$Cause;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ChangeReportKt$ChangeKt$CauseKt$Dsl;", "causeOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$ChangeOrBuilder;", "getCauseOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$ChangeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change$Cause;", "changeOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReportOrBuilder;", "getChangeOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReportOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ChangeReport$Change;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChangeReportKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChangeReportKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ChangeReportKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,221:1\n1#2:222\n*E\n"})
public final class ChangeReportKtKt {
    @JvmName(name = "-initializechangeReport")
    @NotNull
    /* JADX INFO: renamed from: -initializechangeReport, reason: not valid java name */
    public static final Alexa.ChangeReport m8585initializechangeReport(@NotNull Function1<? super ChangeReportKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        ChangeReportKt.Dsl.Companion companion = ChangeReportKt.Dsl.INSTANCE;
        Alexa.ChangeReport.Builder builderNewBuilder = Alexa.ChangeReport.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        ChangeReportKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Alexa.ChangeReport copy(Alexa.ChangeReport changeReport, Function1<? super ChangeReportKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(changeReport, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        ChangeReportKt.Dsl.Companion companion = ChangeReportKt.Dsl.INSTANCE;
        Alexa.ChangeReport.Builder builderM5770toBuilder = changeReport.m5770toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM5770toBuilder, "toBuilder(...)");
        ChangeReportKt.Dsl dsl_create = companion._create(builderM5770toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final Alexa.ChangeReport.Change.Cause getCauseOrNull(@NotNull Alexa.ChangeReport.ChangeOrBuilder changeOrBuilder) {
        Intrinsics.checkNotNullParameter(changeOrBuilder, "<this>");
        if (changeOrBuilder.hasCause()) {
            return changeOrBuilder.getCause();
        }
        return null;
    }

    @Nullable
    public static final Alexa.ChangeReport.Change getChangeOrNull(@NotNull Alexa.ChangeReportOrBuilder changeReportOrBuilder) {
        Intrinsics.checkNotNullParameter(changeReportOrBuilder, "<this>");
        if (changeReportOrBuilder.hasChange()) {
            return changeReportOrBuilder.getChange();
        }
        return null;
    }

    public static final /* synthetic */ Alexa.ChangeReport.Change copy(Alexa.ChangeReport.Change change, Function1<? super ChangeReportKt.ChangeKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(change, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        ChangeReportKt.ChangeKt.Dsl.Companion companion = ChangeReportKt.ChangeKt.Dsl.INSTANCE;
        Alexa.ChangeReport.Change.Builder builderM5812toBuilder = change.m5812toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM5812toBuilder, "toBuilder(...)");
        ChangeReportKt.ChangeKt.Dsl dsl_create = companion._create(builderM5812toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Alexa.ChangeReport.Change.Cause copy(Alexa.ChangeReport.Change.Cause cause, Function1<? super ChangeReportKt.ChangeKt.CauseKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(cause, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        ChangeReportKt.ChangeKt.CauseKt.Dsl.Companion companion = ChangeReportKt.ChangeKt.CauseKt.Dsl.INSTANCE;
        Alexa.ChangeReport.Change.Cause.Builder builderM5854toBuilder = cause.m5854toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM5854toBuilder, "toBuilder(...)");
        ChangeReportKt.ChangeKt.CauseKt.Dsl dsl_create = companion._create(builderM5854toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }
}
