package com.newrelic.agent.android.instrumentation.androidx.navigation;

import android.os.Bundle;
import com.newrelic.agent.android.FeatureFlag;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.instrumentation.InstrumentationDelegate;
import com.newrelic.agent.android.instrumentation.ReplaceCallSite;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import n1.m;
import u8.f0;
import u8.l2;
import u8.n0;
import u8.v1;
import u8.y1;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class NavigationController extends InstrumentationDelegate {
    private static Set<FeatureFlag> requiredFeatures = new HashSet<FeatureFlag>() { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController.1
        {
            add(FeatureFlag.Jetpack);
        }
    };

    @ReplaceCallSite(isStatic = Defaults.COLLECT_NETWORK_ERRORS)
    public static void invoke(v1 v1Var, final f0 f0Var, final m mVar, int i) {
        v1Var.I(f0Var.d().o(), f0Var.b());
        InstrumentationDelegate.executor.submit(new Runnable() { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.d
            @Override // java.lang.Runnable
            public final void run() {
                NavigationController.lambda$invoke$1(f0Var, mVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$invoke$1(f0 f0Var, m mVar) {
        InstrumentationDelegate.log.debug("invoke(NavController, NavBackStackEntry, Composer, int)");
        InstrumentationDelegate.analyticsController.recordBreadcrumb("Compose", new HashMap<String, Object>(f0Var, mVar) { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController.3
            final /* synthetic */ m val$composer;
            final /* synthetic */ f0 val$navBackStackEntry;

            {
                this.val$navBackStackEntry = f0Var;
                this.val$composer = mVar;
                put("span", "invoke");
                put("navBackStackEntry.id", Integer.valueOf(f0Var.d().o()));
                if (f0Var.b() != null) {
                    put("navBackStackEntry.arguments", f0Var.b().toString());
                }
                put("composer.rememberedValue", mVar.N());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$navigate$2(int i, y1 y1Var, l2.a aVar) {
        InstrumentationDelegate.log.debug("navigate(NavController, int, Bundle, NavOptions, Navigator.Extras)");
        InstrumentationDelegate.analyticsController.recordBreadcrumb("Compose", new HashMap<String, Object>(i, y1Var, aVar) { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController.4
            final /* synthetic */ l2.a val$extras;
            final /* synthetic */ y1 val$options;
            final /* synthetic */ int val$resId;

            {
                this.val$resId = i;
                this.val$options = y1Var;
                this.val$extras = aVar;
                put("span", "navigate");
                put("resId", Integer.valueOf(i));
                if (y1Var.f() != null) {
                    put("options.popUpToRoute", y1Var.f());
                }
                if (-1 != y1Var.a()) {
                    put("options.enterAnim", Integer.valueOf(y1Var.a()));
                }
                if (-1 != y1Var.b()) {
                    put("options.exitAnim", Integer.valueOf(y1Var.b()));
                }
                if (-1 != y1Var.c()) {
                    put("options.popEnterAnim", Integer.valueOf(y1Var.c()));
                }
                if (-1 != y1Var.d()) {
                    put("options.popExitAnim", Integer.valueOf(y1Var.d()));
                }
                put("extras", aVar == null ? SafeJsonPrimitive.NULL_STRING : aVar.toString());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$navigate$default$0(String str, y1 y1Var, l2.a aVar) {
        InstrumentationDelegate.log.debug("navigate$default(NavController, String, NavOptions, Navigator.Extras, int, Object)");
        InstrumentationDelegate.analyticsController.recordBreadcrumb("Compose", new HashMap<String, Object>(str, y1Var, aVar) { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController.2
            final /* synthetic */ l2.a val$extras;
            final /* synthetic */ y1 val$options;
            final /* synthetic */ String val$route;

            {
                this.val$route = str;
                this.val$options = y1Var;
                this.val$extras = aVar;
                put("span", "navigate");
                put("route", str);
                if (y1Var != null) {
                    put("restoreState", Boolean.valueOf(y1Var.l()));
                    put("popUpToInclusive", Boolean.valueOf(y1Var.i()));
                    put("popUpToSaveState", Boolean.valueOf(y1Var.k()));
                    if (y1Var.f() != null) {
                        put("options.popUpToRoute", y1Var.f());
                    }
                    if (-1 != y1Var.a()) {
                        put("options.enterAnim", Integer.valueOf(y1Var.a()));
                    }
                    if (-1 != y1Var.b()) {
                        put("options.exitAnim", Integer.valueOf(y1Var.b()));
                    }
                    if (-1 != y1Var.c()) {
                        put("options.popEnterAnim", Integer.valueOf(y1Var.c()));
                    }
                    if (-1 != y1Var.d()) {
                        put("options.popExitAnim", Integer.valueOf(y1Var.d()));
                    }
                }
                if (aVar != null) {
                    put("extras", aVar);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$navigateUp$3(boolean z) {
        InstrumentationDelegate.log.debug("navigateUp(NavController)");
        InstrumentationDelegate.analyticsController.recordBreadcrumb("Compose", new HashMap<String, Object>(z) { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController.5
            final /* synthetic */ boolean val$rc;

            {
                this.val$rc = z;
                put("span", "navigateUp");
                put("result", Boolean.valueOf(z));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$popBackStack$5(int i, boolean z, boolean z2, boolean z3) {
        InstrumentationDelegate.log.debug("popBackStack(NavController, int, boolean, boolean)");
        InstrumentationDelegate.analyticsController.recordBreadcrumb("Compose", new HashMap<String, Object>(i, z, z2, z3) { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController.7
            final /* synthetic */ int val$destinationId;
            final /* synthetic */ boolean val$inclusive;
            final /* synthetic */ boolean val$rc;
            final /* synthetic */ boolean val$saveState;

            {
                this.val$destinationId = i;
                this.val$inclusive = z;
                this.val$saveState = z2;
                this.val$rc = z3;
                put("span", "popBackStack");
                put("destinationId", Integer.valueOf(i));
                put("inclusive", Boolean.valueOf(z));
                put("saveState", Boolean.valueOf(z2));
                put("result", Boolean.valueOf(z3));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$popBackStack$6(String str, boolean z, boolean z2, boolean z3) {
        InstrumentationDelegate.log.debug("popBackStack(NavController, String, boolean, boolean) ");
        InstrumentationDelegate.analyticsController.recordBreadcrumb("Compose", new HashMap<String, Object>(str, z, z2, z3) { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController.8
            final /* synthetic */ boolean val$inclusive;
            final /* synthetic */ boolean val$rc;
            final /* synthetic */ String val$route;
            final /* synthetic */ boolean val$saveState;

            {
                this.val$route = str;
                this.val$inclusive = z;
                this.val$saveState = z2;
                this.val$rc = z3;
                put("span", "popBackStack");
                put("route", str);
                put("inclusive", Boolean.valueOf(z));
                put("saveState", Boolean.valueOf(z2));
                put("result", Boolean.valueOf(z3));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$popBackStack$7(boolean z) {
        InstrumentationDelegate.log.debug("boolean popBackStack(NavHostController)");
        InstrumentationDelegate.analyticsController.recordBreadcrumb("Compose", new HashMap<String, Object>(z) { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController.9
            final /* synthetic */ boolean val$rc;

            {
                this.val$rc = z;
                put("span", "popBackStack");
                put("result", Boolean.valueOf(z));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$popBackStack$default$4(String str, boolean z, boolean z2) {
        InstrumentationDelegate.log.debug("popBackStack$default(NavController, String, boolean, boolean, int, Object)");
        InstrumentationDelegate.analyticsController.recordBreadcrumb("Compose", new HashMap<String, Object>(str, z, z2) { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController.6
            final /* synthetic */ boolean val$inclusive;
            final /* synthetic */ String val$route;
            final /* synthetic */ boolean val$saveState;

            {
                this.val$route = str;
                this.val$inclusive = z;
                this.val$saveState = z2;
                put("span", "popBackStack");
                put("route", str);
                put("inclusive", Boolean.valueOf(z));
                put("saveState", Boolean.valueOf(z2));
            }
        });
    }

    @ReplaceCallSite
    public static void navigate(n0 n0Var, final int i, Bundle bundle, final y1 y1Var, final l2.a aVar) {
        n0Var.K(i, bundle, y1Var, aVar);
        InstrumentationDelegate.submit(requiredFeatures, new Runnable() { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.e
            @Override // java.lang.Runnable
            public final void run() {
                NavigationController.lambda$navigate$2(i, y1Var, aVar);
            }
        });
    }

    @ReplaceCallSite(isStatic = Defaults.COLLECT_NETWORK_ERRORS)
    public static void navigate$default(n0 n0Var, final String str, final y1 y1Var, final l2.a aVar, int i, Object obj) {
        n0Var.M(str, y1Var, aVar);
        InstrumentationDelegate.submit(requiredFeatures, new Runnable() { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.g
            @Override // java.lang.Runnable
            public final void run() {
                NavigationController.lambda$navigate$default$0(str, y1Var, aVar);
            }
        });
    }

    @ReplaceCallSite
    public static boolean navigateUp(n0 n0Var) {
        final boolean zQ = n0Var.Q();
        InstrumentationDelegate.submit(requiredFeatures, new Runnable() { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.b
            @Override // java.lang.Runnable
            public final void run() {
                NavigationController.lambda$navigateUp$3(zQ);
            }
        });
        return zQ;
    }

    @ReplaceCallSite
    public static boolean popBackStack(n0 n0Var, final int i, final boolean z, final boolean z2) {
        final boolean zT = n0Var.T(i, z, z2);
        InstrumentationDelegate.submit(requiredFeatures, new Runnable() { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.f
            @Override // java.lang.Runnable
            public final void run() {
                NavigationController.lambda$popBackStack$5(i, z, z2, zT);
            }
        });
        return zT;
    }

    @ReplaceCallSite(isStatic = Defaults.COLLECT_NETWORK_ERRORS)
    public static void popBackStack$default(n0 n0Var, final String str, final boolean z, final boolean z2, int i, Object obj) {
        n0Var.U(str, z, z2);
        InstrumentationDelegate.submit(requiredFeatures, new Runnable() { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.c
            @Override // java.lang.Runnable
            public final void run() {
                NavigationController.lambda$popBackStack$default$4(str, z, z2);
            }
        });
    }

    @ReplaceCallSite
    public static boolean popBackStack(n0 n0Var, final String str, final boolean z, final boolean z2) {
        final boolean zU = n0Var.U(str, z, z2);
        InstrumentationDelegate.submit(requiredFeatures, new Runnable() { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.a
            @Override // java.lang.Runnable
            public final void run() {
                NavigationController.lambda$popBackStack$6(str, z, z2, zU);
            }
        });
        return zU;
    }

    @ReplaceCallSite
    public static boolean popBackStack(v1 v1Var) {
        final boolean zR = v1Var.R();
        InstrumentationDelegate.submit(requiredFeatures, new Runnable() { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.h
            @Override // java.lang.Runnable
            public final void run() {
                NavigationController.lambda$popBackStack$7(zR);
            }
        });
        return zR;
    }
}
