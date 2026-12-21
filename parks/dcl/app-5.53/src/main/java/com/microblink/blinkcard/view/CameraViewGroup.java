package com.microblink.blinkcard.view;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.microblink.blinkcard.hardware.orientation.Orientation;
import com.microblink.blinkcard.hardware.orientation.OrientationChangeListener;
import com.microblink.blinkcard.secured.IIIlIIIIll;
import com.microblink.blinkcard.secured.lIIlllIlll;
import com.microblink.blinkcard.util.Log;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import java.util.Iterator;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class CameraViewGroup extends BaseCameraView {
    private boolean IIIIlIllIl;
    private lIIlllIlll IIllllllll;
    private IIIlIIIIll IlIIIlIIIl;
    private boolean lIlIIIlIll;
    private int llllIllllI;

    /* JADX INFO: compiled from: line */
    public class CameraViewGroupOrientationChangeListener extends BaseCameraView.BaseOrientationChangeListener {
        final /* synthetic */ RecognizerRunnerView IlIllIlIIl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        protected CameraViewGroupOrientationChangeListener(RecognizerRunnerView recognizerRunnerView) {
            super();
            this.IlIllIlIIl = recognizerRunnerView;
        }

        @Override // com.microblink.blinkcard.view.BaseCameraView.BaseOrientationChangeListener, com.microblink.blinkcard.hardware.orientation.OrientationChangeListener
        public void onOrientationChange(Orientation orientation) {
            super.onOrientationChange(orientation);
            if (this.IlIllIlIIl.llIIlIlIIl(orientation)) {
                if (((CameraViewGroup) this.IlIllIlIIl).IIllllllll != null) {
                    ((CameraViewGroup) this.IlIllIlIIl).IIllllllll.setOrientation(orientation);
                }
                Iterator it = this.IlIllIlIIl.llIIlIIIll.iterator();
                while (it.hasNext()) {
                    ((OrientationChangeListener) it.next()).onOrientationChange(orientation);
                }
            }
        }
    }

    public CameraViewGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.IIIIlIllIl = false;
        this.llllIllllI = AnalyticsEvent.EVENT_TYPE_LIMIT;
        this.lIlIIIlIll = false;
        if (attributeSet != null) {
            this.IIIIlIllIl = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res-auto", "mb_animateRotation", false);
            this.llllIllllI = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res-auto", "mb_animationDuration", this.llllIllllI);
        }
        llIIlIlIIl(context);
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    protected OrientationChangeListener IllIIIIllI() {
        return new BaseCameraView.BaseOrientationChangeListener();
    }

    public void addChildView(View view, boolean z) {
        if (z) {
            this.IIllllllll.addView(view);
        } else {
            this.IlIIIlIIIl.addView(view);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (this.lIlIIIlIll) {
            addView(view, (ViewGroup.LayoutParams) null);
        } else {
            super.addView(view);
        }
    }

    @Override // android.view.ViewGroup
    protected final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    public void create() {
        this.lIlIIIlIll = false;
        super.create();
        this.lIlIIIlIll = true;
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = this.IIllllllll.dispatchTouchEvent(motionEvent);
        Log.v(this, "Rotatable view responded: {}", Boolean.valueOf(zDispatchTouchEvent));
        if (zDispatchTouchEvent) {
            return true;
        }
        boolean zDispatchTouchEvent2 = this.IlIIIlIIIl.dispatchTouchEvent(motionEvent);
        Log.v(this, "Fixed view responded: {}", Boolean.valueOf(zDispatchTouchEvent2));
        return zDispatchTouchEvent2 || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    protected final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public final int getRotationAnimationDuration() {
        return this.llllIllllI;
    }

    public final void setAnimateRotation(boolean z) {
        this.IIIIlIllIl = z;
        this.IIllllllll.setAnimateRotation(z);
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    public final void setInitialOrientation(Orientation orientation) {
        super.setInitialOrientation(orientation);
        this.IIllllllll.setInitialOrientation(getInitialOrientation());
    }

    public final void setRotationAnimationDuration(int i) {
        this.llllIllllI = i;
        this.IIllllllll.setAnimationDuration(i);
    }

    public final boolean shouldAnimateRotation() {
        return this.IIIIlIllIl;
    }

    private void llIIlIlIIl(Context context) {
        setBackgroundColor(0);
        IIIlIIIIll iIIlIIIIll = new IIIlIIIIll(context);
        this.IlIIIlIIIl = iIIlIIIIll;
        iIIlIIIIll.setBackgroundColor(0);
        this.IlIIIlIIIl.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        this.IlIIIlIIIl.setVisibility(0);
        if (getInitialOrientation() == null) {
            this.IlIlllllII = Orientation.fromActivityInfoCode(this.IIlIIIllIl);
        }
        lIIlllIlll liilllilll = new lIIlllIlll(context, this.IIlIIIllIl, getInitialOrientation(), this.IIIIlIllIl, this.llllIllllI);
        this.IIllllllll = liilllilll;
        liilllilll.setBackgroundColor(0);
        this.IIllllllll.setVisibility(0);
        addView(this.IlIIIlIIIl);
        addView(this.IIllllllll);
        this.lIlIIIlIll = true;
    }

    public void addChildView(View view, boolean z, int i) {
        if (z) {
            this.IIllllllll.addView(view, i);
        } else {
            this.IlIIIlIIIl.addView(view, i);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i) {
        if (this.lIlIIIlIll) {
            addView(view, i, (ViewGroup.LayoutParams) null);
        } else {
            super.addView(view, i);
        }
    }

    /* JADX INFO: compiled from: line */
    public static class LayoutParams extends ViewGroup.LayoutParams {
        private boolean llIIlIlIIl;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.llIIlIlIIl = false;
            if (attributeSet != null) {
                this.llIIlIlIIl = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res-auto", "mb_rotatable", false);
            }
        }

        public boolean isRotatable() {
            return this.llIIlIlIIl;
        }

        public void setRotatable(boolean z) {
            this.llIIlIlIIl = z;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.llIIlIlIIl = false;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.llIIlIlIIl = false;
            if (layoutParams instanceof LayoutParams) {
                this.llIIlIlIIl = ((LayoutParams) layoutParams).llIIlIlIIl;
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.lIlIIIlIll) {
            if (layoutParams == null) {
                layoutParams = new LayoutParams(-1, -1);
            }
            if (layoutParams instanceof LayoutParams) {
                if (((LayoutParams) layoutParams).isRotatable()) {
                    this.IIllllllll.addView(view, i);
                    return;
                } else {
                    this.IlIIIlIIIl.addView(view, i);
                    return;
                }
            }
            throw new RuntimeException("BaseCameraView.LayoutParams are only allowed type of params");
        }
        super.addView(view, i, layoutParams);
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    protected void llIIlIlIIl(Configuration configuration) {
        super.llIIlIlIIl(configuration);
        this.IIllllllll.setHostActivityOrientation(this.IIlIIIllIl);
        this.IIllllllll.dispatchConfigurationChanged(configuration);
        this.IlIIIlIIIl.dispatchConfigurationChanged(configuration);
        if (lIlIIIIlIl()) {
            this.IllIIlIIII.onOrientationChange(Orientation.fromActivityInfoCode(this.IIlIIIllIl));
        }
    }

    public CameraViewGroup(Context context) {
        super(context);
        this.IIIIlIllIl = false;
        this.llllIllllI = AnalyticsEvent.EVENT_TYPE_LIMIT;
        this.lIlIIIlIll = false;
        llIIlIlIIl(context);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (this.lIlIIIlIll) {
            if (layoutParams == null) {
                layoutParams = new LayoutParams(-1, -1);
            }
            if (layoutParams instanceof LayoutParams) {
                if (((LayoutParams) layoutParams).isRotatable()) {
                    this.IIllllllll.addView(view);
                    return;
                } else {
                    this.IlIIIlIIIl.addView(view);
                    return;
                }
            }
            throw new RuntimeException("BaseCameraView.LayoutParams are only allowed type of params");
        }
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, int i2) {
        if (!this.lIlIIIlIll) {
            super.addView(view, i, i2);
            return;
        }
        throw new RuntimeException("addView method has been disabled in CameraView. Please use addChildView(View, boolean).");
    }
}
