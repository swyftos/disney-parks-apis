package com.disney.id.android.core.guest;

import com.disney.id.android.core.migration.IdentityMigrationHandler;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.disney.id.android.uxproxy.UXProxyConstants;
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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010!\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\"J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000fHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¤\u0001\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010/J\u0013\u00100\u001a\u00020\u00052\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0004\u0010\u0015R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0006\u0010\u0015R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014¨\u00065"}, d2 = {"Lcom/disney/id/android/core/guest/LinkedAccount;", "", "swid", "", "isNRT", "", "isPrimaryDID", IdentityMigrationHandler.LEGACY_USERNAME_KEY, SensitiveDataObfuscator.SharedKeys.EMAIL, "parentEmail", "dateRegistered", "dateLastLogin", "registeredAffiliate", "registeredDomain", "loginDomains", "", UXProxyConstants.SemanticAction.STATUS_KEY, "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getSwid", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getUsername", "getEmail", "getParentEmail", "getDateRegistered", "getDateLastLogin", "getRegisteredAffiliate", "getRegisteredDomain", "getLoginDomains", "()Ljava/util/List;", "getStatus", "copy", "copy$IdentitySDK_release", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lcom/disney/id/android/core/guest/LinkedAccount;", "equals", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGuest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Guest.kt\ncom/disney/id/android/core/guest/LinkedAccount\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,443:1\n1563#2:444\n1634#2,3:445\n*S KotlinDebug\n*F\n+ 1 Guest.kt\ncom/disney/id/android/core/guest/LinkedAccount\n*L\n218#1:444\n218#1:445,3\n*E\n"})
public final /* data */ class LinkedAccount {
    public static final int $stable = 8;

    @SerializedName("dateLastLogin")
    private final String dateLastLogin;

    @SerializedName("dateRegistered")
    private final String dateRegistered;

    @SerializedName(SensitiveDataObfuscator.SharedKeys.EMAIL)
    private final String email;

    @SerializedName("isNRT")
    private final Boolean isNRT;

    @SerializedName("isPrimaryDID")
    private final Boolean isPrimaryDID;

    @SerializedName("loginDomains")
    private final List<String> loginDomains;

    @SerializedName("parentEmail")
    private final String parentEmail;

    @SerializedName("registeredAffiliate")
    private final String registeredAffiliate;

    @SerializedName("registeredDomain")
    private final String registeredDomain;

    @SerializedName(UXProxyConstants.SemanticAction.STATUS_KEY)
    private final String status;

    @SerializedName("swid")
    private final String swid;

    @SerializedName(IdentityMigrationHandler.LEGACY_USERNAME_KEY)
    private final String username;

    public LinkedAccount(String str, Boolean bool, Boolean bool2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List<String> list, String str9) {
        this.swid = str;
        this.isNRT = bool;
        this.isPrimaryDID = bool2;
        this.username = str2;
        this.email = str3;
        this.parentEmail = str4;
        this.dateRegistered = str5;
        this.dateLastLogin = str6;
        this.registeredAffiliate = str7;
        this.registeredDomain = str8;
        this.loginDomains = list;
        this.status = str9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LinkedAccount copy$default(LinkedAccount linkedAccount, String str, Boolean bool, Boolean bool2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, String str9, int i, Object obj) {
        if ((i & 1) != 0) {
            str = linkedAccount.swid;
        }
        if ((i & 2) != 0) {
            bool = linkedAccount.isNRT;
        }
        if ((i & 4) != 0) {
            bool2 = linkedAccount.isPrimaryDID;
        }
        if ((i & 8) != 0) {
            str2 = linkedAccount.username;
        }
        if ((i & 16) != 0) {
            str3 = linkedAccount.email;
        }
        if ((i & 32) != 0) {
            str4 = linkedAccount.parentEmail;
        }
        if ((i & 64) != 0) {
            str5 = linkedAccount.dateRegistered;
        }
        if ((i & Barcode.ITF) != 0) {
            str6 = linkedAccount.dateLastLogin;
        }
        if ((i & 256) != 0) {
            str7 = linkedAccount.registeredAffiliate;
        }
        if ((i & Barcode.UPC_A) != 0) {
            str8 = linkedAccount.registeredDomain;
        }
        if ((i & Barcode.UPC_E) != 0) {
            list = linkedAccount.loginDomains;
        }
        if ((i & Barcode.PDF417) != 0) {
            str9 = linkedAccount.status;
        }
        List list2 = list;
        String str10 = str9;
        String str11 = str7;
        String str12 = str8;
        String str13 = str5;
        String str14 = str6;
        String str15 = str3;
        String str16 = str4;
        return linkedAccount.copy(str, bool, bool2, str2, str15, str16, str13, str14, str11, str12, list2, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getRegisteredDomain() {
        return this.registeredDomain;
    }

    public final List<String> component11() {
        return this.loginDomains;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsNRT() {
        return this.isNRT;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsPrimaryDID() {
        return this.isPrimaryDID;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getParentEmail() {
        return this.parentEmail;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDateRegistered() {
        return this.dateRegistered;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDateLastLogin() {
        return this.dateLastLogin;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRegisteredAffiliate() {
        return this.registeredAffiliate;
    }

    public final LinkedAccount copy(String swid, Boolean isNRT, Boolean isPrimaryDID, String username, String email, String parentEmail, String dateRegistered, String dateLastLogin, String registeredAffiliate, String registeredDomain, List<String> loginDomains, String status) {
        return new LinkedAccount(swid, isNRT, isPrimaryDID, username, email, parentEmail, dateRegistered, dateLastLogin, registeredAffiliate, registeredDomain, loginDomains, status);
    }

    public final LinkedAccount copy$IdentitySDK_release() {
        ArrayList arrayList;
        String str = this.swid;
        Boolean bool = this.isNRT;
        Boolean bool2 = this.isPrimaryDID;
        String str2 = this.username;
        String str3 = this.email;
        String str4 = this.parentEmail;
        String str5 = this.dateRegistered;
        String str6 = this.dateLastLogin;
        String str7 = this.registeredAffiliate;
        String str8 = this.registeredDomain;
        List<String> list = this.loginDomains;
        if (list != null) {
            List<String> list2 = list;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add((String) it.next());
            }
        } else {
            arrayList = null;
        }
        return new LinkedAccount(str, bool, bool2, str2, str3, str4, str5, str6, str7, str8, arrayList, this.status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkedAccount)) {
            return false;
        }
        LinkedAccount linkedAccount = (LinkedAccount) other;
        return Intrinsics.areEqual(this.swid, linkedAccount.swid) && Intrinsics.areEqual(this.isNRT, linkedAccount.isNRT) && Intrinsics.areEqual(this.isPrimaryDID, linkedAccount.isPrimaryDID) && Intrinsics.areEqual(this.username, linkedAccount.username) && Intrinsics.areEqual(this.email, linkedAccount.email) && Intrinsics.areEqual(this.parentEmail, linkedAccount.parentEmail) && Intrinsics.areEqual(this.dateRegistered, linkedAccount.dateRegistered) && Intrinsics.areEqual(this.dateLastLogin, linkedAccount.dateLastLogin) && Intrinsics.areEqual(this.registeredAffiliate, linkedAccount.registeredAffiliate) && Intrinsics.areEqual(this.registeredDomain, linkedAccount.registeredDomain) && Intrinsics.areEqual(this.loginDomains, linkedAccount.loginDomains) && Intrinsics.areEqual(this.status, linkedAccount.status);
    }

    public final String getDateLastLogin() {
        return this.dateLastLogin;
    }

    public final String getDateRegistered() {
        return this.dateRegistered;
    }

    public final String getEmail() {
        return this.email;
    }

    public final List<String> getLoginDomains() {
        return this.loginDomains;
    }

    public final String getParentEmail() {
        return this.parentEmail;
    }

    public final String getRegisteredAffiliate() {
        return this.registeredAffiliate;
    }

    public final String getRegisteredDomain() {
        return this.registeredDomain;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getSwid() {
        return this.swid;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        String str = this.swid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isNRT;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isPrimaryDID;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str2 = this.username;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.email;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.parentEmail;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.dateRegistered;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.dateLastLogin;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.registeredAffiliate;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.registeredDomain;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        List<String> list = this.loginDomains;
        int iHashCode11 = (iHashCode10 + (list == null ? 0 : list.hashCode())) * 31;
        String str9 = this.status;
        return iHashCode11 + (str9 != null ? str9.hashCode() : 0);
    }

    public final Boolean isNRT() {
        return this.isNRT;
    }

    public final Boolean isPrimaryDID() {
        return this.isPrimaryDID;
    }

    public String toString() {
        return "LinkedAccount(swid=" + this.swid + ", isNRT=" + this.isNRT + ", isPrimaryDID=" + this.isPrimaryDID + ", username=" + this.username + ", email=" + this.email + ", parentEmail=" + this.parentEmail + ", dateRegistered=" + this.dateRegistered + ", dateLastLogin=" + this.dateLastLogin + ", registeredAffiliate=" + this.registeredAffiliate + ", registeredDomain=" + this.registeredDomain + ", loginDomains=" + this.loginDomains + ", status=" + this.status + ")";
    }
}
