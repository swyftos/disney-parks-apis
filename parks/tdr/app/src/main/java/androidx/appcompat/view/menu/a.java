package androidx.appcompat.view.menu;

import Ta.AbstractC1293b;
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

/* JADX INFO: compiled from: ActionMenuItem.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a implements p027f0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharSequence f6298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f6299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Intent f6300f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private char f6301g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private char f6303i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Drawable f6305k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Context f6306l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f6307m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private CharSequence f6308n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f6309o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6302h = 4096;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6304j = 4096;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ColorStateList f6310p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private PorterDuff.Mode f6311q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f6312r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f6313s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6314t = 16;

    public a(Context context, int i5, int i6, int i7, int i8, CharSequence charSequence) {
        this.f6306l = context;
        this.f6295a = i6;
        this.f6296b = i5;
        this.f6297c = i8;
        this.f6298d = charSequence;
    }

    private void c() {
        Drawable drawable = this.f6305k;
        if (drawable != null) {
            if (this.f6312r || this.f6313s) {
                Drawable drawableL = p017d0.a.l(drawable);
                this.f6305k = drawableL;
                Drawable drawableMutate = drawableL.mutate();
                this.f6305k = drawableMutate;
                if (this.f6312r) {
                    p017d0.a.i(drawableMutate, this.f6310p);
                }
                if (this.f6313s) {
                    p017d0.a.j(this.f6305k, this.f6311q);
                }
            }
        }
    }

    @Override // p027f0.b
    public p027f0.b a(AbstractC1293b abstractC1293b) {
        throw new UnsupportedOperationException();
    }

    @Override // p027f0.b
    public AbstractC1293b b() {
        return null;
    }

    @Override // p027f0.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // p027f0.b, android.view.MenuItem
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public p027f0.b setActionView(int i5) {
        throw new UnsupportedOperationException();
    }

    @Override // p027f0.b, android.view.MenuItem
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public p027f0.b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // p027f0.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // p027f0.b, android.view.MenuItem
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public p027f0.b setShowAsActionFlags(int i5) {
        setShowAsAction(i5);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // p027f0.b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // p027f0.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f6304j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f6303i;
    }

    @Override // p027f0.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f6308n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f6296b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f6305k;
    }

    @Override // p027f0.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f6310p;
    }

    @Override // p027f0.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f6311q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f6300f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f6295a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p027f0.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f6302h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f6301g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f6297c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f6298d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f6299e;
        return charSequence != null ? charSequence : this.f6298d;
    }

    @Override // p027f0.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f6309o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // p027f0.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f6314t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f6314t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f6314t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f6314t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c5) {
        this.f6303i = Character.toLowerCase(c5);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z4) {
        this.f6314t = (z4 ? 1 : 0) | (this.f6314t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z4) {
        this.f6314t = (z4 ? 2 : 0) | (this.f6314t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z4) {
        this.f6314t = (z4 ? 16 : 0) | (this.f6314t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f6305k = drawable;
        c();
        return this;
    }

    @Override // p027f0.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f6310p = colorStateList;
        this.f6312r = true;
        c();
        return this;
    }

    @Override // p027f0.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f6311q = mode;
        this.f6313s = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f6300f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c5) {
        this.f6301g = c5;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f6307m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c5, char c6) {
        this.f6301g = c5;
        this.f6303i = Character.toLowerCase(c6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f6298d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f6299e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z4) {
        this.f6314t = (this.f6314t & 8) | (z4 ? 0 : 8);
        return this;
    }

    @Override // p027f0.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c5, int i5) {
        this.f6303i = Character.toLowerCase(c5);
        this.f6304j = KeyEvent.normalizeMetaState(i5);
        return this;
    }

    @Override // android.view.MenuItem
    public p027f0.b setContentDescription(CharSequence charSequence) {
        this.f6308n = charSequence;
        return this;
    }

    @Override // p027f0.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c5, int i5) {
        this.f6301g = c5;
        this.f6302h = KeyEvent.normalizeMetaState(i5);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i5) {
        this.f6298d = this.f6306l.getResources().getString(i5);
        return this;
    }

    @Override // android.view.MenuItem
    public p027f0.b setTooltipText(CharSequence charSequence) {
        this.f6309o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i5) {
        this.f6305k = androidx.core.content.a.e(this.f6306l, i5);
        c();
        return this;
    }

    @Override // p027f0.b, android.view.MenuItem
    public MenuItem setShortcut(char c5, char c6, int i5, int i6) {
        this.f6301g = c5;
        this.f6302h = KeyEvent.normalizeMetaState(i5);
        this.f6303i = Character.toLowerCase(c6);
        this.f6304j = KeyEvent.normalizeMetaState(i6);
        return this;
    }

    @Override // p027f0.b, android.view.MenuItem
    public void setShowAsAction(int i5) {
    }
}
