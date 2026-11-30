package com.braze.managers;

import android.content.Context;
import com.baidu.platform.comapi.map.MapController;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.location.IBrazeLocationApi;
import com.braze.models.IBrazeLocation;
import com.braze.models.k;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class o implements k0 {
    public static final n d = new n();
    public final q a;
    public final BrazeConfigurationProvider b;
    public final com.braze.location.b c;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public o(Context context, q qVar, BrazeConfigurationProvider brazeConfigurationProvider) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qVar, "brazeManager");
        Intrinsics.checkNotNullParameter(brazeConfigurationProvider, "appConfigurationProvider");
        this.a = qVar;
        this.b = brazeConfigurationProvider;
        com.braze.location.b bVar = new com.braze.location.b(context, d.a(brazeConfigurationProvider), brazeConfigurationProvider);
        this.c = bVar;
        if (bVar.a != null) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: ff.v4
            public final Object invoke() {
                return com.braze.managers.o.c();
            }
        }, 6, (Object) null);
    }

    public static final String a() {
        return "Location collection enabled via sdk configuration.";
    }

    public static final String b() {
        return "Location collection disabled via sdk configuration.";
    }

    public static final String c() {
        return "***Location API not found. Please include android-sdk-location module***";
    }

    public static final String e() {
        return "Location collection is disabled. Not logging location recorded event.";
    }

    public static final String f() {
        return "Failed to log location recorded event.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean d() throws NoWhenBranchMatchedException {
        if (this.b.isLocationCollectionEnabled()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: ff.x4
                public final Object invoke() {
                    return com.braze.managers.o.a();
                }
            }, 6, (Object) null);
            return false;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: ff.y4
            public final Object invoke() {
                return com.braze.managers.o.b();
            }
        }, 6, (Object) null);
        return true;
    }

    public final boolean g() {
        com.braze.location.b bVar = this.c;
        Function1<? super IBrazeLocation, Unit> function1 = new Function1() { // from class: ff.w4
            public final Object invoke(Object obj) {
                return com.braze.managers.o.a(this.a, (IBrazeLocation) obj);
            }
        };
        bVar.getClass();
        Intrinsics.checkNotNullParameter(function1, "locationUpdateCallback");
        IBrazeLocationApi iBrazeLocationApi = bVar.a;
        if (iBrazeLocationApi != null) {
            return iBrazeLocationApi.requestSingleLocationUpdate(function1);
        }
        return false;
    }

    public static final String b(IBrazeLocation iBrazeLocation) {
        return "Invoked manualSetUserLocation for " + iBrazeLocation;
    }

    public final boolean a(final IBrazeLocation iBrazeLocation) {
        o oVar;
        Intrinsics.checkNotNullParameter(iBrazeLocation, MapController.LOCATION_LAYER_TAG);
        try {
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            oVar = this;
            try {
                BrazeLogger.brazelog$default(brazeLogger, (Object) oVar, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: ff.s4
                    public final Object invoke() {
                        return com.braze.managers.o.b(iBrazeLocation);
                    }
                }, 6, (Object) null);
                if (d()) {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: ff.t4
                        public final Object invoke() {
                            return com.braze.managers.o.e();
                        }
                    }, 6, (Object) null);
                    return false;
                }
                k kVarA = com.braze.models.outgoing.event.b.g.a(iBrazeLocation);
                if (kVarA == null) {
                    return true;
                }
                oVar = this;
                oVar.a.a(kVarA);
                return true;
            } catch (Exception e) {
                e = e;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) oVar, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: ff.u4
                    public final Object invoke() {
                        return com.braze.managers.o.f();
                    }
                }, 4, (Object) null);
                return false;
            }
        } catch (Exception e2) {
            e = e2;
            oVar = this;
        }
    }

    public static final Unit a(o oVar, IBrazeLocation iBrazeLocation) {
        Intrinsics.checkNotNullParameter(iBrazeLocation, "it");
        oVar.a(iBrazeLocation);
        return Unit.INSTANCE;
    }
}
