package com.disney.wdpro.hawkeye.headless.agt.proto.disney;

import com.google.protobuf.ByteString;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GestureListenWithFeedbackDirectivePayloadKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/GestureListenWithFeedbackDirectivePayloadKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GestureListenWithFeedbackDirectivePayloadKt {
    public static final GestureListenWithFeedbackDirectivePayloadKt INSTANCE = new GestureListenWithFeedbackDirectivePayloadKt();

    /* JADX INFO: compiled from: GestureListenWithFeedbackDirectivePayloadKt.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0018\u001a\u00020\u0019H\u0001J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u001bJ\u0006\u0010\u001d\u001a\u00020\u001bJ\u0006\u0010\u001e\u001a\u00020\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R$\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011¨\u0006 "}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/GestureListenWithFeedbackDirectivePayloadKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$GestureListenWithFeedbackDirectivePayload$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$GestureListenWithFeedbackDirectivePayload$Builder;)V", "value", "Lcom/google/protobuf/ByteString;", "dbeaconData", "getDbeaconData", "()Lcom/google/protobuf/ByteString;", "setDbeaconData", "(Lcom/google/protobuf/ByteString;)V", "", "gestureBitmap", "getGestureBitmap", "()I", "setGestureBitmap", "(I)V", "loop", "getLoop", "setLoop", "slotId", "getSlotId", "setSlotId", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$GestureListenWithFeedbackDirectivePayload;", "clearDbeaconData", "", "clearGestureBitmap", "clearLoop", "clearSlotId", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Messages.GestureListenWithFeedbackDirectivePayload.Builder _builder;

        public /* synthetic */ Dsl(Messages.GestureListenWithFeedbackDirectivePayload.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(Messages.GestureListenWithFeedbackDirectivePayload.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: GestureListenWithFeedbackDirectivePayloadKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/GestureListenWithFeedbackDirectivePayloadKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/GestureListenWithFeedbackDirectivePayloadKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$GestureListenWithFeedbackDirectivePayload$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Messages.GestureListenWithFeedbackDirectivePayload.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ Messages.GestureListenWithFeedbackDirectivePayload _build() throws UninitializedMessageException {
            Messages.GestureListenWithFeedbackDirectivePayload gestureListenWithFeedbackDirectivePayloadM713build = this._builder.m713build();
            Intrinsics.checkNotNullExpressionValue(gestureListenWithFeedbackDirectivePayloadM713build, "_builder.build()");
            return gestureListenWithFeedbackDirectivePayloadM713build;
        }

        @JvmName(name = "getGestureBitmap")
        public final int getGestureBitmap() {
            return this._builder.getGestureBitmap();
        }

        @JvmName(name = "setGestureBitmap")
        public final void setGestureBitmap(int i) {
            this._builder.setGestureBitmap(i);
        }

        public final void clearGestureBitmap() {
            this._builder.clearGestureBitmap();
        }

        @JvmName(name = "getSlotId")
        public final int getSlotId() {
            return this._builder.getSlotId();
        }

        @JvmName(name = "setSlotId")
        public final void setSlotId(int i) {
            this._builder.setSlotId(i);
        }

        public final void clearSlotId() {
            this._builder.clearSlotId();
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

        @JvmName(name = "getDbeaconData")
        public final ByteString getDbeaconData() {
            ByteString dbeaconData = this._builder.getDbeaconData();
            Intrinsics.checkNotNullExpressionValue(dbeaconData, "_builder.getDbeaconData()");
            return dbeaconData;
        }

        @JvmName(name = "setDbeaconData")
        public final void setDbeaconData(ByteString value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setDbeaconData(value);
        }

        public final void clearDbeaconData() {
            this._builder.clearDbeaconData();
        }
    }

    private GestureListenWithFeedbackDirectivePayloadKt() {
    }
}
