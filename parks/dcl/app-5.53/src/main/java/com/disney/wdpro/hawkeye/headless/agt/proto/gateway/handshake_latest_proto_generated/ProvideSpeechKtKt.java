package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProvideSpeechKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0005\u001a\u00020\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0087\bø\u0001\u0000¢\u0006\u0002\b\f\u001a)\u0010\r\u001a\u00020\u0006*\u00020\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0086\bø\u0001\u0000\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"dialogOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$Dialog;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$ProvideSpeechOrBuilder;", "getDialogOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$ProvideSpeechOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$Dialog;", "provideSpeech", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$ProvideSpeech;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/ProvideSpeechKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializeprovideSpeech", "copy", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ProvideSpeechKtKt {
    @JvmName(name = "-initializeprovideSpeech")
    /* JADX INFO: renamed from: -initializeprovideSpeech, reason: not valid java name */
    public static final Speech.ProvideSpeech m4527initializeprovideSpeech(Function1<? super ProvideSpeechKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ProvideSpeechKt.Dsl.Companion companion = ProvideSpeechKt.Dsl.INSTANCE;
        Speech.ProvideSpeech.Builder builderNewBuilder = Speech.ProvideSpeech.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        ProvideSpeechKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Speech.ProvideSpeech copy(Speech.ProvideSpeech provideSpeech, Function1<? super ProvideSpeechKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(provideSpeech, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        ProvideSpeechKt.Dsl.Companion companion = ProvideSpeechKt.Dsl.INSTANCE;
        Speech.ProvideSpeech.Builder builderM4677toBuilder = provideSpeech.m4677toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM4677toBuilder, "this.toBuilder()");
        ProvideSpeechKt.Dsl dsl_create = companion._create(builderM4677toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final Speech.Dialog getDialogOrNull(Speech.ProvideSpeechOrBuilder provideSpeechOrBuilder) {
        Intrinsics.checkNotNullParameter(provideSpeechOrBuilder, "<this>");
        if (provideSpeechOrBuilder.hasDialog()) {
            return provideSpeechOrBuilder.getDialog();
        }
        return null;
    }
}
