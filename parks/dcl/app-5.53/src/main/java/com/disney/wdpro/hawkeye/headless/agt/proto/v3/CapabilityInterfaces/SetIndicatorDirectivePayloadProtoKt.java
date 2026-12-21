package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SetIndicatorDirectivePayloadProtoKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0087\bø\u0001\u0000¢\u0006\u0002\b\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetIndicatorDirectivePayloadProtoKt;", "", "()V", "asset", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto$Asset;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetIndicatorDirectivePayloadProtoKt$AssetKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializeasset", "AssetKt", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SetIndicatorDirectivePayloadProtoKt {
    public static final SetIndicatorDirectivePayloadProtoKt INSTANCE = new SetIndicatorDirectivePayloadProtoKt();

    /* JADX INFO: compiled from: SetIndicatorDirectivePayloadProtoKt.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0015\u001a\u00020\u0016H\u0001J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0018J\u0006\u0010\u001a\u001a\u00020\u0018J\u0006\u0010\u001b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetIndicatorDirectivePayloadProtoKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto$Builder;)V", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto$Asset;", "asset", "getAsset", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto$Asset;", "setAsset", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto$Asset;)V", "", "persistVisualIndicator", "getPersistVisualIndicator", "()Z", "setPersistVisualIndicator", "(Z)V", "playAudioIndicator", "getPlayAudioIndicator", "setPlayAudioIndicator", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto;", "clearAsset", "", "clearPersistVisualIndicator", "clearPlayAudioIndicator", "hasAsset", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Builder _builder;

        public /* synthetic */ Dsl(AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: SetIndicatorDirectivePayloadProtoKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetIndicatorDirectivePayloadProtoKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetIndicatorDirectivePayloadProtoKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto _build() throws UninitializedMessageException {
            AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto setIndicatorDirectivePayloadProtoM7752build = this._builder.m7752build();
            Intrinsics.checkNotNullExpressionValue(setIndicatorDirectivePayloadProtoM7752build, "_builder.build()");
            return setIndicatorDirectivePayloadProtoM7752build;
        }

        @JvmName(name = "getPersistVisualIndicator")
        public final boolean getPersistVisualIndicator() {
            return this._builder.getPersistVisualIndicator();
        }

        @JvmName(name = "setPersistVisualIndicator")
        public final void setPersistVisualIndicator(boolean z) {
            this._builder.setPersistVisualIndicator(z);
        }

        public final void clearPersistVisualIndicator() {
            this._builder.clearPersistVisualIndicator();
        }

        @JvmName(name = "getPlayAudioIndicator")
        public final boolean getPlayAudioIndicator() {
            return this._builder.getPlayAudioIndicator();
        }

        @JvmName(name = "setPlayAudioIndicator")
        public final void setPlayAudioIndicator(boolean z) {
            this._builder.setPlayAudioIndicator(z);
        }

        public final void clearPlayAudioIndicator() {
            this._builder.clearPlayAudioIndicator();
        }

        @JvmName(name = "getAsset")
        public final AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset getAsset() {
            AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset asset = this._builder.getAsset();
            Intrinsics.checkNotNullExpressionValue(asset, "_builder.getAsset()");
            return asset;
        }

        @JvmName(name = "setAsset")
        public final void setAsset(AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setAsset(value);
        }

        public final void clearAsset() {
            this._builder.clearAsset();
        }

        public final boolean hasAsset() {
            return this._builder.hasAsset();
        }
    }

    private SetIndicatorDirectivePayloadProtoKt() {
    }

    /* JADX INFO: compiled from: SetIndicatorDirectivePayloadProtoKt.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetIndicatorDirectivePayloadProtoKt$AssetKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AssetKt {
        public static final AssetKt INSTANCE = new AssetKt();

        /* JADX INFO: compiled from: SetIndicatorDirectivePayloadProtoKt.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000f\u001a\u00020\u0010H\u0001J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetIndicatorDirectivePayloadProtoKt$AssetKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto$Asset$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto$Asset$Builder;)V", "value", "", "assetId", "getAssetId", "()Ljava/lang/String;", "setAssetId", "(Ljava/lang/String;)V", "url", "getUrl", "setUrl", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto$Asset;", "clearAssetId", "", "clearUrl", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset.Builder _builder;

            public /* synthetic */ Dsl(AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            private Dsl(AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset.Builder builder) {
                this._builder = builder;
            }

            /* JADX INFO: compiled from: SetIndicatorDirectivePayloadProtoKt.kt */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetIndicatorDirectivePayloadProtoKt$AssetKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetIndicatorDirectivePayloadProtoKt$AssetKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto$Asset$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            @PublishedApi
            public final /* synthetic */ AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset _build() throws UninitializedMessageException {
                AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset assetM7716build = this._builder.m7716build();
                Intrinsics.checkNotNullExpressionValue(assetM7716build, "_builder.build()");
                return assetM7716build;
            }

            @JvmName(name = "getAssetId")
            public final String getAssetId() {
                String assetId = this._builder.getAssetId();
                Intrinsics.checkNotNullExpressionValue(assetId, "_builder.getAssetId()");
                return assetId;
            }

            @JvmName(name = "setAssetId")
            public final void setAssetId(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.setAssetId(value);
            }

            public final void clearAssetId() {
                this._builder.clearAssetId();
            }

            @JvmName(name = "getUrl")
            public final String getUrl() {
                String url = this._builder.getUrl();
                Intrinsics.checkNotNullExpressionValue(url, "_builder.getUrl()");
                return url;
            }

            @JvmName(name = "setUrl")
            public final void setUrl(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.setUrl(value);
            }

            public final void clearUrl() {
                this._builder.clearUrl();
            }
        }

        private AssetKt() {
        }
    }

    @JvmName(name = "-initializeasset")
    /* JADX INFO: renamed from: -initializeasset, reason: not valid java name */
    public final AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset m8931initializeasset(Function1<? super AssetKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        AssetKt.Dsl.Companion companion = AssetKt.Dsl.INSTANCE;
        AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset.Builder builderNewBuilder = AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        AssetKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
