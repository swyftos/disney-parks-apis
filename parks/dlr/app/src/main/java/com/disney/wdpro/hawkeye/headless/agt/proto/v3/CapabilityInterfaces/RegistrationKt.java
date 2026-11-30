package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.google.protobuf.v2;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RegistrationKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RegistrationKt {

    @NotNull
    public static final RegistrationKt INSTANCE = new RegistrationKt();

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0014\u001a\u00020\u0010J\u0006\u0010\u0018\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0011\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\f\"\u0004\b\u0013\u0010\u000eR$\u0010\u0015\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RegistrationKt$Dsl;", StringUtils.EMPTY, "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Registration$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Registration$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Registration;", "value", StringUtils.EMPTY, "deviceSerialNumber", "getDeviceSerialNumber", "()Ljava/lang/String;", "setDeviceSerialNumber", "(Ljava/lang/String;)V", "clearDeviceSerialNumber", StringUtils.EMPTY, "productId", "getProductId", "setProductId", "clearProductId", "deviceToken", "getDeviceToken", "setDeviceToken", "clearDeviceToken", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final AlexaDiscovery.Registration.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RegistrationKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RegistrationKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Registration$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(AlexaDiscovery.Registration.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(AlexaDiscovery.Registration.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ AlexaDiscovery.Registration _build() throws v2 {
            AlexaDiscovery.Registration registrationM7034build = this._builder.m7034build();
            Intrinsics.checkNotNullExpressionValue(registrationM7034build, "build(...)");
            return registrationM7034build;
        }

        public final void clearDeviceSerialNumber() {
            this._builder.clearDeviceSerialNumber();
        }

        public final void clearDeviceToken() {
            this._builder.clearDeviceToken();
        }

        public final void clearProductId() {
            this._builder.clearProductId();
        }

        @JvmName(name = "getDeviceSerialNumber")
        @NotNull
        public final String getDeviceSerialNumber() {
            String deviceSerialNumber = this._builder.getDeviceSerialNumber();
            Intrinsics.checkNotNullExpressionValue(deviceSerialNumber, "getDeviceSerialNumber(...)");
            return deviceSerialNumber;
        }

        @JvmName(name = "getDeviceToken")
        @NotNull
        public final String getDeviceToken() {
            String deviceToken = this._builder.getDeviceToken();
            Intrinsics.checkNotNullExpressionValue(deviceToken, "getDeviceToken(...)");
            return deviceToken;
        }

        @JvmName(name = "getProductId")
        @NotNull
        public final String getProductId() {
            String productId = this._builder.getProductId();
            Intrinsics.checkNotNullExpressionValue(productId, "getProductId(...)");
            return productId;
        }

        @JvmName(name = "setDeviceSerialNumber")
        public final void setDeviceSerialNumber(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setDeviceSerialNumber(str);
        }

        @JvmName(name = "setDeviceToken")
        public final void setDeviceToken(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setDeviceToken(str);
        }

        @JvmName(name = "setProductId")
        public final void setProductId(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setProductId(str);
        }

        private Dsl(AlexaDiscovery.Registration.Builder builder) {
            this._builder = builder;
        }
    }

    private RegistrationKt() {
    }
}
