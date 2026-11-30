package com.go.disney.disneycruise.athome.activity;

import androidx.core.content.ContextCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import kotlin.Metadata;

/* JADX INFO: compiled from: DclWebViewActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\"\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"applyStatusBar", "", "Lcom/go/disney/disneycruise/athome/activity/DclWebViewActivity;", "colorRes", "", "lightIcons", "", "CLOSE_ANIMATION_BUFFER_MS", "", "dcl-athome_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DclWebViewActivityKt {
    private static final long CLOSE_ANIMATION_BUFFER_MS = 50;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyStatusBar(DclWebViewActivity dclWebViewActivity, int i, boolean z) {
        dclWebViewActivity.getWindow().setStatusBarColor(ContextCompat.getColor(dclWebViewActivity, i));
        new WindowInsetsControllerCompat(dclWebViewActivity.getWindow(), dclWebViewActivity.getWindow().getDecorView()).setAppearanceLightStatusBars(z);
    }
}
