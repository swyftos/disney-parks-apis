package com.disney.wdpro.aligator;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.l;
import androidx.fragment.app.m0;
import androidx.fragment.app.r;
import com.google.common.base.p;
import com.google.common.collect.u0;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class c {
    private static String MARKERS = "com.disney.wdpro.navigation.navigation.navigator.markers";
    private static String PENDING_NAVIGATIONS = "com.disney.wdpro.navigation.navigation.navigator.pending_navigations";
    private r activity;
    private LinkedList<Integer> flowMarkers;
    private FragmentManager fragmentManager;
    private int layoutId;
    private b listener;
    private Bundle pendingNavigations;

    class a implements FragmentManager.o {
        a() {
        }

        public void onBackStackChanged() {
            ArrayList arrayListH = u0.h();
            for (int i = 0; i < c.this.fragmentManager.x0(); i++) {
                arrayListH.add(Integer.valueOf(c.this.fragmentManager.w0(i).getId()));
            }
            c.this.flowMarkers.retainAll(arrayListH);
        }
    }

    public interface b {
        boolean onNavigate(c cVar, NavigationEntry<?> navigationEntry);
    }

    public c(r rVar, Bundle bundle, int i, b bVar) {
        this(rVar, rVar.getSupportFragmentManager(), bundle, i, bVar);
    }

    private int p(int i, Fragment fragment, String str, boolean z, NavigationEntry.b bVar) {
        String resourceName = this.activity.getResources().getResourceName(i);
        if (resourceName == null || !resourceName.startsWith(this.activity.getPackageName())) {
            throw new IllegalArgumentException("Layout id provided to navigator is invalid.");
        }
        m0 m0VarR = this.fragmentManager.r();
        if (bVar != null) {
            m0VarR.x(bVar.enter, bVar.exit, bVar.popEnter, bVar.popExit);
        }
        if (z) {
            m0VarR.i(str);
        }
        return m0VarR.w(i, fragment, str).l();
    }

    private void r(Bundle bundle) {
        if (bundle == null || !bundle.containsKey(PENDING_NAVIGATIONS)) {
            this.pendingNavigations = new Bundle();
        } else {
            this.pendingNavigations = bundle.getBundle(PENDING_NAVIGATIONS);
        }
    }

    public void c(String str, NavigationEntry<?> navigationEntry) {
        this.pendingNavigations.putParcelable(str, navigationEntry);
    }

    public void d() {
        if (this.fragmentManager.x0() > 0) {
            this.fragmentManager.i1(this.fragmentManager.w0(0).getId(), 1);
        }
    }

    public void e(String str) {
        f(str, null);
    }

    public void f(String str, Boolean bool) {
        boolean zBooleanValue;
        NavigationEntry<?> navigationEntry = (NavigationEntry) this.pendingNavigations.getParcelable(str);
        if (bool == null) {
            zBooleanValue = (navigationEntry == null || navigationEntry.isSticky()) ? false : true;
        } else {
            zBooleanValue = bool.booleanValue();
        }
        if (zBooleanValue) {
            o(q(str));
        } else {
            o(navigationEntry);
        }
    }

    public void g() {
        Integer numPollLast = this.flowMarkers.pollLast();
        if (numPollLast != null) {
            this.fragmentManager.i1(numPollLast.intValue(), 1);
        }
    }

    public Activity h() {
        return this.activity;
    }

    public NavigationEntry<?> i(String str) {
        return (NavigationEntry) this.pendingNavigations.getParcelable(str);
    }

    public void j() {
        this.fragmentManager.h1();
    }

    protected void k(DeepLinkNavigationEntry deepLinkNavigationEntry) {
        b bVar = this.listener;
        if ((bVar == null || !bVar.onNavigate(this, deepLinkNavigationEntry)) && deepLinkNavigationEntry.i()) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(deepLinkNavigationEntry.getTarget());
            if (deepLinkNavigationEntry.h() != null) {
                intent.putExtras(deepLinkNavigationEntry.h());
            }
            if (this.activity.getPackageManager().queryIntentActivities(intent, 131072).size() > 0) {
                n(new IntentNavigationEntry.b(intent).build());
            }
        }
    }

    protected void l(DialogFragmentNavigationEntry dialogFragmentNavigationEntry) {
        b bVar = this.listener;
        if (bVar == null || !bVar.onNavigate(this, dialogFragmentNavigationEntry)) {
            dialogFragmentNavigationEntry.getTarget().show(this.fragmentManager, dialogFragmentNavigationEntry.i());
        }
    }

    protected void m(FragmentNavigationEntry fragmentNavigationEntry) {
        b bVar = this.listener;
        if (bVar == null || !bVar.onNavigate(this, fragmentNavigationEntry)) {
            if (fragmentNavigationEntry.k()) {
                d();
            }
            Fragment target = fragmentNavigationEntry.getTarget();
            String strJ = fragmentNavigationEntry.j();
            NavigationEntry.b animations = fragmentNavigationEntry.getAnimations();
            Integer numI = fragmentNavigationEntry.i();
            if (numI == null) {
                numI = Integer.valueOf(this.layoutId);
            }
            if (fragmentNavigationEntry.l()) {
                p(numI.intValue(), target, strJ, false, animations);
            } else {
                if (!fragmentNavigationEntry.m()) {
                    p(numI.intValue(), target, strJ, true, animations);
                    return;
                }
                target.getClass();
                p.z(this.flowMarkers.isEmpty(), "You can only have one subflow. Nested subflows are not supported at the moment.");
                this.flowMarkers.add(Integer.valueOf(p(numI.intValue(), target, null, true, animations)));
            }
        }
    }

    protected void n(IntentNavigationEntry intentNavigationEntry) {
        b bVar = this.listener;
        if (bVar == null || !bVar.onNavigate(this, intentNavigationEntry)) {
            int iO = intentNavigationEntry.o();
            Intent target = intentNavigationEntry.getTarget();
            Bundle bundleN = intentNavigationEntry.n(this.activity);
            if (iO == -1) {
                this.activity.startActivity(target, bundleN);
            } else {
                int iP = intentNavigationEntry.p();
                String strR = intentNavigationEntry.r();
                if (iP == -1 && strR == null) {
                    this.activity.startActivityForResult(target, iO, bundleN);
                } else {
                    Fragment fragmentN0 = iP != -1 ? this.fragmentManager.n0(iP) : this.fragmentManager.o0(strR);
                    if (fragmentN0 == null) {
                        return;
                    } else {
                        this.activity.startActivityFromFragment(fragmentN0, target, iO, bundleN);
                    }
                }
            }
            NavigationEntry.b animations = intentNavigationEntry.getAnimations();
            if (animations != null) {
                this.activity.overridePendingTransition(animations.enter, animations.exit);
            }
        }
    }

    public void o(NavigationEntry<?> navigationEntry) {
        b bVar;
        if (navigationEntry instanceof FragmentNavigationEntry) {
            m((FragmentNavigationEntry) navigationEntry);
            return;
        }
        if (navigationEntry instanceof IntentNavigationEntry) {
            n((IntentNavigationEntry) navigationEntry);
            return;
        }
        if (navigationEntry instanceof DialogFragmentNavigationEntry) {
            l((DialogFragmentNavigationEntry) navigationEntry);
            return;
        }
        if (navigationEntry instanceof DeepLinkNavigationEntry) {
            k((DeepLinkNavigationEntry) navigationEntry);
        } else {
            if (navigationEntry == null || (bVar = this.listener) == null) {
                return;
            }
            bVar.onNavigate(this, navigationEntry);
        }
    }

    public NavigationEntry<?> q(String str) {
        NavigationEntry<?> navigationEntry = (NavigationEntry) this.pendingNavigations.getParcelable(str);
        this.pendingNavigations.remove(str);
        return navigationEntry;
    }

    public void s(Bundle bundle) {
        bundle.putSerializable(MARKERS, this.flowMarkers);
        bundle.putBundle(PENDING_NAVIGATIONS, this.pendingNavigations);
    }

    public DeepLinkNavigationEntry.b t(Uri uri) {
        return new DeepLinkNavigationEntry.b(this, uri);
    }

    public DialogFragmentNavigationEntry.b u(l lVar) {
        return new DialogFragmentNavigationEntry.b(this, lVar);
    }

    public FragmentNavigationEntry.b v(Fragment fragment) {
        p.z(!fragment.isAdded(), "The fragment was already added to an activity before calling the navigator.");
        return new FragmentNavigationEntry.b(this, fragment);
    }

    public IntentNavigationEntry.b w(Intent intent) {
        return new IntentNavigationEntry.b(this, intent);
    }

    public c(Fragment fragment, Bundle bundle, int i, b bVar) {
        this(fragment.getActivity(), fragment.getChildFragmentManager(), bundle, i, bVar);
    }

    private c(r rVar, FragmentManager fragmentManager, Bundle bundle, int i, b bVar) {
        this.activity = rVar;
        this.listener = bVar;
        this.layoutId = i;
        this.fragmentManager = fragmentManager;
        if (bundle != null && bundle.get(MARKERS) != null) {
            this.flowMarkers = u0.m((List) bundle.get(MARKERS));
        } else {
            this.flowMarkers = u0.l();
        }
        r(bundle);
        this.fragmentManager.m(new a());
    }
}
