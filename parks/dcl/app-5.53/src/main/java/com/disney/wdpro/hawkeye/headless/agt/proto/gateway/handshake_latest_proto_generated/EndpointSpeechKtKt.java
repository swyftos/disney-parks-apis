package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EndpointSpeechKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0005\u001a\u00020\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0087\bø\u0001\u0000¢\u0006\u0002\b\f\u001a)\u0010\r\u001a\u00020\u0006*\u00020\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0086\bø\u0001\u0000\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"dialogOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$Dialog;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$EndpointSpeechOrBuilder;", "getDialogOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$EndpointSpeechOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$Dialog;", "endpointSpeech", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$EndpointSpeech;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/EndpointSpeechKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializeendpointSpeech", "copy", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class EndpointSpeechKtKt {
    @JvmName(name = "-initializeendpointSpeech")
    /* JADX INFO: renamed from: -initializeendpointSpeech, reason: not valid java name */
    public static final Speech.EndpointSpeech m3880initializeendpointSpeech(Function1<? super EndpointSpeechKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        EndpointSpeechKt.Dsl.Companion companion = EndpointSpeechKt.Dsl.INSTANCE;
        Speech.EndpointSpeech.Builder builderNewBuilder = Speech.EndpointSpeech.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        EndpointSpeechKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Speech.EndpointSpeech copy(Speech.EndpointSpeech endpointSpeech, Function1<? super EndpointSpeechKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(endpointSpeech, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        EndpointSpeechKt.Dsl.Companion companion = EndpointSpeechKt.Dsl.INSTANCE;
        Speech.EndpointSpeech.Builder builderM4589toBuilder = endpointSpeech.m4589toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM4589toBuilder, "this.toBuilder()");
        EndpointSpeechKt.Dsl dsl_create = companion._create(builderM4589toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final Speech.Dialog getDialogOrNull(Speech.EndpointSpeechOrBuilder endpointSpeechOrBuilder) {
        Intrinsics.checkNotNullParameter(endpointSpeechOrBuilder, "<this>");
        if (endpointSpeechOrBuilder.hasDialog()) {
            return endpointSpeechOrBuilder.getDialog();
        }
        return null;
    }
}
