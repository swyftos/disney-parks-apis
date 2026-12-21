package com.go.disney.disneycruise.chat.presentation.fragments;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.navigation.DclStackActivityType;
import com.go.disney.disneycruise.app.navigation.HeaderListener;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.R$drawable;
import com.go.disney.disneycruise.chat.R$id;
import com.go.disney.disneycruise.chat.R$layout;
import com.go.disney.disneycruise.chat.R$string;
import com.go.disney.disneycruise.chat.analytics.ChatAnalytics;
import com.go.disney.disneycruise.chat.di.ChatComponent;
import com.go.disney.disneycruise.chat.di.ChatComponentProvider;
import com.go.disney.disneycruise.chat.feature.guestmessaging.di.DclOnBoardGuestMessagingComponent;
import com.go.disney.disneycruise.chat.feature.guestmessaging.di.DclOnBoardGuestMessagingComponentProvider;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterActivity;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterTutorialActivity;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.viewmodel.PreferenceCenterViewModel;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.viewmodel.PreferenceCenterViewModelFactory;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.ViewPagerConversationsListAdapter;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatInboxViewModel;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatInboxViewModelFactory;
import com.go.disney.disneycruise.common.view.CollapsableEntryPointCta;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;
import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatInboxFragment extends DclFragment implements ViewPagerConversationsListAdapter.TabClickListener {
    private Button btnLegalCopyCTA;
    private ChatAnalytics chatAnalytics;
    private FloatingActionButton chatComposeButton;
    private TextView chatIdTextView;
    private ChatInboxViewModel chatInboxViewModel;
    private CollapsableEntryPointCta collapsableEntryPointCta;
    private Intent editNicknameIntent;
    private GuestData guestData;
    private HeaderListener headerListener;
    private boolean isFromPushNotification = false;
    private ConstraintLayout layoutChatCopyLegal;
    private ConstraintLayout layoutHeaderContent;
    private ChatConversationsListFragment messageChatConversationListFragment;
    private ConstraintLayout nicknameContainer;
    private TextView nicknameTextView;
    private ChatConversationsListFragment notificationChatConversationListFragment;
    private PreferenceCenterViewModel preferenceCenterViewModel;
    protected RemoteConfig remoteConfig;
    private TextView rightActionChatButton;
    private TabLayout tabLayout;
    private TextView upNavigationChatButton;
    private ViewPager viewPager;
    private ViewPagerConversationsListAdapter viewPagerAdapter;

    public static ChatInboxFragment newInstance(boolean isFromPushNotification) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("IS_FROM_PUSH_NOTIFICATION", isFromPushNotification);
        ChatInboxFragment chatInboxFragment = new ChatInboxFragment();
        chatInboxFragment.setArguments(bundle);
        return chatInboxFragment;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.isFromPushNotification = getArguments().getBoolean("IS_FROM_PUSH_NOTIFICATION");
        this.isFragmentViewCreated = false;
        ChatComponent chatComponent = ((ChatComponentProvider) requireActivity().getApplication()).getChatComponent();
        DclOnBoardGuestMessagingComponent dclOnBoardGuestMessagingComponent = ((DclOnBoardGuestMessagingComponentProvider) requireActivity().getApplication()).getDclOnBoardGuestMessagingComponent();
        ChatInboxViewModelFactory chatInboxViewModelFactoryProvideChatInboxViewModelFactory = chatComponent.provideChatInboxViewModelFactory();
        PreferenceCenterViewModelFactory preferenceCenterViewModelFactoryProvidePreferenceCenterViewModelFactory = dclOnBoardGuestMessagingComponent.providePreferenceCenterViewModelFactory();
        this.chatInboxViewModel = (ChatInboxViewModel) ViewModelProviders.of(this, chatInboxViewModelFactoryProvideChatInboxViewModelFactory).get(ChatInboxViewModel.class);
        this.preferenceCenterViewModel = (PreferenceCenterViewModel) ViewModelProviders.of(this, preferenceCenterViewModelFactoryProvidePreferenceCenterViewModelFactory).get(PreferenceCenterViewModel.class);
        this.guestData = chatComponent.provideGuestData();
        this.remoteConfig = chatComponent.provideRemoteConfig();
        this.chatAnalytics = chatComponent.provideChatAnalytics();
        this.editNicknameIntent = chatComponent.provideEditNicknameIntent();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R$layout.fragment_chat_inbox, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.nicknameContainer = view.findViewById(R$id.nicknameContainer);
        this.chatIdTextView = (TextView) view.findViewById(R$id.chat_id_title_text_view);
        this.chatComposeButton = view.findViewById(R$id.chat_compose_button);
        this.upNavigationChatButton = (TextView) view.findViewById(R$id.upNavigationChatButton);
        this.rightActionChatButton = (TextView) view.findViewById(R$id.rightActionChatButton);
        this.collapsableEntryPointCta = (CollapsableEntryPointCta) view.findViewById(R$id.entry_point_cta);
        this.nicknameTextView = (TextView) view.findViewById(R$id.editNickname);
        this.tabLayout = view.findViewById(R$id.conversations_tabLayout_view);
        this.viewPager = view.findViewById(R$id.conversations_viewpager_view);
        this.layoutChatCopyLegal = view.findViewById(R$id.layoutChatCopyLegal);
        this.layoutHeaderContent = view.findViewById(R$id.layoutHeaderContent);
        this.btnLegalCopyCTA = (Button) view.findViewById(R$id.btnLegalCopyCTA);
        setupTabLayout();
        bindGuestNickname();
        if (this.preferenceCenterViewModel.showPreferenceCenterTutorial().booleanValue() && !this.isFromPushNotification && !this.preferenceCenterViewModel.isPreferenceCenterTutorialAcknowledged() && !this.preferenceCenterViewModel.isPreferenceCenterTutorialBeingPresented()) {
            this.preferenceCenterViewModel.setPreferenceCenterTutorialBeingPresented(true);
            showPreferencesTutorial(this.preferenceCenterViewModel.showPreferenceCenterTutorial());
        }
        setOnClickListeners();
        createObservers();
    }

    private void setOnClickListeners() {
        this.btnLegalCopyCTA.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatInboxFragment$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$setOnClickListeners$0(view);
            }
        });
        this.nicknameContainer.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatInboxFragment$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$setOnClickListeners$1(view);
            }
        });
        this.chatComposeButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatInboxFragment$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$setOnClickListeners$2(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setOnClickListeners$0(View view) {
        this.chatInboxViewModel.legalCopyDismissed();
        animateOutLegalCopy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setOnClickListeners$1(View view) {
        if (this.editNicknameIntent != null) {
            trackEditNameAction();
            startSecondLevelActivityForResult(this.editNicknameIntent, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setOnClickListeners$2(View view) {
        navigateToComposeChat();
    }

    private void createObservers() {
        this.chatInboxViewModel.getVirtualGuestServicesChatEnabled().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatInboxFragment$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                this.f$0.initVirtualGuestServicesChatEntryPoint((Boolean) obj);
            }
        });
        this.chatInboxViewModel.validateVirtualGuestServicesEntryChatEnabled();
        this.chatInboxViewModel.getVirtualGuestServicesEntryPointTitle().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatInboxFragment$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                this.f$0.initVirtualGuestServicesEntryPointTitle((String) obj);
            }
        });
        this.chatInboxViewModel.getVirtualGuestServicesEntryPointSubtitle().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatInboxFragment$$ExternalSyntheticLambda3
            public final void onChanged(Object obj) {
                this.f$0.initVirtualGuestServicesEntryPointSubtitle((String) obj);
            }
        });
        this.chatInboxViewModel.getVirtualGuestServicesEntryPointInfo();
        this.chatInboxViewModel.getChatIdLiveData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatInboxFragment$$ExternalSyntheticLambda4
            public final void onChanged(Object obj) {
                this.f$0.lambda$createObservers$3((String) obj);
            }
        });
        this.chatInboxViewModel.getShowMessagesAtTop().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatInboxFragment$$ExternalSyntheticLambda5
            public final void onChanged(Object obj) {
                this.f$0.lambda$createObservers$4((Boolean) obj);
            }
        });
        this.chatInboxViewModel.getScrollMessagesToTop().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatInboxFragment$$ExternalSyntheticLambda6
            public final void onChanged(Object obj) {
                this.f$0.lambda$createObservers$5((Boolean) obj);
            }
        });
        this.chatInboxViewModel.getScrollNotificationsToTop().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatInboxFragment$$ExternalSyntheticLambda7
            public final void onChanged(Object obj) {
                this.f$0.lambda$createObservers$6((Boolean) obj);
            }
        });
        this.chatInboxViewModel.getAreAllMessagesRead().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatInboxFragment$$ExternalSyntheticLambda8
            public final void onChanged(Object obj) {
                this.f$0.lambda$createObservers$7((Boolean) obj);
            }
        });
        this.chatInboxViewModel.getAreAllNotificationsRead().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatInboxFragment$$ExternalSyntheticLambda9
            public final void onChanged(Object obj) {
                this.f$0.lambda$createObservers$8((Boolean) obj);
            }
        });
        this.chatInboxViewModel.getTabSelected().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatInboxFragment$$ExternalSyntheticLambda10
            public final void onChanged(Object obj) {
                this.f$0.lambda$createObservers$9((Integer) obj);
            }
        });
        this.preferenceCenterViewModel.getPreferenceCenterCTAVisibilityLiveData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatInboxFragment$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                this.f$0.lambda$createObservers$10((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createObservers$3(String str) {
        this.chatIdTextView.setText(getString(R$string.chat_id_title_text, new Object[]{str}));
        setChatIdAccessibility(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createObservers$4(Boolean bool) {
        if (bool.booleanValue()) {
            showMessagesAtTop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createObservers$5(Boolean bool) {
        if (bool.booleanValue()) {
            scrollMessageTabToTop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createObservers$6(Boolean bool) {
        if (bool.booleanValue()) {
            scrollNotificationTabToTop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createObservers$7(Boolean bool) {
        updateMessageTabIcon(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createObservers$8(Boolean bool) {
        updateNotificationTabIcon(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createObservers$9(Integer num) {
        onTabSelected(num.intValue());
    }

    private void checkLegalCopyState() {
        boolean zIsFirstTimeChatInboxOpen = this.chatInboxViewModel.isFirstTimeChatInboxOpen();
        if (zIsFirstTimeChatInboxOpen && !this.preferenceCenterViewModel.isPreferenceCenterTutorialBeingPresented() && !this.isFromPushNotification) {
            this.chatInboxViewModel.firstTimeChatInboxOpen();
            this.layoutHeaderContent.setLayoutTransition(new LayoutTransition());
            this.layoutChatCopyLegal.postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatInboxFragment$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.animateEnterLegalCopy();
                }
            }, 700L);
        } else if (this.chatInboxViewModel.isLegalCopyDismissed()) {
            this.layoutChatCopyLegal.setVisibility(8);
        } else if (!zIsFirstTimeChatInboxOpen) {
            this.layoutChatCopyLegal.setVisibility(0);
        }
        this.isFromPushNotification = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateEnterLegalCopy() {
        this.layoutChatCopyLegal.setVisibility(0);
    }

    private void animateOutLegalCopy() {
        if (this.layoutHeaderContent.getLayoutTransition() == null) {
            this.layoutHeaderContent.setLayoutTransition(new LayoutTransition());
        }
        this.layoutChatCopyLegal.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initVirtualGuestServicesEntryPointTitle(String title) {
        if (Strings.isNullOrEmpty(title)) {
            return;
        }
        this.collapsableEntryPointCta.setTitleText(title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initVirtualGuestServicesEntryPointSubtitle(String subtitle) {
        if (Strings.isNullOrEmpty(subtitle)) {
            return;
        }
        this.collapsableEntryPointCta.setSubtitleText(subtitle);
    }

    private void setupTabLayout() {
        ArrayList arrayListNewArrayList = Lists.newArrayList(new Integer[]{Integer.valueOf(R$string.chat_inbox_conversations_tab_header), Integer.valueOf(R$string.chat_inbox_notifications_tab_header)});
        ArrayList arrayListNewArrayList2 = Lists.newArrayList(new Integer[]{Integer.valueOf(R$drawable.ic_messages_icon_on), Integer.valueOf(R$drawable.ic_notifications_icon_on)});
        ArrayList arrayListNewArrayList3 = Lists.newArrayList(new Integer[]{Integer.valueOf(R$drawable.ic_messages_icon), Integer.valueOf(R$drawable.ic_notifications_icon)});
        if (this.messageChatConversationListFragment == null) {
            this.messageChatConversationListFragment = ChatConversationsListFragment.newInstance(ChatType.MESSAGES);
        }
        if (this.notificationChatConversationListFragment == null) {
            this.notificationChatConversationListFragment = ChatConversationsListFragment.newInstance(ChatType.NOTIFICATIONS);
        }
        ViewPagerConversationsListAdapter viewPagerConversationsListAdapter = new ViewPagerConversationsListAdapter(getChildFragmentManager(), this, getContext(), arrayListNewArrayList, arrayListNewArrayList3, arrayListNewArrayList2, Lists.newArrayList(new DclFragment[]{this.messageChatConversationListFragment, this.notificationChatConversationListFragment}));
        this.viewPagerAdapter = viewPagerConversationsListAdapter;
        this.viewPager.setAdapter(viewPagerConversationsListAdapter);
        this.viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatInboxFragment.1
            public void onPageScrollStateChanged(int state) {
            }

            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            public void onPageSelected(int position) {
                if (ChatInboxFragment.this.isResumed()) {
                    ChatInboxFragment.this.chatInboxViewModel.trackTabState(position);
                }
                ChatInboxFragment.this.chatInboxViewModel.tabSelected(position);
            }
        });
        this.tabLayout.setupWithViewPager(this.viewPager);
        initTabs();
    }

    private void initTabs() {
        for (int i = 0; i < this.tabLayout.getTabCount(); i++) {
            this.tabLayout.getTabAt(i).setCustomView(this.viewPagerAdapter.getTabView(i));
        }
        this.chatInboxViewModel.tabSelected(0);
        this.viewPagerAdapter.updateTabTextAppearance(0);
    }

    private void updateMessageTabIcon(boolean isAllRead) {
        updateTabIcon(0, isAllRead);
    }

    private void updateNotificationTabIcon(boolean isAllRead) {
        updateTabIcon(1, isAllRead);
    }

    private void updateTabIcon(int tabPosition, boolean isAllRead) {
        this.tabLayout.getTabAt(tabPosition).setContentDescription(this.viewPagerAdapter.getTabContentDescription(tabPosition, isAllRead));
        this.viewPagerAdapter.updateTabIcon(tabPosition, isAllRead);
    }

    private void onTabSelected(int tabPosition) {
        this.viewPagerAdapter.updateTabTextAppearance(tabPosition);
    }

    private void showMessagesAtTop() {
        this.viewPager.setCurrentItem(0);
        this.messageChatConversationListFragment.goToTopChatList();
    }

    private void scrollMessageTabToTop() {
        this.messageChatConversationListFragment.scrollTopOfChatList();
    }

    private void scrollNotificationTabToTop() {
        this.notificationChatConversationListFragment.scrollTopOfChatList();
    }

    public void initVirtualGuestServicesChatEntryPoint(Boolean enabled) {
        if (enabled.booleanValue()) {
            this.collapsableEntryPointCta.setCollapsedState(this.chatInboxViewModel.getEntryPointStatus());
            this.collapsableEntryPointCta.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatInboxFragment$$ExternalSyntheticLambda17
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$initVirtualGuestServicesChatEntryPoint$11(view);
                }
            });
            this.collapsableEntryPointCta.setVisibility(0);
            return;
        }
        this.collapsableEntryPointCta.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initVirtualGuestServicesChatEntryPoint$11(View view) {
        this.chatAnalytics.trackChatNowAction();
        this.collapsableEntryPointCta.setCollapsedState(this.chatInboxViewModel.getEntryPointStatus());
        this.chatInboxViewModel.setEntryPointStatus(true);
        this.stackListener.stepToTheRight(DeskSelectionFragment.newInstance(false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof DclStackActivityType) {
            this.headerListener = (HeaderListener) context;
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onResume() {
        trackVirtualGuestServices();
        super.onResume();
        HeaderListener headerListener = this.headerListener;
        if (headerListener != null) {
            headerListener.showHeader(8);
            setHeaderButtonClickListener();
        }
        checkLegalCopyState();
        if (this.isFragmentViewCreated) {
            focusOnViewForAccessibility(this.upNavigationChatButton, 500L);
        } else {
            this.isFragmentViewCreated = true;
        }
        this.chatInboxViewModel.screenResumed();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onDestroy() {
        super.onDestroy();
        this.isFragmentViewCreated = false;
    }

    public void setHeaderButtonClickListener() {
        this.rightActionChatButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatInboxFragment$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$setHeaderButtonClickListener$12(view);
            }
        });
        this.upNavigationChatButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatInboxFragment$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$setHeaderButtonClickListener$13(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setHeaderButtonClickListener$12(View view) {
        trackPreferenceCenterTapAction();
        navigateToPreferences();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setHeaderButtonClickListener$13(View view) {
        requireActivity().finish();
    }

    private void bindGuestNickname() {
        String nickname = this.guestData.getNickname();
        this.nicknameTextView.setText(nickname);
        this.nicknameTextView.setContentDescription(getString(R$string.accessibility_chat_inbox_nickname, new Object[]{nickname}));
    }

    private void showPreferencesTutorial(Boolean visibility) {
        if (visibility == null || !visibility.booleanValue() || this.preferenceCenterViewModel.isTutorialBeingShown()) {
            return;
        }
        this.preferenceCenterViewModel.setTutorialBeingShown(true);
        startActivityForResult(new Intent(getContext(), (Class<?>) PreferenceCenterTutorialActivity.class), 25);
    }

    private void setChatIdAccessibility(String chatId) {
        this.chatIdTextView.setContentDescription(getString(R$string.accessibility_chat_id, new Object[]{chatId.replace("", ", ").trim()}));
    }

    private void trackPreferenceCenterTapAction() {
        this.chatAnalytics.trackPreferenceCenterTapAction();
    }

    private void trackEditNameAction() {
        this.chatAnalytics.trackEditNameAction();
    }

    private void navigateToComposeChat() {
        if (this.stackListener != null) {
            this.chatAnalytics.trackCNewChatAction();
            this.stackListener.stepToTheRight(ChatFragment.newInstance(""));
        }
    }

    private void navigateToPreferences() {
        startSecondLevelActivity(new Intent(getContext(), (Class<?>) PreferenceCenterActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setPreferenceCenterCtaVisibility, reason: merged with bridge method [inline-methods] */
    public void lambda$createObservers$10(Boolean visibility) {
        this.rightActionChatButton.setVisibility((visibility == null || !visibility.booleanValue()) ? 8 : 0);
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (25 == resultCode) {
            this.preferenceCenterViewModel.setPreferenceCenterTutorialAcknowledged();
            this.preferenceCenterViewModel.setPreferenceCenterTutorialBeingPresented(false);
        } else if (resultCode == -1 && requestCode == 0) {
            bindGuestNickname();
        }
    }

    private void trackVirtualGuestServices() {
        ChatConversationsListFragment chatConversationsListFragment = this.messageChatConversationListFragment;
        if (chatConversationsListFragment == null || !chatConversationsListFragment.isContactOptionsVisible()) {
            if (this.collapsableEntryPointCta.getVisibility() == 0) {
                this.chatAnalytics.trackVirtualGuestServicesAction();
            }
            this.chatInboxViewModel.trackMessageTabState();
        }
    }

    @Override // com.go.disney.disneycruise.chat.presentation.ui.adapters.ViewPagerConversationsListAdapter.TabClickListener
    public void onTabClickListener(int position) {
        this.chatInboxViewModel.tabClicked(position);
    }

    public static NavigationEntry<Fragment> getNavigationEntry(boolean isFromPushNotification) {
        return new FragmentNavigationEntry.Builder(newInstance(isFromPushNotification)).withContainerId(com.go.disney.disneycruise.R$id.fragment_container).noPush().build();
    }
}
