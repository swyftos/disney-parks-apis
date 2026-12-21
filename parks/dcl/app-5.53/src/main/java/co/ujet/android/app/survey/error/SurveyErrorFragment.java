package co.ujet.android.app.survey.error;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.app.FragmentHelper;
import co.ujet.android.app.common.BaseFragment;
import co.ujet.android.app.survey.SurveyListener;
import co.ujet.android.app.survey.rating.SurveyFragment;
import co.ujet.android.app.survey.success.SurveySuccessFragment;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.survey.usecase.SendSurvey;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.model.Communication;
import co.ujet.android.extensions.FragmentExtensionsKt;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/app/survey/error/SurveyErrorFragment;", "Lco/ujet/android/app/common/BaseFragment;", "Lco/ujet/android/app/survey/error/SurveyErrorContract$View;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class SurveyErrorFragment extends BaseFragment implements SurveyErrorContract.View {
    public static final /* synthetic */ int k = 0;
    public SurveyErrorPresenter e;
    public SurveyErrorType f = SurveyErrorType.NONE;
    public TextView g;
    public SurveyListener h;
    public FancyButton i;
    public FancyButton j;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/app/survey/error/SurveyErrorFragment$Companion;", "", "", "ARGS_ERROR_TYPE", "Ljava/lang/String;", "TAG", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Keep
    public SurveyErrorFragment() {
    }

    @Override // co.ujet.android.app.survey.error.SurveyErrorContract.View
    public final void a() {
        SurveyListener surveyListener = this.h;
        if (surveyListener != null) {
            surveyListener.K1();
        }
    }

    public final void b(View view) {
        view.post(new Runnable() { // from class: co.ujet.android.app.survey.error.SurveyErrorFragment$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SurveyErrorFragment.a(this.f$0);
            }
        });
    }

    @Override // co.ujet.android.app.survey.error.SurveyErrorContract.View
    public final void e(boolean z) {
        TextView textView;
        if (!z && (textView = this.g) != null) {
            AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
            FragmentActivity activity = getActivity();
            Object systemService = activity != null ? activity.getSystemService("accessibility") : null;
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            accessibilityUtil.setupInitialFocus((AccessibilityManager) systemService, textView);
        }
        FancyButton fancyButton = this.i;
        if (fancyButton != null) {
            fancyButton.setEnabled(!z);
        }
        FancyButton fancyButton2 = this.i;
        if (fancyButton2 != null) {
            fancyButton2.setIndicatorVisible(z);
        }
    }

    @Override // co.ujet.android.app.survey.error.SurveyErrorContract.View
    public final void f(String str) {
        if (isAdded()) {
            SurveySuccessFragment surveySuccessFragment = new SurveySuccessFragment();
            Bundle bundle = new Bundle();
            bundle.putString("extra_message", str);
            surveySuccessFragment.setArguments(bundle);
            FragmentHelper.b(this, surveySuccessFragment, "SurveySuccessFragment");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.app.common.BaseFragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        try {
            this.h = (SurveyListener) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context + " should implement SurveyListener");
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002b  */
    @Override // co.ujet.android.app.common.BaseFragment
    public final void onCreate(Bundle bundle) {
        SurveyErrorType surveyErrorTypeValueOf;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        Context applicationContext = activity != null ? activity.getApplicationContext() : null;
        if (applicationContext == null) {
            return;
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("survey_error_type");
            if (string != null) {
                Intrinsics.checkNotNullExpressionValue(string, "it");
                surveyErrorTypeValueOf = SurveyErrorType.valueOf(string);
                if (surveyErrorTypeValueOf == null) {
                    surveyErrorTypeValueOf = SurveyErrorType.NONE;
                }
            } else {
                surveyErrorTypeValueOf = SurveyErrorType.NONE;
            }
            this.f = surveyErrorTypeValueOf;
        }
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        LocalRepository localRepository = LocalRepository.getInstance(applicationContext, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        UseCaseHandler useCaseHandlerD = Injection.d();
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        this.e = new SurveyErrorPresenter(this, localRepository, useCaseHandlerD, new SendSurvey(Injection.l(applicationContext)), this.f);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.ujet_fragment_survey_error, viewGroup, false);
        viewInflate.setBackgroundColor(p0().getPrimaryBackgroundColor());
        TextView textView = (TextView) viewInflate.findViewById(R.id.title);
        UjetStyle ujetStyleP0 = p0();
        Intrinsics.checkNotNullExpressionValue(textView, "this");
        UjetViewStyler.overrideTypeface(ujetStyleP0, textView);
        UjetViewStyler.stylePrimaryText(p0(), textView);
        this.g = textView;
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.description);
        UjetStyle ujetStyleP1 = p0();
        Intrinsics.checkNotNullExpressionValue(textView2, "this");
        UjetViewStyler.overrideTypeface(ujetStyleP1, textView2);
        UjetViewStyler.styleSecondaryText(p0(), textView2);
        FancyButton fancyButton = (FancyButton) viewInflate.findViewById(R.id.ujet_survey_skip);
        UjetStyle ujetStyleP2 = p0();
        Intrinsics.checkNotNullExpressionValue(fancyButton, "this");
        UjetViewStyler.styleInvertedButton(ujetStyleP2, fancyButton);
        fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.survey.error.SurveyErrorFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SurveyErrorFragment.a(this.f$0, view);
            }
        });
        this.j = fancyButton;
        FancyButton fancyButton2 = (FancyButton) viewInflate.findViewById(R.id.ujet_survey_resend);
        UjetStyle ujetStyleP3 = p0();
        Intrinsics.checkNotNullExpressionValue(fancyButton2, "this");
        UjetViewStyler.stylePrimaryButton(ujetStyleP3, fancyButton2);
        fancyButton2.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.survey.error.SurveyErrorFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SurveyErrorFragment.b(this.f$0, view);
            }
        });
        this.i = fancyButton2;
        FragmentExtensionsKt.a(this, R.menu.ujet_menu_exit, new Function1<MenuItem, Unit>() { // from class: co.ujet.android.app.survey.error.SurveyErrorFragment.onCreateView.5
            public final Object invoke(Object obj) {
                MenuItem menuItem = (MenuItem) obj;
                Intrinsics.checkNotNullParameter(menuItem, "menuItem");
                SurveyErrorFragment surveyErrorFragment = SurveyErrorFragment.this;
                String strValueOf = String.valueOf(menuItem.getTitle());
                int i = SurveyErrorFragment.k;
                surveyErrorFragment.K(strValueOf);
                return Unit.INSTANCE;
            }
        }, new Function1<Integer, Boolean>() { // from class: co.ujet.android.app.survey.error.SurveyErrorFragment.onCreateView.6
            public final Object invoke(Object obj) {
                boolean z;
                if (((Number) obj).intValue() == R.id.ujet_menu_item_exit) {
                    SurveyErrorPresenter surveyErrorPresenter = SurveyErrorFragment.this.e;
                    if (surveyErrorPresenter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("presenter");
                        surveyErrorPresenter = null;
                    }
                    surveyErrorPresenter.b.getRateRepository().a();
                    surveyErrorPresenter.a.a();
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
        b(viewInflate);
        return viewInflate;
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onDestroy() {
        this.h = null;
        this.i = null;
        this.j = null;
        this.g = null;
        super.onDestroy();
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onResume() {
        super.onResume();
        SurveyErrorPresenter surveyErrorPresenter = this.e;
        if (surveyErrorPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            surveyErrorPresenter = null;
        }
        surveyErrorPresenter.a();
    }

    public static final void a(final SurveyErrorFragment surveyErrorFragment) {
        Intrinsics.checkNotNullParameter(surveyErrorFragment, "this$0");
        FragmentActivity activity = surveyErrorFragment.getActivity();
        Toolbar toolbar = activity != null ? (Toolbar) activity.findViewById(R.id.toolbar) : null;
        if (toolbar == null) {
            return;
        }
        AccessibilityUtil.setupKeyboardAccessibility$default(AccessibilityUtil.INSTANCE, BaseFragment.a(toolbar, R.id.ujet_menu_item_exit), null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.app.survey.error.SurveyErrorFragment$handleKeyboardAccessibility$1$1
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                FancyButton fancyButton = this.a.j;
                if (fancyButton != null) {
                    fancyButton.requestFocus();
                }
                return Boolean.TRUE;
            }
        }, null, null, null, null, 246, null);
    }

    public static final void b(SurveyErrorFragment surveyErrorFragment, View view) {
        Intrinsics.checkNotNullParameter(surveyErrorFragment, "this$0");
        final SurveyErrorPresenter surveyErrorPresenter = surveyErrorFragment.e;
        if (surveyErrorPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            surveyErrorPresenter = null;
        }
        int iOrdinal = surveyErrorPresenter.e.ordinal();
        if (iOrdinal == 1) {
            surveyErrorPresenter.a.b();
            return;
        }
        if (iOrdinal != 2) {
            surveyErrorPresenter.b.getRateRepository().a();
            surveyErrorPresenter.a.a();
            return;
        }
        surveyErrorPresenter.a.e(true);
        Communication communicationC = surveyErrorPresenter.b.getRateRepository().c();
        if (communicationC == null) {
            return;
        }
        UseCaseHandler useCaseHandler = surveyErrorPresenter.c;
        SendSurvey sendSurvey = surveyErrorPresenter.d;
        String a = communicationC.getA();
        int id = communicationC.getId();
        Map map = surveyErrorPresenter.f;
        Intrinsics.checkNotNull(map, "null cannot be cast to non-null type java.util.HashMap<kotlin.Int, kotlin.String>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.Int, kotlin.String> }");
        useCaseHandler.a(sendSurvey, new SendSurvey.RequestValues(a, id, (HashMap) map), new UseCase.UseCaseCallback<SendSurvey.ResponseValue>() { // from class: co.ujet.android.app.survey.error.SurveyErrorPresenter$sendSurveyResponse$1
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                surveyErrorPresenter.b.getRateRepository().a();
                SurveyErrorPresenter surveyErrorPresenter2 = surveyErrorPresenter;
                surveyErrorPresenter2.a.f(surveyErrorPresenter2.g);
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
                surveyErrorPresenter.a.e(false);
            }
        });
    }

    public static final void a(SurveyErrorFragment surveyErrorFragment, View view) {
        Intrinsics.checkNotNullParameter(surveyErrorFragment, "this$0");
        SurveyErrorPresenter surveyErrorPresenter = surveyErrorFragment.e;
        if (surveyErrorPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            surveyErrorPresenter = null;
        }
        surveyErrorPresenter.b.getRateRepository().a();
        surveyErrorPresenter.a.a();
    }

    @Override // co.ujet.android.app.survey.error.SurveyErrorContract.View
    public final void b() {
        if (isAdded()) {
            FragmentHelper.b(this, new SurveyFragment(), "SurveyFragment");
        }
    }
}
