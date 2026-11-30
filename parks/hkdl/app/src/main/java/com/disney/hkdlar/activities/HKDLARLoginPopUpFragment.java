package com.disney.hkdlar.activities;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.l;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlar.databinding.FragmentHkdlarLoginPopupDialogBinding;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.views.d0;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/disney/hkdlar/activities/HKDLARLoginPopUpFragment;", "Landroidx/fragment/app/l;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", C4Constants.LogDomain.DEFAULT, "onDestroyView", "Lcom/disney/hkdlar/databinding/FragmentHkdlarLoginPopupDialogBinding;", "_binding", "Lcom/disney/hkdlar/databinding/FragmentHkdlarLoginPopupDialogBinding;", "Lcom/disney/hkdlar/activities/HKDLARLoginPopUpFragmentListener;", "listener", "Lcom/disney/hkdlar/activities/HKDLARLoginPopUpFragmentListener;", "getListener", "()Lcom/disney/hkdlar/activities/HKDLARLoginPopUpFragmentListener;", "setListener", "(Lcom/disney/hkdlar/activities/HKDLARLoginPopUpFragmentListener;)V", "getBinding", "()Lcom/disney/hkdlar/databinding/FragmentHkdlarLoginPopupDialogBinding;", "binding", "Companion", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class HKDLARLoginPopUpFragment extends l implements TraceFieldInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = Reflection.getOrCreateKotlinClass(HKDLARLoginPopUpFragment.class).getQualifiedName();
    private FragmentHkdlarLoginPopupDialogBinding _binding;
    public Trace _nr_trace;
    private HKDLARLoginPopUpFragmentListener listener;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/hkdlar/activities/HKDLARLoginPopUpFragment$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "TAG", C4Constants.LogDomain.DEFAULT, "getTAG", "()Ljava/lang/String;", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTAG() {
            return HKDLARLoginPopUpFragment.TAG;
        }

        private Companion() {
        }
    }

    private final FragmentHkdlarLoginPopupDialogBinding getBinding() {
        FragmentHkdlarLoginPopupDialogBinding fragmentHkdlarLoginPopupDialogBinding = this._binding;
        Intrinsics.checkNotNull(fragmentHkdlarLoginPopupDialogBinding);
        return fragmentHkdlarLoginPopupDialogBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0(HKDLARLoginPopUpFragment hKDLARLoginPopUpFragment, View view) {
        HKDLARLoginPopUpFragmentListener hKDLARLoginPopUpFragmentListener = hKDLARLoginPopUpFragment.listener;
        if (hKDLARLoginPopUpFragmentListener != null) {
            hKDLARLoginPopUpFragmentListener.loginOrSignUpClick(hKDLARLoginPopUpFragment);
        }
        hKDLARLoginPopUpFragment.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$1(HKDLARLoginPopUpFragment hKDLARLoginPopUpFragment, View view) {
        HKDLARLoginPopUpFragmentListener hKDLARLoginPopUpFragmentListener = hKDLARLoginPopUpFragment.listener;
        if (hKDLARLoginPopUpFragmentListener != null) {
            hKDLARLoginPopUpFragmentListener.skipClick(hKDLARLoginPopUpFragment);
        }
        hKDLARLoginPopUpFragment.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$2(HKDLARLoginPopUpFragment hKDLARLoginPopUpFragment, View view) {
        HKDLARLoginPopUpFragmentListener hKDLARLoginPopUpFragmentListener = hKDLARLoginPopUpFragment.listener;
        if (hKDLARLoginPopUpFragmentListener != null) {
            hKDLARLoginPopUpFragmentListener.cancelClick(hKDLARLoginPopUpFragment);
        }
        hKDLARLoginPopUpFragment.dismiss();
    }

    public final HKDLARLoginPopUpFragmentListener getListener() {
        return this.listener;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "HKDLARLoginPopUpFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "HKDLARLoginPopUpFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentHkdlarLoginPopupDialogBinding.inflate(inflater, container, false);
        if (getDialog() != null) {
            Dialog dialog = getDialog();
            Intrinsics.checkNotNull(dialog);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
            }
        }
        getBinding().signInOrSignUpButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlar.activities.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HKDLARLoginPopUpFragment.onCreateView$lambda$0(this.a, view);
            }
        });
        getBinding().skipButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlar.activities.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HKDLARLoginPopUpFragment.onCreateView$lambda$1(this.a, view);
            }
        });
        getBinding().cancelButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlar.activities.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HKDLARLoginPopUpFragment.onCreateView$lambda$2(this.a, view);
            }
        });
        FragmentHkdlarLoginPopupDialogBinding binding = getBinding();
        HyperionButton hyperionButton = binding.signInOrSignUpButton;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "signInOrSignUpButton");
        HyperionButton.w(hyperionButton, new d0(-736683, -4220350, -4220350), new d0(-15848872, -15848872, -15848872), (d0) null, 4, (Object) null);
        HyperionButton hyperionButton2 = binding.skipButton;
        Intrinsics.checkNotNullExpressionValue(hyperionButton2, "skipButton");
        HyperionButton.w(hyperionButton2, new d0(0, 0, 0), new d0(-15848872, -15848872, -15848872), (d0) null, 4, (Object) null);
        HyperionButton hyperionButton3 = binding.cancelButton;
        Intrinsics.checkNotNullExpressionValue(hyperionButton3, "cancelButton");
        HyperionButton.w(hyperionButton3, new d0(0, 0, 0), new d0(-15848872, -15848872, -15848872), (d0) null, 4, (Object) null);
        TextView textView = binding.title;
        String strLocalize = ViewKt.localize((Fragment) this, "overlay.dialog.require_login.title.text");
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String upperCase = strLocalize.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        textView.setText(upperCase);
        binding.description.setText(ViewKt.localize((Fragment) this, "overlay.dialog.require_login.description.text"));
        HyperionButton hyperionButton4 = binding.signInOrSignUpButton;
        String strLocalize2 = ViewKt.localize((Fragment) this, "overlay.dialog.require_login.primary.text");
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String upperCase2 = strLocalize2.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        hyperionButton4.setText(upperCase2);
        HyperionButton hyperionButton5 = binding.skipButton;
        String strLocalize3 = ViewKt.localize((Fragment) this, "overlay.dialog.require_login.secondary_1.text");
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String upperCase3 = strLocalize3.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
        hyperionButton5.setText(upperCase3);
        HyperionButton hyperionButton6 = binding.cancelButton;
        String strLocalize4 = ViewKt.localize((Fragment) this, "overlay.dialog.require_login.secondary_2.text");
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String upperCase4 = strLocalize4.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
        hyperionButton6.setText(upperCase4);
        ConstraintLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        TraceMachine.exitMethod();
        return root;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final void setListener(HKDLARLoginPopUpFragmentListener hKDLARLoginPopUpFragmentListener) {
        this.listener = hKDLARLoginPopUpFragmentListener;
    }
}
