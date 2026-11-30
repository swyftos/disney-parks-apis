package com.disney.wdpro.profile_ui.identity.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b'\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¤\u0001\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u00020\u00072\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0006\u0010\u0017R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\b\u0010\u0017R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014¨\u00064"}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/model/IdentityLinkedAccount;", "", "dateLastLogin", "", "dateRegistered", "email", "isNRT", "", "isPrimaryDID", "loginDomains", "", "parentEmail", "registeredAffiliate", "registeredDomain", "status", "username", "swid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDateLastLogin", "()Ljava/lang/String;", "getDateRegistered", "getEmail", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLoginDomains", "()Ljava/util/List;", "getParentEmail", "getRegisteredAffiliate", "getRegisteredDomain", "getStatus", "getUsername", "getSwid", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/identity/model/IdentityLinkedAccount;", "equals", "other", "hashCode", "", "toString", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IdentityLinkedAccount {

    @Nullable
    private final String dateLastLogin;

    @Nullable
    private final String dateRegistered;

    @Nullable
    private final String email;

    @Nullable
    private final Boolean isNRT;

    @Nullable
    private final Boolean isPrimaryDID;

    @Nullable
    private final List<String> loginDomains;

    @Nullable
    private final String parentEmail;

    @Nullable
    private final String registeredAffiliate;

    @Nullable
    private final String registeredDomain;

    @Nullable
    private final String status;

    @Nullable
    private final String swid;

    @Nullable
    private final String username;

    public IdentityLinkedAccount(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable List<String> list, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
        this.dateLastLogin = str;
        this.dateRegistered = str2;
        this.email = str3;
        this.isNRT = bool;
        this.isPrimaryDID = bool2;
        this.loginDomains = list;
        this.parentEmail = str4;
        this.registeredAffiliate = str5;
        this.registeredDomain = str6;
        this.status = str7;
        this.username = str8;
        this.swid = str9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IdentityLinkedAccount copy$default(IdentityLinkedAccount identityLinkedAccount, String str, String str2, String str3, Boolean bool, Boolean bool2, List list, String str4, String str5, String str6, String str7, String str8, String str9, int i, Object obj) {
        if ((i & 1) != 0) {
            str = identityLinkedAccount.dateLastLogin;
        }
        if ((i & 2) != 0) {
            str2 = identityLinkedAccount.dateRegistered;
        }
        if ((i & 4) != 0) {
            str3 = identityLinkedAccount.email;
        }
        if ((i & 8) != 0) {
            bool = identityLinkedAccount.isNRT;
        }
        if ((i & 16) != 0) {
            bool2 = identityLinkedAccount.isPrimaryDID;
        }
        if ((i & 32) != 0) {
            list = identityLinkedAccount.loginDomains;
        }
        if ((i & 64) != 0) {
            str4 = identityLinkedAccount.parentEmail;
        }
        if ((i & 128) != 0) {
            str5 = identityLinkedAccount.registeredAffiliate;
        }
        if ((i & 256) != 0) {
            str6 = identityLinkedAccount.registeredDomain;
        }
        if ((i & 512) != 0) {
            str7 = identityLinkedAccount.status;
        }
        if ((i & 1024) != 0) {
            str8 = identityLinkedAccount.username;
        }
        if ((i & 2048) != 0) {
            str9 = identityLinkedAccount.swid;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str4;
        String str15 = str5;
        Boolean bool3 = bool2;
        List list2 = list;
        return identityLinkedAccount.copy(str, str2, str3, bool, bool3, list2, str14, str15, str12, str13, str10, str11);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDateLastLogin() {
        return this.dateLastLogin;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDateRegistered() {
        return this.dateRegistered;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsNRT() {
        return this.isNRT;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsPrimaryDID() {
        return this.isPrimaryDID;
    }

    @Nullable
    public final List<String> component6() {
        return this.loginDomains;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getParentEmail() {
        return this.parentEmail;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRegisteredAffiliate() {
        return this.registeredAffiliate;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRegisteredDomain() {
        return this.registeredDomain;
    }

    @NotNull
    public final IdentityLinkedAccount copy(@Nullable String dateLastLogin, @Nullable String dateRegistered, @Nullable String email, @Nullable Boolean isNRT, @Nullable Boolean isPrimaryDID, @Nullable List<String> loginDomains, @Nullable String parentEmail, @Nullable String registeredAffiliate, @Nullable String registeredDomain, @Nullable String status, @Nullable String username, @Nullable String swid) {
        return new IdentityLinkedAccount(dateLastLogin, dateRegistered, email, isNRT, isPrimaryDID, loginDomains, parentEmail, registeredAffiliate, registeredDomain, status, username, swid);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityLinkedAccount)) {
            return false;
        }
        IdentityLinkedAccount identityLinkedAccount = (IdentityLinkedAccount) other;
        return Intrinsics.areEqual(this.dateLastLogin, identityLinkedAccount.dateLastLogin) && Intrinsics.areEqual(this.dateRegistered, identityLinkedAccount.dateRegistered) && Intrinsics.areEqual(this.email, identityLinkedAccount.email) && Intrinsics.areEqual(this.isNRT, identityLinkedAccount.isNRT) && Intrinsics.areEqual(this.isPrimaryDID, identityLinkedAccount.isPrimaryDID) && Intrinsics.areEqual(this.loginDomains, identityLinkedAccount.loginDomains) && Intrinsics.areEqual(this.parentEmail, identityLinkedAccount.parentEmail) && Intrinsics.areEqual(this.registeredAffiliate, identityLinkedAccount.registeredAffiliate) && Intrinsics.areEqual(this.registeredDomain, identityLinkedAccount.registeredDomain) && Intrinsics.areEqual(this.status, identityLinkedAccount.status) && Intrinsics.areEqual(this.username, identityLinkedAccount.username) && Intrinsics.areEqual(this.swid, identityLinkedAccount.swid);
    }

    @Nullable
    public final String getDateLastLogin() {
        return this.dateLastLogin;
    }

    @Nullable
    public final String getDateRegistered() {
        return this.dateRegistered;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final List<String> getLoginDomains() {
        return this.loginDomains;
    }

    @Nullable
    public final String getParentEmail() {
        return this.parentEmail;
    }

    @Nullable
    public final String getRegisteredAffiliate() {
        return this.registeredAffiliate;
    }

    @Nullable
    public final String getRegisteredDomain() {
        return this.registeredDomain;
    }

    @Nullable
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    public final String getSwid() {
        return this.swid;
    }

    @Nullable
    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        String str = this.dateLastLogin;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.dateRegistered;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.email;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isNRT;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isPrimaryDID;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<String> list = this.loginDomains;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.parentEmail;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.registeredAffiliate;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.registeredDomain;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.status;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.username;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.swid;
        return iHashCode11 + (str9 != null ? str9.hashCode() : 0);
    }

    @Nullable
    public final Boolean isNRT() {
        return this.isNRT;
    }

    @Nullable
    public final Boolean isPrimaryDID() {
        return this.isPrimaryDID;
    }

    @NotNull
    public String toString() {
        return "IdentityLinkedAccount(dateLastLogin=" + this.dateLastLogin + ", dateRegistered=" + this.dateRegistered + ", email=" + this.email + ", isNRT=" + this.isNRT + ", isPrimaryDID=" + this.isPrimaryDID + ", loginDomains=" + this.loginDomains + ", parentEmail=" + this.parentEmail + ", registeredAffiliate=" + this.registeredAffiliate + ", registeredDomain=" + this.registeredDomain + ", status=" + this.status + ", username=" + this.username + ", swid=" + this.swid + ")";
    }
}
