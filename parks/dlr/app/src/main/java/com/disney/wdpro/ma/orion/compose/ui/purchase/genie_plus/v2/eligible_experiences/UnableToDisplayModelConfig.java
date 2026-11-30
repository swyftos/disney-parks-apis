package com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences;

import com.disney.wdpro.ma.orion.compose.ui.common.model.OrionCtaWithListener;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/UnableToDisplayModelConfig;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "retryCta", "Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionCtaWithListener;", "closeCta", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionCtaWithListener;Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionCtaWithListener;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDescription", "getRetryCta", "()Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionCtaWithListener;", "getCloseCta", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UnableToDisplayModelConfig {
    public static final int $stable = 8;

    @NotNull
    private final OrionCtaWithListener closeCta;

    @NotNull
    private final TextWithAccessibility description;

    @NotNull
    private final OrionCtaWithListener retryCta;

    @NotNull
    private final TextWithAccessibility title;

    public UnableToDisplayModelConfig(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull OrionCtaWithListener orionCtaWithListener, @NotNull OrionCtaWithListener orionCtaWithListener2) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(orionCtaWithListener, "retryCta");
        Intrinsics.checkNotNullParameter(orionCtaWithListener2, "closeCta");
        this.title = textWithAccessibility;
        this.description = textWithAccessibility2;
        this.retryCta = orionCtaWithListener;
        this.closeCta = orionCtaWithListener2;
    }

    public static /* synthetic */ UnableToDisplayModelConfig copy$default(UnableToDisplayModelConfig unableToDisplayModelConfig, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, OrionCtaWithListener orionCtaWithListener, OrionCtaWithListener orionCtaWithListener2, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = unableToDisplayModelConfig.title;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = unableToDisplayModelConfig.description;
        }
        if ((i & 4) != 0) {
            orionCtaWithListener = unableToDisplayModelConfig.retryCta;
        }
        if ((i & 8) != 0) {
            orionCtaWithListener2 = unableToDisplayModelConfig.closeCta;
        }
        return unableToDisplayModelConfig.copy(textWithAccessibility, textWithAccessibility2, orionCtaWithListener, orionCtaWithListener2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getDescription() {
        return this.description;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrionCtaWithListener getRetryCta() {
        return this.retryCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OrionCtaWithListener getCloseCta() {
        return this.closeCta;
    }

    @NotNull
    public final UnableToDisplayModelConfig copy(@NotNull TextWithAccessibility title, @NotNull TextWithAccessibility description, @NotNull OrionCtaWithListener retryCta, @NotNull OrionCtaWithListener closeCta) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(retryCta, "retryCta");
        Intrinsics.checkNotNullParameter(closeCta, "closeCta");
        return new UnableToDisplayModelConfig(title, description, retryCta, closeCta);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnableToDisplayModelConfig)) {
            return false;
        }
        UnableToDisplayModelConfig unableToDisplayModelConfig = (UnableToDisplayModelConfig) other;
        return Intrinsics.areEqual(this.title, unableToDisplayModelConfig.title) && Intrinsics.areEqual(this.description, unableToDisplayModelConfig.description) && Intrinsics.areEqual(this.retryCta, unableToDisplayModelConfig.retryCta) && Intrinsics.areEqual(this.closeCta, unableToDisplayModelConfig.closeCta);
    }

    @NotNull
    public final OrionCtaWithListener getCloseCta() {
        return this.closeCta;
    }

    @NotNull
    public final TextWithAccessibility getDescription() {
        return this.description;
    }

    @NotNull
    public final OrionCtaWithListener getRetryCta() {
        return this.retryCta;
    }

    @NotNull
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.retryCta.hashCode()) * 31) + this.closeCta.hashCode();
    }

    @NotNull
    public String toString() {
        return "UnableToDisplayModelConfig(title=" + this.title + ", description=" + this.description + ", retryCta=" + this.retryCta + ", closeCta=" + this.closeCta + ")";
    }
}
