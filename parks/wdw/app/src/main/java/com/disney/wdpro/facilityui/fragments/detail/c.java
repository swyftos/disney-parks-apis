package com.disney.wdpro.facilityui.fragments.detail;

import android.app.Activity;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.business.u;
import com.disney.wdpro.facilityui.business.v;
import com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.q0;
import com.disney.wdpro.facilityui.fragments.detail.config.x1;
import com.disney.wdpro.facilityui.util.l0;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xo.FacilityCtaData;
import yo.ImageItem;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0093\u0001\u0010\u001f\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0010\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0010\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u00132\u001e\u0010\u001e\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u001cj\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u0001`\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\u00072\u0010\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010\u0015¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00072\b\u0010.\u001a\u0004\u0018\u00010-¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u0004\u0018\u00010\u00022\u0006\u00101\u001a\u00020\u0011¢\u0006\u0004\b2\u00103J\u001f\u00106\u001a\u00020\u00072\u0010\u00105\u001a\f\u0012\u0006\u0012\u0004\u0018\u000104\u0018\u00010\u0015¢\u0006\u0004\b6\u0010,J\u0017\u00109\u001a\u00020\u00072\b\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010C\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010J\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010Q\u001a\u00020P8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010X\u001a\u00020W8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010_\u001a\u00020^8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010f\u001a\u00020e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u0018\u0010m\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010o\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u001f\u0010t\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010q8F¢\u0006\u0006\u001a\u0004\br\u0010s¨\u0006u"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/c;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "Landroid/app/Activity;", "context", "<init>", "(Landroid/app/Activity;)V", "", "m0", "()V", "q0", "Lcom/disney/wdpro/facilityui/fragments/detail/p;", "finderDetailModel", "Lcom/disney/wdpro/facilityui/activities/FinderDetailsActivity$b;", "detailsContext", "", "hideRelatedLocationArea", "", "locationSource", "", "facilityName", "", "backNavigationIdentifiers", "Lcom/disney/wdpro/facilityui/fragments/detail/b;", "expeditedAccessDataModel", "Lo80/a;", "forecastedWaitTimeItemsList", "entitlementId", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "hideCtas", "o0", "(Lcom/disney/wdpro/facilityui/fragments/detail/p;Lcom/disney/wdpro/facilityui/activities/FinderDetailsActivity$b;ZILjava/lang/String;Ljava/util/List;Lcom/disney/wdpro/facilityui/fragments/detail/b;Ljava/util/List;Ljava/lang/String;Ljava/util/ArrayList;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "p0", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Lcom/disney/wdpro/facilityui/event/i;", "waitTimesEvent", "l0", "(Lcom/disney/wdpro/facilityui/event/i;)V", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "facets", "i0", "(Ljava/util/List;)V", "Lcom/disney/wdpro/facilityui/event/g;", "schedulesEvent", "k0", "(Lcom/disney/wdpro/facilityui/event/g;)V", "recyclerViewType", "f0", "(I)Lcom/disney/wdpro/commons/adapter/g;", "Lgp/x;", "characters", "n0", "Lxo/a;", "ctaContent", "j0", "(Lxo/a;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/facilityui/manager/m;", "facilityTypeContainer", "Lcom/disney/wdpro/facilityui/manager/m;", "d0", "()Lcom/disney/wdpro/facilityui/manager/m;", "setFacilityTypeContainer", "(Lcom/disney/wdpro/facilityui/manager/m;)V", "Lcom/disney/wdpro/facilityui/manager/k;", "facetCategoryConfig", "Lcom/disney/wdpro/facilityui/manager/k;", "b0", "()Lcom/disney/wdpro/facilityui/manager/k;", "setFacetCategoryConfig", "(Lcom/disney/wdpro/facilityui/manager/k;)V", "Lcom/disney/wdpro/facilityui/business/u;", "facilityLocationRule", "Lcom/disney/wdpro/facilityui/business/u;", "c0", "()Lcom/disney/wdpro/facilityui/business/u;", "setFacilityLocationRule", "(Lcom/disney/wdpro/facilityui/business/u;)V", "Lcom/disney/wdpro/facilityui/fragments/detail/config/x1;", "finderDetailConfiguration", "Lcom/disney/wdpro/facilityui/fragments/detail/config/x1;", "e0", "()Lcom/disney/wdpro/facilityui/fragments/detail/config/x1;", "setFinderDetailConfiguration", "(Lcom/disney/wdpro/facilityui/fragments/detail/config/x1;)V", "Lcom/disney/wdpro/facilityui/util/l0;", "schedulesFilter", "Lcom/disney/wdpro/facilityui/util/l0;", "g0", "()Lcom/disney/wdpro/facilityui/util/l0;", "setSchedulesFilter", "(Lcom/disney/wdpro/facilityui/util/l0;)V", "Lcom/disney/wdpro/facilityui/business/v;", "facilityStatusRule", "Lcom/disney/wdpro/facilityui/business/v;", "getFacilityStatusRule", "()Lcom/disney/wdpro/facilityui/business/v;", "setFacilityStatusRule", "(Lcom/disney/wdpro/facilityui/business/v;)V", "Lcom/disney/wdpro/facilityui/fragments/detail/q;", "finderDetailViewModel", "Lcom/disney/wdpro/facilityui/fragments/detail/q;", "isFoundation", "Z", "", "h0", "()Ljava/util/Map;", "trackableAttributes", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFinderDetailAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FinderDetailAdapter.kt\ncom/disney/wdpro/facilityui/fragments/detail/FinderDetailAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,244:1\n812#2,12:245\n1915#2,2:257\n1#3:259\n*S KotlinDebug\n*F\n+ 1 FinderDetailAdapter.kt\ncom/disney/wdpro/facilityui/fragments/detail/FinderDetailAdapter\n*L\n156#1:245,12\n156#1:257,2\n*E\n"})
public final class c extends com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g> {

    @Inject
    public com.disney.wdpro.facilityui.manager.k facetCategoryConfig;

    @Inject
    public u facilityLocationRule;

    @Inject
    public v facilityStatusRule;

    @Inject
    public com.disney.wdpro.facilityui.manager.m facilityTypeContainer;

    @Inject
    public x1 finderDetailConfiguration;

    @Nullable
    private q finderDetailViewModel;
    private boolean isFoundation;

    @Inject
    public l0 schedulesFilter;

    @Inject
    public x time;

    public c(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "context");
        Object applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.facilityui.FacilityUIComponentProvider");
        ((com.disney.wdpro.facilityui.b) applicationContext).q().f(this);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = new m1(0, 1, (DefaultConstructorMarker) null);
        this.isFoundation = true;
        if (activity instanceof com.disney.wdpro.support.activities.f) {
            this.isFoundation = ((com.disney.wdpro.support.activities.f) activity).getType() == com.disney.wdpro.aligator.d.FOUNDATION;
        } else if (activity instanceof com.disney.wdpro.support.activities.l) {
            this.isFoundation = false;
        }
    }

    private final void m0() {
        q qVar = this.finderDetailViewModel;
        if (qVar != null) {
            ((com.disney.wdpro.commons.adapter.e) this).items.clear();
            LinkedHashMap<com.disney.wdpro.commons.adapter.g, com.disney.wdpro.commons.adapter.c> linkedHashMapA = e0().a(qVar);
            Intrinsics.checkNotNullExpressionValue(linkedHashMapA, "sectionsAdapterForFinderItem(...)");
            for (Map.Entry<com.disney.wdpro.commons.adapter.g, com.disney.wdpro.commons.adapter.c> entry : linkedHashMapA.entrySet()) {
                com.disney.wdpro.commons.adapter.g key = entry.getKey();
                ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(key.getViewType(), entry.getValue());
            }
            ((com.disney.wdpro.commons.adapter.e) this).items.addAll(linkedHashMapA.keySet());
            notifyDataSetChanged();
        }
    }

    private final void q0() {
        List<Schedule> list;
        List<Schedule> list2;
        com.disney.wdpro.commons.adapter.g gVarF0 = f0(25010);
        com.disney.wdpro.commons.adapter.g gVarF1 = f0(25003);
        q qVar = this.finderDetailViewModel;
        List<Schedule> listW = qVar != null ? qVar.w() : null;
        q qVar2 = this.finderDetailViewModel;
        List<Schedule> listV = qVar2 != null ? qVar2.v(Schedule.ScheduleType.REFURBISHMENT, Schedule.ScheduleType.CLOSED) : null;
        if (gVarF0 != null && ((list = listW) == null || list.isEmpty() || ((list2 = listV) != null && !list2.isEmpty()))) {
            removeViewTypeAndNotify(gVarF0);
        }
        if (gVarF1 != null) {
            notifySectionChanged(gVarF1);
        }
        if (gVarF0 != null) {
            notifySectionChanged(gVarF0);
        }
    }

    @NotNull
    public final com.disney.wdpro.facilityui.manager.k b0() {
        com.disney.wdpro.facilityui.manager.k kVar = this.facetCategoryConfig;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facetCategoryConfig");
        return null;
    }

    @NotNull
    public final u c0() {
        u uVar = this.facilityLocationRule;
        if (uVar != null) {
            return uVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityLocationRule");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.facilityui.manager.m d0() {
        com.disney.wdpro.facilityui.manager.m mVar = this.facilityTypeContainer;
        if (mVar != null) {
            return mVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityTypeContainer");
        return null;
    }

    @NotNull
    public final x1 e0() {
        x1 x1Var = this.finderDetailConfiguration;
        if (x1Var != null) {
            return x1Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("finderDetailConfiguration");
        return null;
    }

    @Nullable
    public final com.disney.wdpro.commons.adapter.g f0(int recyclerViewType) {
        List<com.disney.wdpro.commons.adapter.g> list = ((com.disney.wdpro.commons.adapter.e) this).items;
        if (list == null) {
            return null;
        }
        for (com.disney.wdpro.commons.adapter.g gVar : list) {
            if (gVar.getViewType() == recyclerViewType) {
                return gVar;
            }
        }
        return null;
    }

    @NotNull
    public final l0 g0() {
        l0 l0Var = this.schedulesFilter;
        if (l0Var != null) {
            return l0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("schedulesFilter");
        return null;
    }

    @NotNull
    public final x getTime() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @Nullable
    public final Map<String, String> h0() {
        q qVar = this.finderDetailViewModel;
        if (qVar != null) {
            return qVar.C();
        }
        return null;
    }

    public final void i0(@Nullable List<FacilityFacet> facets) {
        q qVar = this.finderDetailViewModel;
        if (qVar != null) {
            qVar.N(facets);
        }
        m0();
    }

    public final void j0(@Nullable FacilityCtaData ctaContent) {
        q qVar = this.finderDetailViewModel;
        if (qVar != null) {
            qVar.O(ctaContent);
        }
        m0();
    }

    public final void k0(@Nullable com.disney.wdpro.facilityui.event.g schedulesEvent) {
        q qVar = this.finderDetailViewModel;
        if (qVar != null) {
            qVar.P(schedulesEvent);
        }
        q0();
    }

    public final void l0(@Nullable com.disney.wdpro.facilityui.event.i waitTimesEvent) {
        q qVar = this.finderDetailViewModel;
        if (qVar != null) {
            qVar.Q(waitTimesEvent);
        }
        q0();
    }

    public final void n0(@Nullable List<? extends gp.x> characters) {
        q qVar = this.finderDetailViewModel;
        if (qVar != null) {
            qVar.M(characters);
        }
        m0();
    }

    public final void o0(@Nullable p finderDetailModel, @Nullable FinderDetailsActivity.b detailsContext, boolean hideRelatedLocationArea, int locationSource, @Nullable String facilityName, @Nullable List<String> backNavigationIdentifiers, @Nullable ExpeditedAccessDataModel expeditedAccessDataModel, @Nullable List<o80.a> forecastedWaitTimeItemsList, @Nullable String entitlementId, @Nullable ArrayList<String> hideCtas) {
        this.finderDetailViewModel = new q(finderDetailModel, getTime(), g0(), d0(), b0(), c0(), detailsContext, hideRelatedLocationArea, locationSource, facilityName, backNavigationIdentifiers, this.isFoundation, expeditedAccessDataModel, forecastedWaitTimeItemsList, entitlementId, hideCtas);
        m0();
    }

    public final void p0(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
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
            RecyclerView.g0 childViewHolder = recyclerView.getChildViewHolder(recyclerView.getChildAt(i));
            if (childViewHolder instanceof q0.b) {
                try {
                    ((q0.b) childViewHolder).facilityAnimatedImageView.H();
                } catch (IllegalStateException unused) {
                }
            }
        }
    }
}
