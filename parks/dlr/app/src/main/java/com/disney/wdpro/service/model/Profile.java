package com.disney.wdpro.service.model;

import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.business.UserApiClientImpl;
import com.disney.wdpro.service.util.ProfileUtils;
import com.disney.wdpro.service.util.StringUtils;
import com.google.common.base.p;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u0000 o2\u00020\u0001:\u0001oBë\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\r\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J(\u0010$\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0082\b¢\u0006\u0004\b$\u0010%J\u0019\u0010'\u001a\u0004\u0018\u00010\u000e2\u0006\u0010&\u001a\u00020\u0002H\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u0004\u0018\u00010\u00102\u0006\u0010&\u001a\u00020\u0002H\u0002¢\u0006\u0004\b)\u0010*J\u0013\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b+\u0010,J\u0013\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00100\r¢\u0006\u0004\b-\u0010,J\u001b\u0010/\u001a\u00020.2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\r¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u0004\u0018\u000101¢\u0006\u0004\b2\u00103J\u0013\u00104\u001a\b\u0012\u0004\u0012\u00020\u00180\r¢\u0006\u0004\b4\u0010,R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00105\u001a\u0004\b6\u00107R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00105\u001a\u0004\b8\u00107R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u00105\u001a\u0004\b9\u00107R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u00105\u001a\u0004\b:\u00107R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u00105\u001a\u0004\b;\u00107R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u00105\u001a\u0004\b<\u00107R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u00105\u001a\u0004\b=\u00107R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u00105\u001a\u0004\b>\u00107R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010?\u001a\u0004\b@\u0010AR\u001e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010BR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00105R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010CR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u00105\u001a\u0004\bD\u00107R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010E\u001a\u0004\bF\u0010GR\u001c\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010BR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010H\u001a\u0004\bI\u0010JR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u00105\u001a\u0004\bK\u00107R\u0019\u0010!\u001a\u0004\u0018\u00010 8\u0006¢\u0006\f\n\u0004\b!\u0010L\u001a\u0004\bM\u0010NR\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010BR8\u0010R\u001a&\u0012\f\u0012\n Q*\u0004\u0018\u00010P0P Q*\u0012\u0012\f\u0012\n Q*\u0004\u0018\u00010P0P\u0018\u00010O0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010T\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u00105R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006¢\u0006\f\n\u0004\b\u001f\u0010U\u001a\u0004\bV\u0010WR\u001f\u0010Y\u001a\n\u0012\u0004\u0012\u00020X\u0018\u00010\r8G¢\u0006\f\n\u0004\bY\u0010B\u001a\u0004\bZ\u0010,R\u0013\u0010]\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\b[\u0010\\R\u0011\u0010^\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\b^\u0010_R\u0011\u0010`\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\b`\u0010_R\u0011\u0010a\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\ba\u0010_R\u0011\u0010b\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\bb\u0010_R\u0013\u0010e\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\bc\u0010dR\u0013\u0010g\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\bf\u0010dR\u0013\u0010j\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\bh\u0010iR\u0013\u0010l\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\bk\u0010iR\u0011\u0010n\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bm\u00107¨\u0006p"}, d2 = {"Lcom/disney/wdpro/service/model/Profile;", "Ljava/io/Serializable;", "", "etag", "username", "dateOfBirth", "gender", "email", "languagePreference", "status", UserApiClientImpl.PARAM_COUNTRY_CODE_KEY, "Lcom/disney/wdpro/service/model/PersonName;", APIConstants.JsonKeys.NAME, "", "Lcom/disney/wdpro/service/model/Address;", APIConstants.JsonKeys.ADDRESSES, "Lcom/disney/wdpro/service/model/Phone;", APIConstants.JsonKeys.PHONES, "registrationDate", "Lcom/disney/wdpro/service/model/Avatar;", "avatarObject", "xid", "Lcom/disney/wdpro/service/model/AgeBand;", "ageBand", "Lcom/disney/wdpro/service/model/Subscription;", "subscriptions", "Lcom/disney/wdpro/service/model/ProfileData$LoginType;", "loginType", "communicationPreference", "Ljava/util/HashSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationWithSubtypes;", AffiliationSummaryCompactResponseDeserializer.COMPACT_AFFILIATIONS_SUBTYPES_FIELD, "", "emailVerified", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/service/model/PersonName;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/service/model/Avatar;Ljava/lang/String;Lcom/disney/wdpro/service/model/AgeBand;Ljava/util/List;Lcom/disney/wdpro/service/model/ProfileData$LoginType;Ljava/lang/String;Ljava/util/HashSet;Ljava/lang/Boolean;)V", "cleanAddresses", "(Ljava/util/List;)Ljava/util/List;", "type", "getAddressByType", "(Ljava/lang/String;)Lcom/disney/wdpro/service/model/Address;", "getPhoneByType", "(Ljava/lang/String;)Lcom/disney/wdpro/service/model/Phone;", "getAddresses", "()Ljava/util/List;", "getPhones", "", "setPhones", "(Ljava/util/List;)V", "Ljava/util/Date;", "getRegistrationDate", "()Ljava/util/Date;", "getSubscriptions", "Ljava/lang/String;", "getEtag", "()Ljava/lang/String;", "getUsername", "getDateOfBirth", "getGender", "getEmail", "getLanguagePreference", "getStatus", "getCountryCode", "Lcom/disney/wdpro/service/model/PersonName;", "getName", "()Lcom/disney/wdpro/service/model/PersonName;", "Ljava/util/List;", "Lcom/disney/wdpro/service/model/Avatar;", "getXid", "Lcom/disney/wdpro/service/model/AgeBand;", "getAgeBand", "()Lcom/disney/wdpro/service/model/AgeBand;", "Lcom/disney/wdpro/service/model/ProfileData$LoginType;", "getLoginType", "()Lcom/disney/wdpro/service/model/ProfileData$LoginType;", "getCommunicationPreference", "Ljava/lang/Boolean;", "getEmailVerified", "()Ljava/lang/Boolean;", "Lcom/google/common/base/p;", "Lcom/disney/wdpro/service/model/ProfileAvatar;", "kotlin.jvm.PlatformType", "_avatar", "Lcom/google/common/base/p;", "characterVal", "Ljava/util/HashSet;", "getCompactAffiliationsSubtypes", "()Ljava/util/HashSet;", "Lcom/disney/wdpro/service/model/LegalDocument;", "legalDocuments", "getLegalDocuments", "getAvatar", "()Lcom/disney/wdpro/service/model/Avatar;", "avatar", "isAdult", "()Z", "isAgeOverTen", "isInfant", "isUnderAge", "getShippingAddress", "()Lcom/disney/wdpro/service/model/Address;", "shippingAddress", "getBillingAddress", "billingAddress", "getMobilePhone", "()Lcom/disney/wdpro/service/model/Phone;", "mobilePhone", "getHomePhone", "homePhone", "getFullName", "fullName", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProfile.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Profile.kt\ncom/disney/wdpro/service/model/Profile\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n1563#2:181\n1634#2,3:182\n1563#2:185\n1634#2,3:186\n295#2,2:189\n1#3:191\n*S KotlinDebug\n*F\n+ 1 Profile.kt\ncom/disney/wdpro/service/model/Profile\n*L\n46#1:181\n46#1:182,3\n82#1:185\n82#1:186,3\n146#1:189,2\n*E\n"})
public final class Profile implements Serializable {
    public static final int AGE_INFANT = 2;
    public static final int AGE_TEN = 10;
    public static final int UNDER_AGE = 18;
    private final p<ProfileAvatar> _avatar;

    @Nullable
    private List<Address> addresses;

    @Nullable
    private final AgeBand ageBand;

    @Nullable
    private transient Avatar avatarObject;

    @Nullable
    private final String characterVal;

    @Nullable
    private final String communicationPreference;

    @NotNull
    private final HashSet<Affiliations.Affiliation.AffiliationWithSubtypes> compactAffiliationsSubtypes;

    @Nullable
    private final String countryCode;

    @Nullable
    private final String dateOfBirth;

    @Nullable
    private final String email;

    @Nullable
    private final Boolean emailVerified;

    @Nullable
    private final String etag;

    @Nullable
    private final String gender;

    @Nullable
    private final String languagePreference;

    @Nullable
    private final List<LegalDocument> legalDocuments;

    @Nullable
    private final ProfileData.LoginType loginType;

    @Nullable
    private final PersonName name;

    @Nullable
    private List<Phone> phones;

    @Nullable
    private final String registrationDate;

    @Nullable
    private final String status;

    @Nullable
    private final List<Subscription> subscriptions;

    @Nullable
    private final String username;

    @Nullable
    private final String xid;

    public Profile(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable PersonName personName, @Nullable List<Address> list, @Nullable List<Phone> list2, @Nullable String str9, @Nullable Avatar avatar, @Nullable String str10, @Nullable AgeBand ageBand, @Nullable List<Subscription> list3, @Nullable ProfileData.LoginType loginType, @Nullable String str11, @Nullable HashSet<Affiliations.Affiliation.AffiliationWithSubtypes> hashSet, @Nullable Boolean bool) {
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
        this._avatar = p.a();
        this.compactAffiliationsSubtypes = hashSet == null ? new HashSet<>() : hashSet;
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

    @NotNull
    public final List<Address> getAddresses() {
        List<Address> list = this.addresses;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @Nullable
    public final AgeBand getAgeBand() {
        return this.ageBand;
    }

    @Nullable
    public final Avatar getAvatar() {
        if (this.avatarObject == null && this._avatar.d()) {
            ProfileAvatar profileAvatar = (ProfileAvatar) this._avatar.c();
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

    @Nullable
    public final Address getBillingAddress() {
        return getAddressByType(Address.BILLING_TYPE);
    }

    @Nullable
    public final String getCommunicationPreference() {
        return this.communicationPreference;
    }

    @NotNull
    public final HashSet<Affiliations.Affiliation.AffiliationWithSubtypes> getCompactAffiliationsSubtypes() {
        return this.compactAffiliationsSubtypes;
    }

    @Nullable
    public final String getCountryCode() {
        return this.countryCode;
    }

    @Nullable
    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final Boolean getEmailVerified() {
        return this.emailVerified;
    }

    @Nullable
    public final String getEtag() {
        return this.etag;
    }

    @NotNull
    public final String getFullName() {
        p<String> lastName;
        p<String> middleName;
        p<String> firstName;
        PersonName personName = this.name;
        String str = null;
        String str2 = (personName == null || (firstName = personName.getFirstName()) == null) ? null : (String) firstName.h();
        PersonName personName2 = this.name;
        String str3 = (personName2 == null || (middleName = personName2.getMiddleName()) == null) ? null : (String) middleName.h();
        PersonName personName3 = this.name;
        if (personName3 != null && (lastName = personName3.getLastName()) != null) {
            str = (String) lastName.h();
        }
        return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{str2, str3, str}), SpecialEventCommerceConstants.WHITESPACE, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    @Nullable
    public final String getGender() {
        return this.gender;
    }

    @Nullable
    public final Phone getHomePhone() {
        return getPhoneByType(Phone.TYPE_HOME);
    }

    @Nullable
    public final String getLanguagePreference() {
        return this.languagePreference;
    }

    @Deprecated(message = "")
    @Nullable
    public final List<LegalDocument> getLegalDocuments() {
        List<LegalDocument> list = this.legalDocuments;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @Nullable
    public final ProfileData.LoginType getLoginType() {
        return this.loginType;
    }

    @Nullable
    public final Phone getMobilePhone() {
        return getPhoneByType(Phone.TYPE_MOBILE);
    }

    @Nullable
    public final PersonName getName() {
        return this.name;
    }

    @NotNull
    public final List<Phone> getPhones() {
        List<Phone> list = this.phones;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @Nullable
    public final Date getRegistrationDate() {
        return StringUtils.parseDate(this.registrationDate);
    }

    @Nullable
    public final Address getShippingAddress() {
        Address addressByType = getAddressByType(Address.SHIPPING_TYPE);
        return addressByType == null ? getBillingAddress() : addressByType;
    }

    @Nullable
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final List<Subscription> getSubscriptions() {
        List<Subscription> list = this.subscriptions;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @Nullable
    public final String getUsername() {
        return this.username;
    }

    @Nullable
    public final String getXid() {
        return this.xid;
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

    public final void setPhones(@NotNull List<Phone> phones) {
        Intrinsics.checkNotNullParameter(phones, APIConstants.JsonKeys.PHONES);
        this.phones = phones;
    }

    public /* synthetic */ Profile(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, PersonName personName, List list, List list2, String str9, Avatar avatar, String str10, AgeBand ageBand, List list3, ProfileData.LoginType loginType, String str11, HashSet hashSet, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, personName, list, list2, str9, avatar, str10, ageBand, list3, loginType, str11, (i & 262144) != 0 ? null : hashSet, (i & 524288) != 0 ? Boolean.FALSE : bool);
    }
}
