package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.R$id;
import androidx.p013lifecycle.AbstractC2335h;
import androidx.p013lifecycle.InterfaceC2338k;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.view.C2242b;
import androidx.view.OnBackPressedDispatcher;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p159m0.InterfaceC4527w;
import p159m0.InterfaceC4530z;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class FragmentManager {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private static boolean f18620U = false;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    static boolean f18621V = true;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    Fragment f18622A;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private p027c.c<Intent> f18627F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private p027c.c<p027c.g> f18628G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private p027c.c<String[]> f18629H;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f18631J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f18632K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f18633L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f18634M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f18635N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private ArrayList<C2302a> f18636O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private ArrayList<Boolean> f18637P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private ArrayList<Fragment> f18638Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private K f18639R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private D0.b.c f18640S;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f18643b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<Fragment> f18646e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private OnBackPressedDispatcher f18648g;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private AbstractC2326z<?> f18665x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private AbstractC2323w f18666y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Fragment f18667z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<o> f18642a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final P f18644c = new P();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList<C2302a> f18645d = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final A f18647f = new A(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    C2302a f18649h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f18650i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final androidx.view.B f18651j = new b(false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f18652k = new AtomicInteger();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map<String, C2304c> f18653l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Map<String, Bundle> f18654m = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Map<String, m> f18655n = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ArrayList<n> f18656o = new ArrayList<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final B f18657p = new B(this);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final CopyOnWriteArrayList<L> f18658q = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p146l0.a<Configuration> f18659r = new p146l0.a() { // from class: androidx.fragment.app.C
        @Override // p146l0.a
        public final void accept(Object obj) {
            FragmentManager.f(this.f18573a, (Configuration) obj);
        }
    };

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p146l0.a<Integer> f18660s = new p146l0.a() { // from class: androidx.fragment.app.D
        @Override // p146l0.a
        public final void accept(Object obj) {
            FragmentManager.a(this.f18574a, (Integer) obj);
        }
    };

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final p146l0.a<androidx.core.app.f> f18661t = new p146l0.a() { // from class: androidx.fragment.app.E
        @Override // p146l0.a
        public final void accept(Object obj) {
            FragmentManager.e(this.f18575a, (androidx.core.app.f) obj);
        }
    };

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p146l0.a<androidx.core.app.r> f18662u = new p146l0.a() { // from class: androidx.fragment.app.F
        @Override // p146l0.a
        public final void accept(Object obj) {
            FragmentManager.d(this.f18576a, (androidx.core.app.r) obj);
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final InterfaceC4530z f18663v = new c();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f18664w = -1;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private C2325y f18623B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private C2325y f18624C = new d();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private a0 f18625D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private a0 f18626E = new e();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    ArrayDeque<l> f18630I = new ArrayDeque<>();

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private Runnable f18641T = new f();

    class a implements p027c.b<Map<String, Boolean>> {
        a() {
        }

        @Override // p027c.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Map<String, Boolean> map) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                iArr[i10] = ((Boolean) arrayList.get(i10)).booleanValue() ? 0 : -1;
            }
            l lVarPollFirst = FragmentManager.this.f18630I.pollFirst();
            if (lVarPollFirst == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            String str = lVarPollFirst.f18682a;
            int i11 = lVarPollFirst.f18683b;
            Fragment fragmentI = FragmentManager.this.f18644c.i(str);
            if (fragmentI != null) {
                fragmentI.onRequestPermissionsResult(i11, strArr, iArr);
                return;
            }
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    class b extends androidx.view.B {
        b(boolean z10) {
            super(z10);
        }

        @Override // androidx.view.B
        public void handleOnBackCancelled() {
            if (FragmentManager.P0(3)) {
                Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = " + FragmentManager.f18621V + " fragment manager " + FragmentManager.this);
            }
            if (FragmentManager.f18621V) {
                FragmentManager.this.s();
            }
        }

        @Override // androidx.view.B
        public void handleOnBackPressed() {
            if (FragmentManager.P0(3)) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = " + FragmentManager.f18621V + " fragment manager " + FragmentManager.this);
            }
            FragmentManager.this.L0();
        }

        @Override // androidx.view.B
        public void handleOnBackProgressed(C2242b c2242b) {
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = " + FragmentManager.f18621V + " fragment manager " + FragmentManager.this);
            }
            FragmentManager fragmentManager = FragmentManager.this;
            if (fragmentManager.f18649h != null) {
                Iterator<Z> it = fragmentManager.z(new ArrayList<>(Collections.singletonList(FragmentManager.this.f18649h)), 0, 1).iterator();
                while (it.hasNext()) {
                    it.next().A(c2242b);
                }
                Iterator<n> it2 = FragmentManager.this.f18656o.iterator();
                while (it2.hasNext()) {
                    it2.next().a(c2242b);
                }
            }
        }

        @Override // androidx.view.B
        public void handleOnBackStarted(C2242b c2242b) {
            if (FragmentManager.P0(3)) {
                Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = " + FragmentManager.f18621V + " fragment manager " + FragmentManager.this);
            }
            if (FragmentManager.f18621V) {
                FragmentManager.this.c0();
                FragmentManager.this.j1();
            }
        }
    }

    class c implements InterfaceC4530z {
        c() {
        }

        @Override // p159m0.InterfaceC4530z
        public void a(Menu menu) {
            FragmentManager.this.P(menu);
        }

        @Override // p159m0.InterfaceC4530z
        public void b(Menu menu) {
            FragmentManager.this.T(menu);
        }

        @Override // p159m0.InterfaceC4530z
        public boolean c(MenuItem menuItem) {
            return FragmentManager.this.O(menuItem);
        }

        @Override // p159m0.InterfaceC4530z
        public void d(Menu menu, MenuInflater menuInflater) {
            FragmentManager.this.H(menu, menuInflater);
        }
    }

    class d extends C2325y {
        d() {
        }

        @Override // androidx.fragment.app.C2325y
        public Fragment a(ClassLoader classLoader, String str) {
            return FragmentManager.this.C0().b(FragmentManager.this.C0().getContext(), str, null);
        }
    }

    class e implements a0 {
        e() {
        }

        @Override // androidx.fragment.app.a0
        public Z a(ViewGroup viewGroup) {
            return new C2307f(viewGroup);
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentManager.this.f0(true);
        }
    }

    class g implements L {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f18678a;

        g(Fragment fragment) {
            this.f18678a = fragment;
        }

        @Override // androidx.fragment.app.L
        public void a(FragmentManager fragmentManager, Fragment fragment) {
            this.f18678a.onAttachFragment(fragment);
        }
    }

    class h implements p027c.b<p027c.a> {
        h() {
        }

        @Override // p027c.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p027c.a aVar) {
            l lVarPollLast = FragmentManager.this.f18630I.pollLast();
            if (lVarPollLast == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = lVarPollLast.f18682a;
            int i10 = lVarPollLast.f18683b;
            Fragment fragmentI = FragmentManager.this.f18644c.i(str);
            if (fragmentI != null) {
                fragmentI.onActivityResult(i10, aVar.getResultCode(), aVar.getData());
                return;
            }
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
        }
    }

    class i implements p027c.b<p027c.a> {
        i() {
        }

        @Override // p027c.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p027c.a aVar) {
            l lVarPollFirst = FragmentManager.this.f18630I.pollFirst();
            if (lVarPollFirst == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = lVarPollFirst.f18682a;
            int i10 = lVarPollFirst.f18683b;
            Fragment fragmentI = FragmentManager.this.f18644c.i(str);
            if (fragmentI != null) {
                fragmentI.onActivityResult(i10, aVar.getResultCode(), aVar.getData());
                return;
            }
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
        }
    }

    static class j extends p040d.a<p027c.g, p027c.a> {
        j() {
        }

        @Override // p040d.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(Context context, p027c.g gVar) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent fillInIntent = gVar.getFillInIntent();
            if (fillInIntent != null && (bundleExtra = fillInIntent.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                fillInIntent.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (fillInIntent.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    gVar = new c.g.a(gVar.getIntentSender()).b(null).c(gVar.getFlagsValues(), gVar.getFlagsMask()).a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", gVar);
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // p040d.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public p027c.a c(int i10, Intent intent) {
            return new p027c.a(i10, intent);
        }
    }

    private static class m implements M {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AbstractC2335h f18684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final M f18685b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final InterfaceC2338k f18686c;

        m(AbstractC2335h abstractC2335h, M m10, InterfaceC2338k interfaceC2338k) {
            this.f18684a = abstractC2335h;
            this.f18685b = m10;
            this.f18686c = interfaceC2338k;
        }

        @Override // androidx.fragment.app.M
        public void a(String str, Bundle bundle) {
            this.f18685b.a(str, bundle);
        }

        public boolean b(AbstractC2335h.b bVar) {
            return this.f18684a.getState().b(bVar);
        }

        public void c() {
            this.f18684a.c(this.f18686c);
        }
    }

    interface o {
        boolean a(ArrayList<C2302a> arrayList, ArrayList<Boolean> arrayList2);
    }

    private class p implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f18687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f18688b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f18689c;

        p(String str, int i10, int i11) {
            this.f18687a = str;
            this.f18688b = i10;
            this.f18689c = i11;
        }

        @Override // androidx.fragment.app.FragmentManager.o
        public boolean a(ArrayList<C2302a> arrayList, ArrayList<Boolean> arrayList2) {
            Fragment fragment = FragmentManager.this.f18622A;
            if (fragment == null || this.f18688b >= 0 || this.f18687a != null || !fragment.getChildFragmentManager().e1()) {
                return FragmentManager.this.h1(arrayList, arrayList2, this.f18687a, this.f18688b, this.f18689c);
            }
            return false;
        }
    }

    class q implements o {
        q() {
        }

        @Override // androidx.fragment.app.FragmentManager.o
        public boolean a(ArrayList<C2302a> arrayList, ArrayList<Boolean> arrayList2) {
            boolean zI1 = FragmentManager.this.i1(arrayList, arrayList2);
            if (!FragmentManager.this.f18656o.isEmpty() && arrayList.size() > 0) {
                boolean zBooleanValue = arrayList2.get(arrayList.size() - 1).booleanValue();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator<C2302a> it = arrayList.iterator();
                while (it.hasNext()) {
                    linkedHashSet.addAll(FragmentManager.this.s0(it.next()));
                }
                for (n nVar : FragmentManager.this.f18656o) {
                    Iterator it2 = linkedHashSet.iterator();
                    while (it2.hasNext()) {
                        nVar.c((Fragment) it2.next(), zBooleanValue);
                    }
                }
            }
            return zI1;
        }
    }

    private class r implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f18692a;

        r(String str) {
            this.f18692a = str;
        }

        @Override // androidx.fragment.app.FragmentManager.o
        public boolean a(ArrayList<C2302a> arrayList, ArrayList<Boolean> arrayList2) {
            return FragmentManager.this.q1(arrayList, arrayList2, this.f18692a);
        }
    }

    private class s implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f18694a;

        s(String str) {
            this.f18694a = str;
        }

        @Override // androidx.fragment.app.FragmentManager.o
        public boolean a(ArrayList<C2302a> arrayList, ArrayList<Boolean> arrayList2) {
            return FragmentManager.this.v1(arrayList, arrayList2, this.f18694a);
        }
    }

    private void C1(Fragment fragment) {
        ViewGroup viewGroupY0 = y0(fragment);
        if (viewGroupY0 == null || fragment.getEnterAnim() + fragment.getExitAnim() + fragment.getPopEnterAnim() + fragment.getPopExitAnim() <= 0) {
            return;
        }
        if (viewGroupY0.getTag(R$id.visible_removing_fragment_view_tag) == null) {
            viewGroupY0.setTag(R$id.visible_removing_fragment_view_tag, fragment);
        }
        ((Fragment) viewGroupY0.getTag(R$id.visible_removing_fragment_view_tag)).setPopDirection(fragment.getPopDirection());
    }

    private void E1() {
        Iterator<O> it = this.f18644c.k().iterator();
        while (it.hasNext()) {
            b1(it.next());
        }
    }

    private void F1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new W("FragmentManager"));
        AbstractC2326z<?> abstractC2326z = this.f18665x;
        if (abstractC2326z != null) {
            try {
                abstractC2326z.i("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e10) {
                Log.e("FragmentManager", "Failed dumping state", e10);
                throw runtimeException;
            }
        }
        try {
            b0("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e11) {
            Log.e("FragmentManager", "Failed dumping state", e11);
            throw runtimeException;
        }
    }

    private void H1() {
        synchronized (this.f18642a) {
            try {
                if (!this.f18642a.isEmpty()) {
                    this.f18651j.setEnabled(true);
                    if (P0(3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                boolean z10 = v0() > 0 && U0(this.f18667z);
                if (P0(3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z10);
                }
                this.f18651j.setEnabled(z10);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static Fragment J0(View view) {
        Object tag = view.getTag(R$id.fragment_container_view_tag);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    public static boolean P0(int i10) {
        return f18620U || Log.isLoggable("FragmentManager", i10);
    }

    private void Q(Fragment fragment) {
        if (fragment == null || !fragment.equals(k0(fragment.mWho))) {
            return;
        }
        fragment.performPrimaryNavigationFragmentChanged();
    }

    private boolean Q0(Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.t();
    }

    private boolean R0() {
        Fragment fragment = this.f18667z;
        if (fragment == null) {
            return true;
        }
        return fragment.isAdded() && this.f18667z.getParentFragmentManager().R0();
    }

    private void X(int i10) {
        try {
            this.f18643b = true;
            this.f18644c.d(i10);
            Y0(i10, false);
            Iterator<Z> it = y().iterator();
            while (it.hasNext()) {
                it.next().q();
            }
            this.f18643b = false;
            f0(true);
        } catch (Throwable th) {
            this.f18643b = false;
            throw th;
        }
    }

    public static /* synthetic */ void a(FragmentManager fragmentManager, Integer num) {
        if (fragmentManager.R0() && num.intValue() == 80) {
            fragmentManager.K(false);
        }
    }

    private void a0() {
        if (this.f18635N) {
            this.f18635N = false;
            E1();
        }
    }

    public static /* synthetic */ void c(FragmentManager fragmentManager) {
        Iterator<n> it = fragmentManager.f18656o.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0() {
        Iterator<Z> it = y().iterator();
        while (it.hasNext()) {
            it.next().q();
        }
    }

    public static /* synthetic */ void d(FragmentManager fragmentManager, androidx.core.app.r rVar) {
        if (fragmentManager.R0()) {
            fragmentManager.S(rVar.getIsInPictureInPictureMode(), false);
        }
    }

    public static /* synthetic */ void e(FragmentManager fragmentManager, androidx.core.app.f fVar) {
        if (fragmentManager.R0()) {
            fragmentManager.L(fVar.getIsInMultiWindowMode(), false);
        }
    }

    private void e0(boolean z10) {
        if (this.f18643b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f18665x == null) {
            if (!this.f18634M) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f18665x.getHandler().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z10) {
            u();
        }
        if (this.f18636O == null) {
            this.f18636O = new ArrayList<>();
            this.f18637P = new ArrayList<>();
        }
    }

    public static /* synthetic */ void f(FragmentManager fragmentManager, Configuration configuration) {
        if (fragmentManager.R0()) {
            fragmentManager.E(configuration, false);
        }
    }

    private boolean g1(String str, int i10, int i11) {
        f0(false);
        e0(true);
        Fragment fragment = this.f18622A;
        if (fragment != null && i10 < 0 && str == null && fragment.getChildFragmentManager().e1()) {
            return true;
        }
        boolean zH1 = h1(this.f18636O, this.f18637P, str, i10, i11);
        if (zH1) {
            this.f18643b = true;
            try {
                m1(this.f18636O, this.f18637P);
                v();
            } catch (Throwable th) {
                v();
                throw th;
            }
        }
        H1();
        a0();
        this.f18644c.b();
        return zH1;
    }

    private static void h0(ArrayList<C2302a> arrayList, ArrayList<Boolean> arrayList2, int i10, int i11) {
        while (i10 < i11) {
            C2302a c2302a = arrayList.get(i10);
            if (arrayList2.get(i10).booleanValue()) {
                c2302a.v(-1);
                c2302a.B();
            } else {
                c2302a.v(1);
                c2302a.A();
            }
            i10++;
        }
    }

    private void i0(ArrayList<C2302a> arrayList, ArrayList<Boolean> arrayList2, int i10, int i11) {
        boolean z10 = arrayList.get(i10).f18758r;
        ArrayList<Fragment> arrayList3 = this.f18638Q;
        if (arrayList3 == null) {
            this.f18638Q = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.f18638Q.addAll(this.f18644c.o());
        Fragment fragmentG0 = G0();
        boolean z11 = false;
        for (int i12 = i10; i12 < i11; i12++) {
            C2302a c2302a = arrayList.get(i12);
            fragmentG0 = !arrayList2.get(i12).booleanValue() ? c2302a.C(this.f18638Q, fragmentG0) : c2302a.F(this.f18638Q, fragmentG0);
            z11 = z11 || c2302a.f18749i;
        }
        this.f18638Q.clear();
        if (!z10 && this.f18664w >= 1) {
            for (int i13 = i10; i13 < i11; i13++) {
                Iterator<Q.a> it = arrayList.get(i13).f18743c.iterator();
                while (it.hasNext()) {
                    Fragment fragment = it.next().f18761b;
                    if (fragment != null && fragment.mFragmentManager != null) {
                        this.f18644c.r(A(fragment));
                    }
                }
            }
        }
        h0(arrayList, arrayList2, i10, i11);
        boolean zBooleanValue = arrayList2.get(i11 - 1).booleanValue();
        if (z11 && !this.f18656o.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<C2302a> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(s0(it2.next()));
            }
            if (this.f18649h == null) {
                for (n nVar : this.f18656o) {
                    Iterator it3 = linkedHashSet.iterator();
                    while (it3.hasNext()) {
                        nVar.c((Fragment) it3.next(), zBooleanValue);
                    }
                }
                for (n nVar2 : this.f18656o) {
                    Iterator it4 = linkedHashSet.iterator();
                    while (it4.hasNext()) {
                        nVar2.b((Fragment) it4.next(), zBooleanValue);
                    }
                }
            }
        }
        for (int i14 = i10; i14 < i11; i14++) {
            C2302a c2302a2 = arrayList.get(i14);
            if (zBooleanValue) {
                for (int size = c2302a2.f18743c.size() - 1; size >= 0; size--) {
                    Fragment fragment2 = c2302a2.f18743c.get(size).f18761b;
                    if (fragment2 != null) {
                        A(fragment2).m();
                    }
                }
            } else {
                Iterator<Q.a> it5 = c2302a2.f18743c.iterator();
                while (it5.hasNext()) {
                    Fragment fragment3 = it5.next().f18761b;
                    if (fragment3 != null) {
                        A(fragment3).m();
                    }
                }
            }
        }
        Y0(this.f18664w, true);
        for (Z z12 : z(arrayList, i10, i11)) {
            z12.D(zBooleanValue);
            z12.z();
            z12.n();
        }
        while (i10 < i11) {
            C2302a c2302a3 = arrayList.get(i10);
            if (arrayList2.get(i10).booleanValue() && c2302a3.f18843v >= 0) {
                c2302a3.f18843v = -1;
            }
            c2302a3.E();
            i10++;
        }
        if (z11) {
            o1();
        }
    }

    private int l0(String str, int i10, boolean z10) {
        if (this.f18645d.isEmpty()) {
            return -1;
        }
        if (str == null && i10 < 0) {
            if (z10) {
                return 0;
            }
            return this.f18645d.size() - 1;
        }
        int size = this.f18645d.size() - 1;
        while (size >= 0) {
            C2302a c2302a = this.f18645d.get(size);
            if ((str != null && str.equals(c2302a.D())) || (i10 >= 0 && i10 == c2302a.f18843v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z10) {
            if (size == this.f18645d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            C2302a c2302a2 = this.f18645d.get(size - 1);
            if ((str == null || !str.equals(c2302a2.D())) && (i10 < 0 || i10 != c2302a2.f18843v)) {
                break;
            }
            size--;
        }
        return size;
    }

    private void m1(ArrayList<C2302a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            if (!arrayList.get(i10).f18758r) {
                if (i11 != i10) {
                    i0(arrayList, arrayList2, i11, i10);
                }
                i11 = i10 + 1;
                if (arrayList2.get(i10).booleanValue()) {
                    while (i11 < size && arrayList2.get(i11).booleanValue() && !arrayList.get(i11).f18758r) {
                        i11++;
                    }
                }
                i0(arrayList, arrayList2, i10, i11);
                i10 = i11 - 1;
            }
            i10++;
        }
        if (i11 != size) {
            i0(arrayList, arrayList2, i11, size);
        }
    }

    private void o1() {
        for (int i10 = 0; i10 < this.f18656o.size(); i10++) {
            this.f18656o.get(i10).e();
        }
    }

    public static FragmentManager p0(View view) {
        ActivityC2321u activityC2321u;
        Fragment fragmentQ0 = q0(view);
        if (fragmentQ0 != null) {
            if (fragmentQ0.isAdded()) {
                return fragmentQ0.getChildFragmentManager();
            }
            throw new IllegalStateException("The Fragment " + fragmentQ0 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                activityC2321u = null;
                break;
            }
            if (context instanceof ActivityC2321u) {
                activityC2321u = (ActivityC2321u) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (activityC2321u != null) {
            return activityC2321u.getSupportFragmentManager();
        }
        throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
    }

    static Fragment q0(View view) {
        while (view != null) {
            Fragment fragmentJ0 = J0(view);
            if (fragmentJ0 != null) {
                return fragmentJ0;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    private void r0() {
        Iterator<Z> it = y().iterator();
        while (it.hasNext()) {
            it.next().r();
        }
    }

    static int s1(int i10) {
        if (i10 == 4097) {
            return 8194;
        }
        if (i10 == 8194) {
            return 4097;
        }
        if (i10 == 8197) {
            return 4100;
        }
        if (i10 != 4099) {
            return i10 != 4100 ? 0 : 8197;
        }
        return 4099;
    }

    private boolean t0(ArrayList<C2302a> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this.f18642a) {
            if (this.f18642a.isEmpty()) {
                return false;
            }
            try {
                int size = this.f18642a.size();
                boolean zA = false;
                for (int i10 = 0; i10 < size; i10++) {
                    zA |= this.f18642a.get(i10).a(arrayList, arrayList2);
                }
                this.f18642a.clear();
                this.f18665x.getHandler().removeCallbacks(this.f18641T);
                return zA;
            } catch (Throwable th) {
                this.f18642a.clear();
                this.f18665x.getHandler().removeCallbacks(this.f18641T);
                throw th;
            }
        }
    }

    private void u() {
        if (W0()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    private void v() {
        this.f18643b = false;
        this.f18637P.clear();
        this.f18636O.clear();
    }

    private void w() {
        boolean zF;
        AbstractC2326z<?> abstractC2326z = this.f18665x;
        if (abstractC2326z instanceof androidx.p013lifecycle.N) {
            zF = this.f18644c.p().F();
        } else {
            zF = abstractC2326z.getContext() instanceof Activity ? !((Activity) this.f18665x.getContext()).isChangingConfigurations() : true;
        }
        if (zF) {
            Iterator<C2304c> it = this.f18653l.values().iterator();
            while (it.hasNext()) {
                Iterator<String> it2 = it.next().f18859a.iterator();
                while (it2.hasNext()) {
                    this.f18644c.p().y(it2.next(), false);
                }
            }
        }
    }

    private K w0(Fragment fragment) {
        return this.f18639R.B(fragment);
    }

    private Set<Z> y() {
        HashSet hashSet = new HashSet();
        Iterator<O> it = this.f18644c.k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = it.next().k().mContainer;
            if (viewGroup != null) {
                hashSet.add(Z.v(viewGroup, H0()));
            }
        }
        return hashSet;
    }

    private ViewGroup y0(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId > 0 && this.f18666y.d()) {
            View viewC = this.f18666y.c(fragment.mContainerId);
            if (viewC instanceof ViewGroup) {
                return (ViewGroup) viewC;
            }
        }
        return null;
    }

    O A(Fragment fragment) {
        O oN = this.f18644c.n(fragment.mWho);
        if (oN != null) {
            return oN;
        }
        O o10 = new O(this.f18657p, this.f18644c, fragment);
        o10.o(this.f18665x.getContext().getClassLoader());
        o10.s(this.f18664w);
        return o10;
    }

    P A0() {
        return this.f18644c;
    }

    void A1(Fragment fragment, AbstractC2335h.b bVar) {
        if (fragment.equals(k0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    void B(Fragment fragment) {
        if (P0(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (P0(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            this.f18644c.u(fragment);
            if (Q0(fragment)) {
                this.f18631J = true;
            }
            C1(fragment);
        }
    }

    public List<Fragment> B0() {
        return this.f18644c.o();
    }

    void B1(Fragment fragment) {
        if (fragment == null || (fragment.equals(k0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this))) {
            Fragment fragment2 = this.f18622A;
            this.f18622A = fragment;
            Q(fragment2);
            Q(this.f18622A);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    void C() {
        this.f18632K = false;
        this.f18633L = false;
        this.f18639R.H(false);
        X(4);
    }

    public AbstractC2326z<?> C0() {
        return this.f18665x;
    }

    void D() {
        this.f18632K = false;
        this.f18633L = false;
        this.f18639R.H(false);
        X(0);
    }

    LayoutInflater.Factory2 D0() {
        return this.f18647f;
    }

    void D1(Fragment fragment) {
        if (P0(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    void E(Configuration configuration, boolean z10) {
        if (z10 && (this.f18665x instanceof androidx.core.content.b)) {
            F1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.f18644c.o()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
                if (z10) {
                    fragment.mChildFragmentManager.E(configuration, true);
                }
            }
        }
    }

    B E0() {
        return this.f18657p;
    }

    boolean F(MenuItem menuItem) {
        if (this.f18664w < 1) {
            return false;
        }
        for (Fragment fragment : this.f18644c.o()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    Fragment F0() {
        return this.f18667z;
    }

    void G() {
        this.f18632K = false;
        this.f18633L = false;
        this.f18639R.H(false);
        X(1);
    }

    public Fragment G0() {
        return this.f18622A;
    }

    public void G1(k kVar) {
        this.f18657p.p(kVar);
    }

    boolean H(Menu menu, MenuInflater menuInflater) {
        if (this.f18664w < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z10 = false;
        for (Fragment fragment : this.f18644c.o()) {
            if (fragment != null && T0(fragment) && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z10 = true;
            }
        }
        if (this.f18646e != null) {
            for (int i10 = 0; i10 < this.f18646e.size(); i10++) {
                Fragment fragment2 = this.f18646e.get(i10);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f18646e = arrayList;
        return z10;
    }

    a0 H0() {
        a0 a0Var = this.f18625D;
        if (a0Var != null) {
            return a0Var;
        }
        Fragment fragment = this.f18667z;
        return fragment != null ? fragment.mFragmentManager.H0() : this.f18626E;
    }

    void I() {
        this.f18634M = true;
        f0(true);
        c0();
        w();
        X(-1);
        Object obj = this.f18665x;
        if (obj instanceof androidx.core.content.c) {
            ((androidx.core.content.c) obj).removeOnTrimMemoryListener(this.f18660s);
        }
        Object obj2 = this.f18665x;
        if (obj2 instanceof androidx.core.content.b) {
            ((androidx.core.content.b) obj2).removeOnConfigurationChangedListener(this.f18659r);
        }
        Object obj3 = this.f18665x;
        if (obj3 instanceof androidx.core.app.o) {
            ((androidx.core.app.o) obj3).removeOnMultiWindowModeChangedListener(this.f18661t);
        }
        Object obj4 = this.f18665x;
        if (obj4 instanceof androidx.core.app.p) {
            ((androidx.core.app.p) obj4).removeOnPictureInPictureModeChangedListener(this.f18662u);
        }
        Object obj5 = this.f18665x;
        if ((obj5 instanceof InterfaceC4527w) && this.f18667z == null) {
            ((InterfaceC4527w) obj5).removeMenuProvider(this.f18663v);
        }
        this.f18665x = null;
        this.f18666y = null;
        this.f18667z = null;
        if (this.f18648g != null) {
            this.f18651j.remove();
            this.f18648g = null;
        }
        p027c.c<Intent> cVar = this.f18627F;
        if (cVar != null) {
            cVar.c();
            this.f18628G.c();
            this.f18629H.c();
        }
    }

    public D0.b.c I0() {
        return this.f18640S;
    }

    void J() {
        X(1);
    }

    void K(boolean z10) {
        if (z10 && (this.f18665x instanceof androidx.core.content.c)) {
            F1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.f18644c.o()) {
            if (fragment != null) {
                fragment.performLowMemory();
                if (z10) {
                    fragment.mChildFragmentManager.K(true);
                }
            }
        }
    }

    androidx.p013lifecycle.M K0(Fragment fragment) {
        return this.f18639R.E(fragment);
    }

    void L(boolean z10, boolean z11) {
        if (z11 && (this.f18665x instanceof androidx.core.app.o)) {
            F1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.f18644c.o()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z10);
                if (z11) {
                    fragment.mChildFragmentManager.L(z10, true);
                }
            }
        }
    }

    void L0() {
        this.f18650i = true;
        f0(true);
        this.f18650i = false;
        if (!f18621V || this.f18649h == null) {
            if (this.f18651j.getIsEnabled()) {
                if (P0(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                e1();
                return;
            } else {
                if (P0(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                this.f18648g.l();
                return;
            }
        }
        if (!this.f18656o.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(s0(this.f18649h));
            for (n nVar : this.f18656o) {
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    nVar.b((Fragment) it.next(), true);
                }
            }
        }
        Iterator<Q.a> it2 = this.f18649h.f18743c.iterator();
        while (it2.hasNext()) {
            Fragment fragment = it2.next().f18761b;
            if (fragment != null) {
                fragment.mTransitioning = false;
            }
        }
        Iterator<Z> it3 = z(new ArrayList<>(Collections.singletonList(this.f18649h)), 0, 1).iterator();
        while (it3.hasNext()) {
            it3.next().f();
        }
        Iterator<Q.a> it4 = this.f18649h.f18743c.iterator();
        while (it4.hasNext()) {
            Fragment fragment2 = it4.next().f18761b;
            if (fragment2 != null && fragment2.mContainer == null) {
                A(fragment2).m();
            }
        }
        this.f18649h = null;
        H1();
        if (P0(3)) {
            Log.d("FragmentManager", "Op is being set to null");
            Log.d("FragmentManager", "OnBackPressedCallback enabled=" + this.f18651j.getIsEnabled() + " for  FragmentManager " + this);
        }
    }

    void M(Fragment fragment) {
        Iterator<L> it = this.f18658q.iterator();
        while (it.hasNext()) {
            it.next().a(this, fragment);
        }
    }

    void M0(Fragment fragment) {
        if (P0(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        C1(fragment);
    }

    void N() {
        for (Fragment fragment : this.f18644c.l()) {
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.N();
            }
        }
    }

    void N0(Fragment fragment) {
        if (fragment.mAdded && Q0(fragment)) {
            this.f18631J = true;
        }
    }

    boolean O(MenuItem menuItem) {
        if (this.f18664w < 1) {
            return false;
        }
        for (Fragment fragment : this.f18644c.o()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public boolean O0() {
        return this.f18634M;
    }

    void P(Menu menu) {
        if (this.f18664w < 1) {
            return;
        }
        for (Fragment fragment : this.f18644c.o()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    void R() {
        X(5);
    }

    void S(boolean z10, boolean z11) {
        if (z11 && (this.f18665x instanceof androidx.core.app.p)) {
            F1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.f18644c.o()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z10);
                if (z11) {
                    fragment.mChildFragmentManager.S(z10, true);
                }
            }
        }
    }

    boolean S0(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.isHidden();
    }

    boolean T(Menu menu) {
        boolean z10 = false;
        if (this.f18664w < 1) {
            return false;
        }
        for (Fragment fragment : this.f18644c.o()) {
            if (fragment != null && T0(fragment) && fragment.performPrepareOptionsMenu(menu)) {
                z10 = true;
            }
        }
        return z10;
    }

    boolean T0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.isMenuVisible();
    }

    void U() {
        H1();
        Q(this.f18622A);
    }

    boolean U0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.mFragmentManager;
        return fragment.equals(fragmentManager.G0()) && U0(fragmentManager.f18667z);
    }

    void V() {
        this.f18632K = false;
        this.f18633L = false;
        this.f18639R.H(false);
        X(7);
    }

    boolean V0(int i10) {
        return this.f18664w >= i10;
    }

    void W() {
        this.f18632K = false;
        this.f18633L = false;
        this.f18639R.H(false);
        X(5);
    }

    public boolean W0() {
        return this.f18632K || this.f18633L;
    }

    void X0(Fragment fragment, Intent intent, int i10, Bundle bundle) {
        if (this.f18627F == null) {
            this.f18665x.l(fragment, intent, i10, bundle);
            return;
        }
        this.f18630I.addLast(new l(fragment.mWho, i10));
        if (bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.f18627F.a(intent);
    }

    void Y() {
        this.f18633L = true;
        this.f18639R.H(true);
        X(4);
    }

    void Y0(int i10, boolean z10) {
        AbstractC2326z<?> abstractC2326z;
        if (this.f18665x == null && i10 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z10 || i10 != this.f18664w) {
            this.f18664w = i10;
            this.f18644c.t();
            E1();
            if (this.f18631J && (abstractC2326z = this.f18665x) != null && this.f18664w == 7) {
                abstractC2326z.m();
                this.f18631J = false;
            }
        }
    }

    void Z() {
        X(2);
    }

    void Z0() {
        if (this.f18665x == null) {
            return;
        }
        this.f18632K = false;
        this.f18633L = false;
        this.f18639R.H(false);
        for (Fragment fragment : this.f18644c.o()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    public final void a1(FragmentContainerView fragmentContainerView) {
        View view;
        for (O o10 : this.f18644c.k()) {
            Fragment fragmentK = o10.k();
            if (fragmentK.mContainerId == fragmentContainerView.getId() && (view = fragmentK.mView) != null && view.getParent() == null) {
                fragmentK.mContainer = fragmentContainerView;
                o10.b();
                o10.m();
            }
        }
    }

    public void b0(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String str2 = str + "    ";
        this.f18644c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList<Fragment> arrayList = this.f18646e;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i10 = 0; i10 < size; i10++) {
                Fragment fragment = this.f18646e.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        int size2 = this.f18645d.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i11 = 0; i11 < size2; i11++) {
                C2302a c2302a = this.f18645d.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(c2302a.toString());
                c2302a.y(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f18652k.get());
        synchronized (this.f18642a) {
            try {
                int size3 = this.f18642a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i12 = 0; i12 < size3; i12++) {
                        o oVar = this.f18642a.get(i12);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i12);
                        printWriter.print(": ");
                        printWriter.println(oVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f18665x);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f18666y);
        if (this.f18667z != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f18667z);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f18664w);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f18632K);
        printWriter.print(" mStopped=");
        printWriter.print(this.f18633L);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f18634M);
        if (this.f18631J) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f18631J);
        }
    }

    void b1(O o10) {
        Fragment fragmentK = o10.k();
        if (fragmentK.mDeferStart) {
            if (this.f18643b) {
                this.f18635N = true;
            } else {
                fragmentK.mDeferStart = false;
                o10.m();
            }
        }
    }

    void c1(int i10, int i11, boolean z10) {
        if (i10 >= 0) {
            d0(new p(null, i10, i11), z10);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    void d0(o oVar, boolean z10) {
        if (!z10) {
            if (this.f18665x == null) {
                if (!this.f18634M) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            u();
        }
        synchronized (this.f18642a) {
            try {
                if (this.f18665x == null) {
                    if (!z10) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f18642a.add(oVar);
                    w1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d1(String str, int i10) {
        d0(new p(str, -1, i10), false);
    }

    public boolean e1() {
        return g1(null, -1, 0);
    }

    boolean f0(boolean z10) {
        C2302a c2302a;
        e0(z10);
        boolean z11 = false;
        if (!this.f18650i && (c2302a = this.f18649h) != null) {
            c2302a.f18842u = false;
            c2302a.w();
            if (P0(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.f18649h + " as part of execPendingActions for actions " + this.f18642a);
            }
            this.f18649h.x(false, false);
            this.f18642a.add(0, this.f18649h);
            Iterator<Q.a> it = this.f18649h.f18743c.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().f18761b;
                if (fragment != null) {
                    fragment.mTransitioning = false;
                }
            }
            this.f18649h = null;
        }
        while (t0(this.f18636O, this.f18637P)) {
            z11 = true;
            this.f18643b = true;
            try {
                m1(this.f18636O, this.f18637P);
                v();
            } catch (Throwable th) {
                v();
                throw th;
            }
        }
        H1();
        a0();
        this.f18644c.b();
        return z11;
    }

    public boolean f1(int i10, int i11) {
        if (i10 >= 0) {
            return g1(null, i10, i11);
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    void g0(o oVar, boolean z10) {
        if (z10 && (this.f18665x == null || this.f18634M)) {
            return;
        }
        e0(z10);
        C2302a c2302a = this.f18649h;
        boolean z11 = false;
        if (c2302a != null) {
            c2302a.f18842u = false;
            c2302a.w();
            if (P0(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.f18649h + " as part of execSingleAction for action " + oVar);
            }
            this.f18649h.x(false, false);
            boolean zA = this.f18649h.a(this.f18636O, this.f18637P);
            Iterator<Q.a> it = this.f18649h.f18743c.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().f18761b;
                if (fragment != null) {
                    fragment.mTransitioning = false;
                }
            }
            this.f18649h = null;
            z11 = zA;
        }
        boolean zA2 = oVar.a(this.f18636O, this.f18637P);
        if (z11 || zA2) {
            this.f18643b = true;
            try {
                m1(this.f18636O, this.f18637P);
                v();
            } catch (Throwable th) {
                v();
                throw th;
            }
        }
        H1();
        a0();
        this.f18644c.b();
    }

    boolean h1(ArrayList<C2302a> arrayList, ArrayList<Boolean> arrayList2, String str, int i10, int i11) {
        int iL0 = l0(str, i10, (i11 & 1) != 0);
        if (iL0 < 0) {
            return false;
        }
        for (int size = this.f18645d.size() - 1; size >= iL0; size--) {
            arrayList.add(this.f18645d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    boolean i1(ArrayList<C2302a> arrayList, ArrayList<Boolean> arrayList2) {
        if (P0(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + this.f18642a);
        }
        if (this.f18645d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            return false;
        }
        ArrayList<C2302a> arrayList3 = this.f18645d;
        C2302a c2302a = arrayList3.get(arrayList3.size() - 1);
        this.f18649h = c2302a;
        Iterator<Q.a> it = c2302a.f18743c.iterator();
        while (it.hasNext()) {
            Fragment fragment = it.next().f18761b;
            if (fragment != null) {
                fragment.mTransitioning = true;
            }
        }
        return h1(arrayList, arrayList2, null, -1, 0);
    }

    public boolean j0() {
        boolean zF0 = f0(true);
        r0();
        return zF0;
    }

    void j1() {
        d0(new q(), false);
    }

    void k(C2302a c2302a) {
        this.f18645d.add(c2302a);
    }

    Fragment k0(String str) {
        return this.f18644c.f(str);
    }

    public void k1(k kVar, boolean z10) {
        this.f18657p.o(kVar, z10);
    }

    O l(Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            D0.b.f(fragment, str);
        }
        if (P0(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        O oA = A(fragment);
        fragment.mFragmentManager = this;
        this.f18644c.r(oA);
        if (!fragment.mDetached) {
            this.f18644c.a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (Q0(fragment)) {
                this.f18631J = true;
            }
        }
        return oA;
    }

    void l1(Fragment fragment) {
        if (P0(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean zIsInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && zIsInBackStack) {
            return;
        }
        this.f18644c.u(fragment);
        if (Q0(fragment)) {
            this.f18631J = true;
        }
        fragment.mRemoving = true;
        C1(fragment);
    }

    public void m(L l10) {
        this.f18658q.add(l10);
    }

    public Fragment m0(int i10) {
        return this.f18644c.g(i10);
    }

    void n(Fragment fragment) {
        this.f18639R.w(fragment);
    }

    public Fragment n0(String str) {
        return this.f18644c.h(str);
    }

    void n1(Fragment fragment) {
        this.f18639R.G(fragment);
    }

    int o() {
        return this.f18652k.getAndIncrement();
    }

    Fragment o0(String str) {
        return this.f18644c.i(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void p(AbstractC2326z<?> abstractC2326z, AbstractC2323w abstractC2323w, Fragment fragment) {
        String str;
        InterfaceC2340m interfaceC2340m;
        if (this.f18665x != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f18665x = abstractC2326z;
        this.f18666y = abstractC2323w;
        this.f18667z = fragment;
        if (fragment != null) {
            m(new g(fragment));
        } else if (abstractC2326z instanceof L) {
            m((L) abstractC2326z);
        }
        if (this.f18667z != null) {
            H1();
        }
        if (abstractC2326z instanceof androidx.view.E) {
            androidx.view.E e10 = (androidx.view.E) abstractC2326z;
            OnBackPressedDispatcher onBackPressedDispatcher = e10.getOnBackPressedDispatcher();
            this.f18648g = onBackPressedDispatcher;
            if (fragment != null) {
                interfaceC2340m = e10;
                interfaceC2340m = fragment;
            }
            interfaceC2340m = e10;
            onBackPressedDispatcher.i(interfaceC2340m, this.f18651j);
        }
        if (fragment != null) {
            this.f18639R = fragment.mFragmentManager.w0(fragment);
        } else if (abstractC2326z instanceof androidx.p013lifecycle.N) {
            this.f18639R = K.C(((androidx.p013lifecycle.N) abstractC2326z).getViewModelStore());
        } else {
            this.f18639R = new K(false);
        }
        this.f18639R.H(W0());
        this.f18644c.A(this.f18639R);
        Object obj = this.f18665x;
        if ((obj instanceof R1.c) && fragment == null) {
            androidx.savedstate.a savedStateRegistry = ((R1.c) obj).getSavedStateRegistry();
            savedStateRegistry.h("android:support:fragments", new androidx.savedstate.a.c() { // from class: androidx.fragment.app.G
                @Override // androidx.savedstate.a.c
                public final Bundle a() {
                    return this.f18696a.t1();
                }
            });
            Bundle bundleB = savedStateRegistry.b("android:support:fragments");
            if (bundleB != null) {
                r1(bundleB);
            }
        }
        Object obj2 = this.f18665x;
        if (obj2 instanceof p027c.f) {
            p027c.e activityResultRegistry = ((p027c.f) obj2).getActivityResultRegistry();
            if (fragment != null) {
                str = fragment.mWho + ":";
            } else {
                str = "";
            }
            String str2 = "FragmentManager:" + str;
            this.f18627F = activityResultRegistry.m(str2 + "StartActivityForResult", new p040d.d(), new h());
            this.f18628G = activityResultRegistry.m(str2 + "StartIntentSenderForResult", new j(), new i());
            this.f18629H = activityResultRegistry.m(str2 + "RequestPermissions", new p040d.b(), new a());
        }
        Object obj3 = this.f18665x;
        if (obj3 instanceof androidx.core.content.b) {
            ((androidx.core.content.b) obj3).addOnConfigurationChangedListener(this.f18659r);
        }
        Object obj4 = this.f18665x;
        if (obj4 instanceof androidx.core.content.c) {
            ((androidx.core.content.c) obj4).addOnTrimMemoryListener(this.f18660s);
        }
        Object obj5 = this.f18665x;
        if (obj5 instanceof androidx.core.app.o) {
            ((androidx.core.app.o) obj5).addOnMultiWindowModeChangedListener(this.f18661t);
        }
        Object obj6 = this.f18665x;
        if (obj6 instanceof androidx.core.app.p) {
            ((androidx.core.app.p) obj6).addOnPictureInPictureModeChangedListener(this.f18662u);
        }
        Object obj7 = this.f18665x;
        if ((obj7 instanceof InterfaceC4527w) && fragment == null) {
            ((InterfaceC4527w) obj7).addMenuProvider(this.f18663v);
        }
    }

    public void p1(String str) {
        d0(new r(str), false);
    }

    void q(Fragment fragment) {
        if (P0(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.f18644c.a(fragment);
            if (P0(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (Q0(fragment)) {
                this.f18631J = true;
            }
        }
    }

    boolean q1(ArrayList<C2302a> arrayList, ArrayList<Boolean> arrayList2, String str) {
        C2304c c2304cRemove = this.f18653l.remove(str);
        if (c2304cRemove == null) {
            return false;
        }
        HashMap map = new HashMap();
        for (C2302a c2302a : arrayList) {
            if (c2302a.f18844w) {
                Iterator<Q.a> it = c2302a.f18743c.iterator();
                while (it.hasNext()) {
                    Fragment fragment = it.next().f18761b;
                    if (fragment != null) {
                        map.put(fragment.mWho, fragment);
                    }
                }
            }
        }
        Iterator<C2302a> it2 = c2304cRemove.a(this, map).iterator();
        while (true) {
            boolean z10 = false;
            while (it2.hasNext()) {
                if (it2.next().a(arrayList, arrayList2) || z10) {
                    z10 = true;
                }
            }
            return z10;
        }
    }

    public Q r() {
        return new C2302a(this);
    }

    void r1(Parcelable parcelable) {
        O o10;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f18665x.getContext().getClassLoader());
                this.f18654m.put(str.substring(7), bundle2);
            }
        }
        HashMap<String, Bundle> map = new HashMap<>();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f18665x.getContext().getClassLoader());
                map.put(str2.substring(9), bundle);
            }
        }
        this.f18644c.x(map);
        J j10 = (J) bundle3.getParcelable("state");
        if (j10 == null) {
            return;
        }
        this.f18644c.v();
        Iterator<String> it = j10.f18698a.iterator();
        while (it.hasNext()) {
            Bundle bundleB = this.f18644c.B(it.next(), null);
            if (bundleB != null) {
                Fragment fragmentA = this.f18639R.A(((N) bundleB.getParcelable("state")).f18715b);
                if (fragmentA != null) {
                    if (P0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragmentA);
                    }
                    o10 = new O(this.f18657p, this.f18644c, fragmentA, bundleB);
                } else {
                    o10 = new O(this.f18657p, this.f18644c, this.f18665x.getContext().getClassLoader(), z0(), bundleB);
                }
                Fragment fragmentK = o10.k();
                fragmentK.mSavedFragmentState = bundleB;
                fragmentK.mFragmentManager = this;
                if (P0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragmentK.mWho + "): " + fragmentK);
                }
                o10.o(this.f18665x.getContext().getClassLoader());
                this.f18644c.r(o10);
                o10.s(this.f18664w);
            }
        }
        for (Fragment fragment : this.f18639R.D()) {
            if (!this.f18644c.c(fragment.mWho)) {
                if (P0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + j10.f18698a);
                }
                this.f18639R.G(fragment);
                fragment.mFragmentManager = this;
                O o11 = new O(this.f18657p, this.f18644c, fragment);
                o11.s(1);
                o11.m();
                fragment.mRemoving = true;
                o11.m();
            }
        }
        this.f18644c.w(j10.f18699b);
        if (j10.f18700c != null) {
            this.f18645d = new ArrayList<>(j10.f18700c.length);
            int i10 = 0;
            while (true) {
                C2303b[] c2303bArr = j10.f18700c;
                if (i10 >= c2303bArr.length) {
                    break;
                }
                C2302a c2302aB = c2303bArr[i10].b(this);
                if (P0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i10 + " (index " + c2302aB.f18843v + "): " + c2302aB);
                    PrintWriter printWriter = new PrintWriter(new W("FragmentManager"));
                    c2302aB.z("  ", printWriter, false);
                    printWriter.close();
                }
                this.f18645d.add(c2302aB);
                i10++;
            }
        } else {
            this.f18645d = new ArrayList<>();
        }
        this.f18652k.set(j10.f18701d);
        String str3 = j10.f18702e;
        if (str3 != null) {
            Fragment fragmentK0 = k0(str3);
            this.f18622A = fragmentK0;
            Q(fragmentK0);
        }
        ArrayList<String> arrayList = j10.f18703f;
        if (arrayList != null) {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                this.f18653l.put(arrayList.get(i11), j10.f18704g.get(i11));
            }
        }
        this.f18630I = new ArrayDeque<>(j10.f18705h);
    }

    void s() {
        if (P0(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + this.f18649h);
        }
        C2302a c2302a = this.f18649h;
        if (c2302a != null) {
            c2302a.f18842u = false;
            c2302a.w();
            this.f18649h.r(true, new Runnable() { // from class: androidx.fragment.app.H
                @Override // java.lang.Runnable
                public final void run() {
                    FragmentManager.c(this.f18697a);
                }
            });
            this.f18649h.i();
            this.f18650i = true;
            j0();
            this.f18650i = false;
            this.f18649h = null;
        }
    }

    Set<Fragment> s0(C2302a c2302a) {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < c2302a.f18743c.size(); i10++) {
            Fragment fragment = c2302a.f18743c.get(i10).f18761b;
            if (fragment != null && c2302a.f18749i) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    boolean t() {
        boolean zQ0 = false;
        for (Fragment fragment : this.f18644c.l()) {
            if (fragment != null) {
                zQ0 = Q0(fragment);
            }
            if (zQ0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bundle t1() {
        C2303b[] c2303bArr;
        Bundle bundle = new Bundle();
        r0();
        c0();
        f0(true);
        this.f18632K = true;
        this.f18639R.H(true);
        ArrayList<String> arrayListY = this.f18644c.y();
        HashMap<String, Bundle> mapM = this.f18644c.m();
        if (!mapM.isEmpty()) {
            ArrayList<String> arrayListZ = this.f18644c.z();
            int size = this.f18645d.size();
            if (size > 0) {
                c2303bArr = new C2303b[size];
                for (int i10 = 0; i10 < size; i10++) {
                    c2303bArr[i10] = new C2303b(this.f18645d.get(i10));
                    if (P0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i10 + ": " + this.f18645d.get(i10));
                    }
                }
            } else {
                c2303bArr = null;
            }
            J j10 = new J();
            j10.f18698a = arrayListY;
            j10.f18699b = arrayListZ;
            j10.f18700c = c2303bArr;
            j10.f18701d = this.f18652k.get();
            Fragment fragment = this.f18622A;
            if (fragment != null) {
                j10.f18702e = fragment.mWho;
            }
            j10.f18703f.addAll(this.f18653l.keySet());
            j10.f18704g.addAll(this.f18653l.values());
            j10.f18705h = new ArrayList<>(this.f18630I);
            bundle.putParcelable("state", j10);
            for (String str : this.f18654m.keySet()) {
                bundle.putBundle("result_" + str, this.f18654m.get(str));
            }
            for (String str2 : mapM.keySet()) {
                bundle.putBundle("fragment_" + str2, mapM.get(str2));
            }
        } else if (P0(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        Fragment fragment = this.f18667z;
        if (fragment != null) {
            sb2.append(fragment.getClass().getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(this.f18667z)));
            sb2.append("}");
        } else {
            AbstractC2326z<?> abstractC2326z = this.f18665x;
            if (abstractC2326z != null) {
                sb2.append(abstractC2326z.getClass().getSimpleName());
                sb2.append("{");
                sb2.append(Integer.toHexString(System.identityHashCode(this.f18665x)));
                sb2.append("}");
            } else {
                sb2.append("null");
            }
        }
        sb2.append("}}");
        return sb2.toString();
    }

    List<Fragment> u0() {
        return this.f18644c.l();
    }

    public void u1(String str) {
        d0(new s(str), false);
    }

    public int v0() {
        return this.f18645d.size() + (this.f18649h != null ? 1 : 0);
    }

    boolean v1(ArrayList<C2302a> arrayList, ArrayList<Boolean> arrayList2, String str) {
        int i10;
        int iL0 = l0(str, -1, true);
        if (iL0 < 0) {
            return false;
        }
        for (int i11 = iL0; i11 < this.f18645d.size(); i11++) {
            C2302a c2302a = this.f18645d.get(i11);
            if (!c2302a.f18758r) {
                F1(new IllegalArgumentException("saveBackStack(\"" + str + "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found " + c2302a + " that did not use setReorderingAllowed(true)."));
            }
        }
        HashSet hashSet = new HashSet();
        for (int i12 = iL0; i12 < this.f18645d.size(); i12++) {
            C2302a c2302a2 = this.f18645d.get(i12);
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            for (Q.a aVar : c2302a2.f18743c) {
                Fragment fragment = aVar.f18761b;
                if (fragment != null) {
                    if (!aVar.f18762c || (i10 = aVar.f18760a) == 1 || i10 == 2 || i10 == 8) {
                        hashSet.add(fragment);
                        hashSet2.add(fragment);
                    }
                    int i13 = aVar.f18760a;
                    if (i13 == 1 || i13 == 2) {
                        hashSet3.add(fragment);
                    }
                }
            }
            hashSet2.removeAll(hashSet3);
            if (!hashSet2.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("saveBackStack(\"");
                sb2.append(str);
                sb2.append("\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment");
                sb2.append(hashSet2.size() == 1 ? " " + hashSet2.iterator().next() : "s " + hashSet2);
                sb2.append(" in ");
                sb2.append(c2302a2);
                sb2.append(" that were previously added to the FragmentManager through a separate FragmentTransaction.");
                F1(new IllegalArgumentException(sb2.toString()));
            }
        }
        ArrayDeque arrayDeque = new ArrayDeque(hashSet);
        while (!arrayDeque.isEmpty()) {
            Fragment fragment2 = (Fragment) arrayDeque.removeFirst();
            if (fragment2.mRetainInstance) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("saveBackStack(\"");
                sb3.append(str);
                sb3.append("\") must not contain retained fragments. Found ");
                sb3.append(hashSet.contains(fragment2) ? "direct reference to retained " : "retained child ");
                sb3.append("fragment ");
                sb3.append(fragment2);
                F1(new IllegalArgumentException(sb3.toString()));
            }
            for (Fragment fragment3 : fragment2.mChildFragmentManager.u0()) {
                if (fragment3 != null) {
                    arrayDeque.addLast(fragment3);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            arrayList3.add(((Fragment) it.next()).mWho);
        }
        ArrayList arrayList4 = new ArrayList(this.f18645d.size() - iL0);
        for (int i14 = iL0; i14 < this.f18645d.size(); i14++) {
            arrayList4.add(null);
        }
        C2304c c2304c = new C2304c(arrayList3, arrayList4);
        for (int size = this.f18645d.size() - 1; size >= iL0; size--) {
            C2302a c2302aRemove = this.f18645d.remove(size);
            C2302a c2302a3 = new C2302a(c2302aRemove);
            c2302a3.w();
            arrayList4.set(size - iL0, new C2303b(c2302a3));
            c2302aRemove.f18844w = true;
            arrayList.add(c2302aRemove);
            arrayList2.add(Boolean.TRUE);
        }
        this.f18653l.put(str, c2304c);
        return true;
    }

    void w1() {
        synchronized (this.f18642a) {
            try {
                if (this.f18642a.size() == 1) {
                    this.f18665x.getHandler().removeCallbacks(this.f18641T);
                    this.f18665x.getHandler().post(this.f18641T);
                    H1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void x(String str) {
        this.f18654m.remove(str);
        if (P0(2)) {
            Log.v("FragmentManager", "Clearing fragment result with key " + str);
        }
    }

    AbstractC2323w x0() {
        return this.f18666y;
    }

    void x1(Fragment fragment, boolean z10) {
        ViewGroup viewGroupY0 = y0(fragment);
        if (viewGroupY0 == null || !(viewGroupY0 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupY0).setDrawDisappearingViewsLast(!z10);
    }

    public final void y1(String str, Bundle bundle) {
        m mVar = this.f18655n.get(str);
        if (mVar == null || !mVar.b(AbstractC2335h.b.STARTED)) {
            this.f18654m.put(str, bundle);
        } else {
            mVar.a(str, bundle);
        }
        if (P0(2)) {
            Log.v("FragmentManager", "Setting fragment result with key " + str + " and result " + bundle);
        }
    }

    Set<Z> z(ArrayList<C2302a> arrayList, int i10, int i11) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i10 < i11) {
            Iterator<Q.a> it = arrayList.get(i10).f18743c.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().f18761b;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSet.add(Z.u(viewGroup, this));
                }
            }
            i10++;
        }
        return hashSet;
    }

    public C2325y z0() {
        C2325y c2325y = this.f18623B;
        if (c2325y != null) {
            return c2325y;
        }
        Fragment fragment = this.f18667z;
        return fragment != null ? fragment.mFragmentManager.z0() : this.f18624C;
    }

    public final void z1(final String str, InterfaceC2340m interfaceC2340m, final M m10) {
        final AbstractC2335h lifecycle = interfaceC2340m.getLifecycle();
        if (lifecycle.getState() == AbstractC2335h.b.DESTROYED) {
            return;
        }
        InterfaceC2338k interfaceC2338k = new InterfaceC2338k() { // from class: androidx.fragment.app.FragmentManager.6
            @Override // androidx.p013lifecycle.InterfaceC2338k
            public void h(InterfaceC2340m interfaceC2340m2, AbstractC2335h.a aVar) {
                Bundle bundle;
                if (aVar == AbstractC2335h.a.ON_START && (bundle = (Bundle) FragmentManager.this.f18654m.get(str)) != null) {
                    m10.a(str, bundle);
                    FragmentManager.this.x(str);
                }
                if (aVar == AbstractC2335h.a.ON_DESTROY) {
                    lifecycle.c(this);
                    FragmentManager.this.f18655n.remove(str);
                }
            }
        };
        m mVarPut = this.f18655n.put(str, new m(lifecycle, m10, interfaceC2338k));
        if (mVarPut != null) {
            mVarPut.c();
        }
        if (P0(2)) {
            Log.v("FragmentManager", "Setting FragmentResultListener with key " + str + " lifecycleOwner " + lifecycle + " and listener " + m10);
        }
        lifecycle.a(interfaceC2338k);
    }

    @SuppressLint({"BanParcelableUsage"})
    static class l implements Parcelable {
        public static final Parcelable.Creator<l> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f18682a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f18683b;

        class a implements Parcelable.Creator<l> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public l createFromParcel(Parcel parcel) {
                return new l(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public l[] newArray(int i10) {
                return new l[i10];
            }
        }

        l(String str, int i10) {
            this.f18682a = str;
            this.f18683b = i10;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f18682a);
            parcel.writeInt(this.f18683b);
        }

        l(Parcel parcel) {
            this.f18682a = parcel.readString();
            this.f18683b = parcel.readInt();
        }
    }

    public interface n {
        void e();

        default void d() {
        }

        default void a(C2242b c2242b) {
        }

        default void b(Fragment fragment, boolean z10) {
        }

        default void c(Fragment fragment, boolean z10) {
        }
    }

    public static abstract class k {
        public void d(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void e(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void f(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void i(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void k(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void l(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void n(FragmentManager fragmentManager, Fragment fragment) {
        }

        @Deprecated
        public void a(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void b(FragmentManager fragmentManager, Fragment fragment, Context context) {
        }

        public void c(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void g(FragmentManager fragmentManager, Fragment fragment, Context context) {
        }

        public void h(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void j(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void m(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) {
        }
    }
}
