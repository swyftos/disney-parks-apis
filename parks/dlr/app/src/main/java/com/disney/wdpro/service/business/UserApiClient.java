package com.disney.wdpro.service.business;

import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.CacheEvict;
import com.disney.wdpro.midichlorian.annotations.Cacheable;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.CompactProfile;
import com.disney.wdpro.service.model.GuestAffiliations;
import com.disney.wdpro.service.model.ManagedGuestAffiliation;
import com.disney.wdpro.service.model.NameParts;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.ProfileGuestBody;
import com.disney.wdpro.service.model.ProfileResponse;
import com.disney.wdpro.service.model.UserIdentification;
import com.disney.wdpro.service.model.avatar.CategorizedAvatarServiceResponse;
import com.disney.wdpro.service.utils.Constants;
import java.io.IOException;
import java.util.EnumSet;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001,J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H'J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H'J\u001c\u0010\u0007\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0006H'J\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0006H'J\u001c\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0006H'J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H'J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J'\u0010\u0012\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0015H&¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0005\u001a\u00020\u0006H&J%\u0010\u001a\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0015H'¢\u0006\u0002\u0010\u001dJ\u001c\u0010\u001e\u001a\u00020\u001f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010 \u001a\u0004\u0018\u00010!H'J\b\u0010\"\u001a\u00020#H'J\u000e\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u000bH'J\u0018\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u000b2\b\u0010&\u001a\u0004\u0018\u00010\u0006H'J\u0018\u0010'\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u0006H'J\b\u0010*\u001a\u00020+H'¨\u0006-À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/service/business/UserApiClient;", "Lcom/disney/wdpro/midichlorian/CacheContextModifier;", "Lcom/disney/wdpro/service/business/UserErrorHandler;", "getUserIds", "Lcom/disney/wdpro/service/model/UserIdentification;", "swid", "", "getAffiliations", "Lcom/disney/wdpro/service/model/Affiliations;", APIConstants.UrlParams.SITE, "getManagedGuestsAffiliations", "", "Lcom/disney/wdpro/service/model/ManagedGuestAffiliation;", "getGuestAffiliations", "Lcom/disney/wdpro/service/model/GuestAffiliations;", "xid", "getProfile", "Lcom/disney/wdpro/service/model/Profile;", "getCompactProfile", "Lcom/disney/wdpro/service/model/CompactProfile;", "jwt", "", "(Ljava/lang/String;[Ljava/lang/String;)Lcom/disney/wdpro/service/model/CompactProfile;", "getAffiliationsSummaryCompact", "Ljava/util/EnumSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "getJWT", APIConstants.UrlParams.JWT_CLAIMS, "Lcom/disney/wdpro/service/business/UserApiClient$JwtClaim;", "(Ljava/lang/String;[Lcom/disney/wdpro/service/business/UserApiClient$JwtClaim;)Ljava/lang/String;", "updateProfile", "Lcom/disney/wdpro/service/model/ProfileResponse;", "profileGuestBody", "Lcom/disney/wdpro/service/model/ProfileGuestBody;", "getNameParts", "Lcom/disney/wdpro/service/model/NameParts;", "getAllAvatars", "Lcom/disney/wdpro/service/model/Avatar;", "destination", "updateAvatar", "", APIConstants.JsonKeys.AVATAR_ID, "getAvatarTaxonomies", "Lcom/disney/wdpro/service/model/avatar/CategorizedAvatarServiceResponse;", "JwtClaim", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface UserApiClient extends CacheContextModifier<UserApiClient>, UserErrorHandler {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/service/business/UserApiClient$JwtClaim;", "", Constants.VALUE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "SWID", "ACCESS_TOKEN", "EMAIL", "toString", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum JwtClaim {
        SWID("swid"),
        ACCESS_TOKEN("access_token"),
        EMAIL("email");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        JwtClaim(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<JwtClaim> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            return this.value;
        }
    }

    @Cacheable
    @NotNull
    Affiliations getAffiliations(@Nullable String swid) throws IOException;

    @Cacheable
    @NotNull
    Affiliations getAffiliations(@Nullable String swid, @Nullable String site) throws IOException;

    @NotNull
    EnumSet<Affiliations.Affiliation.AffiliationType> getAffiliationsSummaryCompact(@NotNull String swid) throws IOException;

    @NotNull
    @Deprecated(message = "")
    @Cacheable
    List<Avatar> getAllAvatars() throws IOException;

    @Cacheable
    @NotNull
    List<Avatar> getAllAvatars(@Nullable String destination) throws IOException;

    @Cacheable
    @NotNull
    CategorizedAvatarServiceResponse getAvatarTaxonomies() throws IOException;

    @NotNull
    CompactProfile getCompactProfile(@Nullable String swid) throws IOException;

    @NotNull
    CompactProfile getCompactProfile(@Nullable String swid, @Nullable String[] jwt) throws IOException;

    @Cacheable
    @NotNull
    GuestAffiliations getGuestAffiliations(@Nullable String xid, @Nullable String site) throws IOException;

    @Deprecated(message = "JWT should be obtained through getCompactProfile(String swid, String[] jwt)")
    @CacheEvict
    @Nullable
    String getJWT(@NotNull String swid, @NotNull JwtClaim[] jwtClaims) throws IOException;

    @Cacheable
    @NotNull
    List<ManagedGuestAffiliation> getManagedGuestsAffiliations(@Nullable String swid, @Nullable String site) throws IOException;

    @Cacheable
    @NotNull
    NameParts getNameParts() throws IOException;

    @Deprecated(message = "")
    @Cacheable
    @NotNull
    Profile getProfile(@Nullable String swid) throws IOException;

    @Cacheable
    @NotNull
    UserIdentification getUserIds(@NotNull String swid) throws IOException;

    @CacheEvict
    void updateAvatar(@NotNull String swid, @NotNull String avatarId) throws JSONException, IOException;

    @CacheEvict
    @NotNull
    ProfileResponse updateProfile(@Nullable String swid, @Nullable ProfileGuestBody profileGuestBody) throws UserErrorHandler.InvalidValueFilthyException, UserErrorHandler.UserAlreadyExistException, UserErrorHandler.IncrementalRegistrationKidException, IOException, UserErrorHandler.InvalidAddressException;
}
