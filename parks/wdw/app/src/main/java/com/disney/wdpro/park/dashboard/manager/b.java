package com.disney.wdpro.park.dashboard.manager;

import android.content.Context;
import android.graphics.Bitmap;
import android.location.Location;
import com.disney.wdpro.commons.k;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.dash.couchbase.t;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.model.LobOffersResponse;
import com.disney.wdpro.park.model.PersonalizationsRequest;
import com.disney.wdpro.park.model.PersonalizationsResponse;
import com.disney.wdpro.park.n1;
import com.disney.wdpro.park.z6;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0014\b\u0007\u0018\u0000 R2\u00020\u0001:\u00014Bs\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0001\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJK\u0010)\u001a\u0004\u0018\u00010(2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010\"2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b)\u0010*JS\u00101\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"\u0018\u0001002\b\u0010+\u001a\u0004\u0018\u00010\"2\b\u0010,\u001a\u0004\u0018\u00010\"2\u0006\u0010-\u001a\u00020 2\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010.\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020\"H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J\u001b\u00109\u001a\u0004\u0018\u0001082\b\u00107\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\"2\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J\u0015\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0?¢\u0006\u0004\b@\u0010AR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010BR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010CR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010DR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010ER\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010FR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010GR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010HR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010IR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010JR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010KR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010LR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010MR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010NR\u0016\u0010O\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010Q\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010P¨\u0006S"}, d2 = {"Lcom/disney/wdpro/park/dashboard/manager/b;", "", "Lo40/b;", "lobOffersApiClient", "Lcom/disney/wdpro/park/dashboard/manager/d;", "mobileOrderManager", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/k;", "mapConfiguration", "Lcom/disney/wdpro/park/dashboard/manager/i;", "packageUtilsWrapper", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/commons/h;", "ticketSalesAvailability", "Lcom/disney/wdpro/park/analytics/i;", "appInstanceIdProvider", "Lcom/disney/wdpro/park/util/t;", "performanceTrackingUtil", "Lcom/disney/wdpro/park/dashboard/h;", "diskCache", "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "<init>", "(Lo40/b;Lcom/disney/wdpro/park/dashboard/manager/d;Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/commons/k;Lcom/disney/wdpro/park/dashboard/manager/i;Landroid/content/Context;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/commons/h;Lcom/disney/wdpro/park/analytics/i;Lcom/disney/wdpro/park/util/t;Lcom/disney/wdpro/park/dashboard/h;Lcom/disney/wdpro/park/analytics/f;)V", "Lcom/disney/wdpro/park/model/LobOffersResponse;", "lobOfferResponse", "", "offerIndex", "", "primaryImageRef", "analyticsListValue", "backgroundImage", "Lcom/disney/wdpro/park/model/PersonalizationsResponse$LobOffer;", "iaOffer", "Lcom/disney/wdpro/park/dashboard/manager/a;", "b", "(Lcom/disney/wdpro/park/model/LobOffersResponse;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/park/model/PersonalizationsResponse$LobOffer;)Lcom/disney/wdpro/park/dashboard/manager/a;", "ctaText", "title", "position", "lobOffersResponse", "buttonType", "", "d", "(Ljava/lang/String;Ljava/lang/String;ILcom/disney/wdpro/park/model/PersonalizationsResponse$LobOffer;Lcom/disney/wdpro/park/model/LobOffersResponse;Ljava/lang/String;)Ljava/util/Map;", "Lcom/disney/wdpro/park/model/PersonalizationsRequest;", "a", "()Lcom/disney/wdpro/park/model/PersonalizationsRequest;", "Lcom/disney/wdpro/park/model/LobOffersResponse$Title;", "subtitle", "Lcom/disney/wdpro/support/dashboard/Text;", "e", "(Lcom/disney/wdpro/park/model/LobOffersResponse$Title;)Lcom/disney/wdpro/support/dashboard/Text;", "", "boolean", "f", "(Z)Ljava/lang/String;", "", "c", "()Ljava/util/List;", "Lo40/b;", "Lcom/disney/wdpro/park/dashboard/manager/d;", "Lcom/disney/wdpro/commons/monitor/l;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/commons/k;", "Lcom/disney/wdpro/park/dashboard/manager/i;", "Landroid/content/Context;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/commons/h;", "Lcom/disney/wdpro/park/analytics/i;", "Lcom/disney/wdpro/park/util/t;", "Lcom/disney/wdpro/park/dashboard/h;", "Lcom/disney/wdpro/park/analytics/f;", com.disney.wdpro.park.analytics.a.LOB, "Ljava/lang/String;", "lobTemplate", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLobOffersManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LobOffersManager.kt\ncom/disney/wdpro/park/dashboard/manager/LobOffersManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,225:1\n1#2:226\n1563#3:227\n1634#3,3:228\n1573#3:231\n1604#3,4:232\n*S KotlinDebug\n*F\n+ 1 LobOffersManager.kt\ncom/disney/wdpro/park/dashboard/manager/LobOffersManager\n*L\n127#1:227\n127#1:228,3\n130#1:231\n130#1:232,4\n*E\n"})
public final class b {

    @NotNull
    public static final String INSTANCE_ID_KEY = "DPECPAppInstanceId";
    public static final int LOB_OFFER_1 = 1;
    public static final int LOB_OFFER_2 = 2;

    @NotNull
    public static final String MOBILE_OFFER_ID_KEY = "lob.offerid";

    @NotNull
    public static final String NONE = "None";

    @NotNull
    private final com.disney.wdpro.park.analytics.f analyticsUtil;

    @NotNull
    private final com.disney.wdpro.park.analytics.i appInstanceIdProvider;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final Context context;

    @NotNull
    private final com.disney.wdpro.park.dashboard.h diskCache;
    private String lob;

    @NotNull
    private final o40.b lobOffersApiClient;
    private String lobTemplate;

    @NotNull
    private final l locationMonitor;

    @NotNull
    private final k mapConfiguration;

    @NotNull
    private final d mobileOrderManager;

    @NotNull
    private final i packageUtilsWrapper;

    @NotNull
    private final n parkAppConfiguration;

    @NotNull
    private final t performanceTrackingUtil;

    @NotNull
    private final com.disney.wdpro.commons.h ticketSalesAvailability;
    public static final int $stable = 8;

    @Inject
    public b(@NotNull o40.b bVar, @NotNull d dVar, @NotNull l lVar, @NotNull n nVar, @NotNull k kVar, @NotNull i iVar, @NotNull Context context, @NotNull AuthenticationManager authenticationManager, @NotNull com.disney.wdpro.commons.h hVar, @NotNull com.disney.wdpro.park.analytics.i iVar2, @NotNull t tVar, @Named(n1.DASHBOARD_CACHE) @NotNull com.disney.wdpro.park.dashboard.h hVar2, @NotNull com.disney.wdpro.park.analytics.f fVar) {
        Intrinsics.checkNotNullParameter(bVar, "lobOffersApiClient");
        Intrinsics.checkNotNullParameter(dVar, "mobileOrderManager");
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(kVar, "mapConfiguration");
        Intrinsics.checkNotNullParameter(iVar, "packageUtilsWrapper");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(hVar, "ticketSalesAvailability");
        Intrinsics.checkNotNullParameter(iVar2, "appInstanceIdProvider");
        Intrinsics.checkNotNullParameter(tVar, "performanceTrackingUtil");
        Intrinsics.checkNotNullParameter(hVar2, "diskCache");
        Intrinsics.checkNotNullParameter(fVar, "analyticsUtil");
        this.lobOffersApiClient = bVar;
        this.mobileOrderManager = dVar;
        this.locationMonitor = lVar;
        this.parkAppConfiguration = nVar;
        this.mapConfiguration = kVar;
        this.packageUtilsWrapper = iVar;
        this.context = context;
        this.authenticationManager = authenticationManager;
        this.ticketSalesAvailability = hVar;
        this.appInstanceIdProvider = iVar2;
        this.performanceTrackingUtil = tVar;
        this.diskCache = hVar2;
        this.analyticsUtil = fVar;
    }

    private final PersonalizationsRequest a() {
        String str;
        String strH = this.parkAppConfiguration.h();
        Intrinsics.checkNotNullExpressionValue(strH, "getDestinationCode(...)");
        String lowerCase = strH.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Location locationC = this.locationMonitor.c(false);
        if (locationC != null) {
            str = locationC.getLatitude() + "," + locationC.getLongitude();
        } else {
            str = null;
        }
        List<PersonalizationsRequest.MobileOrderStatus> listA = this.mobileOrderManager.a();
        i iVar = this.packageUtilsWrapper;
        String string = this.context.getString(z6.play_app_package);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String strF = f(iVar.a(string));
        i iVar2 = this.packageUtilsWrapper;
        String string2 = this.context.getString(z6.merch_app_package);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String strF2 = f(iVar2.a(string2));
        String userSwid = this.authenticationManager.getUserSwid();
        String countryCode = this.ticketSalesAvailability.getCountryCode();
        String appId = this.appInstanceIdProvider.getAppId();
        Float lastKnownBatteryLevelPercentage = this.performanceTrackingUtil.getLastKnownBatteryLevelPercentage();
        return new PersonalizationsRequest(lowerCase, str, listA, strF, strF2, userSwid, countryCode, appId, String.valueOf(lastKnownBatteryLevelPercentage != null ? Integer.valueOf((int) lastKnownBatteryLevelPercentage.floatValue()) : null), this.performanceTrackingUtil.getLastKnownBatteryStatus(), this.parkAppConfiguration.f());
    }

    private final LobOfferModel b(LobOffersResponse lobOfferResponse, int offerIndex, String primaryImageRef, String analyticsListValue, String backgroundImage, PersonalizationsResponse.LobOffer iaOffer) {
        LobOffersResponse.Cta secondaryCta;
        String text;
        LobOffersResponse.Cta.Action action;
        String uri;
        if (lobOfferResponse != null) {
            LobOffersResponse.Title title = lobOfferResponse.getTitle();
            if ((title != null ? title.getText() : null) != null) {
                LobOffersResponse.Cta primaryCta = lobOfferResponse.getPrimaryCta();
                if ((primaryCta != null ? primaryCta.getText() : null) != null) {
                    LobOffersResponse.Cta.Action action2 = lobOfferResponse.getPrimaryCta().getAction();
                    if ((action2 != null ? action2.getUri() : null) != null) {
                        LobOffersResponse.Cta moduleCta = lobOfferResponse.getModuleCta();
                        if ((moduleCta != null ? moduleCta.getText() : null) != null) {
                            LobOffersResponse.Cta.Action action3 = lobOfferResponse.getModuleCta().getAction();
                            if ((action3 != null ? action3.getUri() : null) != null && primaryImageRef != null) {
                                LobOffersResponse.Title moduleName = lobOfferResponse.getModuleName();
                                if ((moduleName != null ? moduleName.getText() : null) != null && (secondaryCta = lobOfferResponse.getSecondaryCta()) != null && (text = secondaryCta.getText()) != null && text.length() > 0 && (action = lobOfferResponse.getSecondaryCta().getAction()) != null && (uri = action.getUri()) != null && uri.length() > 0) {
                                    this.lob = String.valueOf(lobOfferResponse.getAnalyticsData().get(com.disney.wdpro.park.analytics.a.LOB));
                                    this.lobTemplate = String.valueOf(lobOfferResponse.getAnalyticsData().get(com.disney.wdpro.park.analytics.a.LOB_TEMPLATE));
                                    int i = offerIndex + 1;
                                    return new LobOfferModel(new Text(lobOfferResponse.getModuleName().getText(), lobOfferResponse.getModuleName().getAccessibleText(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null), new Text(lobOfferResponse.getTitle().getText(), lobOfferResponse.getTitle().getAccessibleText(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null), e(lobOfferResponse.getSubtitle()), new CTA(new Text(lobOfferResponse.getPrimaryCta().getText(), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Action.DeepLink(lobOfferResponse.getPrimaryCta().getAction().getUri(), String.valueOf(lobOfferResponse.getPrimaryCta().getAction().getContent()), (Boolean) null, 4, (DefaultConstructorMarker) null), d(lobOfferResponse.getPrimaryCta().getText(), lobOfferResponse.getTitle().getText(), i, iaOffer, lobOfferResponse, com.disney.wdpro.park.analytics.a.PRIMARY_BUTTON_ID), (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null), new CTA(new Text(lobOfferResponse.getSecondaryCta().getText().toString(), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Action.DeepLink(lobOfferResponse.getSecondaryCta().getAction().getUri().toString(), String.valueOf(lobOfferResponse.getSecondaryCta().getAction().getContent()), (Boolean) null, 4, (DefaultConstructorMarker) null), d(lobOfferResponse.getSecondaryCta().getText().toString(), lobOfferResponse.getTitle().getText(), i, iaOffer, lobOfferResponse, com.disney.wdpro.park.analytics.a.SECONDARY_BUTTON_ID), (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null), new CTA(new Text(lobOfferResponse.getModuleCta().getText(), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Action.DeepLink(lobOfferResponse.getModuleCta().getAction().getUri(), String.valueOf(lobOfferResponse.getModuleCta().getAction().getContent()), (Boolean) null, 4, (DefaultConstructorMarker) null), d("", lobOfferResponse.getTitle().getText(), i, iaOffer, lobOfferResponse, com.disney.wdpro.park.analytics.a.LINK_TYPE_CONTENT), (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null), new ImageDefinition(primaryImageRef, (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null), backgroundImage != null ? new ImageDefinition(backgroundImage, (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null) : null, lobOfferResponse.getTemplateType(), analyticsListValue == null ? com.disney.wdpro.park.analytics.a.UNDEFINED : analyticsListValue, null);
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    private final Map<String, String> d(String ctaText, String title, int position, PersonalizationsResponse.LobOffer iaOffer, LobOffersResponse lobOffersResponse, String buttonType) {
        String offerId;
        String text;
        CardItem.Module module = (position == 1 || position != 2) ? CardItem.Module.OFFER_LOB_1 : CardItem.Module.OFFER_LOB_2;
        Map<String, String> mapI = com.disney.wdpro.park.analytics.f.i(this.analyticsUtil, ctaText, title, lobOffersResponse.getImageRef(), module, buttonType, null, null, null, 224, null);
        String str = this.lob;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException(com.disney.wdpro.park.analytics.a.LOB);
            str = null;
        }
        mapI.put(com.disney.wdpro.park.analytics.a.LOB, str);
        String str3 = this.lobTemplate;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lobTemplate");
        } else {
            str2 = str3;
        }
        mapI.put(com.disney.wdpro.park.analytics.a.LOB_TEMPLATE, str2);
        mapI.put(com.disney.wdpro.park.analytics.a.GUEST_LOCATION, this.locationMonitor.a(this.mapConfiguration.getDestinationPropertyBounds()) ? com.disney.wdpro.park.analytics.a.IN_PARK : com.disney.wdpro.park.analytics.a.OFF_PARK);
        if (lobOffersResponse.getTemplateType().length() > 0) {
            mapI.put(com.disney.wdpro.park.analytics.a.TEMPLATE, lobOffersResponse.getTemplateType());
        }
        LobOffersResponse.Title title2 = lobOffersResponse.getTitle();
        if (title2 != null && (text = title2.getText()) != null) {
            mapI.put(com.disney.wdpro.park.analytics.a.PAGE_DETAILNAME, text);
        }
        String analyticsListValue = lobOffersResponse.getAnalyticsListValue();
        if (analyticsListValue != null) {
            mapI.put("s.list1", analyticsListValue);
        }
        mapI.put(com.disney.wdpro.park.analytics.a.OFFER_POSITION, String.valueOf(position));
        if (iaOffer != null && (offerId = iaOffer.getOfferId()) != null) {
            mapI.put(MOBILE_OFFER_ID_KEY, offerId);
        }
        return mapI;
    }

    private final Text e(LobOffersResponse.Title subtitle) {
        if (subtitle == null || subtitle.getText() == null) {
            return null;
        }
        return new Text(subtitle.getText(), subtitle.getAccessibleText(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null);
    }

    private final String f(boolean z) {
        return z ? "Y" : "N";
    }

    @NotNull
    public final List<LobOfferModel> c() throws IOException {
        List<PersonalizationsResponse.LobOffer> offers;
        try {
            PersonalizationsResponse personalizationsResponseD = this.lobOffersApiClient.d(a());
            if (personalizationsResponseD == null || (offers = personalizationsResponseD.getOffers()) == null) {
                return CollectionsKt.emptyList();
            }
            o40.b bVar = this.lobOffersApiClient;
            List listTake = CollectionsKt.take(offers, 2);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
            Iterator it = listTake.iterator();
            while (it.hasNext()) {
                arrayList.add(((PersonalizationsResponse.LobOffer) it.next()).getOfferId());
            }
            List listFilterNotNull = CollectionsKt.filterNotNull(bVar.b(arrayList, MapsKt.hashMapOf(new Pair[]{TuplesKt.to(INSTANCE_ID_KEY, this.appInstanceIdProvider.getAppId())})));
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFilterNotNull, 10));
            int i = 0;
            for (Object obj : listFilterNotNull) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                LobOffersResponse lobOffersResponse = (LobOffersResponse) obj;
                b bVar2 = this;
                arrayList2.add(bVar2.b(lobOffersResponse, i, lobOffersResponse.getImageRef(), lobOffersResponse.getAnalyticsListValue(), lobOffersResponse.getBackgroundImageRef(), (PersonalizationsResponse.LobOffer) CollectionsKt.getOrNull(offers, i)));
                this = bVar2;
                i = i2;
            }
            return arrayList2;
        } catch (IOException unused) {
            return CollectionsKt.emptyList();
        }
    }
}
