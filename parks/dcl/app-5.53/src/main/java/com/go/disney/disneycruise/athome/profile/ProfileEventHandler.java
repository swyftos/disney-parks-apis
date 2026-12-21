package com.go.disney.disneycruise.athome.profile;

import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.model.AgeBand;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.CompactProfile;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.ProfileData;
import com.disney.wdpro.service.util.StringUtils;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileEventHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000fH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/athome/profile/ProfileEventHandler;", "", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "userApiClient", "Lcom/disney/wdpro/service/business/UserApiClient;", "userDataStorage", "Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "<init>", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lcom/disney/wdpro/service/business/UserApiClient;Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;)V", "getProfile", "Lcom/disney/wdpro/service/model/Profile;", AnalyticsConstants.KEY_SWID, "", "getCompactProfile", "Lcom/disney/wdpro/service/model/CompactProfile;", "mergeProfileAndCompactProfile", "profile", "compactProfile", "compareAndSaveNewUser", "", "newProfile", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ProfileEventHandler {
    public static final int $stable = 8;
    private final ProfileManager profileManager;
    private final UserApiClient userApiClient;
    private final UserDataStorage userDataStorage;

    @Inject
    public ProfileEventHandler(ProfileManager profileManager, UserApiClient userApiClient, UserDataStorage userDataStorage) {
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(userApiClient, "userApiClient");
        Intrinsics.checkNotNullParameter(userDataStorage, "userDataStorage");
        this.profileManager = profileManager;
        this.userApiClient = userApiClient;
        this.userDataStorage = userDataStorage;
    }

    public final Profile getProfile(String swid) {
        Profile profileMergeProfileAndCompactProfile;
        Intrinsics.checkNotNullParameter(swid, AnalyticsConstants.KEY_SWID);
        try {
            Profile profile = (Profile) this.profileManager.getAggregatedProfileAsync().blockingGet();
            if (profile == null) {
                return null;
            }
            CompactProfile compactProfile = getCompactProfile(swid);
            return (compactProfile == null || (profileMergeProfileAndCompactProfile = mergeProfileAndCompactProfile(profile, compactProfile)) == null) ? profile : profileMergeProfileAndCompactProfile;
        } catch (Exception e) {
            DLog.e(e, "Error getting profile info.", new Object[0]);
            return null;
        }
    }

    private final CompactProfile getCompactProfile(String swid) {
        try {
            CompactProfile compactProfile = this.userApiClient.getCompactProfile(swid, (String[]) null);
            compareAndSaveNewUser(compactProfile);
            return compactProfile;
        } catch (IOException e) {
            DLog.e(e, "Error fetching compact profile", new Object[0]);
            return null;
        }
    }

    private final Profile mergeProfileAndCompactProfile(Profile profile, CompactProfile compactProfile) {
        String etag = profile.getEtag();
        String username = profile.getUsername();
        String dateOfBirth = profile.getDateOfBirth();
        String gender = profile.getGender();
        String email = profile.getEmail();
        String languagePreference = profile.getLanguagePreference();
        String status = profile.getStatus();
        String countryCode = profile.getCountryCode();
        PersonName name = profile.getName();
        List addresses = profile.getAddresses();
        List phones = profile.getPhones();
        String date2 = StringUtils.formatDate2(profile.getRegistrationDate());
        Avatar avatar = compactProfile.getAvatar();
        String xid = compactProfile.getXid();
        AgeBand ageBand = profile.getAgeBand();
        List subscriptions = profile.getSubscriptions();
        ProfileData.LoginType loginType = profile.getLoginType();
        String communicationPreference = profile.getCommunicationPreference();
        HashSet compactAffiliationsSubtypes = compactProfile.getCompactAffiliationsSubtypes();
        if (compactAffiliationsSubtypes == null) {
            compactAffiliationsSubtypes = new HashSet();
        }
        return new Profile(etag, username, dateOfBirth, gender, email, languagePreference, status, countryCode, name, addresses, phones, date2, avatar, xid, ageBand, subscriptions, loginType, communicationPreference, new HashSet(compactAffiliationsSubtypes), (Boolean) null, 524288, (DefaultConstructorMarker) null);
    }

    public final void compareAndSaveNewUser(CompactProfile newProfile) {
        Intrinsics.checkNotNullParameter(newProfile, "newProfile");
        CompactProfile compactProfile = (CompactProfile) this.userDataStorage.getCompactProfile(CompactProfile.class);
        if (compactProfile == null || Intrinsics.areEqual(compactProfile, newProfile)) {
            return;
        }
        this.userDataStorage.storeCompactProfile(newProfile);
    }
}
