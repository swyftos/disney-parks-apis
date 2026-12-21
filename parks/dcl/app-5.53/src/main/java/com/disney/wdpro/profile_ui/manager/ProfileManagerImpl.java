package com.disney.wdpro.profile_ui.manager;

import android.accounts.AuthenticatorException;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import com.disney.wdpro.httpclient.authentication.model.DisneyUser;
import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager;
import com.disney.wdpro.profile_ui.model.AffiliationsCache;
import com.disney.wdpro.profile_ui.model.adapter_items.UiAvatar;
import com.disney.wdpro.profile_ui.utils.AvatarUtils;
import com.disney.wdpro.service.business.PaymentApiClient;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.CompactProfile;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.ProfileAvatar;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.disney.wdpro.service.util.StringUtils;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.IOException;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;

/* JADX INFO: compiled from: ProfileManagerImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001Bk\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u001d\u0010)\u001a\u00020(2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J!\u00100\u001a\u00020/2\u0006\u0010\"\u001a\u00020!2\b\u0010.\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020(H\u0016¢\u0006\u0004\b2\u00103J\u001f\u00107\u001a\u0002062\u0006\u0010\"\u001a\u00020!2\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b7\u00108J\u000f\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020<2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020?2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b@\u0010AJ\u001d\u0010D\u001a\u0010\u0012\f\u0012\n C*\u0004\u0018\u00010\u001b0\u001b0BH\u0016¢\u0006\u0004\bD\u0010ER\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010FR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010GR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010HR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010IR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010JR\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010JR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010KR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010LR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010MR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010NR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010OR\"\u0010Q\u001a\u0010\u0012\f\u0012\n C*\u0004\u0018\u00010\u001b0\u001b0B8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010E¨\u0006R"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManagerImpl;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManagerAsyncApiCalls;", "profileManagerAsyncApiCalls", "Lcom/disney/wdpro/service/business/UserApiClient;", "userApiClient", "Lcom/disney/wdpro/service/business/PaymentApiClient;", "paymentApiClient", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSessionManager;", "lightboxSessionManager", "lightBoxSessionManager", "Lcom/disney/wdpro/midichlorian/InvocationCache;", "cache", "Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;", "affiliationsCache", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "parkAppConfiguration", "Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "userDataStorage", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "profileEnvironment", "<init>", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManagerAsyncApiCalls;Lcom/disney/wdpro/service/business/UserApiClient;Lcom/disney/wdpro/service/business/PaymentApiClient;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSessionManager;Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSessionManager;Lcom/disney/wdpro/midichlorian/InvocationCache;Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;Lcom/disney/wdpro/commons/ParkAppConfiguration;Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;Lcom/disney/wdpro/analytics/AnalyticsHelper;Lcom/disney/wdpro/service/model/ProfileEnvironment;)V", "Lcom/disney/wdpro/service/model/Profile;", Guest.PROFILE, "Lcom/disney/wdpro/service/model/CompactProfile;", "compactProfile", "mergeWithCompactProfile", "(Lcom/disney/wdpro/service/model/Profile;Lcom/disney/wdpro/service/model/CompactProfile;)Lcom/disney/wdpro/service/model/Profile;", "", "swid", "fetchAndCacheProfile", "(Ljava/lang/String;)Lcom/disney/wdpro/service/model/CompactProfile;", "Ljava/util/EnumSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "affiliations", "", "postAffiliationsAnalytic", "(Ljava/util/EnumSet;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchUserAccessEvent;", "fetchUserAccessInfo", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchUserAccessEvent;", "chargeAccountId", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$AffiliationsEvent;", "loadUserAffiliationsData", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$AffiliationsEvent;", "logoutUser", "()V", "Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "uiAvatar", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UpdateAvatarEvent;", "updateAvatar", "(Ljava/lang/String;Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UpdateAvatarEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsEvent;", "fetchAllAvatars", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAffiliationEvent;", "fetchAffiliations", "(Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAffiliationEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$GetUpdateAffiliationsEvent;", "getUpdatedAffiliations", "(Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$GetUpdateAffiliationsEvent;", "Lio/reactivex/Single;", "kotlin.jvm.PlatformType", "getProfileAsync", "()Lio/reactivex/Single;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManagerAsyncApiCalls;", "Lcom/disney/wdpro/service/business/UserApiClient;", "Lcom/disney/wdpro/service/business/PaymentApiClient;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSessionManager;", "Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "getAggregatedProfileAsync", "aggregatedProfileAsync", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nProfileManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileManagerImpl.kt\ncom/disney/wdpro/profile_ui/manager/ProfileManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,452:1\n1549#2:453\n1620#2,3:454\n*S KotlinDebug\n*F\n+ 1 ProfileManagerImpl.kt\ncom/disney/wdpro/profile_ui/manager/ProfileManagerImpl\n*L\n321#1:453\n321#1:454,3\n*E\n"})
public final class ProfileManagerImpl implements ProfileManager {
    private final AffiliationsCache affiliationsCache;
    private final AnalyticsHelper analyticsHelper;
    private final AuthenticationManager authenticationManager;
    private final LightBoxSessionManager lightBoxSessionManager;
    private final LightBoxSessionManager lightboxSessionManager;
    private final ParkAppConfiguration parkAppConfiguration;
    private final PaymentApiClient paymentApiClient;
    private final ProfileEnvironment profileEnvironment;
    private final ProfileManagerAsyncApiCalls profileManagerAsyncApiCalls;
    private final UserApiClient userApiClient;
    private final UserDataStorage userDataStorage;

    @Inject
    public ProfileManagerImpl(ProfileManagerAsyncApiCalls profileManagerAsyncApiCalls, UserApiClient userApiClient, PaymentApiClient paymentApiClient, AuthenticationManager authenticationManager, LightBoxSessionManager lightBoxSessionManager, LightBoxSessionManager lightBoxSessionManager2, InvocationCache invocationCache, AffiliationsCache affiliationsCache, ParkAppConfiguration parkAppConfiguration, UserDataStorage userDataStorage, AnalyticsHelper analyticsHelper, ProfileEnvironment profileEnvironment) {
        Intrinsics.checkNotNullParameter(profileManagerAsyncApiCalls, "profileManagerAsyncApiCalls");
        Intrinsics.checkNotNullParameter(userApiClient, "userApiClient");
        Intrinsics.checkNotNullParameter(paymentApiClient, "paymentApiClient");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(lightBoxSessionManager, "lightboxSessionManager");
        Intrinsics.checkNotNullParameter(lightBoxSessionManager2, "lightBoxSessionManager");
        Intrinsics.checkNotNullParameter(affiliationsCache, "affiliationsCache");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(userDataStorage, "userDataStorage");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(profileEnvironment, "profileEnvironment");
        this.profileManagerAsyncApiCalls = profileManagerAsyncApiCalls;
        this.userApiClient = userApiClient;
        this.paymentApiClient = paymentApiClient;
        this.authenticationManager = authenticationManager;
        this.lightboxSessionManager = lightBoxSessionManager;
        this.lightBoxSessionManager = lightBoxSessionManager2;
        this.affiliationsCache = affiliationsCache;
        this.parkAppConfiguration = parkAppConfiguration;
        this.userDataStorage = userDataStorage;
        this.analyticsHelper = analyticsHelper;
        this.profileEnvironment = profileEnvironment;
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    public ProfileManager.FetchUserAccessEvent fetchUserAccessInfo() {
        Unit unit;
        ProfileManager.FetchUserAccessEvent fetchUserAccessEvent = new ProfileManager.FetchUserAccessEvent();
        try {
            String userSwid = this.authenticationManager.getUserSwid();
            if (userSwid != null) {
                Intrinsics.checkNotNullExpressionValue(userSwid, "it");
                fetchUserAccessEvent.setSwid(userSwid);
                fetchUserAccessEvent.setAccessToken(this.authenticationManager.getAuthToken("com.disney.android.guest", fetchUserAccessEvent.getSwid(), false));
                fetchUserAccessEvent.setAccessTokenStatus(this.authenticationManager.getAccessTokenStatus(fetchUserAccessEvent.getAccessToken()));
                fetchUserAccessEvent.setResult(true);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                fetchUserAccessEvent.setResult(false);
                return fetchUserAccessEvent;
            }
        } catch (AuthenticatorException e) {
            DLog.e(e, "Error getting access token", new Object[0]);
        } catch (IOException e2) {
            DLog.e(e2, "Error getting access token status", new Object[0]);
        }
        return fetchUserAccessEvent;
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    public ProfileManager.AffiliationsEvent loadUserAffiliationsData(String swid, String chargeAccountId) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        ProfileManager.AffiliationsEvent affiliationsEvent = new ProfileManager.AffiliationsEvent();
        try {
            affiliationsEvent.setUserAffiliations(((UserApiClient) this.userApiClient.noCache()).getAffiliations(swid, this.profileEnvironment.getSite()));
        } catch (IOException e) {
            affiliationsEvent.setErrorUserAffiliations(e);
            DLog.e(e, "Error fetching users affiliations", new Object[0]);
        }
        try {
            affiliationsEvent.setGuestAffiliations(((UserApiClient) this.userApiClient.noCache()).getManagedGuestsAffiliations(swid, this.profileEnvironment.getSite()));
        } catch (IOException e2) {
            affiliationsEvent.setErrorGuestAffiliations(e2);
            DLog.e(e2, "Error fetching guest users affiliations", new Object[0]);
        }
        try {
            affiliationsEvent.setAvatarList(this.userApiClient.getAllAvatars(this.parkAppConfiguration.getDestinationId()));
        } catch (IOException e3) {
            affiliationsEvent.setErrorAvatarList(e3);
            DLog.e(e3, "Error fetching avatars", new Object[0]);
        }
        DLog.d("loadUserAffiliationsData event sent " + affiliationsEvent, new Object[0]);
        return affiliationsEvent;
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    public void logoutUser() {
        this.lightboxSessionManager.startLogout();
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    public ProfileManager.UpdateAvatarEvent updateAvatar(String swid, UiAvatar uiAvatar) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(uiAvatar, "uiAvatar");
        ProfileManager.UpdateAvatarEvent updateAvatarEvent = new ProfileManager.UpdateAvatarEvent();
        try {
            this.userApiClient.updateAvatar(swid, uiAvatar.getId());
            Object objApply = AvatarUtils.avatarFromUiAvatar().apply(uiAvatar);
            Intrinsics.checkNotNull(objApply);
            Avatar avatar = (Avatar) objApply;
            CompactProfile compactProfile = (CompactProfile) this.userDataStorage.getCompactProfile(CompactProfile.class);
            if (compactProfile != null) {
                this.userDataStorage.deleteCompactProfile();
                this.userDataStorage.storeCompactProfile(new CompactProfile(compactProfile.getXid(), new ProfileAvatar(avatar), compactProfile.getFavorites(), compactProfile.getCompactAffiliationsSubtypes(), compactProfile.getJwtEntries()));
            }
            DisneyUser userData = this.userDataStorage.getUserData();
            if (userData != null) {
                Object data = userData.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.disney.wdpro.service.model.UserMinimumProfile");
                UserMinimumProfile userMinimumProfile = (UserMinimumProfile) data;
                userMinimumProfile.setAvatar(avatar);
                userData.setData(userMinimumProfile);
                this.userDataStorage.storeUserData(userData);
            }
            updateAvatarEvent.setResult(true);
            return updateAvatarEvent;
        } catch (IOException e) {
            updateAvatarEvent.setException(e);
            DLog.e(e, "Error updating avatar", new Object[0]);
            return updateAvatarEvent;
        } catch (JSONException e2) {
            updateAvatarEvent.setException(e2);
            DLog.e(e2, "Error updating avatar", new Object[0]);
            return updateAvatarEvent;
        }
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    public ProfileManager.FetchAllAvatarsEvent fetchAllAvatars() {
        ProfileManager.FetchAllAvatarsEvent fetchAllAvatarsEvent = new ProfileManager.FetchAllAvatarsEvent();
        try {
            List<Avatar> allAvatars = this.userApiClient.getAllAvatars(this.parkAppConfiguration.getDestinationId());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(allAvatars, 10));
            Iterator<T> it = allAvatars.iterator();
            while (it.hasNext()) {
                Object objApply = AvatarUtils.uiAvatarFromAvatar().apply((Avatar) it.next());
                Intrinsics.checkNotNull(objApply);
                arrayList.add((UiAvatar) objApply);
            }
            fetchAllAvatarsEvent.setResult(arrayList);
            return fetchAllAvatarsEvent;
        } catch (IOException e) {
            fetchAllAvatarsEvent.setException(e);
            DLog.e(e, "Error fetching avatars", new Object[0]);
            return fetchAllAvatarsEvent;
        }
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    public ProfileManager.FetchAffiliationEvent fetchAffiliations(String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        ProfileManager.FetchAffiliationEvent fetchAffiliationEvent = new ProfileManager.FetchAffiliationEvent();
        try {
            fetchAffiliationEvent.setResult(this.userApiClient.getAffiliations(swid));
            return fetchAffiliationEvent;
        } catch (IOException e) {
            fetchAffiliationEvent.setException(e);
            DLog.e(e, "Error fetching affiliations", new Object[0]);
            return fetchAffiliationEvent;
        }
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    public ProfileManager.GetUpdateAffiliationsEvent getUpdatedAffiliations(String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        ProfileManager.GetUpdateAffiliationsEvent getUpdateAffiliationsEvent = new ProfileManager.GetUpdateAffiliationsEvent();
        this.affiliationsCache.cleanCache(swid);
        try {
            EnumSet<Affiliations.Affiliation.AffiliationType> affiliationsSummaryCompact = this.userApiClient.getAffiliationsSummaryCompact(swid);
            this.affiliationsCache.updateCache(swid, affiliationsSummaryCompact);
            getUpdateAffiliationsEvent.setResult(affiliationsSummaryCompact);
            return getUpdateAffiliationsEvent;
        } catch (IOException e) {
            DLog.e(e, "Failed to update affiliations", new Object[0]);
            getUpdateAffiliationsEvent.setException(e);
            return getUpdateAffiliationsEvent;
        }
    }

    public Single<Profile> getProfileAsync() {
        Single<Profile> singleSubscribeOn = this.lightBoxSessionManager.getProfile().subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "lightBoxSessionManager.g…scribeOn(Schedulers.io())");
        return singleSubscribeOn;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SingleSource _get_aggregatedProfileAsync_$lambda$22(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return (SingleSource) function1.invoke(obj);
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    public Single<Profile> getAggregatedProfileAsync() {
        Single<Profile> profileAsync = getProfileAsync();
        final ProfileManagerImpl$aggregatedProfileAsync$1 profileManagerImpl$aggregatedProfileAsync$1 = new ProfileManagerImpl$aggregatedProfileAsync$1(this);
        Single singleFlatMap = profileAsync.flatMap(new Function() { // from class: com.disney.wdpro.profile_ui.manager.ProfileManagerImpl$$ExternalSyntheticLambda0
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return ProfileManagerImpl._get_aggregatedProfileAsync_$lambda$22(profileManagerImpl$aggregatedProfileAsync$1, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "get() = getProfileAsync(…ulers.single())\n        }");
        return singleFlatMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Profile mergeWithCompactProfile(Profile profile, CompactProfile compactProfile) {
        return new Profile(profile.getEtag(), profile.getUsername(), profile.getDateOfBirth(), profile.getGender(), profile.getEmail(), profile.getLanguagePreference(), profile.getStatus(), profile.getCountryCode(), profile.getName(), profile.getAddresses(), profile.getPhones(), StringUtils.formatDate2(profile.getRegistrationDate()), compactProfile.getAvatar(), compactProfile.getXid(), profile.getAgeBand(), profile.getSubscriptions(), profile.getLoginType(), profile.getCommunicationPreference(), new HashSet(compactProfile.getCompactAffiliationsSubtypes()), null, 524288, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CompactProfile fetchAndCacheProfile(String swid) throws InterruptedException {
        Object compactProfile = this.userDataStorage.getCompactProfile(CompactProfile.class);
        CompactProfile compactProfile2 = compactProfile instanceof CompactProfile ? (CompactProfile) compactProfile : null;
        if (compactProfile2 != null) {
            postAffiliationsAnalytic(compactProfile2.getCompactAffiliationSummary());
            return compactProfile2;
        }
        Thread.sleep(1000L);
        Object compactProfile3 = this.userDataStorage.getCompactProfile(CompactProfile.class);
        CompactProfile compactProfile4 = compactProfile3 instanceof CompactProfile ? (CompactProfile) compactProfile3 : null;
        if (compactProfile4 != null) {
            postAffiliationsAnalytic(compactProfile4.getCompactAffiliationSummary());
        } else {
            compactProfile4 = null;
        }
        if (compactProfile4 != null) {
            return compactProfile4;
        }
        try {
            CompactProfile compactProfile5 = this.userApiClient.getCompactProfile(swid, null);
            this.userDataStorage.storeCompactProfile(compactProfile5);
            postAffiliationsAnalytic(compactProfile5.getCompactAffiliationSummary());
            return compactProfile5;
        } catch (IOException e) {
            DLog.e(e, "Error fetching compact profile", new Object[0]);
            return null;
        }
    }

    private final void postAffiliationsAnalytic(EnumSet<Affiliations.Affiliation.AffiliationType> affiliations) {
        this.analyticsHelper.trackAction("Affiliations", MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", "Global"), TuplesKt.to("affiliations", CollectionsKt.joinToString$default(affiliations, ",", "[", "]", 0, (CharSequence) null, new Function1<Affiliations.Affiliation.AffiliationType, CharSequence>() { // from class: com.disney.wdpro.profile_ui.manager.ProfileManagerImpl$postAffiliationsAnalytic$context$1
            public final CharSequence invoke(Affiliations.Affiliation.AffiliationType affiliationType) {
                return affiliationType.getValue() + "[" + CollectionsKt.joinToString$default(affiliationType.getSubtypes(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<Affiliations.Affiliation.AffiliationSubtype, CharSequence>() { // from class: com.disney.wdpro.profile_ui.manager.ProfileManagerImpl$postAffiliationsAnalytic$context$1.1
                    public final CharSequence invoke(Affiliations.Affiliation.AffiliationSubtype affiliationSubtype) {
                        Intrinsics.checkNotNullParameter(affiliationSubtype, "it");
                        return affiliationSubtype.getValue();
                    }
                }, 30, (Object) null) + "]";
            }
        }, 24, (Object) null))}));
    }
}
