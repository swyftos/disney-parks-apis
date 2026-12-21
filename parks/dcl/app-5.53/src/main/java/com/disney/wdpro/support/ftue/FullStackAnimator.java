package com.disney.wdpro.support.ftue;

import android.content.Context;
import android.view.View;
import androidx.core.animation.LinearInterpolator;
import androidx.core.animation.ValueAnimator;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewAnimator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nH\u0016J \u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/support/ftue/FullStackAnimator;", "Lcom/disney/wdpro/support/ftue/ViewAnimator;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "entry", "", "view", "Landroid/view/View;", "endListener", "Lkotlin/Function0;", "exit", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class FullStackAnimator extends ViewAnimator {
    private final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullStackAnimator(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.disney.wdpro.support.ftue.ViewAnimator
    public void entry(View view, Function0<Unit> endListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        ValueAnimator valueAnimatorInitAnimator = initAnimator(new LinearInterpolator(), view, screenHeight(), 0.0f, endListener);
        valueAnimatorInitAnimator.setDuration(1000L);
        valueAnimatorInitAnimator.start();
    }

    @Override // com.disney.wdpro.support.ftue.ViewAnimator
    public void exit(View view, Function0<Unit> endListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        ValueAnimator valueAnimatorInitAnimator = initAnimator(new LinearInterpolator(), view, 0.0f, screenHeight(), endListener);
        valueAnimatorInitAnimator.setDuration(1000L);
        valueAnimatorInitAnimator.start();
    }
}
