package com.disney.id.android.core.deviceregistration;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Fingerprint.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0006J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\b\u001a\u0004\b\u0002\u0010\u0006\"\u0004\b\u0007\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/core/deviceregistration/Metadata;", "", "isTest", "", "<init>", "(Ljava/lang/Boolean;)V", "()Ljava/lang/Boolean;", "setTest", "Ljava/lang/Boolean;", "component1", "copy", "(Ljava/lang/Boolean;)Lcom/disney/id/android/core/deviceregistration/Metadata;", "equals", "other", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class Metadata {
    public static final int $stable = 8;
    private Boolean isTest;

    /* JADX WARN: Illegal instructions before constructor call */
    public Metadata() {
        Boolean bool = null;
        this(bool, 1, bool);
    }

    public static /* synthetic */ Metadata copy$default(Metadata metadata, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = metadata.isTest;
        }
        return metadata.copy(bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsTest() {
        return this.isTest;
    }

    public final Metadata copy(Boolean isTest) {
        return new Metadata(isTest);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Metadata) && Intrinsics.areEqual(this.isTest, ((Metadata) other).isTest);
    }

    public int hashCode() {
        Boolean bool = this.isTest;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public String toString() {
        return "Metadata(isTest=" + this.isTest + ")";
    }

    public Metadata(Boolean bool) {
        this.isTest = bool;
    }

    public /* synthetic */ Metadata(Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : bool);
    }

    public final Boolean isTest() {
        return this.isTest;
    }

    public final void setTest(Boolean bool) {
        this.isTest = bool;
    }
}
