package com.disney.wdpro.ma.orion.compose.models.jam.pamModel;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/jam/pamModel/JamHeaderComposableConfig;", "", "headerText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "subHeading", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getHeaderText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSubHeading", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class JamHeaderComposableConfig {
    public static final int $stable = 8;

    @NotNull
    private final TextWithAccessibility headerText;

    @NotNull
    private final TextWithAccessibility subHeading;

    public JamHeaderComposableConfig(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "headerText");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "subHeading");
        this.headerText = textWithAccessibility;
        this.subHeading = textWithAccessibility2;
    }

    public static /* synthetic */ JamHeaderComposableConfig copy$default(JamHeaderComposableConfig jamHeaderComposableConfig, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = jamHeaderComposableConfig.headerText;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = jamHeaderComposableConfig.subHeading;
        }
        return jamHeaderComposableConfig.copy(textWithAccessibility, textWithAccessibility2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getHeaderText() {
        return this.headerText;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getSubHeading() {
        return this.subHeading;
    }

    @NotNull
    public final JamHeaderComposableConfig copy(@NotNull TextWithAccessibility headerText, @NotNull TextWithAccessibility subHeading) {
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(subHeading, "subHeading");
        return new JamHeaderComposableConfig(headerText, subHeading);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JamHeaderComposableConfig)) {
            return false;
        }
        JamHeaderComposableConfig jamHeaderComposableConfig = (JamHeaderComposableConfig) other;
        return Intrinsics.areEqual(this.headerText, jamHeaderComposableConfig.headerText) && Intrinsics.areEqual(this.subHeading, jamHeaderComposableConfig.subHeading);
    }

    @NotNull
    public final TextWithAccessibility getHeaderText() {
        return this.headerText;
    }

    @NotNull
    public final TextWithAccessibility getSubHeading() {
        return this.subHeading;
    }

    public int hashCode() {
        return (this.headerText.hashCode() * 31) + this.subHeading.hashCode();
    }

    @NotNull
    public String toString() {
        return "JamHeaderComposableConfig(headerText=" + this.headerText + ", subHeading=" + this.subHeading + ")";
    }
}
