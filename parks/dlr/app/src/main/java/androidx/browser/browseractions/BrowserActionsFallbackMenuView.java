package androidx.browser.browseractions;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import t.a;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Deprecated
public class BrowserActionsFallbackMenuView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1915b;

    public BrowserActionsFallbackMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1914a = getResources().getDimensionPixelOffset(a.f21725b);
        this.f1915b = getResources().getDimensionPixelOffset(a.f21724a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(getResources().getDisplayMetrics().widthPixels - (this.f1914a * 2), this.f1915b), 1073741824), i7);
    }
}
