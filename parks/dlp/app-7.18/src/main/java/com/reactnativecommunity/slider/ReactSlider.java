package com.reactnativecommunity.slider;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.facebook.react.modules.i18nmanager.I18nUtil;
import java.net.URL;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class ReactSlider extends AppCompatSeekBar {
    private static int DEFAULT_TOTAL_STEPS = 128;
    private boolean isSliding;
    private List mAccessibilityIncrements;
    private String mAccessibilityUnits;
    private int mLowerLimit;
    private double mMaxValue;
    private double mMinValue;
    private double mRealLowerLimit;
    private double mRealUpperLimit;
    private double mStep;
    private double mStepCalculated;
    private int mUpperLimit;
    private double mValue;

    private void disableStateListAnimatorIfNeeded() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReactSlider(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mMinValue = 0.0d;
        this.mMaxValue = 0.0d;
        this.mValue = 0.0d;
        this.isSliding = false;
        this.mStep = 0.0d;
        this.mStepCalculated = 0.0d;
        this.mRealLowerLimit = -9.223372036854776E18d;
        this.mRealUpperLimit = 9.223372036854776E18d;
        super/*android.view.View*/.setLayoutDirection(I18nUtil.getInstance().isRTL(context) ? 1 : 0);
        disableStateListAnimatorIfNeeded();
    }

    void setMaxValue(double d) {
        this.mMaxValue = d;
        updateAll();
    }

    void setMinValue(double d) {
        this.mMinValue = d;
        updateAll();
    }

    int getValidProgressValue(int i) {
        if (i < getLowerLimit()) {
            return getLowerLimit();
        }
        return i > getUpperLimit() ? getUpperLimit() : i;
    }

    void setValue(double d) {
        this.mValue = d;
        updateValue();
    }

    void setStep(double d) {
        this.mStep = d;
        updateAll();
    }

    void setLowerLimit(double d) {
        this.mRealLowerLimit = d;
        updateLowerLimit();
    }

    void setUpperLimit(double d) {
        this.mRealUpperLimit = d;
        updateUpperLimit();
    }

    int getLowerLimit() {
        return this.mLowerLimit;
    }

    int getUpperLimit() {
        return this.mUpperLimit;
    }

    boolean isSliding() {
        return this.isSliding;
    }

    void isSliding(boolean z) {
        this.isSliding = z;
    }

    void setAccessibilityUnits(String str) {
        this.mAccessibilityUnits = str;
    }

    void setAccessibilityIncrements(List<String> list) {
        this.mAccessibilityIncrements = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super/*android.view.View*/.onPopulateAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 32768 || (accessibilityEvent.getEventType() == 4 && isAccessibilityFocused())) {
            setupAccessibility((int) this.mValue);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void announceForAccessibility(CharSequence charSequence) {
        Context context = getContext();
        final AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            final AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(16384);
            accessibilityEventObtain.setClassName(getClass().getName());
            accessibilityEventObtain.setPackageName(context.getPackageName());
            accessibilityEventObtain.getText().add(charSequence);
            new Timer().schedule(new TimerTask() { // from class: com.reactnativecommunity.slider.ReactSlider.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
                }
            }, 1000L);
        }
    }

    public void setupAccessibility(int i) {
        List list;
        if (this.mAccessibilityUnits == null || (list = this.mAccessibilityIncrements) == null || list.size() - 1 != ((int) this.mMaxValue)) {
            return;
        }
        String str = (String) this.mAccessibilityIncrements.get(i);
        int length = this.mAccessibilityUnits.length();
        String strSubstring = this.mAccessibilityUnits;
        if (str != null && Integer.parseInt(str) == 1) {
            strSubstring = strSubstring.substring(0, length - 1);
        }
        announceForAccessibility(String.format("%s %s", str, strSubstring));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public double toRealProgress(int i) {
        if (i == getMax()) {
            return this.mMaxValue;
        }
        return (((double) i) * getStepValue()) + this.mMinValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void updateAll() {
        if (this.mStep == 0.0d) {
            this.mStepCalculated = (this.mMaxValue - this.mMinValue) / ((double) DEFAULT_TOTAL_STEPS);
        }
        setMax(getTotalSteps());
        setKeyProgressIncrement(1);
        updateLowerLimit();
        updateUpperLimit();
        updateValue();
    }

    private void updateLowerLimit() {
        double dMax = Math.max(this.mRealLowerLimit, this.mMinValue);
        double d = this.mMinValue;
        int iRound = (int) Math.round(((dMax - d) / (this.mMaxValue - d)) * ((double) getTotalSteps()));
        int i = this.mUpperLimit;
        if (iRound > i) {
            Log.d("Invalid configuration", "upperLimit < lowerLimit; lowerLimit not set");
        } else {
            this.mLowerLimit = Math.min(iRound, i);
        }
    }

    private void updateUpperLimit() {
        double dMin = Math.min(this.mRealUpperLimit, this.mMaxValue);
        double d = this.mMinValue;
        int iRound = (int) Math.round(((dMin - d) / (this.mMaxValue - d)) * ((double) getTotalSteps()));
        if (this.mLowerLimit > iRound) {
            Log.d("Invalid configuration", "upperLimit < lowerLimit; upperLimit not set");
        } else {
            this.mUpperLimit = iRound;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void updateValue() {
        double d = this.mValue;
        double d2 = this.mMinValue;
        setProgress((int) Math.round(((d - d2) / (this.mMaxValue - d2)) * ((double) getTotalSteps())));
    }

    private int getTotalSteps() {
        return (int) Math.ceil((this.mMaxValue - this.mMinValue) / getStepValue());
    }

    private double getStepValue() {
        double d = this.mStep;
        return d > 0.0d ? d : this.mStepCalculated;
    }

    private BitmapDrawable getBitmapDrawable(final String str) {
        try {
            return (BitmapDrawable) Executors.newSingleThreadExecutor().submit(new Callable() { // from class: com.reactnativecommunity.slider.ReactSlider.2
                @Override // java.util.concurrent.Callable
                public BitmapDrawable call() {
                    Bitmap bitmapDecodeStream;
                    try {
                        if (str.startsWith("http://") || str.startsWith("https://") || str.startsWith("file://") || str.startsWith("asset://") || str.startsWith("data:")) {
                            bitmapDecodeStream = BitmapFactory.decodeStream(new URL(str).openStream());
                        } else {
                            bitmapDecodeStream = BitmapFactory.decodeResource(ReactSlider.this.getResources(), ReactSlider.this.getResources().getIdentifier(str, "drawable", ReactSlider.this.getContext().getPackageName()));
                        }
                        return new BitmapDrawable(ReactSlider.this.getResources(), bitmapDecodeStream);
                    } catch (Exception e) {
                        e.printStackTrace();
                        return null;
                    }
                }
            }).get();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setThumbImage(String str) {
        if (str != null) {
            setThumb(getBitmapDrawable(str));
            setSplitTrack(false);
        } else {
            setThumb(getThumb());
        }
    }
}
