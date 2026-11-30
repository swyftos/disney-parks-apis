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
import androidx.core.view.t0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class f implements l4.a {
    private static final int[] A = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f1344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f1347e;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ContextMenu.ContextMenuInfo f1355m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    CharSequence f1356n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Drawable f1357o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    View f1358p;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private h f1366x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f1368z;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1354l = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f1359q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f1360r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f1361s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f1362t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f1363u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ArrayList<h> f1364v = new ArrayList<>();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private CopyOnWriteArrayList<WeakReference<k>> f1365w = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f1367y = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<h> f1348f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<h> f1349g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1350h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList<h> f1351i = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList<h> f1352j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f1353k = true;

    public interface a {
        boolean a(f fVar, MenuItem menuItem);

        void b(f fVar);
    }

    public interface b {
        boolean b(h hVar);
    }

    public f(Context context) {
        this.f1343a = context;
        this.f1344b = context.getResources();
        c0(true);
    }

    private static int B(int i6) {
        int i7 = ((-65536) & i6) >> 16;
        if (i7 >= 0) {
            int[] iArr = A;
            if (i7 < iArr.length) {
                return (i6 & 65535) | (iArr[i7] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    private void O(int i6, boolean z6) {
        if (i6 < 0 || i6 >= this.f1348f.size()) {
            return;
        }
        this.f1348f.remove(i6);
        if (z6) {
            L(true);
        }
    }

    private void X(int i6, CharSequence charSequence, int i7, Drawable drawable, View view) {
        Resources resourcesC = C();
        if (view != null) {
            this.f1358p = view;
            this.f1356n = null;
            this.f1357o = null;
        } else {
            if (i6 > 0) {
                this.f1356n = resourcesC.getText(i6);
            } else if (charSequence != null) {
                this.f1356n = charSequence;
            }
            if (i7 > 0) {
                this.f1357o = androidx.core.content.a.getDrawable(u(), i7);
            } else if (drawable != null) {
                this.f1357o = drawable;
            }
            this.f1358p = null;
        }
        L(false);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    private void c0(boolean z6) {
        boolean z7;
        if (z6) {
            z7 = this.f1344b.getConfiguration().keyboard != 1 && t0.j(ViewConfiguration.get(this.f1343a), this.f1343a);
        }
        this.f1346d = z7;
    }

    private h g(int i6, int i7, int i8, int i9, CharSequence charSequence, int i10) {
        return new h(this, i6, i7, i8, i9, charSequence, i10);
    }

    private void i(boolean z6) {
        if (this.f1365w.isEmpty()) {
            return;
        }
        e0();
        for (WeakReference<k> weakReference : this.f1365w) {
            k kVar = weakReference.get();
            if (kVar == null) {
                this.f1365w.remove(weakReference);
            } else {
                kVar.d(z6);
            }
        }
        d0();
    }

    private boolean j(o oVar, k kVar) {
        if (this.f1365w.isEmpty()) {
            return false;
        }
        boolean zI = kVar != null ? kVar.i(oVar) : false;
        for (WeakReference<k> weakReference : this.f1365w) {
            k kVar2 = weakReference.get();
            if (kVar2 == null) {
                this.f1365w.remove(weakReference);
            } else if (!zI) {
                zI = kVar2.i(oVar);
            }
        }
        return zI;
    }

    private static int n(ArrayList<h> arrayList, int i6) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).f() <= i6) {
                return size + 1;
            }
        }
        return 0;
    }

    boolean A() {
        return this.f1362t;
    }

    Resources C() {
        return this.f1344b;
    }

    public f D() {
        return this;
    }

    public ArrayList<h> E() {
        if (!this.f1350h) {
            return this.f1349g;
        }
        this.f1349g.clear();
        int size = this.f1348f.size();
        for (int i6 = 0; i6 < size; i6++) {
            h hVar = this.f1348f.get(i6);
            if (hVar.isVisible()) {
                this.f1349g.add(hVar);
            }
        }
        this.f1350h = false;
        this.f1353k = true;
        return this.f1349g;
    }

    public boolean F() {
        return !this.f1359q;
    }

    public boolean G() {
        return this.f1367y;
    }

    boolean H() {
        return this.f1345c;
    }

    public boolean I() {
        return this.f1346d;
    }

    void J(h hVar) {
        this.f1353k = true;
        L(true);
    }

    void K(h hVar) {
        this.f1350h = true;
        L(true);
    }

    public void L(boolean z6) {
        if (this.f1359q) {
            this.f1360r = true;
            if (z6) {
                this.f1361s = true;
                return;
            }
            return;
        }
        if (z6) {
            this.f1350h = true;
            this.f1353k = true;
        }
        i(z6);
    }

    public boolean M(MenuItem menuItem, int i6) {
        return N(menuItem, null, i6);
    }

    public boolean N(MenuItem menuItem, k kVar, int i6) {
        h hVar = (h) menuItem;
        if (hVar == null || !hVar.isEnabled()) {
            return false;
        }
        boolean zK = hVar.k();
        androidx.core.view.b bVarA = hVar.a();
        boolean z6 = bVarA != null && bVarA.a();
        if (hVar.j()) {
            boolean zExpandActionView = hVar.expandActionView() | zK;
            if (zExpandActionView) {
                e(true);
            }
            return zExpandActionView;
        }
        if (!hVar.hasSubMenu() && !z6) {
            if ((i6 & 1) == 0) {
                e(true);
            }
            return zK;
        }
        if ((i6 & 4) == 0) {
            e(false);
        }
        if (!hVar.hasSubMenu()) {
            hVar.x(new o(u(), this, hVar));
        }
        o oVar = (o) hVar.getSubMenu();
        if (z6) {
            bVarA.f(oVar);
        }
        boolean zJ = j(oVar, kVar) | zK;
        if (!zJ) {
            e(true);
        }
        return zJ;
    }

    public void P(k kVar) {
        for (WeakReference<k> weakReference : this.f1365w) {
            k kVar2 = weakReference.get();
            if (kVar2 == null || kVar2 == kVar) {
                this.f1365w.remove(weakReference);
            }
        }
    }

    public void Q(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(t());
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            MenuItem item = getItem(i6);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((o) item.getSubMenu()).Q(bundle);
            }
        }
        int i7 = bundle.getInt("android:menu:expandedactionview");
        if (i7 <= 0 || (menuItemFindItem = findItem(i7)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    public void R(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i6 = 0; i6 < size; i6++) {
            MenuItem item = getItem(i6);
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
                ((o) item.getSubMenu()).R(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(t(), sparseArray);
        }
    }

    public void S(a aVar) {
        this.f1347e = aVar;
    }

    public f T(int i6) {
        this.f1354l = i6;
        return this;
    }

    void U(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f1348f.size();
        e0();
        for (int i6 = 0; i6 < size; i6++) {
            h hVar = this.f1348f.get(i6);
            if (hVar.getGroupId() == groupId && hVar.m() && hVar.isCheckable()) {
                hVar.s(hVar == menuItem);
            }
        }
        d0();
    }

    protected f V(int i6) {
        X(0, null, i6, null, null);
        return this;
    }

    protected f W(Drawable drawable) {
        X(0, null, 0, drawable, null);
        return this;
    }

    protected f Y(int i6) {
        X(i6, null, 0, null, null);
        return this;
    }

    protected f Z(CharSequence charSequence) {
        X(0, charSequence, 0, null, null);
        return this;
    }

    protected MenuItem a(int i6, int i7, int i8, CharSequence charSequence) {
        int iB = B(i8);
        h hVarG = g(i6, i7, i8, iB, charSequence, this.f1354l);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f1355m;
        if (contextMenuInfo != null) {
            hVarG.v(contextMenuInfo);
        }
        ArrayList<h> arrayList = this.f1348f;
        arrayList.add(n(arrayList, iB), hVarG);
        L(true);
        return hVarG;
    }

    protected f a0(View view) {
        X(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i6, int i7, int i8, ComponentName componentName, Intent[] intentArr, Intent intent, int i9, MenuItem[] menuItemArr) {
        int i10;
        PackageManager packageManager = this.f1343a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i9 & 1) == 0) {
            removeGroup(i6);
        }
        for (int i11 = 0; i11 < size; i11++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i11);
            int i12 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i12 < 0 ? intent : intentArr[i12]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i6, i7, i8, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i10 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i10] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public void b(k kVar) {
        c(kVar, this.f1343a);
    }

    public void b0(boolean z6) {
        this.f1368z = z6;
    }

    public void c(k kVar, Context context) {
        this.f1365w.add(new WeakReference<>(kVar));
        kVar.g(context, this);
        this.f1353k = true;
    }

    @Override // android.view.Menu
    public void clear() {
        h hVar = this.f1366x;
        if (hVar != null) {
            f(hVar);
        }
        this.f1348f.clear();
        L(true);
    }

    public void clearHeader() {
        this.f1357o = null;
        this.f1356n = null;
        this.f1358p = null;
        L(false);
    }

    @Override // android.view.Menu
    public void close() {
        e(true);
    }

    public void d() {
        a aVar = this.f1347e;
        if (aVar != null) {
            aVar.b(this);
        }
    }

    public void d0() {
        this.f1359q = false;
        if (this.f1360r) {
            this.f1360r = false;
            L(this.f1361s);
        }
    }

    public final void e(boolean z6) {
        if (this.f1363u) {
            return;
        }
        this.f1363u = true;
        for (WeakReference<k> weakReference : this.f1365w) {
            k kVar = weakReference.get();
            if (kVar == null) {
                this.f1365w.remove(weakReference);
            } else {
                kVar.b(this, z6);
            }
        }
        this.f1363u = false;
    }

    public void e0() {
        if (this.f1359q) {
            return;
        }
        this.f1359q = true;
        this.f1360r = false;
        this.f1361s = false;
    }

    public boolean f(h hVar) {
        boolean zF = false;
        if (!this.f1365w.isEmpty() && this.f1366x == hVar) {
            e0();
            for (WeakReference<k> weakReference : this.f1365w) {
                k kVar = weakReference.get();
                if (kVar != null) {
                    zF = kVar.f(this, hVar);
                    if (zF) {
                        break;
                    }
                } else {
                    this.f1365w.remove(weakReference);
                }
            }
            d0();
            if (zF) {
                this.f1366x = null;
            }
        }
        return zF;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i6) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            h hVar = this.f1348f.get(i7);
            if (hVar.getItemId() == i6) {
                return hVar;
            }
            if (hVar.hasSubMenu() && (menuItemFindItem = hVar.getSubMenu().findItem(i6)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i6) {
        return this.f1348f.get(i6);
    }

    boolean h(f fVar, MenuItem menuItem) {
        a aVar = this.f1347e;
        return aVar != null && aVar.a(fVar, menuItem);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f1368z) {
            return true;
        }
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            if (this.f1348f.get(i6).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i6, KeyEvent keyEvent) {
        return p(i6, keyEvent) != null;
    }

    public boolean k(h hVar) {
        boolean zC = false;
        if (this.f1365w.isEmpty()) {
            return false;
        }
        e0();
        for (WeakReference<k> weakReference : this.f1365w) {
            k kVar = weakReference.get();
            if (kVar != null) {
                zC = kVar.c(this, hVar);
                if (zC) {
                    break;
                }
            } else {
                this.f1365w.remove(weakReference);
            }
        }
        d0();
        if (zC) {
            this.f1366x = hVar;
        }
        return zC;
    }

    public int l(int i6) {
        return m(i6, 0);
    }

    public int m(int i6, int i7) {
        int size = size();
        if (i7 < 0) {
            i7 = 0;
        }
        while (i7 < size) {
            if (this.f1348f.get(i7).getGroupId() == i6) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    public int o(int i6) {
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            if (this.f1348f.get(i7).getItemId() == i6) {
                return i7;
            }
        }
        return -1;
    }

    h p(int i6, KeyEvent keyEvent) {
        ArrayList<h> arrayList = this.f1364v;
        arrayList.clear();
        q(arrayList, i6, keyEvent);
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
        boolean zH = H();
        for (int i7 = 0; i7 < size; i7++) {
            h hVar = arrayList.get(i7);
            char alphabeticShortcut = zH ? hVar.getAlphabeticShortcut() : hVar.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (zH && alphabeticShortcut == '\b' && i6 == 67))) {
                return hVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i6, int i7) {
        return M(findItem(i6), i7);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i6, KeyEvent keyEvent, int i7) {
        h hVarP = p(i6, keyEvent);
        boolean zM = hVarP != null ? M(hVarP, i7) : false;
        if ((i7 & 2) != 0) {
            e(true);
        }
        return zM;
    }

    void q(List<h> list, int i6, KeyEvent keyEvent) {
        boolean zH = H();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i6 == 67) {
            int size = this.f1348f.size();
            for (int i7 = 0; i7 < size; i7++) {
                h hVar = this.f1348f.get(i7);
                if (hVar.hasSubMenu()) {
                    ((f) hVar.getSubMenu()).q(list, i6, keyEvent);
                }
                char alphabeticShortcut = zH ? hVar.getAlphabeticShortcut() : hVar.getNumericShortcut();
                if ((modifiers & 69647) == ((zH ? hVar.getAlphabeticModifiers() : hVar.getNumericModifiers()) & 69647) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (zH && alphabeticShortcut == '\b' && i6 == 67)) && hVar.isEnabled()) {
                        list.add(hVar);
                    }
                }
            }
        }
    }

    public void r() {
        ArrayList<h> arrayListE = E();
        if (this.f1353k) {
            boolean zE = false;
            for (WeakReference<k> weakReference : this.f1365w) {
                k kVar = weakReference.get();
                if (kVar == null) {
                    this.f1365w.remove(weakReference);
                } else {
                    zE |= kVar.e();
                }
            }
            if (zE) {
                this.f1351i.clear();
                this.f1352j.clear();
                int size = arrayListE.size();
                for (int i6 = 0; i6 < size; i6++) {
                    h hVar = arrayListE.get(i6);
                    if (hVar.l()) {
                        this.f1351i.add(hVar);
                    } else {
                        this.f1352j.add(hVar);
                    }
                }
            } else {
                this.f1351i.clear();
                this.f1352j.clear();
                this.f1352j.addAll(E());
            }
            this.f1353k = false;
        }
    }

    @Override // android.view.Menu
    public void removeGroup(int i6) {
        int iL = l(i6);
        if (iL >= 0) {
            int size = this.f1348f.size() - iL;
            int i7 = 0;
            while (true) {
                int i8 = i7 + 1;
                if (i7 >= size || this.f1348f.get(iL).getGroupId() != i6) {
                    break;
                }
                O(iL, false);
                i7 = i8;
            }
            L(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i6) {
        O(o(i6), true);
    }

    public ArrayList<h> s() {
        r();
        return this.f1351i;
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i6, boolean z6, boolean z7) {
        int size = this.f1348f.size();
        for (int i7 = 0; i7 < size; i7++) {
            h hVar = this.f1348f.get(i7);
            if (hVar.getGroupId() == i6) {
                hVar.t(z7);
                hVar.setCheckable(z6);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z6) {
        this.f1367y = z6;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i6, boolean z6) {
        int size = this.f1348f.size();
        for (int i7 = 0; i7 < size; i7++) {
            h hVar = this.f1348f.get(i7);
            if (hVar.getGroupId() == i6) {
                hVar.setEnabled(z6);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i6, boolean z6) {
        int size = this.f1348f.size();
        boolean z7 = false;
        for (int i7 = 0; i7 < size; i7++) {
            h hVar = this.f1348f.get(i7);
            if (hVar.getGroupId() == i6 && hVar.y(z6)) {
                z7 = true;
            }
        }
        if (z7) {
            L(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z6) {
        this.f1345c = z6;
        L(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f1348f.size();
    }

    protected String t() {
        return "android:menu:actionviewstates";
    }

    public Context u() {
        return this.f1343a;
    }

    public h v() {
        return this.f1366x;
    }

    public Drawable w() {
        return this.f1357o;
    }

    public CharSequence x() {
        return this.f1356n;
    }

    public View y() {
        return this.f1358p;
    }

    public ArrayList<h> z() {
        r();
        return this.f1352j;
    }

    @Override // android.view.Menu
    public MenuItem add(int i6) {
        return a(0, 0, 0, this.f1344b.getString(i6));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i6) {
        return addSubMenu(0, 0, 0, this.f1344b.getString(i6));
    }

    @Override // android.view.Menu
    public MenuItem add(int i6, int i7, int i8, CharSequence charSequence) {
        return a(i6, i7, i8, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i6, int i7, int i8, CharSequence charSequence) {
        h hVar = (h) a(i6, i7, i8, charSequence);
        o oVar = new o(this.f1343a, this, hVar);
        hVar.x(oVar);
        return oVar;
    }

    @Override // android.view.Menu
    public MenuItem add(int i6, int i7, int i8, int i9) {
        return a(i6, i7, i8, this.f1344b.getString(i9));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i6, int i7, int i8, int i9) {
        return addSubMenu(i6, i7, i8, this.f1344b.getString(i9));
    }
}
