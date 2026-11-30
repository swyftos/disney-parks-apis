package com.disney.wdpro.ma.jetpack.compose.composable.button;

import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J8\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0017\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0011J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u0011R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010\u0013¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonTextContentConfiguration;", _UrlKt.FRAGMENT_ENCODE_SET, _UrlKt.FRAGMENT_ENCODE_SET, "text", "Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;", "fontWeight", _UrlKt.FRAGMENT_ENCODE_SET, "fontSize", "Ln3/m;", "fontFamily", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;ILn3/m;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;", "component3", "()I", "component4", "()Ln3/m;", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;ILn3/m;)Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonTextContentConfiguration;", "toString", "hashCode", "other", _UrlKt.FRAGMENT_ENCODE_SET, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;", "getFontWeight", "I", "getFontSize", "Ln3/m;", "getFontFamily", "ma-jetpack-compose_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAHyperionButtonTextContentConfiguration {
    public static final int $stable = 0;

    @NotNull
    private final n3.m fontFamily;
    private final int fontSize;

    @NotNull
    private final MAHyperionTypography.HyperionFontWeight fontWeight;

    @NotNull
    private final String text;

    public MAHyperionButtonTextContentConfiguration(@NotNull String str, @NotNull MAHyperionTypography.HyperionFontWeight hyperionFontWeight, int i, @NotNull n3.m mVar) {
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(hyperionFontWeight, "fontWeight");
        Intrinsics.checkNotNullParameter(mVar, "fontFamily");
        this.text = str;
        this.fontWeight = hyperionFontWeight;
        this.fontSize = i;
        this.fontFamily = mVar;
    }

    public static /* synthetic */ MAHyperionButtonTextContentConfiguration copy$default(MAHyperionButtonTextContentConfiguration mAHyperionButtonTextContentConfiguration, String str, MAHyperionTypography.HyperionFontWeight hyperionFontWeight, int i, n3.m mVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mAHyperionButtonTextContentConfiguration.text;
        }
        if ((i2 & 2) != 0) {
            hyperionFontWeight = mAHyperionButtonTextContentConfiguration.fontWeight;
        }
        if ((i2 & 4) != 0) {
            i = mAHyperionButtonTextContentConfiguration.fontSize;
        }
        if ((i2 & 8) != 0) {
            mVar = mAHyperionButtonTextContentConfiguration.fontFamily;
        }
        return mAHyperionButtonTextContentConfiguration.copy(str, hyperionFontWeight, i, mVar);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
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
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final n3.m getFontFamily() {
        return this.fontFamily;
    }

    @NotNull
    public final MAHyperionButtonTextContentConfiguration copy(@NotNull String text, @NotNull MAHyperionTypography.HyperionFontWeight fontWeight, int fontSize, @NotNull n3.m fontFamily) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(fontWeight, "fontWeight");
        Intrinsics.checkNotNullParameter(fontFamily, "fontFamily");
        return new MAHyperionButtonTextContentConfiguration(text, fontWeight, fontSize, fontFamily);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAHyperionButtonTextContentConfiguration)) {
            return false;
        }
        MAHyperionButtonTextContentConfiguration mAHyperionButtonTextContentConfiguration = (MAHyperionButtonTextContentConfiguration) other;
        return Intrinsics.areEqual(this.text, mAHyperionButtonTextContentConfiguration.text) && this.fontWeight == mAHyperionButtonTextContentConfiguration.fontWeight && this.fontSize == mAHyperionButtonTextContentConfiguration.fontSize && Intrinsics.areEqual(this.fontFamily, mAHyperionButtonTextContentConfiguration.fontFamily);
    }

    @NotNull
    public final n3.m getFontFamily() {
        return this.fontFamily;
    }

    public final int getFontSize() {
        return this.fontSize;
    }

    @NotNull
    public final MAHyperionTypography.HyperionFontWeight getFontWeight() {
        return this.fontWeight;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return (((((this.text.hashCode() * 31) + this.fontWeight.hashCode()) * 31) + Integer.hashCode(this.fontSize)) * 31) + this.fontFamily.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAHyperionButtonTextContentConfiguration(text=" + this.text + ", fontWeight=" + this.fontWeight + ", fontSize=" + this.fontSize + ", fontFamily=" + this.fontFamily + ")";
    }

    public /* synthetic */ MAHyperionButtonTextContentConfiguration(String str, MAHyperionTypography.HyperionFontWeight hyperionFontWeight, int i, n3.m mVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? MAHyperionButtonComposableDefaults.INSTANCE.getFontWeight() : hyperionFontWeight, (i2 & 4) != 0 ? 16 : i, (i2 & 8) != 0 ? MAHyperionButtonComposableDefaults.INSTANCE.getFontFamily() : mVar);
    }
}
