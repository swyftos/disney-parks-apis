package com.disney.wdpro.recommender.ui.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.di.Slider;
import com.disney.wdpro.recommender.core.themer.MerlinIntType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.databinding.TimePeriodBinding;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001b\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ5\u0010\"\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u000b¢\u0006\u0004\b$\u0010\rJ\u001d\u0010'\u001a\u00020\u000b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00120%H\u0016¢\u0006\u0004\b'\u0010(J\u001d\u0010)\u001a\u00020\u000b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00120%H\u0016¢\u0006\u0004\b)\u0010(J\u000f\u0010*\u001a\u00020\u000bH\u0016¢\u0006\u0004\b*\u0010\rR\"\u0010+\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u0010\u0011R\u0016\u00100\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00102\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00101R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00105R\u0016\u00107\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u00109\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00108R\u0016\u0010:\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00108R\u0016\u0010;\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00108R\u0016\u0010<\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010,R\u0016\u0010=\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00108R\"\u0010\u001a\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0017\u0010O\u001a\u00020N8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR!\u0010V\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001d0S8F¢\u0006\u0006\u001a\u0004\bT\u0010UR!\u0010X\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00190S8F¢\u0006\u0006\u001a\u0004\bW\u0010UR\u0011\u0010Z\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bY\u0010.¨\u0006["}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/AdjustableTimeSlider;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Lcom/disney/wdpro/recommender/core/di/Slider$SliderUpdateInterface;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "setUIElements", "()V", "", "isLeftThumb", "setSliderTime", "(Z)V", "", "percent", "isStartTime", "getTimeDisplayFromSliderPercent", "(FZ)V", "Landroid/view/View;", "accessibilityView", "", "time", "updateSliderTimeAccessibility", "(Landroid/view/View;Ljava/lang/String;Z)V", "", RecommenderServiceConstants.START_TIME, RecommenderServiceConstants.END_TIME, "selectionStartTime", "selectionEndTime", "initializeTimes", "(JJLjava/lang/Long;Ljava/lang/Long;)V", "resetSlider", "", "position", "onLeftThumbUpdate", "([Ljava/lang/Float;)V", "onRightThumbUpdate", "onDrawDimensionsSet", "useTimeIncrements", "Z", "getUseTimeIncrements", "()Z", "setUseTimeIncrements", "_timeSelectIncrements", "I", "_minimumTime", "Ljava/util/Date;", "_startTimeServer", "Ljava/util/Date;", "_endTimeServer", "_selectedStartTime", "J", "_selectedEndTime", "_startTime", "_endTime", "_hasGuestChangedSlider", "_maxTimeRangeDiff", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/recommender/databinding/TimePeriodBinding;", "binding", "Lcom/disney/wdpro/recommender/databinding/TimePeriodBinding;", "Lcom/disney/wdpro/recommender/core/di/Slider;", "slider", "Lcom/disney/wdpro/recommender/core/di/Slider;", "getSlider", "()Lcom/disney/wdpro/recommender/core/di/Slider;", "Lkotlin/Pair;", "getCurrentTimeSelectionsInMills", "()Lkotlin/Pair;", "currentTimeSelectionsInMills", "getCurrentTimeSelectionsAsTimeStrings", "currentTimeSelectionsAsTimeStrings", "getHasGuestChangedSlider", "hasGuestChangedSlider", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class AdjustableTimeSlider extends LinearLayoutCompat implements Slider.SliderUpdateInterface {
    public static final int $stable = 8;
    private long _endTime;

    @Nullable
    private Date _endTimeServer;
    private boolean _hasGuestChangedSlider;
    private long _maxTimeRangeDiff;
    private int _minimumTime;
    private long _selectedEndTime;
    private long _selectedStartTime;
    private long _startTime;

    @Nullable
    private Date _startTimeServer;
    private int _timeSelectIncrements;

    @NotNull
    private final TimePeriodBinding binding;

    @Inject
    public RecommenderThemer recommenderThemer;

    @NotNull
    private final Slider slider;

    @Inject
    public x time;
    private boolean useTimeIncrements;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AdjustableTimeSlider(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void getTimeDisplayFromSliderPercent(float percent, boolean isStartTime) {
        long j = this._endTime;
        long j2 = this._startTime;
        float f = j - j2;
        long jRoundToInt = j2 + ((long) (f * percent));
        if (this.useTimeIncrements) {
            jRoundToInt = ((long) (this._timeSelectIncrements * MathKt.roundToInt((f / this._timeSelectIncrements) * percent))) + this._startTime;
        }
        Date dateJ = getTime().j(jRoundToInt);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(getRecommenderThemer().getString(MerlinStringType.ParkTimeTimeDisplayFormat), getTime().r());
        simpleDateFormat.setTimeZone(getTime().F());
        if (isStartTime) {
            this.binding.startTime.setText(simpleDateFormat.format(dateJ));
            this._startTimeServer = dateJ;
            this._selectedStartTime = dateJ.getTime();
            TimePeriodBinding timePeriodBinding = this.binding;
            updateSliderTimeAccessibility(timePeriodBinding.startTimeAccessibility, timePeriodBinding.startTime.getText().toString(), isStartTime);
            return;
        }
        this.binding.endTime.setText(simpleDateFormat.format(dateJ));
        this._endTimeServer = dateJ;
        this._selectedEndTime = dateJ.getTime();
        TimePeriodBinding timePeriodBinding2 = this.binding;
        updateSliderTimeAccessibility(timePeriodBinding2.endTimeAccessibility, timePeriodBinding2.endTime.getText().toString(), isStartTime);
    }

    static /* synthetic */ void getTimeDisplayFromSliderPercent$default(AdjustableTimeSlider adjustableTimeSlider, float f, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        adjustableTimeSlider.getTimeDisplayFromSliderPercent(f, z);
    }

    public static /* synthetic */ void initializeTimes$default(AdjustableTimeSlider adjustableTimeSlider, long j, long j2, Long l, Long l2, int i, Object obj) {
        if ((i & 4) != 0) {
            l = null;
        }
        if ((i & 8) != 0) {
            l2 = null;
        }
        adjustableTimeSlider.initializeTimes(j, j2, l, l2);
    }

    private final void setSliderTime(boolean isLeftThumb) {
        this._hasGuestChangedSlider = true;
        getTimeDisplayFromSliderPercent(isLeftThumb ? this.slider.getLeftThumbSlidePercent() : this.slider.getRightThumbSlidePercent(), isLeftThumb);
    }

    static /* synthetic */ void setSliderTime$default(AdjustableTimeSlider adjustableTimeSlider, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        adjustableTimeSlider.setSliderTime(z);
    }

    private final void setUIElements() {
        this.slider.setSliderInterface(this);
        int i = getRecommenderThemer().getInt(MerlinIntType.ParkTimeMinimumHourThreshold);
        if (i > 0) {
            this._minimumTime = i * 3600000;
        }
        int i2 = getRecommenderThemer().getInt(MerlinIntType.ParkTimeTimeIncrementMinutes);
        if (i2 > 0) {
            this._timeSelectIncrements = i2 * 60000;
        }
    }

    private final void updateSliderTimeAccessibility(View accessibilityView, String time, boolean isStartTime) {
        com.disney.wdpro.support.util.b.z(accessibilityView, new String[]{isStartTime ? getRecommenderThemer().getString(MerlinStringType.ParkTimeAccessibilitySliderStart) : getRecommenderThemer().getString(MerlinStringType.ParkTimeAccessibilitySliderEnd), time, getRecommenderThemer().getString(MerlinStringType.ParkTimeAccessibilitySliderUpdateDescription, MapsKt.mapOf(TuplesKt.to("text", isStartTime ? getRecommenderThemer().getString(MerlinStringType.ParkTimeAccessibilityOneFinger) : getRecommenderThemer().getString(MerlinStringType.ParkTimeAccessibilityTwoFingers))))});
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final Pair<String, String> getCurrentTimeSelectionsAsTimeStrings() {
        return getVisibility() != 0 ? new Pair<>((Object) null, (Object) null) : new Pair<>(this.binding.startTime.getText().toString(), this.binding.endTime.getText().toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final Pair<Long, Long> getCurrentTimeSelectionsInMills() {
        return getVisibility() != 0 ? new Pair<>((Object) null, (Object) null) : new Pair<>(Long.valueOf(this._selectedStartTime), Long.valueOf(this._selectedEndTime));
    }

    /* JADX INFO: renamed from: getHasGuestChangedSlider, reason: from getter */
    public final boolean get_hasGuestChangedSlider() {
        return this._hasGuestChangedSlider;
    }

    @NotNull
    public final RecommenderThemer getRecommenderThemer() {
        RecommenderThemer recommenderThemer = this.recommenderThemer;
        if (recommenderThemer != null) {
            return recommenderThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderThemer");
        return null;
    }

    @NotNull
    public final Slider getSlider() {
        return this.slider;
    }

    @NotNull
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

    public final void initializeTimes(long startTime, long endTime, @Nullable Long selectionStartTime, @Nullable Long selectionEndTime) {
        long timeInMillis = getTime().i().getTimeInMillis();
        this._startTime = Math.min(Math.max(startTime, timeInMillis - (timeInMillis % ((long) this._timeSelectIncrements))), endTime - ((long) this._minimumTime));
        this._endTime = endTime;
        this._selectedStartTime = startTime;
        this._selectedEndTime = endTime;
        long j = endTime - startTime;
        this._maxTimeRangeDiff = j;
        this.slider.setInitialMaxIncrements((int) (j / ((long) this._timeSelectIncrements)));
        resetSlider();
        this._hasGuestChangedSlider = false;
        if (selectionStartTime != null) {
            this.slider.setLeftThumbSlidePercent((selectionStartTime.longValue() - this._startTime) / this._maxTimeRangeDiff);
            this._hasGuestChangedSlider = true;
        }
        if (selectionEndTime != null) {
            this.slider.setRightThumbSlidePercent(1 - ((this._endTime - selectionEndTime.longValue()) / this._maxTimeRangeDiff));
            this._hasGuestChangedSlider = true;
        }
    }

    public void onDrawDimensionsSet() {
        float fMin = Math.min(this._minimumTime / (this._endTime - this._startTime), 1.0f);
        Slider slider = this.slider;
        slider.setThumbSeparationDistance(fMin * (slider.getGutterDimensions()[2].intValue() - this.slider.getGutterDimensions()[0].intValue()));
    }

    public void onLeftThumbUpdate(@NotNull Float[] position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.binding.startTimeAccessibility.setX(position[0].floatValue() - (this.binding.startTimeAccessibility.getWidth() / 2));
        setSliderTime(true);
    }

    public void onRightThumbUpdate(@NotNull Float[] position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.binding.endTimeAccessibility.setX(position[0].floatValue() - (this.binding.endTimeAccessibility.getWidth() / 2));
        setSliderTime(false);
    }

    public final void resetSlider() {
        onDrawDimensionsSet();
        this.slider.reset();
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    public final void setTime(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setUseTimeIncrements(boolean z) {
        this.useTimeIncrements = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AdjustableTimeSlider(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public AdjustableTimeSlider(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.useTimeIncrements = true;
        this._timeSelectIncrements = 900000;
        this._minimumTime = 14400000;
        TimePeriodBinding timePeriodBindingInflate = TimePeriodBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(timePeriodBindingInflate, "inflate(...)");
        this.binding = timePeriodBindingInflate;
        Slider slider = timePeriodBindingInflate.sliderView;
        Intrinsics.checkNotNullExpressionValue(slider, "sliderView");
        this.slider = slider;
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
        setUIElements();
    }

    public /* synthetic */ AdjustableTimeSlider(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
