package com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable;

import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import j3.g3;
import j3.p2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n3.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JD\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0011J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010\u0013¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/CtaTextStyle;", "", "Lj3/p2;", "messageStyle", "spanStyle1", "spanStyle2", "", "lineHeight", "Lj3/g3;", "footerMessageStyle", "<init>", "(Lj3/p2;Lj3/p2;Lj3/p2;ILj3/g3;)V", "component1", "()Lj3/p2;", "component2", "component3", "component4", "()I", "component5", "()Lj3/g3;", "copy", "(Lj3/p2;Lj3/p2;Lj3/p2;ILj3/g3;)Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/CtaTextStyle;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lj3/p2;", "getMessageStyle", "getSpanStyle1", "getSpanStyle2", "I", "getLineHeight", "Lj3/g3;", "getFooterMessageStyle", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CtaTextStyle {
    public static final int $stable = 0;

    @Nullable
    private final g3 footerMessageStyle;
    private final int lineHeight;

    @NotNull
    private final p2 messageStyle;

    @NotNull
    private final p2 spanStyle1;

    @NotNull
    private final p2 spanStyle2;

    public CtaTextStyle(@NotNull p2 p2Var, @NotNull p2 p2Var2, @NotNull p2 p2Var3, int i, @Nullable g3 g3Var) {
        Intrinsics.checkNotNullParameter(p2Var, "messageStyle");
        Intrinsics.checkNotNullParameter(p2Var2, "spanStyle1");
        Intrinsics.checkNotNullParameter(p2Var3, "spanStyle2");
        this.messageStyle = p2Var;
        this.spanStyle1 = p2Var2;
        this.spanStyle2 = p2Var3;
        this.lineHeight = i;
        this.footerMessageStyle = g3Var;
    }

    public static /* synthetic */ CtaTextStyle copy$default(CtaTextStyle ctaTextStyle, p2 p2Var, p2 p2Var2, p2 p2Var3, int i, g3 g3Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            p2Var = ctaTextStyle.messageStyle;
        }
        if ((i2 & 2) != 0) {
            p2Var2 = ctaTextStyle.spanStyle1;
        }
        if ((i2 & 4) != 0) {
            p2Var3 = ctaTextStyle.spanStyle2;
        }
        if ((i2 & 8) != 0) {
            i = ctaTextStyle.lineHeight;
        }
        if ((i2 & 16) != 0) {
            g3Var = ctaTextStyle.footerMessageStyle;
        }
        g3 g3Var2 = g3Var;
        p2 p2Var4 = p2Var3;
        return ctaTextStyle.copy(p2Var, p2Var2, p2Var4, i, g3Var2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final p2 getMessageStyle() {
        return this.messageStyle;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final p2 getSpanStyle1() {
        return this.spanStyle1;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final p2 getSpanStyle2() {
        return this.spanStyle2;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getLineHeight() {
        return this.lineHeight;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final g3 getFooterMessageStyle() {
        return this.footerMessageStyle;
    }

    @NotNull
    public final CtaTextStyle copy(@NotNull p2 messageStyle, @NotNull p2 spanStyle1, @NotNull p2 spanStyle2, int lineHeight, @Nullable g3 footerMessageStyle) {
        Intrinsics.checkNotNullParameter(messageStyle, "messageStyle");
        Intrinsics.checkNotNullParameter(spanStyle1, "spanStyle1");
        Intrinsics.checkNotNullParameter(spanStyle2, "spanStyle2");
        return new CtaTextStyle(messageStyle, spanStyle1, spanStyle2, lineHeight, footerMessageStyle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CtaTextStyle)) {
            return false;
        }
        CtaTextStyle ctaTextStyle = (CtaTextStyle) other;
        return Intrinsics.areEqual(this.messageStyle, ctaTextStyle.messageStyle) && Intrinsics.areEqual(this.spanStyle1, ctaTextStyle.spanStyle1) && Intrinsics.areEqual(this.spanStyle2, ctaTextStyle.spanStyle2) && this.lineHeight == ctaTextStyle.lineHeight && Intrinsics.areEqual(this.footerMessageStyle, ctaTextStyle.footerMessageStyle);
    }

    @Nullable
    public final g3 getFooterMessageStyle() {
        return this.footerMessageStyle;
    }

    public final int getLineHeight() {
        return this.lineHeight;
    }

    @NotNull
    public final p2 getMessageStyle() {
        return this.messageStyle;
    }

    @NotNull
    public final p2 getSpanStyle1() {
        return this.spanStyle1;
    }

    @NotNull
    public final p2 getSpanStyle2() {
        return this.spanStyle2;
    }

    public int hashCode() {
        int iHashCode = ((((((this.messageStyle.hashCode() * 31) + this.spanStyle1.hashCode()) * 31) + this.spanStyle2.hashCode()) * 31) + Integer.hashCode(this.lineHeight)) * 31;
        g3 g3Var = this.footerMessageStyle;
        return iHashCode + (g3Var == null ? 0 : g3Var.hashCode());
    }

    @NotNull
    public String toString() {
        return "CtaTextStyle(messageStyle=" + this.messageStyle + ", spanStyle1=" + this.spanStyle1 + ", spanStyle2=" + this.spanStyle2 + ", lineHeight=" + this.lineHeight + ", footerMessageStyle=" + this.footerMessageStyle + ")";
    }

    public /* synthetic */ CtaTextStyle(p2 p2Var, p2 p2Var2, p2 p2Var3, int i, g3 g3Var, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(p2Var, (i2 & 2) != 0 ? MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (m) null, 8, (Object) null) : p2Var2, (i2 & 4) != 0 ? MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (m) null, 8, (Object) null) : p2Var3, i, (i2 & 16) != 0 ? null : g3Var);
    }
}
