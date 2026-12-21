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
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import apptentive.com.android.core.LiveEvent;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.ApptentiveActivityInfo;
import apptentive.com.android.feedback.notes.R;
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

/* JADX INFO: compiled from: TextModalDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0012\u0010\u0019\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u001fH\u0016J\u0012\u0010 \u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010\u001bH\u0016J\u0012\u0010\"\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\u001bH\u0017J\u0010\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020%H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012¨\u0006&"}, d2 = {"Lapptentive/com/android/feedback/textmodal/TextModalDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "Lapptentive/com/android/feedback/ApptentiveActivityInfo;", "()V", "alternateTextView", "Lcom/google/android/material/textview/MaterialTextView;", "buttonLayout", "Landroid/widget/LinearLayout;", "dialog", "Landroid/app/Dialog;", "headerImageView", "Landroid/widget/ImageView;", "isImageHeightSet", "", "noteLayout", "viewModel", "Lapptentive/com/android/feedback/textmodal/TextModalViewModel;", "getViewModel", "()Lapptentive/com/android/feedback/textmodal/TextModalViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "addLayoutListener", "", "aspectRatio", "", "finishActivity", "arguments", "Landroid/os/Bundle;", "getApptentiveActivityInfo", "Landroid/app/Activity;", "onCancel", "Landroid/content/DialogInterface;", "onCreate", "savedInstanceState", "onCreateDialog", "setupImage", "bitmap", "Landroid/graphics/Bitmap;", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class TextModalDialogFragment extends DialogFragment implements ApptentiveActivityInfo, TraceFieldInterface {
    public Trace _nr_trace;
    private MaterialTextView alternateTextView;
    private LinearLayout buttonLayout;
    private Dialog dialog;
    private ImageView headerImageView;
    private boolean isImageHeightSet;
    private LinearLayout noteLayout;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public TextModalDialogFragment() {
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: apptentive.com.android.feedback.textmodal.TextModalDialogFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m196invoke() {
                return this;
            }
        };
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(TextModalViewModel.class), new Function0<ViewModelStore>() { // from class: apptentive.com.android.feedback.textmodal.TextModalDialogFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelStore m197invoke() {
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function0.invoke()).getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: apptentive.com.android.feedback.textmodal.TextModalDialogFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelProvider.Factory m198invoke() {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final TextModalViewModel getViewModel() {
        return (TextModalViewModel) this.viewModel.getValue();
    }

    @SuppressLint({"UseGetLayoutInflater", "InflateParams"})
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        LinearLayout linearLayout;
        if (!Apptentive.INSTANCE.isApptentiveActivityInfoCallbackRegistered()) {
            Apptentive.registerApptentiveActivityInfoCallback(this);
        }
        this.isImageHeightSet = false;
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(requireContext());
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(requireContext(), R.style.Theme_Apptentive);
        ThemeHelperKt.overrideTheme(contextThemeWrapper);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(contextThemeWrapper);
        Dialog dialog = null;
        View viewInflate = layoutInflaterFrom.inflate(R.layout.apptentive_note, (ViewGroup) null);
        materialAlertDialogBuilder.setView(viewInflate);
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
                materialButton2.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.textmodal.TextModalDialogFragment$$ExternalSyntheticLambda0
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
                materialButton.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.textmodal.TextModalDialogFragment$$ExternalSyntheticLambda1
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
                m195invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m195invoke() {
                this.this$0.dismiss();
                TextModalDialogFragment textModalDialogFragment = this.this$0;
                textModalDialogFragment.finishActivity(textModalDialogFragment.getArguments());
            }
        });
        AlertDialog alertDialogCreate = materialAlertDialogBuilder.create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "MaterialAlertDialogBuild…     }\n        }.create()");
        this.dialog = alertDialogCreate;
        Bitmap bitmap = (Bitmap) getViewModel().getNoteHeaderBitmapStream().getValue();
        if (bitmap != null) {
            setupImage(bitmap);
        }
        Dialog dialog2 = this.dialog;
        if (dialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
        } else {
            dialog = dialog2;
        }
        dialog.setCanceledOnTouchOutside(false);
        return dialog;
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

    public void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("TextModalDialogFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "TextModalDialogFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "TextModalDialogFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        LiveEvent<Unit> dismissInteraction = getViewModel().getDismissInteraction();
        final Function1<Unit, Unit> function1 = new Function1<Unit, Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalDialogFragment.onCreate.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Unit) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Unit unit) {
                TextModalDialogFragment.this.dismiss();
            }
        };
        dismissInteraction.observe(this, new Observer() { // from class: apptentive.com.android.feedback.textmodal.TextModalDialogFragment$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                TextModalDialogFragment.onCreate$lambda$7(function1, obj);
            }
        });
        LiveData<Bitmap> noteHeaderBitmapStream = getViewModel().getNoteHeaderBitmapStream();
        final Function1<Bitmap, Unit> function2 = new Function1<Bitmap, Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalDialogFragment.onCreate.2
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
        };
        noteHeaderBitmapStream.observe(this, new Observer() { // from class: apptentive.com.android.feedback.textmodal.TextModalDialogFragment$$ExternalSyntheticLambda3
            public final void onChanged(Object obj) {
                TextModalDialogFragment.onCreate$lambda$8(function2, obj);
            }
        });
        TraceMachine.exitMethod();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$7(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$8(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        getViewModel().onCancel();
        super.onCancel(dialog);
        finishActivity(getArguments());
    }

    @Override // apptentive.com.android.feedback.ApptentiveActivityInfo
    public Activity getApptentiveActivityInfo() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity()");
        return fragmentActivityRequireActivity;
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
}
