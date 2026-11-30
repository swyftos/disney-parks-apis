package com.disney.wdpro.support.ftue;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FtueActivity.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J?\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/support/ftue/DocArg;", "", "type", "Lcom/disney/wdpro/support/ftue/FtueType;", "lob", "", "successUrl", "permissionId", FtueActivity.EXTRA_IGNORE_OPTIONAL_PERMISSIONS, "", "(Lcom/disney/wdpro/support/ftue/FtueType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getIgnoreOptionals", "()Z", "getLob", "()Ljava/lang/String;", "getPermissionId", "getSuccessUrl", "getType", "()Lcom/disney/wdpro/support/ftue/FtueType;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DocArg {
    private final boolean ignoreOptionals;
    private final String lob;
    private final String permissionId;
    private final String successUrl;
    private final FtueType type;

    public static /* synthetic */ DocArg copy$default(DocArg docArg, FtueType ftueType, String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            ftueType = docArg.type;
        }
        if ((i & 2) != 0) {
            str = docArg.lob;
        }
        if ((i & 4) != 0) {
            str2 = docArg.successUrl;
        }
        if ((i & 8) != 0) {
            str3 = docArg.permissionId;
        }
        if ((i & 16) != 0) {
            z = docArg.ignoreOptionals;
        }
        boolean z2 = z;
        String str4 = str2;
        return docArg.copy(ftueType, str, str4, str3, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FtueType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLob() {
        return this.lob;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSuccessUrl() {
        return this.successUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPermissionId() {
        return this.permissionId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIgnoreOptionals() {
        return this.ignoreOptionals;
    }

    public final DocArg copy(FtueType type, String lob, String successUrl, String permissionId, boolean ignoreOptionals) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(lob, "lob");
        return new DocArg(type, lob, successUrl, permissionId, ignoreOptionals);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DocArg)) {
            return false;
        }
        DocArg docArg = (DocArg) other;
        return this.type == docArg.type && Intrinsics.areEqual(this.lob, docArg.lob) && Intrinsics.areEqual(this.successUrl, docArg.successUrl) && Intrinsics.areEqual(this.permissionId, docArg.permissionId) && this.ignoreOptionals == docArg.ignoreOptionals;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public int hashCode() {
        int iHashCode = ((this.type.hashCode() * 31) + this.lob.hashCode()) * 31;
        String str = this.successUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.permissionId;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z = this.ignoreOptionals;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        return iHashCode3 + r3;
    }

    public String toString() {
        return "DocArg(type=" + this.type + ", lob=" + this.lob + ", successUrl=" + this.successUrl + ", permissionId=" + this.permissionId + ", ignoreOptionals=" + this.ignoreOptionals + ')';
    }

    public DocArg(FtueType ftueType, String str, String str2, String str3, boolean z) {
        Intrinsics.checkNotNullParameter(ftueType, "type");
        Intrinsics.checkNotNullParameter(str, "lob");
        this.type = ftueType;
        this.lob = str;
        this.successUrl = str2;
        this.permissionId = str3;
        this.ignoreOptionals = z;
    }

    public /* synthetic */ DocArg(FtueType ftueType, String str, String str2, String str3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(ftueType, str, str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? true : z);
    }

    public final FtueType getType() {
        return this.type;
    }

    public final String getLob() {
        return this.lob;
    }

    public final String getSuccessUrl() {
        return this.successUrl;
    }

    public final String getPermissionId() {
        return this.permissionId;
    }

    public final boolean getIgnoreOptionals() {
        return this.ignoreOptionals;
    }
}
