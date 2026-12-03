package com.disney.id.android;

import android.util.Log;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Guest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Keep
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u0000 P2\u00020\u0001:\u0001QB\u0087\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0018\u0010&\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b&\u0010!J\u0018\u0010'\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b'\u0010!J\u0012\u0010(\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b*\u0010)J\u0012\u0010+\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b+\u0010)J\u0012\u0010.\u001a\u0004\u0018\u00010\u0013HÀ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u00100\u001a\u0004\u0018\u00010\u0015HÀ\u0003¢\u0006\u0004\b/\u0010\u001dJ¦\u0001\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00042\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0004\b\u001b\u00101J\u0010\u00102\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b2\u0010)J\u0010\u00104\u001a\u000203HÖ\u0001¢\u0006\u0004\b4\u00105J\u001a\u00108\u001a\u0002072\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b8\u00109R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010:\u001a\u0004\b;\u0010\u001fR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010<\u001a\u0004\b=\u0010!R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010>\u001a\u0004\b?\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010@\u001a\u0004\bA\u0010%R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010<\u001a\u0004\bB\u0010!R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010<\u001a\u0004\bC\u0010!R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010D\u001a\u0004\bE\u0010)R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010D\u001a\u0004\bF\u0010)R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0012\u0010D\u001a\u0004\bG\u0010)R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010H\u001a\u0004\bI\u0010-\"\u0004\bJ\u0010KR$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010L\u001a\u0004\bM\u0010\u001d\"\u0004\bN\u0010O¨\u0006R"}, d2 = {"Lcom/disney/id/android/Guest;", "", "Lcom/disney/id/android/Profile;", Guest.PROFILE, "", "Lcom/disney/id/android/LinkedAccount;", "linkedAccounts", "Lcom/disney/id/android/DisplayName;", "displayName", "Lcom/disney/id/android/Geolocation;", "geolocation", "Lcom/disney/id/android/Marketing;", "marketing", "Lcom/disney/id/android/Entitlement;", "entitlements", "", "s2", "payload", Guest.ETAG, "Lcom/disney/id/android/Token;", "token", "Lq6/k;", "rawGuest", "<init>", "(Lcom/disney/id/android/Profile;Ljava/util/List;Lcom/disney/id/android/DisplayName;Lcom/disney/id/android/Geolocation;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/Token;Lq6/k;)V", "copy$OneID_release", "()Lcom/disney/id/android/Guest;", "copy", "raw", "()Lq6/k;", "component1", "()Lcom/disney/id/android/Profile;", "component2", "()Ljava/util/List;", "component3", "()Lcom/disney/id/android/DisplayName;", "component4", "()Lcom/disney/id/android/Geolocation;", "component5", "component6", "component7", "()Ljava/lang/String;", "component8", "component9", "component10$OneID_release", "()Lcom/disney/id/android/Token;", "component10", "component11$OneID_release", "component11", "(Lcom/disney/id/android/Profile;Ljava/util/List;Lcom/disney/id/android/DisplayName;Lcom/disney/id/android/Geolocation;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/Token;Lq6/k;)Lcom/disney/id/android/Guest;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/id/android/Profile;", "getProfile", "Ljava/util/List;", "getLinkedAccounts", "Lcom/disney/id/android/DisplayName;", "getDisplayName", "Lcom/disney/id/android/Geolocation;", "getGeolocation", "getMarketing", "getEntitlements", "Ljava/lang/String;", "getS2", "getPayload", "getEtag", "Lcom/disney/id/android/Token;", "getToken$OneID_release", "setToken$OneID_release", "(Lcom/disney/id/android/Token;)V", "Lq6/k;", "getRawGuest$OneID_release", "setRawGuest$OneID_release", "(Lq6/k;)V", "Companion", "a", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final /* data */ class Guest {
    public static final String DATA = "data";
    public static final String ETAG = "etag";
    public static final String PAYLOAD_FULL = "full";
    public static final String PAYLOAD_REDUCED = "reduced";
    public static final String PROFILE = "profile";
    private final DisplayName displayName;
    private final List<Entitlement> entitlements;
    private final String etag;
    private final Geolocation geolocation;
    private final List<LinkedAccount> linkedAccounts;
    private final List<Marketing> marketing;
    private final String payload;
    private final Profile profile;
    private q6.k rawGuest;
    private final String s2;
    private Token token;
    private static final String TAG = Guest.class.getSimpleName();

    public Guest(Profile profile, List<LinkedAccount> list, DisplayName displayName, Geolocation geolocation, List<Marketing> list2, List<Entitlement> list3, String str, String str2, String str3, Token token, q6.k kVar) {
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
        this.rawGuest = kVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Guest copy$default(Guest guest, Profile profile, List list, DisplayName displayName, Geolocation geolocation, List list2, List list3, String str, String str2, String str3, Token token, q6.k kVar, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            profile = guest.profile;
        }
        if ((i5 & 2) != 0) {
            list = guest.linkedAccounts;
        }
        if ((i5 & 4) != 0) {
            displayName = guest.displayName;
        }
        if ((i5 & 8) != 0) {
            geolocation = guest.geolocation;
        }
        if ((i5 & 16) != 0) {
            list2 = guest.marketing;
        }
        if ((i5 & 32) != 0) {
            list3 = guest.entitlements;
        }
        if ((i5 & 64) != 0) {
            str = guest.s2;
        }
        if ((i5 & 128) != 0) {
            str2 = guest.payload;
        }
        if ((i5 & 256) != 0) {
            str3 = guest.etag;
        }
        if ((i5 & 512) != 0) {
            token = guest.token;
        }
        if ((i5 & 1024) != 0) {
            kVar = guest.rawGuest;
        }
        Token token2 = token;
        q6.k kVar2 = kVar;
        String str4 = str2;
        String str5 = str3;
        List list4 = list3;
        String str6 = str;
        List list5 = list2;
        DisplayName displayName2 = displayName;
        return guest.copy(profile, list, displayName2, geolocation, list5, list4, str6, str4, str5, token2, kVar2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Profile getProfile() {
        return this.profile;
    }

    /* JADX INFO: renamed from: component10$OneID_release, reason: from getter */
    public final Token getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: component11$OneID_release, reason: from getter */
    public final q6.k getRawGuest() {
        return this.rawGuest;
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

    public final Guest copy(Profile profile, List<LinkedAccount> linkedAccounts, DisplayName displayName, Geolocation geolocation, List<Marketing> marketing, List<Entitlement> entitlements, String s5, String payload, String etag, Token token, q6.k rawGuest) {
        return new Guest(profile, linkedAccounts, displayName, geolocation, marketing, entitlements, s5, payload, etag, token, rawGuest);
    }

    public final Guest copy$OneID_release() {
        ArrayList arrayList;
        ArrayList arrayList2;
        Profile profile = this.profile;
        Profile profileCopy$OneID_release = profile != null ? profile.copy$OneID_release() : null;
        List<LinkedAccount> list = this.linkedAccounts;
        if (list != null) {
            arrayList = new ArrayList(kotlin.collections.q.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((LinkedAccount) it.next()).copy$OneID_release());
            }
        } else {
            arrayList = null;
        }
        DisplayName displayName = this.displayName;
        DisplayName displayNameCopy$default = displayName != null ? DisplayName.copy$default(displayName, null, null, null, null, 15, null) : null;
        Geolocation geolocation = this.geolocation;
        Geolocation geolocationCopy$default = geolocation != null ? Geolocation.copy$default(geolocation, null, null, null, null, null, null, null, 127, null) : null;
        List<Marketing> list2 = this.marketing;
        List listC1 = list2 != null ? kotlin.collections.q.c1(list2) : null;
        List<Entitlement> list3 = this.entitlements;
        if (list3 != null) {
            arrayList2 = new ArrayList(kotlin.collections.q.v(list3, 10));
            Iterator<T> it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((Entitlement) it2.next()).copy$OneID_release());
            }
        } else {
            arrayList2 = null;
        }
        String str = this.s2;
        String str2 = this.payload;
        String str3 = this.etag;
        Token token = this.token;
        Token tokenCopy$OneID_release = token != null ? token.copy$OneID_release() : null;
        q6.k kVar = this.rawGuest;
        return new Guest(profileCopy$OneID_release, arrayList, displayNameCopy$default, geolocationCopy$default, listC1, arrayList2, str, str2, str3, tokenCopy$OneID_release, kVar != null ? kVar.a() : null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Guest)) {
            return false;
        }
        Guest guest = (Guest) other;
        return kotlin.jvm.internal.t.a(this.profile, guest.profile) && kotlin.jvm.internal.t.a(this.linkedAccounts, guest.linkedAccounts) && kotlin.jvm.internal.t.a(this.displayName, guest.displayName) && kotlin.jvm.internal.t.a(this.geolocation, guest.geolocation) && kotlin.jvm.internal.t.a(this.marketing, guest.marketing) && kotlin.jvm.internal.t.a(this.entitlements, guest.entitlements) && kotlin.jvm.internal.t.a(this.s2, guest.s2) && kotlin.jvm.internal.t.a(this.payload, guest.payload) && kotlin.jvm.internal.t.a(this.etag, guest.etag) && kotlin.jvm.internal.t.a(this.token, guest.token) && kotlin.jvm.internal.t.a(this.rawGuest, guest.rawGuest);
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

    public final q6.k getRawGuest$OneID_release() {
        return this.rawGuest;
    }

    public final String getS2() {
        return this.s2;
    }

    public final Token getToken$OneID_release() {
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
        q6.k kVar = this.rawGuest;
        return iHashCode10 + (kVar != null ? kVar.hashCode() : 0);
    }

    public final q6.k raw() {
        try {
            q6.k kVar = copy$OneID_release().rawGuest;
            if (kVar != null) {
                kVar.h().y("token").h().D("refresh_token");
                return kVar;
            }
            Log.e(TAG, "Missing raw GC response in guest object");
            return null;
        } catch (Exception e5) {
            Log.e(TAG, "Error trying to remove refresh token from raw GC response in guest object", e5);
            return null;
        }
    }

    public final void setRawGuest$OneID_release(q6.k kVar) {
        this.rawGuest = kVar;
    }

    public final void setToken$OneID_release(Token token) {
        this.token = token;
    }

    public String toString() {
        return "Guest(profile=" + this.profile + ", linkedAccounts=" + this.linkedAccounts + ", displayName=" + this.displayName + ", geolocation=" + this.geolocation + ", marketing=" + this.marketing + ", entitlements=" + this.entitlements + ", s2=" + this.s2 + ", payload=" + this.payload + ", etag=" + this.etag + ", token=" + this.token + ", rawGuest=" + this.rawGuest + ")";
    }
}
