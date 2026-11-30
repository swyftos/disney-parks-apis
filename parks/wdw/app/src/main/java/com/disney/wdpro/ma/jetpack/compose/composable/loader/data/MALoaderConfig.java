package com.disney.wdpro.ma.jetpack.compose.composable.loader.data;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.h;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated(message = "Legacy MA loader. Use VistaRadialLoaderModel plus LoaderReportModel with VistaRadialLoaderCompose instead (EXOPT-1188).")
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0018\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JF\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b)\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010\u0013R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b-\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010.\u001a\u0004\b/\u0010\u0017¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderConfig;", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "assetType", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "text", "Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderTextStyleConfiguration;", "textStyleConfiguration", "Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderElapsedTimeConfig;", "elapsedTimeConfig", "Lx3/h;", "topPadding", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderTextStyleConfiguration;Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderElapsedTimeConfig;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "component2", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component3", "()Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderTextStyleConfiguration;", "component4", "()Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderElapsedTimeConfig;", "component5-D9Ej5fM", "()F", "component5", "copy-M2VBTUQ", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderTextStyleConfiguration;Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderElapsedTimeConfig;F)Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderConfig;", "copy", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "()Ljava/lang/String;", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", "()I", "other", _UrlKt.FRAGMENT_ENCODE_SET, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getAssetType", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getText", "Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderTextStyleConfiguration;", "getTextStyleConfiguration", "Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderElapsedTimeConfig;", "getElapsedTimeConfig", "F", "getTopPadding-D9Ej5fM", "ma-jetpack-compose_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MALoaderConfig {
    public static final int $stable = 8;

    @NotNull
    private final MAAssetType assetType;

    @Nullable
    private final MALoaderElapsedTimeConfig elapsedTimeConfig;

    @Nullable
    private final TextWithAccessibility text;

    @NotNull
    private final MALoaderTextStyleConfiguration textStyleConfiguration;
    private final float topPadding;

    public /* synthetic */ MALoaderConfig(MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, MALoaderTextStyleConfiguration mALoaderTextStyleConfiguration, MALoaderElapsedTimeConfig mALoaderElapsedTimeConfig, float f, DefaultConstructorMarker defaultConstructorMarker) {
        this(mAAssetType, textWithAccessibility, mALoaderTextStyleConfiguration, mALoaderElapsedTimeConfig, f);
    }

    /* JADX INFO: renamed from: copy-M2VBTUQ$default, reason: not valid java name */
    public static /* synthetic */ MALoaderConfig m249copyM2VBTUQ$default(MALoaderConfig mALoaderConfig, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, MALoaderTextStyleConfiguration mALoaderTextStyleConfiguration, MALoaderElapsedTimeConfig mALoaderElapsedTimeConfig, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            mAAssetType = mALoaderConfig.assetType;
        }
        if ((i & 2) != 0) {
            textWithAccessibility = mALoaderConfig.text;
        }
        if ((i & 4) != 0) {
            mALoaderTextStyleConfiguration = mALoaderConfig.textStyleConfiguration;
        }
        if ((i & 8) != 0) {
            mALoaderElapsedTimeConfig = mALoaderConfig.elapsedTimeConfig;
        }
        if ((i & 16) != 0) {
            f = mALoaderConfig.topPadding;
        }
        float f2 = f;
        MALoaderTextStyleConfiguration mALoaderTextStyleConfiguration2 = mALoaderTextStyleConfiguration;
        return mALoaderConfig.m251copyM2VBTUQ(mAAssetType, textWithAccessibility, mALoaderTextStyleConfiguration2, mALoaderElapsedTimeConfig, f2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAAssetType getAssetType() {
        return this.assetType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getText() {
        return this.text;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MALoaderTextStyleConfiguration getTextStyleConfiguration() {
        return this.textStyleConfiguration;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MALoaderElapsedTimeConfig getElapsedTimeConfig() {
        return this.elapsedTimeConfig;
    }

    /* JADX INFO: renamed from: component5-D9Ej5fM, reason: not valid java name and from getter */
    public final float getTopPadding() {
        return this.topPadding;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-M2VBTUQ, reason: not valid java name */
    public final MALoaderConfig m251copyM2VBTUQ(@NotNull MAAssetType assetType, @Nullable TextWithAccessibility text, @NotNull MALoaderTextStyleConfiguration textStyleConfiguration, @Nullable MALoaderElapsedTimeConfig elapsedTimeConfig, float topPadding) {
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        Intrinsics.checkNotNullParameter(textStyleConfiguration, "textStyleConfiguration");
        return new MALoaderConfig(assetType, text, textStyleConfiguration, elapsedTimeConfig, topPadding, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MALoaderConfig)) {
            return false;
        }
        MALoaderConfig mALoaderConfig = (MALoaderConfig) other;
        return Intrinsics.areEqual(this.assetType, mALoaderConfig.assetType) && Intrinsics.areEqual(this.text, mALoaderConfig.text) && Intrinsics.areEqual(this.textStyleConfiguration, mALoaderConfig.textStyleConfiguration) && Intrinsics.areEqual(this.elapsedTimeConfig, mALoaderConfig.elapsedTimeConfig) && h.j(this.topPadding, mALoaderConfig.topPadding);
    }

    @NotNull
    public final MAAssetType getAssetType() {
        return this.assetType;
    }

    @Nullable
    public final MALoaderElapsedTimeConfig getElapsedTimeConfig() {
        return this.elapsedTimeConfig;
    }

    @Nullable
    public final TextWithAccessibility getText() {
        return this.text;
    }

    @NotNull
    public final MALoaderTextStyleConfiguration getTextStyleConfiguration() {
        return this.textStyleConfiguration;
    }

    /* JADX INFO: renamed from: getTopPadding-D9Ej5fM, reason: not valid java name */
    public final float m252getTopPaddingD9Ej5fM() {
        return this.topPadding;
    }

    public int hashCode() {
        int iHashCode = this.assetType.hashCode() * 31;
        TextWithAccessibility textWithAccessibility = this.text;
        int iHashCode2 = (((iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31) + this.textStyleConfiguration.hashCode()) * 31;
        MALoaderElapsedTimeConfig mALoaderElapsedTimeConfig = this.elapsedTimeConfig;
        return ((iHashCode2 + (mALoaderElapsedTimeConfig != null ? mALoaderElapsedTimeConfig.hashCode() : 0)) * 31) + h.k(this.topPadding);
    }

    @NotNull
    public String toString() {
        return "MALoaderConfig(assetType=" + this.assetType + ", text=" + this.text + ", textStyleConfiguration=" + this.textStyleConfiguration + ", elapsedTimeConfig=" + this.elapsedTimeConfig + ", topPadding=" + h.n(this.topPadding) + ")";
    }

    private MALoaderConfig(MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, MALoaderTextStyleConfiguration mALoaderTextStyleConfiguration, MALoaderElapsedTimeConfig mALoaderElapsedTimeConfig, float f) {
        Intrinsics.checkNotNullParameter(mAAssetType, "assetType");
        Intrinsics.checkNotNullParameter(mALoaderTextStyleConfiguration, "textStyleConfiguration");
        this.assetType = mAAssetType;
        this.text = textWithAccessibility;
        this.textStyleConfiguration = mALoaderTextStyleConfiguration;
        this.elapsedTimeConfig = mALoaderElapsedTimeConfig;
        this.topPadding = f;
    }

    public /* synthetic */ MALoaderConfig(MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, MALoaderTextStyleConfiguration mALoaderTextStyleConfiguration, MALoaderElapsedTimeConfig mALoaderElapsedTimeConfig, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? MALoaderDefaults.INSTANCE.getDefaultLoaderAsset() : mAAssetType, (i & 2) != 0 ? null : textWithAccessibility, (i & 4) != 0 ? MALoaderDefaults.INSTANCE.getDefaultTextStyleConfiguration() : mALoaderTextStyleConfiguration, (i & 8) != 0 ? null : mALoaderElapsedTimeConfig, (i & 16) != 0 ? MALoaderDefaults.INSTANCE.m253getDefaultTopPaddingD9Ej5fM() : f, null);
    }
}
