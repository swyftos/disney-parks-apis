package co.ujet.android.app.survey.rating;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewGroupKt;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.api.lib.b;
import co.ujet.android.app.FragmentHelper;
import co.ujet.android.app.common.BaseFragment;
import co.ujet.android.app.survey.SurveyListener;
import co.ujet.android.app.survey.error.SurveyErrorFragment;
import co.ujet.android.app.survey.error.SurveyErrorType;
import co.ujet.android.app.survey.success.SurveySuccessFragment;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.survey.usecase.GetSurvey;
import co.ujet.android.clean.domain.survey.usecase.SendSurvey;
import co.ujet.android.clean.entity.survey.ValidAnswer;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.model.Communication;
import co.ujet.android.extensions.FragmentExtensionsKt;
import co.ujet.android.internal.Injection;
import co.ujet.android.libs.flowLayout.FlowLayout;
import co.ujet.android.libs.materialcamera.util.Degrees;
import co.ujet.android.modulemanager.EntryPointFactory;
import co.ujet.android.modulemanager.entrypoints.configuration.Configuration;
import co.ujet.android.ui.R;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.DesignUtil;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.sequences.Sequence;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lco/ujet/android/app/survey/rating/SurveyFragment;", "Lco/ujet/android/app/common/BaseFragment;", "Lco/ujet/android/app/survey/rating/SurveyContract$View;", "<init>", "()V", "Companion", "CustomArrayAdapter", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SuppressLint({"StringFormatMatches"})
@SourceDebugExtension({"SMAP\nSurveyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SurveyFragment.kt\nco/ujet/android/app/survey/rating/SurveyFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 7 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,974:1\n260#2:975\n260#2:1006\n260#2:1020\n62#3,4:976\n62#3,4:980\n1611#4,9:984\n1863#4:993\n1864#4:995\n1620#4:996\n1872#4,3:997\n1872#4,3:1000\n1#5:994\n1#5:1017\n1328#6,3:1003\n136#7,9:1007\n216#7:1016\n217#7:1018\n145#7:1019\n*S KotlinDebug\n*F\n+ 1 SurveyFragment.kt\nco/ujet/android/app/survey/rating/SurveyFragment\n*L\n198#1:975\n438#1:1006\n873#1:1020\n239#1:976,4\n243#1:980,4\n574#1:984,9\n574#1:993\n574#1:995\n574#1:996\n588#1:997,3\n702#1:1000,3\n574#1:994\n867#1:1017\n222#1:1003,3\n867#1:1007,9\n867#1:1016\n867#1:1018\n867#1:1019\n*E\n"})
public final class SurveyFragment extends BaseFragment implements SurveyContract.View {
    public static final /* synthetic */ int s = 0;
    public AccessibilityManager e;
    public int f;
    public SurveyPresenter g;
    public CustomArrayAdapter h;
    public RelativeLayout i;
    public FancyButton j;
    public ActionMenuItemView k;
    public int l = Integer.MIN_VALUE;
    public final HashMap m = new HashMap();
    public final HashMap n = new HashMap();
    public String o = "";
    public RatingBar p;
    public TextView q;
    public SurveyListener r;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\t"}, d2 = {"Lco/ujet/android/app/survey/rating/SurveyFragment$Companion;", "", "", "FREE_FORM_TEXT_MAX_COUNT", "Ljava/lang/String;", "", "FREE_FORM_TEXT_MAX_COUNT_INT", "I", "TAG", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lco/ujet/android/app/survey/rating/SurveyFragment$CustomArrayAdapter;", "Landroid/widget/ArrayAdapter;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class CustomArrayAdapter extends ArrayAdapter<String> {
        public final Function1 a;
        public MaterialButton b;
        public final UjetStyle c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CustomArrayAdapter(FragmentActivity fragmentActivity, ArrayList arrayList, Function1 function1) {
            super((Context) fragmentActivity, 0, (List) arrayList);
            Intrinsics.checkNotNullParameter(fragmentActivity, "context");
            Intrinsics.checkNotNullParameter(arrayList, "surveyDataList");
            Intrinsics.checkNotNullParameter(function1, "onItemClicked");
            this.a = function1;
            Intrinsics.checkNotNullParameter(fragmentActivity, "context");
            this.c = UjetStyle.INSTANCE.getInstance(fragmentActivity, (Configuration) EntryPointFactory.INSTANCE.provideEntryPoint(Configuration.class));
        }

        public static final void a(CustomArrayAdapter customArrayAdapter, MaterialButton materialButton, int i, View view) {
            Intrinsics.checkNotNullParameter(customArrayAdapter, "this$0");
            Intrinsics.checkNotNullParameter(materialButton, "$this_apply");
            MaterialButton materialButton2 = customArrayAdapter.b;
            if (materialButton2 != null) {
                materialButton2.setBackgroundColor(0);
            }
            MaterialButton materialButton3 = customArrayAdapter.b;
            if (materialButton3 != null) {
                materialButton3.setTextColor(customArrayAdapter.c.getColorPrimary());
            }
            MaterialButton materialButton4 = customArrayAdapter.b;
            if (materialButton4 != null) {
                materialButton4.setContentDescription(null);
                AccessibilityUtil.updateAccessibilityAction$default(AccessibilityUtil.INSTANCE, materialButton4, false, null, 4, null);
            }
            materialButton.setBackgroundColor(customArrayAdapter.c.getColorPrimary());
            materialButton.setTextColor(ContextCompat.getColor(materialButton.getContext(), R.color.ujet_white));
            customArrayAdapter.b = materialButton;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = materialButton.getContext().getString(co.ujet.android.R.string.ujet_numerical_enumerated_select_text_talkback);
            Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…ted_select_text_talkback)");
            String str = String.format(string, Arrays.copyOf(new Object[]{materialButton.getText()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            materialButton.setContentDescription(str);
            AccessibilityUtil.updateAccessibilityAction$default(AccessibilityUtil.INSTANCE, materialButton, true, null, 4, null);
            customArrayAdapter.a.invoke(Integer.valueOf(i));
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public final View getView(final int i, View view, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            if (view == null) {
                view = LayoutInflater.from(getContext()).inflate(co.ujet.android.R.layout.ujet_survey_numeric_scale_list_item, viewGroup, false);
            }
            final MaterialButton materialButtonFindViewById = view.findViewById(co.ujet.android.R.id.numeric_scale_answer);
            if (materialButtonFindViewById != null) {
                materialButtonFindViewById.setText(String.valueOf(getItem(i)));
                materialButtonFindViewById.setTextColor(this.c.getColorPrimary());
                materialButtonFindViewById.setStrokeColor(ColorStateList.valueOf(this.c.getSurveyOutlineColor()));
                materialButtonFindViewById.setStrokeWidth(materialButtonFindViewById.getResources().getDimensionPixelSize(R.dimen.ujet_survey_outline_stroke));
                materialButtonFindViewById.setVisibility(0);
                materialButtonFindViewById.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.survey.rating.SurveyFragment$CustomArrayAdapter$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        SurveyFragment.CustomArrayAdapter.a(this.f$0, materialButtonFindViewById, i, view2);
                    }
                });
            }
            Intrinsics.checkNotNullExpressionValue(view, "view");
            return view;
        }
    }

    @Keep
    public SurveyFragment() {
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    public static final void c(SurveyFragment surveyFragment) {
        Sequence children;
        View childAt;
        View view;
        SurveyFragment surveyFragment2 = surveyFragment;
        Intrinsics.checkNotNullParameter(surveyFragment2, "this$0");
        RelativeLayout relativeLayout = surveyFragment2.i;
        if (relativeLayout == null || (children = ViewGroupKt.getChildren(relativeLayout)) == null) {
            return;
        }
        int i = 0;
        for (Object obj : children) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            View view2 = (View) obj;
            String str = (String) surveyFragment2.n.get(Integer.valueOf(view2.getId()));
            if (Intrinsics.areEqual(str, "free-form")) {
                ViewGroup viewGroup = view2 instanceof ViewGroup ? (ViewGroup) view2 : null;
                if (viewGroup != null) {
                    childAt = viewGroup.getChildAt(0);
                    view = childAt;
                } else {
                    view = null;
                }
            } else {
                ViewGroup viewGroup2 = view2 instanceof ViewGroup ? (ViewGroup) view2 : null;
                if (viewGroup2 != null) {
                    childAt = viewGroup2.getChildAt(1);
                    view = childAt;
                } else {
                    view = null;
                }
            }
            if (Intrinsics.areEqual(str, "enumeration")) {
                FlowLayout flowLayout = view instanceof FlowLayout ? (FlowLayout) view : null;
                if (flowLayout != null) {
                    int childCount = flowLayout.getChildCount();
                    int i3 = 0;
                    while (i3 < childCount) {
                        a(surveyFragment2, flowLayout.getChildAt(i3), i, false, true, 0, i3, null, (FlowLayout) view, 84);
                        i3++;
                        surveyFragment2 = surveyFragment;
                    }
                }
            } else if (Intrinsics.areEqual(str, "scale")) {
                GridView gridView = view instanceof GridView ? (GridView) view : null;
                if (gridView != null) {
                    int i4 = 0;
                    for (int childCount2 = gridView.getChildCount(); i4 < childCount2; childCount2 = childCount2) {
                        View childAt2 = gridView.getChildAt(i4);
                        RelativeLayout relativeLayout2 = childAt2 instanceof RelativeLayout ? (RelativeLayout) childAt2 : null;
                        View childAt3 = relativeLayout2 != null ? relativeLayout2.getChildAt(0) : null;
                        MaterialButton materialButton = childAt3 instanceof MaterialButton ? (MaterialButton) childAt3 : null;
                        if (materialButton != null) {
                            a(surveyFragment, materialButton, i, true, false, i4, 0, (GridView) view, null, 168);
                        }
                        i4++;
                    }
                }
            } else if (view != null) {
                a(surveyFragment, view, i, false, false, 0, 0, null, null, 252);
            }
            surveyFragment2 = surveyFragment;
            i = i2;
        }
    }

    @Override // co.ujet.android.app.survey.rating.SurveyContract.View
    public final void C(boolean z) {
        FancyButton fancyButton;
        if (isAdded() && (fancyButton = this.j) != null) {
            fancyButton.setIndicatorVisible(z);
        }
    }

    @Override // co.ujet.android.app.survey.rating.SurveyContract.View
    public final void L() {
        View view = getView();
        if (view != null) {
            view.post(new Runnable() { // from class: co.ujet.android.app.survey.rating.SurveyFragment$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    SurveyFragment.b(this.f$0);
                }
            });
        }
    }

    @Override // co.ujet.android.app.survey.rating.SurveyContract.View
    public final void N(boolean z) {
        FancyButton fancyButton;
        if (isAdded() && (fancyButton = this.j) != null) {
            fancyButton.setEnabled(z);
        }
    }

    @Override // co.ujet.android.app.survey.rating.SurveyContract.View
    public final void b(final int i, final String str) {
        Intrinsics.checkNotNullParameter(str, "displayText");
        if (isAdded()) {
            this.o = str;
            SurveyPresenter surveyPresenter = null;
            View viewInflate = LayoutInflater.from(getContext()).inflate(co.ujet.android.R.layout.ujet_csat_rating_layout, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(co.ujet.android.R.id.rating_title);
            UjetViewStyler ujetViewStyler = UjetViewStyler.INSTANCE;
            UjetStyle ujetStyleP0 = p0();
            Intrinsics.checkNotNullExpressionValue(textView, "this");
            ujetViewStyler.styleSurveyTitleText(ujetStyleP0, textView);
            textView.setVisibility(0);
            String string = getString(co.ujet.android.R.string.ujet_survey_required_text);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_survey_required_text)");
            textView.setText(g(str, string));
            AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
            accessibilityUtil.overrideContentDescription(textView, str + " " + getString(co.ujet.android.R.string.ujet_survey_required_text));
            this.q = (TextView) viewInflate.findViewById(co.ujet.android.R.id.required_view);
            final RatingBar ratingBar = (RatingBar) viewInflate.findViewById(co.ujet.android.R.id.rating_bar);
            ratingBar.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() { // from class: co.ujet.android.app.survey.rating.SurveyFragment$$ExternalSyntheticLambda0
                @Override // android.widget.RatingBar.OnRatingBarChangeListener
                public final void onRatingChanged(RatingBar ratingBar2, float f, boolean z) {
                    SurveyFragment.a(this.f$0, i, str, ratingBar, ratingBar2, f, z);
                }
            });
            SurveyPresenter surveyPresenter2 = this.g;
            if (surveyPresenter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
            } else {
                surveyPresenter = surveyPresenter2;
            }
            String strA = surveyPresenter.a(i);
            ratingBar.setRating(strA != null ? Float.parseFloat(strA) : 0.0f);
            ratingBar.setStateDescription("");
            Intrinsics.checkNotNullExpressionValue(ratingBar, "this");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Locale locale = Locale.getDefault();
            String string2 = getString(co.ujet.android.R.string.ujet_survey_rating_text_for_talkback);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.ujet_…rating_text_for_talkback)");
            accessibilityUtil.overrideContentDescription(ratingBar, str + " " + b.a(new Object[]{Integer.valueOf((int) ratingBar.getRating()), Integer.valueOf(ratingBar.getNumStars())}, 2, locale, string2, "format(...)") + " " + getString(co.ujet.android.R.string.ujet_survey_required_text));
            this.p = ratingBar;
            Drawable progressDrawable = ratingBar.getProgressDrawable();
            Intrinsics.checkNotNull(progressDrawable, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
            LayerDrawable layerDrawable = (LayerDrawable) progressDrawable;
            Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
            int surveyStarColor = p0().getSurveyStarColor();
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawableFindDrawableByLayerId.setColorFilter(surveyStarColor, mode);
            layerDrawable.findDrawableByLayerId(android.R.id.progress).setColorFilter(p0().getColorPrimary(), mode);
            layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress).setColorFilter(p0().getColorPrimary(), mode);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.ujet_survey_top_margin);
            int i2 = this.l;
            if (i2 != Integer.MIN_VALUE) {
                layoutParams.addRule(3, i2);
            }
            int iGenerateViewId = View.generateViewId();
            this.l = iGenerateViewId;
            viewInflate.setId(iGenerateViewId);
            this.n.put(Integer.valueOf(this.l), "csat");
            RelativeLayout relativeLayout = this.i;
            if (relativeLayout != null) {
                relativeLayout.addView(viewInflate, layoutParams);
            }
        }
    }

    @Override // co.ujet.android.app.survey.rating.SurveyContract.View
    public final void d(final int i, final String str) {
        Intrinsics.checkNotNullParameter(str, "displayText");
        if (isAdded()) {
            SurveyPresenter surveyPresenter = null;
            View viewInflate = LayoutInflater.from(getContext()).inflate(co.ujet.android.R.layout.ujet_survey_rating_view_layout, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(co.ujet.android.R.id.rating_title);
            UjetViewStyler ujetViewStyler = UjetViewStyler.INSTANCE;
            UjetStyle ujetStyleP0 = p0();
            Intrinsics.checkNotNullExpressionValue(textView, "this");
            ujetViewStyler.styleSurveyTitleText(ujetStyleP0, textView);
            textView.setVisibility(0);
            String string = getString(co.ujet.android.R.string.ujet_common_optional);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_common_optional)");
            textView.setText(g(str, string));
            AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
            accessibilityUtil.overrideContentDescription(textView, str + " " + getString(co.ujet.android.R.string.ujet_common_optional));
            final RatingBar ratingBar = (RatingBar) viewInflate.findViewById(co.ujet.android.R.id.rating_bar);
            ratingBar.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() { // from class: co.ujet.android.app.survey.rating.SurveyFragment$$ExternalSyntheticLambda2
                @Override // android.widget.RatingBar.OnRatingBarChangeListener
                public final void onRatingChanged(RatingBar ratingBar2, float f, boolean z) {
                    SurveyFragment.a(this.f$0, i, ratingBar, str, ratingBar2, f, z);
                }
            });
            SurveyPresenter surveyPresenter2 = this.g;
            if (surveyPresenter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
            } else {
                surveyPresenter = surveyPresenter2;
            }
            String strA = surveyPresenter.a(i);
            ratingBar.setRating(strA != null ? Float.parseFloat(strA) : 0.0f);
            ratingBar.setStateDescription("");
            Intrinsics.checkNotNullExpressionValue(ratingBar, "this");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Locale locale = Locale.getDefault();
            String string2 = getString(co.ujet.android.R.string.ujet_survey_rating_text_for_talkback);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.ujet_…rating_text_for_talkback)");
            accessibilityUtil.overrideContentDescription(ratingBar, str + " " + b.a(new Object[]{Integer.valueOf((int) ratingBar.getRating()), Integer.valueOf(ratingBar.getNumStars())}, 2, locale, string2, "format(...)") + " " + getString(co.ujet.android.R.string.ujet_common_optional));
            Drawable progressDrawable = ratingBar.getProgressDrawable();
            Intrinsics.checkNotNull(progressDrawable, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
            LayerDrawable layerDrawable = (LayerDrawable) progressDrawable;
            Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
            int surveyStarColor = p0().getSurveyStarColor();
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawableFindDrawableByLayerId.setColorFilter(surveyStarColor, mode);
            layerDrawable.findDrawableByLayerId(android.R.id.progress).setColorFilter(p0().getColorPrimary(), mode);
            layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress).setColorFilter(p0().getColorPrimary(), mode);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.ujet_survey_top_margin);
            int i2 = this.l;
            if (i2 != Integer.MIN_VALUE) {
                layoutParams.addRule(3, i2);
            }
            int iGenerateViewId = View.generateViewId();
            this.l = iGenerateViewId;
            viewInflate.setId(iGenerateViewId);
            this.n.put(Integer.valueOf(this.l), "star");
            RelativeLayout relativeLayout = this.i;
            if (relativeLayout != null) {
                relativeLayout.addView(viewInflate, layoutParams);
            }
        }
    }

    @Override // co.ujet.android.app.survey.rating.SurveyContract.View
    public final void f(String str) {
        if (isAdded()) {
            CustomArrayAdapter customArrayAdapter = this.h;
            if (customArrayAdapter != null) {
                customArrayAdapter.b = null;
            }
            if (customArrayAdapter != null) {
                customArrayAdapter.clear();
            }
            this.h = null;
            this.m.clear();
            this.j = null;
            RelativeLayout relativeLayout = this.i;
            if (relativeLayout != null) {
                relativeLayout.removeAllViews();
            }
            this.i = null;
            this.p = null;
            this.q = null;
            this.r = null;
            SurveySuccessFragment surveySuccessFragment = new SurveySuccessFragment();
            Bundle bundle = new Bundle();
            bundle.putString("extra_message", str);
            surveySuccessFragment.setArguments(bundle);
            FragmentHelper.b(this, surveySuccessFragment, "SurveySuccessFragment");
        }
    }

    @Override // co.ujet.android.app.survey.rating.SurveyContract.View
    public final void g(final int i, final String str) {
        Intrinsics.checkNotNullParameter(str, "displayText");
        if (isAdded()) {
            SurveyPresenter surveyPresenter = null;
            final View viewInflate = LayoutInflater.from(getContext()).inflate(co.ujet.android.R.layout.ujet_survey_free_form_layout, (ViewGroup) null);
            HashMap map = this.m;
            Integer numValueOf = Integer.valueOf(i);
            View viewFindViewById = viewInflate.findViewById(co.ujet.android.R.id.free_form_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "freeFormLayout.findViewById(R.id.free_form_text)");
            map.put(numValueOf, viewFindViewById);
            TextView textView = (TextView) viewInflate.findViewById(co.ujet.android.R.id.free_form_text_count);
            if (textView != null) {
                textView.setTextColor(p0().getTextTertiaryColor());
            }
            EditText editText = (EditText) viewInflate.findViewById(co.ujet.android.R.id.free_form_text);
            if (editText != null) {
                SurveyPresenter surveyPresenter2 = this.g;
                if (surveyPresenter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("presenter");
                } else {
                    surveyPresenter = surveyPresenter2;
                }
                String strA = surveyPresenter.a(i);
                if (strA == null) {
                    strA = "";
                }
                editText.setText(strA);
                int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.ujet_survey_outline_stroke);
                float buttonRadius = p0().getButtonRadius();
                editText.setBackground(DesignUtil.getStateListDrawable(DesignUtil.createRoundedRectangleDrawable(p0().getPrimaryBackgroundColor(), p0().getSurveyOutlineColor(), dimensionPixelSize, buttonRadius), DesignUtil.createRoundedRectangleDrawable(p0().getSurveyFreeFormBackgroundColor(), p0().getSurveyOutlineColor(), dimensionPixelSize, buttonRadius)));
                editText.setTextColor(p0().getTextSecondaryColor());
                editText.setHint(str + " (" + getString(co.ujet.android.R.string.ujet_common_optional) + ")");
                editText.setHintTextColor(p0().getTextTertiaryColor());
                editText.addTextChangedListener(new TextWatcher() { // from class: co.ujet.android.app.survey.rating.SurveyFragment$addFreeFormView$2$1
                    @Override // android.text.TextWatcher
                    public final void afterTextChanged(Editable editable) {
                        Intrinsics.checkNotNullParameter(editable, "editable");
                        SurveyPresenter surveyPresenter3 = this.a.g;
                        if (surveyPresenter3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("presenter");
                            surveyPresenter3 = null;
                        }
                        surveyPresenter3.a(i, editable.toString());
                        if (editable.length() != 0) {
                            AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
                            View viewFindViewById2 = viewInflate.findViewById(co.ujet.android.R.id.free_form_text);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "freeFormLayout.findViewById(R.id.free_form_text)");
                            accessibilityUtil.overrideContentDescription(viewFindViewById2, String.valueOf(editable));
                            return;
                        }
                        AccessibilityUtil accessibilityUtil2 = AccessibilityUtil.INSTANCE;
                        View viewFindViewById3 = viewInflate.findViewById(co.ujet.android.R.id.free_form_text);
                        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "freeFormLayout.findViewById(R.id.free_form_text)");
                        accessibilityUtil2.overrideContentDescription(viewFindViewById3, str + " " + this.a.getString(co.ujet.android.R.string.ujet_common_optional));
                    }

                    @Override // android.text.TextWatcher
                    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
                        this.a.f = charSequence.length();
                    }

                    @Override // android.text.TextWatcher
                    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
                        SurveyPresenter surveyPresenter3 = this.a.g;
                        AccessibilityManager accessibilityManager = null;
                        if (surveyPresenter3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("presenter");
                            surveyPresenter3 = null;
                        }
                        String string = charSequence.toString();
                        View viewFindViewById2 = viewInflate.findViewById(co.ujet.android.R.id.free_form_text_count);
                        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "freeFormLayout.findViewB….id.free_form_text_count)");
                        TextView textView2 = (TextView) viewFindViewById2;
                        surveyPresenter3.getClass();
                        Intrinsics.checkNotNullParameter(string, MessagingConstants.ContentCard.UIKeys.TEXT);
                        Intrinsics.checkNotNullParameter(textView2, "textView");
                        surveyPresenter3.a.a(string.length(), textView2);
                        if (this.a.f == 10000 && charSequence.length() == 10000) {
                            AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
                            AccessibilityManager accessibilityManager2 = this.a.e;
                            if (accessibilityManager2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("accessibilityManager");
                            } else {
                                accessibilityManager = accessibilityManager2;
                            }
                            String string2 = this.a.getString(co.ujet.android.R.string.ujet_survey_free_form_maximum_length_reached);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.ujet_…m_maximum_length_reached)");
                            accessibilityUtil.invokeTalkbackAnnouncementEvent(accessibilityManager, string2);
                        }
                    }
                });
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.ujet_survey_top_margin);
            int i2 = this.l;
            if (i2 != Integer.MIN_VALUE) {
                layoutParams.addRule(3, i2);
            }
            int iGenerateViewId = View.generateViewId();
            this.l = iGenerateViewId;
            viewInflate.setId(iGenerateViewId);
            this.n.put(Integer.valueOf(this.l), "free-form");
            RelativeLayout relativeLayout = this.i;
            if (relativeLayout != null) {
                relativeLayout.addView(viewInflate, layoutParams);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.app.common.BaseFragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        try {
            this.r = (SurveyListener) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context + " should implement SurveyListener");
        }
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        FragmentActivity activity = getActivity();
        Context applicationContext = activity != null ? activity.getApplicationContext() : null;
        if (applicationContext == null) {
            return;
        }
        FragmentActivity activity2 = getActivity();
        Object systemService = activity2 != null ? activity2.getSystemService("accessibility") : null;
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.e = (AccessibilityManager) systemService;
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        LocalRepository localRepository = LocalRepository.getInstance(applicationContext, co.ujet.android.internal.Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        UseCaseHandler useCaseHandlerD = Injection.d();
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        GetSurvey getSurvey = new GetSurvey(Injection.l(applicationContext));
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        this.g = new SurveyPresenter(this, localRepository, useCaseHandlerD, getSurvey, new SendSurvey(Injection.l(applicationContext)));
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(co.ujet.android.R.layout.ujet_fragment_survey_rating, viewGroup, false);
        viewInflate.setBackgroundColor(p0().getPrimaryBackgroundColor());
        this.i = (RelativeLayout) viewInflate.findViewById(co.ujet.android.R.id.main_layout);
        FancyButton fancyButton = (FancyButton) viewInflate.findViewById(co.ujet.android.R.id.submit_button_portrait);
        FancyButton fancyButton2 = null;
        if (fancyButton != null) {
            UjetViewStyler.stylePrimaryButton(p0(), fancyButton);
        } else {
            fancyButton = null;
        }
        this.j = fancyButton;
        if (Degrees.a(Degrees.a(getContext()))) {
            SurveyPresenter surveyPresenter = this.g;
            if (surveyPresenter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
                surveyPresenter = null;
            }
            List list = surveyPresenter.f;
            if ((list != null ? list.size() : 0) >= 2) {
                Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
                FancyButton fancyButton3 = this.j;
                if (fancyButton3 != null) {
                    fancyButton3.setVisibility(8);
                }
                FancyButton fancyButton4 = (FancyButton) viewInflate.findViewById(co.ujet.android.R.id.submit_button_landscape);
                if (fancyButton4 != null) {
                    UjetViewStyler.stylePrimaryButton(p0(), fancyButton4);
                    fancyButton4.setVisibility(0);
                    fancyButton4.setEnabled(false);
                    fancyButton2 = fancyButton4;
                }
                this.j = fancyButton2;
            }
        }
        v0();
        FragmentExtensionsKt.a(this, co.ujet.android.R.menu.ujet_menu_exit, new Function1<MenuItem, Unit>() { // from class: co.ujet.android.app.survey.rating.SurveyFragment.onCreateView.2
            public final Object invoke(Object obj) {
                MenuItem menuItem = (MenuItem) obj;
                Intrinsics.checkNotNullParameter(menuItem, "menuItem");
                SurveyFragment surveyFragment = SurveyFragment.this;
                String strValueOf = String.valueOf(menuItem.getTitle());
                int i = SurveyFragment.s;
                surveyFragment.K(strValueOf);
                return Unit.INSTANCE;
            }
        }, new Function1<Integer, Boolean>() { // from class: co.ujet.android.app.survey.rating.SurveyFragment.onCreateView.3
            public final Object invoke(Object obj) {
                boolean z = false;
                if (((Number) obj).intValue() == co.ujet.android.R.id.ujet_menu_item_exit) {
                    SurveyPresenter surveyPresenter2 = SurveyFragment.this.g;
                    if (surveyPresenter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("presenter");
                        surveyPresenter2 = null;
                    }
                    if (!surveyPresenter2.i || surveyPresenter2.j) {
                        Communication communicationC = surveyPresenter2.b.getRateRepository().c();
                        if (communicationC != null) {
                            surveyPresenter2.c.a(surveyPresenter2.e, new SendSurvey.RequestValues(communicationC.getA(), communicationC.getId(), surveyPresenter2.g), new SurveyPresenter$sendSurveyResponse$1(surveyPresenter2, true));
                        }
                    } else {
                        surveyPresenter2.a.a(true, false);
                    }
                    SurveyFragment.this.q0();
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
        return viewInflate;
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onDestroy() {
        CustomArrayAdapter customArrayAdapter = this.h;
        if (customArrayAdapter != null) {
            customArrayAdapter.b = null;
        }
        if (customArrayAdapter != null) {
            customArrayAdapter.clear();
        }
        this.h = null;
        this.m.clear();
        this.j = null;
        RelativeLayout relativeLayout = this.i;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
        this.i = null;
        this.p = null;
        this.q = null;
        this.r = null;
        super.onDestroy();
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onResume() {
        super.onResume();
        String string = getString(co.ujet.android.R.string.ujet_rating_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_rating_title)");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String upperCase = string.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        L(upperCase);
        SurveyPresenter surveyPresenter = this.g;
        if (surveyPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            surveyPresenter = null;
        }
        surveyPresenter.b();
    }

    public final void q0() {
        TextView textView = this.q;
        if (textView == null || textView.getVisibility() != 0) {
            return;
        }
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        AccessibilityManager accessibilityManager = this.e;
        if (accessibilityManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessibilityManager");
            accessibilityManager = null;
        }
        accessibilityUtil.invokeTalkbackAnnouncementEvent(accessibilityManager, getString(co.ujet.android.R.string.ujet_survey_required_text) + " " + this.o);
    }

    public final void v0() {
        CustomArrayAdapter customArrayAdapter = this.h;
        if (customArrayAdapter != null) {
            customArrayAdapter.b = null;
        }
        if (customArrayAdapter != null) {
            customArrayAdapter.clear();
        }
        this.h = null;
        RelativeLayout relativeLayout = this.i;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
        this.m.clear();
        FancyButton fancyButton = this.j;
        if (fancyButton != null) {
            fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.survey.rating.SurveyFragment$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SurveyFragment.a(this.f$0, view);
                }
            });
        }
    }

    public final void x0() {
        RelativeLayout relativeLayout = this.i;
        if (relativeLayout != null) {
            relativeLayout.post(new Runnable() { // from class: co.ujet.android.app.survey.rating.SurveyFragment$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    SurveyFragment.c(this.f$0);
                }
            });
        }
    }

    public static final void a(SurveyFragment surveyFragment, int i, String str, RatingBar ratingBar, RatingBar ratingBar2, float f, boolean z) {
        Intrinsics.checkNotNullParameter(surveyFragment, "this$0");
        Intrinsics.checkNotNullParameter(str, "$displayText");
        SurveyPresenter surveyPresenter = surveyFragment.g;
        AccessibilityManager accessibilityManager = null;
        if (surveyPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            surveyPresenter = null;
        }
        int i2 = (int) f;
        surveyPresenter.a(true, i2, i);
        if (i2 != 0) {
            AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
            AccessibilityManager accessibilityManager2 = surveyFragment.e;
            if (accessibilityManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("accessibilityManager");
                accessibilityManager2 = null;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Locale locale = Locale.getDefault();
            String string = surveyFragment.getString(co.ujet.android.R.string.ujet_survey_rating_text_for_talkback);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_…rating_text_for_talkback)");
            accessibilityUtil.invokeTalkbackAnnouncementEvent(accessibilityManager2, str + " " + b.a(new Object[]{Integer.valueOf(i2), Integer.valueOf(ratingBar.getNumStars())}, 2, locale, string, "format(...)"));
        }
        TextView textView = surveyFragment.q;
        if (textView == null || textView.getVisibility() != 0) {
            return;
        }
        AccessibilityUtil accessibilityUtil2 = AccessibilityUtil.INSTANCE;
        AccessibilityManager accessibilityManager3 = surveyFragment.e;
        if (accessibilityManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessibilityManager");
        } else {
            accessibilityManager = accessibilityManager3;
        }
        String string2 = surveyFragment.getString(co.ujet.android.R.string.ujet_survey_required_text);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.ujet_survey_required_text)");
        accessibilityUtil2.invokeTalkbackAnnouncementEvent(accessibilityManager, string2);
    }

    public final SpannableString g(String str, String str2) {
        String str3 = str + " (" + str2 + ")";
        SpannableString spannableString = new SpannableString(str3);
        spannableString.setSpan(new StyleSpan(1), 0, str.length(), 33);
        spannableString.setSpan(new ForegroundColorSpan(p0().getTextSecondaryColor()), str.length() + 1, str3.length(), 33);
        return spannableString;
    }

    public static final void a(Ref.ObjectRef objectRef, SurveyFragment surveyFragment, MaterialButton materialButton, FragmentActivity fragmentActivity, ValidAnswer validAnswer, int i, View view) {
        Intrinsics.checkNotNullParameter(objectRef, "$enumeratedTextMaterialButton");
        Intrinsics.checkNotNullParameter(surveyFragment, "this$0");
        Intrinsics.checkNotNullParameter(materialButton, "$materialButton");
        Intrinsics.checkNotNullParameter(fragmentActivity, "$activity");
        Intrinsics.checkNotNullParameter(validAnswer, "$validAnswer");
        MaterialButton materialButton2 = (MaterialButton) objectRef.element;
        if (materialButton2 != null) {
            materialButton2.setBackgroundColor(0);
        }
        MaterialButton materialButton3 = (MaterialButton) objectRef.element;
        if (materialButton3 != null) {
            materialButton3.setTextColor(surveyFragment.p0().getColorPrimary());
        }
        MaterialButton materialButton4 = (MaterialButton) objectRef.element;
        SurveyPresenter surveyPresenter = null;
        if (materialButton4 != null) {
            materialButton4.setContentDescription(null);
            AccessibilityUtil.updateAccessibilityAction$default(AccessibilityUtil.INSTANCE, materialButton4, false, null, 4, null);
        }
        materialButton.setBackgroundColor(surveyFragment.p0().getColorPrimary());
        materialButton.setTextColor(ContextCompat.getColor(fragmentActivity, R.color.ujet_white));
        objectRef.element = materialButton;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = surveyFragment.getString(co.ujet.android.R.string.ujet_numerical_enumerated_select_text_talkback);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_…ted_select_text_talkback)");
        String str = String.format(string, Arrays.copyOf(new Object[]{materialButton.getText()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        materialButton.setContentDescription(str);
        AccessibilityUtil.updateAccessibilityAction$default(AccessibilityUtil.INSTANCE, materialButton, true, null, 4, null);
        String key = validAnswer.getKey();
        if (key != null) {
            SurveyPresenter surveyPresenter2 = surveyFragment.g;
            if (surveyPresenter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
            } else {
                surveyPresenter = surveyPresenter2;
            }
            surveyPresenter.a(i, key);
        }
    }

    @Override // co.ujet.android.app.survey.rating.SurveyContract.View
    public final void a(final int i, String str, final List list) {
        int measuredHeight;
        Intrinsics.checkNotNullParameter(str, "displayText");
        Intrinsics.checkNotNullParameter(list, "validAnswers");
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(co.ujet.android.R.layout.ujet_survey_numeric_scale_layout, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(co.ujet.android.R.id.numeric_scale_title);
            final int i2 = 0;
            if (textView != null) {
                UjetViewStyler.INSTANCE.styleSurveyTitleText(p0(), textView);
                textView.setVisibility(0);
                String string = getString(co.ujet.android.R.string.ujet_common_optional);
                Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_common_optional)");
                textView.setText(g(str, string));
                AccessibilityUtil.INSTANCE.overrideContentDescription(textView, str + " " + getString(co.ujet.android.R.string.ujet_common_optional));
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String value = ((ValidAnswer) it.next()).getValue();
                if (value != null) {
                    arrayList.add(value);
                }
            }
            this.h = new CustomArrayAdapter(activity, arrayList, new Function1<Integer, Unit>() { // from class: co.ujet.android.app.survey.rating.SurveyFragment$addNumericScaleView$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final Object invoke(Object obj) {
                    String key = ((ValidAnswer) list.get(((Number) obj).intValue())).getKey();
                    if (key != null) {
                        SurveyFragment surveyFragment = this;
                        int i3 = i;
                        SurveyPresenter surveyPresenter = surveyFragment.g;
                        if (surveyPresenter == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("presenter");
                            surveyPresenter = null;
                        }
                        surveyPresenter.a(i3, key);
                    }
                    return Unit.INSTANCE;
                }
            });
            final GridView gridView = (GridView) viewInflate.findViewById(co.ujet.android.R.id.numeric_scale_grid_view);
            if (gridView != null) {
                gridView.setAdapter((ListAdapter) this.h);
                ViewGroup.LayoutParams layoutParams = gridView.getLayoutParams();
                ListAdapter adapter = gridView.getAdapter();
                if (adapter == null) {
                    measuredHeight = 0;
                } else {
                    int count = adapter.getCount();
                    View view = adapter.getView(0, null, gridView);
                    view.measure(0, 0);
                    measuredHeight = view.getMeasuredHeight();
                    if (count > 5) {
                        measuredHeight *= (int) ((count / 5) + 1);
                    }
                }
                layoutParams.height = measuredHeight;
                if (Degrees.b(gridView.getContext())) {
                    gridView.setNumColumns(-1);
                    Context context = gridView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    gridView.setColumnWidth((int) DesignUtil.dpToPx(context, 80));
                }
                for (Object obj : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String key = ((ValidAnswer) obj).getKey();
                    SurveyPresenter surveyPresenter = this.g;
                    if (surveyPresenter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("presenter");
                        surveyPresenter = null;
                    }
                    if (Intrinsics.areEqual(key, surveyPresenter.a(i))) {
                        gridView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: co.ujet.android.app.survey.rating.SurveyFragment$addNumericScaleView$4$1$1
                            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                            public final void onGlobalLayout() {
                                MaterialButton materialButtonFindViewById = gridView.getChildAt(i2).findViewById(co.ujet.android.R.id.numeric_scale_answer);
                                if (materialButtonFindViewById != null) {
                                    SurveyFragment surveyFragment = this;
                                    int i4 = SurveyFragment.s;
                                    materialButtonFindViewById.setBackgroundColor(surveyFragment.p0().getColorPrimary());
                                    materialButtonFindViewById.setTextColor(ContextCompat.getColor(materialButtonFindViewById.getContext(), R.color.ujet_white));
                                    materialButtonFindViewById.setContentDescription(null);
                                    AccessibilityUtil.updateAccessibilityAction$default(AccessibilityUtil.INSTANCE, materialButtonFindViewById, false, null, 4, null);
                                    SurveyFragment.CustomArrayAdapter customArrayAdapter = surveyFragment.h;
                                    if (customArrayAdapter != null) {
                                        customArrayAdapter.b = materialButtonFindViewById;
                                    }
                                }
                                gridView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                            }
                        });
                    }
                    i2 = i3;
                }
                gridView.setImportantForAccessibility(2);
            }
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams2.topMargin = getResources().getDimensionPixelSize(R.dimen.ujet_survey_top_margin);
            int i4 = this.l;
            if (i4 != Integer.MIN_VALUE) {
                layoutParams2.addRule(3, i4);
            }
            int iGenerateViewId = View.generateViewId();
            this.l = iGenerateViewId;
            viewInflate.setId(iGenerateViewId);
            this.n.put(Integer.valueOf(this.l), "scale");
            RelativeLayout relativeLayout = this.i;
            if (relativeLayout != null) {
                relativeLayout.addView(viewInflate, layoutParams2);
            }
        }
    }

    @Override // co.ujet.android.app.survey.rating.SurveyContract.View
    public final void b(final int i, String str, List list) {
        Intrinsics.checkNotNullParameter(str, "displayText");
        Intrinsics.checkNotNullParameter(list, "validAnswers");
        final FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(co.ujet.android.R.layout.ujet_survey_enumerated_text_layout, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(co.ujet.android.R.id.enumerated_text_title);
            int i2 = 0;
            if (textView != null) {
                UjetViewStyler.INSTANCE.styleSurveyTitleText(p0(), textView);
                textView.setVisibility(0);
                String string = getString(co.ujet.android.R.string.ujet_common_optional);
                Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_common_optional)");
                textView.setText(g(str, string));
                AccessibilityUtil.INSTANCE.overrideContentDescription(textView, str + " " + getString(co.ujet.android.R.string.ujet_common_optional));
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            FlowLayout flowLayout = (FlowLayout) viewInflate.findViewById(co.ujet.android.R.id.enumerated_text_flowLayout);
            if (flowLayout != null) {
                flowLayout.removeAllViews();
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final ValidAnswer validAnswer = (ValidAnswer) it.next();
                final MaterialButton materialButton = new MaterialButton(activity, (AttributeSet) null, co.ujet.android.R.style.UjetButton_QuickReplyButton);
                materialButton.setText(validAnswer.getValue());
                materialButton.setVisibility(0);
                materialButton.setTextColor(p0().getColorPrimary());
                materialButton.setBackgroundTintList(ColorStateList.valueOf(0));
                materialButton.setStrokeColor(ColorStateList.valueOf(p0().getSurveyOutlineColor()));
                materialButton.setStrokeWidth(getResources().getDimensionPixelSize(R.dimen.ujet_survey_outline_stroke));
                materialButton.setCornerRadius(18);
                materialButton.setTextSize(2, 16.0f);
                materialButton.setMinHeight(48);
                materialButton.setGravity(17);
                materialButton.setPadding(50, 50, 50, 50);
                materialButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.survey.rating.SurveyFragment$$ExternalSyntheticLambda5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SurveyFragment.a(objectRef, this, materialButton, activity, validAnswer, i, view);
                    }
                });
                materialButton.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                FlowLayout.LayoutParams layoutParams = new FlowLayout.LayoutParams(-2, -2);
                ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = 30;
                if (flowLayout != null) {
                    flowLayout.addView((View) materialButton, (ViewGroup.LayoutParams) layoutParams);
                }
            }
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String key = ((ValidAnswer) obj).getKey();
                SurveyPresenter surveyPresenter = this.g;
                if (surveyPresenter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("presenter");
                    surveyPresenter = null;
                }
                if (Intrinsics.areEqual(key, surveyPresenter.a(i))) {
                    View childAt = flowLayout.getChildAt(i2);
                    Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.google.android.material.button.MaterialButton");
                    MaterialButton materialButton2 = (MaterialButton) childAt;
                    materialButton2.setBackgroundColor(p0().getColorPrimary());
                    materialButton2.setTextColor(ContextCompat.getColor(activity, R.color.ujet_white));
                    objectRef.element = materialButton2;
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String string2 = getString(co.ujet.android.R.string.ujet_numerical_enumerated_select_text_talkback);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.ujet_…ted_select_text_talkback)");
                    String str2 = String.format(string2, Arrays.copyOf(new Object[]{materialButton2.getText()}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    materialButton2.setContentDescription(str2);
                    AccessibilityUtil.updateAccessibilityAction$default(AccessibilityUtil.INSTANCE, materialButton2, true, null, 4, null);
                }
                i2 = i3;
            }
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams2.topMargin = getResources().getDimensionPixelSize(R.dimen.ujet_survey_top_margin);
            int i4 = this.l;
            if (i4 != Integer.MIN_VALUE) {
                layoutParams2.addRule(3, i4);
            }
            int iGenerateViewId = View.generateViewId();
            this.l = iGenerateViewId;
            viewInflate.setId(iGenerateViewId);
            this.n.put(Integer.valueOf(this.l), "enumeration");
            RelativeLayout relativeLayout = this.i;
            if (relativeLayout != null) {
                relativeLayout.addView(viewInflate, layoutParams2);
            }
        }
    }

    public static final void b(final SurveyFragment surveyFragment) {
        Intrinsics.checkNotNullParameter(surveyFragment, "this$0");
        FragmentActivity activity = surveyFragment.getActivity();
        Toolbar toolbar = activity != null ? (Toolbar) activity.findViewById(co.ujet.android.R.id.toolbar) : null;
        if (toolbar != null) {
            ActionMenuItemView actionMenuItemViewA = BaseFragment.a(toolbar, co.ujet.android.R.id.ujet_menu_item_exit);
            surveyFragment.k = actionMenuItemViewA;
            AccessibilityUtil.setupKeyboardAccessibility$default(AccessibilityUtil.INSTANCE, actionMenuItemViewA, null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.app.survey.rating.SurveyFragment$setupMenuKeyboardAccessibility$1
                {
                    super(1);
                }

                public final Object invoke(Object obj) {
                    View childAt;
                    Intrinsics.checkNotNullParameter((View) obj, "it");
                    RelativeLayout relativeLayout = this.a.i;
                    if (relativeLayout != null && (childAt = relativeLayout.getChildAt(0)) != null) {
                        childAt.requestFocus();
                    }
                    return Boolean.TRUE;
                }
            }, null, new Function1<View, Boolean>() { // from class: co.ujet.android.app.survey.rating.SurveyFragment$setupMenuKeyboardAccessibility$2
                {
                    super(1);
                }

                public final Object invoke(Object obj) {
                    Intrinsics.checkNotNullParameter((View) obj, "it");
                    SurveyPresenter surveyPresenter = this.a.g;
                    if (surveyPresenter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("presenter");
                        surveyPresenter = null;
                    }
                    if (!surveyPresenter.i || surveyPresenter.j) {
                        Communication communicationC = surveyPresenter.b.getRateRepository().c();
                        if (communicationC != null) {
                            surveyPresenter.c.a(surveyPresenter.e, new SendSurvey.RequestValues(communicationC.getA(), communicationC.getId(), surveyPresenter.g), new SurveyPresenter$sendSurveyResponse$1(surveyPresenter, true));
                        }
                    } else {
                        surveyPresenter.a.a(true, false);
                    }
                    this.a.q0();
                    return Boolean.TRUE;
                }
            }, null, null, 214, null);
        }
        RelativeLayout relativeLayout = surveyFragment.i;
        AccessibilityUtil.setupKeyboardAccessibility$default(AccessibilityUtil.INSTANCE, relativeLayout != null ? relativeLayout.getChildAt(0) : null, null, null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.app.survey.rating.SurveyFragment$setupFirstQuestionKeyboardAccessibility$1
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                ActionMenuItemView actionMenuItemView = this.a.k;
                if (actionMenuItemView != null) {
                    actionMenuItemView.requestFocus();
                }
                return Boolean.TRUE;
            }
        }, null, null, null, 238, null);
        surveyFragment.x0();
    }

    public static final void a(SurveyFragment surveyFragment, int i, RatingBar ratingBar, String str, RatingBar ratingBar2, float f, boolean z) {
        Intrinsics.checkNotNullParameter(surveyFragment, "this$0");
        Intrinsics.checkNotNullParameter(str, "$displayText");
        SurveyPresenter surveyPresenter = surveyFragment.g;
        if (surveyPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            surveyPresenter = null;
        }
        int i2 = (int) f;
        surveyPresenter.a(false, i2, i);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Locale locale = Locale.getDefault();
        String string = surveyFragment.getString(co.ujet.android.R.string.ujet_survey_rating_text_for_talkback);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_…rating_text_for_talkback)");
        ratingBar.setContentDescription(str + " " + b.a(new Object[]{Integer.valueOf(i2), Integer.valueOf(ratingBar.getNumStars())}, 2, locale, string, "format(...)"));
    }

    @Override // co.ujet.android.app.survey.rating.SurveyContract.View
    public final void a() {
        SurveyListener surveyListener = this.r;
        if (surveyListener != null) {
            surveyListener.K1();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(SurveyFragment surveyFragment, View view) {
        AccessibilityManager accessibilityManager;
        Intrinsics.checkNotNullParameter(surveyFragment, "this$0");
        HashMap map = surveyFragment.m;
        ArrayList arrayList = new ArrayList();
        Iterator it = map.entrySet().iterator();
        while (true) {
            accessibilityManager = null;
            SurveyPresenter surveyPresenter = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            int iIntValue = ((Number) entry.getKey()).intValue();
            EditText editText = (EditText) entry.getValue();
            if (editText.getText().toString().length() > 0) {
                SurveyPresenter surveyPresenter2 = surveyFragment.g;
                if (surveyPresenter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("presenter");
                } else {
                    surveyPresenter = surveyPresenter2;
                }
                surveyPresenter.a(iIntValue, editText.getText().toString());
            }
            arrayList.add(Unit.INSTANCE);
        }
        SurveyPresenter surveyPresenter3 = surveyFragment.g;
        if (surveyPresenter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            surveyPresenter3 = null;
        }
        surveyPresenter3.a();
        TextView textView = surveyFragment.q;
        if (textView == null || textView.getVisibility() != 0) {
            return;
        }
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        AccessibilityManager accessibilityManager2 = surveyFragment.e;
        if (accessibilityManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessibilityManager");
        } else {
            accessibilityManager = accessibilityManager2;
        }
        accessibilityUtil.invokeTalkbackAnnouncementEvent(accessibilityManager, surveyFragment.getString(co.ujet.android.R.string.ujet_survey_required_text) + " " + surveyFragment.o);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0064 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    public static void a(final SurveyFragment surveyFragment, View view, final int i, boolean z, boolean z2, int i2, int i3, GridView gridView, FlowLayout flowLayout, int i4) {
        Function1<View, Boolean> function1;
        Function1<View, Boolean> function2;
        boolean z3 = (i4 & 4) != 0 ? false : z;
        boolean z4 = (i4 & 8) == 0 ? z2 : false;
        final int i5 = (i4 & 16) != 0 ? -1 : i2;
        final int i6 = (i4 & 32) == 0 ? i3 : -1;
        Function1<View, Boolean> function3 = null;
        final GridView gridView2 = (i4 & 64) != 0 ? null : gridView;
        final FlowLayout flowLayout2 = (i4 & 128) != 0 ? null : flowLayout;
        surveyFragment.getClass();
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        Function1<View, Boolean> function4 = new Function1<View, Boolean>() { // from class: co.ujet.android.app.survey.rating.SurveyFragment$setupButtonKeyboardAccessibility$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:45:0x0091 A[PHI: r5
  0x0091: PHI (r5v20 android.view.ViewGroup) = (r5v16 android.view.ViewGroup), (r5v26 android.view.ViewGroup) binds: [B:44:0x008f, B:28:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:46:0x0096  */
            /* JADX WARN: Code duplicated, block: B:53:0x00aa  */
            public final Object invoke(Object obj) {
                View view2;
                ViewGroup viewGroup;
                Intrinsics.checkNotNullParameter((View) obj, "it");
                SurveyFragment surveyFragment2 = this.a;
                int i7 = i + 1;
                RelativeLayout relativeLayout = surveyFragment2.i;
                View childAt = relativeLayout != null ? relativeLayout.getChildAt(i7) : null;
                if (childAt == null) {
                    view2 = surveyFragment2.j;
                    if (view2 != null) {
                        view2.requestFocus();
                    }
                } else {
                    String str = (String) surveyFragment2.n.get(Integer.valueOf(childAt.getId()));
                    if (str != null) {
                        int iHashCode = str.hashCode();
                        if (iHashCode != 3062947) {
                            if (iHashCode != 3540562) {
                                if (iHashCode != 109250890) {
                                    if (iHashCode == 1524304455 && str.equals("enumeration")) {
                                        View childAt2 = ((ViewGroup) childAt).getChildAt(1);
                                        viewGroup = childAt2 instanceof FlowLayout ? (FlowLayout) childAt2 : null;
                                        if (viewGroup != null) {
                                            childAt = viewGroup.getChildAt(0);
                                        } else {
                                            childAt = null;
                                        }
                                    }
                                } else if (str.equals("scale")) {
                                    View childAt3 = ((ViewGroup) childAt).getChildAt(1);
                                    GridView gridView3 = childAt3 instanceof GridView ? (GridView) childAt3 : null;
                                    View childAt4 = gridView3 != null ? gridView3.getChildAt(0) : null;
                                    viewGroup = childAt4 instanceof RelativeLayout ? (RelativeLayout) childAt4 : null;
                                    if (viewGroup != null) {
                                        childAt = viewGroup.getChildAt(0);
                                    } else {
                                        childAt = null;
                                    }
                                }
                            } else if (str.equals("star")) {
                                childAt = ((ViewGroup) childAt).getChildAt(1);
                            }
                        } else if (str.equals("csat")) {
                            childAt = ((ViewGroup) childAt).getChildAt(1);
                        }
                    }
                    View view3 = childAt != null ? childAt : null;
                    if (view3 != null) {
                        view2 = view3;
                        view2.requestFocus();
                    }
                }
                return Boolean.TRUE;
            }
        };
        Function1<View, Boolean> function5 = new Function1<View, Boolean>() { // from class: co.ujet.android.app.survey.rating.SurveyFragment$setupButtonKeyboardAccessibility$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:27:0x005f A[PHI: r3
  0x005f: PHI (r3v6 android.view.View) = (r3v5 android.view.View), (r3v4 android.view.View), (r3v16 android.view.View) binds: [B:26:0x005d, B:8:0x0030, B:24:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                SurveyFragment surveyFragment2 = this.a;
                int i7 = i - 1;
                RelativeLayout relativeLayout = surveyFragment2.i;
                View childAt = relativeLayout != null ? relativeLayout.getChildAt(i7) : null;
                if (childAt == null) {
                    childAt = surveyFragment2.k;
                    if (childAt != null) {
                        childAt.requestFocus();
                    }
                } else if (Intrinsics.areEqual((String) surveyFragment2.n.get(Integer.valueOf(childAt.getId())), "scale")) {
                    View childAt2 = ((ViewGroup) childAt).getChildAt(1);
                    GridView gridView3 = childAt2 instanceof GridView ? (GridView) childAt2 : null;
                    View childAt3 = gridView3 != null ? gridView3.getChildAt(0) : null;
                    RelativeLayout relativeLayout2 = childAt3 instanceof RelativeLayout ? (RelativeLayout) childAt3 : null;
                    View childAt4 = relativeLayout2 != null ? relativeLayout2.getChildAt(0) : null;
                    if (childAt4 != null) {
                        childAt = childAt4;
                        childAt.requestFocus();
                    }
                } else {
                    childAt.requestFocus();
                }
                return Boolean.TRUE;
            }
        };
        if (z3) {
            function2 = new Function1<View, Boolean>() { // from class: co.ujet.android.app.survey.rating.SurveyFragment$handleRightInGroupKeyboardAccessibility$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final Object invoke(Object obj) {
                    View childAt;
                    Intrinsics.checkNotNullParameter((View) obj, "it");
                    GridView gridView3 = gridView2;
                    View childAt2 = gridView3 != null ? gridView3.getChildAt(i5 + 1) : null;
                    RelativeLayout relativeLayout = childAt2 instanceof RelativeLayout ? (RelativeLayout) childAt2 : null;
                    if (relativeLayout != null && (childAt = relativeLayout.getChildAt(0)) != null) {
                        childAt.setFocusable(true);
                        childAt.requestFocus();
                    }
                    return Boolean.TRUE;
                }
            };
        } else {
            if (z4) {
                function2 = new Function1<View, Boolean>() { // from class: co.ujet.android.app.survey.rating.SurveyFragment$handleRightInGroupKeyboardAccessibility$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final Object invoke(Object obj) {
                        Intrinsics.checkNotNullParameter((View) obj, "it");
                        FlowLayout flowLayout3 = flowLayout2;
                        View childAt = flowLayout3 != null ? flowLayout3.getChildAt(i6 + 1) : null;
                        MaterialButton materialButton = childAt instanceof MaterialButton ? (MaterialButton) childAt : null;
                        if (materialButton != null) {
                            materialButton.setFocusable(true);
                            materialButton.requestFocus();
                        }
                        return Boolean.TRUE;
                    }
                };
            } else {
                function1 = null;
            }
            if (z3) {
                function3 = new Function1<View, Boolean>() { // from class: co.ujet.android.app.survey.rating.SurveyFragment$handleLeftInGroupKeyboardAccessibility$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final Object invoke(Object obj) {
                        View childAt;
                        Intrinsics.checkNotNullParameter((View) obj, "it");
                        GridView gridView3 = gridView2;
                        View childAt2 = gridView3 != null ? gridView3.getChildAt(i5 - 1) : null;
                        RelativeLayout relativeLayout = childAt2 instanceof RelativeLayout ? (RelativeLayout) childAt2 : null;
                        if (relativeLayout != null && (childAt = relativeLayout.getChildAt(0)) != null) {
                            childAt.setFocusable(true);
                            childAt.requestFocus();
                        }
                        return Boolean.TRUE;
                    }
                };
            } else if (z4) {
                function3 = new Function1<View, Boolean>() { // from class: co.ujet.android.app.survey.rating.SurveyFragment$handleLeftInGroupKeyboardAccessibility$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final Object invoke(Object obj) {
                        Intrinsics.checkNotNullParameter((View) obj, "it");
                        FlowLayout flowLayout3 = flowLayout2;
                        View childAt = flowLayout3 != null ? flowLayout3.getChildAt(i6 - 1) : null;
                        MaterialButton materialButton = childAt instanceof MaterialButton ? (MaterialButton) childAt : null;
                        if (materialButton != null) {
                            materialButton.setFocusable(true);
                            materialButton.requestFocus();
                        }
                        return Boolean.TRUE;
                    }
                };
            }
            AccessibilityUtil.setupKeyboardAccessibility$default(accessibilityUtil, view, null, null, function4, function5, null, function1, function3, 38, null);
        }
        function1 = function2;
        if (z3) {
            function3 = new Function1<View, Boolean>() { // from class: co.ujet.android.app.survey.rating.SurveyFragment$handleLeftInGroupKeyboardAccessibility$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final Object invoke(Object obj) {
                    View childAt;
                    Intrinsics.checkNotNullParameter((View) obj, "it");
                    GridView gridView3 = gridView2;
                    View childAt2 = gridView3 != null ? gridView3.getChildAt(i5 - 1) : null;
                    RelativeLayout relativeLayout = childAt2 instanceof RelativeLayout ? (RelativeLayout) childAt2 : null;
                    if (relativeLayout != null && (childAt = relativeLayout.getChildAt(0)) != null) {
                        childAt.setFocusable(true);
                        childAt.requestFocus();
                    }
                    return Boolean.TRUE;
                }
            };
        } else if (z4) {
            function3 = new Function1<View, Boolean>() { // from class: co.ujet.android.app.survey.rating.SurveyFragment$handleLeftInGroupKeyboardAccessibility$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final Object invoke(Object obj) {
                    Intrinsics.checkNotNullParameter((View) obj, "it");
                    FlowLayout flowLayout3 = flowLayout2;
                    View childAt = flowLayout3 != null ? flowLayout3.getChildAt(i6 - 1) : null;
                    MaterialButton materialButton = childAt instanceof MaterialButton ? (MaterialButton) childAt : null;
                    if (materialButton != null) {
                        materialButton.setFocusable(true);
                        materialButton.requestFocus();
                    }
                    return Boolean.TRUE;
                }
            };
        }
        AccessibilityUtil.setupKeyboardAccessibility$default(accessibilityUtil, view, null, null, function4, function5, null, function1, function3, 38, null);
    }

    @Override // co.ujet.android.app.survey.rating.SurveyContract.View
    public final void a(SurveyErrorType surveyErrorType) {
        Intrinsics.checkNotNullParameter(surveyErrorType, "errorType");
        if (isAdded()) {
            Intrinsics.checkNotNullParameter(surveyErrorType, "errorType");
            SurveyErrorFragment surveyErrorFragment = new SurveyErrorFragment();
            Bundle bundle = new Bundle();
            bundle.putString("survey_error_type", surveyErrorType.name());
            surveyErrorFragment.setArguments(bundle);
            FragmentHelper.b(this, surveyErrorFragment, "SurveyErrorFragment");
        }
    }

    @Override // co.ujet.android.app.survey.rating.SurveyContract.View
    public final void a(boolean z, boolean z2) {
        RatingBar ratingBar = this.p;
        if (ratingBar != null) {
            if (z) {
                ratingBar.getParent().requestChildFocus(ratingBar, ratingBar);
            }
            Drawable progressDrawable = ratingBar.getProgressDrawable();
            Intrinsics.checkNotNull(progressDrawable, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
            Drawable drawableFindDrawableByLayerId = ((LayerDrawable) progressDrawable).findDrawableByLayerId(android.R.id.background);
            UjetStyle ujetStyleP0 = p0();
            drawableFindDrawableByLayerId.setColorFilter(z2 ? ujetStyleP0.getSurveyStarColor() : ujetStyleP0.getColorDanger(), PorterDuff.Mode.SRC_IN);
            TextView textView = this.q;
            if (textView == null) {
                return;
            }
            textView.setVisibility(z2 ? 8 : 0);
        }
    }

    @Override // co.ujet.android.app.survey.rating.SurveyContract.View
    public final void a(int i, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.setText(i + "/10,000");
    }
}
