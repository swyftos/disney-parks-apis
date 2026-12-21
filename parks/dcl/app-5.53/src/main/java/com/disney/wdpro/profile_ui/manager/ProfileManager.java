package com.disney.wdpro.profile_ui.manager;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.ResponseEvent;
import com.disney.wdpro.httpclient.authentication.model.AccessTokenStatus;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.profile_ui.model.adapter_items.UiAvatar;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.ManagedGuestAffiliation;
import com.disney.wdpro.service.model.Profile;
import io.reactivex.Single;
import java.util.EnumSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\bf\u0018\u00002\u00020\u0001:\u000b!\"#$%&'()*+J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H'¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H'¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006,À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "", "", "swid", "chargeAccountId", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$AffiliationsEvent;", "loadUserAffiliationsData", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$AffiliationsEvent;", "", "logoutUser", "()V", "Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "avatar", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UpdateAvatarEvent;", "updateAvatar", "(Ljava/lang/String;Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UpdateAvatarEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsEvent;", "fetchAllAvatars", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAffiliationEvent;", "fetchAffiliations", "(Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAffiliationEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchUserAccessEvent;", "fetchUserAccessInfo", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchUserAccessEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$GetUpdateAffiliationsEvent;", "getUpdatedAffiliations", "(Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$GetUpdateAffiliationsEvent;", "Lio/reactivex/Single;", "Lcom/disney/wdpro/service/model/Profile;", "getAggregatedProfileAsync", "()Lio/reactivex/Single;", "aggregatedProfileAsync", "AffiliationsEvent", "CreateAccountDataEvent", "FetchAffiliationEvent", "FetchAllAvatarsEvent", "FetchUserAccessEvent", "GetUpdateAffiliationsEvent", "LoginDataEvent", "LogoutDataEvent", "OneIdCreateAccountEvent", "OneIdLoginEvent", "UpdateAvatarEvent", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface ProfileManager {

    /* JADX INFO: compiled from: ProfileManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$CreateAccountDataEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "", "()V", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class CreateAccountDataEvent extends ResponseEvent<String> {
    }

    /* JADX INFO: compiled from: ProfileManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAffiliationEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/service/model/Affiliations;", "()V", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class FetchAffiliationEvent extends ResponseEvent<Affiliations> {
    }

    /* JADX INFO: compiled from: ProfileManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "", "Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "()V", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class FetchAllAvatarsEvent extends ResponseEvent<List<? extends UiAvatar>> {
    }

    /* JADX INFO: compiled from: ProfileManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$GetUpdateAffiliationsEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Ljava/util/EnumSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "()V", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class GetUpdateAffiliationsEvent extends ResponseEvent<EnumSet<Affiliations.Affiliation.AffiliationType>> {
    }

    /* JADX INFO: compiled from: ProfileManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "", "<init>", "()V", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class LoginDataEvent extends ResponseEvent<String> {
    }

    /* JADX INFO: compiled from: ProfileManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LogoutDataEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Ljava/lang/Void;", "()V", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class LogoutDataEvent extends ResponseEvent<Void> {
    }

    /* JADX INFO: compiled from: ProfileManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$OneIdCreateAccountEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "", "()V", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class OneIdCreateAccountEvent extends ResponseEvent<String> {
    }

    /* JADX INFO: compiled from: ProfileManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$OneIdLoginEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "", "()V", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class OneIdLoginEvent extends ResponseEvent<String> {
    }

    /* JADX INFO: compiled from: ProfileManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UpdateAvatarEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Ljava/lang/Void;", "()V", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class UpdateAvatarEvent extends ResponseEvent<Void> {
    }

    @UIEvent
    FetchAffiliationEvent fetchAffiliations(String swid);

    @UIEvent
    FetchAllAvatarsEvent fetchAllAvatars();

    @UIEvent
    FetchUserAccessEvent fetchUserAccessInfo();

    Single<Profile> getAggregatedProfileAsync();

    @UIEvent
    GetUpdateAffiliationsEvent getUpdatedAffiliations(String swid);

    @UIEvent
    AffiliationsEvent loadUserAffiliationsData(String swid, String chargeAccountId);

    void logoutUser();

    @UIEvent
    UpdateAvatarEvent updateAvatar(String swid, UiAvatar avatar);

    /* JADX INFO: compiled from: ProfileManager.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchUserAccessEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Ljava/lang/Void;", "()V", "accessToken", "", "getAccessToken", "()Ljava/lang/String;", "setAccessToken", "(Ljava/lang/String;)V", "accessTokenStatus", "Lcom/disney/wdpro/httpclient/authentication/model/AccessTokenStatus;", "getAccessTokenStatus", "()Lcom/disney/wdpro/httpclient/authentication/model/AccessTokenStatus;", "setAccessTokenStatus", "(Lcom/disney/wdpro/httpclient/authentication/model/AccessTokenStatus;)V", "swid", "getSwid", "setSwid", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class FetchUserAccessEvent extends ResponseEvent<Void> {
        private String accessToken;
        private AccessTokenStatus accessTokenStatus;
        public String swid;

        public final String getSwid() {
            String str = this.swid;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("swid");
            return null;
        }

        public final void setSwid(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.swid = str;
        }

        public final String getAccessToken() {
            return this.accessToken;
        }

        public final void setAccessToken(String str) {
            this.accessToken = str;
        }

        public final AccessTokenStatus getAccessTokenStatus() {
            return this.accessTokenStatus;
        }

        public final void setAccessTokenStatus(AccessTokenStatus accessTokenStatus) {
            this.accessTokenStatus = accessTokenStatus;
        }
    }

    /* JADX INFO: compiled from: ProfileManager.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR*\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR$\u0010 \u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010\tR(\u0010&\u001a\u0004\u0018\u00010\u00052\b\u0010%\u001a\u0004\u0018\u00010\u00058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#R$\u0010(\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010!\u001a\u0004\b)\u0010#\"\u0004\b*\u0010\t¨\u0006+"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManager$AffiliationsEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Ljava/lang/Void;", "<init>", "()V", "", "errorGuestAffiliations", "", "setErrorGuestAffiliations", "(Ljava/lang/Throwable;)V", "", "isSuccess", "()Z", "Lcom/disney/wdpro/service/model/Affiliations;", "userAffiliations", "Lcom/disney/wdpro/service/model/Affiliations;", "getUserAffiliations", "()Lcom/disney/wdpro/service/model/Affiliations;", "setUserAffiliations", "(Lcom/disney/wdpro/service/model/Affiliations;)V", "", "Lcom/disney/wdpro/service/model/ManagedGuestAffiliation;", "guestAffiliations", "Ljava/util/List;", "getGuestAffiliations", "()Ljava/util/List;", "setGuestAffiliations", "(Ljava/util/List;)V", "Lcom/disney/wdpro/service/model/Avatar;", "avatarList", "getAvatarList", "setAvatarList", "errorUserAffiliations", "Ljava/lang/Throwable;", "getErrorUserAffiliations", "()Ljava/lang/Throwable;", "setErrorUserAffiliations", "<set-?>", "errorrGuestAffiliations", "getErrorrGuestAffiliations", "errorAvatarList", "getErrorAvatarList", "setErrorAvatarList", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class AffiliationsEvent extends ResponseEvent<Void> {
        private List<Avatar> avatarList;
        private Throwable errorAvatarList;
        private Throwable errorUserAffiliations;
        private Throwable errorrGuestAffiliations;
        private List<ManagedGuestAffiliation> guestAffiliations;
        private Affiliations userAffiliations;

        public final Affiliations getUserAffiliations() {
            return this.userAffiliations;
        }

        public final void setUserAffiliations(Affiliations affiliations) {
            this.userAffiliations = affiliations;
        }

        public final List<ManagedGuestAffiliation> getGuestAffiliations() {
            return this.guestAffiliations;
        }

        public final void setGuestAffiliations(List<ManagedGuestAffiliation> list) {
            this.guestAffiliations = list;
        }

        public final List<Avatar> getAvatarList() {
            return this.avatarList;
        }

        public final void setAvatarList(List<Avatar> list) {
            this.avatarList = list;
        }

        public final void setErrorUserAffiliations(Throwable th) {
            this.errorUserAffiliations = th;
        }

        public final void setErrorAvatarList(Throwable th) {
            this.errorAvatarList = th;
        }

        public final void setErrorGuestAffiliations(Throwable errorGuestAffiliations) {
            this.errorrGuestAffiliations = errorGuestAffiliations;
        }

        @Override // com.disney.wdpro.commons.ResponseEvent
        public boolean isSuccess() {
            return this.errorUserAffiliations == null;
        }
    }
}
