package com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.model;

import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem;", "", "<init>", "()V", "TopHeader", "AvailablePark", "UnavailablePark", "Header", "Divider", "LegalDisclaimer", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$AvailablePark;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$Divider;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$Header;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$LegalDisclaimer;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$TopHeader;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$UnavailablePark;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ParkSelectItem {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003Jg\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020+HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019¨\u0006,"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$AvailablePark;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem;", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "link", "price", "pricePerLabel", "parkSelectedListener", "Lkotlin/Function0;", "", "linkPressedListener", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDescription", "getLink", "getPrice", "getPricePerLabel", "getParkSelectedListener", "()Lkotlin/jvm/functions/Function0;", "getLinkPressedListener", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AvailablePark extends ParkSelectItem {
        public static final int $stable = 8;

        @NotNull
        private final MAAssetType asset;

        @Nullable
        private final TextWithAccessibility description;

        @NotNull
        private final TextWithAccessibility link;

        @NotNull
        private final Function0<Unit> linkPressedListener;

        @NotNull
        private final Function0<Unit> parkSelectedListener;

        @NotNull
        private final TextWithAccessibility price;

        @NotNull
        private final TextWithAccessibility pricePerLabel;

        @NotNull
        private final TextWithAccessibility title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AvailablePark(@NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility, @Nullable TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1) {
            super(null);
            Intrinsics.checkNotNullParameter(mAAssetType, "asset");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "link");
            Intrinsics.checkNotNullParameter(textWithAccessibility4, "price");
            Intrinsics.checkNotNullParameter(textWithAccessibility5, "pricePerLabel");
            Intrinsics.checkNotNullParameter(function0, "parkSelectedListener");
            Intrinsics.checkNotNullParameter(function1, "linkPressedListener");
            this.asset = mAAssetType;
            this.title = textWithAccessibility;
            this.description = textWithAccessibility2;
            this.link = textWithAccessibility3;
            this.price = textWithAccessibility4;
            this.pricePerLabel = textWithAccessibility5;
            this.parkSelectedListener = function0;
            this.linkPressedListener = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AvailablePark copy$default(AvailablePark availablePark, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, Function0 function0, Function0 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = availablePark.asset;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = availablePark.title;
            }
            if ((i & 4) != 0) {
                textWithAccessibility2 = availablePark.description;
            }
            if ((i & 8) != 0) {
                textWithAccessibility3 = availablePark.link;
            }
            if ((i & 16) != 0) {
                textWithAccessibility4 = availablePark.price;
            }
            if ((i & 32) != 0) {
                textWithAccessibility5 = availablePark.pricePerLabel;
            }
            if ((i & 64) != 0) {
                function0 = availablePark.parkSelectedListener;
            }
            if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
                function1 = availablePark.linkPressedListener;
            }
            Function0 function2 = function0;
            Function0 function3 = function1;
            TextWithAccessibility textWithAccessibility6 = textWithAccessibility4;
            TextWithAccessibility textWithAccessibility7 = textWithAccessibility5;
            return availablePark.copy(mAAssetType, textWithAccessibility, textWithAccessibility2, textWithAccessibility3, textWithAccessibility6, textWithAccessibility7, function2, function3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TextWithAccessibility getLink() {
            return this.link;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final TextWithAccessibility getPrice() {
            return this.price;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final TextWithAccessibility getPricePerLabel() {
            return this.pricePerLabel;
        }

        @NotNull
        public final Function0<Unit> component7() {
            return this.parkSelectedListener;
        }

        @NotNull
        public final Function0<Unit> component8() {
            return this.linkPressedListener;
        }

        @NotNull
        public final AvailablePark copy(@NotNull MAAssetType asset, @NotNull TextWithAccessibility title, @Nullable TextWithAccessibility description, @NotNull TextWithAccessibility link, @NotNull TextWithAccessibility price, @NotNull TextWithAccessibility pricePerLabel, @NotNull Function0<Unit> parkSelectedListener, @NotNull Function0<Unit> linkPressedListener) {
            Intrinsics.checkNotNullParameter(asset, "asset");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(link, "link");
            Intrinsics.checkNotNullParameter(price, "price");
            Intrinsics.checkNotNullParameter(pricePerLabel, "pricePerLabel");
            Intrinsics.checkNotNullParameter(parkSelectedListener, "parkSelectedListener");
            Intrinsics.checkNotNullParameter(linkPressedListener, "linkPressedListener");
            return new AvailablePark(asset, title, description, link, price, pricePerLabel, parkSelectedListener, linkPressedListener);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AvailablePark)) {
                return false;
            }
            AvailablePark availablePark = (AvailablePark) other;
            return Intrinsics.areEqual(this.asset, availablePark.asset) && Intrinsics.areEqual(this.title, availablePark.title) && Intrinsics.areEqual(this.description, availablePark.description) && Intrinsics.areEqual(this.link, availablePark.link) && Intrinsics.areEqual(this.price, availablePark.price) && Intrinsics.areEqual(this.pricePerLabel, availablePark.pricePerLabel) && Intrinsics.areEqual(this.parkSelectedListener, availablePark.parkSelectedListener) && Intrinsics.areEqual(this.linkPressedListener, availablePark.linkPressedListener);
        }

        @NotNull
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @Nullable
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        public final TextWithAccessibility getLink() {
            return this.link;
        }

        @NotNull
        public final Function0<Unit> getLinkPressedListener() {
            return this.linkPressedListener;
        }

        @NotNull
        public final Function0<Unit> getParkSelectedListener() {
            return this.parkSelectedListener;
        }

        @NotNull
        public final TextWithAccessibility getPrice() {
            return this.price;
        }

        @NotNull
        public final TextWithAccessibility getPricePerLabel() {
            return this.pricePerLabel;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = ((this.asset.hashCode() * 31) + this.title.hashCode()) * 31;
            TextWithAccessibility textWithAccessibility = this.description;
            return ((((((((((iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31) + this.link.hashCode()) * 31) + this.price.hashCode()) * 31) + this.pricePerLabel.hashCode()) * 31) + this.parkSelectedListener.hashCode()) * 31) + this.linkPressedListener.hashCode();
        }

        @NotNull
        public String toString() {
            return "AvailablePark(asset=" + this.asset + ", title=" + this.title + ", description=" + this.description + ", link=" + this.link + ", price=" + this.price + ", pricePerLabel=" + this.pricePerLabel + ", parkSelectedListener=" + this.parkSelectedListener + ", linkPressedListener=" + this.linkPressedListener + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$Divider;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem;", "<init>", "()V", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Divider extends ParkSelectItem {
        public static final int $stable = 0;

        @NotNull
        public static final Divider INSTANCE = new Divider();

        private Divider() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$Header;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Header extends ParkSelectItem {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Header(@NotNull TextWithAccessibility textWithAccessibility) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            this.text = textWithAccessibility;
        }

        public static /* synthetic */ Header copy$default(Header header, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = header.text;
            }
            return header.copy(textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getText() {
            return this.text;
        }

        @NotNull
        public final Header copy(@NotNull TextWithAccessibility text) {
            Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            return new Header(text);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Header) && Intrinsics.areEqual(this.text, ((Header) other).text);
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
            return "Header(text=" + this.text + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$LegalDisclaimer;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LegalDisclaimer extends ParkSelectItem {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LegalDisclaimer(@NotNull TextWithAccessibility textWithAccessibility) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            this.text = textWithAccessibility;
        }

        public static /* synthetic */ LegalDisclaimer copy$default(LegalDisclaimer legalDisclaimer, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = legalDisclaimer.text;
            }
            return legalDisclaimer.copy(textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getText() {
            return this.text;
        }

        @NotNull
        public final LegalDisclaimer copy(@NotNull TextWithAccessibility text) {
            Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            return new LegalDisclaimer(text);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LegalDisclaimer) && Intrinsics.areEqual(this.text, ((LegalDisclaimer) other).text);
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
            return "LegalDisclaimer(text=" + this.text + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$UnavailablePark;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem;", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UnavailablePark extends ParkSelectItem {
        public static final int $stable = 8;

        @NotNull
        private final MAAssetType asset;

        @NotNull
        private final TextWithAccessibility title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnavailablePark(@NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility) {
            super(null);
            Intrinsics.checkNotNullParameter(mAAssetType, "asset");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            this.asset = mAAssetType;
            this.title = textWithAccessibility;
        }

        public static /* synthetic */ UnavailablePark copy$default(UnavailablePark unavailablePark, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = unavailablePark.asset;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = unavailablePark.title;
            }
            return unavailablePark.copy(mAAssetType, textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        public final UnavailablePark copy(@NotNull MAAssetType asset, @NotNull TextWithAccessibility title) {
            Intrinsics.checkNotNullParameter(asset, "asset");
            Intrinsics.checkNotNullParameter(title, "title");
            return new UnavailablePark(asset, title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UnavailablePark)) {
                return false;
            }
            UnavailablePark unavailablePark = (UnavailablePark) other;
            return Intrinsics.areEqual(this.asset, unavailablePark.asset) && Intrinsics.areEqual(this.title, unavailablePark.title);
        }

        @NotNull
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (this.asset.hashCode() * 31) + this.title.hashCode();
        }

        @NotNull
        public String toString() {
            return "UnavailablePark(asset=" + this.asset + ", title=" + this.title + ")";
        }
    }

    public /* synthetic */ ParkSelectItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ParkSelectItem() {
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u000f¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$TopHeader;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;", "padding", "Lj3/g3;", ComposeSessionReplayConstants.CSS.STYLE, "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;Lj3/g3;)V", "component1", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component2", "()Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;", "component3", "()Lj3/g3;", "copy", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;Lj3/g3;)Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$TopHeader;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getText", "Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;", "getPadding", "Lj3/g3;", "getStyle", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TopHeader extends ParkSelectItem {
        public static final int $stable = 8;

        @Nullable
        private final MAPadding padding;

        @Nullable
        private final g3 style;

        @NotNull
        private final TextWithAccessibility text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TopHeader(@NotNull TextWithAccessibility textWithAccessibility, @Nullable MAPadding mAPadding, @Nullable g3 g3Var) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            this.text = textWithAccessibility;
            this.padding = mAPadding;
            this.style = g3Var;
        }

        public static /* synthetic */ TopHeader copy$default(TopHeader topHeader, TextWithAccessibility textWithAccessibility, MAPadding mAPadding, g3 g3Var, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = topHeader.text;
            }
            if ((i & 2) != 0) {
                mAPadding = topHeader.padding;
            }
            if ((i & 4) != 0) {
                g3Var = topHeader.style;
            }
            return topHeader.copy(textWithAccessibility, mAPadding, g3Var);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getText() {
            return this.text;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAPadding getPadding() {
            return this.padding;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final g3 getStyle() {
            return this.style;
        }

        @NotNull
        public final TopHeader copy(@NotNull TextWithAccessibility text, @Nullable MAPadding padding, @Nullable g3 style) {
            Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            return new TopHeader(text, padding, style);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TopHeader)) {
                return false;
            }
            TopHeader topHeader = (TopHeader) other;
            return Intrinsics.areEqual(this.text, topHeader.text) && Intrinsics.areEqual(this.padding, topHeader.padding) && Intrinsics.areEqual(this.style, topHeader.style);
        }

        @Nullable
        public final MAPadding getPadding() {
            return this.padding;
        }

        @Nullable
        public final g3 getStyle() {
            return this.style;
        }

        @NotNull
        public final TextWithAccessibility getText() {
            return this.text;
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            MAPadding mAPadding = this.padding;
            int iHashCode2 = (iHashCode + (mAPadding == null ? 0 : mAPadding.hashCode())) * 31;
            g3 g3Var = this.style;
            return iHashCode2 + (g3Var != null ? g3Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TopHeader(text=" + this.text + ", padding=" + this.padding + ", style=" + this.style + ")";
        }

        public /* synthetic */ TopHeader(TextWithAccessibility textWithAccessibility, MAPadding mAPadding, g3 g3Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(textWithAccessibility, (i & 2) != 0 ? null : mAPadding, (i & 4) != 0 ? null : g3Var);
        }
    }
}
