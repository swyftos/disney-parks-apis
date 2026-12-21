package co.ujet.android.app.survey.rating;

import co.ujet.android.app.survey.error.SurveyErrorType;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.survey.usecase.GetSurvey;
import co.ujet.android.clean.domain.survey.usecase.SendSurvey;
import co.ujet.android.clean.entity.survey.SurveyQuestion;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.model.Communication;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/app/survey/rating/SurveyPresenter;", "Lco/ujet/android/app/survey/rating/SurveyContract$Presenter;", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class SurveyPresenter implements SurveyContract.Presenter {
    public final SurveyContract.View a;
    public final LocalRepository b;
    public final UseCaseHandler c;
    public final GetSurvey d;
    public final SendSurvey e;
    public List f;
    public final HashMap g;
    public String h;
    public boolean i;
    public boolean j;
    public boolean k;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\t"}, d2 = {"Lco/ujet/android/app/survey/rating/SurveyPresenter$Companion;", "", "", "QUESTION_TYPE_CSAT", "Ljava/lang/String;", "QUESTION_TYPE_ENUMERATED_TEXT", "QUESTION_TYPE_FREE_FORM", "QUESTION_TYPE_NUMERIC_SCALE", "QUESTION_TYPE_STAR", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public SurveyPresenter(SurveyContract.View view, LocalRepository localRepository, UseCaseHandler useCaseHandler, GetSurvey getSurvey, SendSurvey sendSurvey) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(useCaseHandler, "useCaseHandler");
        Intrinsics.checkNotNullParameter(getSurvey, "getSurvey");
        Intrinsics.checkNotNullParameter(sendSurvey, "sendSurvey");
        this.a = view;
        this.b = localRepository;
        this.c = useCaseHandler;
        this.d = getSurvey;
        this.e = sendSurvey;
        this.g = new HashMap();
    }

    public final String a(int i) {
        return (String) this.g.get(Integer.valueOf(i));
    }

    public final void b() {
        if (this.k) {
            List list = this.f;
            if (list == null || list.isEmpty()) {
                return;
            }
            this.a.N(true ^ this.g.isEmpty());
            c();
            return;
        }
        this.a.C(true);
        this.a.N(false);
        this.k = true;
        Communication communicationC = this.b.getRateRepository().c();
        if (communicationC == null) {
            return;
        }
        this.c.b(this.d, new GetSurvey.RequestValues(communicationC.getA(), communicationC.getId()), new UseCase.UseCaseCallback<GetSurvey.ResponseValue>() { // from class: co.ujet.android.app.survey.rating.SurveyPresenter$requestSurveyData$1
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                GetSurvey.ResponseValue responseValue = (GetSurvey.ResponseValue) obj;
                Intrinsics.checkNotNullParameter(responseValue, "response");
                this.a.a.C(false);
                this.a.f = responseValue.a.getQuestions();
                this.a.h = responseValue.a.getSignOffText();
                List list2 = this.a.f;
                if (list2 != null && !list2.isEmpty()) {
                    this.a.c();
                    return;
                }
                SurveyPresenter surveyPresenter = this.a;
                surveyPresenter.b.getRateRepository().a();
                surveyPresenter.a.a();
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
                this.a.a.C(false);
                this.a.a.a(SurveyErrorType.RE_TRY_GET_SURVEY_DATA);
            }
        });
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void c() {
        String displayText;
        List<SurveyQuestion> list = this.f;
        if (list != null) {
            for (SurveyQuestion surveyQuestion : list) {
                if (surveyQuestion.getId() != null && (displayText = surveyQuestion.getDisplayText()) != null && displayText.length() != 0) {
                    String type = surveyQuestion.getType();
                    if (type != null) {
                        switch (type.hashCode()) {
                            case -480035963:
                                if (type.equals("free-form")) {
                                    this.a.g(surveyQuestion.getId().intValue(), surveyQuestion.getDisplayText());
                                }
                                break;
                            case 3062947:
                                if (type.equals("csat")) {
                                    this.i = true;
                                    this.a.b(surveyQuestion.getId().intValue(), surveyQuestion.getDisplayText());
                                }
                                break;
                            case 3540562:
                                if (type.equals("star")) {
                                    this.a.d(surveyQuestion.getId().intValue(), surveyQuestion.getDisplayText());
                                }
                                break;
                            case 109250890:
                                if (type.equals("scale")) {
                                    List validAnswers = surveyQuestion.getValidAnswers();
                                    if (validAnswers != null && (!validAnswers.isEmpty())) {
                                        this.a.a(surveyQuestion.getId().intValue(), surveyQuestion.getDisplayText(), surveyQuestion.getValidAnswers());
                                    }
                                }
                                break;
                            case 1524304455:
                                if (type.equals("enumeration")) {
                                    List validAnswers2 = surveyQuestion.getValidAnswers();
                                    if (validAnswers2 != null && (!validAnswers2.isEmpty())) {
                                        this.a.b(surveyQuestion.getId().intValue(), surveyQuestion.getDisplayText(), surveyQuestion.getValidAnswers());
                                    }
                                }
                                break;
                            default:
                                break;
                        }
                    }
                    this.b.getRateRepository().a();
                    this.a.a();
                }
            }
            this.a.L();
        }
    }

    public final void a(boolean z, int i, int i2) {
        boolean z2 = i > 0;
        if (z2) {
            a(i2, String.valueOf(i));
        } else {
            HashMap map = this.g;
            if (map.containsKey(Integer.valueOf(i2))) {
                map.remove(Integer.valueOf(i2));
            }
        }
        if (z) {
            this.j = z2;
            this.a.a(false, z2);
        }
    }

    public final void a() {
        Communication communicationC;
        if (this.i && !this.j) {
            this.a.a(true, false);
            return;
        }
        HashMap map = this.g;
        if (map == null || map.isEmpty() || (communicationC = this.b.getRateRepository().c()) == null) {
            return;
        }
        this.c.a(this.e, new SendSurvey.RequestValues(communicationC.getA(), communicationC.getId(), this.g), new SurveyPresenter$sendSurveyResponse$1(this, false));
    }

    public final void a(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "answerKey");
        if (str.length() > 0) {
            this.g.put(Integer.valueOf(i), str);
        } else {
            this.g.remove(Integer.valueOf(i));
        }
        this.a.N(!this.g.isEmpty());
    }
}
