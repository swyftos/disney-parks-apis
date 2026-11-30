package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\t*\u00020\t2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000b"}, d2 = {"speechmarksDirectivePayloadProto", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializespeechmarksDirectivePayloadProto", "copy", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto$SpeechmarksData;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt$SpeechmarksDataKt$Dsl;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpeechmarksDirectivePayloadProtoKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpeechmarksDirectivePayloadProtoKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,194:1\n1#2:195\n*E\n"})
public final class SpeechmarksDirectivePayloadProtoKtKt {
    @JvmName(name = "-initializespeechmarksDirectivePayloadProto")
    @NotNull
    /* JADX INFO: renamed from: -initializespeechmarksDirectivePayloadProto, reason: not valid java name */
    public static final AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto m8627initializespeechmarksDirectivePayloadProto(@NotNull Function1<? super SpeechmarksDirectivePayloadProtoKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        SpeechmarksDirectivePayloadProtoKt.Dsl.Companion companion = SpeechmarksDirectivePayloadProtoKt.Dsl.INSTANCE;
        AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.Builder builderNewBuilder = AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        SpeechmarksDirectivePayloadProtoKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto copy(AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto speechmarksDirectivePayloadProto, Function1<? super SpeechmarksDirectivePayloadProtoKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(speechmarksDirectivePayloadProto, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        SpeechmarksDirectivePayloadProtoKt.Dsl.Companion companion = SpeechmarksDirectivePayloadProtoKt.Dsl.INSTANCE;
        AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.Builder builderM7535toBuilder = speechmarksDirectivePayloadProto.m7535toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7535toBuilder, "toBuilder(...)");
        SpeechmarksDirectivePayloadProtoKt.Dsl dsl_create = companion._create(builderM7535toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData copy(AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData speechmarksData, Function1<? super SpeechmarksDirectivePayloadProtoKt.SpeechmarksDataKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(speechmarksData, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        SpeechmarksDirectivePayloadProtoKt.SpeechmarksDataKt.Dsl.Companion companion = SpeechmarksDirectivePayloadProtoKt.SpeechmarksDataKt.Dsl.INSTANCE;
        AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData.Builder builderM7577toBuilder = speechmarksData.m7577toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7577toBuilder, "toBuilder(...)");
        SpeechmarksDirectivePayloadProtoKt.SpeechmarksDataKt.Dsl dsl_create = companion._create(builderM7577toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }
}
