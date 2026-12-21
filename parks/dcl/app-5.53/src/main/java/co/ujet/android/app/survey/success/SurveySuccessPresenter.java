package co.ujet.android.app.survey.success;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/survey/success/SurveySuccessPresenter;", "Lco/ujet/android/app/survey/success/SurveySuccessContract$Presenter;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class SurveySuccessPresenter implements SurveySuccessContract.Presenter {
    public final SurveySuccessContract.View a;

    public SurveySuccessPresenter(SurveySuccessContract.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
    }
}
