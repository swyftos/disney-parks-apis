package com.disney.wdpro.ma.support.ma_loader;

import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.view_commons.opacity.MAOpacitySpec;
import com.venuenext.vncoredata.data.Device;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Deprecated(message = "Legacy MA loader. Use a full-bleed overlay containing a VistaRadialLoader, configured with VistaRadialLoaderModel and LoaderReportModel, instead of a loader dialog (EXOPT-1188).")
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0003\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JB\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0015J\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010\u0013R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b)\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010\u0017¨\u0006,"}, d2 = {"Lcom/disney/wdpro/ma/support/ma_loader/MAFullScreenLoaderConfig;", "", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "loaderLayoutConfig", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "backgroundColor", "Lcom/disney/wdpro/ma/view_commons/opacity/MAOpacitySpec;", "backgroundColorOpacity", "", "loaderAnimationStyle", "Lqm/n;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/view_commons/opacity/MAOpacitySpec;ILqm/n;)V", "component1", "()Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "component2", "()Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "component3", "()Lcom/disney/wdpro/ma/view_commons/opacity/MAOpacitySpec;", "component4", "()I", "component5", "()Lqm/n;", "copy", "(Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/view_commons/opacity/MAOpacitySpec;ILqm/n;)Lcom/disney/wdpro/ma/support/ma_loader/MAFullScreenLoaderConfig;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "getLoaderLayoutConfig", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "getBackgroundColor", "Lcom/disney/wdpro/ma/view_commons/opacity/MAOpacitySpec;", "getBackgroundColorOpacity", "I", "getLoaderAnimationStyle", "Lqm/n;", "getCrashHelper", "ma-loader_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAFullScreenLoaderConfig {
    private final MAColorType backgroundColor;
    private final MAOpacitySpec backgroundColorOpacity;
    private final n crashHelper;
    private final int loaderAnimationStyle;
    private final MALoaderLayout.Config loaderLayoutConfig;

    public MAFullScreenLoaderConfig(MALoaderLayout.Config config, MAColorType mAColorType, MAOpacitySpec mAOpacitySpec, int i, n nVar) {
        Intrinsics.checkNotNullParameter(config, "loaderLayoutConfig");
        Intrinsics.checkNotNullParameter(mAColorType, "backgroundColor");
        Intrinsics.checkNotNullParameter(mAOpacitySpec, "backgroundColorOpacity");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        this.loaderLayoutConfig = config;
        this.backgroundColor = mAColorType;
        this.backgroundColorOpacity = mAOpacitySpec;
        this.loaderAnimationStyle = i;
        this.crashHelper = nVar;
    }

    public static /* synthetic */ MAFullScreenLoaderConfig copy$default(MAFullScreenLoaderConfig mAFullScreenLoaderConfig, MALoaderLayout.Config config, MAColorType mAColorType, MAOpacitySpec mAOpacitySpec, int i, n nVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            config = mAFullScreenLoaderConfig.loaderLayoutConfig;
        }
        if ((i2 & 2) != 0) {
            mAColorType = mAFullScreenLoaderConfig.backgroundColor;
        }
        if ((i2 & 4) != 0) {
            mAOpacitySpec = mAFullScreenLoaderConfig.backgroundColorOpacity;
        }
        if ((i2 & 8) != 0) {
            i = mAFullScreenLoaderConfig.loaderAnimationStyle;
        }
        if ((i2 & 16) != 0) {
            nVar = mAFullScreenLoaderConfig.crashHelper;
        }
        n nVar2 = nVar;
        MAOpacitySpec mAOpacitySpec2 = mAOpacitySpec;
        return mAFullScreenLoaderConfig.copy(config, mAColorType, mAOpacitySpec2, i, nVar2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MALoaderLayout.Config getLoaderLayoutConfig() {
        return this.loaderLayoutConfig;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MAColorType getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MAOpacitySpec getBackgroundColorOpacity() {
        return this.backgroundColorOpacity;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getLoaderAnimationStyle() {
        return this.loaderAnimationStyle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final n getCrashHelper() {
        return this.crashHelper;
    }

    public final MAFullScreenLoaderConfig copy(MALoaderLayout.Config loaderLayoutConfig, MAColorType backgroundColor, MAOpacitySpec backgroundColorOpacity, int loaderAnimationStyle, n crashHelper) {
        Intrinsics.checkNotNullParameter(loaderLayoutConfig, "loaderLayoutConfig");
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        Intrinsics.checkNotNullParameter(backgroundColorOpacity, "backgroundColorOpacity");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        return new MAFullScreenLoaderConfig(loaderLayoutConfig, backgroundColor, backgroundColorOpacity, loaderAnimationStyle, crashHelper);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAFullScreenLoaderConfig)) {
            return false;
        }
        MAFullScreenLoaderConfig mAFullScreenLoaderConfig = (MAFullScreenLoaderConfig) other;
        return Intrinsics.areEqual(this.loaderLayoutConfig, mAFullScreenLoaderConfig.loaderLayoutConfig) && Intrinsics.areEqual(this.backgroundColor, mAFullScreenLoaderConfig.backgroundColor) && Intrinsics.areEqual(this.backgroundColorOpacity, mAFullScreenLoaderConfig.backgroundColorOpacity) && this.loaderAnimationStyle == mAFullScreenLoaderConfig.loaderAnimationStyle && Intrinsics.areEqual(this.crashHelper, mAFullScreenLoaderConfig.crashHelper);
    }

    public final MAColorType getBackgroundColor() {
        return this.backgroundColor;
    }

    public final MAOpacitySpec getBackgroundColorOpacity() {
        return this.backgroundColorOpacity;
    }

    public final n getCrashHelper() {
        return this.crashHelper;
    }

    public final int getLoaderAnimationStyle() {
        return this.loaderAnimationStyle;
    }

    public final MALoaderLayout.Config getLoaderLayoutConfig() {
        return this.loaderLayoutConfig;
    }

    public int hashCode() {
        return (((((((this.loaderLayoutConfig.hashCode() * 31) + this.backgroundColor.hashCode()) * 31) + this.backgroundColorOpacity.hashCode()) * 31) + Integer.hashCode(this.loaderAnimationStyle)) * 31) + this.crashHelper.hashCode();
    }

    public String toString() {
        return "MAFullScreenLoaderConfig(loaderLayoutConfig=" + this.loaderLayoutConfig + ", backgroundColor=" + this.backgroundColor + ", backgroundColorOpacity=" + this.backgroundColorOpacity + ", loaderAnimationStyle=" + this.loaderAnimationStyle + ", crashHelper=" + this.crashHelper + ")";
    }

    public /* synthetic */ MAFullScreenLoaderConfig(MALoaderLayout.Config config, MAColorType mAColorType, MAOpacitySpec mAOpacitySpec, int i, n nVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(config, (i2 & 2) != 0 ? new MAColorType.MAResourceColor(R.color.white) : mAColorType, (i2 & 4) != 0 ? new MAOpacitySpec.MAOpacityPixelValue(Device.SystemSettings.BRIGHTNESS_MAX_VALUE) : mAOpacitySpec, (i2 & 8) != 0 ? R.style.DefaultFadeinAndOutAnimation : i, nVar);
    }
}
