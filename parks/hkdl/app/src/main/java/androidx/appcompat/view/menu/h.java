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

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class h implements l4.b {
    private View A;
    private androidx.core.view.b B;
    private MenuItem.OnActionExpandListener C;
    private ContextMenu.ContextMenuInfo E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f1377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f1378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Intent f1379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private char f1380h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private char f1382j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Drawable f1384l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    f f1386n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private o f1387o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Runnable f1388p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f1389q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CharSequence f1390r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CharSequence f1391s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f1398z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1381i = 4096;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1383k = 4096;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f1385m = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ColorStateList f1392t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private PorterDuff.Mode f1393u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f1394v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f1395w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f1396x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f1397y = 16;
    private boolean D = false;

    class a implements androidx.core.view.b.InterfaceC0096b {
        a() {
        }

        @Override // androidx.core.view.b.InterfaceC0096b
        public void onActionProviderVisibilityChanged(boolean z6) {
            h hVar = h.this;
            hVar.f1386n.K(hVar);
        }
    }

    h(f fVar, int i6, int i7, int i8, int i9, CharSequence charSequence, int i10) {
        this.f1386n = fVar;
        this.f1373a = i7;
        this.f1374b = i6;
        this.f1375c = i8;
        this.f1376d = i9;
        this.f1377e = charSequence;
        this.f1398z = i10;
    }

    private static void d(StringBuilder sb, int i6, int i7, String str) {
        if ((i6 & i7) == i7) {
            sb.append(str);
        }
    }

    private Drawable e(Drawable drawable) {
        if (drawable != null && this.f1396x && (this.f1394v || this.f1395w)) {
            drawable = j4.a.r(drawable).mutate();
            if (this.f1394v) {
                j4.a.o(drawable, this.f1392t);
            }
            if (this.f1395w) {
                j4.a.p(drawable, this.f1393u);
            }
            this.f1396x = false;
        }
        return drawable;
    }

    boolean A() {
        return this.f1386n.I() && g() != 0;
    }

    public boolean B() {
        return (this.f1398z & 4) == 4;
    }

    @Override // l4.b
    public androidx.core.view.b a() {
        return this.B;
    }

    @Override // l4.b
    public l4.b b(androidx.core.view.b bVar) {
        androidx.core.view.b bVar2 = this.B;
        if (bVar2 != null) {
            bVar2.h();
        }
        this.A = null;
        this.B = bVar;
        this.f1386n.L(true);
        androidx.core.view.b bVar3 = this.B;
        if (bVar3 != null) {
            bVar3.j(new a());
        }
        return this;
    }

    public void c() {
        this.f1386n.J(this);
    }

    @Override // l4.b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f1398z & 8) == 0) {
            return false;
        }
        if (this.A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f1386n.f(this);
        }
        return false;
    }

    @Override // l4.b, android.view.MenuItem
    public boolean expandActionView() {
        if (!j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f1386n.k(this);
        }
        return false;
    }

    public int f() {
        return this.f1376d;
    }

    char g() {
        return this.f1386n.H() ? this.f1382j : this.f1380h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // l4.b, android.view.MenuItem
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

    @Override // l4.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f1383k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f1382j;
    }

    @Override // l4.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f1390r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f1374b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f1384l;
        if (drawable != null) {
            return e(drawable);
        }
        if (this.f1385m == 0) {
            return null;
        }
        Drawable drawableB = j.a.b(this.f1386n.u(), this.f1385m);
        this.f1385m = 0;
        this.f1384l = drawableB;
        return e(drawableB);
    }

    @Override // l4.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f1392t;
    }

    @Override // l4.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f1393u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f1379g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f1373a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.E;
    }

    @Override // l4.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f1381i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f1380h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f1375c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f1387o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f1377e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f1378f;
        return charSequence != null ? charSequence : this.f1377e;
    }

    @Override // l4.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f1391s;
    }

    String h() {
        char cG = g();
        if (cG == 0) {
            return "";
        }
        Resources resources = this.f1386n.u().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(this.f1386n.u()).hasPermanentMenuKey()) {
            sb.append(resources.getString(i.h.f16891m));
        }
        int i6 = this.f1386n.H() ? this.f1383k : this.f1381i;
        d(sb, i6, 65536, resources.getString(i.h.f16887i));
        d(sb, i6, 4096, resources.getString(i.h.f16883e));
        d(sb, i6, 2, resources.getString(i.h.f16882d));
        d(sb, i6, 1, resources.getString(i.h.f16888j));
        d(sb, i6, 4, resources.getString(i.h.f16890l));
        d(sb, i6, 8, resources.getString(i.h.f16886h));
        if (cG == '\b') {
            sb.append(resources.getString(i.h.f16884f));
        } else if (cG == '\n') {
            sb.append(resources.getString(i.h.f16885g));
        } else if (cG != ' ') {
            sb.append(cG);
        } else {
            sb.append(resources.getString(i.h.f16889k));
        }
        return sb.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f1387o != null;
    }

    CharSequence i(l.a aVar) {
        return (aVar == null || !aVar.c()) ? getTitle() : getTitleCondensed();
    }

    @Override // l4.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f1397y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f1397y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f1397y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        androidx.core.view.b bVar = this.B;
        if (bVar == null || !bVar.g()) {
            return (this.f1397y & 8) == 0;
        }
        return (this.f1397y & 8) == 0 && this.B.b();
    }

    public boolean j() {
        androidx.core.view.b bVar;
        if ((this.f1398z & 8) != 0) {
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
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f1389q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        f fVar = this.f1386n;
        if (fVar.h(fVar, this)) {
            return true;
        }
        Runnable runnable = this.f1388p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f1379g != null) {
            try {
                this.f1386n.u().startActivity(this.f1379g);
                return true;
            } catch (ActivityNotFoundException unused) {
            }
        }
        androidx.core.view.b bVar = this.B;
        return bVar != null && bVar.e();
    }

    public boolean l() {
        return (this.f1397y & 32) == 32;
    }

    public boolean m() {
        return (this.f1397y & 4) != 0;
    }

    public boolean n() {
        return (this.f1398z & 1) == 1;
    }

    public boolean o() {
        return (this.f1398z & 2) == 2;
    }

    @Override // l4.b, android.view.MenuItem
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public l4.b setActionView(int i6) {
        Context contextU = this.f1386n.u();
        setActionView(LayoutInflater.from(contextU).inflate(i6, (ViewGroup) new LinearLayout(contextU), false));
        return this;
    }

    @Override // l4.b, android.view.MenuItem
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public l4.b setActionView(View view) {
        int i6;
        this.A = view;
        this.B = null;
        if (view != null && view.getId() == -1 && (i6 = this.f1373a) > 0) {
            view.setId(i6);
        }
        this.f1386n.J(this);
        return this;
    }

    public void r(boolean z6) {
        this.D = z6;
        this.f1386n.L(false);
    }

    void s(boolean z6) {
        int i6 = this.f1397y;
        int i7 = (z6 ? 2 : 0) | (i6 & (-3));
        this.f1397y = i7;
        if (i6 != i7) {
            this.f1386n.L(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c7) {
        if (this.f1382j == c7) {
            return this;
        }
        this.f1382j = Character.toLowerCase(c7);
        this.f1386n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z6) {
        int i6 = this.f1397y;
        int i7 = (z6 ? 1 : 0) | (i6 & (-2));
        this.f1397y = i7;
        if (i6 != i7) {
            this.f1386n.L(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z6) {
        if ((this.f1397y & 4) != 0) {
            this.f1386n.U(this);
            return this;
        }
        s(z6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z6) {
        if (z6) {
            this.f1397y |= 16;
        } else {
            this.f1397y &= -17;
        }
        this.f1386n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f1385m = 0;
        this.f1384l = drawable;
        this.f1396x = true;
        this.f1386n.L(false);
        return this;
    }

    @Override // l4.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f1392t = colorStateList;
        this.f1394v = true;
        this.f1396x = true;
        this.f1386n.L(false);
        return this;
    }

    @Override // l4.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f1393u = mode;
        this.f1395w = true;
        this.f1396x = true;
        this.f1386n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f1379g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c7) {
        if (this.f1380h == c7) {
            return this;
        }
        this.f1380h = c7;
        this.f1386n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f1389q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c7, char c8) {
        this.f1380h = c7;
        this.f1382j = Character.toLowerCase(c8);
        this.f1386n.L(false);
        return this;
    }

    @Override // l4.b, android.view.MenuItem
    public void setShowAsAction(int i6) {
        int i7 = i6 & 3;
        if (i7 != 0 && i7 != 1 && i7 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f1398z = i6;
        this.f1386n.J(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f1377e = charSequence;
        this.f1386n.L(false);
        o oVar = this.f1387o;
        if (oVar != null) {
            oVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f1378f = charSequence;
        this.f1386n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z6) {
        if (y(z6)) {
            this.f1386n.K(this);
        }
        return this;
    }

    public void t(boolean z6) {
        this.f1397y = (z6 ? 4 : 0) | (this.f1397y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f1377e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public void u(boolean z6) {
        if (z6) {
            this.f1397y |= 32;
        } else {
            this.f1397y &= -33;
        }
    }

    void v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.E = contextMenuInfo;
    }

    @Override // l4.b, android.view.MenuItem
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public l4.b setShowAsActionFlags(int i6) {
        setShowAsAction(i6);
        return this;
    }

    public void x(o oVar) {
        this.f1387o = oVar;
        oVar.setHeaderTitle(getTitle());
    }

    boolean y(boolean z6) {
        int i6 = this.f1397y;
        int i7 = (z6 ? 0 : 8) | (i6 & (-9));
        this.f1397y = i7;
        return i6 != i7;
    }

    public boolean z() {
        return this.f1386n.A();
    }

    @Override // l4.b, android.view.MenuItem
    public l4.b setContentDescription(CharSequence charSequence) {
        this.f1390r = charSequence;
        this.f1386n.L(false);
        return this;
    }

    @Override // l4.b, android.view.MenuItem
    public l4.b setTooltipText(CharSequence charSequence) {
        this.f1391s = charSequence;
        this.f1386n.L(false);
        return this;
    }

    @Override // l4.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c7, int i6) {
        if (this.f1382j == c7 && this.f1383k == i6) {
            return this;
        }
        this.f1382j = Character.toLowerCase(c7);
        this.f1383k = KeyEvent.normalizeMetaState(i6);
        this.f1386n.L(false);
        return this;
    }

    @Override // l4.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c7, int i6) {
        if (this.f1380h == c7 && this.f1381i == i6) {
            return this;
        }
        this.f1380h = c7;
        this.f1381i = KeyEvent.normalizeMetaState(i6);
        this.f1386n.L(false);
        return this;
    }

    @Override // l4.b, android.view.MenuItem
    public MenuItem setShortcut(char c7, char c8, int i6, int i7) {
        this.f1380h = c7;
        this.f1381i = KeyEvent.normalizeMetaState(i6);
        this.f1382j = Character.toLowerCase(c8);
        this.f1383k = KeyEvent.normalizeMetaState(i7);
        this.f1386n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i6) {
        this.f1384l = null;
        this.f1385m = i6;
        this.f1396x = true;
        this.f1386n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i6) {
        return setTitle(this.f1386n.u().getString(i6));
    }
}
