package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SetIndicatorDirectivePayloadProtoKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\u0005\u001a\u00020\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0087\bø\u0001\u0000¢\u0006\u0002\b\f\u001a)\u0010\r\u001a\u00020\u0006*\u00020\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0086\bø\u0001\u0000\u001a)\u0010\r\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0086\bø\u0001\u0000\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, d2 = {"assetOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto$Asset;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProtoOrBuilder;", "getAssetOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProtoOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto$Asset;", "setIndicatorDirectivePayloadProto", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetIndicatorDirectivePayloadProtoKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializesetIndicatorDirectivePayloadProto", "copy", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetIndicatorDirectivePayloadProtoKt$AssetKt$Dsl;", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class SetIndicatorDirectivePayloadProtoKtKt {
    @JvmName(name = "-initializesetIndicatorDirectivePayloadProto")
    /* JADX INFO: renamed from: -initializesetIndicatorDirectivePayloadProto, reason: not valid java name */
    public static final AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto m8932initializesetIndicatorDirectivePayloadProto(Function1<? super SetIndicatorDirectivePayloadProtoKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        SetIndicatorDirectivePayloadProtoKt.Dsl.Companion companion = SetIndicatorDirectivePayloadProtoKt.Dsl.INSTANCE;
        AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Builder builderNewBuilder = AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        SetIndicatorDirectivePayloadProtoKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto copy(AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto setIndicatorDirectivePayloadProto, Function1<? super SetIndicatorDirectivePayloadProtoKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(setIndicatorDirectivePayloadProto, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        SetIndicatorDirectivePayloadProtoKt.Dsl.Companion companion = SetIndicatorDirectivePayloadProtoKt.Dsl.INSTANCE;
        AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Builder builderM7703toBuilder = setIndicatorDirectivePayloadProto.m7703toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7703toBuilder, "this.toBuilder()");
        SetIndicatorDirectivePayloadProtoKt.Dsl dsl_create = companion._create(builderM7703toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset copy(AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset asset, Function1<? super SetIndicatorDirectivePayloadProtoKt.AssetKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(asset, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        SetIndicatorDirectivePayloadProtoKt.AssetKt.Dsl.Companion companion = SetIndicatorDirectivePayloadProtoKt.AssetKt.Dsl.INSTANCE;
        AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset.Builder builderM7711toBuilder = asset.m7711toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7711toBuilder, "this.toBuilder()");
        SetIndicatorDirectivePayloadProtoKt.AssetKt.Dsl dsl_create = companion._create(builderM7711toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset getAssetOrNull(AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder setIndicatorDirectivePayloadProtoOrBuilder) {
        Intrinsics.checkNotNullParameter(setIndicatorDirectivePayloadProtoOrBuilder, "<this>");
        if (setIndicatorDirectivePayloadProtoOrBuilder.hasAsset()) {
            return setIndicatorDirectivePayloadProtoOrBuilder.getAsset();
        }
        return null;
    }
}
