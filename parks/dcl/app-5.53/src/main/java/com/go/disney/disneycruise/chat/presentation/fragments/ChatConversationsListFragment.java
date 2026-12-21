package com.go.disney.disneycruise.chat.presentation.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.navigation.DclStackActivityType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.R$id;
import com.go.disney.disneycruise.chat.R$layout;
import com.go.disney.disneycruise.chat.di.ChatComponentProvider;
import com.go.disney.disneycruise.chat.model.ChatContact;
import com.go.disney.disneycruise.chat.model.ChatInboxContact;
import com.go.disney.disneycruise.chat.presentation.activities.ChatContactDetailsActivity;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.ChatInboxAdapter;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.ChatInboxContactDelegate;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatConversationsListViewModel;
import com.go.disney.disneycruise.onboard.childpermission.R;
import com.go.disney.disneycruise.onboard.childpermission.ui.ChildPermissionsActivity;
import com.go.disney.disneycruise.onboard.childpermission.ui.model.ChildPermissionProcessViewState;
import com.go.disney.disneycruise.onboard.data.guest.model.AccountStatus;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ChatConversationsListFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 >2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001>B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J&\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u001a\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00172\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u001e\u001a\u00020\u0013H\u0002J\u0010\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u0010#\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!H\u0016J$\u0010$\u001a\u00020\u00132\u0006\u0010%\u001a\u00020&2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020*0(H\u0016J\u0010\u0010+\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010,\u001a\u00020\u00132\u0006\u0010-\u001a\u00020)H\u0002J\u0010\u0010.\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010/\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u00100\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u00101\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u00102\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!H\u0016J\u0006\u00103\u001a\u00020\u0013J\u0006\u00104\u001a\u00020\u0013J\u0006\u00105\u001a\u000206J\u0010\u00107\u001a\u00020\u00132\u0006\u00108\u001a\u000209H\u0002J\b\u0010:\u001a\u00020\u0013H\u0002J\b\u0010;\u001a\u00020\u0013H\u0002J\b\u0010<\u001a\u00020\u0013H\u0002J\b\u0010=\u001a\u00020\u0013H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/fragments/ChatConversationsListFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/delegates/ChatInboxContactDelegate$OnConversationClickListener;", "Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/delegates/ChatInboxContactDelegate$OnTitleTextViewListener;", "Lcom/go/disney/disneycruise/chat/presentation/fragments/ChatGroupOptionsDialog$OnDialogInteractionListener;", "Lcom/go/disney/disneycruise/chat/presentation/fragments/ChatContactOptionsDialog$OnDialogInteractionListener;", "<init>", "()V", "adapter", "Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/ChatInboxAdapter;", "chatConversationsListViewModel", "Lcom/go/disney/disneycruise/chat/presentation/viewmodels/ChatConversationsListViewModel;", "chatType", "Lcom/go/disney/disneycruise/chat/presentation/fragments/ChatType;", "contactOptionsDialog", "Lcom/go/disney/disneycruise/chat/presentation/fragments/ChatContactOptionsDialog;", "loadingDialog", "Lcom/go/disney/disneycruise/widget/ContentLoadingDialog;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "setUpLoader", "onConversationClicked", "chatInboxContact", "Lcom/go/disney/disneycruise/chat/model/ChatInboxContact;", "onUnAuthorizedMinorConversationClicked", "onConversationLongClicked", "onSetTitleTextException", "exception", "Ljava/lang/StringIndexOutOfBoundsException;", "attributes", "", "", "", "navigateToChatConversation", "navigateToInterstitialQueueScreen", "workgroupId", "navigateToContactDetail", "showContactOptionsMenu", "showGroupOptionsMenu", "onViewContactDetailClick", "onViewGroupDetailClick", "scrollTopOfChatList", "goToTopChatList", "isContactOptionsVisible", "", "processState", "processViewState", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState;", "showLoader", "hideLoader", "hideLoaderInstantly", "onResume", "Companion", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nChatConversationsListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatConversationsListFragment.kt\ncom/go/disney/disneycruise/chat/presentation/fragments/ChatConversationsListFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,233:1\n1#2:234\n*E\n"})
public final class ChatConversationsListFragment extends DclFragment implements ChatInboxContactDelegate.OnConversationClickListener, ChatInboxContactDelegate.OnTitleTextViewListener, ChatGroupOptionsDialog.OnDialogInteractionListener, ChatContactOptionsDialog.OnDialogInteractionListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private ChatInboxAdapter adapter;
    private ChatConversationsListViewModel chatConversationsListViewModel;
    private ChatType chatType;
    private ChatContactOptionsDialog contactOptionsDialog;
    private ContentLoadingDialog loadingDialog;

    @JvmStatic
    public static final ChatConversationsListFragment newInstance(ChatType chatType) {
        return INSTANCE.newInstance(chatType);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        ChatType chatType;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        ChatConversationsListViewModel chatConversationsListViewModel = null;
        if (arguments != null) {
            String string = arguments.getString("ARG_CHAT_TYPE");
            ChatType[] chatTypeArrValues = ChatType.values();
            int length = chatTypeArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    chatType = null;
                    break;
                }
                chatType = chatTypeArrValues[i];
                if (Intrinsics.areEqual(chatType.toString(), string)) {
                    break;
                } else {
                    i++;
                }
            }
            this.chatType = chatType;
        }
        if (this.chatType == null) {
            throw new RuntimeException("Input Argument must be one of the values of ChatType Enum");
        }
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.chat.di.ChatComponentProvider");
        ChatConversationsListViewModel chatConversationsListViewModel2 = (ChatConversationsListViewModel) ViewModelProviders.of(this, ((ChatComponentProvider) application).getChatComponent().provideChatConversationsListViewModelFactory()).get(ChatConversationsListViewModel.class);
        this.chatConversationsListViewModel = chatConversationsListViewModel2;
        ChatType chatType2 = this.chatType;
        if (chatType2 != null) {
            if (chatConversationsListViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chatConversationsListViewModel");
                chatConversationsListViewModel2 = null;
            }
            chatConversationsListViewModel2.setChatType(chatType2);
        }
        this.adapter = new ChatInboxAdapter(this, this);
        ChatConversationsListViewModel chatConversationsListViewModel3 = this.chatConversationsListViewModel;
        if (chatConversationsListViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatConversationsListViewModel");
            chatConversationsListViewModel3 = null;
        }
        chatConversationsListViewModel3.getChatInboxContactLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatConversationsListFragment$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                ChatConversationsListFragment.onCreate$lambda$3(this.f$0, (List) obj);
            }
        });
        ChatConversationsListViewModel chatConversationsListViewModel4 = this.chatConversationsListViewModel;
        if (chatConversationsListViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatConversationsListViewModel");
            chatConversationsListViewModel4 = null;
        }
        chatConversationsListViewModel4.getChildPermissionProcessViewState().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatConversationsListFragment$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                ChatConversationsListFragment.onCreate$lambda$4(this.f$0, (ChildPermissionProcessViewState) obj);
            }
        });
        ChatConversationsListViewModel chatConversationsListViewModel5 = this.chatConversationsListViewModel;
        if (chatConversationsListViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatConversationsListViewModel");
        } else {
            chatConversationsListViewModel = chatConversationsListViewModel5;
        }
        LiveData<List<ChatContact>> chatContactListLiveData = chatConversationsListViewModel.getChatContactListLiveData();
        if (chatContactListLiveData != null) {
            chatContactListLiveData.observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatConversationsListFragment$$ExternalSyntheticLambda2
                public final void onChanged(Object obj) {
                    ChatConversationsListFragment.onCreate$lambda$6(this.f$0, (List) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3(ChatConversationsListFragment chatConversationsListFragment, List list) {
        ChatInboxAdapter chatInboxAdapter = chatConversationsListFragment.adapter;
        if (chatInboxAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            chatInboxAdapter = null;
        }
        chatInboxAdapter.setItems(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$4(ChatConversationsListFragment chatConversationsListFragment, ChildPermissionProcessViewState childPermissionProcessViewState) {
        Intrinsics.checkNotNullParameter(childPermissionProcessViewState, "processViewState");
        chatConversationsListFragment.processState(childPermissionProcessViewState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$6(ChatConversationsListFragment chatConversationsListFragment, List list) {
        if (list != null) {
            ChatConversationsListViewModel chatConversationsListViewModel = chatConversationsListFragment.chatConversationsListViewModel;
            if (chatConversationsListViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chatConversationsListViewModel");
                chatConversationsListViewModel = null;
            }
            chatConversationsListViewModel.setContactList(list);
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.fragment_chat_conversations_list, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerViewFindViewById = view.findViewById(R$id.conversationsRecyclerView);
        ChatInboxAdapter chatInboxAdapter = this.adapter;
        if (chatInboxAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            chatInboxAdapter = null;
        }
        recyclerViewFindViewById.setAdapter(chatInboxAdapter);
        view.findViewById(R$id.conversationsRecyclerView).setLayoutManager(new LinearLayoutManager(getContext()));
        setUpLoader();
    }

    private final void setUpLoader() {
        ContentLoadingDialog contentLoadingDialog = new ContentLoadingDialog(getContext());
        this.loadingDialog = contentLoadingDialog;
        contentLoadingDialog.setMessage(R.string.loading);
        ContentLoadingDialog contentLoadingDialog2 = this.loadingDialog;
        if (contentLoadingDialog2 != null) {
            contentLoadingDialog2.setPosition(ContentLoadingDialog.Position.CENTER);
        }
    }

    @Override // com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.ChatInboxContactDelegate.OnConversationClickListener
    public void onConversationClicked(ChatInboxContact chatInboxContact) {
        Intrinsics.checkNotNullParameter(chatInboxContact, "chatInboxContact");
        if (Intrinsics.areEqual("IN_QUEUE", chatInboxContact.getWorkgroupState())) {
            String workgroupId = chatInboxContact.getWorkgroupId();
            if (workgroupId != null) {
                navigateToInterstitialQueueScreen(workgroupId);
                return;
            }
            return;
        }
        navigateToChatConversation(chatInboxContact);
    }

    @Override // com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.ChatInboxContactDelegate.OnConversationClickListener
    public void onUnAuthorizedMinorConversationClicked(ChatInboxContact chatInboxContact) {
        Intrinsics.checkNotNullParameter(chatInboxContact, "chatInboxContact");
        ChatConversationsListViewModel chatConversationsListViewModel = this.chatConversationsListViewModel;
        ChatConversationsListViewModel chatConversationsListViewModel2 = null;
        if (chatConversationsListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatConversationsListViewModel");
            chatConversationsListViewModel = null;
        }
        if (chatConversationsListViewModel.isFeatureMinorEnabled()) {
            if (AccountStatus.INACTIVE == AccountStatus.findByStatus(chatInboxContact.getContactStatus()) || AccountStatus.NOT_ACTIVATED == AccountStatus.findByStatus(chatInboxContact.getContactStatus())) {
                ChatConversationsListViewModel chatConversationsListViewModel3 = this.chatConversationsListViewModel;
                if (chatConversationsListViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("chatConversationsListViewModel");
                } else {
                    chatConversationsListViewModel2 = chatConversationsListViewModel3;
                }
                chatConversationsListViewModel2.getAcceptance();
                return;
            }
            navigateToContactDetail(chatInboxContact);
            return;
        }
        navigateToContactDetail(chatInboxContact);
    }

    @Override // com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.ChatInboxContactDelegate.OnConversationClickListener
    public void onConversationLongClicked(ChatInboxContact chatInboxContact) {
        Intrinsics.checkNotNullParameter(chatInboxContact, "chatInboxContact");
        if (Intrinsics.areEqual("chat", chatInboxContact.getConversationType())) {
            showContactOptionsMenu(chatInboxContact);
        } else {
            showGroupOptionsMenu(chatInboxContact);
        }
    }

    @Override // com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.ChatInboxContactDelegate.OnTitleTextViewListener
    public void onSetTitleTextException(StringIndexOutOfBoundsException exception, Map<String, Object> attributes) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        ChatConversationsListViewModel chatConversationsListViewModel = this.chatConversationsListViewModel;
        if (chatConversationsListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatConversationsListViewModel");
            chatConversationsListViewModel = null;
        }
        chatConversationsListViewModel.recordGetEllipsizeTextException(exception, attributes);
    }

    private final void navigateToChatConversation(ChatInboxContact chatInboxContact) {
        Unit unit;
        if (chatInboxContact.getWorkgroupId() != null) {
            String str = (String) CollectionsKt.firstOrNull(chatInboxContact.getContactList());
            DclStackActivityType dclStackActivityType = this.stackListener;
            if (dclStackActivityType != null) {
                String chatId = chatInboxContact.getChatId();
                if (str == null) {
                    str = "";
                }
                ChatFragment chatFragmentNewInstance = ChatFragment.newInstance(chatId, str);
                Intrinsics.checkNotNullExpressionValue(chatFragmentNewInstance, "newInstance(...)");
                dclStackActivityType.stepToTheRight(chatFragmentNewInstance);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
        }
        DclStackActivityType dclStackActivityType2 = this.stackListener;
        if (dclStackActivityType2 != null) {
            ChatFragment chatFragmentNewInstance2 = ChatFragment.newInstance(chatInboxContact.getChatId());
            Intrinsics.checkNotNullExpressionValue(chatFragmentNewInstance2, "newInstance(...)");
            dclStackActivityType2.stepToTheRight(chatFragmentNewInstance2);
            Unit unit2 = Unit.INSTANCE;
        }
    }

    private final void navigateToInterstitialQueueScreen(String workgroupId) {
        DclStackActivityType dclStackActivityType = this.stackListener;
        if (dclStackActivityType != null) {
            dclStackActivityType.stepToTheRight(InterstitialQueueFragment.INSTANCE.newInstance(workgroupId));
        }
    }

    private final void navigateToContactDetail(ChatInboxContact chatInboxContact) {
        Intent intent = new Intent(getContext(), (Class<?>) ChatContactDetailsActivity.class);
        intent.putExtra("chatId", chatInboxContact.getChatId());
        intent.putExtra("conversationType", chatInboxContact.getConversationType());
        startSecondLevelActivity(intent);
    }

    private final void showContactOptionsMenu(ChatInboxContact chatInboxContact) {
        ChatConversationsListViewModel chatConversationsListViewModel = this.chatConversationsListViewModel;
        if (chatConversationsListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatConversationsListViewModel");
            chatConversationsListViewModel = null;
        }
        ChatContactOptionsDialog chatContactOptionsDialogNewInstance = ChatContactOptionsDialog.newInstance(chatInboxContact, chatConversationsListViewModel.isShipConnectivityEnabled());
        this.contactOptionsDialog = chatContactOptionsDialogNewInstance;
        if (chatContactOptionsDialogNewInstance != null) {
            chatContactOptionsDialogNewInstance.setListener(this);
        }
        ChatContactOptionsDialog chatContactOptionsDialog = this.contactOptionsDialog;
        if (chatContactOptionsDialog != null) {
            chatContactOptionsDialog.show(getChildFragmentManager(), ChatContactOptionsDialog.TAG);
        }
    }

    private final void showGroupOptionsMenu(ChatInboxContact chatInboxContact) {
        ChatConversationsListViewModel chatConversationsListViewModel = this.chatConversationsListViewModel;
        if (chatConversationsListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatConversationsListViewModel");
            chatConversationsListViewModel = null;
        }
        ChatGroupOptionsDialog chatGroupOptionsDialogNewInstance = ChatGroupOptionsDialog.newInstance(chatInboxContact, chatConversationsListViewModel.isShipConnectivityEnabled());
        chatGroupOptionsDialogNewInstance.setListener(this);
        chatGroupOptionsDialogNewInstance.show(getChildFragmentManager(), ChatGroupOptionsDialog.TAG);
    }

    @Override // com.go.disney.disneycruise.chat.presentation.fragments.ChatContactOptionsDialog.OnDialogInteractionListener
    public void onViewContactDetailClick(ChatInboxContact chatInboxContact) {
        Intrinsics.checkNotNullParameter(chatInboxContact, "chatInboxContact");
        navigateToContactDetail(chatInboxContact);
    }

    @Override // com.go.disney.disneycruise.chat.presentation.fragments.ChatGroupOptionsDialog.OnDialogInteractionListener
    public void onViewGroupDetailClick(ChatInboxContact chatInboxContact) {
        Intrinsics.checkNotNullParameter(chatInboxContact, "chatInboxContact");
        navigateToContactDetail(chatInboxContact);
    }

    public final void scrollTopOfChatList() {
        RecyclerView recyclerViewFindViewById;
        View view = getView();
        if (view == null || (recyclerViewFindViewById = view.findViewById(R$id.conversationsRecyclerView)) == null) {
            return;
        }
        recyclerViewFindViewById.smoothScrollToPosition(0);
    }

    public final void goToTopChatList() {
        RecyclerView recyclerViewFindViewById;
        View view = getView();
        if (view == null || (recyclerViewFindViewById = view.findViewById(R$id.conversationsRecyclerView)) == null) {
            return;
        }
        recyclerViewFindViewById.scrollToPosition(0);
    }

    public final boolean isContactOptionsVisible() {
        ChatContactOptionsDialog chatContactOptionsDialog = this.contactOptionsDialog;
        if (chatContactOptionsDialog != null) {
            return chatContactOptionsDialog.isVisible();
        }
        return false;
    }

    private final void processState(ChildPermissionProcessViewState processViewState) {
        if (processViewState instanceof ChildPermissionProcessViewState.Success) {
            hideLoader();
            Intent intent = new Intent((Context) getActivity(), (Class<?>) ChildPermissionsActivity.class);
            ChatConversationsListViewModel chatConversationsListViewModel = this.chatConversationsListViewModel;
            if (chatConversationsListViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chatConversationsListViewModel");
                chatConversationsListViewModel = null;
            }
            intent.putExtra(ChildPermissionsActivity.ACCEPTED_STATE, chatConversationsListViewModel.checkAcceptanceState());
            startSecondLevelActivity(intent);
            return;
        }
        if (processViewState instanceof ChildPermissionProcessViewState.Loading) {
            showLoader();
        } else {
            hideLoaderInstantly();
            showGeneralServiceErrorBanner();
        }
    }

    private final void showLoader() {
        ContentLoadingDialog contentLoadingDialog = this.loadingDialog;
        if (contentLoadingDialog != null) {
            contentLoadingDialog.show();
        }
    }

    private final void hideLoader() {
        ContentLoadingDialog contentLoadingDialog = this.loadingDialog;
        if (contentLoadingDialog != null) {
            contentLoadingDialog.dismiss();
        }
    }

    private final void hideLoaderInstantly() {
        ContentLoadingDialog contentLoadingDialog = this.loadingDialog;
        if (contentLoadingDialog != null) {
            contentLoadingDialog.instantDismiss();
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onResume() {
        super.onResume();
        ChatConversationsListViewModel chatConversationsListViewModel = this.chatConversationsListViewModel;
        if (chatConversationsListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatConversationsListViewModel");
            chatConversationsListViewModel = null;
        }
        chatConversationsListViewModel.checkDeactivateGuest();
    }

    /* JADX INFO: compiled from: ChatConversationsListFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/fragments/ChatConversationsListFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/go/disney/disneycruise/chat/presentation/fragments/ChatConversationsListFragment;", "chatType", "Lcom/go/disney/disneycruise/chat/presentation/fragments/ChatType;", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final ChatConversationsListFragment newInstance(ChatType chatType) {
            Intrinsics.checkNotNullParameter(chatType, "chatType");
            ChatConversationsListFragment chatConversationsListFragment = new ChatConversationsListFragment();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_CHAT_TYPE", chatType.toString());
            chatConversationsListFragment.setArguments(bundle);
            return chatConversationsListFragment;
        }
    }
}
