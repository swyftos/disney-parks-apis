package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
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
import androidx.appcompat.R$string;
import p159m0.AbstractC4507b;

/* JADX INFO: compiled from: MenuItemImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class i implements p054e0.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private View f15765A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private AbstractC4507b f15766B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private MenuItem.OnActionExpandListener f15767C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private ContextMenu.ContextMenuInfo f15769E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f15772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f15773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f15774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f15775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Intent f15776g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private char f15777h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private char f15779j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Drawable f15781l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    g f15783n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private r f15784o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Runnable f15785p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f15786q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CharSequence f15787r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CharSequence f15788s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f15795z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f15778i = 4096;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f15780k = 4096;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f15782m = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ColorStateList f15789t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private PorterDuff.Mode f15790u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f15791v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f15792w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f15793x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f15794y = 16;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f15768D = false;

    /* JADX INFO: compiled from: MenuItemImpl.java */
    class a implements AbstractC4507b.InterfaceC0447b {
        a() {
        }

        @Override // p159m0.AbstractC4507b.InterfaceC0447b
        public void onActionProviderVisibilityChanged(boolean z10) {
            i iVar = i.this;
            iVar.f15783n.J(iVar);
        }
    }

    i(g gVar, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        this.f15783n = gVar;
        this.f15770a = i11;
        this.f15771b = i10;
        this.f15772c = i12;
        this.f15773d = i13;
        this.f15774e = charSequence;
        this.f15795z = i14;
    }

    private static void d(StringBuilder sb2, int i10, int i11, String str) {
        if ((i10 & i11) == i11) {
            sb2.append(str);
        }
    }

    private Drawable e(Drawable drawable) {
        if (drawable != null && this.f15793x && (this.f15791v || this.f15792w)) {
            drawable = p028c0.a.l(drawable).mutate();
            if (this.f15791v) {
                p028c0.a.i(drawable, this.f15789t);
            }
            if (this.f15792w) {
                p028c0.a.j(drawable, this.f15790u);
            }
            this.f15793x = false;
        }
        return drawable;
    }

    boolean A() {
        return this.f15783n.H() && g() != 0;
    }

    public boolean B() {
        return (this.f15795z & 4) == 4;
    }

    @Override // p054e0.b
    public AbstractC4507b a() {
        return this.f15766B;
    }

    @Override // p054e0.b
    public p054e0.b b(AbstractC4507b abstractC4507b) {
        AbstractC4507b abstractC4507b2 = this.f15766B;
        if (abstractC4507b2 != null) {
            abstractC4507b2.h();
        }
        this.f15765A = null;
        this.f15766B = abstractC4507b;
        this.f15783n.K(true);
        AbstractC4507b abstractC4507b3 = this.f15766B;
        if (abstractC4507b3 != null) {
            abstractC4507b3.j(new a());
        }
        return this;
    }

    public void c() {
        this.f15783n.I(this);
    }

    @Override // p054e0.b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f15795z & 8) == 0) {
            return false;
        }
        if (this.f15765A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f15767C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f15783n.f(this);
        }
        return false;
    }

    @Override // p054e0.b, android.view.MenuItem
    public boolean expandActionView() {
        if (!j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f15767C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f15783n.k(this);
        }
        return false;
    }

    public int f() {
        return this.f15773d;
    }

    char g() {
        return this.f15783n.G() ? this.f15779j : this.f15777h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // p054e0.b, android.view.MenuItem
    public View getActionView() {
        View view = this.f15765A;
        if (view != null) {
            return view;
        }
        AbstractC4507b abstractC4507b = this.f15766B;
        if (abstractC4507b == null) {
            return null;
        }
        View viewD = abstractC4507b.d(this);
        this.f15765A = viewD;
        return viewD;
    }

    @Override // p054e0.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f15780k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f15779j;
    }

    @Override // p054e0.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f15787r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f15771b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f15781l;
        if (drawable != null) {
            return e(drawable);
        }
        if (this.f15782m == 0) {
            return null;
        }
        Drawable drawableB = p053e.a.b(this.f15783n.u(), this.f15782m);
        this.f15782m = 0;
        this.f15781l = drawableB;
        return e(drawableB);
    }

    @Override // p054e0.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f15789t;
    }

    @Override // p054e0.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f15790u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f15776g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f15770a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f15769E;
    }

    @Override // p054e0.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f15778i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f15777h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f15772c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f15784o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f15774e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f15775f;
        return charSequence != null ? charSequence : this.f15774e;
    }

    @Override // p054e0.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f15788s;
    }

    String h() {
        char cG = g();
        if (cG == 0) {
            return "";
        }
        Resources resources = this.f15783n.u().getResources();
        StringBuilder sb2 = new StringBuilder();
        if (ViewConfiguration.get(this.f15783n.u()).hasPermanentMenuKey()) {
            sb2.append(resources.getString(R$string.abc_prepend_shortcut_label));
        }
        int i10 = this.f15783n.G() ? this.f15780k : this.f15778i;
        d(sb2, i10, 65536, resources.getString(R$string.abc_menu_meta_shortcut_label));
        d(sb2, i10, 4096, resources.getString(R$string.abc_menu_ctrl_shortcut_label));
        d(sb2, i10, 2, resources.getString(R$string.abc_menu_alt_shortcut_label));
        d(sb2, i10, 1, resources.getString(R$string.abc_menu_shift_shortcut_label));
        d(sb2, i10, 4, resources.getString(R$string.abc_menu_sym_shortcut_label));
        d(sb2, i10, 8, resources.getString(R$string.abc_menu_function_shortcut_label));
        if (cG == '\b') {
            sb2.append(resources.getString(R$string.abc_menu_delete_shortcut_label));
        } else if (cG == '\n') {
            sb2.append(resources.getString(R$string.abc_menu_enter_shortcut_label));
        } else if (cG != ' ') {
            sb2.append(cG);
        } else {
            sb2.append(resources.getString(R$string.abc_menu_space_shortcut_label));
        }
        return sb2.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f15784o != null;
    }

    CharSequence i(n.a aVar) {
        return (aVar == null || !aVar.e()) ? getTitle() : getTitleCondensed();
    }

    @Override // p054e0.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f15768D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f15794y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f15794y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f15794y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        AbstractC4507b abstractC4507b = this.f15766B;
        if (abstractC4507b == null || !abstractC4507b.g()) {
            return (this.f15794y & 8) == 0;
        }
        return (this.f15794y & 8) == 0 && this.f15766B.b();
    }

    public boolean j() {
        AbstractC4507b abstractC4507b;
        if ((this.f15795z & 8) != 0) {
            if (this.f15765A == null && (abstractC4507b = this.f15766B) != null) {
                this.f15765A = abstractC4507b.d(this);
            }
            if (this.f15765A != null) {
                return true;
            }
        }
        return false;
    }

    public boolean k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f15786q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        g gVar = this.f15783n;
        if (gVar.h(gVar, this)) {
            return true;
        }
        Runnable runnable = this.f15785p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f15776g != null) {
            try {
                this.f15783n.u().startActivity(this.f15776g);
                return true;
            } catch (ActivityNotFoundException e10) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e10);
            }
        }
        AbstractC4507b abstractC4507b = this.f15766B;
        return abstractC4507b != null && abstractC4507b.e();
    }

    public boolean l() {
        return (this.f15794y & 32) == 32;
    }

    public boolean m() {
        return (this.f15794y & 4) != 0;
    }

    public boolean n() {
        return (this.f15795z & 1) == 1;
    }

    public boolean o() {
        return (this.f15795z & 2) == 2;
    }

    @Override // p054e0.b, android.view.MenuItem
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public p054e0.b setActionView(int i10) {
        Context contextU = this.f15783n.u();
        setActionView(LayoutInflater.from(contextU).inflate(i10, (ViewGroup) new LinearLayout(contextU), false));
        return this;
    }

    @Override // p054e0.b, android.view.MenuItem
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public p054e0.b setActionView(View view) {
        int i10;
        this.f15765A = view;
        this.f15766B = null;
        if (view != null && view.getId() == -1 && (i10 = this.f15770a) > 0) {
            view.setId(i10);
        }
        this.f15783n.I(this);
        return this;
    }

    public void r(boolean z10) {
        this.f15768D = z10;
        this.f15783n.K(false);
    }

    void s(boolean z10) {
        int i10 = this.f15794y;
        int i11 = (z10 ? 2 : 0) | (i10 & (-3));
        this.f15794y = i11;
        if (i10 != i11) {
            this.f15783n.K(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        if (this.f15779j == c10) {
            return this;
        }
        this.f15779j = Character.toLowerCase(c10);
        this.f15783n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        int i10 = this.f15794y;
        int i11 = (z10 ? 1 : 0) | (i10 & (-2));
        this.f15794y = i11;
        if (i10 != i11) {
            this.f15783n.K(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        if ((this.f15794y & 4) != 0) {
            this.f15783n.T(this);
            return this;
        }
        s(z10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        if (z10) {
            this.f15794y |= 16;
        } else {
            this.f15794y &= -17;
        }
        this.f15783n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f15782m = 0;
        this.f15781l = drawable;
        this.f15793x = true;
        this.f15783n.K(false);
        return this;
    }

    @Override // p054e0.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f15789t = colorStateList;
        this.f15791v = true;
        this.f15793x = true;
        this.f15783n.K(false);
        return this;
    }

    @Override // p054e0.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f15790u = mode;
        this.f15792w = true;
        this.f15793x = true;
        this.f15783n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f15776g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        if (this.f15777h == c10) {
            return this;
        }
        this.f15777h = c10;
        this.f15783n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f15767C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f15786q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f15777h = c10;
        this.f15779j = Character.toLowerCase(c11);
        this.f15783n.K(false);
        return this;
    }

    @Override // p054e0.b, android.view.MenuItem
    public void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f15795z = i10;
        this.f15783n.I(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f15774e = charSequence;
        this.f15783n.K(false);
        r rVar = this.f15784o;
        if (rVar != null) {
            rVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f15775f = charSequence;
        this.f15783n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        if (y(z10)) {
            this.f15783n.J(this);
        }
        return this;
    }

    public void t(boolean z10) {
        this.f15794y = (z10 ? 4 : 0) | (this.f15794y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f15774e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public void u(boolean z10) {
        if (z10) {
            this.f15794y |= 32;
        } else {
            this.f15794y &= -33;
        }
    }

    void v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f15769E = contextMenuInfo;
    }

    @Override // p054e0.b, android.view.MenuItem
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public p054e0.b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    public void x(r rVar) {
        this.f15784o = rVar;
        rVar.setHeaderTitle(getTitle());
    }

    boolean y(boolean z10) {
        int i10 = this.f15794y;
        int i11 = (z10 ? 0 : 8) | (i10 & (-9));
        this.f15794y = i11;
        return i10 != i11;
    }

    public boolean z() {
        return this.f15783n.A();
    }

    @Override // android.view.MenuItem
    public p054e0.b setContentDescription(CharSequence charSequence) {
        this.f15787r = charSequence;
        this.f15783n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public p054e0.b setTooltipText(CharSequence charSequence) {
        this.f15788s = charSequence;
        this.f15783n.K(false);
        return this;
    }

    @Override // p054e0.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        if (this.f15779j == c10 && this.f15780k == i10) {
            return this;
        }
        this.f15779j = Character.toLowerCase(c10);
        this.f15780k = KeyEvent.normalizeMetaState(i10);
        this.f15783n.K(false);
        return this;
    }

    @Override // p054e0.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        if (this.f15777h == c10 && this.f15778i == i10) {
            return this;
        }
        this.f15777h = c10;
        this.f15778i = KeyEvent.normalizeMetaState(i10);
        this.f15783n.K(false);
        return this;
    }

    @Override // p054e0.b, android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f15777h = c10;
        this.f15778i = KeyEvent.normalizeMetaState(i10);
        this.f15779j = Character.toLowerCase(c11);
        this.f15780k = KeyEvent.normalizeMetaState(i11);
        this.f15783n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f15781l = null;
        this.f15782m = i10;
        this.f15793x = true;
        this.f15783n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        return setTitle(this.f15783n.u().getString(i10));
    }
}
