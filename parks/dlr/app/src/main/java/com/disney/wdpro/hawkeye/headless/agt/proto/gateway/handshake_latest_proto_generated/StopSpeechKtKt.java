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
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\"\u0017\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"stopSpeech", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$StopSpeech;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StopSpeechKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializestopSpeech", "copy", "dialogOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$Dialog;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$StopSpeechOrBuilder;", "getDialogOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$StopSpeechOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$Dialog;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStopSpeechKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StopSpeechKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StopSpeechKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"})
public final class StopSpeechKtKt {
    @JvmName(name = "-initializestopSpeech")
    @NotNull
    /* JADX INFO: renamed from: -initializestopSpeech, reason: not valid java name */
    public static final Speech.StopSpeech m5035initializestopSpeech(@NotNull Function1<? super StopSpeechKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        StopSpeechKt.Dsl.Companion companion = StopSpeechKt.Dsl.INSTANCE;
        Speech.StopSpeech.Builder builderNewBuilder = Speech.StopSpeech.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        StopSpeechKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Speech.StopSpeech copy(Speech.StopSpeech stopSpeech, Function1<? super StopSpeechKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(stopSpeech, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        StopSpeechKt.Dsl.Companion companion = StopSpeechKt.Dsl.INSTANCE;
        Speech.StopSpeech.Builder builderM4822toBuilder = stopSpeech.m4822toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM4822toBuilder, "toBuilder(...)");
        StopSpeechKt.Dsl dsl_create = companion._create(builderM4822toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final Speech.Dialog getDialogOrNull(@NotNull Speech.StopSpeechOrBuilder stopSpeechOrBuilder) {
        Intrinsics.checkNotNullParameter(stopSpeechOrBuilder, "<this>");
        if (stopSpeechOrBuilder.hasDialog()) {
            return stopSpeechOrBuilder.getDialog();
        }
        return null;
    }
}
