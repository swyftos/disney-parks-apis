package com.disney.wdpro.profile_ui.identity.model;

import com.disney.wdpro.service.model.Subscription;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0011\u001a\u00020\u0012J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J>\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/model/IdentityMarketing;", "", "status", "", "subscribed", "", "textID", "code", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "getSubscribed", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getTextID", "getCode", "toSubscription", "Lcom/disney/wdpro/service/model/Subscription;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/identity/model/IdentityMarketing;", "equals", "other", "hashCode", "", "toString", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IdentityMarketing {

    @Nullable
    private final String code;

    @Nullable
    private final String status;

    @Nullable
    private final Boolean subscribed;

    @Nullable
    private final String textID;

    public IdentityMarketing(@Nullable String str, @Nullable Boolean bool, @Nullable String str2, @Nullable String str3) {
        this.status = str;
        this.subscribed = bool;
        this.textID = str2;
        this.code = str3;
    }

    public static /* synthetic */ IdentityMarketing copy$default(IdentityMarketing identityMarketing, String str, Boolean bool, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = identityMarketing.status;
        }
        if ((i & 2) != 0) {
            bool = identityMarketing.subscribed;
        }
        if ((i & 4) != 0) {
            str2 = identityMarketing.textID;
        }
        if ((i & 8) != 0) {
            str3 = identityMarketing.code;
        }
        return identityMarketing.copy(str, bool, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getSubscribed() {
        return this.subscribed;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTextID() {
        return this.textID;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    @NotNull
    public final IdentityMarketing copy(@Nullable String status, @Nullable Boolean subscribed, @Nullable String textID, @Nullable String code) {
        return new IdentityMarketing(status, subscribed, textID, code);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityMarketing)) {
            return false;
        }
        IdentityMarketing identityMarketing = (IdentityMarketing) other;
        return Intrinsics.areEqual(this.status, identityMarketing.status) && Intrinsics.areEqual(this.subscribed, identityMarketing.subscribed) && Intrinsics.areEqual(this.textID, identityMarketing.textID) && Intrinsics.areEqual(this.code, identityMarketing.code);
    }

    @Nullable
    public final String getCode() {
        return this.code;
    }

    @Nullable
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    public final Boolean getSubscribed() {
        return this.subscribed;
    }

    @Nullable
    public final String getTextID() {
        return this.textID;
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.subscribed;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.textID;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.code;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IdentityMarketing(status=" + this.status + ", subscribed=" + this.subscribed + ", textID=" + this.textID + ", code=" + this.code + ")";
    }

    @NotNull
    public final Subscription toSubscription() {
        String str = this.code;
        Intrinsics.checkNotNull(str);
        Boolean bool = this.subscribed;
        return new Subscription(str, bool != null ? bool.booleanValue() : false);
    }
}
