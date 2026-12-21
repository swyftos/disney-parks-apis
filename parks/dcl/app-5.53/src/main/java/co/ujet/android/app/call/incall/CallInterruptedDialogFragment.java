package co.ujet.android.app.call.incall;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.app.common.BaseDialogFragment;
import co.ujet.android.app.common.DialogBuilderImpl;
import co.ujet.android.service.UjetCallService;
import co.ujet.android.ui.button.FancyButton;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lco/ujet/android/app/call/incall/CallInterruptedDialogFragment;", "Lco/ujet/android/app/common/BaseDialogFragment;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CallInterruptedDialogFragment extends BaseDialogFragment {
    public LayoutInflater o;
    public ViewGroup p;
    public String q;
    public Integer r;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/app/call/incall/CallInterruptedDialogFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Keep
    public CallInterruptedDialogFragment() {
    }

    public static final void a(CallInterruptedDialogFragment callInterruptedDialogFragment, View view) {
        Integer num;
        Intrinsics.checkNotNullParameter(callInterruptedDialogFragment, "this$0");
        FragmentActivity activity = callInterruptedDialogFragment.getActivity();
        if (activity == null || (num = callInterruptedDialogFragment.r) == null) {
            return;
        }
        int iIntValue = num.intValue();
        int i = UjetCallService.K;
        UjetCallService.Companion.a(activity, iIntValue, null, false);
        activity.finish();
    }

    public static final void b(CallInterruptedDialogFragment callInterruptedDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(callInterruptedDialogFragment, "this$0");
        FragmentActivity activity = callInterruptedDialogFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void K() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public final ViewGroup g(int i) {
        LayoutInflater layoutInflater = this.o;
        View viewInflate = layoutInflater != null ? layoutInflater.inflate(i, (ViewGroup) null) : null;
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        TextView textView = (TextView) viewGroup.findViewById(R.id.message);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getString(R.string.ujet_call_reconnect_content);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_call_reconnect_content)");
        String str = String.format(string, Arrays.copyOf(new Object[]{this.q}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(HtmlCompat.fromHtml(str, 0));
        textView.setTypeface(O().getTypeFace());
        textView.setTextColor(O().getTextSecondaryColor());
        ((FancyButton) viewGroup.findViewById(R.id.first_button)).setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.call.incall.CallInterruptedDialogFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CallInterruptedDialogFragment.a(this.f$0, view);
            }
        });
        ((FancyButton) viewGroup.findViewById(R.id.second_button)).setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.call.incall.CallInterruptedDialogFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CallInterruptedDialogFragment.b(this.f$0, view);
            }
        });
        return viewGroup;
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.o = LayoutInflater.from(getActivity());
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        LayoutInflater layoutInflater = this.o;
        this.p = g(R.layout.ujet_call_interrupted_dialog);
        DialogBuilderImpl dialogBuilderImpl = new DialogBuilderImpl(this, O());
        dialogBuilderImpl.j = this.p;
        dialogBuilderImpl.h = false;
        dialogBuilderImpl.d = -2;
        dialogBuilderImpl.g = 17;
        return dialogBuilderImpl.a(false).a();
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.p = null;
    }
}
