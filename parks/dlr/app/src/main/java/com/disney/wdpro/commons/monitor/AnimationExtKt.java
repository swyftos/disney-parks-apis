package com.disney.wdpro.commons.monitor;

import android.view.View;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\u001a&\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"DEFAULT_TIME_ANIMATION", "", "crossFade", "", "Landroid/view/View;", "otherView", "duration", "enteringViewAlpha", "", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AnimationExtKt {
    public static final long DEFAULT_TIME_ANIMATION = 300;

    public static final void crossFade(@NotNull final View view, @NotNull final View view2, long j, float f) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(view2, "otherView");
        view.animate().alpha(CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA).setDuration(j);
        view2.animate().alpha(f).setDuration(j).withEndAction(new Runnable() { // from class: com.disney.wdpro.dinecheckin.ext.c
            @Override // java.lang.Runnable
            public final void run() {
                AnimationExtKt.crossFade$lambda$0(view, view2);
            }
        });
    }

    public static /* synthetic */ void crossFade$default(View view, View view2, long j, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 300;
        }
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        crossFade(view, view2, j, f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void crossFade$lambda$0(View view, View view2) {
        view.setVisibility(8);
        view2.setVisibility(0);
    }
}
