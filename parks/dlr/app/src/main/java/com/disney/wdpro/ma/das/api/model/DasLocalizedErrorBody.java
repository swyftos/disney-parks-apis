package com.disney.wdpro.ma.das.api.model;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/das/api/model/DasLocalizedErrorBody;", "", "primaryMessage", "", "secondaryMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPrimaryMessage", "()Ljava/lang/String;", "getSecondaryMessage", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ma-das-api_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class DasLocalizedErrorBody {

    @NotNull
    private final String primaryMessage;

    @NotNull
    private final String secondaryMessage;

    public DasLocalizedErrorBody(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "primaryMessage");
        Intrinsics.checkNotNullParameter(str2, "secondaryMessage");
        this.primaryMessage = str;
        this.secondaryMessage = str2;
    }

    public static /* synthetic */ DasLocalizedErrorBody copy$default(DasLocalizedErrorBody dasLocalizedErrorBody, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasLocalizedErrorBody.primaryMessage;
        }
        if ((i & 2) != 0) {
            str2 = dasLocalizedErrorBody.secondaryMessage;
        }
        return dasLocalizedErrorBody.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrimaryMessage() {
        return this.primaryMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSecondaryMessage() {
        return this.secondaryMessage;
    }

    @NotNull
    public final DasLocalizedErrorBody copy(@NotNull String primaryMessage, @NotNull String secondaryMessage) {
        Intrinsics.checkNotNullParameter(primaryMessage, "primaryMessage");
        Intrinsics.checkNotNullParameter(secondaryMessage, "secondaryMessage");
        return new DasLocalizedErrorBody(primaryMessage, secondaryMessage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasLocalizedErrorBody)) {
            return false;
        }
        DasLocalizedErrorBody dasLocalizedErrorBody = (DasLocalizedErrorBody) other;
        return Intrinsics.areEqual(this.primaryMessage, dasLocalizedErrorBody.primaryMessage) && Intrinsics.areEqual(this.secondaryMessage, dasLocalizedErrorBody.secondaryMessage);
    }

    @NotNull
    public final String getPrimaryMessage() {
        return this.primaryMessage;
    }

    @NotNull
    public final String getSecondaryMessage() {
        return this.secondaryMessage;
    }

    public int hashCode() {
        return (this.primaryMessage.hashCode() * 31) + this.secondaryMessage.hashCode();
    }

    @NotNull
    public String toString() {
        return "DasLocalizedErrorBody(primaryMessage=" + this.primaryMessage + ", secondaryMessage=" + this.secondaryMessage + ")";
    }
}
