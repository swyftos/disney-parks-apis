package com.snap.camerakit.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.snap.camerakit.internal.eh1;
import com.snap.camerakit.internal.vc0;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/snap/camerakit/common/MotionEventSplitFixFrameLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "attributeSetId", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "camera-kit-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MotionEventSplitFixFrameLayout extends FrameLayout {
    public final eh1 a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MotionEventSplitFixFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        vc0.j(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        vc0.j(motionEvent, "ev");
        MotionEvent motionEventC = this.a.c(motionEvent);
        try {
            return super.dispatchTouchEvent(motionEventC);
        } finally {
            motionEventC.recycle();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotionEventSplitFixFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        vc0.j(context, "context");
        this.a = new eh1();
    }
}
