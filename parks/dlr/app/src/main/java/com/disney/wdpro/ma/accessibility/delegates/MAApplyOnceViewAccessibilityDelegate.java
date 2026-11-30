package com.disney.wdpro.ma.accessibility.delegates;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/accessibility/delegates/MAApplyOnceViewAccessibilityDelegate;", "Landroid/view/View$AccessibilityDelegate;", "consumptionDuration", "", "task", "Lkotlin/Function1;", "Landroid/view/accessibility/AccessibilityNodeInfo;", "", "<init>", "(JLkotlin/jvm/functions/Function1;)V", "startTime", "onInitializeAccessibilityNodeInfo", "host", "Landroid/view/View;", "info", "ma-accessibility_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class MAApplyOnceViewAccessibilityDelegate extends View.AccessibilityDelegate {
    private final long consumptionDuration;
    private final long startTime;

    @NotNull
    private final Function1<AccessibilityNodeInfo, Unit> task;

    /* JADX WARN: Multi-variable type inference failed */
    public MAApplyOnceViewAccessibilityDelegate(long j, @NotNull Function1<? super AccessibilityNodeInfo, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "task");
        this.consumptionDuration = j;
        this.task = function1;
        this.startTime = System.currentTimeMillis();
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(@NotNull View host, @NotNull AccessibilityNodeInfo info) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        if (System.currentTimeMillis() - this.startTime < this.consumptionDuration) {
            this.task.invoke(info);
        } else {
            host.setAccessibilityDelegate(null);
        }
    }
}
