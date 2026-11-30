package com.disney.wdpro.eservices_ui.olci.ui.adapters.review;

import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.common.AddressAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.common.CreditCardAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.common.PetPolicyAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.common.PinsRecyclerAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.ReviewViewModel;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010'\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b-\u0010.J\u0019\u00100\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b0\u00101J\u0019\u00103\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b3\u00104J\u0019\u00106\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0011H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0011H\u0016¢\u0006\u0004\b:\u00109J\u000f\u0010;\u001a\u00020\u0011H\u0016¢\u0006\u0004\b;\u00109J\u000f\u0010<\u001a\u00020\u0011H\u0016¢\u0006\u0004\b<\u00109J\u000f\u0010=\u001a\u00020\u0011H\u0016¢\u0006\u0004\b=\u00109J\u000f\u0010>\u001a\u00020\u0011H\u0016¢\u0006\u0004\b>\u00109J\u000f\u0010?\u001a\u00020\u0011H\u0016¢\u0006\u0004\b?\u00109J\u0019\u0010B\u001a\u00020\u00112\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bB\u0010CJ\u0019\u0010F\u001a\u00020\u00112\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0011H\u0016¢\u0006\u0004\bH\u00109J\u000f\u0010I\u001a\u00020\u0011H\u0016¢\u0006\u0004\bI\u00109J\u000f\u0010J\u001a\u00020\u0011H\u0016¢\u0006\u0004\bJ\u00109R+\u0010M\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030L0K8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR$\u0010R\u001a\u0004\u0018\u00010Q8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u0014\u0010Y\u001a\u00020X8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bY\u0010Z¨\u0006["}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewDelegateAdapterFactory;", "factory", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewDelegateAdapterFactory;)V", "", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "viewGroup", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "viewHolder", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "holder", "onViewAttachedToWindow", "(Landroidx/recyclerview/widget/RecyclerView$g0;)V", "getItemCount", "()I", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/CreditCardAdapter$CreditCardAdapterListener;", "listener", "setCreditCardAdapterListener", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/CreditCardAdapter$CreditCardAdapterListener;)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewArrivalAdapter$ResortArrivalAdapterListener;", "setResortArrivalAdapterListener", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewArrivalAdapter$ResortArrivalAdapterListener;)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewTermsAdapter$TermsConditionsListener;", "setTermsConditionsListener", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewTermsAdapter$TermsConditionsListener;)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/AddressAdapter$AddressAdapterListener;", "setAddressListener", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/AddressAdapter$AddressAdapterListener;)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/PetPolicyAdapter$PetPolicyAdapterListener;", "setPetPolicyListener", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/PetPolicyAdapter$PetPolicyAdapterListener;)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewNotificationsAdapter$NotificationsListener;", "setNotificationsListener", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewNotificationsAdapter$NotificationsListener;)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewMagicBandsAdapter$EditMagicBandsListener;", "setEditMagicBandsListener", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewMagicBandsAdapter$EditMagicBandsListener;)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewRequestsAdapter$RequestsListener;", "setRequestsListener", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewRequestsAdapter$RequestsListener;)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewServiceYourWayAdapter$ReviewServiceYourWayListener;", "setServiceYourWayListener", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewServiceYourWayAdapter$ReviewServiceYourWayListener;)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/PinsRecyclerAdapter$PinAdapterListener;", "setPinAdapterListener", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/PinsRecyclerAdapter$PinAdapterListener;)V", "requestFocusOnCardView", "()V", "requestFocusOnPinView", "removeRequestsAdapter", "removeArrivalTimeSection", "removePetPolicySection", "removeMBOptSection", "removeSYWSection", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "setFragmentManager", "(Landroidx/fragment/app/FragmentManager;)V", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "paymentFragment", "setPaymentFragment", "(Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;)V", "processCards", "showDpayView", "updateCreditCardNorgi", "", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewDelegateAdapter;", "delegateAdapters", "Ljava/util/Map;", "getDelegateAdapters", "()Ljava/util/Map;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/ReviewViewModel;", "reviewViewModel", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/ReviewViewModel;", "getReviewViewModel", "()Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/ReviewViewModel;", "setReviewViewModel", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/ReviewViewModel;)V", "", "isSYWSectionVisible", "()Z", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReviewAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReviewAdapter.kt\ncom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewAdapter\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n37#2,2:197\n1#3:199\n*S KotlinDebug\n*F\n+ 1 ReviewAdapter.kt\ncom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewAdapter\n*L\n55#1:197,2\n*E\n"})
public class ReviewAdapter extends RecyclerView.h<RecyclerView.g0> {
    public static final int $stable = 8;

    @NotNull
    private final Map<Integer, ReviewDelegateAdapter<?, ?>> delegateAdapters;

    @Nullable
    private ReviewViewModel reviewViewModel;

    @Inject
    public ReviewAdapter(@NotNull ReviewDelegateAdapterFactory reviewDelegateAdapterFactory) {
        Intrinsics.checkNotNullParameter(reviewDelegateAdapterFactory, "factory");
        this.delegateAdapters = new LinkedHashMap();
        for (ReviewDelegateAdapter<?, ?> reviewDelegateAdapter : reviewDelegateAdapterFactory.createReviewDelegateAdapters()) {
            this.delegateAdapters.put(Integer.valueOf(reviewDelegateAdapter.getKey()), reviewDelegateAdapter);
        }
    }

    @NotNull
    public final Map<Integer, ReviewDelegateAdapter<?, ?>> getDelegateAdapters() {
        return this.delegateAdapters;
    }

    public int getItemCount() {
        return this.delegateAdapters.size();
    }

    public int getItemViewType(int position) {
        return ((Integer[]) this.delegateAdapters.keySet().toArray(new Integer[0]))[position].intValue();
    }

    @Nullable
    public ReviewViewModel getReviewViewModel() {
        return this.reviewViewModel;
    }

    public boolean isSYWSectionVisible() {
        return this.delegateAdapters.get(9) != null;
    }

    public void onBindViewHolder(@NotNull RecyclerView.g0 viewHolder, int position) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        ReviewDelegateAdapter<?, ?> reviewDelegateAdapter = this.delegateAdapters.get(Integer.valueOf(getItemViewType(position)));
        if (reviewDelegateAdapter != null) {
            reviewDelegateAdapter.onBindViewHolder(viewHolder, getReviewViewModel());
        }
    }

    @NotNull
    public RecyclerView.g0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int viewType) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        ReviewDelegateAdapter<?, ?> reviewDelegateAdapter = this.delegateAdapters.get(Integer.valueOf(viewType));
        RecyclerView.g0 g0VarOnCreateViewHolder = reviewDelegateAdapter != null ? reviewDelegateAdapter.onCreateViewHolder(viewGroup) : null;
        Intrinsics.checkNotNull(g0VarOnCreateViewHolder);
        return g0VarOnCreateViewHolder;
    }

    public void onViewAttachedToWindow(@NotNull RecyclerView.g0 holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof CreditCardAdapter.CreditCardViewHolder) {
            ((CreditCardAdapter.CreditCardViewHolder) holder).replacePaymentFragment(getReviewViewModel());
        }
    }

    public void processCards() {
        Object obj = this.delegateAdapters.get(3);
        CreditCardAdapter creditCardAdapter = obj instanceof CreditCardAdapter ? (CreditCardAdapter) obj : null;
        if (creditCardAdapter != null) {
            creditCardAdapter.processCards();
        }
    }

    public void removeArrivalTimeSection() {
        this.delegateAdapters.remove(2);
    }

    public void removeMBOptSection() {
        this.delegateAdapters.remove(8);
    }

    public void removePetPolicySection() {
        this.delegateAdapters.remove(10);
    }

    public void removeRequestsAdapter() {
        this.delegateAdapters.remove(5);
    }

    public void removeSYWSection() {
        this.delegateAdapters.remove(9);
    }

    public void requestFocusOnCardView() {
        ReviewDelegateAdapter<?, ?> reviewDelegateAdapter = this.delegateAdapters.get(3);
        ReviewCardAdapter reviewCardAdapter = reviewDelegateAdapter instanceof ReviewCardAdapter ? (ReviewCardAdapter) reviewDelegateAdapter : null;
        if (reviewCardAdapter != null) {
            reviewCardAdapter.requestFocus();
        }
    }

    public void requestFocusOnPinView() {
        ReviewDelegateAdapter<?, ?> reviewDelegateAdapter = this.delegateAdapters.get(4);
        ReviewPinsAdapter reviewPinsAdapter = reviewDelegateAdapter instanceof ReviewPinsAdapter ? (ReviewPinsAdapter) reviewDelegateAdapter : null;
        if (reviewPinsAdapter != null) {
            reviewPinsAdapter.requestFocus();
        }
    }

    public void setAddressListener(@Nullable AddressAdapter.AddressAdapterListener listener) {
        ReviewDelegateAdapter<?, ?> reviewDelegateAdapter = this.delegateAdapters.get(6);
        ReviewAddressAdapter reviewAddressAdapter = reviewDelegateAdapter instanceof ReviewAddressAdapter ? (ReviewAddressAdapter) reviewDelegateAdapter : null;
        if (reviewAddressAdapter != null) {
            reviewAddressAdapter.setListener(listener);
        }
    }

    public void setCreditCardAdapterListener(@Nullable CreditCardAdapter.CreditCardAdapterListener listener) {
        ReviewDelegateAdapter<?, ?> reviewDelegateAdapter = this.delegateAdapters.get(3);
        ReviewCardAdapter reviewCardAdapter = reviewDelegateAdapter instanceof ReviewCardAdapter ? (ReviewCardAdapter) reviewDelegateAdapter : null;
        if (reviewCardAdapter != null) {
            reviewCardAdapter.setCreditCardAdapterListener(listener);
        }
    }

    public void setEditMagicBandsListener(@Nullable ReviewMagicBandsAdapter.EditMagicBandsListener listener) {
        ReviewDelegateAdapter<?, ?> reviewDelegateAdapter = this.delegateAdapters.get(8);
        ReviewMagicBandsAdapter reviewMagicBandsAdapter = reviewDelegateAdapter instanceof ReviewMagicBandsAdapter ? (ReviewMagicBandsAdapter) reviewDelegateAdapter : null;
        if (reviewMagicBandsAdapter != null) {
            reviewMagicBandsAdapter.setEditMagicBandsListener(listener);
        }
    }

    public void setFragmentManager(@Nullable FragmentManager fragmentManager) {
        Object obj = this.delegateAdapters.get(3);
        CreditCardAdapter creditCardAdapter = obj instanceof CreditCardAdapter ? (CreditCardAdapter) obj : null;
        if (fragmentManager == null || creditCardAdapter == null) {
            return;
        }
        creditCardAdapter.setFragmentManager(fragmentManager);
    }

    public void setNotificationsListener(@Nullable ReviewNotificationsAdapter.NotificationsListener listener) {
        ReviewDelegateAdapter<?, ?> reviewDelegateAdapter = this.delegateAdapters.get(1);
        ReviewNotificationsAdapter reviewNotificationsAdapter = reviewDelegateAdapter instanceof ReviewNotificationsAdapter ? (ReviewNotificationsAdapter) reviewDelegateAdapter : null;
        if (reviewNotificationsAdapter != null) {
            reviewNotificationsAdapter.setNotificationsListener(listener);
        }
    }

    public void setPaymentFragment(@Nullable PaymentFragment paymentFragment) {
        Object obj = this.delegateAdapters.get(3);
        CreditCardAdapter creditCardAdapter = obj instanceof CreditCardAdapter ? (CreditCardAdapter) obj : null;
        if (creditCardAdapter != null) {
            creditCardAdapter.setPaymentFragment(paymentFragment);
        }
    }

    public void setPetPolicyListener(@Nullable PetPolicyAdapter.PetPolicyAdapterListener listener) {
        ReviewDelegateAdapter<?, ?> reviewDelegateAdapter = this.delegateAdapters.get(10);
        ReviewPetPolicyAdapter reviewPetPolicyAdapter = reviewDelegateAdapter instanceof ReviewPetPolicyAdapter ? (ReviewPetPolicyAdapter) reviewDelegateAdapter : null;
        if (reviewPetPolicyAdapter != null) {
            reviewPetPolicyAdapter.setListener(listener);
        }
    }

    public void setPinAdapterListener(@Nullable PinsRecyclerAdapter.PinAdapterListener listener) {
        ReviewDelegateAdapter<?, ?> reviewDelegateAdapter = this.delegateAdapters.get(4);
        ReviewPinsAdapter reviewPinsAdapter = reviewDelegateAdapter instanceof ReviewPinsAdapter ? (ReviewPinsAdapter) reviewDelegateAdapter : null;
        if (reviewPinsAdapter != null) {
            reviewPinsAdapter.setRequiredScreen(false);
            reviewPinsAdapter.setListener(listener);
        }
    }

    public void setRequestsListener(@Nullable ReviewRequestsAdapter.RequestsListener listener) {
        ReviewDelegateAdapter<?, ?> reviewDelegateAdapter = this.delegateAdapters.get(5);
        ReviewRequestsAdapter reviewRequestsAdapter = reviewDelegateAdapter instanceof ReviewRequestsAdapter ? (ReviewRequestsAdapter) reviewDelegateAdapter : null;
        if (reviewRequestsAdapter != null) {
            reviewRequestsAdapter.setRequestsListener(listener);
        }
    }

    public void setResortArrivalAdapterListener(@Nullable ReviewArrivalAdapter.ResortArrivalAdapterListener listener) {
        ReviewDelegateAdapter<?, ?> reviewDelegateAdapter = this.delegateAdapters.get(2);
        ReviewArrivalAdapter reviewArrivalAdapter = reviewDelegateAdapter instanceof ReviewArrivalAdapter ? (ReviewArrivalAdapter) reviewDelegateAdapter : null;
        if (reviewArrivalAdapter != null) {
            reviewArrivalAdapter.setListener(listener);
        }
    }

    public void setReviewViewModel(@Nullable ReviewViewModel reviewViewModel) {
        this.reviewViewModel = reviewViewModel;
    }

    public void setServiceYourWayListener(@Nullable ReviewServiceYourWayAdapter.ReviewServiceYourWayListener listener) {
        ReviewDelegateAdapter<?, ?> reviewDelegateAdapter = this.delegateAdapters.get(9);
        ReviewServiceYourWayAdapter reviewServiceYourWayAdapter = reviewDelegateAdapter instanceof ReviewServiceYourWayAdapter ? (ReviewServiceYourWayAdapter) reviewDelegateAdapter : null;
        if (reviewServiceYourWayAdapter != null) {
            reviewServiceYourWayAdapter.setListener(listener);
        }
    }

    public void setTermsConditionsListener(@Nullable ReviewTermsAdapter.TermsConditionsListener listener) {
        ReviewDelegateAdapter<?, ?> reviewDelegateAdapter = this.delegateAdapters.get(7);
        ReviewTermsAdapter reviewTermsAdapter = reviewDelegateAdapter instanceof ReviewTermsAdapter ? (ReviewTermsAdapter) reviewDelegateAdapter : null;
        if (reviewTermsAdapter != null) {
            reviewTermsAdapter.setListener(listener);
        }
    }

    public void showDpayView() {
        Object obj = this.delegateAdapters.get(3);
        CreditCardAdapter creditCardAdapter = obj instanceof CreditCardAdapter ? (CreditCardAdapter) obj : null;
        if (creditCardAdapter != null) {
            ReviewViewModel reviewViewModel = getReviewViewModel();
            if (reviewViewModel != null) {
                creditCardAdapter.reloadPaymentFragment(reviewViewModel);
            }
            ReviewViewModel reviewViewModel2 = getReviewViewModel();
            creditCardAdapter.updateCreditCardNorgi(reviewViewModel2 != null ? reviewViewModel2.getSettlementDetailSectionAdditionalInformationDetail() : null);
        }
    }

    public void updateCreditCardNorgi() {
        Object obj = this.delegateAdapters.get(3);
        CreditCardAdapter creditCardAdapter = obj instanceof CreditCardAdapter ? (CreditCardAdapter) obj : null;
        if (creditCardAdapter == null || getReviewViewModel() == null) {
            return;
        }
        ReviewViewModel reviewViewModel = getReviewViewModel();
        creditCardAdapter.updateCreditCardNorgi(reviewViewModel != null ? reviewViewModel.getSettlementDetailSectionAdditionalInformationReview() : null);
    }
}
