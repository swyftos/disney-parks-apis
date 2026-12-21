package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeechmarksDirectivePayloadProtoKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\t*\u00020\t2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000b"}, d2 = {"speechmarksDirectivePayloadProto", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializespeechmarksDirectivePayloadProto", "copy", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto$SpeechmarksData;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt$SpeechmarksDataKt$Dsl;", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class SpeechmarksDirectivePayloadProtoKtKt {
    @JvmName(name = "-initializespeechmarksDirectivePayloadProto")
    /* JADX INFO: renamed from: -initializespeechmarksDirectivePayloadProto, reason: not valid java name */
    public static final AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto m8936initializespeechmarksDirectivePayloadProto(Function1<? super SpeechmarksDirectivePayloadProtoKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        SpeechmarksDirectivePayloadProtoKt.Dsl.Companion companion = SpeechmarksDirectivePayloadProtoKt.Dsl.INSTANCE;
        AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.Builder builderNewBuilder = AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        SpeechmarksDirectivePayloadProtoKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto copy(AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto speechmarksDirectivePayloadProto, Function1<? super SpeechmarksDirectivePayloadProtoKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(speechmarksDirectivePayloadProto, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        SpeechmarksDirectivePayloadProtoKt.Dsl.Companion companion = SpeechmarksDirectivePayloadProtoKt.Dsl.INSTANCE;
        AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.Builder builderM7791toBuilder = speechmarksDirectivePayloadProto.m7791toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7791toBuilder, "this.toBuilder()");
        SpeechmarksDirectivePayloadProtoKt.Dsl dsl_create = companion._create(builderM7791toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData copy(AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData speechmarksData, Function1<? super SpeechmarksDirectivePayloadProtoKt.SpeechmarksDataKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(speechmarksData, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        SpeechmarksDirectivePayloadProtoKt.SpeechmarksDataKt.Dsl.Companion companion = SpeechmarksDirectivePayloadProtoKt.SpeechmarksDataKt.Dsl.INSTANCE;
        AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData.Builder builderM7835toBuilder = speechmarksData.m7835toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7835toBuilder, "this.toBuilder()");
        SpeechmarksDirectivePayloadProtoKt.SpeechmarksDataKt.Dsl dsl_create = companion._create(builderM7835toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
