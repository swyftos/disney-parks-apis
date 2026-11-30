package apptentive.com.android.feedback.ratingdialog;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.d;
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
import apptentive.com.android.feedback.ratings.R;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lapptentive/com/android/feedback/ratingdialog/RatingDialogFragment;", "Landroidx/fragment/app/l;", "Lapptentive/com/android/feedback/ApptentiveActivityInfo;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "Landroid/app/Activity;", "getApptentiveActivityInfo", "()Landroid/app/Activity;", "Lapptentive/com/android/feedback/ratingdialog/RatingDialogViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lapptentive/com/android/feedback/ratingdialog/RatingDialogViewModel;", "viewModel", "apptentive-ratings_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class RatingDialogFragment extends l implements ApptentiveActivityInfo, TraceFieldInterface {
    public Trace _nr_trace;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    public RatingDialogFragment() {
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: apptentive.com.android.feedback.ratingdialog.RatingDialogFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m147invoke() {
                return this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0<x1>() { // from class: apptentive.com.android.feedback.ratingdialog.RatingDialogFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final x1 m148invoke() {
                return (x1) function0.invoke();
            }
        });
        final Function0 function1 = null;
        this.viewModel = s0.b(this, Reflection.getOrCreateKotlinClass(RatingDialogViewModel.class), new Function0<w1>() { // from class: apptentive.com.android.feedback.ratingdialog.RatingDialogFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m149invoke() {
                return s0.a(lazy).getViewModelStore();
            }
        }, new Function0<z5.a>() { // from class: apptentive.com.android.feedback.ratingdialog.RatingDialogFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<u1.c>() { // from class: apptentive.com.android.feedback.ratingdialog.RatingDialogFragment$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final u1.c m151invoke() {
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

    private final RatingDialogViewModel getViewModel() {
        return (RatingDialogViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$4$lambda$1(RatingDialogFragment ratingDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(ratingDialogFragment, "this$0");
        ratingDialogFragment.getViewModel().onRateButton();
        ratingDialogFragment.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$4$lambda$2(RatingDialogFragment ratingDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(ratingDialogFragment, "this$0");
        ratingDialogFragment.getViewModel().onRemindButton();
        ratingDialogFragment.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$4$lambda$3(RatingDialogFragment ratingDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(ratingDialogFragment, "this$0");
        ratingDialogFragment.getViewModel().onDeclineButton();
        ratingDialogFragment.dismiss();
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
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("RatingDialogFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "RatingDialogFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "RatingDialogFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        getViewModel().getDismissInteraction().observe(this, new RatingDialogFragment$sam$androidx_lifecycle_Observer$0(new Function1<Unit, Unit>() { // from class: apptentive.com.android.feedback.ratingdialog.RatingDialogFragment.onCreate.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Unit) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull Unit unit) {
                Intrinsics.checkNotNullParameter(unit, "it");
                RatingDialogFragment.this.dismiss();
            }
        }));
        TraceMachine.exitMethod();
    }

    @SuppressLint({"UseGetLayoutInflater", "InflateParams"})
    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        if (!Apptentive.INSTANCE.isApptentiveActivityInfoCallbackRegistered()) {
            Apptentive.registerApptentiveActivityInfoCallback(this);
        }
        p90.b bVar = new p90.b(requireContext());
        d dVar = new d(requireContext(), R.style.Theme_Apptentive);
        o.f(dVar);
        View viewInflate = LayoutInflater.from(dVar).inflate(R.layout.apptentive_rating_dialog, (ViewGroup) null);
        bVar.P(viewInflate);
        MaterialTextView materialTextViewFindViewById = viewInflate.findViewById(R.id.apptentive_rating_dialog_title);
        String title = getViewModel().getTitle();
        if (title == null) {
            title = "";
        }
        materialTextViewFindViewById.setText(title);
        MaterialTextView materialTextViewFindViewById2 = viewInflate.findViewById(R.id.apptentive_rating_dialog_message);
        String message = getViewModel().getMessage();
        if (message == null) {
            message = "";
        }
        materialTextViewFindViewById2.setText(message);
        MaterialButton materialButtonFindViewById = viewInflate.findViewById(R.id.apptentive_rating_dialog_button);
        String rateText = getViewModel().getRateText();
        if (rateText == null) {
            rateText = "";
        }
        materialButtonFindViewById.setText(rateText);
        materialButtonFindViewById.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.ratingdialog.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RatingDialogFragment.onCreateDialog$lambda$4$lambda$1(this.a, view);
            }
        });
        MaterialButton materialButtonFindViewById2 = viewInflate.findViewById(R.id.apptentive_rating_dialog_remind_button);
        String remindText = getViewModel().getRemindText();
        if (remindText == null) {
            remindText = "";
        }
        materialButtonFindViewById2.setText(remindText);
        materialButtonFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.ratingdialog.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RatingDialogFragment.onCreateDialog$lambda$4$lambda$2(this.a, view);
            }
        });
        MaterialButton materialButtonFindViewById3 = viewInflate.findViewById(R.id.apptentive_rating_dialog_decline_button);
        String declineText = getViewModel().getDeclineText();
        materialButtonFindViewById3.setText(declineText != null ? declineText : "");
        materialButtonFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.ratingdialog.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RatingDialogFragment.onCreateDialog$lambda$4$lambda$3(this.a, view);
            }
        });
        androidx.appcompat.app.c cVarCreate = bVar.create();
        Intrinsics.checkNotNullExpressionValue(cVarCreate, "MaterialAlertDialogBuild…     }\n        }.create()");
        cVarCreate.setCanceledOnTouchOutside(false);
        return cVarCreate;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }
}
