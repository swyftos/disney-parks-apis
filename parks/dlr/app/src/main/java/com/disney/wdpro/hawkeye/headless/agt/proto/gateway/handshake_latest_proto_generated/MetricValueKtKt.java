package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"metricValue", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Metrics$MetricValue;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/MetricValueKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializemetricValue", "copy", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMetricValueKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetricValueKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/MetricValueKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,157:1\n1#2:158\n*E\n"})
public final class MetricValueKtKt {
    @JvmName(name = "-initializemetricValue")
    @NotNull
    /* JADX INFO: renamed from: -initializemetricValue, reason: not valid java name */
    public static final Metrics.MetricValue m4213initializemetricValue(@NotNull Function1<? super MetricValueKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        MetricValueKt.Dsl.Companion companion = MetricValueKt.Dsl.INSTANCE;
        Metrics.MetricValue.Builder builderNewBuilder = Metrics.MetricValue.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        MetricValueKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Metrics.MetricValue copy(Metrics.MetricValue metricValue, Function1<? super MetricValueKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(metricValue, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        MetricValueKt.Dsl.Companion companion = MetricValueKt.Dsl.INSTANCE;
        Metrics.MetricValue.Builder builderM4261toBuilder = metricValue.m4261toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM4261toBuilder, "toBuilder(...)");
        MetricValueKt.Dsl dsl_create = companion._create(builderM4261toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }
}
