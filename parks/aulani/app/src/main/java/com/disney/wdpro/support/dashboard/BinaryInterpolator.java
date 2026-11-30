package com.disney.wdpro.support.dashboard;

import android.animation.TimeInterpolator;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ActionsView.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/support/dashboard/BinaryInterpolator;", "Landroid/animation/TimeInterpolator;", TtmlNode.CENTER, "", "(F)V", "getCenter", "()F", "getInterpolation", "p0", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class BinaryInterpolator implements TimeInterpolator {
    private final float center;

    public BinaryInterpolator() {
        this(0.0f, 1, null);
    }

    public BinaryInterpolator(float f) {
        this.center = f;
    }

    public /* synthetic */ BinaryInterpolator(float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.5f : f);
    }

    public final float getCenter() {
        return this.center;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float p0) {
        return p0 <= this.center ? 0.0f : 1.0f;
    }
}
