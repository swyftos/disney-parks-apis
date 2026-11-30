package com.disney.wdpro.photopasslib.ui.compose.base;

import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.f3;
import androidx.fragment.app.Fragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import n1.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a'\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/fragment/app/Fragment;", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "Lkotlin/Function0;", "", "content", "setComposeViewContent", "(Landroidx/fragment/app/Fragment;Landroidx/compose/ui/platform/ComposeView;Lkotlin/jvm/functions/Function2;)V", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ComposeBaseFragmentKt {
    public static final void setComposeViewContent(@NotNull Fragment fragment, @NotNull ComposeView composeView, @NotNull Function2<? super m, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        Intrinsics.checkNotNullParameter(function2, "content");
        composeView.setViewCompositionStrategy(f3.d.b);
        composeView.setContent(function2);
    }
}
