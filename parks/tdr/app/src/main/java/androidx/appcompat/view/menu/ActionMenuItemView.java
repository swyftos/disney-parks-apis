package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.R$styleable;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.J;
import androidx.appcompat.widget.d0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class ActionMenuItemView extends AppCompatTextView implements n.a, View.OnClickListener, ActionMenuView.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    i f6263h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CharSequence f6264i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Drawable f6265j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    g.b f6266k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private J f6267l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    b f6268m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f6269n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f6270o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f6271p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6272q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f6273r;

    private class a extends J {
        public a() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.J
        public p b() {
            b bVar = ActionMenuItemView.this.f6268m;
            if (bVar != null) {
                return bVar.a();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.J
        protected boolean c() {
            p pVarB;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            g.b bVar = actionMenuItemView.f6266k;
            return bVar != null && bVar.d(actionMenuItemView.f6263h) && (pVarB = b()) != null && pVarB.a();
        }
    }

    public static abstract class b {
        public abstract p a();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private boolean s() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i5 = configuration.screenWidthDp;
        int i6 = configuration.screenHeightDp;
        if (i5 < 480) {
            return (i5 >= 640 && i6 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    private void t() {
        boolean z4 = true;
        boolean z5 = !TextUtils.isEmpty(this.f6264i);
        if (this.f6265j != null && (!this.f6263h.B() || (!this.f6269n && !this.f6270o))) {
            z4 = false;
        }
        boolean z6 = z5 & z4;
        setText(z6 ? this.f6264i : null);
        CharSequence contentDescription = this.f6263h.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            setContentDescription(z6 ? null : this.f6263h.getTitle());
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.f6263h.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            d0.a(this, z6 ? null : this.f6263h.getTitle());
        } else {
            d0.a(this, tooltipText);
        }
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public boolean a() {
        return r();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public boolean b() {
        return r() && this.f6263h.getIcon() == null;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void c(i iVar, int i5) {
        this.f6263h = iVar;
        setIcon(iVar.getIcon());
        setTitle(iVar.i(this));
        setId(iVar.getItemId());
        setVisibility(iVar.isVisible() ? 0 : 8);
        setEnabled(iVar.isEnabled());
        if (iVar.hasSubMenu() && this.f6267l == null) {
            this.f6267l = new a();
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public boolean e() {
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // androidx.appcompat.view.menu.n.a
    public i getItemData() {
        return this.f6263h;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        g.b bVar = this.f6266k;
        if (bVar != null) {
            bVar.d(this.f6263h);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f6269n = s();
        t();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onMeasure(int i5, int i6) {
        int i7;
        boolean zR = r();
        if (zR && (i7 = this.f6272q) >= 0) {
            super.setPadding(i7, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i5, i6);
        int mode = View.MeasureSpec.getMode(i5);
        int size = View.MeasureSpec.getSize(i5);
        int measuredWidth = getMeasuredWidth();
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, this.f6271p) : this.f6271p;
        if (mode != 1073741824 && this.f6271p > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i6);
        }
        if (zR || this.f6265j == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f6265j.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        J j5;
        if (this.f6263h.hasSubMenu() && (j5 = this.f6267l) != null && j5.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public boolean r() {
        return !TextUtils.isEmpty(getText());
    }

    public void setExpandedFormat(boolean z4) {
        if (this.f6270o != z4) {
            this.f6270o = z4;
            i iVar = this.f6263h;
            if (iVar != null) {
                iVar.c();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f6265j = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i5 = this.f6273r;
            if (intrinsicWidth > i5) {
                intrinsicHeight = (int) (intrinsicHeight * (i5 / intrinsicWidth));
                intrinsicWidth = i5;
            }
            if (intrinsicHeight > i5) {
                intrinsicWidth = (int) (intrinsicWidth * (i5 / intrinsicHeight));
            } else {
                i5 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i5);
        }
        setCompoundDrawables(drawable, null, null, null);
        t();
    }

    public void setItemInvoker(g.b bVar) {
        this.f6266k = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i5, int i6, int i7, int i8) {
        this.f6272q = i5;
        super.setPadding(i5, i6, i7, i8);
    }

    public void setPopupCallback(b bVar) {
        this.f6268m = bVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.f6264i = charSequence;
        t();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        Resources resources = context.getResources();
        this.f6269n = s();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ActionMenuItemView, i5, 0);
        this.f6271p = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ActionMenuItemView_android_minWidth, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f6273r = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f6272q = -1;
        setSaveEnabled(false);
    }

    public void setCheckable(boolean z4) {
    }

    public void setChecked(boolean z4) {
    }
}
