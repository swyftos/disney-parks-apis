package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/id/android/model/GenerateMagicLinkInput;", C4Constants.LogDomain.DEFAULT, UXProxyConstants.Telemetry.REASON_KEY, C4Constants.LogDomain.DEFAULT, "additionalClaims", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/model/AdditionalClaim;", "metadata", "Lcom/disney/id/android/model/MetadataInput;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/disney/id/android/model/MetadataInput;)V", "getReason", "()Ljava/lang/String;", "getAdditionalClaims", "()Ljava/util/List;", "getMetadata", "()Lcom/disney/id/android/model/MetadataInput;", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class GenerateMagicLinkInput {
    public static final int $stable = 8;

    @SerializedName("additionalClaims")
    @Nullable
    private final List<AdditionalClaim> additionalClaims;

    @SerializedName("metadata")
    @NotNull
    private final MetadataInput metadata;

    @SerializedName(UXProxyConstants.Telemetry.REASON_KEY)
    @NotNull
    private final String reason;

    public GenerateMagicLinkInput(@NotNull String str, @Nullable List<AdditionalClaim> list, @NotNull MetadataInput metadataInput) {
        Intrinsics.checkNotNullParameter(str, UXProxyConstants.Telemetry.REASON_KEY);
        Intrinsics.checkNotNullParameter(metadataInput, "metadata");
        this.reason = str;
        this.additionalClaims = list;
        this.metadata = metadataInput;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GenerateMagicLinkInput copy$default(GenerateMagicLinkInput generateMagicLinkInput, String str, List list, MetadataInput metadataInput, int i, Object obj) {
        if ((i & 1) != 0) {
            str = generateMagicLinkInput.reason;
        }
        if ((i & 2) != 0) {
            list = generateMagicLinkInput.additionalClaims;
        }
        if ((i & 4) != 0) {
            metadataInput = generateMagicLinkInput.metadata;
        }
        return generateMagicLinkInput.copy(str, list, metadataInput);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    @Nullable
    public final List<AdditionalClaim> component2() {
        return this.additionalClaims;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MetadataInput getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final GenerateMagicLinkInput copy(@NotNull String reason, @Nullable List<AdditionalClaim> additionalClaims, @NotNull MetadataInput metadata) {
        Intrinsics.checkNotNullParameter(reason, UXProxyConstants.Telemetry.REASON_KEY);
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        return new GenerateMagicLinkInput(reason, additionalClaims, metadata);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenerateMagicLinkInput)) {
            return false;
        }
        GenerateMagicLinkInput generateMagicLinkInput = (GenerateMagicLinkInput) other;
        return Intrinsics.areEqual(this.reason, generateMagicLinkInput.reason) && Intrinsics.areEqual(this.additionalClaims, generateMagicLinkInput.additionalClaims) && Intrinsics.areEqual(this.metadata, generateMagicLinkInput.metadata);
    }

    @Nullable
    public final List<AdditionalClaim> getAdditionalClaims() {
        return this.additionalClaims;
    }

    @NotNull
    public final MetadataInput getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final String getReason() {
        return this.reason;
    }

    public int hashCode() {
        int iHashCode = this.reason.hashCode() * 31;
        List<AdditionalClaim> list = this.additionalClaims;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.metadata.hashCode();
    }

    @NotNull
    public String toString() {
        return "GenerateMagicLinkInput(reason=" + this.reason + ", additionalClaims=" + this.additionalClaims + ", metadata=" + this.metadata + ")";
    }

    public /* synthetic */ GenerateMagicLinkInput(String str, List list, MetadataInput metadataInput, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : list, metadataInput);
    }
}
