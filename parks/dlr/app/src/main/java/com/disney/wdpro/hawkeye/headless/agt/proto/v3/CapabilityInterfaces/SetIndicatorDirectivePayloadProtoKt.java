package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.google.protobuf.v2;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0087\bø\u0001\u0000¢\u0006\u0002\b\u000b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetIndicatorDirectivePayloadProtoKt;", StringUtils.EMPTY, "<init>", "()V", "asset", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto$Asset;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetIndicatorDirectivePayloadProtoKt$AssetKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializeasset", "Dsl", "AssetKt", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSetIndicatorDirectivePayloadProtoKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SetIndicatorDirectivePayloadProtoKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetIndicatorDirectivePayloadProtoKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,149:1\n1#2:150\n*E\n"})
public final class SetIndicatorDirectivePayloadProtoKt {

    @NotNull
    public static final SetIndicatorDirectivePayloadProtoKt INSTANCE = new SetIndicatorDirectivePayloadProtoKt();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetIndicatorDirectivePayloadProtoKt$AssetKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AssetKt {

        @NotNull
        public static final AssetKt INSTANCE = new AssetKt();

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0014\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0011\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\f\"\u0004\b\u0013\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetIndicatorDirectivePayloadProtoKt$AssetKt$Dsl;", StringUtils.EMPTY, "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto$Asset$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto$Asset$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto$Asset;", "value", StringUtils.EMPTY, "assetId", "getAssetId", "()Ljava/lang/String;", "setAssetId", "(Ljava/lang/String;)V", "clearAssetId", StringUtils.EMPTY, "url", "getUrl", "setUrl", "clearUrl", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            @NotNull
            private final AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset.Builder _builder;

            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetIndicatorDirectivePayloadProtoKt$AssetKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetIndicatorDirectivePayloadProtoKt$AssetKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto$Asset$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Dsl(AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            @PublishedApi
            public final /* synthetic */ AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset _build() throws v2 {
                AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset assetM7461build = this._builder.m7461build();
                Intrinsics.checkNotNullExpressionValue(assetM7461build, "build(...)");
                return assetM7461build;
            }

            public final void clearAssetId() {
                this._builder.clearAssetId();
            }

            public final void clearUrl() {
                this._builder.clearUrl();
            }

            @JvmName(name = "getAssetId")
            @NotNull
            public final String getAssetId() {
                String assetId = this._builder.getAssetId();
                Intrinsics.checkNotNullExpressionValue(assetId, "getAssetId(...)");
                return assetId;
            }

            @JvmName(name = "getUrl")
            @NotNull
            public final String getUrl() {
                String url = this._builder.getUrl();
                Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
                return url;
            }

            @JvmName(name = "setAssetId")
            public final void setAssetId(@NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "value");
                this._builder.setAssetId(str);
            }

            @JvmName(name = "setUrl")
            public final void setUrl(@NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "value");
                this._builder.setUrl(str);
            }

            private Dsl(AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset.Builder builder) {
                this._builder = builder;
            }
        }

        private AssetKt() {
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0014\u001a\u00020\u0010J\u0006\u0010\u001b\u001a\u00020\u0010J\u0006\u0010\u001c\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0011\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\f\"\u0004\b\u0013\u0010\u000eR$\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00158G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetIndicatorDirectivePayloadProtoKt$Dsl;", StringUtils.EMPTY, "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto;", "value", StringUtils.EMPTY, "persistVisualIndicator", "getPersistVisualIndicator", "()Z", "setPersistVisualIndicator", "(Z)V", "clearPersistVisualIndicator", StringUtils.EMPTY, "playAudioIndicator", "getPlayAudioIndicator", "setPlayAudioIndicator", "clearPlayAudioIndicator", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto$Asset;", "asset", "getAsset", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto$Asset;", "setAsset", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto$Asset;)V", "clearAsset", "hasAsset", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetIndicatorDirectivePayloadProtoKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetIndicatorDirectivePayloadProtoKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetNotifications$SetIndicatorDirectivePayloadProto$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto _build() throws v2 {
            AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto setIndicatorDirectivePayloadProtoM7497build = this._builder.m7497build();
            Intrinsics.checkNotNullExpressionValue(setIndicatorDirectivePayloadProtoM7497build, "build(...)");
            return setIndicatorDirectivePayloadProtoM7497build;
        }

        public final void clearAsset() {
            this._builder.clearAsset();
        }

        public final void clearPersistVisualIndicator() {
            this._builder.clearPersistVisualIndicator();
        }

        public final void clearPlayAudioIndicator() {
            this._builder.clearPlayAudioIndicator();
        }

        @JvmName(name = "getAsset")
        @NotNull
        public final AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset getAsset() {
            AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset asset = this._builder.getAsset();
            Intrinsics.checkNotNullExpressionValue(asset, "getAsset(...)");
            return asset;
        }

        @JvmName(name = "getPersistVisualIndicator")
        public final boolean getPersistVisualIndicator() {
            return this._builder.getPersistVisualIndicator();
        }

        @JvmName(name = "getPlayAudioIndicator")
        public final boolean getPlayAudioIndicator() {
            return this._builder.getPlayAudioIndicator();
        }

        public final boolean hasAsset() {
            return this._builder.hasAsset();
        }

        @JvmName(name = "setAsset")
        public final void setAsset(@NotNull AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset asset) {
            Intrinsics.checkNotNullParameter(asset, "value");
            this._builder.setAsset(asset);
        }

        @JvmName(name = "setPersistVisualIndicator")
        public final void setPersistVisualIndicator(boolean z) {
            this._builder.setPersistVisualIndicator(z);
        }

        @JvmName(name = "setPlayAudioIndicator")
        public final void setPlayAudioIndicator(boolean z) {
            this._builder.setPlayAudioIndicator(z);
        }

        private Dsl(AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Builder builder) {
            this._builder = builder;
        }
    }

    private SetIndicatorDirectivePayloadProtoKt() {
    }

    @JvmName(name = "-initializeasset")
    @NotNull
    /* JADX INFO: renamed from: -initializeasset, reason: not valid java name */
    public final AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset m8622initializeasset(@NotNull Function1<? super AssetKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        AssetKt.Dsl.Companion companion = AssetKt.Dsl.INSTANCE;
        AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset.Builder builderNewBuilder = AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        AssetKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
