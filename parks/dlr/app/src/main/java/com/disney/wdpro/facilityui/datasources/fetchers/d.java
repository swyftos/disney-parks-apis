package com.disney.wdpro.facilityui.datasources.fetchers;

import androidx.lifecycle.m0;
import androidx.lifecycle.n0;
import androidx.lifecycle.q1;
import com.disney.wdpro.facility.model.CategoryListItem;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.fragments.detail.p;
import com.disney.wdpro.facilityui.util.r;
import com.squareup.otto.Bus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;
import ro.q;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Singleton
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J7\u0010\u0018\u001a\u00020\u00172\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00120\u000e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u000e2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"J\u001d\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u000e2\u0006\u0010#\u001a\u00020\u0013¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/disney/wdpro/facilityui/datasources/fetchers/d;", "", "Lcom/disney/wdpro/facilityui/manager/n;", "facilityManager", "Lcom/squareup/otto/Bus;", "bus", "Lkotlinx/coroutines/l0;", "backgroundDispatcher", "<init>", "(Lcom/disney/wdpro/facilityui/manager/n;Lcom/squareup/otto/Bus;Lkotlinx/coroutines/l0;)V", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "currentCategoryItem", "Lro/q;", "filter", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/facilityui/event/i;", "e", "(Lcom/disney/wdpro/facility/model/CategoryListItem;Lro/q;)Landroidx/lifecycle/m0;", "", "", "locationIds", "filterNameList", "filterIdList", "", "g", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "facilityIds", "Lcom/disney/wdpro/commons/utils/q;", "f", "(Ljava/util/List;)Landroidx/lifecycle/m0;", "Lro/x;", com.disney.wdpro.facilityui.fragments.detail.n.FACILITY_PARAM, "Lcom/disney/wdpro/facilityui/fragments/detail/p;", "c", "(Lro/x;)Landroidx/lifecycle/m0;", "facilityId", "d", "(Ljava/lang/String;)Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/facilityui/manager/n;", "Lcom/squareup/otto/Bus;", "Lkotlinx/coroutines/l0;", "getBackgroundDispatcher", "()Lkotlinx/coroutines/l0;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d {

    @NotNull
    private final l0 backgroundDispatcher;

    @NotNull
    private final Bus bus;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.n facilityManager;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/n0;", "Lcom/disney/wdpro/facilityui/fragments/detail/p;", "", "<anonymous>", "(Landroidx/lifecycle/n0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.facilityui.datasources.fetchers.FacilityFetcher$fetchFacilityInformation$1", f = "FacilityFetcher.kt", i = {0, 0, 0}, l = {77}, m = "invokeSuspend", n = {"$this$liveData", "facilityInformationEventSubscriber", "result"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    static final class a extends SuspendLambda implements Function2<n0<p>, Continuation<? super Unit>, Object> {
        final /* synthetic */ x $facility;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(x xVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$facility = xVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p d(com.disney.wdpro.facilityui.manager.n.b bVar) {
            if (bVar.isSuccess()) {
                return (p) bVar.getPayload();
            }
            return null;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n0<p> n0Var, Continuation<? super Unit> continuation) {
            return create(n0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = d.this.new a(this.$facility, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            n0 n0Var = (n0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.facilityui.util.m mVar = new com.disney.wdpro.facilityui.util.m(d.this.bus);
                d.this.facilityManager.x(this.$facility);
                m0 m0VarG = q1.g(mVar, new Function1() { // from class: com.disney.wdpro.facilityui.datasources.fetchers.c
                    public final Object invoke(Object obj2) {
                        return d.a.d((com.disney.wdpro.facilityui.manager.n.b) obj2);
                    }
                });
                this.L$0 = SpillingKt.nullOutSpilledVariable(n0Var);
                this.L$1 = SpillingKt.nullOutSpilledVariable(mVar);
                this.L$2 = SpillingKt.nullOutSpilledVariable(m0VarG);
                this.label = 1;
                if (n0Var.a(m0VarG, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/n0;", "Lro/x;", "", "<anonymous>", "(Landroidx/lifecycle/n0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.facilityui.datasources.fetchers.FacilityFetcher$fetchFinderItemByFacilityId$1", f = "FacilityFetcher.kt", i = {0, 0, 0}, l = {92}, m = "invokeSuspend", n = {"$this$liveData", "findFacilityByIdEventSubscriber", "result"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    static final class b extends SuspendLambda implements Function2<n0<x>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $facilityId;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$facilityId = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final x d(com.disney.wdpro.facilityui.manager.n.d dVar) {
            if (dVar.isSuccess()) {
                return (x) dVar.getPayload();
            }
            return null;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n0<x> n0Var, Continuation<? super Unit> continuation) {
            return create(n0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = d.this.new b(this.$facilityId, continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            n0 n0Var = (n0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r rVar = new r(d.this.bus);
                d.this.facilityManager.n(this.$facilityId);
                m0 m0VarG = q1.g(rVar, new Function1() { // from class: com.disney.wdpro.facilityui.datasources.fetchers.e
                    public final Object invoke(Object obj2) {
                        return d.b.d((com.disney.wdpro.facilityui.manager.n.d) obj2);
                    }
                });
                this.L$0 = SpillingKt.nullOutSpilledVariable(n0Var);
                this.L$1 = SpillingKt.nullOutSpilledVariable(rVar);
                this.L$2 = SpillingKt.nullOutSpilledVariable(m0VarG);
                this.label = 1;
                if (n0Var.a(m0VarG, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/n0;", "Lcom/disney/wdpro/facilityui/event/i;", "", "<anonymous>", "(Landroidx/lifecycle/n0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.facilityui.datasources.fetchers.FacilityFetcher$fetchWaitTimes$1", f = "FacilityFetcher.kt", i = {0}, l = {40}, m = "invokeSuspend", n = {"$this$liveData"}, s = {"L$0"}, v = 1)
    static final class c extends SuspendLambda implements Function2<n0<com.disney.wdpro.facilityui.event.i>, Continuation<? super Unit>, Object> {
        final /* synthetic */ CategoryListItem $currentCategoryItem;
        final /* synthetic */ q $filter;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(CategoryListItem categoryListItem, q qVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$currentCategoryItem = categoryListItem;
            this.$filter = qVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n0<com.disney.wdpro.facilityui.event.i> n0Var, Continuation<? super Unit> continuation) {
            return create(n0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = d.this.new c(this.$currentCategoryItem, this.$filter, continuation);
            cVar.L$0 = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            n0 n0Var = (n0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.facilityui.util.m0 m0VarQ = d.this.facilityManager.q(this.$currentCategoryItem, this.$filter);
                Intrinsics.checkNotNullExpressionValue(m0VarQ, "getDataForWaitTimes(...)");
                com.disney.wdpro.commons.livedata.g gVarE = com.disney.wdpro.commons.livedata.k.e(m0VarQ, false, 1, (Object) null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(n0Var);
                this.label = 1;
                if (n0Var.a(gVarE, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.datasources.fetchers.d$d, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/lifecycle/n0;", "", "Lcom/disney/wdpro/commons/utils/q;", "", "<anonymous>", "(Landroidx/lifecycle/n0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.facilityui.datasources.fetchers.FacilityFetcher$retrieveLocationBounds$1", f = "FacilityFetcher.kt", i = {0, 0, 0}, l = {62}, m = "invokeSuspend", n = {"$this$liveData", "faciliesListEventSubscriber", "result"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    @SourceDebugExtension({"SMAP\nFacilityFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityFetcher.kt\ncom/disney/wdpro/facilityui/datasources/fetchers/FacilityFetcher$retrieveLocationBounds$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n1642#2,10:97\n1915#2:107\n1916#2:109\n1652#2:110\n1#3:108\n*S KotlinDebug\n*F\n+ 1 FacilityFetcher.kt\ncom/disney/wdpro/facilityui/datasources/fetchers/FacilityFetcher$retrieveLocationBounds$1\n*L\n58#1:97,10\n58#1:107\n58#1:109\n58#1:110\n58#1:108\n*E\n"})
    static final class C0006d extends SuspendLambda implements Function2<n0<List<? extends com.disney.wdpro.commons.utils.q>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $facilityIds;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0006d(List<String> list, Continuation<? super C0006d> continuation) {
            super(2, continuation);
            this.$facilityIds = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List d(com.disney.wdpro.facilityui.manager.n.a aVar) {
            List list = (List) aVar.getPayload();
            if (list == null) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                com.disney.wdpro.commons.utils.q locationBounds = ((Facility) it.next()).getBounds().getLocationBounds();
                if (locationBounds != null) {
                    arrayList.add(locationBounds);
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n0<List<com.disney.wdpro.commons.utils.q>> n0Var, Continuation<? super Unit> continuation) {
            return create(n0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0006d c0006d = d.this.new C0006d(this.$facilityIds, continuation);
            c0006d.L$0 = obj;
            return c0006d;
        }

        public final Object invokeSuspend(Object obj) {
            n0 n0Var = (n0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.facilityui.util.l lVar = new com.disney.wdpro.facilityui.util.l(d.this.bus);
                d.this.facilityManager.d(this.$facilityIds);
                m0 m0VarG = q1.g(lVar, new Function1() { // from class: com.disney.wdpro.facilityui.datasources.fetchers.f
                    public final Object invoke(Object obj2) {
                        return d.C0006d.d((com.disney.wdpro.facilityui.manager.n.a) obj2);
                    }
                });
                this.L$0 = SpillingKt.nullOutSpilledVariable(n0Var);
                this.L$1 = SpillingKt.nullOutSpilledVariable(lVar);
                this.L$2 = SpillingKt.nullOutSpilledVariable(m0VarG);
                this.label = 1;
                if (n0Var.a(m0VarG, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Inject
    public d(@NotNull com.disney.wdpro.facilityui.manager.n nVar, @NotNull Bus bus, @Named("ioDispatcher") @NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(nVar, "facilityManager");
        Intrinsics.checkNotNullParameter(bus, "bus");
        Intrinsics.checkNotNullParameter(l0Var, "backgroundDispatcher");
        this.facilityManager = nVar;
        this.bus = bus;
        this.backgroundDispatcher = l0Var;
    }

    @NotNull
    public final m0<p> c(@NotNull x facility) {
        Intrinsics.checkNotNullParameter(facility, com.disney.wdpro.facilityui.fragments.detail.n.FACILITY_PARAM);
        return androidx.lifecycle.i.c((CoroutineContext) null, 0L, new a(facility, null), 3, (Object) null);
    }

    @NotNull
    public final m0<x> d(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        return androidx.lifecycle.i.c((CoroutineContext) null, 0L, new b(facilityId, null), 3, (Object) null);
    }

    @NotNull
    public final m0<com.disney.wdpro.facilityui.event.i> e(@NotNull CategoryListItem currentCategoryItem, @NotNull q filter) {
        Intrinsics.checkNotNullParameter(currentCategoryItem, "currentCategoryItem");
        Intrinsics.checkNotNullParameter(filter, "filter");
        return androidx.lifecycle.i.c(this.backgroundDispatcher, 0L, new c(currentCategoryItem, filter, null), 2, (Object) null);
    }

    @NotNull
    public final m0<List<com.disney.wdpro.commons.utils.q>> f(@NotNull List<String> facilityIds) {
        Intrinsics.checkNotNullParameter(facilityIds, "facilityIds");
        return androidx.lifecycle.i.c((CoroutineContext) null, 0L, new C0006d(facilityIds, null), 3, (Object) null);
    }

    public final void g(@NotNull List<String> locationIds, @NotNull List<String> filterNameList, @NotNull List<String> filterIdList) {
        Intrinsics.checkNotNullParameter(locationIds, "locationIds");
        Intrinsics.checkNotNullParameter(filterNameList, "filterNameList");
        Intrinsics.checkNotNullParameter(filterIdList, "filterIdList");
        this.facilityManager.A(locationIds, filterNameList, filterIdList);
    }
}
