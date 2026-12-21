package p059e5;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: InsetDialogOnTouchListener.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Dialog f33021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f33022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f33023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f33024d;

    public a(Dialog dialog, Rect rect) {
        this.f33021a = dialog;
        this.f33022b = rect.left;
        this.f33023c = rect.top;
        this.f33024d = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = this.f33022b + viewFindViewById.getLeft();
        int width = viewFindViewById.getWidth() + left;
        int top = this.f33023c + viewFindViewById.getTop();
        if (new RectF(left, top, width, viewFindViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        view.performClick();
        return this.f33021a.onTouchEvent(motionEventObtain);
    }
}
