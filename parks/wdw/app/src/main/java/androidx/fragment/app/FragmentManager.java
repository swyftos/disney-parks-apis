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
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.core.app.MultiWindowModeChangedInfo;
import androidx.core.app.OnMultiWindowModeChangedProvider;
import androidx.core.app.OnPictureInPictureModeChangedProvider;
import androidx.core.app.PictureInPictureModeChangedInfo;
import androidx.view.w1;
import androidx.view.x1;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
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

/* JADX INFO: loaded from: classes13.dex */
public abstract class FragmentManager {
    private static boolean U = false;
    static boolean V = true;
    Fragment A;
    private g.c<Intent> F;
    private g.c<IntentSenderRequest> G;
    private g.c<String[]> H;
    private boolean J;
    private boolean K;
    private boolean L;
    private boolean M;
    private boolean N;
    private ArrayList<androidx.fragment.app.a> O;
    private ArrayList<Boolean> P;
    private ArrayList<Fragment> Q;
    private g0 R;
    private s5.c.C0301c S;
    private boolean b;
    private ArrayList<Fragment> e;
    private androidx.activity.t0 g;
    private w<?> x;
    private androidx.fragment.app.t y;
    private Fragment z;
    private final ArrayList<p> a = new ArrayList<>();
    private final m0 c = new m0();
    ArrayList<androidx.fragment.app.a> d = new ArrayList<>();
    private final y f = new y(this);
    androidx.fragment.app.a h = null;
    boolean i = false;
    private final androidx.activity.o0 j = new b(false);
    private final AtomicInteger k = new AtomicInteger();
    private final Map<String, BackStackState> l = Collections.synchronizedMap(new HashMap());
    private final Map<String, Bundle> m = Collections.synchronizedMap(new HashMap());
    private final Map<String, n> n = Collections.synchronizedMap(new HashMap());
    ArrayList<o> o = new ArrayList<>();
    private final z p = new z(this);
    private final CopyOnWriteArrayList<h0> q = new CopyOnWriteArrayList<>();
    private final x4.b<Configuration> r = new x4.b() { // from class: androidx.fragment.app.a0
        public final void accept(Object obj) {
            FragmentManager.e(this.a, (Configuration) obj);
        }
    };
    private final x4.b<Integer> s = new x4.b() { // from class: androidx.fragment.app.b0
        public final void accept(Object obj) {
            FragmentManager.a(this.a, (Integer) obj);
        }
    };
    private final x4.b<MultiWindowModeChangedInfo> t = new x4.b() { // from class: androidx.fragment.app.c0
        public final void accept(Object obj) {
            FragmentManager.d(this.a, (MultiWindowModeChangedInfo) obj);
        }
    };
    private final x4.b<PictureInPictureModeChangedInfo> u = new x4.b() { // from class: androidx.fragment.app.d0
        public final void accept(Object obj) {
            FragmentManager.c(this.a, (PictureInPictureModeChangedInfo) obj);
        }
    };
    private final androidx.core.view.w v = new c();
    int w = -1;
    private v B = null;
    private v C = new d();
    private x0 D = null;
    private x0 E = new e();
    ArrayDeque<LaunchedFragmentInfo> I = new ArrayDeque<>();
    private Runnable T = new f();

    class a implements g.a<Map<String, Boolean>> {
        a() {
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Map<String, Boolean> map) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i = 0; i < arrayList.size(); i++) {
                iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
            }
            LaunchedFragmentInfo launchedFragmentInfoPollFirst = FragmentManager.this.I.pollFirst();
            if (launchedFragmentInfoPollFirst == null) {
                toString();
                return;
            }
            String str = launchedFragmentInfoPollFirst.a;
            int i2 = launchedFragmentInfoPollFirst.b;
            Fragment fragmentI = FragmentManager.this.c.i(str);
            if (fragmentI == null) {
                return;
            }
            fragmentI.onRequestPermissionsResult(i2, strArr, iArr);
        }
    }

    class b extends androidx.activity.o0 {
        b(boolean z) {
            super(z);
        }

        public void handleOnBackCancelled() {
            if (FragmentManager.T0(3)) {
                boolean z = FragmentManager.V;
                Objects.toString(FragmentManager.this);
            }
            if (FragmentManager.V) {
                FragmentManager.this.s();
                FragmentManager.this.h = null;
            }
        }

        public void handleOnBackPressed() {
            if (FragmentManager.T0(3)) {
                boolean z = FragmentManager.V;
                Objects.toString(FragmentManager.this);
            }
            FragmentManager.this.P0();
        }

        public void handleOnBackProgressed(androidx.activity.e eVar) {
            if (FragmentManager.T0(2)) {
                boolean z = FragmentManager.V;
                Objects.toString(FragmentManager.this);
            }
            FragmentManager fragmentManager = FragmentManager.this;
            if (fragmentManager.h != null) {
                Iterator<w0> it = fragmentManager.z(new ArrayList<>(Collections.singletonList(FragmentManager.this.h)), 0, 1).iterator();
                while (it.hasNext()) {
                    it.next().y(eVar);
                }
                Iterator<o> it2 = FragmentManager.this.o.iterator();
                while (it2.hasNext()) {
                    it2.next().onBackStackChangeProgressed(eVar);
                }
            }
        }

        public void handleOnBackStarted(androidx.activity.e eVar) {
            if (FragmentManager.T0(3)) {
                boolean z = FragmentManager.V;
                Objects.toString(FragmentManager.this);
            }
            if (FragmentManager.V) {
                FragmentManager.this.d0();
                FragmentManager.this.s1();
            }
        }
    }

    class c implements androidx.core.view.w {
        c() {
        }

        public void a(Menu menu, MenuInflater menuInflater) {
            FragmentManager.this.H(menu, menuInflater);
        }

        public void b(Menu menu) {
            FragmentManager.this.P(menu);
        }

        public void c(Menu menu) {
            FragmentManager.this.T(menu);
        }

        public boolean d(MenuItem menuItem) {
            return FragmentManager.this.O(menuItem);
        }
    }

    class d extends v {
        d() {
        }

        @Override // androidx.fragment.app.v
        public Fragment a(ClassLoader classLoader, String str) {
            return FragmentManager.this.G0().b(FragmentManager.this.G0().getContext(), str, null);
        }
    }

    class e implements x0 {
        e() {
        }

        @Override // androidx.fragment.app.x0
        public w0 a(ViewGroup viewGroup) {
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

    class g implements androidx.view.b0 {
        final /* synthetic */ String a;
        final /* synthetic */ j0 b;
        final /* synthetic */ androidx.view.u c;

        g(String str, j0 j0Var, androidx.view.u uVar) {
            this.a = str;
            this.b = j0Var;
            this.c = uVar;
        }

        @Override // androidx.view.b0
        public void onStateChanged(androidx.view.e0 e0Var, androidx.lifecycle.u.a aVar) {
            Bundle bundle;
            if (aVar == androidx.lifecycle.u.a.ON_START && (bundle = (Bundle) FragmentManager.this.m.get(this.a)) != null) {
                this.b.a(this.a, bundle);
                FragmentManager.this.x(this.a);
            }
            if (aVar == androidx.lifecycle.u.a.ON_DESTROY) {
                this.c.d(this);
                FragmentManager.this.n.remove(this.a);
            }
        }
    }

    class h implements h0 {
        final /* synthetic */ Fragment a;

        h(Fragment fragment) {
            this.a = fragment;
        }

        @Override // androidx.fragment.app.h0
        public void a(FragmentManager fragmentManager, Fragment fragment) {
            this.a.onAttachFragment(fragment);
        }
    }

    class i implements g.a<ActivityResult> {
        i() {
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ActivityResult activityResult) {
            LaunchedFragmentInfo launchedFragmentInfoPollLast = FragmentManager.this.I.pollLast();
            if (launchedFragmentInfoPollLast == null) {
                toString();
                return;
            }
            String str = launchedFragmentInfoPollLast.a;
            int i = launchedFragmentInfoPollLast.b;
            Fragment fragmentI = FragmentManager.this.c.i(str);
            if (fragmentI == null) {
                return;
            }
            fragmentI.onActivityResult(i, activityResult.b(), activityResult.a());
        }
    }

    class j implements g.a<ActivityResult> {
        j() {
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ActivityResult activityResult) {
            LaunchedFragmentInfo launchedFragmentInfoPollFirst = FragmentManager.this.I.pollFirst();
            if (launchedFragmentInfoPollFirst == null) {
                toString();
                return;
            }
            String str = launchedFragmentInfoPollFirst.a;
            int i = launchedFragmentInfoPollFirst.b;
            Fragment fragmentI = FragmentManager.this.c.i(str);
            if (fragmentI == null) {
                return;
            }
            fragmentI.onActivityResult(i, activityResult.b(), activityResult.a());
        }
    }

    public interface k {
        int getId();
    }

    static class l extends h.a<IntentSenderRequest, ActivityResult> {
        l() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Intent createIntent(Context context, IntentSenderRequest intentSenderRequest) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intentA = intentSenderRequest.a();
            if (intentA != null && (bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intentA.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    intentSenderRequest = new IntentSenderRequest.a(intentSenderRequest.d()).b((Intent) null).c(intentSenderRequest.c(), intentSenderRequest.b()).a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", (Parcelable) intentSenderRequest);
            if (FragmentManager.T0(2)) {
                intent.toString();
            }
            return intent;
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ActivityResult parseResult(int i, Intent intent) {
            return new ActivityResult(i, intent);
        }
    }

    public static abstract class m {
        @Deprecated
        public void onFragmentActivityCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
        }

        public void onFragmentCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void onFragmentDetached(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void onFragmentPaused(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void onFragmentPreAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
        }

        public void onFragmentPreCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void onFragmentSaveInstanceState(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentStarted(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void onFragmentStopped(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) {
        }

        public void onFragmentViewDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        }
    }

    private static class n implements j0 {
        private final androidx.view.u a;
        private final j0 b;
        private final androidx.view.b0 c;

        n(androidx.view.u uVar, j0 j0Var, androidx.view.b0 b0Var) {
            this.a = uVar;
            this.b = j0Var;
            this.c = b0Var;
        }

        @Override // androidx.fragment.app.j0
        public void a(String str, Bundle bundle) {
            this.b.a(str, bundle);
        }

        public boolean b(androidx.lifecycle.u.b bVar) {
            return this.a.getCom.disney.wdpro.analytics.f.KEY_TRACK_STATE java.lang.String().isAtLeast(bVar);
        }

        public void c() {
            this.a.d(this.c);
        }
    }

    public interface o {
        default void onBackStackChangeCancelled() {
        }

        default void onBackStackChangeCommitted(Fragment fragment, boolean z) {
        }

        default void onBackStackChangeProgressed(androidx.activity.e eVar) {
        }

        default void onBackStackChangeStarted(Fragment fragment, boolean z) {
        }

        void onBackStackChanged();
    }

    interface p {
        boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2);
    }

    private class q implements p {
        final String a;
        final int b;
        final int c;

        q(String str, int i, int i2) {
            this.a = str;
            this.b = i;
            this.c = i2;
        }

        @Override // androidx.fragment.app.FragmentManager.p
        public boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
            Fragment fragment = FragmentManager.this.A;
            if (fragment == null || this.b >= 0 || this.a != null || !fragment.getChildFragmentManager().m1()) {
                return FragmentManager.this.q1(arrayList, arrayList2, this.a, this.b, this.c);
            }
            return false;
        }
    }

    class r implements p {
        r() {
        }

        @Override // androidx.fragment.app.FragmentManager.p
        public boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
            boolean zR1 = FragmentManager.this.r1(arrayList, arrayList2);
            FragmentManager fragmentManager = FragmentManager.this;
            fragmentManager.i = true;
            if (!fragmentManager.o.isEmpty() && arrayList.size() > 0) {
                boolean zBooleanValue = arrayList2.get(arrayList.size() - 1).booleanValue();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator<androidx.fragment.app.a> it = arrayList.iterator();
                while (it.hasNext()) {
                    linkedHashSet.addAll(FragmentManager.this.u0(it.next()));
                }
                for (o oVar : FragmentManager.this.o) {
                    Iterator it2 = linkedHashSet.iterator();
                    while (it2.hasNext()) {
                        oVar.onBackStackChangeStarted((Fragment) it2.next(), zBooleanValue);
                    }
                }
            }
            return zR1;
        }
    }

    private class s implements p {
        private final String a;

        s(String str) {
            this.a = str;
        }

        @Override // androidx.fragment.app.FragmentManager.p
        public boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
            return FragmentManager.this.B1(arrayList, arrayList2, this.a);
        }
    }

    private class t implements p {
        private final String a;

        t(String str) {
            this.a = str;
        }

        @Override // androidx.fragment.app.FragmentManager.p
        public boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
            return FragmentManager.this.G1(arrayList, arrayList2, this.a);
        }
    }

    private ViewGroup C0(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId > 0 && this.y.d()) {
            View viewC = this.y.c(fragment.mContainerId);
            if (viewC instanceof ViewGroup) {
                return (ViewGroup) viewC;
            }
        }
        return null;
    }

    static int D1(int i2) {
        if (i2 == 4097) {
            return 8194;
        }
        if (i2 == 8194) {
            return 4097;
        }
        if (i2 == 8197) {
            return 4100;
        }
        if (i2 != 4099) {
            return i2 != 4100 ? 0 : 8197;
        }
        return 4099;
    }

    static Fragment N0(View view) {
        Object tag = view.getTag(r5.b.fragment_container_view_tag);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    private void O1(Fragment fragment) {
        ViewGroup viewGroupC0 = C0(fragment);
        if (viewGroupC0 == null || fragment.getEnterAnim() + fragment.getExitAnim() + fragment.getPopEnterAnim() + fragment.getPopExitAnim() <= 0) {
            return;
        }
        if (viewGroupC0.getTag(r5.b.visible_removing_fragment_view_tag) == null) {
            viewGroupC0.setTag(r5.b.visible_removing_fragment_view_tag, fragment);
        }
        ((Fragment) viewGroupC0.getTag(r5.b.visible_removing_fragment_view_tag)).setPopDirection(fragment.getPopDirection());
    }

    private void Q(Fragment fragment) {
        if (fragment == null || !fragment.equals(l0(fragment.mWho))) {
            return;
        }
        fragment.performPrimaryNavigationFragmentChanged();
    }

    private void Q1() {
        Iterator<k0> it = this.c.k().iterator();
        while (it.hasNext()) {
            h1(it.next());
        }
    }

    private void R1(RuntimeException runtimeException) {
        runtimeException.getMessage();
        PrintWriter printWriter = new PrintWriter(new t0("FragmentManager"));
        w<?> wVar = this.x;
        try {
            if (wVar != null) {
                wVar.i("  ", null, printWriter, new String[0]);
            } else {
                b0("  ", null, printWriter, new String[0]);
            }
            throw runtimeException;
        } catch (Exception unused) {
            throw runtimeException;
        }
    }

    public static boolean T0(int i2) {
        return U || Log.isLoggable("FragmentManager", i2);
    }

    private void T1() {
        synchronized (this.a) {
            try {
                if (!this.a.isEmpty()) {
                    this.j.setEnabled(true);
                    if (T0(3)) {
                        toString();
                    }
                } else {
                    boolean z = y0() > 0 && Y0(this.z);
                    if (T0(3)) {
                        toString();
                    }
                    this.j.setEnabled(z);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private boolean U0(Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.t();
    }

    private boolean V0() {
        Fragment fragment = this.z;
        if (fragment == null) {
            return true;
        }
        return fragment.isAdded() && this.z.getParentFragmentManager().V0();
    }

    private void X(int i2) {
        try {
            this.b = true;
            this.c.d(i2);
            e1(i2, false);
            Iterator<w0> it = y().iterator();
            while (it.hasNext()) {
                it.next().q();
            }
            this.b = false;
            g0(true);
        } catch (Throwable th2) {
            this.b = false;
            throw th2;
        }
    }

    public static /* synthetic */ void a(FragmentManager fragmentManager, Integer num) {
        if (fragmentManager.V0() && num.intValue() == 80) {
            fragmentManager.K(false);
        }
    }

    private void a0() {
        if (this.N) {
            this.N = false;
            Q1();
        }
    }

    public static /* synthetic */ void c(FragmentManager fragmentManager, PictureInPictureModeChangedInfo pictureInPictureModeChangedInfo) {
        if (fragmentManager.V0()) {
            fragmentManager.S(pictureInPictureModeChangedInfo.isInPictureInPictureMode(), false);
        }
    }

    @Deprecated
    public static void c0(boolean z) {
        U = z;
    }

    public static /* synthetic */ void d(FragmentManager fragmentManager, MultiWindowModeChangedInfo multiWindowModeChangedInfo) {
        if (fragmentManager.V0()) {
            fragmentManager.L(multiWindowModeChangedInfo.isInMultiWindowMode(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0() {
        Iterator<w0> it = y().iterator();
        while (it.hasNext()) {
            it.next().q();
        }
    }

    public static /* synthetic */ void e(FragmentManager fragmentManager, Configuration configuration) {
        if (fragmentManager.V0()) {
            fragmentManager.E(configuration, false);
        }
    }

    private void f0(boolean z) {
        if (this.b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.x == null) {
            if (!this.M) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.x.getHandler().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z) {
            u();
        }
        if (this.O == null) {
            this.O = new ArrayList<>();
            this.P = new ArrayList<>();
        }
    }

    private static void i0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        while (i2 < i3) {
            androidx.fragment.app.a aVar = arrayList.get(i2);
            if (arrayList2.get(i2).booleanValue()) {
                aVar.D(-1);
                aVar.J();
            } else {
                aVar.D(1);
                aVar.I();
            }
            i2++;
        }
    }

    private void j0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        boolean z = arrayList.get(i2).r;
        ArrayList<Fragment> arrayList3 = this.Q;
        if (arrayList3 == null) {
            this.Q = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.Q.addAll(this.c.o());
        Fragment fragmentK0 = K0();
        boolean z2 = false;
        for (int i4 = i2; i4 < i3; i4++) {
            androidx.fragment.app.a aVar = arrayList.get(i4);
            fragmentK0 = !arrayList2.get(i4).booleanValue() ? aVar.K(this.Q, fragmentK0) : aVar.N(this.Q, fragmentK0);
            z2 = z2 || aVar.i;
        }
        this.Q.clear();
        if (!z && this.w >= 1) {
            for (int i5 = i2; i5 < i3; i5++) {
                Iterator<n0.a> it = arrayList.get(i5).c.iterator();
                while (it.hasNext()) {
                    Fragment fragment = it.next().b;
                    if (fragment != null && fragment.mFragmentManager != null) {
                        this.c.r(A(fragment));
                    }
                }
            }
        }
        i0(arrayList, arrayList2, i2, i3);
        boolean zBooleanValue = arrayList2.get(i3 - 1).booleanValue();
        if (z2 && !this.o.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<androidx.fragment.app.a> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(u0(it2.next()));
            }
            if (this.h == null) {
                for (o oVar : this.o) {
                    Iterator it3 = linkedHashSet.iterator();
                    while (it3.hasNext()) {
                        oVar.onBackStackChangeStarted((Fragment) it3.next(), zBooleanValue);
                    }
                }
                for (o oVar2 : this.o) {
                    Iterator it4 = linkedHashSet.iterator();
                    while (it4.hasNext()) {
                        oVar2.onBackStackChangeCommitted((Fragment) it4.next(), zBooleanValue);
                    }
                }
            }
        }
        for (int i10 = i2; i10 < i3; i10++) {
            androidx.fragment.app.a aVar2 = arrayList.get(i10);
            if (zBooleanValue) {
                for (int size = aVar2.c.size() - 1; size >= 0; size--) {
                    Fragment fragment2 = aVar2.c.get(size).b;
                    if (fragment2 != null) {
                        A(fragment2).m();
                    }
                }
            } else {
                Iterator<n0.a> it5 = aVar2.c.iterator();
                while (it5.hasNext()) {
                    Fragment fragment3 = it5.next().b;
                    if (fragment3 != null) {
                        A(fragment3).m();
                    }
                }
            }
        }
        e1(this.w, true);
        for (w0 w0Var : z(arrayList, i2, i3)) {
            w0Var.B(zBooleanValue);
            w0Var.x();
            w0Var.n();
        }
        while (i2 < i3) {
            androidx.fragment.app.a aVar3 = arrayList.get(i2);
            if (arrayList2.get(i2).booleanValue() && aVar3.v >= 0) {
                aVar3.v = -1;
            }
            aVar3.M();
            i2++;
        }
        if (z2) {
            z1();
        }
    }

    private int m0(String str, int i2, boolean z) {
        if (this.d.isEmpty()) {
            return -1;
        }
        if (str == null && i2 < 0) {
            if (z) {
                return 0;
            }
            return this.d.size() - 1;
        }
        int size = this.d.size() - 1;
        while (size >= 0) {
            androidx.fragment.app.a aVar = this.d.get(size);
            if ((str != null && str.equals(aVar.L())) || (i2 >= 0 && i2 == aVar.v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z) {
            if (size == this.d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            androidx.fragment.app.a aVar2 = this.d.get(size - 1);
            if ((str == null || !str.equals(aVar2.L())) && (i2 < 0 || i2 != aVar2.v)) {
                break;
            }
            size--;
        }
        return size;
    }

    public static <F extends Fragment> F n0(View view) {
        F f2 = (F) s0(view);
        if (f2 != null) {
            return f2;
        }
        throw new IllegalStateException("View " + view + " does not have a Fragment set");
    }

    private boolean p1(String str, int i2, int i3) {
        g0(false);
        f0(true);
        Fragment fragment = this.A;
        if (fragment != null && i2 < 0 && str == null && fragment.getChildFragmentManager().m1()) {
            return true;
        }
        boolean zQ1 = q1(this.O, this.P, str, i2, i3);
        if (zQ1) {
            this.b = true;
            try {
                x1(this.O, this.P);
                v();
            } catch (Throwable th2) {
                v();
                throw th2;
            }
        }
        T1();
        a0();
        this.c.b();
        return zQ1;
    }

    static FragmentManager r0(View view) {
        androidx.fragment.app.r rVar;
        Fragment fragmentS0 = s0(view);
        if (fragmentS0 != null) {
            if (fragmentS0.isAdded()) {
                return fragmentS0.getChildFragmentManager();
            }
            throw new IllegalStateException("The Fragment " + fragmentS0 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Object context = view.getContext();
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

    static Fragment s0(View view) {
        while (view != null) {
            Fragment fragmentN0 = N0(view);
            if (fragmentN0 != null) {
                return fragmentN0;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    private void t0() {
        Iterator<w0> it = y().iterator();
        while (it.hasNext()) {
            it.next().r();
        }
    }

    private void u() {
        if (a1()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    private void v() {
        this.b = false;
        this.P.clear();
        this.O.clear();
    }

    private boolean v0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this.a) {
            if (this.a.isEmpty()) {
                return false;
            }
            try {
                int size = this.a.size();
                boolean zA = false;
                for (int i2 = 0; i2 < size; i2++) {
                    zA |= this.a.get(i2).a(arrayList, arrayList2);
                }
                this.a.clear();
                this.x.getHandler().removeCallbacks(this.T);
                return zA;
            } catch (Throwable th2) {
                this.a.clear();
                this.x.getHandler().removeCallbacks(this.T);
                throw th2;
            }
        }
    }

    private void w() {
        boolean zA;
        w<?> wVar = this.x;
        if (wVar instanceof x1) {
            zA = this.c.p().A();
        } else {
            zA = wVar.getContext() instanceof Activity ? !((Activity) this.x.getContext()).isChangingConfigurations() : true;
        }
        if (zA) {
            Iterator<BackStackState> it = this.l.values().iterator();
            while (it.hasNext()) {
                Iterator<String> it2 = it.next().a.iterator();
                while (it2.hasNext()) {
                    this.c.p().t(it2.next(), false);
                }
            }
        }
    }

    private void x1(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i2 < size) {
            if (!arrayList.get(i2).r) {
                if (i3 != i2) {
                    j0(arrayList, arrayList2, i3, i2);
                }
                i3 = i2 + 1;
                if (arrayList2.get(i2).booleanValue()) {
                    while (i3 < size && arrayList2.get(i3).booleanValue() && !arrayList.get(i3).r) {
                        i3++;
                    }
                }
                j0(arrayList, arrayList2, i2, i3);
                i2 = i3 - 1;
            }
            i2++;
        }
        if (i3 != size) {
            j0(arrayList, arrayList2, i3, size);
        }
    }

    private Set<w0> y() {
        HashSet hashSet = new HashSet();
        Iterator<k0> it = this.c.k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = it.next().k().mContainer;
            if (viewGroup != null) {
                hashSet.add(w0.v(viewGroup, L0()));
            }
        }
        return hashSet;
    }

    private g0 z0(Fragment fragment) {
        return this.R.w(fragment);
    }

    private void z1() {
        for (int i2 = 0; i2 < this.o.size(); i2++) {
            this.o.get(i2).onBackStackChanged();
        }
    }

    k0 A(Fragment fragment) {
        k0 k0VarN = this.c.n(fragment.mWho);
        if (k0VarN != null) {
            return k0VarN;
        }
        k0 k0Var = new k0(this.p, this.c, fragment);
        k0Var.o(this.x.getContext().getClassLoader());
        k0Var.t(this.w);
        return k0Var;
    }

    androidx.fragment.app.t A0() {
        return this.y;
    }

    public void A1(String str) {
        e0(new s(str), false);
    }

    void B(Fragment fragment) {
        if (T0(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (T0(2)) {
                fragment.toString();
            }
            this.c.u(fragment);
            if (U0(fragment)) {
                this.J = true;
            }
            O1(fragment);
        }
    }

    public Fragment B0(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment fragmentL0 = l0(string);
        if (fragmentL0 == null) {
            R1(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        }
        return fragmentL0;
    }

    boolean B1(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, String str) {
        BackStackState backStackStateRemove = this.l.remove(str);
        if (backStackStateRemove == null) {
            return false;
        }
        HashMap map = new HashMap();
        for (androidx.fragment.app.a aVar : arrayList) {
            if (aVar.w) {
                Iterator<n0.a> it = aVar.c.iterator();
                while (it.hasNext()) {
                    Fragment fragment = it.next().b;
                    if (fragment != null) {
                        map.put(fragment.mWho, fragment);
                    }
                }
            }
        }
        Iterator<androidx.fragment.app.a> it2 = backStackStateRemove.a(this, map).iterator();
        while (true) {
            boolean z = false;
            while (it2.hasNext()) {
                if (it2.next().a(arrayList, arrayList2) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    void C() {
        this.K = false;
        this.L = false;
        this.R.C(false);
        X(4);
    }

    void C1(Parcelable parcelable) {
        k0 k0Var;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.x.getContext().getClassLoader());
                this.m.put(str.substring(7), bundle2);
            }
        }
        HashMap<String, Bundle> map = new HashMap<>();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.x.getContext().getClassLoader());
                map.put(str2.substring(9), bundle);
            }
        }
        this.c.x(map);
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle3.getParcelable(com.disney.wdpro.analytics.f.KEY_TRACK_STATE);
        if (fragmentManagerState == null) {
            return;
        }
        this.c.v();
        Iterator<String> it = fragmentManagerState.a.iterator();
        while (it.hasNext()) {
            Bundle bundleB = this.c.B(it.next(), null);
            if (bundleB != null) {
                Fragment fragmentV = this.R.v(((FragmentState) bundleB.getParcelable(com.disney.wdpro.analytics.f.KEY_TRACK_STATE)).b);
                if (fragmentV != null) {
                    if (T0(2)) {
                        fragmentV.toString();
                    }
                    k0Var = new k0(this.p, this.c, fragmentV, bundleB);
                } else {
                    k0Var = new k0(this.p, this.c, this.x.getContext().getClassLoader(), D0(), bundleB);
                }
                Fragment fragmentK = k0Var.k();
                fragmentK.mSavedFragmentState = bundleB;
                fragmentK.mFragmentManager = this;
                if (T0(2)) {
                    fragmentK.toString();
                }
                k0Var.o(this.x.getContext().getClassLoader());
                this.c.r(k0Var);
                k0Var.t(this.w);
            }
        }
        for (Fragment fragment : this.R.y()) {
            if (!this.c.c(fragment.mWho)) {
                if (T0(2)) {
                    fragment.toString();
                    Objects.toString(fragmentManagerState.a);
                }
                this.R.B(fragment);
                fragment.mFragmentManager = this;
                k0 k0Var2 = new k0(this.p, this.c, fragment);
                k0Var2.t(1);
                k0Var2.m();
                fragment.mRemoving = true;
                k0Var2.m();
            }
        }
        this.c.w(fragmentManagerState.b);
        if (fragmentManagerState.c != null) {
            this.d = new ArrayList<>(fragmentManagerState.c.length);
            int i2 = 0;
            while (true) {
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.c;
                if (i2 >= backStackRecordStateArr.length) {
                    break;
                }
                androidx.fragment.app.a aVarB = backStackRecordStateArr[i2].b(this);
                if (T0(2)) {
                    int i3 = aVarB.v;
                    aVarB.toString();
                    PrintWriter printWriter = new PrintWriter(new t0("FragmentManager"));
                    aVarB.H("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(aVarB);
                i2++;
            }
        } else {
            this.d = new ArrayList<>();
        }
        this.k.set(fragmentManagerState.d);
        String str3 = fragmentManagerState.e;
        if (str3 != null) {
            Fragment fragmentL0 = l0(str3);
            this.A = fragmentL0;
            Q(fragmentL0);
        }
        ArrayList<String> arrayList = fragmentManagerState.f;
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                this.l.put(arrayList.get(i4), fragmentManagerState.g.get(i4));
            }
        }
        this.I = new ArrayDeque<>(fragmentManagerState.h);
    }

    void D() {
        this.K = false;
        this.L = false;
        this.R.C(false);
        X(0);
    }

    public v D0() {
        v vVar = this.B;
        if (vVar != null) {
            return vVar;
        }
        Fragment fragment = this.z;
        return fragment != null ? fragment.mFragmentManager.D0() : this.C;
    }

    void E(Configuration configuration, boolean z) {
        if (z && (this.x instanceof androidx.core.content.d)) {
            R1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.c.o()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
                if (z) {
                    fragment.mChildFragmentManager.E(configuration, true);
                }
            }
        }
    }

    m0 E0() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bundle E1() {
        BackStackRecordState[] backStackRecordStateArr;
        Bundle bundle = new Bundle();
        t0();
        d0();
        g0(true);
        this.K = true;
        this.R.C(true);
        ArrayList<String> arrayListY = this.c.y();
        HashMap<String, Bundle> mapM = this.c.m();
        if (mapM.isEmpty()) {
            T0(2);
            return bundle;
        }
        ArrayList<String> arrayListZ = this.c.z();
        int size = this.d.size();
        if (size > 0) {
            backStackRecordStateArr = new BackStackRecordState[size];
            for (int i2 = 0; i2 < size; i2++) {
                backStackRecordStateArr[i2] = new BackStackRecordState(this.d.get(i2));
                if (T0(2)) {
                    Objects.toString(this.d.get(i2));
                }
            }
        } else {
            backStackRecordStateArr = null;
        }
        FragmentManagerState fragmentManagerState = new FragmentManagerState();
        fragmentManagerState.a = arrayListY;
        fragmentManagerState.b = arrayListZ;
        fragmentManagerState.c = backStackRecordStateArr;
        fragmentManagerState.d = this.k.get();
        Fragment fragment = this.A;
        if (fragment != null) {
            fragmentManagerState.e = fragment.mWho;
        }
        fragmentManagerState.f.addAll(this.l.keySet());
        fragmentManagerState.g.addAll(this.l.values());
        fragmentManagerState.h = new ArrayList<>(this.I);
        bundle.putParcelable(com.disney.wdpro.analytics.f.KEY_TRACK_STATE, fragmentManagerState);
        for (String str : this.m.keySet()) {
            bundle.putBundle("result_" + str, this.m.get(str));
        }
        for (String str2 : mapM.keySet()) {
            bundle.putBundle("fragment_" + str2, mapM.get(str2));
        }
        return bundle;
    }

    boolean F(MenuItem menuItem) {
        if (this.w < 1) {
            return false;
        }
        for (Fragment fragment : this.c.o()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public List<Fragment> F0() {
        return this.c.o();
    }

    public void F1(String str) {
        e0(new t(str), false);
    }

    void G() {
        this.K = false;
        this.L = false;
        this.R.C(false);
        X(1);
    }

    public w<?> G0() {
        return this.x;
    }

    boolean G1(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, String str) {
        int i2;
        int iM0 = m0(str, -1, true);
        if (iM0 < 0) {
            return false;
        }
        for (int i3 = iM0; i3 < this.d.size(); i3++) {
            androidx.fragment.app.a aVar = this.d.get(i3);
            if (!aVar.r) {
                R1(new IllegalArgumentException("saveBackStack(\"" + str + "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found " + aVar + " that did not use setReorderingAllowed(true)."));
            }
        }
        HashSet hashSet = new HashSet();
        for (int i4 = iM0; i4 < this.d.size(); i4++) {
            androidx.fragment.app.a aVar2 = this.d.get(i4);
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            for (n0.a aVar3 : aVar2.c) {
                Fragment fragment = aVar3.b;
                if (fragment != null) {
                    if (!aVar3.c || (i2 = aVar3.a) == 1 || i2 == 2 || i2 == 8) {
                        hashSet.add(fragment);
                        hashSet2.add(fragment);
                    }
                    int i5 = aVar3.a;
                    if (i5 == 1 || i5 == 2) {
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
                R1(new IllegalArgumentException(sb.toString()));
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
                R1(new IllegalArgumentException(sb2.toString()));
            }
            for (Fragment fragment3 : fragment2.mChildFragmentManager.w0()) {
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
        ArrayList arrayList4 = new ArrayList(this.d.size() - iM0);
        for (int i10 = iM0; i10 < this.d.size(); i10++) {
            arrayList4.add(null);
        }
        BackStackState backStackState = new BackStackState(arrayList3, arrayList4);
        for (int size = this.d.size() - 1; size >= iM0; size--) {
            androidx.fragment.app.a aVarRemove = this.d.remove(size);
            androidx.fragment.app.a aVar4 = new androidx.fragment.app.a(aVarRemove);
            aVar4.E();
            arrayList4.set(size - iM0, new BackStackRecordState(aVar4));
            aVarRemove.w = true;
            arrayList.add(aVarRemove);
            arrayList2.add(Boolean.TRUE);
        }
        this.l.put(str, backStackState);
        return true;
    }

    boolean H(Menu menu, MenuInflater menuInflater) {
        if (this.w < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z = false;
        for (Fragment fragment : this.c.o()) {
            if (fragment != null && X0(fragment) && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z = true;
            }
        }
        if (this.e != null) {
            for (int i2 = 0; i2 < this.e.size(); i2++) {
                Fragment fragment2 = this.e.get(i2);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.e = arrayList;
        return z;
    }

    LayoutInflater.Factory2 H0() {
        return this.f;
    }

    public Fragment.SavedState H1(Fragment fragment) {
        k0 k0VarN = this.c.n(fragment.mWho);
        if (k0VarN == null || !k0VarN.k().equals(fragment)) {
            R1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        return k0VarN.q();
    }

    void I() {
        this.M = true;
        g0(true);
        d0();
        w();
        X(-1);
        androidx.core.content.e eVar = this.x;
        if (eVar instanceof androidx.core.content.e) {
            eVar.removeOnTrimMemoryListener(this.s);
        }
        androidx.core.content.d dVar = this.x;
        if (dVar instanceof androidx.core.content.d) {
            dVar.removeOnConfigurationChangedListener(this.r);
        }
        OnMultiWindowModeChangedProvider onMultiWindowModeChangedProvider = this.x;
        if (onMultiWindowModeChangedProvider instanceof OnMultiWindowModeChangedProvider) {
            onMultiWindowModeChangedProvider.removeOnMultiWindowModeChangedListener(this.t);
        }
        OnPictureInPictureModeChangedProvider onPictureInPictureModeChangedProvider = this.x;
        if (onPictureInPictureModeChangedProvider instanceof OnPictureInPictureModeChangedProvider) {
            onPictureInPictureModeChangedProvider.removeOnPictureInPictureModeChangedListener(this.u);
        }
        androidx.core.view.r rVar = this.x;
        if ((rVar instanceof androidx.core.view.r) && this.z == null) {
            rVar.removeMenuProvider(this.v);
        }
        this.x = null;
        this.y = null;
        this.z = null;
        if (this.g != null) {
            this.j.remove();
            this.g = null;
        }
        g.c<Intent> cVar = this.F;
        if (cVar != null) {
            cVar.c();
            this.G.c();
            this.H.c();
        }
    }

    z I0() {
        return this.p;
    }

    void I1() {
        synchronized (this.a) {
            try {
                if (this.a.size() == 1) {
                    this.x.getHandler().removeCallbacks(this.T);
                    this.x.getHandler().post(this.T);
                    T1();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    void J() {
        X(1);
    }

    Fragment J0() {
        return this.z;
    }

    void J1(Fragment fragment, boolean z) {
        ViewGroup viewGroupC0 = C0(fragment);
        if (viewGroupC0 == null || !(viewGroupC0 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupC0).setDrawDisappearingViewsLast(!z);
    }

    void K(boolean z) {
        if (z && (this.x instanceof androidx.core.content.e)) {
            R1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.c.o()) {
            if (fragment != null) {
                fragment.performLowMemory();
                if (z) {
                    fragment.mChildFragmentManager.K(true);
                }
            }
        }
    }

    public Fragment K0() {
        return this.A;
    }

    public final void K1(String str, Bundle bundle) {
        n nVar = this.n.get(str);
        if (nVar == null || !nVar.b(androidx.lifecycle.u.b.STARTED)) {
            this.m.put(str, bundle);
        } else {
            nVar.a(str, bundle);
        }
        if (T0(2)) {
            Objects.toString(bundle);
        }
    }

    void L(boolean z, boolean z2) {
        if (z2 && (this.x instanceof OnMultiWindowModeChangedProvider)) {
            R1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.c.o()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z);
                if (z2) {
                    fragment.mChildFragmentManager.L(z, true);
                }
            }
        }
    }

    x0 L0() {
        x0 x0Var = this.D;
        if (x0Var != null) {
            return x0Var;
        }
        Fragment fragment = this.z;
        return fragment != null ? fragment.mFragmentManager.L0() : this.E;
    }

    public final void L1(String str, androidx.view.e0 e0Var, j0 j0Var) {
        androidx.view.u lifecycle = e0Var.getLifecycle();
        if (lifecycle.getCom.disney.wdpro.analytics.f.KEY_TRACK_STATE java.lang.String() == androidx.lifecycle.u.b.DESTROYED) {
            return;
        }
        g gVar = new g(str, j0Var, lifecycle);
        n nVarPut = this.n.put(str, new n(lifecycle, j0Var, gVar));
        if (nVarPut != null) {
            nVarPut.c();
        }
        if (T0(2)) {
            lifecycle.toString();
            Objects.toString(j0Var);
        }
        lifecycle.a(gVar);
    }

    void M(Fragment fragment) {
        Iterator<h0> it = this.q.iterator();
        while (it.hasNext()) {
            it.next().a(this, fragment);
        }
    }

    public s5.c.C0301c M0() {
        return this.S;
    }

    void M1(Fragment fragment, androidx.lifecycle.u.b bVar) {
        if (fragment.equals(l0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    void N() {
        for (Fragment fragment : this.c.l()) {
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.N();
            }
        }
    }

    void N1(Fragment fragment) {
        if (fragment == null || (fragment.equals(l0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this))) {
            Fragment fragment2 = this.A;
            this.A = fragment;
            Q(fragment2);
            Q(this.A);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    boolean O(MenuItem menuItem) {
        if (this.w < 1) {
            return false;
        }
        for (Fragment fragment : this.c.o()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    w1 O0(Fragment fragment) {
        return this.R.z(fragment);
    }

    void P(Menu menu) {
        if (this.w < 1) {
            return;
        }
        for (Fragment fragment : this.c.o()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    void P0() {
        g0(true);
        if (!V || this.h == null) {
            if (this.j.isEnabled()) {
                T0(3);
                m1();
                return;
            } else {
                T0(3);
                this.g.l();
                return;
            }
        }
        if (!this.o.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(u0(this.h));
            for (o oVar : this.o) {
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    oVar.onBackStackChangeCommitted((Fragment) it.next(), true);
                }
            }
        }
        Iterator<n0.a> it2 = this.h.c.iterator();
        while (it2.hasNext()) {
            Fragment fragment = it2.next().b;
            if (fragment != null) {
                fragment.mTransitioning = false;
            }
        }
        Iterator<w0> it3 = z(new ArrayList<>(Collections.singletonList(this.h)), 0, 1).iterator();
        while (it3.hasNext()) {
            it3.next().f();
        }
        this.h = null;
        T1();
        if (T0(3)) {
            this.j.isEnabled();
            toString();
        }
    }

    void P1(Fragment fragment) {
        if (T0(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    void Q0(Fragment fragment) {
        if (T0(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        O1(fragment);
    }

    void R() {
        X(5);
    }

    void R0(Fragment fragment) {
        if (fragment.mAdded && U0(fragment)) {
            this.J = true;
        }
    }

    void S(boolean z, boolean z2) {
        if (z2 && (this.x instanceof OnPictureInPictureModeChangedProvider)) {
            R1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.c.o()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z);
                if (z2) {
                    fragment.mChildFragmentManager.S(z, true);
                }
            }
        }
    }

    public boolean S0() {
        return this.M;
    }

    public void S1(m mVar) {
        this.p.p(mVar);
    }

    boolean T(Menu menu) {
        boolean z = false;
        if (this.w < 1) {
            return false;
        }
        for (Fragment fragment : this.c.o()) {
            if (fragment != null && X0(fragment) && fragment.performPrepareOptionsMenu(menu)) {
                z = true;
            }
        }
        return z;
    }

    void U() {
        T1();
        Q(this.A);
    }

    void V() {
        this.K = false;
        this.L = false;
        this.R.C(false);
        X(7);
    }

    void W() {
        this.K = false;
        this.L = false;
        this.R.C(false);
        X(5);
    }

    boolean W0(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.isHidden();
    }

    boolean X0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.isMenuVisible();
    }

    void Y() {
        this.L = true;
        this.R.C(true);
        X(4);
    }

    boolean Y0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.mFragmentManager;
        return fragment.equals(fragmentManager.K0()) && Y0(fragmentManager.z);
    }

    void Z() {
        X(2);
    }

    boolean Z0(int i2) {
        return this.w >= i2;
    }

    public boolean a1() {
        return this.K || this.L;
    }

    public void b0(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String str2 = str + "    ";
        this.c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList<Fragment> arrayList = this.e;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size; i2++) {
                Fragment fragment = this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        int size2 = this.d.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size2; i3++) {
                androidx.fragment.app.a aVar = this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.G(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.k.get());
        synchronized (this.a) {
            try {
                int size3 = this.a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size3; i4++) {
                        p pVar = this.a.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(pVar);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.x);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.y);
        if (this.z != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.z);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.w);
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

    void b1(Fragment fragment, String[] strArr, int i2) {
        if (this.H == null) {
            this.x.l(fragment, strArr, i2);
            return;
        }
        this.I.addLast(new LaunchedFragmentInfo(fragment.mWho, i2));
        this.H.a(strArr);
    }

    void c1(Fragment fragment, Intent intent, int i2, Bundle bundle) {
        if (this.F == null) {
            this.x.n(fragment, intent, i2, bundle);
            return;
        }
        this.I.addLast(new LaunchedFragmentInfo(fragment.mWho, i2));
        if (bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.F.a(intent);
    }

    void d1(Fragment fragment, IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) throws IntentSender.SendIntentException {
        if (this.G == null) {
            this.x.o(fragment, intentSender, i2, intent, i3, i4, i5, bundle);
            return;
        }
        if (bundle != null) {
            if (intent == null) {
                intent = new Intent();
                intent.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }
            if (T0(2)) {
                bundle.toString();
                intent.toString();
                Objects.toString(fragment);
            }
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        IntentSenderRequest intentSenderRequestA = new IntentSenderRequest.a(intentSender).b(intent).c(i4, i3).a();
        this.I.addLast(new LaunchedFragmentInfo(fragment.mWho, i2));
        if (T0(2)) {
            fragment.toString();
        }
        this.G.a(intentSenderRequestA);
    }

    void e0(p pVar, boolean z) {
        if (!z) {
            if (this.x == null) {
                if (!this.M) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            u();
        }
        synchronized (this.a) {
            try {
                if (this.x == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.a.add(pVar);
                    I1();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    void e1(int i2, boolean z) {
        w<?> wVar;
        if (this.x == null && i2 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z || i2 != this.w) {
            this.w = i2;
            this.c.t();
            Q1();
            if (this.J && (wVar = this.x) != null && this.w == 7) {
                wVar.p();
                this.J = false;
            }
        }
    }

    void f1() {
        if (this.x == null) {
            return;
        }
        this.K = false;
        this.L = false;
        this.R.C(false);
        for (Fragment fragment : this.c.o()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    boolean g0(boolean z) {
        f0(z);
        boolean z2 = false;
        while (v0(this.O, this.P)) {
            z2 = true;
            this.b = true;
            try {
                x1(this.O, this.P);
                v();
            } catch (Throwable th2) {
                v();
                throw th2;
            }
        }
        T1();
        a0();
        this.c.b();
        return z2;
    }

    void g1(FragmentContainerView fragmentContainerView) {
        View view;
        for (k0 k0Var : this.c.k()) {
            Fragment fragmentK = k0Var.k();
            if (fragmentK.mContainerId == fragmentContainerView.getId() && (view = fragmentK.mView) != null && view.getParent() == null) {
                fragmentK.mContainer = fragmentContainerView;
                k0Var.b();
            }
        }
    }

    void h0(p pVar, boolean z) {
        if (z && (this.x == null || this.M)) {
            return;
        }
        f0(z);
        if (pVar.a(this.O, this.P)) {
            this.b = true;
            try {
                x1(this.O, this.P);
                v();
            } catch (Throwable th2) {
                v();
                throw th2;
            }
        }
        T1();
        a0();
        this.c.b();
    }

    void h1(k0 k0Var) {
        Fragment fragmentK = k0Var.k();
        if (fragmentK.mDeferStart) {
            if (this.b) {
                this.N = true;
            } else {
                fragmentK.mDeferStart = false;
                k0Var.m();
            }
        }
    }

    public void i1() {
        e0(new q(null, -1, 0), false);
    }

    void j(androidx.fragment.app.a aVar) {
        this.d.add(aVar);
    }

    public void j1(int i2, int i3) {
        k1(i2, i3, false);
    }

    k0 k(Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            s5.c.f(fragment, str);
        }
        if (T0(2)) {
            fragment.toString();
        }
        k0 k0VarA = A(fragment);
        fragment.mFragmentManager = this;
        this.c.r(k0VarA);
        if (!fragment.mDetached) {
            this.c.a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (U0(fragment)) {
                this.J = true;
            }
        }
        return k0VarA;
    }

    public boolean k0() {
        boolean zG0 = g0(true);
        t0();
        return zG0;
    }

    void k1(int i2, int i3, boolean z) {
        if (i2 >= 0) {
            e0(new q(null, i2, i3), z);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i2);
    }

    public void l(h0 h0Var) {
        this.q.add(h0Var);
    }

    Fragment l0(String str) {
        return this.c.f(str);
    }

    public void l1(String str, int i2) {
        e0(new q(str, -1, i2), false);
    }

    public void m(o oVar) {
        this.o.add(oVar);
    }

    public boolean m1() {
        return p1(null, -1, 0);
    }

    void n(Fragment fragment) {
        this.R.r(fragment);
    }

    public boolean n1(int i2, int i3) {
        if (i2 >= 0) {
            return p1(null, i2, i3);
        }
        throw new IllegalArgumentException("Bad id: " + i2);
    }

    int o() {
        return this.k.getAndIncrement();
    }

    public Fragment o0(int i2) {
        return this.c.g(i2);
    }

    public boolean o1(String str, int i2) {
        return p1(str, -1, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void p(w<?> wVar, androidx.fragment.app.t tVar, Fragment fragment) {
        String str;
        if (this.x != null) {
            throw new IllegalStateException("Already attached");
        }
        this.x = wVar;
        this.y = tVar;
        this.z = fragment;
        if (fragment != null) {
            l(new h(fragment));
        } else if (wVar instanceof h0) {
            l((h0) wVar);
        }
        if (this.z != null) {
            T1();
        }
        if (wVar instanceof androidx.activity.v0) {
            Fragment fragment2 = (androidx.activity.v0) wVar;
            androidx.activity.t0 onBackPressedDispatcher = fragment2.getOnBackPressedDispatcher();
            this.g = onBackPressedDispatcher;
            if (fragment != null) {
                fragment2 = fragment;
            }
            onBackPressedDispatcher.g(fragment2, this.j);
        }
        if (fragment != null) {
            this.R = fragment.mFragmentManager.z0(fragment);
        } else if (wVar instanceof x1) {
            this.R = g0.x(((x1) wVar).getViewModelStore());
        } else {
            this.R = new g0(false);
        }
        this.R.C(a1());
        this.c.A(this.R);
        Object obj = this.x;
        if ((obj instanceof n9.j) && fragment == null) {
            n9.g savedStateRegistry = ((n9.j) obj).getSavedStateRegistry();
            savedStateRegistry.c("android:support:fragments", new n9.g.b() { // from class: androidx.fragment.app.e0
                @Override // n9.g.b
                public final Bundle saveState() {
                    return this.a.E1();
                }
            });
            Bundle bundleA = savedStateRegistry.a("android:support:fragments");
            if (bundleA != null) {
                C1(bundleA);
            }
        }
        g.g gVar = this.x;
        if (gVar instanceof g.g) {
            g.f activityResultRegistry = gVar.getActivityResultRegistry();
            if (fragment != null) {
                str = fragment.mWho + ":";
            } else {
                str = ResidentOffersDataFactory.EMPTY_STRING;
            }
            String str2 = "FragmentManager:" + str;
            this.F = activityResultRegistry.o(str2 + "StartActivityForResult", new h.i(), new i());
            this.G = activityResultRegistry.o(str2 + "StartIntentSenderForResult", new l(), new j());
            this.H = activityResultRegistry.o(str2 + "RequestPermissions", new h.g(), new a());
        }
        androidx.core.content.d dVar = this.x;
        if (dVar instanceof androidx.core.content.d) {
            dVar.addOnConfigurationChangedListener(this.r);
        }
        androidx.core.content.e eVar = this.x;
        if (eVar instanceof androidx.core.content.e) {
            eVar.addOnTrimMemoryListener(this.s);
        }
        OnMultiWindowModeChangedProvider onMultiWindowModeChangedProvider = this.x;
        if (onMultiWindowModeChangedProvider instanceof OnMultiWindowModeChangedProvider) {
            onMultiWindowModeChangedProvider.addOnMultiWindowModeChangedListener(this.t);
        }
        OnPictureInPictureModeChangedProvider onPictureInPictureModeChangedProvider = this.x;
        if (onPictureInPictureModeChangedProvider instanceof OnPictureInPictureModeChangedProvider) {
            onPictureInPictureModeChangedProvider.addOnPictureInPictureModeChangedListener(this.u);
        }
        androidx.core.view.r rVar = this.x;
        if ((rVar instanceof androidx.core.view.r) && fragment == null) {
            rVar.addMenuProvider(this.v);
        }
    }

    public Fragment p0(String str) {
        return this.c.h(str);
    }

    void q(Fragment fragment) {
        if (T0(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.c.a(fragment);
            if (T0(2)) {
                fragment.toString();
            }
            if (U0(fragment)) {
                this.J = true;
            }
        }
    }

    Fragment q0(String str) {
        return this.c.i(str);
    }

    boolean q1(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, String str, int i2, int i3) {
        int iM0 = m0(str, i2, (i3 & 1) != 0);
        if (iM0 < 0) {
            return false;
        }
        for (int size = this.d.size() - 1; size >= iM0; size--) {
            arrayList.add(this.d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public n0 r() {
        return new androidx.fragment.app.a(this);
    }

    boolean r1(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        ArrayList<androidx.fragment.app.a> arrayList3 = this.d;
        androidx.fragment.app.a aVar = arrayList3.get(arrayList3.size() - 1);
        this.h = aVar;
        Iterator<n0.a> it = aVar.c.iterator();
        while (it.hasNext()) {
            Fragment fragment = it.next().b;
            if (fragment != null) {
                fragment.mTransitioning = true;
            }
        }
        return q1(arrayList, arrayList2, null, -1, 0);
    }

    void s() {
        androidx.fragment.app.a aVar = this.h;
        if (aVar != null) {
            aVar.u = false;
            aVar.k();
            k0();
            Iterator<o> it = this.o.iterator();
            while (it.hasNext()) {
                it.next().onBackStackChangeCancelled();
            }
        }
    }

    void s1() {
        e0(new r(), false);
    }

    boolean t() {
        boolean zU0 = false;
        for (Fragment fragment : this.c.l()) {
            if (fragment != null) {
                zU0 = U0(fragment);
            }
            if (zU0) {
                return true;
            }
        }
        return false;
    }

    public void t1(Bundle bundle, String str, Fragment fragment) {
        if (fragment.mFragmentManager != this) {
            R1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        bundle.putString(str, fragment.mWho);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.z;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.z)));
            sb.append("}");
        } else {
            w<?> wVar = this.x;
            if (wVar != null) {
                sb.append(wVar.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.x)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    Set<Fragment> u0(androidx.fragment.app.a aVar) {
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < aVar.c.size(); i2++) {
            Fragment fragment = aVar.c.get(i2).b;
            if (fragment != null && aVar.i) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    public void u1(m mVar, boolean z) {
        this.p.o(mVar, z);
    }

    void v1(Fragment fragment) {
        if (T0(2)) {
            Objects.toString(fragment);
            int i2 = fragment.mBackStackNesting;
        }
        boolean zIsInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && zIsInBackStack) {
            return;
        }
        this.c.u(fragment);
        if (U0(fragment)) {
            this.J = true;
        }
        fragment.mRemoving = true;
        O1(fragment);
    }

    List<Fragment> w0() {
        return this.c.l();
    }

    public void w1(o oVar) {
        this.o.remove(oVar);
    }

    public final void x(String str) {
        this.m.remove(str);
        T0(2);
    }

    public k x0(int i2) {
        if (i2 != this.d.size()) {
            return this.d.get(i2);
        }
        androidx.fragment.app.a aVar = this.h;
        if (aVar != null) {
            return aVar;
        }
        throw new IndexOutOfBoundsException();
    }

    public int y0() {
        return this.d.size() + (this.h != null ? 1 : 0);
    }

    void y1(Fragment fragment) {
        this.R.B(fragment);
    }

    Set<w0> z(ArrayList<androidx.fragment.app.a> arrayList, int i2, int i3) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i2 < i3) {
            Iterator<n0.a> it = arrayList.get(i2).c.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().b;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSet.add(w0.u(viewGroup, this));
                }
            }
            i2++;
        }
        return hashSet;
    }

    @SuppressLint({"BanParcelableUsage"})
    static class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = new a();
        String a;
        int b;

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
            public LaunchedFragmentInfo[] newArray(int i) {
                return new LaunchedFragmentInfo[i];
            }
        }

        LaunchedFragmentInfo(String str, int i) {
            this.a = str;
            this.b = i;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.a);
            parcel.writeInt(this.b);
        }

        LaunchedFragmentInfo(Parcel parcel) {
            this.a = parcel.readString();
            this.b = parcel.readInt();
        }
    }
}
