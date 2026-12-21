package co.ujet.android.app.common;

import android.R;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.os.BundleKt;
import androidx.fragment.app.DialogFragment;
import co.ujet.android.common.util.DialogUtil;
import co.ujet.android.modulemanager.EntryPointFactory;
import co.ujet.android.modulemanager.entrypoints.configuration.Configuration;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lco/ujet/android/app/common/BasicAlertDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "Companion", "Result", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@Instrumented
@SourceDebugExtension({"SMAP\nBasicAlertDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicAlertDialogFragment.kt\nco/ujet/android/app/common/BasicAlertDialogFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,176:1\n1#2:177\n*E\n"})
public final class BasicAlertDialogFragment extends DialogFragment implements TraceFieldInterface {
    public static final Companion a = new Companion();
    public Trace _nr_trace;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0004¨\u0006\u000b"}, d2 = {"Lco/ujet/android/app/common/BasicAlertDialogFragment$Companion;", "", "", "ARG_CANCELABLE", "Ljava/lang/String;", "ARG_MESSAGE", "ARG_NEGATIVE_BUTTON", "ARG_POSITIVE_BUTTON", "ARG_REQUEST_KEY", "ARG_TITLE", "KEY_RESULT", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
        public static Result a(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "fragmentResultBundle");
            Serializable serializable = bundle.getSerializable("KEY_RESULT");
            if (serializable == null) {
                throw new IllegalArgumentException("getResult(Bundle) called with a bundle that is not obtained from the fragment result of BasicAlertDialogFragment");
            }
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type co.ujet.android.app.common.BasicAlertDialogFragment.Result");
            return (Result) serializable;
        }

        public static BasicAlertDialogFragment a(String str, String str2, String str3, String str4, int i) {
            Companion companion = BasicAlertDialogFragment.a;
            boolean z = (i & 32) != 0;
            Intrinsics.checkNotNullParameter(str2, "message");
            BasicAlertDialogFragment basicAlertDialogFragment = new BasicAlertDialogFragment();
            basicAlertDialogFragment.setArguments(BundleKt.bundleOf(new Pair[]{TuplesKt.to("ARG_REQUEST_KEY", (Object) null), TuplesKt.to("ARG_TITLE", str), TuplesKt.to("ARG_MESSAGE", str2), TuplesKt.to("ARG_POSITIVE_BUTTON", str3), TuplesKt.to("ARG_NEGATIVE_BUTTON", str4), TuplesKt.to("ARG_CANCELABLE", Boolean.valueOf(z))}));
            return basicAlertDialogFragment;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/common/BasicAlertDialogFragment$Result;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public enum Result {
        CANCELED,
        POSITIVE,
        NEGATIVE
    }

    public static final void a(BasicAlertDialogFragment basicAlertDialogFragment, DialogInterface dialogInterface, int i) {
        String string;
        Intrinsics.checkNotNullParameter(basicAlertDialogFragment, "this$0");
        Result result = Result.POSITIVE;
        Bundle arguments = basicAlertDialogFragment.getArguments();
        if (arguments == null || (string = arguments.getString("ARG_REQUEST_KEY")) == null) {
            return;
        }
        basicAlertDialogFragment.getParentFragmentManager().setFragmentResult(string, BundleKt.bundleOf(new Pair[]{TuplesKt.to("KEY_RESULT", result)}));
    }

    public static final void b(BasicAlertDialogFragment basicAlertDialogFragment, DialogInterface dialogInterface, int i) {
        String string;
        Intrinsics.checkNotNullParameter(basicAlertDialogFragment, "this$0");
        Result result = Result.NEGATIVE;
        Bundle arguments = basicAlertDialogFragment.getArguments();
        if (arguments == null || (string = arguments.getString("ARG_REQUEST_KEY")) == null) {
            return;
        }
        basicAlertDialogFragment.getParentFragmentManager().setFragmentResult(string, BundleKt.bundleOf(new Pair[]{TuplesKt.to("KEY_RESULT", result)}));
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        final UjetStyle companion;
        String string;
        String string2;
        String string3;
        String string4;
        Bundle arguments = getArguments();
        setCancelable(arguments != null ? arguments.getBoolean("ARG_CANCELABLE") : true);
        Context context = getContext();
        if (context != null) {
            Intrinsics.checkNotNullParameter(context, "context");
            companion = UjetStyle.INSTANCE.getInstance(context, (Configuration) EntryPointFactory.INSTANCE.provideEntryPoint(Configuration.class));
        } else {
            companion = null;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string4 = arguments2.getString("ARG_TITLE")) != null) {
            Context context2 = builder.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            Intrinsics.checkNotNullExpressionValue(string4, "it");
            TextView textViewA = DialogUtil.a(context2, string4);
            builder.setCustomTitle(textViewA);
            if (companion != null) {
                UjetViewStyler.overrideTypeface(companion, textViewA);
            }
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (string3 = arguments3.getString("ARG_MESSAGE")) != null) {
            builder.setMessage(string3);
        }
        Bundle arguments4 = getArguments();
        if (arguments4 != null && (string2 = arguments4.getString("ARG_POSITIVE_BUTTON")) != null) {
            builder.setPositiveButton(string2, new DialogInterface.OnClickListener() { // from class: co.ujet.android.app.common.BasicAlertDialogFragment$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    BasicAlertDialogFragment.a(this.f$0, dialogInterface, i);
                }
            });
        }
        Bundle arguments5 = getArguments();
        if (arguments5 != null && (string = arguments5.getString("ARG_NEGATIVE_BUTTON")) != null) {
            builder.setNegativeButton(string, new DialogInterface.OnClickListener() { // from class: co.ujet.android.app.common.BasicAlertDialogFragment$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    BasicAlertDialogFragment.b(this.f$0, dialogInterface, i);
                }
            });
        }
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            arguments6.getBoolean("ARG_CANCELABLE");
            builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: co.ujet.android.app.common.BasicAlertDialogFragment$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    BasicAlertDialogFragment.a(this.f$0, dialogInterface);
                }
            });
        }
        final AlertDialog alertDialogCreate = builder.create();
        DialogUtil.a(alertDialogCreate.getWindow());
        alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: co.ujet.android.app.common.BasicAlertDialogFragment$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                BasicAlertDialogFragment.a(companion, alertDialogCreate, dialogInterface);
            }
        });
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "dialog");
        return alertDialogCreate;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public static final void a(BasicAlertDialogFragment basicAlertDialogFragment, DialogInterface dialogInterface) {
        String string;
        Intrinsics.checkNotNullParameter(basicAlertDialogFragment, "this$0");
        Result result = Result.CANCELED;
        Bundle arguments = basicAlertDialogFragment.getArguments();
        if (arguments == null || (string = arguments.getString("ARG_REQUEST_KEY")) == null) {
            return;
        }
        basicAlertDialogFragment.getParentFragmentManager().setFragmentResult(string, BundleKt.bundleOf(new Pair[]{TuplesKt.to("KEY_RESULT", result)}));
    }

    public static final void a(UjetStyle ujetStyle, AlertDialog alertDialog, DialogInterface dialogInterface) {
        if (ujetStyle != null) {
            TextView textView = (TextView) alertDialog.findViewById(R.id.message);
            if (textView != null) {
                Intrinsics.checkNotNullExpressionValue(textView, "findViewById<TextView>(android.R.id.message)");
                UjetViewStyler.overrideTypeface(ujetStyle, textView);
            }
            Button button = alertDialog.getButton(-1);
            if (button != null) {
                button.setTypeface(ujetStyle.getTypeFace());
            }
            Button button2 = alertDialog.getButton(-2);
            if (button2 == null) {
                return;
            }
            button2.setTypeface(ujetStyle.getTypeFace());
        }
    }
}
