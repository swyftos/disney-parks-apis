package com.disney.wdpro.ma.das.ui.detail.compose.items;

import com.disney.wdpro.ma.das.cms.dynamicdata.common.DasDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.das.domain.model.DasGuestModel;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "Header", "LabelValue", "TicketRedemptionInfo", "ActionButtons", "PartyList", "Summary", "AccessibilityDropdown", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$AccessibilityDropdown;", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$ActionButtons;", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$Header;", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$LabelValue;", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$PartyList;", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$Summary;", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$TicketRedemptionInfo;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class DasDetailItem {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$AccessibilityDropdown;", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem;", "title", _UrlKt.FRAGMENT_ENCODE_SET, "descriptions", _UrlKt.FRAGMENT_ENCODE_SET, "expandedAccessibility", "collapsedAccessibility", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDescriptions", "()Ljava/util/List;", "getExpandedAccessibility", "getCollapsedAccessibility", "component1", "component2", "component3", "component4", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AccessibilityDropdown extends DasDetailItem {
        public static final int $stable = 8;

        @NotNull
        private final String collapsedAccessibility;

        @NotNull
        private final List<String> descriptions;

        @NotNull
        private final String expandedAccessibility;

        @NotNull
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AccessibilityDropdown(@NotNull String str, @NotNull List<String> list, @NotNull String str2, @NotNull String str3) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(list, "descriptions");
            Intrinsics.checkNotNullParameter(str2, "expandedAccessibility");
            Intrinsics.checkNotNullParameter(str3, "collapsedAccessibility");
            this.title = str;
            this.descriptions = list;
            this.expandedAccessibility = str2;
            this.collapsedAccessibility = str3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AccessibilityDropdown copy$default(AccessibilityDropdown accessibilityDropdown, String str, List list, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = accessibilityDropdown.title;
            }
            if ((i & 2) != 0) {
                list = accessibilityDropdown.descriptions;
            }
            if ((i & 4) != 0) {
                str2 = accessibilityDropdown.expandedAccessibility;
            }
            if ((i & 8) != 0) {
                str3 = accessibilityDropdown.collapsedAccessibility;
            }
            return accessibilityDropdown.copy(str, list, str2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final List<String> component2() {
            return this.descriptions;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getExpandedAccessibility() {
            return this.expandedAccessibility;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCollapsedAccessibility() {
            return this.collapsedAccessibility;
        }

        @NotNull
        public final AccessibilityDropdown copy(@NotNull String title, @NotNull List<String> descriptions, @NotNull String expandedAccessibility, @NotNull String collapsedAccessibility) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(descriptions, "descriptions");
            Intrinsics.checkNotNullParameter(expandedAccessibility, "expandedAccessibility");
            Intrinsics.checkNotNullParameter(collapsedAccessibility, "collapsedAccessibility");
            return new AccessibilityDropdown(title, descriptions, expandedAccessibility, collapsedAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AccessibilityDropdown)) {
                return false;
            }
            AccessibilityDropdown accessibilityDropdown = (AccessibilityDropdown) other;
            return Intrinsics.areEqual(this.title, accessibilityDropdown.title) && Intrinsics.areEqual(this.descriptions, accessibilityDropdown.descriptions) && Intrinsics.areEqual(this.expandedAccessibility, accessibilityDropdown.expandedAccessibility) && Intrinsics.areEqual(this.collapsedAccessibility, accessibilityDropdown.collapsedAccessibility);
        }

        @NotNull
        public final String getCollapsedAccessibility() {
            return this.collapsedAccessibility;
        }

        @NotNull
        public final List<String> getDescriptions() {
            return this.descriptions;
        }

        @NotNull
        public final String getExpandedAccessibility() {
            return this.expandedAccessibility;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((((this.title.hashCode() * 31) + this.descriptions.hashCode()) * 31) + this.expandedAccessibility.hashCode()) * 31) + this.collapsedAccessibility.hashCode();
        }

        @NotNull
        public String toString() {
            return "AccessibilityDropdown(title=" + this.title + ", descriptions=" + this.descriptions + ", expandedAccessibility=" + this.expandedAccessibility + ", collapsedAccessibility=" + this.collapsedAccessibility + ")";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$ActionButtons;", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem;", "mapLabel", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "mapDeeplink", _UrlKt.FRAGMENT_ENCODE_SET, "mapIcon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "cancelLabel", "cancelIcon", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "getMapLabel", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getMapDeeplink", "()Ljava/lang/String;", "getMapIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getCancelLabel", "getCancelIcon", "component1", "component2", "component3", "component4", "component5", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ActionButtons extends DasDetailItem {
        public static final int $stable = 8;

        @NotNull
        private final MAAssetType cancelIcon;

        @Nullable
        private final TextWithAccessibility cancelLabel;

        @NotNull
        private final String mapDeeplink;

        @NotNull
        private final MAAssetType mapIcon;

        @NotNull
        private final TextWithAccessibility mapLabel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ActionButtons(@NotNull TextWithAccessibility textWithAccessibility, @NotNull String str, @NotNull MAAssetType mAAssetType, @Nullable TextWithAccessibility textWithAccessibility2, @NotNull MAAssetType mAAssetType2) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "mapLabel");
            Intrinsics.checkNotNullParameter(str, "mapDeeplink");
            Intrinsics.checkNotNullParameter(mAAssetType, "mapIcon");
            Intrinsics.checkNotNullParameter(mAAssetType2, "cancelIcon");
            this.mapLabel = textWithAccessibility;
            this.mapDeeplink = str;
            this.mapIcon = mAAssetType;
            this.cancelLabel = textWithAccessibility2;
            this.cancelIcon = mAAssetType2;
        }

        public static /* synthetic */ ActionButtons copy$default(ActionButtons actionButtons, TextWithAccessibility textWithAccessibility, String str, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility2, MAAssetType mAAssetType2, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = actionButtons.mapLabel;
            }
            if ((i & 2) != 0) {
                str = actionButtons.mapDeeplink;
            }
            if ((i & 4) != 0) {
                mAAssetType = actionButtons.mapIcon;
            }
            if ((i & 8) != 0) {
                textWithAccessibility2 = actionButtons.cancelLabel;
            }
            if ((i & 16) != 0) {
                mAAssetType2 = actionButtons.cancelIcon;
            }
            MAAssetType mAAssetType3 = mAAssetType2;
            MAAssetType mAAssetType4 = mAAssetType;
            return actionButtons.copy(textWithAccessibility, str, mAAssetType4, textWithAccessibility2, mAAssetType3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getMapLabel() {
            return this.mapLabel;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMapDeeplink() {
            return this.mapDeeplink;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MAAssetType getMapIcon() {
            return this.mapIcon;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TextWithAccessibility getCancelLabel() {
            return this.cancelLabel;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final MAAssetType getCancelIcon() {
            return this.cancelIcon;
        }

        @NotNull
        public final ActionButtons copy(@NotNull TextWithAccessibility mapLabel, @NotNull String mapDeeplink, @NotNull MAAssetType mapIcon, @Nullable TextWithAccessibility cancelLabel, @NotNull MAAssetType cancelIcon) {
            Intrinsics.checkNotNullParameter(mapLabel, "mapLabel");
            Intrinsics.checkNotNullParameter(mapDeeplink, "mapDeeplink");
            Intrinsics.checkNotNullParameter(mapIcon, "mapIcon");
            Intrinsics.checkNotNullParameter(cancelIcon, "cancelIcon");
            return new ActionButtons(mapLabel, mapDeeplink, mapIcon, cancelLabel, cancelIcon);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionButtons)) {
                return false;
            }
            ActionButtons actionButtons = (ActionButtons) other;
            return Intrinsics.areEqual(this.mapLabel, actionButtons.mapLabel) && Intrinsics.areEqual(this.mapDeeplink, actionButtons.mapDeeplink) && Intrinsics.areEqual(this.mapIcon, actionButtons.mapIcon) && Intrinsics.areEqual(this.cancelLabel, actionButtons.cancelLabel) && Intrinsics.areEqual(this.cancelIcon, actionButtons.cancelIcon);
        }

        @NotNull
        public final MAAssetType getCancelIcon() {
            return this.cancelIcon;
        }

        @Nullable
        public final TextWithAccessibility getCancelLabel() {
            return this.cancelLabel;
        }

        @NotNull
        public final String getMapDeeplink() {
            return this.mapDeeplink;
        }

        @NotNull
        public final MAAssetType getMapIcon() {
            return this.mapIcon;
        }

        @NotNull
        public final TextWithAccessibility getMapLabel() {
            return this.mapLabel;
        }

        public int hashCode() {
            int iHashCode = ((((this.mapLabel.hashCode() * 31) + this.mapDeeplink.hashCode()) * 31) + this.mapIcon.hashCode()) * 31;
            TextWithAccessibility textWithAccessibility = this.cancelLabel;
            return ((iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31) + this.cancelIcon.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionButtons(mapLabel=" + this.mapLabel + ", mapDeeplink=" + this.mapDeeplink + ", mapIcon=" + this.mapIcon + ", cancelLabel=" + this.cancelLabel + ", cancelIcon=" + this.cancelIcon + ")";
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$PartyList;", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem;", "sectionTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "guests", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$PartyList$PartyGuest;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "getSectionTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getGuests", "()Ljava/util/List;", "component1", "component2", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "PartyGuest", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PartyList extends DasDetailItem {
        public static final int $stable = 8;

        @NotNull
        private final List<PartyGuest> guests;

        @NotNull
        private final TextWithAccessibility sectionTitle;

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$PartyList$PartyGuest;", _UrlKt.FRAGMENT_ENCODE_SET, "guestId", _UrlKt.FRAGMENT_ENCODE_SET, "displayedName", "avatar", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "admissionType", "Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;)V", "getGuestId", "()Ljava/lang/String;", "getDisplayedName", "getAvatar", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getAdmissionType", "()Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;", "component1", "component2", "component3", "component4", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PartyGuest {
            public static final int $stable = 8;

            @Nullable
            private final DasGuestModel.AdmissionType admissionType;

            @NotNull
            private final MAAssetType avatar;

            @NotNull
            private final String displayedName;

            @NotNull
            private final String guestId;

            public PartyGuest(@NotNull String str, @NotNull String str2, @NotNull MAAssetType mAAssetType, @Nullable DasGuestModel.AdmissionType admissionType) {
                Intrinsics.checkNotNullParameter(str, "guestId");
                Intrinsics.checkNotNullParameter(str2, "displayedName");
                Intrinsics.checkNotNullParameter(mAAssetType, "avatar");
                this.guestId = str;
                this.displayedName = str2;
                this.avatar = mAAssetType;
                this.admissionType = admissionType;
            }

            public static /* synthetic */ PartyGuest copy$default(PartyGuest partyGuest, String str, String str2, MAAssetType mAAssetType, DasGuestModel.AdmissionType admissionType, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = partyGuest.guestId;
                }
                if ((i & 2) != 0) {
                    str2 = partyGuest.displayedName;
                }
                if ((i & 4) != 0) {
                    mAAssetType = partyGuest.avatar;
                }
                if ((i & 8) != 0) {
                    admissionType = partyGuest.admissionType;
                }
                return partyGuest.copy(str, str2, mAAssetType, admissionType);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getGuestId() {
                return this.guestId;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getDisplayedName() {
                return this.displayedName;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final MAAssetType getAvatar() {
                return this.avatar;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final DasGuestModel.AdmissionType getAdmissionType() {
                return this.admissionType;
            }

            @NotNull
            public final PartyGuest copy(@NotNull String guestId, @NotNull String displayedName, @NotNull MAAssetType avatar, @Nullable DasGuestModel.AdmissionType admissionType) {
                Intrinsics.checkNotNullParameter(guestId, "guestId");
                Intrinsics.checkNotNullParameter(displayedName, "displayedName");
                Intrinsics.checkNotNullParameter(avatar, "avatar");
                return new PartyGuest(guestId, displayedName, avatar, admissionType);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PartyGuest)) {
                    return false;
                }
                PartyGuest partyGuest = (PartyGuest) other;
                return Intrinsics.areEqual(this.guestId, partyGuest.guestId) && Intrinsics.areEqual(this.displayedName, partyGuest.displayedName) && Intrinsics.areEqual(this.avatar, partyGuest.avatar) && this.admissionType == partyGuest.admissionType;
            }

            @Nullable
            public final DasGuestModel.AdmissionType getAdmissionType() {
                return this.admissionType;
            }

            @NotNull
            public final MAAssetType getAvatar() {
                return this.avatar;
            }

            @NotNull
            public final String getDisplayedName() {
                return this.displayedName;
            }

            @NotNull
            public final String getGuestId() {
                return this.guestId;
            }

            public int hashCode() {
                int iHashCode = ((((this.guestId.hashCode() * 31) + this.displayedName.hashCode()) * 31) + this.avatar.hashCode()) * 31;
                DasGuestModel.AdmissionType admissionType = this.admissionType;
                return iHashCode + (admissionType == null ? 0 : admissionType.hashCode());
            }

            @NotNull
            public String toString() {
                return "PartyGuest(guestId=" + this.guestId + ", displayedName=" + this.displayedName + ", avatar=" + this.avatar + ", admissionType=" + this.admissionType + ")";
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PartyList(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<PartyGuest> list) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "sectionTitle");
            Intrinsics.checkNotNullParameter(list, "guests");
            this.sectionTitle = textWithAccessibility;
            this.guests = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PartyList copy$default(PartyList partyList, TextWithAccessibility textWithAccessibility, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = partyList.sectionTitle;
            }
            if ((i & 2) != 0) {
                list = partyList.guests;
            }
            return partyList.copy(textWithAccessibility, list);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getSectionTitle() {
            return this.sectionTitle;
        }

        @NotNull
        public final List<PartyGuest> component2() {
            return this.guests;
        }

        @NotNull
        public final PartyList copy(@NotNull TextWithAccessibility sectionTitle, @NotNull List<PartyGuest> guests) {
            Intrinsics.checkNotNullParameter(sectionTitle, "sectionTitle");
            Intrinsics.checkNotNullParameter(guests, "guests");
            return new PartyList(sectionTitle, guests);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PartyList)) {
                return false;
            }
            PartyList partyList = (PartyList) other;
            return Intrinsics.areEqual(this.sectionTitle, partyList.sectionTitle) && Intrinsics.areEqual(this.guests, partyList.guests);
        }

        @NotNull
        public final List<PartyGuest> getGuests() {
            return this.guests;
        }

        @NotNull
        public final TextWithAccessibility getSectionTitle() {
            return this.sectionTitle;
        }

        public int hashCode() {
            return (this.sectionTitle.hashCode() * 31) + this.guests.hashCode();
        }

        @NotNull
        public String toString() {
            return "PartyList(sectionTitle=" + this.sectionTitle + ", guests=" + this.guests + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$Summary;", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem;", "text", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Summary extends DasDetailItem {
        public static final int $stable = 0;

        @NotNull
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Summary(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "text");
            this.text = str;
        }

        public static /* synthetic */ Summary copy$default(Summary summary, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = summary.text;
            }
            return summary.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final Summary copy(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Summary(text);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Summary) && Intrinsics.areEqual(this.text, ((Summary) other).text);
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Summary(text=" + this.text + ")";
        }
    }

    public /* synthetic */ DasDetailItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private DasDetailItem() {
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$TicketRedemptionInfo;", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem;", "text", _UrlKt.FRAGMENT_ENCODE_SET, "icon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "getText", "()Ljava/lang/String;", "getIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "component1", "component2", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TicketRedemptionInfo extends DasDetailItem {
        public static final int $stable = 8;

        @NotNull
        private final MAAssetType icon;

        @NotNull
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TicketRedemptionInfo(@NotNull String str, @NotNull MAAssetType mAAssetType) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "text");
            Intrinsics.checkNotNullParameter(mAAssetType, "icon");
            this.text = str;
            this.icon = mAAssetType;
        }

        public static /* synthetic */ TicketRedemptionInfo copy$default(TicketRedemptionInfo ticketRedemptionInfo, String str, MAAssetType mAAssetType, int i, Object obj) {
            if ((i & 1) != 0) {
                str = ticketRedemptionInfo.text;
            }
            if ((i & 2) != 0) {
                mAAssetType = ticketRedemptionInfo.icon;
            }
            return ticketRedemptionInfo.copy(str, mAAssetType);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAAssetType getIcon() {
            return this.icon;
        }

        @NotNull
        public final TicketRedemptionInfo copy(@NotNull String text, @NotNull MAAssetType icon) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(icon, "icon");
            return new TicketRedemptionInfo(text, icon);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TicketRedemptionInfo)) {
                return false;
            }
            TicketRedemptionInfo ticketRedemptionInfo = (TicketRedemptionInfo) other;
            return Intrinsics.areEqual(this.text, ticketRedemptionInfo.text) && Intrinsics.areEqual(this.icon, ticketRedemptionInfo.icon);
        }

        @NotNull
        public final MAAssetType getIcon() {
            return this.icon;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "TicketRedemptionInfo(text=" + this.text + ", icon=" + this.icon + ")";
        }

        public /* synthetic */ TicketRedemptionInfo(String str, MAAssetType mAAssetType, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? DasDefaultPeptasiaAssetTypes.INSTANCE.getInformationIcon() : mAAssetType);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001dB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$LabelValue;", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem;", "label", _UrlKt.FRAGMENT_ENCODE_SET, "value", "valueStyle", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$LabelValue$ValueStyle;", "flush", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$LabelValue$ValueStyle;Z)V", "getLabel", "()Ljava/lang/String;", "getValue", "getValueStyle", "()Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$LabelValue$ValueStyle;", "getFlush", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ValueStyle", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LabelValue extends DasDetailItem {
        public static final int $stable = 0;
        private final boolean flush;

        @NotNull
        private final String label;

        @NotNull
        private final String value;

        @NotNull
        private final ValueStyle valueStyle;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$LabelValue$ValueStyle;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Ljava/lang/String;I)V", "LARGE", "COMPACT", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public enum ValueStyle {
            LARGE,
            COMPACT;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            @NotNull
            public static EnumEntries<ValueStyle> getEntries() {
                return $ENTRIES;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LabelValue(@NotNull String str, @NotNull String str2, @NotNull ValueStyle valueStyle, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "label");
            Intrinsics.checkNotNullParameter(str2, "value");
            Intrinsics.checkNotNullParameter(valueStyle, "valueStyle");
            this.label = str;
            this.value = str2;
            this.valueStyle = valueStyle;
            this.flush = z;
        }

        public static /* synthetic */ LabelValue copy$default(LabelValue labelValue, String str, String str2, ValueStyle valueStyle, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = labelValue.label;
            }
            if ((i & 2) != 0) {
                str2 = labelValue.value;
            }
            if ((i & 4) != 0) {
                valueStyle = labelValue.valueStyle;
            }
            if ((i & 8) != 0) {
                z = labelValue.flush;
            }
            return labelValue.copy(str, str2, valueStyle, z);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ValueStyle getValueStyle() {
            return this.valueStyle;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getFlush() {
            return this.flush;
        }

        @NotNull
        public final LabelValue copy(@NotNull String label, @NotNull String value, @NotNull ValueStyle valueStyle, boolean flush) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(valueStyle, "valueStyle");
            return new LabelValue(label, value, valueStyle, flush);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LabelValue)) {
                return false;
            }
            LabelValue labelValue = (LabelValue) other;
            return Intrinsics.areEqual(this.label, labelValue.label) && Intrinsics.areEqual(this.value, labelValue.value) && this.valueStyle == labelValue.valueStyle && this.flush == labelValue.flush;
        }

        public final boolean getFlush() {
            return this.flush;
        }

        @NotNull
        public final String getLabel() {
            return this.label;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final ValueStyle getValueStyle() {
            return this.valueStyle;
        }

        public int hashCode() {
            return (((((this.label.hashCode() * 31) + this.value.hashCode()) * 31) + this.valueStyle.hashCode()) * 31) + Boolean.hashCode(this.flush);
        }

        @NotNull
        public String toString() {
            return "LabelValue(label=" + this.label + ", value=" + this.value + ", valueStyle=" + this.valueStyle + ", flush=" + this.flush + ")";
        }

        public /* synthetic */ LabelValue(String str, String str2, ValueStyle valueStyle, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? ValueStyle.LARGE : valueStyle, (i & 8) != 0 ? false : z);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003JA\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$Header;", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem;", "attractionName", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "experienceTypeTitle", "thumbnail", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "parkName", _UrlKt.FRAGMENT_ENCODE_SET, "landArea", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getAttractionName", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getExperienceTypeTitle", "getThumbnail", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getParkName", "()Ljava/lang/String;", "getLandArea", "component1", "component2", "component3", "component4", "component5", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Header extends DasDetailItem {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility attractionName;

        @NotNull
        private final TextWithAccessibility experienceTypeTitle;

        @Nullable
        private final TextWithAccessibility landArea;

        @Nullable
        private final String parkName;

        @Nullable
        private final MAAssetType thumbnail;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Header(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @Nullable MAAssetType mAAssetType, @Nullable String str, @Nullable TextWithAccessibility textWithAccessibility3) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "attractionName");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "experienceTypeTitle");
            this.attractionName = textWithAccessibility;
            this.experienceTypeTitle = textWithAccessibility2;
            this.thumbnail = mAAssetType;
            this.parkName = str;
            this.landArea = textWithAccessibility3;
        }

        public static /* synthetic */ Header copy$default(Header header, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, MAAssetType mAAssetType, String str, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = header.attractionName;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = header.experienceTypeTitle;
            }
            if ((i & 4) != 0) {
                mAAssetType = header.thumbnail;
            }
            if ((i & 8) != 0) {
                str = header.parkName;
            }
            if ((i & 16) != 0) {
                textWithAccessibility3 = header.landArea;
            }
            TextWithAccessibility textWithAccessibility4 = textWithAccessibility3;
            MAAssetType mAAssetType2 = mAAssetType;
            return header.copy(textWithAccessibility, textWithAccessibility2, mAAssetType2, str, textWithAccessibility4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getAttractionName() {
            return this.attractionName;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getExperienceTypeTitle() {
            return this.experienceTypeTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MAAssetType getThumbnail() {
            return this.thumbnail;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getParkName() {
            return this.parkName;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final TextWithAccessibility getLandArea() {
            return this.landArea;
        }

        @NotNull
        public final Header copy(@NotNull TextWithAccessibility attractionName, @NotNull TextWithAccessibility experienceTypeTitle, @Nullable MAAssetType thumbnail, @Nullable String parkName, @Nullable TextWithAccessibility landArea) {
            Intrinsics.checkNotNullParameter(attractionName, "attractionName");
            Intrinsics.checkNotNullParameter(experienceTypeTitle, "experienceTypeTitle");
            return new Header(attractionName, experienceTypeTitle, thumbnail, parkName, landArea);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.areEqual(this.attractionName, header.attractionName) && Intrinsics.areEqual(this.experienceTypeTitle, header.experienceTypeTitle) && Intrinsics.areEqual(this.thumbnail, header.thumbnail) && Intrinsics.areEqual(this.parkName, header.parkName) && Intrinsics.areEqual(this.landArea, header.landArea);
        }

        @NotNull
        public final TextWithAccessibility getAttractionName() {
            return this.attractionName;
        }

        @NotNull
        public final TextWithAccessibility getExperienceTypeTitle() {
            return this.experienceTypeTitle;
        }

        @Nullable
        public final TextWithAccessibility getLandArea() {
            return this.landArea;
        }

        @Nullable
        public final String getParkName() {
            return this.parkName;
        }

        @Nullable
        public final MAAssetType getThumbnail() {
            return this.thumbnail;
        }

        public int hashCode() {
            int iHashCode = ((this.attractionName.hashCode() * 31) + this.experienceTypeTitle.hashCode()) * 31;
            MAAssetType mAAssetType = this.thumbnail;
            int iHashCode2 = (iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31;
            String str = this.parkName;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            TextWithAccessibility textWithAccessibility = this.landArea;
            return iHashCode3 + (textWithAccessibility != null ? textWithAccessibility.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Header(attractionName=" + this.attractionName + ", experienceTypeTitle=" + this.experienceTypeTitle + ", thumbnail=" + this.thumbnail + ", parkName=" + this.parkName + ", landArea=" + this.landArea + ")";
        }

        public /* synthetic */ Header(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, MAAssetType mAAssetType, String str, TextWithAccessibility textWithAccessibility3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(textWithAccessibility, textWithAccessibility2, (i & 4) != 0 ? null : mAAssetType, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : textWithAccessibility3);
        }
    }
}
