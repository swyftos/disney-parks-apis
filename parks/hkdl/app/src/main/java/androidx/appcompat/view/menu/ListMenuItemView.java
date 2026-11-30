package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.widget.h0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class ListMenuItemView extends LinearLayout implements l.a, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f1252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RadioButton f1253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f1254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CheckBox f1255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f1256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f1257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f1258g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private LinearLayout f1259h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Drawable f1260i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1261j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Context f1262k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f1263l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Drawable f1264m;
    private h mItemData;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f1265n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private LayoutInflater f1266o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f1267p;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, i.a.F);
    }

    private void a(View view) {
        b(view, -1);
    }

    private void b(View view, int i6) {
        LinearLayout linearLayout = this.f1259h;
        if (linearLayout != null) {
            linearLayout.addView(view, i6);
        } else {
            addView(view, i6);
        }
    }

    private void e() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(i.g.f16867h, (ViewGroup) this, false);
        this.f1255d = checkBox;
        a(checkBox);
    }

    private void f() {
        ImageView imageView = (ImageView) getInflater().inflate(i.g.f16868i, (ViewGroup) this, false);
        this.f1252a = imageView;
        b(imageView, 0);
    }

    private void g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(i.g.f16870k, (ViewGroup) this, false);
        this.f1253b = radioButton;
        a(radioButton);
    }

    private LayoutInflater getInflater() {
        if (this.f1266o == null) {
            this.f1266o = LayoutInflater.from(getContext());
        }
        return this.f1266o;
    }

    private void setSubMenuArrowVisible(boolean z6) {
        ImageView imageView = this.f1257f;
        if (imageView != null) {
            imageView.setVisibility(z6 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f1258g;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f1258g.getLayoutParams();
        rect.top += this.f1258g.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // androidx.appcompat.view.menu.l.a
    public boolean c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.l.a
    public void d(h hVar, int i6) {
        this.mItemData = hVar;
        setVisibility(hVar.isVisible() ? 0 : 8);
        setTitle(hVar.i(this));
        setCheckable(hVar.isCheckable());
        h(hVar.A(), hVar.g());
        setIcon(hVar.getIcon());
        setEnabled(hVar.isEnabled());
        setSubMenuArrowVisible(hVar.hasSubMenu());
        setContentDescription(hVar.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.l.a
    public h getItemData() {
        return this.mItemData;
    }

    public void h(boolean z6, char c7) {
        int i6 = (z6 && this.mItemData.A()) ? 0 : 8;
        if (i6 == 0) {
            this.f1256e.setText(this.mItemData.h());
        }
        if (this.f1256e.getVisibility() != i6) {
            this.f1256e.setVisibility(i6);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f1260i);
        TextView textView = (TextView) findViewById(i.f.L);
        this.f1254c = textView;
        int i6 = this.f1261j;
        if (i6 != -1) {
            textView.setTextAppearance(this.f1262k, i6);
        }
        this.f1256e = (TextView) findViewById(i.f.E);
        ImageView imageView = (ImageView) findViewById(i.f.H);
        this.f1257f = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f1264m);
        }
        this.f1258g = (ImageView) findViewById(i.f.f16851r);
        this.f1259h = (LinearLayout) findViewById(i.f.f16845l);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        if (this.f1252a != null && this.f1263l) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f1252a.getLayoutParams();
            int i8 = layoutParams.height;
            if (i8 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i8;
            }
        }
        super.onMeasure(i6, i7);
    }

    public void setCheckable(boolean z6) {
        CompoundButton compoundButton;
        View view;
        if (!z6 && this.f1253b == null && this.f1255d == null) {
            return;
        }
        if (this.mItemData.m()) {
            if (this.f1253b == null) {
                g();
            }
            compoundButton = this.f1253b;
            view = this.f1255d;
        } else {
            if (this.f1255d == null) {
                e();
            }
            compoundButton = this.f1255d;
            view = this.f1253b;
        }
        if (z6) {
            compoundButton.setChecked(this.mItemData.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f1255d;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f1253b;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z6) {
        CompoundButton compoundButton;
        if (this.mItemData.m()) {
            if (this.f1253b == null) {
                g();
            }
            compoundButton = this.f1253b;
        } else {
            if (this.f1255d == null) {
                e();
            }
            compoundButton = this.f1255d;
        }
        compoundButton.setChecked(z6);
    }

    public void setForceShowIcon(boolean z6) {
        this.f1267p = z6;
        this.f1263l = z6;
    }

    public void setGroupDividerEnabled(boolean z6) {
        ImageView imageView = this.f1258g;
        if (imageView != null) {
            imageView.setVisibility((this.f1265n || !z6) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z6 = this.mItemData.z() || this.f1267p;
        if (z6 || this.f1263l) {
            ImageView imageView = this.f1252a;
            if (imageView == null && drawable == null && !this.f1263l) {
                return;
            }
            if (imageView == null) {
                f();
            }
            if (drawable == null && !this.f1263l) {
                this.f1252a.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f1252a;
            if (!z6) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f1252a.getVisibility() != 0) {
                this.f1252a.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f1254c.getVisibility() != 8) {
                this.f1254c.setVisibility(8);
            }
        } else {
            this.f1254c.setText(charSequence);
            if (this.f1254c.getVisibility() != 0) {
                this.f1254c.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet);
        h0 h0VarV = h0.v(getContext(), attributeSet, i.j.T1, i6, 0);
        this.f1260i = h0VarV.g(i.j.V1);
        this.f1261j = h0VarV.n(i.j.U1, -1);
        this.f1263l = h0VarV.a(i.j.W1, false);
        this.f1262k = context;
        this.f1264m = h0VarV.g(i.j.X1);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, i.a.C, 0);
        this.f1265n = typedArrayObtainStyledAttributes.hasValue(0);
        h0VarV.x();
        typedArrayObtainStyledAttributes.recycle();
    }
}
