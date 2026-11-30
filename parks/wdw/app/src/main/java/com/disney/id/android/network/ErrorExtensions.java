package com.disney.id.android.network;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JJ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0006\u0010\u000fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/disney/id/android/network/ErrorExtensions;", C4Constants.LogDomain.DEFAULT, "inputName", C4Constants.LogDomain.DEFAULT, "underlyingServiceCode", SensitiveDataObfuscator.SharedKeys.CODE, "isKey", C4Constants.LogDomain.DEFAULT, "category", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "getInputName", "()Ljava/lang/String;", "getUnderlyingServiceCode", "getCode", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCategory", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/disney/id/android/network/ErrorExtensions;", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ErrorExtensions {
    public static final int $stable = 0;

    @SerializedName("category")
    @Nullable
    private final String category;

    @SerializedName(SensitiveDataObfuscator.SharedKeys.CODE)
    @Nullable
    private final String code;

    @SerializedName("inputName")
    @Nullable
    private final String inputName;

    @SerializedName("isKey")
    @Nullable
    private final Boolean isKey;

    @SerializedName("underlyingServiceCode")
    @Nullable
    private final String underlyingServiceCode;

    public ErrorExtensions(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool, @Nullable String str4) {
        this.inputName = str;
        this.underlyingServiceCode = str2;
        this.code = str3;
        this.isKey = bool;
        this.category = str4;
    }

    public static /* synthetic */ ErrorExtensions copy$default(ErrorExtensions errorExtensions, String str, String str2, String str3, Boolean bool, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = errorExtensions.inputName;
        }
        if ((i & 2) != 0) {
            str2 = errorExtensions.underlyingServiceCode;
        }
        if ((i & 4) != 0) {
            str3 = errorExtensions.code;
        }
        if ((i & 8) != 0) {
            bool = errorExtensions.isKey;
        }
        if ((i & 16) != 0) {
            str4 = errorExtensions.category;
        }
        String str5 = str4;
        String str6 = str3;
        return errorExtensions.copy(str, str2, str6, bool, str5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInputName() {
        return this.inputName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUnderlyingServiceCode() {
        return this.underlyingServiceCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsKey() {
        return this.isKey;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    @NotNull
    public final ErrorExtensions copy(@Nullable String inputName, @Nullable String underlyingServiceCode, @Nullable String code, @Nullable Boolean isKey, @Nullable String category) {
        return new ErrorExtensions(inputName, underlyingServiceCode, code, isKey, category);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorExtensions)) {
            return false;
        }
        ErrorExtensions errorExtensions = (ErrorExtensions) other;
        return Intrinsics.areEqual(this.inputName, errorExtensions.inputName) && Intrinsics.areEqual(this.underlyingServiceCode, errorExtensions.underlyingServiceCode) && Intrinsics.areEqual(this.code, errorExtensions.code) && Intrinsics.areEqual(this.isKey, errorExtensions.isKey) && Intrinsics.areEqual(this.category, errorExtensions.category);
    }

    @Nullable
    public final String getCategory() {
        return this.category;
    }

    @Nullable
    public final String getCode() {
        return this.code;
    }

    @Nullable
    public final String getInputName() {
        return this.inputName;
    }

    @Nullable
    public final String getUnderlyingServiceCode() {
        return this.underlyingServiceCode;
    }

    public int hashCode() {
        String str = this.inputName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.underlyingServiceCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.code;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isKey;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.category;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @Nullable
    public final Boolean isKey() {
        return this.isKey;
    }

    @NotNull
    public String toString() {
        return "ErrorExtensions(inputName=" + this.inputName + ", underlyingServiceCode=" + this.underlyingServiceCode + ", code=" + this.code + ", isKey=" + this.isKey + ", category=" + this.category + ")";
    }
}
