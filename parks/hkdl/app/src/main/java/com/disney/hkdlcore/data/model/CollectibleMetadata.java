package com.disney.hkdlcore.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/hkdlcore/data/model/CollectibleMetadata;", C4Constants.LogDomain.DEFAULT, "storybook", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;)V", "getStorybook", "()Ljava/lang/String;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class CollectibleMetadata {
    public static final int $stable = 0;
    private final String storybook;

    public CollectibleMetadata(String str) {
        this.storybook = str;
    }

    public static /* synthetic */ CollectibleMetadata copy$default(CollectibleMetadata collectibleMetadata, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = collectibleMetadata.storybook;
        }
        return collectibleMetadata.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStorybook() {
        return this.storybook;
    }

    public final CollectibleMetadata copy(String storybook) {
        return new CollectibleMetadata(storybook);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CollectibleMetadata) && Intrinsics.areEqual(this.storybook, ((CollectibleMetadata) other).storybook);
    }

    public final String getStorybook() {
        return this.storybook;
    }

    public int hashCode() {
        String str = this.storybook;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "CollectibleMetadata(storybook=" + this.storybook + ")";
    }
}
