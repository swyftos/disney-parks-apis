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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class ListMenuItemView extends LinearLayout implements l.a, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f1172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RadioButton f1173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f1174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CheckBox f1175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f1176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f1177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f1178g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private LinearLayout f1179h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Drawable f1180i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1181j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Context f1182k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f1183l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Drawable f1184m;
    private h mItemData;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f1185n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private LayoutInflater f1186o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f1187p;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, i.a.F);
    }

    private void a(View view) {
        b(view, -1);
    }

    private void b(View view, int i6) {
        LinearLayout linearLayout = this.f1179h;
        if (linearLayout != null) {
            linearLayout.addView(view, i6);
        } else {
            addView(view, i6);
        }
    }

    private void c() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(i.g.f12252h, (ViewGroup) this, false);
        this.f1175d = checkBox;
        a(checkBox);
    }

    private void f() {
        ImageView imageView = (ImageView) getInflater().inflate(i.g.f12253i, (ViewGroup) this, false);
        this.f1172a = imageView;
        b(imageView, 0);
    }

    private void g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(i.g.f12255k, (ViewGroup) this, false);
        this.f1173b = radioButton;
        a(radioButton);
    }

    private LayoutInflater getInflater() {
        if (this.f1186o == null) {
            this.f1186o = LayoutInflater.from(getContext());
        }
        return this.f1186o;
    }

    private void setSubMenuArrowVisible(boolean z5) {
        ImageView imageView = this.f1177f;
        if (imageView != null) {
            imageView.setVisibility(z5 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f1178g;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f1178g.getLayoutParams();
        rect.top += this.f1178g.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // androidx.appcompat.view.menu.l.a
    public boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.l.a
    public void e(h hVar, int i6) {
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

    public void h(boolean z5, char c6) {
        int i6 = (z5 && this.mItemData.A()) ? 0 : 8;
        if (i6 == 0) {
            this.f1176e.setText(this.mItemData.h());
        }
        if (this.f1176e.getVisibility() != i6) {
            this.f1176e.setVisibility(i6);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f1180i);
        TextView textView = (TextView) findViewById(i.f.L);
        this.f1174c = textView;
        int i6 = this.f1181j;
        if (i6 != -1) {
            textView.setTextAppearance(this.f1182k, i6);
        }
        this.f1176e = (TextView) findViewById(i.f.E);
        ImageView imageView = (ImageView) findViewById(i.f.H);
        this.f1177f = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f1184m);
        }
        this.f1178g = (ImageView) findViewById(i.f.f12236r);
        this.f1179h = (LinearLayout) findViewById(i.f.f12230l);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        if (this.f1172a != null && this.f1183l) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f1172a.getLayoutParams();
            int i8 = layoutParams.height;
            if (i8 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i8;
            }
        }
        super.onMeasure(i6, i7);
    }

    public void setCheckable(boolean z5) {
        CompoundButton compoundButton;
        View view;
        if (!z5 && this.f1173b == null && this.f1175d == null) {
            return;
        }
        if (this.mItemData.m()) {
            if (this.f1173b == null) {
                g();
            }
            compoundButton = this.f1173b;
            view = this.f1175d;
        } else {
            if (this.f1175d == null) {
                c();
            }
            compoundButton = this.f1175d;
            view = this.f1173b;
        }
        if (z5) {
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
        CheckBox checkBox = this.f1175d;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f1173b;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z5) {
        CompoundButton compoundButton;
        if (this.mItemData.m()) {
            if (this.f1173b == null) {
                g();
            }
            compoundButton = this.f1173b;
        } else {
            if (this.f1175d == null) {
                c();
            }
            compoundButton = this.f1175d;
        }
        compoundButton.setChecked(z5);
    }

    public void setForceShowIcon(boolean z5) {
        this.f1187p = z5;
        this.f1183l = z5;
    }

    public void setGroupDividerEnabled(boolean z5) {
        ImageView imageView = this.f1178g;
        if (imageView != null) {
            imageView.setVisibility((this.f1185n || !z5) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z5 = this.mItemData.z() || this.f1187p;
        if (z5 || this.f1183l) {
            ImageView imageView = this.f1172a;
            if (imageView == null && drawable == null && !this.f1183l) {
                return;
            }
            if (imageView == null) {
                f();
            }
            if (drawable == null && !this.f1183l) {
                this.f1172a.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f1172a;
            if (!z5) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f1172a.getVisibility() != 0) {
                this.f1172a.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f1174c.getVisibility() != 8) {
                this.f1174c.setVisibility(8);
            }
        } else {
            this.f1174c.setText(charSequence);
            if (this.f1174c.getVisibility() != 0) {
                this.f1174c.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet);
        h0 h0VarV = h0.v(getContext(), attributeSet, i.j.T1, i6, 0);
        this.f1180i = h0VarV.g(i.j.V1);
        this.f1181j = h0VarV.n(i.j.U1, -1);
        this.f1183l = h0VarV.a(i.j.W1, false);
        this.f1182k = context;
        this.f1184m = h0VarV.g(i.j.X1);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, i.a.C, 0);
        this.f1185n = typedArrayObtainStyledAttributes.hasValue(0);
        h0VarV.x();
        typedArrayObtainStyledAttributes.recycle();
    }
}
