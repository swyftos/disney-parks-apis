package com.disney.wdpro.support.recyclerview;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class DisneyLinearSmoothScroller extends LinearSmoothScroller {
    protected static final float MILLISECONDS_PER_INCH = 25.0f;
    protected float millisecondsPerInch;
    protected int snapPreference;
    protected TargetViewPositionListener targetViewPositionListener;

    @Retention(RetentionPolicy.SOURCE)
    public @interface SnapPreference {
        public static final int SNAP_TO_ANY = 0;
        public static final int SNAP_TO_END = 1;
        public static final int SNAP_TO_START = -1;
    }

    public interface TargetViewPositionListener {
        int getTargetViewPosition();
    }

    private DisneyLinearSmoothScroller(Context context, Builder builder) {
        super(context);
        this.millisecondsPerInch = builder.millisecondsPerInch;
        this.snapPreference = builder.snapPreference;
        setTargetPosition(builder.targetPosition);
        this.targetViewPositionListener = builder.targetViewPositionListener;
    }

    protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        return this.millisecondsPerInch / displayMetrics.densityDpi;
    }

    protected int getSnapPreference() {
        return this.snapPreference;
    }

    public float getMillisecondsPerInch() {
        return this.millisecondsPerInch;
    }

    protected int getVerticalSnapPreference() {
        return getSnapPreference();
    }

    protected int getHorizontalSnapPreference() {
        return getSnapPreference();
    }

    public void startSmoothScroll(RecyclerView recyclerView) {
        TargetViewPositionListener targetViewPositionListener = this.targetViewPositionListener;
        if (targetViewPositionListener != null) {
            setTargetPosition(targetViewPositionListener.getTargetViewPosition());
        }
        recyclerView.getLayoutManager().startSmoothScroll(this);
    }

    public static class Builder {
        private float millisecondsPerInch;
        private int snapPreference;
        private int targetPosition;
        private TargetViewPositionListener targetViewPositionListener;

        private Builder() {
            this.snapPreference = -1;
            this.millisecondsPerInch = DisneyLinearSmoothScroller.MILLISECONDS_PER_INCH;
        }

        public Builder(int targetPosition) {
            this();
            this.targetPosition = targetPosition;
        }

        public Builder setMillisecondsPerInch(float millisecondsPerInch) {
            if (millisecondsPerInch < 0.0f) {
                millisecondsPerInch = DisneyLinearSmoothScroller.MILLISECONDS_PER_INCH;
            }
            this.millisecondsPerInch = millisecondsPerInch;
            return this;
        }

        public Builder setSnapPreference(int snapPreference) {
            this.snapPreference = snapPreference;
            return this;
        }

        public DisneyLinearSmoothScroller build(Context context) {
            return new DisneyLinearSmoothScroller(context, this);
        }
    }
}
