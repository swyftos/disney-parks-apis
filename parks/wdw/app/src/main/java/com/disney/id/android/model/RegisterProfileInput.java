package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Profile;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/disney/id/android/model/RegisterProfileInput;", C4Constants.LogDomain.DEFAULT, "dateOfBirth", C4Constants.LogDomain.DEFAULT, Profile.PHONES, C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/model/RegisterPhoneInput;", "languagePreference", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getDateOfBirth", "()Ljava/lang/String;", "getPhones", "()Ljava/util/List;", "getLanguagePreference", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RegisterProfileInput {
    public static final int $stable = 8;

    @SerializedName("dateOfBirth")
    @Nullable
    private final String dateOfBirth;

    @SerializedName("languagePreference")
    @Nullable
    private final String languagePreference;

    @SerializedName(Profile.PHONES)
    @Nullable
    private final List<RegisterPhoneInput> phones;

    public RegisterProfileInput(@Nullable String str, @Nullable List<RegisterPhoneInput> list, @Nullable String str2) {
        this.dateOfBirth = str;
        this.phones = list;
        this.languagePreference = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RegisterProfileInput copy$default(RegisterProfileInput registerProfileInput, String str, List list, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = registerProfileInput.dateOfBirth;
        }
        if ((i & 2) != 0) {
            list = registerProfileInput.phones;
        }
        if ((i & 4) != 0) {
            str2 = registerProfileInput.languagePreference;
        }
        return registerProfileInput.copy(str, list, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    @Nullable
    public final List<RegisterPhoneInput> component2() {
        return this.phones;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLanguagePreference() {
        return this.languagePreference;
    }

    @NotNull
    public final RegisterProfileInput copy(@Nullable String dateOfBirth, @Nullable List<RegisterPhoneInput> phones, @Nullable String languagePreference) {
        return new RegisterProfileInput(dateOfBirth, phones, languagePreference);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterProfileInput)) {
            return false;
        }
        RegisterProfileInput registerProfileInput = (RegisterProfileInput) other;
        return Intrinsics.areEqual(this.dateOfBirth, registerProfileInput.dateOfBirth) && Intrinsics.areEqual(this.phones, registerProfileInput.phones) && Intrinsics.areEqual(this.languagePreference, registerProfileInput.languagePreference);
    }

    @Nullable
    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    @Nullable
    public final String getLanguagePreference() {
        return this.languagePreference;
    }

    @Nullable
    public final List<RegisterPhoneInput> getPhones() {
        return this.phones;
    }

    public int hashCode() {
        String str = this.dateOfBirth;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<RegisterPhoneInput> list = this.phones;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.languagePreference;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RegisterProfileInput(dateOfBirth=" + this.dateOfBirth + ", phones=" + this.phones + ", languagePreference=" + this.languagePreference + ")";
    }
}
