package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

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
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\t*\u00020\t2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\"\u0017\u0010\u000b\u001a\u0004\u0018\u00010\t*\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, d2 = {"speechInitiator", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechInitiatorKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializespeechInitiator", "copy", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$WakeWord;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechInitiatorKt$WakeWordKt$Dsl;", "wakeWordOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiatorOrBuilder;", "getWakeWordOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiatorOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$WakeWord;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpeechInitiatorKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpeechInitiatorKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechInitiatorKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,166:1\n1#2:167\n*E\n"})
public final class SpeechInitiatorKtKt {
    @JvmName(name = "-initializespeechInitiator")
    @NotNull
    /* JADX INFO: renamed from: -initializespeechInitiator, reason: not valid java name */
    public static final Speech.SpeechInitiator m4860initializespeechInitiator(@NotNull Function1<? super SpeechInitiatorKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        SpeechInitiatorKt.Dsl.Companion companion = SpeechInitiatorKt.Dsl.INSTANCE;
        Speech.SpeechInitiator.Builder builderNewBuilder = Speech.SpeechInitiator.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        SpeechInitiatorKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Speech.SpeechInitiator copy(Speech.SpeechInitiator speechInitiator, Function1<? super SpeechInitiatorKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(speechInitiator, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        SpeechInitiatorKt.Dsl.Companion companion = SpeechInitiatorKt.Dsl.INSTANCE;
        Speech.SpeechInitiator.Builder builderM4612toBuilder = speechInitiator.m4612toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM4612toBuilder, "toBuilder(...)");
        SpeechInitiatorKt.Dsl dsl_create = companion._create(builderM4612toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final Speech.SpeechInitiator.WakeWord getWakeWordOrNull(@NotNull Speech.SpeechInitiatorOrBuilder speechInitiatorOrBuilder) {
        Intrinsics.checkNotNullParameter(speechInitiatorOrBuilder, "<this>");
        if (speechInitiatorOrBuilder.hasWakeWord()) {
            return speechInitiatorOrBuilder.getWakeWord();
        }
        return null;
    }

    public static final /* synthetic */ Speech.SpeechInitiator.WakeWord copy(Speech.SpeechInitiator.WakeWord wakeWord, Function1<? super SpeechInitiatorKt.WakeWordKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(wakeWord, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        SpeechInitiatorKt.WakeWordKt.Dsl.Companion companion = SpeechInitiatorKt.WakeWordKt.Dsl.INSTANCE;
        Speech.SpeechInitiator.WakeWord.Builder builderM4654toBuilder = wakeWord.m4654toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM4654toBuilder, "toBuilder(...)");
        SpeechInitiatorKt.WakeWordKt.Dsl dsl_create = companion._create(builderM4654toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }
}
