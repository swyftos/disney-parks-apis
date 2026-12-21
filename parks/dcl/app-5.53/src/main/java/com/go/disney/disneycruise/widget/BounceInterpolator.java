package com.go.disney.disneycruise.widget;

import android.view.animation.Interpolator;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: BounceInterpolator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/widget/BounceInterpolator;", "Landroid/view/animation/Interpolator;", "amplitude", "", "frequency", "<init>", "(DD)V", "getInterpolation", "", "time", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class BounceInterpolator implements Interpolator {
    private final double amplitude;
    private final double frequency;

    public BounceInterpolator() {
        this(FolioConstants.AMOUNT_ZERO, FolioConstants.AMOUNT_ZERO, 3, null);
    }

    public BounceInterpolator(double d, double d2) {
        this.amplitude = d;
        this.frequency = d2;
    }

    public /* synthetic */ BounceInterpolator(double d, double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 1.0d : d, (i & 2) != 0 ? 10.0d : d2);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float time) {
        return (float) ((((double) (-1)) * Math.pow(2.718281828459045d, ((double) (-time)) / this.amplitude) * Math.cos(this.frequency * ((double) time))) + ((double) 1));
    }
}
