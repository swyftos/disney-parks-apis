package com.disney.wdpro.paymentsui.utils;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.paymentsui.di.PaymentsComponent;
import com.disney.wdpro.paymentsui.di.PaymentsComponentProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001c\u0010\u0005\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u00020\u0000H\u0086\b¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a(\u0010\r\u001a\u00028\u0000\"\n\b\u0000\u0010\u0004\u0018\u0001*\u00020\n*\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0086\b¢\u0006\u0004\b\r\u0010\u000e\u001a(\u0010\u000f\u001a\u00028\u0000\"\n\b\u0000\u0010\u0004\u0018\u0001*\u00020\n*\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0086\b¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/fragment/app/Fragment;", "", "hideSoftKeyboard", "(Landroidx/fragment/app/Fragment;)V", "T", "getParentListener", "(Landroidx/fragment/app/Fragment;)Ljava/lang/Object;", "Lcom/disney/wdpro/paymentsui/di/PaymentsComponent;", "getPaymentsComponent", "(Landroidx/fragment/app/Fragment;)Lcom/disney/wdpro/paymentsui/di/PaymentsComponent;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/u1$c;", "factory", "getViewModel", "(Landroidx/fragment/app/Fragment;Landroidx/lifecycle/u1$c;)Landroidx/lifecycle/r1;", "getViewModelFragmentScope", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class FragmentUtilsKt {
    public static final /* synthetic */ <T> T getParentListener(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        T t = (T) fragment.getParentFragment();
        if (t != null) {
            Intrinsics.reifiedOperationMarker(3, "T");
            return t;
        }
        r rVarRequireActivity = fragment.requireActivity();
        Intrinsics.reifiedOperationMarker(3, "T");
        if (rVarRequireActivity != null) {
            T t2 = (T) fragment.requireActivity();
            Intrinsics.reifiedOperationMarker(1, "T");
            return t2;
        }
        Context context = fragment.getContext();
        Intrinsics.reifiedOperationMarker(4, "T");
        throw new RuntimeException(context + " must implement " + Object.class.getSimpleName());
    }

    @NotNull
    public static final PaymentsComponent getPaymentsComponent(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        ComponentCallbacks2 application = fragment.requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.di.PaymentsComponentProvider");
        return ((PaymentsComponentProvider) application).getPaymentsComponent();
    }

    public static final /* synthetic */ <T extends r1> T getViewModel(Fragment fragment, u1.c cVar) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(cVar, "factory");
        u1 u1VarF = v1.f(fragment.requireActivity(), cVar);
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) u1VarF.a(r1.class);
    }

    public static final /* synthetic */ <T extends r1> T getViewModelFragmentScope(Fragment fragment, u1.c cVar) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(cVar, "factory");
        u1 u1VarD = v1.d(fragment, cVar);
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) u1VarD.a(r1.class);
    }

    public static final void hideSoftKeyboard(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Object systemService = fragment.requireActivity().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        View view = fragment.getView();
        if (view != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }
}
