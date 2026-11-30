package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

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
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\"\u0017\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000f*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u0013*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0016"}, d2 = {"envelope", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeOuterClass$Envelope;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializeenvelope", "copy", "headerOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderOuterClass$Header;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeOuterClass$EnvelopeOrBuilder;", "getHeaderOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeOuterClass$EnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderOuterClass$Header;", "endpointOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointOuterClass$Endpoint;", "getEndpointOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeOuterClass$EnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointOuterClass$Endpoint;", "contextOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ContextOuterClass$Context;", "getContextOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeOuterClass$EnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ContextOuterClass$Context;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEnvelopeKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnvelopeKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n1#2:129\n*E\n"})
public final class EnvelopeKtKt {
    @JvmName(name = "-initializeenvelope")
    @NotNull
    /* JADX INFO: renamed from: -initializeenvelope, reason: not valid java name */
    public static final EnvelopeOuterClass.Envelope m8728initializeenvelope(@NotNull Function1<? super EnvelopeKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        EnvelopeKt.Dsl.Companion companion = EnvelopeKt.Dsl.INSTANCE;
        EnvelopeOuterClass.Envelope.Builder builderNewBuilder = EnvelopeOuterClass.Envelope.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        EnvelopeKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ EnvelopeOuterClass.Envelope copy(EnvelopeOuterClass.Envelope envelope, Function1<? super EnvelopeKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(envelope, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        EnvelopeKt.Dsl.Companion companion = EnvelopeKt.Dsl.INSTANCE;
        EnvelopeOuterClass.Envelope.Builder builderM8734toBuilder = envelope.m8734toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM8734toBuilder, "toBuilder(...)");
        EnvelopeKt.Dsl dsl_create = companion._create(builderM8734toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final ContextOuterClass.Context getContextOrNull(@NotNull EnvelopeOuterClass.EnvelopeOrBuilder envelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(envelopeOrBuilder, "<this>");
        if (envelopeOrBuilder.hasContext()) {
            return envelopeOrBuilder.getContext();
        }
        return null;
    }

    @Nullable
    public static final EndpointOuterClass.Endpoint getEndpointOrNull(@NotNull EnvelopeOuterClass.EnvelopeOrBuilder envelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(envelopeOrBuilder, "<this>");
        if (envelopeOrBuilder.hasEndpoint()) {
            return envelopeOrBuilder.getEndpoint();
        }
        return null;
    }

    @Nullable
    public static final HeaderOuterClass.Header getHeaderOrNull(@NotNull EnvelopeOuterClass.EnvelopeOrBuilder envelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(envelopeOrBuilder, "<this>");
        if (envelopeOrBuilder.hasHeader()) {
            return envelopeOrBuilder.getHeader();
        }
        return null;
    }
}
