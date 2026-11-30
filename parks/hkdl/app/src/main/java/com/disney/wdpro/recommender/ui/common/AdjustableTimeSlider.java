package com.disney.wdpro.recommender.ui.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.appcompat.widget.LinearLayoutCompat;
import b50.i0;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.di.Slider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import m40.b;
import x40.d;
import x40.e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\r2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\r2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010\u000fR\u0016\u0010!\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010#\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\"R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010&R\u0016\u0010(\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u0016\u0010)\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010&R\u0016\u0010*\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\u001dR\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0017\u00106\u001a\u0002058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R!\u0010D\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010$\u0012\u0006\u0012\u0004\u0018\u00010$0A8F¢\u0006\u0006\u001a\u0004\bB\u0010CR!\u0010G\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010E\u0012\u0006\u0012\u0004\u0018\u00010E0A8F¢\u0006\u0006\u001a\u0004\bF\u0010CR\u0011\u0010I\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bH\u0010\u001f¨\u0006J"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/AdjustableTimeSlider;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Lcom/disney/wdpro/recommender/core/di/Slider$b;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "isLeftThumb", "", "setSliderTime", "(Z)V", "", "percent", "isStartTime", "h", "(FZ)V", "", "position", "f", "([Ljava/lang/Float;)V", "g", "a", "()V", "useTimeIncrements", "Z", "getUseTimeIncrements", "()Z", "setUseTimeIncrements", "_timeSelectIncrements", "I", "_minimumTime", "", "_selectedStartTime", "J", "_selectedEndTime", "_startTime", "_endTime", "_hasGuestChangedSlider", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lb50/i0;", "binding", "Lb50/i0;", "Lcom/disney/wdpro/recommender/core/di/Slider;", "slider", "Lcom/disney/wdpro/recommender/core/di/Slider;", "getSlider", "()Lcom/disney/wdpro/recommender/core/di/Slider;", "Lx40/e;", "recommenderThemer", "Lx40/e;", "getRecommenderThemer", "()Lx40/e;", "setRecommenderThemer", "(Lx40/e;)V", "Lkotlin/Pair;", "getCurrentTimeSelectionsInMills", "()Lkotlin/Pair;", "currentTimeSelectionsInMills", "", "getCurrentTimeSelectionsAsTimeStrings", "currentTimeSelectionsAsTimeStrings", "getHasGuestChangedSlider", "hasGuestChangedSlider", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdjustableTimeSlider extends LinearLayoutCompat implements Slider.b {
    private long _endTime;
    private boolean _hasGuestChangedSlider;
    private int _minimumTime;
    private long _selectedEndTime;
    private long _selectedStartTime;
    private long _startTime;
    private int _timeSelectIncrements;
    private final i0 binding;
    private final Slider slider;

    @Inject
    public x time;
    private boolean useTimeIncrements;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AdjustableTimeSlider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void h(float percent, boolean isStartTime) {
        long j = this._endTime;
        long j2 = this._startTime;
        float f = j - j2;
        long jRoundToInt = j2 + ((long) (f * percent));
        if (this.useTimeIncrements) {
            jRoundToInt = this._startTime + ((long) (this._timeSelectIncrements * MathKt.roundToInt((f / this._timeSelectIncrements) * percent)));
        }
        getTime().i(jRoundToInt);
        getRecommenderThemer();
        d dVar = d.BackgroundBackgroundImageUrl;
        throw null;
    }

    private final void setSliderTime(boolean isLeftThumb) {
        this._hasGuestChangedSlider = true;
        h(isLeftThumb ? this.slider.getLeftThumbSlidePercent() : this.slider.getRightThumbSlidePercent(), isLeftThumb);
    }

    @Override // com.disney.wdpro.recommender.core.di.Slider.b
    public void a() {
        float fMin = Math.min(this._minimumTime / (this._endTime - this._startTime), 1.0f);
        Slider slider = this.slider;
        slider.setThumbSeparationDistance(fMin * (slider.getGutterDimensions()[2].intValue() - this.slider.getGutterDimensions()[0].intValue()));
    }

    @Override // com.disney.wdpro.recommender.core.di.Slider.b
    public void f(Float[] position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.binding.startTimeAccessibility.setX(position[0].floatValue() - (this.binding.startTimeAccessibility.getWidth() / 2));
        setSliderTime(true);
    }

    @Override // com.disney.wdpro.recommender.core.di.Slider.b
    public void g(Float[] position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.binding.endTimeAccessibility.setX(position[0].floatValue() - (this.binding.endTimeAccessibility.getWidth() / 2));
        setSliderTime(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair<String, String> getCurrentTimeSelectionsAsTimeStrings() {
        return getVisibility() != 0 ? new Pair<>((Object) null, (Object) null) : new Pair<>(this.binding.startTime.getText().toString(), this.binding.endTime.getText().toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair<Long, Long> getCurrentTimeSelectionsInMills() {
        return getVisibility() != 0 ? new Pair<>((Object) null, (Object) null) : new Pair<>(Long.valueOf(this._selectedStartTime), Long.valueOf(this._selectedEndTime));
    }

    /* JADX INFO: renamed from: getHasGuestChangedSlider, reason: from getter */
    public final boolean get_hasGuestChangedSlider() {
        return this._hasGuestChangedSlider;
    }

    public final e getRecommenderThemer() {
        Intrinsics.throwUninitializedPropertyAccessException("recommenderThemer");
        return null;
    }

    public final Slider getSlider() {
        return this.slider;
    }

    public final x getTime() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    public final boolean getUseTimeIncrements() {
        return this.useTimeIncrements;
    }

    public final void setRecommenderThemer(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
    }

    public final void setTime(x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setUseTimeIncrements(boolean z) {
        this.useTimeIncrements = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public AdjustableTimeSlider(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.useTimeIncrements = true;
        this._timeSelectIncrements = 900000;
        this._minimumTime = 14400000;
        i0 i0VarC = i0.c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(i0VarC, "inflate(...)");
        this.binding = i0VarC;
        Slider slider = i0VarC.sliderView;
        Intrinsics.checkNotNullExpressionValue(slider, "sliderView");
        this.slider = slider;
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        ((b) applicationContext).a();
        throw null;
    }

    public /* synthetic */ AdjustableTimeSlider(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
