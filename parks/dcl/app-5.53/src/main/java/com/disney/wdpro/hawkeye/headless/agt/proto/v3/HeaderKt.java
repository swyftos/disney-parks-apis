package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HeaderKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HeaderKt {
    public static final HeaderKt INSTANCE = new HeaderKt();

    /* JADX INFO: compiled from: HeaderKt.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u001b\u001a\u00020\u001cH\u0001J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\u001eJ\u0006\u0010 \u001a\u00020\u001eJ\u0006\u0010!\u001a\u00020\u001eJ\u0006\u0010\"\u001a\u00020\u001eJ\u0006\u0010#\u001a\u00020\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR$\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR$\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR$\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000bR$\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\t\"\u0004\b\u001a\u0010\u000b¨\u0006%"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderOuterClass$Header$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderOuterClass$Header$Builder;)V", "value", "", "correlationToken", "getCorrelationToken", "()Ljava/lang/String;", "setCorrelationToken", "(Ljava/lang/String;)V", "instance", "getInstance", "setInstance", "messageId", "getMessageId", "setMessageId", "name", "getName", "setName", "namespace", "getNamespace", "setNamespace", "payloadVersion", "getPayloadVersion", "setPayloadVersion", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderOuterClass$Header;", "clearCorrelationToken", "", "clearInstance", "clearMessageId", "clearName", "clearNamespace", "clearPayloadVersion", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final HeaderOuterClass.Header.Builder _builder;

        public /* synthetic */ Dsl(HeaderOuterClass.Header.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(HeaderOuterClass.Header.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: HeaderKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderOuterClass$Header$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(HeaderOuterClass.Header.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ HeaderOuterClass.Header _build() throws UninitializedMessageException {
            HeaderOuterClass.Header headerM9098build = this._builder.m9098build();
            Intrinsics.checkNotNullExpressionValue(headerM9098build, "_builder.build()");
            return headerM9098build;
        }

        @JvmName(name = "getNamespace")
        public final String getNamespace() {
            String namespace = this._builder.getNamespace();
            Intrinsics.checkNotNullExpressionValue(namespace, "_builder.getNamespace()");
            return namespace;
        }

        @JvmName(name = "setNamespace")
        public final void setNamespace(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setNamespace(value);
        }

        public final void clearNamespace() {
            this._builder.clearNamespace();
        }

        @JvmName(name = "getName")
        public final String getName() {
            String name = this._builder.getName();
            Intrinsics.checkNotNullExpressionValue(name, "_builder.getName()");
            return name;
        }

        @JvmName(name = "setName")
        public final void setName(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setName(value);
        }

        public final void clearName() {
            this._builder.clearName();
        }

        @JvmName(name = "getMessageId")
        public final String getMessageId() {
            String messageId = this._builder.getMessageId();
            Intrinsics.checkNotNullExpressionValue(messageId, "_builder.getMessageId()");
            return messageId;
        }

        @JvmName(name = "setMessageId")
        public final void setMessageId(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setMessageId(value);
        }

        public final void clearMessageId() {
            this._builder.clearMessageId();
        }

        @JvmName(name = "getCorrelationToken")
        public final String getCorrelationToken() {
            String correlationToken = this._builder.getCorrelationToken();
            Intrinsics.checkNotNullExpressionValue(correlationToken, "_builder.getCorrelationToken()");
            return correlationToken;
        }

        @JvmName(name = "setCorrelationToken")
        public final void setCorrelationToken(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setCorrelationToken(value);
        }

        public final void clearCorrelationToken() {
            this._builder.clearCorrelationToken();
        }

        @JvmName(name = "getPayloadVersion")
        public final String getPayloadVersion() {
            String payloadVersion = this._builder.getPayloadVersion();
            Intrinsics.checkNotNullExpressionValue(payloadVersion, "_builder.getPayloadVersion()");
            return payloadVersion;
        }

        @JvmName(name = "setPayloadVersion")
        public final void setPayloadVersion(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setPayloadVersion(value);
        }

        public final void clearPayloadVersion() {
            this._builder.clearPayloadVersion();
        }

        @JvmName(name = "getInstance")
        public final String getInstance() {
            String builder = this._builder.getInstance();
            Intrinsics.checkNotNullExpressionValue(builder, "_builder.getInstance()");
            return builder;
        }

        @JvmName(name = "setInstance")
        public final void setInstance(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setInstance(value);
        }

        public final void clearInstance() {
            this._builder.clearInstance();
        }
    }

    private HeaderKt() {
    }
}
