package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import com.google.protobuf.j;
import com.google.protobuf.v2;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EnvelopeKt {

    @NotNull
    public static final EnvelopeKt INSTANCE = new EnvelopeKt();

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001.B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u000bJ\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R$\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010!\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u001c8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010'\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\"8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010-\u001a\u00020(2\u0006\u0010\u0016\u001a\u00020(8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeKt$Dsl;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeOuterClass$Envelope$Builder;", "_builder", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeOuterClass$Envelope$Builder;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeOuterClass$Envelope;", "_build", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeOuterClass$Envelope;", StringUtils.EMPTY, "clearHeader", "()V", StringUtils.EMPTY, "hasHeader", "()Z", "clearEndpoint", "hasEndpoint", "clearPayload", "clearContext", "hasContext", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeOuterClass$Envelope$Builder;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderOuterClass$Header;", "value", "getHeader", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderOuterClass$Header;", "setHeader", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderOuterClass$Header;)V", "header", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointOuterClass$Endpoint;", "getEndpoint", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointOuterClass$Endpoint;", "setEndpoint", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointOuterClass$Endpoint;)V", "endpoint", "Lcom/google/protobuf/j;", "getPayload", "()Lcom/google/protobuf/j;", "setPayload", "(Lcom/google/protobuf/j;)V", "payload", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ContextOuterClass$Context;", "getContext", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ContextOuterClass$Context;", "setContext", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ContextOuterClass$Context;)V", "context", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final EnvelopeOuterClass.Envelope.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeOuterClass$Envelope$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(EnvelopeOuterClass.Envelope.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(EnvelopeOuterClass.Envelope.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ EnvelopeOuterClass.Envelope _build() throws v2 {
            EnvelopeOuterClass.Envelope envelopeM8738build = this._builder.m8738build();
            Intrinsics.checkNotNullExpressionValue(envelopeM8738build, "build(...)");
            return envelopeM8738build;
        }

        public final void clearContext() {
            this._builder.clearContext();
        }

        public final void clearEndpoint() {
            this._builder.clearEndpoint();
        }

        public final void clearHeader() {
            this._builder.clearHeader();
        }

        public final void clearPayload() {
            this._builder.clearPayload();
        }

        @JvmName(name = "getContext")
        @NotNull
        public final ContextOuterClass.Context getContext() {
            ContextOuterClass.Context context = this._builder.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return context;
        }

        @JvmName(name = "getEndpoint")
        @NotNull
        public final EndpointOuterClass.Endpoint getEndpoint() {
            EndpointOuterClass.Endpoint endpoint = this._builder.getEndpoint();
            Intrinsics.checkNotNullExpressionValue(endpoint, "getEndpoint(...)");
            return endpoint;
        }

        @JvmName(name = "getHeader")
        @NotNull
        public final HeaderOuterClass.Header getHeader() {
            HeaderOuterClass.Header header = this._builder.getHeader();
            Intrinsics.checkNotNullExpressionValue(header, "getHeader(...)");
            return header;
        }

        @JvmName(name = "getPayload")
        @NotNull
        public final j getPayload() {
            j payload = this._builder.getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            return payload;
        }

        public final boolean hasContext() {
            return this._builder.hasContext();
        }

        public final boolean hasEndpoint() {
            return this._builder.hasEndpoint();
        }

        public final boolean hasHeader() {
            return this._builder.hasHeader();
        }

        @JvmName(name = "setContext")
        public final void setContext(@NotNull ContextOuterClass.Context context) {
            Intrinsics.checkNotNullParameter(context, "value");
            this._builder.setContext(context);
        }

        @JvmName(name = "setEndpoint")
        public final void setEndpoint(@NotNull EndpointOuterClass.Endpoint endpoint) {
            Intrinsics.checkNotNullParameter(endpoint, "value");
            this._builder.setEndpoint(endpoint);
        }

        @JvmName(name = "setHeader")
        public final void setHeader(@NotNull HeaderOuterClass.Header header) {
            Intrinsics.checkNotNullParameter(header, "value");
            this._builder.setHeader(header);
        }

        @JvmName(name = "setPayload")
        public final void setPayload(@NotNull j jVar) {
            Intrinsics.checkNotNullParameter(jVar, "value");
            this._builder.setPayload(jVar);
        }

        private Dsl(EnvelopeOuterClass.Envelope.Builder builder) {
            this._builder = builder;
        }
    }

    private EnvelopeKt() {
    }
}
