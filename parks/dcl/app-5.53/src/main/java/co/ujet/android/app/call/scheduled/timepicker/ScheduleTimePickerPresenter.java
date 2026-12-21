package co.ujet.android.app.call.scheduled.timepicker;

import android.content.Context;
import co.ujet.android.R;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.constant.HttpMethod;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.lib.a;
import co.ujet.android.api.lib.b;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.clean.domain.menu.usecase.GetSelectedMenuId;
import co.ujet.android.common.util.LocaleUtil;
import co.ujet.android.commons.util.MainLooper;
import co.ujet.android.commons.util.TimeUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.model.Communication;
import co.ujet.android.data.repository.RateRepository;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/call/scheduled/timepicker/ScheduleTimePickerPresenter;", "Lco/ujet/android/app/call/scheduled/timepicker/ScheduleTimePickerContract$Presenter;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ScheduleTimePickerPresenter implements ScheduleTimePickerContract.Presenter {
    public final Context a;
    public final UjetContext b;
    public final ApiManager c;
    public final LocalRepository d;
    public final ScheduleTimePickerContract.View e;
    public final UseCaseHandler f;
    public final GetSelectedMenuId g;
    public final ChooseLanguage h;
    public final String[] i;
    public final int j;
    public String[] k;
    public int l;
    public int m;
    public String n;

    public ScheduleTimePickerPresenter(Context context, UjetContext ujetContext, ApiManager apiManager, LocalRepository localRepository, ScheduleTimePickerContract.View view, UseCaseHandler useCaseHandler, GetSelectedMenuId getSelectedMenuId, ChooseLanguage chooseLanguage, String[] strArr, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ujetContext, "ujetContext");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(useCaseHandler, "useCaseHandler");
        Intrinsics.checkNotNullParameter(getSelectedMenuId, "getSelectedMenuId");
        Intrinsics.checkNotNullParameter(chooseLanguage, "chooseLanguage");
        Intrinsics.checkNotNullParameter(strArr, "cachedScheduleCallTimeSlots");
        this.a = context;
        this.b = ujetContext;
        this.c = apiManager;
        this.d = localRepository;
        this.e = view;
        this.f = useCaseHandler;
        this.g = getSelectedMenuId;
        this.h = chooseLanguage;
        this.i = strArr;
        this.j = i;
    }

    public static final String[] a(ScheduleTimePickerPresenter scheduleTimePickerPresenter, String[] strArr) {
        String strA;
        scheduleTimePickerPresenter.getClass();
        String[] strArr2 = new String[strArr.length];
        if (strArr.length == 0) {
            return new String[]{scheduleTimePickerPresenter.a.getString(R.string.ujet_schedule_time_no_available_time)};
        }
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            Date time = TimeUtil.INSTANCE.parseTime(strArr[i]);
            if (time == null) {
                break;
            }
            if (i == 0) {
                int iA = co.ujet.android.common.util.TimeUtil.a(new Date(), time);
                strA = co.ujet.android.common.util.TimeUtil.a(time, LocaleUtil.a(scheduleTimePickerPresenter.a));
                if (iA != 0) {
                    if (iA != 1) {
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        strA = a.a(new Object[]{b.a(new Object[]{Integer.valueOf(iA), scheduleTimePickerPresenter.a.getString(R.string.ujet_time_days)}, 2, Locale.US, "%d %s ", "format(...)"), strA}, 2, "%s%s", "format(...)");
                    } else {
                        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                        String string = scheduleTimePickerPresenter.a.getString(R.string.ujet_schedule_time_tomorrow);
                        Intrinsics.checkNotNullExpressionValue(string, "context.getString(string…t_schedule_time_tomorrow)");
                        strA = a.a(new Object[]{strA}, 1, string, "format(...)");
                    }
                }
            } else {
                strA = co.ujet.android.common.util.TimeUtil.a(time, LocaleUtil.a(scheduleTimePickerPresenter.a));
            }
            strArr2[i] = strA;
        }
        return strArr2;
    }

    public final void b() {
        RateRepository rateRepository = this.d.getRateRepository();
        if (rateRepository.a.getBoolean("co.ujet.android.rate.possible", false)) {
            Communication communicationC = rateRepository.c();
            if (communicationC != null ? Intrinsics.areEqual(communicationC.getSurveyEnabled(), Boolean.TRUE) : false) {
                rateRepository.c(false);
                rateRepository.d();
                this.e.b();
            } else if (rateRepository.b()) {
                this.e.j();
            }
        }
    }

    public final void c() {
        if (this.e.isActive()) {
            this.e.E();
        }
        this.f.b(this.g, new GetSelectedMenuId.RequestValues(this.b.c), new UseCase.UseCaseCallback<GetSelectedMenuId.ResponseValue>() { // from class: co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerPresenter$getCachedMenuId$1
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                GetSelectedMenuId.ResponseValue responseValue = (GetSelectedMenuId.ResponseValue) obj;
                Intrinsics.checkNotNullParameter(responseValue, "response");
                ScheduleTimePickerPresenter scheduleTimePickerPresenter = this.a;
                scheduleTimePickerPresenter.m = responseValue.a;
                scheduleTimePickerPresenter.a();
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
                if (this.a.e.isActive()) {
                    this.a.e.p();
                    this.a.e.e();
                }
            }
        });
        this.f.a(this.h, new ChooseLanguage.RequestValues(), new UseCase.UseCaseCallback<ChooseLanguage.ResponseValue>() { // from class: co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerPresenter$getPreferredLanguage$1
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                ChooseLanguage.ResponseValue responseValue = (ChooseLanguage.ResponseValue) obj;
                Intrinsics.checkNotNullParameter(responseValue, "response");
                ScheduleTimePickerPresenter scheduleTimePickerPresenter = this.a;
                String str = responseValue.a;
                Intrinsics.checkNotNullExpressionValue(str, "response.languageCode");
                scheduleTimePickerPresenter.n = str;
                scheduleTimePickerPresenter.a();
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
                if (this.a.e.isActive()) {
                    this.a.e.G0();
                }
            }
        });
    }

    public final void a() {
        String str = this.n;
        if (str == null) {
            return;
        }
        int i = this.m;
        if (i == 0) {
            if (this.e.isActive()) {
                this.e.G0();
                return;
            }
            return;
        }
        int i2 = this.j;
        if (i2 > 0) {
            this.l = i2;
            MainLooper.postDelayed(new Runnable() { // from class: co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerPresenter$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ScheduleTimePickerPresenter.a(this.f$0);
                }
            }, 200L);
            return;
        }
        String[] strArr = this.i;
        if (strArr.length == 0) {
            ApiManager apiManager = this.c;
            ApiCallback<String[]> apiCallback = new ApiCallback<String[]>() { // from class: co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerPresenter$getTimeSlots$1
                @Override // co.ujet.android.api.lib.ApiCallback
                public final void a(HttpRequest httpRequest, Throwable th) {
                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                    Intrinsics.checkNotNullParameter(th, "throwable");
                    if (this.a.e.isActive()) {
                        this.a.e.G0();
                    }
                }

                @Override // co.ujet.android.api.lib.ApiCallback
                public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                    Intrinsics.checkNotNullParameter(apiResponse, "response");
                    ScheduleTimePickerPresenter scheduleTimePickerPresenter = this.a;
                    String[] strArr2 = (String[]) apiResponse.c;
                    scheduleTimePickerPresenter.k = strArr2;
                    if (strArr2 == null) {
                        if (scheduleTimePickerPresenter.e.isActive()) {
                            this.a.e.G0();
                            return;
                        }
                        return;
                    }
                    String[] strArrA = ScheduleTimePickerPresenter.a(scheduleTimePickerPresenter, strArr2);
                    if (this.a.e.isActive()) {
                        ScheduleTimePickerPresenter scheduleTimePickerPresenter2 = this.a;
                        scheduleTimePickerPresenter2.e.a(strArrA, scheduleTimePickerPresenter2.l);
                        ScheduleTimePickerPresenter scheduleTimePickerPresenter3 = this.a;
                        String[] strArr3 = scheduleTimePickerPresenter3.k;
                        if ((strArr3 != null ? strArr3.length : 0) > 0) {
                            scheduleTimePickerPresenter3.e.V();
                        }
                    }
                }
            };
            apiManager.getClass();
            Intrinsics.checkNotNullParameter(str, "language");
            Intrinsics.checkNotNullParameter(apiCallback, "callback");
            apiManager.c.a(new HttpRequest.Builder(apiManager.d, "menus/{menuId}/time_slots", HttpMethod.Get).a("menuId", Integer.valueOf(i)).b("lang", str).a(), String[].class, apiCallback);
            return;
        }
        this.e.a(strArr, this.l);
        this.e.V();
    }

    public static final void a(ScheduleTimePickerPresenter scheduleTimePickerPresenter) {
        Intrinsics.checkNotNullParameter(scheduleTimePickerPresenter, "this$0");
        scheduleTimePickerPresenter.e.a(scheduleTimePickerPresenter.i, scheduleTimePickerPresenter.l);
        scheduleTimePickerPresenter.e.V();
    }
}
