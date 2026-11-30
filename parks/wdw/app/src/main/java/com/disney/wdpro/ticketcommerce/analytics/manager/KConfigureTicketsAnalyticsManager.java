package com.disney.wdpro.ticketcommerce.analytics.manager;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.analytics.TrackActions;
import com.disney.wdpro.ticketcommerce.analytics.TrackStates;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMixItem;
import com.disney.wdpro.ticketcommerce.ui.util.TextUtils;
import com.disney.wdpro.ticketcommerce.ui.viewitems.ParkItem;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001d¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0010¢\u0006\u0004\b$\u0010%J'\u0010(\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u001d2\b\u0010'\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b(\u0010)J!\u0010,\u001a\u00020\u00102\b\u0010*\u001a\u0004\u0018\u00010\u00062\b\u0010+\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b,\u0010-JC\u00101\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010&\u001a\u0004\u0018\u00010\u001d2\b\u0010'\u001a\u0004\u0018\u00010\u00062\b\u0010.\u001a\u0004\u0018\u00010\u00062\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010/¢\u0006\u0004\b1\u00102J3\u00104\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010&\u001a\u0004\u0018\u00010\u001d2\b\u0010'\u001a\u0004\u0018\u00010\u00062\b\u00103\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b4\u00105J=\u00107\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010&\u001a\u0004\u0018\u00010\u001d2\b\u0010'\u001a\u0004\u0018\u00010\u00062\b\u00103\u001a\u0004\u0018\u00010\u00062\b\u00106\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b7\u00108J3\u00109\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010&\u001a\u0004\u0018\u00010\u001d2\b\u0010'\u001a\u0004\u0018\u00010\u00062\b\u00103\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b9\u00105J?\u0010:\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010&\u001a\u0004\u0018\u00010\u001d2\b\u0010'\u001a\u0004\u0018\u00010\u00062\b\u00103\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b:\u00108JM\u0010>\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010&\u001a\u0004\u0018\u00010\u001d2\b\u0010'\u001a\u0004\u0018\u00010\u00062\b\u00103\u001a\u0004\u0018\u00010\u00062\u000e\u0010<\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010/2\b\u0010=\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\u00102\b\u0010@\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bA\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010B¨\u0006C"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/analytics/manager/KConfigureTicketsAnalyticsManager;", "Lcom/disney/wdpro/ticketcommerce/analytics/manager/BaseAnalyticsManager;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "", "pageStem", "callingPageName", "<init>", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/commons/x;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/ParkItem;", "parkItem", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "eVar125String", "", "appendEvar125Values", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/ParkItem;Ljava/lang/StringBuilder;)V", "state", "Lcom/disney/wdpro/analytics/i;", "builder", "trackState", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/i;)V", "action", "trackAction", "affiliations", "trackSelectDaysRevealState", "(Ljava/lang/String;)V", "", "daysSelected", "trackSelectNumberOfDaysAction", "(I)V", "numberOfDatesAvailable", "trackCalendarLoadsState", "(II)V", "trackSeeImportantDetailsAction", "()V", "calendarWindow", "calendarDate", "trackCalendarSelectDateAction", "(IILjava/lang/String;)V", "alertTitle", "alertMessage", "trackTicketAlertAction", "(Ljava/lang/String;Ljava/lang/String;)V", "ticketTypes", "", "parkItemList", "trackTicketSelectionLoadState", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "ticketType", "trackTicketTypeClickAction", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "parkName", "trackParkSpecificTicketClickAction", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "trackLearnMoreClickAction", "trackSelectNumberOfTicketsRevealState", "Lcom/disney/wdpro/ticketcommerce/ui/model/PartyMixItem;", "partyMixItems", "productString", "trackCheckoutAction", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "ctaText", "trackViewCalendarAction", "Lcom/disney/wdpro/commons/x;", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKConfigureTicketsAnalyticsManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KConfigureTicketsAnalyticsManager.kt\ncom/disney/wdpro/ticketcommerce/analytics/manager/KConfigureTicketsAnalyticsManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,370:1\n295#2,2:371\n1869#2,2:373\n*S KotlinDebug\n*F\n+ 1 KConfigureTicketsAnalyticsManager.kt\ncom/disney/wdpro/ticketcommerce/analytics/manager/KConfigureTicketsAnalyticsManager\n*L\n160#1:371,2\n163#1:373,2\n*E\n"})
public final class KConfigureTicketsAnalyticsManager extends BaseAnalyticsManager {

    @NotNull
    private final x time;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KConfigureTicketsAnalyticsManager(@NotNull k kVar, @NotNull x xVar, @NotNull String str, @NotNull String str2) {
        super(kVar, str, str2);
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(str, "pageStem");
        Intrinsics.checkNotNullParameter(str2, "callingPageName");
        this.time = xVar;
    }

    private final void appendEvar125Values(ParkItem parkItem, StringBuilder eVar125String) {
        if (parkItem.getStartDate() == 0 && parkItem.getEndDate() == 0) {
            return;
        }
        String strH = this.time.h(new Date(parkItem.getStartDate()), "HHmm");
        String strH2 = this.time.h(new Date(parkItem.getEndDate()), "HHmm");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%1$s-%2$s", Arrays.copyOf(new Object[]{strH, strH2}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        if (parkItem.isEligible()) {
            eVar125String.append(AnalyticsContextData.AVAIL);
        } else {
            eVar125String.append(AnalyticsContextData.NO_AVAIL);
        }
        String park = parkItem.getPark();
        Intrinsics.checkNotNullExpressionValue(park, "getPark(...)");
        eVar125String.append(StringsKt.replace$default(park, " ", "", false, 4, (Object) null) + "_" + str + TicketCommerceConstants.PRODUCT_STRING_JOINER_SEMI_COLON);
    }

    public static /* synthetic */ void trackSelectNumberOfTicketsRevealState$default(KConfigureTicketsAnalyticsManager kConfigureTicketsAnalyticsManager, int i, Integer num, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            str3 = null;
        }
        kConfigureTicketsAnalyticsManager.trackSelectNumberOfTicketsRevealState(i, num, str, str2, str3);
    }

    public static /* synthetic */ void trackState$default(KConfigureTicketsAnalyticsManager kConfigureTicketsAnalyticsManager, String str, i iVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        kConfigureTicketsAnalyticsManager.trackState(str, iVar);
    }

    public final void trackAction(@Nullable String action, @NotNull i builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.d(AnalyticsContextData.LINK_CATEGORY_COMMERCE);
        builder.d(AnalyticsContextData.TICKET_SALES_FLOW_NAME);
        this.analyticsHelper.b(action, builder.f());
    }

    public final void trackCalendarLoadsState(int daysSelected, int numberOfDatesAvailable) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getTicketDaysEntry(daysSelected));
        iVar.d(AnalyticsContextData.getSearchResultsEntry(numberOfDatesAvailable));
        trackState(TrackStates.CONFIGURE_TICKETS_DATE_SELECTION_STEM, iVar);
    }

    public final void trackCalendarSelectDateAction(int daysSelected, int calendarWindow, @Nullable String calendarDate) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getTicketDaysEntry(daysSelected));
        iVar.d(AnalyticsContextData.getCalendarWindowEntry(calendarWindow));
        iVar.d(AnalyticsContextData.getCalendarDateEntry(calendarDate));
        iVar.d(AnalyticsContextData.LINK_TICKET_SALES_SEARCH);
        iVar.d(AnalyticsContextData.LINK_STORE_CONSUMER);
        trackAction(TrackActions.CALENDAR_SELECT_DATE_ACTION, iVar);
    }

    public final void trackCheckoutAction(int daysSelected, @Nullable Integer calendarWindow, @Nullable String calendarDate, @Nullable String ticketType, @Nullable List<? extends PartyMixItem> partyMixItems, @Nullable String productString) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.LINK_STORE_CONSUMER);
        iVar.d(AnalyticsContextData.getTicketDaysEntry(daysSelected));
        if (calendarWindow != null) {
            iVar.d(AnalyticsContextData.getCalendarWindowEntry(calendarWindow.intValue()));
        }
        if (calendarDate != null) {
            iVar.d(AnalyticsContextData.getCalendarDateEntry(calendarDate));
        }
        iVar.d(AnalyticsContextData.getTicketTypeEntry(ticketType));
        iVar.d(AnalyticsContextData.getPartySizeEntry(partyMixItems));
        iVar.d(AnalyticsContextData.getPartyMakeUpEntry(partyMixItems));
        iVar.d(AnalyticsContextData.LINK_CART_ADD);
        iVar.d(AnalyticsContextData.LINK_CART_OPEN);
        iVar.d(AnalyticsContextData.LINK_CHECKOUT);
        iVar.d(AnalyticsContextData.getProductString(productString));
        trackAction(TrackActions.CHECKOUT, iVar);
    }

    public final void trackLearnMoreClickAction(int daysSelected, @Nullable Integer calendarWindow, @Nullable String calendarDate, @Nullable String ticketType) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.LINK_STORE_CONSUMER);
        iVar.d(AnalyticsContextData.getTicketDaysEntry(daysSelected));
        if (calendarWindow != null) {
            iVar.d(AnalyticsContextData.getCalendarWindowEntry(calendarWindow.intValue()));
        }
        if (calendarDate != null) {
            iVar.d(AnalyticsContextData.getCalendarDateEntry(calendarDate));
        }
        iVar.d(AnalyticsContextData.getTicketTypeEntry(ticketType));
        trackAction(TrackActions.TICKET_TYPE_SELECT_LEARN_MORE, iVar);
    }

    public final void trackParkSpecificTicketClickAction(int daysSelected, @Nullable Integer calendarWindow, @Nullable String calendarDate, @Nullable String ticketType, @Nullable String parkName) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.LINK_CATEGORY_COMMERCE);
        iVar.d(AnalyticsContextData.LINK_STORE_CONSUMER);
        iVar.d(AnalyticsContextData.getTicketDaysEntry(daysSelected));
        if (calendarWindow != null) {
            iVar.d(AnalyticsContextData.getCalendarWindowEntry(calendarWindow.intValue()));
        }
        if (calendarDate != null) {
            iVar.d(AnalyticsContextData.getCalendarDateEntry(calendarDate));
        }
        iVar.d(AnalyticsContextData.getTicketTypeEntry(ticketType));
        if (parkName != null) {
            iVar.d(AnalyticsContextData.getTicketSalesLocation(parkName));
        }
        this.analyticsHelper.b(TrackActions.TICKET_TYPE_SELECT_PARK_ACTION, iVar.f());
    }

    public final void trackSeeImportantDetailsAction() {
        trackAction(TrackActions.SEE_IMPORTANT_DETAILS_ACTION, new i(false));
    }

    public final void trackSelectDaysRevealState(@Nullable String affiliations) {
        i iVar = new i(false);
        iVar.c("affiliations", affiliations);
        trackState$default(this, null, iVar, 1, null);
    }

    public final void trackSelectNumberOfDaysAction(int daysSelected) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getTicketDaysEntry(daysSelected));
        iVar.d(AnalyticsContextData.LINK_TICKET_SALES_SEARCH);
        iVar.d(AnalyticsContextData.LINK_STORE_CONSUMER);
        trackAction(TrackActions.CALENDAR_SELECT_DAYS_ACTION, iVar);
    }

    public final void trackSelectNumberOfTicketsRevealState(int daysSelected, @Nullable Integer calendarWindow, @Nullable String calendarDate, @Nullable String ticketType, @Nullable String parkName) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getTicketDaysEntry(daysSelected));
        if (calendarWindow != null) {
            iVar.d(AnalyticsContextData.getCalendarWindowEntry(calendarWindow.intValue()));
        }
        if (calendarDate != null) {
            iVar.d(AnalyticsContextData.getCalendarDateEntry(calendarDate));
        }
        iVar.d(AnalyticsContextData.getTicketTypeEntry(ticketType));
        if (parkName != null) {
            iVar.d(AnalyticsContextData.getTicketSalesLocation(parkName));
        }
        trackState(TrackStates.CONFIGURE_TICKETS_TICKET_NUMBER_OF_TICKETS_STEM, iVar);
    }

    public final void trackState(@Nullable String state, @NotNull i builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.d(AnalyticsContextData.TICKET_SALES_FLOW_NAME);
        builder.d(AnalyticsContextData.LINK_STORE_CONSUMER);
        k kVar = this.analyticsHelper;
        if (state == null) {
            state = this.pageStem;
        }
        kVar.d(state, this.callingPageName, builder.f());
    }

    public final void trackTicketAlertAction(@Nullable String alertTitle, @Nullable String alertMessage) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getAlertTitleEntry(alertTitle));
        iVar.d(AnalyticsContextData.getAlertMessageEntry(alertMessage));
        trackAction(TrackActions.MAX_TICKET_ALERT_ACTION, iVar);
    }

    public final void trackTicketSelectionLoadState(int daysSelected, @Nullable Integer calendarWindow, @Nullable String calendarDate, @Nullable String ticketTypes, @Nullable List<? extends ParkItem> parkItemList) {
        Object next;
        ParkItem parkItem;
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getTicketDaysEntry(daysSelected));
        if (calendarWindow != null) {
            iVar.d(AnalyticsContextData.getCalendarWindowEntry(calendarWindow.intValue()));
        }
        if (calendarDate != null) {
            iVar.d(AnalyticsContextData.getCalendarDateEntry(calendarDate));
        }
        iVar.d(AnalyticsContextData.getTicketTypeEntry(ticketTypes));
        iVar.d(AnalyticsContextData.LINK_TICKET_SALES_SEARCH);
        iVar.d(AnalyticsContextData.LINK_STORE_CONSUMER);
        if (parkItemList != null) {
            List<? extends ParkItem> list = parkItemList;
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                parkItem = (ParkItem) next;
                if (parkItem.getStartDate() != 0) {
                    break;
                }
            } while (parkItem.getEndDate() == 0);
            if (((ParkItem) next) != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("ParkHours;");
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    appendEvar125Values((ParkItem) it2.next(), sb);
                }
                iVar.d(new AbstractMap.SimpleImmutableEntry(AnalyticsContextData.EVAR125, TextUtils.removeLastDelimiter(sb.toString(), ';')));
            }
        }
        trackState(TrackStates.CONFIGURE_TICKETS_TICKET_TYPE_SELECTION_STEM, iVar);
    }

    public final void trackTicketTypeClickAction(int daysSelected, @Nullable Integer calendarWindow, @Nullable String calendarDate, @Nullable String ticketType) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.LINK_STORE_CONSUMER);
        iVar.d(AnalyticsContextData.getTicketDaysEntry(daysSelected));
        if (calendarWindow != null) {
            iVar.d(AnalyticsContextData.getCalendarWindowEntry(calendarWindow.intValue()));
        }
        if (calendarDate != null) {
            iVar.d(AnalyticsContextData.getCalendarDateEntry(calendarDate));
        }
        iVar.d(AnalyticsContextData.getTicketTypeEntry(ticketType));
        iVar.d(AnalyticsContextData.LINK_TICKET_SALES_SEARCH);
        trackAction(TrackActions.TICKET_TYPE_SELECT_ACTION, iVar);
    }

    public final void trackViewCalendarAction(@Nullable String ctaText) {
        i iVar = new i(false);
        iVar.c("link.category", TicketCommerceConstants.TICKET_CONFIG);
        iVar.c(AnalyticsContextData.LINK_TYPE, "Content:" + ctaText);
        iVar.c(AnalyticsContextData.TEMPLATE_TYPE, AnalyticsContextData.VIEW_CALENDAR_TEMPLATE_TYPE_VALUE);
        iVar.c(AnalyticsContextData.ASSET_ID, "None");
        iVar.c(AnalyticsContextData.PAGE_DETAIL_NAME, AnalyticsContextData.PARK_AVAILABILITY_PAGE_DETAIL_NAME);
        this.analyticsHelper.b(TrackActions.MODULE_CLICK_ACTION, iVar.f());
    }
}
