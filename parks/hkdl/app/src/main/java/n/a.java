package n;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class a implements l4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f19844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f19846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharSequence f19847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f19848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Intent f19849f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private char f19850g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private char f19852i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Drawable f19854k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Context f19855l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f19856m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private CharSequence f19857n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f19858o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f19851h = 4096;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f19853j = 4096;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ColorStateList f19859p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private PorterDuff.Mode f19860q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f19861r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f19862s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f19863t = 16;

    public a(Context context, int i6, int i7, int i8, int i9, CharSequence charSequence) {
        this.f19855l = context;
        this.f19844a = i7;
        this.f19845b = i6;
        this.f19846c = i9;
        this.f19847d = charSequence;
    }

    private void c() {
        Drawable drawable = this.f19854k;
        if (drawable != null) {
            if (this.f19861r || this.f19862s) {
                Drawable drawableR = j4.a.r(drawable);
                this.f19854k = drawableR;
                Drawable drawableMutate = drawableR.mutate();
                this.f19854k = drawableMutate;
                if (this.f19861r) {
                    j4.a.o(drawableMutate, this.f19859p);
                }
                if (this.f19862s) {
                    j4.a.p(this.f19854k, this.f19860q);
                }
            }
        }
    }

    @Override // l4.b
    public androidx.core.view.b a() {
        return null;
    }

    @Override // l4.b
    public l4.b b(androidx.core.view.b bVar) {
        throw new UnsupportedOperationException();
    }

    @Override // l4.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // l4.b, android.view.MenuItem
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public l4.b setActionView(int i6) {
        throw new UnsupportedOperationException();
    }

    @Override // l4.b, android.view.MenuItem
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public l4.b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // l4.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // l4.b, android.view.MenuItem
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public l4.b setShowAsActionFlags(int i6) {
        setShowAsAction(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // l4.b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // l4.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f19853j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f19852i;
    }

    @Override // l4.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f19857n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f19845b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f19854k;
    }

    @Override // l4.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f19859p;
    }

    @Override // l4.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f19860q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f19849f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f19844a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // l4.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f19851h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f19850g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f19846c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f19847d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f19848e;
        return charSequence != null ? charSequence : this.f19847d;
    }

    @Override // l4.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f19858o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // l4.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f19863t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f19863t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f19863t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f19863t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c7) {
        this.f19852i = Character.toLowerCase(c7);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z6) {
        this.f19863t = (z6 ? 1 : 0) | (this.f19863t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z6) {
        this.f19863t = (z6 ? 2 : 0) | (this.f19863t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z6) {
        this.f19863t = (z6 ? 16 : 0) | (this.f19863t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f19854k = drawable;
        c();
        return this;
    }

    @Override // l4.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f19859p = colorStateList;
        this.f19861r = true;
        c();
        return this;
    }

    @Override // l4.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f19860q = mode;
        this.f19862s = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f19849f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c7) {
        this.f19850g = c7;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f19856m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c7, char c8) {
        this.f19850g = c7;
        this.f19852i = Character.toLowerCase(c8);
        return this;
    }

    @Override // l4.b, android.view.MenuItem
    public void setShowAsAction(int i6) {
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f19847d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f19848e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z6) {
        this.f19863t = (this.f19863t & 8) | (z6 ? 0 : 8);
        return this;
    }

    @Override // l4.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c7, int i6) {
        this.f19852i = Character.toLowerCase(c7);
        this.f19853j = KeyEvent.normalizeMetaState(i6);
        return this;
    }

    @Override // l4.b, android.view.MenuItem
    public l4.b setContentDescription(CharSequence charSequence) {
        this.f19857n = charSequence;
        return this;
    }

    @Override // l4.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c7, int i6) {
        this.f19850g = c7;
        this.f19851h = KeyEvent.normalizeMetaState(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i6) {
        this.f19847d = this.f19855l.getResources().getString(i6);
        return this;
    }

    @Override // l4.b, android.view.MenuItem
    public l4.b setTooltipText(CharSequence charSequence) {
        this.f19858o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i6) {
        this.f19854k = androidx.core.content.a.getDrawable(this.f19855l, i6);
        c();
        return this;
    }

    @Override // l4.b, android.view.MenuItem
    public MenuItem setShortcut(char c7, char c8, int i6, int i7) {
        this.f19850g = c7;
        this.f19851h = KeyEvent.normalizeMetaState(i6);
        this.f19852i = Character.toLowerCase(c8);
        this.f19853j = KeyEvent.normalizeMetaState(i7);
        return this;
    }
}
