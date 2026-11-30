package com.salesforce.android.smi.network.internal.dto.response.remoteconfig;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;", "", "endUserToAgent", "", "allowedFileTypes", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AllowedFileTypes;", "maxFileSize", "", "<init>", "(ZLcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AllowedFileTypes;J)V", "getEndUserToAgent", "()Z", "getAllowedFileTypes", "()Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AllowedFileTypes;", "getMaxFileSize", "()J", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AttachmentConfiguration {
    public static final long DEFAULT_MAX_FILE_SIZE = 5242880;

    @NotNull
    private final AllowedFileTypes allowedFileTypes;
    private final boolean endUserToAgent;
    private final long maxFileSize;

    public AttachmentConfiguration() {
        this(false, null, 0L, 7, null);
    }

    public static /* synthetic */ AttachmentConfiguration copy$default(AttachmentConfiguration attachmentConfiguration, boolean z, AllowedFileTypes allowedFileTypes, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            z = attachmentConfiguration.endUserToAgent;
        }
        if ((i & 2) != 0) {
            allowedFileTypes = attachmentConfiguration.allowedFileTypes;
        }
        if ((i & 4) != 0) {
            j = attachmentConfiguration.maxFileSize;
        }
        return attachmentConfiguration.copy(z, allowedFileTypes, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEndUserToAgent() {
        return this.endUserToAgent;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AllowedFileTypes getAllowedFileTypes() {
        return this.allowedFileTypes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getMaxFileSize() {
        return this.maxFileSize;
    }

    @NotNull
    public final AttachmentConfiguration copy(boolean endUserToAgent, @NotNull AllowedFileTypes allowedFileTypes, long maxFileSize) {
        Intrinsics.checkNotNullParameter(allowedFileTypes, "allowedFileTypes");
        return new AttachmentConfiguration(endUserToAgent, allowedFileTypes, maxFileSize);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttachmentConfiguration)) {
            return false;
        }
        AttachmentConfiguration attachmentConfiguration = (AttachmentConfiguration) other;
        return this.endUserToAgent == attachmentConfiguration.endUserToAgent && Intrinsics.areEqual(this.allowedFileTypes, attachmentConfiguration.allowedFileTypes) && this.maxFileSize == attachmentConfiguration.maxFileSize;
    }

    @NotNull
    public final AllowedFileTypes getAllowedFileTypes() {
        return this.allowedFileTypes;
    }

    public final boolean getEndUserToAgent() {
        return this.endUserToAgent;
    }

    public final long getMaxFileSize() {
        return this.maxFileSize;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.endUserToAgent) * 31) + this.allowedFileTypes.hashCode()) * 31) + Long.hashCode(this.maxFileSize);
    }

    @NotNull
    public String toString() {
        return "AttachmentConfiguration(endUserToAgent=" + this.endUserToAgent + ", allowedFileTypes=" + this.allowedFileTypes + ", maxFileSize=" + this.maxFileSize + ")";
    }

    public AttachmentConfiguration(boolean z, @NotNull AllowedFileTypes allowedFileTypes, long j) {
        Intrinsics.checkNotNullParameter(allowedFileTypes, "allowedFileTypes");
        this.endUserToAgent = z;
        this.allowedFileTypes = allowedFileTypes;
        this.maxFileSize = j;
    }

    public /* synthetic */ AttachmentConfiguration(boolean z, AllowedFileTypes allowedFileTypes, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? new AllowedFileTypes(null, null, null, null, null, 31, null) : allowedFileTypes, (i & 4) != 0 ? DEFAULT_MAX_FILE_SIZE : j);
    }
}
