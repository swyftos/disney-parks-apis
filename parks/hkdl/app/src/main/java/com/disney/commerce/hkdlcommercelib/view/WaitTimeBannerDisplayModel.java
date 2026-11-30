package com.disney.commerce.hkdlcommercelib.view;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/view/WaitTimeBannerDisplayModel;", C4Constants.LogDomain.DEFAULT, "messageLabel", C4Constants.LogDomain.DEFAULT, "waitTimeLabel", "imageRes", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getMessageLabel", "()Ljava/lang/String;", "getWaitTimeLabel", "getImageRes", "()I", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class WaitTimeBannerDisplayModel {
    public static final int $stable = 0;
    private final int imageRes;
    private final String messageLabel;
    private final String waitTimeLabel;

    public WaitTimeBannerDisplayModel(String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(str, "messageLabel");
        this.messageLabel = str;
        this.waitTimeLabel = str2;
        this.imageRes = i;
    }

    public static /* synthetic */ WaitTimeBannerDisplayModel copy$default(WaitTimeBannerDisplayModel waitTimeBannerDisplayModel, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = waitTimeBannerDisplayModel.messageLabel;
        }
        if ((i2 & 2) != 0) {
            str2 = waitTimeBannerDisplayModel.waitTimeLabel;
        }
        if ((i2 & 4) != 0) {
            i = waitTimeBannerDisplayModel.imageRes;
        }
        return waitTimeBannerDisplayModel.copy(str, str2, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessageLabel() {
        return this.messageLabel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWaitTimeLabel() {
        return this.waitTimeLabel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getImageRes() {
        return this.imageRes;
    }

    public final WaitTimeBannerDisplayModel copy(String messageLabel, String waitTimeLabel, int imageRes) {
        Intrinsics.checkNotNullParameter(messageLabel, "messageLabel");
        return new WaitTimeBannerDisplayModel(messageLabel, waitTimeLabel, imageRes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WaitTimeBannerDisplayModel)) {
            return false;
        }
        WaitTimeBannerDisplayModel waitTimeBannerDisplayModel = (WaitTimeBannerDisplayModel) other;
        return Intrinsics.areEqual(this.messageLabel, waitTimeBannerDisplayModel.messageLabel) && Intrinsics.areEqual(this.waitTimeLabel, waitTimeBannerDisplayModel.waitTimeLabel) && this.imageRes == waitTimeBannerDisplayModel.imageRes;
    }

    public final int getImageRes() {
        return this.imageRes;
    }

    public final String getMessageLabel() {
        return this.messageLabel;
    }

    public final String getWaitTimeLabel() {
        return this.waitTimeLabel;
    }

    public int hashCode() {
        int iHashCode = this.messageLabel.hashCode() * 31;
        String str = this.waitTimeLabel;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.imageRes);
    }

    public String toString() {
        return "WaitTimeBannerDisplayModel(messageLabel=" + this.messageLabel + ", waitTimeLabel=" + this.waitTimeLabel + ", imageRes=" + this.imageRes + ")";
    }

    public /* synthetic */ WaitTimeBannerDisplayModel(String str, String str2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? R.drawable.preparing_food_res : i);
    }
}
