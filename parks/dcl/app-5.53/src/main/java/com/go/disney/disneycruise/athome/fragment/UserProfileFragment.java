package com.go.disney.disneycruise.athome.fragment;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.support.widget.CircleImageView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.app.about.PrivacyHelpListener;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.manager.AccountSettingListener;
import com.go.disney.disneycruise.athome.model.UserData;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.Utils;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.squareup.picasso.Picasso;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class UserProfileFragment extends AtHomeBaseFragment {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private AccountSettingListener accountSettingListener;

    @Inject
    protected ApiHeaderProvider apiHeaderProvider;
    private PrivacyHelpListener privacyHelpListener;
    private SignOutListener signOutListener;

    public interface SignOutListener {
        void onSignOutListener();
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    protected boolean autoUpdate() {
        return true;
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public static UserProfileFragment newInstance() {
        UserProfileFragment userProfileFragment = new UserProfileFragment();
        userProfileFragment.setArguments(new Bundle());
        return userProfileFragment;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_user_profile, container, false);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (this.privacyHelpListener == null) {
            this.privacyHelpListener = requireActivity();
        }
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ((AtHomeComponentProvider) requireActivity().getApplication()).getAtHomeComponent().inject(this);
        loadUserData(view);
        view.findViewById(R.id.signOut).setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.UserProfileFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$1(view2);
            }
        });
        view.findViewById(R.id.accountSettings).setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.UserProfileFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$2(view2);
            }
        });
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(R.id.layout_about_footer);
        TextView textView = (TextView) constraintLayoutFindViewById.findViewById(R$id.text_help);
        TextView textView2 = (TextView) constraintLayoutFindViewById.findViewById(R$id.text_privacy_legal);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.UserProfileFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$3(view2);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.UserProfileFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$4(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$0(DialogInterface dialogInterface, int i) {
        doLogout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$1(View view) {
        showSignOutDialog(new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.UserProfileFragment$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$onViewCreated$0(dialogInterface, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$2(View view) {
        goAccountSettings();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$3(View view) {
        this.privacyHelpListener.onHelpClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$4(View view) {
        this.privacyHelpListener.onPrivacyClicked();
    }

    private void loadUserData(View view) {
        TextView textView = (TextView) view.findViewById(R.id.userName);
        TextView textView2 = (TextView) view.findViewById(R.id.userEmail);
        CircleImageView circleImageViewFindViewById = view.findViewById(R.id.user_avtar_image);
        UserData userData = this.atHomeGuestData.getUserData();
        if (userData != null) {
            textView2.setText(userData.getEmail());
            textView.setText(Utils.getFullName(userData.getFirstName(), null, userData.getLastName()));
            if (userData.getAvatar() != null) {
                Picasso.get().load(TextUtils.isEmpty(userData.getAvatar().getImageAvatar()) ? null : userData.getAvatar().getImageAvatar()).placeholder(com.disney.wdpro.R.drawable.default_avatar_square).into(circleImageViewFindViewById);
            } else {
                Picasso.get().load(com.disney.wdpro.R.drawable.default_avatar_square).into(circleImageViewFindViewById);
            }
        }
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    protected void refreshUIData() {
        super.refreshUIData();
        loadUserData(getView());
    }

    private void goAccountSettings() {
        if (this.accountSettingListener == null) {
            this.accountSettingListener = requireActivity();
        }
        this.accountSettingListener.navigateToMyAccount();
    }

    private void doLogout() {
        if (this.signOutListener == null) {
            this.signOutListener = requireActivity();
        }
        this.signOutListener.onSignOutListener();
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public void trackState() {
        this.atHomeAnalytics.createBasicAnalytics().trackState(AnalyticsConstants.LOGOUT_STATE);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public void updateProfileUi() {
        refreshUIData();
    }
}
