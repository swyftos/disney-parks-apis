package com.microblink.blinkcard.fragment.overlay.reticle;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class TouchInterceptRelativeLayout extends RelativeLayout {
    private a a;

    public interface a {
        void a();
    }

    public TouchInterceptRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar = this.a;
        if (aVar == null) {
            return false;
        }
        aVar.a();
        return false;
    }

    public void setTouchListener(a aVar) {
        this.a = aVar;
    }
}
