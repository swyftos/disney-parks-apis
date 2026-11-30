package com.disney.wdpro.ma.orion.ui.experiences.bundle_banner.wdw.adapters.not_purchased.compose.model;

import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import j3.g3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n3.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/wdw/adapters/not_purchased/compose/model/OrionNotPurchasedBundleBannerContentConfiguration;", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "heading", "Lj3/g3;", "headingStyle", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lj3/g3;)V", "component1", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component2", "()Lj3/g3;", "copy", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lj3/g3;)Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/wdw/adapters/not_purchased/compose/model/OrionNotPurchasedBundleBannerContentConfiguration;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getHeading", "Lj3/g3;", "getHeadingStyle", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionNotPurchasedBundleBannerContentConfiguration {

    @NotNull
    private final TextWithAccessibility heading;

    @NotNull
    private final g3 headingStyle;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/wdw/adapters/not_purchased/compose/model/OrionNotPurchasedBundleBannerContentConfiguration$Companion;", "", "<init>", "()V", "Lj3/g3;", "getBookedBannerDefaultTextStyle", "()Lj3/g3;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final g3 getBookedBannerDefaultTextStyle() {
            return MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 18, MAHyperionColors.INSTANCE.getBlue().getColor700-0d7_KjU(), (m) null, 27, 8, (Object) null);
        }

        private Companion() {
        }
    }

    public OrionNotPurchasedBundleBannerContentConfiguration(@NotNull TextWithAccessibility textWithAccessibility, @NotNull g3 g3Var) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "heading");
        Intrinsics.checkNotNullParameter(g3Var, "headingStyle");
        this.heading = textWithAccessibility;
        this.headingStyle = g3Var;
    }

    public static /* synthetic */ OrionNotPurchasedBundleBannerContentConfiguration copy$default(OrionNotPurchasedBundleBannerContentConfiguration orionNotPurchasedBundleBannerContentConfiguration, TextWithAccessibility textWithAccessibility, g3 g3Var, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionNotPurchasedBundleBannerContentConfiguration.heading;
        }
        if ((i & 2) != 0) {
            g3Var = orionNotPurchasedBundleBannerContentConfiguration.headingStyle;
        }
        return orionNotPurchasedBundleBannerContentConfiguration.copy(textWithAccessibility, g3Var);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getHeading() {
        return this.heading;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final g3 getHeadingStyle() {
        return this.headingStyle;
    }

    @NotNull
    public final OrionNotPurchasedBundleBannerContentConfiguration copy(@NotNull TextWithAccessibility heading, @NotNull g3 headingStyle) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(headingStyle, "headingStyle");
        return new OrionNotPurchasedBundleBannerContentConfiguration(heading, headingStyle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionNotPurchasedBundleBannerContentConfiguration)) {
            return false;
        }
        OrionNotPurchasedBundleBannerContentConfiguration orionNotPurchasedBundleBannerContentConfiguration = (OrionNotPurchasedBundleBannerContentConfiguration) other;
        return Intrinsics.areEqual(this.heading, orionNotPurchasedBundleBannerContentConfiguration.heading) && Intrinsics.areEqual(this.headingStyle, orionNotPurchasedBundleBannerContentConfiguration.headingStyle);
    }

    @NotNull
    public final TextWithAccessibility getHeading() {
        return this.heading;
    }

    @NotNull
    public final g3 getHeadingStyle() {
        return this.headingStyle;
    }

    public int hashCode() {
        return (this.heading.hashCode() * 31) + this.headingStyle.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionNotPurchasedBundleBannerContentConfiguration(heading=" + this.heading + ", headingStyle=" + this.headingStyle + ")";
    }

    public /* synthetic */ OrionNotPurchasedBundleBannerContentConfiguration(TextWithAccessibility textWithAccessibility, g3 g3Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, (i & 2) != 0 ? INSTANCE.getBookedBannerDefaultTextStyle() : g3Var);
    }
}
