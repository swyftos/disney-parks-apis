package com.go.disney.disneycruise.chat.presentation.fragments;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.Html;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.R$color;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.chat.R$id;
import com.go.disney.disneycruise.chat.R$layout;
import com.go.disney.disneycruise.chat.R$string;
import com.go.disney.disneycruise.chat.analytics.ChatAnalytics;
import com.go.disney.disneycruise.chat.data.database.entities.Contact;
import com.go.disney.disneycruise.chat.di.ChatComponentProvider;
import com.go.disney.disneycruise.chat.model.ChatItemMessage;
import com.go.disney.disneycruise.chat.model.ChatThreadInfo;
import com.go.disney.disneycruise.chat.model.ConversationContactState;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.ChatComposeAdapter;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.ContactListAutoCompleteAdapter;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.SentMessageHolder;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModel;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModelFactory;
import com.go.disney.disneycruise.chat.presentation.views.ChatAutoCompleteTextView;
import com.go.disney.disneycruise.chat.utils.BlockedWarningAnimationHelper;
import com.go.disney.disneycruise.chat.utils.ChatUtils;
import com.go.disney.disneycruise.onboard.data.guest.model.AccountStatus;
import com.go.disney.disneycruise.onboard.util.AccessibilityUtil;
import com.google.common.base.Strings;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.sticky.emokeyboard.EmoKeyboardEditText;
import com.sticky.emokeyboard.EmoKeyboardView;
import com.sticky.emokeyboard.KeyboardState;
import com.sticky.emokeyboard.KeyboardView;
import disney.com.stickies.lib.beans.Sticker;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smackx.chatstates.ChatState;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class ChatFragment extends DclFragment implements SentMessageHolder.SentMessageListener, View.OnLayoutChangeListener {
    private BlockedWarningAnimationHelper blockedWarningAnimationHelper;

    @Inject
    ChatAnalytics chatAnalytics;
    private ChatComposeAdapter chatComposeAdapter;
    private TextView chatStatusTextView;
    private ChatViewModel chatViewModel;

    @Inject
    ChatViewModelFactory chatViewModelFactory;
    private ContactListAutoCompleteAdapter contactListAutoCompleteAdapter;
    private RelativeLayout conversationNamesHeaderContainer;
    private TextView conversationNicknameTextView;
    private TextView detailsIcon;
    private EmoKeyboardEditText emoKeyboardEditText;
    private boolean isSystemChat;
    private EmoKeyboardView keyboard;
    private OnInteractionListener listener;
    private RelativeLayout lookupHeaderContainer;
    private ChatAutoCompleteTextView multiAutoComplete;
    private int oldListMessageSize;
    private RecyclerView recyclerView;
    private Button sendButton;
    private TextView systemContactIcon;
    private boolean textInputEnabled;
    private String workgroupName;
    private String chatId = "";
    private boolean isWorkgroupChat = false;

    public interface OnInteractionListener {
        void onAddContactsClicked();

        void onDetailIconClicked(String chatId, boolean groupChat);
    }

    public static ChatFragment newInstance(String chatId) {
        ChatFragment chatFragment = new ChatFragment();
        if (chatId != null) {
            Bundle bundle = new Bundle();
            bundle.putString("chatId", chatId);
            chatFragment.setArguments(bundle);
        }
        return chatFragment;
    }

    public static ChatFragment newInstance(String chatId, String workGroupName) {
        ChatFragment chatFragment = new ChatFragment();
        if (chatId != null) {
            Bundle bundle = new Bundle();
            bundle.putString("chatId", chatId);
            bundle.putString("workgroupName", workGroupName.replace(" ", ""));
            chatFragment.setArguments(bundle);
        }
        return chatFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof OnInteractionListener) {
            this.listener = (OnInteractionListener) context;
            return;
        }
        throw new RuntimeException(context.toString() + " must implement OnInteractionListener");
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((ChatComponentProvider) getActivity().getApplication()).getChatComponent().inject(this);
        this.chatComposeAdapter = new ChatComposeAdapter(this);
        this.chatViewModel = (ChatViewModel) ViewModelProviders.of(this, this.chatViewModelFactory).get(ChatViewModel.class);
        if (getArguments() != null) {
            this.chatId = getArguments().getString("chatId", "");
            String string = getArguments().getString("workgroupName", null);
            this.workgroupName = string;
            this.isWorkgroupChat = string != null;
        }
        this.chatViewModel.setChatId(this.chatId);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R$layout.fragment_chat, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.systemContactIcon = (TextView) view.findViewById(R$id.system_contact_icon);
        this.detailsIcon = (TextView) view.findViewById(R$id.details_icon);
        this.conversationNicknameTextView = (TextView) view.findViewById(R$id.conversation_nickname);
        this.chatStatusTextView = (TextView) view.findViewById(R$id.chat_status);
        this.lookupHeaderContainer = (RelativeLayout) view.findViewById(R$id.lookup_contact_header);
        this.conversationNamesHeaderContainer = (RelativeLayout) view.findViewById(R$id.chat_header_container);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R$id.blocked_contact_notification_container);
        this.multiAutoComplete = (ChatAutoCompleteTextView) view.findViewById(R$id.multi_autocomplete);
        EmoKeyboardView emoKeyboardView = (EmoKeyboardView) view.findViewById(R$id.keyboard);
        this.keyboard = emoKeyboardView;
        this.sendButton = (Button) emoKeyboardView.findViewById(R$id.send);
        this.emoKeyboardEditText = (EmoKeyboardEditText) this.keyboard.findViewById(R$id.txt_message);
        view.findViewById(R$id.add_icon).setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$0(view2);
            }
        });
        this.recyclerView = (RecyclerView) view.findViewById(R$id.chat_recycler);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.recyclerView.setAdapter(this.chatComposeAdapter);
        this.contactListAutoCompleteAdapter = new ContactListAutoCompleteAdapter(getContext(), R$layout.multi_auto_complete_view, this.chatViewModel);
        this.blockedWarningAnimationHelper = new BlockedWarningAnimationHelper(relativeLayout);
        if (!Strings.isNullOrEmpty(this.chatId)) {
            showContentLoadingDialog(R$string.misc_loading);
        }
        this.chatViewModel.getChatMessages().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$onViewCreated$1((List) obj);
            }
        });
        this.chatViewModel.getChatIdLiveData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$onViewCreated$2((String) obj);
            }
        });
        this.chatViewModel.getChatThreadInfoLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$onViewCreated$3((ChatThreadInfo) obj);
            }
        });
        this.chatViewModel.getSelectedContactsNicknameLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$onViewCreated$5((List) obj);
            }
        });
        this.chatViewModel.getSelectedContactsLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$onViewCreated$6((List) obj);
            }
        });
        this.chatViewModel.getConversationContactStateLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$onViewCreated$7((ConversationContactState) obj);
            }
        });
        this.chatViewModel.getChatConversationStatusLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment$$ExternalSyntheticLambda9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$onViewCreated$8((Boolean) obj);
            }
        });
        this.chatViewModel.getHasGroupChatContactsBlocked().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment$$ExternalSyntheticLambda10
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$onViewCreated$9((Boolean) obj);
            }
        });
        this.chatViewModel.getComposingLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment$$ExternalSyntheticLambda11
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.updateComposingDotsState((Pair) obj);
            }
        });
        this.chatViewModel.getLookupFinishedLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$onViewCreated$10((Boolean) obj);
            }
        });
        this.chatViewModel.getActiveChatIdLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$onViewCreated$11((String) obj);
            }
        });
        multiAutoCompleteViewSetup();
        emoKeyboardSetup();
        AccessibilityUtil.requestAccessibilityWindowsFocus(getActivity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$0(View view) {
        OnInteractionListener onInteractionListener = this.listener;
        if (onInteractionListener != null) {
            onInteractionListener.onAddContactsClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$1(List list) {
        this.chatComposeAdapter.setMessages(list);
        if (!CollectionsUtils.isNullOrEmpty(list) && !Message.Type.headline.name().equalsIgnoreCase(((ChatItemMessage) list.get(0)).getChatType()) && this.oldListMessageSize != list.size()) {
            scrollToLastMessage();
            this.oldListMessageSize = list.size();
        }
        hideContentLoadingDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$2(String str) {
        setBackgroundView(str, R$color.white);
        this.chatId = str;
        updateSendButtonVisibility(str);
        if (TextUtils.isEmpty(str)) {
            this.chatComposeAdapter.setMessages(new ArrayList());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$3(ChatThreadInfo chatThreadInfo) {
        if (chatThreadInfo != null) {
            bindHeader(chatThreadInfo);
            this.isSystemChat = chatThreadInfo.isSystemChat();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$5(final List list) {
        this.conversationNicknameTextView.post(new Runnable() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$onViewCreated$4(list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$4(List list) {
        try {
            this.conversationNicknameTextView.setText(ChatUtils.getEllipsizeText(list, this.conversationNicknameTextView.getPaint(), this.conversationNicknameTextView.getWidth()));
        } catch (StringIndexOutOfBoundsException e) {
            HashMap map = new HashMap();
            map.put("selectedContactsNicknames", list.toString());
            map.put("selectedContactsNicknamesTextWidth", Integer.valueOf(this.conversationNicknameTextView.getWidth()));
            this.chatViewModel.recordGetEllipsizeTextException(e, map);
            this.conversationNicknameTextView.setText(ChatUtils.joinList(list));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$6(List list) {
        if (list != null) {
            this.chatComposeAdapter.setContactListCount(list.size());
            this.multiAutoComplete.setContactList(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$7(ConversationContactState conversationContactState) {
        if (conversationContactState != null) {
            if (Message.Type.groupchat.name().equalsIgnoreCase(conversationContactState.getConversationType())) {
                blockKeyboard(Integer.valueOf(getGroupChatEditTextHint(conversationContactState)));
            } else {
                blockKeyboard(Integer.valueOf(getChatEditTextHint(conversationContactState)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$8(Boolean bool) {
        if (validateTypeChat(bool)) {
            this.keyboard.setVisibility(0);
            this.textInputEnabled = true;
        } else {
            this.keyboard.setVisibility(8);
            this.textInputEnabled = false;
        }
        trackState(this.chatViewModel.getSelectedContactsNicknameLiveData().getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$9(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        this.blockedWarningAnimationHelper.animate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$10(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        showHeader();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$11(String str) {
        LogInstrumentation.d(getClass().getSimpleName(), "getActiveChatIdLiveData");
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.chatViewModel.setActiveChatId(this.chatId);
        this.chatViewModel.setChatErrorAlreadyTracked(false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onPause() {
        this.chatViewModel.setActiveChatId("");
        this.chatViewModel.informPausedState();
        this.keyboard.getMessageEditText().setShowSoftInputOnFocus(true);
        getActivity().getWindow().setSoftInputMode(16);
        this.keyboard.hideCurrentKeyboard();
        super.onPause();
    }

    private void multiAutoCompleteViewSetup() {
        this.multiAutoComplete.setAdapter(this.contactListAutoCompleteAdapter);
        this.multiAutoComplete.setContactSelectedListener(new ChatAutoCompleteTextView.OnContactSelectedListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment.1
            @Override // com.go.disney.disneycruise.chat.presentation.views.ChatAutoCompleteTextView.OnContactSelectedListener
            public void onContactSelected(Contact contact) {
                ChatFragment.this.chatViewModel.selectContact(contact);
            }

            @Override // com.go.disney.disneycruise.chat.presentation.views.ChatAutoCompleteTextView.OnContactSelectedListener
            public void onContactUnSelected(Contact contact) {
                ChatFragment.this.chatViewModel.deselectContact(contact);
            }
        });
    }

    private void emoKeyboardSetup() {
        this.keyboard.setEmoEnabled(true);
        this.keyboard.setFragmentManager(getChildFragmentManager());
        this.sendButton.setVisibility(TextUtils.isEmpty(this.emoKeyboardEditText.getText()) ? 8 : 0);
        this.keyboard.setOnSendListener(new EmoKeyboardView.OnSendListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment.2
            @Override // com.sticky.emokeyboard.EmoKeyboardView.OnSendListener
            public void onSendSticker(Sticker sticker) {
            }

            @Override // com.sticky.emokeyboard.EmoKeyboardView.OnSendListener
            public void onSendMessage(Spannable message) {
                if (ChatFragment.this.conversationNamesHeaderContainer.getVisibility() == 4) {
                    ChatFragment.this.keyboard.clearMessageText();
                    ChatFragment.this.chatViewModel.setLookupFinishedLiveData();
                }
                ChatFragment.this.chatViewModel.informPausedState();
                ChatFragment.this.chatViewModel.sendMessage(message.toString());
                ChatFragment.this.trackMessageSentAction(message.toString(), ChatFragment.this.chatViewModel.getConversationTypeLiveData().getValue());
                ChatFragment.this.keyboard.getMessageEditText().setShowSoftInputOnFocus(true);
                ChatFragment.this.getActivity().getWindow().setSoftInputMode(16);
            }
        });
        this.keyboard.setKeyboardStateListener(new KeyboardView.KeyboardStateListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment.3
            @Override // com.sticky.emokeyboard.KeyboardView.KeyboardStateListener
            public void onShowKeyboardStateClick(KeyboardState state) {
                if (state.getId() == 1) {
                    ChatFragment.this.trackEmojiKeyboardOpenedAction();
                }
                ChatFragment.this.getActivity().getWindow().setSoftInputMode(32);
                ChatFragment.this.keyboard.getMessageEditText().setShowSoftInputOnFocus(false);
                ChatFragment.this.scrollToLastMessage();
            }

            @Override // com.sticky.emokeyboard.KeyboardView.KeyboardStateListener
            public void onShowSoftInputClick() {
                ChatFragment.this.getActivity().getWindow().setSoftInputMode(16);
                ChatFragment.this.keyboard.getMessageEditText().setShowSoftInputOnFocus(true);
            }
        });
        this.emoKeyboardEditText.addTextChangedListener(new TextWatcher() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment.4
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (TextUtils.isEmpty(s)) {
                    return;
                }
                ChatFragment.this.chatViewModel.informComposingState();
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                ChatFragment.this.chatViewModel.userStoppedTyping();
                if (ChatFragment.this.chatId != null) {
                    ChatFragment chatFragment = ChatFragment.this;
                    chatFragment.updateSendButtonVisibility(chatFragment.chatViewModel.getChatIdLiveData().getValue());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSendButtonVisibility(String chatId) {
        this.sendButton.setVisibility((TextUtils.isEmpty(chatId) || TextUtils.isEmpty(this.emoKeyboardEditText.getText())) ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scrollToLastMessage() {
        this.recyclerView.scrollToPosition(this.chatComposeAdapter.getItemCount() - 1);
    }

    private void setBackgroundView(String chatId, int resource) {
        if (TextUtils.isEmpty(chatId)) {
            this.recyclerView.setBackgroundColor(ContextCompat.getColor(getContext(), com.go.disney.disneycruise.R$color.luxlite_chrome_grey));
        } else {
            this.recyclerView.setBackgroundResource(resource);
        }
    }

    private void bindHeader(ChatThreadInfo chatThreadInfo) {
        this.chatStatusTextView.setVisibility((this.isWorkgroupChat || !(chatThreadInfo.isGroupChat() || chatThreadInfo.isSystemChat())) ? 8 : 0);
        String string = getString(R$string.chat_one_to_one_icon);
        if (chatThreadInfo.isSystemChat()) {
            this.chatStatusTextView.setText(chatThreadInfo.getChatStatusText());
        } else {
            this.keyboard.getMessageEditText().addOnLayoutChangeListener(this);
            string = getString(chatThreadInfo.getDetailIcon());
        }
        setupRightActionButton(string, chatThreadInfo);
        this.stackListener.updateRightActionButtonVisibility(0);
        this.systemContactIcon.setVisibility((chatThreadInfo.isSystemChat() || this.isWorkgroupChat) ? 0 : 8);
        this.conversationNamesHeaderContainer.setContentDescription(chatThreadInfo.getHeaderContentDescription(this.chatViewModel.getSelectedContactsNicknameLiveData().getValue()));
    }

    private void setupRightActionButton(String icon, final ChatThreadInfo chatThreadInfo) {
        this.detailsIcon.setVisibility((chatThreadInfo.isSystemChat() || this.isWorkgroupChat) ? 8 : 0);
        this.detailsIcon.setText(Html.fromHtml(icon));
        this.detailsIcon.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$setupRightActionButton$12(chatThreadInfo, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupRightActionButton$12(ChatThreadInfo chatThreadInfo, View view) {
        this.listener.onDetailIconClicked(this.chatId, chatThreadInfo.isGroupChat());
    }

    private void showHeader() {
        this.lookupHeaderContainer.setVisibility(8);
        this.conversationNamesHeaderContainer.setVisibility(0);
    }

    private int getGroupChatEditTextHint(ConversationContactState conversationContactState) {
        if (conversationContactState.isJoinedGroup()) {
            return -1;
        }
        return R$string.chat_group_guest_left;
    }

    private int getChatEditTextHint(ConversationContactState conversationContactState) {
        if (conversationContactState.isContactBlocked()) {
            return R$string.chat_keyboard_blocked_contact_hint;
        }
        if (AccountStatus.DEACTIVATED.name().toLowerCase().equals(conversationContactState.getStatus()) || AccountStatus.INACTIVE.name().toLowerCase().equals(conversationContactState.getStatus())) {
            return R$string.chat_message_keyboard_not_have_app_permissions;
        }
        return -1;
    }

    private void blockKeyboard(Integer resource) {
        if (resource.intValue() != -1) {
            this.keyboard.setEmoEnabled(false);
            this.keyboard.getMessageEditText().setEnabled(false);
            this.keyboard.getMessageEditText().setHint(getString(resource.intValue()));
        } else {
            this.keyboard.setEmoEnabled(true);
            this.keyboard.getMessageEditText().setEnabled(true);
            this.keyboard.getMessageEditText().setHint(getString(R$string.chat_message_hint));
        }
    }

    private void showWarningDialog(final ChatItemMessage message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        final CharSequence[] charSequenceArr = {getString(R$string.chat_message_failed_resend), getString(R$string.chat_message_failed_cancel)};
        builder.setTitle(R$string.chat_message_failed_alert_title).setCancelable(false).setItems(charSequenceArr, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment$$ExternalSyntheticLambda12
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showWarningDialog$13(charSequenceArr, message, dialogInterface, i);
            }
        });
        builder.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showWarningDialog$13(CharSequence[] charSequenceArr, ChatItemMessage chatItemMessage, DialogInterface dialogInterface, int i) {
        if (charSequenceArr[i] == charSequenceArr[0] && this.keyboard.getMessageEditText().isEnabled()) {
            this.chatViewModel.retrySendMessage(chatItemMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateComposingDotsState(final Pair<String, ChatState> pair) {
        if (pair == null) {
            this.chatComposeAdapter.hideComposingDots();
            return;
        }
        Boolean value = this.chatViewModel.getHasOneToOneChatContactsBlocked().getValue();
        if (((String) pair.first).equals(this.chatId) && (value == null || !value.booleanValue())) {
            if (AnonymousClass6.$SwitchMap$org$jivesoftware$smackx$chatstates$ChatState[((ChatState) pair.second).ordinal()] == 1) {
                this.chatComposeAdapter.showComposingDots();
                scrollToLastMessage();
                return;
            } else {
                this.chatComposeAdapter.hideComposingDots();
                return;
            }
        }
        this.chatComposeAdapter.hideComposingDots();
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment$6, reason: invalid class name */
    static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] $SwitchMap$org$jivesoftware$smackx$chatstates$ChatState;

        static {
            int[] iArr = new int[ChatState.values().length];
            $SwitchMap$org$jivesoftware$smackx$chatstates$ChatState = iArr;
            try {
                iArr[ChatState.composing.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public boolean validateTypeChat(Boolean value) {
        if (this.isSystemChat) {
            return false;
        }
        if (value == null || !this.isWorkgroupChat) {
            return true;
        }
        return value.booleanValue();
    }

    @Override // com.go.disney.disneycruise.chat.presentation.ui.adapters.SentMessageHolder.SentMessageListener
    public void onFailSentMessageClicked(ChatItemMessage message) {
        this.chatAnalytics.trackSendMessageRetryAction();
        showWarningDialog(message);
    }

    public boolean isKeyboardShowing() {
        return isAdded() && getChildFragmentManager().findFragmentById(R$id.frame_emo_keyboard) != null;
    }

    public void hideKeyboard() {
        this.keyboard.getMessageEditText().setShowSoftInputOnFocus(true);
        getActivity().getWindow().setSoftInputMode(16);
        this.keyboard.hideCurrentKeyboard();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
        scrollToLastMessage();
    }

    private void trackState(List<String> selectedContactsNicknames) {
        this.chatAnalytics.trackChatFragmentState(this.isSystemChat, !CollectionsUtils.isNullOrEmpty(selectedContactsNicknames) ? selectedContactsNicknames.size() : 0, this.workgroupName, this.textInputEnabled);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackEmojiKeyboardOpenedAction() {
        this.chatAnalytics.trackEmojiKeyboardOpened();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackMessageSentAction(String message, String chatType) {
        this.chatAnalytics.trackMessageSent(message, chatType, this.workgroupName);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public Animation onCreateAnimation(int transit, boolean enter, int nextAnim) {
        if (enter && (nextAnim == R$anim.slide_in_from_right || nextAnim == R$anim.do_nothing)) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(getActivity(), nextAnim);
            animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment.5
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    ChatFragment.this.fetchData();
                }
            });
            return animationLoadAnimation;
        }
        return super.onCreateAnimation(transit, enter, nextAnim);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchData() {
        this.chatViewModel.fetchData();
    }

    public static NavigationEntry<Fragment> getNavigationEntry(String chatId, String workGroupName) {
        ChatFragment chatFragmentNewInstance;
        if (workGroupName != null) {
            chatFragmentNewInstance = newInstance(chatId, workGroupName);
        } else {
            chatFragmentNewInstance = newInstance(chatId);
        }
        return new FragmentNavigationEntry.Builder(chatFragmentNewInstance).withContainerId(com.go.disney.disneycruise.R$id.fragment_container).withAnimations(new NavigationEntry.CustomAnimations(R$anim.slide_in_from_right, R$anim.slide_out_to_left, R$anim.slide_in_from_left, R$anim.slide_out_to_right)).build2();
    }
}
