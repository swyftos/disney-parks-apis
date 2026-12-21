package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StartSpeechKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\r\u001a\u00020\u000e2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0002\b\u0013H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0014\u001a)\u0010\u0015\u001a\u00020\u000e*\u00020\u000e2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0002\b\u0013H\u0086\bø\u0001\u0000\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0017\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0016"}, d2 = {"dialogOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$Dialog;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$StartSpeechOrBuilder;", "getDialogOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$StartSpeechOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$Dialog;", "initiatorOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator;", "getInitiatorOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$StartSpeechOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator;", "settingsOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechSettings;", "getSettingsOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$StartSpeechOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechSettings;", "startSpeech", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$StartSpeech;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StartSpeechKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializestartSpeech", "copy", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class StartSpeechKtKt {
    @JvmName(name = "-initializestartSpeech")
    /* JADX INFO: renamed from: -initializestartSpeech, reason: not valid java name */
    public static final Speech.StartSpeech m4986initializestartSpeech(Function1<? super StartSpeechKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        StartSpeechKt.Dsl.Companion companion = StartSpeechKt.Dsl.INSTANCE;
        Speech.StartSpeech.Builder builderNewBuilder = Speech.StartSpeech.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        StartSpeechKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Speech.StartSpeech copy(Speech.StartSpeech startSpeech, Function1<? super StartSpeechKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(startSpeech, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        StartSpeechKt.Dsl.Companion companion = StartSpeechKt.Dsl.INSTANCE;
        Speech.StartSpeech.Builder builderM4899toBuilder = startSpeech.m4899toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM4899toBuilder, "this.toBuilder()");
        StartSpeechKt.Dsl dsl_create = companion._create(builderM4899toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final Speech.SpeechSettings getSettingsOrNull(Speech.StartSpeechOrBuilder startSpeechOrBuilder) {
        Intrinsics.checkNotNullParameter(startSpeechOrBuilder, "<this>");
        if (startSpeechOrBuilder.hasSettings()) {
            return startSpeechOrBuilder.getSettings();
        }
        return null;
    }

    public static final Speech.SpeechInitiator getInitiatorOrNull(Speech.StartSpeechOrBuilder startSpeechOrBuilder) {
        Intrinsics.checkNotNullParameter(startSpeechOrBuilder, "<this>");
        if (startSpeechOrBuilder.hasInitiator()) {
            return startSpeechOrBuilder.getInitiator();
        }
        return null;
    }

    public static final Speech.Dialog getDialogOrNull(Speech.StartSpeechOrBuilder startSpeechOrBuilder) {
        Intrinsics.checkNotNullParameter(startSpeechOrBuilder, "<this>");
        if (startSpeechOrBuilder.hasDialog()) {
            return startSpeechOrBuilder.getDialog();
        }
        return null;
    }
}
