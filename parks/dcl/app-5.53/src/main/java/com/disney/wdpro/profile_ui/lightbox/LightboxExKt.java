package com.disney.wdpro.profile_ui.lightbox;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.disney.id.android.Marketing;
import com.disney.id.android.Profile;
import com.disney.id.android.Token;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.AgeBand;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.ProfileData;
import com.disney.wdpro.service.model.Subscription;
import com.disney.wdpro.service.util.StringUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LightboxEx.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0001H\u0002\u001a \u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0001H\u0002\u001a \u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0001H\u0002\u001a\n\u0010\r\u001a\u00020\u000e*\u00020\u000f\u001a\n\u0010\u0010\u001a\u00020\u0011*\u00020\u0012¨\u0006\u0013"}, d2 = {"getAddresses", "", "Lcom/disney/wdpro/service/model/Address;", "oneIdAddresses", "Lcom/disney/id/android/Address;", "getPhones", "Lcom/disney/wdpro/service/model/Phone;", Profile.PHONES, "Lcom/disney/id/android/Phone;", "getSubscriptions", "Lcom/disney/wdpro/service/model/Subscription;", "marketing", "Lcom/disney/id/android/Marketing;", "toLightBoxToken", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxToken;", "Lcom/disney/id/android/Token;", "toProfile", "Lcom/disney/wdpro/service/model/Profile;", "Lcom/disney/id/android/Guest;", "profile-ui_release"}, k = 2, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nLightboxEx.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LightboxEx.kt\ncom/disney/wdpro/profile_ui/lightbox/LightboxExKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,101:1\n1549#2:102\n1620#2,3:103\n1549#2:106\n1620#2,3:107\n1549#2:110\n1620#2,3:111\n*S KotlinDebug\n*F\n+ 1 LightboxEx.kt\ncom/disney/wdpro/profile_ui/lightbox/LightboxExKt\n*L\n56#1:102\n56#1:103,3\n71#1:106\n71#1:107,3\n78#1:110\n78#1:111,3\n*E\n"})
public final class LightboxExKt {
    public static final com.disney.wdpro.service.model.Profile toProfile(Guest guest) {
        Boolean emailVerified;
        Intrinsics.checkNotNullParameter(guest, "<this>");
        Profile profile = guest.getProfile();
        return new com.disney.wdpro.service.model.Profile(guest.getEtag(), profile != null ? profile.getUsername() : null, profile != null ? profile.getDateOfBirth() : null, profile != null ? profile.getGender() : null, profile != null ? profile.getEmail() : null, profile != null ? profile.getLanguagePreference() : null, null, profile != null ? profile.getCountryCodeDetected() : null, new PersonName(profile != null ? profile.getPrefix() : null, profile != null ? profile.getFirstName() : null, profile != null ? profile.getMiddleName() : null, profile != null ? profile.getLastName() : null, profile != null ? profile.getSuffix() : null), getAddresses(profile != null ? profile.getAddresses() : null), getPhones(profile != null ? profile.getPhones() : null), StringUtils.formatDate2(profile != null ? profile.getRegistrationDate() : null), null, null, AgeBand.INSTANCE.getValueOf(profile != null ? profile.getAgeBand() : null), getSubscriptions(guest.getMarketing()), ProfileData.LoginType.EMAIL, null, null, Boolean.valueOf((profile == null || (emailVerified = profile.getEmailVerified()) == null) ? false : emailVerified.booleanValue()));
    }

    private static final List<Address> getAddresses(List<com.disney.id.android.Address> list) {
        if (list == null) {
            return null;
        }
        List<com.disney.id.android.Address> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (com.disney.id.android.Address address : list2) {
            arrayList.add(new Address.AddressBuilder().setAddressId(address.getAddressGuid()).setType(address.getType()).setCountry(address.getCountry()).setCity(address.getCity()).setStateOrProvince(address.getStateProvince()).setPostalCode(address.getPostalCode()).setLine1(address.getLine1()).setLine2(address.getLine2()).setLine3(address.getLine3()).setDateLastModified(address.getDateLastModified()).build());
        }
        return arrayList;
    }

    private static final List<Phone> getPhones(List<com.disney.id.android.Phone> list) {
        if (list == null) {
            return null;
        }
        List<com.disney.id.android.Phone> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (com.disney.id.android.Phone phone : list2) {
            Phone phone2 = new Phone(phone.getPhoneGuid(), phone.getNumber(), phone.getType(), phone.getPreferred());
            phone2.setInternationalPrefix(phone.getInternationalPrefix());
            phone2.setDateLastModified(phone.getDateLastModified());
            arrayList.add(phone2);
        }
        return arrayList;
    }

    private static final List<Subscription> getSubscriptions(List<Marketing> list) {
        if (list == null) {
            return null;
        }
        List<Marketing> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (Marketing marketing : list2) {
            String code = marketing.getCode();
            Intrinsics.checkNotNull(code);
            Boolean subscribed = marketing.getSubscribed();
            arrayList.add(new Subscription(code, subscribed != null ? subscribed.booleanValue() : false));
        }
        return arrayList;
    }

    public static final LightBoxToken toLightBoxToken(Token token) {
        Intrinsics.checkNotNullParameter(token, "<this>");
        return new LightBoxToken(token.getAccessExp(), token.getAccessToken(), token.getAccessTokenTTL(), token.getAuthenticator(), token.getClickbackType(), token.getClientId(), token.getHighTrustExp(), token.getHighTrustTTL(), token.getIat(), token.getIdToken(), token.getInitialGrantInChain(), token.getLoginValue(), token.getRefreshExp(), token.getRefreshToken(), token.getRefreshTokenTTL(), token.getScope(), token.getSessionTransferKey(), token.getSwid());
    }
}
