package com.disney.wdpro.eservices_ui.olci.ui.adapters.required;

import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.common.AddressAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.common.CreditCardAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.common.PinsRecyclerAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.RequiredViewModel;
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
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\tJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\tJ\u0019\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020(2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010/\u001a\u00020\u00022\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020(H\u0016¢\u0006\u0004\b/\u00100J\u001f\u00102\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u0002H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020(H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0007H\u0016¢\u0006\u0004\b9\u0010\tJ\u0019\u0010<\u001a\u00020\u00072\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b<\u0010=J\u0019\u0010?\u001a\u00020\u00072\b\u0010>\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b?\u0010=J\u000f\u0010@\u001a\u00020\u0007H\u0016¢\u0006\u0004\b@\u0010\tJ\u000f\u0010A\u001a\u00020\u0007H\u0016¢\u0006\u0004\bA\u0010\tJ\u0019\u0010D\u001a\u00020\u00072\b\u0010C\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bD\u0010EJ\u0019\u0010H\u001a\u00020\u00072\b\u0010G\u001a\u0004\u0018\u00010FH\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0007H\u0016¢\u0006\u0004\bJ\u0010\tR+\u0010M\u001a\u0016\u0012\u0004\u0012\u00020(\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030L0K8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR$\u0010R\u001a\u0004\u0018\u00010Q8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u0017\u0010Y\u001a\u00020X8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\bY\u0010[R\u0017\u0010\\\u001a\u00020X8\u0006¢\u0006\f\n\u0004\b\\\u0010Z\u001a\u0004\b\\\u0010[R\u0017\u0010]\u001a\u00020X8\u0006¢\u0006\f\n\u0004\b]\u0010Z\u001a\u0004\b]\u0010[R\u0017\u0010^\u001a\u00020X8\u0006¢\u0006\f\n\u0004\b^\u0010Z\u001a\u0004\b^\u0010[R\u0016\u0010a\u001a\u0004\u0018\u00010:8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b_\u0010`R\u0016\u0010c\u001a\u0004\u0018\u00010:8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bb\u0010`¨\u0006d"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredDelegateAdapterFactory;", "factory", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredDelegateAdapterFactory;)V", "", "removePinsSection", "()V", "removeCardSection", "removeAddressSection", "removeArrivalTimeSection", "removeMBOptSection", "removeSYWSection", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredIntroAdapter$RequiredIntroListener;", "listener", "setIntroAdapterListener", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredIntroAdapter$RequiredIntroListener;)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/PinsRecyclerAdapter$PinAdapterListener;", "setPinAdapterListener", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/PinsRecyclerAdapter$PinAdapterListener;)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/CreditCardAdapter$CreditCardAdapterListener;", "setCreditCardAdapterListener", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/CreditCardAdapter$CreditCardAdapterListener;)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/AddressAdapter$AddressAdapterListener;", "setAddAddressListener", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/AddressAdapter$AddressAdapterListener;)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredArrivalAdapter$ArrivalTimeListener;", "setArrivalTimeListener", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredArrivalAdapter$ArrivalTimeListener;)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredNotificationsAdapter$RequiredNotificationsListener;", "setRequiredNotificationsListener", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredNotificationsAdapter$RequiredNotificationsListener;)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredMagicBandsAdapter$MagicBandsOptOutListener;", "setMagicBandsOptOutListener", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredMagicBandsAdapter$MagicBandsOptOutListener;)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredServiceYourWayAdapter$RequiredServiceYourWayListener;", "setServiceYourWayListener", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredServiceYourWayAdapter$RequiredServiceYourWayListener;)V", "", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "viewGroup", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "viewHolder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "holder", "onViewAttachedToWindow", "(Landroidx/recyclerview/widget/RecyclerView$g0;)V", "getItemCount", "()I", "resetCard", "", "profileEmail", "setNotificationEmail", "(Ljava/lang/String;)V", "arrivalTime", "setArrivalTime", "requestFocusOnCardView", "requestFocusOnPinView", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "setFragmentManager", "(Landroidx/fragment/app/FragmentManager;)V", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "paymentFragment", "setPaymentFragment", "(Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;)V", "updateCreditCardNorgi", "", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredDelegateAdapter;", "delegateAdapters", "Ljava/util/Map;", "getDelegateAdapters", "()Ljava/util/Map;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/RequiredViewModel;", "requiredViewModel", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/RequiredViewModel;", "getRequiredViewModel", "()Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/RequiredViewModel;", "setRequiredViewModel", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/RequiredViewModel;)V", "", "isAddressSectionVisible", "Z", "()Z", "isPaymentMethodSectionVisible", "isMagicBandSectionVisible", "isSYWSectionVisible", "getEmailNotification", "()Ljava/lang/String;", "emailNotification", "getMobileNotification", "mobileNotification", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRequiredAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RequiredAdapter.kt\ncom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredAdapter\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,199:1\n37#2,2:200\n1#3:202\n*S KotlinDebug\n*F\n+ 1 RequiredAdapter.kt\ncom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredAdapter\n*L\n136#1:200,2\n*E\n"})
public class RequiredAdapter extends RecyclerView.h<RecyclerView.g0> {
    public static final int $stable = 8;

    @NotNull
    private final Map<Integer, RequiredDelegateAdapter<?, ?>> delegateAdapters;
    private final boolean isAddressSectionVisible;
    private final boolean isMagicBandSectionVisible;
    private final boolean isPaymentMethodSectionVisible;
    private final boolean isSYWSectionVisible;

    @Nullable
    private RequiredViewModel requiredViewModel;

    @Inject
    public RequiredAdapter(@NotNull RequiredDelegateAdapterFactory requiredDelegateAdapterFactory) {
        Intrinsics.checkNotNullParameter(requiredDelegateAdapterFactory, "factory");
        this.delegateAdapters = new LinkedHashMap();
        for (RequiredDelegateAdapter<?, ?> requiredDelegateAdapter : requiredDelegateAdapterFactory.createRequiredDelegateAdapters()) {
            this.delegateAdapters.put(Integer.valueOf(requiredDelegateAdapter.getKey()), requiredDelegateAdapter);
        }
        this.isAddressSectionVisible = ((LinkedHashMap) this.delegateAdapters).containsKey(5);
        this.isPaymentMethodSectionVisible = ((LinkedHashMap) this.delegateAdapters).containsKey(3);
        this.isMagicBandSectionVisible = ((LinkedHashMap) this.delegateAdapters).containsKey(6);
        this.isSYWSectionVisible = ((LinkedHashMap) this.delegateAdapters).containsKey(7);
    }

    @NotNull
    public final Map<Integer, RequiredDelegateAdapter<?, ?>> getDelegateAdapters() {
        return this.delegateAdapters;
    }

    @Nullable
    public String getEmailNotification() {
        RequiredDelegateAdapter<?, ?> requiredDelegateAdapter = this.delegateAdapters.get(1);
        RequiredNotificationsAdapter requiredNotificationsAdapter = requiredDelegateAdapter instanceof RequiredNotificationsAdapter ? (RequiredNotificationsAdapter) requiredDelegateAdapter : null;
        if (requiredNotificationsAdapter != null) {
            return requiredNotificationsAdapter.getEmailNotification();
        }
        return null;
    }

    public int getItemCount() {
        return this.delegateAdapters.size();
    }

    public int getItemViewType(int position) {
        return ((Integer[]) this.delegateAdapters.keySet().toArray(new Integer[0]))[position].intValue();
    }

    @Nullable
    public String getMobileNotification() {
        RequiredDelegateAdapter<?, ?> requiredDelegateAdapter = this.delegateAdapters.get(1);
        RequiredNotificationsAdapter requiredNotificationsAdapter = requiredDelegateAdapter instanceof RequiredNotificationsAdapter ? (RequiredNotificationsAdapter) requiredDelegateAdapter : null;
        if (requiredNotificationsAdapter != null) {
            return requiredNotificationsAdapter.getMobileNotification();
        }
        return null;
    }

    @Nullable
    public RequiredViewModel getRequiredViewModel() {
        return this.requiredViewModel;
    }

    /* JADX INFO: renamed from: isAddressSectionVisible, reason: from getter */
    public final boolean getIsAddressSectionVisible() {
        return this.isAddressSectionVisible;
    }

    /* JADX INFO: renamed from: isMagicBandSectionVisible, reason: from getter */
    public final boolean getIsMagicBandSectionVisible() {
        return this.isMagicBandSectionVisible;
    }

    /* JADX INFO: renamed from: isPaymentMethodSectionVisible, reason: from getter */
    public final boolean getIsPaymentMethodSectionVisible() {
        return this.isPaymentMethodSectionVisible;
    }

    /* JADX INFO: renamed from: isSYWSectionVisible, reason: from getter */
    public final boolean getIsSYWSectionVisible() {
        return this.isSYWSectionVisible;
    }

    public void onBindViewHolder(@NotNull RecyclerView.g0 viewHolder, int position) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        RequiredDelegateAdapter<?, ?> requiredDelegateAdapter = this.delegateAdapters.get(Integer.valueOf(getItemViewType(position)));
        if (requiredDelegateAdapter != null) {
            requiredDelegateAdapter.onBindViewHolder(viewHolder, getRequiredViewModel());
        }
    }

    @NotNull
    public RecyclerView.g0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int viewType) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        RequiredDelegateAdapter<?, ?> requiredDelegateAdapter = this.delegateAdapters.get(Integer.valueOf(viewType));
        RecyclerView.g0 g0VarOnCreateViewHolder = requiredDelegateAdapter != null ? requiredDelegateAdapter.onCreateViewHolder(viewGroup) : null;
        Intrinsics.checkNotNull(g0VarOnCreateViewHolder);
        return g0VarOnCreateViewHolder;
    }

    public void onViewAttachedToWindow(@NotNull RecyclerView.g0 holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof CreditCardAdapter.CreditCardViewHolder) {
            ((CreditCardAdapter.CreditCardViewHolder) holder).replacePaymentFragment(getRequiredViewModel());
        }
    }

    public void removeAddressSection() {
        this.delegateAdapters.remove(5);
    }

    public void removeArrivalTimeSection() {
        this.delegateAdapters.remove(2);
    }

    public void removeCardSection() {
        this.delegateAdapters.remove(3);
    }

    public void removeMBOptSection() {
        this.delegateAdapters.remove(6);
    }

    public void removePinsSection() {
        this.delegateAdapters.remove(4);
    }

    public void removeSYWSection() {
        this.delegateAdapters.remove(7);
    }

    public void requestFocusOnCardView() {
        RequiredDelegateAdapter<?, ?> requiredDelegateAdapter = this.delegateAdapters.get(3);
        RequiredCardAdapter requiredCardAdapter = requiredDelegateAdapter instanceof RequiredCardAdapter ? (RequiredCardAdapter) requiredDelegateAdapter : null;
        if (requiredCardAdapter != null) {
            requiredCardAdapter.requestFocus();
        }
    }

    public void requestFocusOnPinView() {
        RequiredDelegateAdapter<?, ?> requiredDelegateAdapter = this.delegateAdapters.get(4);
        RequiredPinsAdapter requiredPinsAdapter = requiredDelegateAdapter instanceof RequiredPinsAdapter ? (RequiredPinsAdapter) requiredDelegateAdapter : null;
        if (requiredPinsAdapter != null) {
            requiredPinsAdapter.requestFocus();
        }
    }

    public void resetCard() {
        RequiredViewModel requiredViewModel = getRequiredViewModel();
        if (requiredViewModel != null) {
            requiredViewModel.resetCard();
        }
    }

    public void setAddAddressListener(@Nullable AddressAdapter.AddressAdapterListener listener) {
        RequiredDelegateAdapter<?, ?> requiredDelegateAdapter = this.delegateAdapters.get(5);
        RequiredAddressAdapter requiredAddressAdapter = requiredDelegateAdapter instanceof RequiredAddressAdapter ? (RequiredAddressAdapter) requiredDelegateAdapter : null;
        if (requiredAddressAdapter != null) {
            requiredAddressAdapter.setListener(listener);
        }
    }

    public void setArrivalTime(@Nullable String arrivalTime) {
        RequiredViewModel requiredViewModel = getRequiredViewModel();
        if (requiredViewModel != null) {
            requiredViewModel.setArrivalTime(String.valueOf(arrivalTime));
        }
    }

    public void setArrivalTimeListener(@Nullable RequiredArrivalAdapter.ArrivalTimeListener listener) {
        RequiredDelegateAdapter<?, ?> requiredDelegateAdapter = this.delegateAdapters.get(2);
        RequiredArrivalAdapter requiredArrivalAdapter = requiredDelegateAdapter instanceof RequiredArrivalAdapter ? (RequiredArrivalAdapter) requiredDelegateAdapter : null;
        if (requiredArrivalAdapter != null) {
            requiredArrivalAdapter.setListener(listener);
        }
    }

    public void setCreditCardAdapterListener(@Nullable CreditCardAdapter.CreditCardAdapterListener listener) {
        RequiredDelegateAdapter<?, ?> requiredDelegateAdapter = this.delegateAdapters.get(3);
        RequiredCardAdapter requiredCardAdapter = requiredDelegateAdapter instanceof RequiredCardAdapter ? (RequiredCardAdapter) requiredDelegateAdapter : null;
        if (requiredCardAdapter != null) {
            requiredCardAdapter.setCreditCardAdapterListener(listener);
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

    public void setIntroAdapterListener(@Nullable RequiredIntroAdapter.RequiredIntroListener listener) {
        RequiredDelegateAdapter<?, ?> requiredDelegateAdapter = this.delegateAdapters.get(0);
        RequiredIntroAdapter requiredIntroAdapter = requiredDelegateAdapter instanceof RequiredIntroAdapter ? (RequiredIntroAdapter) requiredDelegateAdapter : null;
        if (requiredIntroAdapter != null) {
            requiredIntroAdapter.setListener(listener);
        }
    }

    public void setMagicBandsOptOutListener(@Nullable RequiredMagicBandsAdapter.MagicBandsOptOutListener listener) {
        RequiredDelegateAdapter<?, ?> requiredDelegateAdapter = this.delegateAdapters.get(6);
        RequiredMagicBandsAdapter requiredMagicBandsAdapter = requiredDelegateAdapter instanceof RequiredMagicBandsAdapter ? (RequiredMagicBandsAdapter) requiredDelegateAdapter : null;
        if (requiredMagicBandsAdapter != null) {
            requiredMagicBandsAdapter.setListener(listener);
        }
    }

    public void setNotificationEmail(@Nullable String profileEmail) {
        RequiredDelegateAdapter<?, ?> requiredDelegateAdapter = this.delegateAdapters.get(1);
        RequiredNotificationsAdapter requiredNotificationsAdapter = requiredDelegateAdapter instanceof RequiredNotificationsAdapter ? (RequiredNotificationsAdapter) requiredDelegateAdapter : null;
        if (requiredNotificationsAdapter != null) {
            requiredNotificationsAdapter.setNotificationEmail(profileEmail);
        }
    }

    public void setPaymentFragment(@Nullable PaymentFragment paymentFragment) {
        Object obj = this.delegateAdapters.get(3);
        CreditCardAdapter creditCardAdapter = obj instanceof CreditCardAdapter ? (CreditCardAdapter) obj : null;
        if (creditCardAdapter != null) {
            creditCardAdapter.setPaymentFragment(paymentFragment);
        }
    }

    public void setPinAdapterListener(@Nullable PinsRecyclerAdapter.PinAdapterListener listener) {
        RequiredDelegateAdapter<?, ?> requiredDelegateAdapter = this.delegateAdapters.get(4);
        RequiredPinsAdapter requiredPinsAdapter = requiredDelegateAdapter instanceof RequiredPinsAdapter ? (RequiredPinsAdapter) requiredDelegateAdapter : null;
        if (requiredPinsAdapter != null) {
            requiredPinsAdapter.setRequiredScreen(true);
            requiredPinsAdapter.setListener(listener);
        }
    }

    public void setRequiredNotificationsListener(@Nullable RequiredNotificationsAdapter.RequiredNotificationsListener listener) {
        RequiredDelegateAdapter<?, ?> requiredDelegateAdapter = this.delegateAdapters.get(1);
        RequiredNotificationsAdapter requiredNotificationsAdapter = requiredDelegateAdapter instanceof RequiredNotificationsAdapter ? (RequiredNotificationsAdapter) requiredDelegateAdapter : null;
        if (requiredNotificationsAdapter != null) {
            requiredNotificationsAdapter.setListener(listener);
        }
    }

    public void setRequiredViewModel(@Nullable RequiredViewModel requiredViewModel) {
        this.requiredViewModel = requiredViewModel;
    }

    public void setServiceYourWayListener(@Nullable RequiredServiceYourWayAdapter.RequiredServiceYourWayListener listener) {
        RequiredDelegateAdapter<?, ?> requiredDelegateAdapter = this.delegateAdapters.get(7);
        RequiredServiceYourWayAdapter requiredServiceYourWayAdapter = requiredDelegateAdapter instanceof RequiredServiceYourWayAdapter ? (RequiredServiceYourWayAdapter) requiredDelegateAdapter : null;
        if (requiredServiceYourWayAdapter != null) {
            requiredServiceYourWayAdapter.setListener(listener);
        }
    }

    public void updateCreditCardNorgi() {
        Object obj = this.delegateAdapters.get(3);
        CreditCardAdapter creditCardAdapter = obj instanceof CreditCardAdapter ? (CreditCardAdapter) obj : null;
        if (creditCardAdapter == null || getRequiredViewModel() == null) {
            return;
        }
        RequiredViewModel requiredViewModel = getRequiredViewModel();
        creditCardAdapter.updateCreditCardNorgi(requiredViewModel != null ? requiredViewModel.getSettlementDetailSectionAdditionalInformationReview() : null);
    }
}
