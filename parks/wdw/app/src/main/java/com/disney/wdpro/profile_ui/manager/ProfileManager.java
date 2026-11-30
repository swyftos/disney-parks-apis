package com.disney.wdpro.profile_ui.manager;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.httpclient.authentication.model.AccessTokenStatus;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.profile_ui.identity.model.IdentityException;
import com.disney.wdpro.profile_ui.identity.model.IdentityGuest;
import com.disney.wdpro.profile_ui.model.adapter_items.MembershipsAndPassesItem;
import com.disney.wdpro.profile_ui.model.adapter_items.UiAvatar;
import com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment;
import com.disney.wdpro.profile_ui.utils.LoginRequisites;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.CompactProfile;
import com.disney.wdpro.service.model.ManagedGuestAffiliation;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.UserIdentification;
import com.disney.wdpro.service.model.avatar.CategorizedAvatarServiceResponse;
import com.disney.wdpro.service.model.payment.PaymentAccountsResult;
import java.util.EnumSet;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001a\bf\u0018\u00002\u00020\u0001:\u0016[\\]^_`abcdefghijklmnopJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u001bJQ\u0010&\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001e2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010#\u001a\u0004\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b&\u0010'J\u001f\u0010+\u001a\u00020*2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(H'¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H'¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H'¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u0002032\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u0002062\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b7\u00108J%\u0010<\u001a\u00020;2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u0007H'¢\u0006\u0004\b<\u0010=J\u000f\u0010?\u001a\u00020>H'¢\u0006\u0004\b?\u0010@J\u0017\u0010?\u001a\u00020>2\u0006\u0010A\u001a\u00020\u0002H'¢\u0006\u0004\b?\u0010BJ\u000f\u0010D\u001a\u00020CH'¢\u0006\u0004\bD\u0010EJ\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00020G0F2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\bH\u0010IJ#\u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020G0F0J2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020M2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\bN\u0010OJ\u0010\u0010P\u001a\u00020\u001cH¦@¢\u0006\u0004\bP\u0010QJ\u0010\u0010R\u001a\u00020\u001cH¦@¢\u0006\u0004\bR\u0010QR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0016\u0010V\u001a\u0004\u0018\u00010\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\bU\u0010TR\u0016\u0010Z\u001a\u0004\u0018\u00010W8&X¦\u0004¢\u0006\u0006\u001a\u0004\bX\u0010Yø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006qÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "", "", "swid", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileDataEvent;", "fetchProfile", "(Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileDataEvent;", "", "jwt", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$CompactProfileDataEvent;", "fetchCompactProfile", "(Ljava/lang/String;[Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$CompactProfileDataEvent;", "chargeAccountId", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileAndPaymentEvent;", "fetchProfileAndPaymentAccounts", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileAndPaymentEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$AffiliationsEvent;", "loadUserAffiliationsData", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$AffiliationsEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$PaymentPlusAffiliationsEvent;", "loadPaymentAndAffiliationsData", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$PaymentPlusAffiliationsEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UserIdsDataEvent;", "fetchUserIds", "(Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UserIdsDataEvent;", "", "logoutUser", "()V", "Lcom/disney/wdpro/service/model/Profile;", ProfileBaseFragment.PROFILE_ARG, "Lcom/disney/wdpro/service/model/Address;", "shippingAddress", "billingAddress", "Lcom/disney/wdpro/service/model/Phone;", "mobilePhone", "homePhone", "email", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UpdateAccountEvent;", "updateAccountRequest", "(Lcom/disney/wdpro/service/model/Profile;Ljava/lang/String;Lcom/disney/wdpro/service/model/Address;Lcom/disney/wdpro/service/model/Address;Lcom/disney/wdpro/service/model/Phone;Lcom/disney/wdpro/service/model/Phone;Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UpdateAccountEvent;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "avatar", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UpdateAvatarEvent;", "updateAvatar", "(Ljava/lang/String;Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UpdateAvatarEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsEvent;", "fetchAllAvatars", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsTaxonomiesEvent;", "fetchAllAvatarsTaxonomies", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsTaxonomiesEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAffiliationEvent;", "fetchAffiliations", "(Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAffiliationEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchManagedGuestAffiliationEvent;", "fetchManagedGuestAffiliations", "(Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchManagedGuestAffiliationEvent;", "Lcom/disney/wdpro/service/business/UserApiClient$JwtClaim;", "jwtClaims", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$JWTDataEvent;", "fetchJWT", "(Ljava/lang/String;[Lcom/disney/wdpro/service/business/UserApiClient$JwtClaim;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$JWTDataEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$JWTEvent;", "getJwt", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager$JWTEvent;", "jwtTemplateName", "(Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$JWTEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchUserAccessEvent;", "fetchUserAccessInfo", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchUserAccessEvent;", "Ljava/util/EnumSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "getAffiliations", "(Ljava/lang/String;)Ljava/util/EnumSet;", "Lxn0/f;", "getAffiliationsAsync", "(Ljava/lang/String;)Lxn0/f;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$GetUpdateAffiliationsEvent;", "getUpdatedAffiliations", "(Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$GetUpdateAffiliationsEvent;", "getProfileAsync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAggregatedProfileAsync", "getProfile", "()Lcom/disney/wdpro/service/model/Profile;", "getAggregatedProfile", "aggregatedProfile", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;", "getIdentityGuest", "()Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;", "identityGuest", "GetUpdateAffiliationsEvent", "ProfileDataEvent", "CompactProfileDataEvent", "JWTDataEvent", "JWTEvent", "FetchUserAccessEvent", "UserIdsDataEvent", "OneIdLoginEvent", "LoginDataEvent", "OneIdCreateAccountEvent", "CreateAccountDataEvent", "LogoutDataEvent", "ProfileAndPaymentEvent", "FetchAffiliationEvent", "FetchManagedGuestAffiliationEvent", "UpdateAvatarEvent", "FetchAllAvatarsEvent", "FetchAllAvatarsTaxonomiesEvent", "ProfileBundledEvent", "UpdateAccountEvent", "PaymentPlusAffiliationsEvent", "AffiliationsEvent", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ProfileManager {

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR*\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR*\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001bR$\u0010$\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010\tR(\u0010*\u001a\u0004\u0018\u00010\u00052\b\u0010)\u001a\u0004\u0018\u00010\u00058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'R$\u0010,\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010%\u001a\u0004\b-\u0010'\"\u0004\b.\u0010\t¨\u0006/"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$AffiliationsEvent;", "Lcom/disney/wdpro/commons/t;", "Ljava/lang/Void;", "<init>", "()V", "", "errorGuestAffiliations", "", "setErrorGuestAffiliations", "(Ljava/lang/Throwable;)V", "", "isSuccess", "()Z", "Lcom/disney/wdpro/service/model/Affiliations;", "userAffiliations", "Lcom/disney/wdpro/service/model/Affiliations;", "getUserAffiliations", "()Lcom/disney/wdpro/service/model/Affiliations;", "setUserAffiliations", "(Lcom/disney/wdpro/service/model/Affiliations;)V", "", "Lcom/disney/wdpro/profile_ui/model/adapter_items/MembershipsAndPassesItem;", "userAffiliationsForModel", "Ljava/util/List;", "getUserAffiliationsForModel", "()Ljava/util/List;", "setUserAffiliationsForModel", "(Ljava/util/List;)V", "Lcom/disney/wdpro/service/model/ManagedGuestAffiliation;", "guestAffiliations", "getGuestAffiliations", "setGuestAffiliations", "Lcom/disney/wdpro/service/model/Avatar;", "avatarList", "getAvatarList", "setAvatarList", "errorUserAffiliations", "Ljava/lang/Throwable;", "getErrorUserAffiliations", "()Ljava/lang/Throwable;", "setErrorUserAffiliations", "value", "errorrGuestAffiliations", "getErrorrGuestAffiliations", "errorAvatarList", "getErrorAvatarList", "setErrorAvatarList", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AffiliationsEvent extends t<Void> {

        @Nullable
        private List<Avatar> avatarList;

        @Nullable
        private Throwable errorAvatarList;

        @Nullable
        private Throwable errorUserAffiliations;

        @Nullable
        private Throwable errorrGuestAffiliations;

        @Nullable
        private List<ManagedGuestAffiliation> guestAffiliations;

        @Nullable
        private Affiliations userAffiliations;

        @Nullable
        private List<MembershipsAndPassesItem> userAffiliationsForModel;

        @Nullable
        public final List<Avatar> getAvatarList() {
            return this.avatarList;
        }

        @Nullable
        public final Throwable getErrorAvatarList() {
            return this.errorAvatarList;
        }

        @Nullable
        public final Throwable getErrorUserAffiliations() {
            return this.errorUserAffiliations;
        }

        @Nullable
        public final Throwable getErrorrGuestAffiliations() {
            return this.errorrGuestAffiliations;
        }

        @Nullable
        public final List<ManagedGuestAffiliation> getGuestAffiliations() {
            return this.guestAffiliations;
        }

        @Nullable
        public final Affiliations getUserAffiliations() {
            return this.userAffiliations;
        }

        @Nullable
        public final List<MembershipsAndPassesItem> getUserAffiliationsForModel() {
            return this.userAffiliationsForModel;
        }

        public boolean isSuccess() {
            return this.errorUserAffiliations == null;
        }

        public final void setAvatarList(@Nullable List<Avatar> list) {
            this.avatarList = list;
        }

        public final void setErrorAvatarList(@Nullable Throwable th) {
            this.errorAvatarList = th;
        }

        public final void setErrorGuestAffiliations(@Nullable Throwable errorGuestAffiliations) {
            this.errorrGuestAffiliations = errorGuestAffiliations;
        }

        public final void setErrorUserAffiliations(@Nullable Throwable th) {
            this.errorUserAffiliations = th;
        }

        public final void setGuestAffiliations(@Nullable List<ManagedGuestAffiliation> list) {
            this.guestAffiliations = list;
        }

        public final void setUserAffiliations(@Nullable Affiliations affiliations) {
            this.userAffiliations = affiliations;
        }

        public final void setUserAffiliationsForModel(@Nullable List<MembershipsAndPassesItem> list) {
            this.userAffiliationsForModel = list;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$CompactProfileDataEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/service/model/CompactProfile;", "<init>", "()V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CompactProfileDataEvent extends t<CompactProfile> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$CreateAccountDataEvent;", "Lcom/disney/wdpro/commons/t;", "", "<init>", "()V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CreateAccountDataEvent extends t<String> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAffiliationEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/service/model/Affiliations;", "<init>", "()V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FetchAffiliationEvent extends t<Affiliations> {
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsEvent;", "Lcom/disney/wdpro/commons/t;", "", "Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "<init>", "()V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FetchAllAvatarsEvent extends t<List<? extends UiAvatar>> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsTaxonomiesEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/service/model/avatar/CategorizedAvatarServiceResponse;", "<init>", "()V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FetchAllAvatarsTaxonomiesEvent extends t<CategorizedAvatarServiceResponse> {
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchManagedGuestAffiliationEvent;", "Lcom/disney/wdpro/commons/t;", "", "Lcom/disney/wdpro/service/model/ManagedGuestAffiliation;", "<init>", "()V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FetchManagedGuestAffiliationEvent extends t<List<? extends ManagedGuestAffiliation>> {
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchUserAccessEvent;", "Lcom/disney/wdpro/commons/t;", "Ljava/lang/Void;", "<init>", "()V", "", "swid", "Ljava/lang/String;", "getSwid", "()Ljava/lang/String;", "setSwid", "(Ljava/lang/String;)V", "accessToken", "getAccessToken", "setAccessToken", "Lcom/disney/wdpro/httpclient/authentication/model/AccessTokenStatus;", "accessTokenStatus", "Lcom/disney/wdpro/httpclient/authentication/model/AccessTokenStatus;", "getAccessTokenStatus", "()Lcom/disney/wdpro/httpclient/authentication/model/AccessTokenStatus;", "setAccessTokenStatus", "(Lcom/disney/wdpro/httpclient/authentication/model/AccessTokenStatus;)V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FetchUserAccessEvent extends t<Void> {

        @Nullable
        private String accessToken;

        @Nullable
        private AccessTokenStatus accessTokenStatus;
        public String swid;

        @Nullable
        public final String getAccessToken() {
            return this.accessToken;
        }

        @Nullable
        public final AccessTokenStatus getAccessTokenStatus() {
            return this.accessTokenStatus;
        }

        @NotNull
        public final String getSwid() {
            String str = this.swid;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("swid");
            return null;
        }

        public final void setAccessToken(@Nullable String str) {
            this.accessToken = str;
        }

        public final void setAccessTokenStatus(@Nullable AccessTokenStatus accessTokenStatus) {
            this.accessTokenStatus = accessTokenStatus;
        }

        public final void setSwid(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.swid = str;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$GetUpdateAffiliationsEvent;", "Lcom/disney/wdpro/commons/t;", "Ljava/util/EnumSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "<init>", "()V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class GetUpdateAffiliationsEvent extends t<EnumSet<Affiliations.Affiliation.AffiliationType>> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$JWTDataEvent;", "Lcom/disney/wdpro/commons/t;", "", "<init>", "()V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class JWTDataEvent extends t<String> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$JWTEvent;", "Lcom/disney/wdpro/commons/t;", "", "<init>", "()V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class JWTEvent extends t<String> {
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0013\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0007\"\u0004\b\u0015\u0010\u000bR\u0016\u0010\b\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0007\"\u0004\b\u0017\u0010\u000bR\"\u0010\u0018\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u0007\"\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "Lcom/disney/wdpro/commons/t;", "", "<init>", "()V", "", "hasWrongCredentials", "()Z", "wrongCredentials", "", "setWrongCredentials", "(Z)V", "Lcom/disney/wdpro/profile_ui/utils/LoginRequisites;", "loginRequisites", "Lcom/disney/wdpro/profile_ui/utils/LoginRequisites;", "getLoginRequisites", "()Lcom/disney/wdpro/profile_ui/utils/LoginRequisites;", "setLoginRequisites", "(Lcom/disney/wdpro/profile_ui/utils/LoginRequisites;)V", "isAccountLocked", "Z", "setAccountLocked", "isGatedAgeBand", "setGatedAgeBand", "isAccountSecurityLocked", "setAccountSecurityLocked", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LoginDataEvent extends t<String> {
        private boolean isAccountLocked;
        private boolean isAccountSecurityLocked;
        private boolean isGatedAgeBand;

        @Nullable
        private LoginRequisites loginRequisites;
        private boolean wrongCredentials;

        @Nullable
        public final LoginRequisites getLoginRequisites() {
            return this.loginRequisites;
        }

        /* JADX INFO: renamed from: hasWrongCredentials, reason: from getter */
        public final boolean getWrongCredentials() {
            return this.wrongCredentials;
        }

        /* JADX INFO: renamed from: isAccountLocked, reason: from getter */
        public final boolean getIsAccountLocked() {
            return this.isAccountLocked;
        }

        /* JADX INFO: renamed from: isAccountSecurityLocked, reason: from getter */
        public final boolean getIsAccountSecurityLocked() {
            return this.isAccountSecurityLocked;
        }

        /* JADX INFO: renamed from: isGatedAgeBand, reason: from getter */
        public final boolean getIsGatedAgeBand() {
            return this.isGatedAgeBand;
        }

        public final void setAccountLocked(boolean z) {
            this.isAccountLocked = z;
        }

        public final void setAccountSecurityLocked(boolean z) {
            this.isAccountSecurityLocked = z;
        }

        public final void setGatedAgeBand(boolean z) {
            this.isGatedAgeBand = z;
        }

        public final void setLoginRequisites(@Nullable LoginRequisites loginRequisites) {
            this.loginRequisites = loginRequisites;
        }

        public final void setWrongCredentials(boolean wrongCredentials) {
            this.wrongCredentials = wrongCredentials;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LogoutDataEvent;", "Lcom/disney/wdpro/commons/t;", "Ljava/lang/Void;", "<init>", "()V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LogoutDataEvent extends t<Void> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$OneIdCreateAccountEvent;", "Lcom/disney/wdpro/commons/t;", "", "<init>", "()V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OneIdCreateAccountEvent extends t<String> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$OneIdLoginEvent;", "Lcom/disney/wdpro/commons/t;", "", "<init>", "()V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OneIdLoginEvent extends t<String> {
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0010\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R*\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR*\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR$\u0010#\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010)\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R$\u0010,\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010$\u001a\u0004\b-\u0010&\"\u0004\b.\u0010(R$\u0010/\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010$\u001a\u0004\b0\u0010&\"\u0004\b1\u0010(¨\u00062"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$PaymentPlusAffiliationsEvent;", "Lcom/disney/wdpro/commons/t;", "Ljava/lang/Void;", "<init>", "()V", "", "isSuccess", "()Z", "Lcom/disney/wdpro/service/model/payment/PaymentAccountsResult;", "paymentAccounts", "Lcom/disney/wdpro/service/model/payment/PaymentAccountsResult;", "getPaymentAccounts", "()Lcom/disney/wdpro/service/model/payment/PaymentAccountsResult;", "setPaymentAccounts", "(Lcom/disney/wdpro/service/model/payment/PaymentAccountsResult;)V", "Lcom/disney/wdpro/service/model/Affiliations;", "userAffiliations", "Lcom/disney/wdpro/service/model/Affiliations;", "getUserAffiliations", "()Lcom/disney/wdpro/service/model/Affiliations;", "setUserAffiliations", "(Lcom/disney/wdpro/service/model/Affiliations;)V", "", "Lcom/disney/wdpro/service/model/ManagedGuestAffiliation;", "guestAffiliations", "Ljava/util/List;", "getGuestAffiliations", "()Ljava/util/List;", "setGuestAffiliations", "(Ljava/util/List;)V", "Lcom/disney/wdpro/service/model/Avatar;", "avatarList", "getAvatarList", "setAvatarList", "", "errorProfile", "Ljava/lang/Throwable;", "getErrorProfile", "()Ljava/lang/Throwable;", "setErrorProfile", "(Ljava/lang/Throwable;)V", "errorUserAffiliations", "getErrorUserAffiliations", "setErrorUserAffiliations", "errorGuestAffiliations", "getErrorGuestAffiliations", "setErrorGuestAffiliations", "errorAvatarList", "getErrorAvatarList", "setErrorAvatarList", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Deprecated(message = "This class should no longer used, since payment method functionality has moved to Wallet UI.")
    public static final class PaymentPlusAffiliationsEvent extends t<Void> {

        @Nullable
        private List<Avatar> avatarList;

        @Nullable
        private Throwable errorAvatarList;

        @Nullable
        private Throwable errorGuestAffiliations;

        @Nullable
        private Throwable errorProfile;

        @Nullable
        private Throwable errorUserAffiliations;

        @Nullable
        private List<ManagedGuestAffiliation> guestAffiliations;

        @Nullable
        private PaymentAccountsResult paymentAccounts;

        @Nullable
        private Affiliations userAffiliations;

        @Nullable
        public final List<Avatar> getAvatarList() {
            return this.avatarList;
        }

        @Nullable
        public final Throwable getErrorAvatarList() {
            return this.errorAvatarList;
        }

        @Nullable
        public final Throwable getErrorGuestAffiliations() {
            return this.errorGuestAffiliations;
        }

        @Nullable
        public final Throwable getErrorProfile() {
            return this.errorProfile;
        }

        @Nullable
        public final Throwable getErrorUserAffiliations() {
            return this.errorUserAffiliations;
        }

        @Nullable
        public final List<ManagedGuestAffiliation> getGuestAffiliations() {
            return this.guestAffiliations;
        }

        @Nullable
        public final PaymentAccountsResult getPaymentAccounts() {
            return this.paymentAccounts;
        }

        @Nullable
        public final Affiliations getUserAffiliations() {
            return this.userAffiliations;
        }

        public boolean isSuccess() {
            return this.errorProfile == null && this.errorUserAffiliations == null && this.errorGuestAffiliations == null;
        }

        public final void setAvatarList(@Nullable List<Avatar> list) {
            this.avatarList = list;
        }

        public final void setErrorAvatarList(@Nullable Throwable th) {
            this.errorAvatarList = th;
        }

        public final void setErrorGuestAffiliations(@Nullable Throwable th) {
            this.errorGuestAffiliations = th;
        }

        public final void setErrorProfile(@Nullable Throwable th) {
            this.errorProfile = th;
        }

        public final void setErrorUserAffiliations(@Nullable Throwable th) {
            this.errorUserAffiliations = th;
        }

        public final void setGuestAffiliations(@Nullable List<ManagedGuestAffiliation> list) {
            this.guestAffiliations = list;
        }

        public final void setPaymentAccounts(@Nullable PaymentAccountsResult paymentAccountsResult) {
            this.paymentAccounts = paymentAccountsResult;
        }

        public final void setUserAffiliations(@Nullable Affiliations affiliations) {
            this.userAffiliations = affiliations;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileAndPaymentEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileBundledEvent;", "Lcom/disney/wdpro/service/model/payment/PaymentAccountsResult;", "<init>", "()V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Deprecated(message = "This class should no longer used, since payment method functionality has moved to Wallet UI.")
    public static final class ProfileAndPaymentEvent extends ProfileBundledEvent<PaymentAccountsResult> {
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileBundledEvent;", "T", "Lcom/disney/wdpro/commons/t;", "<init>", "()V", "Lcom/disney/wdpro/service/model/Profile;", ProfileBaseFragment.PROFILE_ARG, "Lcom/disney/wdpro/service/model/Profile;", "getProfile", "()Lcom/disney/wdpro/service/model/Profile;", "setProfile", "(Lcom/disney/wdpro/service/model/Profile;)V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ProfileBundledEvent<T> extends t<T> {

        @Nullable
        private Profile profile;

        @Nullable
        public final Profile getProfile() {
            return this.profile;
        }

        public final void setProfile(@Nullable Profile profile) {
            this.profile = profile;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileDataEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/service/model/Profile;", "<init>", "()V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ProfileDataEvent extends t<Profile> {
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\"\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0007\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\nR\"\u0010\u000f\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UpdateAccountEvent;", "Lcom/disney/wdpro/commons/t;", "Ljava/lang/Void;", "<init>", "()V", "", "isInvalidBillingAddress", "Z", "()Z", "setInvalidBillingAddress", "(Z)V", "isInvalidShippingAddress", "setInvalidShippingAddress", "isInvalidValueFilthy", "setInvalidValueFilthy", "isExistingAccount", "setExistingAccount", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UpdateAccountEvent extends t<Void> {
        private boolean isExistingAccount;
        private boolean isInvalidBillingAddress;
        private boolean isInvalidShippingAddress;
        private boolean isInvalidValueFilthy;

        /* JADX INFO: renamed from: isExistingAccount, reason: from getter */
        public final boolean getIsExistingAccount() {
            return this.isExistingAccount;
        }

        /* JADX INFO: renamed from: isInvalidBillingAddress, reason: from getter */
        public final boolean getIsInvalidBillingAddress() {
            return this.isInvalidBillingAddress;
        }

        /* JADX INFO: renamed from: isInvalidShippingAddress, reason: from getter */
        public final boolean getIsInvalidShippingAddress() {
            return this.isInvalidShippingAddress;
        }

        /* JADX INFO: renamed from: isInvalidValueFilthy, reason: from getter */
        public final boolean getIsInvalidValueFilthy() {
            return this.isInvalidValueFilthy;
        }

        public final void setExistingAccount(boolean z) {
            this.isExistingAccount = z;
        }

        public final void setInvalidBillingAddress(boolean z) {
            this.isInvalidBillingAddress = z;
        }

        public final void setInvalidShippingAddress(boolean z) {
            this.isInvalidShippingAddress = z;
        }

        public final void setInvalidValueFilthy(boolean z) {
            this.isInvalidValueFilthy = z;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UpdateAvatarEvent;", "Lcom/disney/wdpro/commons/t;", "Ljava/lang/Void;", "<init>", "()V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UpdateAvatarEvent extends t<Void> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UserIdsDataEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/service/model/UserIdentification;", "<init>", "()V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UserIdsDataEvent extends t<UserIdentification> {
    }

    @UIEvent
    @NotNull
    FetchAffiliationEvent fetchAffiliations(@NotNull String swid);

    @UIEvent
    @NotNull
    FetchAllAvatarsEvent fetchAllAvatars();

    @UIEvent
    @NotNull
    FetchAllAvatarsTaxonomiesEvent fetchAllAvatarsTaxonomies();

    @UIEvent
    @NotNull
    CompactProfileDataEvent fetchCompactProfile(@NotNull String swid, @Nullable String[] jwt);

    @Deprecated(message = "use fetchCompactProfile(String swid, @Nullable String[] jwt) instead")
    @UIEvent
    @NotNull
    JWTDataEvent fetchJWT(@NotNull String swid, @NotNull UserApiClient.JwtClaim[] jwtClaims);

    @UIEvent
    @NotNull
    FetchManagedGuestAffiliationEvent fetchManagedGuestAffiliations(@NotNull String swid);

    @UIEvent
    @NotNull
    ProfileDataEvent fetchProfile(@NotNull String swid);

    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @UIEvent
    @NotNull
    ProfileAndPaymentEvent fetchProfileAndPaymentAccounts(@NotNull String swid, @Nullable String chargeAccountId);

    @UIEvent
    @NotNull
    FetchUserAccessEvent fetchUserAccessInfo();

    @UIEvent
    @NotNull
    UserIdsDataEvent fetchUserIds(@NotNull String swid);

    @NotNull
    EnumSet<Affiliations.Affiliation.AffiliationType> getAffiliations(@NotNull String swid);

    @NotNull
    xn0.f<EnumSet<Affiliations.Affiliation.AffiliationType>> getAffiliationsAsync(@NotNull String swid);

    @Nullable
    Profile getAggregatedProfile();

    @Nullable
    Object getAggregatedProfileAsync(@NotNull Continuation<? super Profile> continuation) throws IdentityException;

    @Nullable
    IdentityGuest getIdentityGuest();

    @Deprecated(message = "use getJwt(String jwtTemplateName) instead")
    @UIEvent
    @NotNull
    JWTEvent getJwt();

    @UIEvent
    @NotNull
    JWTEvent getJwt(@NotNull String jwtTemplateName);

    @Nullable
    Profile getProfile();

    @Nullable
    Object getProfileAsync(@NotNull Continuation<? super Profile> continuation) throws IdentityException;

    @UIEvent
    @NotNull
    GetUpdateAffiliationsEvent getUpdatedAffiliations(@NotNull String swid);

    @Deprecated(message = "This function should no longer used, since payment method functionality has moved to Wallet UI.")
    @UIEvent
    @NotNull
    PaymentPlusAffiliationsEvent loadPaymentAndAffiliationsData(@NotNull String swid, @Nullable String chargeAccountId);

    @UIEvent
    @NotNull
    AffiliationsEvent loadUserAffiliationsData(@NotNull String swid, @Nullable String chargeAccountId);

    void logoutUser();

    @UIEvent
    @NotNull
    UpdateAccountEvent updateAccountRequest(@NotNull Profile profile, @NotNull String swid, @Nullable Address shippingAddress, @Nullable Address billingAddress, @Nullable Phone mobilePhone, @Nullable Phone homePhone, @Nullable String email);

    @UIEvent
    @NotNull
    UpdateAvatarEvent updateAvatar(@NotNull String swid, @NotNull UiAvatar avatar);
}
