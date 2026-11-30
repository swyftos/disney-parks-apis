package com.disney.wdpro.hawkeye.headless.agt.proto.disney;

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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayCustomAnimationDirectivePayloadKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PlayCustomAnimationDirectivePayloadKt {

    @NotNull
    public static final PlayCustomAnimationDirectivePayloadKt INSTANCE = new PlayCustomAnimationDirectivePayloadKt();

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001.B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000bJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000bJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R$\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00198G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010!\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00198G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR$\u0010$\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00198G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR$\u0010*\u001a\u00020%2\u0006\u0010\u0013\u001a\u00020%8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010-\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00198G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b+\u0010\u001b\"\u0004\b,\u0010\u001d¨\u0006/"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayCustomAnimationDirectivePayloadKt$Dsl;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayCustomAnimationDirectivePayload$Builder;", "_builder", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayCustomAnimationDirectivePayload$Builder;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayCustomAnimationDirectivePayload;", "_build", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayCustomAnimationDirectivePayload;", StringUtils.EMPTY, "clearType", "()V", "clearOffsetInMilliseconds", "clearLayer", "clearLoop", "clearData", "clearAfterglowTimeoutMs", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayCustomAnimationDirectivePayload$Builder;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayCustomAnimationDirectivePayload$AnimationType;", "value", "getType", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayCustomAnimationDirectivePayload$AnimationType;", "setType", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayCustomAnimationDirectivePayload$AnimationType;)V", "type", StringUtils.EMPTY, "getOffsetInMilliseconds", "()I", "setOffsetInMilliseconds", "(I)V", "offsetInMilliseconds", "getLayer", "setLayer", "layer", "getLoop", "setLoop", "loop", "Lcom/google/protobuf/j;", "getData", "()Lcom/google/protobuf/j;", "setData", "(Lcom/google/protobuf/j;)V", "data", "getAfterglowTimeoutMs", "setAfterglowTimeoutMs", "afterglowTimeoutMs", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final Messages.PlayCustomAnimationDirectivePayload.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayCustomAnimationDirectivePayloadKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayCustomAnimationDirectivePayloadKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayCustomAnimationDirectivePayload$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Messages.PlayCustomAnimationDirectivePayload.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(Messages.PlayCustomAnimationDirectivePayload.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ Messages.PlayCustomAnimationDirectivePayload _build() throws v2 {
            Messages.PlayCustomAnimationDirectivePayload playCustomAnimationDirectivePayloadM1936build = this._builder.m1936build();
            Intrinsics.checkNotNullExpressionValue(playCustomAnimationDirectivePayloadM1936build, "build(...)");
            return playCustomAnimationDirectivePayloadM1936build;
        }

        public final void clearAfterglowTimeoutMs() {
            this._builder.clearAfterglowTimeoutMs();
        }

        public final void clearData() {
            this._builder.clearData();
        }

        public final void clearLayer() {
            this._builder.clearLayer();
        }

        public final void clearLoop() {
            this._builder.clearLoop();
        }

        public final void clearOffsetInMilliseconds() {
            this._builder.clearOffsetInMilliseconds();
        }

        public final void clearType() {
            this._builder.clearType();
        }

        @JvmName(name = "getAfterglowTimeoutMs")
        public final int getAfterglowTimeoutMs() {
            return this._builder.getAfterglowTimeoutMs();
        }

        @JvmName(name = "getData")
        @NotNull
        public final j getData() {
            j data = this._builder.getData();
            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
            return data;
        }

        @JvmName(name = "getLayer")
        public final int getLayer() {
            return this._builder.getLayer();
        }

        @JvmName(name = "getLoop")
        public final int getLoop() {
            return this._builder.getLoop();
        }

        @JvmName(name = "getOffsetInMilliseconds")
        public final int getOffsetInMilliseconds() {
            return this._builder.getOffsetInMilliseconds();
        }

        @JvmName(name = "getType")
        @NotNull
        public final Messages.PlayCustomAnimationDirectivePayload.AnimationType getType() {
            Messages.PlayCustomAnimationDirectivePayload.AnimationType type = this._builder.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            return type;
        }

        @JvmName(name = "setAfterglowTimeoutMs")
        public final void setAfterglowTimeoutMs(int i) {
            this._builder.setAfterglowTimeoutMs(i);
        }

        @JvmName(name = "setData")
        public final void setData(@NotNull j jVar) {
            Intrinsics.checkNotNullParameter(jVar, "value");
            this._builder.setData(jVar);
        }

        @JvmName(name = "setLayer")
        public final void setLayer(int i) {
            this._builder.setLayer(i);
        }

        @JvmName(name = "setLoop")
        public final void setLoop(int i) {
            this._builder.setLoop(i);
        }

        @JvmName(name = "setOffsetInMilliseconds")
        public final void setOffsetInMilliseconds(int i) {
            this._builder.setOffsetInMilliseconds(i);
        }

        @JvmName(name = "setType")
        public final void setType(@NotNull Messages.PlayCustomAnimationDirectivePayload.AnimationType animationType) {
            Intrinsics.checkNotNullParameter(animationType, "value");
            this._builder.setType(animationType);
        }

        private Dsl(Messages.PlayCustomAnimationDirectivePayload.Builder builder) {
            this._builder = builder;
        }
    }

    private PlayCustomAnimationDirectivePayloadKt() {
    }
}
