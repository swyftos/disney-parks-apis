package com.disney.wdpro.photopasslib.ui.compose.base;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.photopasslib.databinding.ComposeFragmentBinding;
import com.disney.wdpro.photopasslib.ui.compose.base.ComposeBaseFragment;
import com.disney.wdpro.photopasslib.ui.compose.entry.ComposeScreenEntryPointKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/compose/base/ComposeBaseFragment;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "ComposableContent", "(Ln1/m;I)V", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ComposeBaseFragment extends f {
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0(final ComposeBaseFragment composeBaseFragment, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-280138064, i, -1, "com.disney.wdpro.photopasslib.ui.compose.base.ComposeBaseFragment.onCreateView.<anonymous> (ComposeBaseFragment.kt:28)");
            }
            ComposeScreenEntryPointKt.ComposeEntryPoint(v.e(-1842827125, true, new Function2() { // from class: w40.a
                public final Object invoke(Object obj, Object obj2) {
                    return ComposeBaseFragment.onCreateView$lambda$0$0(this.a, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 6);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0(ComposeBaseFragment composeBaseFragment, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1842827125, i, -1, "com.disney.wdpro.photopasslib.ui.compose.base.ComposeBaseFragment.onCreateView.<anonymous>.<anonymous> (ComposeBaseFragment.kt:29)");
            }
            composeBaseFragment.ComposableContent(mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    public abstract void ComposableContent(@Nullable m mVar, int i);

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ComposeFragmentBinding composeFragmentBindingInflate = ComposeFragmentBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(composeFragmentBindingInflate, "inflate(...)");
        ComposeView composeView = composeFragmentBindingInflate.composeView;
        Intrinsics.checkNotNullExpressionValue(composeView, "composeView");
        ComposeBaseFragmentKt.setComposeViewContent(this, composeView, v.c(-280138064, true, new Function2() { // from class: w40.b
            public final Object invoke(Object obj, Object obj2) {
                return ComposeBaseFragment.onCreateView$lambda$0(this.a, (m) obj, ((Integer) obj2).intValue());
            }
        }));
        ComposeView root = composeFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }
}
