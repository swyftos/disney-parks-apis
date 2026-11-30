package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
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
import androidx.p000activity.BackEventCompat;
import androidx.p000activity.result.ActivityResult;
import androidx.p000activity.result.IntentSenderRequest;
import androidx.p001lifecycle.w1;
import androidx.p001lifecycle.x1;
import com.baidu.location.LocationConst;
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
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class FragmentManager {
    private static boolean U = false;
    static boolean V = true;
    Fragment A;
    private g.b<Intent> F;
    private g.b<IntentSenderRequest> G;
    private g.b<String[]> H;
    private boolean J;
    private boolean K;
    private boolean L;
    private boolean M;
    private boolean N;
    private ArrayList<androidx.fragment.app.a> O;
    private ArrayList<Boolean> P;
    private ArrayList<Fragment> Q;
    private g0 R;
    private m5.c.C0248c S;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f8078b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<Fragment> f8081e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private androidx.p000activity.t0 f8083g;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private w<?> f8100x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private androidx.fragment.app.t f8101y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Fragment f8102z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<p> f8077a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l0 f8079c = new l0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList<androidx.fragment.app.a> f8080d = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final y f8082f = new y(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    androidx.fragment.app.a f8084h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f8085i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final androidx.p000activity.o0 f8086j = new b(false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f8087k = new AtomicInteger();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map<String, BackStackState> f8088l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Map<String, Bundle> f8089m = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Map<String, n> f8090n = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ArrayList<o> f8091o = new ArrayList<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final z f8092p = new z(this);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final CopyOnWriteArrayList<h0> f8093q = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final t4.b<Configuration> f8094r = new t4.b() { // from class: androidx.fragment.app.a0
        @Override // t4.b
        public final void accept(Object obj) {
            FragmentManager.e(this.f8157a, (Configuration) obj);
        }
    };

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final t4.b<Integer> f8095s = new t4.b() { // from class: androidx.fragment.app.b0
        @Override // t4.b
        public final void accept(Object obj) {
            FragmentManager.a(this.f8160a, (Integer) obj);
        }
    };

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final t4.b<androidx.core.app.j> f8096t = new t4.b() { // from class: androidx.fragment.app.c0
        @Override // t4.b
        public final void accept(Object obj) {
            FragmentManager.d(this.f8164a, (androidx.core.app.j) obj);
        }
    };

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final t4.b<androidx.core.app.v> f8097u = new t4.b() { // from class: androidx.fragment.app.d0
        @Override // t4.b
        public final void accept(Object obj) {
            FragmentManager.c(this.f8211a, (androidx.core.app.v) obj);
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final androidx.core.view.v f8098v = new c();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f8099w = -1;
    private v B = null;
    private v C = new d();
    private w0 D = null;
    private w0 E = new e();
    ArrayDeque<LaunchedFragmentInfo> I = new ArrayDeque<>();
    private Runnable T = new f();

    class a implements g.a<Map<String, Boolean>> {
        a() {
        }

        @Override // g.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Map<String, Boolean> map) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                iArr[i6] = ((Boolean) arrayList.get(i6)).booleanValue() ? 0 : -1;
            }
            LaunchedFragmentInfo launchedFragmentInfoPollFirst = FragmentManager.this.I.pollFirst();
            if (launchedFragmentInfoPollFirst == null) {
                toString();
                return;
            }
            String str = launchedFragmentInfoPollFirst.f8103a;
            int i7 = launchedFragmentInfoPollFirst.f8104b;
            Fragment fragmentI = FragmentManager.this.f8079c.i(str);
            if (fragmentI == null) {
                return;
            }
            fragmentI.onRequestPermissionsResult(i7, strArr, iArr);
        }
    }

    class b extends androidx.p000activity.o0 {
        b(boolean z6) {
            super(z6);
        }

        @Override // androidx.p000activity.o0
        public void handleOnBackCancelled() {
            if (FragmentManager.S0(3)) {
                boolean z6 = FragmentManager.V;
                Objects.toString(FragmentManager.this);
            }
            if (FragmentManager.V) {
                FragmentManager.this.s();
                FragmentManager.this.f8084h = null;
            }
        }

        @Override // androidx.p000activity.o0
        public void handleOnBackPressed() {
            if (FragmentManager.S0(3)) {
                boolean z6 = FragmentManager.V;
                Objects.toString(FragmentManager.this);
            }
            FragmentManager.this.O0();
        }

        @Override // androidx.p000activity.o0
        public void handleOnBackProgressed(BackEventCompat backEventCompat) {
            if (FragmentManager.S0(2)) {
                boolean z6 = FragmentManager.V;
                Objects.toString(FragmentManager.this);
            }
            FragmentManager fragmentManager = FragmentManager.this;
            if (fragmentManager.f8084h != null) {
                Iterator<v0> it = fragmentManager.A(new ArrayList<>(Collections.singletonList(FragmentManager.this.f8084h)), 0, 1).iterator();
                while (it.hasNext()) {
                    it.next().y(backEventCompat);
                }
                Iterator<o> it2 = FragmentManager.this.f8091o.iterator();
                while (it2.hasNext()) {
                    it2.next().onBackStackChangeProgressed(backEventCompat);
                }
            }
        }

        @Override // androidx.p000activity.o0
        public void handleOnBackStarted(BackEventCompat backEventCompat) {
            if (FragmentManager.S0(3)) {
                boolean z6 = FragmentManager.V;
                Objects.toString(FragmentManager.this);
            }
            if (FragmentManager.V) {
                FragmentManager.this.d0();
                FragmentManager.this.r1();
            }
        }
    }

    class c implements androidx.core.view.v {
        c() {
        }

        @Override // androidx.core.view.v
        public void a(Menu menu, MenuInflater menuInflater) {
            FragmentManager.this.I(menu, menuInflater);
        }

        @Override // androidx.core.view.v
        public void b(Menu menu) {
            FragmentManager.this.Q(menu);
        }

        @Override // androidx.core.view.v
        public void c(Menu menu) {
            FragmentManager.this.U(menu);
        }

        @Override // androidx.core.view.v
        public boolean d(MenuItem menuItem) {
            return FragmentManager.this.P(menuItem);
        }
    }

    class d extends v {
        d() {
        }

        @Override // androidx.fragment.app.v
        public Fragment a(ClassLoader classLoader, String str) {
            return FragmentManager.this.F0().b(FragmentManager.this.F0().getContext(), str, null);
        }
    }

    class e implements w0 {
        e() {
        }

        @Override // androidx.fragment.app.w0
        public v0 a(ViewGroup viewGroup) {
            return new androidx.fragment.app.d(viewGroup);
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentManager.this.g0(true);
        }
    }

    class g implements androidx.p001lifecycle.b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f8111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i0 f8112b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.p001lifecycle.u f8113c;

        g(String str, i0 i0Var, androidx.p001lifecycle.u uVar) {
            this.f8111a = str;
            this.f8112b = i0Var;
            this.f8113c = uVar;
        }

        @Override // androidx.p001lifecycle.b0
        public void onStateChanged(androidx.p001lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
            Bundle bundle;
            if (aVar == androidx.lifecycle.u.a.ON_START && (bundle = (Bundle) FragmentManager.this.f8089m.get(this.f8111a)) != null) {
                this.f8112b.a(this.f8111a, bundle);
                FragmentManager.this.x(this.f8111a);
            }
            if (aVar == androidx.lifecycle.u.a.ON_DESTROY) {
                this.f8113c.d(this);
                FragmentManager.this.f8090n.remove(this.f8111a);
            }
        }
    }

    class h implements h0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f8115a;

        h(Fragment fragment) {
            this.f8115a = fragment;
        }

        @Override // androidx.fragment.app.h0
        public void a(FragmentManager fragmentManager, Fragment fragment) {
            this.f8115a.onAttachFragment(fragment);
        }
    }

    class i implements g.a<ActivityResult> {
        i() {
        }

        @Override // g.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ActivityResult activityResult) {
            LaunchedFragmentInfo launchedFragmentInfoPollLast = FragmentManager.this.I.pollLast();
            if (launchedFragmentInfoPollLast == null) {
                toString();
                return;
            }
            String str = launchedFragmentInfoPollLast.f8103a;
            int i6 = launchedFragmentInfoPollLast.f8104b;
            Fragment fragmentI = FragmentManager.this.f8079c.i(str);
            if (fragmentI == null) {
                return;
            }
            fragmentI.onActivityResult(i6, activityResult.getResultCode(), activityResult.getData());
        }
    }

    class j implements g.a<ActivityResult> {
        j() {
        }

        @Override // g.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ActivityResult activityResult) {
            LaunchedFragmentInfo launchedFragmentInfoPollFirst = FragmentManager.this.I.pollFirst();
            if (launchedFragmentInfoPollFirst == null) {
                toString();
                return;
            }
            String str = launchedFragmentInfoPollFirst.f8103a;
            int i6 = launchedFragmentInfoPollFirst.f8104b;
            Fragment fragmentI = FragmentManager.this.f8079c.i(str);
            if (fragmentI == null) {
                return;
            }
            fragmentI.onActivityResult(i6, activityResult.getResultCode(), activityResult.getData());
        }
    }

    public interface k {
        int getId();
    }

    static class l extends h.a<IntentSenderRequest, ActivityResult> {
        l() {
        }

        @Override // h.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(Context context, IntentSenderRequest intentSenderRequest) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent fillInIntent = intentSenderRequest.getFillInIntent();
            if (fillInIntent != null && (bundleExtra = fillInIntent.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                fillInIntent.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (fillInIntent.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    intentSenderRequest = new IntentSenderRequest.a(intentSenderRequest.getIntentSender()).b(null).c(intentSenderRequest.getFlagsValues(), intentSenderRequest.getFlagsMask()).a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
            if (FragmentManager.S0(2)) {
                intent.toString();
            }
            return intent;
        }

        @Override // h.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public ActivityResult c(int i6, Intent intent) {
            return new ActivityResult(i6, intent);
        }
    }

    public static abstract class m {
        @Deprecated
        public void a(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void b(FragmentManager fragmentManager, Fragment fragment, Context context) {
        }

        public void c(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void d(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void e(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void f(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void g(FragmentManager fragmentManager, Fragment fragment, Context context) {
        }

        public void h(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void i(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void j(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void k(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void l(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void m(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) {
        }

        public void n(FragmentManager fragmentManager, Fragment fragment) {
        }
    }

    private static class n implements i0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.p001lifecycle.u f8119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final i0 f8120b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.p001lifecycle.b0 f8121c;

        n(androidx.p001lifecycle.u uVar, i0 i0Var, androidx.p001lifecycle.b0 b0Var) {
            this.f8119a = uVar;
            this.f8120b = i0Var;
            this.f8121c = b0Var;
        }

        @Override // androidx.fragment.app.i0
        public void a(String str, Bundle bundle) {
            this.f8120b.a(str, bundle);
        }

        public boolean b(androidx.lifecycle.u.b bVar) {
            return this.f8119a.getCom.baidu.location.LocationConst.HDYawConst.KEY_HD_YAW_STATE java.lang.String().isAtLeast(bVar);
        }

        public void c() {
            this.f8119a.d(this.f8121c);
        }
    }

    public interface o {
        default void onBackStackChangeCancelled() {
        }

        default void onBackStackChangeCommitted(Fragment fragment, boolean z6) {
        }

        default void onBackStackChangeProgressed(BackEventCompat backEventCompat) {
        }

        default void onBackStackChangeStarted(Fragment fragment, boolean z6) {
        }

        void onBackStackChanged();
    }

    interface p {
        boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2);
    }

    private class q implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f8122a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f8123b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f8124c;

        q(String str, int i6, int i7) {
            this.f8122a = str;
            this.f8123b = i6;
            this.f8124c = i7;
        }

        @Override // androidx.fragment.app.FragmentManager.p
        public boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
            Fragment fragment = FragmentManager.this.A;
            if (fragment == null || this.f8123b >= 0 || this.f8122a != null || !fragment.getChildFragmentManager().l1()) {
                return FragmentManager.this.p1(arrayList, arrayList2, this.f8122a, this.f8123b, this.f8124c);
            }
            return false;
        }
    }

    class r implements p {
        r() {
        }

        @Override // androidx.fragment.app.FragmentManager.p
        public boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
            boolean zQ1 = FragmentManager.this.q1(arrayList, arrayList2);
            FragmentManager fragmentManager = FragmentManager.this;
            fragmentManager.f8085i = true;
            if (!fragmentManager.f8091o.isEmpty() && arrayList.size() > 0) {
                boolean zBooleanValue = arrayList2.get(arrayList.size() - 1).booleanValue();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator<androidx.fragment.app.a> it = arrayList.iterator();
                while (it.hasNext()) {
                    linkedHashSet.addAll(FragmentManager.this.t0(it.next()));
                }
                for (o oVar : FragmentManager.this.f8091o) {
                    Iterator it2 = linkedHashSet.iterator();
                    while (it2.hasNext()) {
                        oVar.onBackStackChangeStarted((Fragment) it2.next(), zBooleanValue);
                    }
                }
            }
            return zQ1;
        }
    }

    private class s implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f8127a;

        s(String str) {
            this.f8127a = str;
        }

        @Override // androidx.fragment.app.FragmentManager.p
        public boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
            return FragmentManager.this.A1(arrayList, arrayList2, this.f8127a);
        }
    }

    private class t implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f8129a;

        t(String str) {
            this.f8129a = str;
        }

        @Override // androidx.fragment.app.FragmentManager.p
        public boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
            return FragmentManager.this.F1(arrayList, arrayList2, this.f8129a);
        }
    }

    private ViewGroup B0(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId > 0 && this.f8101y.d()) {
            View viewC = this.f8101y.c(fragment.mContainerId);
            if (viewC instanceof ViewGroup) {
                return (ViewGroup) viewC;
            }
        }
        return null;
    }

    static int C1(int i6) {
        if (i6 == 4097) {
            return 8194;
        }
        if (i6 == 8194) {
            return 4097;
        }
        if (i6 == 8197) {
            return 4100;
        }
        if (i6 != 4099) {
            return i6 != 4100 ? 0 : 8197;
        }
        return 4099;
    }

    static Fragment M0(View view) {
        Object tag = view.getTag(l5.b.f19764a);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    private void N1(Fragment fragment) {
        ViewGroup viewGroupB0 = B0(fragment);
        if (viewGroupB0 == null || fragment.getEnterAnim() + fragment.getExitAnim() + fragment.getPopEnterAnim() + fragment.getPopExitAnim() <= 0) {
            return;
        }
        if (viewGroupB0.getTag(l5.b.f19766c) == null) {
            viewGroupB0.setTag(l5.b.f19766c, fragment);
        }
        ((Fragment) viewGroupB0.getTag(l5.b.f19766c)).setPopDirection(fragment.getPopDirection());
    }

    private void P1() {
        Iterator<j0> it = this.f8079c.k().iterator();
        while (it.hasNext()) {
            g1(it.next());
        }
    }

    private void Q1(RuntimeException runtimeException) {
        runtimeException.getMessage();
        PrintWriter printWriter = new PrintWriter(new s0("FragmentManager"));
        w<?> wVar = this.f8100x;
        try {
            if (wVar != null) {
                wVar.i("  ", null, printWriter, new String[0]);
            } else {
                c0("  ", null, printWriter, new String[0]);
            }
            throw runtimeException;
        } catch (Exception unused) {
            throw runtimeException;
        }
    }

    private void R(Fragment fragment) {
        if (fragment == null || !fragment.equals(l0(fragment.mWho))) {
            return;
        }
        fragment.performPrimaryNavigationFragmentChanged();
    }

    public static boolean S0(int i6) {
        return U || Log.isLoggable("FragmentManager", i6);
    }

    private void S1() {
        synchronized (this.f8077a) {
            try {
                if (!this.f8077a.isEmpty()) {
                    this.f8086j.setEnabled(true);
                    if (S0(3)) {
                        toString();
                    }
                } else {
                    boolean z6 = x0() > 0 && X0(this.f8102z);
                    if (S0(3)) {
                        toString();
                    }
                    this.f8086j.setEnabled(z6);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean T0(Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.t();
    }

    private boolean U0() {
        Fragment fragment = this.f8102z;
        if (fragment == null) {
            return true;
        }
        return fragment.isAdded() && this.f8102z.getParentFragmentManager().U0();
    }

    private void Y(int i6) {
        try {
            this.f8078b = true;
            this.f8079c.d(i6);
            d1(i6, false);
            Iterator<v0> it = z().iterator();
            while (it.hasNext()) {
                it.next().q();
            }
            this.f8078b = false;
            g0(true);
        } catch (Throwable th) {
            this.f8078b = false;
            throw th;
        }
    }

    public static /* synthetic */ void a(FragmentManager fragmentManager, Integer num) {
        if (fragmentManager.U0() && num.intValue() == 80) {
            fragmentManager.L(false);
        }
    }

    private void b0() {
        if (this.N) {
            this.N = false;
            P1();
        }
    }

    public static /* synthetic */ void c(FragmentManager fragmentManager, androidx.core.app.v vVar) {
        if (fragmentManager.U0()) {
            fragmentManager.T(vVar.getIsInPictureInPictureMode(), false);
        }
    }

    public static /* synthetic */ void d(FragmentManager fragmentManager, androidx.core.app.j jVar) {
        if (fragmentManager.U0()) {
            fragmentManager.M(jVar.getIsInMultiWindowMode(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0() {
        Iterator<v0> it = z().iterator();
        while (it.hasNext()) {
            it.next().q();
        }
    }

    public static /* synthetic */ void e(FragmentManager fragmentManager, Configuration configuration) {
        if (fragmentManager.U0()) {
            fragmentManager.F(configuration, false);
        }
    }

    private void f0(boolean z6) {
        if (this.f8078b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f8100x == null) {
            if (!this.M) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f8100x.getHandler().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z6) {
            u();
        }
        if (this.O == null) {
            this.O = new ArrayList<>();
            this.P = new ArrayList<>();
        }
    }

    private static void i0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i6, int i7) {
        while (i6 < i7) {
            androidx.fragment.app.a aVar = arrayList.get(i6);
            if (arrayList2.get(i6).booleanValue()) {
                aVar.C(-1);
                aVar.I();
            } else {
                aVar.C(1);
                aVar.H();
            }
            i6++;
        }
    }

    private void j0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i6, int i7) {
        boolean z6 = arrayList.get(i6).f8271r;
        ArrayList<Fragment> arrayList3 = this.Q;
        if (arrayList3 == null) {
            this.Q = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.Q.addAll(this.f8079c.o());
        Fragment fragmentJ0 = J0();
        boolean z7 = false;
        for (int i8 = i6; i8 < i7; i8++) {
            androidx.fragment.app.a aVar = arrayList.get(i8);
            fragmentJ0 = !arrayList2.get(i8).booleanValue() ? aVar.J(this.Q, fragmentJ0) : aVar.M(this.Q, fragmentJ0);
            z7 = z7 || aVar.f8262i;
        }
        this.Q.clear();
        if (!z6 && this.f8099w >= 1) {
            for (int i9 = i6; i9 < i7; i9++) {
                Iterator<m0.a> it = arrayList.get(i9).f8256c.iterator();
                while (it.hasNext()) {
                    Fragment fragment = it.next().f8274b;
                    if (fragment != null && fragment.mFragmentManager != null) {
                        this.f8079c.r(B(fragment));
                    }
                }
            }
        }
        i0(arrayList, arrayList2, i6, i7);
        boolean zBooleanValue = arrayList2.get(i7 - 1).booleanValue();
        if (z7 && !this.f8091o.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<androidx.fragment.app.a> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(t0(it2.next()));
            }
            if (this.f8084h == null) {
                for (o oVar : this.f8091o) {
                    Iterator it3 = linkedHashSet.iterator();
                    while (it3.hasNext()) {
                        oVar.onBackStackChangeStarted((Fragment) it3.next(), zBooleanValue);
                    }
                }
                for (o oVar2 : this.f8091o) {
                    Iterator it4 = linkedHashSet.iterator();
                    while (it4.hasNext()) {
                        oVar2.onBackStackChangeCommitted((Fragment) it4.next(), zBooleanValue);
                    }
                }
            }
        }
        for (int i10 = i6; i10 < i7; i10++) {
            androidx.fragment.app.a aVar2 = arrayList.get(i10);
            if (zBooleanValue) {
                for (int size = aVar2.f8256c.size() - 1; size >= 0; size--) {
                    Fragment fragment2 = aVar2.f8256c.get(size).f8274b;
                    if (fragment2 != null) {
                        B(fragment2).m();
                    }
                }
            } else {
                Iterator<m0.a> it5 = aVar2.f8256c.iterator();
                while (it5.hasNext()) {
                    Fragment fragment3 = it5.next().f8274b;
                    if (fragment3 != null) {
                        B(fragment3).m();
                    }
                }
            }
        }
        d1(this.f8099w, true);
        for (v0 v0Var : A(arrayList, i6, i7)) {
            v0Var.B(zBooleanValue);
            v0Var.x();
            v0Var.n();
        }
        while (i6 < i7) {
            androidx.fragment.app.a aVar3 = arrayList.get(i6);
            if (arrayList2.get(i6).booleanValue() && aVar3.f8155v >= 0) {
                aVar3.f8155v = -1;
            }
            aVar3.L();
            i6++;
        }
        if (z7) {
            y1();
        }
    }

    private int m0(String str, int i6, boolean z6) {
        if (this.f8080d.isEmpty()) {
            return -1;
        }
        if (str == null && i6 < 0) {
            if (z6) {
                return 0;
            }
            return this.f8080d.size() - 1;
        }
        int size = this.f8080d.size() - 1;
        while (size >= 0) {
            androidx.fragment.app.a aVar = this.f8080d.get(size);
            if ((str != null && str.equals(aVar.K())) || (i6 >= 0 && i6 == aVar.f8155v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z6) {
            if (size == this.f8080d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            androidx.fragment.app.a aVar2 = this.f8080d.get(size - 1);
            if ((str == null || !str.equals(aVar2.K())) && (i6 < 0 || i6 != aVar2.f8155v)) {
                break;
            }
            size--;
        }
        return size;
    }

    private boolean o1(String str, int i6, int i7) {
        g0(false);
        f0(true);
        Fragment fragment = this.A;
        if (fragment != null && i6 < 0 && str == null && fragment.getChildFragmentManager().l1()) {
            return true;
        }
        boolean zP1 = p1(this.O, this.P, str, i6, i7);
        if (zP1) {
            this.f8078b = true;
            try {
                w1(this.O, this.P);
                v();
            } catch (Throwable th) {
                v();
                throw th;
            }
        }
        S1();
        b0();
        this.f8079c.b();
        return zP1;
    }

    static FragmentManager q0(View view) {
        androidx.fragment.app.r rVar;
        Fragment fragmentR0 = r0(view);
        if (fragmentR0 != null) {
            if (fragmentR0.isAdded()) {
                return fragmentR0.getChildFragmentManager();
            }
            throw new IllegalStateException("The Fragment " + fragmentR0 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                rVar = null;
                break;
            }
            if (context instanceof androidx.fragment.app.r) {
                rVar = (androidx.fragment.app.r) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (rVar != null) {
            return rVar.getSupportFragmentManager();
        }
        throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
    }

    static Fragment r0(View view) {
        while (view != null) {
            Fragment fragmentM0 = M0(view);
            if (fragmentM0 != null) {
                return fragmentM0;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    private void s0() {
        Iterator<v0> it = z().iterator();
        while (it.hasNext()) {
            it.next().r();
        }
    }

    private void u() {
        if (Z0()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    private boolean u0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this.f8077a) {
            if (this.f8077a.isEmpty()) {
                return false;
            }
            try {
                int size = this.f8077a.size();
                boolean zA = false;
                for (int i6 = 0; i6 < size; i6++) {
                    zA |= this.f8077a.get(i6).a(arrayList, arrayList2);
                }
                this.f8077a.clear();
                this.f8100x.getHandler().removeCallbacks(this.T);
                return zA;
            } catch (Throwable th) {
                this.f8077a.clear();
                this.f8100x.getHandler().removeCallbacks(this.T);
                throw th;
            }
        }
    }

    private void v() {
        this.f8078b = false;
        this.P.clear();
        this.O.clear();
    }

    private void w() {
        boolean zN;
        w<?> wVar = this.f8100x;
        if (wVar instanceof x1) {
            zN = this.f8079c.p().N();
        } else {
            zN = wVar.getContext() instanceof Activity ? !((Activity) this.f8100x.getContext()).isChangingConfigurations() : true;
        }
        if (zN) {
            Iterator<BackStackState> it = this.f8088l.values().iterator();
            while (it.hasNext()) {
                Iterator<String> it2 = it.next().f8029a.iterator();
                while (it2.hasNext()) {
                    this.f8079c.p().G(it2.next(), false);
                }
            }
        }
    }

    private void w1(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i6 = 0;
        int i7 = 0;
        while (i6 < size) {
            if (!arrayList.get(i6).f8271r) {
                if (i7 != i6) {
                    j0(arrayList, arrayList2, i7, i6);
                }
                i7 = i6 + 1;
                if (arrayList2.get(i6).booleanValue()) {
                    while (i7 < size && arrayList2.get(i7).booleanValue() && !arrayList.get(i7).f8271r) {
                        i7++;
                    }
                }
                j0(arrayList, arrayList2, i6, i7);
                i6 = i7 - 1;
            }
            i6++;
        }
        if (i7 != size) {
            j0(arrayList, arrayList2, i7, size);
        }
    }

    private g0 y0(Fragment fragment) {
        return this.R.J(fragment);
    }

    private void y1() {
        for (int i6 = 0; i6 < this.f8091o.size(); i6++) {
            this.f8091o.get(i6).onBackStackChanged();
        }
    }

    private Set<v0> z() {
        HashSet hashSet = new HashSet();
        Iterator<j0> it = this.f8079c.k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = it.next().k().mContainer;
            if (viewGroup != null) {
                hashSet.add(v0.v(viewGroup, K0()));
            }
        }
        return hashSet;
    }

    Set<v0> A(ArrayList<androidx.fragment.app.a> arrayList, int i6, int i7) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i6 < i7) {
            Iterator<m0.a> it = arrayList.get(i6).f8256c.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().f8274b;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSet.add(v0.u(viewGroup, this));
                }
            }
            i6++;
        }
        return hashSet;
    }

    public Fragment A0(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment fragmentL0 = l0(string);
        if (fragmentL0 == null) {
            Q1(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        }
        return fragmentL0;
    }

    boolean A1(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, String str) {
        BackStackState backStackStateRemove = this.f8088l.remove(str);
        if (backStackStateRemove == null) {
            return false;
        }
        HashMap map = new HashMap();
        for (androidx.fragment.app.a aVar : arrayList) {
            if (aVar.f8156w) {
                Iterator<m0.a> it = aVar.f8256c.iterator();
                while (it.hasNext()) {
                    Fragment fragment = it.next().f8274b;
                    if (fragment != null) {
                        map.put(fragment.mWho, fragment);
                    }
                }
            }
        }
        Iterator<androidx.fragment.app.a> it2 = backStackStateRemove.a(this, map).iterator();
        while (true) {
            boolean z6 = false;
            while (it2.hasNext()) {
                if (it2.next().a(arrayList, arrayList2) || z6) {
                    z6 = true;
                }
            }
            return z6;
        }
    }

    j0 B(Fragment fragment) {
        j0 j0VarN = this.f8079c.n(fragment.mWho);
        if (j0VarN != null) {
            return j0VarN;
        }
        j0 j0Var = new j0(this.f8092p, this.f8079c, fragment);
        j0Var.o(this.f8100x.getContext().getClassLoader());
        j0Var.t(this.f8099w);
        return j0Var;
    }

    void B1(Parcelable parcelable) {
        j0 j0Var;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f8100x.getContext().getClassLoader());
                this.f8089m.put(str.substring(7), bundle2);
            }
        }
        HashMap<String, Bundle> map = new HashMap<>();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f8100x.getContext().getClassLoader());
                map.put(str2.substring(9), bundle);
            }
        }
        this.f8079c.x(map);
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle3.getParcelable(LocationConst.HDYawConst.KEY_HD_YAW_STATE);
        if (fragmentManagerState == null) {
            return;
        }
        this.f8079c.v();
        Iterator<String> it = fragmentManagerState.f8131a.iterator();
        while (it.hasNext()) {
            Bundle bundleB = this.f8079c.B(it.next(), null);
            if (bundleB != null) {
                Fragment fragmentI = this.R.I(((FragmentState) bundleB.getParcelable(LocationConst.HDYawConst.KEY_HD_YAW_STATE)).f8140b);
                if (fragmentI != null) {
                    if (S0(2)) {
                        fragmentI.toString();
                    }
                    j0Var = new j0(this.f8092p, this.f8079c, fragmentI, bundleB);
                } else {
                    j0Var = new j0(this.f8092p, this.f8079c, this.f8100x.getContext().getClassLoader(), C0(), bundleB);
                }
                Fragment fragmentK = j0Var.k();
                fragmentK.mSavedFragmentState = bundleB;
                fragmentK.mFragmentManager = this;
                if (S0(2)) {
                    fragmentK.toString();
                }
                j0Var.o(this.f8100x.getContext().getClassLoader());
                this.f8079c.r(j0Var);
                j0Var.t(this.f8099w);
            }
        }
        for (Fragment fragment : this.R.L()) {
            if (!this.f8079c.c(fragment.mWho)) {
                if (S0(2)) {
                    fragment.toString();
                    Objects.toString(fragmentManagerState.f8131a);
                }
                this.R.O(fragment);
                fragment.mFragmentManager = this;
                j0 j0Var2 = new j0(this.f8092p, this.f8079c, fragment);
                j0Var2.t(1);
                j0Var2.m();
                fragment.mRemoving = true;
                j0Var2.m();
            }
        }
        this.f8079c.w(fragmentManagerState.f8132b);
        if (fragmentManagerState.f8133c != null) {
            this.f8080d = new ArrayList<>(fragmentManagerState.f8133c.length);
            int i6 = 0;
            while (true) {
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.f8133c;
                if (i6 >= backStackRecordStateArr.length) {
                    break;
                }
                androidx.fragment.app.a aVarB = backStackRecordStateArr[i6].b(this);
                if (S0(2)) {
                    int i7 = aVarB.f8155v;
                    aVarB.toString();
                    PrintWriter printWriter = new PrintWriter(new s0("FragmentManager"));
                    aVarB.G("  ", printWriter, false);
                    printWriter.close();
                }
                this.f8080d.add(aVarB);
                i6++;
            }
        } else {
            this.f8080d = new ArrayList<>();
        }
        this.f8087k.set(fragmentManagerState.f8134d);
        String str3 = fragmentManagerState.f8135e;
        if (str3 != null) {
            Fragment fragmentL0 = l0(str3);
            this.A = fragmentL0;
            R(fragmentL0);
        }
        ArrayList<String> arrayList = fragmentManagerState.f8136f;
        if (arrayList != null) {
            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                this.f8088l.put(arrayList.get(i8), fragmentManagerState.f8137g.get(i8));
            }
        }
        this.I = new ArrayDeque<>(fragmentManagerState.f8138h);
    }

    void C(Fragment fragment) {
        if (S0(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (S0(2)) {
                fragment.toString();
            }
            this.f8079c.u(fragment);
            if (T0(fragment)) {
                this.J = true;
            }
            N1(fragment);
        }
    }

    public v C0() {
        v vVar = this.B;
        if (vVar != null) {
            return vVar;
        }
        Fragment fragment = this.f8102z;
        return fragment != null ? fragment.mFragmentManager.C0() : this.C;
    }

    void D() {
        this.K = false;
        this.L = false;
        this.R.P(false);
        Y(4);
    }

    l0 D0() {
        return this.f8079c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bundle D1() {
        BackStackRecordState[] backStackRecordStateArr;
        Bundle bundle = new Bundle();
        s0();
        d0();
        g0(true);
        this.K = true;
        this.R.P(true);
        ArrayList<String> arrayListY = this.f8079c.y();
        HashMap<String, Bundle> mapM = this.f8079c.m();
        if (mapM.isEmpty()) {
            S0(2);
            return bundle;
        }
        ArrayList<String> arrayListZ = this.f8079c.z();
        int size = this.f8080d.size();
        if (size > 0) {
            backStackRecordStateArr = new BackStackRecordState[size];
            for (int i6 = 0; i6 < size; i6++) {
                backStackRecordStateArr[i6] = new BackStackRecordState(this.f8080d.get(i6));
                if (S0(2)) {
                    Objects.toString(this.f8080d.get(i6));
                }
            }
        } else {
            backStackRecordStateArr = null;
        }
        FragmentManagerState fragmentManagerState = new FragmentManagerState();
        fragmentManagerState.f8131a = arrayListY;
        fragmentManagerState.f8132b = arrayListZ;
        fragmentManagerState.f8133c = backStackRecordStateArr;
        fragmentManagerState.f8134d = this.f8087k.get();
        Fragment fragment = this.A;
        if (fragment != null) {
            fragmentManagerState.f8135e = fragment.mWho;
        }
        fragmentManagerState.f8136f.addAll(this.f8088l.keySet());
        fragmentManagerState.f8137g.addAll(this.f8088l.values());
        fragmentManagerState.f8138h = new ArrayList<>(this.I);
        bundle.putParcelable(LocationConst.HDYawConst.KEY_HD_YAW_STATE, fragmentManagerState);
        for (String str : this.f8089m.keySet()) {
            bundle.putBundle("result_" + str, this.f8089m.get(str));
        }
        for (String str2 : mapM.keySet()) {
            bundle.putBundle("fragment_" + str2, mapM.get(str2));
        }
        return bundle;
    }

    void E() {
        this.K = false;
        this.L = false;
        this.R.P(false);
        Y(0);
    }

    public List<Fragment> E0() {
        return this.f8079c.o();
    }

    public void E1(String str) {
        e0(new t(str), false);
    }

    void F(Configuration configuration, boolean z6) {
        if (z6 && (this.f8100x instanceof androidx.core.content.c)) {
            Q1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.f8079c.o()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
                if (z6) {
                    fragment.mChildFragmentManager.F(configuration, true);
                }
            }
        }
    }

    public w<?> F0() {
        return this.f8100x;
    }

    boolean F1(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, String str) {
        int i6;
        int iM0 = m0(str, -1, true);
        if (iM0 < 0) {
            return false;
        }
        for (int i7 = iM0; i7 < this.f8080d.size(); i7++) {
            androidx.fragment.app.a aVar = this.f8080d.get(i7);
            if (!aVar.f8271r) {
                Q1(new IllegalArgumentException("saveBackStack(\"" + str + "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found " + aVar + " that did not use setReorderingAllowed(true)."));
            }
        }
        HashSet hashSet = new HashSet();
        for (int i8 = iM0; i8 < this.f8080d.size(); i8++) {
            androidx.fragment.app.a aVar2 = this.f8080d.get(i8);
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            for (m0.a aVar3 : aVar2.f8256c) {
                Fragment fragment = aVar3.f8274b;
                if (fragment != null) {
                    if (!aVar3.f8275c || (i6 = aVar3.f8273a) == 1 || i6 == 2 || i6 == 8) {
                        hashSet.add(fragment);
                        hashSet2.add(fragment);
                    }
                    int i9 = aVar3.f8273a;
                    if (i9 == 1 || i9 == 2) {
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
                sb.append(aVar2);
                sb.append(" that were previously added to the FragmentManager through a separate FragmentTransaction.");
                Q1(new IllegalArgumentException(sb.toString()));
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
                Q1(new IllegalArgumentException(sb2.toString()));
            }
            for (Fragment fragment3 : fragment2.mChildFragmentManager.v0()) {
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
        ArrayList arrayList4 = new ArrayList(this.f8080d.size() - iM0);
        for (int i10 = iM0; i10 < this.f8080d.size(); i10++) {
            arrayList4.add(null);
        }
        BackStackState backStackState = new BackStackState(arrayList3, arrayList4);
        for (int size = this.f8080d.size() - 1; size >= iM0; size--) {
            androidx.fragment.app.a aVarRemove = this.f8080d.remove(size);
            androidx.fragment.app.a aVar4 = new androidx.fragment.app.a(aVarRemove);
            aVar4.D();
            arrayList4.set(size - iM0, new BackStackRecordState(aVar4));
            aVarRemove.f8156w = true;
            arrayList.add(aVarRemove);
            arrayList2.add(Boolean.TRUE);
        }
        this.f8088l.put(str, backStackState);
        return true;
    }

    boolean G(MenuItem menuItem) {
        if (this.f8099w < 1) {
            return false;
        }
        for (Fragment fragment : this.f8079c.o()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    LayoutInflater.Factory2 G0() {
        return this.f8082f;
    }

    public Fragment.SavedState G1(Fragment fragment) {
        j0 j0VarN = this.f8079c.n(fragment.mWho);
        if (j0VarN == null || !j0VarN.k().equals(fragment)) {
            Q1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        return j0VarN.q();
    }

    void H() {
        this.K = false;
        this.L = false;
        this.R.P(false);
        Y(1);
    }

    z H0() {
        return this.f8092p;
    }

    void H1() {
        synchronized (this.f8077a) {
            try {
                if (this.f8077a.size() == 1) {
                    this.f8100x.getHandler().removeCallbacks(this.T);
                    this.f8100x.getHandler().post(this.T);
                    S1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean I(Menu menu, MenuInflater menuInflater) {
        if (this.f8099w < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z6 = false;
        for (Fragment fragment : this.f8079c.o()) {
            if (fragment != null && W0(fragment) && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z6 = true;
            }
        }
        if (this.f8081e != null) {
            for (int i6 = 0; i6 < this.f8081e.size(); i6++) {
                Fragment fragment2 = this.f8081e.get(i6);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f8081e = arrayList;
        return z6;
    }

    Fragment I0() {
        return this.f8102z;
    }

    void I1(Fragment fragment, boolean z6) {
        ViewGroup viewGroupB0 = B0(fragment);
        if (viewGroupB0 == null || !(viewGroupB0 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupB0).setDrawDisappearingViewsLast(!z6);
    }

    void J() {
        this.M = true;
        g0(true);
        d0();
        w();
        Y(-1);
        Object obj = this.f8100x;
        if (obj instanceof androidx.core.content.d) {
            ((androidx.core.content.d) obj).removeOnTrimMemoryListener(this.f8095s);
        }
        Object obj2 = this.f8100x;
        if (obj2 instanceof androidx.core.content.c) {
            ((androidx.core.content.c) obj2).removeOnConfigurationChangedListener(this.f8094r);
        }
        Object obj3 = this.f8100x;
        if (obj3 instanceof androidx.core.app.r) {
            ((androidx.core.app.r) obj3).removeOnMultiWindowModeChangedListener(this.f8096t);
        }
        Object obj4 = this.f8100x;
        if (obj4 instanceof androidx.core.app.s) {
            ((androidx.core.app.s) obj4).removeOnPictureInPictureModeChangedListener(this.f8097u);
        }
        Object obj5 = this.f8100x;
        if ((obj5 instanceof androidx.core.view.q) && this.f8102z == null) {
            ((androidx.core.view.q) obj5).removeMenuProvider(this.f8098v);
        }
        this.f8100x = null;
        this.f8101y = null;
        this.f8102z = null;
        if (this.f8083g != null) {
            this.f8086j.remove();
            this.f8083g = null;
        }
        g.b<Intent> bVar = this.F;
        if (bVar != null) {
            bVar.c();
            this.G.c();
            this.H.c();
        }
    }

    public Fragment J0() {
        return this.A;
    }

    public final void J1(String str, Bundle bundle) {
        n nVar = this.f8090n.get(str);
        if (nVar == null || !nVar.b(androidx.lifecycle.u.b.STARTED)) {
            this.f8089m.put(str, bundle);
        } else {
            nVar.a(str, bundle);
        }
        if (S0(2)) {
            Objects.toString(bundle);
        }
    }

    void K() {
        Y(1);
    }

    w0 K0() {
        w0 w0Var = this.D;
        if (w0Var != null) {
            return w0Var;
        }
        Fragment fragment = this.f8102z;
        return fragment != null ? fragment.mFragmentManager.K0() : this.E;
    }

    public final void K1(String str, androidx.p001lifecycle.e0 e0Var, i0 i0Var) {
        androidx.p001lifecycle.u lifecycle = e0Var.getLifecycle();
        if (lifecycle.getCom.baidu.location.LocationConst.HDYawConst.KEY_HD_YAW_STATE java.lang.String() == androidx.lifecycle.u.b.DESTROYED) {
            return;
        }
        g gVar = new g(str, i0Var, lifecycle);
        n nVarPut = this.f8090n.put(str, new n(lifecycle, i0Var, gVar));
        if (nVarPut != null) {
            nVarPut.c();
        }
        if (S0(2)) {
            lifecycle.toString();
            Objects.toString(i0Var);
        }
        lifecycle.a(gVar);
    }

    void L(boolean z6) {
        if (z6 && (this.f8100x instanceof androidx.core.content.d)) {
            Q1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.f8079c.o()) {
            if (fragment != null) {
                fragment.performLowMemory();
                if (z6) {
                    fragment.mChildFragmentManager.L(true);
                }
            }
        }
    }

    public m5.c.C0248c L0() {
        return this.S;
    }

    void L1(Fragment fragment, androidx.lifecycle.u.b bVar) {
        if (fragment.equals(l0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    void M(boolean z6, boolean z7) {
        if (z7 && (this.f8100x instanceof androidx.core.app.r)) {
            Q1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.f8079c.o()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z6);
                if (z7) {
                    fragment.mChildFragmentManager.M(z6, true);
                }
            }
        }
    }

    void M1(Fragment fragment) {
        if (fragment == null || (fragment.equals(l0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this))) {
            Fragment fragment2 = this.A;
            this.A = fragment;
            R(fragment2);
            R(this.A);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    void N(Fragment fragment) {
        Iterator<h0> it = this.f8093q.iterator();
        while (it.hasNext()) {
            it.next().a(this, fragment);
        }
    }

    w1 N0(Fragment fragment) {
        return this.R.M(fragment);
    }

    void O() {
        for (Fragment fragment : this.f8079c.l()) {
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.O();
            }
        }
    }

    void O0() {
        g0(true);
        if (!V || this.f8084h == null) {
            if (this.f8086j.getIsEnabled()) {
                S0(3);
                l1();
                return;
            } else {
                S0(3);
                this.f8083g.l();
                return;
            }
        }
        if (!this.f8091o.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(t0(this.f8084h));
            for (o oVar : this.f8091o) {
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    oVar.onBackStackChangeCommitted((Fragment) it.next(), true);
                }
            }
        }
        Iterator<m0.a> it2 = this.f8084h.f8256c.iterator();
        while (it2.hasNext()) {
            Fragment fragment = it2.next().f8274b;
            if (fragment != null) {
                fragment.mTransitioning = false;
            }
        }
        Iterator<v0> it3 = A(new ArrayList<>(Collections.singletonList(this.f8084h)), 0, 1).iterator();
        while (it3.hasNext()) {
            it3.next().f();
        }
        this.f8084h = null;
        S1();
        if (S0(3)) {
            this.f8086j.getIsEnabled();
            toString();
        }
    }

    void O1(Fragment fragment) {
        if (S0(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    boolean P(MenuItem menuItem) {
        if (this.f8099w < 1) {
            return false;
        }
        for (Fragment fragment : this.f8079c.o()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    void P0(Fragment fragment) {
        if (S0(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        N1(fragment);
    }

    void Q(Menu menu) {
        if (this.f8099w < 1) {
            return;
        }
        for (Fragment fragment : this.f8079c.o()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    void Q0(Fragment fragment) {
        if (fragment.mAdded && T0(fragment)) {
            this.J = true;
        }
    }

    public boolean R0() {
        return this.M;
    }

    public void R1(m mVar) {
        this.f8092p.p(mVar);
    }

    void S() {
        Y(5);
    }

    void T(boolean z6, boolean z7) {
        if (z7 && (this.f8100x instanceof androidx.core.app.s)) {
            Q1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.f8079c.o()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z6);
                if (z7) {
                    fragment.mChildFragmentManager.T(z6, true);
                }
            }
        }
    }

    boolean U(Menu menu) {
        boolean z6 = false;
        if (this.f8099w < 1) {
            return false;
        }
        for (Fragment fragment : this.f8079c.o()) {
            if (fragment != null && W0(fragment) && fragment.performPrepareOptionsMenu(menu)) {
                z6 = true;
            }
        }
        return z6;
    }

    void V() {
        S1();
        R(this.A);
    }

    boolean V0(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.isHidden();
    }

    void W() {
        this.K = false;
        this.L = false;
        this.R.P(false);
        Y(7);
    }

    boolean W0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.isMenuVisible();
    }

    void X() {
        this.K = false;
        this.L = false;
        this.R.P(false);
        Y(5);
    }

    boolean X0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.mFragmentManager;
        return fragment.equals(fragmentManager.J0()) && X0(fragmentManager.f8102z);
    }

    boolean Y0(int i6) {
        return this.f8099w >= i6;
    }

    void Z() {
        this.L = true;
        this.R.P(true);
        Y(4);
    }

    public boolean Z0() {
        return this.K || this.L;
    }

    void a0() {
        Y(2);
    }

    void a1(Fragment fragment, String[] strArr, int i6) {
        if (this.H == null) {
            this.f8100x.l(fragment, strArr, i6);
            return;
        }
        this.I.addLast(new LaunchedFragmentInfo(fragment.mWho, i6));
        this.H.a(strArr);
    }

    void b1(Fragment fragment, Intent intent, int i6, Bundle bundle) {
        if (this.F == null) {
            this.f8100x.n(fragment, intent, i6, bundle);
            return;
        }
        this.I.addLast(new LaunchedFragmentInfo(fragment.mWho, i6));
        if (bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.F.a(intent);
    }

    public void c0(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String str2 = str + "    ";
        this.f8079c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList<Fragment> arrayList = this.f8081e;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i6 = 0; i6 < size; i6++) {
                Fragment fragment = this.f8081e.get(i6);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        int size2 = this.f8080d.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i7 = 0; i7 < size2; i7++) {
                androidx.fragment.app.a aVar = this.f8080d.get(i7);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i7);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.F(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f8087k.get());
        synchronized (this.f8077a) {
            try {
                int size3 = this.f8077a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i8 = 0; i8 < size3; i8++) {
                        p pVar = this.f8077a.get(i8);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i8);
                        printWriter.print(": ");
                        printWriter.println(pVar);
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
        printWriter.println(this.f8100x);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f8101y);
        if (this.f8102z != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f8102z);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f8099w);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.K);
        printWriter.print(" mStopped=");
        printWriter.print(this.L);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.M);
        if (this.J) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.J);
        }
    }

    void c1(Fragment fragment, IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9, Bundle bundle) throws IntentSender.SendIntentException {
        if (this.G == null) {
            this.f8100x.o(fragment, intentSender, i6, intent, i7, i8, i9, bundle);
            return;
        }
        if (bundle != null) {
            if (intent == null) {
                intent = new Intent();
                intent.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }
            if (S0(2)) {
                bundle.toString();
                intent.toString();
                Objects.toString(fragment);
            }
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        IntentSenderRequest intentSenderRequestA = new IntentSenderRequest.a(intentSender).b(intent).c(i8, i7).a();
        this.I.addLast(new LaunchedFragmentInfo(fragment.mWho, i6));
        if (S0(2)) {
            fragment.toString();
        }
        this.G.a(intentSenderRequestA);
    }

    void d1(int i6, boolean z6) {
        w<?> wVar;
        if (this.f8100x == null && i6 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z6 || i6 != this.f8099w) {
            this.f8099w = i6;
            this.f8079c.t();
            P1();
            if (this.J && (wVar = this.f8100x) != null && this.f8099w == 7) {
                wVar.p();
                this.J = false;
            }
        }
    }

    void e0(p pVar, boolean z6) {
        if (!z6) {
            if (this.f8100x == null) {
                if (!this.M) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            u();
        }
        synchronized (this.f8077a) {
            try {
                if (this.f8100x == null) {
                    if (!z6) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f8077a.add(pVar);
                    H1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void e1() {
        if (this.f8100x == null) {
            return;
        }
        this.K = false;
        this.L = false;
        this.R.P(false);
        for (Fragment fragment : this.f8079c.o()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    void f1(FragmentContainerView fragmentContainerView) {
        View view;
        for (j0 j0Var : this.f8079c.k()) {
            Fragment fragmentK = j0Var.k();
            if (fragmentK.mContainerId == fragmentContainerView.getId() && (view = fragmentK.mView) != null && view.getParent() == null) {
                fragmentK.mContainer = fragmentContainerView;
                j0Var.b();
            }
        }
    }

    boolean g0(boolean z6) {
        f0(z6);
        boolean z7 = false;
        while (u0(this.O, this.P)) {
            z7 = true;
            this.f8078b = true;
            try {
                w1(this.O, this.P);
                v();
            } catch (Throwable th) {
                v();
                throw th;
            }
        }
        S1();
        b0();
        this.f8079c.b();
        return z7;
    }

    void g1(j0 j0Var) {
        Fragment fragmentK = j0Var.k();
        if (fragmentK.mDeferStart) {
            if (this.f8078b) {
                this.N = true;
            } else {
                fragmentK.mDeferStart = false;
                j0Var.m();
            }
        }
    }

    void h0(p pVar, boolean z6) {
        if (z6 && (this.f8100x == null || this.M)) {
            return;
        }
        f0(z6);
        if (pVar.a(this.O, this.P)) {
            this.f8078b = true;
            try {
                w1(this.O, this.P);
                v();
            } catch (Throwable th) {
                v();
                throw th;
            }
        }
        S1();
        b0();
        this.f8079c.b();
    }

    public void h1() {
        e0(new q(null, -1, 0), false);
    }

    public void i1(int i6, int i7) {
        j1(i6, i7, false);
    }

    void j(androidx.fragment.app.a aVar) {
        this.f8080d.add(aVar);
    }

    void j1(int i6, int i7, boolean z6) {
        if (i6 >= 0) {
            e0(new q(null, i6, i7), z6);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i6);
    }

    j0 k(Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            m5.c.f(fragment, str);
        }
        if (S0(2)) {
            fragment.toString();
        }
        j0 j0VarB = B(fragment);
        fragment.mFragmentManager = this;
        this.f8079c.r(j0VarB);
        if (!fragment.mDetached) {
            this.f8079c.a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (T0(fragment)) {
                this.J = true;
            }
        }
        return j0VarB;
    }

    public boolean k0() {
        boolean zG0 = g0(true);
        s0();
        return zG0;
    }

    public void k1(String str, int i6) {
        e0(new q(str, -1, i6), false);
    }

    public void l(h0 h0Var) {
        this.f8093q.add(h0Var);
    }

    Fragment l0(String str) {
        return this.f8079c.f(str);
    }

    public boolean l1() {
        return o1(null, -1, 0);
    }

    public void m(o oVar) {
        this.f8091o.add(oVar);
    }

    public boolean m1(int i6, int i7) {
        if (i6 >= 0) {
            return o1(null, i6, i7);
        }
        throw new IllegalArgumentException("Bad id: " + i6);
    }

    void n(Fragment fragment) {
        this.R.E(fragment);
    }

    public Fragment n0(int i6) {
        return this.f8079c.g(i6);
    }

    public boolean n1(String str, int i6) {
        return o1(str, -1, i6);
    }

    int o() {
        return this.f8087k.getAndIncrement();
    }

    public Fragment o0(String str) {
        return this.f8079c.h(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void p(w<?> wVar, androidx.fragment.app.t tVar, Fragment fragment) {
        String str;
        androidx.p001lifecycle.e0 e0Var;
        if (this.f8100x != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f8100x = wVar;
        this.f8101y = tVar;
        this.f8102z = fragment;
        if (fragment != null) {
            l(new h(fragment));
        } else if (wVar instanceof h0) {
            l((h0) wVar);
        }
        if (this.f8102z != null) {
            S1();
        }
        if (wVar instanceof androidx.p000activity.v0) {
            androidx.p000activity.v0 v0Var = (androidx.p000activity.v0) wVar;
            androidx.p000activity.t0 onBackPressedDispatcher = v0Var.getOnBackPressedDispatcher();
            this.f8083g = onBackPressedDispatcher;
            if (fragment != null) {
                e0Var = v0Var;
                e0Var = fragment;
            }
            e0Var = v0Var;
            onBackPressedDispatcher.g(e0Var, this.f8086j);
        }
        if (fragment != null) {
            this.R = fragment.mFragmentManager.y0(fragment);
        } else if (wVar instanceof x1) {
            this.R = g0.K(((x1) wVar).getViewModelStore());
        } else {
            this.R = new g0(false);
        }
        this.R.P(Z0());
        this.f8079c.A(this.R);
        g9.j jVar = this.f8100x;
        if ((jVar instanceof g9.j) && fragment == null) {
            g9.g savedStateRegistry = jVar.getSavedStateRegistry();
            savedStateRegistry.c("android:support:fragments", new g9.g.b() { // from class: androidx.fragment.app.e0
                public final Bundle saveState() {
                    return this.f8213a.D1();
                }
            });
            Bundle bundleA = savedStateRegistry.a("android:support:fragments");
            if (bundleA != null) {
                B1(bundleA);
            }
        }
        Object obj = this.f8100x;
        if (obj instanceof g.f) {
            g.e activityResultRegistry = ((g.f) obj).getActivityResultRegistry();
            if (fragment != null) {
                str = fragment.mWho + ":";
            } else {
                str = "";
            }
            String str2 = "FragmentManager:" + str;
            this.F = activityResultRegistry.o(str2 + "StartActivityForResult", new h.i(), new i());
            this.G = activityResultRegistry.o(str2 + "StartIntentSenderForResult", new l(), new j());
            this.H = activityResultRegistry.o(str2 + "RequestPermissions", new h.g(), new a());
        }
        Object obj2 = this.f8100x;
        if (obj2 instanceof androidx.core.content.c) {
            ((androidx.core.content.c) obj2).addOnConfigurationChangedListener(this.f8094r);
        }
        Object obj3 = this.f8100x;
        if (obj3 instanceof androidx.core.content.d) {
            ((androidx.core.content.d) obj3).addOnTrimMemoryListener(this.f8095s);
        }
        Object obj4 = this.f8100x;
        if (obj4 instanceof androidx.core.app.r) {
            ((androidx.core.app.r) obj4).addOnMultiWindowModeChangedListener(this.f8096t);
        }
        Object obj5 = this.f8100x;
        if (obj5 instanceof androidx.core.app.s) {
            ((androidx.core.app.s) obj5).addOnPictureInPictureModeChangedListener(this.f8097u);
        }
        Object obj6 = this.f8100x;
        if ((obj6 instanceof androidx.core.view.q) && fragment == null) {
            ((androidx.core.view.q) obj6).addMenuProvider(this.f8098v);
        }
    }

    Fragment p0(String str) {
        return this.f8079c.i(str);
    }

    boolean p1(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, String str, int i6, int i7) {
        int iM0 = m0(str, i6, (i7 & 1) != 0);
        if (iM0 < 0) {
            return false;
        }
        for (int size = this.f8080d.size() - 1; size >= iM0; size--) {
            arrayList.add(this.f8080d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    void q(Fragment fragment) {
        if (S0(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.f8079c.a(fragment);
            if (S0(2)) {
                fragment.toString();
            }
            if (T0(fragment)) {
                this.J = true;
            }
        }
    }

    boolean q1(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        ArrayList<androidx.fragment.app.a> arrayList3 = this.f8080d;
        androidx.fragment.app.a aVar = arrayList3.get(arrayList3.size() - 1);
        this.f8084h = aVar;
        Iterator<m0.a> it = aVar.f8256c.iterator();
        while (it.hasNext()) {
            Fragment fragment = it.next().f8274b;
            if (fragment != null) {
                fragment.mTransitioning = true;
            }
        }
        return p1(arrayList, arrayList2, null, -1, 0);
    }

    public m0 r() {
        return new androidx.fragment.app.a(this);
    }

    void r1() {
        e0(new r(), false);
    }

    void s() {
        androidx.fragment.app.a aVar = this.f8084h;
        if (aVar != null) {
            aVar.f8154u = false;
            aVar.k();
            k0();
            Iterator<o> it = this.f8091o.iterator();
            while (it.hasNext()) {
                it.next().onBackStackChangeCancelled();
            }
        }
    }

    public void s1(Bundle bundle, String str, Fragment fragment) {
        if (fragment.mFragmentManager != this) {
            Q1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        bundle.putString(str, fragment.mWho);
    }

    boolean t() {
        boolean zT0 = false;
        for (Fragment fragment : this.f8079c.l()) {
            if (fragment != null) {
                zT0 = T0(fragment);
            }
            if (zT0) {
                return true;
            }
        }
        return false;
    }

    Set<Fragment> t0(androidx.fragment.app.a aVar) {
        HashSet hashSet = new HashSet();
        for (int i6 = 0; i6 < aVar.f8256c.size(); i6++) {
            Fragment fragment = aVar.f8256c.get(i6).f8274b;
            if (fragment != null && aVar.f8262i) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    public void t1(m mVar, boolean z6) {
        this.f8092p.o(mVar, z6);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.f8102z;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f8102z)));
            sb.append("}");
        } else {
            w<?> wVar = this.f8100x;
            if (wVar != null) {
                sb.append(wVar.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f8100x)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    void u1(Fragment fragment) {
        if (S0(2)) {
            Objects.toString(fragment);
            int i6 = fragment.mBackStackNesting;
        }
        boolean zIsInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && zIsInBackStack) {
            return;
        }
        this.f8079c.u(fragment);
        if (T0(fragment)) {
            this.J = true;
        }
        fragment.mRemoving = true;
        N1(fragment);
    }

    List<Fragment> v0() {
        return this.f8079c.l();
    }

    public void v1(o oVar) {
        this.f8091o.remove(oVar);
    }

    public k w0(int i6) {
        if (i6 != this.f8080d.size()) {
            return this.f8080d.get(i6);
        }
        androidx.fragment.app.a aVar = this.f8084h;
        if (aVar != null) {
            return aVar;
        }
        throw new IndexOutOfBoundsException();
    }

    public final void x(String str) {
        this.f8089m.remove(str);
        S0(2);
    }

    public int x0() {
        return this.f8080d.size() + (this.f8084h != null ? 1 : 0);
    }

    void x1(Fragment fragment) {
        this.R.O(fragment);
    }

    public final void y(String str) {
        n nVarRemove = this.f8090n.remove(str);
        if (nVarRemove != null) {
            nVarRemove.c();
        }
        S0(2);
    }

    androidx.fragment.app.t z0() {
        return this.f8101y;
    }

    public void z1(String str) {
        e0(new s(str), false);
    }

    @SuppressLint({"BanParcelableUsage"})
    static class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f8103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8104b;

        class a implements Parcelable.Creator<LaunchedFragmentInfo> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo createFromParcel(Parcel parcel) {
                return new LaunchedFragmentInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo[] newArray(int i6) {
                return new LaunchedFragmentInfo[i6];
            }
        }

        LaunchedFragmentInfo(String str, int i6) {
            this.f8103a = str;
            this.f8104b = i6;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            parcel.writeString(this.f8103a);
            parcel.writeInt(this.f8104b);
        }

        LaunchedFragmentInfo(Parcel parcel) {
            this.f8103a = parcel.readString();
            this.f8104b = parcel.readInt();
        }
    }
}
