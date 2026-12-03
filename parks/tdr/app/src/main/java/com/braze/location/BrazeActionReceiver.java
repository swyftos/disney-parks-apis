package com.braze.location;

import Ka.p;
import Q4.e;
import Q4.i;
import Xa.J;
import Xa.L;
import Xa.a0;
import Xa.g;
import Xa.q0;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.braze.BrazeInternal;
import com.braze.enums.GeofenceTransitionType;
import com.braze.location.BrazeActionReceiver;
import com.braze.models.outgoing.BrazeLocation;
import com.braze.support.BrazeLogger;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import za.G;
import za.s;

/* JADX INFO: compiled from: BrazeActionReceiver.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/braze/location/BrazeActionReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lza/G;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "ActionReceiver", "android-sdk-location_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BrazeActionReceiver extends BroadcastReceiver {

    /* JADX INFO: compiled from: BrazeActionReceiver.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/braze/location/BrazeActionReceiver$ActionReceiver;", "", "Landroid/content/Context;", "applicationContext", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Context;Landroid/content/Intent;)V", "Lza/G;", "run", "()V", "performWork", "Landroid/content/Context;", "Landroid/content/Intent;", "", "action", "Ljava/lang/String;", "Companion", "android-sdk-location_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ActionReceiver {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String action;
        private final Context applicationContext;
        private final Intent intent;

        /* JADX INFO: compiled from: BrazeActionReceiver.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/braze/location/BrazeActionReceiver$ActionReceiver$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "applicationContext", "Landroid/location/Location;", "location", "", "handleSingleLocationUpdate", "(Landroid/content/Context;Landroid/location/Location;)Z", "LQ4/i;", "geofenceEvent", "handleGeofenceEvent", "(Landroid/content/Context;LQ4/i;)Z", "android-sdk-location_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(k kVar) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final String handleGeofenceEvent$lambda$1(int i5) {
                return "Location Services error: " + i5;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final String handleGeofenceEvent$lambda$4(int i5) {
                return "Unsupported transition type received: " + i5;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final boolean handleSingleLocationUpdate(Context applicationContext, Location location) throws NoWhenBranchMatchedException {
                try {
                    BrazeInternal.logLocationRecordedEvent(applicationContext, new BrazeLocation(location));
                    return true;
                } catch (Exception e5) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: L2.j
                        public final Object invoke() {
                            return BrazeActionReceiver.ActionReceiver.Companion.handleSingleLocationUpdate$lambda$0();
                        }
                    }, 4, (Object) null);
                    return false;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final String handleSingleLocationUpdate$lambda$0() {
                return "Exception while processing single location update";
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final boolean handleGeofenceEvent(Context applicationContext, i geofenceEvent) throws NoWhenBranchMatchedException {
                t.f(applicationContext, "applicationContext");
                t.f(geofenceEvent, "geofenceEvent");
                if (geofenceEvent.e()) {
                    final int iB = geofenceEvent.b();
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.k
                        public final Object invoke() {
                            return BrazeActionReceiver.ActionReceiver.Companion.handleGeofenceEvent$lambda$1(iB);
                        }
                    }, 6, (Object) null);
                    return false;
                }
                final int iC = geofenceEvent.c();
                List listD = geofenceEvent.d();
                if (1 == iC) {
                    if (listD != null) {
                        Iterator it = listD.iterator();
                        while (it.hasNext()) {
                            String strD = ((e) it.next()).d();
                            t.e(strD, "getRequestId(...)");
                            BrazeInternal.recordGeofenceTransition(applicationContext, strD, GeofenceTransitionType.ENTER);
                        }
                    }
                    return true;
                }
                if (2 != iC) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.l
                        public final Object invoke() {
                            return BrazeActionReceiver.ActionReceiver.Companion.handleGeofenceEvent$lambda$4(iC);
                        }
                    }, 6, (Object) null);
                    return false;
                }
                if (listD != null) {
                    Iterator it2 = listD.iterator();
                    while (it2.hasNext()) {
                        String strD2 = ((e) it2.next()).d();
                        t.e(strD2, "getRequestId(...)");
                        BrazeInternal.recordGeofenceTransition(applicationContext, strD2, GeofenceTransitionType.EXIT);
                    }
                }
                return true;
            }

            private Companion() {
            }
        }

        public ActionReceiver(Context context, Intent intent) {
            t.f(context, "applicationContext");
            t.f(intent, "intent");
            this.applicationContext = context;
            this.intent = intent;
            this.action = intent.getAction();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String performWork$lambda$1(ActionReceiver actionReceiver) {
            return "Received intent with action " + actionReceiver.action;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String performWork$lambda$2() {
            return "Received intent with null action. Doing nothing.";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String performWork$lambda$3(ActionReceiver actionReceiver) {
            return "BrazeActionReceiver received intent with geofence transition: " + actionReceiver.action;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String performWork$lambda$5(ActionReceiver actionReceiver) {
            return "BrazeActionReceiver received intent with single location update: " + actionReceiver.action;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String performWork$lambda$7(ActionReceiver actionReceiver) {
            return "Unknown intent received in BrazeActionReceiver with action: " + actionReceiver.action;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String run$lambda$0(ActionReceiver actionReceiver) {
            return "Caught exception while performing the BrazeActionReceiver work. Action: " + actionReceiver.action + " Intent: " + actionReceiver.intent;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void performWork() throws NoWhenBranchMatchedException {
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.e
                public final Object invoke() {
                    return BrazeActionReceiver.ActionReceiver.performWork$lambda$1(this.f2754a);
                }
            }, 7, (Object) null);
            String str = this.action;
            if (str == null) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.f
                    public final Object invoke() {
                        return BrazeActionReceiver.ActionReceiver.performWork$lambda$2();
                    }
                }, 7, (Object) null);
                return;
            }
            if (t.a(str, "com.braze.action.receiver.BRAZE_GEOFENCE_UPDATE")) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.g
                    public final Object invoke() {
                        return BrazeActionReceiver.ActionReceiver.performWork$lambda$3(this.f2755a);
                    }
                }, 7, (Object) null);
                i iVarA = i.a(this.intent);
                if (iVarA != null) {
                    INSTANCE.handleGeofenceEvent(this.applicationContext, iVarA);
                    return;
                }
                return;
            }
            if (!t.a(str, "com.braze.action.receiver.SINGLE_LOCATION_UPDATE")) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.i
                    public final Object invoke() {
                        return BrazeActionReceiver.ActionReceiver.performWork$lambda$7(this.f2757a);
                    }
                }, 6, (Object) null);
                return;
            }
            Location location = null;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.h
                public final Object invoke() {
                    return BrazeActionReceiver.ActionReceiver.performWork$lambda$5(this.f2756a);
                }
            }, 7, (Object) null);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle extras = this.intent.getExtras();
                if (extras != null) {
                    location = (Location) extras.getParcelable("location", Location.class);
                }
            } else {
                Bundle extras2 = this.intent.getExtras();
                location = (Location) (extras2 != null ? extras2.get("location") : null);
            }
            if (location != null) {
                INSTANCE.handleSingleLocationUpdate(this.applicationContext, location);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void run() throws NoWhenBranchMatchedException {
            try {
                performWork();
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: L2.d
                    public final Object invoke() {
                        return BrazeActionReceiver.ActionReceiver.run$lambda$0(this.f2753a);
                    }
                }, 4, (Object) null);
            }
        }
    }

    /* JADX INFO: renamed from: com.braze.location.BrazeActionReceiver$onReceive$3, reason: invalid class name */
    /* JADX INFO: compiled from: BrazeActionReceiver.kt */
    @f(c = "com.braze.location.BrazeActionReceiver$onReceive$3", f = "BrazeActionReceiver.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/J;", "Lza/G;", "<anonymous>", "(LXa/J;)V"}, k = 3, mv = {2, 0, 0})
    static final class AnonymousClass3 extends l implements p<J, Ca.e<? super G>, Object> {
        final /* synthetic */ ActionReceiver $actionReceiver;
        final /* synthetic */ BroadcastReceiver.PendingResult $pendingResult;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(ActionReceiver actionReceiver, BroadcastReceiver.PendingResult pendingResult, Ca.e<? super AnonymousClass3> eVar) {
            super(2, eVar);
            this.$actionReceiver = actionReceiver;
            this.$pendingResult = pendingResult;
        }

        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            return new AnonymousClass3(this.$actionReceiver, this.$pendingResult, eVar);
        }

        public final Object invoke(J j5, Ca.e<? super G> eVar) {
            return create(j5, eVar).invokeSuspend(G.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Da.b.f();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            this.$actionReceiver.run();
            this.$pendingResult.finish();
            return G.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onReceive$lambda$0() {
        return "BrazeActionReceiver received null intent. Doing nothing.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onReceive$lambda$1() {
        return "BrazeActionReceiver received null context. Doing nothing.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws NoWhenBranchMatchedException {
        if (intent == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.a
                public final Object invoke() {
                    return BrazeActionReceiver.onReceive$lambda$0();
                }
            }, 6, (Object) null);
            return;
        }
        if (context == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.b
                public final Object invoke() {
                    return BrazeActionReceiver.onReceive$lambda$1();
                }
            }, 6, (Object) null);
            return;
        }
        Context applicationContext = context.getApplicationContext();
        BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
        t.c(applicationContext);
        g.d(q0.a, a0.b(), (L) null, new AnonymousClass3(new ActionReceiver(applicationContext, intent), pendingResultGoAsync, null), 2, (Object) null);
    }
}
