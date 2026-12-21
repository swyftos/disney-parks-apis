package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeechInitiatorKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\u0005\u001a\u00020\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0087\bø\u0001\u0000¢\u0006\u0002\b\f\u001a)\u0010\r\u001a\u00020\u0006*\u00020\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0086\bø\u0001\u0000\u001a)\u0010\r\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0086\bø\u0001\u0000\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, d2 = {"wakeWordOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$WakeWord;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiatorOrBuilder;", "getWakeWordOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiatorOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$WakeWord;", "speechInitiator", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechInitiatorKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializespeechInitiator", "copy", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechInitiatorKt$WakeWordKt$Dsl;", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class SpeechInitiatorKtKt {
    @JvmName(name = "-initializespeechInitiator")
    /* JADX INFO: renamed from: -initializespeechInitiator, reason: not valid java name */
    public static final Speech.SpeechInitiator m4982initializespeechInitiator(Function1<? super SpeechInitiatorKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        SpeechInitiatorKt.Dsl.Companion companion = SpeechInitiatorKt.Dsl.INSTANCE;
        Speech.SpeechInitiator.Builder builderNewBuilder = Speech.SpeechInitiator.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        SpeechInitiatorKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Speech.SpeechInitiator copy(Speech.SpeechInitiator speechInitiator, Function1<? super SpeechInitiatorKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(speechInitiator, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        SpeechInitiatorKt.Dsl.Companion companion = SpeechInitiatorKt.Dsl.INSTANCE;
        Speech.SpeechInitiator.Builder builderM4721toBuilder = speechInitiator.m4721toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM4721toBuilder, "this.toBuilder()");
        SpeechInitiatorKt.Dsl dsl_create = companion._create(builderM4721toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Speech.SpeechInitiator.WakeWord copy(Speech.SpeechInitiator.WakeWord wakeWord, Function1<? super SpeechInitiatorKt.WakeWordKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(wakeWord, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        SpeechInitiatorKt.WakeWordKt.Dsl.Companion companion = SpeechInitiatorKt.WakeWordKt.Dsl.INSTANCE;
        Speech.SpeechInitiator.WakeWord.Builder builderM4766toBuilder = wakeWord.m4766toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM4766toBuilder, "this.toBuilder()");
        SpeechInitiatorKt.WakeWordKt.Dsl dsl_create = companion._create(builderM4766toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final Speech.SpeechInitiator.WakeWord getWakeWordOrNull(Speech.SpeechInitiatorOrBuilder speechInitiatorOrBuilder) {
        Intrinsics.checkNotNullParameter(speechInitiatorOrBuilder, "<this>");
        if (speechInitiatorOrBuilder.hasWakeWord()) {
            return speechInitiatorOrBuilder.getWakeWord();
        }
        return null;
    }
}
