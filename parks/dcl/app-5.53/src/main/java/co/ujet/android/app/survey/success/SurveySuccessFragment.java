package co.ujet.android.app.survey.success;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.app.common.BaseFragment;
import co.ujet.android.app.survey.SurveyListener;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.commons.util.ResizeTextAccessibilityUtil;
import co.ujet.android.extensions.FragmentExtensionsKt;
import co.ujet.android.libs.materialcamera.util.Degrees;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.DesignUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/app/survey/success/SurveySuccessFragment;", "Lco/ujet/android/app/common/BaseFragment;", "Lco/ujet/android/app/survey/success/SurveySuccessContract$View;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSurveySuccessFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SurveySuccessFragment.kt\nco/ujet/android/app/survey/success/SurveySuccessFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,139:1\n329#2,4:140\n329#2,4:144\n*S KotlinDebug\n*F\n+ 1 SurveySuccessFragment.kt\nco/ujet/android/app/survey/success/SurveySuccessFragment\n*L\n59#1:140,4\n67#1:144,4\n*E\n"})
public final class SurveySuccessFragment extends BaseFragment implements SurveySuccessContract.View {
    public static final /* synthetic */ int i = 0;
    public SurveySuccessPresenter e;
    public String f;
    public FancyButton g;
    public SurveyListener h;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/app/survey/success/SurveySuccessFragment$Companion;", "", "", "EXTRA_MESSAGE", "Ljava/lang/String;", "TAG", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Keep
    public SurveySuccessFragment() {
    }

    @Override // co.ujet.android.app.survey.success.SurveySuccessContract.View
    public final void a() {
        SurveyListener surveyListener = this.h;
        if (surveyListener != null) {
            surveyListener.L0();
        }
    }

    public final void b(View view) {
        view.post(new Runnable() { // from class: co.ujet.android.app.survey.success.SurveySuccessFragment$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SurveySuccessFragment.a(this.f$0);
            }
        });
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

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f = arguments != null ? arguments.getString("extra_message") : null;
        this.e = new SurveySuccessPresenter(this);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        DesignUtil designUtil;
        Context context;
        int i2;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.ujet_fragment_survey_success, viewGroup, false);
        viewInflate.setBackgroundColor(p0().getPrimaryBackgroundColor());
        TextView textView = (TextView) viewInflate.findViewById(R.id.message);
        UjetStyle ujetStyleP0 = p0();
        Intrinsics.checkNotNullExpressionValue(textView, "this");
        UjetViewStyler.styleSecondaryText(ujetStyleP0, textView);
        String string = this.f;
        if (string == null) {
            string = getString(R.string.ujet_survey_sign_off_text);
        }
        textView.setText(string);
        FancyButton fancyButton = (FancyButton) viewInflate.findViewById(R.id.exit_button);
        UjetStyle ujetStyleP1 = p0();
        Intrinsics.checkNotNullExpressionValue(fancyButton, "this");
        UjetViewStyler.stylePrimaryButton(ujetStyleP1, fancyButton);
        ResizeTextAccessibilityUtil resizeTextAccessibilityUtil = ResizeTextAccessibilityUtil.INSTANCE;
        Context context2 = viewInflate.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "view.context");
        if (resizeTextAccessibilityUtil.isLargeTextAccessibilityEnabled(context2) && Degrees.a(Degrees.a(fancyButton.getContext()))) {
            ViewGroup.LayoutParams layoutParams = fancyButton.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            DesignUtil designUtil2 = DesignUtil.INSTANCE;
            Context context3 = fancyButton.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "context");
            marginLayoutParams.bottomMargin = designUtil2.getDimensionPixelSize(context3, co.ujet.android.ui.R.dimen.ujet_survey_thank_you_screen_button_bottom_margin);
            fancyButton.setLayoutParams(marginLayoutParams);
        }
        fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.survey.success.SurveySuccessFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SurveySuccessFragment.a(this.f$0, view);
            }
        });
        this.g = fancyButton;
        if (Degrees.a(Degrees.a(getContext()))) {
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.ujet_survey_thank_you_icon);
            Intrinsics.checkNotNullExpressionValue(imageView, "onCreateView$lambda$5");
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            if (layoutParams2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.topMargin = 0;
            imageView.setLayoutParams(marginLayoutParams2);
            ConstraintLayout constraintLayoutFindViewById = viewInflate.findViewById(R.id.main_container);
            Context context4 = constraintLayoutFindViewById.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "context");
            if (resizeTextAccessibilityUtil.isLargeTextAccessibilityEnabled(context4)) {
                designUtil = DesignUtil.INSTANCE;
                context = constraintLayoutFindViewById.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                i2 = co.ujet.android.ui.R.dimen.ujet_survey_thank_you_screen_top_padding_large_text;
            } else {
                designUtil = DesignUtil.INSTANCE;
                context = constraintLayoutFindViewById.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                i2 = co.ujet.android.ui.R.dimen.ujet_survey_thank_you_screen_top_padding;
            }
            constraintLayoutFindViewById.setPadding(0, designUtil.getDimensionPixelSize(context, i2), 0, 0);
        }
        FragmentExtensionsKt.a(this, R.menu.ujet_menu_exit, new Function1<MenuItem, Unit>() { // from class: co.ujet.android.app.survey.success.SurveySuccessFragment.onCreateView.5
            public final Object invoke(Object obj) {
                MenuItem menuItem = (MenuItem) obj;
                Intrinsics.checkNotNullParameter(menuItem, "menuItem");
                SurveySuccessFragment surveySuccessFragment = SurveySuccessFragment.this;
                String strValueOf = String.valueOf(menuItem.getTitle());
                int i3 = SurveySuccessFragment.i;
                surveySuccessFragment.K(strValueOf);
                return Unit.INSTANCE;
            }
        }, new Function1<Integer, Boolean>() { // from class: co.ujet.android.app.survey.success.SurveySuccessFragment.onCreateView.6
            public final Object invoke(Object obj) {
                boolean z;
                if (((Number) obj).intValue() == R.id.ujet_menu_item_exit) {
                    SurveySuccessPresenter surveySuccessPresenter = SurveySuccessFragment.this.e;
                    if (surveySuccessPresenter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("presenter");
                        surveySuccessPresenter = null;
                    }
                    surveySuccessPresenter.a.a();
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
        this.g = null;
        super.onDestroy();
    }

    public static final void a(final SurveySuccessFragment surveySuccessFragment) {
        Intrinsics.checkNotNullParameter(surveySuccessFragment, "this$0");
        FragmentActivity activity = surveySuccessFragment.getActivity();
        Toolbar toolbar = activity != null ? (Toolbar) activity.findViewById(R.id.toolbar) : null;
        if (toolbar == null) {
            return;
        }
        final ActionMenuItemView actionMenuItemViewA = BaseFragment.a(toolbar, R.id.ujet_menu_item_exit);
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        AccessibilityUtil.setupKeyboardAccessibility$default(accessibilityUtil, actionMenuItemViewA, null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.app.survey.success.SurveySuccessFragment$handleKeyboardAccessibility$1$1
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                FancyButton fancyButton = this.a.g;
                if (fancyButton != null) {
                    fancyButton.requestFocus();
                }
                return Boolean.TRUE;
            }
        }, null, new Function1<View, Boolean>() { // from class: co.ujet.android.app.survey.success.SurveySuccessFragment$handleKeyboardAccessibility$1$2
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                SurveySuccessPresenter surveySuccessPresenter = this.a.e;
                if (surveySuccessPresenter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("presenter");
                    surveySuccessPresenter = null;
                }
                surveySuccessPresenter.a.a();
                return Boolean.TRUE;
            }
        }, null, null, 214, null);
        AccessibilityUtil.setupKeyboardAccessibility$default(accessibilityUtil, surveySuccessFragment.g, null, null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.app.survey.success.SurveySuccessFragment$handleKeyboardAccessibility$1$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                View view = actionMenuItemViewA;
                if (view != null) {
                    view.requestFocus();
                }
                return Boolean.TRUE;
            }
        }, null, null, null, 238, null);
    }

    public static final void a(SurveySuccessFragment surveySuccessFragment, View view) {
        Intrinsics.checkNotNullParameter(surveySuccessFragment, "this$0");
        SurveySuccessPresenter surveySuccessPresenter = surveySuccessFragment.e;
        if (surveySuccessPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            surveySuccessPresenter = null;
        }
        surveySuccessPresenter.a.a();
    }
}
