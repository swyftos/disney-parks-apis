package com.disney.wdpro.virtualqueue.core.interfaces;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/interfaces/VQDowntimeStatus;", "Ljava/io/Serializable;", "message", "", "peptasiaIcon", "placeholderText", "placeholderUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getPeptasiaIcon", "getPlaceholderText", "getPlaceholderUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VQDowntimeStatus implements Serializable {
    public static final int $stable = 0;

    @NotNull
    private final String message;

    @NotNull
    private final String peptasiaIcon;

    @Nullable
    private final String placeholderText;

    @Nullable
    private final String placeholderUrl;

    public VQDowntimeStatus(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str, "message");
        Intrinsics.checkNotNullParameter(str2, "peptasiaIcon");
        this.message = str;
        this.peptasiaIcon = str2;
        this.placeholderText = str3;
        this.placeholderUrl = str4;
    }

    public static /* synthetic */ VQDowntimeStatus copy$default(VQDowntimeStatus vQDowntimeStatus, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = vQDowntimeStatus.message;
        }
        if ((i & 2) != 0) {
            str2 = vQDowntimeStatus.peptasiaIcon;
        }
        if ((i & 4) != 0) {
            str3 = vQDowntimeStatus.placeholderText;
        }
        if ((i & 8) != 0) {
            str4 = vQDowntimeStatus.placeholderUrl;
        }
        return vQDowntimeStatus.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPeptasiaIcon() {
        return this.peptasiaIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPlaceholderText() {
        return this.placeholderText;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPlaceholderUrl() {
        return this.placeholderUrl;
    }

    @NotNull
    public final VQDowntimeStatus copy(@NotNull String message, @NotNull String peptasiaIcon, @Nullable String placeholderText, @Nullable String placeholderUrl) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(peptasiaIcon, "peptasiaIcon");
        return new VQDowntimeStatus(message, peptasiaIcon, placeholderText, placeholderUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VQDowntimeStatus)) {
            return false;
        }
        VQDowntimeStatus vQDowntimeStatus = (VQDowntimeStatus) other;
        return Intrinsics.areEqual(this.message, vQDowntimeStatus.message) && Intrinsics.areEqual(this.peptasiaIcon, vQDowntimeStatus.peptasiaIcon) && Intrinsics.areEqual(this.placeholderText, vQDowntimeStatus.placeholderText) && Intrinsics.areEqual(this.placeholderUrl, vQDowntimeStatus.placeholderUrl);
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getPeptasiaIcon() {
        return this.peptasiaIcon;
    }

    @Nullable
    public final String getPlaceholderText() {
        return this.placeholderText;
    }

    @Nullable
    public final String getPlaceholderUrl() {
        return this.placeholderUrl;
    }

    public int hashCode() {
        int iHashCode = ((this.message.hashCode() * 31) + this.peptasiaIcon.hashCode()) * 31;
        String str = this.placeholderText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.placeholderUrl;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VQDowntimeStatus(message=" + this.message + ", peptasiaIcon=" + this.peptasiaIcon + ", placeholderText=" + this.placeholderText + ", placeholderUrl=" + this.placeholderUrl + ")";
    }

    public /* synthetic */ VQDowntimeStatus(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }
}
