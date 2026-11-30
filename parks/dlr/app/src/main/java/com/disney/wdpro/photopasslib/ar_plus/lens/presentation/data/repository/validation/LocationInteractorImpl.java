package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation;

import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBCameraScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBGatings;
import com.disney.wdpro.photopass.services.dto.CBRegion;
import com.disney.wdpro.photopasscommons.ext.m;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ARPlusLocationServicesManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\r\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u000fJ\u001c\u0010\u0010\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0096@¢\u0006\u0002\u0010\u0014R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/LocationInteractorImpl;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/LocationInteractor;", "cbCameraScreen", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBCameraScreenDocument;", "arPlusLocationServicesManager", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ARPlusLocationServicesManager;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "userInteractor", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserInteractor;", "<init>", "(Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ARPlusLocationServicesManager;Lkotlin/coroutines/CoroutineContext;Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserInteractor;)V", "validateBipaJurisdictionLocationRegions", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateGeoLocatedLens", "regionsLens", "", "", "(Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocationInteractorImpl implements LocationInteractor {
    public static final int $stable = 8;

    @NotNull
    private final ARPlusLocationServicesManager arPlusLocationServicesManager;

    @NotNull
    private final CBPhotoPassDocumentRepository<CBCameraScreenDocument> cbCameraScreen;

    @NotNull
    private final CoroutineContext coroutineContext;

    @NotNull
    private final UserInteractor userInteractor;

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LocationInteractorImpl$validateBipaJurisdictionLocationRegions$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LocationInteractorImpl$validateBipaJurisdictionLocationRegions$2", f = "LocationInteractorImpl.kt", i = {0, 0, 0}, l = {37}, m = "invokeSuspend", n = {"$this$withContext", "bipaRestrictedLocationRegions", "response"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    @SourceDebugExtension({"SMAP\nLocationInteractorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationInteractorImpl.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/LocationInteractorImpl$validateBipaJurisdictionLocationRegions$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,88:1\n1617#2,9:89\n1869#2:98\n1870#2:100\n1626#2:101\n1#3:99\n*S KotlinDebug\n*F\n+ 1 LocationInteractorImpl.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/LocationInteractorImpl$validateBipaJurisdictionLocationRegions$2\n*L\n27#1:89,9\n27#1:98\n27#1:100\n27#1:101\n27#1:99\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Boolean>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = LocationInteractorImpl.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
        public final Object invokeSuspend(Object obj) throws Exception {
            Set set;
            CBGatings gating;
            List bipaRestrictedLocationRegions;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CBCameraScreenDocument document = LocationInteractorImpl.this.cbCameraScreen.getDocument();
                if (document == null || (gating = document.getGating()) == null || (bipaRestrictedLocationRegions = gating.getBipaRestrictedLocationRegions()) == null) {
                    set = null;
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = bipaRestrictedLocationRegions.iterator();
                    while (it.hasNext()) {
                        String id = ((CBRegion) it.next()).getId();
                        if (id != null) {
                            arrayList.add(id);
                        }
                    }
                    set = CollectionsKt.toSet(arrayList);
                }
                Set set2 = set;
                if (set2 == null || set2.isEmpty()) {
                    LocationInteractorImpl.this.userInteractor.getUserRestriction().setInBipaJurisdiction(Boxing.boxBoolean(false));
                    return Boxing.boxBoolean(false);
                }
                w0 w0VarB = i.b(p0Var, p0Var.getCoroutineContext(), (r0) null, new LocationInteractorImpl$validateBipaJurisdictionLocationRegions$2$response$1(LocationInteractorImpl.this, set, null), 2, (Object) null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$1 = SpillingKt.nullOutSpilledVariable(set);
                this.L$2 = SpillingKt.nullOutSpilledVariable(w0VarB);
                this.label = 1;
                obj = w0VarB.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            m.c cVar = (m) obj;
            if (cVar instanceof m.c) {
                m.c cVar2 = cVar;
                LocationInteractorImpl.this.userInteractor.getUserRestriction().setInBipaJurisdiction((Boolean) cVar2.a());
                return cVar2.a();
            }
            if (cVar instanceof m.a) {
                throw new Exception("Bipa Jurisdiction call failed");
            }
            if (cVar instanceof m.b) {
                throw new NotImplementedError((String) null, 1, (DefaultConstructorMarker) null);
            }
            throw new NoWhenBranchMatchedException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Boolean> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LocationInteractorImpl$validateGeoLocatedLens$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LocationInteractorImpl$validateGeoLocatedLens$2", f = "LocationInteractorImpl.kt", i = {0, 0}, l = {63}, m = "invokeSuspend", n = {"$this$withContext", "response"}, s = {"L$0", "L$1"}, v = 1)
    static final class C00492 extends SuspendLambda implements Function2<p0, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Set<String> $regionsLens;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ LocationInteractorImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00492(Set<String> set, LocationInteractorImpl locationInteractorImpl, Continuation<? super C00492> continuation) {
            super(2, continuation);
            this.$regionsLens = set;
            this.this$0 = locationInteractorImpl;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00492 c00492 = new C00492(this.$regionsLens, this.this$0, continuation);
            c00492.L$0 = obj;
            return c00492;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
        public final Object invokeSuspend(Object obj) throws Exception {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Set<String> set = this.$regionsLens;
                if (set == null || set.isEmpty()) {
                    this.this$0.userInteractor.getUserRestriction().setInRestrictedLocationForLens(Boxing.boxBoolean(false));
                    return Boxing.boxBoolean(false);
                }
                w0 w0VarB = i.b(p0Var, p0Var.getCoroutineContext(), (r0) null, new LocationInteractorImpl$validateGeoLocatedLens$2$response$1(this.this$0, this.$regionsLens, null), 2, (Object) null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$1 = SpillingKt.nullOutSpilledVariable(w0VarB);
                this.label = 1;
                obj = w0VarB.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            m.c cVar = (m) obj;
            if (!(cVar instanceof m.c)) {
                if (cVar instanceof m.a) {
                    throw new Exception("Geo located lens call failed");
                }
                if (cVar instanceof m.b) {
                    throw new NotImplementedError((String) null, 1, (DefaultConstructorMarker) null);
                }
                throw new NoWhenBranchMatchedException();
            }
            boolean zBooleanValue = ((Boolean) cVar.a()).booleanValue();
            if (zBooleanValue) {
                this.this$0.userInteractor.getUserRestriction().setInRestrictedLocationForLens(Boxing.boxBoolean(false));
                return Boxing.boxBoolean(false);
            }
            if (zBooleanValue) {
                throw new NoWhenBranchMatchedException();
            }
            this.this$0.userInteractor.getUserRestriction().setInRestrictedLocationForLens(Boxing.boxBoolean(true));
            return Boxing.boxBoolean(true);
        }

        public final Object invoke(p0 p0Var, Continuation<? super Boolean> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public LocationInteractorImpl(@NotNull CBPhotoPassDocumentRepository<CBCameraScreenDocument> cBPhotoPassDocumentRepository, @NotNull ARPlusLocationServicesManager aRPlusLocationServicesManager, @NotNull CoroutineContext coroutineContext, @NotNull UserInteractor userInteractor) {
        Intrinsics.checkNotNullParameter(cBPhotoPassDocumentRepository, "cbCameraScreen");
        Intrinsics.checkNotNullParameter(aRPlusLocationServicesManager, "arPlusLocationServicesManager");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(userInteractor, "userInteractor");
        this.cbCameraScreen = cBPhotoPassDocumentRepository;
        this.arPlusLocationServicesManager = aRPlusLocationServicesManager;
        this.coroutineContext = coroutineContext;
        this.userInteractor = userInteractor;
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LocationInteractor
    @Nullable
    public Object validateBipaJurisdictionLocationRegions(@NotNull Continuation<? super Boolean> continuation) {
        return i.g(this.coroutineContext, new AnonymousClass2(null), continuation);
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LocationInteractor
    @Nullable
    public Object validateGeoLocatedLens(@NotNull Set<String> set, @NotNull Continuation<? super Boolean> continuation) {
        return i.g(this.coroutineContext, new C00492(set, this, null), continuation);
    }
}
