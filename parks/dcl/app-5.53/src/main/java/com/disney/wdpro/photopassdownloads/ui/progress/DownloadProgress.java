package com.disney.wdpro.photopassdownloads.ui.progress;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadProgress.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/ui/progress/DownloadProgress;", "", "<init>", "()V", "make", "Lcom/disney/wdpro/photopassdownloads/ui/progress/DownloadProgressCard;", "activity", "Landroid/app/Activity;", "findSuitableParent", "Lcom/disney/wdpro/photopassdownloads/ui/progress/DownloadProgressContainer;", "root", "Landroid/widget/FrameLayout;", "createContainer", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DownloadProgress {
    public static final DownloadProgress INSTANCE = new DownloadProgress();

    private DownloadProgress() {
    }

    public final DownloadProgressCard make(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        FrameLayout frameLayout = (FrameLayout) activity.findViewById(R.id.content);
        Intrinsics.checkNotNull(frameLayout);
        DownloadProgressContainer downloadProgressContainerFindSuitableParent = findSuitableParent(frameLayout);
        if (downloadProgressContainerFindSuitableParent == null) {
            downloadProgressContainerFindSuitableParent = createContainer(frameLayout);
        }
        return downloadProgressContainerFindSuitableParent.addDownload();
    }

    private final DownloadProgressContainer findSuitableParent(FrameLayout root) {
        int childCount = root.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = root.getChildAt(i);
            if (childAt instanceof DownloadProgressContainer) {
                return (DownloadProgressContainer) childAt;
            }
        }
        return null;
    }

    private final DownloadProgressContainer createContainer(FrameLayout root) {
        Context context = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DownloadProgressContainer downloadProgressContainer = new DownloadProgressContainer(context, null, 0, 6, null);
        root.addView(downloadProgressContainer, new FrameLayout.LayoutParams(-1, -2, 80));
        ViewCompat.setOnApplyWindowInsetsListener(downloadProgressContainer, new OnApplyWindowInsetsListener() { // from class: com.disney.wdpro.photopassdownloads.ui.progress.DownloadProgress$$ExternalSyntheticLambda0
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return DownloadProgress.createContainer$lambda$0(view, windowInsetsCompat);
            }
        });
        return downloadProgressContainer;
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
