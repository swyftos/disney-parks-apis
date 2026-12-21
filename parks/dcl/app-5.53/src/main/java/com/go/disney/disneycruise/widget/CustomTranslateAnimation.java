package com.go.disney.disneycruise.widget;

import android.view.animation.Transformation;
import android.view.animation.TranslateAnimation;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomTranslateAnimation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u001bJ\b\u0010\u001d\u001a\u00020\u0011H\u0016R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001e"}, d2 = {"Lcom/go/disney/disneycruise/widget/CustomTranslateAnimation;", "Landroid/view/animation/TranslateAnimation;", "fromXType", "", "fromXValue", "", "toXType", "toXValue", "fromYType", "fromYValue", "toYType", "toYValue", "<init>", "(IFIFIFIF)V", "mElapsedAtPause", "", "mPaused", "", "value", "elapsed", "getElapsed", "()J", "getTransformation", "currentTime", "outTransformation", "Landroid/view/animation/Transformation;", "pause", "", "resume", "hasEnded", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class CustomTranslateAnimation extends TranslateAnimation {
    private long elapsed;
    private long mElapsedAtPause;
    private boolean mPaused;

    public CustomTranslateAnimation(int i, float f, int i2, float f2, int i3, float f3, int i4, float f4) {
        super(i, f, i2, f2, i3, f3, i4, f4);
    }

    public final long getElapsed() {
        return this.elapsed;
    }

    @Override // android.view.animation.Animation
    public boolean getTransformation(long currentTime, Transformation outTransformation) {
        Intrinsics.checkNotNullParameter(outTransformation, "outTransformation");
        this.elapsed = currentTime - getStartTime();
        if (this.mPaused && this.mElapsedAtPause == 0) {
            this.mElapsedAtPause = currentTime - getStartTime();
        }
        if (this.mPaused) {
            setStartTime(currentTime - this.mElapsedAtPause);
        }
        return super.getTransformation(currentTime, outTransformation);
    }

    public final void pause() {
        this.mElapsedAtPause = 0L;
        this.mPaused = true;
    }

    public final void resume() {
        this.mPaused = false;
    }

    @Override // android.view.animation.Animation
    public boolean hasEnded() {
        return super.hasEnded();
    }
}
