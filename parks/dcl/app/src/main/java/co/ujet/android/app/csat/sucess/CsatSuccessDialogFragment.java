package co.ujet.android.app.csat.sucess;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import co.ujet.android.R;
import co.ujet.android.app.common.BaseDialogFragment;
import co.ujet.android.app.common.DialogBuilderImpl;
import co.ujet.android.app.csat.OnCsatRatingListener;
import co.ujet.android.internal.Configuration;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/app/csat/sucess/CsatSuccessDialogFragment;", "Lco/ujet/android/app/common/BaseDialogFragment;", "Lco/ujet/android/app/csat/sucess/CsatSuccessContract$View;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CsatSuccessDialogFragment extends BaseDialogFragment implements CsatSuccessContract.View {
    public CsatSuccessPresenter o;
    public OnCsatRatingListener p;
    public final Configuration q = Configuration.Companion.a();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/app/csat/sucess/CsatSuccessDialogFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment, co.ujet.android.app.call.inappivr.incall.InAppIvrCallContract.View
    public final void a() {
        OnCsatRatingListener onCsatRatingListener = this.p;
        if (onCsatRatingListener != null) {
            onCsatRatingListener.U1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.app.common.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        try {
            this.p = (OnCsatRatingListener) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context + " should implement OnCsatRatingListener");
        }
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.o = new CsatSuccessPresenter(this, this.q);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        DialogBuilderImpl dialogBuilderImpl = new DialogBuilderImpl(this, O());
        dialogBuilderImpl.e = dialogBuilderImpl.m.getResources().getString(R.string.ujet_rating_success_title);
        dialogBuilderImpl.k = R.layout.ujet_dialog_rating_success;
        dialogBuilderImpl.d = -2;
        dialogBuilderImpl.g = 17;
        Dialog dialogA = dialogBuilderImpl.a(false).a();
        TextView descriptionTextView = (TextView) dialogA.findViewById(R.id.description);
        UjetStyle ujetStyleO = O();
        Intrinsics.checkNotNullExpressionValue(descriptionTextView, "descriptionTextView");
        UjetViewStyler.overrideTypeface(ujetStyleO, descriptionTextView);
        UjetViewStyler.styleSecondaryText(O(), descriptionTextView);
        ((ImageView) dialogA.findViewById(R.id.circle)).setColorFilter(O().getColorPrimary());
        FancyButton fancyButton = (FancyButton) dialogA.findViewById(R.id.ujet_rate_close_button);
        if (fancyButton != null) {
            if (this.q.r) {
                fancyButton.setVisibility(0);
            }
            fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.csat.sucess.CsatSuccessDialogFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CsatSuccessDialogFragment.a(this.f$0, view);
                }
            });
        }
        return dialogA;
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.p = null;
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        CsatSuccessPresenter csatSuccessPresenter = this.o;
        if (csatSuccessPresenter != null) {
            csatSuccessPresenter.a();
        }
    }

    public static final void a(CsatSuccessDialogFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.a();
    }
}
