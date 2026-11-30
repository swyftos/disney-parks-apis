package kn0;

import au.CategoryFacilities;
import au.q;
import au.x;
import bp.d;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.facility.model.Category;
import com.disney.wdpro.facility.model.CategoryListItem;
import com.disney.wdpro.facility.model.Facility;
import com.google.common.base.h;
import com.google.common.collect.j0;
import dp.g;
import java.util.List;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import js.l;
import js.m;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s3;
import ln0.i;
import ln0.k;
import qt.d0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00112\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u000e*\u00020\u000e2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u0016H\u0002¢\u0006\u0004\b!\u0010\"J%\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00112\u0006\u0010\r\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010(R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001e\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u001e\u00100\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010/R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106¨\u00067"}, d2 = {"Lss/t;", "", "Ljs/m;", "facilityRepository", "Lqt/j;", "facilityTypeContainer", "Ljs/l;", "facilityCategoryRepository", "Lkotlinx/coroutines/l0;", "dispatcher", "<init>", "(Ljs/m;Lqt/j;Ljs/l;Lkotlinx/coroutines/l0;)V", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "categoryListItem", "Lau/c;", "n", "(Lcom/disney/wdpro/facility/model/CategoryListItem;)Lau/c;", "Lln0/i;", "u", "(Lcom/disney/wdpro/facility/model/CategoryListItem;)Lln0/i;", "", "categoryId", "Lcom/disney/wdpro/facility/model/Category;", "t", "(Ljava/lang/String;)Lln0/i;", "Lau/q;", "facilityFilter", "w", "(Lau/c;Lau/q;)Lau/c;", "category", "o", "(Lcom/disney/wdpro/facility/model/Category;Lcom/disney/wdpro/facility/model/CategoryListItem;)Lau/c;", "", UXProxyConstants.DeviceCapabilities.VERSION_KEY, "(Lcom/disney/wdpro/facility/model/Category;)V", "x", "(Lcom/disney/wdpro/facility/model/CategoryListItem;Lau/q;)Lln0/i;", "Ljs/m;", "Lqt/j;", "Ljs/l;", "Lkotlinx/coroutines/l0;", "Ljava/lang/String;", "categoryFacilities", "Lau/c;", "", "Lau/x;", "facilitiesForList", "Ljava/util/List;", "facilitiesForMap", "Lkotlinx/coroutines/f2;", "fetchJob", "Lkotlinx/coroutines/f2;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFacilityFlowProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityFlowProvider.kt\ncom/disney/wdpro/facilityui/datasources/FacilityFlowProvider\n+ 2 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt\n*L\n1#1,174:1\n189#2:175\n*S KotlinDebug\n*F\n+ 1 FacilityFlowProvider.kt\ncom/disney/wdpro/facilityui/datasources/FacilityFlowProvider\n*L\n98#1:175\n*E\n"})
public final class t {
    private CategoryFacilities categoryFacilities;
    private String categoryId;
    private final l0 dispatcher;
    private List<? extends x> facilitiesForList;
    private List<? extends x> facilitiesForMap;
    private final l facilityCategoryRepository;
    private final m facilityRepository;
    private final qt.j facilityTypeContainer;
    private f2 fetchJob;
    private final p0 scope;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Lln0/j;", "it", "", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.facilityui.datasources.FacilityFlowProvider$fetchCategoryFacilities$$inlined$flatMapLatest$1", f = "FacilityFlowProvider.kt", i = {0, 0}, l = {189}, m = "invokeSuspend", n = {"$this$transformLatest", "it"}, s = {"L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1\n+ 2 FacilityFlowProvider.kt\ncom/disney/wdpro/facilityui/datasources/FacilityFlowProvider\n*L\n1#1,189:1\n99#2,8:190\n*E\n"})
    public static final class a extends SuspendLambda implements Function3<ln0.j<? super CategoryFacilities>, Category, Continuation<? super Unit>, Object> {
        final /* synthetic */ CategoryListItem $categoryListItem$inlined;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;
        final /* synthetic */ t this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Continuation continuation, t tVar, CategoryListItem categoryListItem) {
            super(3, continuation);
            this.this$0 = tVar;
            this.$categoryListItem$inlined = categoryListItem;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ln0.j<? super CategoryFacilities> jVar, Category category, Continuation<? super Unit> continuation) {
            a aVar = new a(continuation, this.this$0, this.$categoryListItem$inlined);
            aVar.L$0 = jVar;
            aVar.L$1 = category;
            return aVar.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.j jVar = (ln0.j) this.L$0;
                Object obj2 = this.L$1;
                i iVarT = k.T(k.J(this.this$0.new j((Category) obj2, this.$categoryListItem$inlined, null)), this.this$0.new c(this.$categoryListItem$inlined, null));
                this.L$0 = SpillingKt.nullOutSpilledVariable(jVar);
                this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
                this.label = 1;
                if (k.x(jVar, iVarT, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: ss.t$b, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lln0/j;", "Lau/c;", "", "<anonymous>", "(Lln0/j;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.facilityui.datasources.FacilityFlowProvider$fetchCategoryFacilities$1$1", f = "FacilityFlowProvider.kt", i = {0}, l = {100}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"}, v = 1)
    static final class j extends SuspendLambda implements Function2<ln0.j<? super CategoryFacilities>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Category $category;
        final /* synthetic */ CategoryListItem $categoryListItem;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(Category category, CategoryListItem categoryListItem, Continuation<? super j> continuation) {
            super(2, continuation);
            this.$category = category;
            this.$categoryListItem = categoryListItem;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            j jVar = t.this.new j(this.$category, this.$categoryListItem, continuation);
            jVar.L$0 = obj;
            return jVar;
        }

        public final Object invokeSuspend(Object obj) {
            ln0.j jVar = (ln0.j) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CategoryFacilities categoryFacilitiesO = t.this.o(this.$category, this.$categoryListItem);
                this.L$0 = SpillingKt.nullOutSpilledVariable(jVar);
                this.label = 1;
                if (jVar.emit(categoryFacilitiesO, this) == coroutine_suspended) {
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

        public final Object invoke(ln0.j<? super CategoryFacilities> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lau/c;", "categoryFacilities", "", "<anonymous>", "(Lau/c;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.facilityui.datasources.FacilityFlowProvider$fetchCategoryFacilities$1$2", f = "FacilityFlowProvider.kt", i = {0}, l = {103}, m = "invokeSuspend", n = {"categoryFacilities"}, s = {"L$0"}, v = 1)
    static final class c extends SuspendLambda implements Function2<CategoryFacilities, Continuation<? super Unit>, Object> {
        final /* synthetic */ CategoryListItem $categoryListItem;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(CategoryListItem categoryListItem, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$categoryListItem = categoryListItem;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CategoryFacilities categoryFacilities, Continuation<? super Unit> continuation) {
            return create(categoryFacilities, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = t.this.new c(this.$categoryListItem, continuation);
            cVar.L$0 = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            CategoryFacilities categoryFacilities = (CategoryFacilities) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = categoryFacilities;
                this.label = 1;
                if (s3.a(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            t.this.categoryId = this.$categoryListItem.getId();
            t.this.categoryFacilities = categoryFacilities;
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: ss.t$d, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkn0/v;", "Lau/c;", "", "<anonymous>", "(Lkn0/v;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.facilityui.datasources.FacilityFlowProvider$getFacilities$1", f = "FacilityFlowProvider.kt", i = {0, 0, 1, 1}, l = {74, 89}, m = "invokeSuspend", n = {"$this$channelFlow", "cachedFacilities", "$this$channelFlow", "cachedFacilities"}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class v extends SuspendLambda implements Function2<kn0.v<? super CategoryFacilities>, Continuation<? super Unit>, Object> {
        final /* synthetic */ CategoryListItem $categoryListItem;
        final /* synthetic */ q $facilityFilter;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: ss.t$d$a */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.facilityui.datasources.FacilityFlowProvider$getFacilities$1$1", f = "FacilityFlowProvider.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ kn0.v<CategoryFacilities> $$this$channelFlow;
            final /* synthetic */ CategoryFacilities $cachedFacilities;
            final /* synthetic */ CategoryListItem $categoryListItem;
            final /* synthetic */ q $facilityFilter;
            int label;
            final /* synthetic */ t this$0;

            /* JADX INFO: renamed from: ss.t$d$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            static final class C0130a<T> implements ln0.j {
                final /* synthetic */ kn0.v<CategoryFacilities> $$this$channelFlow;
                final /* synthetic */ CategoryFacilities $cachedFacilities;
                final /* synthetic */ q $facilityFilter;
                final /* synthetic */ t this$0;

                /* JADX WARN: Multi-variable type inference failed */
                C0130a(CategoryFacilities categoryFacilities, kn0.v<? super CategoryFacilities> vVar, t tVar, q qVar) {
                    this.$cachedFacilities = categoryFacilities;
                    this.$$this$channelFlow = vVar;
                    this.this$0 = tVar;
                    this.$facilityFilter = qVar;
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(CategoryFacilities categoryFacilities, Continuation<? super Unit> continuation) {
                    Object objO;
                    return (Intrinsics.areEqual(categoryFacilities, this.$cachedFacilities) || (objO = this.$$this$channelFlow.o(this.this$0.w(categoryFacilities, this.$facilityFilter), continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objO;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(t tVar, CategoryListItem categoryListItem, CategoryFacilities categoryFacilities, kn0.v<? super CategoryFacilities> vVar, q qVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = tVar;
                this.$categoryListItem = categoryListItem;
                this.$cachedFacilities = categoryFacilities;
                this.$$this$channelFlow = vVar;
                this.$facilityFilter = qVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$categoryListItem, this.$cachedFacilities, this.$$this$channelFlow, this.$facilityFilter, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        i iVarU = this.this$0.u(this.$categoryListItem);
                        C0130a c0130a = new C0130a(this.$cachedFacilities, this.$$this$channelFlow, this.this$0, this.$facilityFilter);
                        this.label = 1;
                        if (iVarU.collect(c0130a, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                } catch (q unused) {
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        v(CategoryListItem categoryListItem, q qVar, Continuation<? super v> continuation) {
            super(2, continuation);
            this.$categoryListItem = categoryListItem;
            this.$facilityFilter = qVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            v vVar = t.this.new v(this.$categoryListItem, this.$facilityFilter, continuation);
            vVar.L$0 = obj;
            return vVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0090, code lost:
        
            if (kn0.t.c(r6, (kotlin.jvm.functions.Function0) null, r19, 1, (java.lang.Object) null) == r1) goto L20;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CategoryFacilities categoryFacilitiesN;
            kn0.v vVar = (kn0.v) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    categoryFacilitiesN = (CategoryFacilities) this.L$1;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            f2 f2Var = t.this.fetchJob;
            if (f2Var != null) {
                f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
            }
            categoryFacilitiesN = t.this.n(this.$categoryListItem);
            if (categoryFacilitiesN != null) {
                CategoryFacilities categoryFacilitiesW = t.this.w(categoryFacilitiesN, this.$facilityFilter);
                this.L$0 = vVar;
                this.L$1 = categoryFacilitiesN;
                this.label = 1;
                if (vVar.o(categoryFacilitiesW, this) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
            CategoryFacilities categoryFacilities = categoryFacilitiesN;
            t tVar = t.this;
            tVar.fetchJob = kotlinx.coroutines.i.d(tVar.scope, (CoroutineContext) null, (r0) null, new a(t.this, this.$categoryListItem, categoryFacilities, vVar, this.$facilityFilter, null), 3, (Object) null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(vVar);
            this.L$1 = SpillingKt.nullOutSpilledVariable(categoryFacilities);
            this.label = 2;
        }

        public final Object invoke(kn0.v<? super CategoryFacilities> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public t(m mVar, qt.j jVar, l lVar, l0 l0Var) {
        Intrinsics.checkNotNullParameter(mVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(jVar, "facilityTypeContainer");
        Intrinsics.checkNotNullParameter(lVar, "facilityCategoryRepository");
        Intrinsics.checkNotNullParameter(l0Var, "dispatcher");
        this.facilityRepository = mVar;
        this.facilityTypeContainer = jVar;
        this.facilityCategoryRepository = lVar;
        this.dispatcher = l0Var;
        this.scope = q0.a(l0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CategoryFacilities n(CategoryListItem categoryListItem) {
        if (Intrinsics.areEqual(this.categoryId, categoryListItem.getId())) {
            return this.categoryFacilities;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CategoryFacilities o(Category category, CategoryListItem categoryListItem) {
        j0 entityTypes;
        v(category);
        if (d.a(category.getEntityTypes())) {
            List<? extends x> listEmptyList = this.facilitiesForList;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            com.google.common.collect.x xVarM = com.google.common.collect.x.m(listEmptyList);
            List<? extends x> listEmptyList2 = this.facilitiesForMap;
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            com.google.common.collect.x xVarD = xVarM.d(listEmptyList2);
            final Function1 function1 = new Function1() { // from class: ss.p
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(t.p((x) obj));
                }
            };
            com.google.common.collect.x xVarI = xVarD.i(new com.google.common.base.q() { // from class: ss.q
                public final boolean apply(Object obj) {
                    return t.q(function1, obj);
                }
            });
            final Function1 function2 = new Function1() { // from class: ss.r
                public final Object invoke(Object obj) {
                    return t.r((x) obj);
                }
            };
            entityTypes = xVarI.r(new h() { // from class: ss.s
                public final Object apply(Object obj) {
                    return t.s(function2, obj);
                }
            }).p().a();
        } else {
            entityTypes = category.getEntityTypes();
        }
        if (entityTypes == null) {
            entityTypes = CollectionsKt.emptyList();
        }
        List<? extends x> listEmptyList3 = this.facilitiesForList;
        if (listEmptyList3 == null) {
            listEmptyList3 = CollectionsKt.emptyList();
        }
        List<? extends x> listEmptyList4 = this.facilitiesForMap;
        if (listEmptyList4 == null) {
            listEmptyList4 = CollectionsKt.emptyList();
        }
        return new CategoryFacilities(categoryListItem, entityTypes, listEmptyList3, listEmptyList4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(x xVar) {
        Intrinsics.checkNotNull(xVar);
        return xVar.getType() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Facility.FacilityDataType r(x xVar) {
        Intrinsics.checkNotNull(xVar);
        return xVar.getType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Facility.FacilityDataType s(Function1 function1, Object obj) {
        return (Facility.FacilityDataType) function1.invoke(obj);
    }

    private final i<Category> t(String categoryId) {
        g<Category> gVarA = this.facilityCategoryRepository.a(categoryId);
        Intrinsics.checkNotNullExpressionValue(gVarA, "observeCategory(...)");
        return k.a(gVarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final i<CategoryFacilities> u(CategoryListItem categoryListItem) {
        String id = categoryListItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        return k.f0(t(id), new a(null, this, categoryListItem));
    }

    private final void v(Category category) {
        if (!Intrinsics.areEqual(category.getId(), this.categoryId) || this.facilitiesForMap == null || this.facilitiesForList == null) {
            if (!d.a(category.getCommonFacilities())) {
                m mVar = this.facilityRepository;
                List<String> commonFacilities = category.getCommonFacilities();
                Intrinsics.checkNotNullExpressionValue(commonFacilities, "getCommonFacilities(...)");
                List<au.v> listD = qt.i.d(qt.i.c(mVar, commonFacilities, false, 2, null), this.facilityTypeContainer);
                this.facilitiesForList = listD;
                this.facilitiesForMap = listD;
                return;
            }
            if (!d.a(category.getListFacilities())) {
                m mVar2 = this.facilityRepository;
                List<String> listFacilities = category.getListFacilities();
                Intrinsics.checkNotNullExpressionValue(listFacilities, "getListFacilities(...)");
                this.facilitiesForList = qt.i.d(qt.i.c(mVar2, listFacilities, false, 2, null), this.facilityTypeContainer);
            }
            if (d.a(category.getMapFacilities())) {
                return;
            }
            m mVar3 = this.facilityRepository;
            List<String> mapFacilities = category.getMapFacilities();
            Intrinsics.checkNotNullExpressionValue(mapFacilities, "getMapFacilities(...)");
            this.facilitiesForMap = qt.i.d(qt.i.c(mVar3, mapFacilities, false, 2, null), this.facilityTypeContainer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CategoryFacilities w(CategoryFacilities categoryFacilities, q qVar) {
        CategoryListItem categoryListItem = categoryFacilities.getCategoryListItem();
        List<Facility.FacilityDataType> listD = categoryFacilities.d();
        List<x> listL = d0.L(categoryFacilities.b(), qVar);
        Intrinsics.checkNotNullExpressionValue(listL, "filterFinderItems(...)");
        List<x> listL2 = d0.L(categoryFacilities.c(), qVar);
        Intrinsics.checkNotNullExpressionValue(listL2, "filterFinderItems(...)");
        return new CategoryFacilities(categoryListItem, listD, listL, listL2);
    }

    public final i<CategoryFacilities> x(CategoryListItem categoryListItem, q facilityFilter) {
        Intrinsics.checkNotNullParameter(categoryListItem, "categoryListItem");
        return k.N(k.j(new v(categoryListItem, facilityFilter, null)), this.dispatcher);
    }
}
