package com.disney.wdpro.dlr.location;

import com.disney.dpep_core.location.DpepCoreLocationRepository;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor;
import com.disney.wdpro.locationservices.location_regions.commons.models.Region;
import com.disney.wdpro.locationservices.location_regions.domain.common.Result;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.m3;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.x1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0096@¢\u0006\u0004\b\n\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dlr/location/a;", "Lcom/disney/dpep_core/location/DpepCoreLocationRepository;", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;", "locationRegionsMonitor", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;)V", "", "countryCodeForCurrentLocation", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "enteredRegions", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDpepCoreLocationRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DpepCoreLocationRepositoryImpl.kt\ncom/disney/wdpro/dlr/location/DpepCoreLocationRepositoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n1586#2:37\n1661#2,3:38\n*S KotlinDebug\n*F\n+ 1 DpepCoreLocationRepositoryImpl.kt\ncom/disney/wdpro/dlr/location/DpepCoreLocationRepositoryImpl\n*L\n33#1:37\n33#1:38,3\n*E\n"})
public final class a implements DpepCoreLocationRepository {

    @NotNull
    private final DisneyLocationRegionsMonitor locationRegionsMonitor;

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.location.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.location.DpepCoreLocationRepositoryImpl", f = "DpepCoreLocationRepositoryImpl.kt", i = {}, l = {19}, m = "countryCodeForCurrentLocation", n = {}, s = {}, v = 1)
    static final class C0004a extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C0004a(Continuation<? super C0004a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.countryCodeForCurrentLocation(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.location.DpepCoreLocationRepositoryImpl", f = "DpepCoreLocationRepositoryImpl.kt", i = {0}, l = {29}, m = "enteredRegions", n = {"deferred"}, s = {"L$0"}, v = 1)
    static final class b extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.enteredRegions(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "", "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Region;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/Set;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dlr.location.DpepCoreLocationRepositoryImpl$enteredRegions$deferred$1", f = "DpepCoreLocationRepositoryImpl.kt", i = {}, l = {26}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Set<? extends Region>>, Object> {
        int label;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DisneyLocationRegionsMonitor disneyLocationRegionsMonitor = a.this.locationRegionsMonitor;
                long millis = TimeUnit.HOURS.toMillis(1L);
                this.label = 1;
                obj = disneyLocationRegionsMonitor.getEnteredRegions(millis, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return com.disney.wdpro.locationservices.location_regions.domain.common.ResultKt.getData((Result) obj);
        }

        public final Object invoke(p0 p0Var, Continuation<? super Set<Region>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "", "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Region;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/Set;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dlr.location.DpepCoreLocationRepositoryImpl$enteredRegions$regions$1", f = "DpepCoreLocationRepositoryImpl.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Set<? extends Region>>, Object> {
        final /* synthetic */ w0<Set<Region>> $deferred;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(w0<? extends Set<Region>> w0Var, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$deferred = w0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.$deferred, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            w0<Set<Region>> w0Var = this.$deferred;
            this.label = 1;
            Object objAwait = w0Var.await(this);
            return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Set<Region>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public a(@NotNull DisneyLocationRegionsMonitor disneyLocationRegionsMonitor) {
        Intrinsics.checkNotNullParameter(disneyLocationRegionsMonitor, "locationRegionsMonitor");
        this.locationRegionsMonitor = disneyLocationRegionsMonitor;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public Object countryCodeForCurrentLocation(@NotNull Continuation<? super String> continuation) {
        C0004a c0004a;
        if (continuation instanceof C0004a) {
            c0004a = (C0004a) continuation;
            int i = c0004a.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0004a.label = i - Integer.MIN_VALUE;
            } else {
                c0004a = new C0004a(continuation);
            }
        } else {
            c0004a = new C0004a(continuation);
        }
        Object countryCode = c0004a.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0004a.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(countryCode);
            DisneyLocationRegionsMonitor disneyLocationRegionsMonitor = this.locationRegionsMonitor;
            c0004a.label = 1;
            countryCode = disneyLocationRegionsMonitor.getCountryCode(c0004a);
            if (countryCode == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(countryCode);
        }
        String str = (String) com.disney.wdpro.locationservices.location_regions.domain.common.ResultKt.getData((Result) countryCode);
        return str == null ? "" : str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public Object enteredRegions(@NotNull Continuation<? super Set<String>> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.label = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objE = bVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objE);
            w0 w0VarB = i.b(x1.a, (CoroutineContext) null, (r0) null, new c(null), 3, (Object) null);
            long millis = TimeUnit.MILLISECONDS.toMillis(500L);
            d dVar = new d(w0VarB, null);
            bVar.L$0 = SpillingKt.nullOutSpilledVariable(w0VarB);
            bVar.label = 1;
            objE = m3.e(millis, dVar, bVar);
            if (objE == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objE);
        }
        Set setEmptySet = (Set) objE;
        if (setEmptySet == null) {
            setEmptySet = SetsKt.emptySet();
        }
        Set set = setEmptySet;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((Region) it.next()).getId());
        }
        return CollectionsKt.toSet(arrayList);
    }
}
