package com.disney.wdpro.support.ftue;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FtueActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0019\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/support/ftue/DocArg;", "", "Lcom/disney/wdpro/support/ftue/FtueType;", "type", "", "lob", "successUrl", "permissionId", "", "ignoreOptionals", "<init>", "(Lcom/disney/wdpro/support/ftue/FtueType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/ftue/FtueType;", "getType", "()Lcom/disney/wdpro/support/ftue/FtueType;", "Ljava/lang/String;", "getLob", "getSuccessUrl", "getPermissionId", "Z", "getIgnoreOptionals", "()Z", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class DocArg {
    private final boolean ignoreOptionals;
    private final String lob;
    private final String permissionId;
    private final String successUrl;
    private final FtueType type;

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
        return "DocArg(type=" + this.type + ", lob=" + this.lob + ", successUrl=" + this.successUrl + ", permissionId=" + this.permissionId + ", ignoreOptionals=" + this.ignoreOptionals + ")";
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
