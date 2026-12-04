package androidx.appcompat.view.menu;

import Ta.Q;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class ListMenuItemView extends LinearLayout implements n.a, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f6278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f6279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RadioButton f6280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f6281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CheckBox f6282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f6283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f6284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ImageView f6285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LinearLayout f6286i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Drawable f6287j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6288k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Context f6289l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f6290m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Drawable f6291n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f6292o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LayoutInflater f6293p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f6294q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.listMenuViewStyle);
    }

    private void a(View view) {
        b(view, -1);
    }

    private void b(View view, int i5) {
        LinearLayout linearLayout = this.f6286i;
        if (linearLayout != null) {
            linearLayout.addView(view, i5);
        } else {
            addView(view, i5);
        }
    }

    private void d() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(R$layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
        this.f6282e = checkBox;
        a(checkBox);
    }

    private void f() {
        ImageView imageView = (ImageView) getInflater().inflate(R$layout.abc_list_menu_item_icon, (ViewGroup) this, false);
        this.f6279b = imageView;
        b(imageView, 0);
    }

    private void g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(R$layout.abc_list_menu_item_radio, (ViewGroup) this, false);
        this.f6280c = radioButton;
        a(radioButton);
    }

    private LayoutInflater getInflater() {
        if (this.f6293p == null) {
            this.f6293p = LayoutInflater.from(getContext());
        }
        return this.f6293p;
    }

    private void setSubMenuArrowVisible(boolean z4) {
        ImageView imageView = this.f6284g;
        if (imageView != null) {
            imageView.setVisibility(z4 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f6285h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f6285h.getLayoutParams();
        rect.top += this.f6285h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void c(i iVar, int i5) {
        this.f6278a = iVar;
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
        return this.f6278a;
    }

    public void h(boolean z4, char c5) {
        int i5 = (z4 && this.f6278a.A()) ? 0 : 8;
        if (i5 == 0) {
            this.f6283f.setText(this.f6278a.h());
        }
        if (this.f6283f.getVisibility() != i5) {
            this.f6283f.setVisibility(i5);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        Q.o0(this, this.f6287j);
        TextView textView = (TextView) findViewById(R$id.title);
        this.f6281d = textView;
        int i5 = this.f6288k;
        if (i5 != -1) {
            textView.setTextAppearance(this.f6289l, i5);
        }
        this.f6283f = (TextView) findViewById(R$id.shortcut);
        ImageView imageView = (ImageView) findViewById(R$id.submenuarrow);
        this.f6284g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f6291n);
        }
        this.f6285h = (ImageView) findViewById(R$id.group_divider);
        this.f6286i = (LinearLayout) findViewById(R$id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i5, int i6) {
        if (this.f6279b != null && this.f6290m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f6279b.getLayoutParams();
            int i7 = layoutParams.height;
            if (i7 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i7;
            }
        }
        super.onMeasure(i5, i6);
    }

    public void setCheckable(boolean z4) {
        CompoundButton compoundButton;
        View view;
        if (!z4 && this.f6280c == null && this.f6282e == null) {
            return;
        }
        if (this.f6278a.m()) {
            if (this.f6280c == null) {
                g();
            }
            compoundButton = this.f6280c;
            view = this.f6282e;
        } else {
            if (this.f6282e == null) {
                d();
            }
            compoundButton = this.f6282e;
            view = this.f6280c;
        }
        if (z4) {
            compoundButton.setChecked(this.f6278a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f6282e;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f6280c;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z4) {
        CompoundButton compoundButton;
        if (this.f6278a.m()) {
            if (this.f6280c == null) {
                g();
            }
            compoundButton = this.f6280c;
        } else {
            if (this.f6282e == null) {
                d();
            }
            compoundButton = this.f6282e;
        }
        compoundButton.setChecked(z4);
    }

    public void setForceShowIcon(boolean z4) {
        this.f6294q = z4;
        this.f6290m = z4;
    }

    public void setGroupDividerEnabled(boolean z4) {
        ImageView imageView = this.f6285h;
        if (imageView != null) {
            imageView.setVisibility((this.f6292o || !z4) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z4 = this.f6278a.z() || this.f6294q;
        if (z4 || this.f6290m) {
            ImageView imageView = this.f6279b;
            if (imageView == null && drawable == null && !this.f6290m) {
                return;
            }
            if (imageView == null) {
                f();
            }
            if (drawable == null && !this.f6290m) {
                this.f6279b.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f6279b;
            if (!z4) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f6279b.getVisibility() != 0) {
                this.f6279b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f6281d.getVisibility() != 8) {
                this.f6281d.setVisibility(8);
            }
        } else {
            this.f6281d.setText(charSequence);
            if (this.f6281d.getVisibility() != 0) {
                this.f6281d.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet);
        Y yV = Y.v(getContext(), attributeSet, R$styleable.MenuView, i5, 0);
        this.f6287j = yV.g(R$styleable.MenuView_android_itemBackground);
        this.f6288k = yV.n(R$styleable.MenuView_android_itemTextAppearance, -1);
        this.f6290m = yV.a(R$styleable.MenuView_preserveIconSpacing, false);
        this.f6289l = context;
        this.f6291n = yV.g(R$styleable.MenuView_subMenuArrow);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, R$attr.dropDownListViewStyle, 0);
        this.f6292o = typedArrayObtainStyledAttributes.hasValue(0);
        yV.w();
        typedArrayObtainStyledAttributes.recycle();
    }
}
