package co.ujet.android.app.csat.rating;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import co.ujet.android.R;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.request.RatingRequest;
import co.ujet.android.api.response.RatingResponse;
import co.ujet.android.app.common.BaseDialogFragment;
import co.ujet.android.app.common.DialogBuilderImpl;
import co.ujet.android.app.csat.OnCsatRatingListener;
import co.ujet.android.app.csat.retry.CsatRetryDialogFragment;
import co.ujet.android.app.csat.sucess.CsatSuccessDialogFragment;
import co.ujet.android.common.ui.CircleImageView;
import co.ujet.android.commons.domain.agent.Agent;
import co.ujet.android.commons.libs.graffiti.Graffiti;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.model.Communication;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.libs.materialcamera.util.Degrees;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lco/ujet/android/app/csat/rating/CsatRatingDialogFragment;", "Lco/ujet/android/app/common/BaseDialogFragment;", "Lco/ujet/android/app/csat/rating/CsatRatingContract$View;", "<init>", "()V", "Companion", "RatingViewHolder", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nCsatRatingDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CsatRatingDialogFragment.kt\nco/ujet/android/app/csat/rating/CsatRatingDialogFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,457:1\n1#2:458\n*E\n"})
public final class CsatRatingDialogFragment extends BaseDialogFragment implements CsatRatingContract.View {
    public static final int[] E = {R.string.ujet_rating_feedback_score_1, R.string.ujet_rating_feedback_score_2, R.string.ujet_rating_feedback_score_3, R.string.ujet_rating_feedback_score_4, R.string.ujet_rating_feedback_score_5};
    public CsatRatingPresenter o;
    public LayoutInflater p;
    public AccessibilityManager q;
    public ViewGroup r;
    public ViewGroup s;
    public ViewGroup t;
    public ViewGroup u;
    public View v;
    public OnCsatRatingListener x;
    public String y;
    public FancyButton z;
    public final HashMap w = new HashMap();
    public final Configuration A = Configuration.Companion.a();
    public final View.OnClickListener B = new View.OnClickListener() { // from class: co.ujet.android.app.csat.rating.CsatRatingDialogFragment$$ExternalSyntheticLambda2
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CsatRatingDialogFragment.b(this.f$0, view);
        }
    };
    public final RatingBar.OnRatingBarChangeListener C = new RatingBar.OnRatingBarChangeListener() { // from class: co.ujet.android.app.csat.rating.CsatRatingDialogFragment$$ExternalSyntheticLambda3
        @Override // android.widget.RatingBar.OnRatingBarChangeListener
        public final void onRatingChanged(RatingBar ratingBar, float f, boolean z) {
            CsatRatingDialogFragment.a(this.f$0, ratingBar, f, z);
        }
    };
    public final CsatRatingDialogFragment$onFeedbackChanged$1 D = new TextWatcher() { // from class: co.ujet.android.app.csat.rating.CsatRatingDialogFragment$onFeedbackChanged$1
        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            Intrinsics.checkNotNullParameter(editable, "s");
            CsatRatingPresenter csatRatingPresenter = this.a.o;
            if (csatRatingPresenter != null) {
                String string = editable.toString();
                Intrinsics.checkNotNullParameter(string, "feedback");
                csatRatingPresenter.g = string;
                if (csatRatingPresenter.c.isActive()) {
                    csatRatingPresenter.c.e(string.length());
                }
            }
            this.a.y = editable.toString();
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(charSequence, "s");
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(charSequence, "s");
        }
    };

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0007¨\u0006\r"}, d2 = {"Lco/ujet/android/app/csat/rating/CsatRatingDialogFragment$Companion;", "", "", "FEEDBACK_LENGTH_LIMIT", "I", "", "FEEDBACK_TEXT", "Ljava/lang/String;", "FEEDBACK_VISIBLE_LENGTH_LIMIT", "", "RATING_FEEDBACK_SCORE_STRINGS", "[I", "TAG", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/csat/rating/CsatRatingDialogFragment$RatingViewHolder;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final /* data */ class RatingViewHolder {

        /* JADX INFO: renamed from: a, reason: from toString */
        public final FancyButton submitButton;

        /* JADX INFO: renamed from: b, reason: from toString */
        public final EditText feedback;

        /* JADX INFO: renamed from: c, reason: from toString */
        public final TextView feedbackLimit;

        /* JADX INFO: renamed from: d, reason: from toString */
        public final RatingBar ratingBar;

        /* JADX INFO: renamed from: e, reason: from toString */
        public final TextView ratingTitle;

        /* JADX INFO: renamed from: f, reason: from toString */
        public final TextView agentName;

        /* JADX INFO: renamed from: g, reason: from toString */
        public final CircleImageView agentAvatar;

        public RatingViewHolder(FancyButton fancyButton, EditText editText, TextView textView, RatingBar ratingBar, TextView textView2, TextView textView3, CircleImageView circleImageView) {
            Intrinsics.checkNotNullParameter(ratingBar, "ratingBar");
            Intrinsics.checkNotNullParameter(textView2, "ratingTitle");
            Intrinsics.checkNotNullParameter(circleImageView, "agentAvatar");
            this.submitButton = fancyButton;
            this.feedback = editText;
            this.feedbackLimit = textView;
            this.ratingBar = ratingBar;
            this.ratingTitle = textView2;
            this.agentName = textView3;
            this.agentAvatar = circleImageView;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RatingViewHolder)) {
                return false;
            }
            RatingViewHolder ratingViewHolder = (RatingViewHolder) obj;
            return Intrinsics.areEqual(this.submitButton, ratingViewHolder.submitButton) && Intrinsics.areEqual(this.feedback, ratingViewHolder.feedback) && Intrinsics.areEqual(this.feedbackLimit, ratingViewHolder.feedbackLimit) && Intrinsics.areEqual(this.ratingBar, ratingViewHolder.ratingBar) && Intrinsics.areEqual(this.ratingTitle, ratingViewHolder.ratingTitle) && Intrinsics.areEqual(this.agentName, ratingViewHolder.agentName) && Intrinsics.areEqual(this.agentAvatar, ratingViewHolder.agentAvatar);
        }

        public final int hashCode() {
            FancyButton fancyButton = this.submitButton;
            int iHashCode = (fancyButton == null ? 0 : fancyButton.hashCode()) * 31;
            EditText editText = this.feedback;
            int iHashCode2 = (iHashCode + (editText == null ? 0 : editText.hashCode())) * 31;
            TextView textView = this.feedbackLimit;
            int iHashCode3 = (this.ratingTitle.hashCode() + ((this.ratingBar.hashCode() + ((iHashCode2 + (textView == null ? 0 : textView.hashCode())) * 31)) * 31)) * 31;
            TextView textView2 = this.agentName;
            return this.agentAvatar.hashCode() + ((iHashCode3 + (textView2 != null ? textView2.hashCode() : 0)) * 31);
        }

        public final String toString() {
            return "RatingViewHolder(submitButton=" + this.submitButton + ", feedback=" + this.feedback + ", feedbackLimit=" + this.feedbackLimit + ", ratingBar=" + this.ratingBar + ", ratingTitle=" + this.ratingTitle + ", agentName=" + this.agentName + ", agentAvatar=" + this.agentAvatar + ")";
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [co.ujet.android.app.csat.rating.CsatRatingDialogFragment$onFeedbackChanged$1] */
    @Keep
    public CsatRatingDialogFragment() {
    }

    public static final void b(CsatRatingDialogFragment csatRatingDialogFragment, View view) {
        ViewGroup viewGroup;
        View viewFindViewById;
        Intrinsics.checkNotNullParameter(csatRatingDialogFragment, "this$0");
        Object systemService = csatRatingDialogFragment.requireContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        if (inputMethodManager.isAcceptingText() && (viewGroup = csatRatingDialogFragment.t) != null && (viewFindViewById = viewGroup.findViewById(R.id.ujet_session_feedback)) != null) {
            inputMethodManager.hideSoftInputFromWindow(viewFindViewById.getWindowToken(), 0);
        }
        final CsatRatingPresenter csatRatingPresenter = csatRatingDialogFragment.o;
        if (csatRatingPresenter == null || csatRatingPresenter.h) {
            return;
        }
        if (csatRatingPresenter.c.isActive()) {
            csatRatingPresenter.f = csatRatingPresenter.c.r0();
        }
        int i = csatRatingPresenter.f;
        if (i < 1 || 5 < i) {
            csatRatingPresenter.b();
            return;
        }
        csatRatingPresenter.h = true;
        if (csatRatingPresenter.c.isActive()) {
            csatRatingPresenter.c.m(csatRatingPresenter.h);
        }
        final Communication communication = csatRatingPresenter.e;
        if (communication != null) {
            csatRatingPresenter.b.a(communication.getA(), communication.getId(), new RatingRequest(Integer.valueOf(csatRatingPresenter.f), csatRatingPresenter.g), new ApiCallback<RatingResponse>() { // from class: co.ujet.android.app.csat.rating.CsatRatingPresenter$onSubmit$1$1
                @Override // co.ujet.android.api.lib.ApiCallback
                public final void a(HttpRequest httpRequest, Throwable th) {
                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                    Intrinsics.checkNotNullParameter(th, "throwable");
                    Logger.b(th, "Rate send error [%s %d]", communication.getA(), Integer.valueOf(communication.getId()));
                    if (csatRatingPresenter.c.isActive()) {
                        csatRatingPresenter.c.m(false);
                    }
                    CsatRatingPresenter csatRatingPresenter2 = csatRatingPresenter;
                    csatRatingPresenter2.a.getRateRepository().a(csatRatingPresenter2.f);
                    csatRatingPresenter2.a.getRateRepository().a(csatRatingPresenter2.g);
                    if (csatRatingPresenter2.c.isActive()) {
                        csatRatingPresenter2.c.z0();
                    }
                }

                @Override // co.ujet.android.api.lib.ApiCallback
                public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                    Intrinsics.checkNotNullParameter(apiResponse, "response");
                    int i2 = apiResponse.a;
                    if (i2 == 200) {
                        Logger.d("Rate send success [%s %d]", communication.getA(), Integer.valueOf(communication.getId()));
                    } else {
                        Logger.f("Rate send error with code %d [%s %d]", Integer.valueOf(i2), communication.getA(), Integer.valueOf(communication.getId()));
                    }
                    if (csatRatingPresenter.c.isActive()) {
                        csatRatingPresenter.c.m(false);
                    }
                    CsatRatingPresenter csatRatingPresenter2 = csatRatingPresenter;
                    csatRatingPresenter2.a.getRateRepository().a();
                    if (csatRatingPresenter2.c.isActive()) {
                        csatRatingPresenter2.c.D();
                    }
                }
            });
        }
    }

    @Override // co.ujet.android.app.csat.rating.CsatRatingContract.View
    public final void D() {
        FragmentManager fragmentManager = getFragmentManager();
        if (!isAdded() || fragmentManager == null || isStateSaved()) {
            return;
        }
        new CsatSuccessDialogFragment().show(fragmentManager, "CsatSuccessDialogFragment");
        dismiss();
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void K() {
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment, co.ujet.android.app.call.inappivr.incall.InAppIvrCallContract.View
    public final void a() {
        OnCsatRatingListener onCsatRatingListener = this.x;
        if (onCsatRatingListener != null) {
            onCsatRatingListener.S1();
        }
    }

    @Override // co.ujet.android.app.csat.rating.CsatRatingContract.View
    public final void e(int i) {
        int colorError;
        RatingViewHolder ratingViewHolder = (RatingViewHolder) this.w.get(this.t);
        if (ratingViewHolder == null) {
            return;
        }
        TextView textView = ratingViewHolder.feedbackLimit;
        if (textView != null) {
            UjetViewStyler.styleSecondaryText(O(), textView);
        } else {
            textView = null;
        }
        if (225 > i) {
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        Resources resources = getResources();
        if (i <= 255) {
            String string = resources.getString(R.string.ujet_rating_feedback_limit, String.valueOf(i), "255");
            Intrinsics.checkNotNullExpressionValue(string, "resources.getString(\n   …tring()\n                )");
            if (textView != null) {
                textView.setText(string);
            }
            if ((textView == null || textView.getCurrentTextColor() != O().getColorText()) && textView != null) {
                colorError = O().getColorText();
                textView.setTextColor(colorError);
            }
        } else {
            String string2 = resources.getString(R.string.ujet_rating_feedback_limit_over, String.valueOf(i), "255");
            Intrinsics.checkNotNullExpressionValue(string2, "resources.getString(\n   …tring()\n                )");
            if (textView != null) {
                textView.setText(string2);
            }
            if ((textView == null || textView.getCurrentTextColor() != O().getColorError()) && textView != null) {
                colorError = O().getColorError();
                textView.setTextColor(colorError);
            }
        }
        if (textView != null) {
            textView.setVisibility(0);
        }
        FancyButton fancyButton = ratingViewHolder.submitButton;
        if (fancyButton != null) {
            fancyButton.setAlpha(i <= 255 ? 1.0f : 0.5f);
        }
        FancyButton fancyButton2 = ratingViewHolder.submitButton;
        if (fancyButton2 == null) {
            return;
        }
        fancyButton2.setClickable(i <= 255);
    }

    public final ViewGroup g(int i) {
        EditText editText;
        FancyButton fancyButton;
        LayoutInflater layoutInflater = this.p;
        FancyButton fancyButton2 = null;
        View viewInflate = layoutInflater != null ? layoutInflater.inflate(i, (ViewGroup) null) : null;
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        TextView textView = (TextView) viewGroup.findViewById(R.id.ujet_agent_name);
        CircleImageView circleImageView = (CircleImageView) viewGroup.findViewById(R.id.ujet_agent_avatar);
        RatingBar ratingBar = (RatingBar) viewGroup.findViewById(R.id.ujet_session_rate_bar);
        ratingBar.setOnRatingBarChangeListener(this.C);
        Drawable progressDrawable = ratingBar.getProgressDrawable();
        Intrinsics.checkNotNull(progressDrawable, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        LayerDrawable layerDrawable = (LayerDrawable) progressDrawable;
        Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
        int ratingStarBackgroundColor = O().getRatingStarBackgroundColor();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawableFindDrawableByLayerId.setColorFilter(ratingStarBackgroundColor, mode);
        layerDrawable.findDrawableByLayerId(android.R.id.progress).setColorFilter(O().getColorPrimary(), mode);
        layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress).setColorFilter(O().getColorPrimary(), mode);
        TextView textView2 = (TextView) viewGroup.findViewById(R.id.ujet_rating_title);
        TextView textView3 = (TextView) viewGroup.findViewById(R.id.ujet_session_feedback_limit);
        EditText editText2 = (EditText) viewGroup.findViewById(R.id.ujet_session_feedback);
        if (editText2 != null) {
            if (Degrees.a(Degrees.a(editText2.getContext()))) {
                editText2.setImeOptions(6);
            }
            String str = this.y;
            if (str == null) {
                str = "";
            }
            editText2.setText(str);
            UjetViewStyler.overrideTypeface(O(), editText2);
            editText2.addTextChangedListener(this.D);
            editText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: co.ujet.android.app.csat.rating.CsatRatingDialogFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    CsatRatingDialogFragment.a(this.f$0, view, z);
                }
            });
            editText = editText2;
        } else {
            editText = null;
        }
        FancyButton fancyButton3 = (FancyButton) viewGroup.findViewById(R.id.ujet_rate_button);
        if (fancyButton3 != null) {
            UjetViewStyler.stylePrimaryButton(O(), fancyButton3);
            fancyButton3.setOnClickListener(this.B);
            fancyButton3.setCustomTypeFace(O().getTypeFace());
            fancyButton = fancyButton3;
        } else {
            fancyButton = null;
        }
        FancyButton fancyButton4 = (FancyButton) viewGroup.findViewById(R.id.ujet_rate_submit_button);
        if (fancyButton4 != null) {
            fancyButton4.setEnabled(false);
            fancyButton4.setCustomTypeFace(O().getTypeFace());
        }
        FancyButton fancyButton5 = (FancyButton) viewGroup.findViewById(R.id.ujet_rate_skip_button);
        if (fancyButton5 != null) {
            if (this.A.r) {
                fancyButton5.setVisibility(0);
            }
            fancyButton5.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.csat.rating.CsatRatingDialogFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CsatRatingDialogFragment.a(this.f$0, view);
                }
            });
            fancyButton5.setCustomTypeFace(O().getTypeFace());
            fancyButton2 = fancyButton5;
        }
        this.z = fancyButton2;
        if (textView != null) {
            UjetViewStyler.overrideTypeface(O(), textView);
        }
        if (textView2 != null) {
            UjetViewStyler.overrideTypeface(O(), textView2);
        }
        Intrinsics.checkNotNullExpressionValue(ratingBar, "ratingBar");
        Intrinsics.checkNotNullExpressionValue(textView2, "ratingTitle");
        Intrinsics.checkNotNullExpressionValue(circleImageView, "agentAvatar");
        this.w.put(viewGroup, new RatingViewHolder(fancyButton, editText, textView3, ratingBar, textView2, textView, circleImageView));
        return viewGroup;
    }

    @Override // co.ujet.android.app.csat.rating.CsatRatingContract.View
    public final void m(boolean z) {
        RatingViewHolder ratingViewHolder = (RatingViewHolder) this.w.get(this.v);
        if (ratingViewHolder == null) {
            return;
        }
        a(ratingViewHolder, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        try {
            this.x = (OnCsatRatingListener) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context + " should implement OnCsatRatingListener");
        }
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.y = bundle.getString("ujet_feedback_text");
        }
        this.p = LayoutInflater.from(getActivity());
        FragmentActivity activity = getActivity();
        ApiManager apiManager = null;
        Object systemService = activity != null ? activity.getSystemService("accessibility") : null;
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.q = (AccessibilityManager) systemService;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
        LocalRepository localRepositoryJ = Injection.j(contextRequireContext);
        ApiManager apiManager2 = this.b;
        if (apiManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apiManager");
        } else {
            apiManager = apiManager2;
        }
        this.o = new CsatRatingPresenter(localRepositoryJ, apiManager, this);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        LayoutInflater layoutInflater = this.p;
        this.r = (ViewGroup) (layoutInflater != null ? layoutInflater.inflate(R.layout.ujet_dialog_base_rating, (ViewGroup) null) : null);
        ViewGroup viewGroupG = g(R.layout.ujet_dialog_rating);
        a(viewGroupG);
        this.s = viewGroupG;
        DialogBuilderImpl dialogBuilderImpl = new DialogBuilderImpl(this, O());
        dialogBuilderImpl.e = dialogBuilderImpl.m.getResources().getString(R.string.ujet_rating_title);
        dialogBuilderImpl.j = this.r;
        dialogBuilderImpl.d = -2;
        dialogBuilderImpl.g = 17;
        return dialogBuilderImpl.a(false).a();
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.r = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = null;
        this.x = null;
        this.y = null;
        this.z = null;
        this.w.clear();
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onResume() {
        super.onResume();
        CsatRatingPresenter csatRatingPresenter = this.o;
        if (csatRatingPresenter != null) {
            csatRatingPresenter.a();
        }
    }

    public final void onSaveInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putString("ujet_feedback_text", this.y);
    }

    @Override // co.ujet.android.app.csat.rating.CsatRatingContract.View
    public final int r0() {
        RatingViewHolder ratingViewHolder = (RatingViewHolder) this.w.get(this.v);
        if (this.v == null || ratingViewHolder == null) {
            return 0;
        }
        return (int) ratingViewHolder.ratingBar.getRating();
    }

    @Override // co.ujet.android.app.csat.rating.CsatRatingContract.View
    public final void z0() {
        FragmentManager fragmentManager = getFragmentManager();
        if (!isAdded() || fragmentManager == null || isStateSaved()) {
            return;
        }
        new CsatRetryDialogFragment().show(fragmentManager, "CsatRetryDialogFragment");
        dismiss();
    }

    public static final void a(final CsatRatingDialogFragment csatRatingDialogFragment, View view, boolean z) {
        Intrinsics.checkNotNullParameter(csatRatingDialogFragment, "this$0");
        if (z) {
            new Handler().postDelayed(new Runnable() { // from class: co.ujet.android.app.csat.rating.CsatRatingDialogFragment$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    CsatRatingDialogFragment.a(this.f$0);
                }
            }, 300L);
        }
    }

    public static final void a(CsatRatingDialogFragment csatRatingDialogFragment) {
        Intrinsics.checkNotNullParameter(csatRatingDialogFragment, "this$0");
        ViewGroup viewGroup = csatRatingDialogFragment.t;
        ScrollView scrollView = viewGroup != null ? (ScrollView) viewGroup.findViewById(R.id.ujet_scroll_view) : null;
        if (scrollView != null) {
            scrollView.scrollTo(0, scrollView.getBottom());
        }
    }

    public static final void a(CsatRatingDialogFragment csatRatingDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(csatRatingDialogFragment, "this$0");
        CsatRatingPresenter csatRatingPresenter = csatRatingDialogFragment.o;
        if (csatRatingPresenter != null) {
            csatRatingPresenter.a.getRateRepository().a();
            if (csatRatingPresenter.c.isActive()) {
                csatRatingPresenter.c.a();
            }
        }
    }

    public static final void a(CsatRatingDialogFragment csatRatingDialogFragment, RatingBar ratingBar, float f, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(csatRatingDialogFragment, "this$0");
        CsatRatingPresenter csatRatingPresenter = csatRatingDialogFragment.o;
        if (csatRatingPresenter == null || csatRatingPresenter.f == (i = (int) f)) {
            return;
        }
        csatRatingPresenter.f = i;
        if (csatRatingPresenter.e != null) {
            csatRatingPresenter.b();
        }
    }

    public final void a(ViewGroup viewGroup) {
        if (this.v == viewGroup) {
            return;
        }
        ViewGroup viewGroup2 = this.r;
        if (viewGroup2 != null) {
            if (viewGroup.getParent() == null) {
                viewGroup2.addView(viewGroup);
            }
            int childCount = viewGroup2.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup2.getChildAt(i);
                if (childAt == viewGroup) {
                    childAt.setVisibility(0);
                    UjetStyle ujetStyleO = O();
                    Intrinsics.checkNotNullExpressionValue(childAt, "child");
                    UjetViewStyler.styleDialogBackground(ujetStyleO, childAt);
                } else {
                    childAt.setVisibility(8);
                }
            }
        }
        this.v = viewGroup;
    }

    public final void a(RatingViewHolder ratingViewHolder, Agent agent) {
        if (agent == null) {
            ratingViewHolder.agentAvatar.setImageResource(R.drawable.ujet_agent_sample);
        } else {
            Graffiti.INSTANCE.with(getActivity()).from(agent.getAvatarUrl()).fallback(R.drawable.ujet_agent_sample).into(ratingViewHolder.agentAvatar);
        }
    }

    public final void a(RatingViewHolder ratingViewHolder, int i) {
        ratingViewHolder.ratingBar.setRating(i);
        if (i > 0) {
            String string = getResources().getString(E[i - 1]);
            Intrinsics.checkNotNullExpressionValue(string, "resources.getString(RATI…CORE_STRINGS[rating - 1])");
            ratingViewHolder.ratingTitle.setText(string);
            UjetViewStyler.styleSecondaryText(O(), ratingViewHolder.ratingTitle);
            ratingViewHolder.ratingTitle.setImportantForAccessibility(1);
            return;
        }
        ratingViewHolder.ratingTitle.setImportantForAccessibility(2);
    }

    public final void a(RatingViewHolder ratingViewHolder, boolean z) {
        FancyButton fancyButton = ratingViewHolder.submitButton;
        if (fancyButton != null) {
            fancyButton.setEnabled(!z);
        }
        FancyButton fancyButton2 = this.z;
        if (fancyButton2 != null) {
            fancyButton2.setEnabled(!z);
        }
        FancyButton fancyButton3 = ratingViewHolder.submitButton;
        if (fancyButton3 != null) {
            fancyButton3.setIndicatorVisible(z);
        }
    }

    @Override // co.ujet.android.app.csat.rating.CsatRatingContract.View
    public final void a(Agent agent, int i) {
        String displayName;
        RatingViewHolder ratingViewHolder = (RatingViewHolder) this.w.get(this.s);
        if (ratingViewHolder == null) {
            return;
        }
        a(ratingViewHolder, i);
        if (ratingViewHolder.agentName != null) {
            UjetViewStyler.styleSecondaryText(O(), ratingViewHolder.agentName);
            TextView textView = ratingViewHolder.agentName;
            if (agent == null || (displayName = agent.getDisplayName()) == null) {
                displayName = "";
            }
            textView.setText(displayName);
        }
        a(ratingViewHolder, agent);
        ViewGroup viewGroup = this.s;
        if (viewGroup == null) {
            return;
        }
        a(viewGroup);
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        AccessibilityManager accessibilityManager = this.q;
        if (accessibilityManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessibilityManager");
            accessibilityManager = null;
        }
        accessibilityUtil.setupInitialFocus(accessibilityManager, ratingViewHolder.ratingBar);
    }

    @Override // co.ujet.android.app.csat.rating.CsatRatingContract.View
    public final void a(Agent agent, int i, String str, boolean z) {
        if (this.t == null) {
            this.t = g(R.layout.ujet_dialog_rating_feedback);
        }
        RatingViewHolder ratingViewHolder = (RatingViewHolder) this.w.get(this.t);
        if (ratingViewHolder == null) {
            return;
        }
        a(ratingViewHolder, i);
        if (ratingViewHolder.feedback != null) {
            UjetViewStyler.styleSecondaryEditText(O(), ratingViewHolder.feedback);
            if (TextUtils.isEmpty(str)) {
                ratingViewHolder.feedback.setHint(i == 5 ? R.string.ujet_rating_feedback_placeholder_5 : R.string.ujet_rating_feedback_placeholder);
            } else if (!Intrinsics.areEqual(ratingViewHolder.feedback.getText().toString(), str)) {
                ratingViewHolder.feedback.setText(str);
            }
        }
        a(ratingViewHolder, agent);
        a(ratingViewHolder, z);
        ViewGroup viewGroup = this.t;
        if (viewGroup == null) {
            return;
        }
        a(viewGroup);
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        AccessibilityManager accessibilityManager = this.q;
        if (accessibilityManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessibilityManager");
            accessibilityManager = null;
        }
        accessibilityUtil.setupInitialFocus(accessibilityManager, ratingViewHolder.ratingBar);
    }

    @Override // co.ujet.android.app.csat.rating.CsatRatingContract.View
    public final void a(Agent agent, int i, boolean z) {
        if (this.u == null) {
            this.u = g(R.layout.ujet_dialog_rating_sharable);
        }
        RatingViewHolder ratingViewHolder = (RatingViewHolder) this.w.get(this.u);
        if (ratingViewHolder == null) {
            return;
        }
        a(ratingViewHolder, i);
        a(ratingViewHolder, agent);
        a(ratingViewHolder, z);
        ViewGroup viewGroup = this.u;
        if (viewGroup == null) {
            return;
        }
        a(viewGroup);
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        AccessibilityManager accessibilityManager = this.q;
        if (accessibilityManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessibilityManager");
            accessibilityManager = null;
        }
        accessibilityUtil.setupInitialFocus(accessibilityManager, ratingViewHolder.ratingBar);
    }

    @Override // co.ujet.android.app.csat.rating.CsatRatingContract.View
    public final void a(Agent agent) {
        String displayName;
        RatingViewHolder ratingViewHolder = (RatingViewHolder) this.w.get(this.v);
        if (ratingViewHolder == null) {
            return;
        }
        if (ratingViewHolder.agentName != null) {
            UjetViewStyler.styleSecondaryText(O(), ratingViewHolder.agentName);
            TextView textView = ratingViewHolder.agentName;
            if (agent == null || (displayName = agent.getDisplayName()) == null) {
                displayName = "";
            }
            textView.setText(displayName);
        }
        a(ratingViewHolder, agent);
    }
}
