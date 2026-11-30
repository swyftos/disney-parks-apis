package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.app.NotificationCompat;

/* JADX INFO: loaded from: classes.dex */
public final class h implements p4.b {
    private View A;
    private androidx.core.view.b B;
    private MenuItem.OnActionExpandListener C;
    private ContextMenu.ContextMenuInfo E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f1294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f1295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Intent f1296g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private char f1297h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private char f1299j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Drawable f1301l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    f f1303n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private o f1304o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Runnable f1305p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f1306q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CharSequence f1307r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CharSequence f1308s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f1315z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1298i = NotificationCompat.FLAG_BUBBLE;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1300k = NotificationCompat.FLAG_BUBBLE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f1302m = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ColorStateList f1309t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private PorterDuff.Mode f1310u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f1311v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f1312w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f1313x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f1314y = 16;
    private boolean D = false;

    class a implements androidx.core.view.b.InterfaceC0090b {
        a() {
        }

        @Override // androidx.core.view.b.InterfaceC0090b
        public void onActionProviderVisibilityChanged(boolean z5) {
            h hVar = h.this;
            hVar.f1303n.K(hVar);
        }
    }

    h(f fVar, int i6, int i7, int i8, int i9, CharSequence charSequence, int i10) {
        this.f1303n = fVar;
        this.f1290a = i7;
        this.f1291b = i6;
        this.f1292c = i8;
        this.f1293d = i9;
        this.f1294e = charSequence;
        this.f1315z = i10;
    }

    private static void d(StringBuilder sb, int i6, int i7, String str) {
        if ((i6 & i7) == i7) {
            sb.append(str);
        }
    }

    private Drawable e(Drawable drawable) {
        if (drawable != null && this.f1313x && (this.f1311v || this.f1312w)) {
            drawable = n4.a.r(drawable).mutate();
            if (this.f1311v) {
                n4.a.o(drawable, this.f1309t);
            }
            if (this.f1312w) {
                n4.a.p(drawable, this.f1310u);
            }
            this.f1313x = false;
        }
        return drawable;
    }

    boolean A() {
        return this.f1303n.I() && g() != 0;
    }

    public boolean B() {
        return (this.f1315z & 4) == 4;
    }

    @Override // p4.b
    public androidx.core.view.b a() {
        return this.B;
    }

    @Override // p4.b
    public p4.b b(androidx.core.view.b bVar) {
        androidx.core.view.b bVar2 = this.B;
        if (bVar2 != null) {
            bVar2.h();
        }
        this.A = null;
        this.B = bVar;
        this.f1303n.L(true);
        androidx.core.view.b bVar3 = this.B;
        if (bVar3 != null) {
            bVar3.j(new a());
        }
        return this;
    }

    public void c() {
        this.f1303n.J(this);
    }

    @Override // p4.b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f1315z & 8) == 0) {
            return false;
        }
        if (this.A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f1303n.f(this);
        }
        return false;
    }

    @Override // p4.b, android.view.MenuItem
    public boolean expandActionView() {
        if (!j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f1303n.k(this);
        }
        return false;
    }

    public int f() {
        return this.f1293d;
    }

    char g() {
        return this.f1303n.H() ? this.f1299j : this.f1297h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // p4.b, android.view.MenuItem
    public View getActionView() {
        View view = this.A;
        if (view != null) {
            return view;
        }
        androidx.core.view.b bVar = this.B;
        if (bVar == null) {
            return null;
        }
        View viewD = bVar.d(this);
        this.A = viewD;
        return viewD;
    }

    @Override // p4.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f1300k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f1299j;
    }

    @Override // p4.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f1307r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f1291b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f1301l;
        if (drawable != null) {
            return e(drawable);
        }
        if (this.f1302m == 0) {
            return null;
        }
        Drawable drawableB = j.a.b(this.f1303n.u(), this.f1302m);
        this.f1302m = 0;
        this.f1301l = drawableB;
        return e(drawableB);
    }

    @Override // p4.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f1309t;
    }

    @Override // p4.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f1310u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f1296g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f1290a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.E;
    }

    @Override // p4.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f1298i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f1297h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f1292c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f1304o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f1294e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f1295f;
        return charSequence != null ? charSequence : this.f1294e;
    }

    @Override // p4.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f1308s;
    }

    String h() {
        char cG = g();
        if (cG == 0) {
            return "";
        }
        Resources resources = this.f1303n.u().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(this.f1303n.u()).hasPermanentMenuKey()) {
            sb.append(resources.getString(i.h.abc_prepend_shortcut_label));
        }
        int i6 = this.f1303n.H() ? this.f1300k : this.f1298i;
        d(sb, i6, 65536, resources.getString(i.h.abc_menu_meta_shortcut_label));
        d(sb, i6, NotificationCompat.FLAG_BUBBLE, resources.getString(i.h.abc_menu_ctrl_shortcut_label));
        d(sb, i6, 2, resources.getString(i.h.abc_menu_alt_shortcut_label));
        d(sb, i6, 1, resources.getString(i.h.abc_menu_shift_shortcut_label));
        d(sb, i6, 4, resources.getString(i.h.abc_menu_sym_shortcut_label));
        d(sb, i6, 8, resources.getString(i.h.abc_menu_function_shortcut_label));
        if (cG == '\b') {
            sb.append(resources.getString(i.h.abc_menu_delete_shortcut_label));
        } else if (cG == '\n') {
            sb.append(resources.getString(i.h.abc_menu_enter_shortcut_label));
        } else if (cG != ' ') {
            sb.append(cG);
        } else {
            sb.append(resources.getString(i.h.abc_menu_space_shortcut_label));
        }
        return sb.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f1304o != null;
    }

    CharSequence i(l.a aVar) {
        return (aVar == null || !aVar.d()) ? getTitle() : getTitleCondensed();
    }

    @Override // p4.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f1314y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f1314y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f1314y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        androidx.core.view.b bVar = this.B;
        if (bVar == null || !bVar.g()) {
            return (this.f1314y & 8) == 0;
        }
        return (this.f1314y & 8) == 0 && this.B.b();
    }

    public boolean j() {
        androidx.core.view.b bVar;
        if ((this.f1315z & 8) != 0) {
            if (this.A == null && (bVar = this.B) != null) {
                this.A = bVar.d(this);
            }
            if (this.A != null) {
                return true;
            }
        }
        return false;
    }

    public boolean k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f1306q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        f fVar = this.f1303n;
        if (fVar.h(fVar, this)) {
            return true;
        }
        Runnable runnable = this.f1305p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f1296g != null) {
            try {
                this.f1303n.u().startActivity(this.f1296g);
                return true;
            } catch (ActivityNotFoundException unused) {
            }
        }
        androidx.core.view.b bVar = this.B;
        return bVar != null && bVar.e();
    }

    public boolean l() {
        return (this.f1314y & 32) == 32;
    }

    public boolean m() {
        return (this.f1314y & 4) != 0;
    }

    public boolean n() {
        return (this.f1315z & 1) == 1;
    }

    public boolean o() {
        return (this.f1315z & 2) == 2;
    }

    @Override // p4.b, android.view.MenuItem
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public p4.b setActionView(int i6) {
        Context contextU = this.f1303n.u();
        setActionView(LayoutInflater.from(contextU).inflate(i6, (ViewGroup) new LinearLayout(contextU), false));
        return this;
    }

    @Override // p4.b, android.view.MenuItem
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public p4.b setActionView(View view) {
        int i6;
        this.A = view;
        this.B = null;
        if (view != null && view.getId() == -1 && (i6 = this.f1290a) > 0) {
            view.setId(i6);
        }
        this.f1303n.J(this);
        return this;
    }

    public void r(boolean z5) {
        this.D = z5;
        this.f1303n.L(false);
    }

    void s(boolean z5) {
        int i6 = this.f1314y;
        int i7 = (z5 ? 2 : 0) | (i6 & (-3));
        this.f1314y = i7;
        if (i6 != i7) {
            this.f1303n.L(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c6) {
        if (this.f1299j == c6) {
            return this;
        }
        this.f1299j = Character.toLowerCase(c6);
        this.f1303n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z5) {
        int i6 = this.f1314y;
        int i7 = (z5 ? 1 : 0) | (i6 & (-2));
        this.f1314y = i7;
        if (i6 != i7) {
            this.f1303n.L(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z5) {
        if ((this.f1314y & 4) != 0) {
            this.f1303n.U(this);
            return this;
        }
        s(z5);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z5) {
        if (z5) {
            this.f1314y |= 16;
        } else {
            this.f1314y &= -17;
        }
        this.f1303n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f1302m = 0;
        this.f1301l = drawable;
        this.f1313x = true;
        this.f1303n.L(false);
        return this;
    }

    @Override // p4.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f1309t = colorStateList;
        this.f1311v = true;
        this.f1313x = true;
        this.f1303n.L(false);
        return this;
    }

    @Override // p4.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f1310u = mode;
        this.f1312w = true;
        this.f1313x = true;
        this.f1303n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f1296g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c6) {
        if (this.f1297h == c6) {
            return this;
        }
        this.f1297h = c6;
        this.f1303n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f1306q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c6, char c7) {
        this.f1297h = c6;
        this.f1299j = Character.toLowerCase(c7);
        this.f1303n.L(false);
        return this;
    }

    @Override // p4.b, android.view.MenuItem
    public void setShowAsAction(int i6) {
        int i7 = i6 & 3;
        if (i7 != 0 && i7 != 1 && i7 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f1315z = i6;
        this.f1303n.J(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f1294e = charSequence;
        this.f1303n.L(false);
        o oVar = this.f1304o;
        if (oVar != null) {
            oVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f1295f = charSequence;
        this.f1303n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z5) {
        if (y(z5)) {
            this.f1303n.K(this);
        }
        return this;
    }

    public void t(boolean z5) {
        this.f1314y = (z5 ? 4 : 0) | (this.f1314y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f1294e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public void u(boolean z5) {
        if (z5) {
            this.f1314y |= 32;
        } else {
            this.f1314y &= -33;
        }
    }

    void v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.E = contextMenuInfo;
    }

    @Override // p4.b, android.view.MenuItem
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public p4.b setShowAsActionFlags(int i6) {
        setShowAsAction(i6);
        return this;
    }

    public void x(o oVar) {
        this.f1304o = oVar;
        oVar.setHeaderTitle(getTitle());
    }

    boolean y(boolean z5) {
        int i6 = this.f1314y;
        int i7 = (z5 ? 0 : 8) | (i6 & (-9));
        this.f1314y = i7;
        return i6 != i7;
    }

    public boolean z() {
        return this.f1303n.A();
    }

    @Override // p4.b, android.view.MenuItem
    public p4.b setContentDescription(CharSequence charSequence) {
        this.f1307r = charSequence;
        this.f1303n.L(false);
        return this;
    }

    @Override // p4.b, android.view.MenuItem
    public p4.b setTooltipText(CharSequence charSequence) {
        this.f1308s = charSequence;
        this.f1303n.L(false);
        return this;
    }

    @Override // p4.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c6, int i6) {
        if (this.f1299j == c6 && this.f1300k == i6) {
            return this;
        }
        this.f1299j = Character.toLowerCase(c6);
        this.f1300k = KeyEvent.normalizeMetaState(i6);
        this.f1303n.L(false);
        return this;
    }

    @Override // p4.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c6, int i6) {
        if (this.f1297h == c6 && this.f1298i == i6) {
            return this;
        }
        this.f1297h = c6;
        this.f1298i = KeyEvent.normalizeMetaState(i6);
        this.f1303n.L(false);
        return this;
    }

    @Override // p4.b, android.view.MenuItem
    public MenuItem setShortcut(char c6, char c7, int i6, int i7) {
        this.f1297h = c6;
        this.f1298i = KeyEvent.normalizeMetaState(i6);
        this.f1299j = Character.toLowerCase(c7);
        this.f1300k = KeyEvent.normalizeMetaState(i7);
        this.f1303n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i6) {
        this.f1301l = null;
        this.f1302m = i6;
        this.f1313x = true;
        this.f1303n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i6) {
        return setTitle(this.f1303n.u().getString(i6));
    }
}
