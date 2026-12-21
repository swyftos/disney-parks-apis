package com.go.disney.disneycruise.chat.presentation.activities;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.di.ChatComponentProvider;
import com.go.disney.disneycruise.chat.model.ChatInboxViewState;
import com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment;
import com.go.disney.disneycruise.chat.presentation.fragments.ChatInboxFragment;
import com.go.disney.disneycruise.chat.presentation.fragments.DeskSelectionFragment;
import com.go.disney.disneycruise.chat.presentation.fragments.GuestServicesErrorFragment;
import com.go.disney.disneycruise.chat.presentation.fragments.InterstitialQueueFragment;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatInboxNavigationViewModel;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatInboxNavigationViewModelFactory;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatInboxActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 *2\u00020\u0001:\u0002*+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0013\u0010\bJ\u0019\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006,"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/activities/ChatInboxActivity;", "Lcom/go/disney/disneycruise/chat/presentation/activities/ChatActivity;", "<init>", "()V", "", "openFragment", "", "isAdultAndAuthenticatedUser", "()Z", "Lcom/go/disney/disneycruise/chat/model/ChatInboxViewState$WorkgroupInQueue;", "workgroupInQueue", "manageWorkgroupInQueue", "(Lcom/go/disney/disneycruise/chat/model/ChatInboxViewState$WorkgroupInQueue;)V", "Lcom/go/disney/disneycruise/chat/model/ChatInboxViewState$WorkgroupInChat;", "workgroupInChat", "manageWorkgroupInChat", "(Lcom/go/disney/disneycruise/chat/model/ChatInboxViewState$WorkgroupInChat;)V", "setDefaultNavigation", "handleBackPressed", "shouldOverrideTheme", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "isFromPushNotification", "Z", "Lcom/go/disney/disneycruise/chat/presentation/activities/ChatInboxActivity$ChatScreen;", "fragmentToOpen", "Lcom/go/disney/disneycruise/chat/presentation/activities/ChatInboxActivity$ChatScreen;", "Lcom/go/disney/disneycruise/chat/presentation/viewmodels/ChatInboxNavigationViewModelFactory;", "chatInboxNavigationViewModelFactory", "Lcom/go/disney/disneycruise/chat/presentation/viewmodels/ChatInboxNavigationViewModelFactory;", "getChatInboxNavigationViewModelFactory", "()Lcom/go/disney/disneycruise/chat/presentation/viewmodels/ChatInboxNavigationViewModelFactory;", "setChatInboxNavigationViewModelFactory", "(Lcom/go/disney/disneycruise/chat/presentation/viewmodels/ChatInboxNavigationViewModelFactory;)V", "Lcom/go/disney/disneycruise/chat/presentation/viewmodels/ChatInboxNavigationViewModel;", "chatInboxNavigationViewModel", "Lcom/go/disney/disneycruise/chat/presentation/viewmodels/ChatInboxNavigationViewModel;", "Landroidx/activity/OnBackPressedCallback;", "backCallback", "Landroidx/activity/OnBackPressedCallback;", "Companion", "ChatScreen", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ChatInboxActivity extends ChatActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private OnBackPressedCallback backCallback;
    private ChatInboxNavigationViewModel chatInboxNavigationViewModel;

    @Inject
    public ChatInboxNavigationViewModelFactory chatInboxNavigationViewModelFactory;
    private ChatScreen fragmentToOpen;
    private boolean isFromPushNotification;

    /* JADX INFO: compiled from: ChatInboxActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/activities/ChatInboxActivity$ChatScreen;", "", "<init>", "(Ljava/lang/String;I)V", "CHAT_INBOX", "DESK_SELECTION", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public enum ChatScreen {
        CHAT_INBOX,
        DESK_SELECTION;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    }

    /* JADX INFO: compiled from: ChatInboxActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChatScreen.values().length];
            try {
                iArr[ChatScreen.CHAT_INBOX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChatScreen.DESK_SELECTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static final NavigationEntry<?> getNavigationEntry(Context context, ChatScreen chatScreen) {
        return INSTANCE.getNavigationEntry(context, chatScreen);
    }

    @Override // com.go.disney.disneycruise.app.DclActivity
    protected boolean shouldOverrideTheme() {
        return false;
    }

    public final ChatInboxNavigationViewModelFactory getChatInboxNavigationViewModelFactory() {
        ChatInboxNavigationViewModelFactory chatInboxNavigationViewModelFactory = this.chatInboxNavigationViewModelFactory;
        if (chatInboxNavigationViewModelFactory != null) {
            return chatInboxNavigationViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("chatInboxNavigationViewModelFactory");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:16:0x0087  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.chat.presentation.activities.ChatActivity, com.go.disney.disneycruise.chat.presentation.activities.DclChatActivity, com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        String string;
        ChatScreen chatScreen;
        super.onCreate(savedInstanceState);
        this.backCallback = new OnBackPressedCallback() { // from class: com.go.disney.disneycruise.chat.presentation.activities.ChatInboxActivity.onCreate.1
            {
                super(true);
            }

            public void handleOnBackPressed() {
                ChatInboxActivity.this.handleBackPressed();
            }
        };
        OnBackPressedDispatcher onBackPressedDispatcher = getOnBackPressedDispatcher();
        OnBackPressedCallback onBackPressedCallback = this.backCallback;
        ChatInboxNavigationViewModel chatInboxNavigationViewModel = null;
        if (onBackPressedCallback == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backCallback");
            onBackPressedCallback = null;
        }
        onBackPressedDispatcher.addCallback(this, onBackPressedCallback);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.chat.di.ChatComponentProvider");
        ((ChatComponentProvider) application).getChatComponent().inject(this);
        this.chatInboxNavigationViewModel = (ChatInboxNavigationViewModel) ViewModelProviders.of(this, getChatInboxNavigationViewModelFactory()).get(ChatInboxNavigationViewModel.class);
        applyWhiteStatusBar();
        DclBaseActivity.applySystemBarInsets$default(this, 0, 1, null);
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            string = null;
        } else {
            if (extras.get("launch_screen_type") != null) {
                Object obj = extras.get("launch_screen_type");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.go.disney.disneycruise.chat.presentation.activities.ChatInboxActivity.ChatScreen");
                chatScreen = (ChatScreen) obj;
            } else {
                chatScreen = ChatScreen.CHAT_INBOX;
            }
            this.fragmentToOpen = chatScreen;
            if (extras.get("chatId") == null || Intrinsics.areEqual(extras.get("chatId"), "notificationsGroup")) {
                string = null;
            } else {
                string = extras.getString("chatId", "");
                this.isFromPushNotification = true;
            }
        }
        ChatInboxNavigationViewModel chatInboxNavigationViewModel2 = this.chatInboxNavigationViewModel;
        if (chatInboxNavigationViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatInboxNavigationViewModel");
            chatInboxNavigationViewModel2 = null;
        }
        chatInboxNavigationViewModel2.getChatInboxViewStateLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.activities.ChatInboxActivity$$ExternalSyntheticLambda0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj2) throws NoWhenBranchMatchedException {
                ChatInboxActivity.onCreate$lambda$1(this.f$0, (ChatInboxViewState) obj2);
            }
        });
        showHeader(8);
        if (string != null) {
            ChatInboxNavigationViewModel chatInboxNavigationViewModel3 = this.chatInboxNavigationViewModel;
            if (chatInboxNavigationViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chatInboxNavigationViewModel");
            } else {
                chatInboxNavigationViewModel = chatInboxNavigationViewModel3;
            }
            chatInboxNavigationViewModel.validateViewStatesByChatId(string);
            return;
        }
        setDefaultNavigation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onCreate$lambda$1(ChatInboxActivity chatInboxActivity, ChatInboxViewState chatInboxViewState) throws NoWhenBranchMatchedException {
        chatInboxActivity.setDefaultNavigation();
        if (chatInboxViewState instanceof ChatInboxViewState.Chat) {
            chatInboxActivity.getNavigator().navigateTo(ChatFragment.getNavigationEntry(((ChatInboxViewState.Chat) chatInboxViewState).getChatId(), null));
        } else if (chatInboxViewState instanceof ChatInboxViewState.WorkgroupInChat) {
            chatInboxActivity.manageWorkgroupInChat((ChatInboxViewState.WorkgroupInChat) chatInboxViewState);
        } else {
            if (!(chatInboxViewState instanceof ChatInboxViewState.WorkgroupInQueue)) {
                throw new NoWhenBranchMatchedException();
            }
            chatInboxActivity.manageWorkgroupInQueue((ChatInboxViewState.WorkgroupInQueue) chatInboxViewState);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void openFragment() throws NoWhenBranchMatchedException {
        ChatScreen chatScreen = this.fragmentToOpen;
        if (chatScreen == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentToOpen");
            chatScreen = null;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[chatScreen.ordinal()];
        if (i == 1) {
            getNavigator().navigateTo(ChatInboxFragment.getNavigationEntry(this.isFromPushNotification));
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (!isAdultAndAuthenticatedUser()) {
                getNavigator().navigateTo(GuestServicesErrorFragment.INSTANCE.getNavigationEntry());
            } else {
                getNavigator().navigateTo(DeskSelectionFragment.INSTANCE.getNavigationEntry());
            }
        }
    }

    private final boolean isAdultAndAuthenticatedUser() {
        return ((ChatActivity) this).guestData.isAuthenticated() && ((ChatActivity) this).guestData.isAdult();
    }

    private final void manageWorkgroupInQueue(ChatInboxViewState.WorkgroupInQueue workgroupInQueue) {
        getNavigator().navigateTo(InterstitialQueueFragment.INSTANCE.getNavigationEntry(workgroupInQueue.getId()));
    }

    private final void manageWorkgroupInChat(ChatInboxViewState.WorkgroupInChat workgroupInChat) {
        getNavigator().navigateTo(ChatFragment.getNavigationEntry(workgroupInChat.getChatId(), workgroupInChat.getName()));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void setDefaultNavigation() throws NoWhenBranchMatchedException {
        if (getSupportFragmentManager().findFragmentById(R$id.fragment_container) == null) {
            openFragment();
        } else if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
            getSupportFragmentManager().popBackStackImmediate(getSupportFragmentManager().getBackStackEntryAt(0).getName(), 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleBackPressed() {
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R$id.fragment_container);
        if (fragmentFindFragmentById instanceof ChatFragment) {
            ChatFragment chatFragment = (ChatFragment) fragmentFindFragmentById;
            if (chatFragment.isKeyboardShowing()) {
                chatFragment.hideKeyboard();
                return;
            }
        }
        ChatScreen chatScreen = this.fragmentToOpen;
        ChatScreen chatScreen2 = null;
        if (chatScreen == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentToOpen");
            chatScreen = null;
        }
        ChatScreen chatScreen3 = ChatScreen.DESK_SELECTION;
        if ((chatScreen == chatScreen3 && (fragmentFindFragmentById instanceof DeskSelectionFragment)) || (fragmentFindFragmentById instanceof GuestServicesErrorFragment)) {
            finish();
            return;
        }
        if (getSupportFragmentManager().getBackStackEntryCount() >= 2) {
            FragmentManager.BackStackEntry backStackEntryAt = getSupportFragmentManager().getBackStackEntryAt(0);
            Intrinsics.checkNotNullExpressionValue(backStackEntryAt, "getBackStackEntryAt(...)");
            getSupportFragmentManager().popBackStackImmediate(backStackEntryAt.getName(), 1);
            ChatScreen chatScreen4 = this.fragmentToOpen;
            if (chatScreen4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragmentToOpen");
            } else {
                chatScreen2 = chatScreen4;
            }
            if (chatScreen2 == chatScreen3) {
                getNavigator().navigateTo(ChatInboxFragment.getNavigationEntry(this.isFromPushNotification));
                this.fragmentToOpen = ChatScreen.CHAT_INBOX;
                return;
            }
            return;
        }
        OnBackPressedCallback onBackPressedCallback = this.backCallback;
        if (onBackPressedCallback == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backCallback");
            onBackPressedCallback = null;
        }
        onBackPressedCallback.setEnabled(false);
        getOnBackPressedDispatcher().onBackPressed();
        ChatScreen chatScreen5 = this.backCallback;
        if (chatScreen5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backCallback");
        } else {
            chatScreen2 = chatScreen5;
        }
        chatScreen2.setEnabled(true);
    }

    /* JADX INFO: compiled from: ChatInboxActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/activities/ChatInboxActivity$Companion;", "", "<init>", "()V", "LAUNCH_SCREEN_TYPE", "", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "context", "Landroid/content/Context;", "screenToOpen", "Lcom/go/disney/disneycruise/chat/presentation/activities/ChatInboxActivity$ChatScreen;", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final NavigationEntry<?> getNavigationEntry(Context context, ChatScreen screenToOpen) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(screenToOpen, "screenToOpen");
            Intent intent = new Intent(context, (Class<?>) ChatInboxActivity.class);
            intent.putExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, true);
            intent.putExtra("launch_screen_type", screenToOpen);
            IntentNavigationEntry intentNavigationEntryBuild = new IntentNavigationEntry.Builder(intent).withAnimations(new NavigationEntry.CustomAnimations(R.anim.pull_up_from_bottom, R.anim.do_nothing)).withLoginCheck().build();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryBuild, "build(...)");
            return intentNavigationEntryBuild;
        }
    }
}
