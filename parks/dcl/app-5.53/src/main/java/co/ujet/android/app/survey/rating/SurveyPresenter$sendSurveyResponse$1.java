package co.ujet.android.app.survey.rating;

import co.ujet.android.api.request.SurveyRequest;
import co.ujet.android.app.survey.error.SurveyErrorType;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.survey.usecase.SendSurvey;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¨\u0006\u0003"}, d2 = {"co/ujet/android/app/survey/rating/SurveyPresenter$sendSurveyResponse$1", "Lco/ujet/android/clean/domain/UseCase$UseCaseCallback;", "Lco/ujet/android/clean/domain/survey/usecase/SendSurvey$ResponseValue;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class SurveyPresenter$sendSurveyResponse$1 implements UseCase.UseCaseCallback<SendSurvey.ResponseValue> {
    public final /* synthetic */ SurveyPresenter a;
    public final /* synthetic */ boolean b;

    public SurveyPresenter$sendSurveyResponse$1(SurveyPresenter surveyPresenter, boolean z) {
        this.a = surveyPresenter;
        this.b = z;
    }

    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
    public final void a(Object obj) {
        this.a.b.getRateRepository().a();
        if (this.b) {
            this.a.a.a();
        } else {
            SurveyPresenter surveyPresenter = this.a;
            surveyPresenter.a.f(surveyPresenter.h);
        }
    }

    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
    public final void onError() {
        this.a.b.getRateRepository().a(new SurveyRequest(this.a.g));
        this.a.b.getRateRepository().b(this.a.h);
        this.a.a.a(SurveyErrorType.RE_TRY_SEND_SURVEY_DATA);
    }
}
