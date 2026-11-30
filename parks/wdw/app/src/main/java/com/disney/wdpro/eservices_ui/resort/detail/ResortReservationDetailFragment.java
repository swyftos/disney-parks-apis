package com.disney.wdpro.eservices_ui.resort.detail;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.r;
import androidx.lifecycle.e0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.checkout.ui.CheckoutDelegateAdapter;
import com.disney.wdpro.eservices_ui.commons.dto.RoomDetails;
import com.disney.wdpro.eservices_ui.databinding.FragmentReservationDetailBinding;
import com.disney.wdpro.eservices_ui.resort.component.ResortUIComponentProvider;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.SelfEncodeEligibleResponse;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.adapters.ResortSelfEncodeBannerAdapter;
import com.disney.wdpro.eservices_ui.resort.ui.activities.ResortReservationDetailsActivity;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.DirectToRoomAdapter;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.ResortDetailsAdapter;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.ViewMyPlansAdapter;
import com.disney.wdpro.facilityui.fragments.detail.split.SplitLinearLayoutManager;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 j2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001jB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ5\u0010\u0018\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J5\u0010\u001b\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u0019\u0010\u001e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010\u0005J\u0019\u0010!\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u0005J\u0019\u0010&\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010\u0005J\u0017\u0010+\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010\u0005J\u0017\u00100\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J-\u00109\u001a\u0004\u0018\u0001082\u0006\u00103\u001a\u0002022\b\u00105\u001a\u0004\u0018\u0001042\b\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u00062\u0006\u0010;\u001a\u000206H\u0016¢\u0006\u0004\b<\u0010=J\u0019\u0010>\u001a\u00020\u00062\b\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b>\u0010=J!\u0010@\u001a\u00020\u00062\u0006\u0010?\u001a\u0002082\b\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0006H\u0016¢\u0006\u0004\bB\u0010\u0005J\u000f\u0010C\u001a\u00020\u0006H\u0016¢\u0006\u0004\bC\u0010\u0005J\u000f\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0006H\u0016¢\u0006\u0004\bG\u0010\u0005J\r\u0010I\u001a\u00020H¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0006H\u0016¢\u0006\u0004\bK\u0010\u0005J\u000f\u0010L\u001a\u00020\u0006H\u0016¢\u0006\u0004\bL\u0010\u0005R\"\u0010N\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u0018\u0010U\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010X\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010[\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010]R\u0018\u0010_\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010b\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010e\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010g\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010i\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010h¨\u0006k"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortReservationDetailFragment;", "Lcom/disney/wdpro/eservices_ui/resort/detail/TabFragment;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/ui/CheckoutDelegateAdapter$CheckOutFragmentListener;", "<init>", "()V", "", "loadObservers", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationEvents;", "events", "handleEvents", "(Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationEvents;)V", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates;", "state", "handleStates", "(Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates;)V", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "resortReservationModel", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeEligibleResponse;", "selfEncodeModel", "", "selfEncodeBannerEnabled", "Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;", "roomDetails", "createAdapter", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeEligibleResponse;ZLcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;)V", "selfEncodeBannerContent", "showReservation", "selfEncodeCancelButtonListener", "Landroid/os/Parcelable;", "restoreLayoutManagerInstanceState", "(Landroid/os/Parcelable;)V", "showMap", "onRoomDetailsReceived", "(Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;)V", "showEmptyRoomCell", "notifyWelcomeMomentEnabled", "notifyDtrError", "notifyDtrReloadSuccess", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;)V", "onRetryShowRoomNumber", "Landroidx/lifecycle/u1$c;", "factory", "getOrCreateViewModel", "(Landroidx/lifecycle/u1$c;)Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel;", "injectThis", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "outState", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "onViewStateRestored", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onResume", "", "getAnalyticsPageName", "()Ljava/lang/String;", "onTabSelected", "", "getLocationOnScreen", "()[I", "onUpdateCheckoutClicked", "onCheckoutViewCompleted", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/eservices_ui/databinding/FragmentReservationDetailBinding;", "binding", "Lcom/disney/wdpro/eservices_ui/databinding/FragmentReservationDetailBinding;", "Lcom/disney/wdpro/facilityui/fragments/detail/split/SplitLinearLayoutManager;", "splitLinearLayoutManager", "Lcom/disney/wdpro/facilityui/fragments/detail/split/SplitLinearLayoutManager;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortDetailsAdapter;", "adapter", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortDetailsAdapter;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter$DirectToRoomDeepLinkListener;", "directToRoomDeepLinkListener", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter$DirectToRoomDeepLinkListener;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/adapters/ResortSelfEncodeBannerAdapter$ResortSelfEncodeBannerListener;", "selfEncodeBannerListener", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/adapters/ResortSelfEncodeBannerAdapter$ResortSelfEncodeBannerListener;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ViewMyPlansAdapter$ViewMyPlansDeepLinkListener;", "viewMyPlansDeepLinkListener", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ViewMyPlansAdapter$ViewMyPlansDeepLinkListener;", "updateCheckoutClicked", "Z", "goesToBackground", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResortReservationDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortReservationDetailFragment.kt\ncom/disney/wdpro/eservices_ui/resort/detail/ResortReservationDetailFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,340:1\n1878#2,3:341\n*S KotlinDebug\n*F\n+ 1 ResortReservationDetailFragment.kt\ncom/disney/wdpro/eservices_ui/resort/detail/ResortReservationDetailFragment\n*L\n221#1:341,3\n*E\n"})
public final class ResortReservationDetailFragment extends TabFragment<ResortDetailViewModel> implements CheckoutDelegateAdapter.CheckOutFragmentListener {
    public static final int ADAPTER_INDEX = 2;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private ResortDetailsAdapter adapter;

    @Nullable
    private FragmentReservationDetailBinding binding;

    @Nullable
    private DirectToRoomAdapter.DirectToRoomDeepLinkListener directToRoomDeepLinkListener;
    private boolean goesToBackground;

    @Nullable
    private ResortReservationModel resortReservationModel;

    @Nullable
    private ResortSelfEncodeBannerAdapter.ResortSelfEncodeBannerListener selfEncodeBannerListener;

    @Nullable
    private SplitLinearLayoutManager splitLinearLayoutManager;

    @Inject
    public x time;
    private boolean updateCheckoutClicked;

    @Nullable
    private ViewMyPlansAdapter.ViewMyPlansDeepLinkListener viewMyPlansDeepLinkListener;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortReservationDetailFragment$Companion;", "", "<init>", "()V", "ADAPTER_INDEX", "", "newInstance", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortReservationDetailFragment;", "resortReservationModel", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final ResortReservationDetailFragment newInstance(@Nullable ResortReservationModel resortReservationModel) {
            ResortReservationDetailFragment resortReservationDetailFragment = new ResortReservationDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(ResortReservationDetailsActivity.RESERVATION_DETAIL_PARAM, resortReservationModel);
            resortReservationDetailFragment.setArguments(bundle);
            return resortReservationDetailFragment;
        }

        private Companion() {
        }
    }

    private final void createAdapter(ResortReservationModel resortReservationModel, SelfEncodeEligibleResponse selfEncodeModel, boolean selfEncodeBannerEnabled, RoomDetails roomDetails) {
        ResortDetailsAdapter resortDetailsAdapter;
        LinearLayout linearLayout;
        Object next;
        r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        ResortDetailsAdapter resortDetailsAdapter2 = new ResortDetailsAdapter(rVarRequireActivity, resortReservationModel, selfEncodeModel, selfEncodeBannerEnabled);
        this.adapter = resortDetailsAdapter2;
        resortDetailsAdapter2.setListeners((ResortDetailViewModel) getViewModel(), this.directToRoomDeepLinkListener, this.viewMyPlansDeepLinkListener, (DirectToRoomAdapter.WelcomeMomentListener) getViewModel(), this, this.selfEncodeBannerListener);
        FragmentReservationDetailBinding fragmentReservationDetailBinding = this.binding;
        if (fragmentReservationDetailBinding != null && (linearLayout = fragmentReservationDetailBinding.facilityLinear) != null) {
            linearLayout.removeAllViews();
            ResortDetailsAdapter resortDetailsAdapter3 = this.adapter;
            if (resortDetailsAdapter3 != null) {
                List items = resortDetailsAdapter3.getItems();
                Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
                Iterator it = items.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((com.disney.wdpro.commons.adapter.g) next).getViewType() != 26010);
                int i = (next == null && (resortReservationModel == null || !resortReservationModel.isDTREnable())) ? 0 : 1;
                List items2 = resortDetailsAdapter3.getItems();
                Intrinsics.checkNotNullExpressionValue(items2, "getItems(...)");
                int i2 = 0;
                for (Object obj : items2) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    CheckoutDelegateAdapter.CheckoutViewHolder checkoutViewHolderOnCreateViewHolder = resortDetailsAdapter3.onCreateViewHolder(linearLayout, ((com.disney.wdpro.commons.adapter.g) obj).getViewType());
                    resortDetailsAdapter3.onBindViewHolder(checkoutViewHolderOnCreateViewHolder, i2);
                    linearLayout.addView(((RecyclerView.g0) checkoutViewHolderOnCreateViewHolder).itemView);
                    if (checkoutViewHolderOnCreateViewHolder instanceof CheckoutDelegateAdapter.CheckoutViewHolder) {
                        checkoutViewHolderOnCreateViewHolder.setCheckoutInfo("reservationDetails", Boolean.valueOf(resortReservationModel != null ? resortReservationModel.isDTREnable() : false));
                    }
                    if (i2 > i && i2 < resortDetailsAdapter3.getItems().size() - 1) {
                        View view = new View(getContext());
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) getResources().getDimension(R.dimen.divider_height));
                        view.setBackgroundResource(R.drawable.horizontal_divider);
                        linearLayout.addView(view, layoutParams);
                    }
                    i2 = i3;
                }
            }
        }
        if (roomDetails == null || (resortDetailsAdapter = this.adapter) == null) {
            return;
        }
        resortDetailsAdapter.onRoomDetailsReceived(roomDetails);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleEvents(ResortDetailViewModel.ReservationEvents events) throws NoWhenBranchMatchedException {
        if (!(events instanceof ResortDetailViewModel.ReservationEvents.OnRetryShowRoomNumber)) {
            throw new NoWhenBranchMatchedException();
        }
        onRetryShowRoomNumber();
    }

    private final void handleStates(ResortDetailViewModel.ReservationStates state) {
        if (state instanceof ResortDetailViewModel.ReservationStates.LoadedState) {
            ResortDetailViewModel.ReservationStates.LoadedState loadedState = (ResortDetailViewModel.ReservationStates.LoadedState) state;
            showReservation(loadedState.getResortReservationModel(), loadedState.getSelfEncodeModel(), loadedState.getSelfEncodeBannerEnabled(), ((ResortDetailViewModel) getViewModel()).getRoomDetails());
            return;
        }
        if (state instanceof ResortDetailViewModel.ReservationStates.OnViewStateRestore) {
            restoreLayoutManagerInstanceState(((ResortDetailViewModel.ReservationStates.OnViewStateRestore) state).getParcelable());
            return;
        }
        if (state instanceof ResortDetailViewModel.ReservationStates.OnNotifyWelcomeMoment) {
            notifyWelcomeMomentEnabled();
            return;
        }
        if (state instanceof ResortDetailViewModel.ReservationStates.OnShowEmptyRoomCell) {
            showEmptyRoomCell();
            return;
        }
        if (state instanceof ResortDetailViewModel.ReservationStates.OnRoomDetailsReceived) {
            ResortDetailViewModel.ReservationStates.OnRoomDetailsReceived onRoomDetailsReceived = (ResortDetailViewModel.ReservationStates.OnRoomDetailsReceived) state;
            ((ResortDetailViewModel) getViewModel()).setRoomDetails(onRoomDetailsReceived.getRoomDetails());
            onRoomDetailsReceived(onRoomDetailsReceived.getRoomDetails());
            ResortDetailsAdapter resortDetailsAdapter = this.adapter;
            if (resortDetailsAdapter != null) {
                resortDetailsAdapter.onRestartAnimation();
                return;
            }
            return;
        }
        if (state instanceof ResortDetailViewModel.ReservationStates.OnShowMapView) {
            showMap();
        } else if (state instanceof ResortDetailViewModel.ReservationStates.OnDtrError) {
            notifyDtrError();
        } else if (state instanceof ResortDetailViewModel.ReservationStates.OnDtrReloadSuccess) {
            notifyDtrReloadSuccess(((ResortDetailViewModel.ReservationStates.OnDtrReloadSuccess) state).getResortReservationModel());
        }
    }

    private final void loadObservers() {
        ((ResortDetailViewModel) getViewModel()).getReservationStatesLiveData().removeObservers(getViewLifecycleOwner());
        ((ResortDetailViewModel) getViewModel()).getReservationStatesLiveData().observe(getViewLifecycleOwner(), new ResortReservationDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.detail.g
            public final Object invoke(Object obj) {
                return ResortReservationDetailFragment.loadObservers$lambda$0(this.a, (ResortDetailViewModel.ReservationStates) obj);
            }
        }));
        ((ResortDetailViewModel) getViewModel()).getReservationEventsLiveData().removeObservers(getViewLifecycleOwner());
        com.disney.wdpro.commons.livedata.b<ResortDetailViewModel.ReservationEvents> reservationEventsLiveData = ((ResortDetailViewModel) getViewModel()).getReservationEventsLiveData();
        e0 viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        reservationEventsLiveData.observe(viewLifecycleOwner, new ResortReservationDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.detail.h
            public final Object invoke(Object obj) {
                return ResortReservationDetailFragment.loadObservers$lambda$1(this.a, (ResortDetailViewModel.ReservationEvents) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadObservers$lambda$0(ResortReservationDetailFragment resortReservationDetailFragment, ResortDetailViewModel.ReservationStates reservationStates) {
        resortReservationDetailFragment.handleStates(reservationStates);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit loadObservers$lambda$1(ResortReservationDetailFragment resortReservationDetailFragment, ResortDetailViewModel.ReservationEvents reservationEvents) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(reservationEvents, "it");
        resortReservationDetailFragment.handleEvents(reservationEvents);
        return Unit.INSTANCE;
    }

    @JvmStatic
    @NotNull
    public static final ResortReservationDetailFragment newInstance(@Nullable ResortReservationModel resortReservationModel) {
        return INSTANCE.newInstance(resortReservationModel);
    }

    private final void notifyDtrError() {
        ResortDetailsAdapter resortDetailsAdapter = this.adapter;
        if (resortDetailsAdapter != null) {
            resortDetailsAdapter.onDtrError();
        }
    }

    private final void notifyDtrReloadSuccess(ResortReservationModel resortReservationModel) {
        ResortDetailsAdapter resortDetailsAdapter = this.adapter;
        if (resortDetailsAdapter != null) {
            resortDetailsAdapter.onDtrReloadSuccess(resortReservationModel);
        }
    }

    private final void notifyWelcomeMomentEnabled() {
        ResortDetailsAdapter resortDetailsAdapter = this.adapter;
        if (resortDetailsAdapter != null) {
            resortDetailsAdapter.onWelcomeMomentEnabled();
        }
    }

    private final void onRetryShowRoomNumber() {
        ResortDetailsAdapter resortDetailsAdapter = this.adapter;
        if (resortDetailsAdapter != null) {
            resortDetailsAdapter.onShowRoomRetry();
        }
    }

    private final void onRoomDetailsReceived(RoomDetails roomDetails) {
        ResortDetailsAdapter resortDetailsAdapter = this.adapter;
        if (resortDetailsAdapter != null) {
            resortDetailsAdapter.onRoomDetailsReceived(roomDetails);
        }
    }

    private final void restoreLayoutManagerInstanceState(Parcelable state) {
        SplitLinearLayoutManager splitLinearLayoutManager = this.splitLinearLayoutManager;
        if (splitLinearLayoutManager != null) {
            splitLinearLayoutManager.onRestoreInstanceState(state);
        }
    }

    private final void selfEncodeCancelButtonListener() {
        View viewFindViewById;
        FragmentReservationDetailBinding fragmentReservationDetailBinding = this.binding;
        if (fragmentReservationDetailBinding == null || (viewFindViewById = fragmentReservationDetailBinding.facilityLinear.findViewById(R.id.banner_close_image)) == null) {
            return;
        }
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.detail.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ResortReservationDetailFragment.selfEncodeCancelButtonListener$lambda$0$0$0(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void selfEncodeCancelButtonListener$lambda$0$0$0(ResortReservationDetailFragment resortReservationDetailFragment, View view) {
        ResortDetailsAdapter resortDetailsAdapter = resortReservationDetailFragment.adapter;
        if (resortDetailsAdapter != null) {
            ResortReservationModel resortReservationModel = resortReservationDetailFragment.resortReservationModel;
            resortDetailsAdapter.onSelfEncodeBannerDismiss(resortReservationModel != null ? resortReservationModel.getReservation() : null);
        }
    }

    private final void showEmptyRoomCell() {
        ResortDetailsAdapter resortDetailsAdapter = this.adapter;
        if (resortDetailsAdapter != null) {
            resortDetailsAdapter.onRoomDetailsReceived(null);
        }
    }

    private final void showMap() {
        ResortReservationModel resortReservationModel;
        ResortReservationDetailsActivity activity = getActivity();
        ResortReservationDetailsActivity resortReservationDetailsActivity = activity instanceof ResortReservationDetailsActivity ? activity : null;
        if (resortReservationDetailsActivity == null || (resortReservationModel = this.resortReservationModel) == null) {
            return;
        }
        resortReservationDetailsActivity.navigateToMap(resortReservationModel != null ? resortReservationModel.getFinderItem() : null);
    }

    private final void showReservation(ResortReservationModel resortReservationModel, SelfEncodeEligibleResponse selfEncodeBannerContent, boolean selfEncodeBannerEnabled, RoomDetails roomDetails) {
        this.resortReservationModel = resortReservationModel;
        createAdapter(resortReservationModel, selfEncodeBannerContent, selfEncodeBannerEnabled, roomDetails);
        selfEncodeCancelButtonListener();
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final int[] getLocationOnScreen() {
        LinearLayout linearLayout;
        int[] iArr = new int[2];
        FragmentReservationDetailBinding fragmentReservationDetailBinding = this.binding;
        if (fragmentReservationDetailBinding != null && (linearLayout = fragmentReservationDetailBinding.facilityLinear) != null) {
            linearLayout.getLocationOnScreen(iArr);
        }
        return iArr;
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

    public void injectThis() {
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.resort.component.ResortUIComponentProvider");
        ((ResortUIComponentProvider) application).getResortUiComponent().inject(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        try {
            this.directToRoomDeepLinkListener = (DirectToRoomAdapter.DirectToRoomDeepLinkListener) context;
            try {
                this.viewMyPlansDeepLinkListener = (ViewMyPlansAdapter.ViewMyPlansDeepLinkListener) context;
                try {
                    this.selfEncodeBannerListener = (ResortSelfEncodeBannerAdapter.ResortSelfEncodeBannerListener) context;
                } catch (ClassCastException unused) {
                    throw new ClassCastException("Activity must implement ResortSelfEncodeBannerAdapter.ResortSelfEncodeBannerListener interface");
                }
            } catch (ClassCastException unused2) {
                throw new ClassCastException("Activity must implement ViewAllAdapter.ViewAllDeepLinkListener interface");
            }
        } catch (ClassCastException unused3) {
            throw new ClassCastException("Activity must implement DirectToRoomAdapter.DirectToRoomDeepLinkListener interface");
        }
    }

    public void onCheckoutViewCompleted() {
        androidx.fragment.app.x.a(this, ResortDetailFragment.RESORT_DETAIL, t4.e.a(new Pair[]{TuplesKt.to(ResortDetailFragment.RESORT_DETAIL_SHOW_LOADER, Boolean.FALSE)}));
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super/*androidx.fragment.app.Fragment*/.onCreateView(inflater, container, savedInstanceState);
        FragmentReservationDetailBinding fragmentReservationDetailBindingInflate = FragmentReservationDetailBinding.inflate(inflater, container, false);
        this.binding = fragmentReservationDetailBindingInflate;
        if (fragmentReservationDetailBindingInflate != null) {
            return fragmentReservationDetailBindingInflate.getRoot();
        }
        return null;
    }

    public void onDestroyView() {
        super/*com.disney.wdpro.commons.f*/.onDestroyView();
        ResortDetailsAdapter resortDetailsAdapter = this.adapter;
        if (resortDetailsAdapter != null && resortDetailsAdapter != null) {
            resortDetailsAdapter.cleanListeners();
        }
        this.binding = null;
    }

    public void onResume() {
        ResortDetailsAdapter resortDetailsAdapter;
        super/*com.disney.wdpro.commons.f*/.onResume();
        if (this.goesToBackground && (resortDetailsAdapter = this.adapter) != null) {
            resortDetailsAdapter.onPause();
        }
        this.goesToBackground = true;
        this.updateCheckoutClicked = false;
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super/*com.disney.wdpro.commons.f*/.onSaveInstanceState(outState);
        ((ResortDetailViewModel) getViewModel()).onSaveInstanceState(outState, this.splitLinearLayoutManager);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.detail.TabFragment
    public void onTabSelected() {
        ((ResortDetailViewModel) getViewModel()).onTabSelected();
    }

    public void onUpdateCheckoutClicked() {
        this.goesToBackground = false;
        this.updateCheckoutClicked = true;
        androidx.fragment.app.x.a(this, ResortDetailFragment.RESORT_DETAIL, t4.e.a(new Pair[]{TuplesKt.to(ResortDetailFragment.RESORT_DETAIL_SHOW_LOADER, Boolean.TRUE)}));
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        loadObservers();
    }

    public void onViewStateRestored(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onViewStateRestored(savedInstanceState);
        ((ResortDetailViewModel) getViewModel()).onViewStateRestored(savedInstanceState);
    }

    public final void setTime(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    @NotNull
    /* JADX INFO: renamed from: getOrCreateViewModel, reason: merged with bridge method [inline-methods] */
    public ResortDetailViewModel m328getOrCreateViewModel(@NotNull u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (ResortDetailViewModel) v1.f(requireActivity(), factory).a(ResortDetailViewModel.class);
    }
}
