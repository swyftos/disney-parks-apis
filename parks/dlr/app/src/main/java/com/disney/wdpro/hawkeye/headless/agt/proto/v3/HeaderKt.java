package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import com.google.protobuf.v2;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HeaderKt {

    @NotNull
    public static final HeaderKt INSTANCE = new HeaderKt();

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0016\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0014\u001a\u00020\u0010J\u0006\u0010\u0018\u001a\u00020\u0010J\u0006\u0010\u001c\u001a\u00020\u0010J\u0006\u0010 \u001a\u00020\u0010J\u0006\u0010$\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0011\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\f\"\u0004\b\u0013\u0010\u000eR$\u0010\u0015\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR$\u0010\u0019\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u000eR$\u0010\u001d\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\f\"\u0004\b\u001f\u0010\u000eR$\u0010!\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010\f\"\u0004\b#\u0010\u000e¨\u0006&"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderKt$Dsl;", StringUtils.EMPTY, "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderOuterClass$Header$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderOuterClass$Header$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderOuterClass$Header;", "value", StringUtils.EMPTY, "namespace", "getNamespace", "()Ljava/lang/String;", "setNamespace", "(Ljava/lang/String;)V", "clearNamespace", StringUtils.EMPTY, "name", "getName", "setName", "clearName", "messageId", "getMessageId", "setMessageId", "clearMessageId", "correlationToken", "getCorrelationToken", "setCorrelationToken", "clearCorrelationToken", "payloadVersion", "getPayloadVersion", "setPayloadVersion", "clearPayloadVersion", "instance", "getInstance", "setInstance", "clearInstance", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final HeaderOuterClass.Header.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderOuterClass$Header$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(HeaderOuterClass.Header.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(HeaderOuterClass.Header.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ HeaderOuterClass.Header _build() throws v2 {
            HeaderOuterClass.Header headerM8781build = this._builder.m8781build();
            Intrinsics.checkNotNullExpressionValue(headerM8781build, "build(...)");
            return headerM8781build;
        }

        public final void clearCorrelationToken() {
            this._builder.clearCorrelationToken();
        }

        public final void clearInstance() {
            this._builder.clearInstance();
        }

        public final void clearMessageId() {
            this._builder.clearMessageId();
        }

        public final void clearName() {
            this._builder.clearName();
        }

        public final void clearNamespace() {
            this._builder.clearNamespace();
        }

        public final void clearPayloadVersion() {
            this._builder.clearPayloadVersion();
        }

        @JvmName(name = "getCorrelationToken")
        @NotNull
        public final String getCorrelationToken() {
            String correlationToken = this._builder.getCorrelationToken();
            Intrinsics.checkNotNullExpressionValue(correlationToken, "getCorrelationToken(...)");
            return correlationToken;
        }

        @JvmName(name = "getInstance")
        @NotNull
        public final String getInstance() {
            String builder = this._builder.getInstance();
            Intrinsics.checkNotNullExpressionValue(builder, "getInstance(...)");
            return builder;
        }

        @JvmName(name = "getMessageId")
        @NotNull
        public final String getMessageId() {
            String messageId = this._builder.getMessageId();
            Intrinsics.checkNotNullExpressionValue(messageId, "getMessageId(...)");
            return messageId;
        }

        @JvmName(name = "getName")
        @NotNull
        public final String getName() {
            String name = this._builder.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return name;
        }

        @JvmName(name = "getNamespace")
        @NotNull
        public final String getNamespace() {
            String namespace = this._builder.getNamespace();
            Intrinsics.checkNotNullExpressionValue(namespace, "getNamespace(...)");
            return namespace;
        }

        @JvmName(name = "getPayloadVersion")
        @NotNull
        public final String getPayloadVersion() {
            String payloadVersion = this._builder.getPayloadVersion();
            Intrinsics.checkNotNullExpressionValue(payloadVersion, "getPayloadVersion(...)");
            return payloadVersion;
        }

        @JvmName(name = "setCorrelationToken")
        public final void setCorrelationToken(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setCorrelationToken(str);
        }

        @JvmName(name = "setInstance")
        public final void setInstance(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setInstance(str);
        }

        @JvmName(name = "setMessageId")
        public final void setMessageId(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setMessageId(str);
        }

        @JvmName(name = "setName")
        public final void setName(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setName(str);
        }

        @JvmName(name = "setNamespace")
        public final void setNamespace(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setNamespace(str);
        }

        @JvmName(name = "setPayloadVersion")
        public final void setPayloadVersion(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setPayloadVersion(str);
        }

        private Dsl(HeaderOuterClass.Header.Builder builder) {
            this._builder = builder;
        }
    }

    private HeaderKt() {
    }
}
