package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/disney/id/android/model/RegisterPhoneInput;", C4Constants.LogDomain.DEFAULT, "internationalPrefix", C4Constants.LogDomain.DEFAULT, "number", "type", "preferred", C4Constants.LogDomain.DEFAULT, "countryCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getInternationalPrefix", "()Ljava/lang/String;", "getNumber", "getType", "getPreferred", "()Z", "getCountryCode", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RegisterPhoneInput {
    public static final int $stable = 0;

    @SerializedName("countryCode")
    @NotNull
    private final String countryCode;

    @SerializedName("internationalPrefix")
    @NotNull
    private final String internationalPrefix;

    @SerializedName("number")
    @NotNull
    private final String number;

    @SerializedName("preferred")
    private final boolean preferred;

    @SerializedName("type")
    @NotNull
    private final String type;

    public RegisterPhoneInput(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "internationalPrefix");
        Intrinsics.checkNotNullParameter(str2, "number");
        Intrinsics.checkNotNullParameter(str3, "type");
        Intrinsics.checkNotNullParameter(str4, "countryCode");
        this.internationalPrefix = str;
        this.number = str2;
        this.type = str3;
        this.preferred = z;
        this.countryCode = str4;
    }

    public static /* synthetic */ RegisterPhoneInput copy$default(RegisterPhoneInput registerPhoneInput, String str, String str2, String str3, boolean z, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = registerPhoneInput.internationalPrefix;
        }
        if ((i & 2) != 0) {
            str2 = registerPhoneInput.number;
        }
        if ((i & 4) != 0) {
            str3 = registerPhoneInput.type;
        }
        if ((i & 8) != 0) {
            z = registerPhoneInput.preferred;
        }
        if ((i & 16) != 0) {
            str4 = registerPhoneInput.countryCode;
        }
        String str5 = str4;
        String str6 = str3;
        return registerPhoneInput.copy(str, str2, str6, z, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInternationalPrefix() {
        return this.internationalPrefix;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNumber() {
        return this.number;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getPreferred() {
        return this.preferred;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    @NotNull
    public final RegisterPhoneInput copy(@NotNull String internationalPrefix, @NotNull String number, @NotNull String type, boolean preferred, @NotNull String countryCode) {
        Intrinsics.checkNotNullParameter(internationalPrefix, "internationalPrefix");
        Intrinsics.checkNotNullParameter(number, "number");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        return new RegisterPhoneInput(internationalPrefix, number, type, preferred, countryCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterPhoneInput)) {
            return false;
        }
        RegisterPhoneInput registerPhoneInput = (RegisterPhoneInput) other;
        return Intrinsics.areEqual(this.internationalPrefix, registerPhoneInput.internationalPrefix) && Intrinsics.areEqual(this.number, registerPhoneInput.number) && Intrinsics.areEqual(this.type, registerPhoneInput.type) && this.preferred == registerPhoneInput.preferred && Intrinsics.areEqual(this.countryCode, registerPhoneInput.countryCode);
    }

    @NotNull
    public final String getCountryCode() {
        return this.countryCode;
    }

    @NotNull
    public final String getInternationalPrefix() {
        return this.internationalPrefix;
    }

    @NotNull
    public final String getNumber() {
        return this.number;
    }

    public final boolean getPreferred() {
        return this.preferred;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((this.internationalPrefix.hashCode() * 31) + this.number.hashCode()) * 31) + this.type.hashCode()) * 31) + Boolean.hashCode(this.preferred)) * 31) + this.countryCode.hashCode();
    }

    @NotNull
    public String toString() {
        return "RegisterPhoneInput(internationalPrefix=" + this.internationalPrefix + ", number=" + this.number + ", type=" + this.type + ", preferred=" + this.preferred + ", countryCode=" + this.countryCode + ")";
    }
}
