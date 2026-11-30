package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/disney/id/android/model/RegisterMarketingInput;", C4Constants.LogDomain.DEFAULT, SensitiveDataObfuscator.SharedKeys.CODE, C4Constants.LogDomain.DEFAULT, "textID", "subscribed", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getCode", "()Ljava/lang/String;", "getTextID", "getSubscribed", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RegisterMarketingInput {
    public static final int $stable = 0;

    @SerializedName(SensitiveDataObfuscator.SharedKeys.CODE)
    @NotNull
    private final String code;

    @SerializedName("subscribed")
    private final boolean subscribed;

    @SerializedName("textID")
    @NotNull
    private final String textID;

    public RegisterMarketingInput(@NotNull String str, @NotNull String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, SensitiveDataObfuscator.SharedKeys.CODE);
        Intrinsics.checkNotNullParameter(str2, "textID");
        this.code = str;
        this.textID = str2;
        this.subscribed = z;
    }

    public static /* synthetic */ RegisterMarketingInput copy$default(RegisterMarketingInput registerMarketingInput, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = registerMarketingInput.code;
        }
        if ((i & 2) != 0) {
            str2 = registerMarketingInput.textID;
        }
        if ((i & 4) != 0) {
            z = registerMarketingInput.subscribed;
        }
        return registerMarketingInput.copy(str, str2, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTextID() {
        return this.textID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSubscribed() {
        return this.subscribed;
    }

    @NotNull
    public final RegisterMarketingInput copy(@NotNull String code, @NotNull String textID, boolean subscribed) {
        Intrinsics.checkNotNullParameter(code, SensitiveDataObfuscator.SharedKeys.CODE);
        Intrinsics.checkNotNullParameter(textID, "textID");
        return new RegisterMarketingInput(code, textID, subscribed);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterMarketingInput)) {
            return false;
        }
        RegisterMarketingInput registerMarketingInput = (RegisterMarketingInput) other;
        return Intrinsics.areEqual(this.code, registerMarketingInput.code) && Intrinsics.areEqual(this.textID, registerMarketingInput.textID) && this.subscribed == registerMarketingInput.subscribed;
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }

    public final boolean getSubscribed() {
        return this.subscribed;
    }

    @NotNull
    public final String getTextID() {
        return this.textID;
    }

    public int hashCode() {
        return (((this.code.hashCode() * 31) + this.textID.hashCode()) * 31) + Boolean.hashCode(this.subscribed);
    }

    @NotNull
    public String toString() {
        return "RegisterMarketingInput(code=" + this.code + ", textID=" + this.textID + ", subscribed=" + this.subscribed + ")";
    }
}
