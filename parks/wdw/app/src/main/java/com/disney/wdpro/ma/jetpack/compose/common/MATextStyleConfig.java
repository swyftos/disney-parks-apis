package com.disney.wdpro.ma.jetpack.compose.common;

import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import j3.g3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.j;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u000fJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010\u0014¨\u0006)"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "textWithAccessibility", "Lu3/j;", "textAlign", "Lj3/g3;", "fontStyle", "Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;", "padding", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ILj3/g3;Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component2-e0LSkKk", "()I", "component2", "component3", "()Lj3/g3;", "component4", "()Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;", "copy-7wYYF4U", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ILj3/g3;Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;)Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;", "copy", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "()Ljava/lang/String;", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", "other", _UrlKt.FRAGMENT_ENCODE_SET, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getTextWithAccessibility", "I", "getTextAlign-e0LSkKk", "Lj3/g3;", "getFontStyle", "Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;", "getPadding", "ma-jetpack-compose_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MATextStyleConfig {
    public static final int $stable = 8;

    @NotNull
    private final g3 fontStyle;

    @NotNull
    private final MAPadding padding;
    private final int textAlign;

    @NotNull
    private final TextWithAccessibility textWithAccessibility;

    public /* synthetic */ MATextStyleConfig(TextWithAccessibility textWithAccessibility, int i, g3 g3Var, MAPadding mAPadding, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, i, g3Var, mAPadding);
    }

    /* JADX INFO: renamed from: copy-7wYYF4U$default, reason: not valid java name */
    public static /* synthetic */ MATextStyleConfig m208copy7wYYF4U$default(MATextStyleConfig mATextStyleConfig, TextWithAccessibility textWithAccessibility, int i, g3 g3Var, MAPadding mAPadding, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textWithAccessibility = mATextStyleConfig.textWithAccessibility;
        }
        if ((i2 & 2) != 0) {
            i = mATextStyleConfig.textAlign;
        }
        if ((i2 & 4) != 0) {
            g3Var = mATextStyleConfig.fontStyle;
        }
        if ((i2 & 8) != 0) {
            mAPadding = mATextStyleConfig.padding;
        }
        return mATextStyleConfig.m210copy7wYYF4U(textWithAccessibility, i, g3Var, mAPadding);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getTextWithAccessibility() {
        return this.textWithAccessibility;
    }

    /* JADX INFO: renamed from: component2-e0LSkKk, reason: not valid java name and from getter */
    public final int getTextAlign() {
        return this.textAlign;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final g3 getFontStyle() {
        return this.fontStyle;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MAPadding getPadding() {
        return this.padding;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-7wYYF4U, reason: not valid java name */
    public final MATextStyleConfig m210copy7wYYF4U(@NotNull TextWithAccessibility textWithAccessibility, int textAlign, @NotNull g3 fontStyle, @NotNull MAPadding padding) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
        Intrinsics.checkNotNullParameter(fontStyle, "fontStyle");
        Intrinsics.checkNotNullParameter(padding, "padding");
        return new MATextStyleConfig(textWithAccessibility, textAlign, fontStyle, padding, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MATextStyleConfig)) {
            return false;
        }
        MATextStyleConfig mATextStyleConfig = (MATextStyleConfig) other;
        return Intrinsics.areEqual(this.textWithAccessibility, mATextStyleConfig.textWithAccessibility) && j.k(this.textAlign, mATextStyleConfig.textAlign) && Intrinsics.areEqual(this.fontStyle, mATextStyleConfig.fontStyle) && Intrinsics.areEqual(this.padding, mATextStyleConfig.padding);
    }

    @NotNull
    public final g3 getFontStyle() {
        return this.fontStyle;
    }

    @NotNull
    public final MAPadding getPadding() {
        return this.padding;
    }

    /* JADX INFO: renamed from: getTextAlign-e0LSkKk, reason: not valid java name */
    public final int m211getTextAligne0LSkKk() {
        return this.textAlign;
    }

    @NotNull
    public final TextWithAccessibility getTextWithAccessibility() {
        return this.textWithAccessibility;
    }

    public int hashCode() {
        return (((((this.textWithAccessibility.hashCode() * 31) + j.l(this.textAlign)) * 31) + this.fontStyle.hashCode()) * 31) + this.padding.hashCode();
    }

    @NotNull
    public String toString() {
        return "MATextStyleConfig(textWithAccessibility=" + this.textWithAccessibility + ", textAlign=" + j.m(this.textAlign) + ", fontStyle=" + this.fontStyle + ", padding=" + this.padding + ")";
    }

    private MATextStyleConfig(TextWithAccessibility textWithAccessibility, int i, g3 g3Var, MAPadding mAPadding) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
        Intrinsics.checkNotNullParameter(g3Var, "fontStyle");
        Intrinsics.checkNotNullParameter(mAPadding, "padding");
        this.textWithAccessibility = textWithAccessibility;
        this.textAlign = i;
        this.fontStyle = g3Var;
        this.padding = mAPadding;
    }

    public /* synthetic */ MATextStyleConfig(TextWithAccessibility textWithAccessibility, int i, g3 g3Var, MAPadding mAPadding, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, (i2 & 2) != 0 ? j.b.a() : i, (i2 & 4) != 0 ? MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(MAHyperionTypography.INSTANCE, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, MAHyperionColors.INSTANCE.getSlate().getColor700(), null, null, 24, null) : g3Var, (i2 & 8) != 0 ? new MAPadding(0.0f, 0.0f, 0.0f, 0.0f, 15, null) : mAPadding, null);
    }
}
