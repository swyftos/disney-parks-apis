package com.disney.wdpro.android.mdx.fragments.family_and_friends;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.disney.wdpro.android.mdx.business.m;
import com.disney.wdpro.android.mdx.business.n;
import com.disney.wdpro.friendsservices.model.AccessClassificationType;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.support.util.v;
import com.google.common.base.s;
import com.squareup.otto.Subscribe;
import java.util.Map;
import javax.inject.Inject;
import vk.g;
import vk.i;
import vk.k;

/* JADX INFO: loaded from: classes33.dex */
public class e extends com.disney.wdpro.commons.f {
    public static final String PARAM_FRIEND = "friend";
    private static final String PARAM_SUGGESTED = "suggested";
    private xl.a alertHelper;

    @Inject
    com.disney.wdpro.android.mdx.business.e friendManager;
    private EditText mEmailText;
    private Friend mFriend;
    private Button mInviteButton;
    private RadioGroup mShareRadioGroup;
    private View mView;
    private b mepNavigation;

    @Inject
    com.disney.wdpro.android.mdx.views.f.a progressDialogManager;
    private TextView sendInvitationTitle;
    private boolean suggested;

    class a implements com.disney.wdpro.android.mdx.views.c.a {
        a() {
        }

        @Override // com.disney.wdpro.android.mdx.views.c.a
        public void onDialogNegativeAnswer() {
        }

        @Override // com.disney.wdpro.android.mdx.views.c.a
        public void onDialogPositiveAnswer() {
            e.this.mepNavigation.navigateBack();
        }
    }

    public interface b {
        void navigateBack();

        void navigateToFriendInviteFaq();
    }

    private View.OnClickListener createInviteOnClick() {
        return new View.OnClickListener() { // from class: com.disney.wdpro.android.mdx.fragments.family_and_friends.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.m0(view);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$1(View view) {
        this.mepNavigation.navigateToFriendInviteFaq();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(View view) {
        if (checkRules()) {
            this.mFriend.setAccessClassification(AccessClassificationType.getAccessClassificationType((String) this.mView.findViewById(this.mShareRadioGroup.getCheckedRadioButtonId()).getTag()));
            this.mFriend.setEmail(this.mEmailText.getText().toString());
            v.c(this.mEmailText);
            if (this.mFriend.getGuid() == null || this.suggested) {
                this.mepNavigation.navigateBack();
            } else {
                this.alertHelper.h();
                this.friendManager.inviteRegisteredGuest(this.mFriend);
            }
            ((com.disney.wdpro.commons.f) this).analyticsHelper.i(getAnalyticsPageName(), e.class.getSimpleName(), new Map.Entry[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean o0(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        createInviteOnClick().onClick(this.mInviteButton);
        return true;
    }

    public boolean checkRules() {
        n nVar = new n(getContext());
        if (!this.suggested) {
            nVar.a(this.mEmailText, m.d("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$", k.family_and_friends_email_format));
        }
        return nVar.c();
    }

    public String getAnalyticsPageName() {
        return "tools/profile/familyfriends/managedfriend/profile/invite";
    }

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        s.z(getActivity() instanceof b, "The Activity " + requireActivity().getClass().getName() + " must implement MepNavigation interface");
        this.mepNavigation = requireActivity();
        this.alertHelper = new xl.a(getFragmentManager(), getContext(), this.progressDialogManager, ((com.disney.wdpro.commons.f) this).analyticsHelper);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        requireActivity().setTitle(com.disney.wdpro.commons.utils.m.a(getString(k.title_invite_to_plan)));
        this.mView = layoutInflater.inflate(i.fragment_my_account_family_and_friends_invite_friend, viewGroup, false);
        Bundle arguments = getArguments();
        s.t(arguments, "Friend argument required");
        this.mFriend = arguments.getSerializable(PARAM_FRIEND);
        this.suggested = arguments.getBoolean(PARAM_SUGGESTED);
        s.t(this.mFriend, "Friend argument required");
        this.mEmailText = (EditText) this.mView.findViewById(g.txt_email);
        this.sendInvitationTitle = (TextView) this.mView.findViewById(g.txt_send_invitation_title);
        if (this.suggested) {
            this.mEmailText.setVisibility(8);
            this.sendInvitationTitle.setVisibility(8);
        }
        Button button = (Button) this.mView.findViewById(g.btn_invite);
        this.mInviteButton = button;
        button.setText(getString(k.family_and_friends_send_invitation));
        this.mInviteButton.setOnClickListener(createInviteOnClick());
        this.mShareRadioGroup = (RadioGroup) this.mView.findViewById(g.radio_share_select);
        this.mEmailText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.android.mdx.fragments.family_and_friends.b
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return this.a.o0(textView, i, keyEvent);
            }
        });
        this.mView.findViewById(g.what_can_we_see_on_invite).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.android.mdx.fragments.family_and_friends.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$onCreateView$1(view);
            }
        });
        return this.mView;
    }

    @Subscribe
    public void p0(com.disney.wdpro.android.mdx.business.e.d dVar) {
        this.alertHelper.a();
        if (!dVar.isSuccess() || this.mFriend == null) {
            this.alertHelper.g();
        } else {
            this.alertHelper.d(com.disney.wdpro.android.mdx.views.c.q0(getString(k.family_and_friends_sent_invite_title), String.format(getString(k.family_and_friends_send_invite_message), this.mFriend.getFirstName()), new a()));
        }
    }
}
