package com.disney.wdpro.dash.userEvent;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.dash.userEvent.d, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dash/userEvent/d;", "", "", "docType", "docId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDocType", "getDocId", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DashMeta {

    @NotNull
    private final String docId;

    @NotNull
    private final String docType;

    public DashMeta(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "docType");
        Intrinsics.checkNotNullParameter(str2, "docId");
        this.docType = str;
        this.docId = str2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DashMeta)) {
            return false;
        }
        DashMeta dashMeta = (DashMeta) other;
        return Intrinsics.areEqual(this.docType, dashMeta.docType) && Intrinsics.areEqual(this.docId, dashMeta.docId);
    }

    public int hashCode() {
        return (this.docType.hashCode() * 31) + this.docId.hashCode();
    }

    @NotNull
    public String toString() {
        return "DashMeta(docType=" + this.docType + ", docId=" + this.docId + ")";
    }
}
