package com.disney.wdpro.photopasscommons.ext;

import android.view.View;
import androidx.activity.o0;
import androidx.activity.t0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.e0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a5\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\b\b\u0000\u0010\u0007*\u00020\u0006*\u00020\u00002\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/fragment/app/Fragment;", "Lkotlin/Function0;", "", "onBackPressed", "a", "(Landroidx/fragment/app/Fragment;Lkotlin/jvm/functions/Function0;)V", "Lz9/a;", "T", "Lkotlin/Function1;", "Landroid/view/View;", "viewBindingFactory", "Lcom/disney/wdpro/photopasscommons/ext/i;", "b", "(Landroidx/fragment/app/Fragment;Lkotlin/jvm/functions/Function1;)Lcom/disney/wdpro/photopasscommons/ext/i;", "photopasscommons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class g {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/photopasscommons/ext/g$a", "Landroidx/activity/o0;", "", "handleOnBackPressed", "()V", "photopasscommons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends o0 {
        final /* synthetic */ Function0<Unit> $onBackPressed;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function0<Unit> function0) {
            super(true);
            this.$onBackPressed = function0;
        }

        public void handleOnBackPressed() {
            this.$onBackPressed.invoke();
        }
    }

    public static final void a(@NotNull Fragment fragment, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(function0, "onBackPressed");
        a aVar = new a(function0);
        t0 onBackPressedDispatcher = fragment.requireActivity().getOnBackPressedDispatcher();
        e0 viewLifecycleOwner = fragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        onBackPressedDispatcher.g(viewLifecycleOwner, aVar);
    }

    @NotNull
    public static final <T extends z9.a> i<T> b(@NotNull Fragment fragment, @NotNull Function1<? super View, ? extends T> function1) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(function1, "viewBindingFactory");
        return new i<>(fragment, function1);
    }
}
