package com.disney.wdpro.support.ftue;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.support.ftue.d, reason: from toString */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0019\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/support/ftue/d;", "", "Lcom/disney/wdpro/support/ftue/x;", com.disney.wdpro.support.dialog.p.TYPE, "", "lob", "successUrl", "permissionId", "", FtueActivity.EXTRA_IGNORE_OPTIONAL_PERMISSIONS, "<init>", "(Lcom/disney/wdpro/support/ftue/x;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/ftue/x;", "e", "()Lcom/disney/wdpro/support/ftue/x;", "Ljava/lang/String;", "b", "d", "c", "Z", "a", "()Z", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DocArg {
    public static final int $stable = 0;
    private final boolean ignoreOptionals;

    @NotNull
    private final String lob;

    @Nullable
    private final String permissionId;

    @Nullable
    private final String successUrl;

    @NotNull
    private final x type;

    public DocArg(@NotNull x xVar, @NotNull String str, @Nullable String str2, @Nullable String str3, boolean z) {
        Intrinsics.checkNotNullParameter(xVar, com.disney.wdpro.support.dialog.p.TYPE);
        Intrinsics.checkNotNullParameter(str, "lob");
        this.type = xVar;
        this.lob = str;
        this.successUrl = str2;
        this.permissionId = str3;
        this.ignoreOptionals = z;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getIgnoreOptionals() {
        return this.ignoreOptionals;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLob() {
        return this.lob;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPermissionId() {
        return this.permissionId;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getSuccessUrl() {
        return this.successUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final x getType() {
        return this.type;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DocArg)) {
            return false;
        }
        DocArg docArg = (DocArg) other;
        return this.type == docArg.type && Intrinsics.areEqual(this.lob, docArg.lob) && Intrinsics.areEqual(this.successUrl, docArg.successUrl) && Intrinsics.areEqual(this.permissionId, docArg.permissionId) && this.ignoreOptionals == docArg.ignoreOptionals;
    }

    public int hashCode() {
        int iHashCode = ((this.type.hashCode() * 31) + this.lob.hashCode()) * 31;
        String str = this.successUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.permissionId;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.ignoreOptionals);
    }

    @NotNull
    public String toString() {
        return "DocArg(type=" + this.type + ", lob=" + this.lob + ", successUrl=" + this.successUrl + ", permissionId=" + this.permissionId + ", ignoreOptionals=" + this.ignoreOptionals + ")";
    }

    public /* synthetic */ DocArg(x xVar, String str, String str2, String str3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(xVar, str, str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? true : z);
    }
}
