package com.disney.wdpro.profile_ui.identity.v4.mappers;

import com.disney.id.android.Address;
import com.disney.id.android.DisplayName;
import com.disney.id.android.Entitlement;
import com.disney.id.android.Geolocation;
import com.disney.id.android.Guest;
import com.disney.id.android.LinkedAccount;
import com.disney.id.android.Marketing;
import com.disney.id.android.OneIDError;
import com.disney.id.android.Phone;
import com.disney.id.android.Profile;
import com.disney.id.android.Token;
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
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.service.business.AgeBandManager;
import com.disney.wdpro.service.model.AgeBand;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000v\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0014\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001a\u0010\u0010\b\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010\nH\u0000\u001a\f\u0010\u000b\u001a\u00020\f*\u00020\rH\u0000\u001a\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010\u0010H\u0000\u001a\f\u0010\u0011\u001a\u00020\u0012*\u00020\u0013H\u0000\u001a\f\u0010\u0014\u001a\u00020\u0015*\u00020\u0016H\u0000\u001a\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u0018*\u0004\u0018\u00010\u00192\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001a\f\u0010\u001a\u001a\u00020\u001b*\u00020\u001cH\u0000\u001a\f\u0010\u001d\u001a\u00020\u001e*\u00020\u001fH\u0000\u001a\f\u0010 \u001a\u00020!*\u00020\"H\u0000¨\u0006#"}, d2 = {"toIdentityToken", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityToken;", "Lcom/disney/id/android/Token;", "toIdentityGuest", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;", "Lcom/disney/id/android/Guest;", "ageBandManager", "Lcom/disney/wdpro/service/business/AgeBandManager;", "toIdentityDisplayName", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityDisplayName;", "Lcom/disney/id/android/DisplayName;", "toIdentityEntitlement", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityEntitlement;", "Lcom/disney/id/android/Entitlement;", "toIdentityGeolocation", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityGeoLocation;", "Lcom/disney/id/android/Geolocation;", "toIdentityLinkedAccount", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityLinkedAccount;", "Lcom/disney/id/android/LinkedAccount;", "toIdentityMarketing", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityMarketing;", "Lcom/disney/id/android/Marketing;", "toIdentityProfile", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityProfile;", "Lcom/disney/id/android/Profile;", "toIdentityAddress", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityAddress;", "Lcom/disney/id/android/Address;", "toIdentityPhone", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityPhone;", "Lcom/disney/id/android/Phone;", "toIdentityException", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityException;", "Lcom/disney/id/android/OneIDError;", "profile-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nV4Mappers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 V4Mappers.kt\ncom/disney/wdpro/profile_ui/identity/v4/mappers/V4MappersKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,257:1\n1#2:258\n1563#3:259\n1634#3,3:260\n1563#3:263\n1634#3,3:264\n1563#3:267\n1634#3,3:268\n1563#3:271\n1634#3,3:272\n1563#3:275\n1634#3,3:276\n*S KotlinDebug\n*F\n+ 1 V4Mappers.kt\ncom/disney/wdpro/profile_ui/identity/v4/mappers/V4MappersKt\n*L\n69#1:259\n69#1:260,3\n72#1:263\n72#1:264,3\n73#1:267\n73#1:268,3\n176#1:271\n176#1:272,3\n194#1:275\n194#1:276,3\n*E\n"})
public final class V4MappersKt {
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
        return new IdentityDisplayName(displayName.getModeratedStatusDate(), displayName.getProposedDisplayName(), displayName.getProposedStatus(), displayName.getDisplayName());
    }

    @NotNull
    public static final IdentityEntitlement toIdentityEntitlement(@NotNull Entitlement entitlement) {
        Intrinsics.checkNotNullParameter(entitlement, "<this>");
        return new IdentityEntitlement(entitlement.getAssetId(), entitlement.getDigitalAssetSourceName(), entitlement.getEffectiveDate(), entitlement.getExpirationDate(), entitlement.getPolicyType(), entitlement.getProductId(), entitlement.getDigitalAssetName());
    }

    @NotNull
    public static final IdentityException toIdentityException(@NotNull OneIDError oneIDError) {
        Intrinsics.checkNotNullParameter(oneIDError, "<this>");
        return new IdentityException(oneIDError.getCode(), oneIDError.getMessage(), oneIDError.getThrowable());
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
        String upperCase;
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
        String ageBand = profile.getAgeBand();
        if (ageBand != null) {
            upperCase = ageBand.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } else {
            upperCase = null;
        }
        String key = ageBandManager.validate(companion.getValueOf(upperCase)).getKey();
        Boolean ageBandAssumed = profile.getAgeBandAssumed();
        Boolean complete = profile.getComplete();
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
        return new IdentityProfile(arrayList, key, ageBandAssumed, complete, countryCodeDetected, dateOfBirth, email, emailVerified, firstName, gender, boolIsAdultVerified, boolIsShareable, languagePreference, lastName, linkedAccountsAvailable, middleName, parentEmail, parentEmailVerified, arrayList2, profile.getPrefix(), profile.getPronunciationName(), profile.getReferenceId(), profile.getRegion(), profile.getRegistrationDate(), profile.getStatus(), profile.getSuffix(), profile.getSwid(), profile.getTestProfileFlag(), profile.getUsername());
    }

    @NotNull
    public static final IdentityToken toIdentityToken(@NotNull Token token) {
        Intrinsics.checkNotNullParameter(token, "<this>");
        String accessToken = token.getAccessToken();
        Long iat = token.getIat();
        Long lValueOf = iat != null ? Long.valueOf(iat.longValue() / ((long) Constants.MILLIS_PER_SECOND)) : null;
        Long accessExp = token.getAccessExp();
        Long lValueOf2 = accessExp != null ? Long.valueOf(accessExp.longValue() / ((long) Constants.MILLIS_PER_SECOND)) : null;
        Long accessTokenTTL = token.getAccessTokenTTL();
        Long initialGrantInChain = token.getInitialGrantInChain();
        Long lValueOf3 = initialGrantInChain != null ? Long.valueOf(initialGrantInChain.longValue() / ((long) Constants.MILLIS_PER_SECOND)) : null;
        String authenticator = token.getAuthenticator();
        String clickbackType = token.getClickbackType();
        String clientId = token.getClientId();
        Long highTrustExp = token.getHighTrustExp();
        Long lValueOf4 = highTrustExp != null ? Long.valueOf(highTrustExp.longValue() / ((long) Constants.MILLIS_PER_SECOND)) : null;
        Long highTrustTTL = token.getHighTrustTTL();
        String idToken = token.getIdToken();
        String loginValue = token.getLoginValue();
        String refreshToken = token.getRefreshToken();
        Long refreshExp = token.getRefreshExp();
        return new IdentityToken(accessToken, lValueOf, lValueOf2, accessTokenTTL, null, lValueOf3, authenticator, clickbackType, clientId, lValueOf4, highTrustTTL, idToken, loginValue, null, refreshToken, refreshExp != null ? Long.valueOf(refreshExp.longValue() / ((long) Constants.MILLIS_PER_SECOND)) : null, token.getRefreshTokenTTL(), null, token.getScope(), token.getSessionTransferKey(), token.getSwid(), 8192, null);
    }
}
