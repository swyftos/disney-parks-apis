package com.google.android.material.timepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import p159m0.Q;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class TimePickerView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final ClockHandView f31668A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final ClockFaceView f31669B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final MaterialButtonToggleGroup f31670C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final View.OnClickListener f31671D;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Chip f31672y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Chip f31673z;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TimePickerView.H(TimePickerView.this);
        }
    }

    class b implements MaterialButtonToggleGroup.d {
        b() {
        }

        @Override // com.google.android.material.button.MaterialButtonToggleGroup.d
        public void a(MaterialButtonToggleGroup materialButtonToggleGroup, int i10, boolean z10) {
            TimePickerView.I(TimePickerView.this);
        }
    }

    class c extends GestureDetector.SimpleOnGestureListener {
        c() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            TimePickerView.J(TimePickerView.this);
            return false;
        }
    }

    class d implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ GestureDetector f31677a;

        d(GestureDetector gestureDetector) {
            this.f31677a = gestureDetector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.f31677a.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    interface e {
    }

    interface f {
    }

    interface g {
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    static /* synthetic */ g H(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    static /* synthetic */ f I(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    static /* synthetic */ e J(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    private void K() {
        this.f31672y.setTag(R$id.selection_type, 12);
        this.f31673z.setTag(R$id.selection_type, 10);
        this.f31672y.setOnClickListener(this.f31671D);
        this.f31673z.setOnClickListener(this.f31671D);
        this.f31672y.setAccessibilityClassName("android.view.View");
        this.f31673z.setAccessibilityClassName("android.view.View");
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void L() {
        d dVar = new d(new GestureDetector(getContext(), new c()));
        this.f31672y.setOnTouchListener(dVar);
        this.f31673z.setOnTouchListener(dVar);
    }

    private void M() {
        if (this.f31670C.getVisibility() == 0) {
            androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
            dVar.g(this);
            dVar.e(R$id.material_clock_display, Q.y(this) == 0 ? 2 : 1);
            dVar.c(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        M();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (view == this && i10 == 0) {
            M();
        }
    }

    public TimePickerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f31671D = new a();
        LayoutInflater.from(context).inflate(R$layout.material_timepicker, this);
        this.f31669B = (ClockFaceView) findViewById(R$id.material_clock_face);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(R$id.material_clock_period_toggle);
        this.f31670C = materialButtonToggleGroup;
        materialButtonToggleGroup.b(new b());
        this.f31672y = (Chip) findViewById(R$id.material_minute_tv);
        this.f31673z = (Chip) findViewById(R$id.material_hour_tv);
        this.f31668A = (ClockHandView) findViewById(R$id.material_clock_hand);
        L();
        K();
    }
}
