package com.disney.wdpro.photopassdownloads.ui.snackbar;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SnackBar.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tJ\u001a\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0002¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/ui/snackbar/SnackBar;", "", "<init>", "()V", "make", "Lcom/disney/wdpro/photopassdownloads/ui/snackbar/SnackBarCard;", "activity", "Landroid/app/Activity;", "offsetView", "Landroid/view/View;", "makeFromRoot", "root", "Landroid/widget/FrameLayout;", "findSuitableParent", "Lcom/disney/wdpro/photopassdownloads/ui/snackbar/SnackBarContainer;", "createContainer", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SnackBar {
    public static final SnackBar INSTANCE = new SnackBar();

    private SnackBar() {
    }

    public final SnackBarCard make(Activity activity, View offsetView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        View viewFindViewById = activity.findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        return makeFromRoot((FrameLayout) viewFindViewById, offsetView);
    }

    private final SnackBarCard makeFromRoot(FrameLayout root, View offsetView) {
        SnackBarContainer snackBarContainerFindSuitableParent = findSuitableParent(root);
        if (snackBarContainerFindSuitableParent == null) {
            snackBarContainerFindSuitableParent = createContainer(root);
        }
        if (offsetView != null) {
            ViewGroup.LayoutParams layoutParams = snackBarContainerFindSuitableParent.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.bottomMargin = offsetView.getLayoutParams().height;
            snackBarContainerFindSuitableParent.setLayoutParams(layoutParams2);
        }
        return snackBarContainerFindSuitableParent.addSnackBar();
    }

    private final SnackBarContainer findSuitableParent(FrameLayout root) {
        int childCount = root.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = root.getChildAt(i);
            if (childAt instanceof SnackBarContainer) {
                return (SnackBarContainer) childAt;
            }
        }
        return null;
    }

    private final SnackBarContainer createContainer(FrameLayout root) {
        Context context = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        SnackBarContainer snackBarContainer = new SnackBarContainer(context, null, 0, 6, null);
        root.addView(snackBarContainer, new FrameLayout.LayoutParams(-1, -2, 80));
        ViewCompat.setOnApplyWindowInsetsListener(snackBarContainer, new OnApplyWindowInsetsListener() { // from class: com.disney.wdpro.photopassdownloads.ui.snackbar.SnackBar$$ExternalSyntheticLambda0
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return SnackBar.createContainer$lambda$0(view, windowInsetsCompat);
            }
        });
        return snackBarContainer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat createContainer$lambda$0(View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        v.setPadding(v.getPaddingLeft(), v.getPaddingTop(), v.getPaddingRight(), insets2.bottom);
        return insets;
    }
}
