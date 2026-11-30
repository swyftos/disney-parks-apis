package com.disney.wdpro.hawkeye.headless.agt.proto.disney;

import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.google.protobuf.j;
import com.google.protobuf.v2;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/SendDBeaconDirectivePayloadKt;", "", "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SendDBeaconDirectivePayloadKt {

    @NotNull
    public static final SendDBeaconDirectivePayloadKt INSTANCE = new SendDBeaconDirectivePayloadKt();

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR$\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u00158G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/SendDBeaconDirectivePayloadKt$Dsl;", "", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SendDBeaconDirectivePayload$Builder;", "_builder", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SendDBeaconDirectivePayload$Builder;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SendDBeaconDirectivePayload;", "_build", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SendDBeaconDirectivePayload;", "", "clearType", "()V", "clearData", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SendDBeaconDirectivePayload$Builder;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SendDBeaconDirectivePayload$AssetType;", "value", "getType", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SendDBeaconDirectivePayload$AssetType;", "setType", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SendDBeaconDirectivePayload$AssetType;)V", PassesResourceConstants.UpgradesLandingConstants.HERO_IMAGE_URL_TYPE, "Lcom/google/protobuf/j;", "getData", "()Lcom/google/protobuf/j;", "setData", "(Lcom/google/protobuf/j;)V", "data", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final Messages.SendDBeaconDirectivePayload.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/SendDBeaconDirectivePayloadKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/SendDBeaconDirectivePayloadKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SendDBeaconDirectivePayload$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Messages.SendDBeaconDirectivePayload.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(Messages.SendDBeaconDirectivePayload.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ Messages.SendDBeaconDirectivePayload _build() throws v2 {
            Messages.SendDBeaconDirectivePayload sendDBeaconDirectivePayloadM2537build = this._builder.m2537build();
            Intrinsics.checkNotNullExpressionValue(sendDBeaconDirectivePayloadM2537build, "build(...)");
            return sendDBeaconDirectivePayloadM2537build;
        }

        public final void clearData() {
            this._builder.clearData();
        }

        public final void clearType() {
            this._builder.clearType();
        }

        @JvmName(name = "getData")
        @NotNull
        public final j getData() {
            j data = this._builder.getData();
            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
            return data;
        }

        @JvmName(name = "getType")
        @NotNull
        public final Messages.SendDBeaconDirectivePayload.AssetType getType() {
            Messages.SendDBeaconDirectivePayload.AssetType type = this._builder.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            return type;
        }

        @JvmName(name = "setData")
        public final void setData(@NotNull j jVar) {
            Intrinsics.checkNotNullParameter(jVar, "value");
            this._builder.setData(jVar);
        }

        @JvmName(name = "setType")
        public final void setType(@NotNull Messages.SendDBeaconDirectivePayload.AssetType assetType) {
            Intrinsics.checkNotNullParameter(assetType, "value");
            this._builder.setType(assetType);
        }

        private Dsl(Messages.SendDBeaconDirectivePayload.Builder builder) {
            this._builder = builder;
        }
    }

    private SendDBeaconDirectivePayloadKt() {
    }
}
