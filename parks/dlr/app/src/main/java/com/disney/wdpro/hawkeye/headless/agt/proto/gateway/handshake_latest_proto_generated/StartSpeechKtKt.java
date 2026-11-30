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
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\"\u0017\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000f*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u0013*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0016"}, d2 = {"startSpeech", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$StartSpeech;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StartSpeechKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializestartSpeech", "copy", "settingsOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechSettings;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$StartSpeechOrBuilder;", "getSettingsOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$StartSpeechOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechSettings;", "initiatorOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator;", "getInitiatorOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$StartSpeechOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator;", "dialogOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$Dialog;", "getDialogOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$StartSpeechOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$Dialog;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStartSpeechKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StartSpeechKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StartSpeechKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1#2:146\n*E\n"})
public final class StartSpeechKtKt {
    @JvmName(name = "-initializestartSpeech")
    @NotNull
    /* JADX INFO: renamed from: -initializestartSpeech, reason: not valid java name */
    public static final Speech.StartSpeech m4864initializestartSpeech(@NotNull Function1<? super StartSpeechKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        StartSpeechKt.Dsl.Companion companion = StartSpeechKt.Dsl.INSTANCE;
        Speech.StartSpeech.Builder builderNewBuilder = Speech.StartSpeech.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        StartSpeechKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Speech.StartSpeech copy(Speech.StartSpeech startSpeech, Function1<? super StartSpeechKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(startSpeech, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        StartSpeechKt.Dsl.Companion companion = StartSpeechKt.Dsl.INSTANCE;
        Speech.StartSpeech.Builder builderM4780toBuilder = startSpeech.m4780toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM4780toBuilder, "toBuilder(...)");
        StartSpeechKt.Dsl dsl_create = companion._create(builderM4780toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final Speech.Dialog getDialogOrNull(@NotNull Speech.StartSpeechOrBuilder startSpeechOrBuilder) {
        Intrinsics.checkNotNullParameter(startSpeechOrBuilder, "<this>");
        if (startSpeechOrBuilder.hasDialog()) {
            return startSpeechOrBuilder.getDialog();
        }
        return null;
    }

    @Nullable
    public static final Speech.SpeechInitiator getInitiatorOrNull(@NotNull Speech.StartSpeechOrBuilder startSpeechOrBuilder) {
        Intrinsics.checkNotNullParameter(startSpeechOrBuilder, "<this>");
        if (startSpeechOrBuilder.hasInitiator()) {
            return startSpeechOrBuilder.getInitiator();
        }
        return null;
    }

    @Nullable
    public static final Speech.SpeechSettings getSettingsOrNull(@NotNull Speech.StartSpeechOrBuilder startSpeechOrBuilder) {
        Intrinsics.checkNotNullParameter(startSpeechOrBuilder, "<this>");
        if (startSpeechOrBuilder.hasSettings()) {
            return startSpeechOrBuilder.getSettings();
        }
        return null;
    }
}
