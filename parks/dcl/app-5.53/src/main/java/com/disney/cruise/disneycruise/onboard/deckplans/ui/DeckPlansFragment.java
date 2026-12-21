package com.disney.cruise.disneycruise.onboard.deckplans.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.onboard.authentication.AuthenticationActivity;
import com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponentProvider;
import com.disney.cruise.disneycruise.viewmodels.AuthenticationStatusViewModel;
import com.disney.cruise.disneycruise.viewmodels.ChatViewModel;
import com.disney.cruise.disneycruise.viewmodels.ChatViewModelFactory;
import com.disney.cruise.disneycruise.views.DeactivatedMinorDialog;
import com.disney.cruise.disneycruise.widget.ChatIconView;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.chat.di.ChatComponent;
import com.go.disney.disneycruise.chat.presentation.activities.ChatInboxActivity;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.analytics.DeckPlansAnalytics;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.widget.HeaderView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DeckPlansFragment extends com.go.disney.disneycruise.onboard.content.feature.deckplans.ui.DeckPlansFragment {
    private AuthenticationStatusViewModel authenticationStatusViewModel;
    private ChatIconView chatIconView;
    private DeckPlansAnalytics deckPlansAnalytics;
    private DclOnBoardCommonsComponent onBoardCommonsComponent;
    private boolean showBackButton = false;

    public static DeckPlansFragment newInstance() {
        return new DeckPlansFragment();
    }

    public static DeckPlansFragment newInstance(String deckId, boolean showBackBtn, String cmp, boolean isFromDeepLink) {
        Bundle bundle = new Bundle();
        bundle.putString("key_deck_id", deckId);
        bundle.putBoolean("key_show_back_button", showBackBtn);
        bundle.putString("cmp", cmp);
        bundle.putBoolean("from_deep_link", isFromDeepLink);
        DeckPlansFragment deckPlansFragment = new DeckPlansFragment();
        deckPlansFragment.setArguments(bundle);
        return deckPlansFragment;
    }

    public void onCreate(Bundle savedInstanceState) {
        if (getArguments() != null) {
            String string = getArguments().getString("key_deck_id");
            this.showBackButton = getArguments().getBoolean("key_show_back_button");
            int i = Integer.parseInt(string);
            if (i >= 0) {
                ((com.go.disney.disneycruise.onboard.content.feature.deckplans.ui.DeckPlansFragment) this).initialIndex = Integer.valueOf(i);
            }
        }
        super.onCreate(savedInstanceState);
        this.onBoardCommonsComponent = requireActivity().getApplication().getDclOnBoardCommonsComponent();
        this.deckPlansAnalytics = getActivity().getApplication().getDclOnBoardContentComponent().newDclOnBoardDeckPlansComponent().provideDeckPlansAnalytics();
        AuthenticationStatusViewModel authenticationStatusViewModel = (AuthenticationStatusViewModel) ViewModelProviders.of(this, ((DclOnBoardAuthenticationComponentProvider) getActivity().getApplication()).getDclOnBoardAuthenticationComponent().provideMinorStatusViewModelFactory()).get(AuthenticationStatusViewModel.class);
        this.authenticationStatusViewModel = authenticationStatusViewModel;
        authenticationStatusViewModel.getGuestStateLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.onboard.deckplans.ui.DeckPlansFragment$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                this.f$0.onGuestStateChanged((AuthenticationStatusViewModel.UserAuthenticationState) obj);
            }
        });
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R$layout.fragment_deck_plans, container, false);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        HeaderView headerViewFindViewById = view.findViewById(R$id.deckPlansHeaderView);
        focusOnViewForAccessibility(headerViewFindViewById.getTitleTextView(), 550L);
        showLoader();
        if (this.showBackButton) {
            headerViewFindViewById.setUpNavigationButtonEnabled(true);
            headerViewFindViewById.setUpNavigationButtonAsCloseButton(true);
            headerViewFindViewById.setOnUpNavigationButtonClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.onboard.deckplans.ui.DeckPlansFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f$0.lambda$onViewCreated$0(view2);
                }
            });
        }
        ChatIconView chatIconView = (ChatIconView) view.findViewById(R$id.chatIconView);
        this.chatIconView = chatIconView;
        chatIconView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.onboard.deckplans.ui.DeckPlansFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$1(view2);
            }
        });
        initChatFlow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$0(View view) {
        requireActivity().onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$1(View view) {
        this.deckPlansAnalytics.trackDeckPlansChatAction();
        toggleChatIconClickable(false);
        this.authenticationStatusViewModel.refreshGuestState();
    }

    private void initChatFlow() {
        ChatComponent chatComponent = requireActivity().getApplication().getChatComponent();
        ((ChatViewModel) ViewModelProviders.of(this, new ChatViewModelFactory(chatComponent.provideChatMessageRepository(), this.onBoardCommonsComponent.provideGuestData(), this.onBoardCommonsComponent.provideRefreshSchedulerLiveData(), chatComponent.provideChatManager())).get(ChatViewModel.class)).getChatNotificationCounterLiveData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.cruise.disneycruise.onboard.deckplans.ui.DeckPlansFragment$$ExternalSyntheticLambda3
            public final void onChanged(Object obj) {
                this.f$0.lambda$initChatFlow$2((Integer) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initChatFlow$2(Integer num) {
        if (num != null) {
            this.chatIconView.setCounter(num.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onGuestStateChanged(Enum state) {
        toggleChatIconClickable(true);
        if (state == AuthenticationStatusViewModel.UserAuthenticationState.USER_NOT_AUTHENTICATED) {
            loadAuthentication();
        } else if (state == AuthenticationStatusViewModel.UserAuthenticationState.USER_AUTHENTICATED) {
            loadChat();
        } else {
            DeactivatedMinorDialog.show(getContext());
        }
    }

    private void toggleChatIconClickable(boolean enabled) {
        this.chatIconView.setClickable(enabled);
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 100 && resultCode == -1) {
            loadChat();
        }
    }

    public void updateCurrentItem(Integer index) {
        setCurrentItem(index);
    }

    private void loadAuthentication() {
        startSecondLevelActivityForResult(new Intent((Context) getActivity(), (Class<?>) AuthenticationActivity.class), 100);
    }

    private void loadChat() {
        startSecondLevelActivity(new Intent((Context) getActivity(), (Class<?>) ChatInboxActivity.class));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.disney.wdpro.aligator.FragmentNavigationEntry] */
    public static FragmentNavigationEntry getNavigationEntry() {
        return new FragmentNavigationEntry.Builder(newInstance()).withContainerId(R.id.fragment_container).withAnimations(new NavigationEntry.CustomAnimations(R$anim.slide_in_from_right, R$anim.slide_out_to_left, R$anim.slide_in_from_left, R$anim.slide_out_to_right)).build2();
    }
}
