package com.disney.wdpro.locationservices.location_core.geofence.on_boot;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_core.GeofenceHelper;
import com.disney.wdpro.locationservices.location_core.extensions.BroadcastReceiverExtensionsKt;
import com.disney.wdpro.locationservices.location_core.geofence.model.DisneyGeofence;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H¦@¢\u0006\u0002\u0010\u0007J\u001c\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/geofence/on_boot/DisneyGeofenceBootCompletedReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "getGeofences", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_core/geofence/model/DisneyGeofence;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onReceive", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class DisneyGeofenceBootCompletedReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_core.geofence.on_boot.DisneyGeofenceBootCompletedReceiver$onReceive$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ItineraryCacheAnalyticsUtils.EMPTY_FIELD}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_core.geofence.on_boot.DisneyGeofenceBootCompletedReceiver$onReceive$1", f = "DisneyGeofenceBootCompletedReceiver.kt", i = {0, 0, 1, 1, 1, 1, 1, 1}, l = {24, 29}, m = "invokeSuspend", n = {"it", "$i$a$-let-DisneyGeofenceBootCompletedReceiver$onReceive$1$1", "it", "geofences", "appContextWeakRef", "appContext", "geofenceHelper", "$i$a$-let-DisneyGeofenceBootCompletedReceiver$onReceive$1$1"}, s = {"L$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ DisneyGeofenceBootCompletedReceiver this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, DisneyGeofenceBootCompletedReceiver disneyGeofenceBootCompletedReceiver, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$context = context;
            this.this$0 = disneyGeofenceBootCompletedReceiver;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.this$0, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0070 A[Catch: Exception -> 0x00a8, TryCatch #0 {Exception -> 0x00a8, blocks: (B:7:0x0022, B:12:0x0035, B:21:0x0053, B:23:0x0063, B:26:0x006a, B:28:0x0070, B:31:0x00a0, B:32:0x00a7, B:15:0x003c, B:17:0x0040), top: B:37:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:31:0x00a0 A[Catch: Exception -> 0x00a8, TryCatch #0 {Exception -> 0x00a8, blocks: (B:7:0x0022, B:12:0x0035, B:21:0x0053, B:23:0x0063, B:26:0x006a, B:28:0x0070, B:31:0x00a0, B:32:0x00a7, B:15:0x003c, B:17:0x0040), top: B:37:0x0008 }] */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x009d, code lost:
        
            if (r6.addGeofences(r8, r7) == r0) goto L30;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Context context;
            int i;
            List<DisneyGeofence> list;
            WeakReference weakReference;
            List<DisneyGeofence> list2;
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        i = this.I$0;
                        context = (Context) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        list = (List) obj;
                        weakReference = new WeakReference(context.getApplicationContext());
                        list2 = list;
                        if (list2 != null && !list2.isEmpty()) {
                            obj2 = weakReference.get();
                            if (obj2 != null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            Context context2 = (Context) obj2;
                            GeofenceHelper geofenceHelper = new GeofenceHelper(context2);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(context);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(list);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(weakReference);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(geofenceHelper);
                            this.I$0 = i;
                            this.label = 2;
                        }
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                Context context3 = this.$context;
                if (context3 != null) {
                    DisneyGeofenceBootCompletedReceiver disneyGeofenceBootCompletedReceiver = this.this$0;
                    this.L$0 = context3;
                    this.I$0 = 0;
                    this.label = 1;
                    Object geofences = disneyGeofenceBootCompletedReceiver.getGeofences(this);
                    if (geofences != coroutine_suspended) {
                        context = context3;
                        obj = geofences;
                        i = 0;
                        list = (List) obj;
                        weakReference = new WeakReference(context.getApplicationContext());
                        list2 = list;
                        if (list2 != null) {
                            obj2 = weakReference.get();
                            if (obj2 != null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            Context context4 = (Context) obj2;
                            GeofenceHelper geofenceHelper2 = new GeofenceHelper(context4);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(context);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(list);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(weakReference);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(context4);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(geofenceHelper2);
                            this.I$0 = i;
                            this.label = 2;
                        }
                    }
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Nullable
    public abstract Object getGeofences(@NotNull Continuation<? super List<DisneyGeofence>> continuation);

    @Override // android.content.BroadcastReceiver
    public void onReceive(@Nullable Context context, @Nullable Intent intent) {
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "android.intent.action.BOOT_COMPLETED")) {
            BroadcastReceiverExtensionsKt.goAsync$default(this, null, new AnonymousClass1(context, this, null), 1, null);
        }
    }
}
