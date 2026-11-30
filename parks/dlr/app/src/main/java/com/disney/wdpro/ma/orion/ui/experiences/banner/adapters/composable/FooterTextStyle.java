package com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable;

import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import j3.g3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n3.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/FooterTextStyle;", "", "Lj3/g3;", "footerMessageStyle", "<init>", "(Lj3/g3;)V", "component1", "()Lj3/g3;", "copy", "(Lj3/g3;)Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/FooterTextStyle;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lj3/g3;", "getFooterMessageStyle", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FooterTextStyle {
    public static final int $stable = 0;

    @NotNull
    private final g3 footerMessageStyle;

    /* JADX WARN: Illegal instructions before constructor call */
    public FooterTextStyle() {
        g3 g3Var = null;
        this(g3Var, 1, g3Var);
    }

    public static /* synthetic */ FooterTextStyle copy$default(FooterTextStyle footerTextStyle, g3 g3Var, int i, Object obj) {
        if ((i & 1) != 0) {
            g3Var = footerTextStyle.footerMessageStyle;
        }
        return footerTextStyle.copy(g3Var);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final g3 getFooterMessageStyle() {
        return this.footerMessageStyle;
    }

    @NotNull
    public final FooterTextStyle copy(@NotNull g3 footerMessageStyle) {
        Intrinsics.checkNotNullParameter(footerMessageStyle, "footerMessageStyle");
        return new FooterTextStyle(footerMessageStyle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FooterTextStyle) && Intrinsics.areEqual(this.footerMessageStyle, ((FooterTextStyle) other).footerMessageStyle);
    }

    @NotNull
    public final g3 getFooterMessageStyle() {
        return this.footerMessageStyle;
    }

    public int hashCode() {
        return this.footerMessageStyle.hashCode();
    }

    @NotNull
    public String toString() {
        return "FooterTextStyle(footerMessageStyle=" + this.footerMessageStyle + ")";
    }

    public FooterTextStyle(@NotNull g3 g3Var) {
        Intrinsics.checkNotNullParameter(g3Var, "footerMessageStyle");
        this.footerMessageStyle = g3Var;
    }

    public /* synthetic */ FooterTextStyle(g3 g3Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.BLACK_900, 12, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (m) null, 18, 8, (Object) null) : g3Var);
    }
}
