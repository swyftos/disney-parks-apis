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
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.m0;
import androidx.appcompat.widget.u;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class ActionMenuItemView extends AppCompatTextView implements l.a, View.OnClickListener, ActionMenuView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    h f1237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CharSequence f1238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Drawable f1239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    f.b f1240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private u f1241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    b f1242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1243g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1245i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1246j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1247k;

    private class a extends u {
        public a() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.u
        public n.b b() {
            b bVar = ActionMenuItemView.this.f1242f;
            if (bVar != null) {
                return bVar.a();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.u
        protected boolean c() {
            n.b bVarB;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            f.b bVar = actionMenuItemView.f1240d;
            return bVar != null && bVar.b(actionMenuItemView.f1237a) && (bVarB = b()) != null && bVarB.a();
        }
    }

    public static abstract class b {
        public abstract n.b a();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private boolean f() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i6 = configuration.screenWidthDp;
        int i7 = configuration.screenHeightDp;
        if (i6 < 480) {
            return (i6 >= 640 && i7 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    private void g() {
        boolean z6 = true;
        boolean z7 = !TextUtils.isEmpty(this.f1238b);
        if (this.f1239c != null && (!this.f1237a.B() || (!this.f1243g && !this.f1244h))) {
            z6 = false;
        }
        boolean z8 = z7 & z6;
        setText(z8 ? this.f1238b : null);
        CharSequence contentDescription = this.f1237a.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            setContentDescription(z8 ? null : this.f1237a.getTitle());
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.f1237a.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            m0.a(this, z8 ? null : this.f1237a.getTitle());
        } else {
            m0.a(this, tooltipText);
        }
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public boolean a() {
        return e();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public boolean b() {
        return e() && this.f1237a.getIcon() == null;
    }

    @Override // androidx.appcompat.view.menu.l.a
    public boolean c() {
        return true;
    }

    @Override // androidx.appcompat.view.menu.l.a
    public void d(h hVar, int i6) {
        this.f1237a = hVar;
        setIcon(hVar.getIcon());
        setTitle(hVar.i(this));
        setId(hVar.getItemId());
        setVisibility(hVar.isVisible() ? 0 : 8);
        setEnabled(hVar.isEnabled());
        if (hVar.hasSubMenu() && this.f1241e == null) {
            this.f1241e = new a();
        }
    }

    public boolean e() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // androidx.appcompat.view.menu.l.a
    public h getItemData() {
        return this.f1237a;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        f.b bVar = this.f1240d;
        if (bVar != null) {
            bVar.b(this.f1237a);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f1243g = f();
        g();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onMeasure(int i6, int i7) {
        int i8;
        boolean zE = e();
        if (zE && (i8 = this.f1246j) >= 0) {
            super.setPadding(i8, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i6, i7);
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        int measuredWidth = getMeasuredWidth();
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, this.f1245i) : this.f1245i;
        if (mode != 1073741824 && this.f1245i > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i7);
        }
        if (zE || this.f1239c == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f1239c.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        u uVar;
        if (this.f1237a.hasSubMenu() && (uVar = this.f1241e) != null && uVar.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z6) {
    }

    public void setChecked(boolean z6) {
    }

    public void setExpandedFormat(boolean z6) {
        if (this.f1244h != z6) {
            this.f1244h = z6;
            h hVar = this.f1237a;
            if (hVar != null) {
                hVar.c();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f1239c = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i6 = this.f1247k;
            if (intrinsicWidth > i6) {
                intrinsicHeight = (int) (intrinsicHeight * (i6 / intrinsicWidth));
                intrinsicWidth = i6;
            }
            if (intrinsicHeight > i6) {
                intrinsicWidth = (int) (intrinsicWidth * (i6 / intrinsicHeight));
            } else {
                i6 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i6);
        }
        setCompoundDrawables(drawable, null, null, null);
        g();
    }

    public void setItemInvoker(f.b bVar) {
        this.f1240d = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i6, int i7, int i8, int i9) {
        this.f1246j = i6;
        super.setPadding(i6, i7, i8, i9);
    }

    public void setPopupCallback(b bVar) {
        this.f1242f = bVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.f1238b = charSequence;
        g();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        Resources resources = context.getResources();
        this.f1243g = f();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.j.f17006v, i6, 0);
        this.f1245i = typedArrayObtainStyledAttributes.getDimensionPixelSize(i.j.f17011w, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f1247k = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f1246j = -1;
        setSaveEnabled(false);
    }
}
