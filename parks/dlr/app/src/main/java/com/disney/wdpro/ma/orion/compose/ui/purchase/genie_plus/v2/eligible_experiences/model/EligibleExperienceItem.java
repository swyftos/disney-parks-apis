package com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.model;

import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/model/EligibleExperienceItem;", "", "<init>", "()V", "TitleHeader", "EligibleExperience", "Description", "Divider", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/model/EligibleExperienceItem$Description;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/model/EligibleExperienceItem$Divider;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/model/EligibleExperienceItem$EligibleExperience;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/model/EligibleExperienceItem$TitleHeader;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class EligibleExperienceItem {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/model/EligibleExperienceItem$Description;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/model/EligibleExperienceItem;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Description extends EligibleExperienceItem {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Description(@NotNull TextWithAccessibility textWithAccessibility) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            this.text = textWithAccessibility;
        }

        public static /* synthetic */ Description copy$default(Description description, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = description.text;
            }
            return description.copy(textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getText() {
            return this.text;
        }

        @NotNull
        public final Description copy(@NotNull TextWithAccessibility text) {
            Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            return new Description(text);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Description) && Intrinsics.areEqual(this.text, ((Description) other).text);
        }

        @NotNull
        public final TextWithAccessibility getText() {
            return this.text;
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Description(text=" + this.text + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/model/EligibleExperienceItem$Divider;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/model/EligibleExperienceItem;", "padding", "Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;", "<init>", "(Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;)V", "getPadding", "()Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Divider extends EligibleExperienceItem {
        public static final int $stable = MAPadding.$stable;

        @NotNull
        private final MAPadding padding;

        /* JADX WARN: Illegal instructions before constructor call */
        public Divider() {
            MAPadding mAPadding = null;
            this(mAPadding, 1, mAPadding);
        }

        public static /* synthetic */ Divider copy$default(Divider divider, MAPadding mAPadding, int i, Object obj) {
            if ((i & 1) != 0) {
                mAPadding = divider.padding;
            }
            return divider.copy(mAPadding);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAPadding getPadding() {
            return this.padding;
        }

        @NotNull
        public final Divider copy(@NotNull MAPadding padding) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            return new Divider(padding);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Divider) && Intrinsics.areEqual(this.padding, ((Divider) other).padding);
        }

        @NotNull
        public final MAPadding getPadding() {
            return this.padding;
        }

        public int hashCode() {
            return this.padding.hashCode();
        }

        @NotNull
        public String toString() {
            return "Divider(padding=" + this.padding + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Divider(@NotNull MAPadding mAPadding) {
            super(null);
            Intrinsics.checkNotNullParameter(mAPadding, "padding");
            this.padding = mAPadding;
        }

        public /* synthetic */ Divider(MAPadding mAPadding, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new MAPadding(0.0f, 0.0f, 0.0f, 0.0f, 15, (DefaultConstructorMarker) null) : mAPadding);
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/model/EligibleExperienceItem$EligibleExperience;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/model/EligibleExperienceItem;", "experienceName", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "parkName", ComposeSessionReplayConstants.CSS.HEIGHT, "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "getExperienceName", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getParkName", "getHeight", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class EligibleExperience extends EligibleExperienceItem {
        public static final int $stable = 8;

        @NotNull
        private final MAAssetType asset;

        @NotNull
        private final TextWithAccessibility experienceName;

        @NotNull
        private final TextWithAccessibility height;

        @NotNull
        private final TextWithAccessibility parkName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EligibleExperience(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull MAAssetType mAAssetType) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "experienceName");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "parkName");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, ComposeSessionReplayConstants.CSS.HEIGHT);
            Intrinsics.checkNotNullParameter(mAAssetType, "asset");
            this.experienceName = textWithAccessibility;
            this.parkName = textWithAccessibility2;
            this.height = textWithAccessibility3;
            this.asset = mAAssetType;
        }

        public static /* synthetic */ EligibleExperience copy$default(EligibleExperience eligibleExperience, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, MAAssetType mAAssetType, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = eligibleExperience.experienceName;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = eligibleExperience.parkName;
            }
            if ((i & 4) != 0) {
                textWithAccessibility3 = eligibleExperience.height;
            }
            if ((i & 8) != 0) {
                mAAssetType = eligibleExperience.asset;
            }
            return eligibleExperience.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, mAAssetType);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getExperienceName() {
            return this.experienceName;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getParkName() {
            return this.parkName;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getHeight() {
            return this.height;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        public final EligibleExperience copy(@NotNull TextWithAccessibility experienceName, @NotNull TextWithAccessibility parkName, @NotNull TextWithAccessibility height, @NotNull MAAssetType asset) {
            Intrinsics.checkNotNullParameter(experienceName, "experienceName");
            Intrinsics.checkNotNullParameter(parkName, "parkName");
            Intrinsics.checkNotNullParameter(height, ComposeSessionReplayConstants.CSS.HEIGHT);
            Intrinsics.checkNotNullParameter(asset, "asset");
            return new EligibleExperience(experienceName, parkName, height, asset);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EligibleExperience)) {
                return false;
            }
            EligibleExperience eligibleExperience = (EligibleExperience) other;
            return Intrinsics.areEqual(this.experienceName, eligibleExperience.experienceName) && Intrinsics.areEqual(this.parkName, eligibleExperience.parkName) && Intrinsics.areEqual(this.height, eligibleExperience.height) && Intrinsics.areEqual(this.asset, eligibleExperience.asset);
        }

        @NotNull
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        public final TextWithAccessibility getExperienceName() {
            return this.experienceName;
        }

        @NotNull
        public final TextWithAccessibility getHeight() {
            return this.height;
        }

        @NotNull
        public final TextWithAccessibility getParkName() {
            return this.parkName;
        }

        public int hashCode() {
            return (((((this.experienceName.hashCode() * 31) + this.parkName.hashCode()) * 31) + this.height.hashCode()) * 31) + this.asset.hashCode();
        }

        @NotNull
        public String toString() {
            return "EligibleExperience(experienceName=" + this.experienceName + ", parkName=" + this.parkName + ", height=" + this.height + ", asset=" + this.asset + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/model/EligibleExperienceItem$TitleHeader;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/model/EligibleExperienceItem;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TitleHeader extends EligibleExperienceItem {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TitleHeader(@NotNull TextWithAccessibility textWithAccessibility) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            this.text = textWithAccessibility;
        }

        public static /* synthetic */ TitleHeader copy$default(TitleHeader titleHeader, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = titleHeader.text;
            }
            return titleHeader.copy(textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getText() {
            return this.text;
        }

        @NotNull
        public final TitleHeader copy(@NotNull TextWithAccessibility text) {
            Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            return new TitleHeader(text);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TitleHeader) && Intrinsics.areEqual(this.text, ((TitleHeader) other).text);
        }

        @NotNull
        public final TextWithAccessibility getText() {
            return this.text;
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "TitleHeader(text=" + this.text + ")";
        }
    }

    public /* synthetic */ EligibleExperienceItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private EligibleExperienceItem() {
    }
}
