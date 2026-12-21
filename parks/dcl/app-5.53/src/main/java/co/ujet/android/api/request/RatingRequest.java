package co.ujet.android.api.request;

import co.ujet.android.commons.libs.uson.SerializedName;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lco/ujet/android/api/request/RatingRequest;", "", "<init>", "()V", "", "rating", "Ljava/lang/Integer;", "", "feedback", "Ljava/lang/String;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class RatingRequest {

    @SerializedName("feedback")
    private String feedback;

    @SerializedName("rating")
    private Integer rating;

    public RatingRequest() {
    }

    public RatingRequest(Integer num, String str) {
        this.rating = num;
        this.feedback = str;
    }
}
