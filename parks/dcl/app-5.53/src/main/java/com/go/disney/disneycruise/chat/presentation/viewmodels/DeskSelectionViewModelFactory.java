package com.go.disney.disneycruise.chat.presentation.viewmodels;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.analytics.ChatAnalytics;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepository;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.util.ResourceProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeskSelectionViewModelFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0010\u001a\u0002H\u0011\"\b\b\u0000\u0010\u0011*\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0014H\u0016¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/viewmodels/DeskSelectionViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "deskSelectionRepository", "Lcom/go/disney/disneycruise/chat/data/repository/DeskSelectionRepository;", "contactRepository", "Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;", "router", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "chatAnalytics", "Lcom/go/disney/disneycruise/chat/analytics/ChatAnalytics;", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "<init>", "(Lcom/go/disney/disneycruise/chat/data/repository/DeskSelectionRepository;Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;Lcom/go/disney/disneycruise/util/ResourceProvider;Lcom/go/disney/disneycruise/chat/analytics/ChatAnalytics;Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DeskSelectionViewModelFactory implements ViewModelProvider.Factory {
    private final AppMetricsHelper appMetricsHelper;
    private final ChatAnalytics chatAnalytics;
    private final ContactRepository contactRepository;
    private final DeskSelectionRepository deskSelectionRepository;
    private final ResourceProvider resourceProvider;
    private final OnBoardDclRouter router;

    @Inject
    public DeskSelectionViewModelFactory(DeskSelectionRepository deskSelectionRepository, ContactRepository contactRepository, OnBoardDclRouter onBoardDclRouter, ResourceProvider resourceProvider, ChatAnalytics chatAnalytics, AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(deskSelectionRepository, "deskSelectionRepository");
        Intrinsics.checkNotNullParameter(contactRepository, "contactRepository");
        Intrinsics.checkNotNullParameter(onBoardDclRouter, "router");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(chatAnalytics, "chatAnalytics");
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        this.deskSelectionRepository = deskSelectionRepository;
        this.contactRepository = contactRepository;
        this.router = onBoardDclRouter;
        this.resourceProvider = resourceProvider;
        this.chatAnalytics = chatAnalytics;
        this.appMetricsHelper = appMetricsHelper;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (DeskSelectionViewModel.class.isAssignableFrom(modelClass)) {
            return new DeskSelectionViewModel(this.deskSelectionRepository, this.contactRepository, this.router, this.resourceProvider, this.chatAnalytics, this.appMetricsHelper);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
