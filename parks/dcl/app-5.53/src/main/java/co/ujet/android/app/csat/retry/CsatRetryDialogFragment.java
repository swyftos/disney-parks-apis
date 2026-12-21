package co.ujet.android.app.csat.retry;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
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
import co.ujet.android.app.csat.sucess.CsatSuccessDialogFragment;
import co.ujet.android.common.util.DialogUtil;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.model.Communication;
import co.ujet.android.internal.Injection;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/app/csat/retry/CsatRetryDialogFragment;", "Lco/ujet/android/app/common/BaseDialogFragment;", "Lco/ujet/android/app/csat/retry/CsatRetryContract$View;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CsatRetryDialogFragment extends BaseDialogFragment implements CsatRetryContract.View {
    public CsatRetryPresenter o;
    public FancyButton p;
    public OnCsatRatingListener q;
    public TextView r;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/app/csat/retry/CsatRetryDialogFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public static final void b(CsatRetryDialogFragment csatRetryDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(csatRetryDialogFragment, "this$0");
        CsatRetryPresenter csatRetryPresenter = csatRetryDialogFragment.o;
        if (csatRetryPresenter != null) {
            csatRetryPresenter.a.getRateRepository().a();
            if (csatRetryPresenter.c.isActive()) {
                csatRetryPresenter.c.a();
            }
        }
    }

    @Override // co.ujet.android.app.csat.retry.CsatRetryContract.View
    public final void D() {
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager == null || !isAdded()) {
            return;
        }
        dismiss();
        new CsatSuccessDialogFragment().show(fragmentManager, "CsatSuccessDialogFragment");
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void K() {
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment, co.ujet.android.app.call.inappivr.incall.InAppIvrCallContract.View
    public final void a() {
        OnCsatRatingListener onCsatRatingListener = this.q;
        if (onCsatRatingListener != null) {
            onCsatRatingListener.S1();
        }
    }

    @Override // co.ujet.android.app.csat.retry.CsatRetryContract.View
    public final void e(boolean z) {
        TextView textView;
        if (!z && (textView = this.r) != null) {
            AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
            FragmentActivity activity = getActivity();
            Object systemService = activity != null ? activity.getSystemService("accessibility") : null;
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            accessibilityUtil.setupInitialFocus((AccessibilityManager) systemService, textView);
        }
        FancyButton fancyButton = this.p;
        if (fancyButton != null) {
            fancyButton.setEnabled(!z);
        }
        FancyButton fancyButton2 = this.p;
        if (fancyButton2 != null) {
            fancyButton2.setIndicatorVisible(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        try {
            this.q = (OnCsatRatingListener) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context + " should implement OnCsatRatingListener");
        }
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
        LocalRepository localRepositoryJ = Injection.j(contextRequireContext);
        ApiManager apiManager = this.b;
        if (apiManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apiManager");
            apiManager = null;
        }
        this.o = new CsatRetryPresenter(localRepositoryJ, apiManager, this);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        DialogBuilderImpl dialogBuilderImpl = new DialogBuilderImpl(this, O());
        dialogBuilderImpl.k = R.layout.ujet_dialog_rating_resend;
        dialogBuilderImpl.d = -2;
        dialogBuilderImpl.g = 17;
        Dialog dialogA = dialogBuilderImpl.a(false).a();
        TextView textView = (TextView) dialogA.findViewById(R.id.title);
        UjetStyle ujetStyleO = O();
        Intrinsics.checkNotNullExpressionValue(textView, "this");
        UjetViewStyler.overrideTypeface(ujetStyleO, textView);
        UjetViewStyler.stylePrimaryText(O(), textView);
        DialogUtil.a(textView.getText().toString(), textView);
        this.r = textView;
        View viewFindViewById = dialogA.findViewById(R.id.ujet_rating_skip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "dialog.findViewById(R.id.ujet_rating_skip)");
        FancyButton fancyButton = (FancyButton) viewFindViewById;
        UjetViewStyler.styleInvertedButton(O(), fancyButton);
        FancyButton fancyButton2 = (FancyButton) dialogA.findViewById(R.id.ujet_rating_resend);
        if (fancyButton2 != null) {
            fancyButton2.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.csat.retry.CsatRetryDialogFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CsatRetryDialogFragment.a(this.f$0, view);
                }
            });
            UjetViewStyler.stylePrimaryButton(O(), fancyButton2);
        } else {
            fancyButton2 = null;
        }
        this.p = fancyButton2;
        TextView textView2 = (TextView) dialogA.findViewById(R.id.description);
        UjetStyle ujetStyleO2 = O();
        Intrinsics.checkNotNullExpressionValue(textView2, "this");
        UjetViewStyler.overrideTypeface(ujetStyleO2, textView2);
        UjetViewStyler.styleSecondaryText(O(), textView2);
        fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.csat.retry.CsatRetryDialogFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CsatRetryDialogFragment.b(this.f$0, view);
            }
        });
        return dialogA;
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.p = null;
        this.q = null;
        this.r = null;
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onResume() {
        super.onResume();
        CsatRetryPresenter csatRetryPresenter = this.o;
        if (csatRetryPresenter != null) {
            csatRetryPresenter.a();
        }
    }

    public static final void a(CsatRetryDialogFragment csatRetryDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(csatRetryDialogFragment, "this$0");
        final CsatRetryPresenter csatRetryPresenter = csatRetryDialogFragment.o;
        if (csatRetryPresenter != null) {
            if (csatRetryPresenter.c.isActive()) {
                csatRetryPresenter.c.e(true);
            }
            csatRetryPresenter.f = csatRetryPresenter.e < 5 ? csatRetryPresenter.f : "";
            final Communication communication = csatRetryPresenter.d;
            if (communication != null) {
                csatRetryPresenter.b.a(communication.getA(), communication.getId(), new RatingRequest(Integer.valueOf(csatRetryPresenter.e), csatRetryPresenter.f), new ApiCallback<RatingResponse>() { // from class: co.ujet.android.app.csat.retry.CsatRetryPresenter$resend$1$1
                    @Override // co.ujet.android.api.lib.ApiCallback
                    public final void a(HttpRequest httpRequest, Throwable th) {
                        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                        Intrinsics.checkNotNullParameter(th, "throwable");
                        Logger.b(th, "Rate send error [%s %d]", communication.getA(), Integer.valueOf(communication.getId()));
                        CsatRetryPresenter csatRetryPresenter2 = csatRetryPresenter;
                        if (csatRetryPresenter2.c.isActive()) {
                            csatRetryPresenter2.c.e(false);
                        }
                    }

                    @Override // co.ujet.android.api.lib.ApiCallback
                    public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                        Intrinsics.checkNotNullParameter(apiResponse, "response");
                        int i = apiResponse.a;
                        if (i == 200) {
                            Logger.d("Rate send success [%s %d]", communication.getA(), Integer.valueOf(communication.getId()));
                        } else {
                            Logger.f("Rate send error with code %d [%s %d]", Integer.valueOf(i), communication.getA(), Integer.valueOf(communication.getId()));
                        }
                        CsatRetryPresenter csatRetryPresenter2 = csatRetryPresenter;
                        csatRetryPresenter2.a.getRateRepository().a();
                        if (csatRetryPresenter2.c.isActive()) {
                            csatRetryPresenter2.c.D();
                        }
                    }
                });
            }
        }
    }
}
