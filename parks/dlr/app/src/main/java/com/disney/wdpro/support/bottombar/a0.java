package com.disney.wdpro.support.bottombar;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.l1;
import androidx.core.view.r0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.x1;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0010J'\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010 \u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/support/bottombar/a0;", "", "<init>", "()V", "Lcom/disney/wdpro/support/bottombar/i0$a;", "type", "Landroid/view/ViewGroup;", "contentContainer", "Landroid/widget/FrameLayout;", "tabContainer", "Landroidx/lifecycle/x1;", "viewModelStoreOwner", "", "c", "(Lcom/disney/wdpro/support/bottombar/i0$a;Landroid/view/ViewGroup;Landroid/widget/FrameLayout;Landroidx/lifecycle/x1;)V", "g", "(Landroid/widget/FrameLayout;)V", "Lcom/disney/wdpro/support/bottombar/e0;", "insetsViewModel", "i", "(Landroid/widget/FrameLayout;Lcom/disney/wdpro/support/bottombar/e0;)V", "f", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "k", "(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/x1;Lcom/disney/wdpro/support/bottombar/i0$a;)V", "Landroidx/appcompat/app/d;", "activity", "d", "(Lcom/disney/wdpro/support/bottombar/i0$a;Landroid/view/ViewGroup;Landroid/widget/FrameLayout;Landroidx/appcompat/app/d;)V", "Landroidx/fragment/app/Fragment;", "fragment", "e", "(Lcom/disney/wdpro/support/bottombar/i0$a;Landroid/view/ViewGroup;Landroid/widget/FrameLayout;Landroidx/fragment/app/Fragment;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigationBarContainerHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationBarContainerHelper.kt\ncom/disney/wdpro/support/bottombar/NavigationBarContainerHelper\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,367:1\n67#2,4:368\n37#2,2:372\n55#2:374\n72#2:375\n161#2,8:376\n*S KotlinDebug\n*F\n+ 1 NavigationBarContainerHelper.kt\ncom/disney/wdpro/support/bottombar/NavigationBarContainerHelper\n*L\n289#1:368,4\n289#1:372,2\n289#1:374\n289#1:375\n266#1:376,8\n*E\n"})
public final class a0 {
    public static final int $stable = 0;

    @NotNull
    public static final a0 INSTANCE = new a0();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[i0.a.values().length];
            try {
                iArr[i0.a.LEGACY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[i0.a.TRIP_EXPLORE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/core/view/ViewKt$doOnNextLayout$1", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "view", "", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "core-ktx"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 NavigationBarContainerHelper.kt\ncom/disney/wdpro/support/bottombar/NavigationBarContainerHelper\n*L\n1#1,415:1\n70#2:416\n290#3,2:417\n*E\n"})
    public static final class b implements View.OnLayoutChangeListener {
        final /* synthetic */ e0 $insetsViewModel$inlined;

        public b(e0 e0Var) {
            this.$insetsViewModel$inlined = e0Var;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            view.removeOnLayoutChangeListener(this);
            this.$insetsViewModel$inlined.s(view.getMeasuredHeight());
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/disney/wdpro/support/bottombar/a0$c", "Landroidx/fragment/app/FragmentManager$m;", "Landroidx/fragment/app/FragmentManager;", "fm", "Landroidx/fragment/app/Fragment;", "f", "Landroid/view/View;", "v", "Landroid/os/Bundle;", "savedInstanceState", "", "onFragmentViewCreated", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/view/View;Landroid/os/Bundle;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavigationBarContainerHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationBarContainerHelper.kt\ncom/disney/wdpro/support/bottombar/NavigationBarContainerHelper$registerInsetCallbacks$1\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,367:1\n37#2,2:368\n37#2,2:370\n*S KotlinDebug\n*F\n+ 1 NavigationBarContainerHelper.kt\ncom/disney/wdpro/support/bottombar/NavigationBarContainerHelper$registerInsetCallbacks$1\n*L\n352#1:368,2\n357#1:370,2\n*E\n"})
    public static final class c extends FragmentManager.m {
        final /* synthetic */ x1 $viewModelStoreOwner;

        c(x1 x1Var) {
            this.$viewModelStoreOwner = x1Var;
        }

        public void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            Intrinsics.checkNotNullParameter(v, "v");
            if (f instanceof b0) {
                e0 e0VarA = e0.INSTANCE.a(this.$viewModelStoreOwner);
                b0 b0Var = (b0) f;
                List<View> insetTargetViews = b0Var.getInsetTargetViews();
                if (!insetTargetViews.isEmpty()) {
                    androidx.lifecycle.e0 viewLifecycleOwner = f.getViewLifecycleOwner();
                    Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                    View[] viewArr = (View[]) insetTargetViews.toArray(new View[0]);
                    h0.c(e0VarA, viewLifecycleOwner, (View[]) Arrays.copyOf(viewArr, viewArr.length));
                }
                List<View> insetMarginViews = b0Var.getInsetMarginViews();
                if (insetMarginViews.isEmpty()) {
                    return;
                }
                androidx.lifecycle.e0 viewLifecycleOwner2 = f.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
                View[] viewArr2 = (View[]) insetMarginViews.toArray(new View[0]);
                h0.e(e0VarA, viewLifecycleOwner2, (View[]) Arrays.copyOf(viewArr2, viewArr2.length));
            }
        }
    }

    private a0() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void c(i0.a type, ViewGroup contentContainer, FrameLayout tabContainer, x1 viewModelStoreOwner) throws NoWhenBranchMatchedException {
        e0 e0VarA = e0.INSTANCE.a(viewModelStoreOwner);
        t tVarA = u.INSTANCE.a(contentContainer, tabContainer);
        int i = a.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            tVarA.a(contentContainer, tabContainer);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            g(tabContainer);
            tVarA.d(contentContainer, tabContainer);
            i(tabContainer, e0VarA);
        }
    }

    private final void f(FrameLayout tabContainer) {
        tabContainer.setClipChildren(false);
        tabContainer.setClipToPadding(false);
        ViewParent parent = tabContainer.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
        }
    }

    private final void g(FrameLayout tabContainer) {
        tabContainer.setBackgroundColor(0);
        f(tabContainer);
        r0.A0(tabContainer, new androidx.core.view.d0() { // from class: com.disney.wdpro.support.bottombar.z
            public final l1 a(View view, l1 l1Var) {
                return a0.h(view, l1Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l1 h(View view, l1 l1Var) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(l1Var, "insets");
        m4.e eVarG = l1Var.g(l1.r.g());
        Intrinsics.checkNotNullExpressionValue(eVarG, "getInsets(...)");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), eVarG.d);
        return l1Var;
    }

    private final void i(FrameLayout tabContainer, final e0 insetsViewModel) {
        if (!tabContainer.isLaidOut() || tabContainer.isLayoutRequested()) {
            tabContainer.addOnLayoutChangeListener(new b(insetsViewModel));
        } else {
            insetsViewModel.s(tabContainer.getMeasuredHeight());
        }
        tabContainer.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.disney.wdpro.support.bottombar.y
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                a0.j(insetsViewModel, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(e0 e0Var, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i4 - i2;
        if (i9 != i8 - i7) {
            e0Var.s(i9);
        }
    }

    private final void k(FragmentManager fragmentManager, x1 viewModelStoreOwner, i0.a type) {
        if (type == i0.a.TRIP_EXPLORE) {
            fragmentManager.t1(new c(viewModelStoreOwner), true);
        }
    }

    public final void d(@NotNull i0.a type, @Nullable ViewGroup contentContainer, @NotNull FrameLayout tabContainer, @NotNull androidx.appcompat.app.d activity) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tabContainer, "tabContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (contentContainer == null) {
            return;
        }
        c(type, contentContainer, tabContainer, activity);
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        k(supportFragmentManager, activity, type);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void e(@NotNull i0.a type, @Nullable ViewGroup contentContainer, @NotNull FrameLayout tabContainer, @NotNull Fragment fragment) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tabContainer, "tabContainer");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (contentContainer == null) {
            return;
        }
        androidx.fragment.app.r rVarRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        c(type, contentContainer, tabContainer, rVarRequireActivity);
        FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        androidx.fragment.app.r rVarRequireActivity2 = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity2, "requireActivity(...)");
        k(childFragmentManager, rVarRequireActivity2, type);
    }
}
