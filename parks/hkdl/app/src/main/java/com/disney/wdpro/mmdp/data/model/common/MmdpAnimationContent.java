package com.disney.wdpro.mmdp.data.model.common;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationContent;", "", "url", "", "type", "Lcom/disney/wdpro/mmdp/data/model/common/LottieVideoType;", "repeatMode", "Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationRepeatMode;", "contentDescription", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/model/common/LottieVideoType;Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationRepeatMode;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getType", "()Lcom/disney/wdpro/mmdp/data/model/common/LottieVideoType;", "getRepeatMode", "()Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationRepeatMode;", "getContentDescription", "component1", "component2", "component3", "component4", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpAnimationContent {
    private final String contentDescription;
    private final MmdpAnimationRepeatMode repeatMode;
    private final LottieVideoType type;
    private final String url;

    public MmdpAnimationContent(String str, LottieVideoType lottieVideoType, MmdpAnimationRepeatMode mmdpAnimationRepeatMode, String str2) {
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(lottieVideoType, "type");
        Intrinsics.checkNotNullParameter(mmdpAnimationRepeatMode, "repeatMode");
        Intrinsics.checkNotNullParameter(str2, "contentDescription");
        this.url = str;
        this.type = lottieVideoType;
        this.repeatMode = mmdpAnimationRepeatMode;
        this.contentDescription = str2;
    }

    public static /* synthetic */ MmdpAnimationContent copy$default(MmdpAnimationContent mmdpAnimationContent, String str, LottieVideoType lottieVideoType, MmdpAnimationRepeatMode mmdpAnimationRepeatMode, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mmdpAnimationContent.url;
        }
        if ((i & 2) != 0) {
            lottieVideoType = mmdpAnimationContent.type;
        }
        if ((i & 4) != 0) {
            mmdpAnimationRepeatMode = mmdpAnimationContent.repeatMode;
        }
        if ((i & 8) != 0) {
            str2 = mmdpAnimationContent.contentDescription;
        }
        return mmdpAnimationContent.copy(str, lottieVideoType, mmdpAnimationRepeatMode, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LottieVideoType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MmdpAnimationRepeatMode getRepeatMode() {
        return this.repeatMode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final MmdpAnimationContent copy(String url, LottieVideoType type, MmdpAnimationRepeatMode repeatMode, String contentDescription) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(repeatMode, "repeatMode");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        return new MmdpAnimationContent(url, type, repeatMode, contentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpAnimationContent)) {
            return false;
        }
        MmdpAnimationContent mmdpAnimationContent = (MmdpAnimationContent) other;
        return Intrinsics.areEqual(this.url, mmdpAnimationContent.url) && this.type == mmdpAnimationContent.type && this.repeatMode == mmdpAnimationContent.repeatMode && Intrinsics.areEqual(this.contentDescription, mmdpAnimationContent.contentDescription);
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final MmdpAnimationRepeatMode getRepeatMode() {
        return this.repeatMode;
    }

    public final LottieVideoType getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((((this.url.hashCode() * 31) + this.type.hashCode()) * 31) + this.repeatMode.hashCode()) * 31) + this.contentDescription.hashCode();
    }

    public String toString() {
        return "MmdpAnimationContent(url=" + this.url + ", type=" + this.type + ", repeatMode=" + this.repeatMode + ", contentDescription=" + this.contentDescription + ")";
    }
}
