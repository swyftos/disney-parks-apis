package com.google.android.material.snackbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import p159m0.Q;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class SnackbarContentLayout extends LinearLayout implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f31326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Button f31327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f31328c;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private static void d(View view, int i10, int i11) {
        if (Q.R(view)) {
            Q.z0(view, Q.D(view), i10, Q.C(view), i11);
        } else {
            view.setPadding(view.getPaddingLeft(), i10, view.getPaddingRight(), i11);
        }
    }

    private boolean e(int i10, int i11, int i12) {
        boolean z10;
        if (i10 != getOrientation()) {
            setOrientation(i10);
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f31326a.getPaddingTop() == i11 && this.f31326a.getPaddingBottom() == i12) {
            return z10;
        }
        d(this.f31326a, i11, i12);
        return true;
    }

    @Override // com.google.android.material.snackbar.a
    public void a(int i10, int i11) {
        this.f31326a.setAlpha(0.0f);
        long j10 = i11;
        long j11 = i10;
        this.f31326a.animate().alpha(1.0f).setDuration(j10).setStartDelay(j11).start();
        if (this.f31327b.getVisibility() == 0) {
            this.f31327b.setAlpha(0.0f);
            this.f31327b.animate().alpha(1.0f).setDuration(j10).setStartDelay(j11).start();
        }
    }

    @Override // com.google.android.material.snackbar.a
    public void b(int i10, int i11) {
        this.f31326a.setAlpha(1.0f);
        long j10 = i11;
        long j11 = i10;
        this.f31326a.animate().alpha(0.0f).setDuration(j10).setStartDelay(j11).start();
        if (this.f31327b.getVisibility() == 0) {
            this.f31327b.setAlpha(1.0f);
            this.f31327b.animate().alpha(0.0f).setDuration(j10).setStartDelay(j11).start();
        }
    }

    void c(float f10) {
        if (f10 != 1.0f) {
            this.f31327b.setTextColor(p046d5.a.h(p046d5.a.d(this, R$attr.colorSurface), this.f31327b.getCurrentTextColor(), f10));
        }
    }

    public Button getActionView() {
        return this.f31327b;
    }

    public TextView getMessageView() {
        return this.f31326a;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f31326a = (TextView) findViewById(R$id.snackbar_text);
        this.f31327b = (Button) findViewById(R$id.snackbar_action);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.design_snackbar_padding_vertical);
        boolean z10 = this.f31326a.getLayout().getLineCount() > 1;
        if (!z10 || this.f31328c <= 0 || this.f31327b.getMeasuredWidth() <= this.f31328c) {
            if (!z10) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!e(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!e(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i10, i11);
    }

    public void setMaxInlineActionWidth(int i10) {
        this.f31328c = i10;
    }
}
