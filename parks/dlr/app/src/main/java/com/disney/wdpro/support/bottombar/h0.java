package com.disney.wdpro.support.bottombar;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.s0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a-\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\t\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/support/bottombar/e0;", "Landroidx/lifecycle/e0;", "lifecycleOwner", "", "Landroid/view/View;", "views", "", "c", "(Lcom/disney/wdpro/support/bottombar/e0;Landroidx/lifecycle/e0;[Landroid/view/View;)V", "e", "disney-support-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigationBarInsetsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationBarInsetsViewModel.kt\ncom/disney/wdpro/support/bottombar/NavigationBarInsetsViewModelKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,105:1\n11561#2:106\n11896#2,3:107\n13805#2,2:110\n13870#2,3:112\n*S KotlinDebug\n*F\n+ 1 NavigationBarInsetsViewModel.kt\ncom/disney/wdpro/support/bottombar/NavigationBarInsetsViewModelKt\n*L\n92#1:106\n92#1:107,3\n59#1:110,2\n97#1:112,3\n*E\n"})
public final class h0 {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class a implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        a(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    public static final void c(@NotNull e0 e0Var, @NotNull androidx.lifecycle.e0 e0Var2, @NotNull final View... viewArr) {
        Intrinsics.checkNotNullParameter(e0Var, "<this>");
        Intrinsics.checkNotNullParameter(e0Var2, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewArr, "views");
        e0Var.r().observe(e0Var2, new a(new Function1() { // from class: com.disney.wdpro.support.bottombar.g0
            public final Object invoke(Object obj) {
                return h0.d(viewArr, (Integer) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(View[] viewArr, Integer num) {
        for (View view : viewArr) {
            int paddingLeft = view.getPaddingLeft();
            int paddingTop = view.getPaddingTop();
            int paddingRight = view.getPaddingRight();
            Intrinsics.checkNotNull(num);
            view.setPadding(paddingLeft, paddingTop, paddingRight, num.intValue());
            if (view instanceof ViewGroup) {
                ((ViewGroup) view).setClipToPadding(num.intValue() == 0);
            }
        }
        return Unit.INSTANCE;
    }

    public static final void e(@NotNull e0 e0Var, @NotNull androidx.lifecycle.e0 e0Var2, @NotNull final View... viewArr) {
        Intrinsics.checkNotNullParameter(e0Var, "<this>");
        Intrinsics.checkNotNullParameter(e0Var2, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewArr, "views");
        final ArrayList arrayList = new ArrayList(viewArr.length);
        for (View view : viewArr) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            arrayList.add(Integer.valueOf(marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0));
        }
        e0Var.r().observe(e0Var2, new a(new Function1() { // from class: com.disney.wdpro.support.bottombar.f0
            public final Object invoke(Object obj) {
                return h0.f(viewArr, arrayList, (Integer) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(View[] viewArr, List list, Integer num) {
        int length = viewArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            View view = viewArr[i];
            int i3 = i2 + 1;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                int iIntValue = ((Number) list.get(i2)).intValue();
                Intrinsics.checkNotNull(num);
                marginLayoutParams.bottomMargin = iIntValue + num.intValue();
                view.setLayoutParams(marginLayoutParams);
            }
            i++;
            i2 = i3;
        }
        return Unit.INSTANCE;
    }
}
