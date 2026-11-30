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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class a implements p4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f19389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f19391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharSequence f19392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f19393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Intent f19394f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private char f19395g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private char f19397i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Drawable f19399k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Context f19400l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f19401m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private CharSequence f19402n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f19403o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f19396h = NotificationCompat.FLAG_BUBBLE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f19398j = NotificationCompat.FLAG_BUBBLE;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ColorStateList f19404p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private PorterDuff.Mode f19405q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f19406r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f19407s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f19408t = 16;

    public a(Context context, int i6, int i7, int i8, int i9, CharSequence charSequence) {
        this.f19400l = context;
        this.f19389a = i7;
        this.f19390b = i6;
        this.f19391c = i9;
        this.f19392d = charSequence;
    }

    private void c() {
        Drawable drawable = this.f19399k;
        if (drawable != null) {
            if (this.f19406r || this.f19407s) {
                Drawable drawableR = n4.a.r(drawable);
                this.f19399k = drawableR;
                Drawable drawableMutate = drawableR.mutate();
                this.f19399k = drawableMutate;
                if (this.f19406r) {
                    n4.a.o(drawableMutate, this.f19404p);
                }
                if (this.f19407s) {
                    n4.a.p(this.f19399k, this.f19405q);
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
        return this.f19398j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f19397i;
    }

    @Override // p4.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f19402n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f19390b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f19399k;
    }

    @Override // p4.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f19404p;
    }

    @Override // p4.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f19405q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f19394f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f19389a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p4.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f19396h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f19395g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f19391c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f19392d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f19393e;
        return charSequence != null ? charSequence : this.f19392d;
    }

    @Override // p4.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f19403o;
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
        return (this.f19408t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f19408t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f19408t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f19408t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c6) {
        this.f19397i = Character.toLowerCase(c6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z5) {
        this.f19408t = (z5 ? 1 : 0) | (this.f19408t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z5) {
        this.f19408t = (z5 ? 2 : 0) | (this.f19408t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z5) {
        this.f19408t = (z5 ? 16 : 0) | (this.f19408t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f19399k = drawable;
        c();
        return this;
    }

    @Override // p4.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f19404p = colorStateList;
        this.f19406r = true;
        c();
        return this;
    }

    @Override // p4.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f19405q = mode;
        this.f19407s = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f19394f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c6) {
        this.f19395g = c6;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f19401m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c6, char c7) {
        this.f19395g = c6;
        this.f19397i = Character.toLowerCase(c7);
        return this;
    }

    @Override // p4.b, android.view.MenuItem
    public void setShowAsAction(int i6) {
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f19392d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f19393e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z5) {
        this.f19408t = (this.f19408t & 8) | (z5 ? 0 : 8);
        return this;
    }

    @Override // p4.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c6, int i6) {
        this.f19397i = Character.toLowerCase(c6);
        this.f19398j = KeyEvent.normalizeMetaState(i6);
        return this;
    }

    @Override // p4.b, android.view.MenuItem
    public p4.b setContentDescription(CharSequence charSequence) {
        this.f19402n = charSequence;
        return this;
    }

    @Override // p4.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c6, int i6) {
        this.f19395g = c6;
        this.f19396h = KeyEvent.normalizeMetaState(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i6) {
        this.f19392d = this.f19400l.getResources().getString(i6);
        return this;
    }

    @Override // p4.b, android.view.MenuItem
    public p4.b setTooltipText(CharSequence charSequence) {
        this.f19403o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i6) {
        this.f19399k = androidx.core.content.a.getDrawable(this.f19400l, i6);
        c();
        return this;
    }

    @Override // p4.b, android.view.MenuItem
    public MenuItem setShortcut(char c6, char c7, int i6, int i7) {
        this.f19395g = c6;
        this.f19396h = KeyEvent.normalizeMetaState(i6);
        this.f19397i = Character.toLowerCase(c7);
        this.f19398j = KeyEvent.normalizeMetaState(i7);
        return this;
    }
}
