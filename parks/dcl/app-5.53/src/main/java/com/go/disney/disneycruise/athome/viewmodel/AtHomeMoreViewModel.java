package com.go.disney.disneycruise.athome.viewmodel;

import android.net.Uri;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModel;
import com.adobe.marketing.mobile.edge.identity.AuthenticatedState;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.manager.AccountSettingListener;
import com.go.disney.disneycruise.athome.model.UserData;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.Utils;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.common.adapter.BorderedWhiteButtonRM;
import com.go.disney.disneycruise.common.adapter.InformationProfileSectionRM;
import com.go.disney.disneycruise.identity.AdobeIdentityHelper;
import com.go.disney.disneycruise.identity.AuthType;
import com.go.disney.disneycruise.more.MoreViewState;
import com.go.disney.disneycruise.more.adapter.MoreScreenModelWrapper;
import com.go.disney.disneycruise.more.data.MoreDataManager;
import com.go.disney.disneycruise.more.model.HeaderModel;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.AtHomeStateEngine;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.go.disney.disneycruise.util.StringUtils;
import com.go.disney.disneycruise.vo.TextWithHyperlink;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AtHomeMoreViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001Bq\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\"H\u0000¢\u0006\u0002\b#J\u0006\u0010$\u001a\u00020%J\u0006\u0010&\u001a\u00020'J\u0006\u0010(\u001a\u00020%J\u0006\u0010)\u001a\u00020*J\b\u0010+\u001a\u00020*H\u0002J\u0010\u0010,\u001a\u00020%2\b\u0010-\u001a\u0004\u0018\u00010.J\u0010\u0010/\u001a\u00020%2\b\u0010-\u001a\u0004\u0018\u00010.J\u0010\u00100\u001a\u00020%2\b\u0010-\u001a\u0004\u0018\u00010.J\b\u00101\u001a\u00020%H\u0002J\u0006\u00102\u001a\u00020%J\u0006\u00103\u001a\u00020%J\u0006\u00104\u001a\u00020%J\u0006\u00105\u001a\u00020%J\u0006\u00106\u001a\u00020%J\u0006\u00107\u001a\u00020%J\u0006\u00108\u001a\u00020%J\u0006\u00109\u001a\u00020%J\u0006\u0010:\u001a\u00020%R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeMoreViewModel;", "Landroidx/lifecycle/ViewModel;", "dataManager", "Lcom/go/disney/disneycruise/more/data/MoreDataManager;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "onHyperlinkClickListener", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "router", "Lcom/go/disney/disneycruise/navigation/DclRouter;", "navigationExecutor", "Lcom/disney/wdpro/commons/navigation/NavigationExecutor;", "accountSettingListener", "Lcom/go/disney/disneycruise/athome/manager/AccountSettingListener;", "atHomeGuestData", "Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;", "gtmConfig", "Lcom/go/disney/disneycruise/settings/GtmConfig;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "adobeIdentityHelper", "Lcom/go/disney/disneycruise/identity/AdobeIdentityHelper;", "<init>", "(Lcom/go/disney/disneycruise/more/data/MoreDataManager;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;Lcom/go/disney/disneycruise/util/ResourceProvider;Lcom/go/disney/disneycruise/navigation/DclRouter;Lcom/disney/wdpro/commons/navigation/NavigationExecutor;Lcom/go/disney/disneycruise/athome/manager/AccountSettingListener;Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;Lcom/go/disney/disneycruise/settings/GtmConfig;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Lcom/go/disney/disneycruise/identity/AdobeIdentityHelper;)V", "moreStateLiveData", "Landroidx/lifecycle/MediatorLiveData;", "Lcom/go/disney/disneycruise/more/MoreViewState;", "getMoreStateLiveData", "Landroidx/lifecycle/LiveData;", "getMoreStateLiveData$dcl_athome_release", "startFlow", "", "buildMoreViewWrapperData", "Lcom/go/disney/disneycruise/more/adapter/MoreScreenModelWrapper;", "doLogOut", "isEnableToCopyReservationNumber", "", "isGJEEnabled", "onListItemCtaClicked", "path", "", "onFeaturedListItemCtaClicked", "navigateToRoute", "trackMoreState", "trackMoreTapShopOnboardGifts", "trackMoreTapAddReservation", "trackMoreTapHelpAboutItem", "trackMoreTapPrivacyLegalItem", "trackMoreTapPreferenceCenter", "trackMoreTapSignOut", "trackMoreTapMagicBands", "trackMoreTapMyAccount", "trackMoreTapUpdateMyProfile", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AtHomeMoreViewModel extends ViewModel {
    public static final int $stable = 8;
    private final AccountSettingListener accountSettingListener;
    private final AdobeIdentityHelper adobeIdentityHelper;
    private final AtHomeAnalytics atHomeAnalytics;
    private final AtHomeConfigPreference atHomeConfigPreference;
    private final AtHomeGuestData atHomeGuestData;
    private final AuthenticationManager authenticationManager;
    private final MoreDataManager dataManager;
    private final GtmConfig gtmConfig;
    private final MediatorLiveData<MoreViewState> moreStateLiveData;
    private final NavigationExecutor navigationExecutor;
    private final OnHyperlinkClickListener onHyperlinkClickListener;
    private final ProfileManager profileManager;
    private final ResourceProvider resourceProvider;
    private final DclRouter router;

    @Inject
    public AtHomeMoreViewModel(MoreDataManager moreDataManager, AuthenticationManager authenticationManager, AtHomeAnalytics atHomeAnalytics, ProfileManager profileManager, OnHyperlinkClickListener onHyperlinkClickListener, ResourceProvider resourceProvider, DclRouter dclRouter, NavigationExecutor navigationExecutor, AccountSettingListener accountSettingListener, AtHomeGuestData atHomeGuestData, GtmConfig gtmConfig, AtHomeConfigPreference atHomeConfigPreference, AdobeIdentityHelper adobeIdentityHelper) {
        Intrinsics.checkNotNullParameter(moreDataManager, "dataManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(onHyperlinkClickListener, "onHyperlinkClickListener");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(dclRouter, "router");
        Intrinsics.checkNotNullParameter(navigationExecutor, "navigationExecutor");
        Intrinsics.checkNotNullParameter(accountSettingListener, "accountSettingListener");
        Intrinsics.checkNotNullParameter(atHomeGuestData, "atHomeGuestData");
        Intrinsics.checkNotNullParameter(gtmConfig, "gtmConfig");
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        Intrinsics.checkNotNullParameter(adobeIdentityHelper, "adobeIdentityHelper");
        this.dataManager = moreDataManager;
        this.authenticationManager = authenticationManager;
        this.atHomeAnalytics = atHomeAnalytics;
        this.profileManager = profileManager;
        this.onHyperlinkClickListener = onHyperlinkClickListener;
        this.resourceProvider = resourceProvider;
        this.router = dclRouter;
        this.navigationExecutor = navigationExecutor;
        this.accountSettingListener = accountSettingListener;
        this.atHomeGuestData = atHomeGuestData;
        this.gtmConfig = gtmConfig;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.adobeIdentityHelper = adobeIdentityHelper;
        this.moreStateLiveData = new MediatorLiveData<>();
    }

    public final LiveData<MoreViewState> getMoreStateLiveData$dcl_athome_release() {
        return this.moreStateLiveData;
    }

    public final void startFlow() {
        this.moreStateLiveData.setValue(new MoreViewState.GuestAuthenticated(buildMoreViewWrapperData()));
    }

    public final MoreScreenModelWrapper buildMoreViewWrapperData() {
        HeaderModel headerModel;
        List listItems;
        trackMoreState();
        UserData userData = this.atHomeGuestData.getUserData();
        if (this.authenticationManager.isUserAuthenticated()) {
            headerModel = new HeaderModel(Utils.getFullName(userData != null ? userData.getFirstName() : null, null, userData != null ? userData.getLastName() : null), "Welcome");
        } else {
            headerModel = new HeaderModel(null, null, 3, null);
        }
        if (this.authenticationManager.isUserAuthenticated()) {
            BorderedWhiteButtonRM borderedWhiteButtonRM = new BorderedWhiteButtonRM(ResourceProvider.getString$default(this.resourceProvider, R.string.sign_out, null, 2, null), "", "");
            String string$default = ResourceProvider.getString$default(this.resourceProvider, R.string.more_update_my_profile_on, null, 2, null);
            StringBuilder sb = new StringBuilder(ResourceProvider.getString$default(this.resourceProvider, R.string.more_screen_logged_email, null, 2, null));
            sb.append(" ");
            sb.append(userData != null ? userData.getEmail() : null);
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.dataManager.getListItems());
            TextWithHyperlink markup = StringUtils.parseMarkup(string$default, this.onHyperlinkClickListener);
            Intrinsics.checkNotNullExpressionValue(markup, "parseMarkup(...)");
            arrayList.add(new InformationProfileSectionRM(markup, string));
            arrayList.add(borderedWhiteButtonRM);
            listItems = arrayList;
        } else {
            listItems = this.dataManager.getListItems();
        }
        return new MoreScreenModelWrapper(listItems, headerModel, userData != null ? userData.getEmail() : null);
    }

    public final void doLogOut() {
        Constants.lastVisibleValue = 2.0f;
        AdobeIdentityHelper adobeIdentityHelper = this.adobeIdentityHelper;
        AuthenticatedState authenticatedState = AuthenticatedState.LOGGED_OUT;
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null) {
            userSwid = "";
        }
        adobeIdentityHelper.sendIdentityMapEvent(authenticatedState, userSwid, AuthType.SWID);
        this.profileManager.logoutUser();
        this.atHomeGuestData.clearUserData();
    }

    public final boolean isEnableToCopyReservationNumber() {
        AtHomeStateEngine atHomeStateEngine = this.atHomeGuestData.getAtHomeStateEngine();
        if (!isGJEEnabled() || atHomeStateEngine == AtHomeStateEngine.CURRENT_RESERVATION) {
            return true;
        }
        if (atHomeStateEngine == AtHomeStateEngine.NO_RESERVATION) {
            return false;
        }
        AtHomeStateEngine atHomeStateEngine2 = AtHomeStateEngine.NO_RESERVATION;
        return false;
    }

    private final boolean isGJEEnabled() {
        return this.atHomeConfigPreference.isGuestJourneyFeatureEnabled() || this.gtmConfig.isGJEEnabled();
    }

    public final void onListItemCtaClicked(String path) {
        if (path != null) {
            if (StringsKt.contains$default(path, "more/help", false, 2, (Object) null)) {
                trackMoreTapHelpAboutItem();
            } else if (StringsKt.contains$default(path, "more/privacy_legal", false, 2, (Object) null)) {
                trackMoreTapPrivacyLegalItem();
            } else if (StringsKt.contains$default(path, "more/preference_center", false, 2, (Object) null)) {
                trackMoreTapPreferenceCenter();
            } else if (StringsKt.contains$default(path, "more/myAccountProfile", false, 2, (Object) null)) {
                if (this.atHomeGuestData.getAtHomeStateEngine() == AtHomeStateEngine.NO_RESERVATION || this.atHomeGuestData.getAtHomeStateEngine() == AtHomeStateEngine.PAST_RESERVATION) {
                    trackMoreTapMyAccount();
                }
                this.accountSettingListener.navigateToMyAccount();
                return;
            }
        }
        navigateToRoute(path);
    }

    public final void onFeaturedListItemCtaClicked(String path) {
        if (path != null) {
            if (StringsKt.contains$default(path, "more/onboard_gifts", false, 2, (Object) null)) {
                trackMoreTapShopOnboardGifts();
                return;
            } else if (StringsKt.contains$default(path, "magic-bands/halfstack", false, 2, (Object) null)) {
                trackMoreTapMagicBands();
                return;
            } else if (StringsKt.contains$default(path, "more/add_reservation", false, 2, (Object) null)) {
                trackMoreTapAddReservation();
                return;
            }
        }
        navigateToRoute(path);
    }

    public final void navigateToRoute(String path) {
        if (path != null) {
            DclRouter dclRouter = this.router;
            Uri uri = Uri.parse(path);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            NavigationEntry<?> navigationEntry = dclRouter.getNavigationEntry(uri);
            if (navigationEntry != null) {
                this.navigationExecutor.navigate((String) null, navigationEntry);
            }
        }
    }

    private final void trackMoreState() {
        if (this.atHomeGuestData.getAtHomeStateEngine() == AtHomeStateEngine.NO_RESERVATION) {
            this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.ENTITY_TYPE, "MyStuff").trackState(AnalyticsConstants.MORE_STATE_NO_RESERVATION);
        } else if (this.atHomeGuestData.getAtHomeStateEngine() == AtHomeStateEngine.CURRENT_RESERVATION) {
            this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.ENTITY_TYPE, "MyStuff").trackState(AnalyticsConstants.MORE_STATE);
        } else if (this.atHomeGuestData.getAtHomeStateEngine() == AtHomeStateEngine.PAST_RESERVATION) {
            this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.ENTITY_TYPE, "MyStuff").trackState(AnalyticsConstants.MORE_STATE_PAST_RESERVATION);
        }
    }

    public final void trackMoreTapShopOnboardGifts() {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.MORE_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.SHOP_ONBOARD_GIFTS);
    }

    public final void trackMoreTapAddReservation() {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.MORE_LINK_CATEGORY_CONTEXT).addContextData(AnalyticsConstants.SELF_SERVICE_TYPE, "addreservation").addContextData(AnalyticsConstants.SELF_SERVICE_INITIATED, "1").trackAction("addreservation");
    }

    public final void trackMoreTapHelpAboutItem() {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.MORE_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.HELP);
    }

    public final void trackMoreTapPrivacyLegalItem() {
        if (this.atHomeGuestData.getAtHomeStateEngine() == AtHomeStateEngine.NO_RESERVATION || this.atHomeGuestData.getAtHomeStateEngine() == AtHomeStateEngine.PAST_RESERVATION) {
            this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.MORE_LINK_CATEGORY_CONTEXT).trackAction("PrivacyAndLegal");
        } else {
            this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.MORE_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.PRIVACY);
        }
    }

    public final void trackMoreTapPreferenceCenter() {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.MORE_LINK_CATEGORY_CONTEXT).trackAction("CommunicationPreferences");
    }

    public final void trackMoreTapSignOut() {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.MORE_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.SIGN_OUT);
    }

    public final void trackMoreTapMagicBands() {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.MORE_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.MAGIC_BANDS);
    }

    public final void trackMoreTapMyAccount() {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.MORE_LINK_CATEGORY_CONTEXT).trackAction("MyAccount");
    }

    public final void trackMoreTapUpdateMyProfile() {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.MORE_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.UPDATE_MY_PROFILE);
    }
}
