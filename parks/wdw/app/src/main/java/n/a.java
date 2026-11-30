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
import androidx.core.app.NotificationCompat;

/* JADX INFO: loaded from: classes.dex */
public class a implements p4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f18734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f18735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f18736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharSequence f18737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f18738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Intent f18739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private char f18740g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private char f18742i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Drawable f18744k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Context f18745l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f18746m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private CharSequence f18747n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f18748o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f18741h = NotificationCompat.FLAG_BUBBLE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f18743j = NotificationCompat.FLAG_BUBBLE;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ColorStateList f18749p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private PorterDuff.Mode f18750q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f18751r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f18752s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f18753t = 16;

    public a(Context context, int i6, int i7, int i8, int i9, CharSequence charSequence) {
        this.f18745l = context;
        this.f18734a = i7;
        this.f18735b = i6;
        this.f18736c = i9;
        this.f18737d = charSequence;
    }

    private void c() {
        Drawable drawable = this.f18744k;
        if (drawable != null) {
            if (this.f18751r || this.f18752s) {
                Drawable drawableR = n4.a.r(drawable);
                this.f18744k = drawableR;
                Drawable drawableMutate = drawableR.mutate();
                this.f18744k = drawableMutate;
                if (this.f18751r) {
                    n4.a.o(drawableMutate, this.f18749p);
                }
                if (this.f18752s) {
                    n4.a.p(this.f18744k, this.f18750q);
                }
            }
        }
    }

    @Override // p4.b
    public androidx.core.view.b a() {
        return null;
    }

    @Override // p4.b
    public p4.b b(androidx.core.view.b bVar) {
        throw new UnsupportedOperationException();
    }

    @Override // p4.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // p4.b, android.view.MenuItem
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public p4.b setActionView(int i6) {
        throw new UnsupportedOperationException();
    }

    @Override // p4.b, android.view.MenuItem
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public p4.b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // p4.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // p4.b, android.view.MenuItem
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public p4.b setShowAsActionFlags(int i6) {
        setShowAsAction(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // p4.b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // p4.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f18743j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f18742i;
    }

    @Override // p4.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f18747n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f18735b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f18744k;
    }

    @Override // p4.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f18749p;
    }

    @Override // p4.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f18750q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f18739f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f18734a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p4.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f18741h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f18740g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f18736c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f18737d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f18738e;
        return charSequence != null ? charSequence : this.f18737d;
    }

    @Override // p4.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f18748o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // p4.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f18753t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f18753t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f18753t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f18753t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c6) {
        this.f18742i = Character.toLowerCase(c6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z5) {
        this.f18753t = (z5 ? 1 : 0) | (this.f18753t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z5) {
        this.f18753t = (z5 ? 2 : 0) | (this.f18753t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z5) {
        this.f18753t = (z5 ? 16 : 0) | (this.f18753t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f18744k = drawable;
        c();
        return this;
    }

    @Override // p4.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f18749p = colorStateList;
        this.f18751r = true;
        c();
        return this;
    }

    @Override // p4.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f18750q = mode;
        this.f18752s = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f18739f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c6) {
        this.f18740g = c6;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f18746m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c6, char c7) {
        this.f18740g = c6;
        this.f18742i = Character.toLowerCase(c7);
        return this;
    }

    @Override // p4.b, android.view.MenuItem
    public void setShowAsAction(int i6) {
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f18737d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f18738e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z5) {
        this.f18753t = (this.f18753t & 8) | (z5 ? 0 : 8);
        return this;
    }

    @Override // p4.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c6, int i6) {
        this.f18742i = Character.toLowerCase(c6);
        this.f18743j = KeyEvent.normalizeMetaState(i6);
        return this;
    }

    @Override // p4.b, android.view.MenuItem
    public p4.b setContentDescription(CharSequence charSequence) {
        this.f18747n = charSequence;
        return this;
    }

    @Override // p4.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c6, int i6) {
        this.f18740g = c6;
        this.f18741h = KeyEvent.normalizeMetaState(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i6) {
        this.f18737d = this.f18745l.getResources().getString(i6);
        return this;
    }

    @Override // p4.b, android.view.MenuItem
    public p4.b setTooltipText(CharSequence charSequence) {
        this.f18748o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i6) {
        this.f18744k = androidx.core.content.a.getDrawable(this.f18745l, i6);
        c();
        return this;
    }

    @Override // p4.b, android.view.MenuItem
    public MenuItem setShortcut(char c6, char c7, int i6, int i7) {
        this.f18740g = c6;
        this.f18741h = KeyEvent.normalizeMetaState(i6);
        this.f18742i = Character.toLowerCase(c7);
        this.f18743j = KeyEvent.normalizeMetaState(i7);
        return this;
    }
}
