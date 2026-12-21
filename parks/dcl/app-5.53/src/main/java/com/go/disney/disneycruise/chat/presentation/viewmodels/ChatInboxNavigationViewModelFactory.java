package com.go.disney.disneycruise.chat.presentation.viewmodels;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.data.remote.smack.groupchat.SmackGroupChatHelper;
import com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepository;
import com.go.disney.disneycruise.chat.data.repository.WorkgroupQueueRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatInboxNavigationViewModelFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ%\u0010\n\u001a\u0002H\u000b\"\b\b\u0000\u0010\u000b*\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u000eH\u0016¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/viewmodels/ChatInboxNavigationViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "deskSelectionRepository", "Lcom/go/disney/disneycruise/chat/data/repository/DeskSelectionRepository;", "workgroupQueueRepository", "Lcom/go/disney/disneycruise/chat/data/repository/WorkgroupQueueRepository;", "smackGroupChatHelper", "Lcom/go/disney/disneycruise/chat/data/remote/smack/groupchat/SmackGroupChatHelper;", "<init>", "(Lcom/go/disney/disneycruise/chat/data/repository/DeskSelectionRepository;Lcom/go/disney/disneycruise/chat/data/repository/WorkgroupQueueRepository;Lcom/go/disney/disneycruise/chat/data/remote/smack/groupchat/SmackGroupChatHelper;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ChatInboxNavigationViewModelFactory implements ViewModelProvider.Factory {
    private final DeskSelectionRepository deskSelectionRepository;
    private final SmackGroupChatHelper smackGroupChatHelper;
    private final WorkgroupQueueRepository workgroupQueueRepository;

    @Inject
    public ChatInboxNavigationViewModelFactory(DeskSelectionRepository deskSelectionRepository, WorkgroupQueueRepository workgroupQueueRepository, SmackGroupChatHelper smackGroupChatHelper) {
        Intrinsics.checkNotNullParameter(deskSelectionRepository, "deskSelectionRepository");
        Intrinsics.checkNotNullParameter(workgroupQueueRepository, "workgroupQueueRepository");
        Intrinsics.checkNotNullParameter(smackGroupChatHelper, "smackGroupChatHelper");
        this.deskSelectionRepository = deskSelectionRepository;
        this.workgroupQueueRepository = workgroupQueueRepository;
        this.smackGroupChatHelper = smackGroupChatHelper;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (ChatInboxNavigationViewModel.class.isAssignableFrom(modelClass)) {
            return new ChatInboxNavigationViewModel(this.deskSelectionRepository, this.workgroupQueueRepository, this.smackGroupChatHelper);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
