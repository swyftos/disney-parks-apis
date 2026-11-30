package com.disney.wdpro.itinerary_cache.couchbase;

import com.disney.wdpro.dash.a;
import com.disney.wdpro.dash.couchbase.b0;
import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.couchbase.CBMyPlansDashboardDAO;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 &2\u00020\u0001:\u0002&'B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0018\u0010 \u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R&\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u00160\"j\b\u0012\u0004\u0012\u00020\u0016`#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/CBMyPlansDashboardDAO;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDashboardRepository;", "Lcom/disney/wdpro/dash/couchbase/w;", "dashDB", "Lcom/disney/wdpro/dash/couchbase/i;", "myPlansDashboardChannel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;)V", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDashboardDTO;", "getMyPlansDashboardDocument", "()Lcom/disney/wdpro/dash/g;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "update", "()V", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getCompleteChannelName", "()Ljava/lang/String;", "Lcom/disney/wdpro/itinerary_cache/couchbase/DashboardCardConfig;", "getResortCardConfigs", "()Lcom/disney/wdpro/itinerary_cache/couchbase/DashboardCardConfig;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/itinerary_cache/couchbase/DashboardCardCTA;", "getResortCardCTAs", "()Ljava/util/List;", "Lcom/disney/wdpro/itinerary_cache/couchbase/CBMyPlansDashboardDAO$DScribeConfigListener;", "listener", "addDashboardDocumentChangeListener", "(Lcom/disney/wdpro/itinerary_cache/couchbase/CBMyPlansDashboardDAO$DScribeConfigListener;)V", "syncDocument", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "resortCardConfig", "Lcom/disney/wdpro/itinerary_cache/couchbase/DashboardCardConfig;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "resortCardCTAConfigs", "Ljava/util/ArrayList;", "Companion", "DScribeConfigListener", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBMyPlansDashboardDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBMyPlansDashboardDAO.kt\ncom/disney/wdpro/itinerary_cache/couchbase/CBMyPlansDashboardDAO\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n1869#2,2:107\n1869#2,2:109\n*S KotlinDebug\n*F\n+ 1 CBMyPlansDashboardDAO.kt\ncom/disney/wdpro/itinerary_cache/couchbase/CBMyPlansDashboardDAO\n*L\n68#1:107,2\n89#1:109,2\n*E\n"})
public final class CBMyPlansDashboardDAO implements MyPlansDashboardRepository {

    @NotNull
    public static final String DOC_MY_PLANS_DASHBOARD_ID = "itinerary-dashboard-config";

    @NotNull
    private final w dashDB;

    @NotNull
    private final i myPlansDashboardChannel;

    @NotNull
    private ArrayList<DashboardCardCTA> resortCardCTAConfigs;

    @Nullable
    private DashboardCardConfig resortCardConfig;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/CBMyPlansDashboardDAO$DScribeConfigListener;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "onDashboardDocumentUpdated", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface DScribeConfigListener {
        void onDashboardDocumentUpdated();
    }

    public CBMyPlansDashboardDAO(@NotNull w wVar, @NotNull i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "dashDB");
        Intrinsics.checkNotNullParameter(iVar, "myPlansDashboardChannel");
        this.dashDB = wVar;
        this.myPlansDashboardChannel = iVar;
        ArrayList<DashboardCardCTA> arrayListI = n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        this.resortCardCTAConfigs = arrayListI;
        update();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addDashboardDocumentChangeListener$lambda$0$0(CBMyPlansDashboardDAO cBMyPlansDashboardDAO, DScribeConfigListener dScribeConfigListener, g gVar) {
        cBMyPlansDashboardDAO.update();
        if (dScribeConfigListener != null) {
            dScribeConfigListener.onDashboardDocumentUpdated();
        }
    }

    private final g<MyPlansDashboardDTO> getMyPlansDashboardDocument() {
        w wVar = this.dashDB;
        return wVar.getDocument(wVar.getDocumentMetaId(DOC_MY_PLANS_DASHBOARD_ID, this.myPlansDashboardChannel), MyPlansDashboardDTO.class, (b0) null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void update() {
        List<MyPlansDashboardDTO.DashboardCardDTO> dashboardCards;
        List<MyPlansDashboardDTO.DashboardCardCtaDTO> dashboardCardCTAs;
        g<MyPlansDashboardDTO> myPlansDashboardDocument = getMyPlansDashboardDocument();
        MyPlansDashboardDTO myPlansDashboardDTO = myPlansDashboardDocument != null ? (MyPlansDashboardDTO) CollectionsKt.firstOrNull(myPlansDashboardDocument) : null;
        this.resortCardCTAConfigs.clear();
        if (myPlansDashboardDTO != null && (dashboardCardCTAs = myPlansDashboardDTO.getDashboardCardCTAs()) != null) {
            for (MyPlansDashboardDTO.DashboardCardCtaDTO dashboardCardCtaDTO : dashboardCardCTAs) {
                String value = dashboardCardCtaDTO.getValue();
                if (value != null) {
                    switch (value.hashCode()) {
                        case -1854493238:
                            if (value.equals(MyPlansDScribeConstants.DashboardCardCTAValues.Value.DASHBOARD_RESORT_OLCO_ELIGIBLE)) {
                            }
                            break;
                        case -1375601038:
                            if (value.equals(MyPlansDScribeConstants.DashboardCardCTAValues.Value.DASHBOARD_RESORT_OLCI_COMPLETE)) {
                            }
                            break;
                        case -1363815119:
                            if (value.equals(MyPlansDScribeConstants.DashboardCardCTAValues.Value.DASHBOARD_RESORT_ROOM_READY_DAY_OF_ARRIVAL)) {
                            }
                            break;
                        case -1053728409:
                            if (value.equals(MyPlansDScribeConstants.DashboardCardCTAValues.Value.DASHBOARD_RESORT_UNKNOWN)) {
                            }
                            break;
                        case -675412208:
                            if (value.equals(MyPlansDScribeConstants.DashboardCardCTAValues.Value.DASHBOARD_RESORT_OLCI_ELIGIBLE)) {
                            }
                            break;
                        case 142533939:
                            if (value.equals(MyPlansDScribeConstants.DashboardCardCTAValues.Value.DASHBOARD_RESORT_CHECKED_OUT)) {
                            }
                            break;
                        case 979589207:
                            if (value.equals(MyPlansDScribeConstants.DashboardCardCTAValues.Value.DASHBOARD_RESORT_OLCI_UNAVAILABLE)) {
                            }
                            break;
                        case 1317035714:
                            if (value.equals(MyPlansDScribeConstants.DashboardCardCTAValues.Value.DASHBOARD_RESORT_ROOM_READY)) {
                            }
                            break;
                        case 1781335087:
                            if (value.equals(MyPlansDScribeConstants.DashboardCardCTAValues.Value.DASHBOARD_RESORT_ROOM_ASSIGNED)) {
                            }
                            break;
                        default:
                            continue;
                    }
                    this.resortCardCTAConfigs.add(new DashboardCardCTA(dashboardCardCtaDTO.getMessage(), dashboardCardCtaDTO.getDisplayMessageCheckmark(), dashboardCardCtaDTO.getPrimaryCTAAction(), dashboardCardCtaDTO.getPrimaryCTATitle(), dashboardCardCtaDTO.getSecondaryCTATitle(), dashboardCardCtaDTO.getValue()));
                }
            }
        }
        if (myPlansDashboardDTO == null || (dashboardCards = myPlansDashboardDTO.getDashboardCards()) == null) {
            return;
        }
        for (MyPlansDashboardDTO.DashboardCardDTO dashboardCardDTO : dashboardCards) {
            if (Intrinsics.areEqual(dashboardCardDTO.getType(), "RESORT")) {
                this.resortCardConfig = new DashboardCardConfig(dashboardCardDTO.getImageTitle(), dashboardCardDTO.getImageTitleType(), dashboardCardDTO.getPrimaryCTAAnalytics(), dashboardCardDTO.getSecondaryCTAAnalytics(), dashboardCardDTO.getModuleCTAAnalytics(), dashboardCardDTO.getMinAppVersion(), dashboardCardDTO.getType());
            }
        }
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansDashboardRepository
    public void addDashboardDocumentChangeListener(@Nullable final DScribeConfigListener listener) {
        g<MyPlansDashboardDTO> myPlansDashboardDocument = getMyPlansDashboardDocument();
        if (myPlansDashboardDocument != null) {
            myPlansDashboardDocument.q1(new a() { // from class: ny.b
                public final void a(Object obj) {
                    CBMyPlansDashboardDAO.addDashboardDocumentChangeListener$lambda$0$0(this.a, listener, (g) obj);
                }
            });
        }
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansDashboardRepository
    @NotNull
    public String getCompleteChannelName() {
        String completeName = this.myPlansDashboardChannel.getCompleteName();
        Intrinsics.checkNotNullExpressionValue(completeName, "getCompleteName(...)");
        return completeName;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansDashboardRepository
    @NotNull
    public List<DashboardCardCTA> getResortCardCTAs() {
        return this.resortCardCTAConfigs;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansDashboardRepository
    @Nullable
    /* JADX INFO: renamed from: getResortCardConfigs, reason: from getter */
    public DashboardCardConfig getResortCardConfig() {
        return this.resortCardConfig;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansDashboardRepository
    public void syncDocument() {
        update();
    }
}
