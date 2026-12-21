package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import com.google.protobuf.ByteString;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnvelopeKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EnvelopeKt {
    public static final EnvelopeKt INSTANCE = new EnvelopeKt();

    /* JADX INFO: compiled from: EnvelopeKt.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u001e\u001a\u00020\u001fH\u0001J\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020!J\u0006\u0010#\u001a\u00020!J\u0006\u0010$\u001a\u00020!J\u0006\u0010%\u001a\u00020&J\u0006\u0010'\u001a\u00020&J\u0006\u0010(\u001a\u00020&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006*"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeOuterClass$Envelope$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeOuterClass$Envelope$Builder;)V", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ContextOuterClass$Context;", "context", "getContext", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ContextOuterClass$Context;", "setContext", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ContextOuterClass$Context;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointOuterClass$Endpoint;", "endpoint", "getEndpoint", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointOuterClass$Endpoint;", "setEndpoint", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointOuterClass$Endpoint;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderOuterClass$Header;", "header", "getHeader", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderOuterClass$Header;", "setHeader", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderOuterClass$Header;)V", "Lcom/google/protobuf/ByteString;", "payload", "getPayload", "()Lcom/google/protobuf/ByteString;", "setPayload", "(Lcom/google/protobuf/ByteString;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeOuterClass$Envelope;", "clearContext", "", "clearEndpoint", "clearHeader", "clearPayload", "hasContext", "", "hasEndpoint", "hasHeader", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final EnvelopeOuterClass.Envelope.Builder _builder;

        public /* synthetic */ Dsl(EnvelopeOuterClass.Envelope.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(EnvelopeOuterClass.Envelope.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: EnvelopeKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeOuterClass$Envelope$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(EnvelopeOuterClass.Envelope.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ EnvelopeOuterClass.Envelope _build() throws UninitializedMessageException {
            EnvelopeOuterClass.Envelope envelopeM9053build = this._builder.m9053build();
            Intrinsics.checkNotNullExpressionValue(envelopeM9053build, "_builder.build()");
            return envelopeM9053build;
        }

        @JvmName(name = "getHeader")
        public final HeaderOuterClass.Header getHeader() {
            HeaderOuterClass.Header header = this._builder.getHeader();
            Intrinsics.checkNotNullExpressionValue(header, "_builder.getHeader()");
            return header;
        }

        @JvmName(name = "setHeader")
        public final void setHeader(HeaderOuterClass.Header value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setHeader(value);
        }

        public final void clearHeader() {
            this._builder.clearHeader();
        }

        public final boolean hasHeader() {
            return this._builder.hasHeader();
        }

        @JvmName(name = "getEndpoint")
        public final EndpointOuterClass.Endpoint getEndpoint() {
            EndpointOuterClass.Endpoint endpoint = this._builder.getEndpoint();
            Intrinsics.checkNotNullExpressionValue(endpoint, "_builder.getEndpoint()");
            return endpoint;
        }

        @JvmName(name = "setEndpoint")
        public final void setEndpoint(EndpointOuterClass.Endpoint value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setEndpoint(value);
        }

        public final void clearEndpoint() {
            this._builder.clearEndpoint();
        }

        public final boolean hasEndpoint() {
            return this._builder.hasEndpoint();
        }

        @JvmName(name = "getPayload")
        public final ByteString getPayload() {
            ByteString payload = this._builder.getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "_builder.getPayload()");
            return payload;
        }

        @JvmName(name = "setPayload")
        public final void setPayload(ByteString value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setPayload(value);
        }

        public final void clearPayload() {
            this._builder.clearPayload();
        }

        @JvmName(name = "getContext")
        public final ContextOuterClass.Context getContext() {
            ContextOuterClass.Context context = this._builder.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "_builder.getContext()");
            return context;
        }

        @JvmName(name = "setContext")
        public final void setContext(ContextOuterClass.Context value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setContext(value);
        }

        public final void clearContext() {
            this._builder.clearContext();
        }

        public final boolean hasContext() {
            return this._builder.hasContext();
        }
    }

    private EnvelopeKt() {
    }
}
