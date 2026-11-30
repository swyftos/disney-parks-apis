package com.disney.wdpro.profile_ui.identity.v5.mappers;

import com.disney.id.android.core.guest.Address;
import com.disney.id.android.core.guest.DisplayName;
import com.disney.id.android.core.guest.Entitlement;
import com.disney.id.android.core.guest.Geolocation;
import com.disney.id.android.core.guest.Guest;
import com.disney.id.android.core.guest.LinkedAccount;
import com.disney.id.android.core.guest.Marketing;
import com.disney.id.android.core.guest.Phone;
import com.disney.id.android.core.guest.Profile;
import com.disney.id.android.core.token.Token;
import com.disney.id.android.error.IdentitySDKError;
import com.disney.wdpro.profile_ui.identity.model.IdentityAddress;
import com.disney.wdpro.profile_ui.identity.model.IdentityDisplayName;
import com.disney.wdpro.profile_ui.identity.model.IdentityEntitlement;
import com.disney.wdpro.profile_ui.identity.model.IdentityException;
import com.disney.wdpro.profile_ui.identity.model.IdentityGeoLocation;
import com.disney.wdpro.profile_ui.identity.model.IdentityGuest;
import com.disney.wdpro.profile_ui.identity.model.IdentityLinkedAccount;
import com.disney.wdpro.profile_ui.identity.model.IdentityMarketing;
import com.disney.wdpro.profile_ui.identity.model.IdentityPhone;
import com.disney.wdpro.profile_ui.identity.model.IdentityProfile;
import com.disney.wdpro.profile_ui.identity.model.IdentityToken;
import com.disney.wdpro.service.business.AgeBandManager;
import com.disney.wdpro.service.model.AgeBand;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002\u001a\u0014\u0010\u0007\u001a\u00020\b*\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000\u001a\u0010\u0010\f\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010\u000eH\u0000\u001a\f\u0010\u000f\u001a\u00020\u0010*\u00020\u0011H\u0000\u001a\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013*\u0004\u0018\u00010\u0014H\u0000\u001a\f\u0010\u0015\u001a\u00020\u0016*\u00020\u0017H\u0000\u001a\f\u0010\u0018\u001a\u00020\u0019*\u00020\u001aH\u0000\u001a\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001c*\u0004\u0018\u00010\u001d2\u0006\u0010\n\u001a\u00020\u000bH\u0000\u001a\f\u0010\u001e\u001a\u00020\u001f*\u00020 H\u0000\u001a\f\u0010!\u001a\u00020\"*\u00020#H\u0000\u001a\f\u0010$\u001a\u00020%*\u00020&H\u0000¨\u0006'"}, d2 = {"toIdentityToken", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityToken;", "Lcom/disney/id/android/core/token/Token;", "decodeAccessTokenJwt", "Lcom/disney/wdpro/profile_ui/identity/v5/mappers/AccessTokenData;", "jwtToken", "", "toIdentityGuest", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;", "Lcom/disney/id/android/core/guest/Guest;", "ageBandManager", "Lcom/disney/wdpro/service/business/AgeBandManager;", "toIdentityDisplayName", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityDisplayName;", "Lcom/disney/id/android/core/guest/DisplayName;", "toIdentityEntitlement", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityEntitlement;", "Lcom/disney/id/android/core/guest/Entitlement;", "toIdentityGeolocation", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityGeoLocation;", "Lcom/disney/id/android/core/guest/Geolocation;", "toIdentityLinkedAccount", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityLinkedAccount;", "Lcom/disney/id/android/core/guest/LinkedAccount;", "toIdentityMarketing", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityMarketing;", "Lcom/disney/id/android/core/guest/Marketing;", "toIdentityProfile", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityProfile;", "Lcom/disney/id/android/core/guest/Profile;", "toIdentityAddress", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityAddress;", "Lcom/disney/id/android/core/guest/Address;", "toIdentityPhone", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityPhone;", "Lcom/disney/id/android/core/guest/Phone;", "toIdentityException", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityException;", "Lcom/disney/id/android/error/IdentitySDKError;", "profile-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nV5Mappers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 V5Mappers.kt\ncom/disney/wdpro/profile_ui/identity/v5/mappers/V5MappersKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,307:1\n1#2:308\n1563#3:309\n1634#3,3:310\n1563#3:313\n1634#3,3:314\n1563#3:317\n1634#3,3:318\n1563#3:321\n1634#3,3:322\n1563#3:325\n1634#3,3:326\n*S KotlinDebug\n*F\n+ 1 V5Mappers.kt\ncom/disney/wdpro/profile_ui/identity/v5/mappers/V5MappersKt\n*L\n119#1:309\n119#1:310,3\n122#1:313\n122#1:314,3\n123#1:317\n123#1:318,3\n226#1:321\n226#1:322,3\n244#1:325\n244#1:326,3\n*E\n"})
public final class V5MappersKt {
    private static final AccessTokenData decodeAccessTokenJwt(String str) {
        List listSplit$default;
        if (str != null && (listSplit$default = StringsKt.split$default(str, new char[]{'.'}, false, 0, 6, (Object) null)) != null) {
            if (listSplit$default.size() != 3) {
                listSplit$default = null;
            }
            if (listSplit$default != null) {
                byte[] bArrDecode = Base64.getUrlDecoder().decode(StringsKt.replace$default(StringsKt.replace$default((String) listSplit$default.get(1), '-', '+', false, 4, (Object) null), '_', '/', false, 4, (Object) null));
                Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                Charset charset = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
                return (AccessTokenData) GsonInstrumentation.fromJson(new Gson(), new String(bArrDecode, charset), AccessTokenData.class);
            }
        }
        return null;
    }

    @NotNull
    public static final IdentityAddress toIdentityAddress(@NotNull Address address) {
        Intrinsics.checkNotNullParameter(address, "<this>");
        return new IdentityAddress(address.getCity(), address.getCountry(), address.getDateCreated(), address.getDateLastModified(), address.getLine1(), address.getLine2(), address.getLine3(), address.getPostalCode(), address.getPreferred(), address.getStateProvince(), address.getType(), address.getAddressGuid());
    }

    @Nullable
    public static final IdentityDisplayName toIdentityDisplayName(@Nullable DisplayName displayName) {
        if (displayName == null) {
            return null;
        }
        return new IdentityDisplayName(displayName.getModerationStatusDate(), displayName.getProposedDisplayName(), displayName.getProposedStatus(), displayName.getDisplayName());
    }

    @NotNull
    public static final IdentityEntitlement toIdentityEntitlement(@NotNull Entitlement entitlement) {
        Intrinsics.checkNotNullParameter(entitlement, "<this>");
        return new IdentityEntitlement(entitlement.getAssetId(), entitlement.getDigitalAssetSourceName(), entitlement.getEffectiveDate(), entitlement.getExpirationDate(), entitlement.getPolicyType(), entitlement.getProductId(), entitlement.getDigitalAssetName());
    }

    @NotNull
    public static final IdentityException toIdentityException(@NotNull IdentitySDKError identitySDKError) {
        Intrinsics.checkNotNullParameter(identitySDKError, "<this>");
        return new IdentityException(identitySDKError.getCode().toString(), identitySDKError.getDeveloperMessage(), identitySDKError.getCause());
    }

    @Nullable
    public static final IdentityGeoLocation toIdentityGeolocation(@Nullable Geolocation geolocation) {
        if (geolocation != null) {
            return new IdentityGeoLocation(geolocation.getContinentAlpha2(), geolocation.getCountryAlpha2(), geolocation.getLatitude(), geolocation.getLongitude(), geolocation.getRegionAlpha2(), geolocation.getUsedFallback(), geolocation.getIp());
        }
        return null;
    }

    @NotNull
    public static final IdentityGuest toIdentityGuest(@NotNull Guest guest, @NotNull AgeBandManager ageBandManager) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Intrinsics.checkNotNullParameter(guest, "<this>");
        Intrinsics.checkNotNullParameter(ageBandManager, "ageBandManager");
        DisplayName displayName = guest.getDisplayName();
        ArrayList arrayList3 = null;
        IdentityDisplayName identityDisplayName = displayName != null ? toIdentityDisplayName(displayName) : null;
        List entitlements = guest.getEntitlements();
        if (entitlements != null) {
            List list = entitlements;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(toIdentityEntitlement((Entitlement) it.next()));
            }
        } else {
            arrayList = null;
        }
        String etag = guest.getEtag();
        Geolocation geolocation = guest.getGeolocation();
        IdentityGeoLocation identityGeolocation = geolocation != null ? toIdentityGeolocation(geolocation) : null;
        List linkedAccounts = guest.getLinkedAccounts();
        if (linkedAccounts != null) {
            List list2 = linkedAccounts;
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(toIdentityLinkedAccount((LinkedAccount) it2.next()));
            }
        } else {
            arrayList2 = null;
        }
        List marketing = guest.getMarketing();
        if (marketing != null) {
            List list3 = marketing;
            arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                arrayList3.add(toIdentityMarketing((Marketing) it3.next()));
            }
        }
        return new IdentityGuest(identityDisplayName, arrayList, etag, identityGeolocation, arrayList2, arrayList3, guest.getPayload(), guest.getS2(), toIdentityProfile(guest.getProfile(), ageBandManager));
    }

    @NotNull
    public static final IdentityLinkedAccount toIdentityLinkedAccount(@NotNull LinkedAccount linkedAccount) {
        Intrinsics.checkNotNullParameter(linkedAccount, "<this>");
        return new IdentityLinkedAccount(linkedAccount.getDateLastLogin(), linkedAccount.getDateRegistered(), linkedAccount.getEmail(), linkedAccount.isNRT(), linkedAccount.isPrimaryDID(), linkedAccount.getLoginDomains(), linkedAccount.getParentEmail(), linkedAccount.getRegisteredAffiliate(), linkedAccount.getRegisteredDomain(), linkedAccount.getStatus(), linkedAccount.getUsername(), linkedAccount.getSwid());
    }

    @NotNull
    public static final IdentityMarketing toIdentityMarketing(@NotNull Marketing marketing) {
        Intrinsics.checkNotNullParameter(marketing, "<this>");
        return new IdentityMarketing(marketing.getStatus(), marketing.getSubscribed(), marketing.getTextID(), marketing.getCode());
    }

    @NotNull
    public static final IdentityPhone toIdentityPhone(@NotNull Phone phone) {
        Intrinsics.checkNotNullParameter(phone, "<this>");
        return new IdentityPhone(phone.getPhoneGuid(), phone.getType(), phone.getNumber(), phone.getInternationalPrefix(), phone.getExtension(), phone.getPreferred(), phone.getCountryCode(), phone.getVerified(), phone.getDateCreated(), phone.getDateLastModified());
    }

    @Nullable
    public static final IdentityProfile toIdentityProfile(@Nullable Profile profile, @NotNull AgeBandManager ageBandManager) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(ageBandManager, "ageBandManager");
        ArrayList arrayList2 = null;
        if (profile == null) {
            return null;
        }
        List addresses = profile.getAddresses();
        if (addresses != null) {
            List list = addresses;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList3.add(toIdentityAddress((Address) it.next()));
            }
            arrayList = arrayList3;
        } else {
            arrayList = null;
        }
        AgeBand.Companion companion = AgeBand.Companion;
        com.disney.id.android.model.AgeBand ageBand = profile.getAgeBand();
        String key = ageBandManager.validate(companion.getValueOf(ageBand != null ? ageBand.name() : null)).getKey();
        Boolean ageBandAssumed = profile.getAgeBandAssumed();
        Boolean bool = Boolean.TRUE;
        String countryCodeDetected = profile.getCountryCodeDetected();
        String dateOfBirth = profile.getDateOfBirth();
        String email = profile.getEmail();
        Boolean emailVerified = profile.getEmailVerified();
        String firstName = profile.getFirstName();
        String gender = profile.getGender();
        Boolean boolIsAdultVerified = profile.isAdultVerified();
        Boolean boolIsShareable = profile.isShareable();
        String languagePreference = profile.getLanguagePreference();
        String lastName = profile.getLastName();
        Boolean linkedAccountsAvailable = profile.getLinkedAccountsAvailable();
        String middleName = profile.getMiddleName();
        String parentEmail = profile.getParentEmail();
        Boolean parentEmailVerified = profile.getParentEmailVerified();
        List phones = profile.getPhones();
        if (phones != null) {
            List list2 = phones;
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(toIdentityPhone((Phone) it2.next()));
            }
        }
        return new IdentityProfile(arrayList, key, ageBandAssumed, bool, countryCodeDetected, dateOfBirth, email, emailVerified, firstName, gender, boolIsAdultVerified, boolIsShareable, languagePreference, lastName, linkedAccountsAvailable, middleName, parentEmail, parentEmailVerified, arrayList2, profile.getPrefix(), profile.getPronunciationName(), profile.getReferenceId(), profile.getRegion(), profile.getRegistrationDate(), profile.getStatus(), profile.getSuffix(), profile.getSwid(), profile.getTestProfileFlag(), profile.getUsername());
    }

    @NotNull
    public static final IdentityToken toIdentityToken(@NotNull Token token) {
        Intrinsics.checkNotNullParameter(token, "<this>");
        AccessTokenData accessTokenDataDecodeAccessTokenJwt = decodeAccessTokenJwt(token.getAccessToken());
        Intrinsics.checkNotNull(accessTokenDataDecodeAccessTokenJwt);
        String accessToken = token.getAccessToken();
        Long lValueOf = Long.valueOf(token.getCreatedAt());
        Long expirationTime = accessTokenDataDecodeAccessTokenJwt.getExpirationTime();
        Long lValueOf2 = Long.valueOf(token.getExpiresIn());
        String accessTokenType = token.getAccessTokenType();
        Long authTime = accessTokenDataDecodeAccessTokenJwt.getAuthTime();
        String clientId = accessTokenDataDecodeAccessTokenJwt.getClientId();
        Long authTime2 = accessTokenDataDecodeAccessTokenJwt.getAuthTime();
        return new IdentityToken(accessToken, lValueOf, expirationTime, lValueOf2, accessTokenType, authTime, null, null, clientId, authTime2 != null ? Long.valueOf(authTime2.longValue() + IdentityToken.HIGH_TRUST_TTL) : null, null, token.getAccessToken(), null, null, null, null, token.getRefreshExpiresIn(), token.getRegion(), token.getScope(), null, accessTokenDataDecodeAccessTokenJwt.getSwid(), 9216, null);
    }
}
