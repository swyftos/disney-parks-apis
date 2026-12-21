package co.ujet.android.clean.domain.survey.usecase;

import co.ujet.android.clean.data.survey.SurveyRepositoryImpl;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.survey.SurveyRepository;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lco/ujet/android/clean/domain/survey/usecase/SendSurvey;", "Lco/ujet/android/clean/domain/UseCase;", "Lco/ujet/android/clean/domain/survey/usecase/SendSurvey$RequestValues;", "Lco/ujet/android/clean/domain/survey/usecase/SendSurvey$ResponseValue;", "RequestValues", "ResponseValue", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class SendSurvey extends UseCase<RequestValues, ResponseValue> {
    public final SurveyRepository c;
    public final SendSurvey$callback$1 d;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/clean/domain/survey/usecase/SendSurvey$RequestValues;", "Lco/ujet/android/clean/domain/UseCase$RequestValues;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class RequestValues implements UseCase.RequestValues {
        public final String a;
        public final int b;
        public final HashMap c;

        public RequestValues(String str, int i, HashMap map) {
            Intrinsics.checkNotNullParameter(str, "communicationType");
            Intrinsics.checkNotNullParameter(map, "answers");
            this.a = str;
            this.b = i;
            this.c = map;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/clean/domain/survey/usecase/SendSurvey$ResponseValue;", "Lco/ujet/android/clean/domain/UseCase$ResponseValue;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class ResponseValue implements UseCase.ResponseValue {
        public ResponseValue(String str) {
            Intrinsics.checkNotNullParameter(str, "data");
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [co.ujet.android.clean.domain.survey.usecase.SendSurvey$callback$1] */
    public SendSurvey(SurveyRepositoryImpl surveyRepositoryImpl) {
        Intrinsics.checkNotNullParameter(surveyRepositoryImpl, "surveyRepository");
        this.c = surveyRepositoryImpl;
        this.d = new LoadDataCallback<String>() { // from class: co.ujet.android.clean.domain.survey.usecase.SendSurvey$callback$1
            @Override // co.ujet.android.clean.domain.LoadDataCallback
            public final void a(Object obj) {
                String str = (String) obj;
                Intrinsics.checkNotNullParameter(str, "data");
                this.a.b.a(new SendSurvey.ResponseValue(str));
            }

            @Override // co.ujet.android.clean.domain.LoadDataCallback
            public final void a() {
                this.a.b.onError();
            }
        };
    }

    @Override // co.ujet.android.clean.domain.UseCase
    public final void a(UseCase.RequestValues requestValues) {
        RequestValues requestValues2 = (RequestValues) requestValues;
        Intrinsics.checkNotNullParameter(requestValues2, "values");
        this.c.a(requestValues2.a, requestValues2.b, requestValues2.c, this.d);
    }
}
