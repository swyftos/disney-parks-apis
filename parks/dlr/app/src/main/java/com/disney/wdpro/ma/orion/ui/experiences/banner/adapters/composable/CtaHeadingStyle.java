package com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable;

import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import j3.p2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n3.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/CtaHeadingStyle;", "", "Lj3/p2;", "style", "spanStyle", "", "lineHeight", "<init>", "(Lj3/p2;Lj3/p2;I)V", "component1", "()Lj3/p2;", "component2", "component3", "()I", "copy", "(Lj3/p2;Lj3/p2;I)Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/CtaHeadingStyle;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lj3/p2;", "getStyle", "getSpanStyle", "I", "getLineHeight", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CtaHeadingStyle {
    public static final int $stable = 0;
    private final int lineHeight;

    @NotNull
    private final p2 spanStyle;

    @NotNull
    private final p2 style;

    public CtaHeadingStyle() {
        this(null, null, 0, 7, null);
    }

    public static /* synthetic */ CtaHeadingStyle copy$default(CtaHeadingStyle ctaHeadingStyle, p2 p2Var, p2 p2Var2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            p2Var = ctaHeadingStyle.style;
        }
        if ((i2 & 2) != 0) {
            p2Var2 = ctaHeadingStyle.spanStyle;
        }
        if ((i2 & 4) != 0) {
            i = ctaHeadingStyle.lineHeight;
        }
        return ctaHeadingStyle.copy(p2Var, p2Var2, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final p2 getStyle() {
        return this.style;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final p2 getSpanStyle() {
        return this.spanStyle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getLineHeight() {
        return this.lineHeight;
    }

    @NotNull
    public final CtaHeadingStyle copy(@NotNull p2 style, @NotNull p2 spanStyle, int lineHeight) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(spanStyle, "spanStyle");
        return new CtaHeadingStyle(style, spanStyle, lineHeight);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CtaHeadingStyle)) {
            return false;
        }
        CtaHeadingStyle ctaHeadingStyle = (CtaHeadingStyle) other;
        return Intrinsics.areEqual(this.style, ctaHeadingStyle.style) && Intrinsics.areEqual(this.spanStyle, ctaHeadingStyle.spanStyle) && this.lineHeight == ctaHeadingStyle.lineHeight;
    }

    public final int getLineHeight() {
        return this.lineHeight;
    }

    @NotNull
    public final p2 getSpanStyle() {
        return this.spanStyle;
    }

    @NotNull
    public final p2 getStyle() {
        return this.style;
    }

    public int hashCode() {
        return (((this.style.hashCode() * 31) + this.spanStyle.hashCode()) * 31) + Integer.hashCode(this.lineHeight);
    }

    @NotNull
    public String toString() {
        return "CtaHeadingStyle(style=" + this.style + ", spanStyle=" + this.spanStyle + ", lineHeight=" + this.lineHeight + ")";
    }

    public CtaHeadingStyle(@NotNull p2 p2Var, @NotNull p2 p2Var2, int i) {
        Intrinsics.checkNotNullParameter(p2Var, "style");
        Intrinsics.checkNotNullParameter(p2Var2, "spanStyle");
        this.style = p2Var;
        this.spanStyle = p2Var2;
        this.lineHeight = i;
    }

    public /* synthetic */ CtaHeadingStyle(p2 p2Var, p2 p2Var2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 12, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (m) null, 8, (Object) null) : p2Var, (i2 & 2) != 0 ? MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 12, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (m) null, 8, (Object) null) : p2Var2, (i2 & 4) != 0 ? 18 : i);
    }
}
