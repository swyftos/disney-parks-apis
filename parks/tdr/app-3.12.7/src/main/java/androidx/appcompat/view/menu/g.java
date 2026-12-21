package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p159m0.AbstractC4507b;
import p159m0.U;

/* JADX INFO: compiled from: MenuBuilder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class g implements p054e0.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final int[] f15734A = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f15735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f15736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f15737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f15738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f15739e;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ContextMenu.ContextMenuInfo f15747m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    CharSequence f15748n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Drawable f15749o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    View f15750p;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private i f15758x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f15760z;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f15746l = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f15751q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f15752r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f15753s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f15754t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f15755u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ArrayList<i> f15756v = new ArrayList<>();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private CopyOnWriteArrayList<WeakReference<m>> f15757w = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f15759y = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<i> f15740f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<i> f15741g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f15742h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList<i> f15743i = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList<i> f15744j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f15745k = true;

    /* JADX INFO: compiled from: MenuBuilder.java */
    public interface a {
        boolean a(g gVar, MenuItem menuItem);

        void b(g gVar);
    }

    /* JADX INFO: compiled from: MenuBuilder.java */
    public interface b {
        boolean d(i iVar);
    }

    public g(Context context) {
        this.f15735a = context;
        this.f15736b = context.getResources();
        b0(true);
    }

    private static int B(int i10) {
        int i11 = ((-65536) & i10) >> 16;
        if (i11 >= 0) {
            int[] iArr = f15734A;
            if (i11 < iArr.length) {
                return (i10 & 65535) | (iArr[i11] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    private void N(int i10, boolean z10) {
        if (i10 < 0 || i10 >= this.f15740f.size()) {
            return;
        }
        this.f15740f.remove(i10);
        if (z10) {
            K(true);
        }
    }

    private void W(int i10, CharSequence charSequence, int i11, Drawable drawable, View view) {
        Resources resourcesC = C();
        if (view != null) {
            this.f15750p = view;
            this.f15748n = null;
            this.f15749o = null;
        } else {
            if (i10 > 0) {
                this.f15748n = resourcesC.getText(i10);
            } else if (charSequence != null) {
                this.f15748n = charSequence;
            }
            if (i11 > 0) {
                this.f15749o = androidx.core.content.a.e(u(), i11);
            } else if (drawable != null) {
                this.f15749o = drawable;
            }
            this.f15750p = null;
        }
        K(false);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    private void b0(boolean z10) {
        boolean z11;
        if (z10) {
            z11 = this.f15736b.getConfiguration().keyboard != 1 && U.j(ViewConfiguration.get(this.f15735a), this.f15735a);
        }
        this.f15738d = z11;
    }

    private i g(int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        return new i(this, i10, i11, i12, i13, charSequence, i14);
    }

    private void i(boolean z10) {
        if (this.f15757w.isEmpty()) {
            return;
        }
        d0();
        for (WeakReference<m> weakReference : this.f15757w) {
            m mVar = weakReference.get();
            if (mVar == null) {
                this.f15757w.remove(weakReference);
            } else {
                mVar.g(z10);
            }
        }
        c0();
    }

    private boolean j(r rVar, m mVar) {
        if (this.f15757w.isEmpty()) {
            return false;
        }
        boolean zF = mVar != null ? mVar.f(rVar) : false;
        for (WeakReference<m> weakReference : this.f15757w) {
            m mVar2 = weakReference.get();
            if (mVar2 == null) {
                this.f15757w.remove(weakReference);
            } else if (!zF) {
                zF = mVar2.f(rVar);
            }
        }
        return zF;
    }

    private static int n(ArrayList<i> arrayList, int i10) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).f() <= i10) {
                return size + 1;
            }
        }
        return 0;
    }

    boolean A() {
        return this.f15754t;
    }

    Resources C() {
        return this.f15736b;
    }

    public ArrayList<i> E() {
        if (!this.f15742h) {
            return this.f15741g;
        }
        this.f15741g.clear();
        int size = this.f15740f.size();
        for (int i10 = 0; i10 < size; i10++) {
            i iVar = this.f15740f.get(i10);
            if (iVar.isVisible()) {
                this.f15741g.add(iVar);
            }
        }
        this.f15742h = false;
        this.f15745k = true;
        return this.f15741g;
    }

    public boolean F() {
        return this.f15759y;
    }

    boolean G() {
        return this.f15737c;
    }

    public boolean H() {
        return this.f15738d;
    }

    void I(i iVar) {
        this.f15745k = true;
        K(true);
    }

    void J(i iVar) {
        this.f15742h = true;
        K(true);
    }

    public void K(boolean z10) {
        if (this.f15751q) {
            this.f15752r = true;
            if (z10) {
                this.f15753s = true;
                return;
            }
            return;
        }
        if (z10) {
            this.f15742h = true;
            this.f15745k = true;
        }
        i(z10);
    }

    public boolean L(MenuItem menuItem, int i10) {
        return M(menuItem, null, i10);
    }

    public boolean M(MenuItem menuItem, m mVar, int i10) {
        i iVar = (i) menuItem;
        if (iVar == null || !iVar.isEnabled()) {
            return false;
        }
        boolean zK = iVar.k();
        AbstractC4507b abstractC4507bA = iVar.a();
        boolean z10 = abstractC4507bA != null && abstractC4507bA.a();
        if (iVar.j()) {
            boolean zExpandActionView = iVar.expandActionView() | zK;
            if (zExpandActionView) {
                e(true);
            }
            return zExpandActionView;
        }
        if (!iVar.hasSubMenu() && !z10) {
            if ((i10 & 1) == 0) {
                e(true);
            }
            return zK;
        }
        if ((i10 & 4) == 0) {
            e(false);
        }
        if (!iVar.hasSubMenu()) {
            iVar.x(new r(u(), this, iVar));
        }
        r rVar = (r) iVar.getSubMenu();
        if (z10) {
            abstractC4507bA.f(rVar);
        }
        boolean zJ = j(rVar, mVar) | zK;
        if (!zJ) {
            e(true);
        }
        return zJ;
    }

    public void O(m mVar) {
        for (WeakReference<m> weakReference : this.f15757w) {
            m mVar2 = weakReference.get();
            if (mVar2 == null || mVar2 == mVar) {
                this.f15757w.remove(weakReference);
            }
        }
    }

    public void P(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(t());
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((r) item.getSubMenu()).P(bundle);
            }
        }
        int i11 = bundle.getInt("android:menu:expandedactionview");
        if (i11 <= 0 || (menuItemFindItem = findItem(i11)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    public void Q(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((r) item.getSubMenu()).Q(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(t(), sparseArray);
        }
    }

    public void R(a aVar) {
        this.f15739e = aVar;
    }

    public g S(int i10) {
        this.f15746l = i10;
        return this;
    }

    void T(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f15740f.size();
        d0();
        for (int i10 = 0; i10 < size; i10++) {
            i iVar = this.f15740f.get(i10);
            if (iVar.getGroupId() == groupId && iVar.m() && iVar.isCheckable()) {
                iVar.s(iVar == menuItem);
            }
        }
        c0();
    }

    protected g U(int i10) {
        W(0, null, i10, null, null);
        return this;
    }

    protected g V(Drawable drawable) {
        W(0, null, 0, drawable, null);
        return this;
    }

    protected g X(int i10) {
        W(i10, null, 0, null, null);
        return this;
    }

    protected g Y(CharSequence charSequence) {
        W(0, charSequence, 0, null, null);
        return this;
    }

    protected g Z(View view) {
        W(0, null, 0, null, view);
        return this;
    }

    protected MenuItem a(int i10, int i11, int i12, CharSequence charSequence) {
        int iB = B(i12);
        i iVarG = g(i10, i11, i12, iB, charSequence, this.f15746l);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f15747m;
        if (contextMenuInfo != null) {
            iVarG.v(contextMenuInfo);
        }
        ArrayList<i> arrayList = this.f15740f;
        arrayList.add(n(arrayList, iB), iVarG);
        K(true);
        return iVarG;
    }

    public void a0(boolean z10) {
        this.f15760z = z10;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        int i14;
        PackageManager packageManager = this.f15735a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i13 & 1) == 0) {
            removeGroup(i10);
        }
        for (int i15 = 0; i15 < size; i15++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i15);
            int i16 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i16 < 0 ? intent : intentArr[i16]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i10, i11, i12, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i14 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i14] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public void b(m mVar) {
        c(mVar, this.f15735a);
    }

    public void c(m mVar, Context context) {
        this.f15757w.add(new WeakReference<>(mVar));
        mVar.j(context, this);
        this.f15745k = true;
    }

    public void c0() {
        this.f15751q = false;
        if (this.f15752r) {
            this.f15752r = false;
            K(this.f15753s);
        }
    }

    @Override // android.view.Menu
    public void clear() {
        i iVar = this.f15758x;
        if (iVar != null) {
            f(iVar);
        }
        this.f15740f.clear();
        K(true);
    }

    public void clearHeader() {
        this.f15749o = null;
        this.f15748n = null;
        this.f15750p = null;
        K(false);
    }

    @Override // android.view.Menu
    public void close() {
        e(true);
    }

    public void d() {
        a aVar = this.f15739e;
        if (aVar != null) {
            aVar.b(this);
        }
    }

    public void d0() {
        if (this.f15751q) {
            return;
        }
        this.f15751q = true;
        this.f15752r = false;
        this.f15753s = false;
    }

    public final void e(boolean z10) {
        if (this.f15755u) {
            return;
        }
        this.f15755u = true;
        for (WeakReference<m> weakReference : this.f15757w) {
            m mVar = weakReference.get();
            if (mVar == null) {
                this.f15757w.remove(weakReference);
            } else {
                mVar.b(this, z10);
            }
        }
        this.f15755u = false;
    }

    public boolean f(i iVar) {
        boolean zI = false;
        if (!this.f15757w.isEmpty() && this.f15758x == iVar) {
            d0();
            for (WeakReference<m> weakReference : this.f15757w) {
                m mVar = weakReference.get();
                if (mVar != null) {
                    zI = mVar.i(this, iVar);
                    if (zI) {
                        break;
                    }
                } else {
                    this.f15757w.remove(weakReference);
                }
            }
            c0();
            if (zI) {
                this.f15758x = null;
            }
        }
        return zI;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i10) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = this.f15740f.get(i11);
            if (iVar.getItemId() == i10) {
                return iVar;
            }
            if (iVar.hasSubMenu() && (menuItemFindItem = iVar.getSubMenu().findItem(i10)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i10) {
        return this.f15740f.get(i10);
    }

    boolean h(g gVar, MenuItem menuItem) {
        a aVar = this.f15739e;
        return aVar != null && aVar.a(gVar, menuItem);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f15760z) {
            return true;
        }
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f15740f.get(i10).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        return p(i10, keyEvent) != null;
    }

    public boolean k(i iVar) {
        boolean zD = false;
        if (this.f15757w.isEmpty()) {
            return false;
        }
        d0();
        for (WeakReference<m> weakReference : this.f15757w) {
            m mVar = weakReference.get();
            if (mVar != null) {
                zD = mVar.d(this, iVar);
                if (zD) {
                    break;
                }
            } else {
                this.f15757w.remove(weakReference);
            }
        }
        c0();
        if (zD) {
            this.f15758x = iVar;
        }
        return zD;
    }

    public int l(int i10) {
        return m(i10, 0);
    }

    public int m(int i10, int i11) {
        int size = size();
        if (i11 < 0) {
            i11 = 0;
        }
        while (i11 < size) {
            if (this.f15740f.get(i11).getGroupId() == i10) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    public int o(int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.f15740f.get(i11).getItemId() == i10) {
                return i11;
            }
        }
        return -1;
    }

    i p(int i10, KeyEvent keyEvent) {
        ArrayList<i> arrayList = this.f15756v;
        arrayList.clear();
        q(arrayList, i10, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean zG = G();
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = arrayList.get(i11);
            char alphabeticShortcut = zG ? iVar.getAlphabeticShortcut() : iVar.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (zG && alphabeticShortcut == '\b' && i10 == 67))) {
                return iVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i10, int i11) {
        return L(findItem(i10), i11);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        i iVarP = p(i10, keyEvent);
        boolean zL = iVarP != null ? L(iVarP, i11) : false;
        if ((i11 & 2) != 0) {
            e(true);
        }
        return zL;
    }

    void q(List<i> list, int i10, KeyEvent keyEvent) {
        boolean zG = G();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i10 == 67) {
            int size = this.f15740f.size();
            for (int i11 = 0; i11 < size; i11++) {
                i iVar = this.f15740f.get(i11);
                if (iVar.hasSubMenu()) {
                    ((g) iVar.getSubMenu()).q(list, i10, keyEvent);
                }
                char alphabeticShortcut = zG ? iVar.getAlphabeticShortcut() : iVar.getNumericShortcut();
                if ((modifiers & 69647) == ((zG ? iVar.getAlphabeticModifiers() : iVar.getNumericModifiers()) & 69647) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (zG && alphabeticShortcut == '\b' && i10 == 67)) && iVar.isEnabled()) {
                        list.add(iVar);
                    }
                }
            }
        }
    }

    public void r() {
        ArrayList<i> arrayListE = E();
        if (this.f15745k) {
            boolean zH = false;
            for (WeakReference<m> weakReference : this.f15757w) {
                m mVar = weakReference.get();
                if (mVar == null) {
                    this.f15757w.remove(weakReference);
                } else {
                    zH |= mVar.h();
                }
            }
            if (zH) {
                this.f15743i.clear();
                this.f15744j.clear();
                int size = arrayListE.size();
                for (int i10 = 0; i10 < size; i10++) {
                    i iVar = arrayListE.get(i10);
                    if (iVar.l()) {
                        this.f15743i.add(iVar);
                    } else {
                        this.f15744j.add(iVar);
                    }
                }
            } else {
                this.f15743i.clear();
                this.f15744j.clear();
                this.f15744j.addAll(E());
            }
            this.f15745k = false;
        }
    }

    @Override // android.view.Menu
    public void removeGroup(int i10) {
        int iL = l(i10);
        if (iL >= 0) {
            int size = this.f15740f.size() - iL;
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                if (i11 >= size || this.f15740f.get(iL).getGroupId() != i10) {
                    break;
                }
                N(iL, false);
                i11 = i12;
            }
            K(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i10) {
        N(o(i10), true);
    }

    public ArrayList<i> s() {
        r();
        return this.f15743i;
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i10, boolean z10, boolean z11) {
        int size = this.f15740f.size();
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = this.f15740f.get(i11);
            if (iVar.getGroupId() == i10) {
                iVar.t(z11);
                iVar.setCheckable(z10);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z10) {
        this.f15759y = z10;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i10, boolean z10) {
        int size = this.f15740f.size();
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = this.f15740f.get(i11);
            if (iVar.getGroupId() == i10) {
                iVar.setEnabled(z10);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i10, boolean z10) {
        int size = this.f15740f.size();
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = this.f15740f.get(i11);
            if (iVar.getGroupId() == i10 && iVar.y(z10)) {
                z11 = true;
            }
        }
        if (z11) {
            K(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.f15737c = z10;
        K(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f15740f.size();
    }

    protected String t() {
        return "android:menu:actionviewstates";
    }

    public Context u() {
        return this.f15735a;
    }

    public i v() {
        return this.f15758x;
    }

    public Drawable w() {
        return this.f15749o;
    }

    public CharSequence x() {
        return this.f15748n;
    }

    public View y() {
        return this.f15750p;
    }

    public ArrayList<i> z() {
        r();
        return this.f15744j;
    }

    @Override // android.view.Menu
    public MenuItem add(int i10) {
        return a(0, 0, 0, this.f15736b.getString(i10));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10) {
        return addSubMenu(0, 0, 0, this.f15736b.getString(i10));
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return a(i10, i11, i12, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        i iVar = (i) a(i10, i11, i12, charSequence);
        r rVar = new r(this.f15735a, this, iVar);
        iVar.x(rVar);
        return rVar;
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, int i13) {
        return a(i10, i11, i12, this.f15736b.getString(i13));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        return addSubMenu(i10, i11, i12, this.f15736b.getString(i13));
    }

    public g D() {
        return this;
    }
}
