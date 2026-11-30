package ak;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SuppressLint({"ValidFragment"})
@Instrumented
public final class hj extends DialogFragment implements TraceFieldInterface {

    @NotNull
    public final cj.c a = new cj.c("DialogManager");

    @Nullable
    public View b;

    @Nullable
    public View c;

    @Nullable
    public TextView d;

    @Nullable
    public ProgressBar e;

    @Nullable
    public ProgressBar f;

    @Nullable
    public ImageView g;

    @Nullable
    public TextView h;

    @Nullable
    public View i;

    @Nullable
    public Button j;

    @Nullable
    public Button k;

    @Nullable
    public sj l;

    @Nullable
    public si m;

    @Nullable
    public ek n;
    public Trace o;

    public static final void c(dj djVar, View view) {
        Intrinsics.checkNotNullParameter(djVar, "$config");
        djVar.b.invoke();
    }

    public static final void d(hj hjVar) {
        Intrinsics.checkNotNullParameter(hjVar, "this$0");
        hjVar.dismiss();
    }

    public static final void e(hj hjVar, Dialog dialog, DialogInterface dialogInterface) {
        Unit unit;
        Intrinsics.checkNotNullParameter(hjVar, "this$0");
        si siVar = hjVar.m;
        if (siVar != null) {
            siVar.invoke();
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            dialog.dismiss();
        }
    }

    public static void g(Button button, final dj djVar) {
        Unit unit;
        if (djVar != null) {
            if (button != null) {
                button.setText(djVar.a);
            }
            if (button != null) {
                button.setOnClickListener(new View.OnClickListener() { // from class: ak.fj
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        hj.c(djVar, view);
                    }
                });
            }
            if (button != null) {
                button.setVisibility(0);
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit != null || button == null) {
            return;
        }
        button.setVisibility(8);
    }

    @Nullable
    public final Object a(@NotNull Activity activity, @NotNull ek ekVar, @NotNull ContinuationImpl continuationImpl) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuationImpl));
        if (!isAdded()) {
            this.n = ekVar;
            show(activity.getFragmentManager(), "ContentSquare Dialog");
            ekVar.a(new fi(this));
            this.m = new si(safeContinuation);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? orThrow : Unit.INSTANCE;
    }

    public final void b() {
        View view = this.b;
        if (view != null) {
            view.postDelayed(new Runnable() { // from class: ak.gj
                @Override // java.lang.Runnable
                public final void run() {
                    hj.d(this.a);
                }
            }, 1500L);
        }
    }

    @Override // android.app.DialogFragment
    public final void dismiss() {
        this.l = null;
        TextView textView = this.d;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.h;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        View view = this.i;
        if (view != null) {
            view.setVisibility(8);
        }
        Button button = this.j;
        if (button != null) {
            button.setVisibility(8);
        }
        Button button2 = this.k;
        if (button2 != null) {
            button2.setVisibility(8);
        }
        ProgressBar progressBar = this.e;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        ProgressBar progressBar2 = this.f;
        if (progressBar2 != null) {
            progressBar2.setVisibility(8);
        }
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ProgressBar progressBar3 = this.e;
        if (progressBar3 != null) {
            progressBar3.setProgress(0);
        }
        if (isAdded()) {
            try {
                super.dismiss();
            } catch (IllegalStateException e) {
                wd.a(this.a, "Dismiss of DialogManager failed", e);
            }
        }
    }

    public final void f(sj sjVar) {
        this.l = sjVar;
        kk kkVar = sjVar.a;
        if (kkVar instanceof kk.a) {
            TextView textView = this.d;
            if (textView != null) {
                textView.setText(((kk.a) kkVar).a);
            }
        } else if (kkVar instanceof kk.b) {
            TextView textView2 = this.d;
            if (textView2 != null) {
                textView2.setText(((kk.b) kkVar).a);
            }
        } else {
            TextView textView3 = this.d;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
        }
        TextView textView4 = this.d;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
        kk kkVar2 = sjVar.b;
        if (kkVar2 instanceof kk.a) {
            TextView textView5 = this.h;
            if (textView5 != null) {
                textView5.setText(((kk.a) kkVar2).a);
            }
        } else if (kkVar2 instanceof kk.b) {
            TextView textView6 = this.h;
            if (textView6 != null) {
                textView6.setText(((kk.b) kkVar2).a);
            }
        } else {
            TextView textView7 = this.h;
            if (textView7 != null) {
                textView7.setVisibility(8);
            }
        }
        TextView textView8 = this.h;
        if (textView8 != null) {
            textView8.setVisibility(0);
        }
        s1 s1Var = sjVar.c;
        if (s1Var instanceof s1.a) {
            ProgressBar progressBar = this.e;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
            ImageView imageView = this.g;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ProgressBar progressBar2 = this.f;
            if (progressBar2 != null) {
                progressBar2.setVisibility(0);
            }
        } else if (s1Var instanceof s1.c) {
            ProgressBar progressBar3 = this.f;
            if (progressBar3 != null) {
                progressBar3.setVisibility(8);
            }
            ImageView imageView2 = this.g;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            ProgressBar progressBar4 = this.e;
            if (progressBar4 != null) {
                progressBar4.setVisibility(0);
            }
            ProgressBar progressBar5 = this.e;
            if (progressBar5 != null) {
                progressBar5.setProgress(((s1.c) s1Var).a);
            }
        } else if (s1Var instanceof s1.b) {
            ProgressBar progressBar6 = this.e;
            if (progressBar6 != null) {
                progressBar6.setVisibility(8);
            }
            ProgressBar progressBar7 = this.f;
            if (progressBar7 != null) {
                progressBar7.setVisibility(8);
            }
            ImageView imageView3 = this.g;
            if (imageView3 != null) {
                imageView3.setVisibility(0);
            }
            ImageView imageView4 = this.g;
            if (imageView4 != null) {
                imageView4.setImageResource(((s1.b) s1Var).a);
            }
        } else {
            ProgressBar progressBar8 = this.e;
            if (progressBar8 != null) {
                progressBar8.setVisibility(8);
            }
            ProgressBar progressBar9 = this.f;
            if (progressBar9 != null) {
                progressBar9.setVisibility(8);
            }
            ImageView imageView5 = this.g;
            if (imageView5 != null) {
                imageView5.setVisibility(8);
            }
        }
        dj djVar = sjVar.d;
        dj djVar2 = sjVar.e;
        g(this.j, djVar);
        g(this.k, djVar2);
        if (djVar == null && djVar2 == null) {
            View view = this.i;
            if (view != null) {
                view.setVisibility(8);
            }
        } else {
            View view2 = this.i;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        }
        View view3 = this.c;
        if (view3 == null) {
            return;
        }
        view3.setVisibility(0);
    }

    @Override // android.app.DialogFragment
    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        final Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        setCancelable(false);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: ak.ej
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                hj.e(this.a, dialogOnCreateDialog, dialogInterface);
            }
        });
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "super.onCreateDialog(sav…)\n            }\n        }");
        return dialogOnCreateDialog;
    }

    @Override // android.app.Fragment
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        try {
            TraceMachine.enterMethod(this.o, "r1#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "r1#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View viewInflate = layoutInflater.cloneInContext(new ContextThemeWrapper(layoutInflater.getContext(), uh.q.contentsquare_AppTheme)).inflate(uh.o.contentsquare_dialog, viewGroup, true);
        View viewFindViewById = viewInflate.findViewById(uh.n.dialog_container);
        viewFindViewById.setVisibility(4);
        this.c = viewFindViewById;
        this.d = (TextView) viewInflate.findViewById(uh.n.title);
        this.e = (ProgressBar) viewInflate.findViewById(uh.n.linear_progress_bar);
        this.f = (ProgressBar) viewInflate.findViewById(uh.n.circular_progress_bar);
        this.g = (ImageView) viewInflate.findViewById(uh.n.icon);
        this.h = (TextView) viewInflate.findViewById(uh.n.summary);
        this.i = viewInflate.findViewById(uh.n.buttons_container);
        this.j = (Button) viewInflate.findViewById(uh.n.primary_button);
        this.k = (Button) viewInflate.findViewById(uh.n.secondary_button);
        this.b = viewInflate;
        sj sjVar = this.l;
        if (sjVar != null) {
            f(sjVar);
        }
        View view = this.b;
        TraceMachine.exitMethod();
        return view;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public final void onDetach() {
        super.onDetach();
        ek ekVar = this.n;
        if (ekVar != null) {
            ekVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.DialogFragment, android.app.Fragment
    public void onStart() {
        super.onStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.DialogFragment, android.app.Fragment
    public void onStop() {
        super.onStop();
    }
}
