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
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"upgradeTransport", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Transport$UpgradeTransport;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/UpgradeTransportKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializeupgradeTransport", "copy", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUpgradeTransportKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpgradeTransportKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/UpgradeTransportKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,47:1\n1#2:48\n*E\n"})
public final class UpgradeTransportKtKt {
    @JvmName(name = "-initializeupgradeTransport")
    @NotNull
    /* JADX INFO: renamed from: -initializeupgradeTransport, reason: not valid java name */
    public static final Transport.UpgradeTransport m5757initializeupgradeTransport(@NotNull Function1<? super UpgradeTransportKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        UpgradeTransportKt.Dsl.Companion companion = UpgradeTransportKt.Dsl.INSTANCE;
        Transport.UpgradeTransport.Builder builderNewBuilder = Transport.UpgradeTransport.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        UpgradeTransportKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Transport.UpgradeTransport copy(Transport.UpgradeTransport upgradeTransport, Function1<? super UpgradeTransportKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(upgradeTransport, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        UpgradeTransportKt.Dsl.Companion companion = UpgradeTransportKt.Dsl.INSTANCE;
        Transport.UpgradeTransport.Builder builderM5717toBuilder = upgradeTransport.m5717toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM5717toBuilder, "toBuilder(...)");
        UpgradeTransportKt.Dsl dsl_create = companion._create(builderM5717toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }
}
