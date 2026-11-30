package com.go.disney.disneycruise.athome.utils;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.adobe.marketing.mobile.Message;
import com.adobe.marketing.mobile.MessagingEdgeEventType;
import com.adobe.marketing.mobile.messaging.MessagingUtils;
import com.adobe.marketing.mobile.services.ui.InAppMessage;
import com.adobe.marketing.mobile.services.ui.Presentable;
import com.adobe.marketing.mobile.services.ui.PresentationDelegate;
import com.adobe.marketing.mobile.services.ui.PresentationListener;
import com.go.disney.disneycruise.athome.fragment.ReservationListFragment;
import com.go.disney.disneycruise.athome.viewmodel.BaseViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DCLPresentationDelegate.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010*\u001a\u00020\f2\n\u0010+\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016J\u001e\u0010,\u001a\u00020-2\n\u0010+\u001a\u0006\u0012\u0002\b\u00030\u00052\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u0014\u00100\u001a\u00020-2\n\u0010+\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016J\u0014\u00101\u001a\u00020-2\n\u0010+\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016J\u0014\u00102\u001a\u00020-2\n\u0010+\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016J\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\u0012\u00104\u001a\u00020-2\n\u0010+\u001a\u0006\u0012\u0002\b\u00030\u0005J\u0012\u00105\u001a\u00020\f2\n\u0010+\u001a\u0006\u0012\u0002\b\u00030\u0005J\u0006\u00106\u001a\u00020-R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0013\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000e\"\u0004\b\u0015\u0010\u0010R\u001a\u0010\u0016\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000e\"\u0004\b\u0017\u0010\u0010R \u0010\u0018\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u00067"}, d2 = {"Lcom/go/disney/disneycruise/athome/utils/DCLPresentationDelegate;", "Lcom/adobe/marketing/mobile/services/ui/PresentationDelegate;", "<init>", "()V", "currentMessagePresentable", "Lcom/adobe/marketing/mobile/services/ui/Presentable;", "Lcom/adobe/marketing/mobile/services/ui/InAppMessage;", "getCurrentMessagePresentable", "()Lcom/adobe/marketing/mobile/services/ui/Presentable;", "setCurrentMessagePresentable", "(Lcom/adobe/marketing/mobile/services/ui/Presentable;)V", "showMessages", "", "getShowMessages", "()Z", "setShowMessages", "(Z)V", "isPendingMessage", "setPendingMessage", "shouldLoading", "getShouldLoading", "setShouldLoading", "isPendingError", "setPendingError", "liveData", "Landroidx/lifecycle/LiveData;", "getLiveData", "()Landroidx/lifecycle/LiveData;", "setLiveData", "(Landroidx/lifecycle/LiveData;)V", "viewModel", "Lcom/go/disney/disneycruise/athome/viewmodel/BaseViewModel;", "getViewModel", "()Lcom/go/disney/disneycruise/athome/viewmodel/BaseViewModel;", "setViewModel", "(Lcom/go/disney/disneycruise/athome/viewmodel/BaseViewModel;)V", "reservationListFragment", "Lcom/go/disney/disneycruise/athome/fragment/ReservationListFragment;", "getReservationListFragment", "()Lcom/go/disney/disneycruise/athome/fragment/ReservationListFragment;", "setReservationListFragment", "(Lcom/go/disney/disneycruise/athome/fragment/ReservationListFragment;)V", "canShow", "presentable", "onContentLoaded", "", "presentationContent", "Lcom/adobe/marketing/mobile/services/ui/PresentationListener$PresentationContent;", "onDismiss", "onHide", "onShow", "getLastTriggeredMessage", "setCurrentMessage", "isInAppMessage", "show", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DCLPresentationDelegate implements PresentationDelegate {
    public static final int $stable = 8;
    private Presentable<InAppMessage> currentMessagePresentable;
    private boolean isPendingError;
    private boolean isPendingMessage;
    private LiveData<?> liveData;
    private ReservationListFragment reservationListFragment;
    private boolean shouldLoading;
    private boolean showMessages = true;
    private BaseViewModel viewModel;

    @Override // com.adobe.marketing.mobile.services.ui.PresentationListener
    public void onContentLoaded(Presentable<?> presentable, PresentationListener.PresentationContent presentationContent) {
        Intrinsics.checkNotNullParameter(presentable, "presentable");
    }

    @Override // com.adobe.marketing.mobile.services.ui.PresentationListener
    public void onHide(Presentable<?> presentable) {
        Intrinsics.checkNotNullParameter(presentable, "presentable");
    }

    public final Presentable<InAppMessage> getCurrentMessagePresentable() {
        return this.currentMessagePresentable;
    }

    public final void setCurrentMessagePresentable(Presentable<InAppMessage> presentable) {
        this.currentMessagePresentable = presentable;
    }

    public final boolean getShowMessages() {
        return this.showMessages;
    }

    public final void setShowMessages(boolean z) {
        this.showMessages = z;
    }

    /* JADX INFO: renamed from: isPendingMessage, reason: from getter */
    public final boolean getIsPendingMessage() {
        return this.isPendingMessage;
    }

    public final void setPendingMessage(boolean z) {
        this.isPendingMessage = z;
    }

    public final boolean getShouldLoading() {
        return this.shouldLoading;
    }

    public final void setShouldLoading(boolean z) {
        this.shouldLoading = z;
    }

    /* JADX INFO: renamed from: isPendingError, reason: from getter */
    public final boolean getIsPendingError() {
        return this.isPendingError;
    }

    public final void setPendingError(boolean z) {
        this.isPendingError = z;
    }

    public final LiveData<?> getLiveData() {
        return this.liveData;
    }

    public final void setLiveData(LiveData<?> liveData) {
        this.liveData = liveData;
    }

    public final BaseViewModel getViewModel() {
        return this.viewModel;
    }

    public final void setViewModel(BaseViewModel baseViewModel) {
        this.viewModel = baseViewModel;
    }

    public final ReservationListFragment getReservationListFragment() {
        return this.reservationListFragment;
    }

    public final void setReservationListFragment(ReservationListFragment reservationListFragment) {
        this.reservationListFragment = reservationListFragment;
    }

    @Override // com.adobe.marketing.mobile.services.ui.PresentationLever
    public boolean canShow(Presentable<?> presentable) {
        Message messageForPresentable;
        Intrinsics.checkNotNullParameter(presentable, "presentable");
        if (!isInAppMessage(presentable)) {
            return true;
        }
        setCurrentMessage(presentable);
        if (!this.showMessages && (messageForPresentable = MessagingUtils.getMessageForPresentable(this.currentMessagePresentable)) != null) {
            messageForPresentable.track("message suppressed", MessagingEdgeEventType.TRIGGER);
        }
        return this.showMessages;
    }

    @Override // com.adobe.marketing.mobile.services.ui.PresentationListener
    public void onDismiss(Presentable<?> presentable) {
        MutableLiveData<Boolean> progressDialog;
        MutableLiveData<Boolean> progressDialog2;
        Intrinsics.checkNotNullParameter(presentable, "presentable");
        this.isPendingMessage = false;
        LiveData<?> liveData = this.liveData;
        if ((liveData != null ? liveData.getValue() : null) == null) {
            if (this.isPendingError) {
                this.isPendingError = false;
                ReservationListFragment reservationListFragment = this.reservationListFragment;
                if (reservationListFragment != null) {
                    reservationListFragment.displayErrorScreen();
                    return;
                }
                return;
            }
            this.shouldLoading = true;
            BaseViewModel baseViewModel = this.viewModel;
            if (baseViewModel == null || (progressDialog2 = baseViewModel.getProgressDialog()) == null) {
                return;
            }
            progressDialog2.postValue(Boolean.TRUE);
            return;
        }
        this.shouldLoading = false;
        BaseViewModel baseViewModel2 = this.viewModel;
        if (baseViewModel2 == null || (progressDialog = baseViewModel2.getProgressDialog()) == null) {
            return;
        }
        progressDialog.postValue(Boolean.FALSE);
    }

    @Override // com.adobe.marketing.mobile.services.ui.PresentationListener
    public void onShow(Presentable<?> presentable) {
        Intrinsics.checkNotNullParameter(presentable, "presentable");
        this.currentMessagePresentable = null;
    }

    public final Presentable<InAppMessage> getLastTriggeredMessage() {
        return this.currentMessagePresentable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setCurrentMessage(Presentable<?> presentable) {
        Intrinsics.checkNotNullParameter(presentable, "presentable");
        this.isPendingMessage = true;
        this.currentMessagePresentable = presentable;
    }

    public final boolean isInAppMessage(Presentable<?> presentable) {
        Intrinsics.checkNotNullParameter(presentable, "presentable");
        return presentable.getPresentation() instanceof InAppMessage;
    }

    public final void show() {
        Presentable<InAppMessage> presentable = this.currentMessagePresentable;
        if (presentable != null) {
            presentable.show();
        }
    }
}
