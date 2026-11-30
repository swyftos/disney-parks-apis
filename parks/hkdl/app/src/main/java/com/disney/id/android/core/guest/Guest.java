package com.disney.id.android.core.guest;

import com.disney.id.android.core.token.Token;
import com.google.android.gms.vision.barcode.Barcode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010+\u001a\u00020\u0000H\u0000¢\u0006\u0002\b,J\r\u0010-\u001a\u00020\u0000H\u0000¢\u0006\u0002\b.J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00100\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005HÆ\u0003J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u009f\u0001\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00052\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÆ\u0001J\u0013\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\u0010HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*¨\u0006@"}, d2 = {"Lcom/disney/id/android/core/guest/Guest;", "", "profile", "Lcom/disney/id/android/core/guest/Profile;", "linkedAccounts", "", "Lcom/disney/id/android/core/guest/LinkedAccount;", "displayName", "Lcom/disney/id/android/core/guest/DisplayName;", "geolocation", "Lcom/disney/id/android/core/guest/Geolocation;", "marketing", "Lcom/disney/id/android/core/guest/Marketing;", "entitlements", "Lcom/disney/id/android/core/guest/Entitlement;", "s2", "", "payload", com.disney.id.android.Guest.ETAG, "token", "Lcom/disney/id/android/core/token/Token;", "activities", "Lcom/disney/id/android/core/guest/Activities;", "<init>", "(Lcom/disney/id/android/core/guest/Profile;Ljava/util/List;Lcom/disney/id/android/core/guest/DisplayName;Lcom/disney/id/android/core/guest/Geolocation;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/core/token/Token;Lcom/disney/id/android/core/guest/Activities;)V", "getProfile", "()Lcom/disney/id/android/core/guest/Profile;", "getLinkedAccounts", "()Ljava/util/List;", "getDisplayName", "()Lcom/disney/id/android/core/guest/DisplayName;", "getGeolocation", "()Lcom/disney/id/android/core/guest/Geolocation;", "getMarketing", "getEntitlements", "getS2", "()Ljava/lang/String;", "getPayload", "getEtag", "getToken", "()Lcom/disney/id/android/core/token/Token;", "getActivities", "()Lcom/disney/id/android/core/guest/Activities;", "copy", "copy$IdentitySDK_release", "exposedCopy", "exposedCopy$IdentitySDK_release", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "equals", "", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGuest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Guest.kt\ncom/disney/id/android/core/guest/Guest\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,443:1\n1563#2:444\n1634#2,3:445\n1563#2:448\n1634#2,3:449\n1563#2:452\n1634#2,3:453\n1563#2:456\n1634#2,3:457\n1563#2:460\n1634#2,3:461\n1563#2:464\n1634#2,3:465\n*S KotlinDebug\n*F\n+ 1 Guest.kt\ncom/disney/id/android/core/guest/Guest\n*L\n38#1:444\n38#1:445,3\n41#1:448\n41#1:449,3\n42#1:452\n42#1:453,3\n52#1:456\n52#1:457,3\n55#1:460\n55#1:461,3\n56#1:464\n56#1:465,3\n*E\n"})
public final /* data */ class Guest {
    public static final int $stable = 8;

    @SerializedName("activities")
    private final Activities activities;

    @SerializedName("displayName")
    private final DisplayName displayName;

    @SerializedName("entitlements")
    private final List<Entitlement> entitlements;

    @SerializedName(com.disney.id.android.Guest.ETAG)
    private final String etag;

    @SerializedName("geolocation")
    private final Geolocation geolocation;

    @SerializedName("linkedAccounts")
    private final List<LinkedAccount> linkedAccounts;

    @SerializedName("marketing")
    private final List<Marketing> marketing;

    @SerializedName("payload")
    private final String payload;

    @SerializedName("profile")
    private final Profile profile;

    @SerializedName("s2")
    private final String s2;

    @SerializedName("token")
    private final Token token;

    public Guest(Profile profile, List<LinkedAccount> list, DisplayName displayName, Geolocation geolocation, List<Marketing> list2, List<Entitlement> list3, String str, String str2, String str3, Token token, Activities activities) {
        this.profile = profile;
        this.linkedAccounts = list;
        this.displayName = displayName;
        this.geolocation = geolocation;
        this.marketing = list2;
        this.entitlements = list3;
        this.s2 = str;
        this.payload = str2;
        this.etag = str3;
        this.token = token;
        this.activities = activities;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Guest copy$default(Guest guest, Profile profile, List list, DisplayName displayName, Geolocation geolocation, List list2, List list3, String str, String str2, String str3, Token token, Activities activities, int i, Object obj) {
        if ((i & 1) != 0) {
            profile = guest.profile;
        }
        if ((i & 2) != 0) {
            list = guest.linkedAccounts;
        }
        if ((i & 4) != 0) {
            displayName = guest.displayName;
        }
        if ((i & 8) != 0) {
            geolocation = guest.geolocation;
        }
        if ((i & 16) != 0) {
            list2 = guest.marketing;
        }
        if ((i & 32) != 0) {
            list3 = guest.entitlements;
        }
        if ((i & 64) != 0) {
            str = guest.s2;
        }
        if ((i & Barcode.ITF) != 0) {
            str2 = guest.payload;
        }
        if ((i & 256) != 0) {
            str3 = guest.etag;
        }
        if ((i & Barcode.UPC_A) != 0) {
            token = guest.token;
        }
        if ((i & Barcode.UPC_E) != 0) {
            activities = guest.activities;
        }
        Token token2 = token;
        Activities activities2 = activities;
        String str4 = str2;
        String str5 = str3;
        List list4 = list3;
        String str6 = str;
        List list5 = list2;
        DisplayName displayName2 = displayName;
        return guest.copy(profile, list, displayName2, geolocation, list5, list4, str6, str4, str5, token2, activities2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Profile getProfile() {
        return this.profile;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Token getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Activities getActivities() {
        return this.activities;
    }

    public final List<LinkedAccount> component2() {
        return this.linkedAccounts;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DisplayName getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Geolocation getGeolocation() {
        return this.geolocation;
    }

    public final List<Marketing> component5() {
        return this.marketing;
    }

    public final List<Entitlement> component6() {
        return this.entitlements;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getS2() {
        return this.s2;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPayload() {
        return this.payload;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getEtag() {
        return this.etag;
    }

    public final Guest copy(Profile profile, List<LinkedAccount> linkedAccounts, DisplayName displayName, Geolocation geolocation, List<Marketing> marketing, List<Entitlement> entitlements, String s2, String payload, String etag, Token token, Activities activities) {
        return new Guest(profile, linkedAccounts, displayName, geolocation, marketing, entitlements, s2, payload, etag, token, activities);
    }

    public final Guest copy$IdentitySDK_release() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Profile profile = this.profile;
        Profile profileCopy$IdentitySDK_release = profile != null ? profile.copy$IdentitySDK_release() : null;
        List<LinkedAccount> list = this.linkedAccounts;
        if (list != null) {
            List<LinkedAccount> list2 = list;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((LinkedAccount) it.next()).copy$IdentitySDK_release());
            }
        } else {
            arrayList = null;
        }
        DisplayName displayName = this.displayName;
        DisplayName displayNameCopy$default = displayName != null ? DisplayName.copy$default(displayName, null, null, null, null, null, 31, null) : null;
        Geolocation geolocation = this.geolocation;
        Geolocation geolocationCopy$default = geolocation != null ? Geolocation.copy$default(geolocation, null, null, null, null, null, null, null, 127, null) : null;
        List<Marketing> list3 = this.marketing;
        if (list3 != null) {
            List<Marketing> list4 = list3;
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            Iterator<T> it2 = list4.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Marketing.copy$default((Marketing) it2.next(), null, null, null, null, 15, null));
            }
        } else {
            arrayList2 = null;
        }
        List<Entitlement> list5 = this.entitlements;
        if (list5 != null) {
            List<Entitlement> list6 = list5;
            arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
            Iterator<T> it3 = list6.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((Entitlement) it3.next()).copy$IdentitySDK_release());
            }
        } else {
            arrayList3 = null;
        }
        String str = this.s2;
        String str2 = this.payload;
        String str3 = this.etag;
        Token token = this.token;
        Token tokenCopy$default = token != null ? Token.copy$default(token, null, null, null, null, null, null, 0L, null, 0L, null, null, 2047, null) : null;
        Activities activities = this.activities;
        return new Guest(profileCopy$IdentitySDK_release, arrayList, displayNameCopy$default, geolocationCopy$default, arrayList2, arrayList3, str, str2, str3, tokenCopy$default, activities != null ? activities.copy$IdentitySDK_release() : null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Guest)) {
            return false;
        }
        Guest guest = (Guest) other;
        return Intrinsics.areEqual(this.profile, guest.profile) && Intrinsics.areEqual(this.linkedAccounts, guest.linkedAccounts) && Intrinsics.areEqual(this.displayName, guest.displayName) && Intrinsics.areEqual(this.geolocation, guest.geolocation) && Intrinsics.areEqual(this.marketing, guest.marketing) && Intrinsics.areEqual(this.entitlements, guest.entitlements) && Intrinsics.areEqual(this.s2, guest.s2) && Intrinsics.areEqual(this.payload, guest.payload) && Intrinsics.areEqual(this.etag, guest.etag) && Intrinsics.areEqual(this.token, guest.token) && Intrinsics.areEqual(this.activities, guest.activities);
    }

    public final Guest exposedCopy$IdentitySDK_release() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Profile profile = this.profile;
        Profile profileCopy$IdentitySDK_release = profile != null ? profile.copy$IdentitySDK_release() : null;
        List<LinkedAccount> list = this.linkedAccounts;
        if (list != null) {
            List<LinkedAccount> list2 = list;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((LinkedAccount) it.next()).copy$IdentitySDK_release());
            }
        } else {
            arrayList = null;
        }
        DisplayName displayName = this.displayName;
        DisplayName displayNameCopy$default = displayName != null ? DisplayName.copy$default(displayName, null, null, null, null, null, 31, null) : null;
        Geolocation geolocation = this.geolocation;
        Geolocation geolocationCopy$default = geolocation != null ? Geolocation.copy$default(geolocation, null, null, null, null, null, null, null, 127, null) : null;
        List<Marketing> list3 = this.marketing;
        if (list3 != null) {
            List<Marketing> list4 = list3;
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            Iterator<T> it2 = list4.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Marketing.copy$default((Marketing) it2.next(), null, null, null, null, 15, null));
            }
        } else {
            arrayList2 = null;
        }
        List<Entitlement> list5 = this.entitlements;
        if (list5 != null) {
            List<Entitlement> list6 = list5;
            arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
            Iterator<T> it3 = list6.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((Entitlement) it3.next()).copy$IdentitySDK_release());
            }
        } else {
            arrayList3 = null;
        }
        String str = this.s2;
        String str2 = this.payload;
        String str3 = this.etag;
        Token token = this.token;
        Token tokenExposedCopy$IdentitySDK_release = token != null ? token.exposedCopy$IdentitySDK_release() : null;
        Activities activities = this.activities;
        return new Guest(profileCopy$IdentitySDK_release, arrayList, displayNameCopy$default, geolocationCopy$default, arrayList2, arrayList3, str, str2, str3, tokenExposedCopy$IdentitySDK_release, activities != null ? activities.copy$IdentitySDK_release() : null);
    }

    public final Activities getActivities() {
        return this.activities;
    }

    public final DisplayName getDisplayName() {
        return this.displayName;
    }

    public final List<Entitlement> getEntitlements() {
        return this.entitlements;
    }

    public final String getEtag() {
        return this.etag;
    }

    public final Geolocation getGeolocation() {
        return this.geolocation;
    }

    public final List<LinkedAccount> getLinkedAccounts() {
        return this.linkedAccounts;
    }

    public final List<Marketing> getMarketing() {
        return this.marketing;
    }

    public final String getPayload() {
        return this.payload;
    }

    public final Profile getProfile() {
        return this.profile;
    }

    public final String getS2() {
        return this.s2;
    }

    public final Token getToken() {
        return this.token;
    }

    public int hashCode() {
        Profile profile = this.profile;
        int iHashCode = (profile == null ? 0 : profile.hashCode()) * 31;
        List<LinkedAccount> list = this.linkedAccounts;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        DisplayName displayName = this.displayName;
        int iHashCode3 = (iHashCode2 + (displayName == null ? 0 : displayName.hashCode())) * 31;
        Geolocation geolocation = this.geolocation;
        int iHashCode4 = (iHashCode3 + (geolocation == null ? 0 : geolocation.hashCode())) * 31;
        List<Marketing> list2 = this.marketing;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Entitlement> list3 = this.entitlements;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str = this.s2;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.payload;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.etag;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Token token = this.token;
        int iHashCode10 = (iHashCode9 + (token == null ? 0 : token.hashCode())) * 31;
        Activities activities = this.activities;
        return iHashCode10 + (activities != null ? activities.hashCode() : 0);
    }

    public String toString() {
        return "Guest(profile=" + this.profile + ", linkedAccounts=" + this.linkedAccounts + ", displayName=" + this.displayName + ", geolocation=" + this.geolocation + ", marketing=" + this.marketing + ", entitlements=" + this.entitlements + ", s2=" + this.s2 + ", payload=" + this.payload + ", etag=" + this.etag + ", token=" + this.token + ", activities=" + this.activities + ")";
    }
}
