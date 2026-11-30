package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.model.rules.Rule;
import com.disney.wdpro.family_and_friends_ui.model.rules.Rules;
import com.disney.wdpro.family_and_friends_ui.ui.view.AlertDialogFragment;
import com.disney.wdpro.family_and_friends_ui.ui.view.ProgressDialogFragment;
import com.disney.wdpro.family_and_friends_ui.util.AlertHelper;
import com.disney.wdpro.family_and_friends_ui.util.Constants;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.friendsservices.model.AccessClassificationType;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.PersonName;
import com.disney.wdpro.friendsservices.model.Profile;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.squareup.otto.Subscribe;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 =2\u00020\u0001:\u0002>=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010;\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006?"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/InviteFriendFragment;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "Landroid/view/View$OnClickListener;", "createInviteOnClick", "()Landroid/view/View$OnClickListener;", "", "checkRules", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$InviteRegisteredGuestEvent;", "event", "onInviteRegisteredGuest", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$InviteRegisteredGuestEvent;)V", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "friendManager", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "getFriendManager", "()Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "setFriendManager", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;)V", "Lcom/disney/wdpro/family_and_friends_ui/util/AlertHelper;", "alertHelper", "Lcom/disney/wdpro/family_and_friends_ui/util/AlertHelper;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/InviteFriendFragment$MepNavigation;", "mepNavigation", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/InviteFriendFragment$MepNavigation;", "mView", "Landroid/view/View;", "Lcom/disney/wdpro/friendsservices/model/Friend;", "friend", "Lcom/disney/wdpro/friendsservices/model/Friend;", "Landroid/widget/EditText;", "emailEditText", "Landroid/widget/EditText;", "Landroid/widget/TextView;", "sendInvitationTitle", "Landroid/widget/TextView;", "Landroid/widget/Button;", "inviteButton", "Landroid/widget/Button;", "Landroid/widget/RadioGroup;", "shareRadioGroup", "Landroid/widget/RadioGroup;", "suggestedFriend", "Z", "Companion", "MepNavigation", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class InviteFriendFragment extends com.disney.wdpro.commons.f {

    @NotNull
    public static final String PARAM_FRIEND = "friend";

    @NotNull
    private static final String PARAM_SUGGESTED = "suggested";
    private AlertHelper alertHelper;
    private EditText emailEditText;
    private Friend friend;

    @Inject
    public FriendManager friendManager;
    private Button inviteButton;
    private View mView;
    private MepNavigation mepNavigation;
    private TextView sendInvitationTitle;
    private RadioGroup shareRadioGroup;
    private boolean suggestedFriend;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/InviteFriendFragment$MepNavigation;", "", "navigateToFriendInviteFaq", "", "navigateBack", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface MepNavigation {
        void navigateBack();

        void navigateToFriendInviteFaq();
    }

    private final boolean checkRules() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Rules rules = new Rules(contextRequireContext);
        if (!this.suggestedFriend) {
            EditText editText = this.emailEditText;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("emailEditText");
                editText = null;
            }
            rules.addRule(editText, Rule.INSTANCE.regex(Constants.REGEX_EMAIL_PATTERN, R.array.family_and_friends_email_format));
        }
        return rules.validate();
    }

    private final View.OnClickListener createInviteOnClick() {
        return new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InviteFriendFragment.createInviteOnClick$lambda$0(this.a, view);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createInviteOnClick$lambda$0(InviteFriendFragment inviteFriendFragment, View view) {
        if (inviteFriendFragment.checkRules()) {
            Friend friend = inviteFriendFragment.friend;
            Friend friend2 = null;
            if (friend == null) {
                Intrinsics.throwUninitializedPropertyAccessException("friend");
                friend = null;
            }
            AccessClassificationType.Companion companion = AccessClassificationType.Companion;
            View view2 = inviteFriendFragment.mView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mView");
                view2 = null;
            }
            RadioGroup radioGroup = inviteFriendFragment.shareRadioGroup;
            if (radioGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shareRadioGroup");
                radioGroup = null;
            }
            Object tag = view2.findViewById(radioGroup.getCheckedRadioButtonId()).getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.String");
            friend.setAccessClassification(companion.getAccessClassificationType((String) tag));
            Profile profile = inviteFriendFragment.friend;
            if (profile == null) {
                Intrinsics.throwUninitializedPropertyAccessException("friend");
                profile = null;
            }
            EditText editText = inviteFriendFragment.emailEditText;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("emailEditText");
                editText = null;
            }
            profile.setEmail(editText.getText().toString());
            EditText editText2 = inviteFriendFragment.emailEditText;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("emailEditText");
                editText2 = null;
            }
            com.disney.wdpro.support.util.u.c(editText2);
            Profile profile2 = inviteFriendFragment.friend;
            if (profile2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("friend");
                profile2 = null;
            }
            if (profile2.getGuid() == null || inviteFriendFragment.suggestedFriend) {
                Friend friend3 = inviteFriendFragment.mepNavigation;
                if (friend3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mepNavigation");
                } else {
                    friend2 = friend3;
                }
                friend2.navigateBack();
            } else {
                AlertHelper alertHelper = inviteFriendFragment.alertHelper;
                if (alertHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("alertHelper");
                    alertHelper = null;
                }
                alertHelper.showProgressDialog();
                FriendManager friendManager = inviteFriendFragment.getFriendManager();
                Friend friend4 = inviteFriendFragment.friend;
                if (friend4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("friend");
                } else {
                    friend2 = friend4;
                }
                friendManager.inviteRegisteredGuest(friend2);
            }
            ((com.disney.wdpro.commons.f) inviteFriendFragment).analyticsHelper.i(inviteFriendFragment.getAnalyticsPageName(), InviteFriendFragment.class.getSimpleName(), new Map.Entry[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreateView$lambda$1$0(InviteFriendFragment inviteFriendFragment, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        View.OnClickListener onClickListenerCreateInviteOnClick = inviteFriendFragment.createInviteOnClick();
        Button button = inviteFriendFragment.inviteButton;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inviteButton");
            button = null;
        }
        onClickListenerCreateInviteOnClick.onClick(button);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$4$0(InviteFriendFragment inviteFriendFragment, View view) {
        MepNavigation mepNavigation = inviteFriendFragment.mepNavigation;
        if (mepNavigation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mepNavigation");
            mepNavigation = null;
        }
        mepNavigation.navigateToFriendInviteFaq();
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "tools/profile/familyfriends/managedfriend/profile/invite";
    }

    @NotNull
    public final FriendManager getFriendManager() {
        FriendManager friendManager = this.friendManager;
        if (friendManager != null) {
            return friendManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("friendManager");
        return null;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!(getActivity() instanceof MepNavigation)) {
            throw new ClassCastException(requireActivity().getClass().getName() + " must implement MepNavigation.");
        }
        MepNavigation activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.fragment.InviteFriendFragment.MepNavigation");
        this.mepNavigation = activity;
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ProgressDialogFragment.ProgressDialogManager progressDialogManager = new ProgressDialogFragment.ProgressDialogManager();
        com.disney.wdpro.analytics.k kVar = ((com.disney.wdpro.commons.f) this).analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(kVar, "analyticsHelper");
        this.alertHelper = new AlertHelper(parentFragmentManager, contextRequireContext, progressDialogManager, kVar);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider");
        ((FriendsUIComponentProvider) application).getFriendsComponent().inject(this);
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_my_account_family_and_friends_invite_friend, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.mView = viewInflate;
        requireActivity().setTitle(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.friend_and_family_title_invite_to_plan, new String[0]));
        Bundle bundleRequireArguments = requireArguments();
        bundleRequireArguments.setClassLoader(InviteFriendFragment.class.getClassLoader());
        Object obj = bundleRequireArguments.get("friend");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.friendsservices.model.Friend");
        this.friend = (Friend) obj;
        this.suggestedFriend = bundleRequireArguments.getBoolean(PARAM_SUGGESTED);
        View view = this.mView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view = null;
        }
        View viewFindViewById = view.findViewById(R.id.txt_email);
        EditText editText = (EditText) viewFindViewById;
        editText.setVisibility(this.suggestedFriend ? 8 : 0);
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.z
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return InviteFriendFragment.onCreateView$lambda$1$0(this.a, textView, i, keyEvent);
            }
        });
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "apply(...)");
        this.emailEditText = editText;
        View view2 = this.mView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view2 = null;
        }
        View viewFindViewById2 = view2.findViewById(R.id.txt_send_invitation_title);
        TextView textView = (TextView) viewFindViewById2;
        textView.setVisibility(this.suggestedFriend ? 8 : 0);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "apply(...)");
        this.sendInvitationTitle = textView;
        View view3 = this.mView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view3 = null;
        }
        View viewFindViewById3 = view3.findViewById(R.id.btn_invite);
        Button button = (Button) viewFindViewById3;
        button.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(button.getContext(), R.array.family_and_friends_send_invitation, new String[0]));
        button.setOnClickListener(createInviteOnClick());
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "apply(...)");
        this.inviteButton = button;
        View view4 = this.mView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view4 = null;
        }
        View viewFindViewById4 = view4.findViewById(R.id.radio_share_select);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.shareRadioGroup = (RadioGroup) viewFindViewById4;
        View view5 = this.mView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view5 = null;
        }
        view5.findViewById(R.id.what_can_we_see_on_invite).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                InviteFriendFragment.onCreateView$lambda$4$0(this.a, view6);
            }
        });
        View view6 = this.mView;
        if (view6 != null) {
            return view6;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mView");
        return null;
    }

    @Subscribe
    public final void onInviteRegisteredGuest(@NotNull FriendManager.InviteRegisteredGuestEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AlertHelper alertHelper = this.alertHelper;
        PersonName personName = null;
        if (alertHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("alertHelper");
            alertHelper = null;
        }
        alertHelper.hideProgressDialog();
        if (!event.isSuccess()) {
            PersonName personName2 = this.alertHelper;
            if (personName2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("alertHelper");
            } else {
                personName = personName2;
            }
            personName.showGenericErrorDialog();
            return;
        }
        AlertHelper alertHelper2 = this.alertHelper;
        if (alertHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("alertHelper");
            alertHelper2 = null;
        }
        AlertDialogFragment.Companion companion = AlertDialogFragment.INSTANCE;
        String strResolveGlueTextFromRes = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.family_and_friends_sent_invite_title, new String[0]);
        Context context = getContext();
        int i = R.array.family_and_friends_invitation_sent_message;
        PersonName personName3 = this.friend;
        if (personName3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friend");
        } else {
            personName = personName3;
        }
        alertHelper2.showAlertDialog(companion.newInstanceOk(strResolveGlueTextFromRes, ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, i, personName.getFirstName()), new AlertDialogFragment.DialogListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.InviteFriendFragment.onInviteRegisteredGuest.1
            @Override // com.disney.wdpro.family_and_friends_ui.ui.view.AlertDialogFragment.DialogListener
            public void onDialogNegativeAnswer() {
            }

            @Override // com.disney.wdpro.family_and_friends_ui.ui.view.AlertDialogFragment.DialogListener
            public void onDialogPositiveAnswer() {
                MepNavigation mepNavigation = InviteFriendFragment.this.mepNavigation;
                if (mepNavigation == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mepNavigation");
                    mepNavigation = null;
                }
                mepNavigation.navigateBack();
            }
        }));
    }

    public final void setFriendManager(@NotNull FriendManager friendManager) {
        Intrinsics.checkNotNullParameter(friendManager, "<set-?>");
        this.friendManager = friendManager;
    }
}
