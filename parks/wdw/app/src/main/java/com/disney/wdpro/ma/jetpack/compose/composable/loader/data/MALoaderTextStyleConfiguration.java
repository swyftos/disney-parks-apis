package com.disney.wdpro.ma.jetpack.compose.composable.loader.data;

import androidx.compose.ui.graphics.i0;
import com.disney.wdpro.ma.jetpack.compose.composable.MAIconWithTextComposableDefaults;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated(message = "Legacy MA loader. Use VistaRadialLoaderTextModel, or style a sibling Text, instead (EXOPT-1188).")
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0010J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u0010¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderTextStyleConfiguration;", _UrlKt.FRAGMENT_ENCODE_SET, "Landroidx/compose/ui/graphics/i0;", "color", "Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;", "fontWeight", _UrlKt.FRAGMENT_ENCODE_SET, "fontSize", "<init>", "(JLcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1-0d7_KjU", "()J", "component1", "component2", "()Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;", "component3", "()I", "copy-ek8zF_U", "(JLcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;I)Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderTextStyleConfiguration;", "copy", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "()Ljava/lang/String;", "hashCode", "other", _UrlKt.FRAGMENT_ENCODE_SET, "equals", "(Ljava/lang/Object;)Z", "J", "getColor-0d7_KjU", "Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;", "getFontWeight", "I", "getFontSize", "ma-jetpack-compose_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MALoaderTextStyleConfiguration {
    public static final int $stable = 0;
    private final long color;
    private final int fontSize;

    @NotNull
    private final MAHyperionTypography.HyperionFontWeight fontWeight;

    public /* synthetic */ MALoaderTextStyleConfiguration(long j, MAHyperionTypography.HyperionFontWeight hyperionFontWeight, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, hyperionFontWeight, i);
    }

    /* JADX INFO: renamed from: copy-ek8zF_U$default, reason: not valid java name */
    public static /* synthetic */ MALoaderTextStyleConfiguration m254copyek8zF_U$default(MALoaderTextStyleConfiguration mALoaderTextStyleConfiguration, long j, MAHyperionTypography.HyperionFontWeight hyperionFontWeight, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = mALoaderTextStyleConfiguration.color;
        }
        if ((i2 & 2) != 0) {
            hyperionFontWeight = mALoaderTextStyleConfiguration.fontWeight;
        }
        if ((i2 & 4) != 0) {
            i = mALoaderTextStyleConfiguration.fontSize;
        }
        return mALoaderTextStyleConfiguration.m256copyek8zF_U(j, hyperionFontWeight, i);
    }

    /* JADX INFO: renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
    public final long getColor() {
        return this.color;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MAHyperionTypography.HyperionFontWeight getFontWeight() {
        return this.fontWeight;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getFontSize() {
        return this.fontSize;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-ek8zF_U, reason: not valid java name */
    public final MALoaderTextStyleConfiguration m256copyek8zF_U(long color, @NotNull MAHyperionTypography.HyperionFontWeight fontWeight, int fontSize) {
        Intrinsics.checkNotNullParameter(fontWeight, "fontWeight");
        return new MALoaderTextStyleConfiguration(color, fontWeight, fontSize, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MALoaderTextStyleConfiguration)) {
            return false;
        }
        MALoaderTextStyleConfiguration mALoaderTextStyleConfiguration = (MALoaderTextStyleConfiguration) other;
        return i0.s(this.color, mALoaderTextStyleConfiguration.color) && this.fontWeight == mALoaderTextStyleConfiguration.fontWeight && this.fontSize == mALoaderTextStyleConfiguration.fontSize;
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m257getColor0d7_KjU() {
        return this.color;
    }

    public final int getFontSize() {
        return this.fontSize;
    }

    @NotNull
    public final MAHyperionTypography.HyperionFontWeight getFontWeight() {
        return this.fontWeight;
    }

    public int hashCode() {
        return (((i0.y(this.color) * 31) + this.fontWeight.hashCode()) * 31) + Integer.hashCode(this.fontSize);
    }

    @NotNull
    public String toString() {
        return "MALoaderTextStyleConfiguration(color=" + i0.z(this.color) + ", fontWeight=" + this.fontWeight + ", fontSize=" + this.fontSize + ")";
    }

    private MALoaderTextStyleConfiguration(long j, MAHyperionTypography.HyperionFontWeight hyperionFontWeight, int i) {
        Intrinsics.checkNotNullParameter(hyperionFontWeight, "fontWeight");
        this.color = j;
        this.fontWeight = hyperionFontWeight;
        this.fontSize = i;
    }

    public /* synthetic */ MALoaderTextStyleConfiguration(long j, MAHyperionTypography.HyperionFontWeight hyperionFontWeight, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i2 & 2) != 0 ? MAIconWithTextComposableDefaults.INSTANCE.getFontWeight() : hyperionFontWeight, (i2 & 4) != 0 ? 16 : i, null);
    }
}
