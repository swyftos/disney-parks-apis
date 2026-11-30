package com.disney.wdpro.eservices_ui.resort.ui.adapters;

import android.app.Activity;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.commons.checkout.ui.CheckoutAdapterViewModel;
import com.disney.wdpro.eservices_ui.commons.checkout.ui.CheckoutDelegateAdapter;
import com.disney.wdpro.eservices_ui.commons.dto.RoomDetails;
import com.disney.wdpro.eservices_ui.resort.component.ResortUIComponentProvider;
import com.disney.wdpro.eservices_ui.resort.config.ResortDetailConfig;
import com.disney.wdpro.eservices_ui.resort.config.ResortSection;
import com.disney.wdpro.eservices_ui.resort.detail.ResortDetailViewModel;
import com.disney.wdpro.eservices_ui.resort.domain.TravelPartyMember;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.eservices_ui.resort.mvp.presenter.DirectToRoomAdapterPresenter;
import com.disney.wdpro.eservices_ui.resort.mvp.presenter.ReservationSelfEncodeBannerPresenter;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.SelfEncodeEligibleResponse;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.adapters.ResortSelfEncodeBannerAdapter;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.adapters.SelfEncodeBannerItem;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.models.DirectToRoomItem;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.models.ResortOlciItem;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.models.TravelPartyItem;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.models.ViewMyPlansItem;
import com.disney.wdpro.service.model.resort.ResortItem;
import gp.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 a2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001aB+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ;\u0010\u0010\u001a.\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000e0\rj\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000e`\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000e2\u0006\u0010\u0018\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000e2\u0006\u0010\u0018\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010'\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u001bH\u0002¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020 2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020 ¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020 ¢\u0006\u0004\b7\u00106J\u0017\u0010:\u001a\u00020 2\b\u00109\u001a\u0004\u0018\u000108¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020 ¢\u0006\u0004\b<\u00106J\r\u0010=\u001a\u00020 ¢\u0006\u0004\b=\u00106J\u0017\u0010>\u001a\u00020 2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020 ¢\u0006\u0004\b@\u00106J\u0017\u0010C\u001a\u00020 2\b\u0010B\u001a\u0004\u0018\u00010A¢\u0006\u0004\bC\u0010DJC\u0010M\u001a\u00020 2\u0006\u0010F\u001a\u00020E2\b\u0010G\u001a\u0004\u0018\u00010#2\b\u0010H\u001a\u0004\u0018\u00010)2\u0006\u0010I\u001a\u00020&2\u0006\u0010K\u001a\u00020J2\b\u0010L\u001a\u0004\u0018\u00010,¢\u0006\u0004\bM\u0010NJ\r\u0010O\u001a\u00020 ¢\u0006\u0004\bO\u00106R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010PR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010QR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010RR\"\u0010T\u001a\u00020S8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010[\u001a\u00020Z8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`¨\u0006b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortDetailsAdapter;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "Landroid/app/Activity;", "context", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "resortReservationModel", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeEligibleResponse;", "selfEncodeModel", "", "selfEncodeBannerEnabled", "<init>", "(Landroid/app/Activity;Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeEligibleResponse;Z)V", "Ljava/util/LinkedHashMap;", "Lcom/disney/wdpro/commons/adapter/c;", "Lkotlin/collections/LinkedHashMap;", "sectionsAdapterForFinderItem", "()Ljava/util/LinkedHashMap;", "isSelfEncodeEnabled", "()Z", "", "sections", "configAdapterList", "(Ljava/util/List;)Ljava/util/List;", "value", "addNotFacilityDelegateType", "(Lcom/disney/wdpro/commons/adapter/g;)Lcom/disney/wdpro/commons/adapter/c;", "", "getDelegateAdapter", "(I)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortRoomNumberAdapter$ResortRoomNumberListener;", "listener", "", "setRoomNumberAdapterListener", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortRoomNumberAdapter$ResortRoomNumberListener;)V", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter$DirectToRoomDeepLinkListener;", "setDirectToRoomAdapterDeepLinkListener", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter$DirectToRoomDeepLinkListener;)V", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter$WelcomeMomentListener;", "setDirectToRoomAdapterListener", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter$WelcomeMomentListener;)V", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ViewMyPlansAdapter$ViewMyPlansDeepLinkListener;", "setViewAllDeepLinkListener", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ViewMyPlansAdapter$ViewMyPlansDeepLinkListener;)V", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/adapters/ResortSelfEncodeBannerAdapter$ResortSelfEncodeBannerListener;", "setSelfEncodeBannerListener", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/adapters/ResortSelfEncodeBannerAdapter$ResortSelfEncodeBannerListener;)V", "getSectionPos", "()I", "Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "onViewAttachedToWindow", "(Landroidx/recyclerview/widget/RecyclerView$g0;)V", "onRestartAnimation", "()V", "onPause", "Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;", "roomDetails", "onRoomDetailsReceived", "(Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;)V", "onWelcomeMomentEnabled", "onDtrError", "onDtrReloadSuccess", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;)V", "onShowRoomRetry", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "onSelfEncodeBannerDismiss", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)V", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel;", "viewModel", "directToRoomDeepLinkListener", "viewMyPlansDeepLinkListener", "welcomeMomentListener", "Lcom/disney/wdpro/eservices_ui/commons/checkout/ui/CheckoutDelegateAdapter$CheckOutFragmentListener;", "checkOutFragmentListener", "selfEncodeBannerListener", "setListeners", "(Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel;Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter$DirectToRoomDeepLinkListener;Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ViewMyPlansAdapter$ViewMyPlansDeepLinkListener;Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter$WelcomeMomentListener;Lcom/disney/wdpro/eservices_ui/commons/checkout/ui/CheckoutDelegateAdapter$CheckOutFragmentListener;Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/adapters/ResortSelfEncodeBannerAdapter$ResortSelfEncodeBannerListener;)V", "cleanListeners", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeEligibleResponse;", "Z", "Lgp/l;", "facilityDetailScreenConfigsWrapper", "Lgp/l;", "getFacilityDetailScreenConfigsWrapper", "()Lgp/l;", "setFacilityDetailScreenConfigsWrapper", "(Lgp/l;)V", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter;", "directToRoomAdapter", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter;", "getDirectToRoomAdapter", "()Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter;", "setDirectToRoomAdapter", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter;)V", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResortDetailsAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortDetailsAdapter.kt\ncom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortDetailsAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,254:1\n774#2:255\n865#2,2:256\n*S KotlinDebug\n*F\n+ 1 ResortDetailsAdapter.kt\ncom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortDetailsAdapter\n*L\n101#1:255\n101#1:256,2\n*E\n"})
public final class ResortDetailsAdapter extends com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g> {

    @NotNull
    private static final String BANNER_STATUS_SHOW = "SHOW";

    @Inject
    public DirectToRoomAdapter directToRoomAdapter;

    @Inject
    public l facilityDetailScreenConfigsWrapper;

    @Nullable
    private final ResortReservationModel resortReservationModel;
    private final boolean selfEncodeBannerEnabled;

    @Nullable
    private final SelfEncodeEligibleResponse selfEncodeModel;

    public ResortDetailsAdapter(@NotNull Activity activity, @Nullable ResortReservationModel resortReservationModel, @Nullable SelfEncodeEligibleResponse selfEncodeEligibleResponse, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "context");
        this.resortReservationModel = resortReservationModel;
        this.selfEncodeModel = selfEncodeEligibleResponse;
        this.selfEncodeBannerEnabled = z;
        Object applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.resort.component.ResortUIComponentProvider");
        ((ResortUIComponentProvider) applicationContext).getResortUiComponent().inject(this);
        LinkedHashMap<com.disney.wdpro.commons.adapter.g, com.disney.wdpro.commons.adapter.c<?, ?>> linkedHashMapSectionsAdapterForFinderItem = sectionsAdapterForFinderItem();
        for (Map.Entry<com.disney.wdpro.commons.adapter.g, com.disney.wdpro.commons.adapter.c<?, ?>> entry : linkedHashMapSectionsAdapterForFinderItem.entrySet()) {
            Intrinsics.checkNotNullExpressionValue(entry, "next(...)");
            Map.Entry<com.disney.wdpro.commons.adapter.g, com.disney.wdpro.commons.adapter.c<?, ?>> entry2 = entry;
            ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(entry2.getKey().getViewType(), entry2.getValue());
        }
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        Set<com.disney.wdpro.commons.adapter.g> setKeySet = linkedHashMapSectionsAdapterForFinderItem.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        list.addAll(setKeySet);
    }

    private final com.disney.wdpro.commons.adapter.c<?, ?> addNotFacilityDelegateType(com.disney.wdpro.commons.adapter.g value) {
        if (26004 == value.getViewType()) {
            return getDirectToRoomAdapter();
        }
        throw new IllegalStateException("Delegate adapter value type was not found for instantiation" + value.getViewType());
    }

    private final List<com.disney.wdpro.commons.adapter.g> configAdapterList(List<? extends com.disney.wdpro.commons.adapter.g> sections) {
        List<TravelPartyMember> list;
        ResortReservationModel resortReservationModel;
        ResortReservationModel resortReservationModel2;
        Map<Integer, List<TravelPartyMember>> partyMembers;
        ArrayList arrayList = new ArrayList();
        for (Object obj : sections) {
            com.disney.wdpro.commons.adapter.g gVar = (com.disney.wdpro.commons.adapter.g) obj;
            ResortReservationModel resortReservationModel3 = this.resortReservationModel;
            boolean z = false;
            boolean z2 = resortReservationModel3 != null && resortReservationModel3.getIsDTRToggleON() && this.resortReservationModel.isDTREnable();
            Map<Integer, List<TravelPartyMember>> map = new HashMap<>();
            ResortReservationModel resortReservationModel4 = this.resortReservationModel;
            if (resortReservationModel4 != null && (partyMembers = resortReservationModel4.getPartyMembers()) != null) {
                map = partyMembers;
            }
            boolean zIsSelfEncodeEnabled = isSelfEncodeEnabled();
            if (gVar instanceof SelfEncodeBannerItem) {
                z = zIsSelfEncodeEnabled;
            } else if (gVar instanceof DirectToRoomItem) {
                z = z2;
            } else if (!(gVar instanceof ResortOlciItem) ? !(gVar instanceof CheckoutAdapterViewModel) ? !(gVar instanceof ViewMyPlansItem) ? !(gVar instanceof TravelPartyItem) || ((list = map.get(0)) != null && !list.isEmpty()) : (resortReservationModel = this.resortReservationModel) != null && resortReservationModel.getShouldShowViewAll() : (resortReservationModel2 = this.resortReservationModel) != null && resortReservationModel2.getIsCheckOutToggleON() : !z2) {
                z = true;
            }
            if (z) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final com.disney.wdpro.commons.adapter.c<?, ?> getDelegateAdapter(int value) {
        Object objE = ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.e(value);
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?, @[FlexibleNullability] com.disney.wdpro.commons.adapter.RecyclerViewType?>");
        return (com.disney.wdpro.commons.adapter.c) objE;
    }

    private final int getSectionPos() {
        int size = ((com.disney.wdpro.commons.adapter.e) this).items.size();
        for (int i = 0; i < size; i++) {
            Object obj = ((com.disney.wdpro.commons.adapter.e) this).items.get(i);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.RecyclerViewType");
            if (((com.disney.wdpro.commons.adapter.g) obj).getViewType() == 26005) {
                return i;
            }
        }
        return -1;
    }

    private final boolean isSelfEncodeEnabled() {
        SelfEncodeEligibleResponse selfEncodeEligibleResponse = this.selfEncodeModel;
        return (selfEncodeEligibleResponse != null ? selfEncodeEligibleResponse.getSelfEncodeBannerContent() : null) != null && this.selfEncodeModel.getSelfEncodeEligible() && Intrinsics.areEqual(this.selfEncodeModel.getSelfEncodeBannerStatus(), BANNER_STATUS_SHOW) && this.selfEncodeBannerEnabled;
    }

    private final LinkedHashMap<com.disney.wdpro.commons.adapter.g, com.disney.wdpro.commons.adapter.c<?, ?>> sectionsAdapterForFinderItem() {
        LinkedHashMap<com.disney.wdpro.commons.adapter.g, com.disney.wdpro.commons.adapter.c<?, ?>> linkedHashMap = new LinkedHashMap<>();
        ResortDetailConfig resortDetailConfig = new ResortDetailConfig();
        ResortReservationModel resortReservationModel = this.resortReservationModel;
        SelfEncodeEligibleResponse selfEncodeEligibleResponse = this.selfEncodeModel;
        for (com.disney.wdpro.commons.adapter.g gVar : configAdapterList(resortDetailConfig.getSections(resortReservationModel, selfEncodeEligibleResponse != null ? selfEncodeEligibleResponse.getSelfEncodeBannerContent() : null))) {
            com.disney.wdpro.commons.adapter.c<?, ?> cVarB = getFacilityDetailScreenConfigsWrapper().b(gVar);
            if (cVarB == null) {
                cVarB = addNotFacilityDelegateType(gVar);
            }
            linkedHashMap.put(gVar, cVarB);
        }
        return linkedHashMap;
    }

    private final void setDirectToRoomAdapterDeepLinkListener(DirectToRoomAdapter.DirectToRoomDeepLinkListener listener) {
        com.disney.wdpro.commons.adapter.c<?, ?> delegateAdapter = getDelegateAdapter(ResortSection.DIRECT_TO_ROOM);
        DirectToRoomAdapter directToRoomAdapter = delegateAdapter instanceof DirectToRoomAdapter ? (DirectToRoomAdapter) delegateAdapter : null;
        if (directToRoomAdapter != null) {
            directToRoomAdapter.setListener(listener);
        }
    }

    private final void setDirectToRoomAdapterListener(DirectToRoomAdapter.WelcomeMomentListener listener) {
        com.disney.wdpro.commons.adapter.c<?, ?> delegateAdapter = getDelegateAdapter(ResortSection.DIRECT_TO_ROOM);
        DirectToRoomAdapter directToRoomAdapter = delegateAdapter instanceof DirectToRoomAdapter ? (DirectToRoomAdapter) delegateAdapter : null;
        if (directToRoomAdapter != null) {
            directToRoomAdapter.setListener(listener);
        }
    }

    private final void setRoomNumberAdapterListener(ResortRoomNumberAdapter.ResortRoomNumberListener listener) {
        com.disney.wdpro.commons.adapter.c<?, ?> delegateAdapter = getDelegateAdapter(ResortSection.RESERVATION_ROOM_NUMBER_SECTION);
        ResortRoomNumberAdapter resortRoomNumberAdapter = delegateAdapter instanceof ResortRoomNumberAdapter ? (ResortRoomNumberAdapter) delegateAdapter : null;
        if (resortRoomNumberAdapter != null) {
            resortRoomNumberAdapter.setListener(listener);
        }
    }

    private final void setSelfEncodeBannerListener(ResortSelfEncodeBannerAdapter.ResortSelfEncodeBannerListener listener) {
        if (isSelfEncodeEnabled()) {
            ResortSelfEncodeBannerAdapter delegateAdapter = getDelegateAdapter(ResortSection.SELF_ENCODE_BANNER_SECTION);
            ResortSelfEncodeBannerAdapter resortSelfEncodeBannerAdapter = delegateAdapter instanceof ResortSelfEncodeBannerAdapter ? delegateAdapter : null;
            if (resortSelfEncodeBannerAdapter != null) {
                resortSelfEncodeBannerAdapter.setListener(listener);
            }
        }
    }

    private final void setViewAllDeepLinkListener(ViewMyPlansAdapter.ViewMyPlansDeepLinkListener listener) {
        com.disney.wdpro.commons.adapter.c<?, ?> delegateAdapter = getDelegateAdapter(ResortSection.VIEW_MY_PLANS_SECTION);
        ViewMyPlansAdapter viewMyPlansAdapter = delegateAdapter instanceof ViewMyPlansAdapter ? (ViewMyPlansAdapter) delegateAdapter : null;
        if (viewMyPlansAdapter != null) {
            viewMyPlansAdapter.setListener(listener);
        }
    }

    public final void cleanListeners() {
        setRoomNumberAdapterListener(null);
        ResortReservationModel resortReservationModel = this.resortReservationModel;
        if (resortReservationModel == null || !resortReservationModel.isDTREnable()) {
            return;
        }
        setDirectToRoomAdapterDeepLinkListener(null);
        setDirectToRoomAdapterListener(null);
    }

    @NotNull
    public final DirectToRoomAdapter getDirectToRoomAdapter() {
        DirectToRoomAdapter directToRoomAdapter = this.directToRoomAdapter;
        if (directToRoomAdapter != null) {
            return directToRoomAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("directToRoomAdapter");
        return null;
    }

    @NotNull
    public final l getFacilityDetailScreenConfigsWrapper() {
        l lVar = this.facilityDetailScreenConfigsWrapper;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityDetailScreenConfigsWrapper");
        return null;
    }

    public final void onDtrError() {
        Object objE = ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.e(ResortSection.DIRECT_TO_ROOM);
        DirectToRoomAdapter directToRoomAdapter = objE instanceof DirectToRoomAdapter ? (DirectToRoomAdapter) objE : null;
        if (directToRoomAdapter != null) {
            directToRoomAdapter.onDtrError();
        }
    }

    public final void onDtrReloadSuccess(@Nullable ResortReservationModel resortReservationModel) {
        Object objE = ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.e(ResortSection.DIRECT_TO_ROOM);
        DirectToRoomAdapter directToRoomAdapter = objE instanceof DirectToRoomAdapter ? (DirectToRoomAdapter) objE : null;
        if (directToRoomAdapter != null) {
            directToRoomAdapter.onDtrReloadSuccess(resortReservationModel);
        }
    }

    public final void onPause() {
        Object objE = ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.e(ResortSection.CHECK_OUT_SECTION);
        CheckoutDelegateAdapter checkoutDelegateAdapter = objE instanceof CheckoutDelegateAdapter ? (CheckoutDelegateAdapter) objE : null;
        if (checkoutDelegateAdapter != null) {
            checkoutDelegateAdapter.onPause();
        }
    }

    public final void onRestartAnimation() {
        DirectToRoomAdapterPresenter presenter;
        Object objE = ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.e(ResortSection.DIRECT_TO_ROOM);
        DirectToRoomAdapter directToRoomAdapter = objE instanceof DirectToRoomAdapter ? (DirectToRoomAdapter) objE : null;
        if (directToRoomAdapter == null || (presenter = directToRoomAdapter.getPresenter()) == null) {
            return;
        }
        presenter.onRestartAnimation();
    }

    public final void onRoomDetailsReceived(@Nullable RoomDetails roomDetails) {
        com.disney.wdpro.commons.adapter.c<?, ?> delegateAdapter = getDelegateAdapter(ResortSection.RESERVATION_ROOM_NUMBER_SECTION);
        ResortRoomNumberAdapter resortRoomNumberAdapter = delegateAdapter instanceof ResortRoomNumberAdapter ? (ResortRoomNumberAdapter) delegateAdapter : null;
        com.disney.wdpro.commons.adapter.c<?, ?> delegateAdapter2 = getDelegateAdapter(ResortSection.TRAVEL_PARTY_SECTION);
        TravelPartyAdapter travelPartyAdapter = delegateAdapter2 instanceof TravelPartyAdapter ? (TravelPartyAdapter) delegateAdapter2 : null;
        if (resortRoomNumberAdapter != null) {
            resortRoomNumberAdapter.updateRoomDetails(roomDetails);
        }
        if (travelPartyAdapter != null) {
            travelPartyAdapter.updateRoomDetails(roomDetails);
            notifyDataSetChanged();
        }
    }

    public final void onSelfEncodeBannerDismiss(@Nullable ResortItem resortItem) {
        ReservationSelfEncodeBannerPresenter presenter;
        Object objE = ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.e(ResortSection.SELF_ENCODE_BANNER_SECTION);
        ResortSelfEncodeBannerAdapter resortSelfEncodeBannerAdapter = objE instanceof ResortSelfEncodeBannerAdapter ? (ResortSelfEncodeBannerAdapter) objE : null;
        if (resortSelfEncodeBannerAdapter == null || (presenter = resortSelfEncodeBannerAdapter.getPresenter()) == null) {
            return;
        }
        presenter.onCancelIconTap(resortItem);
    }

    public final void onShowRoomRetry() {
        com.disney.wdpro.commons.adapter.c<?, ?> delegateAdapter = getDelegateAdapter(ResortSection.RESERVATION_ROOM_NUMBER_SECTION);
        ResortRoomNumberAdapter resortRoomNumberAdapter = delegateAdapter instanceof ResortRoomNumberAdapter ? (ResortRoomNumberAdapter) delegateAdapter : null;
        if (resortRoomNumberAdapter != null) {
            resortRoomNumberAdapter.retryShowRoomNumber();
        }
    }

    public void onViewAttachedToWindow(@NotNull RecyclerView.g0 holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super/*androidx.recyclerview.widget.RecyclerView.h*/.onViewAttachedToWindow(holder);
        if (holder instanceof CheckoutDelegateAdapter.CheckoutViewHolder) {
            CheckoutDelegateAdapter.CheckoutViewHolder checkoutViewHolder = (CheckoutDelegateAdapter.CheckoutViewHolder) holder;
            ResortReservationModel resortReservationModel = this.resortReservationModel;
            checkoutViewHolder.setCheckoutInfo("reservationDetails", Boolean.valueOf(resortReservationModel != null ? resortReservationModel.isDTREnable() : false));
        }
    }

    public final void onWelcomeMomentEnabled() {
        notifyItemChanged(getSectionPos());
    }

    public final void setDirectToRoomAdapter(@NotNull DirectToRoomAdapter directToRoomAdapter) {
        Intrinsics.checkNotNullParameter(directToRoomAdapter, "<set-?>");
        this.directToRoomAdapter = directToRoomAdapter;
    }

    public final void setFacilityDetailScreenConfigsWrapper(@NotNull l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.facilityDetailScreenConfigsWrapper = lVar;
    }

    public final void setListeners(@NotNull ResortDetailViewModel viewModel, @Nullable DirectToRoomAdapter.DirectToRoomDeepLinkListener directToRoomDeepLinkListener, @Nullable ViewMyPlansAdapter.ViewMyPlansDeepLinkListener viewMyPlansDeepLinkListener, @NotNull DirectToRoomAdapter.WelcomeMomentListener welcomeMomentListener, @NotNull CheckoutDelegateAdapter.CheckOutFragmentListener checkOutFragmentListener, @Nullable ResortSelfEncodeBannerAdapter.ResortSelfEncodeBannerListener selfEncodeBannerListener) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(welcomeMomentListener, "welcomeMomentListener");
        Intrinsics.checkNotNullParameter(checkOutFragmentListener, "checkOutFragmentListener");
        setRoomNumberAdapterListener(viewModel);
        setSelfEncodeBannerListener(selfEncodeBannerListener);
        ResortReservationModel resortReservationModel = this.resortReservationModel;
        if (resortReservationModel != null && resortReservationModel.isDTREnable()) {
            setDirectToRoomAdapterDeepLinkListener(directToRoomDeepLinkListener);
            setDirectToRoomAdapterListener(welcomeMomentListener);
        }
        ResortReservationModel resortReservationModel2 = this.resortReservationModel;
        if (resortReservationModel2 != null && resortReservationModel2.getIsCheckOutToggleON()) {
            Object objE = ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.e(ResortSection.CHECK_OUT_SECTION);
            CheckoutDelegateAdapter checkoutDelegateAdapter = objE instanceof CheckoutDelegateAdapter ? (CheckoutDelegateAdapter) objE : null;
            if (checkoutDelegateAdapter != null) {
                checkoutDelegateAdapter.setListener(checkOutFragmentListener);
            }
        }
        ResortReservationModel resortReservationModel3 = this.resortReservationModel;
        if (resortReservationModel3 == null || !resortReservationModel3.getShouldShowViewAll()) {
            return;
        }
        setViewAllDeepLinkListener(viewMyPlansDeepLinkListener);
    }
}
