package com.disney.wdpro.park.fragments;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.park.ParkLibComponentProvider;
import com.disney.wdpro.park.manager.MyCenterUserInfoManager;
import com.disney.wdpro.park.model.TokenModel;
import com.disney.wdpro.park.tangram.CommonDynamicFragment;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.model.LoginAccountManager;
import com.disney.wdpro.service.model.UserBaseInfoResponse;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 *2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0010\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"H\u0007J\u0010\u0010#\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020$H\u0007J\b\u0010%\u001a\u00020\u001dH\u0016J\u0010\u0010&\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020\u001dH\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006+"}, d2 = {"Lcom/disney/wdpro/park/fragments/MyCenterFragment;", "Lcom/disney/wdpro/park/tangram/CommonDynamicFragment;", "<init>", "()V", "myCenterUserInfoManager", "Lcom/disney/wdpro/park/manager/MyCenterUserInfoManager;", "getMyCenterUserInfoManager", "()Lcom/disney/wdpro/park/manager/MyCenterUserInfoManager;", "setMyCenterUserInfoManager", "(Lcom/disney/wdpro/park/manager/MyCenterUserInfoManager;)V", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "setProfileManager", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "tokenModel", "Lcom/disney/wdpro/park/model/TokenModel;", "getTokenModel", "()Lcom/disney/wdpro/park/model/TokenModel;", "setTokenModel", "(Lcom/disney/wdpro/park/model/TokenModel;)V", "loginAccountManager", "Lcom/disney/wdpro/profile_ui/model/LoginAccountManager;", "getLoginAccountManager", "()Lcom/disney/wdpro/profile_ui/model/LoginAccountManager;", "setLoginAccountManager", "(Lcom/disney/wdpro/profile_ui/model/LoginAccountManager;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onRemoteStructure", "event", "Lcom/disney/wdpro/park/manager/MyCenterUserInfoManager$MyCenterTokenEvent;", "onUserBaseInfo", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UserBaseInfoEvent;", "onResume", "onHiddenChanged", "hidden", "", "tryRefreshPageAndFetchUserInfo", "Companion", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyCenterFragment extends CommonDynamicFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public LoginAccountManager loginAccountManager;

    @Inject
    public MyCenterUserInfoManager myCenterUserInfoManager;

    @Inject
    public ProfileManager profileManager;

    @Inject
    public TokenModel tokenModel;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/park/fragments/MyCenterFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/park/fragments/MyCenterFragment;", "pageCategory", "", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MyCenterFragment newInstance(String pageCategory) {
            Intrinsics.checkNotNullParameter(pageCategory, "pageCategory");
            MyCenterFragment myCenterFragment = new MyCenterFragment();
            myCenterFragment.setArguments(BundleKt.bundleOf(TuplesKt.to("pageCategory", pageCategory)));
            myCenterFragment.setEnableReRefresh(true);
            return myCenterFragment;
        }
    }

    private final void tryRefreshPageAndFetchUserInfo() {
        refreshPageAsync();
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.commons.BaseActivity");
        if (((BaseActivity) activity).isUserLoggedIn()) {
            getMyCenterUserInfoManager().fetchUserTokens();
            getProfileManager().getUserBaseInfo();
        }
    }

    @Override // com.disney.wdpro.park.tangram.CommonDynamicFragment, com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final LoginAccountManager getLoginAccountManager() {
        LoginAccountManager loginAccountManager = this.loginAccountManager;
        if (loginAccountManager != null) {
            return loginAccountManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loginAccountManager");
        return null;
    }

    public final MyCenterUserInfoManager getMyCenterUserInfoManager() {
        MyCenterUserInfoManager myCenterUserInfoManager = this.myCenterUserInfoManager;
        if (myCenterUserInfoManager != null) {
            return myCenterUserInfoManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myCenterUserInfoManager");
        return null;
    }

    public final ProfileManager getProfileManager() {
        ProfileManager profileManager = this.profileManager;
        if (profileManager != null) {
            return profileManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileManager");
        return null;
    }

    public final TokenModel getTokenModel() {
        TokenModel tokenModel = this.tokenModel;
        if (tokenModel != null) {
            return tokenModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tokenModel");
        return null;
    }

    @Override // com.disney.wdpro.park.tangram.CommonDynamicFragment, com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.park.ParkLibComponentProvider");
        ((ParkLibComponentProvider) application).getParkLibComponent().inject(this);
    }

    @Override // com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden) {
            return;
        }
        tryRefreshPageAndFetchUserInfo();
    }

    @Subscribe
    public final void onRemoteStructure(MyCenterUserInfoManager.MyCenterTokenEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            getTokenModel().setAccessToken(event.getPayload().getAccessToken());
            getTokenModel().setRefreshToken(event.getPayload().getRefreshToken());
        }
    }

    @Override // com.disney.wdpro.park.tangram.CommonDynamicFragment, com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        tryRefreshPageAndFetchUserInfo();
        super.onResume();
    }

    @Subscribe
    public final void onUserBaseInfo(ProfileManager.UserBaseInfoEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            UserBaseInfoResponse.UserBaseInfoData payload = event.getPayload();
            getLoginAccountManager().updateIsoCountryCode2(payload.getMobileCountryISO2());
            getLoginAccountManager().updateCountryCode(payload.getMobileCountryISO2());
            getLoginAccountManager().updatePhoneNumber(payload.getMobile());
            getLoginAccountManager().updatePhoneNumberPrefix(payload.getAreaNumber());
            getLoginAccountManager().updateFirstName(payload.getFirstName());
            getLoginAccountManager().updateLastName(payload.getLastName());
            getLoginAccountManager().updateRecommendToggleStatus(Boolean.valueOf(payload.isPersonalizedOptIn()));
            getLoginAccountManager().updateShdrMktOptInStatus(Integer.valueOf(payload.getShdrMktOptIn()));
            getLoginAccountManager().updateShdrMktFamilyOptInStatus(Integer.valueOf(payload.getShdrMktFamilyOptIn()));
            getLoginAccountManager().updateDateOfBirth(payload.getDateOfBirth());
        }
    }

    public final void setLoginAccountManager(LoginAccountManager loginAccountManager) {
        Intrinsics.checkNotNullParameter(loginAccountManager, "<set-?>");
        this.loginAccountManager = loginAccountManager;
    }

    public final void setMyCenterUserInfoManager(MyCenterUserInfoManager myCenterUserInfoManager) {
        Intrinsics.checkNotNullParameter(myCenterUserInfoManager, "<set-?>");
        this.myCenterUserInfoManager = myCenterUserInfoManager;
    }

    public final void setProfileManager(ProfileManager profileManager) {
        Intrinsics.checkNotNullParameter(profileManager, "<set-?>");
        this.profileManager = profileManager;
    }

    public final void setTokenModel(TokenModel tokenModel) {
        Intrinsics.checkNotNullParameter(tokenModel, "<set-?>");
        this.tokenModel = tokenModel;
    }
}
