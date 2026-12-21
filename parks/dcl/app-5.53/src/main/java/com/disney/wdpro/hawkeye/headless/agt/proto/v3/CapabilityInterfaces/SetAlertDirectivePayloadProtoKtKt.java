package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SetAlertDirectivePayloadProtoKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\t*\u00020\t2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000b"}, d2 = {"setAlertDirectivePayloadProto", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetAlert$SetAlertDirectivePayloadProto;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetAlertDirectivePayloadProtoKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializesetAlertDirectivePayloadProto", "copy", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetAlert$SetAlertDirectivePayloadProto$Assets;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetAlertDirectivePayloadProtoKt$AssetsKt$Dsl;", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class SetAlertDirectivePayloadProtoKtKt {
    @JvmName(name = "-initializesetAlertDirectivePayloadProto")
    /* JADX INFO: renamed from: -initializesetAlertDirectivePayloadProto, reason: not valid java name */
    public static final AlexaGadgetAlert.SetAlertDirectivePayloadProto m8927initializesetAlertDirectivePayloadProto(Function1<? super SetAlertDirectivePayloadProtoKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        SetAlertDirectivePayloadProtoKt.Dsl.Companion companion = SetAlertDirectivePayloadProtoKt.Dsl.INSTANCE;
        AlexaGadgetAlert.SetAlertDirectivePayloadProto.Builder builderNewBuilder = AlexaGadgetAlert.SetAlertDirectivePayloadProto.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        SetAlertDirectivePayloadProtoKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaGadgetAlert.SetAlertDirectivePayloadProto copy(AlexaGadgetAlert.SetAlertDirectivePayloadProto setAlertDirectivePayloadProto, Function1<? super SetAlertDirectivePayloadProtoKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(setAlertDirectivePayloadProto, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        SetAlertDirectivePayloadProtoKt.Dsl.Companion companion = SetAlertDirectivePayloadProtoKt.Dsl.INSTANCE;
        AlexaGadgetAlert.SetAlertDirectivePayloadProto.Builder builderM7483toBuilder = setAlertDirectivePayloadProto.m7483toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7483toBuilder, "this.toBuilder()");
        SetAlertDirectivePayloadProtoKt.Dsl dsl_create = companion._create(builderM7483toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaGadgetAlert.SetAlertDirectivePayloadProto.Assets copy(AlexaGadgetAlert.SetAlertDirectivePayloadProto.Assets assets, Function1<? super SetAlertDirectivePayloadProtoKt.AssetsKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(assets, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        SetAlertDirectivePayloadProtoKt.AssetsKt.Dsl.Companion companion = SetAlertDirectivePayloadProtoKt.AssetsKt.Dsl.INSTANCE;
        AlexaGadgetAlert.SetAlertDirectivePayloadProto.Assets.Builder builderM7491toBuilder = assets.m7491toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7491toBuilder, "this.toBuilder()");
        SetAlertDirectivePayloadProtoKt.AssetsKt.Dsl dsl_create = companion._create(builderM7491toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
