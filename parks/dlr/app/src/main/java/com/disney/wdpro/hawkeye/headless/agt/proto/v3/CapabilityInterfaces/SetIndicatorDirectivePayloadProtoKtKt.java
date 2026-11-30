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
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\t*\u00020\t2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\"\u0017\u0010\u000b\u001a\u0004\u0018\u00010\t*\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, d2 = {"setIndicatorDirectivePayloadProto", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetIndicatorDirectivePayloadProtoKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializesetIndicatorDirectivePayloadProto", "copy", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto$Asset;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetIndicatorDirectivePayloadProtoKt$AssetKt$Dsl;", "assetOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProtoOrBuilder;", "getAssetOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProtoOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto$Asset;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSetIndicatorDirectivePayloadProtoKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SetIndicatorDirectivePayloadProtoKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetIndicatorDirectivePayloadProtoKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,149:1\n1#2:150\n*E\n"})
public final class SetIndicatorDirectivePayloadProtoKtKt {
    @JvmName(name = "-initializesetIndicatorDirectivePayloadProto")
    @NotNull
    /* JADX INFO: renamed from: -initializesetIndicatorDirectivePayloadProto, reason: not valid java name */
    public static final AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto m8623initializesetIndicatorDirectivePayloadProto(@NotNull Function1<? super SetIndicatorDirectivePayloadProtoKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        SetIndicatorDirectivePayloadProtoKt.Dsl.Companion companion = SetIndicatorDirectivePayloadProtoKt.Dsl.INSTANCE;
        AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Builder builderNewBuilder = AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        SetIndicatorDirectivePayloadProtoKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto copy(AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto setIndicatorDirectivePayloadProto, Function1<? super SetIndicatorDirectivePayloadProtoKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(setIndicatorDirectivePayloadProto, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        SetIndicatorDirectivePayloadProtoKt.Dsl.Companion companion = SetIndicatorDirectivePayloadProtoKt.Dsl.INSTANCE;
        AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Builder builderM7451toBuilder = setIndicatorDirectivePayloadProto.m7451toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7451toBuilder, "toBuilder(...)");
        SetIndicatorDirectivePayloadProtoKt.Dsl dsl_create = companion._create(builderM7451toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset getAssetOrNull(@NotNull AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder setIndicatorDirectivePayloadProtoOrBuilder) {
        Intrinsics.checkNotNullParameter(setIndicatorDirectivePayloadProtoOrBuilder, "<this>");
        if (setIndicatorDirectivePayloadProtoOrBuilder.hasAsset()) {
            return setIndicatorDirectivePayloadProtoOrBuilder.getAsset();
        }
        return null;
    }

    public static final /* synthetic */ AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset copy(AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset asset, Function1<? super SetIndicatorDirectivePayloadProtoKt.AssetKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(asset, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        SetIndicatorDirectivePayloadProtoKt.AssetKt.Dsl.Companion companion = SetIndicatorDirectivePayloadProtoKt.AssetKt.Dsl.INSTANCE;
        AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset.Builder builderM7457toBuilder = asset.m7457toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7457toBuilder, "toBuilder(...)");
        SetIndicatorDirectivePayloadProtoKt.AssetKt.Dsl dsl_create = companion._create(builderM7457toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }
}
