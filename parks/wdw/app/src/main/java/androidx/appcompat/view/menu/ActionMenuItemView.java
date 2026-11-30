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

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends AppCompatTextView implements l.a, View.OnClickListener, ActionMenuView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    h f1154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CharSequence f1155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Drawable f1156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    f.b f1157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private u f1158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    b f1159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1160g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1161h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1162i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1163j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1164k;

    private class a extends u {
        public a() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.u
        public n.b b() {
            b bVar = ActionMenuItemView.this.f1159f;
            if (bVar != null) {
                return bVar.a();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.u
        protected boolean c() {
            n.b bVarB;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            f.b bVar = actionMenuItemView.f1157d;
            return bVar != null && bVar.b(actionMenuItemView.f1154a) && (bVarB = b()) != null && bVarB.a();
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
        boolean z5 = true;
        boolean z6 = !TextUtils.isEmpty(this.f1155b);
        if (this.f1156c != null && (!this.f1154a.B() || (!this.f1160g && !this.f1161h))) {
            z5 = false;
        }
        boolean z7 = z6 & z5;
        setText(z7 ? this.f1155b : null);
        CharSequence contentDescription = this.f1154a.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            setContentDescription(z7 ? null : this.f1154a.getTitle());
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.f1154a.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            m0.a(this, z7 ? null : this.f1154a.getTitle());
        } else {
            m0.a(this, tooltipText);
        }
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public boolean a() {
        return c();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public boolean b() {
        return c() && this.f1154a.getIcon() == null;
    }

    public boolean c() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // androidx.appcompat.view.menu.l.a
    public boolean d() {
        return true;
    }

    @Override // androidx.appcompat.view.menu.l.a
    public void e(h hVar, int i6) {
        this.f1154a = hVar;
        setIcon(hVar.getIcon());
        setTitle(hVar.i(this));
        setId(hVar.getItemId());
        setVisibility(hVar.isVisible() ? 0 : 8);
        setEnabled(hVar.isEnabled());
        if (hVar.hasSubMenu() && this.f1158e == null) {
            this.f1158e = new a();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // androidx.appcompat.view.menu.l.a
    public h getItemData() {
        return this.f1154a;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        f.b bVar = this.f1157d;
        if (bVar != null) {
            bVar.b(this.f1154a);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f1160g = f();
        g();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onMeasure(int i6, int i7) {
        int i8;
        boolean zC = c();
        if (zC && (i8 = this.f1163j) >= 0) {
            super.setPadding(i8, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i6, i7);
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        int measuredWidth = getMeasuredWidth();
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, this.f1162i) : this.f1162i;
        if (mode != 1073741824 && this.f1162i > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i7);
        }
        if (zC || this.f1156c == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f1156c.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        u uVar;
        if (this.f1154a.hasSubMenu() && (uVar = this.f1158e) != null && uVar.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z5) {
    }

    public void setChecked(boolean z5) {
    }

    public void setExpandedFormat(boolean z5) {
        if (this.f1161h != z5) {
            this.f1161h = z5;
            h hVar = this.f1154a;
            if (hVar != null) {
                hVar.c();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f1156c = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i6 = this.f1164k;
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
        this.f1157d = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i6, int i7, int i8, int i9) {
        this.f1163j = i6;
        super.setPadding(i6, i7, i8, i9);
    }

    public void setPopupCallback(b bVar) {
        this.f1159f = bVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.f1155b = charSequence;
        g();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        Resources resources = context.getResources();
        this.f1160g = f();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.j.ActionMenuItemView, i6, 0);
        this.f1162i = typedArrayObtainStyledAttributes.getDimensionPixelSize(i.j.ActionMenuItemView_android_minWidth, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f1164k = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f1163j = -1;
        setSaveEnabled(false);
    }
}
