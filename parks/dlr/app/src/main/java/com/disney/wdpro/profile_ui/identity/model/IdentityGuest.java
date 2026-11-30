package com.disney.wdpro.profile_ui.identity.model;

import com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity;
import com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment;
import com.disney.wdpro.service.model.AgeBand;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.ProfileData;
import com.disney.wdpro.service.util.StringUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0006\u0010#\u001a\u00020$J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005HÆ\u0003J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0087\u0001\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00052\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00065"}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;", "", "displayName", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityDisplayName;", PhotoPassDetailViewActivity.KEY_ENTITLEMENTS, "", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityEntitlement;", "etag", "", "geolocation", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityGeoLocation;", "linkedAccounts", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityLinkedAccount;", "marketing", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityMarketing;", "payload", "s2", ProfileBaseFragment.PROFILE_ARG, "Lcom/disney/wdpro/profile_ui/identity/model/IdentityProfile;", "<init>", "(Lcom/disney/wdpro/profile_ui/identity/model/IdentityDisplayName;Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/profile_ui/identity/model/IdentityGeoLocation;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/profile_ui/identity/model/IdentityProfile;)V", "getDisplayName", "()Lcom/disney/wdpro/profile_ui/identity/model/IdentityDisplayName;", "getEntitlements", "()Ljava/util/List;", "getEtag", "()Ljava/lang/String;", "getGeolocation", "()Lcom/disney/wdpro/profile_ui/identity/model/IdentityGeoLocation;", "getLinkedAccounts", "getMarketing", "getPayload", "getS2", "getProfile", "()Lcom/disney/wdpro/profile_ui/identity/model/IdentityProfile;", "toProfile", "Lcom/disney/wdpro/service/model/Profile;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIdentityGuest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityGuest.kt\ncom/disney/wdpro/profile_ui/identity/model/IdentityGuest\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,340:1\n1563#2:341\n1634#2,3:342\n1563#2:345\n1634#2,3:346\n1563#2:349\n1634#2,3:350\n*S KotlinDebug\n*F\n+ 1 IdentityGuest.kt\ncom/disney/wdpro/profile_ui/identity/model/IdentityGuest\n*L\n66#1:341\n66#1:342,3\n67#1:345\n67#1:346,3\n72#1:349\n72#1:350,3\n*E\n"})
public final /* data */ class IdentityGuest {

    @Nullable
    private final IdentityDisplayName displayName;

    @Nullable
    private final List<IdentityEntitlement> entitlements;

    @Nullable
    private final String etag;

    @Nullable
    private final IdentityGeoLocation geolocation;

    @Nullable
    private final List<IdentityLinkedAccount> linkedAccounts;

    @Nullable
    private final List<IdentityMarketing> marketing;

    @Nullable
    private final String payload;

    @Nullable
    private final IdentityProfile profile;

    @Nullable
    private final String s2;

    public IdentityGuest(@Nullable IdentityDisplayName identityDisplayName, @Nullable List<IdentityEntitlement> list, @Nullable String str, @Nullable IdentityGeoLocation identityGeoLocation, @Nullable List<IdentityLinkedAccount> list2, @Nullable List<IdentityMarketing> list3, @Nullable String str2, @Nullable String str3, @Nullable IdentityProfile identityProfile) {
        this.displayName = identityDisplayName;
        this.entitlements = list;
        this.etag = str;
        this.geolocation = identityGeoLocation;
        this.linkedAccounts = list2;
        this.marketing = list3;
        this.payload = str2;
        this.s2 = str3;
        this.profile = identityProfile;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IdentityGuest copy$default(IdentityGuest identityGuest, IdentityDisplayName identityDisplayName, List list, String str, IdentityGeoLocation identityGeoLocation, List list2, List list3, String str2, String str3, IdentityProfile identityProfile, int i, Object obj) {
        if ((i & 1) != 0) {
            identityDisplayName = identityGuest.displayName;
        }
        if ((i & 2) != 0) {
            list = identityGuest.entitlements;
        }
        if ((i & 4) != 0) {
            str = identityGuest.etag;
        }
        if ((i & 8) != 0) {
            identityGeoLocation = identityGuest.geolocation;
        }
        if ((i & 16) != 0) {
            list2 = identityGuest.linkedAccounts;
        }
        if ((i & 32) != 0) {
            list3 = identityGuest.marketing;
        }
        if ((i & 64) != 0) {
            str2 = identityGuest.payload;
        }
        if ((i & 128) != 0) {
            str3 = identityGuest.s2;
        }
        if ((i & 256) != 0) {
            identityProfile = identityGuest.profile;
        }
        String str4 = str3;
        IdentityProfile identityProfile2 = identityProfile;
        List list4 = list3;
        String str5 = str2;
        List list5 = list2;
        String str6 = str;
        return identityGuest.copy(identityDisplayName, list, str6, identityGeoLocation, list5, list4, str5, str4, identityProfile2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final IdentityDisplayName getDisplayName() {
        return this.displayName;
    }

    @Nullable
    public final List<IdentityEntitlement> component2() {
        return this.entitlements;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEtag() {
        return this.etag;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final IdentityGeoLocation getGeolocation() {
        return this.geolocation;
    }

    @Nullable
    public final List<IdentityLinkedAccount> component5() {
        return this.linkedAccounts;
    }

    @Nullable
    public final List<IdentityMarketing> component6() {
        return this.marketing;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPayload() {
        return this.payload;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getS2() {
        return this.s2;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final IdentityProfile getProfile() {
        return this.profile;
    }

    @NotNull
    public final IdentityGuest copy(@Nullable IdentityDisplayName displayName, @Nullable List<IdentityEntitlement> entitlements, @Nullable String etag, @Nullable IdentityGeoLocation geolocation, @Nullable List<IdentityLinkedAccount> linkedAccounts, @Nullable List<IdentityMarketing> marketing, @Nullable String payload, @Nullable String s2, @Nullable IdentityProfile profile) {
        return new IdentityGuest(displayName, entitlements, etag, geolocation, linkedAccounts, marketing, payload, s2, profile);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityGuest)) {
            return false;
        }
        IdentityGuest identityGuest = (IdentityGuest) other;
        return Intrinsics.areEqual(this.displayName, identityGuest.displayName) && Intrinsics.areEqual(this.entitlements, identityGuest.entitlements) && Intrinsics.areEqual(this.etag, identityGuest.etag) && Intrinsics.areEqual(this.geolocation, identityGuest.geolocation) && Intrinsics.areEqual(this.linkedAccounts, identityGuest.linkedAccounts) && Intrinsics.areEqual(this.marketing, identityGuest.marketing) && Intrinsics.areEqual(this.payload, identityGuest.payload) && Intrinsics.areEqual(this.s2, identityGuest.s2) && Intrinsics.areEqual(this.profile, identityGuest.profile);
    }

    @Nullable
    public final IdentityDisplayName getDisplayName() {
        return this.displayName;
    }

    @Nullable
    public final List<IdentityEntitlement> getEntitlements() {
        return this.entitlements;
    }

    @Nullable
    public final String getEtag() {
        return this.etag;
    }

    @Nullable
    public final IdentityGeoLocation getGeolocation() {
        return this.geolocation;
    }

    @Nullable
    public final List<IdentityLinkedAccount> getLinkedAccounts() {
        return this.linkedAccounts;
    }

    @Nullable
    public final List<IdentityMarketing> getMarketing() {
        return this.marketing;
    }

    @Nullable
    public final String getPayload() {
        return this.payload;
    }

    @Nullable
    public final IdentityProfile getProfile() {
        return this.profile;
    }

    @Nullable
    public final String getS2() {
        return this.s2;
    }

    public int hashCode() {
        IdentityDisplayName identityDisplayName = this.displayName;
        int iHashCode = (identityDisplayName == null ? 0 : identityDisplayName.hashCode()) * 31;
        List<IdentityEntitlement> list = this.entitlements;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.etag;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        IdentityGeoLocation identityGeoLocation = this.geolocation;
        int iHashCode4 = (iHashCode3 + (identityGeoLocation == null ? 0 : identityGeoLocation.hashCode())) * 31;
        List<IdentityLinkedAccount> list2 = this.linkedAccounts;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<IdentityMarketing> list3 = this.marketing;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str2 = this.payload;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.s2;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        IdentityProfile identityProfile = this.profile;
        return iHashCode8 + (identityProfile != null ? identityProfile.hashCode() : 0);
    }

    @NotNull
    public final Profile toProfile() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Boolean emailVerified;
        List<IdentityPhone> phones;
        List<IdentityAddress> addresses;
        IdentityProfile identityProfile = this.profile;
        String str = this.etag;
        String username = identityProfile != null ? identityProfile.getUsername() : null;
        String dateOfBirth = identityProfile != null ? identityProfile.getDateOfBirth() : null;
        String gender = identityProfile != null ? identityProfile.getGender() : null;
        String email = identityProfile != null ? identityProfile.getEmail() : null;
        String languagePreference = identityProfile != null ? identityProfile.getLanguagePreference() : null;
        String countryCodeDetected = identityProfile != null ? identityProfile.getCountryCodeDetected() : null;
        PersonName personName = new PersonName(identityProfile != null ? identityProfile.getPrefix() : null, identityProfile != null ? identityProfile.getFirstName() : null, identityProfile != null ? identityProfile.getMiddleName() : null, identityProfile != null ? identityProfile.getLastName() : null, identityProfile != null ? identityProfile.getSuffix() : null);
        if (identityProfile == null || (addresses = identityProfile.getAddresses()) == null) {
            arrayList = null;
        } else {
            List<IdentityAddress> list = addresses;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList4.add(((IdentityAddress) it.next()).toAddress());
            }
            arrayList = arrayList4;
        }
        if (identityProfile == null || (phones = identityProfile.getPhones()) == null) {
            arrayList2 = null;
        } else {
            List<IdentityPhone> list2 = phones;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList5.add(((IdentityPhone) it2.next()).toPhone());
            }
            arrayList2 = arrayList5;
        }
        String date2 = StringUtils.formatDate2(identityProfile != null ? identityProfile.getRegistrationDate() : null);
        AgeBand valueOf = AgeBand.Companion.getValueOf(identityProfile != null ? identityProfile.getAgeBand() : null);
        List<IdentityMarketing> list3 = this.marketing;
        if (list3 != null) {
            List<IdentityMarketing> list4 = list3;
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            Iterator<T> it3 = list4.iterator();
            while (it3.hasNext()) {
                arrayList6.add(((IdentityMarketing) it3.next()).toSubscription());
            }
            arrayList3 = arrayList6;
        } else {
            arrayList3 = null;
        }
        return new Profile(str, username, dateOfBirth, gender, email, languagePreference, (String) null, countryCodeDetected, personName, arrayList, arrayList2, date2, (Avatar) null, (String) null, valueOf, arrayList3, ProfileData.LoginType.EMAIL, (String) null, (HashSet) null, Boolean.valueOf((identityProfile == null || (emailVerified = identityProfile.getEmailVerified()) == null) ? false : emailVerified.booleanValue()));
    }

    @NotNull
    public String toString() {
        return "IdentityGuest(displayName=" + this.displayName + ", entitlements=" + this.entitlements + ", etag=" + this.etag + ", geolocation=" + this.geolocation + ", linkedAccounts=" + this.linkedAccounts + ", marketing=" + this.marketing + ", payload=" + this.payload + ", s2=" + this.s2 + ", profile=" + this.profile + ")";
    }
}
