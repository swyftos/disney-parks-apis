package com.disney.id.android.error;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/id/android/error/ProfileFieldError;", C4Constants.LogDomain.DEFAULT, "field", C4Constants.LogDomain.DEFAULT, "inputName", SensitiveDataObfuscator.SharedKeys.CODE, "category", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getField", "()Ljava/lang/String;", "getInputName", "getCode", "getCategory", "getMessage", "component1", "component2", "component3", "component4", "component5", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ProfileFieldError {
    public static final int $stable = 0;

    @SerializedName("category")
    @Nullable
    private final String category;

    @SerializedName(SensitiveDataObfuscator.SharedKeys.CODE)
    @Nullable
    private final String code;

    @SerializedName("field")
    @Nullable
    private final String field;

    @SerializedName("inputName")
    @NotNull
    private final String inputName;

    @SerializedName("message")
    @Nullable
    private final String message;

    public ProfileFieldError(@Nullable String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        Intrinsics.checkNotNullParameter(str2, "inputName");
        this.field = str;
        this.inputName = str2;
        this.code = str3;
        this.category = str4;
        this.message = str5;
    }

    public static /* synthetic */ ProfileFieldError copy$default(ProfileFieldError profileFieldError, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = profileFieldError.field;
        }
        if ((i & 2) != 0) {
            str2 = profileFieldError.inputName;
        }
        if ((i & 4) != 0) {
            str3 = profileFieldError.code;
        }
        if ((i & 8) != 0) {
            str4 = profileFieldError.category;
        }
        if ((i & 16) != 0) {
            str5 = profileFieldError.message;
        }
        String str6 = str5;
        String str7 = str3;
        return profileFieldError.copy(str, str2, str7, str4, str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getField() {
        return this.field;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInputName() {
        return this.inputName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final ProfileFieldError copy(@Nullable String field, @NotNull String inputName, @Nullable String code, @Nullable String category, @Nullable String message) {
        Intrinsics.checkNotNullParameter(inputName, "inputName");
        return new ProfileFieldError(field, inputName, code, category, message);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileFieldError)) {
            return false;
        }
        ProfileFieldError profileFieldError = (ProfileFieldError) other;
        return Intrinsics.areEqual(this.field, profileFieldError.field) && Intrinsics.areEqual(this.inputName, profileFieldError.inputName) && Intrinsics.areEqual(this.code, profileFieldError.code) && Intrinsics.areEqual(this.category, profileFieldError.category) && Intrinsics.areEqual(this.message, profileFieldError.message);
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
    public final String getField() {
        return this.field;
    }

    @NotNull
    public final String getInputName() {
        return this.inputName;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        String str = this.field;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.inputName.hashCode()) * 31;
        String str2 = this.code;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.category;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.message;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProfileFieldError(field=" + this.field + ", inputName=" + this.inputName + ", code=" + this.code + ", category=" + this.category + ", message=" + this.message + ")";
    }
}
