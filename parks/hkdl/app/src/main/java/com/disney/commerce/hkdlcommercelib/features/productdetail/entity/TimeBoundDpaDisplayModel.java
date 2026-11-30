package com.disney.commerce.hkdlcommercelib.features.productdetail.entity;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/TimeBoundDpaDisplayModel;", C4Constants.LogDomain.DEFAULT, "title", C4Constants.LogDomain.DEFAULT, "content", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getContent", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class TimeBoundDpaDisplayModel {
    public static final int $stable = 0;
    private final String content;
    private final String title;

    public TimeBoundDpaDisplayModel(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "content");
        this.title = str;
        this.content = str2;
    }

    public static /* synthetic */ TimeBoundDpaDisplayModel copy$default(TimeBoundDpaDisplayModel timeBoundDpaDisplayModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = timeBoundDpaDisplayModel.title;
        }
        if ((i & 2) != 0) {
            str2 = timeBoundDpaDisplayModel.content;
        }
        return timeBoundDpaDisplayModel.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    public final TimeBoundDpaDisplayModel copy(String title, String content) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        return new TimeBoundDpaDisplayModel(title, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeBoundDpaDisplayModel)) {
            return false;
        }
        TimeBoundDpaDisplayModel timeBoundDpaDisplayModel = (TimeBoundDpaDisplayModel) other;
        return Intrinsics.areEqual(this.title, timeBoundDpaDisplayModel.title) && Intrinsics.areEqual(this.content, timeBoundDpaDisplayModel.content);
    }

    public final String getContent() {
        return this.content;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (this.title.hashCode() * 31) + this.content.hashCode();
    }

    public String toString() {
        return "TimeBoundDpaDisplayModel(title=" + this.title + ", content=" + this.content + ")";
    }
}
