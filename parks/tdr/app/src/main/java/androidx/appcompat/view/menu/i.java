package androidx.appcompat.view.menu;

import Ta.AbstractC1293b;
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

/* JADX INFO: compiled from: MenuItemImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class i implements p027f0.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private View f6413A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private AbstractC1293b f6414B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private MenuItem.OnActionExpandListener f6415C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private ContextMenu.ContextMenuInfo f6417E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6421d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f6422e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f6423f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Intent f6424g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private char f6425h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private char f6427j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Drawable f6429l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    g f6431n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private r f6432o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Runnable f6433p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f6434q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CharSequence f6435r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CharSequence f6436s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f6443z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6426i = 4096;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6428k = 4096;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f6430m = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ColorStateList f6437t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private PorterDuff.Mode f6438u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f6439v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f6440w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f6441x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f6442y = 16;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f6416D = false;

    /* JADX INFO: compiled from: MenuItemImpl.java */
    class a implements AbstractC1293b.InterfaceC0195b {
        a() {
        }

        @Override // Ta.AbstractC1293b.InterfaceC0195b
        public void onActionProviderVisibilityChanged(boolean z4) {
            i iVar = i.this;
            iVar.f6431n.J(iVar);
        }
    }

    i(g gVar, int i5, int i6, int i7, int i8, CharSequence charSequence, int i9) {
        this.f6431n = gVar;
        this.f6418a = i6;
        this.f6419b = i5;
        this.f6420c = i7;
        this.f6421d = i8;
        this.f6422e = charSequence;
        this.f6443z = i9;
    }

    private static void d(StringBuilder sb, int i5, int i6, String str) {
        if ((i5 & i6) == i6) {
            sb.append(str);
        }
    }

    private Drawable e(Drawable drawable) {
        if (drawable != null && this.f6441x && (this.f6439v || this.f6440w)) {
            drawable = p017d0.a.l(drawable).mutate();
            if (this.f6439v) {
                p017d0.a.i(drawable, this.f6437t);
            }
            if (this.f6440w) {
                p017d0.a.j(drawable, this.f6438u);
            }
            this.f6441x = false;
        }
        return drawable;
    }

    boolean A() {
        return this.f6431n.H() && g() != 0;
    }

    public boolean B() {
        return (this.f6443z & 4) == 4;
    }

    @Override // p027f0.b
    public p027f0.b a(AbstractC1293b abstractC1293b) {
        AbstractC1293b abstractC1293b2 = this.f6414B;
        if (abstractC1293b2 != null) {
            abstractC1293b2.h();
        }
        this.f6413A = null;
        this.f6414B = abstractC1293b;
        this.f6431n.K(true);
        AbstractC1293b abstractC1293b3 = this.f6414B;
        if (abstractC1293b3 != null) {
            abstractC1293b3.j(new a());
        }
        return this;
    }

    @Override // p027f0.b
    public AbstractC1293b b() {
        return this.f6414B;
    }

    public void c() {
        this.f6431n.I(this);
    }

    @Override // p027f0.b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f6443z & 8) == 0) {
            return false;
        }
        if (this.f6413A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f6415C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f6431n.f(this);
        }
        return false;
    }

    @Override // p027f0.b, android.view.MenuItem
    public boolean expandActionView() {
        if (!j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f6415C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f6431n.k(this);
        }
        return false;
    }

    public int f() {
        return this.f6421d;
    }

    char g() {
        return this.f6431n.G() ? this.f6427j : this.f6425h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // p027f0.b, android.view.MenuItem
    public View getActionView() {
        View view = this.f6413A;
        if (view != null) {
            return view;
        }
        AbstractC1293b abstractC1293b = this.f6414B;
        if (abstractC1293b == null) {
            return null;
        }
        View viewD = abstractC1293b.d(this);
        this.f6413A = viewD;
        return viewD;
    }

    @Override // p027f0.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f6428k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f6427j;
    }

    @Override // p027f0.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f6435r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f6419b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f6429l;
        if (drawable != null) {
            return e(drawable);
        }
        if (this.f6430m == 0) {
            return null;
        }
        Drawable drawableB = p021e.a.b(this.f6431n.u(), this.f6430m);
        this.f6430m = 0;
        this.f6429l = drawableB;
        return e(drawableB);
    }

    @Override // p027f0.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f6437t;
    }

    @Override // p027f0.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f6438u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f6424g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f6418a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f6417E;
    }

    @Override // p027f0.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f6426i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f6425h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f6420c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f6432o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f6422e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f6423f;
        return charSequence != null ? charSequence : this.f6422e;
    }

    @Override // p027f0.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f6436s;
    }

    String h() {
        char cG = g();
        if (cG == 0) {
            return "";
        }
        Resources resources = this.f6431n.u().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(this.f6431n.u()).hasPermanentMenuKey()) {
            sb.append(resources.getString(R$string.abc_prepend_shortcut_label));
        }
        int i5 = this.f6431n.G() ? this.f6428k : this.f6426i;
        d(sb, i5, 65536, resources.getString(R$string.abc_menu_meta_shortcut_label));
        d(sb, i5, 4096, resources.getString(R$string.abc_menu_ctrl_shortcut_label));
        d(sb, i5, 2, resources.getString(R$string.abc_menu_alt_shortcut_label));
        d(sb, i5, 1, resources.getString(R$string.abc_menu_shift_shortcut_label));
        d(sb, i5, 4, resources.getString(R$string.abc_menu_sym_shortcut_label));
        d(sb, i5, 8, resources.getString(R$string.abc_menu_function_shortcut_label));
        if (cG == '\b') {
            sb.append(resources.getString(R$string.abc_menu_delete_shortcut_label));
        } else if (cG == '\n') {
            sb.append(resources.getString(R$string.abc_menu_enter_shortcut_label));
        } else if (cG != ' ') {
            sb.append(cG);
        } else {
            sb.append(resources.getString(R$string.abc_menu_space_shortcut_label));
        }
        return sb.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f6432o != null;
    }

    CharSequence i(n.a aVar) {
        return (aVar == null || !aVar.e()) ? getTitle() : getTitleCondensed();
    }

    @Override // p027f0.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f6416D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f6442y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f6442y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f6442y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        AbstractC1293b abstractC1293b = this.f6414B;
        if (abstractC1293b == null || !abstractC1293b.g()) {
            return (this.f6442y & 8) == 0;
        }
        return (this.f6442y & 8) == 0 && this.f6414B.b();
    }

    public boolean j() {
        AbstractC1293b abstractC1293b;
        if ((this.f6443z & 8) != 0) {
            if (this.f6413A == null && (abstractC1293b = this.f6414B) != null) {
                this.f6413A = abstractC1293b.d(this);
            }
            if (this.f6413A != null) {
                return true;
            }
        }
        return false;
    }

    public boolean k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f6434q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        g gVar = this.f6431n;
        if (gVar.h(gVar, this)) {
            return true;
        }
        Runnable runnable = this.f6433p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f6424g != null) {
            try {
                this.f6431n.u().startActivity(this.f6424g);
                return true;
            } catch (ActivityNotFoundException e5) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e5);
            }
        }
        AbstractC1293b abstractC1293b = this.f6414B;
        return abstractC1293b != null && abstractC1293b.e();
    }

    public boolean l() {
        return (this.f6442y & 32) == 32;
    }

    public boolean m() {
        return (this.f6442y & 4) != 0;
    }

    public boolean n() {
        return (this.f6443z & 1) == 1;
    }

    public boolean o() {
        return (this.f6443z & 2) == 2;
    }

    @Override // p027f0.b, android.view.MenuItem
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public p027f0.b setActionView(int i5) {
        Context contextU = this.f6431n.u();
        setActionView(LayoutInflater.from(contextU).inflate(i5, (ViewGroup) new LinearLayout(contextU), false));
        return this;
    }

    @Override // p027f0.b, android.view.MenuItem
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public p027f0.b setActionView(View view) {
        int i5;
        this.f6413A = view;
        this.f6414B = null;
        if (view != null && view.getId() == -1 && (i5 = this.f6418a) > 0) {
            view.setId(i5);
        }
        this.f6431n.I(this);
        return this;
    }

    public void r(boolean z4) {
        this.f6416D = z4;
        this.f6431n.K(false);
    }

    void s(boolean z4) {
        int i5 = this.f6442y;
        int i6 = (z4 ? 2 : 0) | (i5 & (-3));
        this.f6442y = i6;
        if (i5 != i6) {
            this.f6431n.K(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c5) {
        if (this.f6427j == c5) {
            return this;
        }
        this.f6427j = Character.toLowerCase(c5);
        this.f6431n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z4) {
        int i5 = this.f6442y;
        int i6 = (z4 ? 1 : 0) | (i5 & (-2));
        this.f6442y = i6;
        if (i5 != i6) {
            this.f6431n.K(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z4) {
        if ((this.f6442y & 4) != 0) {
            this.f6431n.T(this);
            return this;
        }
        s(z4);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z4) {
        if (z4) {
            this.f6442y |= 16;
        } else {
            this.f6442y &= -17;
        }
        this.f6431n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f6430m = 0;
        this.f6429l = drawable;
        this.f6441x = true;
        this.f6431n.K(false);
        return this;
    }

    @Override // p027f0.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f6437t = colorStateList;
        this.f6439v = true;
        this.f6441x = true;
        this.f6431n.K(false);
        return this;
    }

    @Override // p027f0.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f6438u = mode;
        this.f6440w = true;
        this.f6441x = true;
        this.f6431n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f6424g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c5) {
        if (this.f6425h == c5) {
            return this;
        }
        this.f6425h = c5;
        this.f6431n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f6415C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f6434q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c5, char c6) {
        this.f6425h = c5;
        this.f6427j = Character.toLowerCase(c6);
        this.f6431n.K(false);
        return this;
    }

    @Override // p027f0.b, android.view.MenuItem
    public void setShowAsAction(int i5) {
        int i6 = i5 & 3;
        if (i6 != 0 && i6 != 1 && i6 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f6443z = i5;
        this.f6431n.I(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f6422e = charSequence;
        this.f6431n.K(false);
        r rVar = this.f6432o;
        if (rVar != null) {
            rVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f6423f = charSequence;
        this.f6431n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z4) {
        if (y(z4)) {
            this.f6431n.J(this);
        }
        return this;
    }

    public void t(boolean z4) {
        this.f6442y = (z4 ? 4 : 0) | (this.f6442y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f6422e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public void u(boolean z4) {
        if (z4) {
            this.f6442y |= 32;
        } else {
            this.f6442y &= -33;
        }
    }

    void v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f6417E = contextMenuInfo;
    }

    @Override // p027f0.b, android.view.MenuItem
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public p027f0.b setShowAsActionFlags(int i5) {
        setShowAsAction(i5);
        return this;
    }

    public void x(r rVar) {
        this.f6432o = rVar;
        rVar.setHeaderTitle(getTitle());
    }

    boolean y(boolean z4) {
        int i5 = this.f6442y;
        int i6 = (z4 ? 0 : 8) | (i5 & (-9));
        this.f6442y = i6;
        return i5 != i6;
    }

    public boolean z() {
        return this.f6431n.A();
    }

    @Override // android.view.MenuItem
    public p027f0.b setContentDescription(CharSequence charSequence) {
        this.f6435r = charSequence;
        this.f6431n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public p027f0.b setTooltipText(CharSequence charSequence) {
        this.f6436s = charSequence;
        this.f6431n.K(false);
        return this;
    }

    @Override // p027f0.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c5, int i5) {
        if (this.f6427j == c5 && this.f6428k == i5) {
            return this;
        }
        this.f6427j = Character.toLowerCase(c5);
        this.f6428k = KeyEvent.normalizeMetaState(i5);
        this.f6431n.K(false);
        return this;
    }

    @Override // p027f0.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c5, int i5) {
        if (this.f6425h == c5 && this.f6426i == i5) {
            return this;
        }
        this.f6425h = c5;
        this.f6426i = KeyEvent.normalizeMetaState(i5);
        this.f6431n.K(false);
        return this;
    }

    @Override // p027f0.b, android.view.MenuItem
    public MenuItem setShortcut(char c5, char c6, int i5, int i6) {
        this.f6425h = c5;
        this.f6426i = KeyEvent.normalizeMetaState(i5);
        this.f6427j = Character.toLowerCase(c6);
        this.f6428k = KeyEvent.normalizeMetaState(i6);
        this.f6431n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i5) {
        this.f6429l = null;
        this.f6430m = i5;
        this.f6441x = true;
        this.f6431n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i5) {
        return setTitle(this.f6431n.u().getString(i5));
    }
}
