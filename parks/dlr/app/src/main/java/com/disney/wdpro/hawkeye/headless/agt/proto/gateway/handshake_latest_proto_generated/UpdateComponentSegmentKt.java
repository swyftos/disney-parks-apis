package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import com.google.protobuf.v2;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/UpdateComponentSegmentKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UpdateComponentSegmentKt {

    @NotNull
    public static final UpdateComponentSegmentKt INSTANCE = new UpdateComponentSegmentKt();

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0017\u001a\u00020\u0010J\u0006\u0010\u001b\u001a\u00020\u0010J\u0006\u0010\u001f\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0018\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R$\u0010\u001c\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u000e¨\u0006!"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/UpdateComponentSegmentKt$Dsl;", StringUtils.EMPTY, "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$UpdateComponentSegment$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$UpdateComponentSegment$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$UpdateComponentSegment;", "value", StringUtils.EMPTY, "componentName", "getComponentName", "()Ljava/lang/String;", "setComponentName", "(Ljava/lang/String;)V", "clearComponentName", StringUtils.EMPTY, StringUtils.EMPTY, "componentOffset", "getComponentOffset", "()I", "setComponentOffset", "(I)V", "clearComponentOffset", "segmentSize", "getSegmentSize", "setSegmentSize", "clearSegmentSize", "segmentSignature", "getSegmentSignature", "setSegmentSignature", "clearSegmentSignature", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final Firmware.UpdateComponentSegment.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/UpdateComponentSegmentKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/UpdateComponentSegmentKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$UpdateComponentSegment$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Firmware.UpdateComponentSegment.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(Firmware.UpdateComponentSegment.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ Firmware.UpdateComponentSegment _build() throws v2 {
            Firmware.UpdateComponentSegment updateComponentSegmentM4160build = this._builder.m4160build();
            Intrinsics.checkNotNullExpressionValue(updateComponentSegmentM4160build, "build(...)");
            return updateComponentSegmentM4160build;
        }

        public final void clearComponentName() {
            this._builder.clearComponentName();
        }

        public final void clearComponentOffset() {
            this._builder.clearComponentOffset();
        }

        public final void clearSegmentSignature() {
            this._builder.clearSegmentSignature();
        }

        public final void clearSegmentSize() {
            this._builder.clearSegmentSize();
        }

        @JvmName(name = "getComponentName")
        @NotNull
        public final String getComponentName() {
            String componentName = this._builder.getComponentName();
            Intrinsics.checkNotNullExpressionValue(componentName, "getComponentName(...)");
            return componentName;
        }

        @JvmName(name = "getComponentOffset")
        public final int getComponentOffset() {
            return this._builder.getComponentOffset();
        }

        @JvmName(name = "getSegmentSignature")
        @NotNull
        public final String getSegmentSignature() {
            String segmentSignature = this._builder.getSegmentSignature();
            Intrinsics.checkNotNullExpressionValue(segmentSignature, "getSegmentSignature(...)");
            return segmentSignature;
        }

        @JvmName(name = "getSegmentSize")
        public final int getSegmentSize() {
            return this._builder.getSegmentSize();
        }

        @JvmName(name = "setComponentName")
        public final void setComponentName(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setComponentName(str);
        }

        @JvmName(name = "setComponentOffset")
        public final void setComponentOffset(int i) {
            this._builder.setComponentOffset(i);
        }

        @JvmName(name = "setSegmentSignature")
        public final void setSegmentSignature(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setSegmentSignature(str);
        }

        @JvmName(name = "setSegmentSize")
        public final void setSegmentSize(int i) {
            this._builder.setSegmentSize(i);
        }

        private Dsl(Firmware.UpdateComponentSegment.Builder builder) {
            this._builder = builder;
        }
    }

    private UpdateComponentSegmentKt() {
    }
}
