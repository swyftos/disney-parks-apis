package com.disney.wdpro.mmdp.data.dynamic_data.cms;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation;
import com.disney.wdpro.mmdp.data.model.common.MmdpAnimationRepeatMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentVideoOrLottieModel;", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation;", "videoMp4", "", "lottieJson", "repeatMode", "Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationRepeatMode;", "accessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationRepeatMode;Ljava/lang/String;)V", "getVideoMp4", "()Ljava/lang/String;", "getLottieJson", "getRepeatMode", "()Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationRepeatMode;", "getAccessibility", "isValid", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpDocumentVideoOrLottieModel implements MmdpDocumentValidation {

    @Nullable
    private final String accessibility;

    @Nullable
    private final String lottieJson;

    @Nullable
    private final MmdpAnimationRepeatMode repeatMode;

    @Nullable
    private final String videoMp4;

    public MmdpDocumentVideoOrLottieModel(@Nullable String str, @Nullable String str2, @Nullable MmdpAnimationRepeatMode mmdpAnimationRepeatMode, @Nullable String str3) {
        this.videoMp4 = str;
        this.lottieJson = str2;
        this.repeatMode = mmdpAnimationRepeatMode;
        this.accessibility = str3;
    }

    public static /* synthetic */ MmdpDocumentVideoOrLottieModel copy$default(MmdpDocumentVideoOrLottieModel mmdpDocumentVideoOrLottieModel, String str, String str2, MmdpAnimationRepeatMode mmdpAnimationRepeatMode, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mmdpDocumentVideoOrLottieModel.videoMp4;
        }
        if ((i & 2) != 0) {
            str2 = mmdpDocumentVideoOrLottieModel.lottieJson;
        }
        if ((i & 4) != 0) {
            mmdpAnimationRepeatMode = mmdpDocumentVideoOrLottieModel.repeatMode;
        }
        if ((i & 8) != 0) {
            str3 = mmdpDocumentVideoOrLottieModel.accessibility;
        }
        return mmdpDocumentVideoOrLottieModel.copy(str, str2, mmdpAnimationRepeatMode, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVideoMp4() {
        return this.videoMp4;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLottieJson() {
        return this.lottieJson;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MmdpAnimationRepeatMode getRepeatMode() {
        return this.repeatMode;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final MmdpDocumentVideoOrLottieModel copy(@Nullable String videoMp4, @Nullable String lottieJson, @Nullable MmdpAnimationRepeatMode repeatMode, @Nullable String accessibility) {
        return new MmdpDocumentVideoOrLottieModel(videoMp4, lottieJson, repeatMode, accessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpDocumentVideoOrLottieModel)) {
            return false;
        }
        MmdpDocumentVideoOrLottieModel mmdpDocumentVideoOrLottieModel = (MmdpDocumentVideoOrLottieModel) other;
        return Intrinsics.areEqual(this.videoMp4, mmdpDocumentVideoOrLottieModel.videoMp4) && Intrinsics.areEqual(this.lottieJson, mmdpDocumentVideoOrLottieModel.lottieJson) && this.repeatMode == mmdpDocumentVideoOrLottieModel.repeatMode && Intrinsics.areEqual(this.accessibility, mmdpDocumentVideoOrLottieModel.accessibility);
    }

    @Nullable
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    public final String getLottieJson() {
        return this.lottieJson;
    }

    @Nullable
    public final MmdpAnimationRepeatMode getRepeatMode() {
        return this.repeatMode;
    }

    @Nullable
    public final String getVideoMp4() {
        return this.videoMp4;
    }

    public int hashCode() {
        String str = this.videoMp4;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.lottieJson;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        MmdpAnimationRepeatMode mmdpAnimationRepeatMode = this.repeatMode;
        int iHashCode3 = (iHashCode2 + (mmdpAnimationRepeatMode == null ? 0 : mmdpAnimationRepeatMode.hashCode())) * 31;
        String str3 = this.accessibility;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation
    @NotNull
    public MmdpDocumentValidation.ValidationResult isValid() {
        String str = this.videoMp4;
        if (str == null || str.length() == 0) {
            return new MmdpDocumentValidation.ValidationResult.Failed("videoMp4");
        }
        String str2 = this.lottieJson;
        if (str2 == null || str2.length() == 0) {
            return new MmdpDocumentValidation.ValidationResult.Failed("lottieJson");
        }
        return this.repeatMode != null ? new MmdpDocumentValidation.ValidationResult.Failed("repeatMode") : MmdpDocumentValidation.ValidationResult.Successful.INSTANCE;
    }

    @NotNull
    public String toString() {
        return "MmdpDocumentVideoOrLottieModel(videoMp4=" + this.videoMp4 + ", lottieJson=" + this.lottieJson + ", repeatMode=" + this.repeatMode + ", accessibility=" + this.accessibility + ")";
    }
}
