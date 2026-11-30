package com.disney.wdpro.eservices_ui.olci.utils;

import android.net.Uri;
import com.disney.wdpro.commons.deeplink.i0;
import com.disney.wdpro.commons.deeplink.q;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import com.disney.wdpro.eservices_ui.key.jobs.ActivationService;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0012J\b\u0010\r\u001a\u00020\u000bH\u0012J(\u0010\u000e\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0012J(\u0010\u0013\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0012J(\u0010\u0014\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0016J(\u0010\u0015\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0012J0\u0010\u0016\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000f2\u0016\u0010\u0017\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000fH\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/utils/RealTimeHelper;", "", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "accessManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;)V", "validationUtils", "Lcom/disney/wdpro/eservices_ui/olci/utils/QRValidationUtils;", "createResortDetailsUri", "", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "createLinkToResortReservationUri", "validationOfTodayReservation", "Lkotlin/Pair;", "resortItems", "", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", "validationOfOnGoingReservation", "getUrlFromQRScan", "routeByReservationTiming", "redirectMinorAwayFromOlci", "result", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealTimeHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealTimeHelper.kt\ncom/disney/wdpro/eservices_ui/olci/utils/RealTimeHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,95:1\n774#2:96\n865#2,2:97\n*S KotlinDebug\n*F\n+ 1 RealTimeHelper.kt\ncom/disney/wdpro/eservices_ui/olci/utils/RealTimeHelper\n*L\n53#1:96\n53#1:97,2\n*E\n"})
public class RealTimeHelper {

    @NotNull
    public static final String MANUAL_ENTRY = "manual_entry";

    @NotNull
    public static final String OLCI = "Olci";

    @NotNull
    public static final String URI = "Uri";

    @NotNull
    private final AccessManager accessManager;

    @NotNull
    private final QRValidationUtils validationUtils;
    public static final int $stable = 8;

    @Inject
    public RealTimeHelper(@NotNull DateTimeUtils dateTimeUtils, @NotNull AccessManager accessManager) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        this.accessManager = accessManager;
        this.validationUtils = new QRValidationUtils(dateTimeUtils);
    }

    private String createLinkToResortReservationUri() {
        String string = new Uri.Builder().appendEncodedPath(q.LINK_TO_ACCOUNT.getLink()).appendQueryParameter("tab", "manual_entry").toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private String createResortDetailsUri(String reservationNumber) {
        String string = new Uri.Builder().appendEncodedPath(i0.RESORT_DETAILS.getLink()).appendQueryParameter(ActivationService.TRAVEL_PLAN_SEGMENT_ID, reservationNumber).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private Pair<String, String> redirectMinorAwayFromOlci(Pair<String, String> result) {
        return (this.accessManager.isLoggedInUserAdult() || !Intrinsics.areEqual(result.getFirst(), OLCI)) ? result : new Pair<>(URI, createResortDetailsUri((String) result.getSecond()));
    }

    private Pair<String, String> routeByReservationTiming(List<? extends DisneyResortItem> resortItems) {
        if (this.validationUtils.hasTodayReservation(resortItems)) {
            return validationOfTodayReservation(resortItems);
        }
        if (!this.validationUtils.hasInVacationAndFutureReservation(resortItems)) {
            return this.validationUtils.hasOnlyAnInVacationReservation(resortItems) ? validationOfOnGoingReservation(resortItems) : new Pair<>(URI, createLinkToResortReservationUri());
        }
        DisneyResortItem futureReservation = this.validationUtils.getFutureReservation(resortItems);
        return new Pair<>(OLCI, futureReservation != null ? futureReservation.getReservationNumber() : null);
    }

    private Pair<String, String> validationOfOnGoingReservation(List<? extends DisneyResortItem> resortItems) {
        DisneyResortItem inVacationReservation = this.validationUtils.getInVacationReservation(resortItems);
        if (this.accessManager.isAnyAccommodationCheckedInCheckedOutOrCheckingIn(inVacationReservation != null ? inVacationReservation.getAccommodations() : null)) {
            return new Pair<>(URI, createLinkToResortReservationUri());
        }
        return new Pair<>(URI, createResortDetailsUri(inVacationReservation != null ? inVacationReservation.getReservationNumber() : null));
    }

    private Pair<String, String> validationOfTodayReservation(List<? extends DisneyResortItem> resortItems) {
        DisneyResortItem todayReservation = this.validationUtils.getTodayReservation(resortItems);
        if (this.accessManager.isAnyAccommodationCheckedInOrCheckingIn(todayReservation != null ? todayReservation.getAccommodations() : null)) {
            return new Pair<>(URI, createResortDetailsUri(todayReservation != null ? todayReservation.getReservationNumber() : null));
        }
        return new Pair<>(OLCI, todayReservation != null ? todayReservation.getReservationNumber() : null);
    }

    @NotNull
    public Pair<String, String> getUrlFromQRScan(@Nullable List<? extends DisneyResortItem> resortItems) {
        ArrayList arrayList;
        if (resortItems != null) {
            arrayList = new ArrayList();
            for (Object obj : resortItems) {
                DisneyResortItem disneyResortItem = (DisneyResortItem) obj;
                if (this.accessManager.isLoggedInUserAdult() ? this.accessManager.currentUserHasOLCIAccess(disneyResortItem.getResortItem()) : this.accessManager.isPrimaryOrManagedGuestForDisneyResortItem(disneyResortItem)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        return redirectMinorAwayFromOlci(routeByReservationTiming(arrayList));
    }
}
