package com.disney.wdpro.ticketsandpasses.ui.fragments.delegates;

import android.content.Intent;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.support.util.p;
import com.disney.wdpro.ticketsandpasses.ParkReservationsComparator;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ParkReservation;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ReservationDetails;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketsandpasses.ui.views.ParkReservationItemView;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesAnalyticsUtils;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesDateUtils;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesStringUtils;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.util.AESDecryptionHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ]2\u00020\u0001:\u0001]BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0081\u0001\u0010*\u001a\u00020\u001b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010#\u001a\u00020\u00182\b\b\u0002\u0010$\u001a\u00020\u00182\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010)\u001a\u00020\u0018H\u0002¢\u0006\u0004\b*\u0010+J!\u0010-\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010,\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020/2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b2\u0010\u001aJ\u0019\u00104\u001a\u00020\u00182\b\u00103\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0018H\u0002¢\u0006\u0004\b6\u00107J!\u0010:\u001a\u00020\u00182\b\u00108\u001a\u0004\u0018\u00010\u00122\u0006\u00109\u001a\u00020\u0012H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b<\u0010\u001dJ\u000f\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010@R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010AR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010BR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010CR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010DR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010ER\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010FR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010GR\u0014\u0010I\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010O\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010PR\u0014\u0010R\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010MR\u0014\u0010S\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010PR\u0014\u0010T\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010PR#\u0010W\u001a\u000e\u0012\u0004\u0012\u00020V\u0012\u0004\u0012\u00020\u00180U8\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0011\u0010[\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b[\u00107R\u0011\u0010\\\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\\\u00107¨\u0006^"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/ui/fragments/delegates/ParkReservationDelegate;", "Lcom/disney/wdpro/ticketsandpasses/ui/fragments/delegates/TicketsAndPassesViewDelegate;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "parentView", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ticketsandpasses/ui/managers/CouchbaseResourceManager;", "couchbaseResourceManager", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/ticketsandpasses/service/DisneyThemePark;", "themePark", "", "userSwid", "<init>", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ticketsandpasses/ui/managers/CouchbaseResourceManager;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/ticketsandpasses/service/DisneyThemePark;Ljava/lang/String;)V", "Lcom/disney/wdpro/ticketsandpasses/data/entitlements/features/Entitlement;", "entitlement", "", "isEntitlementOwner", "(Lcom/disney/wdpro/ticketsandpasses/data/entitlements/features/Entitlement;)Z", "", "createReservationItems", "(Lcom/disney/wdpro/ticketsandpasses/data/entitlements/features/Entitlement;)V", "showCta", "imageUrl", "Ljava/util/Date;", "arrivalDate", "parkLabel", "isUsed", "isMissed", "usedDateString", "usedDateIconString", "missedDateString", "missedDateIconString", "honorDeviceLocale", "addReservationView", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "expPark", "buildParkLabel", "(Lcom/disney/wdpro/ticketsandpasses/data/entitlements/features/Entitlement;Ljava/lang/String;)Ljava/lang/String;", "", "reservationCount", "(Lcom/disney/wdpro/ticketsandpasses/data/entitlements/features/Entitlement;)I", "isThemePark", "date", "isPastReservation", "(Ljava/util/Date;)Z", "isSpanishSupportEnabled", "()Z", "status", "expected", "isStatus", "(Ljava/lang/String;Ljava/lang/String;)Z", "update", "Lcom/disney/wdpro/ticketsandpasses/ui/fragments/delegates/TicketsAndPassesViewDelegate$DelegateType;", "getType", "()Lcom/disney/wdpro/ticketsandpasses/ui/fragments/delegates/TicketsAndPassesViewDelegate$DelegateType;", "Landroid/view/ViewGroup;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ticketsandpasses/ui/managers/CouchbaseResourceManager;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/ticketsandpasses/service/DisneyThemePark;", "Ljava/lang/String;", "Landroid/view/View;", "reservationView", "Landroid/view/View;", "Landroid/widget/LinearLayout;", "reservationContainer", "Landroid/widget/LinearLayout;", "Landroid/widget/TextView;", "reservationHeader", "Landroid/widget/TextView;", "reservationNoReservations", "reservationCtaContainer", "reservationCtaIcon", "reservationCtaDescription", "Lkotlin/Function1;", "Lcom/disney/wdpro/ticketsandpasses/service/model/evas/ParkReservation;", "activeReservationsFilter", "Lkotlin/jvm/functions/Function1;", "getActiveReservationsFilter", "()Lkotlin/jvm/functions/Function1;", "isWDW", "isDLR", "Companion", "tickets-and-passes-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
@SourceDebugExtension({"SMAP\nParkReservationDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkReservationDelegate.kt\ncom/disney/wdpro/ticketsandpasses/ui/fragments/delegates/ParkReservationDelegate\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,350:1\n774#2:351\n865#2,2:352\n1869#2,2:354\n1563#2:356\n1634#2,3:357\n1740#2,3:360\n1788#2,4:363\n*S KotlinDebug\n*F\n+ 1 ParkReservationDelegate.kt\ncom/disney/wdpro/ticketsandpasses/ui/fragments/delegates/ParkReservationDelegate\n*L\n150#1:351\n150#1:352,2\n161#1:354,2\n198#1:356\n198#1:357,3\n202#1:360,3\n318#1:363,4\n*E\n"})
public final class ParkReservationDelegate implements TicketsAndPassesViewDelegate {

    @NotNull
    private static final String END_DATE_KEYWORD = "[endDate]";

    @NotNull
    private static final String EXPIRED_RESERVATION_STATUS = "EXPIRED";

    @NotNull
    private static final String MIN_APP_VERSION_FOR_SPANISH_SUPPORT = "minAppVersionForSpanishSupport";

    @NotNull
    private static final String NEW_RESERVATION_STATUS = "NEW";

    @NotNull
    private static final String PARK_NAME_KEYWORD = "[parkName]";

    @NotNull
    private static final String REDEEMED_RESERVATION_STATUS = "REDEEMED";

    @NotNull
    private final Function1<ParkReservation, Boolean> activeReservationsFilter;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final CouchbaseResourceManager couchbaseResourceManager;

    @NotNull
    private final ViewGroup parentView;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private final LinearLayout reservationContainer;

    @NotNull
    private final LinearLayout reservationCtaContainer;

    @NotNull
    private final TextView reservationCtaDescription;

    @NotNull
    private final TextView reservationCtaIcon;

    @NotNull
    private final TextView reservationHeader;

    @NotNull
    private final TextView reservationNoReservations;

    @NotNull
    private final View reservationView;

    @NotNull
    private final DisneyThemePark themePark;

    @NotNull
    private final x time;

    @Nullable
    private final String userSwid;

    public ParkReservationDelegate(@NotNull LayoutInflater layoutInflater, @NotNull ViewGroup viewGroup, @NotNull x xVar, @NotNull CouchbaseResourceManager couchbaseResourceManager, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull k kVar, @NotNull DisneyThemePark disneyThemePark, @Nullable String str) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Intrinsics.checkNotNullParameter(viewGroup, "parentView");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(couchbaseResourceManager, "couchbaseResourceManager");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(disneyThemePark, "themePark");
        this.parentView = viewGroup;
        this.time = xVar;
        this.couchbaseResourceManager = couchbaseResourceManager;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.analyticsHelper = kVar;
        this.themePark = disneyThemePark;
        this.userSwid = str;
        View viewInflate = layoutInflater.inflate(R.layout.include_park_reservation_view, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.reservationView = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.park_reservation_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.reservationContainer = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.park_reservation_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.reservationHeader = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.park_reservation_no_reservations_message);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.reservationNoReservations = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.park_reservation_cta_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.reservationCtaContainer = (LinearLayout) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.park_reservation_cta_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.reservationCtaIcon = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.park_reservation_cta_description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.reservationCtaDescription = (TextView) viewFindViewById6;
        this.activeReservationsFilter = new Function1() { // from class: com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.e
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ParkReservationDelegate.activeReservationsFilter$lambda$0(this.a, (ParkReservation) obj));
            }
        };
        viewGroup.addView(viewInflate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean activeReservationsFilter$lambda$0(ParkReservationDelegate parkReservationDelegate, ParkReservation parkReservation) {
        Intrinsics.checkNotNullParameter(parkReservation, "it");
        Date date = TicketsAndPassesDateUtils.getDate(parkReservationDelegate.time, parkReservation.getArrivalDate(), "yyyy-MM-dd");
        ReservationDetails reservationDetails = parkReservation.getReservationDetails();
        if (parkReservationDelegate.isStatus(reservationDetails != null ? reservationDetails.getReservationStatus() : null, NEW_RESERVATION_STATUS)) {
            return true;
        }
        if (parkReservationDelegate.isPastReservation(date)) {
            return false;
        }
        ReservationDetails reservationDetails2 = parkReservation.getReservationDetails();
        return parkReservationDelegate.isStatus(reservationDetails2 != null ? reservationDetails2.getReservationStatus() : null, REDEEMED_RESERVATION_STATUS);
    }

    private final void addReservationView(String imageUrl, Date arrivalDate, String parkLabel, boolean isUsed, boolean isMissed, String usedDateString, String usedDateIconString, String missedDateString, String missedDateIconString, boolean honorDeviceLocale) {
        ParkReservationItemView parkReservationItemView = new ParkReservationItemView(this.parentView.getContext(), null, 0, 6, null);
        parkReservationItemView.setData(imageUrl, arrivalDate, parkLabel, isUsed, isMissed, usedDateString, usedDateIconString, missedDateString, missedDateIconString, honorDeviceLocale, this.time);
        this.reservationContainer.addView(parkReservationItemView);
    }

    static /* synthetic */ void addReservationView$default(ParkReservationDelegate parkReservationDelegate, String str, Date date, String str2, boolean z, boolean z2, String str3, String str4, String str5, String str6, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            date = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            z2 = false;
        }
        if ((i & 32) != 0) {
            str3 = null;
        }
        if ((i & 64) != 0) {
            str4 = null;
        }
        if ((i & AESDecryptionHandler.AUTHENTICATION_TAG_LENGTH) != 0) {
            str5 = null;
        }
        if ((i & 256) != 0) {
            str6 = null;
        }
        if ((i & 512) != 0) {
            z3 = false;
        }
        parkReservationDelegate.addReservationView(str, date, str2, z, z2, str3, str4, str5, str6, z3);
    }

    private final String buildParkLabel(Entitlement entitlement, String expPark) {
        if (expPark == null || expPark.length() == 0) {
            return "";
        }
        String parkReservationsParkName = this.couchbaseResourceManager.getParkReservationsParkName(expPark);
        CouchbaseResourceManager couchbaseResourceManager = this.couchbaseResourceManager;
        String id = entitlement.getCategory().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String parkReservationsString = couchbaseResourceManager.getParkReservationsString(id, "startingAt");
        return (!entitlement.isParkHopper() || parkReservationsString.length() == 0) ? parkReservationsParkName : StringsKt.replace$default(parkReservationsString, PARK_NAME_KEYWORD, parkReservationsParkName, false, 4, (Object) null);
    }

    private final void createReservationItems(Entitlement entitlement) {
        ParkReservationDelegate parkReservationDelegate = this;
        boolean zIsSpanishSupportEnabled = parkReservationDelegate.isSpanishSupportEnabled();
        List<ParkReservation> parkReservations = entitlement.getParkReservations();
        boolean zAreEqual = Intrinsics.areEqual(entitlement.getCategory().getId(), "SpecialEvent");
        List list = parkReservations;
        if ((list == null || list.isEmpty()) && zAreEqual) {
            x xVar = parkReservationDelegate.time;
            Intrinsics.checkNotNull(entitlement, "null cannot be cast to non-null type com.disney.wdpro.ticketsandpasses.data.entitlements.TicketEntitlement");
            addReservationView$default(parkReservationDelegate, "", TicketsAndPassesDateUtils.getDate(xVar, ((TicketEntitlement) entitlement).getValidStartDate(), "MM/dd/yyyy"), "", false, false, null, null, null, null, zIsSpanishSupportEnabled, 504, null);
            parkReservationDelegate.reservationCtaContainer.setVisibility(8);
            return;
        }
        if (parkReservationDelegate.isWDW() && parkReservations != null) {
            Function1<ParkReservation, Boolean> function1 = parkReservationDelegate.activeReservationsFilter;
            ArrayList arrayList = new ArrayList();
            for (Object obj : parkReservations) {
                if (((Boolean) function1.invoke(obj)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        if (parkReservations != null) {
            CollectionsKt.sortWith(parkReservations, new ParkReservationsComparator(parkReservationDelegate.time));
        }
        boolean zIsThemePark = isThemePark(entitlement);
        if (parkReservationDelegate.isDLR() && zIsThemePark && entitlement.isReservationPending()) {
            showCta(entitlement);
        } else {
            parkReservationDelegate.reservationCtaContainer.setVisibility(8);
        }
        if (parkReservations != null) {
            for (ParkReservation parkReservation : parkReservations) {
                ReservationDetails reservationDetails = parkReservation.getReservationDetails();
                String reservationStatus = reservationDetails != null ? reservationDetails.getReservationStatus() : null;
                Date date = TicketsAndPassesDateUtils.getDate(parkReservationDelegate.time, parkReservation.getArrivalDate(), "yyyy-MM-dd");
                String strBuildParkLabel = parkReservationDelegate.buildParkLabel(entitlement, parkReservation.getExpPark());
                CouchbaseResourceManager couchbaseResourceManager = parkReservationDelegate.couchbaseResourceManager;
                String expPark = parkReservation.getExpPark();
                if (expPark == null) {
                    expPark = "";
                }
                String parkReservationsImageUrl = couchbaseResourceManager.getParkReservationsImageUrl(expPark);
                boolean zIsPastReservation = parkReservationDelegate.isPastReservation(date);
                if (parkReservationDelegate.isDLR() && zIsThemePark && zIsPastReservation && (parkReservationDelegate.isStatus(reservationStatus, REDEEMED_RESERVATION_STATUS) || parkReservationDelegate.isStatus(reservationStatus, EXPIRED_RESERVATION_STATUS))) {
                    boolean zIsStatus = parkReservationDelegate.isStatus(reservationStatus, REDEEMED_RESERVATION_STATUS);
                    boolean zIsStatus2 = parkReservationDelegate.isStatus(reservationStatus, EXPIRED_RESERVATION_STATUS);
                    CouchbaseResourceManager couchbaseResourceManager2 = parkReservationDelegate.couchbaseResourceManager;
                    String id = entitlement.getCategory().getId();
                    Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                    String parkReservationsString = couchbaseResourceManager2.getParkReservationsString(id, "usedDateLabel");
                    CouchbaseResourceManager couchbaseResourceManager3 = parkReservationDelegate.couchbaseResourceManager;
                    String id2 = entitlement.getCategory().getId();
                    Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                    String parkReservationsString2 = couchbaseResourceManager3.getParkReservationsString(id2, "usedDateIcon");
                    CouchbaseResourceManager couchbaseResourceManager4 = parkReservationDelegate.couchbaseResourceManager;
                    String id3 = entitlement.getCategory().getId();
                    Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
                    String parkReservationsString3 = couchbaseResourceManager4.getParkReservationsString(id3, "missedDateLabel");
                    CouchbaseResourceManager couchbaseResourceManager5 = parkReservationDelegate.couchbaseResourceManager;
                    String id4 = entitlement.getCategory().getId();
                    Intrinsics.checkNotNullExpressionValue(id4, "getId(...)");
                    parkReservationDelegate.addReservationView(parkReservationsImageUrl, date, strBuildParkLabel, zIsStatus, zIsStatus2, parkReservationsString, parkReservationsString2, parkReservationsString3, couchbaseResourceManager5.getParkReservationsString(id4, "missedDateIcon"), zIsSpanishSupportEnabled);
                } else if (parkReservationDelegate.isStatus(reservationStatus, NEW_RESERVATION_STATUS) || (!zIsPastReservation && parkReservationDelegate.isStatus(reservationStatus, REDEEMED_RESERVATION_STATUS))) {
                    addReservationView$default(parkReservationDelegate, parkReservationsImageUrl, date, strBuildParkLabel, false, false, null, null, null, null, zIsSpanishSupportEnabled, 504, null);
                }
                parkReservationDelegate = this;
            }
        }
    }

    private final boolean isEntitlementOwner(Entitlement entitlement) {
        String str = this.userSwid;
        if (str == null || StringsKt.isBlank(str)) {
            return false;
        }
        return Intrinsics.areEqual(this.userSwid, entitlement.getGuestId());
    }

    private final boolean isPastReservation(Date date) {
        if (date == null) {
            return false;
        }
        return date.before(this.time.w());
    }

    private final boolean isSpanishSupportEnabled() {
        return this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, MIN_APP_VERSION_FOR_SPANISH_SUPPORT), false);
    }

    private final boolean isStatus(String status, String expected) {
        return status != null && StringsKt.equals(status, expected, true);
    }

    private final boolean isThemePark(Entitlement entitlement) {
        return (entitlement instanceof TicketEntitlement) && Intrinsics.areEqual(((TicketEntitlement) entitlement).getCategory().getId(), ChangeTicketDelegate.THEME_PARK_ENTITLEMENT_TYPE);
    }

    private final int reservationCount(Entitlement entitlement) {
        Set of = (isDLR() && isThemePark(entitlement)) ? SetsKt.setOf(new String[]{NEW_RESERVATION_STATUS, REDEEMED_RESERVATION_STATUS, EXPIRED_RESERVATION_STATUS}) : isWDW() ? SetsKt.setOf(new String[]{NEW_RESERVATION_STATUS, REDEEMED_RESERVATION_STATUS}) : SetsKt.setOf(NEW_RESERVATION_STATUS);
        List parkReservations = entitlement.getParkReservations();
        int i = 0;
        if (parkReservations != null) {
            List<ParkReservation> list = parkReservations;
            if ((list instanceof Collection) && list.isEmpty()) {
                return 0;
            }
            for (ParkReservation parkReservation : list) {
                Date date = TicketsAndPassesDateUtils.getDate(this.time, parkReservation.getArrivalDate(), "yyyy-MM-dd");
                Set set = of;
                ReservationDetails reservationDetails = parkReservation.getReservationDetails();
                if (!CollectionsKt.contains(set, reservationDetails != null ? reservationDetails.getReservationStatus() : null)) {
                    if (!isPastReservation(date)) {
                        ReservationDetails reservationDetails2 = parkReservation.getReservationDetails();
                        if (isStatus(reservationDetails2 != null ? reservationDetails2.getReservationStatus() : null, REDEEMED_RESERVATION_STATUS)) {
                        }
                    }
                }
                i++;
                if (i < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    private final void showCta(final Entitlement entitlement) {
        String validEndDate;
        List<String> listListOf = CollectionsKt.listOf(new String[]{"alertIcon", "withoutEndDateMessage", "withoutEndDateLinkText", "withEndDateMessage", "withEndDateLinkText", "linkUrl"});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
        for (String str : listListOf) {
            CouchbaseResourceManager couchbaseResourceManager = this.couchbaseResourceManager;
            String id = entitlement.getCategory().getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            arrayList.add(couchbaseResourceManager.getParkReservationsCtaString(id, str));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!StringsKt.isBlank((String) it.next())) {
                String str2 = (String) arrayList.get(0);
                String str3 = (String) arrayList.get(1);
                String str4 = (String) arrayList.get(2);
                String str5 = (String) arrayList.get(3);
                String str6 = (String) arrayList.get(4);
                final String str7 = (String) arrayList.get(5);
                this.reservationCtaContainer.setVisibility(0);
                this.reservationCtaIcon.setText(p.c(str2, (String) null, 1, (Object) null));
                Intrinsics.checkNotNull(entitlement, "null cannot be cast to non-null type com.disney.wdpro.ticketsandpasses.data.entitlements.TicketEntitlement");
                TicketEntitlement ticketEntitlement = (TicketEntitlement) entitlement;
                String dateString = TicketsAndPassesDateUtils.formatDateString((ticketEntitlement.isSpecialOffer() && !(ticketEntitlement.getUseCount() > 0) && ((validEndDate = ticketEntitlement.getValidEndDate()) == null || validEndDate.length() == 0)) ? ticketEntitlement.getProductValidityEndDateTime() : ticketEntitlement.getValidEndDate(), "MM/dd/yyyy", "MMMM d, yyyy", isSpanishSupportEnabled());
                Pair pair = !(dateString == null || dateString.length() == 0) ? TuplesKt.to(StringsKt.replace$default(str5, END_DATE_KEYWORD, dateString, false, 4, (Object) null), StringsKt.replace$default(str6, END_DATE_KEYWORD, dateString, false, 4, (Object) null)) : TuplesKt.to(str3, str4);
                String str8 = (String) pair.component1();
                String str9 = (String) pair.component2();
                String strNormalizeNonBreakingSpacesToSpace = TicketsAndPassesStringUtils.normalizeNonBreakingSpacesToSpace(str8);
                String str10 = strNormalizeNonBreakingSpacesToSpace == null ? "" : strNormalizeNonBreakingSpacesToSpace;
                String strNormalizeNonBreakingSpacesToSpace2 = TicketsAndPassesStringUtils.normalizeNonBreakingSpacesToSpace(str9);
                String str11 = strNormalizeNonBreakingSpacesToSpace2 == null ? "" : strNormalizeNonBreakingSpacesToSpace2;
                int iIndexOf$default = StringsKt.indexOf$default(str10, str11, 0, false, 6, (Object) null);
                int length = str11.length() + iIndexOf$default;
                SpannableString spannableString = new SpannableString(str10);
                spannableString.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.ParkReservationDelegate$showCta$spannableText$1$1
                    @Override // android.text.style.ClickableSpan
                    public void onClick(View textView) {
                        Intrinsics.checkNotNullParameter(textView, "textView");
                        if (URLUtil.isValidUrl(str7) || TicketsAndPassesStringUtils.isDeepLinkValid(str7)) {
                            this.analyticsHelper.b("DLR_TicketsPasses_Landing_ChangeTkt_text", TicketsAndPassesAnalyticsUtils.getActionCtaAnalyticsContextData(this.analyticsHelper, entitlement));
                            this.reservationCtaContainer.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str7)));
                        }
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public void updateDrawState(TextPaint textPaint) {
                        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                        super.updateDrawState(textPaint);
                        textPaint.setUnderlineText(false);
                        textPaint.setFakeBoldText(true);
                        textPaint.setColor(androidx.core.content.a.getColor(this.reservationCtaContainer.getContext(), R.color.hyperion_blue_700));
                    }
                }, iIndexOf$default, length, 33);
                this.reservationCtaDescription.setText(spannableString);
                this.reservationCtaDescription.setMovementMethod(LinkMovementMethod.getInstance());
                return;
            }
        }
    }

    @NotNull
    public final Function1<ParkReservation, Boolean> getActiveReservationsFilter() {
        return this.activeReservationsFilter;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    @NotNull
    public TicketsAndPassesViewDelegate.DelegateType getType() {
        return TicketsAndPassesViewDelegate.DelegateType.PARK_RESERVATION;
    }

    public final boolean isDLR() {
        return this.themePark == DisneyThemePark.DLR;
    }

    public final boolean isWDW() {
        return this.themePark == DisneyThemePark.WDW;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public void update(@NotNull Entitlement entitlement) {
        Intrinsics.checkNotNullParameter(entitlement, "entitlement");
        this.reservationContainer.removeAllViews();
        boolean z = entitlement.isShared() && this.couchbaseResourceManager.isHideParkReservationsForSharedEntitlementsEnabled() && !isEntitlementOwner(entitlement);
        if ((isWDW() && entitlement.isReservationNotRequired()) || ((isDLR() && entitlement.isBundle()) || z)) {
            this.reservationView.setVisibility(8);
            this.reservationCtaContainer.setVisibility(8);
            return;
        }
        if (isWDW()) {
            this.reservationCtaContainer.setVisibility(8);
        }
        int iReservationCount = reservationCount(entitlement);
        boolean z2 = isDLR() && Intrinsics.areEqual(entitlement.getCategory().getId(), "SpecialEvent");
        String str = ((iReservationCount == 0 && z2) || iReservationCount == 1 || ((entitlement instanceof TicketEntitlement) && ((TicketEntitlement) entitlement).getNumberOfDays() == 1)) ? "singleReservationHeader" : "multipleReservationsHeader";
        CouchbaseResourceManager couchbaseResourceManager = this.couchbaseResourceManager;
        String id = entitlement.getCategory().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String parkReservationsString = couchbaseResourceManager.getParkReservationsString(id, str);
        if (parkReservationsString.length() == 0) {
            this.reservationView.setVisibility(8);
            this.reservationCtaContainer.setVisibility(8);
            return;
        }
        this.reservationView.setVisibility(0);
        this.reservationHeader.setText(parkReservationsString);
        if ((iReservationCount == 0 && z2) || iReservationCount > 0) {
            this.reservationNoReservations.setVisibility(8);
            createReservationItems(entitlement);
            return;
        }
        this.reservationCtaContainer.setVisibility(8);
        this.reservationNoReservations.setVisibility(0);
        TextView textView = this.reservationNoReservations;
        CouchbaseResourceManager couchbaseResourceManager2 = this.couchbaseResourceManager;
        String id2 = entitlement.getCategory().getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        textView.setText(couchbaseResourceManager2.getParkReservationsString(id2, "noReservations"));
    }
}
