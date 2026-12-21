package co.ujet.android.clean.data;

import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.request.SurveyRequest;
import co.ujet.android.clean.data.survey.SurveyRepositoryImpl$getSurveyDataCallback$1;
import co.ujet.android.clean.data.survey.SurveyRepositoryImpl$sendSurveyResponseCallback$1;
import co.ujet.android.clean.entity.deflectedevent.DeflectedEventRequest;
import co.ujet.android.commons.domain.MediaFile;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/clean/data/ApiClient;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public interface ApiClient {
    void a(ApiCallback apiCallback);

    void a(DeflectedEventRequest deflectedEventRequest, ApiCallback apiCallback);

    void a(String str, int i, ApiCallback apiCallback);

    void a(String str, int i, SurveyRequest surveyRequest, SurveyRepositoryImpl$sendSurveyResponseCallback$1 surveyRepositoryImpl$sendSurveyResponseCallback$1);

    void a(String str, int i, SurveyRepositoryImpl$getSurveyDataCallback$1 surveyRepositoryImpl$getSurveyDataCallback$1);

    void a(String str, int i, String str2, String str3, Map map, ApiCallback apiCallback);

    void a(String str, ApiCallback apiCallback);

    void a(String str, String str2, ApiCallback apiCallback);

    void a(HashMap map, MediaFile[] mediaFileArr, String str, ApiCallback apiCallback);
}
