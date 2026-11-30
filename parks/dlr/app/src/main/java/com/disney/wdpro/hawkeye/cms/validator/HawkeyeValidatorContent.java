package com.disney.wdpro.hawkeye.cms.validator;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.hawkeye.cms.validator.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/cms/validator/a;", StringUtils.EMPTY, StringUtils.EMPTY, "bandNotClaimable", "generalError", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeValidatorContent {

    @NotNull
    private final String bandNotClaimable;

    @NotNull
    private final String generalError;

    public HawkeyeValidatorContent(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "bandNotClaimable");
        Intrinsics.checkNotNullParameter(str2, "generalError");
        this.bandNotClaimable = str;
        this.generalError = str2;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBandNotClaimable() {
        return this.bandNotClaimable;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getGeneralError() {
        return this.generalError;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeValidatorContent)) {
            return false;
        }
        HawkeyeValidatorContent hawkeyeValidatorContent = (HawkeyeValidatorContent) other;
        return Intrinsics.areEqual(this.bandNotClaimable, hawkeyeValidatorContent.bandNotClaimable) && Intrinsics.areEqual(this.generalError, hawkeyeValidatorContent.generalError);
    }

    public int hashCode() {
        return (this.bandNotClaimable.hashCode() * 31) + this.generalError.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeValidatorContent(bandNotClaimable=" + this.bandNotClaimable + ", generalError=" + this.generalError + ")";
    }
}
