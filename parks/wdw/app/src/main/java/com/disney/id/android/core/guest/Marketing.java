package com.disney.id.android.core.guest;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/id/android/core/guest/Marketing;", C4Constants.LogDomain.DEFAULT, SensitiveDataObfuscator.SharedKeys.CODE, C4Constants.LogDomain.DEFAULT, "subscribed", C4Constants.LogDomain.DEFAULT, UXProxyConstants.SemanticAction.STATUS_KEY, "textID", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getSubscribed", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getStatus", "getTextID", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/id/android/core/guest/Marketing;", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class Marketing {
    public static final int $stable = 0;

    @SerializedName(SensitiveDataObfuscator.SharedKeys.CODE)
    @Nullable
    private final String code;

    @SerializedName(UXProxyConstants.SemanticAction.STATUS_KEY)
    @Nullable
    private final String status;

    @SerializedName("subscribed")
    @Nullable
    private final Boolean subscribed;

    @SerializedName("textID")
    @Nullable
    private final String textID;

    public Marketing(@Nullable String str, @Nullable Boolean bool, @Nullable String str2, @Nullable String str3) {
        this.code = str;
        this.subscribed = bool;
        this.status = str2;
        this.textID = str3;
    }

    public static /* synthetic */ Marketing copy$default(Marketing marketing, String str, Boolean bool, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = marketing.code;
        }
        if ((i & 2) != 0) {
            bool = marketing.subscribed;
        }
        if ((i & 4) != 0) {
            str2 = marketing.status;
        }
        if ((i & 8) != 0) {
            str3 = marketing.textID;
        }
        return marketing.copy(str, bool, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getSubscribed() {
        return this.subscribed;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTextID() {
        return this.textID;
    }

    @NotNull
    public final Marketing copy(@Nullable String code, @Nullable Boolean subscribed, @Nullable String status, @Nullable String textID) {
        return new Marketing(code, subscribed, status, textID);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Marketing)) {
            return false;
        }
        Marketing marketing = (Marketing) other;
        return Intrinsics.areEqual(this.code, marketing.code) && Intrinsics.areEqual(this.subscribed, marketing.subscribed) && Intrinsics.areEqual(this.status, marketing.status) && Intrinsics.areEqual(this.textID, marketing.textID);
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
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.subscribed;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.status;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.textID;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Marketing(code=" + this.code + ", subscribed=" + this.subscribed + ", status=" + this.status + ", textID=" + this.textID + ")";
    }
}
