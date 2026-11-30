package com.disney.wdpro.ma.orion.ui.pam_party_model.view_factory;

import com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_show_party_modal.PamPurchasedPartyModalScreenContent;
import com.disney.wdpro.ma.orion.ui.pam_party_model.adapter.delegates.PamPurchasedPartyHeaderDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ShowPartyGuests;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\tH\u0002J\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/view_factory/PamPurchasedPartyModalViewItemsFactory;", "", "itemsFactory", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/view_factory/PamPurchasedPartyItemsFactory;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/pam_party_model/view_factory/PamPurchasedPartyItemsFactory;)V", "getHeaderViewItem", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyHeaderDelegateAdapter$PamPurchasedPartyHeaderViewType;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "startDate", "Ljava/time/LocalDate;", "operationalDateToday", "", "getViewItems", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "content", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContent;", "modalData", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/view_factory/PamPurchasedPartyModalViewItemsFactory$PamPurchasedPartyModalData;", "getShowPartyHeadingViewItems", "guestHeading", "getBookedStatusRowViewItems", "PamPurchasedPartyModalData", "PamPurchasedPartyCtaHandlers", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PamPurchasedPartyModalViewItemsFactory {
    public static final int $stable = 8;

    @NotNull
    private final PamPurchasedPartyItemsFactory itemsFactory;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/view_factory/PamPurchasedPartyModalViewItemsFactory$PamPurchasedPartyCtaHandlers;", "", "<init>", "()V", "PamPartyCtaHandlers", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/view_factory/PamPurchasedPartyModalViewItemsFactory$PamPurchasedPartyCtaHandlers$PamPartyCtaHandlers;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PamPurchasedPartyCtaHandlers {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/view_factory/PamPurchasedPartyModalViewItemsFactory$PamPurchasedPartyCtaHandlers$PamPartyCtaHandlers;", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/view_factory/PamPurchasedPartyModalViewItemsFactory$PamPurchasedPartyCtaHandlers;", "showPartyHandler", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "getShowPartyHandler", "()Lkotlin/jvm/functions/Function0;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PamPartyCtaHandlers extends PamPurchasedPartyCtaHandlers {
            public static final int $stable = 0;

            @NotNull
            private final Function0<Unit> showPartyHandler;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PamPartyCtaHandlers(@NotNull Function0<Unit> function0) {
                super(null);
                Intrinsics.checkNotNullParameter(function0, "showPartyHandler");
                this.showPartyHandler = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PamPartyCtaHandlers copy$default(PamPartyCtaHandlers pamPartyCtaHandlers, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    function0 = pamPartyCtaHandlers.showPartyHandler;
                }
                return pamPartyCtaHandlers.copy(function0);
            }

            @NotNull
            public final Function0<Unit> component1() {
                return this.showPartyHandler;
            }

            @NotNull
            public final PamPartyCtaHandlers copy(@NotNull Function0<Unit> showPartyHandler) {
                Intrinsics.checkNotNullParameter(showPartyHandler, "showPartyHandler");
                return new PamPartyCtaHandlers(showPartyHandler);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PamPartyCtaHandlers) && Intrinsics.areEqual(this.showPartyHandler, ((PamPartyCtaHandlers) other).showPartyHandler);
            }

            @NotNull
            public final Function0<Unit> getShowPartyHandler() {
                return this.showPartyHandler;
            }

            public int hashCode() {
                return this.showPartyHandler.hashCode();
            }

            @NotNull
            public String toString() {
                return "PamPartyCtaHandlers(showPartyHandler=" + this.showPartyHandler + ")";
            }
        }

        public /* synthetic */ PamPurchasedPartyCtaHandlers(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private PamPurchasedPartyCtaHandlers() {
        }
    }

    @Inject
    public PamPurchasedPartyModalViewItemsFactory(@NotNull PamPurchasedPartyItemsFactory pamPurchasedPartyItemsFactory) {
        Intrinsics.checkNotNullParameter(pamPurchasedPartyItemsFactory, "itemsFactory");
        this.itemsFactory = pamPurchasedPartyItemsFactory;
    }

    private final List<MADiffUtilAdapterItem> getBookedStatusRowViewItems(PamPurchasedPartyModalScreenContent content, PamPurchasedPartyModalData modalData) {
        return this.itemsFactory.getShowPartyGuestItems(content, modalData.getShowPartyGuests());
    }

    private final PamPurchasedPartyHeaderDelegateAdapter.PamPurchasedPartyHeaderViewType getHeaderViewItem(TextWithAccessibility title, LocalDate startDate, String operationalDateToday) {
        return new PamPurchasedPartyHeaderDelegateAdapter.PamPurchasedPartyHeaderViewType(title, startDate, operationalDateToday);
    }

    private final MADiffUtilAdapterItem getShowPartyHeadingViewItems(TextWithAccessibility guestHeading) {
        return this.itemsFactory.getShowPartyGuestHeading(guestHeading);
    }

    @NotNull
    public final List<MADiffUtilAdapterItem> getViewItems(@NotNull PamPurchasedPartyModalScreenContent content, @NotNull PamPurchasedPartyModalData modalData) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(modalData, "modalData");
        ArrayList arrayList = new ArrayList();
        arrayList.add(getHeaderViewItem(modalData.getTitle(), modalData.getStartDate(), modalData.getOperationalDateToday()));
        arrayList.add(new MAHorzLineDelegateAdapter.MAHorzLineViewType((MAHorzLineDelegateAdapter.DividerType) null, (ViewMargins) null, (Integer) null, (MADimensionSpec) null, 15, (DefaultConstructorMarker) null));
        arrayList.add(getShowPartyHeadingViewItems(modalData.getPartyHeading()));
        arrayList.addAll(getBookedStatusRowViewItems(content, modalData));
        return arrayList;
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u000bHÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/view_factory/PamPurchasedPartyModalViewItemsFactory$PamPurchasedPartyModalData;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "startDate", "Ljava/time/LocalDate;", "showPartyGuests", "", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ShowPartyGuests;", "partyHeading", "operationalDateToday", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/time/LocalDate;Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getStartDate", "()Ljava/time/LocalDate;", "getShowPartyGuests", "()Ljava/util/List;", "getPartyHeading", "getOperationalDateToday", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PamPurchasedPartyModalData {
        public static final int $stable = 8;

        @NotNull
        private final String operationalDateToday;

        @NotNull
        private final TextWithAccessibility partyHeading;

        @Nullable
        private final List<ShowPartyGuests> showPartyGuests;

        @Nullable
        private final LocalDate startDate;

        @NotNull
        private final TextWithAccessibility title;

        public PamPurchasedPartyModalData(@NotNull TextWithAccessibility textWithAccessibility, @Nullable LocalDate localDate, @Nullable List<ShowPartyGuests> list, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull String str) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "partyHeading");
            Intrinsics.checkNotNullParameter(str, "operationalDateToday");
            this.title = textWithAccessibility;
            this.startDate = localDate;
            this.showPartyGuests = list;
            this.partyHeading = textWithAccessibility2;
            this.operationalDateToday = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PamPurchasedPartyModalData copy$default(PamPurchasedPartyModalData pamPurchasedPartyModalData, TextWithAccessibility textWithAccessibility, LocalDate localDate, List list, TextWithAccessibility textWithAccessibility2, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = pamPurchasedPartyModalData.title;
            }
            if ((i & 2) != 0) {
                localDate = pamPurchasedPartyModalData.startDate;
            }
            if ((i & 4) != 0) {
                list = pamPurchasedPartyModalData.showPartyGuests;
            }
            if ((i & 8) != 0) {
                textWithAccessibility2 = pamPurchasedPartyModalData.partyHeading;
            }
            if ((i & 16) != 0) {
                str = pamPurchasedPartyModalData.operationalDateToday;
            }
            String str2 = str;
            List list2 = list;
            return pamPurchasedPartyModalData.copy(textWithAccessibility, localDate, list2, textWithAccessibility2, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocalDate getStartDate() {
            return this.startDate;
        }

        @Nullable
        public final List<ShowPartyGuests> component3() {
            return this.showPartyGuests;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TextWithAccessibility getPartyHeading() {
            return this.partyHeading;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getOperationalDateToday() {
            return this.operationalDateToday;
        }

        @NotNull
        public final PamPurchasedPartyModalData copy(@NotNull TextWithAccessibility title, @Nullable LocalDate startDate, @Nullable List<ShowPartyGuests> showPartyGuests, @NotNull TextWithAccessibility partyHeading, @NotNull String operationalDateToday) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(partyHeading, "partyHeading");
            Intrinsics.checkNotNullParameter(operationalDateToday, "operationalDateToday");
            return new PamPurchasedPartyModalData(title, startDate, showPartyGuests, partyHeading, operationalDateToday);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PamPurchasedPartyModalData)) {
                return false;
            }
            PamPurchasedPartyModalData pamPurchasedPartyModalData = (PamPurchasedPartyModalData) other;
            return Intrinsics.areEqual(this.title, pamPurchasedPartyModalData.title) && Intrinsics.areEqual(this.startDate, pamPurchasedPartyModalData.startDate) && Intrinsics.areEqual(this.showPartyGuests, pamPurchasedPartyModalData.showPartyGuests) && Intrinsics.areEqual(this.partyHeading, pamPurchasedPartyModalData.partyHeading) && Intrinsics.areEqual(this.operationalDateToday, pamPurchasedPartyModalData.operationalDateToday);
        }

        @NotNull
        public final String getOperationalDateToday() {
            return this.operationalDateToday;
        }

        @NotNull
        public final TextWithAccessibility getPartyHeading() {
            return this.partyHeading;
        }

        @Nullable
        public final List<ShowPartyGuests> getShowPartyGuests() {
            return this.showPartyGuests;
        }

        @Nullable
        public final LocalDate getStartDate() {
            return this.startDate;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            LocalDate localDate = this.startDate;
            int iHashCode2 = (iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31;
            List<ShowPartyGuests> list = this.showPartyGuests;
            return ((((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.partyHeading.hashCode()) * 31) + this.operationalDateToday.hashCode();
        }

        @NotNull
        public String toString() {
            return "PamPurchasedPartyModalData(title=" + this.title + ", startDate=" + this.startDate + ", showPartyGuests=" + this.showPartyGuests + ", partyHeading=" + this.partyHeading + ", operationalDateToday=" + this.operationalDateToday + ")";
        }

        public /* synthetic */ PamPurchasedPartyModalData(TextWithAccessibility textWithAccessibility, LocalDate localDate, List list, TextWithAccessibility textWithAccessibility2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(textWithAccessibility, localDate, list, (i & 8) != 0 ? new TextWithAccessibility("Your Party", (String) null, 2, (DefaultConstructorMarker) null) : textWithAccessibility2, (i & 16) != 0 ? "" : str);
        }
    }
}
