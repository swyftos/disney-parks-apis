package com.microblink.blinkcard.view;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.microblink.blinkcard.secured.IIIlIIIIll;
import com.microblink.blinkcard.secured.lIIlllIlll;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public abstract class CameraViewGroup extends BaseCameraView {
    private lIIlllIlll G;
    private IIIlIIIIll H;
    private boolean I;
    private int J;
    private boolean K;

    public class a extends BaseCameraView.c {
        final /* synthetic */ RecognizerRunnerView b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        protected a(RecognizerRunnerView recognizerRunnerView) {
            super();
            this.b = recognizerRunnerView;
        }

        @Override // com.microblink.blinkcard.view.BaseCameraView.c, mf0.b
        public void a(mf0.a aVar) {
            super.a(aVar);
            if (this.b.E(aVar)) {
                if (((CameraViewGroup) this.b).G != null) {
                    ((CameraViewGroup) this.b).G.setOrientation(aVar);
                }
                Iterator it = this.b.o.iterator();
                while (it.hasNext()) {
                    ((mf0.b) it.next()).a(aVar);
                }
            }
        }
    }

    public CameraViewGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.I = false;
        this.J = AnalyticsEvent.EVENT_TYPE_LIMIT;
        this.K = false;
        if (attributeSet != null) {
            this.I = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res-auto", "mb_animateRotation", false);
            this.J = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res-auto", "mb_animationDuration", this.J);
        }
        w(context);
    }

    private void w(Context context) {
        setBackgroundColor(0);
        IIIlIIIIll iIIlIIIIll = new IIIlIIIIll(context);
        this.H = iIIlIIIIll;
        iIIlIIIIll.setBackgroundColor(0);
        this.H.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        this.H.setVisibility(0);
        if (getInitialOrientation() == null) {
            this.n = mf0.a.fromActivityInfoCode(this.g);
        }
        lIIlllIlll liilllilll = new lIIlllIlll(context, this.g, getInitialOrientation(), this.I, this.J);
        this.G = liilllilll;
        liilllilll.setBackgroundColor(0);
        this.G.setVisibility(0);
        addView(this.H);
        addView(this.G);
        this.K = true;
    }

    public void J(View view, boolean z) {
        if (z) {
            this.G.addView(view);
        } else {
            this.H.addView(view);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (this.K) {
            addView(view, (ViewGroup.LayoutParams) null);
        } else {
            super.addView(view);
        }
    }

    @Override // android.view.ViewGroup
    protected final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    public void create() {
        this.K = false;
        super.create();
        this.K = true;
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = this.G.dispatchTouchEvent(motionEvent);
        com.microblink.blinkcard.util.b.k(this, "Rotatable view responded: {}", Boolean.valueOf(zDispatchTouchEvent));
        if (zDispatchTouchEvent) {
            return true;
        }
        boolean zDispatchTouchEvent2 = this.H.dispatchTouchEvent(motionEvent);
        com.microblink.blinkcard.util.b.k(this, "Fixed view responded: {}", Boolean.valueOf(zDispatchTouchEvent2));
        return zDispatchTouchEvent2 || super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    protected mf0.b e() {
        return new BaseCameraView.c();
    }

    @Override // android.view.ViewGroup
    protected final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new b(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    public final int getRotationAnimationDuration() {
        return this.J;
    }

    public final void setAnimateRotation(boolean z) {
        this.I = z;
        this.G.setAnimateRotation(z);
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    public final void setInitialOrientation(mf0.a aVar) {
        super.setInitialOrientation(aVar);
        this.G.setInitialOrientation(getInitialOrientation());
    }

    public final void setRotationAnimationDuration(int i) {
        this.J = i;
        this.G.setAnimationDuration(i);
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    protected void x(Configuration configuration) {
        super.x(configuration);
        this.G.setHostActivityOrientation(this.g);
        this.G.dispatchConfigurationChanged(configuration);
        this.H.dispatchConfigurationChanged(configuration);
        if (q()) {
            this.l.a(mf0.a.fromActivityInfoCode(this.g));
        }
    }

    public static class b extends ViewGroup.LayoutParams {
        private boolean a;

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.a = false;
            if (attributeSet != null) {
                this.a = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res-auto", "mb_rotatable", false);
            }
        }

        public boolean a() {
            return this.a;
        }

        public b(int i, int i2) {
            super(i, i2);
            this.a = false;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i) {
        if (this.K) {
            addView(view, i, (ViewGroup.LayoutParams) null);
        } else {
            super.addView(view, i);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.K) {
            if (layoutParams == null) {
                layoutParams = new b(-1, -1);
            }
            if (layoutParams instanceof b) {
                if (((b) layoutParams).a()) {
                    this.G.addView(view, i);
                    return;
                } else {
                    this.H.addView(view, i);
                    return;
                }
            }
            throw new RuntimeException("BaseCameraView.LayoutParams are only allowed type of params");
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (this.K) {
            if (layoutParams == null) {
                layoutParams = new b(-1, -1);
            }
            if (layoutParams instanceof b) {
                if (((b) layoutParams).a()) {
                    this.G.addView(view);
                    return;
                } else {
                    this.H.addView(view);
                    return;
                }
            }
            throw new RuntimeException("BaseCameraView.LayoutParams are only allowed type of params");
        }
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, int i2) {
        if (!this.K) {
            super.addView(view, i, i2);
            return;
        }
        throw new RuntimeException("addView method has been disabled in CameraView. Please use addChildView(View, boolean).");
    }
}
