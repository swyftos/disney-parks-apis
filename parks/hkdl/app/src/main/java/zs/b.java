package zs;

import android.app.Activity;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import at.o0;
import bt.x1;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import et.FacilityCtaData;
import ft.ImageItem;
import gu.k0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qs.u;
import qs.v;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0093\u0001\u0010\u001f\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0010\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0010\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u00132\u001e\u0010\u001e\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u001cj\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u0001`\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\u00072\u0010\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010\u0015¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00072\b\u0010.\u001a\u0004\u0018\u00010-¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u0004\u0018\u00010\u00022\u0006\u00101\u001a\u00020\u0011¢\u0006\u0004\b2\u00103J\u001f\u00106\u001a\u00020\u00072\u0010\u00105\u001a\f\u0012\u0006\u0012\u0004\u0018\u000104\u0018\u00010\u0015¢\u0006\u0004\b6\u0010,J\u0017\u00109\u001a\u00020\u00072\b\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010C\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010J\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010Q\u001a\u00020P8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010X\u001a\u00020W8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010_\u001a\u00020^8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010f\u001a\u00020e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u0018\u0010m\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010o\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u001f\u0010t\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010q8F¢\u0006\u0006\u001a\u0004\br\u0010s¨\u0006u"}, d2 = {"Lzs/b;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "Landroid/app/Activity;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "<init>", "(Landroid/app/Activity;)V", "", "U", "()V", "Y", "Lzs/m;", "finderDetailModel", "Lcom/disney/wdpro/facilityui/activities/FinderDetailsActivity$b;", "detailsContext", "", "hideRelatedLocationArea", "", "locationSource", "", "facilityName", "", "backNavigationIdentifiers", "Lzs/a;", "expeditedAccessDataModel", "Ly70/a;", "forecastedWaitTimeItemsList", "entitlementId", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "hideCtas", "W", "(Lzs/m;Lcom/disney/wdpro/facilityui/activities/FinderDetailsActivity$b;ZILjava/lang/String;Ljava/util/List;Lzs/a;Ljava/util/List;Ljava/lang/String;Ljava/util/ArrayList;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "X", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Lws/i;", "waitTimesEvent", "T", "(Lws/i;)V", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "facets", "Q", "(Ljava/util/List;)V", "Lws/g;", "schedulesEvent", "S", "(Lws/g;)V", "recyclerViewType", "M", "(I)Lcom/disney/wdpro/commons/adapter/g;", "Lau/x;", "characters", "V", "Let/a;", "ctaContent", "R", "(Let/a;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "O", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lqt/j;", "facilityTypeContainer", "Lqt/j;", "K", "()Lqt/j;", "setFacilityTypeContainer", "(Lqt/j;)V", "Lqt/h;", "facetCategoryConfig", "Lqt/h;", "I", "()Lqt/h;", "setFacetCategoryConfig", "(Lqt/h;)V", "Lqs/u;", "facilityLocationRule", "Lqs/u;", "J", "()Lqs/u;", "setFacilityLocationRule", "(Lqs/u;)V", "Lbt/x1;", "finderDetailConfiguration", "Lbt/x1;", "L", "()Lbt/x1;", "setFinderDetailConfiguration", "(Lbt/x1;)V", "Lgu/k0;", "schedulesFilter", "Lgu/k0;", "N", "()Lgu/k0;", "setSchedulesFilter", "(Lgu/k0;)V", "Lqs/v;", "facilityStatusRule", "Lqs/v;", "getFacilityStatusRule", "()Lqs/v;", "setFacilityStatusRule", "(Lqs/v;)V", "Lzs/n;", "finderDetailViewModel", "Lzs/n;", "isFoundation", "Z", "", "P", "()Ljava/util/Map;", "trackableAttributes", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFinderDetailAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FinderDetailAdapter.kt\ncom/disney/wdpro/facilityui/fragments/detail/FinderDetailAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,244:1\n812#2,12:245\n1915#2,2:257\n1#3:259\n*S KotlinDebug\n*F\n+ 1 FinderDetailAdapter.kt\ncom/disney/wdpro/facilityui/fragments/detail/FinderDetailAdapter\n*L\n156#1:245,12\n156#1:257,2\n*E\n"})
public final class b extends com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g> {

    @Inject
    public qt.h facetCategoryConfig;

    @Inject
    public u facilityLocationRule;

    @Inject
    public v facilityStatusRule;

    @Inject
    public qt.j facilityTypeContainer;

    @Inject
    public x1 finderDetailConfiguration;
    private n finderDetailViewModel;
    private boolean isFoundation;

    @Inject
    public k0 schedulesFilter;

    @Inject
    public x time;

    public b(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Object applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.facilityui.FacilityUIComponentProvider");
        ((ls.b) applicationContext).k().i(this);
        this.delegateAdapters = new m1<>(0, 1, (DefaultConstructorMarker) null);
        this.isFoundation = true;
        if (activity instanceof com.disney.wdpro.support.activities.f) {
            this.isFoundation = ((com.disney.wdpro.support.activities.f) activity).getType() == com.disney.wdpro.aligator.d.FOUNDATION;
        } else if (activity instanceof com.disney.wdpro.support.activities.l) {
            this.isFoundation = false;
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private final void U() {
        n nVar = this.finderDetailViewModel;
        if (nVar != null) {
            this.items.clear();
            LinkedHashMap<com.disney.wdpro.commons.adapter.g, com.disney.wdpro.commons.adapter.c> linkedHashMapA = L().a(nVar);
            Intrinsics.checkNotNullExpressionValue(linkedHashMapA, "sectionsAdapterForFinderItem(...)");
            for (Map.Entry<com.disney.wdpro.commons.adapter.g, com.disney.wdpro.commons.adapter.c> entry : linkedHashMapA.entrySet()) {
                com.disney.wdpro.commons.adapter.g key = entry.getKey();
                this.delegateAdapters.m(key.getViewType(), entry.getValue());
            }
            this.items.addAll(linkedHashMapA.keySet());
            notifyDataSetChanged();
        }
    }

    private final void Y() {
        List<Schedule> list;
        List<Schedule> list2;
        com.disney.wdpro.commons.adapter.g gVarM = M(25010);
        com.disney.wdpro.commons.adapter.g gVarM2 = M(25003);
        n nVar = this.finderDetailViewModel;
        List<Schedule> listW = nVar != null ? nVar.w() : null;
        n nVar2 = this.finderDetailViewModel;
        List<Schedule> listV = nVar2 != null ? nVar2.v(Schedule.ScheduleType.REFURBISHMENT, Schedule.ScheduleType.CLOSED) : null;
        if (gVarM != null && ((list = listW) == null || list.isEmpty() || ((list2 = listV) != null && !list2.isEmpty()))) {
            removeViewTypeAndNotify(gVarM);
        }
        if (gVarM2 != null) {
            notifySectionChanged(gVarM2);
        }
        if (gVarM != null) {
            notifySectionChanged(gVarM);
        }
    }

    public final qt.h I() {
        qt.h hVar = this.facetCategoryConfig;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facetCategoryConfig");
        return null;
    }

    public final u J() {
        u uVar = this.facilityLocationRule;
        if (uVar != null) {
            return uVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityLocationRule");
        return null;
    }

    public final qt.j K() {
        qt.j jVar = this.facilityTypeContainer;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityTypeContainer");
        return null;
    }

    public final x1 L() {
        x1 x1Var = this.finderDetailConfiguration;
        if (x1Var != null) {
            return x1Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("finderDetailConfiguration");
        return null;
    }

    public final com.disney.wdpro.commons.adapter.g M(int recyclerViewType) {
        List<T> list = this.items;
        if (list == 0) {
            return null;
        }
        for (T t : list) {
            if (t.getViewType() == recyclerViewType) {
                return t;
            }
        }
        return null;
    }

    public final k0 N() {
        k0 k0Var = this.schedulesFilter;
        if (k0Var != null) {
            return k0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("schedulesFilter");
        return null;
    }

    public final x O() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    public final Map<String, String> P() {
        n nVar = this.finderDetailViewModel;
        if (nVar != null) {
            return nVar.C();
        }
        return null;
    }

    public final void Q(List<FacilityFacet> facets) {
        n nVar = this.finderDetailViewModel;
        if (nVar != null) {
            nVar.N(facets);
        }
        U();
    }

    public final void R(FacilityCtaData ctaContent) {
        n nVar = this.finderDetailViewModel;
        if (nVar != null) {
            nVar.O(ctaContent);
        }
        U();
    }

    public final void S(ws.g schedulesEvent) {
        n nVar = this.finderDetailViewModel;
        if (nVar != null) {
            nVar.P(schedulesEvent);
        }
        Y();
    }

    public final void T(ws.i waitTimesEvent) {
        n nVar = this.finderDetailViewModel;
        if (nVar != null) {
            nVar.Q(waitTimesEvent);
        }
        Y();
    }

    public final void V(List<? extends au.x> characters) {
        n nVar = this.finderDetailViewModel;
        if (nVar != null) {
            nVar.M(characters);
        }
        U();
    }

    public final void W(m finderDetailModel, FinderDetailsActivity.b detailsContext, boolean hideRelatedLocationArea, int locationSource, String facilityName, List<String> backNavigationIdentifiers, a expeditedAccessDataModel, List<y70.a> forecastedWaitTimeItemsList, String entitlementId, ArrayList<String> hideCtas) {
        this.finderDetailViewModel = new n(finderDetailModel, O(), N(), K(), I(), J(), detailsContext, hideRelatedLocationArea, locationSource, facilityName, backNavigationIdentifiers, this.isFoundation, expeditedAccessDataModel, forecastedWaitTimeItemsList, entitlementId, hideCtas);
        U();
    }

    public final void X(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Iterable iterable = this.items;
        Intrinsics.checkNotNullExpressionValue(iterable, "items");
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (obj instanceof ImageItem) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ImageItem) it.next()).c(true);
        }
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView.f0 f0VarZ0 = recyclerView.z0(recyclerView.getChildAt(i));
            if (f0VarZ0 instanceof o0.b) {
                try {
                    ((o0.b) f0VarZ0).facilityAnimatedImageView.H();
                } catch (IllegalStateException unused) {
                }
            }
        }
    }
}
