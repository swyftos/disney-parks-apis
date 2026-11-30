package com.disney.wdpro.virtualqueue.regions;

import android.app.Activity;
import android.content.Context;
import android.location.LocationManager;
import cn.f;
import cn.g;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor;
import com.disney.wdpro.locationservices.location_regions.commons.models.Region;
import com.disney.wdpro.locationservices.location_regions.domain.common.Result;
import com.google.android.exoplayer2.Player;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u000b\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010!\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020&8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;", "Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;", "disneyLocationMonitor", "Landroid/content/Context;", "context", "Landroid/location/LocationManager;", "locationManager", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;Landroid/content/Context;Landroid/location/LocationManager;)V", "", "getRegions", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isLocationEnabled", "()Z", "isLocationPermissionGranted", "Landroid/app/Activity;", "activity", "isLocationPermissionDeniedPermanently", "(Landroid/app/Activity;)Z", "startTracking", "()V", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;", "Landroid/content/Context;", "Landroid/location/LocationManager;", "", "", "regions", "Ljava/util/List;", "()Ljava/util/List;", "setRegions", "(Ljava/util/List;)V", "regionsUnknown", "Z", "getRegionsUnknown", "setRegionsUnknown", "(Z)V", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nVirtualQueueRegions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VirtualQueueRegions.kt\ncom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,62:1\n1563#2:63\n1634#2,3:64\n*S KotlinDebug\n*F\n+ 1 VirtualQueueRegions.kt\ncom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions\n*L\n31#1:63\n31#1:64,3\n*E\n"})
public final class VirtualQueueRegions implements p0 {
    public static final int $stable = 8;
    private final /* synthetic */ p0 $$delegate_0;

    @NotNull
    private final Context context;

    @NotNull
    private final DisneyLocationRegionsMonitor disneyLocationMonitor;

    @NotNull
    private final LocationManager locationManager;

    @NotNull
    private List<String> regions;
    private boolean regionsUnknown;

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.regions.VirtualQueueRegions$getRegions$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.regions.VirtualQueueRegions", f = "VirtualQueueRegions.kt", i = {}, l = {Player.COMMAND_GET_TEXT}, m = "getRegions", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VirtualQueueRegions.this.getRegions(this);
        }
    }

    @Inject
    public VirtualQueueRegions(@NotNull DisneyLocationRegionsMonitor disneyLocationRegionsMonitor, @NotNull Context context, @NotNull LocationManager locationManager) {
        Intrinsics.checkNotNullParameter(disneyLocationRegionsMonitor, "disneyLocationMonitor");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(locationManager, "locationManager");
        this.$$delegate_0 = q0.b();
        this.disneyLocationMonitor = disneyLocationRegionsMonitor;
        this.context = context;
        this.locationManager = locationManager;
        this.regions = CollectionsKt.emptyList();
        this.regionsUnknown = true;
    }

    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    @NotNull
    public final List<String> getRegions() {
        return this.regions;
    }

    public final boolean getRegionsUnknown() {
        return this.regionsUnknown;
    }

    public final boolean isLocationEnabled() {
        return this.locationManager.isProviderEnabled("gps") || this.locationManager.isProviderEnabled("network");
    }

    public final boolean isLocationPermissionDeniedPermanently(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return g.c(activity, f.LOCATION);
    }

    public final boolean isLocationPermissionGranted() {
        return g.e(this.context, f.LOCATION);
    }

    public final void setRegions(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.regions = list;
    }

    public final void setRegionsUnknown(boolean z) {
        this.regionsUnknown = z;
    }

    public final void startTracking() {
        if (!this.disneyLocationMonitor.isTrackingStarted() && isLocationEnabled() && isLocationPermissionGranted()) {
            this.disneyLocationMonitor.startTracking();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Nullable
    public final Object getRegions(@NotNull Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object enteredRegions$default = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(enteredRegions$default);
            if (isLocationPermissionGranted() && isLocationEnabled()) {
                DisneyLocationRegionsMonitor disneyLocationRegionsMonitor = this.disneyLocationMonitor;
                anonymousClass2.label = 1;
                enteredRegions$default = DisneyLocationRegionsMonitor.getEnteredRegions$default(disneyLocationRegionsMonitor, 0L, anonymousClass2, 1, (Object) null);
                if (enteredRegions$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(enteredRegions$default);
        Result.Success success = (Result) enteredRegions$default;
        if (success instanceof Result.Success) {
            Result.Success success2 = success;
            LogInstrumentation.d("DLLocation", "Number of regions " + ((Set) success2.getData()).size());
            Iterable iterable = (Iterable) success2.getData();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(((Region) it.next()).getId());
            }
            this.regions = arrayList;
            this.regionsUnknown = false;
        } else {
            if (!(success instanceof Result.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            LogInstrumentation.d("DLLocation", "error: " + ((Result.Error) success).getError());
            this.regions = CollectionsKt.emptyList();
            this.regionsUnknown = true;
        }
        return Unit.INSTANCE;
    }
}
