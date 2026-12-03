package androidx.fragment.app;

import Ta.InterfaceC1313w;
import Ta.InterfaceC1316z;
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
import androidx.p005lifecycle.AbstractC0862h;
import androidx.p005lifecycle.InterfaceC0865k;
import androidx.p005lifecycle.InterfaceC0867m;
import androidx.view.C0769b;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class FragmentManager {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private static boolean f9268U = false;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    static boolean f9269V = true;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    Fragment f9270A;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private p011c.c<Intent> f9275F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private p011c.c<p011c.g> f9276G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private p011c.c<String[]> f9277H;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f9279J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f9280K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f9281L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f9282M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f9283N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private ArrayList<C0829a> f9284O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private ArrayList<Boolean> f9285P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private ArrayList<Fragment> f9286Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private K f9287R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private E0.b.c f9288S;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f9291b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<Fragment> f9294e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private OnBackPressedDispatcher f9296g;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private AbstractC0853z<?> f9313x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private AbstractC0850w f9314y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Fragment f9315z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<o> f9290a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final P f9292c = new P();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList<C0829a> f9293d = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final A f9295f = new A(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    C0829a f9297h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f9298i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final androidx.view.B f9299j = new b(false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f9300k = new AtomicInteger();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map<String, C0831c> f9301l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Map<String, Bundle> f9302m = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Map<String, m> f9303n = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ArrayList<n> f9304o = new ArrayList<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final B f9305p = new B(this);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final CopyOnWriteArrayList<L> f9306q = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p062m0.a<Configuration> f9307r = new p062m0.a() { // from class: androidx.fragment.app.C
        @Override // p062m0.a
        public final void accept(Object obj) {
            FragmentManager.f(this.f9221a, (Configuration) obj);
        }
    };

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p062m0.a<Integer> f9308s = new p062m0.a() { // from class: androidx.fragment.app.D
        @Override // p062m0.a
        public final void accept(Object obj) {
            FragmentManager.a(this.f9222a, (Integer) obj);
        }
    };

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final p062m0.a<androidx.core.app.f> f9309t = new p062m0.a() { // from class: androidx.fragment.app.E
        @Override // p062m0.a
        public final void accept(Object obj) {
            FragmentManager.e(this.f9223a, (androidx.core.app.f) obj);
        }
    };

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p062m0.a<androidx.core.app.r> f9310u = new p062m0.a() { // from class: androidx.fragment.app.F
        @Override // p062m0.a
        public final void accept(Object obj) {
            FragmentManager.d(this.f9224a, (androidx.core.app.r) obj);
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final InterfaceC1316z f9311v = new c();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f9312w = -1;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private C0852y f9271B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private C0852y f9272C = new d();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private a0 f9273D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private a0 f9274E = new e();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    ArrayDeque<l> f9278I = new ArrayDeque<>();

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private Runnable f9289T = new f();

    class a implements p011c.b<Map<String, Boolean>> {
        a() {
        }

        @Override // p011c.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Map<String, Boolean> map) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                iArr[i5] = ((Boolean) arrayList.get(i5)).booleanValue() ? 0 : -1;
            }
            l lVarPollFirst = FragmentManager.this.f9278I.pollFirst();
            if (lVarPollFirst == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            String str = lVarPollFirst.f9330a;
            int i6 = lVarPollFirst.f9331b;
            Fragment fragmentI = FragmentManager.this.f9292c.i(str);
            if (fragmentI != null) {
                fragmentI.onRequestPermissionsResult(i6, strArr, iArr);
                return;
            }
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    class b extends androidx.view.B {
        b(boolean z4) {
            super(z4);
        }

        @Override // androidx.view.B
        public void handleOnBackCancelled() {
            if (FragmentManager.P0(3)) {
                Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = " + FragmentManager.f9269V + " fragment manager " + FragmentManager.this);
            }
            if (FragmentManager.f9269V) {
                FragmentManager.this.s();
            }
        }

        @Override // androidx.view.B
        public void handleOnBackPressed() {
            if (FragmentManager.P0(3)) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = " + FragmentManager.f9269V + " fragment manager " + FragmentManager.this);
            }
            FragmentManager.this.L0();
        }

        @Override // androidx.view.B
        public void handleOnBackProgressed(C0769b c0769b) {
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = " + FragmentManager.f9269V + " fragment manager " + FragmentManager.this);
            }
            FragmentManager fragmentManager = FragmentManager.this;
            if (fragmentManager.f9297h != null) {
                Iterator<Z> it = fragmentManager.z(new ArrayList<>(Collections.singletonList(FragmentManager.this.f9297h)), 0, 1).iterator();
                while (it.hasNext()) {
                    it.next().A(c0769b);
                }
                Iterator<n> it2 = FragmentManager.this.f9304o.iterator();
                while (it2.hasNext()) {
                    it2.next().a(c0769b);
                }
            }
        }

        @Override // androidx.view.B
        public void handleOnBackStarted(C0769b c0769b) {
            if (FragmentManager.P0(3)) {
                Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = " + FragmentManager.f9269V + " fragment manager " + FragmentManager.this);
            }
            if (FragmentManager.f9269V) {
                FragmentManager.this.c0();
                FragmentManager.this.j1();
            }
        }
    }

    class c implements InterfaceC1316z {
        c() {
        }

        @Override // Ta.InterfaceC1316z
        public void a(Menu menu) {
            FragmentManager.this.P(menu);
        }

        @Override // Ta.InterfaceC1316z
        public void b(Menu menu) {
            FragmentManager.this.T(menu);
        }

        @Override // Ta.InterfaceC1316z
        public boolean c(MenuItem menuItem) {
            return FragmentManager.this.O(menuItem);
        }

        @Override // Ta.InterfaceC1316z
        public void d(Menu menu, MenuInflater menuInflater) {
            FragmentManager.this.H(menu, menuInflater);
        }
    }

    class d extends C0852y {
        d() {
        }

        @Override // androidx.fragment.app.C0852y
        public Fragment a(ClassLoader classLoader, String str) {
            return FragmentManager.this.C0().b(FragmentManager.this.C0().getContext(), str, null);
        }
    }

    class e implements a0 {
        e() {
        }

        @Override // androidx.fragment.app.a0
        public Z a(ViewGroup viewGroup) {
            return new C0834f(viewGroup);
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
        final /* synthetic */ Fragment f9326a;

        g(Fragment fragment) {
            this.f9326a = fragment;
        }

        @Override // androidx.fragment.app.L
        public void a(FragmentManager fragmentManager, Fragment fragment) {
            this.f9326a.onAttachFragment(fragment);
        }
    }

    class h implements p011c.b<p011c.a> {
        h() {
        }

        @Override // p011c.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p011c.a aVar) {
            l lVarPollLast = FragmentManager.this.f9278I.pollLast();
            if (lVarPollLast == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = lVarPollLast.f9330a;
            int i5 = lVarPollLast.f9331b;
            Fragment fragmentI = FragmentManager.this.f9292c.i(str);
            if (fragmentI != null) {
                fragmentI.onActivityResult(i5, aVar.getResultCode(), aVar.getData());
                return;
            }
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
        }
    }

    class i implements p011c.b<p011c.a> {
        i() {
        }

        @Override // p011c.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p011c.a aVar) {
            l lVarPollFirst = FragmentManager.this.f9278I.pollFirst();
            if (lVarPollFirst == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = lVarPollFirst.f9330a;
            int i5 = lVarPollFirst.f9331b;
            Fragment fragmentI = FragmentManager.this.f9292c.i(str);
            if (fragmentI != null) {
                fragmentI.onActivityResult(i5, aVar.getResultCode(), aVar.getData());
                return;
            }
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
        }
    }

    static class j extends p016d.a<p011c.g, p011c.a> {
        j() {
        }

        @Override // p016d.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(Context context, p011c.g gVar) {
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

        @Override // p016d.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public p011c.a c(int i5, Intent intent) {
            return new p011c.a(i5, intent);
        }
    }

    private static class m implements M {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AbstractC0862h f9332a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final M f9333b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final InterfaceC0865k f9334c;

        m(AbstractC0862h abstractC0862h, M m5, InterfaceC0865k interfaceC0865k) {
            this.f9332a = abstractC0862h;
            this.f9333b = m5;
            this.f9334c = interfaceC0865k;
        }

        @Override // androidx.fragment.app.M
        public void a(String str, Bundle bundle) {
            this.f9333b.a(str, bundle);
        }

        public boolean b(AbstractC0862h.b bVar) {
            return this.f9332a.getState().b(bVar);
        }

        public void c() {
            this.f9332a.c(this.f9334c);
        }
    }

    interface o {
        boolean a(ArrayList<C0829a> arrayList, ArrayList<Boolean> arrayList2);
    }

    private class p implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f9335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f9336b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f9337c;

        p(String str, int i5, int i6) {
            this.f9335a = str;
            this.f9336b = i5;
            this.f9337c = i6;
        }

        @Override // androidx.fragment.app.FragmentManager.o
        public boolean a(ArrayList<C0829a> arrayList, ArrayList<Boolean> arrayList2) {
            Fragment fragment = FragmentManager.this.f9270A;
            if (fragment == null || this.f9336b >= 0 || this.f9335a != null || !fragment.getChildFragmentManager().e1()) {
                return FragmentManager.this.h1(arrayList, arrayList2, this.f9335a, this.f9336b, this.f9337c);
            }
            return false;
        }
    }

    class q implements o {
        q() {
        }

        @Override // androidx.fragment.app.FragmentManager.o
        public boolean a(ArrayList<C0829a> arrayList, ArrayList<Boolean> arrayList2) {
            boolean zI1 = FragmentManager.this.i1(arrayList, arrayList2);
            if (!FragmentManager.this.f9304o.isEmpty() && arrayList.size() > 0) {
                boolean zBooleanValue = arrayList2.get(arrayList.size() - 1).booleanValue();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator<C0829a> it = arrayList.iterator();
                while (it.hasNext()) {
                    linkedHashSet.addAll(FragmentManager.this.s0(it.next()));
                }
                for (n nVar : FragmentManager.this.f9304o) {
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
        private final String f9340a;

        r(String str) {
            this.f9340a = str;
        }

        @Override // androidx.fragment.app.FragmentManager.o
        public boolean a(ArrayList<C0829a> arrayList, ArrayList<Boolean> arrayList2) {
            return FragmentManager.this.q1(arrayList, arrayList2, this.f9340a);
        }
    }

    private class s implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f9342a;

        s(String str) {
            this.f9342a = str;
        }

        @Override // androidx.fragment.app.FragmentManager.o
        public boolean a(ArrayList<C0829a> arrayList, ArrayList<Boolean> arrayList2) {
            return FragmentManager.this.v1(arrayList, arrayList2, this.f9342a);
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
        Iterator<O> it = this.f9292c.k().iterator();
        while (it.hasNext()) {
            b1(it.next());
        }
    }

    private void F1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new W("FragmentManager"));
        AbstractC0853z<?> abstractC0853z = this.f9313x;
        if (abstractC0853z != null) {
            try {
                abstractC0853z.i("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e5) {
                Log.e("FragmentManager", "Failed dumping state", e5);
                throw runtimeException;
            }
        }
        try {
            b0("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e6) {
            Log.e("FragmentManager", "Failed dumping state", e6);
            throw runtimeException;
        }
    }

    private void H1() {
        synchronized (this.f9290a) {
            try {
                if (!this.f9290a.isEmpty()) {
                    this.f9299j.setEnabled(true);
                    if (P0(3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                boolean z4 = v0() > 0 && U0(this.f9315z);
                if (P0(3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z4);
                }
                this.f9299j.setEnabled(z4);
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

    public static boolean P0(int i5) {
        return f9268U || Log.isLoggable("FragmentManager", i5);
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
        Fragment fragment = this.f9315z;
        if (fragment == null) {
            return true;
        }
        return fragment.isAdded() && this.f9315z.getParentFragmentManager().R0();
    }

    private void X(int i5) {
        try {
            this.f9291b = true;
            this.f9292c.d(i5);
            Y0(i5, false);
            Iterator<Z> it = y().iterator();
            while (it.hasNext()) {
                it.next().q();
            }
            this.f9291b = false;
            f0(true);
        } catch (Throwable th) {
            this.f9291b = false;
            throw th;
        }
    }

    public static /* synthetic */ void a(FragmentManager fragmentManager, Integer num) {
        if (fragmentManager.R0() && num.intValue() == 80) {
            fragmentManager.K(false);
        }
    }

    private void a0() {
        if (this.f9283N) {
            this.f9283N = false;
            E1();
        }
    }

    public static /* synthetic */ void c(FragmentManager fragmentManager) {
        Iterator<n> it = fragmentManager.f9304o.iterator();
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

    private void e0(boolean z4) {
        if (this.f9291b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f9313x == null) {
            if (!this.f9282M) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f9313x.getHandler().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z4) {
            u();
        }
        if (this.f9284O == null) {
            this.f9284O = new ArrayList<>();
            this.f9285P = new ArrayList<>();
        }
    }

    public static /* synthetic */ void f(FragmentManager fragmentManager, Configuration configuration) {
        if (fragmentManager.R0()) {
            fragmentManager.E(configuration, false);
        }
    }

    private boolean g1(String str, int i5, int i6) {
        f0(false);
        e0(true);
        Fragment fragment = this.f9270A;
        if (fragment != null && i5 < 0 && str == null && fragment.getChildFragmentManager().e1()) {
            return true;
        }
        boolean zH1 = h1(this.f9284O, this.f9285P, str, i5, i6);
        if (zH1) {
            this.f9291b = true;
            try {
                m1(this.f9284O, this.f9285P);
                v();
            } catch (Throwable th) {
                v();
                throw th;
            }
        }
        H1();
        a0();
        this.f9292c.b();
        return zH1;
    }

    private static void h0(ArrayList<C0829a> arrayList, ArrayList<Boolean> arrayList2, int i5, int i6) {
        while (i5 < i6) {
            C0829a c0829a = arrayList.get(i5);
            if (arrayList2.get(i5).booleanValue()) {
                c0829a.v(-1);
                c0829a.B();
            } else {
                c0829a.v(1);
                c0829a.A();
            }
            i5++;
        }
    }

    private void i0(ArrayList<C0829a> arrayList, ArrayList<Boolean> arrayList2, int i5, int i6) {
        boolean z4 = arrayList.get(i5).f9406r;
        ArrayList<Fragment> arrayList3 = this.f9286Q;
        if (arrayList3 == null) {
            this.f9286Q = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.f9286Q.addAll(this.f9292c.o());
        Fragment fragmentG0 = G0();
        boolean z5 = false;
        for (int i7 = i5; i7 < i6; i7++) {
            C0829a c0829a = arrayList.get(i7);
            fragmentG0 = !arrayList2.get(i7).booleanValue() ? c0829a.C(this.f9286Q, fragmentG0) : c0829a.F(this.f9286Q, fragmentG0);
            z5 = z5 || c0829a.f9397i;
        }
        this.f9286Q.clear();
        if (!z4 && this.f9312w >= 1) {
            for (int i8 = i5; i8 < i6; i8++) {
                Iterator<Q.a> it = arrayList.get(i8).f9391c.iterator();
                while (it.hasNext()) {
                    Fragment fragment = it.next().f9409b;
                    if (fragment != null && fragment.mFragmentManager != null) {
                        this.f9292c.r(A(fragment));
                    }
                }
            }
        }
        h0(arrayList, arrayList2, i5, i6);
        boolean zBooleanValue = arrayList2.get(i6 - 1).booleanValue();
        if (z5 && !this.f9304o.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<C0829a> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(s0(it2.next()));
            }
            if (this.f9297h == null) {
                for (n nVar : this.f9304o) {
                    Iterator it3 = linkedHashSet.iterator();
                    while (it3.hasNext()) {
                        nVar.c((Fragment) it3.next(), zBooleanValue);
                    }
                }
                for (n nVar2 : this.f9304o) {
                    Iterator it4 = linkedHashSet.iterator();
                    while (it4.hasNext()) {
                        nVar2.b((Fragment) it4.next(), zBooleanValue);
                    }
                }
            }
        }
        for (int i9 = i5; i9 < i6; i9++) {
            C0829a c0829a2 = arrayList.get(i9);
            if (zBooleanValue) {
                for (int size = c0829a2.f9391c.size() - 1; size >= 0; size--) {
                    Fragment fragment2 = c0829a2.f9391c.get(size).f9409b;
                    if (fragment2 != null) {
                        A(fragment2).m();
                    }
                }
            } else {
                Iterator<Q.a> it5 = c0829a2.f9391c.iterator();
                while (it5.hasNext()) {
                    Fragment fragment3 = it5.next().f9409b;
                    if (fragment3 != null) {
                        A(fragment3).m();
                    }
                }
            }
        }
        Y0(this.f9312w, true);
        for (Z z6 : z(arrayList, i5, i6)) {
            z6.D(zBooleanValue);
            z6.z();
            z6.n();
        }
        while (i5 < i6) {
            C0829a c0829a3 = arrayList.get(i5);
            if (arrayList2.get(i5).booleanValue() && c0829a3.f9491v >= 0) {
                c0829a3.f9491v = -1;
            }
            c0829a3.E();
            i5++;
        }
        if (z5) {
            o1();
        }
    }

    private int l0(String str, int i5, boolean z4) {
        if (this.f9293d.isEmpty()) {
            return -1;
        }
        if (str == null && i5 < 0) {
            if (z4) {
                return 0;
            }
            return this.f9293d.size() - 1;
        }
        int size = this.f9293d.size() - 1;
        while (size >= 0) {
            C0829a c0829a = this.f9293d.get(size);
            if ((str != null && str.equals(c0829a.D())) || (i5 >= 0 && i5 == c0829a.f9491v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z4) {
            if (size == this.f9293d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            C0829a c0829a2 = this.f9293d.get(size - 1);
            if ((str == null || !str.equals(c0829a2.D())) && (i5 < 0 || i5 != c0829a2.f9491v)) {
                break;
            }
            size--;
        }
        return size;
    }

    private void m1(ArrayList<C0829a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i5 = 0;
        int i6 = 0;
        while (i5 < size) {
            if (!arrayList.get(i5).f9406r) {
                if (i6 != i5) {
                    i0(arrayList, arrayList2, i6, i5);
                }
                i6 = i5 + 1;
                if (arrayList2.get(i5).booleanValue()) {
                    while (i6 < size && arrayList2.get(i6).booleanValue() && !arrayList.get(i6).f9406r) {
                        i6++;
                    }
                }
                i0(arrayList, arrayList2, i5, i6);
                i5 = i6 - 1;
            }
            i5++;
        }
        if (i6 != size) {
            i0(arrayList, arrayList2, i6, size);
        }
    }

    private void o1() {
        for (int i5 = 0; i5 < this.f9304o.size(); i5++) {
            this.f9304o.get(i5).e();
        }
    }

    public static FragmentManager p0(View view) {
        ActivityC0848u activityC0848u;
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
                activityC0848u = null;
                break;
            }
            if (context instanceof ActivityC0848u) {
                activityC0848u = (ActivityC0848u) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (activityC0848u != null) {
            return activityC0848u.getSupportFragmentManager();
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

    static int s1(int i5) {
        if (i5 == 4097) {
            return 8194;
        }
        if (i5 == 8194) {
            return 4097;
        }
        if (i5 == 8197) {
            return 4100;
        }
        if (i5 != 4099) {
            return i5 != 4100 ? 0 : 8197;
        }
        return 4099;
    }

    private boolean t0(ArrayList<C0829a> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this.f9290a) {
            if (this.f9290a.isEmpty()) {
                return false;
            }
            try {
                int size = this.f9290a.size();
                boolean zA = false;
                for (int i5 = 0; i5 < size; i5++) {
                    zA |= this.f9290a.get(i5).a(arrayList, arrayList2);
                }
                this.f9290a.clear();
                this.f9313x.getHandler().removeCallbacks(this.f9289T);
                return zA;
            } catch (Throwable th) {
                this.f9290a.clear();
                this.f9313x.getHandler().removeCallbacks(this.f9289T);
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
        this.f9291b = false;
        this.f9285P.clear();
        this.f9284O.clear();
    }

    private void w() {
        boolean zF;
        AbstractC0853z<?> abstractC0853z = this.f9313x;
        if (abstractC0853z instanceof androidx.p005lifecycle.N) {
            zF = this.f9292c.p().F();
        } else {
            zF = abstractC0853z.getContext() instanceof Activity ? !((Activity) this.f9313x.getContext()).isChangingConfigurations() : true;
        }
        if (zF) {
            Iterator<C0831c> it = this.f9301l.values().iterator();
            while (it.hasNext()) {
                Iterator<String> it2 = it.next().f9507a.iterator();
                while (it2.hasNext()) {
                    this.f9292c.p().y(it2.next(), false);
                }
            }
        }
    }

    private K w0(Fragment fragment) {
        return this.f9287R.B(fragment);
    }

    private Set<Z> y() {
        HashSet hashSet = new HashSet();
        Iterator<O> it = this.f9292c.k().iterator();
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
        if (fragment.mContainerId > 0 && this.f9314y.d()) {
            View viewC = this.f9314y.c(fragment.mContainerId);
            if (viewC instanceof ViewGroup) {
                return (ViewGroup) viewC;
            }
        }
        return null;
    }

    O A(Fragment fragment) {
        O oN = this.f9292c.n(fragment.mWho);
        if (oN != null) {
            return oN;
        }
        O o5 = new O(this.f9305p, this.f9292c, fragment);
        o5.o(this.f9313x.getContext().getClassLoader());
        o5.s(this.f9312w);
        return o5;
    }

    P A0() {
        return this.f9292c;
    }

    void A1(Fragment fragment, AbstractC0862h.b bVar) {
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
            this.f9292c.u(fragment);
            if (Q0(fragment)) {
                this.f9279J = true;
            }
            C1(fragment);
        }
    }

    public List<Fragment> B0() {
        return this.f9292c.o();
    }

    void B1(Fragment fragment) {
        if (fragment == null || (fragment.equals(k0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this))) {
            Fragment fragment2 = this.f9270A;
            this.f9270A = fragment;
            Q(fragment2);
            Q(this.f9270A);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    void C() {
        this.f9280K = false;
        this.f9281L = false;
        this.f9287R.H(false);
        X(4);
    }

    public AbstractC0853z<?> C0() {
        return this.f9313x;
    }

    void D() {
        this.f9280K = false;
        this.f9281L = false;
        this.f9287R.H(false);
        X(0);
    }

    LayoutInflater.Factory2 D0() {
        return this.f9295f;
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

    void E(Configuration configuration, boolean z4) {
        if (z4 && (this.f9313x instanceof androidx.core.content.b)) {
            F1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.f9292c.o()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
                if (z4) {
                    fragment.mChildFragmentManager.E(configuration, true);
                }
            }
        }
    }

    B E0() {
        return this.f9305p;
    }

    boolean F(MenuItem menuItem) {
        if (this.f9312w < 1) {
            return false;
        }
        for (Fragment fragment : this.f9292c.o()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    Fragment F0() {
        return this.f9315z;
    }

    void G() {
        this.f9280K = false;
        this.f9281L = false;
        this.f9287R.H(false);
        X(1);
    }

    public Fragment G0() {
        return this.f9270A;
    }

    public void G1(k kVar) {
        this.f9305p.p(kVar);
    }

    boolean H(Menu menu, MenuInflater menuInflater) {
        if (this.f9312w < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z4 = false;
        for (Fragment fragment : this.f9292c.o()) {
            if (fragment != null && T0(fragment) && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z4 = true;
            }
        }
        if (this.f9294e != null) {
            for (int i5 = 0; i5 < this.f9294e.size(); i5++) {
                Fragment fragment2 = this.f9294e.get(i5);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f9294e = arrayList;
        return z4;
    }

    a0 H0() {
        a0 a0Var = this.f9273D;
        if (a0Var != null) {
            return a0Var;
        }
        Fragment fragment = this.f9315z;
        return fragment != null ? fragment.mFragmentManager.H0() : this.f9274E;
    }

    void I() {
        this.f9282M = true;
        f0(true);
        c0();
        w();
        X(-1);
        Object obj = this.f9313x;
        if (obj instanceof androidx.core.content.c) {
            ((androidx.core.content.c) obj).removeOnTrimMemoryListener(this.f9308s);
        }
        Object obj2 = this.f9313x;
        if (obj2 instanceof androidx.core.content.b) {
            ((androidx.core.content.b) obj2).removeOnConfigurationChangedListener(this.f9307r);
        }
        Object obj3 = this.f9313x;
        if (obj3 instanceof androidx.core.app.o) {
            ((androidx.core.app.o) obj3).removeOnMultiWindowModeChangedListener(this.f9309t);
        }
        Object obj4 = this.f9313x;
        if (obj4 instanceof androidx.core.app.p) {
            ((androidx.core.app.p) obj4).removeOnPictureInPictureModeChangedListener(this.f9310u);
        }
        Object obj5 = this.f9313x;
        if ((obj5 instanceof InterfaceC1313w) && this.f9315z == null) {
            ((InterfaceC1313w) obj5).removeMenuProvider(this.f9311v);
        }
        this.f9313x = null;
        this.f9314y = null;
        this.f9315z = null;
        if (this.f9296g != null) {
            this.f9299j.remove();
            this.f9296g = null;
        }
        p011c.c<Intent> cVar = this.f9275F;
        if (cVar != null) {
            cVar.c();
            this.f9276G.c();
            this.f9277H.c();
        }
    }

    public E0.b.c I0() {
        return this.f9288S;
    }

    void J() {
        X(1);
    }

    void K(boolean z4) {
        if (z4 && (this.f9313x instanceof androidx.core.content.c)) {
            F1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.f9292c.o()) {
            if (fragment != null) {
                fragment.performLowMemory();
                if (z4) {
                    fragment.mChildFragmentManager.K(true);
                }
            }
        }
    }

    androidx.p005lifecycle.M K0(Fragment fragment) {
        return this.f9287R.E(fragment);
    }

    void L(boolean z4, boolean z5) {
        if (z5 && (this.f9313x instanceof androidx.core.app.o)) {
            F1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.f9292c.o()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z4);
                if (z5) {
                    fragment.mChildFragmentManager.L(z4, true);
                }
            }
        }
    }

    void L0() {
        this.f9298i = true;
        f0(true);
        this.f9298i = false;
        if (!f9269V || this.f9297h == null) {
            if (this.f9299j.getIsEnabled()) {
                if (P0(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                e1();
                return;
            } else {
                if (P0(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                this.f9296g.l();
                return;
            }
        }
        if (!this.f9304o.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(s0(this.f9297h));
            for (n nVar : this.f9304o) {
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    nVar.b((Fragment) it.next(), true);
                }
            }
        }
        Iterator<Q.a> it2 = this.f9297h.f9391c.iterator();
        while (it2.hasNext()) {
            Fragment fragment = it2.next().f9409b;
            if (fragment != null) {
                fragment.mTransitioning = false;
            }
        }
        Iterator<Z> it3 = z(new ArrayList<>(Collections.singletonList(this.f9297h)), 0, 1).iterator();
        while (it3.hasNext()) {
            it3.next().f();
        }
        Iterator<Q.a> it4 = this.f9297h.f9391c.iterator();
        while (it4.hasNext()) {
            Fragment fragment2 = it4.next().f9409b;
            if (fragment2 != null && fragment2.mContainer == null) {
                A(fragment2).m();
            }
        }
        this.f9297h = null;
        H1();
        if (P0(3)) {
            Log.d("FragmentManager", "Op is being set to null");
            Log.d("FragmentManager", "OnBackPressedCallback enabled=" + this.f9299j.getIsEnabled() + " for  FragmentManager " + this);
        }
    }

    void M(Fragment fragment) {
        Iterator<L> it = this.f9306q.iterator();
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
        for (Fragment fragment : this.f9292c.l()) {
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.N();
            }
        }
    }

    void N0(Fragment fragment) {
        if (fragment.mAdded && Q0(fragment)) {
            this.f9279J = true;
        }
    }

    boolean O(MenuItem menuItem) {
        if (this.f9312w < 1) {
            return false;
        }
        for (Fragment fragment : this.f9292c.o()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public boolean O0() {
        return this.f9282M;
    }

    void P(Menu menu) {
        if (this.f9312w < 1) {
            return;
        }
        for (Fragment fragment : this.f9292c.o()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    void R() {
        X(5);
    }

    void S(boolean z4, boolean z5) {
        if (z5 && (this.f9313x instanceof androidx.core.app.p)) {
            F1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.f9292c.o()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z4);
                if (z5) {
                    fragment.mChildFragmentManager.S(z4, true);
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
        boolean z4 = false;
        if (this.f9312w < 1) {
            return false;
        }
        for (Fragment fragment : this.f9292c.o()) {
            if (fragment != null && T0(fragment) && fragment.performPrepareOptionsMenu(menu)) {
                z4 = true;
            }
        }
        return z4;
    }

    boolean T0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.isMenuVisible();
    }

    void U() {
        H1();
        Q(this.f9270A);
    }

    boolean U0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.mFragmentManager;
        return fragment.equals(fragmentManager.G0()) && U0(fragmentManager.f9315z);
    }

    void V() {
        this.f9280K = false;
        this.f9281L = false;
        this.f9287R.H(false);
        X(7);
    }

    boolean V0(int i5) {
        return this.f9312w >= i5;
    }

    void W() {
        this.f9280K = false;
        this.f9281L = false;
        this.f9287R.H(false);
        X(5);
    }

    public boolean W0() {
        return this.f9280K || this.f9281L;
    }

    void X0(Fragment fragment, Intent intent, int i5, Bundle bundle) {
        if (this.f9275F == null) {
            this.f9313x.l(fragment, intent, i5, bundle);
            return;
        }
        this.f9278I.addLast(new l(fragment.mWho, i5));
        if (bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.f9275F.a(intent);
    }

    void Y() {
        this.f9281L = true;
        this.f9287R.H(true);
        X(4);
    }

    void Y0(int i5, boolean z4) {
        AbstractC0853z<?> abstractC0853z;
        if (this.f9313x == null && i5 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z4 || i5 != this.f9312w) {
            this.f9312w = i5;
            this.f9292c.t();
            E1();
            if (this.f9279J && (abstractC0853z = this.f9313x) != null && this.f9312w == 7) {
                abstractC0853z.m();
                this.f9279J = false;
            }
        }
    }

    void Z() {
        X(2);
    }

    void Z0() {
        if (this.f9313x == null) {
            return;
        }
        this.f9280K = false;
        this.f9281L = false;
        this.f9287R.H(false);
        for (Fragment fragment : this.f9292c.o()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    public final void a1(FragmentContainerView fragmentContainerView) {
        View view;
        for (O o5 : this.f9292c.k()) {
            Fragment fragmentK = o5.k();
            if (fragmentK.mContainerId == fragmentContainerView.getId() && (view = fragmentK.mView) != null && view.getParent() == null) {
                fragmentK.mContainer = fragmentContainerView;
                o5.b();
                o5.m();
            }
        }
    }

    public void b0(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String str2 = str + "    ";
        this.f9292c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList<Fragment> arrayList = this.f9294e;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i5 = 0; i5 < size; i5++) {
                Fragment fragment = this.f9294e.get(i5);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i5);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        int size2 = this.f9293d.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i6 = 0; i6 < size2; i6++) {
                C0829a c0829a = this.f9293d.get(i6);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println(c0829a.toString());
                c0829a.y(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f9300k.get());
        synchronized (this.f9290a) {
            try {
                int size3 = this.f9290a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i7 = 0; i7 < size3; i7++) {
                        o oVar = this.f9290a.get(i7);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i7);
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
        printWriter.println(this.f9313x);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f9314y);
        if (this.f9315z != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f9315z);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f9312w);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f9280K);
        printWriter.print(" mStopped=");
        printWriter.print(this.f9281L);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f9282M);
        if (this.f9279J) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f9279J);
        }
    }

    void b1(O o5) {
        Fragment fragmentK = o5.k();
        if (fragmentK.mDeferStart) {
            if (this.f9291b) {
                this.f9283N = true;
            } else {
                fragmentK.mDeferStart = false;
                o5.m();
            }
        }
    }

    void c1(int i5, int i6, boolean z4) {
        if (i5 >= 0) {
            d0(new p(null, i5, i6), z4);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i5);
    }

    void d0(o oVar, boolean z4) {
        if (!z4) {
            if (this.f9313x == null) {
                if (!this.f9282M) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            u();
        }
        synchronized (this.f9290a) {
            try {
                if (this.f9313x == null) {
                    if (!z4) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f9290a.add(oVar);
                    w1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d1(String str, int i5) {
        d0(new p(str, -1, i5), false);
    }

    public boolean e1() {
        return g1(null, -1, 0);
    }

    boolean f0(boolean z4) {
        C0829a c0829a;
        e0(z4);
        boolean z5 = false;
        if (!this.f9298i && (c0829a = this.f9297h) != null) {
            c0829a.f9490u = false;
            c0829a.w();
            if (P0(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.f9297h + " as part of execPendingActions for actions " + this.f9290a);
            }
            this.f9297h.x(false, false);
            this.f9290a.add(0, this.f9297h);
            Iterator<Q.a> it = this.f9297h.f9391c.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().f9409b;
                if (fragment != null) {
                    fragment.mTransitioning = false;
                }
            }
            this.f9297h = null;
        }
        while (t0(this.f9284O, this.f9285P)) {
            z5 = true;
            this.f9291b = true;
            try {
                m1(this.f9284O, this.f9285P);
                v();
            } catch (Throwable th) {
                v();
                throw th;
            }
        }
        H1();
        a0();
        this.f9292c.b();
        return z5;
    }

    public boolean f1(int i5, int i6) {
        if (i5 >= 0) {
            return g1(null, i5, i6);
        }
        throw new IllegalArgumentException("Bad id: " + i5);
    }

    void g0(o oVar, boolean z4) {
        if (z4 && (this.f9313x == null || this.f9282M)) {
            return;
        }
        e0(z4);
        C0829a c0829a = this.f9297h;
        boolean z5 = false;
        if (c0829a != null) {
            c0829a.f9490u = false;
            c0829a.w();
            if (P0(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.f9297h + " as part of execSingleAction for action " + oVar);
            }
            this.f9297h.x(false, false);
            boolean zA = this.f9297h.a(this.f9284O, this.f9285P);
            Iterator<Q.a> it = this.f9297h.f9391c.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().f9409b;
                if (fragment != null) {
                    fragment.mTransitioning = false;
                }
            }
            this.f9297h = null;
            z5 = zA;
        }
        boolean zA2 = oVar.a(this.f9284O, this.f9285P);
        if (z5 || zA2) {
            this.f9291b = true;
            try {
                m1(this.f9284O, this.f9285P);
                v();
            } catch (Throwable th) {
                v();
                throw th;
            }
        }
        H1();
        a0();
        this.f9292c.b();
    }

    boolean h1(ArrayList<C0829a> arrayList, ArrayList<Boolean> arrayList2, String str, int i5, int i6) {
        int iL0 = l0(str, i5, (i6 & 1) != 0);
        if (iL0 < 0) {
            return false;
        }
        for (int size = this.f9293d.size() - 1; size >= iL0; size--) {
            arrayList.add(this.f9293d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    boolean i1(ArrayList<C0829a> arrayList, ArrayList<Boolean> arrayList2) {
        if (P0(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + this.f9290a);
        }
        if (this.f9293d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            return false;
        }
        ArrayList<C0829a> arrayList3 = this.f9293d;
        C0829a c0829a = arrayList3.get(arrayList3.size() - 1);
        this.f9297h = c0829a;
        Iterator<Q.a> it = c0829a.f9391c.iterator();
        while (it.hasNext()) {
            Fragment fragment = it.next().f9409b;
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

    void k(C0829a c0829a) {
        this.f9293d.add(c0829a);
    }

    Fragment k0(String str) {
        return this.f9292c.f(str);
    }

    public void k1(k kVar, boolean z4) {
        this.f9305p.o(kVar, z4);
    }

    O l(Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            E0.b.f(fragment, str);
        }
        if (P0(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        O oA = A(fragment);
        fragment.mFragmentManager = this;
        this.f9292c.r(oA);
        if (!fragment.mDetached) {
            this.f9292c.a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (Q0(fragment)) {
                this.f9279J = true;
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
        this.f9292c.u(fragment);
        if (Q0(fragment)) {
            this.f9279J = true;
        }
        fragment.mRemoving = true;
        C1(fragment);
    }

    public void m(L l5) {
        this.f9306q.add(l5);
    }

    public Fragment m0(int i5) {
        return this.f9292c.g(i5);
    }

    void n(Fragment fragment) {
        this.f9287R.w(fragment);
    }

    public Fragment n0(String str) {
        return this.f9292c.h(str);
    }

    void n1(Fragment fragment) {
        this.f9287R.G(fragment);
    }

    int o() {
        return this.f9300k.getAndIncrement();
    }

    Fragment o0(String str) {
        return this.f9292c.i(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void p(AbstractC0853z<?> abstractC0853z, AbstractC0850w abstractC0850w, Fragment fragment) {
        String str;
        InterfaceC0867m interfaceC0867m;
        if (this.f9313x != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f9313x = abstractC0853z;
        this.f9314y = abstractC0850w;
        this.f9315z = fragment;
        if (fragment != null) {
            m(new g(fragment));
        } else if (abstractC0853z instanceof L) {
            m((L) abstractC0853z);
        }
        if (this.f9315z != null) {
            H1();
        }
        if (abstractC0853z instanceof androidx.view.E) {
            androidx.view.E e5 = (androidx.view.E) abstractC0853z;
            OnBackPressedDispatcher onBackPressedDispatcher = e5.getOnBackPressedDispatcher();
            this.f9296g = onBackPressedDispatcher;
            if (fragment != null) {
                interfaceC0867m = e5;
                interfaceC0867m = fragment;
            }
            interfaceC0867m = e5;
            onBackPressedDispatcher.i(interfaceC0867m, this.f9299j);
        }
        if (fragment != null) {
            this.f9287R = fragment.mFragmentManager.w0(fragment);
        } else if (abstractC0853z instanceof androidx.p005lifecycle.N) {
            this.f9287R = K.C(((androidx.p005lifecycle.N) abstractC0853z).getViewModelStore());
        } else {
            this.f9287R = new K(false);
        }
        this.f9287R.H(W0());
        this.f9292c.A(this.f9287R);
        Object obj = this.f9313x;
        if ((obj instanceof S1.c) && fragment == null) {
            androidx.savedstate.a savedStateRegistry = ((S1.c) obj).getSavedStateRegistry();
            savedStateRegistry.h("android:support:fragments", new androidx.savedstate.a.c() { // from class: androidx.fragment.app.G
                @Override // androidx.savedstate.a.c
                public final Bundle a() {
                    return this.f9344a.t1();
                }
            });
            Bundle bundleB = savedStateRegistry.b("android:support:fragments");
            if (bundleB != null) {
                r1(bundleB);
            }
        }
        Object obj2 = this.f9313x;
        if (obj2 instanceof p011c.f) {
            p011c.e activityResultRegistry = ((p011c.f) obj2).getActivityResultRegistry();
            if (fragment != null) {
                str = fragment.mWho + ":";
            } else {
                str = "";
            }
            String str2 = "FragmentManager:" + str;
            this.f9275F = activityResultRegistry.m(str2 + "StartActivityForResult", new p016d.d(), new h());
            this.f9276G = activityResultRegistry.m(str2 + "StartIntentSenderForResult", new j(), new i());
            this.f9277H = activityResultRegistry.m(str2 + "RequestPermissions", new p016d.b(), new a());
        }
        Object obj3 = this.f9313x;
        if (obj3 instanceof androidx.core.content.b) {
            ((androidx.core.content.b) obj3).addOnConfigurationChangedListener(this.f9307r);
        }
        Object obj4 = this.f9313x;
        if (obj4 instanceof androidx.core.content.c) {
            ((androidx.core.content.c) obj4).addOnTrimMemoryListener(this.f9308s);
        }
        Object obj5 = this.f9313x;
        if (obj5 instanceof androidx.core.app.o) {
            ((androidx.core.app.o) obj5).addOnMultiWindowModeChangedListener(this.f9309t);
        }
        Object obj6 = this.f9313x;
        if (obj6 instanceof androidx.core.app.p) {
            ((androidx.core.app.p) obj6).addOnPictureInPictureModeChangedListener(this.f9310u);
        }
        Object obj7 = this.f9313x;
        if ((obj7 instanceof InterfaceC1313w) && fragment == null) {
            ((InterfaceC1313w) obj7).addMenuProvider(this.f9311v);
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
            this.f9292c.a(fragment);
            if (P0(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (Q0(fragment)) {
                this.f9279J = true;
            }
        }
    }

    boolean q1(ArrayList<C0829a> arrayList, ArrayList<Boolean> arrayList2, String str) {
        C0831c c0831cRemove = this.f9301l.remove(str);
        if (c0831cRemove == null) {
            return false;
        }
        HashMap map = new HashMap();
        for (C0829a c0829a : arrayList) {
            if (c0829a.f9492w) {
                Iterator<Q.a> it = c0829a.f9391c.iterator();
                while (it.hasNext()) {
                    Fragment fragment = it.next().f9409b;
                    if (fragment != null) {
                        map.put(fragment.mWho, fragment);
                    }
                }
            }
        }
        Iterator<C0829a> it2 = c0831cRemove.a(this, map).iterator();
        while (true) {
            boolean z4 = false;
            while (it2.hasNext()) {
                if (it2.next().a(arrayList, arrayList2) || z4) {
                    z4 = true;
                }
            }
            return z4;
        }
    }

    public Q r() {
        return new C0829a(this);
    }

    void r1(Parcelable parcelable) {
        O o5;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f9313x.getContext().getClassLoader());
                this.f9302m.put(str.substring(7), bundle2);
            }
        }
        HashMap<String, Bundle> map = new HashMap<>();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f9313x.getContext().getClassLoader());
                map.put(str2.substring(9), bundle);
            }
        }
        this.f9292c.x(map);
        J j5 = (J) bundle3.getParcelable("state");
        if (j5 == null) {
            return;
        }
        this.f9292c.v();
        Iterator<String> it = j5.f9346a.iterator();
        while (it.hasNext()) {
            Bundle bundleB = this.f9292c.B(it.next(), null);
            if (bundleB != null) {
                Fragment fragmentA = this.f9287R.A(((N) bundleB.getParcelable("state")).f9363b);
                if (fragmentA != null) {
                    if (P0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragmentA);
                    }
                    o5 = new O(this.f9305p, this.f9292c, fragmentA, bundleB);
                } else {
                    o5 = new O(this.f9305p, this.f9292c, this.f9313x.getContext().getClassLoader(), z0(), bundleB);
                }
                Fragment fragmentK = o5.k();
                fragmentK.mSavedFragmentState = bundleB;
                fragmentK.mFragmentManager = this;
                if (P0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragmentK.mWho + "): " + fragmentK);
                }
                o5.o(this.f9313x.getContext().getClassLoader());
                this.f9292c.r(o5);
                o5.s(this.f9312w);
            }
        }
        for (Fragment fragment : this.f9287R.D()) {
            if (!this.f9292c.c(fragment.mWho)) {
                if (P0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + j5.f9346a);
                }
                this.f9287R.G(fragment);
                fragment.mFragmentManager = this;
                O o6 = new O(this.f9305p, this.f9292c, fragment);
                o6.s(1);
                o6.m();
                fragment.mRemoving = true;
                o6.m();
            }
        }
        this.f9292c.w(j5.f9347b);
        if (j5.f9348c != null) {
            this.f9293d = new ArrayList<>(j5.f9348c.length);
            int i5 = 0;
            while (true) {
                C0830b[] c0830bArr = j5.f9348c;
                if (i5 >= c0830bArr.length) {
                    break;
                }
                C0829a c0829aB = c0830bArr[i5].b(this);
                if (P0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i5 + " (index " + c0829aB.f9491v + "): " + c0829aB);
                    PrintWriter printWriter = new PrintWriter(new W("FragmentManager"));
                    c0829aB.z("  ", printWriter, false);
                    printWriter.close();
                }
                this.f9293d.add(c0829aB);
                i5++;
            }
        } else {
            this.f9293d = new ArrayList<>();
        }
        this.f9300k.set(j5.f9349d);
        String str3 = j5.f9350e;
        if (str3 != null) {
            Fragment fragmentK0 = k0(str3);
            this.f9270A = fragmentK0;
            Q(fragmentK0);
        }
        ArrayList<String> arrayList = j5.f9351f;
        if (arrayList != null) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                this.f9301l.put(arrayList.get(i6), j5.f9352g.get(i6));
            }
        }
        this.f9278I = new ArrayDeque<>(j5.f9353h);
    }

    void s() {
        if (P0(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + this.f9297h);
        }
        C0829a c0829a = this.f9297h;
        if (c0829a != null) {
            c0829a.f9490u = false;
            c0829a.w();
            this.f9297h.r(true, new Runnable() { // from class: androidx.fragment.app.H
                @Override // java.lang.Runnable
                public final void run() {
                    FragmentManager.c(this.f9345a);
                }
            });
            this.f9297h.i();
            this.f9298i = true;
            j0();
            this.f9298i = false;
            this.f9297h = null;
        }
    }

    Set<Fragment> s0(C0829a c0829a) {
        HashSet hashSet = new HashSet();
        for (int i5 = 0; i5 < c0829a.f9391c.size(); i5++) {
            Fragment fragment = c0829a.f9391c.get(i5).f9409b;
            if (fragment != null && c0829a.f9397i) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    boolean t() {
        boolean zQ0 = false;
        for (Fragment fragment : this.f9292c.l()) {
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
        C0830b[] c0830bArr;
        Bundle bundle = new Bundle();
        r0();
        c0();
        f0(true);
        this.f9280K = true;
        this.f9287R.H(true);
        ArrayList<String> arrayListY = this.f9292c.y();
        HashMap<String, Bundle> mapM = this.f9292c.m();
        if (!mapM.isEmpty()) {
            ArrayList<String> arrayListZ = this.f9292c.z();
            int size = this.f9293d.size();
            if (size > 0) {
                c0830bArr = new C0830b[size];
                for (int i5 = 0; i5 < size; i5++) {
                    c0830bArr[i5] = new C0830b(this.f9293d.get(i5));
                    if (P0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i5 + ": " + this.f9293d.get(i5));
                    }
                }
            } else {
                c0830bArr = null;
            }
            J j5 = new J();
            j5.f9346a = arrayListY;
            j5.f9347b = arrayListZ;
            j5.f9348c = c0830bArr;
            j5.f9349d = this.f9300k.get();
            Fragment fragment = this.f9270A;
            if (fragment != null) {
                j5.f9350e = fragment.mWho;
            }
            j5.f9351f.addAll(this.f9301l.keySet());
            j5.f9352g.addAll(this.f9301l.values());
            j5.f9353h = new ArrayList<>(this.f9278I);
            bundle.putParcelable("state", j5);
            for (String str : this.f9302m.keySet()) {
                bundle.putBundle("result_" + str, this.f9302m.get(str));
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
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.f9315z;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f9315z)));
            sb.append("}");
        } else {
            AbstractC0853z<?> abstractC0853z = this.f9313x;
            if (abstractC0853z != null) {
                sb.append(abstractC0853z.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f9313x)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    List<Fragment> u0() {
        return this.f9292c.l();
    }

    public void u1(String str) {
        d0(new s(str), false);
    }

    public int v0() {
        return this.f9293d.size() + (this.f9297h != null ? 1 : 0);
    }

    boolean v1(ArrayList<C0829a> arrayList, ArrayList<Boolean> arrayList2, String str) {
        int i5;
        int iL0 = l0(str, -1, true);
        if (iL0 < 0) {
            return false;
        }
        for (int i6 = iL0; i6 < this.f9293d.size(); i6++) {
            C0829a c0829a = this.f9293d.get(i6);
            if (!c0829a.f9406r) {
                F1(new IllegalArgumentException("saveBackStack(\"" + str + "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found " + c0829a + " that did not use setReorderingAllowed(true)."));
            }
        }
        HashSet hashSet = new HashSet();
        for (int i7 = iL0; i7 < this.f9293d.size(); i7++) {
            C0829a c0829a2 = this.f9293d.get(i7);
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            for (Q.a aVar : c0829a2.f9391c) {
                Fragment fragment = aVar.f9409b;
                if (fragment != null) {
                    if (!aVar.f9410c || (i5 = aVar.f9408a) == 1 || i5 == 2 || i5 == 8) {
                        hashSet.add(fragment);
                        hashSet2.add(fragment);
                    }
                    int i8 = aVar.f9408a;
                    if (i8 == 1 || i8 == 2) {
                        hashSet3.add(fragment);
                    }
                }
            }
            hashSet2.removeAll(hashSet3);
            if (!hashSet2.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                sb.append("saveBackStack(\"");
                sb.append(str);
                sb.append("\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment");
                sb.append(hashSet2.size() == 1 ? " " + hashSet2.iterator().next() : "s " + hashSet2);
                sb.append(" in ");
                sb.append(c0829a2);
                sb.append(" that were previously added to the FragmentManager through a separate FragmentTransaction.");
                F1(new IllegalArgumentException(sb.toString()));
            }
        }
        ArrayDeque arrayDeque = new ArrayDeque(hashSet);
        while (!arrayDeque.isEmpty()) {
            Fragment fragment2 = (Fragment) arrayDeque.removeFirst();
            if (fragment2.mRetainInstance) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("saveBackStack(\"");
                sb2.append(str);
                sb2.append("\") must not contain retained fragments. Found ");
                sb2.append(hashSet.contains(fragment2) ? "direct reference to retained " : "retained child ");
                sb2.append("fragment ");
                sb2.append(fragment2);
                F1(new IllegalArgumentException(sb2.toString()));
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
        ArrayList arrayList4 = new ArrayList(this.f9293d.size() - iL0);
        for (int i9 = iL0; i9 < this.f9293d.size(); i9++) {
            arrayList4.add(null);
        }
        C0831c c0831c = new C0831c(arrayList3, arrayList4);
        for (int size = this.f9293d.size() - 1; size >= iL0; size--) {
            C0829a c0829aRemove = this.f9293d.remove(size);
            C0829a c0829a3 = new C0829a(c0829aRemove);
            c0829a3.w();
            arrayList4.set(size - iL0, new C0830b(c0829a3));
            c0829aRemove.f9492w = true;
            arrayList.add(c0829aRemove);
            arrayList2.add(Boolean.TRUE);
        }
        this.f9301l.put(str, c0831c);
        return true;
    }

    void w1() {
        synchronized (this.f9290a) {
            try {
                if (this.f9290a.size() == 1) {
                    this.f9313x.getHandler().removeCallbacks(this.f9289T);
                    this.f9313x.getHandler().post(this.f9289T);
                    H1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void x(String str) {
        this.f9302m.remove(str);
        if (P0(2)) {
            Log.v("FragmentManager", "Clearing fragment result with key " + str);
        }
    }

    AbstractC0850w x0() {
        return this.f9314y;
    }

    void x1(Fragment fragment, boolean z4) {
        ViewGroup viewGroupY0 = y0(fragment);
        if (viewGroupY0 == null || !(viewGroupY0 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupY0).setDrawDisappearingViewsLast(!z4);
    }

    public final void y1(String str, Bundle bundle) {
        m mVar = this.f9303n.get(str);
        if (mVar == null || !mVar.b(AbstractC0862h.b.STARTED)) {
            this.f9302m.put(str, bundle);
        } else {
            mVar.a(str, bundle);
        }
        if (P0(2)) {
            Log.v("FragmentManager", "Setting fragment result with key " + str + " and result " + bundle);
        }
    }

    Set<Z> z(ArrayList<C0829a> arrayList, int i5, int i6) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i5 < i6) {
            Iterator<Q.a> it = arrayList.get(i5).f9391c.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().f9409b;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSet.add(Z.u(viewGroup, this));
                }
            }
            i5++;
        }
        return hashSet;
    }

    public C0852y z0() {
        C0852y c0852y = this.f9271B;
        if (c0852y != null) {
            return c0852y;
        }
        Fragment fragment = this.f9315z;
        return fragment != null ? fragment.mFragmentManager.z0() : this.f9272C;
    }

    public final void z1(final String str, InterfaceC0867m interfaceC0867m, final M m5) {
        final AbstractC0862h lifecycle = interfaceC0867m.getLifecycle();
        if (lifecycle.getState() == AbstractC0862h.b.DESTROYED) {
            return;
        }
        InterfaceC0865k interfaceC0865k = new InterfaceC0865k() { // from class: androidx.fragment.app.FragmentManager.6
            @Override // androidx.p005lifecycle.InterfaceC0865k
            public void h(InterfaceC0867m interfaceC0867m2, AbstractC0862h.a aVar) {
                Bundle bundle;
                if (aVar == AbstractC0862h.a.ON_START && (bundle = (Bundle) FragmentManager.this.f9302m.get(str)) != null) {
                    m5.a(str, bundle);
                    FragmentManager.this.x(str);
                }
                if (aVar == AbstractC0862h.a.ON_DESTROY) {
                    lifecycle.c(this);
                    FragmentManager.this.f9303n.remove(str);
                }
            }
        };
        m mVarPut = this.f9303n.put(str, new m(lifecycle, m5, interfaceC0865k));
        if (mVarPut != null) {
            mVarPut.c();
        }
        if (P0(2)) {
            Log.v("FragmentManager", "Setting FragmentResultListener with key " + str + " lifecycleOwner " + lifecycle + " and listener " + m5);
        }
        lifecycle.a(interfaceC0865k);
    }

    @SuppressLint({"BanParcelableUsage"})
    static class l implements Parcelable {
        public static final Parcelable.Creator<l> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f9330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f9331b;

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
            public l[] newArray(int i5) {
                return new l[i5];
            }
        }

        l(String str, int i5) {
            this.f9330a = str;
            this.f9331b = i5;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            parcel.writeString(this.f9330a);
            parcel.writeInt(this.f9331b);
        }

        l(Parcel parcel) {
            this.f9330a = parcel.readString();
            this.f9331b = parcel.readInt();
        }
    }

    public interface n {
        void e();

        default void d() {
        }

        default void a(C0769b c0769b) {
        }

        default void b(Fragment fragment, boolean z4) {
        }

        default void c(Fragment fragment, boolean z4) {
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
