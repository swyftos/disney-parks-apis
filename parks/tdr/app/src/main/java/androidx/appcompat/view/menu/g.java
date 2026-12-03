package androidx.appcompat.view.menu;

import Ta.AbstractC1293b;
import Ta.U;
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

/* JADX INFO: compiled from: MenuBuilder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class g implements p027f0.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final int[] f6382A = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f6384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f6385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f6387e;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ContextMenu.ContextMenuInfo f6395m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    CharSequence f6396n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Drawable f6397o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    View f6398p;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private i f6406x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f6408z;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6394l = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f6399q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f6400r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f6401s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f6402t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f6403u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ArrayList<i> f6404v = new ArrayList<>();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private CopyOnWriteArrayList<WeakReference<m>> f6405w = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f6407y = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<i> f6388f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<i> f6389g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6390h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList<i> f6391i = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList<i> f6392j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f6393k = true;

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
        this.f6383a = context;
        this.f6384b = context.getResources();
        b0(true);
    }

    private static int B(int i5) {
        int i6 = ((-65536) & i5) >> 16;
        if (i6 >= 0) {
            int[] iArr = f6382A;
            if (i6 < iArr.length) {
                return (i5 & 65535) | (iArr[i6] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    private void N(int i5, boolean z4) {
        if (i5 < 0 || i5 >= this.f6388f.size()) {
            return;
        }
        this.f6388f.remove(i5);
        if (z4) {
            K(true);
        }
    }

    private void W(int i5, CharSequence charSequence, int i6, Drawable drawable, View view) {
        Resources resourcesC = C();
        if (view != null) {
            this.f6398p = view;
            this.f6396n = null;
            this.f6397o = null;
        } else {
            if (i5 > 0) {
                this.f6396n = resourcesC.getText(i5);
            } else if (charSequence != null) {
                this.f6396n = charSequence;
            }
            if (i6 > 0) {
                this.f6397o = androidx.core.content.a.e(u(), i6);
            } else if (drawable != null) {
                this.f6397o = drawable;
            }
            this.f6398p = null;
        }
        K(false);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    private void b0(boolean z4) {
        boolean z5;
        if (z4) {
            z5 = this.f6384b.getConfiguration().keyboard != 1 && U.j(ViewConfiguration.get(this.f6383a), this.f6383a);
        }
        this.f6386d = z5;
    }

    private i g(int i5, int i6, int i7, int i8, CharSequence charSequence, int i9) {
        return new i(this, i5, i6, i7, i8, charSequence, i9);
    }

    private void i(boolean z4) {
        if (this.f6405w.isEmpty()) {
            return;
        }
        d0();
        for (WeakReference<m> weakReference : this.f6405w) {
            m mVar = weakReference.get();
            if (mVar == null) {
                this.f6405w.remove(weakReference);
            } else {
                mVar.g(z4);
            }
        }
        c0();
    }

    private boolean j(r rVar, m mVar) {
        if (this.f6405w.isEmpty()) {
            return false;
        }
        boolean zF = mVar != null ? mVar.f(rVar) : false;
        for (WeakReference<m> weakReference : this.f6405w) {
            m mVar2 = weakReference.get();
            if (mVar2 == null) {
                this.f6405w.remove(weakReference);
            } else if (!zF) {
                zF = mVar2.f(rVar);
            }
        }
        return zF;
    }

    private static int n(ArrayList<i> arrayList, int i5) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).f() <= i5) {
                return size + 1;
            }
        }
        return 0;
    }

    boolean A() {
        return this.f6402t;
    }

    Resources C() {
        return this.f6384b;
    }

    public ArrayList<i> E() {
        if (!this.f6390h) {
            return this.f6389g;
        }
        this.f6389g.clear();
        int size = this.f6388f.size();
        for (int i5 = 0; i5 < size; i5++) {
            i iVar = this.f6388f.get(i5);
            if (iVar.isVisible()) {
                this.f6389g.add(iVar);
            }
        }
        this.f6390h = false;
        this.f6393k = true;
        return this.f6389g;
    }

    public boolean F() {
        return this.f6407y;
    }

    boolean G() {
        return this.f6385c;
    }

    public boolean H() {
        return this.f6386d;
    }

    void I(i iVar) {
        this.f6393k = true;
        K(true);
    }

    void J(i iVar) {
        this.f6390h = true;
        K(true);
    }

    public void K(boolean z4) {
        if (this.f6399q) {
            this.f6400r = true;
            if (z4) {
                this.f6401s = true;
                return;
            }
            return;
        }
        if (z4) {
            this.f6390h = true;
            this.f6393k = true;
        }
        i(z4);
    }

    public boolean L(MenuItem menuItem, int i5) {
        return M(menuItem, null, i5);
    }

    public boolean M(MenuItem menuItem, m mVar, int i5) {
        i iVar = (i) menuItem;
        if (iVar == null || !iVar.isEnabled()) {
            return false;
        }
        boolean zK = iVar.k();
        AbstractC1293b abstractC1293bB = iVar.b();
        boolean z4 = abstractC1293bB != null && abstractC1293bB.a();
        if (iVar.j()) {
            boolean zExpandActionView = iVar.expandActionView() | zK;
            if (zExpandActionView) {
                e(true);
            }
            return zExpandActionView;
        }
        if (!iVar.hasSubMenu() && !z4) {
            if ((i5 & 1) == 0) {
                e(true);
            }
            return zK;
        }
        if ((i5 & 4) == 0) {
            e(false);
        }
        if (!iVar.hasSubMenu()) {
            iVar.x(new r(u(), this, iVar));
        }
        r rVar = (r) iVar.getSubMenu();
        if (z4) {
            abstractC1293bB.f(rVar);
        }
        boolean zJ = j(rVar, mVar) | zK;
        if (!zJ) {
            e(true);
        }
        return zJ;
    }

    public void O(m mVar) {
        for (WeakReference<m> weakReference : this.f6405w) {
            m mVar2 = weakReference.get();
            if (mVar2 == null || mVar2 == mVar) {
                this.f6405w.remove(weakReference);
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
        for (int i5 = 0; i5 < size; i5++) {
            MenuItem item = getItem(i5);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((r) item.getSubMenu()).P(bundle);
            }
        }
        int i6 = bundle.getInt("android:menu:expandedactionview");
        if (i6 <= 0 || (menuItemFindItem = findItem(i6)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    public void Q(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i5 = 0; i5 < size; i5++) {
            MenuItem item = getItem(i5);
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
        this.f6387e = aVar;
    }

    public g S(int i5) {
        this.f6394l = i5;
        return this;
    }

    void T(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f6388f.size();
        d0();
        for (int i5 = 0; i5 < size; i5++) {
            i iVar = this.f6388f.get(i5);
            if (iVar.getGroupId() == groupId && iVar.m() && iVar.isCheckable()) {
                iVar.s(iVar == menuItem);
            }
        }
        c0();
    }

    protected g U(int i5) {
        W(0, null, i5, null, null);
        return this;
    }

    protected g V(Drawable drawable) {
        W(0, null, 0, drawable, null);
        return this;
    }

    protected g X(int i5) {
        W(i5, null, 0, null, null);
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

    protected MenuItem a(int i5, int i6, int i7, CharSequence charSequence) {
        int iB = B(i7);
        i iVarG = g(i5, i6, i7, iB, charSequence, this.f6394l);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f6395m;
        if (contextMenuInfo != null) {
            iVarG.v(contextMenuInfo);
        }
        ArrayList<i> arrayList = this.f6388f;
        arrayList.add(n(arrayList, iB), iVarG);
        K(true);
        return iVarG;
    }

    public void a0(boolean z4) {
        this.f6408z = z4;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i5, int i6, int i7, ComponentName componentName, Intent[] intentArr, Intent intent, int i8, MenuItem[] menuItemArr) {
        int i9;
        PackageManager packageManager = this.f6383a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i8 & 1) == 0) {
            removeGroup(i5);
        }
        for (int i10 = 0; i10 < size; i10++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i10);
            int i11 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i11 < 0 ? intent : intentArr[i11]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i5, i6, i7, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i9 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i9] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public void b(m mVar) {
        c(mVar, this.f6383a);
    }

    public void c(m mVar, Context context) {
        this.f6405w.add(new WeakReference<>(mVar));
        mVar.j(context, this);
        this.f6393k = true;
    }

    public void c0() {
        this.f6399q = false;
        if (this.f6400r) {
            this.f6400r = false;
            K(this.f6401s);
        }
    }

    @Override // android.view.Menu
    public void clear() {
        i iVar = this.f6406x;
        if (iVar != null) {
            f(iVar);
        }
        this.f6388f.clear();
        K(true);
    }

    public void clearHeader() {
        this.f6397o = null;
        this.f6396n = null;
        this.f6398p = null;
        K(false);
    }

    @Override // android.view.Menu
    public void close() {
        e(true);
    }

    public void d() {
        a aVar = this.f6387e;
        if (aVar != null) {
            aVar.b(this);
        }
    }

    public void d0() {
        if (this.f6399q) {
            return;
        }
        this.f6399q = true;
        this.f6400r = false;
        this.f6401s = false;
    }

    public final void e(boolean z4) {
        if (this.f6403u) {
            return;
        }
        this.f6403u = true;
        for (WeakReference<m> weakReference : this.f6405w) {
            m mVar = weakReference.get();
            if (mVar == null) {
                this.f6405w.remove(weakReference);
            } else {
                mVar.b(this, z4);
            }
        }
        this.f6403u = false;
    }

    public boolean f(i iVar) {
        boolean zI = false;
        if (!this.f6405w.isEmpty() && this.f6406x == iVar) {
            d0();
            for (WeakReference<m> weakReference : this.f6405w) {
                m mVar = weakReference.get();
                if (mVar != null) {
                    zI = mVar.i(this, iVar);
                    if (zI) {
                        break;
                    }
                } else {
                    this.f6405w.remove(weakReference);
                }
            }
            c0();
            if (zI) {
                this.f6406x = null;
            }
        }
        return zI;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i5) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            i iVar = this.f6388f.get(i6);
            if (iVar.getItemId() == i5) {
                return iVar;
            }
            if (iVar.hasSubMenu() && (menuItemFindItem = iVar.getSubMenu().findItem(i5)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i5) {
        return this.f6388f.get(i5);
    }

    boolean h(g gVar, MenuItem menuItem) {
        a aVar = this.f6387e;
        return aVar != null && aVar.a(gVar, menuItem);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f6408z) {
            return true;
        }
        int size = size();
        for (int i5 = 0; i5 < size; i5++) {
            if (this.f6388f.get(i5).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i5, KeyEvent keyEvent) {
        return p(i5, keyEvent) != null;
    }

    public boolean k(i iVar) {
        boolean zD = false;
        if (this.f6405w.isEmpty()) {
            return false;
        }
        d0();
        for (WeakReference<m> weakReference : this.f6405w) {
            m mVar = weakReference.get();
            if (mVar != null) {
                zD = mVar.d(this, iVar);
                if (zD) {
                    break;
                }
            } else {
                this.f6405w.remove(weakReference);
            }
        }
        c0();
        if (zD) {
            this.f6406x = iVar;
        }
        return zD;
    }

    public int l(int i5) {
        return m(i5, 0);
    }

    public int m(int i5, int i6) {
        int size = size();
        if (i6 < 0) {
            i6 = 0;
        }
        while (i6 < size) {
            if (this.f6388f.get(i6).getGroupId() == i5) {
                return i6;
            }
            i6++;
        }
        return -1;
    }

    public int o(int i5) {
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            if (this.f6388f.get(i6).getItemId() == i5) {
                return i6;
            }
        }
        return -1;
    }

    i p(int i5, KeyEvent keyEvent) {
        ArrayList<i> arrayList = this.f6404v;
        arrayList.clear();
        q(arrayList, i5, keyEvent);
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
        for (int i6 = 0; i6 < size; i6++) {
            i iVar = arrayList.get(i6);
            char alphabeticShortcut = zG ? iVar.getAlphabeticShortcut() : iVar.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (zG && alphabeticShortcut == '\b' && i5 == 67))) {
                return iVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i5, int i6) {
        return L(findItem(i5), i6);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i5, KeyEvent keyEvent, int i6) {
        i iVarP = p(i5, keyEvent);
        boolean zL = iVarP != null ? L(iVarP, i6) : false;
        if ((i6 & 2) != 0) {
            e(true);
        }
        return zL;
    }

    void q(List<i> list, int i5, KeyEvent keyEvent) {
        boolean zG = G();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i5 == 67) {
            int size = this.f6388f.size();
            for (int i6 = 0; i6 < size; i6++) {
                i iVar = this.f6388f.get(i6);
                if (iVar.hasSubMenu()) {
                    ((g) iVar.getSubMenu()).q(list, i5, keyEvent);
                }
                char alphabeticShortcut = zG ? iVar.getAlphabeticShortcut() : iVar.getNumericShortcut();
                if ((modifiers & 69647) == ((zG ? iVar.getAlphabeticModifiers() : iVar.getNumericModifiers()) & 69647) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (zG && alphabeticShortcut == '\b' && i5 == 67)) && iVar.isEnabled()) {
                        list.add(iVar);
                    }
                }
            }
        }
    }

    public void r() {
        ArrayList<i> arrayListE = E();
        if (this.f6393k) {
            boolean zH = false;
            for (WeakReference<m> weakReference : this.f6405w) {
                m mVar = weakReference.get();
                if (mVar == null) {
                    this.f6405w.remove(weakReference);
                } else {
                    zH |= mVar.h();
                }
            }
            if (zH) {
                this.f6391i.clear();
                this.f6392j.clear();
                int size = arrayListE.size();
                for (int i5 = 0; i5 < size; i5++) {
                    i iVar = arrayListE.get(i5);
                    if (iVar.l()) {
                        this.f6391i.add(iVar);
                    } else {
                        this.f6392j.add(iVar);
                    }
                }
            } else {
                this.f6391i.clear();
                this.f6392j.clear();
                this.f6392j.addAll(E());
            }
            this.f6393k = false;
        }
    }

    @Override // android.view.Menu
    public void removeGroup(int i5) {
        int iL = l(i5);
        if (iL >= 0) {
            int size = this.f6388f.size() - iL;
            int i6 = 0;
            while (true) {
                int i7 = i6 + 1;
                if (i6 >= size || this.f6388f.get(iL).getGroupId() != i5) {
                    break;
                }
                N(iL, false);
                i6 = i7;
            }
            K(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i5) {
        N(o(i5), true);
    }

    public ArrayList<i> s() {
        r();
        return this.f6391i;
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i5, boolean z4, boolean z5) {
        int size = this.f6388f.size();
        for (int i6 = 0; i6 < size; i6++) {
            i iVar = this.f6388f.get(i6);
            if (iVar.getGroupId() == i5) {
                iVar.t(z5);
                iVar.setCheckable(z4);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z4) {
        this.f6407y = z4;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i5, boolean z4) {
        int size = this.f6388f.size();
        for (int i6 = 0; i6 < size; i6++) {
            i iVar = this.f6388f.get(i6);
            if (iVar.getGroupId() == i5) {
                iVar.setEnabled(z4);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i5, boolean z4) {
        int size = this.f6388f.size();
        boolean z5 = false;
        for (int i6 = 0; i6 < size; i6++) {
            i iVar = this.f6388f.get(i6);
            if (iVar.getGroupId() == i5 && iVar.y(z4)) {
                z5 = true;
            }
        }
        if (z5) {
            K(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z4) {
        this.f6385c = z4;
        K(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f6388f.size();
    }

    protected String t() {
        return "android:menu:actionviewstates";
    }

    public Context u() {
        return this.f6383a;
    }

    public i v() {
        return this.f6406x;
    }

    public Drawable w() {
        return this.f6397o;
    }

    public CharSequence x() {
        return this.f6396n;
    }

    public View y() {
        return this.f6398p;
    }

    public ArrayList<i> z() {
        r();
        return this.f6392j;
    }

    @Override // android.view.Menu
    public MenuItem add(int i5) {
        return a(0, 0, 0, this.f6384b.getString(i5));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i5) {
        return addSubMenu(0, 0, 0, this.f6384b.getString(i5));
    }

    @Override // android.view.Menu
    public MenuItem add(int i5, int i6, int i7, CharSequence charSequence) {
        return a(i5, i6, i7, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i5, int i6, int i7, CharSequence charSequence) {
        i iVar = (i) a(i5, i6, i7, charSequence);
        r rVar = new r(this.f6383a, this, iVar);
        iVar.x(rVar);
        return rVar;
    }

    @Override // android.view.Menu
    public MenuItem add(int i5, int i6, int i7, int i8) {
        return a(i5, i6, i7, this.f6384b.getString(i8));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i5, int i6, int i7, int i8) {
        return addSubMenu(i5, i6, i7, this.f6384b.getString(i8));
    }

    public g D() {
        return this;
    }
}
