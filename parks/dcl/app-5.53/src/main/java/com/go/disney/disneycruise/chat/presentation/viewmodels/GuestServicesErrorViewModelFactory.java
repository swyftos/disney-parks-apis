package com.go.disney.disneycruise.chat.presentation.viewmodels;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.analytics.ChatAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GuestServicesErrorViewModelFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/viewmodels/GuestServicesErrorViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "Lcom/go/disney/disneycruise/chat/analytics/ChatAnalytics;", "chatAnalytics", "<init>", "(Lcom/go/disney/disneycruise/chat/analytics/ChatAnalytics;)V", "Landroidx/lifecycle/ViewModel;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "Lcom/go/disney/disneycruise/chat/analytics/ChatAnalytics;", "getChatAnalytics", "()Lcom/go/disney/disneycruise/chat/analytics/ChatAnalytics;", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class GuestServicesErrorViewModelFactory implements ViewModelProvider.Factory {
    private final ChatAnalytics chatAnalytics;

    @Inject
    public GuestServicesErrorViewModelFactory(ChatAnalytics chatAnalytics) {
        Intrinsics.checkNotNullParameter(chatAnalytics, "chatAnalytics");
        this.chatAnalytics = chatAnalytics;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (GuestServicesErrorViewModel.class.isAssignableFrom(modelClass)) {
            return new GuestServicesErrorViewModel(this.chatAnalytics);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
