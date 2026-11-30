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

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements l.a, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f1169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RadioButton f1170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f1171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CheckBox f1172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f1173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f1174f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f1175g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private LinearLayout f1176h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Drawable f1177i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1178j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Context f1179k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f1180l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Drawable f1181m;
    private h mItemData;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f1182n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private LayoutInflater f1183o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f1184p;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, i.a.listMenuViewStyle);
    }

    private void a(View view) {
        b(view, -1);
    }

    private void b(View view, int i6) {
        LinearLayout linearLayout = this.f1176h;
        if (linearLayout != null) {
            linearLayout.addView(view, i6);
        } else {
            addView(view, i6);
        }
    }

    private void c() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(i.g.abc_list_menu_item_checkbox, (ViewGroup) this, false);
        this.f1172d = checkBox;
        a(checkBox);
    }

    private void f() {
        ImageView imageView = (ImageView) getInflater().inflate(i.g.abc_list_menu_item_icon, (ViewGroup) this, false);
        this.f1169a = imageView;
        b(imageView, 0);
    }

    private void g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(i.g.abc_list_menu_item_radio, (ViewGroup) this, false);
        this.f1170b = radioButton;
        a(radioButton);
    }

    private LayoutInflater getInflater() {
        if (this.f1183o == null) {
            this.f1183o = LayoutInflater.from(getContext());
        }
        return this.f1183o;
    }

    private void setSubMenuArrowVisible(boolean z5) {
        ImageView imageView = this.f1174f;
        if (imageView != null) {
            imageView.setVisibility(z5 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f1175g;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f1175g.getLayoutParams();
        rect.top += this.f1175g.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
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
            this.f1173e.setText(this.mItemData.h());
        }
        if (this.f1173e.getVisibility() != i6) {
            this.f1173e.setVisibility(i6);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f1177i);
        TextView textView = (TextView) findViewById(i.f.title);
        this.f1171c = textView;
        int i6 = this.f1178j;
        if (i6 != -1) {
            textView.setTextAppearance(this.f1179k, i6);
        }
        this.f1173e = (TextView) findViewById(i.f.shortcut);
        ImageView imageView = (ImageView) findViewById(i.f.submenuarrow);
        this.f1174f = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f1181m);
        }
        this.f1175g = (ImageView) findViewById(i.f.group_divider);
        this.f1176h = (LinearLayout) findViewById(i.f.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        if (this.f1169a != null && this.f1180l) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f1169a.getLayoutParams();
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
        if (!z5 && this.f1170b == null && this.f1172d == null) {
            return;
        }
        if (this.mItemData.m()) {
            if (this.f1170b == null) {
                g();
            }
            compoundButton = this.f1170b;
            view = this.f1172d;
        } else {
            if (this.f1172d == null) {
                c();
            }
            compoundButton = this.f1172d;
            view = this.f1170b;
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
        CheckBox checkBox = this.f1172d;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f1170b;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z5) {
        CompoundButton compoundButton;
        if (this.mItemData.m()) {
            if (this.f1170b == null) {
                g();
            }
            compoundButton = this.f1170b;
        } else {
            if (this.f1172d == null) {
                c();
            }
            compoundButton = this.f1172d;
        }
        compoundButton.setChecked(z5);
    }

    public void setForceShowIcon(boolean z5) {
        this.f1184p = z5;
        this.f1180l = z5;
    }

    public void setGroupDividerEnabled(boolean z5) {
        ImageView imageView = this.f1175g;
        if (imageView != null) {
            imageView.setVisibility((this.f1182n || !z5) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z5 = this.mItemData.z() || this.f1184p;
        if (z5 || this.f1180l) {
            ImageView imageView = this.f1169a;
            if (imageView == null && drawable == null && !this.f1180l) {
                return;
            }
            if (imageView == null) {
                f();
            }
            if (drawable == null && !this.f1180l) {
                this.f1169a.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f1169a;
            if (!z5) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f1169a.getVisibility() != 0) {
                this.f1169a.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f1171c.getVisibility() != 8) {
                this.f1171c.setVisibility(8);
            }
        } else {
            this.f1171c.setText(charSequence);
            if (this.f1171c.getVisibility() != 0) {
                this.f1171c.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet);
        h0 h0VarV = h0.v(getContext(), attributeSet, i.j.MenuView, i6, 0);
        this.f1177i = h0VarV.g(i.j.MenuView_android_itemBackground);
        this.f1178j = h0VarV.n(i.j.MenuView_android_itemTextAppearance, -1);
        this.f1180l = h0VarV.a(i.j.MenuView_preserveIconSpacing, false);
        this.f1179k = context;
        this.f1181m = h0VarV.g(i.j.MenuView_subMenuArrow);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, i.a.dropDownListViewStyle, 0);
        this.f1182n = typedArrayObtainStyledAttributes.hasValue(0);
        h0VarV.x();
        typedArrayObtainStyledAttributes.recycle();
    }
}
