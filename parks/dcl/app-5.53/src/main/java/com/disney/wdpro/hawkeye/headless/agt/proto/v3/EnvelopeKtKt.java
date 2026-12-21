package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnvelopeKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\r\u001a\u00020\u000e2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0002\b\u0013H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0014\u001a)\u0010\u0015\u001a\u00020\u000e*\u00020\u000e2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0002\b\u0013H\u0086\bø\u0001\u0000\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0017\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0016"}, d2 = {"contextOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ContextOuterClass$Context;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeOuterClass$EnvelopeOrBuilder;", "getContextOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeOuterClass$EnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ContextOuterClass$Context;", "endpointOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointOuterClass$Endpoint;", "getEndpointOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeOuterClass$EnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointOuterClass$Endpoint;", "headerOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderOuterClass$Header;", "getHeaderOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeOuterClass$EnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderOuterClass$Header;", "envelope", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeOuterClass$Envelope;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializeenvelope", "copy", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class EnvelopeKtKt {
    @JvmName(name = "-initializeenvelope")
    /* JADX INFO: renamed from: -initializeenvelope, reason: not valid java name */
    public static final EnvelopeOuterClass.Envelope m9041initializeenvelope(Function1<? super EnvelopeKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        EnvelopeKt.Dsl.Companion companion = EnvelopeKt.Dsl.INSTANCE;
        EnvelopeOuterClass.Envelope.Builder builderNewBuilder = EnvelopeOuterClass.Envelope.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        EnvelopeKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ EnvelopeOuterClass.Envelope copy(EnvelopeOuterClass.Envelope envelope, Function1<? super EnvelopeKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(envelope, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        EnvelopeKt.Dsl.Companion companion = EnvelopeKt.Dsl.INSTANCE;
        EnvelopeOuterClass.Envelope.Builder builderM9048toBuilder = envelope.m9048toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM9048toBuilder, "this.toBuilder()");
        EnvelopeKt.Dsl dsl_create = companion._create(builderM9048toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final HeaderOuterClass.Header getHeaderOrNull(EnvelopeOuterClass.EnvelopeOrBuilder envelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(envelopeOrBuilder, "<this>");
        if (envelopeOrBuilder.hasHeader()) {
            return envelopeOrBuilder.getHeader();
        }
        return null;
    }

    public static final EndpointOuterClass.Endpoint getEndpointOrNull(EnvelopeOuterClass.EnvelopeOrBuilder envelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(envelopeOrBuilder, "<this>");
        if (envelopeOrBuilder.hasEndpoint()) {
            return envelopeOrBuilder.getEndpoint();
        }
        return null;
    }

    public static final ContextOuterClass.Context getContextOrNull(EnvelopeOuterClass.EnvelopeOrBuilder envelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(envelopeOrBuilder, "<this>");
        if (envelopeOrBuilder.hasContext()) {
            return envelopeOrBuilder.getContext();
        }
        return null;
    }
}
