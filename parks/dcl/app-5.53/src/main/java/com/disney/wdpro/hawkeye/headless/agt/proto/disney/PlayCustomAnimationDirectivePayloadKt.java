package com.disney.wdpro.hawkeye.headless.agt.proto.disney;

import com.google.protobuf.ByteString;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlayCustomAnimationDirectivePayloadKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayCustomAnimationDirectivePayloadKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PlayCustomAnimationDirectivePayloadKt {
    public static final PlayCustomAnimationDirectivePayloadKt INSTANCE = new PlayCustomAnimationDirectivePayloadKt();

    /* JADX INFO: compiled from: PlayCustomAnimationDirectivePayloadKt.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010!\u001a\u00020\"H\u0001J\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020$J\u0006\u0010&\u001a\u00020$J\u0006\u0010'\u001a\u00020$J\u0006\u0010(\u001a\u00020$J\u0006\u0010)\u001a\u00020$R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR$\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000bR$\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\t\"\u0004\b\u001a\u0010\u000bR$\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u001b8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006+"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayCustomAnimationDirectivePayloadKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayCustomAnimationDirectivePayload$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayCustomAnimationDirectivePayload$Builder;)V", "value", "", "afterglowTimeoutMs", "getAfterglowTimeoutMs", "()I", "setAfterglowTimeoutMs", "(I)V", "Lcom/google/protobuf/ByteString;", "data", "getData", "()Lcom/google/protobuf/ByteString;", "setData", "(Lcom/google/protobuf/ByteString;)V", "layer", "getLayer", "setLayer", "loop", "getLoop", "setLoop", "offsetInMilliseconds", "getOffsetInMilliseconds", "setOffsetInMilliseconds", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayCustomAnimationDirectivePayload$AnimationType;", "type", "getType", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayCustomAnimationDirectivePayload$AnimationType;", "setType", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayCustomAnimationDirectivePayload$AnimationType;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayCustomAnimationDirectivePayload;", "clearAfterglowTimeoutMs", "", "clearData", "clearLayer", "clearLoop", "clearOffsetInMilliseconds", "clearType", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Messages.PlayCustomAnimationDirectivePayload.Builder _builder;

        public /* synthetic */ Dsl(Messages.PlayCustomAnimationDirectivePayload.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(Messages.PlayCustomAnimationDirectivePayload.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: PlayCustomAnimationDirectivePayloadKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayCustomAnimationDirectivePayloadKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayCustomAnimationDirectivePayloadKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayCustomAnimationDirectivePayload$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Messages.PlayCustomAnimationDirectivePayload.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ Messages.PlayCustomAnimationDirectivePayload _build() throws UninitializedMessageException {
            Messages.PlayCustomAnimationDirectivePayload playCustomAnimationDirectivePayloadM1904build = this._builder.m1904build();
            Intrinsics.checkNotNullExpressionValue(playCustomAnimationDirectivePayloadM1904build, "_builder.build()");
            return playCustomAnimationDirectivePayloadM1904build;
        }

        @JvmName(name = "getType")
        public final Messages.PlayCustomAnimationDirectivePayload.AnimationType getType() {
            Messages.PlayCustomAnimationDirectivePayload.AnimationType type = this._builder.getType();
            Intrinsics.checkNotNullExpressionValue(type, "_builder.getType()");
            return type;
        }

        @JvmName(name = "setType")
        public final void setType(Messages.PlayCustomAnimationDirectivePayload.AnimationType value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setType(value);
        }

        public final void clearType() {
            this._builder.clearType();
        }

        @JvmName(name = "getOffsetInMilliseconds")
        public final int getOffsetInMilliseconds() {
            return this._builder.getOffsetInMilliseconds();
        }

        @JvmName(name = "setOffsetInMilliseconds")
        public final void setOffsetInMilliseconds(int i) {
            this._builder.setOffsetInMilliseconds(i);
        }

        public final void clearOffsetInMilliseconds() {
            this._builder.clearOffsetInMilliseconds();
        }

        @JvmName(name = "getLayer")
        public final int getLayer() {
            return this._builder.getLayer();
        }

        @JvmName(name = "setLayer")
        public final void setLayer(int i) {
            this._builder.setLayer(i);
        }

        public final void clearLayer() {
            this._builder.clearLayer();
        }

        @JvmName(name = "getLoop")
        public final int getLoop() {
            return this._builder.getLoop();
        }

        @JvmName(name = "setLoop")
        public final void setLoop(int i) {
            this._builder.setLoop(i);
        }

        public final void clearLoop() {
            this._builder.clearLoop();
        }

        @JvmName(name = "getData")
        public final ByteString getData() {
            ByteString data = this._builder.getData();
            Intrinsics.checkNotNullExpressionValue(data, "_builder.getData()");
            return data;
        }

        @JvmName(name = "setData")
        public final void setData(ByteString value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setData(value);
        }

        public final void clearData() {
            this._builder.clearData();
        }

        @JvmName(name = "getAfterglowTimeoutMs")
        public final int getAfterglowTimeoutMs() {
            return this._builder.getAfterglowTimeoutMs();
        }

        @JvmName(name = "setAfterglowTimeoutMs")
        public final void setAfterglowTimeoutMs(int i) {
            this._builder.setAfterglowTimeoutMs(i);
        }

        public final void clearAfterglowTimeoutMs() {
            this._builder.clearAfterglowTimeoutMs();
        }
    }

    private PlayCustomAnimationDirectivePayloadKt() {
    }
}
