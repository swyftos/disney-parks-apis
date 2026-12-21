package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CurrentDeviceModeKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/CurrentDeviceModeKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CurrentDeviceModeKt {
    public static final CurrentDeviceModeKt INSTANCE = new CurrentDeviceModeKt();

    /* JADX INFO: compiled from: CurrentDeviceModeKt.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\f\u001a\u00020\rH\u0001J\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/CurrentDeviceModeKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$CurrentDeviceMode$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$CurrentDeviceMode$Builder;)V", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$CurrentDeviceMode$CurrentDeviceModeEnum;", "currentDeviceMode", "getCurrentDeviceMode", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$CurrentDeviceMode$CurrentDeviceModeEnum;", "setCurrentDeviceMode", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$CurrentDeviceMode$CurrentDeviceModeEnum;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$CurrentDeviceMode;", "clearCurrentDeviceMode", "", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Alexa.CurrentDeviceMode.Builder _builder;

        public /* synthetic */ Dsl(Alexa.CurrentDeviceMode.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(Alexa.CurrentDeviceMode.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: CurrentDeviceModeKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/CurrentDeviceModeKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/CurrentDeviceModeKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$CurrentDeviceMode$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Alexa.CurrentDeviceMode.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ Alexa.CurrentDeviceMode _build() throws UninitializedMessageException {
            Alexa.CurrentDeviceMode currentDeviceModeM6073build = this._builder.m6073build();
            Intrinsics.checkNotNullExpressionValue(currentDeviceModeM6073build, "_builder.build()");
            return currentDeviceModeM6073build;
        }

        @JvmName(name = "getCurrentDeviceMode")
        public final Alexa.CurrentDeviceMode.CurrentDeviceModeEnum getCurrentDeviceMode() {
            Alexa.CurrentDeviceMode.CurrentDeviceModeEnum currentDeviceMode = this._builder.getCurrentDeviceMode();
            Intrinsics.checkNotNullExpressionValue(currentDeviceMode, "_builder.getCurrentDeviceMode()");
            return currentDeviceMode;
        }

        @JvmName(name = "setCurrentDeviceMode")
        public final void setCurrentDeviceMode(Alexa.CurrentDeviceMode.CurrentDeviceModeEnum value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setCurrentDeviceMode(value);
        }

        public final void clearCurrentDeviceMode() {
            this._builder.clearCurrentDeviceMode();
        }
    }

    private CurrentDeviceModeKt() {
    }
}
