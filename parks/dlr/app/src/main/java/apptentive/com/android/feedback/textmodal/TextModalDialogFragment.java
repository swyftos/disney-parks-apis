package apptentive.com.android.feedback.textmodal;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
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
import apptentive.com.android.feedback.notes.R;
import apptentive.com.android.feedback.utils.StringUtilsKt;
import apptentive.com.android.ui.o;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import fb.g;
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
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u000eH\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0011J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\u0018\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010*R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010-R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00062"}, d2 = {"Lapptentive/com/android/feedback/textmodal/TextModalDialogFragment;", "Landroidx/fragment/app/l;", "Lapptentive/com/android/feedback/ApptentiveActivityInfo;", "<init>", "()V", "Landroid/graphics/Bitmap;", "bitmap", "", "setupImage", "(Landroid/graphics/Bitmap;)V", "", "aspectRatio", "addLayoutListener", "(F)V", "Landroid/os/Bundle;", "arguments", "finishActivity", "(Landroid/os/Bundle;)V", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onCreate", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "Landroid/app/Activity;", "getApptentiveActivityInfo", "()Landroid/app/Activity;", "Lapptentive/com/android/feedback/textmodal/TextModalViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lapptentive/com/android/feedback/textmodal/TextModalViewModel;", "viewModel", "Landroid/widget/ImageView;", "headerImageView", "Landroid/widget/ImageView;", "Lcom/google/android/material/textview/MaterialTextView;", "alternateTextView", "Lcom/google/android/material/textview/MaterialTextView;", "Landroid/app/Dialog;", "Landroid/widget/LinearLayout;", "noteLayout", "Landroid/widget/LinearLayout;", "buttonLayout", "", "isImageHeightSet", "Z", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class TextModalDialogFragment extends l implements ApptentiveActivityInfo, TraceFieldInterface {
    public Trace _nr_trace;
    private MaterialTextView alternateTextView;
    private LinearLayout buttonLayout;
    private Dialog dialog;
    private ImageView headerImageView;
    private boolean isImageHeightSet;
    private LinearLayout noteLayout;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    public TextModalDialogFragment() {
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: apptentive.com.android.feedback.textmodal.TextModalDialogFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m181invoke() {
                return this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0<x1>() { // from class: apptentive.com.android.feedback.textmodal.TextModalDialogFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final x1 m182invoke() {
                return (x1) function0.invoke();
            }
        });
        final Function0 function1 = null;
        this.viewModel = s0.b(this, Reflection.getOrCreateKotlinClass(TextModalViewModel.class), new Function0<w1>() { // from class: apptentive.com.android.feedback.textmodal.TextModalDialogFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m183invoke() {
                return s0.a(lazy).getViewModelStore();
            }
        }, new Function0<z5.a>() { // from class: apptentive.com.android.feedback.textmodal.TextModalDialogFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<u1.c>() { // from class: apptentive.com.android.feedback.textmodal.TextModalDialogFragment$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final u1.c m185invoke() {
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

    private final void addLayoutListener(final float aspectRatio) {
        final View decorView;
        ViewTreeObserver viewTreeObserver;
        Dialog dialog = this.dialog;
        if (dialog != null) {
            if (dialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialog");
                dialog = null;
            }
            Window window = dialog.getWindow();
            if (window == null || (decorView = window.getDecorView()) == null || (viewTreeObserver = decorView.getViewTreeObserver()) == null) {
                return;
            }
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: apptentive.com.android.feedback.textmodal.TextModalDialogFragment$addLayoutListener$2$1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    View decorView2;
                    Dialog dialog2 = this.this$0.dialog;
                    Dialog dialog3 = null;
                    if (dialog2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dialog");
                        dialog2 = null;
                    }
                    Window window2 = dialog2.getWindow();
                    if (window2 != null && (decorView2 = window2.getDecorView()) != null) {
                        TextModalDialogFragment textModalDialogFragment = this.this$0;
                        float f = aspectRatio;
                        if (!textModalDialogFragment.isImageHeightSet) {
                            int width = (int) (decorView2.getWidth() / f);
                            ImageView imageView = textModalDialogFragment.headerImageView;
                            if (imageView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("headerImageView");
                                imageView = null;
                            }
                            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                            ImageView imageView2 = textModalDialogFragment.headerImageView;
                            if (imageView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("headerImageView");
                                imageView2 = null;
                            }
                            imageView2.setLayoutParams(textModalDialogFragment.getViewModel().getLayoutParams(layoutParams2, width));
                        }
                    }
                    decorView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    if (this.this$0.getViewModel().getMaxHeight() < 100) {
                        int modalHeight = this.this$0.getViewModel().getModalHeight(this.this$0.requireContext().getResources().getDisplayMetrics().heightPixels, decorView.getHeight());
                        Dialog dialog4 = this.this$0.dialog;
                        if (dialog4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dialog");
                        } else {
                            dialog3 = dialog4;
                        }
                        Window window3 = dialog3.getWindow();
                        if (window3 != null) {
                            window3.setLayout(decorView.getWidth(), modalHeight);
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishActivity(Bundle arguments) {
        if (arguments == null || !arguments.getBoolean("IS_SDK_HOST_ACTIVITY") || requireActivity().isFinishing()) {
            return;
        }
        requireActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextModalViewModel getViewModel() {
        return (TextModalViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$10$lambda$9(Dialog dialog, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(dialog, "$this_apply");
        dialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$4$lambda$3$lambda$1(TextModalViewModel.ActionModel actionModel, View view) {
        Intrinsics.checkNotNullParameter(actionModel, "$action");
        ((TextModalViewModel.ActionModel.DismissActionModel) actionModel).invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$4$lambda$3$lambda$2(TextModalViewModel.ActionModel actionModel, View view) {
        Intrinsics.checkNotNullParameter(actionModel, "$action");
        ((TextModalViewModel.ActionModel.OtherActionModel) actionModel).invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$8$lambda$7(final Dialog dialog, final TextModalDialogFragment textModalDialogFragment, DialogInterface dialogInterface) {
        View decorView;
        Intrinsics.checkNotNullParameter(dialog, "$this_apply");
        Intrinsics.checkNotNullParameter(textModalDialogFragment, "this$0");
        Window window = dialog.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.post(new Runnable() { // from class: apptentive.com.android.feedback.textmodal.a
            @Override // java.lang.Runnable
            public final void run() {
                TextModalDialogFragment.onCreateDialog$lambda$8$lambda$7$lambda$6(this.a, dialog);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$8$lambda$7$lambda$6(TextModalDialogFragment textModalDialogFragment, Dialog dialog) {
        Intrinsics.checkNotNullParameter(textModalDialogFragment, "this$0");
        Intrinsics.checkNotNullParameter(dialog, "$this_apply");
        Bitmap bitmap = (Bitmap) textModalDialogFragment.getViewModel().getNoteHeaderBitmapStream().getValue();
        if (bitmap != null) {
            textModalDialogFragment.setupImage(bitmap);
        }
        dialog.setCanceledOnTouchOutside(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupImage(Bitmap bitmap) {
        View decorView;
        if (this.headerImageView != null) {
            View view = this.alternateTextView;
            LinearLayout linearLayout = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("alternateTextView");
                view = null;
            }
            view.setVisibility(8);
            ImageView imageView = this.headerImageView;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerImageView");
                imageView = null;
            }
            imageView.setVisibility(0);
            ImageView imageView2 = this.headerImageView;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerImageView");
                imageView2 = null;
            }
            imageView2.setImageBitmap(bitmap);
            float width = bitmap.getWidth() / bitmap.getHeight();
            ImageView imageView3 = this.headerImageView;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerImageView");
                imageView3 = null;
            }
            imageView3.setScaleType(getViewModel().getImageScaleType());
            Dialog dialog = this.dialog;
            if (dialog != null) {
                if (dialog == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dialog");
                    dialog = null;
                }
                if (dialog.isShowing()) {
                    Dialog dialog2 = this.dialog;
                    if (dialog2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dialog");
                        dialog2 = null;
                    }
                    Window window = dialog2.getWindow();
                    if (window != null && (decorView = window.getDecorView()) != null && decorView.getWidth() != 0) {
                        int width2 = (int) (decorView.getWidth() / width);
                        ImageView imageView4 = this.headerImageView;
                        if (imageView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("headerImageView");
                            imageView4 = null;
                        }
                        ViewGroup.LayoutParams layoutParams = imageView4.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                        ImageView imageView5 = this.headerImageView;
                        if (imageView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("headerImageView");
                            imageView5 = null;
                        }
                        imageView5.setLayoutParams(getViewModel().getLayoutParams(layoutParams2, width2));
                        this.isImageHeightSet = true;
                    }
                }
            }
            int padding = getViewModel().getPadding(getResources().getDimension(R.dimen.apptentive_dialog_text_horizontal_padding));
            ImageView imageView6 = this.headerImageView;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerImageView");
                imageView6 = null;
            }
            imageView6.setPadding(padding, padding, padding, (int) getResources().getDimension(R.dimen.apptentive_dialog_text_horizontal_padding));
            LinearLayout linearLayout2 = this.noteLayout;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noteLayout");
            } else {
                linearLayout = linearLayout2;
            }
            linearLayout.setPadding(0, 0, 0, 0);
            addLayoutListener(width);
        }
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
        TraceMachine.startTracing("TextModalDialogFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "TextModalDialogFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "TextModalDialogFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        getViewModel().getDismissInteraction().observe(this, new TextModalDialogFragment$sam$androidx_lifecycle_Observer$0(new Function1<Unit, Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalDialogFragment.onCreate.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Unit) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull Unit unit) {
                Intrinsics.checkNotNullParameter(unit, "it");
                TextModalDialogFragment.this.dismiss();
            }
        }));
        getViewModel().getNoteHeaderBitmapStream().observe(this, new TextModalDialogFragment$sam$androidx_lifecycle_Observer$0(new Function1<Bitmap, Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalDialogFragment.onCreate.2
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Bitmap) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Bitmap bitmap) {
                TextModalDialogFragment textModalDialogFragment = TextModalDialogFragment.this;
                Intrinsics.checkNotNullExpressionValue(bitmap, "bitmap");
                textModalDialogFragment.setupImage(bitmap);
            }
        }));
        TraceMachine.exitMethod();
    }

    @SuppressLint({"UseGetLayoutInflater", "InflateParams"})
    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        LinearLayout linearLayout;
        try {
            if (!Apptentive.INSTANCE.isApptentiveActivityInfoCallbackRegistered()) {
                Apptentive.registerApptentiveActivityInfoCallback(this);
            }
            this.isImageHeightSet = false;
            p90.b bVar = new p90.b(requireContext());
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(requireContext(), R.style.Theme_Apptentive);
            o.f(dVar);
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(dVar);
            final Dialog dialog = null;
            View viewInflate = layoutInflaterFrom.inflate(R.layout.apptentive_note, (ViewGroup) null);
            bVar.P(viewInflate);
            View viewFindViewById = viewInflate.findViewById(R.id.apptentive_note_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "noteView.findViewById(R.id.apptentive_note_layout)");
            LinearLayout linearLayout2 = (LinearLayout) viewFindViewById;
            this.noteLayout = linearLayout2;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noteLayout");
                linearLayout2 = null;
            }
            ScrollView scrollView = (ScrollView) linearLayout2.findViewById(R.id.apptentive_note_scroll_view);
            if (getViewModel().getTitle() == null || getViewModel().getMessage() == null) {
                View viewInflate2 = layoutInflaterFrom.inflate(R.layout.apptentive_note_title_or_message_only, (ViewGroup) null);
                Intrinsics.checkNotNull(viewInflate2, "null cannot be cast to non-null type android.widget.LinearLayout");
                linearLayout = (LinearLayout) viewInflate2;
                MaterialTextView materialTextViewFindViewById = linearLayout.findViewById(R.id.apptentive_note_title_or_message_only);
                materialTextViewFindViewById.setText(getViewModel().getTitle() != null ? getViewModel().getTitle() : getViewModel().getMessage());
                if (StringUtilsKt.containsLinks(materialTextViewFindViewById.getText().toString())) {
                    materialTextViewFindViewById.setMovementMethod(LinkMovementMethod.getInstance());
                }
                if (getViewModel().getTitle() == null && getViewModel().getMessage() == null) {
                    materialTextViewFindViewById.setVisibility(8);
                }
                scrollView.addView(linearLayout);
            } else {
                View viewInflate3 = layoutInflaterFrom.inflate(R.layout.apptentive_note_title_with_message, (ViewGroup) null);
                Intrinsics.checkNotNull(viewInflate3, "null cannot be cast to non-null type android.widget.LinearLayout");
                linearLayout = (LinearLayout) viewInflate3;
                MaterialTextView materialTextViewFindViewById2 = linearLayout.findViewById(R.id.apptentive_note_title_with_message);
                MaterialTextView materialTextViewFindViewById3 = linearLayout.findViewById(R.id.apptentive_note_message);
                materialTextViewFindViewById2.setText(getViewModel().getTitle());
                if (StringUtilsKt.containsLinks(materialTextViewFindViewById2.getText().toString())) {
                    materialTextViewFindViewById2.setMovementMethod(LinkMovementMethod.getInstance());
                }
                materialTextViewFindViewById3.setText(getViewModel().getMessage());
                if (StringUtilsKt.containsLinks(String.valueOf(getViewModel().getMessage()))) {
                    materialTextViewFindViewById3.setMovementMethod(LinkMovementMethod.getInstance());
                }
                scrollView.addView(linearLayout);
            }
            MaterialTextView materialTextViewFindViewById4 = linearLayout.findViewById(R.id.apptentive_note_alternate_text);
            Intrinsics.checkNotNullExpressionValue(materialTextViewFindViewById4, "contentLayout.findViewBy…tive_note_alternate_text)");
            this.alternateTextView = materialTextViewFindViewById4;
            View viewFindViewById2 = linearLayout.findViewById(R.id.apptentive_note_title_with_message_image);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "contentLayout.findViewBy…title_with_message_image)");
            this.headerImageView = (ImageView) viewFindViewById2;
            String alternateText = getViewModel().getAlternateText();
            if (alternateText == null || alternateText.length() == 0) {
                View view = this.alternateTextView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("alternateTextView");
                    view = null;
                }
                view.setVisibility(8);
            } else {
                TextView textView = this.alternateTextView;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("alternateTextView");
                    textView = null;
                }
                textView.setText(getViewModel().getAlternateText());
                TextView textView2 = this.alternateTextView;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("alternateTextView");
                    textView2 = null;
                }
                textView2.setGravity(getViewModel().getAlternateTextGravity());
                ImageView imageView = this.headerImageView;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headerImageView");
                    imageView = null;
                }
                imageView.setContentDescription(getViewModel().getAlternateText());
                ImageView imageView2 = this.headerImageView;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headerImageView");
                    imageView2 = null;
                }
                imageView2.setVisibility(8);
            }
            View viewInflate4 = layoutInflaterFrom.inflate(R.layout.apptentive_note_actions, (ViewGroup) null);
            Intrinsics.checkNotNull(viewInflate4, "null cannot be cast to non-null type android.widget.LinearLayout");
            this.buttonLayout = (LinearLayout) viewInflate4;
            LinearLayout linearLayout3 = this.noteLayout;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noteLayout");
                linearLayout3 = null;
            }
            LinearLayout linearLayout4 = this.buttonLayout;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonLayout");
                linearLayout4 = null;
            }
            linearLayout3.addView(linearLayout4);
            for (final TextModalViewModel.ActionModel actionModel : getViewModel().getActions()) {
                MaterialButton materialButtonInflate = layoutInflaterFrom.inflate(R.layout.apptentive_note_action, (ViewGroup) null);
                Intrinsics.checkNotNull(materialButtonInflate, "null cannot be cast to non-null type com.google.android.material.button.MaterialButton");
                MaterialButton materialButton = materialButtonInflate;
                MaterialButton materialButtonInflate2 = layoutInflaterFrom.inflate(R.layout.apptentive_note_dismiss_action, (ViewGroup) null);
                Intrinsics.checkNotNull(materialButtonInflate2, "null cannot be cast to non-null type com.google.android.material.button.MaterialButton");
                MaterialButton materialButton2 = materialButtonInflate2;
                if (actionModel instanceof TextModalViewModel.ActionModel.DismissActionModel) {
                    materialButton2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                    materialButton2.setText(actionModel.getTitle());
                    LinearLayout linearLayout5 = this.buttonLayout;
                    if (linearLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("buttonLayout");
                        linearLayout5 = null;
                    }
                    linearLayout5.addView(materialButton2);
                    materialButton2.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.textmodal.b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            TextModalDialogFragment.onCreateDialog$lambda$4$lambda$3$lambda$1(actionModel, view2);
                        }
                    });
                } else if (actionModel instanceof TextModalViewModel.ActionModel.OtherActionModel) {
                    materialButton.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                    materialButton.setText(actionModel.getTitle());
                    LinearLayout linearLayout6 = this.buttonLayout;
                    if (linearLayout6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("buttonLayout");
                        linearLayout6 = null;
                    }
                    linearLayout6.addView(materialButton);
                    materialButton.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.textmodal.c
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            TextModalDialogFragment.onCreateDialog$lambda$4$lambda$3$lambda$2(actionModel, view2);
                        }
                    });
                }
            }
            getViewModel().setOnDismiss(new Function0<Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalDialogFragment$onCreateDialog$1$2
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m180invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m180invoke() {
                    this.this$0.dismiss();
                    TextModalDialogFragment textModalDialogFragment = this.this$0;
                    textModalDialogFragment.finishActivity(textModalDialogFragment.getArguments());
                }
            });
            Dialog dialogCreate = bVar.create();
            Intrinsics.checkNotNullExpressionValue(dialogCreate, "MaterialAlertDialogBuild… }\n            }.create()");
            this.dialog = dialogCreate;
            if (dialogCreate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialog");
            } else {
                dialog = dialogCreate;
            }
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: apptentive.com.android.feedback.textmodal.d
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    TextModalDialogFragment.onCreateDialog$lambda$8$lambda$7(dialog, this, dialogInterface);
                }
            });
            return dialog;
        } catch (Exception e) {
            fb.d.e(g.a.m(), "Error creating TextModalDialogFragment", e);
            final Dialog dialog2 = new Dialog(requireContext());
            dialog2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: apptentive.com.android.feedback.textmodal.e
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    TextModalDialogFragment.onCreateDialog$lambda$10$lambda$9(dialog2, dialogInterface);
                }
            });
            return dialog2;
        }
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }
}
