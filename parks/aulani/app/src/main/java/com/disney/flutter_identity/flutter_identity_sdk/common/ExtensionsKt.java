package com.disney.flutter_identity.flutter_identity_sdk.common;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.auth0.android.jwt.JWT;
import com.disney.id.android.OneIDRecoveryContext;
import com.disney.id.android.core.guest.Address;
import com.disney.id.android.core.guest.DisplayName;
import com.disney.id.android.core.guest.Entitlement;
import com.disney.id.android.core.guest.Geolocation;
import com.disney.id.android.core.guest.Guest;
import com.disney.id.android.core.guest.LinkedAccount;
import com.disney.id.android.core.guest.Marketing;
import com.disney.id.android.core.guest.Phone;
import com.disney.id.android.core.guest.Profile;
import com.disney.id.android.core.scalp.IdentitySiteConfigHolder;
import com.disney.id.android.core.token.Token;
import com.disney.id.android.error.IdentitySDKError;
import com.disney.id.android.error.IdentitySDKErrorCode;
import com.disney.wdpro.analytics.AdobeAnalyticsHelper;
import com.disney.wdpro.commons.deeplink.DeepLinkMagicAccess;
import io.flutter.plugin.common.MethodChannel;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Extensions.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u001a\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b\u001a\u0014\u0010\t\u001a\f\u0012\u0004\u0012\u00020\b\u0012\u0002\b\u00030\n*\u00020\u000b\u001a\u0014\u0010\t\u001a\f\u0012\u0004\u0012\u00020\b\u0012\u0002\b\u00030\n*\u00020\f\u001a\u0014\u0010\t\u001a\f\u0012\u0004\u0012\u00020\b\u0012\u0002\b\u00030\n*\u00020\r\u001a\u0014\u0010\t\u001a\f\u0012\u0004\u0012\u00020\b\u0012\u0002\b\u00030\n*\u00020\u000e\u001a\u0014\u0010\t\u001a\f\u0012\u0004\u0012\u00020\b\u0012\u0002\b\u00030\n*\u00020\u000f\u001a\u0014\u0010\t\u001a\f\u0012\u0004\u0012\u00020\b\u0012\u0002\b\u00030\n*\u00020\u0010\u001a\u0014\u0010\t\u001a\f\u0012\u0004\u0012\u00020\b\u0012\u0002\b\u00030\n*\u00020\u0011\u001a\u0014\u0010\t\u001a\f\u0012\u0004\u0012\u00020\b\u0012\u0002\b\u00030\n*\u00020\u0012\u001a\u0014\u0010\t\u001a\f\u0012\u0004\u0012\u00020\b\u0012\u0002\b\u00030\n*\u00020\u0013\u001a\u0014\u0010\t\u001a\f\u0012\u0004\u0012\u00020\b\u0012\u0002\b\u00030\n*\u00020\u0014¨\u0006\u0015"}, d2 = {"identityError", "", "Lio/flutter/plugin/common/MethodChannel$Result;", "error", "Lcom/disney/id/android/error/IdentitySDKError;", "getElapsedAuthTimeInMinutes", "", OneIDRecoveryContext.ACCESS_TOKEN, "", "toMap", "", "Lcom/disney/id/android/core/guest/Guest;", "Lcom/disney/id/android/core/guest/Entitlement;", "Lcom/disney/id/android/core/guest/LinkedAccount;", "Lcom/disney/id/android/core/token/Token;", "Lcom/disney/id/android/core/guest/Phone;", "Lcom/disney/id/android/core/guest/Address;", "Lcom/disney/id/android/core/guest/Profile;", "Lcom/disney/id/android/core/guest/Geolocation;", "Lcom/disney/id/android/core/guest/DisplayName;", "Lcom/disney/id/android/core/guest/Marketing;", "flutter_identity_sdk_release"}, k = 2, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ExtensionsKt {
    public static final void identityError(MethodChannel.Result result, IdentitySDKError identitySDKError) {
        String strName;
        String message;
        String developerMessage;
        IdentitySDKErrorCode code;
        Intrinsics.checkNotNullParameter(result, "<this>");
        if (identitySDKError == null || (code = identitySDKError.getCode()) == null || (strName = code.name()) == null) {
            strName = "500";
        }
        String str = "Unknown Error";
        if (identitySDKError == null || (message = identitySDKError.getMessage()) == null) {
            message = "Unknown Error";
        }
        if (identitySDKError != null && (developerMessage = identitySDKError.getDeveloperMessage()) != null) {
            str = developerMessage;
        }
        result.error(strName, message, str);
    }

    public static final long getElapsedAuthTimeInMinutes(String str) {
        Intrinsics.checkNotNullParameter(str, OneIDRecoveryContext.ACCESS_TOKEN);
        Long lAsLong = new JWT(str).getClaim(ConstantsKt.AUTH_TIME_CLAIM).asLong();
        Intrinsics.checkNotNull(lAsLong);
        return Duration.between(Instant.ofEpochSecond(lAsLong.longValue()), Instant.now()).toMinutes();
    }

    public static final Map<String, ?> toMap(Guest guest) {
        Intrinsics.checkNotNullParameter(guest, "<this>");
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        List<LinkedAccount> linkedAccounts = guest.getLinkedAccounts();
        if (linkedAccounts != null) {
            Iterator<T> it = linkedAccounts.iterator();
            while (it.hasNext()) {
                arrayList.add(toMap((LinkedAccount) it.next()));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        List<Marketing> marketing = guest.getMarketing();
        if (marketing != null) {
            Iterator<T> it2 = marketing.iterator();
            while (it2.hasNext()) {
                arrayList2.add(toMap((Marketing) it2.next()));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        List<Entitlement> entitlements = guest.getEntitlements();
        if (entitlements != null) {
            Iterator<T> it3 = entitlements.iterator();
            while (it3.hasNext()) {
                arrayList3.add(toMap((Entitlement) it3.next()));
            }
        }
        HashMap map2 = map;
        Profile profile = guest.getProfile();
        map2.put("profile", profile != null ? toMap(profile) : null);
        map2.put("linkedAccounts", arrayList);
        DisplayName displayName = guest.getDisplayName();
        map2.put("displayName", displayName != null ? toMap(displayName) : null);
        Geolocation geolocation = guest.getGeolocation();
        map2.put("geolocation", geolocation != null ? toMap(geolocation) : null);
        map2.put("marketing", arrayList2);
        map2.put("entitlements", arrayList3);
        map2.put("s2", guest.getS2());
        map2.put(AssuranceConstants.AssuranceEventKeys.PAYLOAD, guest.getPayload());
        map2.put(com.disney.id.android.Guest.ETAG, guest.getEtag());
        Token token = guest.getToken();
        map2.put("token", token != null ? toMap(token) : null);
        return map2;
    }

    public static final Map<String, ?> toMap(Entitlement entitlement) {
        Intrinsics.checkNotNullParameter(entitlement, "<this>");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("digitalAssetName", entitlement.getDigitalAssetName());
        mapCreateMapBuilder.put("digitalAssetSourceName", entitlement.getDigitalAssetSourceName());
        mapCreateMapBuilder.put("policyType", entitlement.getPolicyType());
        Long productId = entitlement.getProductId();
        if (productId != null) {
            mapCreateMapBuilder.put(DeepLinkMagicAccess.PRODUCT_ID_KEY, Long.valueOf(productId.longValue()));
        }
        Long assetId = entitlement.getAssetId();
        if (assetId != null) {
            mapCreateMapBuilder.put("assetId", Long.valueOf(assetId.longValue()));
        }
        Date effectiveDate = entitlement.getEffectiveDate();
        if (effectiveDate != null) {
            mapCreateMapBuilder.put("effectiveDate", Double.valueOf(effectiveDate.getTime()));
        }
        Date expirationDate = entitlement.getExpirationDate();
        if (expirationDate != null) {
            mapCreateMapBuilder.put("expirationDate", Double.valueOf(expirationDate.getTime()));
        }
        return MapsKt.build(mapCreateMapBuilder);
    }

    public static final Map<String, ?> toMap(LinkedAccount linkedAccount) {
        ArrayList arrayListEmptyList;
        Intrinsics.checkNotNullParameter(linkedAccount, "<this>");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("swid", linkedAccount.getSwid());
        mapCreateMapBuilder.put("isNRT", Boolean.valueOf(Intrinsics.areEqual(linkedAccount.isNRT(), true)));
        mapCreateMapBuilder.put("isPrimaryDID", Boolean.valueOf(Intrinsics.areEqual(linkedAccount.isPrimaryDID(), true)));
        mapCreateMapBuilder.put("username", linkedAccount.getUsername());
        mapCreateMapBuilder.put("email", linkedAccount.getEmail());
        mapCreateMapBuilder.put("dateRegistered", linkedAccount.getDateRegistered());
        mapCreateMapBuilder.put("dateLastLogin", linkedAccount.getDateLastLogin());
        mapCreateMapBuilder.put("registeredAffiliate", linkedAccount.getRegisteredAffiliate());
        mapCreateMapBuilder.put("registeredDomain", linkedAccount.getRegisteredDomain());
        List<String> loginDomains = linkedAccount.getLoginDomains();
        if (loginDomains == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            for (String str : loginDomains) {
                if (str != null) {
                    arrayList.add(str);
                }
            }
            arrayListEmptyList = arrayList;
        }
        mapCreateMapBuilder.put("loginDomains", arrayListEmptyList);
        mapCreateMapBuilder.put(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, linkedAccount.getStatus());
        return MapsKt.build(mapCreateMapBuilder);
    }

    public static final Map<String, ?> toMap(Token token) {
        Intrinsics.checkNotNullParameter(token, "<this>");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put(OneIDRecoveryContext.ACCESS_TOKEN, token.getAccessToken());
        mapCreateMapBuilder.put("idToken", token.getIdToken());
        mapCreateMapBuilder.put("tokenType", token.getTokenType());
        mapCreateMapBuilder.put("issuedTokenType", token.getIssuedTokenType());
        mapCreateMapBuilder.put(OneIDRecoveryContext.CREATED_AT, Long.valueOf(token.getCreatedAt()));
        mapCreateMapBuilder.put("expiresIn", Long.valueOf(token.getExpiresIn()));
        mapCreateMapBuilder.put("scope", token.getScope());
        return MapsKt.build(mapCreateMapBuilder);
    }

    public static final Map<String, ?> toMap(Phone phone) {
        Intrinsics.checkNotNullParameter(phone, "<this>");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("phoneGuid", phone.getPhoneGuid());
        mapCreateMapBuilder.put("type", phone.getType());
        mapCreateMapBuilder.put("number", phone.getNumber());
        mapCreateMapBuilder.put("internationalPrefix", phone.getInternationalPrefix());
        mapCreateMapBuilder.put("extension", phone.getExtension());
        mapCreateMapBuilder.put("countryCode", phone.getCountryCode());
        mapCreateMapBuilder.put("dateCreated", String.valueOf(phone.getDateCreated()));
        mapCreateMapBuilder.put("dateLastModified", String.valueOf(phone.getDateLastModified()));
        mapCreateMapBuilder.put("preferred", Boolean.valueOf(Intrinsics.areEqual(phone.getPreferred(), true)));
        mapCreateMapBuilder.put("verified", Boolean.valueOf(Intrinsics.areEqual(phone.getVerified(), true)));
        return MapsKt.build(mapCreateMapBuilder);
    }

    public static final Map<String, ?> toMap(Address address) {
        Intrinsics.checkNotNullParameter(address, "<this>");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("addressGuid", address.getAddressGuid());
        mapCreateMapBuilder.put("line1", address.getLine1());
        mapCreateMapBuilder.put("line2", address.getLine2());
        mapCreateMapBuilder.put("line3", address.getLine3());
        mapCreateMapBuilder.put("city", address.getCity());
        mapCreateMapBuilder.put("stateProvince", address.getStateProvince());
        mapCreateMapBuilder.put("postalCode", address.getPostalCode());
        mapCreateMapBuilder.put(IdentitySiteConfigHolder.COUNTRY, address.getCountry());
        mapCreateMapBuilder.put("dateCreated", String.valueOf(address.getDateCreated()));
        mapCreateMapBuilder.put("dateLastModified", String.valueOf(address.getDateLastModified()));
        mapCreateMapBuilder.put("preferred", Boolean.valueOf(Intrinsics.areEqual(address.getPreferred(), true)));
        return MapsKt.build(mapCreateMapBuilder);
    }

    public static final Map<String, ?> toMap(Profile profile) {
        ArrayList arrayListEmptyList;
        ArrayList arrayListEmptyList2;
        Intrinsics.checkNotNullParameter(profile, "<this>");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        List<Phone> phones = profile.getPhones();
        if (phones == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        } else {
            List<Phone> list = phones;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(toMap((Phone) it.next()));
            }
            arrayListEmptyList = arrayList;
        }
        mapCreateMapBuilder.put(com.disney.id.android.Profile.PHONES, arrayListEmptyList);
        List<Address> addresses = profile.getAddresses();
        if (addresses == null) {
            arrayListEmptyList2 = CollectionsKt.emptyList();
        } else {
            List<Address> list2 = addresses;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(toMap((Address) it2.next()));
            }
            arrayListEmptyList2 = arrayList2;
        }
        mapCreateMapBuilder.put(com.disney.id.android.Profile.ADDRESSES, arrayListEmptyList2);
        mapCreateMapBuilder.put("swid", profile.getSwid());
        mapCreateMapBuilder.put("referenceId", profile.getReferenceId());
        mapCreateMapBuilder.put("testProfileFlag", profile.getTestProfileFlag());
        mapCreateMapBuilder.put("username", profile.getUsername());
        mapCreateMapBuilder.put("prefix", profile.getPrefix());
        mapCreateMapBuilder.put("firstName", profile.getFirstName());
        mapCreateMapBuilder.put("middleName", profile.getMiddleName());
        mapCreateMapBuilder.put("lastName", profile.getLastName());
        mapCreateMapBuilder.put("suffix", profile.getSuffix());
        mapCreateMapBuilder.put("languagePreference", profile.getLanguagePreference());
        mapCreateMapBuilder.put("region", profile.getRegion());
        mapCreateMapBuilder.put("email", profile.getEmail());
        mapCreateMapBuilder.put("parentEmail", profile.getParentEmail());
        mapCreateMapBuilder.put("dateOfBirth", profile.getDateOfBirth());
        mapCreateMapBuilder.put("gender", profile.getGender());
        mapCreateMapBuilder.put("ageBand", profile.getAgeBand());
        mapCreateMapBuilder.put("countryCodeDetected", profile.getCountryCodeDetected());
        mapCreateMapBuilder.put("registrationDate", String.valueOf(profile.getRegistrationDate()));
        mapCreateMapBuilder.put(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, profile.getStatus());
        mapCreateMapBuilder.put("pronunciationName", profile.getPronunciationName());
        Boolean ageBandAssumed = profile.getAgeBandAssumed();
        Intrinsics.checkNotNull(ageBandAssumed);
        mapCreateMapBuilder.put("ageBandAssumed", ageBandAssumed);
        Boolean emailVerified = profile.getEmailVerified();
        Intrinsics.checkNotNull(emailVerified);
        mapCreateMapBuilder.put("emailVerified", emailVerified);
        Boolean parentEmailVerified = profile.getParentEmailVerified();
        Intrinsics.checkNotNull(parentEmailVerified);
        mapCreateMapBuilder.put("parentEmailVerified", parentEmailVerified);
        Boolean linkedAccountsAvailable = profile.getLinkedAccountsAvailable();
        Intrinsics.checkNotNull(linkedAccountsAvailable);
        mapCreateMapBuilder.put("linkedAccountsAvailable", linkedAccountsAvailable);
        mapCreateMapBuilder.put("isShareable", Boolean.valueOf(Intrinsics.areEqual(profile.isShareable(), true)));
        mapCreateMapBuilder.put("isAdultVerified", Boolean.valueOf(Intrinsics.areEqual(profile.isAdultVerified(), true)));
        return MapsKt.build(mapCreateMapBuilder);
    }

    public static final Map<String, ?> toMap(Geolocation geolocation) {
        Intrinsics.checkNotNullParameter(geolocation, "<this>");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("ip", geolocation.getIp());
        mapCreateMapBuilder.put("continentAlpha2", geolocation.getContinentAlpha2());
        mapCreateMapBuilder.put("countryAlpha2", geolocation.getCountryAlpha2());
        Double latitude = geolocation.getLatitude();
        if (latitude != null) {
            mapCreateMapBuilder.put(AdobeAnalyticsHelper.KEY_LATITUDE, Double.valueOf(latitude.doubleValue()));
        }
        Double longitude = geolocation.getLongitude();
        if (longitude != null) {
            mapCreateMapBuilder.put(AdobeAnalyticsHelper.KEY_LONGITUDE, Double.valueOf(longitude.doubleValue()));
        }
        mapCreateMapBuilder.put("usedFallback", Boolean.valueOf(Intrinsics.areEqual(geolocation.getUsedFallback(), true)));
        return MapsKt.build(mapCreateMapBuilder);
    }

    public static final Map<String, ?> toMap(DisplayName displayName) {
        Intrinsics.checkNotNullParameter(displayName, "<this>");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("displayName", displayName.getDisplayName());
        mapCreateMapBuilder.put("proposedDisplayName", displayName.getProposedDisplayName());
        mapCreateMapBuilder.put("proposedStatus", displayName.getProposedStatus());
        mapCreateMapBuilder.put("moderatedStatusDate", displayName.getModeratedStatusDate());
        return MapsKt.build(mapCreateMapBuilder);
    }

    public static final Map<String, ?> toMap(Marketing marketing) {
        Intrinsics.checkNotNullParameter(marketing, "<this>");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("code", marketing.getCode());
        mapCreateMapBuilder.put(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, marketing.getStatus());
        mapCreateMapBuilder.put("textID", marketing.getTextID());
        mapCreateMapBuilder.put("subscribed", Boolean.valueOf(Intrinsics.areEqual(marketing.getSubscribed(), true)));
        return MapsKt.build(mapCreateMapBuilder);
    }
}
