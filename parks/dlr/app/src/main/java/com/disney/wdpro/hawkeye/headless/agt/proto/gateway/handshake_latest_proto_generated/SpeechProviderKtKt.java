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
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\"\u0017\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000f*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0012"}, d2 = {"speechProvider", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechProvider;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechProviderKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializespeechProvider", "copy", "speechSettingsOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechSettings;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechProviderOrBuilder;", "getSpeechSettingsOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechProviderOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechSettings;", "dialogOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$Dialog;", "getDialogOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechProviderOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$Dialog;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpeechProviderKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpeechProviderKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechProviderKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,84:1\n1#2:85\n*E\n"})
public final class SpeechProviderKtKt {
    @JvmName(name = "-initializespeechProvider")
    @NotNull
    /* JADX INFO: renamed from: -initializespeechProvider, reason: not valid java name */
    public static final Speech.SpeechProvider m4861initializespeechProvider(@NotNull Function1<? super SpeechProviderKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        SpeechProviderKt.Dsl.Companion companion = SpeechProviderKt.Dsl.INSTANCE;
        Speech.SpeechProvider.Builder builderNewBuilder = Speech.SpeechProvider.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        SpeechProviderKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Speech.SpeechProvider copy(Speech.SpeechProvider speechProvider, Function1<? super SpeechProviderKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(speechProvider, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        SpeechProviderKt.Dsl.Companion companion = SpeechProviderKt.Dsl.INSTANCE;
        Speech.SpeechProvider.Builder builderM4696toBuilder = speechProvider.m4696toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM4696toBuilder, "toBuilder(...)");
        SpeechProviderKt.Dsl dsl_create = companion._create(builderM4696toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final Speech.Dialog getDialogOrNull(@NotNull Speech.SpeechProviderOrBuilder speechProviderOrBuilder) {
        Intrinsics.checkNotNullParameter(speechProviderOrBuilder, "<this>");
        if (speechProviderOrBuilder.hasDialog()) {
            return speechProviderOrBuilder.getDialog();
        }
        return null;
    }

    @Nullable
    public static final Speech.SpeechSettings getSpeechSettingsOrNull(@NotNull Speech.SpeechProviderOrBuilder speechProviderOrBuilder) {
        Intrinsics.checkNotNullParameter(speechProviderOrBuilder, "<this>");
        if (speechProviderOrBuilder.hasSpeechSettings()) {
            return speechProviderOrBuilder.getSpeechSettings();
        }
        return null;
    }
}
