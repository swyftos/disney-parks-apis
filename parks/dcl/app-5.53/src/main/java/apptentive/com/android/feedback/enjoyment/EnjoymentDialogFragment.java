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
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import apptentive.com.android.core.LiveEvent;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.ApptentiveActivityInfo;
import apptentive.com.android.feedback.utils.StringUtilsKt;
import apptentive.com.android.ui.ThemeHelperKt;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textview.MaterialTextView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: EnjoymentDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0014\u001a\u0004\u0018\u00010\rH\u0017J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lapptentive/com/android/feedback/enjoyment/EnjoymentDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "Lapptentive/com/android/feedback/ApptentiveActivityInfo;", "()V", "viewModel", "Lapptentive/com/android/feedback/enjoyment/EnjoymentDialogViewModel;", "getViewModel", "()Lapptentive/com/android/feedback/enjoyment/EnjoymentDialogViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "finishActivity", "", "arguments", "Landroid/os/Bundle;", "getApptentiveActivityInfo", "Landroid/app/Activity;", "onCancel", "dialog", "Landroid/content/DialogInterface;", "onCreate", "savedInstanceState", "onCreateDialog", "Landroid/app/Dialog;", "onDismiss", "apptentive-enjoyment-dialog_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class EnjoymentDialogFragment extends DialogFragment implements ApptentiveActivityInfo, TraceFieldInterface {
    public Trace _nr_trace;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public EnjoymentDialogFragment() {
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: apptentive.com.android.feedback.enjoyment.EnjoymentDialogFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m81invoke() {
                return this;
            }
        };
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(EnjoymentDialogViewModel.class), new Function0<ViewModelStore>() { // from class: apptentive.com.android.feedback.enjoyment.EnjoymentDialogFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelStore m82invoke() {
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function0.invoke()).getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: apptentive.com.android.feedback.enjoyment.EnjoymentDialogFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelProvider.Factory m83invoke() {
                Object objInvoke = function0.invoke();
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = objInvoke instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) objInvoke : null;
                ViewModelProvider.Factory defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory() : null;
                if (defaultViewModelProviderFactory == null) {
                    defaultViewModelProviderFactory = this.getDefaultViewModelProviderFactory();
                }
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "(ownerProducer() as? Has…tViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
    }

    private final EnjoymentDialogViewModel getViewModel() {
        return (EnjoymentDialogViewModel) this.viewModel.getValue();
    }

    @SuppressLint({"UseGetLayoutInflater", "InflateParams"})
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        if (!Apptentive.INSTANCE.isApptentiveActivityInfoCallbackRegistered()) {
            Apptentive.registerApptentiveActivityInfoCallback(this);
        }
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(requireContext());
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(requireContext(), R.style.Theme_Apptentive);
        ThemeHelperKt.overrideTheme(contextThemeWrapper);
        View viewInflate = LayoutInflater.from(contextThemeWrapper).inflate(R.layout.apptentive_enjoyment_dialog, (ViewGroup) null);
        MaterialTextView materialTextViewFindViewById = viewInflate.findViewById(R.id.apptentive_enjoyment_dialog_title);
        materialTextViewFindViewById.setText(getViewModel().getTitle());
        if (StringUtilsKt.containsLinks(getViewModel().getTitle())) {
            materialTextViewFindViewById.setMovementMethod(LinkMovementMethod.getInstance());
        }
        MaterialButton materialButtonFindViewById = viewInflate.findViewById(R.id.apptentive_enjoyment_dialog_yes);
        materialButtonFindViewById.setText(getViewModel().getYesText());
        materialButtonFindViewById.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.enjoyment.EnjoymentDialogFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnjoymentDialogFragment.onCreateDialog$lambda$5$lambda$1(this.f$0, view);
            }
        });
        MaterialButton materialButtonFindViewById2 = viewInflate.findViewById(R.id.apptentive_enjoyment_dialog_no);
        materialButtonFindViewById2.setText(getViewModel().getNoText());
        materialButtonFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.enjoyment.EnjoymentDialogFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnjoymentDialogFragment.onCreateDialog$lambda$5$lambda$2(this.f$0, view);
            }
        });
        MaterialButton materialButtonFindViewById3 = viewInflate.findViewById(R.id.apptentive_enjoyment_dialog_yes_alternate);
        materialButtonFindViewById3.setText(getViewModel().getYesText());
        materialButtonFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.enjoyment.EnjoymentDialogFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnjoymentDialogFragment.onCreateDialog$lambda$5$lambda$3(this.f$0, view);
            }
        });
        MaterialButton materialButtonFindViewById4 = viewInflate.findViewById(R.id.apptentive_enjoyment_dialog_no_alternate);
        materialButtonFindViewById4.setText(getViewModel().getNoText());
        materialButtonFindViewById4.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.enjoyment.EnjoymentDialogFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnjoymentDialogFragment.onCreateDialog$lambda$5$lambda$4(this.f$0, view);
            }
        });
        materialAlertDialogBuilder.setView(viewInflate);
        AlertDialog alertDialogCreate = materialAlertDialogBuilder.create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "MaterialAlertDialogBuild…gView)\n        }.create()");
        alertDialogCreate.setCanceledOnTouchOutside(false);
        return alertDialogCreate;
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

    public void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("EnjoymentDialogFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "EnjoymentDialogFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "EnjoymentDialogFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        LiveEvent<Unit> dismissInteraction = getViewModel().getDismissInteraction();
        final Function1<Unit, Unit> function1 = new Function1<Unit, Unit>() { // from class: apptentive.com.android.feedback.enjoyment.EnjoymentDialogFragment.onCreate.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Unit) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Unit unit) {
                EnjoymentDialogFragment.this.dismiss();
            }
        };
        dismissInteraction.observe(this, new Observer() { // from class: apptentive.com.android.feedback.enjoyment.EnjoymentDialogFragment$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                EnjoymentDialogFragment.onCreate$lambda$7(function1, obj);
            }
        });
        TraceMachine.exitMethod();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$7(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        getViewModel().onCancel();
        super.onCancel(dialog);
        finishActivity(getArguments());
    }

    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        getViewModel().onDismiss();
        super.onDismiss(dialog);
    }

    @Override // apptentive.com.android.feedback.ApptentiveActivityInfo
    public Activity getApptentiveActivityInfo() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity()");
        return fragmentActivityRequireActivity;
    }

    private final void finishActivity(Bundle arguments) {
        if (arguments == null || !arguments.getBoolean("IS_SDK_HOST_ACTIVITY") || requireActivity().isFinishing()) {
            return;
        }
        requireActivity().finish();
    }
}
