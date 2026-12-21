package androidx.appcompat.view.menu;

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
import p159m0.AbstractC4507b;

/* JADX INFO: compiled from: ActionMenuItem.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a implements p054e0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f15649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharSequence f15650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f15651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Intent f15652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private char f15653g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private char f15655i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Drawable f15657k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Context f15658l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f15659m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private CharSequence f15660n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f15661o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f15654h = 4096;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f15656j = 4096;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ColorStateList f15662p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private PorterDuff.Mode f15663q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f15664r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f15665s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f15666t = 16;

    public a(Context context, int i10, int i11, int i12, int i13, CharSequence charSequence) {
        this.f15658l = context;
        this.f15647a = i11;
        this.f15648b = i10;
        this.f15649c = i13;
        this.f15650d = charSequence;
    }

    private void c() {
        Drawable drawable = this.f15657k;
        if (drawable != null) {
            if (this.f15664r || this.f15665s) {
                Drawable drawableL = p028c0.a.l(drawable);
                this.f15657k = drawableL;
                Drawable drawableMutate = drawableL.mutate();
                this.f15657k = drawableMutate;
                if (this.f15664r) {
                    p028c0.a.i(drawableMutate, this.f15662p);
                }
                if (this.f15665s) {
                    p028c0.a.j(this.f15657k, this.f15663q);
                }
            }
        }
    }

    @Override // p054e0.b
    public AbstractC4507b a() {
        return null;
    }

    @Override // p054e0.b
    public p054e0.b b(AbstractC4507b abstractC4507b) {
        throw new UnsupportedOperationException();
    }

    @Override // p054e0.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // p054e0.b, android.view.MenuItem
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public p054e0.b setActionView(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // p054e0.b, android.view.MenuItem
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public p054e0.b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // p054e0.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // p054e0.b, android.view.MenuItem
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public p054e0.b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // p054e0.b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // p054e0.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f15656j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f15655i;
    }

    @Override // p054e0.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f15660n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f15648b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f15657k;
    }

    @Override // p054e0.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f15662p;
    }

    @Override // p054e0.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f15663q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f15652f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f15647a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p054e0.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f15654h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f15653g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f15649c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f15650d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f15651e;
        return charSequence != null ? charSequence : this.f15650d;
    }

    @Override // p054e0.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f15661o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // p054e0.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f15666t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f15666t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f15666t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f15666t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        this.f15655i = Character.toLowerCase(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        this.f15666t = (z10 ? 1 : 0) | (this.f15666t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        this.f15666t = (z10 ? 2 : 0) | (this.f15666t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        this.f15666t = (z10 ? 16 : 0) | (this.f15666t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f15657k = drawable;
        c();
        return this;
    }

    @Override // p054e0.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f15662p = colorStateList;
        this.f15664r = true;
        c();
        return this;
    }

    @Override // p054e0.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f15663q = mode;
        this.f15665s = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f15652f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        this.f15653g = c10;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f15659m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f15653g = c10;
        this.f15655i = Character.toLowerCase(c11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f15650d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f15651e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        this.f15666t = (this.f15666t & 8) | (z10 ? 0 : 8);
        return this;
    }

    @Override // p054e0.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f15655i = Character.toLowerCase(c10);
        this.f15656j = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public p054e0.b setContentDescription(CharSequence charSequence) {
        this.f15660n = charSequence;
        return this;
    }

    @Override // p054e0.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        this.f15653g = c10;
        this.f15654h = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        this.f15650d = this.f15658l.getResources().getString(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public p054e0.b setTooltipText(CharSequence charSequence) {
        this.f15661o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f15657k = androidx.core.content.a.e(this.f15658l, i10);
        c();
        return this;
    }

    @Override // p054e0.b, android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f15653g = c10;
        this.f15654h = KeyEvent.normalizeMetaState(i10);
        this.f15655i = Character.toLowerCase(c11);
        this.f15656j = KeyEvent.normalizeMetaState(i11);
        return this;
    }

    @Override // p054e0.b, android.view.MenuItem
    public void setShowAsAction(int i10) {
    }
}
