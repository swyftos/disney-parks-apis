package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/AESTestRequestBody;", "", "aesKeyBase64String", "", "encryptedBase64String", "expectedDecryptedString", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAesKeyBase64String", "()Ljava/lang/String;", "getEncryptedBase64String", "getExpectedDecryptedString", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AESTestRequestBody {

    @NotNull
    private final String aesKeyBase64String;

    @NotNull
    private final String encryptedBase64String;

    @NotNull
    private final String expectedDecryptedString;

    public AESTestRequestBody(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "aesKeyBase64String");
        Intrinsics.checkNotNullParameter(str2, "encryptedBase64String");
        Intrinsics.checkNotNullParameter(str3, "expectedDecryptedString");
        this.aesKeyBase64String = str;
        this.encryptedBase64String = str2;
        this.expectedDecryptedString = str3;
    }

    public static /* synthetic */ AESTestRequestBody copy$default(AESTestRequestBody aESTestRequestBody, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aESTestRequestBody.aesKeyBase64String;
        }
        if ((i & 2) != 0) {
            str2 = aESTestRequestBody.encryptedBase64String;
        }
        if ((i & 4) != 0) {
            str3 = aESTestRequestBody.expectedDecryptedString;
        }
        return aESTestRequestBody.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAesKeyBase64String() {
        return this.aesKeyBase64String;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEncryptedBase64String() {
        return this.encryptedBase64String;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExpectedDecryptedString() {
        return this.expectedDecryptedString;
    }

    @NotNull
    public final AESTestRequestBody copy(@NotNull String aesKeyBase64String, @NotNull String encryptedBase64String, @NotNull String expectedDecryptedString) {
        Intrinsics.checkNotNullParameter(aesKeyBase64String, "aesKeyBase64String");
        Intrinsics.checkNotNullParameter(encryptedBase64String, "encryptedBase64String");
        Intrinsics.checkNotNullParameter(expectedDecryptedString, "expectedDecryptedString");
        return new AESTestRequestBody(aesKeyBase64String, encryptedBase64String, expectedDecryptedString);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AESTestRequestBody)) {
            return false;
        }
        AESTestRequestBody aESTestRequestBody = (AESTestRequestBody) other;
        return Intrinsics.areEqual(this.aesKeyBase64String, aESTestRequestBody.aesKeyBase64String) && Intrinsics.areEqual(this.encryptedBase64String, aESTestRequestBody.encryptedBase64String) && Intrinsics.areEqual(this.expectedDecryptedString, aESTestRequestBody.expectedDecryptedString);
    }

    @NotNull
    public final String getAesKeyBase64String() {
        return this.aesKeyBase64String;
    }

    @NotNull
    public final String getEncryptedBase64String() {
        return this.encryptedBase64String;
    }

    @NotNull
    public final String getExpectedDecryptedString() {
        return this.expectedDecryptedString;
    }

    public int hashCode() {
        return (((this.aesKeyBase64String.hashCode() * 31) + this.encryptedBase64String.hashCode()) * 31) + this.expectedDecryptedString.hashCode();
    }

    @NotNull
    public String toString() {
        return "AESTestRequestBody(aesKeyBase64String=" + this.aesKeyBase64String + ", encryptedBase64String=" + this.encryptedBase64String + ", expectedDecryptedString=" + this.expectedDecryptedString + ")";
    }
}
