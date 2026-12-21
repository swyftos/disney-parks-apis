package co.ujet.android.app.confirmation;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import co.ujet.android.R;
import co.ujet.android.app.common.BaseDialogFragment;
import co.ujet.android.app.common.DialogBuilderImpl;
import co.ujet.android.common.util.DialogUtil;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.libs.logger.LoggerPrinter;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lco/ujet/android/app/confirmation/ConfirmationDialogFragment;", "Lco/ujet/android/app/common/BaseDialogFragment;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ConfirmationDialogFragment extends BaseDialogFragment {
    public static final /* synthetic */ int x = 0;
    public String o;
    public String p;
    public String q;
    public String r;
    public TextView s;
    public Boolean t;
    public Boolean u;
    public String v;
    public int w = Integer.MIN_VALUE;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0004¨\u0006\u000e"}, d2 = {"Lco/ujet/android/app/confirmation/ConfirmationDialogFragment$Companion;", "", "", "ARGS_FIRST_BUTTON", "Ljava/lang/String;", "ARGS_HIDE_TITLE_BAR", "ARGS_MESSAGE", "ARGS_SECOND_BUTTON", "ARGS_SHOW_ICON", "ARGS_SHOW_SINGLE_BUTTON", "ARGS_TITLE", "EXTRAS_FIRST_BUTTON_CLICKED", "EXTRAS_SECOND_BUTTON_CLICKED", "TAG", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
        public static ConfirmationDialogFragment a(String str, int i, String str2, String str3, String str4, String str5) {
            Intrinsics.checkNotNullParameter(str, "requestKey");
            Intrinsics.checkNotNullParameter(str4, "firstButtonText");
            Intrinsics.checkNotNullParameter(str5, "secondButtonText");
            ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
            confirmationDialogFragment.setArguments(BundleKt.bundleOf(new Pair[]{TuplesKt.to("title", str2), TuplesKt.to("message", str3), TuplesKt.to("first_button", str4), TuplesKt.to("second_button", str5), TuplesKt.to("args_request_key", str), TuplesKt.to("args_request_code", Integer.valueOf(i))}));
            return confirmationDialogFragment;
        }

        public static ConfirmationDialogFragment a(String str, String str2, String str3, String str4, int i) {
            Intrinsics.checkNotNullParameter(str3, "firstButtonText");
            Intrinsics.checkNotNullParameter(str4, "requestKey");
            ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
            Pair pair = TuplesKt.to("title", str);
            Pair pair2 = TuplesKt.to("message", str2);
            Pair pair3 = TuplesKt.to("first_button", str3);
            Boolean bool = Boolean.TRUE;
            confirmationDialogFragment.setArguments(BundleKt.bundleOf(new Pair[]{pair, pair2, pair3, TuplesKt.to("show_single_button", bool), TuplesKt.to("show_icon", bool), TuplesKt.to("args_request_key", str4), TuplesKt.to("args_request_code", Integer.valueOf(i))}));
            return confirmationDialogFragment;
        }
    }

    /* JADX INFO: renamed from: co.ujet.android.app.confirmation.ConfirmationDialogFragment$onCreateDialog$5, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "co.ujet.android.app.confirmation.ConfirmationDialogFragment$onCreateDialog$5", f = "ConfirmationDialogFragment.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ TextView c;
        public final /* synthetic */ ImageButton d;
        public final /* synthetic */ FancyButton e;
        public final /* synthetic */ FancyButton f;
        public final /* synthetic */ ImageView g;
        public final /* synthetic */ Dialog h;
        public final /* synthetic */ LinearLayout i;

        /* JADX INFO: renamed from: co.ujet.android.app.confirmation.ConfirmationDialogFragment$onCreateDialog$5$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "co.ujet.android.app.confirmation.ConfirmationDialogFragment$onCreateDialog$5$1", f = "ConfirmationDialogFragment.kt", i = {}, l = {107}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nConfirmationDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfirmationDialogFragment.kt\nco/ujet/android/app/confirmation/ConfirmationDialogFragment$onCreateDialog$5$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,241:1\n329#2,4:242\n*S KotlinDebug\n*F\n+ 1 ConfirmationDialogFragment.kt\nco/ujet/android/app/confirmation/ConfirmationDialogFragment$onCreateDialog$5$1\n*L\n119#1:242,4\n*E\n"})
        final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int a;
            public final /* synthetic */ ConfirmationDialogFragment b;
            public final /* synthetic */ TextView c;
            public final /* synthetic */ ImageButton d;
            public final /* synthetic */ FancyButton e;
            public final /* synthetic */ FancyButton f;
            public final /* synthetic */ ImageView g;
            public final /* synthetic */ Dialog h;
            public final /* synthetic */ LinearLayout i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ConfirmationDialogFragment confirmationDialogFragment, TextView textView, ImageButton imageButton, FancyButton fancyButton, FancyButton fancyButton2, ImageView imageView, Dialog dialog, LinearLayout linearLayout, Continuation continuation) {
                super(2, continuation);
                this.b = confirmationDialogFragment;
                this.c = textView;
                this.d = imageButton;
                this.e = fancyButton;
                this.f = fancyButton2;
                this.g = imageView;
                this.h = dialog;
                this.i = linearLayout;
            }

            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, continuation);
            }

            public final Object invoke(Object obj, Object obj2) {
                return create((CoroutineScope) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.a = 1;
                    if (DelayKt.delay(50L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                ConfirmationDialogFragment confirmationDialogFragment = this.b;
                TextView textView = confirmationDialogFragment.s;
                if (textView != null) {
                    Dialog dialog = this.h;
                    LinearLayout linearLayout = this.i;
                    String str = confirmationDialogFragment.o;
                    if (str == null || str.length() == 0) {
                        textView.setVisibility(8);
                        ConstraintLayout constraintLayoutFindViewById = dialog.findViewById(R.id.header_container);
                        if (constraintLayoutFindViewById != null) {
                            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById<ConstraintL…t>(R.id.header_container)");
                            constraintLayoutFindViewById.setVisibility(8);
                        }
                        linearLayout.setBackgroundColor(0);
                        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                        if (layoutParams == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.topMargin = 0;
                        linearLayout.setLayoutParams(marginLayoutParams);
                    } else {
                        textView.setText(confirmationDialogFragment.o);
                        textView.setVisibility(0);
                        DialogUtil.a(confirmationDialogFragment.o, textView);
                    }
                }
                String str2 = this.b.p;
                if (str2 == null || str2.length() == 0) {
                    this.c.setVisibility(8);
                } else {
                    this.c.setText(this.b.p);
                    this.c.setVisibility(0);
                }
                this.d.setVisibility(0);
                this.e.setVisibility(0);
                if (Intrinsics.areEqual(this.b.u, Boxing.boxBoolean(false))) {
                    this.f.setVisibility(0);
                }
                if (Intrinsics.areEqual(this.b.t, Boxing.boxBoolean(true))) {
                    this.g.setVisibility(0);
                }
                TextView textView2 = this.b.s;
                if (textView2 != null) {
                    textView2.sendAccessibilityEvent(8);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(TextView textView, ImageButton imageButton, FancyButton fancyButton, FancyButton fancyButton2, ImageView imageView, Dialog dialog, LinearLayout linearLayout, Continuation continuation) {
            super(2, continuation);
            this.c = textView;
            this.d = imageButton;
            this.e = fancyButton;
            this.f = fancyButton2;
            this.g = imageView;
            this.h = dialog;
            this.i = linearLayout;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return ConfirmationDialogFragment.this.new AnonymousClass5(this.c, this.d, this.e, this.f, this.g, this.h, this.i, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return create((CoroutineScope) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ConfirmationDialogFragment confirmationDialogFragment = ConfirmationDialogFragment.this;
                Lifecycle.State state = Lifecycle.State.RESUMED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(confirmationDialogFragment, this.c, this.d, this.e, this.f, this.g, this.h, this.i, null);
                this.a = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(confirmationDialogFragment, state, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Keep
    public ConfirmationDialogFragment() {
    }

    public static final void a(ConfirmationDialogFragment confirmationDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(confirmationDialogFragment, "this$0");
        confirmationDialogFragment.K();
    }

    public static final void b(ConfirmationDialogFragment confirmationDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(confirmationDialogFragment, "this$0");
        confirmationDialogFragment.getClass();
        Bundle bundleBundleOf = BundleKt.bundleOf(new Pair[]{TuplesKt.to("extras_first_button_clicked", Boolean.TRUE), TuplesKt.to("request_code", Integer.valueOf(confirmationDialogFragment.w)), TuplesKt.to("result_code", -1)});
        String str = confirmationDialogFragment.v;
        if (str != null) {
            confirmationDialogFragment.getParentFragmentManager().setFragmentResult(str, bundleBundleOf);
        }
        if (!confirmationDialogFragment.isAdded() || confirmationDialogFragment.isRemoving()) {
            return;
        }
        confirmationDialogFragment.dismiss();
    }

    public static final void c(ConfirmationDialogFragment confirmationDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(confirmationDialogFragment, "this$0");
        confirmationDialogFragment.getClass();
        Bundle bundleBundleOf = BundleKt.bundleOf(new Pair[]{TuplesKt.to("extras_second_button_clicked", Boolean.TRUE), TuplesKt.to("request_code", Integer.valueOf(confirmationDialogFragment.w)), TuplesKt.to("result_code", -1)});
        String str = confirmationDialogFragment.v;
        if (str != null) {
            confirmationDialogFragment.getParentFragmentManager().setFragmentResult(str, bundleBundleOf);
        }
        if (!confirmationDialogFragment.isAdded() || confirmationDialogFragment.isRemoving()) {
            return;
        }
        confirmationDialogFragment.dismiss();
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void K() {
        Bundle bundleBundleOf = BundleKt.bundleOf(new Pair[]{TuplesKt.to("request_code", Integer.valueOf(this.w)), TuplesKt.to("result_code", 0)});
        String str = this.v;
        if (str != null) {
            getParentFragmentManager().setFragmentResult(str, bundleBundleOf);
        }
        if (!isAdded() || isRemoving()) {
            return;
        }
        dismiss();
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.o = arguments.getString("title", null);
            this.p = arguments.getString("message", null);
            this.q = arguments.getString("first_button", null);
            this.r = arguments.getString("second_button", null);
            this.v = arguments.getString("args_request_key", null);
            this.w = arguments.getInt("args_request_code", Integer.MIN_VALUE);
            this.t = Boolean.valueOf(arguments.getBoolean("show_icon", false));
            this.u = Boolean.valueOf(arguments.getBoolean("show_single_button", false));
        }
        String str2 = this.q;
        if ((str2 == null || str2.length() == 0 || (((str = this.r) == null || str.length() == 0) && Intrinsics.areEqual(this.u, Boolean.FALSE))) && isAdded() && !isRemoving()) {
            dismiss();
        }
        Object[] objArr = new Object[0];
        Intrinsics.checkNotNullParameter(objArr, "args");
        LoggerPrinter loggerPrinter = Logger.b;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 0);
        loggerPrinter.getClass();
        Intrinsics.checkNotNullParameter(objArrCopyOf, "args");
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        DialogBuilderImpl dialogBuilderImpl = new DialogBuilderImpl(this, O());
        dialogBuilderImpl.k = R.layout.ujet_dialog_alert_confirmation;
        dialogBuilderImpl.g = 17;
        dialogBuilderImpl.d = -2;
        Dialog dialogA = dialogBuilderImpl.a(false).a();
        TextView textView = (TextView) dialogA.findViewById(R.id.title);
        UjetStyle ujetStyleO = O();
        Intrinsics.checkNotNullExpressionValue(textView, "this");
        UjetViewStyler.overrideTypeface(ujetStyleO, textView);
        UjetViewStyler.stylePrimaryText(O(), textView);
        this.s = textView;
        View viewFindViewById = dialogA.findViewById(R.id.divider_line);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "dialog.findViewById(R.id.divider_line)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        linearLayout.setBackgroundColor(O().getDividerBackgroundColor());
        View viewFindViewById2 = dialogA.findViewById(R.id.description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "dialog.findViewById(R.id.description)");
        TextView textView2 = (TextView) viewFindViewById2;
        UjetViewStyler.overrideTypeface(O(), textView2);
        UjetViewStyler.styleSecondaryText(O(), textView2);
        textView2.setVisibility(8);
        View viewFindViewById3 = dialogA.findViewById(R.id.cancel_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "dialog.findViewById(R.id.cancel_button)");
        ImageButton imageButton = (ImageButton) viewFindViewById3;
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.confirmation.ConfirmationDialogFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConfirmationDialogFragment.a(this.f$0, view);
            }
        });
        imageButton.setVisibility(8);
        View viewFindViewById4 = dialogA.findViewById(R.id.first_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "dialog.findViewById(R.id.first_button)");
        FancyButton fancyButton = (FancyButton) viewFindViewById4;
        fancyButton.setText(this.q);
        fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.confirmation.ConfirmationDialogFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConfirmationDialogFragment.b(this.f$0, view);
            }
        });
        UjetViewStyler.stylePrimaryButton(O(), fancyButton);
        fancyButton.setVisibility(8);
        View viewFindViewById5 = dialogA.findViewById(R.id.second_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "dialog.findViewById(R.id.second_button)");
        FancyButton fancyButton2 = (FancyButton) viewFindViewById5;
        fancyButton2.setText(this.r);
        fancyButton2.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.confirmation.ConfirmationDialogFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConfirmationDialogFragment.c(this.f$0, view);
            }
        });
        UjetViewStyler.styleInvertedButton(O(), fancyButton2);
        fancyButton2.setCustomTypeFace(O().getTypeFace());
        fancyButton2.setVisibility(8);
        ImageView imageView = (ImageView) dialogA.findViewById(R.id.error_icon);
        imageView.setVisibility(8);
        Logger.a("ConfirmationDialogFragment onCreateDialog completed", new Object[0]);
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass5(textView2, imageButton, fancyButton, fancyButton2, imageView, dialogA, linearLayout, null), 3, (Object) null);
        return dialogA;
    }
}
