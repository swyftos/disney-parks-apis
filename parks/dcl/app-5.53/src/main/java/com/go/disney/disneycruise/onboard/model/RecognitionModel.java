package com.go.disney.disneycruise.onboard.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecognitionModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/RecognitionModel;", "", "modelUrl", "", "modelChecksum", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getModelUrl", "()Ljava/lang/String;", "getModelChecksum", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class RecognitionModel {

    @SerializedName(OnBoardMetricsAnalyticsConstants.DOWNLOAD_MODEL_CHECKSUM)
    private final String modelChecksum;

    @SerializedName("model-URL")
    private final String modelUrl;

    public static /* synthetic */ RecognitionModel copy$default(RecognitionModel recognitionModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recognitionModel.modelUrl;
        }
        if ((i & 2) != 0) {
            str2 = recognitionModel.modelChecksum;
        }
        return recognitionModel.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModelUrl() {
        return this.modelUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModelChecksum() {
        return this.modelChecksum;
    }

    public final RecognitionModel copy(String modelUrl, String modelChecksum) {
        return new RecognitionModel(modelUrl, modelChecksum);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecognitionModel)) {
            return false;
        }
        RecognitionModel recognitionModel = (RecognitionModel) other;
        return Intrinsics.areEqual(this.modelUrl, recognitionModel.modelUrl) && Intrinsics.areEqual(this.modelChecksum, recognitionModel.modelChecksum);
    }

    public int hashCode() {
        String str = this.modelUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.modelChecksum;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "RecognitionModel(modelUrl=" + this.modelUrl + ", modelChecksum=" + this.modelChecksum + ")";
    }

    public RecognitionModel(String str, String str2) {
        this.modelUrl = str;
        this.modelChecksum = str2;
    }

    public final String getModelUrl() {
        return this.modelUrl;
    }

    public final String getModelChecksum() {
        return this.modelChecksum;
    }
}
