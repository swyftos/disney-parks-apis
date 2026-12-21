package co.ujet.android.api.request;

import co.ujet.android.commons.libs.uson.SerializedName;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003R@\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00042\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0006@BX\u0087\u000e¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lco/ujet/android/api/request/SurveyRequest;", "", "<init>", "()V", "", "", "", "<set-?>", "answers", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class SurveyRequest {

    @SerializedName("answers")
    private Map<Integer, String> answers;

    public SurveyRequest() {
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Map getAnswers() {
        return this.answers;
    }

    public SurveyRequest(HashMap map) {
        this.answers = map;
    }
}
