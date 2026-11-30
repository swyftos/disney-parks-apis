package co.ujet.android.app.common;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.api.ApiManager;
import co.ujet.android.app.chat.MarkdownUtil;
import co.ujet.android.common.util.CustomizableLinkUtil;
import co.ujet.android.common.util.DialogUtil;
import co.ujet.android.common.util.StringUtil;
import co.ujet.android.common.util.TextViewUtil;
import co.ujet.android.commons.util.ResizeTextAccessibilityUtil;
import co.ujet.android.internal.Injection;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.modulemanager.EntryPointFactory;
import co.ujet.android.modulemanager.entrypoints.configuration.Configuration;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.DesignUtil;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import cx.ujet.android.markdown.widgets.MarkdownTextView;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lco/ujet/android/app/common/BaseDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@Instrumented
@SourceDebugExtension({"SMAP\nBaseDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseDialogFragment.kt\nco/ujet/android/app/common/BaseDialogFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,349:1\n1#2:350\n*E\n"})
public abstract class BaseDialogFragment extends DialogFragment implements TraceFieldInterface {
    public Trace _nr_trace;
    public UjetStyle a;
    public ApiManager b;
    public String c;
    public String d;
    public TextView e;
    public TextView f;
    public MarkdownTextView g;
    public View h;
    public int i;
    public View j;
    public View k;
    public ViewGroup l;
    public boolean m;
    public final BaseDialogFragment$onKeyListener$1 n = new DialogInterface.OnKeyListener() { // from class: co.ujet.android.app.common.BaseDialogFragment$onKeyListener$1
        public boolean a;

        @Override // android.content.DialogInterface.OnKeyListener
        public final boolean onKey(DialogInterface dialog, int i, KeyEvent event) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            Intrinsics.checkNotNullParameter(event, "event");
            if (i == 4 && event.getRepeatCount() == 0) {
                if (event.getAction() == 0) {
                    this.a = true;
                    return true;
                }
                if (event.getAction() == 1 && this.a) {
                    this.b.K();
                    this.a = false;
                    return true;
                }
            }
            return false;
        }
    };

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004¨\u0006\f"}, d2 = {"Lco/ujet/android/app/common/BaseDialogFragment$Companion;", "", "", "ARGS_REQUEST_CODE", "Ljava/lang/String;", "ARGS_REQUEST_KEY", "", "EXIT_TYPE_BACK", "I", "EXIT_TYPE_FINISH", "REQUEST_CODE", "RESULT_CODE", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public void K() {
        dismiss();
    }

    public final void M() {
        if (this.j != null || getDialog() == null) {
            return;
        }
        Dialog dialog = getDialog();
        View viewFindViewById = dialog != null ? dialog.findViewById(R.id.exit) : null;
        this.j = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.common.BaseDialogFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseDialogFragment.a(this.f$0, view);
                }
            });
        }
        X();
    }

    public final UjetStyle O() {
        UjetStyle ujetStyle = this.a;
        if (ujetStyle != null) {
            return ujetStyle;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ujetStyle");
        return null;
    }

    public final void Q() {
        UjetStyle ujetStyle;
        if (this.f == null && this.g == null && getDialog() != null) {
            try {
                Dialog dialog = getDialog();
                MarkdownTextView markdownTextView = dialog != null ? (MarkdownTextView) dialog.findViewById(R.id.description) : null;
                this.g = markdownTextView;
                if (markdownTextView != null) {
                    markdownTextView.setTypeface(O().getTypeFace());
                    Context context = getContext();
                    if (context != null) {
                        markdownTextView.setTextColor(this.m ? O().getDialogTextColor() : O().getTextSecondaryColor());
                        if (this.m) {
                            markdownTextView.setTextSize(ResizeTextAccessibilityUtil.INSTANCE.getMaxFontSize(context) * DesignUtil.pxToSp(context, markdownTextView.getTextSize()));
                        }
                    }
                }
            } catch (ClassCastException unused) {
                Dialog dialog2 = getDialog();
                TextView textView = dialog2 != null ? (TextView) dialog2.findViewById(R.id.description) : null;
                this.f = textView;
                if (textView != null) {
                    textView.setTypeface(O().getTypeFace());
                    Context context2 = getContext();
                    if (context2 != null) {
                        textView.setTextColor(this.m ? O().getDialogTextColor() : O().getTextSecondaryColor());
                        if (this.m) {
                            textView.setTextSize(ResizeTextAccessibilityUtil.INSTANCE.getMaxFontSize(context2) * DesignUtil.pxToSp(context2, textView.getTextSize()));
                        }
                    }
                }
            }
        }
        TextView textView2 = this.f;
        if (textView2 == null && (textView2 = this.g) == null) {
            textView2 = null;
        }
        String str = this.d;
        if (str != null) {
            if (textView2 != null) {
                textView2.setText(" ");
            }
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return;
            }
            TextView textView3 = this.f;
            if (textView3 != null) {
                if (CustomizableLinkUtil.Companion.b(str)) {
                    textView3.setText(CustomizableLinkUtil.Companion.a(str, activity, "after_hours"));
                    textView3.setClickable(true);
                    textView3.setMovementMethod(LinkMovementMethod.getInstance());
                } else if (StringUtil.b(str)) {
                    TextViewUtil.a(textView3, str, "after_hours");
                } else {
                    textView3.setText(MarkdownUtil.a(str));
                }
                Context applicationContext = activity.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
                textView3.setContentDescription(a(applicationContext, textView3.getText().toString()));
            }
            MarkdownTextView markdownTextView2 = this.g;
            if (markdownTextView2 != null) {
                UjetViewStyler ujetViewStyler = UjetViewStyler.INSTANCE;
                UjetStyle ujetStyle2 = this.a;
                if (ujetStyle2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ujetStyle");
                    ujetStyle2 = null;
                }
                ujetViewStyler.styleRemoteChatText(ujetStyle2, markdownTextView2);
                UjetStyle ujetStyle3 = this.a;
                if (ujetStyle3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ujetStyle");
                    ujetStyle = null;
                } else {
                    ujetStyle = ujetStyle3;
                }
                UjetViewStyler.styleRemoteChatLinkText$default(ujetViewStyler, ujetStyle, markdownTextView2, false, 4, null);
                List list = MarkdownUtil.a;
                Context applicationContext2 = activity.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "activity.applicationContext");
                MarkdownUtil.a(applicationContext2, markdownTextView2, str, "after_hours", false, 88);
                Context applicationContext3 = activity.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext3, "activity.applicationContext");
                markdownTextView2.setContentDescription(a(applicationContext3, markdownTextView2.getText().toString()));
            }
        }
    }

    public final void X() {
        View view;
        if (this.h == null && getDialog() != null) {
            Dialog dialog = getDialog();
            this.h = dialog != null ? dialog.findViewById(R.id.header_bar) : null;
        }
        if (this.h != null) {
            TextView textView = this.e;
            if ((textView == null || textView.getVisibility() == 8) && ((view = this.j) == null || view.getVisibility() == 8)) {
                View view2 = this.h;
                if (view2 == null) {
                    return;
                }
                view2.setVisibility(8);
                return;
            }
            View view3 = this.h;
            if (view3 == null) {
                return;
            }
            view3.setVisibility(0);
        }
    }

    @Override // com.newrelic.agent.android.api.v2.TraceFieldInterface
    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    public void a() {
        dismiss();
    }

    public final void d0() {
        TextView textView;
        TextView textView2;
        TextView textView3;
        if (this.e == null && getDialog() != null) {
            Dialog dialog = getDialog();
            if (dialog == null || (textView3 = (TextView) dialog.findViewById(R.id.titleTextView)) == null) {
                textView3 = null;
            } else {
                textView3.setAllCaps(true);
                textView3.setTypeface(O().getTypeFace(), 1);
                textView3.setTextColor(O().getTextPrimaryColor());
                DialogUtil.a(this.c, textView3);
            }
            this.e = textView3;
        }
        String str = this.c;
        if (str == null && (textView2 = this.e) != null) {
            textView2.setVisibility(8);
        } else if (str != null && (textView = this.e) != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            String upperCase = str.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            textView.setText(upperCase != null ? MarkdownUtil.a(upperCase) : null);
            TextView textView4 = this.e;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
        }
        X();
    }

    public boolean isActive() {
        return isAdded();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        FragmentActivity context2 = getActivity();
        if (context2 == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(context2, "context");
        this.a = UjetStyle.INSTANCE.getInstance(context2, (Configuration) EntryPointFactory.INSTANCE.provideEntryPoint(Configuration.class));
        this.b = Injection.a(context2);
        Injection.m(context2);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
        Logger.a("onCancel %s", getClass().getSimpleName());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("BaseDialogFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "BaseDialogFragment#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "BaseDialogFragment#onCreate", null);
        }
        super.onCreate(bundle);
        FragmentActivity context = getActivity();
        if (context != null) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.a = UjetStyle.INSTANCE.getInstance(context, (Configuration) EntryPointFactory.INSTANCE.provideEntryPoint(Configuration.class));
            this.b = Injection.a(context);
            Injection.m(context);
        }
        Logger.a("onCreate %s", getClass().getSimpleName());
        TraceMachine.exitMethod();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Logger.a("onDestroy %s", getClass().getSimpleName());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.j = null;
        this.k = null;
        this.l = null;
        Logger.a("onDestroyView %s", getClass().getSimpleName());
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Logger.a("onPause %s", getClass().getSimpleName());
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        FragmentActivity context = getActivity();
        if (context != null) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.a = UjetStyle.INSTANCE.getInstance(context, (Configuration) EntryPointFactory.INSTANCE.provideEntryPoint(Configuration.class));
            this.b = Injection.a(context);
            Injection.m(context);
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(this.n);
        }
        Logger.a("onResume %s", getClass().getSimpleName());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        d0();
        Q();
        M();
        Logger.a("onStart %s", getClass().getSimpleName());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        Logger.a("onStop %s", getClass().getSimpleName());
    }

    public final String a(Context context, String str) {
        String str2 = this.c;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            return str;
        }
        return DialogUtil.a(context) + " " + str;
    }

    public static final void a(BaseDialogFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if ((this$0.i & 1) <= 0) {
            this$0.K();
            return;
        }
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }
}
