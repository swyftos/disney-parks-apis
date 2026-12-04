package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.appcompat.R$attr;

/* JADX INFO: compiled from: ScrollingTabContainerView.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class Q extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Interpolator f6752j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Runnable f6753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f6754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    LinearLayoutCompat f6755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Spinner f6756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f6758f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f6759g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6760h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6761i;

    /* JADX INFO: compiled from: ScrollingTabContainerView.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f6762a;

        a(View view) {
            this.f6762a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            Q.this.smoothScrollTo(this.f6762a.getLeft() - ((Q.this.getWidth() - this.f6762a.getWidth()) / 2), 0);
            Q.this.f6753a = null;
        }
    }

    /* JADX INFO: compiled from: ScrollingTabContainerView.java */
    private class b extends BaseAdapter {
        b() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return Q.this.f6755c.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i5) {
            return ((d) Q.this.f6755c.getChildAt(i5)).b();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i5) {
            return i5;
        }

        @Override // android.widget.Adapter
        public View getView(int i5, View view, ViewGroup viewGroup) {
            if (view == null) {
                return Q.this.c((androidx.appcompat.app.a.c) getItem(i5), true);
            }
            ((d) view).a((androidx.appcompat.app.a.c) getItem(i5));
            return view;
        }
    }

    /* JADX INFO: compiled from: ScrollingTabContainerView.java */
    private class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((d) view).b().e();
            int childCount = Q.this.f6755c.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = Q.this.f6755c.getChildAt(i5);
                childAt.setSelected(childAt == view);
            }
        }
    }

    /* JADX INFO: compiled from: ScrollingTabContainerView.java */
    private class d extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f6766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.appcompat.app.a.c f6767b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private TextView f6768c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ImageView f6769d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private View f6770e;

        public d(Context context, androidx.appcompat.app.a.c cVar, boolean z4) {
            super(context, null, R$attr.actionBarTabStyle);
            int[] iArr = {R.attr.background};
            this.f6766a = iArr;
            this.f6767b = cVar;
            Y yV = Y.v(context, null, iArr, R$attr.actionBarTabStyle, 0);
            if (yV.s(0)) {
                setBackgroundDrawable(yV.g(0));
            }
            yV.w();
            if (z4) {
                setGravity(8388627);
            }
            c();
        }

        public void a(androidx.appcompat.app.a.c cVar) {
            this.f6767b = cVar;
            c();
        }

        public androidx.appcompat.app.a.c b() {
            return this.f6767b;
        }

        public void c() {
            androidx.appcompat.app.a.c cVar = this.f6767b;
            View viewB = cVar.b();
            if (viewB != null) {
                ViewParent parent = viewB.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewB);
                    }
                    addView(viewB);
                }
                this.f6770e = viewB;
                TextView textView = this.f6768c;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f6769d;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f6769d.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f6770e;
            if (view != null) {
                removeView(view);
                this.f6770e = null;
            }
            Drawable drawableC = cVar.c();
            CharSequence charSequenceD = cVar.d();
            if (drawableC != null) {
                if (this.f6769d == null) {
                    AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    appCompatImageView.setLayoutParams(layoutParams);
                    addView(appCompatImageView, 0);
                    this.f6769d = appCompatImageView;
                }
                this.f6769d.setImageDrawable(drawableC);
                this.f6769d.setVisibility(0);
            } else {
                ImageView imageView2 = this.f6769d;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f6769d.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceD);
            if (zIsEmpty) {
                TextView textView2 = this.f6768c;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f6768c.setText((CharSequence) null);
                }
            } else {
                if (this.f6768c == null) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null, R$attr.actionBarTabTextStyle);
                    appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    appCompatTextView.setLayoutParams(layoutParams2);
                    addView(appCompatTextView);
                    this.f6768c = appCompatTextView;
                }
                this.f6768c.setText(charSequenceD);
                this.f6768c.setVisibility(0);
            }
            ImageView imageView3 = this.f6769d;
            if (imageView3 != null) {
                imageView3.setContentDescription(cVar.a());
            }
            d0.a(this, zIsEmpty ? cVar.a() : null);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i5, int i6) {
            super.onMeasure(i5, i6);
            if (Q.this.f6758f > 0) {
                int measuredWidth = getMeasuredWidth();
                int i7 = Q.this.f6758f;
                if (measuredWidth > i7) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), i6);
                }
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z4) {
            boolean z5 = isSelected() != z4;
            super.setSelected(z4);
            if (z5 && z4) {
                sendAccessibilityEvent(4);
            }
        }
    }

    private Spinner b() {
        C0798z c0798z = new C0798z(getContext(), null, R$attr.actionDropDownStyle);
        c0798z.setLayoutParams(new LinearLayoutCompat.a(-2, -1));
        c0798z.setOnItemSelectedListener(this);
        return c0798z;
    }

    private boolean d() {
        Spinner spinner = this.f6756d;
        return spinner != null && spinner.getParent() == this;
    }

    private void e() {
        if (d()) {
            return;
        }
        if (this.f6756d == null) {
            this.f6756d = b();
        }
        removeView(this.f6755c);
        addView(this.f6756d, new ViewGroup.LayoutParams(-2, -1));
        if (this.f6756d.getAdapter() == null) {
            this.f6756d.setAdapter((SpinnerAdapter) new b());
        }
        Runnable runnable = this.f6753a;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f6753a = null;
        }
        this.f6756d.setSelection(this.f6761i);
    }

    private boolean f() {
        if (!d()) {
            return false;
        }
        removeView(this.f6756d);
        addView(this.f6755c, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f6756d.getSelectedItemPosition());
        return false;
    }

    public void a(int i5) {
        View childAt = this.f6755c.getChildAt(i5);
        Runnable runnable = this.f6753a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        a aVar = new a(childAt);
        this.f6753a = aVar;
        post(aVar);
    }

    d c(androidx.appcompat.app.a.c cVar, boolean z4) {
        d dVar = new d(getContext(), cVar, z4);
        if (z4) {
            dVar.setBackgroundDrawable(null);
            dVar.setLayoutParams(new AbsListView.LayoutParams(-1, this.f6760h));
            return dVar;
        }
        dVar.setFocusable(true);
        if (this.f6754b == null) {
            this.f6754b = new c();
        }
        dVar.setOnClickListener(this.f6754b);
        return dVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f6753a;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(getContext());
        setContentHeight(aVarB.f());
        this.f6759g = aVarB.e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f6753a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i5, long j5) {
        ((d) view).b().e();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i5, int i6) {
        int mode = View.MeasureSpec.getMode(i5);
        boolean z4 = mode == 1073741824;
        setFillViewport(z4);
        int childCount = this.f6755c.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f6758f = -1;
        } else {
            if (childCount > 2) {
                this.f6758f = (int) (View.MeasureSpec.getSize(i5) * 0.4f);
            } else {
                this.f6758f = View.MeasureSpec.getSize(i5) / 2;
            }
            this.f6758f = Math.min(this.f6758f, this.f6759g);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f6760h, 1073741824);
        if (z4 || !this.f6757e) {
            f();
        } else {
            this.f6755c.measure(0, iMakeMeasureSpec);
            if (this.f6755c.getMeasuredWidth() > View.MeasureSpec.getSize(i5)) {
                e();
            } else {
                f();
            }
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i5, iMakeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (!z4 || measuredWidth == measuredWidth2) {
            return;
        }
        setTabSelected(this.f6761i);
    }

    public void setAllowCollapse(boolean z4) {
        this.f6757e = z4;
    }

    public void setContentHeight(int i5) {
        this.f6760h = i5;
        requestLayout();
    }

    public void setTabSelected(int i5) {
        this.f6761i = i5;
        int childCount = this.f6755c.getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = this.f6755c.getChildAt(i6);
            boolean z4 = i6 == i5;
            childAt.setSelected(z4);
            if (z4) {
                a(i5);
            }
            i6++;
        }
        Spinner spinner = this.f6756d;
        if (spinner == null || i5 < 0) {
            return;
        }
        spinner.setSelection(i5);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }
}
