package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.views;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/views/SuperscriptSpanAdjuster;", "Landroid/text/style/MetricAffectingSpan;", "<init>", "()V", "ratio", "", "(D)V", "getRatio", "()D", "setRatio", "updateDrawState", "", "ds", "Landroid/text/TextPaint;", "updateMeasureState", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SuperscriptSpanAdjuster extends MetricAffectingSpan {
    private double ratio;

    public SuperscriptSpanAdjuster() {
        this.ratio = 0.5d;
    }

    public final double getRatio() {
        return this.ratio;
    }

    public final void setRatio(double d) {
        this.ratio = d;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(@NotNull TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        ds.baselineShift = (int) (((double) ds.baselineShift) + ((this.ratio - ((double) 1)) * ((double) (ds.getTextSize() - ds.descent()))));
        ds.setTextSize((float) (((double) ds.getTextSize()) * this.ratio));
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(@NotNull TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        updateDrawState(ds);
    }

    public SuperscriptSpanAdjuster(double d) {
        this.ratio = d;
    }
}
