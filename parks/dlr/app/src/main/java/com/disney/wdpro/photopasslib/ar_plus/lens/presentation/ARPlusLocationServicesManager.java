package com.disney.wdpro.photopasslib.ar_plus.lens.presentation;

import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor;
import com.disney.wdpro.locationservices.location_regions.commons.models.Region;
import com.disney.wdpro.locationservices.location_regions.domain.common.Result;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.get_entered_regions.DisneyLocationRegionsMonitorError;
import com.disney.wdpro.photopasscommons.ext.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tH\u0086@¢\u0006\u0004\b\f\u0010\rJ$\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ARPlusLocationServicesManager;", "", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;", "disneyLocationMonitor", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;)V", "", "startTracking", "()V", "Lcom/disney/wdpro/photopasscommons/ext/m;", "", "", "getEnteredRegions", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "regions", "", "guestIsWithin", "(Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stopTracking", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nARPlusLocationServicesManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ARPlusLocationServicesManager.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ARPlusLocationServicesManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,57:1\n1563#2:58\n1634#2,3:59\n1761#2,3:62\n*S KotlinDebug\n*F\n+ 1 ARPlusLocationServicesManager.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ARPlusLocationServicesManager\n*L\n25#1:58\n25#1:59,3\n44#1:62,3\n*E\n"})
public final class ARPlusLocationServicesManager {
    public static final int $stable = 8;

    @NotNull
    private final DisneyLocationRegionsMonitor disneyLocationMonitor;

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ARPlusLocationServicesManager$getEnteredRegions$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ARPlusLocationServicesManager", f = "ARPlusLocationServicesManager.kt", i = {}, l = {23}, m = "getEnteredRegions", n = {}, s = {}, v = 1)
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
            return ARPlusLocationServicesManager.this.getEnteredRegions(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ARPlusLocationServicesManager$guestIsWithin$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ARPlusLocationServicesManager", f = "ARPlusLocationServicesManager.kt", i = {0}, l = {41}, m = "guestIsWithin", n = {"regions"}, s = {"L$0"}, v = 1)
    static final class C00471 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00471(Continuation<? super C00471> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ARPlusLocationServicesManager.this.guestIsWithin(null, this);
        }
    }

    @Inject
    public ARPlusLocationServicesManager(@NotNull DisneyLocationRegionsMonitor disneyLocationRegionsMonitor) {
        Intrinsics.checkNotNullParameter(disneyLocationRegionsMonitor, "disneyLocationMonitor");
        this.disneyLocationMonitor = disneyLocationRegionsMonitor;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Nullable
    public final Object getEnteredRegions(@NotNull Continuation<? super m<? extends Set<String>>> continuation) throws NoWhenBranchMatchedException {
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
            DisneyLocationRegionsMonitor disneyLocationRegionsMonitor = this.disneyLocationMonitor;
            anonymousClass2.label = 1;
            enteredRegions$default = DisneyLocationRegionsMonitor.getEnteredRegions$default(disneyLocationRegionsMonitor, 0L, anonymousClass2, 1, (Object) null);
            if (enteredRegions$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(enteredRegions$default);
        }
        Result.Success success = (Result) enteredRegions$default;
        if (success instanceof Result.Success) {
            Iterable iterable = (Iterable) success.getData();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(((Region) it.next()).getId());
            }
            return new m.c(CollectionsKt.toSet(arrayList));
        }
        if (!(success instanceof Result.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        DisneyLocationRegionsMonitorError disneyLocationRegionsMonitorError = (DisneyLocationRegionsMonitorError) ((Result.Error) success).getError();
        if (disneyLocationRegionsMonitorError instanceof DisneyLocationRegionsMonitorError.NoLocationPermissions) {
            return new m.a((Object) null, new Exception("The regions couldn't be found due to user don't provided Location Permissions"), 1, (DefaultConstructorMarker) null);
        }
        if (disneyLocationRegionsMonitorError instanceof DisneyLocationRegionsMonitorError.UnknownException) {
            return new m.a((Object) null, new Exception("The regions couldn't be found. Unknown exception"), 1, (DefaultConstructorMarker) null);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object guestIsWithin(@NotNull Set<String> set, @NotNull Continuation<? super m<Boolean>> continuation) throws NoWhenBranchMatchedException {
        C00471 c00471;
        if (continuation instanceof C00471) {
            c00471 = (C00471) continuation;
            int i = c00471.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00471.label = i - Integer.MIN_VALUE;
            } else {
                c00471 = new C00471(continuation);
            }
        } else {
            c00471 = new C00471(continuation);
        }
        Object enteredRegions = c00471.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00471.label;
        boolean z = true;
        if (i2 == 0) {
            ResultKt.throwOnFailure(enteredRegions);
            c00471.L$0 = set;
            c00471.label = 1;
            enteredRegions = getEnteredRegions(c00471);
            if (enteredRegions == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            set = (Set) c00471.L$0;
            ResultKt.throwOnFailure(enteredRegions);
        }
        m.c cVar = (m) enteredRegions;
        if (!(cVar instanceof m.c)) {
            if (cVar instanceof m.a) {
                return new m.a((Object) null, ((m.a) cVar).a(), 1, (DefaultConstructorMarker) null);
            }
            if (cVar instanceof m.b) {
                return new m.b(Boxing.boxBoolean(false));
            }
            throw new NoWhenBranchMatchedException();
        }
        m.c cVar2 = cVar;
        Objects.toString(cVar2.a());
        Iterable iterable = (Iterable) cVar2.a();
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            z = false;
        } else {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (set.contains((String) it.next())) {
                }
            }
            z = false;
        }
        return new m.c(Boxing.boxBoolean(z));
    }

    public final void startTracking() {
        this.disneyLocationMonitor.startTracking();
    }

    public final void stopTracking() {
        this.disneyLocationMonitor.stopTracking();
    }
}
