package co.ujet.android.app.survey.error;

import co.ujet.android.api.request.SurveyRequest;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.survey.usecase.SendSurvey;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.repository.RateRepository;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/survey/error/SurveyErrorPresenter;", "Lco/ujet/android/app/survey/error/SurveyErrorContract$Presenter;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class SurveyErrorPresenter implements SurveyErrorContract.Presenter {
    public final SurveyErrorContract.View a;
    public final LocalRepository b;
    public final UseCaseHandler c;
    public final SendSurvey d;
    public final SurveyErrorType e;
    public Map f;
    public String g;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[SurveyErrorType.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public SurveyErrorPresenter(SurveyErrorContract.View view, LocalRepository localRepository, UseCaseHandler useCaseHandler, SendSurvey sendSurvey, SurveyErrorType surveyErrorType) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(useCaseHandler, "useCaseHandler");
        Intrinsics.checkNotNullParameter(sendSurvey, "sendSurvey");
        Intrinsics.checkNotNullParameter(surveyErrorType, "errorType");
        this.a = view;
        this.b = localRepository;
        this.c = useCaseHandler;
        this.d = sendSurvey;
        this.e = surveyErrorType;
    }

    public final void a() {
        RateRepository rateRepository = this.b.getRateRepository();
        SurveyRequest surveyRequest = (SurveyRequest) rateRepository.b.fromJson(rateRepository.a.getString("co.ujet.android.survey.answers", null), SurveyRequest.class);
        this.f = surveyRequest != null ? surveyRequest.getAnswers() : null;
        this.g = this.b.getRateRepository().a.getString("co.ujet.android.survey.sign_off_text", null);
    }
}
