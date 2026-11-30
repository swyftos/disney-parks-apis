package com.disney.hkdlcore.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/hkdlcore/data/model/OnePlatformImportantDetail;", C4Constants.LogDomain.DEFAULT, "titleKey", C4Constants.LogDomain.DEFAULT, "descriptionKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitleKey", "()Ljava/lang/String;", "getDescriptionKey", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OnePlatformImportantDetail {
    public static final int $stable = 0;
    private final String descriptionKey;
    private final String titleKey;

    public OnePlatformImportantDetail(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "titleKey");
        Intrinsics.checkNotNullParameter(str2, "descriptionKey");
        this.titleKey = str;
        this.descriptionKey = str2;
    }

    public static /* synthetic */ OnePlatformImportantDetail copy$default(OnePlatformImportantDetail onePlatformImportantDetail, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = onePlatformImportantDetail.titleKey;
        }
        if ((i & 2) != 0) {
            str2 = onePlatformImportantDetail.descriptionKey;
        }
        return onePlatformImportantDetail.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitleKey() {
        return this.titleKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescriptionKey() {
        return this.descriptionKey;
    }

    public final OnePlatformImportantDetail copy(String titleKey, String descriptionKey) {
        Intrinsics.checkNotNullParameter(titleKey, "titleKey");
        Intrinsics.checkNotNullParameter(descriptionKey, "descriptionKey");
        return new OnePlatformImportantDetail(titleKey, descriptionKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnePlatformImportantDetail)) {
            return false;
        }
        OnePlatformImportantDetail onePlatformImportantDetail = (OnePlatformImportantDetail) other;
        return Intrinsics.areEqual(this.titleKey, onePlatformImportantDetail.titleKey) && Intrinsics.areEqual(this.descriptionKey, onePlatformImportantDetail.descriptionKey);
    }

    public final String getDescriptionKey() {
        return this.descriptionKey;
    }

    public final String getTitleKey() {
        return this.titleKey;
    }

    public int hashCode() {
        return (this.titleKey.hashCode() * 31) + this.descriptionKey.hashCode();
    }

    public String toString() {
        return "OnePlatformImportantDetail(titleKey=" + this.titleKey + ", descriptionKey=" + this.descriptionKey + ")";
    }
}
