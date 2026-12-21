package com.disney.wdpro.service.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.disney.id.android.Guest;
import com.disney.wdpro.service.util.ProfileUtils;
import com.disney.wdpro.service.util.StringUtils;
import com.google.common.base.Optional;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Profile.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 a2\u00020\u0001:\u0001aBé\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u000e\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!¢\u0006\u0002\u0010\"J!\u0010V\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0082\bJ\u0012\u0010W\u001a\u0004\u0018\u00010\u000f2\u0006\u0010X\u001a\u00020\u0003H\u0002J\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\u0012\u0010Z\u001a\u0004\u0018\u00010\u00112\u0006\u0010X\u001a\u00020\u0003H\u0002J\f\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eJ\b\u0010\\\u001a\u0004\u0018\u00010]J\f\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00190\u000eJ\u0014\u0010_\u001a\u00020`2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eR2\u0010#\u001a&\u0012\f\u0012\n &*\u0004\u0018\u00010%0% &*\u0012\u0012\f\u0012\n &*\u0004\u0018\u00010%0%\u0018\u00010$0$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010)\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010,\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0010\u0010/\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u00101R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u00101R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u00101R\u0015\u0010 \u001a\u0004\u0018\u00010!¢\u0006\n\n\u0002\u00109\u001a\u0004\b7\u00108R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u00101R\u0011\u0010;\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b<\u00101R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u00101R\u0013\u0010>\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0011\u0010A\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0011\u0010C\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\bC\u0010BR\u0011\u0010D\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\bD\u0010BR\u0011\u0010E\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\bE\u0010BR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bF\u00101R\u001b\u0010G\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010\u000e8G¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\bK\u0010LR\u0013\u0010M\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\bN\u0010@R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\bO\u0010PR\u0016\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010Q\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\bR\u0010.R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bS\u00101R\u0016\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bT\u00101R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bU\u00101¨\u0006b"}, d2 = {"Lcom/disney/wdpro/service/model/Profile;", "Ljava/io/Serializable;", Guest.ETAG, "", C4Replicator.REPLICATOR_AUTH_USER_NAME, "dateOfBirth", "gender", "email", "languagePreference", "status", "countryCode", "name", "Lcom/disney/wdpro/service/model/PersonName;", com.disney.id.android.Profile.ADDRESSES, "", "Lcom/disney/wdpro/service/model/Address;", com.disney.id.android.Profile.PHONES, "Lcom/disney/wdpro/service/model/Phone;", "registrationDate", "avatarObject", "Lcom/disney/wdpro/service/model/Avatar;", "xid", "ageBand", "Lcom/disney/wdpro/service/model/AgeBand;", "subscriptions", "Lcom/disney/wdpro/service/model/Subscription;", "loginType", "Lcom/disney/wdpro/service/model/ProfileData$LoginType;", "communicationPreference", AffiliationSummaryCompactResponseDeserializer.COMPACT_AFFILIATIONS_SUBTYPES_FIELD, "Ljava/util/HashSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationWithSubtypes;", "emailVerified", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/service/model/PersonName;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/service/model/Avatar;Ljava/lang/String;Lcom/disney/wdpro/service/model/AgeBand;Ljava/util/List;Lcom/disney/wdpro/service/model/ProfileData$LoginType;Ljava/lang/String;Ljava/util/HashSet;Ljava/lang/Boolean;)V", "_avatar", "Lcom/google/common/base/Optional;", "Lcom/disney/wdpro/service/model/ProfileAvatar;", "kotlin.jvm.PlatformType", "getAgeBand", "()Lcom/disney/wdpro/service/model/AgeBand;", "avatar", "getAvatar", "()Lcom/disney/wdpro/service/model/Avatar;", "billingAddress", "getBillingAddress", "()Lcom/disney/wdpro/service/model/Address;", "characterVal", "getCommunicationPreference", "()Ljava/lang/String;", "getCompactAffiliationsSubtypes", "()Ljava/util/HashSet;", "getCountryCode", "getDateOfBirth", "getEmail", "getEmailVerified", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getEtag", "fullName", "getFullName", "getGender", "homePhone", "getHomePhone", "()Lcom/disney/wdpro/service/model/Phone;", "isAdult", "()Z", "isAgeOverTen", "isInfant", "isUnderAge", "getLanguagePreference", "legalDocuments", "Lcom/disney/wdpro/service/model/LegalDocument;", "getLegalDocuments", "()Ljava/util/List;", "getLoginType", "()Lcom/disney/wdpro/service/model/ProfileData$LoginType;", "mobilePhone", "getMobilePhone", "getName", "()Lcom/disney/wdpro/service/model/PersonName;", "shippingAddress", "getShippingAddress", "getStatus", "getUsername", "getXid", "cleanAddresses", "getAddressByType", "type", "getAddresses", "getPhoneByType", "getPhones", "getRegistrationDate", "Ljava/util/Date;", "getSubscriptions", "setPhones", "", "Companion", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nProfile.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Profile.kt\ncom/disney/wdpro/service/model/Profile\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,179:1\n1549#2:180\n1620#2,3:181\n1549#2:184\n1620#2,3:185\n288#2,2:188\n1#3:190\n*S KotlinDebug\n*F\n+ 1 Profile.kt\ncom/disney/wdpro/service/model/Profile\n*L\n46#1:180\n46#1:181,3\n82#1:184\n82#1:185,3\n146#1:188,2\n*E\n"})
public final class Profile implements Serializable {
    public static final int AGE_INFANT = 2;
    public static final int AGE_TEN = 10;
    public static final int UNDER_AGE = 18;
    private final Optional<ProfileAvatar> _avatar;
    private List<Address> addresses;
    private final AgeBand ageBand;
    private transient Avatar avatarObject;
    private final String characterVal;
    private final String communicationPreference;
    private final HashSet<Affiliations.Affiliation.AffiliationWithSubtypes> compactAffiliationsSubtypes;
    private final String countryCode;
    private final String dateOfBirth;
    private final String email;
    private final Boolean emailVerified;
    private final String etag;
    private final String gender;
    private final String languagePreference;
    private final List<LegalDocument> legalDocuments;
    private final ProfileData.LoginType loginType;
    private final PersonName name;
    private List<Phone> phones;
    private final String registrationDate;
    private final String status;
    private final List<Subscription> subscriptions;
    private final String username;
    private final String xid;

    public Profile(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, PersonName personName, List<Address> list, List<Phone> list2, String str9, Avatar avatar, String str10, AgeBand ageBand, List<Subscription> list3, ProfileData.LoginType loginType, String str11, HashSet<Affiliations.Affiliation.AffiliationWithSubtypes> hashSet, Boolean bool) {
        List<Address> list4;
        this.etag = str;
        this.username = str2;
        this.dateOfBirth = str3;
        this.gender = str4;
        this.email = str5;
        this.languagePreference = str6;
        this.status = str7;
        this.countryCode = str8;
        this.name = personName;
        this.phones = list2;
        this.registrationDate = str9;
        this.avatarObject = avatar;
        this.xid = str10;
        this.ageBand = ageBand;
        this.subscriptions = list3;
        this.loginType = loginType;
        this.communicationPreference = str11;
        this.emailVerified = bool;
        if (list != null) {
            List<Address> list5 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
            Iterator<T> it = list5.iterator();
            while (it.hasNext()) {
                arrayList.add(new Address.AddressBuilder((Address) it.next()).build());
            }
            list4 = CollectionsKt.toList(arrayList);
        } else {
            list4 = null;
        }
        this.addresses = list4;
        this._avatar = Optional.absent();
        this.compactAffiliationsSubtypes = hashSet == null ? new HashSet<>() : hashSet;
    }

    public final String getEtag() {
        return this.etag;
    }

    public final String getUsername() {
        return this.username;
    }

    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    public final String getGender() {
        return this.gender;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getLanguagePreference() {
        return this.languagePreference;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final PersonName getName() {
        return this.name;
    }

    public final String getXid() {
        return this.xid;
    }

    public final AgeBand getAgeBand() {
        return this.ageBand;
    }

    public final ProfileData.LoginType getLoginType() {
        return this.loginType;
    }

    public final String getCommunicationPreference() {
        return this.communicationPreference;
    }

    public /* synthetic */ Profile(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, PersonName personName, List list, List list2, String str9, Avatar avatar, String str10, AgeBand ageBand, List list3, ProfileData.LoginType loginType, String str11, HashSet hashSet, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, personName, list, list2, str9, avatar, str10, ageBand, list3, loginType, str11, (i & 262144) != 0 ? null : hashSet, (i & 524288) != 0 ? Boolean.FALSE : bool);
    }

    public final Boolean getEmailVerified() {
        return this.emailVerified;
    }

    public final HashSet<Affiliations.Affiliation.AffiliationWithSubtypes> getCompactAffiliationsSubtypes() {
        return this.compactAffiliationsSubtypes;
    }

    @Deprecated(message = "")
    public final List<LegalDocument> getLegalDocuments() {
        List<LegalDocument> list = this.legalDocuments;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public final Avatar getAvatar() {
        if (this.avatarObject == null && this._avatar.isPresent()) {
            ProfileAvatar profileAvatar = (ProfileAvatar) this._avatar.get();
            String key = Avatar.AvatarMedia.CHARACTER_TRANSPARENT.getKey();
            ProfileAvatar.AvatarMediaInfo media = profileAvatar.getMedia();
            Intrinsics.checkNotNull(media);
            Pair pair = TuplesKt.to(key, new Media(media.getCharacterTransparent()));
            String key2 = Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE.getKey();
            ProfileAvatar.AvatarMediaInfo media2 = profileAvatar.getMedia();
            Intrinsics.checkNotNull(media2);
            Pair pair2 = TuplesKt.to(key2, new Media(media2.getAvatarMobileSquare()));
            String key3 = Avatar.AvatarMedia.CHARACTER_BANNER_MOBILE.getKey();
            ProfileAvatar.AvatarMediaInfo media3 = profileAvatar.getMedia();
            Intrinsics.checkNotNull(media3);
            Pair pair3 = TuplesKt.to(key3, new Media(media3.getCharacterBannerMobile()));
            String key4 = Avatar.AvatarMedia.CHARACTER_EXTRA_SMALL.getKey();
            ProfileAvatar.AvatarMediaInfo media4 = profileAvatar.getMedia();
            Intrinsics.checkNotNull(media4);
            Pair pair4 = TuplesKt.to(key4, new Media(media4.getCharacterExtraSmall()));
            String key5 = Avatar.AvatarMedia.CHARACTER_CIRCLE.getKey();
            ProfileAvatar.AvatarMediaInfo media5 = profileAvatar.getMedia();
            Intrinsics.checkNotNull(media5);
            Pair pair5 = TuplesKt.to(key5, new Media(media5.getCharacterCircle()));
            String key6 = Avatar.AvatarMedia.AVATAR_POP_CIRCLE.getKey();
            ProfileAvatar.AvatarMediaInfo media6 = profileAvatar.getMedia();
            Intrinsics.checkNotNull(media6);
            this.avatarObject = new Avatar(profileAvatar.getId(), profileAvatar.getName(), MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, TuplesKt.to(key6, new Media(media6.getAvatarPopCircle()))}));
        }
        return this.avatarObject;
    }

    private final List<Address> cleanAddresses(List<Address> addresses) {
        if (addresses == null) {
            return null;
        }
        List<Address> list = addresses;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new Address.AddressBuilder((Address) it.next()).build());
        }
        return CollectionsKt.toList(arrayList);
    }

    public final List<Address> getAddresses() {
        List<Address> list = this.addresses;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public final List<Phone> getPhones() {
        List<Phone> list = this.phones;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public final void setPhones(List<Phone> phones) {
        Intrinsics.checkNotNullParameter(phones, com.disney.id.android.Profile.PHONES);
        this.phones = phones;
    }

    public final Date getRegistrationDate() {
        return StringUtils.parseDate(this.registrationDate);
    }

    public final boolean isAdult() {
        return AgeBand.ADULT == this.ageBand;
    }

    public final boolean isAgeOverTen() {
        return ProfileUtils.calculateAge(this.dateOfBirth) >= 10;
    }

    public final boolean isInfant() {
        return ProfileUtils.calculateAge(this.dateOfBirth) < 2;
    }

    public final boolean isUnderAge() {
        return ProfileUtils.calculateAge(this.dateOfBirth) < 18;
    }

    public final Address getShippingAddress() {
        Address addressByType = getAddressByType(Address.SHIPPING_TYPE);
        return addressByType == null ? getBillingAddress() : addressByType;
    }

    public final Address getBillingAddress() {
        return getAddressByType(Address.BILLING_TYPE);
    }

    private final Address getAddressByType(String type) {
        List<Address> list = this.addresses;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (Intrinsics.areEqual(((Address) obj2).getType(), type)) {
                obj = obj2;
                break;
            }
        }
        return (Address) obj;
    }

    public final Phone getMobilePhone() {
        return getPhoneByType(Phone.TYPE_MOBILE);
    }

    public final Phone getHomePhone() {
        return getPhoneByType(Phone.TYPE_HOME);
    }

    private final Phone getPhoneByType(String type) {
        List<Phone> list = this.phones;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (StringsKt.equals(type, ((Phone) obj2).getType(), true)) {
                obj = obj2;
                break;
            }
        }
        return (Phone) obj;
    }

    public final List<Subscription> getSubscriptions() {
        List<Subscription> list = this.subscriptions;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public final String getFullName() {
        Optional<String> lastName;
        Optional<String> middleName;
        Optional<String> firstName;
        PersonName personName = this.name;
        String str = null;
        String str2 = (personName == null || (firstName = personName.getFirstName()) == null) ? null : (String) firstName.orNull();
        PersonName personName2 = this.name;
        String str3 = (personName2 == null || (middleName = personName2.getMiddleName()) == null) ? null : (String) middleName.orNull();
        PersonName personName3 = this.name;
        if (personName3 != null && (lastName = personName3.getLastName()) != null) {
            str = (String) lastName.orNull();
        }
        return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{str2, str3, str}), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }
}
