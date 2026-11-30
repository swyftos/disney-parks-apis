package com.disney.wdpro.opp.dine.analytics;

import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.opp.dine.analytics.ext.AnalyticsExtKt;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OppDisclaimer;
import com.disney.wdpro.opp.dine.util.CartExtKt;
import com.disney.wdpro.opp.dine.util.OppDineArrivalWindowOrderUtils;
import com.disney.wdpro.opp.dine.util.OppDineUtils;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import jp.b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kp.d;
import mp.c;
import mp.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001:\u00015B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJS\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\n2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J?\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u00172\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\u00172\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'JK\u0010,\u001a\u00020\u00172\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010*\u001a\u0004\u0018\u00010(2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010+\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b,\u0010-J%\u0010.\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00103R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00104¨\u00066"}, d2 = {"Lcom/disney/wdpro/opp/dine/analytics/ItemDetailsScreenAnalyticsManager;", "", "Lmp/n;", "itemDetailScreenAnalytics", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "oppTimeFormatter", "Lmp/c;", "cartScreenAnalytics", "<init>", "(Lmp/n;Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;Lmp/c;)V", "", "isFeatured", "isUpsell", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "oppSession", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", OrionDeepLinkConstants.PAM_MODIFY_BUNDLE_PRODUCT, "", "quantity", "hasInlineUpsell", "Lkotlin/Pair;", "", "titleAndDescription", "", "trackStateNonAllergyItem", "(ZZLcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;IZLkotlin/Pair;)V", "categoryName", "subCategoryName", "trackStateAllergyItem", "(Lcom/disney/wdpro/opp/dine/common/OppSession;Ljava/lang/String;Ljava/lang/String;Lkotlin/Pair;)V", "getAlertTitleAndDescription", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;)Lkotlin/Pair;", "Lcom/disney/wdpro/opp/dine/analytics/ItemDetailsScreenAnalyticsManager$TrackItemDetailsStateParams;", "trackItemDetailsStateParams", "trackState", "(Lcom/disney/wdpro/opp/dine/analytics/ItemDetailsScreenAnalyticsManager$TrackItemDetailsStateParams;)V", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Facility;", "facility", "trackBackAction", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/Facility;)V", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "cartEntry", "cartEntryLinked", "upsellSelected", "trackAddItemAction", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;ILcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;Lcom/disney/wdpro/opp/dine/common/OppSession;ZLjava/lang/String;Ljava/lang/String;)V", "trackActionLearnMore", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;ZZ)V", "trackModifyConfirmAction", "(Lcom/disney/wdpro/opp/dine/common/OppSession;)V", "Lmp/n;", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "Lmp/c;", "TrackItemDetailsStateParams", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ItemDetailsScreenAnalyticsManager {
    public static final int $stable = 8;

    @NotNull
    private final c cartScreenAnalytics;

    @NotNull
    private final n itemDetailScreenAnalytics;

    @NotNull
    private final OppTimeFormatter oppTimeFormatter;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\rHÆ\u0003J]\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010%\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0007HÖ\u0001J\t\u0010(\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001a¨\u0006)"}, d2 = {"Lcom/disney/wdpro/opp/dine/analytics/ItemDetailsScreenAnalyticsManager$TrackItemDetailsStateParams;", "", "oppSession", "Lcom/disney/wdpro/opp/dine/common/OppSession;", OrionDeepLinkConstants.PAM_MODIFY_BUNDLE_PRODUCT, "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "quantity", "", "hasInlineUpsell", "", "isFeatured", "isUpsell", "categoryName", "", "subCategoryName", "<init>", "(Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;IZZZLjava/lang/String;Ljava/lang/String;)V", "getOppSession", "()Lcom/disney/wdpro/opp/dine/common/OppSession;", "getProduct", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "getQuantity", "()I", "getHasInlineUpsell", "()Z", "getCategoryName", "()Ljava/lang/String;", "getSubCategoryName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackItemDetailsStateParams {
        public static final int $stable = 8;

        @Nullable
        private final String categoryName;
        private final boolean hasInlineUpsell;
        private final boolean isFeatured;
        private final boolean isUpsell;

        @NotNull
        private final OppSession oppSession;

        @NotNull
        private final MenuProduct product;
        private final int quantity;

        @Nullable
        private final String subCategoryName;

        public TrackItemDetailsStateParams(@NotNull OppSession oppSession, @NotNull MenuProduct menuProduct, int i, boolean z, boolean z2, boolean z3, @Nullable String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(oppSession, "oppSession");
            Intrinsics.checkNotNullParameter(menuProduct, OrionDeepLinkConstants.PAM_MODIFY_BUNDLE_PRODUCT);
            this.oppSession = oppSession;
            this.product = menuProduct;
            this.quantity = i;
            this.hasInlineUpsell = z;
            this.isFeatured = z2;
            this.isUpsell = z3;
            this.categoryName = str;
            this.subCategoryName = str2;
        }

        public static /* synthetic */ TrackItemDetailsStateParams copy$default(TrackItemDetailsStateParams trackItemDetailsStateParams, OppSession oppSession, MenuProduct menuProduct, int i, boolean z, boolean z2, boolean z3, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                oppSession = trackItemDetailsStateParams.oppSession;
            }
            if ((i2 & 2) != 0) {
                menuProduct = trackItemDetailsStateParams.product;
            }
            if ((i2 & 4) != 0) {
                i = trackItemDetailsStateParams.quantity;
            }
            if ((i2 & 8) != 0) {
                z = trackItemDetailsStateParams.hasInlineUpsell;
            }
            if ((i2 & 16) != 0) {
                z2 = trackItemDetailsStateParams.isFeatured;
            }
            if ((i2 & 32) != 0) {
                z3 = trackItemDetailsStateParams.isUpsell;
            }
            if ((i2 & 64) != 0) {
                str = trackItemDetailsStateParams.categoryName;
            }
            if ((i2 & 128) != 0) {
                str2 = trackItemDetailsStateParams.subCategoryName;
            }
            String str3 = str;
            String str4 = str2;
            boolean z4 = z2;
            boolean z5 = z3;
            return trackItemDetailsStateParams.copy(oppSession, menuProduct, i, z, z4, z5, str3, str4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OppSession getOppSession() {
            return this.oppSession;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MenuProduct getProduct() {
            return this.product;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getQuantity() {
            return this.quantity;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getHasInlineUpsell() {
            return this.hasInlineUpsell;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getIsFeatured() {
            return this.isFeatured;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getIsUpsell() {
            return this.isUpsell;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getCategoryName() {
            return this.categoryName;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getSubCategoryName() {
            return this.subCategoryName;
        }

        @NotNull
        public final TrackItemDetailsStateParams copy(@NotNull OppSession oppSession, @NotNull MenuProduct product, int quantity, boolean hasInlineUpsell, boolean isFeatured, boolean isUpsell, @Nullable String categoryName, @Nullable String subCategoryName) {
            Intrinsics.checkNotNullParameter(oppSession, "oppSession");
            Intrinsics.checkNotNullParameter(product, OrionDeepLinkConstants.PAM_MODIFY_BUNDLE_PRODUCT);
            return new TrackItemDetailsStateParams(oppSession, product, quantity, hasInlineUpsell, isFeatured, isUpsell, categoryName, subCategoryName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackItemDetailsStateParams)) {
                return false;
            }
            TrackItemDetailsStateParams trackItemDetailsStateParams = (TrackItemDetailsStateParams) other;
            return Intrinsics.areEqual(this.oppSession, trackItemDetailsStateParams.oppSession) && Intrinsics.areEqual(this.product, trackItemDetailsStateParams.product) && this.quantity == trackItemDetailsStateParams.quantity && this.hasInlineUpsell == trackItemDetailsStateParams.hasInlineUpsell && this.isFeatured == trackItemDetailsStateParams.isFeatured && this.isUpsell == trackItemDetailsStateParams.isUpsell && Intrinsics.areEqual(this.categoryName, trackItemDetailsStateParams.categoryName) && Intrinsics.areEqual(this.subCategoryName, trackItemDetailsStateParams.subCategoryName);
        }

        @Nullable
        public final String getCategoryName() {
            return this.categoryName;
        }

        public final boolean getHasInlineUpsell() {
            return this.hasInlineUpsell;
        }

        @NotNull
        public final OppSession getOppSession() {
            return this.oppSession;
        }

        @NotNull
        public final MenuProduct getProduct() {
            return this.product;
        }

        public final int getQuantity() {
            return this.quantity;
        }

        @Nullable
        public final String getSubCategoryName() {
            return this.subCategoryName;
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.oppSession.hashCode() * 31) + this.product.hashCode()) * 31) + Integer.hashCode(this.quantity)) * 31) + Boolean.hashCode(this.hasInlineUpsell)) * 31) + Boolean.hashCode(this.isFeatured)) * 31) + Boolean.hashCode(this.isUpsell)) * 31;
            String str = this.categoryName;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.subCategoryName;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public final boolean isFeatured() {
            return this.isFeatured;
        }

        public final boolean isUpsell() {
            return this.isUpsell;
        }

        @NotNull
        public String toString() {
            return "TrackItemDetailsStateParams(oppSession=" + this.oppSession + ", product=" + this.product + ", quantity=" + this.quantity + ", hasInlineUpsell=" + this.hasInlineUpsell + ", isFeatured=" + this.isFeatured + ", isUpsell=" + this.isUpsell + ", categoryName=" + this.categoryName + ", subCategoryName=" + this.subCategoryName + ")";
        }
    }

    @Inject
    public ItemDetailsScreenAnalyticsManager(@NotNull n nVar, @NotNull OppTimeFormatter oppTimeFormatter, @NotNull c cVar) {
        Intrinsics.checkNotNullParameter(nVar, "itemDetailScreenAnalytics");
        Intrinsics.checkNotNullParameter(oppTimeFormatter, "oppTimeFormatter");
        Intrinsics.checkNotNullParameter(cVar, "cartScreenAnalytics");
        this.itemDetailScreenAnalytics = nVar;
        this.oppTimeFormatter = oppTimeFormatter;
        this.cartScreenAnalytics = cVar;
    }

    private final Pair<String, String> getAlertTitleAndDescription(MenuProduct product) {
        String str;
        List<OppDisclaimer> disclaimers = product.getDisclaimers();
        List<OppDisclaimer> list = disclaimers;
        String str2 = "";
        if (list == null || list.isEmpty()) {
            str = "";
        } else {
            OppDisclaimer oppDisclaimer = disclaimers.get(0);
            String title = oppDisclaimer != null ? oppDisclaimer.getTitle() : null;
            if (title == null) {
                title = "";
            }
            String text = oppDisclaimer != null ? oppDisclaimer.getText() : null;
            str = text != null ? text : "";
            str2 = title;
        }
        return new Pair<>(str2, str);
    }

    private final void trackStateAllergyItem(OppSession oppSession, String categoryName, String subCategoryName, Pair<String, String> titleAndDescription) {
        Facility facility = oppSession.getFacility();
        String locationParkResort = facility.getLocationParkResort();
        Intrinsics.checkNotNullExpressionValue(locationParkResort, "getLocationParkResort(...)");
        String locationLandArea = facility.getLocationLandArea();
        Intrinsics.checkNotNullExpressionValue(locationLandArea, "getLocationLandArea(...)");
        String name = facility.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String strE = y.e(facility.getId());
        String mealPeriodName = OppDineUtils.getMealPeriodName(facility);
        Intrinsics.checkNotNullExpressionValue(mealPeriodName, "getMealPeriodName(...)");
        Date arrivalWindowTimestampToDate = oppSession.getArrivalWindow().hasArrivalWindowOffer() ? OppDineArrivalWindowOrderUtils.parseArrivalWindowTimestampToDate(oppSession.getArrivalWindow().getFrozenArrivalWindow().getArrivalWindowOffer().getStartDateTime(), this.oppTimeFormatter) : Calendar.getInstance().getTime();
        Intrinsics.checkNotNull(arrivalWindowTimestampToDate);
        this.itemDetailScreenAnalytics.l(new n.d(locationParkResort, locationLandArea, name, strE, categoryName == null ? "" : categoryName, subCategoryName == null ? "" : subCategoryName, mealPeriodName, b.a(arrivalWindowTimestampToDate), (String) titleAndDescription.getFirst(), (String) titleAndDescription.getSecond()));
    }

    private final void trackStateNonAllergyItem(boolean isFeatured, boolean isUpsell, OppSession oppSession, MenuProduct product, int quantity, boolean hasInlineUpsell, Pair<String, String> titleAndDescription) {
        d.a aVar;
        if (isFeatured) {
            aVar = d.a.Featured;
        } else {
            aVar = isUpsell ? d.a.CartUpsell : d.a.Regular;
        }
        d.a aVar2 = aVar;
        n nVar = this.itemDetailScreenAnalytics;
        String strE = y.e(oppSession.getFacility().getId());
        String name = product.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        nVar.k(new n.g(strE, name, AnalyticsExtKt.toAnalyticsProduct$default(product, quantity, null, aVar2, 2, null), hasInlineUpsell, (String) titleAndDescription.getFirst(), (String) titleAndDescription.getSecond()));
    }

    public final void trackActionLearnMore(@NotNull MenuProduct product, boolean isFeatured, boolean isUpsell) {
        d.a aVar;
        Intrinsics.checkNotNullParameter(product, OrionDeepLinkConstants.PAM_MODIFY_BUNDLE_PRODUCT);
        if (isFeatured) {
            aVar = d.a.Featured;
        } else {
            aVar = isUpsell ? d.a.CartUpsell : d.a.Regular;
        }
        this.itemDetailScreenAnalytics.j(new n.f(AnalyticsExtKt.toAnalyticsProduct$default(product, 0, null, aVar, 3, null)));
    }

    public final void trackAddItemAction(@NotNull CartEntry cartEntry, int quantity, @Nullable CartEntry cartEntryLinked, @NotNull OppSession oppSession, boolean upsellSelected, @Nullable String categoryName, @Nullable String subCategoryName) {
        List analyticsProductList$default;
        Intrinsics.checkNotNullParameter(cartEntry, "cartEntry");
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        MenuProduct product = cartEntry.getProduct();
        String name = oppSession.getFacility().getName();
        String strE = y.e(oppSession.getFacility().getId());
        String name2 = product.getName();
        List listPlus = CollectionsKt.plus(AnalyticsExtKt.toAnalyticsProductList$default(cartEntry, quantity, null, 2, null), (cartEntryLinked == null || (analyticsProductList$default = AnalyticsExtKt.toAnalyticsProductList$default(cartEntryLinked, 0, cartEntry.getProduct().getId(), 1, null)) == null) ? CollectionsKt.emptyList() : analyticsProductList$default);
        if (!product.isAllergyFriendly()) {
            n nVar = this.itemDetailScreenAnalytics;
            Intrinsics.checkNotNull(name);
            Intrinsics.checkNotNull(name2);
            nVar.h(new n.c(name, strE, name2, listPlus, upsellSelected));
            return;
        }
        n nVar2 = this.itemDetailScreenAnalytics;
        Intrinsics.checkNotNull(name);
        String str = categoryName == null ? "" : categoryName;
        if (subCategoryName == null) {
            subCategoryName = "";
        }
        Intrinsics.checkNotNull(name2);
        nVar2.f(new n.a(name, strE, str, subCategoryName, name2, listPlus));
    }

    public final void trackBackAction(@NotNull Facility facility) {
        Intrinsics.checkNotNullParameter(facility, "facility");
        String strE = y.e(facility.getId());
        String name = facility.getName();
        n nVar = this.itemDetailScreenAnalytics;
        Intrinsics.checkNotNull(name);
        nVar.i(new n.e(strE, name));
    }

    public final void trackModifyConfirmAction(@NotNull OppSession oppSession) {
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        c cVar = this.cartScreenAnalytics;
        Facility facility = oppSession.getFacility();
        String name = facility != null ? facility.getName() : null;
        if (name == null) {
            name = "";
        }
        Cart cart = oppSession.getCart();
        Intrinsics.checkNotNullExpressionValue(cart, "getCart(...)");
        cVar.h(new c.b(name, CartExtKt.getAnalyticsProductList(cart)));
    }

    public final void trackState(@NotNull TrackItemDetailsStateParams trackItemDetailsStateParams) {
        Intrinsics.checkNotNullParameter(trackItemDetailsStateParams, "trackItemDetailsStateParams");
        Pair<String, String> alertTitleAndDescription = getAlertTitleAndDescription(trackItemDetailsStateParams.getProduct());
        if (trackItemDetailsStateParams.getProduct().isAllergyFriendly()) {
            trackStateAllergyItem(trackItemDetailsStateParams.getOppSession(), trackItemDetailsStateParams.getCategoryName(), trackItemDetailsStateParams.getSubCategoryName(), alertTitleAndDescription);
        } else {
            trackStateNonAllergyItem(trackItemDetailsStateParams.isFeatured(), trackItemDetailsStateParams.isUpsell(), trackItemDetailsStateParams.getOppSession(), trackItemDetailsStateParams.getProduct(), trackItemDetailsStateParams.getQuantity(), trackItemDetailsStateParams.getHasInlineUpsell(), alertTitleAndDescription);
        }
    }
}
