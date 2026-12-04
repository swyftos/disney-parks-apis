package com.braze.managers;

import android.content.Context;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.location.IBrazeLocationApi;
import com.braze.models.IBrazeLocation;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class p implements p0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o f14690d = new o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f14691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BrazeConfigurationProvider f14692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.braze.location.b f14693c;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public p(Context context, r rVar, BrazeConfigurationProvider brazeConfigurationProvider) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(rVar, "brazeManager");
        kotlin.jvm.internal.t.f(brazeConfigurationProvider, "appConfigurationProvider");
        this.f14691a = rVar;
        this.f14692b = brazeConfigurationProvider;
        com.braze.location.b bVar = new com.braze.location.b(context, f14690d.a(brazeConfigurationProvider), brazeConfigurationProvider);
        this.f14693c = bVar;
        if (bVar.f14529a != null) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: M2.p2
            public final Object invoke() {
                return com.braze.managers.p.c();
            }
        }, 6, (Object) null);
    }

    public static final String a() {
        return "Automatic location collection enabled via sdk configuration.";
    }

    public static final String b() {
        return "Automatic location collection disabled via sdk configuration.";
    }

    public static final String c() {
        return "***Location API not found. Please include android-sdk-location module***";
    }

    public static final String e() {
        return "Failed to log location recorded event.";
    }

    public static final String g() {
        return "Automatic location collection is disabled. Not requesting location update.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean d() throws NoWhenBranchMatchedException {
        if (this.f14692b.isAutomaticLocationCollectionEnabled()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: M2.q2
                public final Object invoke() {
                    return com.braze.managers.p.a();
                }
            }, 6, (Object) null);
            return false;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: M2.r2
            public final Object invoke() {
                return com.braze.managers.p.b();
            }
        }, 6, (Object) null);
        return true;
    }

    public final boolean f() {
        if (d()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: M2.n2
                public final Object invoke() {
                    return com.braze.managers.p.g();
                }
            }, 6, (Object) null);
            return false;
        }
        com.braze.location.b bVar = this.f14693c;
        Ka.l<? super IBrazeLocation, G> lVar = new Ka.l() { // from class: M2.o2
            public final Object invoke(Object obj) {
                return com.braze.managers.p.a(this.f2978a, (IBrazeLocation) obj);
            }
        };
        bVar.getClass();
        kotlin.jvm.internal.t.f(lVar, "locationUpdateCallback");
        IBrazeLocationApi iBrazeLocationApi = bVar.f14529a;
        if (iBrazeLocationApi != null) {
            return iBrazeLocationApi.requestSingleLocationUpdate(lVar);
        }
        return false;
    }

    public static final String b(IBrazeLocation iBrazeLocation) {
        return "Invoked manualSetUserLocation for " + iBrazeLocation;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean a(final IBrazeLocation iBrazeLocation) throws NoWhenBranchMatchedException {
        p pVar;
        kotlin.jvm.internal.t.f(iBrazeLocation, "location");
        try {
            pVar = this;
            try {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) pVar, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: M2.s2
                    public final Object invoke() {
                        return com.braze.managers.p.b(iBrazeLocation);
                    }
                }, 6, (Object) null);
                com.braze.models.k kVarA = com.braze.models.outgoing.event.b.f14798g.a(iBrazeLocation);
                if (kVarA == null) {
                    return true;
                }
                pVar = this;
                pVar.f14691a.a(kVarA);
                return true;
            } catch (Exception e5) {
                e = e5;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) pVar, BrazeLogger.Priority.E, (Throwable) e, false, new Ka.a() { // from class: M2.t2
                    public final Object invoke() {
                        return com.braze.managers.p.e();
                    }
                }, 4, (Object) null);
                return false;
            }
        } catch (Exception e6) {
            e = e6;
            pVar = this;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G a(p pVar, IBrazeLocation iBrazeLocation) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(iBrazeLocation, "it");
        pVar.a(iBrazeLocation);
        return G.a;
    }
}
