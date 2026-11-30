package com.disney.hkdlcore.extensions;

import android.content.res.ColorStateList;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.activity.o0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.R;
import com.disney.hkdlcore.databinding.CoreLoadingBinding;
import com.disney.hkdlcore.views.bases.BaseNavHostActivity;
import com.disney.hkdlcore.views.loading.LoadingState;
import com.disney.wdpro.support.widget.LoadingSpinner;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0012\u0010\u0005\u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0007"}, d2 = {"set", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/databinding/CoreLoadingBinding;", "loadingState", "Lcom/disney/hkdlcore/views/loading/LoadingState;", "setLoading", "Landroidx/fragment/app/Fragment;", "hkdl-core-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nLoadingX.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoadingX.kt\ncom/disney/hkdlcore/extensions/LoadingXKt\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,123:1\n257#2,2:124\n257#2,2:126\n257#2,2:128\n*S KotlinDebug\n*F\n+ 1 LoadingX.kt\ncom/disney/hkdlcore/extensions/LoadingXKt\n*L\n76#1:124,2\n82#1:126,2\n93#1:128,2\n*E\n"})
public final class LoadingXKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void set(final CoreLoadingBinding coreLoadingBinding, LoadingState loadingState) throws NoWhenBranchMatchedException {
        final Integer numValueOf;
        Intrinsics.checkNotNullParameter(coreLoadingBinding, "<this>");
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
        int dimensionPixelSize = coreLoadingBinding.getRoot().getContext().getResources().getDimensionPixelSize(R.dimen.action_bar_height);
        int dimensionPixelSize2 = coreLoadingBinding.getRoot().getContext().getResources().getDimensionPixelSize(R.dimen.loading_size_large);
        int dimensionPixelSize3 = coreLoadingBinding.getRoot().getContext().getResources().getDimensionPixelSize(R.dimen.loading_size_normal);
        final int color = androidx.core.content.a.getColor(coreLoadingBinding.getRoot().getContext(), R.color.white_50_alpha);
        final ColorStateList colorStateListValueOf = ColorStateList.valueOf(androidx.core.content.a.getColor(coreLoadingBinding.getRoot().getContext(), R.color.white));
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
        final boolean z = true;
        final int i = 0;
        final Integer numValueOf2 = null;
        if (loadingState instanceof LoadingState.FullScreenLoading) {
            numValueOf = Integer.valueOf(dimensionPixelSize2);
            colorStateListValueOf = null;
        } else if (loadingState instanceof LoadingState.FullScreenLoadingEnableToolbar) {
            i = -1;
            colorStateListValueOf = null;
            numValueOf2 = Integer.valueOf(dimensionPixelSize);
            numValueOf = Integer.valueOf(dimensionPixelSize2);
        } else if (Intrinsics.areEqual(loadingState, LoadingState.TransparentLoading.INSTANCE)) {
            numValueOf2 = Integer.valueOf(dimensionPixelSize);
            numValueOf = Integer.valueOf(dimensionPixelSize3);
        } else {
            if (!Intrinsics.areEqual(loadingState, LoadingState.Completed.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            color = 0;
            z = false;
            numValueOf = null;
            colorStateListValueOf = null;
        }
        coreLoadingBinding.loadingContainer.post(new Runnable() { // from class: com.disney.hkdlcore.extensions.a
            @Override // java.lang.Runnable
            public final void run() {
                LoadingXKt.set$lambda$0(coreLoadingBinding, z, i, numValueOf2);
            }
        });
        coreLoadingBinding.loading.post(new Runnable() { // from class: com.disney.hkdlcore.extensions.b
            @Override // java.lang.Runnable
            public final void run() {
                LoadingXKt.set$lambda$1(coreLoadingBinding, z, colorStateListValueOf, numValueOf);
            }
        });
        coreLoadingBinding.loadingBackground.post(new Runnable() { // from class: com.disney.hkdlcore.extensions.c
            @Override // java.lang.Runnable
            public final void run() {
                LoadingXKt.set$lambda$2(coreLoadingBinding, z, color);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void set$lambda$0(CoreLoadingBinding coreLoadingBinding, boolean z, int i, Integer num) {
        ConstraintLayout constraintLayout = coreLoadingBinding.loadingContainer;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "loadingContainer");
        constraintLayout.setVisibility(z ? 0 : 8);
        coreLoadingBinding.loadingContainer.setBackgroundColor(i);
        ConstraintLayout constraintLayout2 = coreLoadingBinding.loadingContainer;
        Intrinsics.checkNotNullExpressionValue(constraintLayout2, "loadingContainer");
        ViewKt.setMargins(constraintLayout2, 0, num != null ? num.intValue() : 0, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void set$lambda$1(CoreLoadingBinding coreLoadingBinding, boolean z, ColorStateList colorStateList, Integer num) {
        LoadingSpinner loadingSpinner = coreLoadingBinding.loading;
        Intrinsics.checkNotNullExpressionValue(loadingSpinner, "loading");
        loadingSpinner.setVisibility(z ? 0 : 8);
        coreLoadingBinding.loading.setBackgroundTintList(colorStateList);
        ViewGroup.LayoutParams layoutParams = coreLoadingBinding.loading.getLayoutParams();
        if (num != null) {
            layoutParams.width = num.intValue();
            layoutParams.height = num.intValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void set$lambda$2(CoreLoadingBinding coreLoadingBinding, boolean z, int i) {
        LinearLayout linearLayout = coreLoadingBinding.loadingBackground;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "loadingBackground");
        linearLayout.setVisibility(z ? 0 : 8);
        coreLoadingBinding.loadingBackground.setBackgroundColor(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void setLoading(Fragment fragment, LoadingState loadingState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
        BaseNavHostActivity activity = fragment.getActivity();
        CoreLoadingBinding loadingView = activity instanceof BaseNavHostActivity ? activity.getLoadingView() : null;
        if (loadingState instanceof LoadingState.FullScreenLoading) {
            fragment.requireActivity().getOnBackPressedDispatcher().g(fragment, new o0() { // from class: com.disney.hkdlcore.extensions.LoadingXKt.setLoading.1
                public void handleOnBackPressed() {
                }
            });
        }
        if (loadingView != null) {
            set(loadingView, loadingState);
        }
    }
}
