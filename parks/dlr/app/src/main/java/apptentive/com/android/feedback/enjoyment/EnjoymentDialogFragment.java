package apptentive.com.android.feedback.enjoyment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.l;
import androidx.fragment.app.r;
import androidx.fragment.app.s0;
import androidx.lifecycle.s;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import androidx.lifecycle.x1;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.ApptentiveActivityInfo;
import apptentive.com.android.feedback.utils.StringUtilsKt;
import apptentive.com.android.ui.o;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\tJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lapptentive/com/android/feedback/enjoyment/EnjoymentDialogFragment;", "Landroidx/fragment/app/l;", "Lapptentive/com/android/feedback/ApptentiveActivityInfo;", "<init>", "()V", "Landroid/os/Bundle;", "arguments", "", "finishActivity", "(Landroid/os/Bundle;)V", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onCreate", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "onDismiss", "Landroid/app/Activity;", "getApptentiveActivityInfo", "()Landroid/app/Activity;", "Lapptentive/com/android/feedback/enjoyment/EnjoymentDialogViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lapptentive/com/android/feedback/enjoyment/EnjoymentDialogViewModel;", "viewModel", "apptentive-enjoyment-dialog_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class EnjoymentDialogFragment extends l implements ApptentiveActivityInfo, TraceFieldInterface {
    public Trace _nr_trace;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    public EnjoymentDialogFragment() {
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: apptentive.com.android.feedback.enjoyment.EnjoymentDialogFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m82invoke() {
                return this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0<x1>() { // from class: apptentive.com.android.feedback.enjoyment.EnjoymentDialogFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final x1 m83invoke() {
                return (x1) function0.invoke();
            }
        });
        final Function0 function1 = null;
        this.viewModel = s0.b(this, Reflection.getOrCreateKotlinClass(EnjoymentDialogViewModel.class), new Function0<w1>() { // from class: apptentive.com.android.feedback.enjoyment.EnjoymentDialogFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m84invoke() {
                return s0.a(lazy).getViewModelStore();
            }
        }, new Function0<z5.a>() { // from class: apptentive.com.android.feedback.enjoyment.EnjoymentDialogFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            public final z5.a invoke() {
                z5.a aVar;
                Function0 function2 = function1;
                if (function2 != null && (aVar = (z5.a) function2.invoke()) != null) {
                    return aVar;
                }
                s sVarA = s0.a(lazy);
                s sVar = sVarA instanceof s ? sVarA : null;
                return sVar != null ? sVar.getDefaultViewModelCreationExtras() : z5.a.b.c;
            }
        }, new Function0<u1.c>() { // from class: apptentive.com.android.feedback.enjoyment.EnjoymentDialogFragment$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final u1.c m86invoke() {
                u1.c defaultViewModelProviderFactory;
                s sVarA = s0.a(lazy);
                s sVar = sVarA instanceof s ? sVarA : null;
                if (sVar != null && (defaultViewModelProviderFactory = sVar.getDefaultViewModelProviderFactory()) != null) {
                    return defaultViewModelProviderFactory;
                }
                u1.c defaultViewModelProviderFactory2 = this.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory2;
            }
        });
    }

    private final void finishActivity(Bundle arguments) {
        if (arguments == null || !arguments.getBoolean("IS_SDK_HOST_ACTIVITY") || requireActivity().isFinishing()) {
            return;
        }
        requireActivity().finish();
    }

    private final EnjoymentDialogViewModel getViewModel() {
        return (EnjoymentDialogViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$10$lambda$9(Dialog dialog, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(dialog, "$this_apply");
        dialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$5$lambda$1(EnjoymentDialogFragment enjoymentDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(enjoymentDialogFragment, "this$0");
        enjoymentDialogFragment.getViewModel().onYesButton();
        enjoymentDialogFragment.dismiss();
        enjoymentDialogFragment.finishActivity(enjoymentDialogFragment.getArguments());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$5$lambda$2(EnjoymentDialogFragment enjoymentDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(enjoymentDialogFragment, "this$0");
        enjoymentDialogFragment.getViewModel().onNoButton();
        enjoymentDialogFragment.dismiss();
        enjoymentDialogFragment.finishActivity(enjoymentDialogFragment.getArguments());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$5$lambda$3(EnjoymentDialogFragment enjoymentDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(enjoymentDialogFragment, "this$0");
        enjoymentDialogFragment.getViewModel().onYesButton();
        enjoymentDialogFragment.dismiss();
        enjoymentDialogFragment.finishActivity(enjoymentDialogFragment.getArguments());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$5$lambda$4(EnjoymentDialogFragment enjoymentDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(enjoymentDialogFragment, "this$0");
        enjoymentDialogFragment.getViewModel().onNoButton();
        enjoymentDialogFragment.dismiss();
        enjoymentDialogFragment.finishActivity(enjoymentDialogFragment.getArguments());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$8$lambda$7(final androidx.appcompat.app.c cVar, DialogInterface dialogInterface) {
        View decorView;
        Intrinsics.checkNotNullParameter(cVar, "$this_apply");
        Window window = cVar.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.post(new Runnable() { // from class: apptentive.com.android.feedback.enjoyment.a
            @Override // java.lang.Runnable
            public final void run() {
                EnjoymentDialogFragment.onCreateDialog$lambda$8$lambda$7$lambda$6(cVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$8$lambda$7$lambda$6(androidx.appcompat.app.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "$this_apply");
        cVar.setCanceledOnTouchOutside(false);
    }

    @Override // apptentive.com.android.feedback.ApptentiveActivityInfo
    @NotNull
    public Activity getApptentiveActivityInfo() {
        r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity()");
        return rVarRequireActivity;
    }

    public void onCancel(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        getViewModel().onCancel();
        super.onCancel(dialog);
        finishActivity(getArguments());
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("EnjoymentDialogFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "EnjoymentDialogFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "EnjoymentDialogFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        getViewModel().getDismissInteraction().observe(this, new EnjoymentDialogFragment$sam$androidx_lifecycle_Observer$0(new Function1<Unit, Unit>() { // from class: apptentive.com.android.feedback.enjoyment.EnjoymentDialogFragment.onCreate.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Unit) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull Unit unit) {
                Intrinsics.checkNotNullParameter(unit, "it");
                EnjoymentDialogFragment.this.dismiss();
            }
        }));
        TraceMachine.exitMethod();
    }

    @SuppressLint({"UseGetLayoutInflater", "InflateParams"})
    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        try {
            if (!Apptentive.INSTANCE.isApptentiveActivityInfoCallbackRegistered()) {
                Apptentive.registerApptentiveActivityInfoCallback(this);
            }
            p90.b bVar = new p90.b(requireContext());
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(requireContext(), R.style.Theme_Apptentive);
            o.f(dVar);
            View viewInflate = LayoutInflater.from(dVar).inflate(R.layout.apptentive_enjoyment_dialog, (ViewGroup) null);
            MaterialTextView materialTextViewFindViewById = viewInflate.findViewById(R.id.apptentive_enjoyment_dialog_title);
            materialTextViewFindViewById.setText(getViewModel().getTitle());
            if (StringUtilsKt.containsLinks(getViewModel().getTitle())) {
                materialTextViewFindViewById.setMovementMethod(LinkMovementMethod.getInstance());
            }
            MaterialButton materialButtonFindViewById = viewInflate.findViewById(R.id.apptentive_enjoyment_dialog_yes);
            materialButtonFindViewById.setText(getViewModel().getYesText());
            materialButtonFindViewById.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.enjoyment.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EnjoymentDialogFragment.onCreateDialog$lambda$5$lambda$1(this.a, view);
                }
            });
            MaterialButton materialButtonFindViewById2 = viewInflate.findViewById(R.id.apptentive_enjoyment_dialog_no);
            materialButtonFindViewById2.setText(getViewModel().getNoText());
            materialButtonFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.enjoyment.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EnjoymentDialogFragment.onCreateDialog$lambda$5$lambda$2(this.a, view);
                }
            });
            MaterialButton materialButtonFindViewById3 = viewInflate.findViewById(R.id.apptentive_enjoyment_dialog_yes_alternate);
            materialButtonFindViewById3.setText(getViewModel().getYesText());
            materialButtonFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.enjoyment.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EnjoymentDialogFragment.onCreateDialog$lambda$5$lambda$3(this.a, view);
                }
            });
            MaterialButton materialButtonFindViewById4 = viewInflate.findViewById(R.id.apptentive_enjoyment_dialog_no_alternate);
            materialButtonFindViewById4.setText(getViewModel().getNoText());
            materialButtonFindViewById4.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.enjoyment.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EnjoymentDialogFragment.onCreateDialog$lambda$5$lambda$4(this.a, view);
                }
            });
            bVar.P(viewInflate);
            final androidx.appcompat.app.c cVarCreate = bVar.create();
            Intrinsics.checkNotNullExpressionValue(cVarCreate, "MaterialAlertDialogBuild…w)\n            }.create()");
            cVarCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: apptentive.com.android.feedback.enjoyment.f
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    EnjoymentDialogFragment.onCreateDialog$lambda$8$lambda$7(cVarCreate, dialogInterface);
                }
            });
            return cVarCreate;
        } catch (Exception e) {
            fb.d.e(fb.g.a.m(), "Error creating TextModalDialogFragment", e);
            final Dialog dialog = new Dialog(requireContext());
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: apptentive.com.android.feedback.enjoyment.g
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    EnjoymentDialogFragment.onCreateDialog$lambda$10$lambda$9(dialog, dialogInterface);
                }
            });
            return dialog;
        }
    }

    public void onDismiss(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        getViewModel().onDismiss();
        super.onDismiss(dialog);
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }
}
