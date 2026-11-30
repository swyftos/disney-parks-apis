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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/GestureListenWithFeedbackDirectivePayloadKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GestureListenWithFeedbackDirectivePayloadKt {

    @NotNull
    public static final GestureListenWithFeedbackDirectivePayloadKt INSTANCE = new GestureListenWithFeedbackDirectivePayloadKt();

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000bJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR$\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R$\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R$\u0010\"\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u001d8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/GestureListenWithFeedbackDirectivePayloadKt$Dsl;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$GestureListenWithFeedbackDirectivePayload$Builder;", "_builder", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$GestureListenWithFeedbackDirectivePayload$Builder;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$GestureListenWithFeedbackDirectivePayload;", "_build", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$GestureListenWithFeedbackDirectivePayload;", StringUtils.EMPTY, "clearGestureBitmap", "()V", "clearSlotId", "clearLoop", "clearDbeaconData", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$GestureListenWithFeedbackDirectivePayload$Builder;", StringUtils.EMPTY, "value", "getGestureBitmap", "()I", "setGestureBitmap", "(I)V", "gestureBitmap", "getSlotId", "setSlotId", "slotId", "getLoop", "setLoop", "loop", "Lcom/google/protobuf/j;", "getDbeaconData", "()Lcom/google/protobuf/j;", "setDbeaconData", "(Lcom/google/protobuf/j;)V", "dbeaconData", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final Messages.GestureListenWithFeedbackDirectivePayload.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/GestureListenWithFeedbackDirectivePayloadKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/GestureListenWithFeedbackDirectivePayloadKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$GestureListenWithFeedbackDirectivePayload$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Messages.GestureListenWithFeedbackDirectivePayload.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(Messages.GestureListenWithFeedbackDirectivePayload.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ Messages.GestureListenWithFeedbackDirectivePayload _build() throws v2 {
            Messages.GestureListenWithFeedbackDirectivePayload gestureListenWithFeedbackDirectivePayloadM718build = this._builder.m718build();
            Intrinsics.checkNotNullExpressionValue(gestureListenWithFeedbackDirectivePayloadM718build, "build(...)");
            return gestureListenWithFeedbackDirectivePayloadM718build;
        }

        public final void clearDbeaconData() {
            this._builder.clearDbeaconData();
        }

        public final void clearGestureBitmap() {
            this._builder.clearGestureBitmap();
        }

        public final void clearLoop() {
            this._builder.clearLoop();
        }

        public final void clearSlotId() {
            this._builder.clearSlotId();
        }

        @JvmName(name = "getDbeaconData")
        @NotNull
        public final j getDbeaconData() {
            j dbeaconData = this._builder.getDbeaconData();
            Intrinsics.checkNotNullExpressionValue(dbeaconData, "getDbeaconData(...)");
            return dbeaconData;
        }

        @JvmName(name = "getGestureBitmap")
        public final int getGestureBitmap() {
            return this._builder.getGestureBitmap();
        }

        @JvmName(name = "getLoop")
        public final int getLoop() {
            return this._builder.getLoop();
        }

        @JvmName(name = "getSlotId")
        public final int getSlotId() {
            return this._builder.getSlotId();
        }

        @JvmName(name = "setDbeaconData")
        public final void setDbeaconData(@NotNull j jVar) {
            Intrinsics.checkNotNullParameter(jVar, "value");
            this._builder.setDbeaconData(jVar);
        }

        @JvmName(name = "setGestureBitmap")
        public final void setGestureBitmap(int i) {
            this._builder.setGestureBitmap(i);
        }

        @JvmName(name = "setLoop")
        public final void setLoop(int i) {
            this._builder.setLoop(i);
        }

        @JvmName(name = "setSlotId")
        public final void setSlotId(int i) {
            this._builder.setSlotId(i);
        }

        private Dsl(Messages.GestureListenWithFeedbackDirectivePayload.Builder builder) {
            this._builder = builder;
        }
    }

    private GestureListenWithFeedbackDirectivePayloadKt() {
    }
}
