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
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.appcompat.R$layout;
import androidx.appcompat.R$styleable;
import androidx.appcompat.widget.Y;
import p159m0.Q;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class ListMenuItemView extends LinearLayout implements n.a, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f15630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f15631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RadioButton f15632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f15633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CheckBox f15634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f15635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f15636g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ImageView f15637h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LinearLayout f15638i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Drawable f15639j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f15640k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Context f15641l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f15642m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Drawable f15643n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f15644o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LayoutInflater f15645p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f15646q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.listMenuViewStyle);
    }

    private void a(View view) {
        b(view, -1);
    }

    private void b(View view, int i10) {
        LinearLayout linearLayout = this.f15638i;
        if (linearLayout != null) {
            linearLayout.addView(view, i10);
        } else {
            addView(view, i10);
        }
    }

    private void d() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(R$layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
        this.f15634e = checkBox;
        a(checkBox);
    }

    private void f() {
        ImageView imageView = (ImageView) getInflater().inflate(R$layout.abc_list_menu_item_icon, (ViewGroup) this, false);
        this.f15631b = imageView;
        b(imageView, 0);
    }

    private void g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(R$layout.abc_list_menu_item_radio, (ViewGroup) this, false);
        this.f15632c = radioButton;
        a(radioButton);
    }

    private LayoutInflater getInflater() {
        if (this.f15645p == null) {
            this.f15645p = LayoutInflater.from(getContext());
        }
        return this.f15645p;
    }

    private void setSubMenuArrowVisible(boolean z10) {
        ImageView imageView = this.f15636g;
        if (imageView != null) {
            imageView.setVisibility(z10 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f15637h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f15637h.getLayoutParams();
        rect.top += this.f15637h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void c(i iVar, int i10) {
        this.f15630a = iVar;
        setVisibility(iVar.isVisible() ? 0 : 8);
        setTitle(iVar.i(this));
        setCheckable(iVar.isCheckable());
        h(iVar.A(), iVar.g());
        setIcon(iVar.getIcon());
        setEnabled(iVar.isEnabled());
        setSubMenuArrowVisible(iVar.hasSubMenu());
        setContentDescription(iVar.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.n.a
    public boolean e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public i getItemData() {
        return this.f15630a;
    }

    public void h(boolean z10, char c10) {
        int i10 = (z10 && this.f15630a.A()) ? 0 : 8;
        if (i10 == 0) {
            this.f15635f.setText(this.f15630a.h());
        }
        if (this.f15635f.getVisibility() != i10) {
            this.f15635f.setVisibility(i10);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        Q.o0(this, this.f15639j);
        TextView textView = (TextView) findViewById(R$id.title);
        this.f15633d = textView;
        int i10 = this.f15640k;
        if (i10 != -1) {
            textView.setTextAppearance(this.f15641l, i10);
        }
        this.f15635f = (TextView) findViewById(R$id.shortcut);
        ImageView imageView = (ImageView) findViewById(R$id.submenuarrow);
        this.f15636g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f15643n);
        }
        this.f15637h = (ImageView) findViewById(R$id.group_divider);
        this.f15638i = (LinearLayout) findViewById(R$id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f15631b != null && this.f15642m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f15631b.getLayoutParams();
            int i12 = layoutParams.height;
            if (i12 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i12;
            }
        }
        super.onMeasure(i10, i11);
    }

    public void setCheckable(boolean z10) {
        CompoundButton compoundButton;
        View view;
        if (!z10 && this.f15632c == null && this.f15634e == null) {
            return;
        }
        if (this.f15630a.m()) {
            if (this.f15632c == null) {
                g();
            }
            compoundButton = this.f15632c;
            view = this.f15634e;
        } else {
            if (this.f15634e == null) {
                d();
            }
            compoundButton = this.f15634e;
            view = this.f15632c;
        }
        if (z10) {
            compoundButton.setChecked(this.f15630a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f15634e;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f15632c;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z10) {
        CompoundButton compoundButton;
        if (this.f15630a.m()) {
            if (this.f15632c == null) {
                g();
            }
            compoundButton = this.f15632c;
        } else {
            if (this.f15634e == null) {
                d();
            }
            compoundButton = this.f15634e;
        }
        compoundButton.setChecked(z10);
    }

    public void setForceShowIcon(boolean z10) {
        this.f15646q = z10;
        this.f15642m = z10;
    }

    public void setGroupDividerEnabled(boolean z10) {
        ImageView imageView = this.f15637h;
        if (imageView != null) {
            imageView.setVisibility((this.f15644o || !z10) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z10 = this.f15630a.z() || this.f15646q;
        if (z10 || this.f15642m) {
            ImageView imageView = this.f15631b;
            if (imageView == null && drawable == null && !this.f15642m) {
                return;
            }
            if (imageView == null) {
                f();
            }
            if (drawable == null && !this.f15642m) {
                this.f15631b.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f15631b;
            if (!z10) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f15631b.getVisibility() != 0) {
                this.f15631b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f15633d.getVisibility() != 8) {
                this.f15633d.setVisibility(8);
            }
        } else {
            this.f15633d.setText(charSequence);
            if (this.f15633d.getVisibility() != 0) {
                this.f15633d.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        Y yV = Y.v(getContext(), attributeSet, R$styleable.MenuView, i10, 0);
        this.f15639j = yV.g(R$styleable.MenuView_android_itemBackground);
        this.f15640k = yV.n(R$styleable.MenuView_android_itemTextAppearance, -1);
        this.f15642m = yV.a(R$styleable.MenuView_preserveIconSpacing, false);
        this.f15641l = context;
        this.f15643n = yV.g(R$styleable.MenuView_subMenuArrow);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, R$attr.dropDownListViewStyle, 0);
        this.f15644o = typedArrayObtainStyledAttributes.hasValue(0);
        yV.w();
        typedArrayObtainStyledAttributes.recycle();
    }
}
