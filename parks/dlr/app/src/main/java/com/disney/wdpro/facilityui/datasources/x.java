package com.disney.wdpro.facilityui.datasources;

import android.content.Context;
import androidx.lifecycle.m0;
import co.CategoryItem;
import co.FinderData;
import co.MapConfiguration;
import com.disney.wdpro.facility.model.CategoryListItem;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.CategoryFacilities;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Singleton
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0087\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0001\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0001\u0010\u001b\u001a\u00020\u001a\u0012\b\b\u0001\u0010\u001c\u001a\u00020\u001a\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J'\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#H\u0014¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020&H\u0014¢\u0006\u0004\b+\u0010,J\u001b\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0-0%H\u0016¢\u0006\u0004\b.\u0010/J\u001d\u00101\u001a\b\u0012\u0004\u0012\u0002000%2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b1\u00102J9\u00107\u001a\u0002062\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00160-2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00160-2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00160-H\u0016¢\u0006\u0004\b7\u00108J)\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090-0%2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00160-H\u0016¢\u0006\u0004\b:\u0010;R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010=R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010>R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010?R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010@R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010@R\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010A¨\u0006B"}, d2 = {"Lcom/disney/wdpro/facilityui/datasources/x;", "Lcom/disney/wdpro/facilityui/datasources/o;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/facilityui/datasources/fetchers/h;", "finderCategoryFetcher", "Lcom/disney/wdpro/facilityui/datasources/fetchers/j;", "finderFiltersFetcher", "Lcom/disney/wdpro/facilityui/datasources/fetchers/d;", "facilityFetcher", "Lcom/disney/wdpro/facilityui/datasources/fetchers/a;", "charactersFetcher", "Lcom/disney/wdpro/facilityui/datasources/fetchers/n;", "waitTimesFetcher", "Lcom/disney/wdpro/facilityui/datasources/fetchers/l;", "schedulesFetcher", "Lcom/disney/wdpro/facilityui/datasources/mappers/f;", "finderListItemMapper", "Lcom/disney/wdpro/facilityui/datasources/mappers/i;", "finderMapPinMapper", "Lcom/disney/wdpro/facilityui/datasources/mappers/c;", "characterMapper", "", "waitTimesSortOrderRegex", "Lcom/disney/wdpro/facilityui/maps/provider/m;", "travelTimeProvider", "Lkotlinx/coroutines/l0;", "backgroundDispatcher", "mainDispatcher", "Lcom/disney/wdpro/facilityui/datasources/t;", "facilityFlowProvider", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/facilityui/datasources/fetchers/h;Lcom/disney/wdpro/facilityui/datasources/fetchers/j;Lcom/disney/wdpro/facilityui/datasources/fetchers/d;Lcom/disney/wdpro/facilityui/datasources/fetchers/a;Lcom/disney/wdpro/facilityui/datasources/fetchers/n;Lcom/disney/wdpro/facilityui/datasources/fetchers/l;Lcom/disney/wdpro/facilityui/datasources/mappers/f;Lcom/disney/wdpro/facilityui/datasources/mappers/i;Lcom/disney/wdpro/facilityui/datasources/mappers/c;Ljava/lang/String;Lcom/disney/wdpro/facilityui/maps/provider/m;Lkotlinx/coroutines/l0;Lkotlinx/coroutines/l0;Lcom/disney/wdpro/facilityui/datasources/t;)V", "Lco/b;", "categoryItem", "Lro/q;", com.disney.wdpro.facilityui.maps.d.FACILITY_FILTER, "Landroidx/lifecycle/m0;", "Lco/c;", "t", "(Lco/b;Lro/q;)Landroidx/lifecycle/m0;", "finderData", "Lco/h;", "l", "(Lco/c;)Lco/h;", "", "fetchCategories", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "fetchPersistentFilters", "(Lco/b;)Landroidx/lifecycle/m0;", "locationIds", "filterNameList", "filterIdList", "", "saveFilters", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "Lcom/disney/wdpro/commons/utils/q;", "fetchSelectedFilterLocationsBounds", "(Ljava/util/List;)Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/facilityui/datasources/fetchers/h;", "Lcom/disney/wdpro/facilityui/datasources/fetchers/j;", "Lcom/disney/wdpro/facilityui/datasources/fetchers/d;", "Lcom/disney/wdpro/facilityui/datasources/fetchers/a;", "Lkotlinx/coroutines/l0;", "Lcom/disney/wdpro/facilityui/datasources/t;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFinderMapDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FinderMapDataSource.kt\ncom/disney/wdpro/facilityui/datasources/FinderMapDataSource\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,154:1\n49#2:155\n51#2:159\n46#3:156\n51#3:158\n105#4:157\n*S KotlinDebug\n*F\n+ 1 FinderMapDataSource.kt\ncom/disney/wdpro/facilityui/datasources/FinderMapDataSource\n*L\n118#1:155\n118#1:159\n118#1:156\n118#1:158\n118#1:157\n*E\n"})
public final class x extends o {

    @NotNull
    private final l0 backgroundDispatcher;

    @NotNull
    private final com.disney.wdpro.facilityui.datasources.fetchers.a charactersFetcher;

    @NotNull
    private final com.disney.wdpro.facilityui.datasources.fetchers.d facilityFetcher;

    @NotNull
    private final t facilityFlowProvider;

    @NotNull
    private final com.disney.wdpro.facilityui.datasources.fetchers.h finderCategoryFetcher;

    @NotNull
    private final com.disney.wdpro.facilityui.datasources.fetchers.j finderFiltersFetcher;

    @NotNull
    private final l0 mainDispatcher;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CategoryListItem.ClientPopulated.values().length];
            try {
                iArr[CategoryListItem.ClientPopulated.CHARACTERS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CategoryListItem.ClientPopulated.WAIT_TIMES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.facilityui.datasources.FinderMapDataSource$fetchFacilitiesInfo$1$1$1$1", f = "FinderMapDataSource.kt", i = {0}, l = {83}, m = "invokeSuspend", n = {"facilitiesMap"}, s = {"L$0"}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CategoryListItem $categoryListItem;
        final /* synthetic */ ro.q $facilityFilter;
        final /* synthetic */ com.disney.wdpro.facilityui.event.e $it;
        final /* synthetic */ androidx.lifecycle.p0<FinderData> $this_apply;
        Object L$0;
        int label;
        final /* synthetic */ x this$0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.facilityui.datasources.FinderMapDataSource$fetchFacilitiesInfo$1$1$1$1$1", f = "FinderMapDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ CategoryListItem $categoryListItem;
            final /* synthetic */ List<ro.x> $facilitiesMap;
            final /* synthetic */ ro.q $facilityFilter;
            final /* synthetic */ com.disney.wdpro.facilityui.event.e $it;
            final /* synthetic */ androidx.lifecycle.p0<FinderData> $this_apply;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(androidx.lifecycle.p0<FinderData> p0Var, CategoryListItem categoryListItem, ro.q qVar, List<? extends ro.x> list, com.disney.wdpro.facilityui.event.e eVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$this_apply = p0Var;
                this.$categoryListItem = categoryListItem;
                this.$facilityFilter = qVar;
                this.$facilitiesMap = list;
                this.$it = eVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$this_apply, this.$categoryListItem, this.$facilityFilter, this.$facilitiesMap, this.$it, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$this_apply.setValue(new FinderData(this.$categoryListItem, this.$facilityFilter, CollectionsKt.listOf(Facility.FacilityDataType.THEME_PARK), this.$facilitiesMap, null, this.$it, null, null, null, null, MapsKt.mapOf(TuplesKt.to("assetID", "default-map")), 976, null));
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.disney.wdpro.facilityui.event.e eVar, x xVar, androidx.lifecycle.p0<FinderData> p0Var, CategoryListItem categoryListItem, ro.q qVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$it = eVar;
            this.this$0 = xVar;
            this.$this_apply = p0Var;
            this.$categoryListItem = categoryListItem;
            this.$facilityFilter = qVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$it, this.this$0, this.$this_apply, this.$categoryListItem, this.$facilityFilter, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            List listEmptyList;
            Collection collectionValues;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.google.common.collect.m<String, ro.x> mVarF = this.$it.f();
                if (mVarF == null || (collectionValues = mVarF.values()) == null || (listEmptyList = CollectionsKt.toList(collectionValues)) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                List list = listEmptyList;
                l0 l0Var = this.this$0.mainDispatcher;
                a aVar = new a(this.$this_apply, this.$categoryListItem, this.$facilityFilter, list, this.$it, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(list);
                this.label = 1;
                if (kotlinx.coroutines.i.g(l0Var, aVar, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.facilityui.datasources.FinderMapDataSource$fetchFacilitiesInfo$1$2$1$1", f = "FinderMapDataSource.kt", i = {0}, l = {102}, m = "invokeSuspend", n = {AnalyticsConstants.FINDER_VIEW_TYPE_LIST}, s = {"L$0"}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CategoryListItem $categoryListItem;
        final /* synthetic */ ro.q $facilityFilter;
        final /* synthetic */ com.disney.wdpro.facilityui.event.i $it;
        final /* synthetic */ androidx.lifecycle.p0<FinderData> $this_apply;
        Object L$0;
        int label;
        final /* synthetic */ x this$0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.facilityui.datasources.FinderMapDataSource$fetchFacilitiesInfo$1$2$1$1$1", f = "FinderMapDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ CategoryListItem $categoryListItem;
            final /* synthetic */ ro.q $facilityFilter;
            final /* synthetic */ com.disney.wdpro.facilityui.event.i $it;
            final /* synthetic */ List<ro.x> $list;
            final /* synthetic */ androidx.lifecycle.p0<FinderData> $this_apply;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(androidx.lifecycle.p0<FinderData> p0Var, CategoryListItem categoryListItem, ro.q qVar, com.disney.wdpro.facilityui.event.i iVar, List<ro.x> list, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$this_apply = p0Var;
                this.$categoryListItem = categoryListItem;
                this.$facilityFilter = qVar;
                this.$it = iVar;
                this.$list = list;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$this_apply, this.$categoryListItem, this.$facilityFilter, this.$it, this.$list, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                androidx.lifecycle.p0<FinderData> p0Var = this.$this_apply;
                CategoryListItem categoryListItem = this.$categoryListItem;
                ro.q qVar = this.$facilityFilter;
                List<Facility.FacilityDataType> listG = this.$it.g();
                List<ro.x> list = this.$list;
                Intrinsics.checkNotNull(list);
                p0Var.setValue(new FinderData(categoryListItem, qVar, listG, list, this.$list, null, null, null, null, null, MapsKt.mapOf(TuplesKt.to("assetID", "default-map")), 992, null));
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(com.disney.wdpro.facilityui.event.i iVar, x xVar, androidx.lifecycle.p0<FinderData> p0Var, CategoryListItem categoryListItem, ro.q qVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$it = iVar;
            this.this$0 = xVar;
            this.$this_apply = p0Var;
            this.$categoryListItem = categoryListItem;
            this.$facilityFilter = qVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.$it, this.this$0, this.$this_apply, this.$categoryListItem, this.$facilityFilter, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<ro.x> listP = this.$it.p();
                l0 l0Var = this.this$0.mainDispatcher;
                a aVar = new a(this.$this_apply, this.$categoryListItem, this.$facilityFilter, this.$it, listP, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(listP);
                this.label = 1;
                if (kotlinx.coroutines.i.g(l0Var, aVar, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class d implements zm0.i<FinderData> {
        final /* synthetic */ CategoryListItem $categoryListItem$inlined;
        final /* synthetic */ ro.q $facilityFilter$inlined;
        final /* synthetic */ zm0.i $this_unsafeTransform$inlined;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 FinderMapDataSource.kt\ncom/disney/wdpro/facilityui/datasources/FinderMapDataSource\n*L\n1#1,49:1\n50#2:50\n119#3,8:51\n*E\n"})
        public static final class a<T> implements zm0.j {
            final /* synthetic */ CategoryListItem $categoryListItem$inlined;
            final /* synthetic */ ro.q $facilityFilter$inlined;
            final /* synthetic */ zm0.j $this_unsafeFlow;

            /* JADX INFO: renamed from: com.disney.wdpro.facilityui.datasources.x$d$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @DebugMetadata(c = "com.disney.wdpro.facilityui.datasources.FinderMapDataSource$fetchFacilitiesInfo$lambda$0$$inlined$map$1$2", f = "FinderMapDataSource.kt", i = {0, 0, 0, 0, 0}, l = {DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY}, m = "emit", n = {MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "$completion", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
            public static final class C0008a extends ContinuationImpl {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                /* synthetic */ Object result;

                public C0008a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(zm0.j jVar, CategoryListItem categoryListItem, ro.q qVar) {
                this.$this_unsafeFlow = jVar;
                this.$categoryListItem$inlined = categoryListItem;
                this.$facilityFilter$inlined = qVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0017  */
            public final Object emit(Object obj, Continuation continuation) {
                C0008a c0008a;
                if (continuation instanceof C0008a) {
                    c0008a = (C0008a) continuation;
                    int i = c0008a.label;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0008a.label = i - Integer.MIN_VALUE;
                    } else {
                        c0008a = new C0008a(continuation);
                    }
                } else {
                    c0008a = new C0008a(continuation);
                }
                Object obj2 = c0008a.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0008a.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    zm0.j jVar = this.$this_unsafeFlow;
                    CategoryFacilities categoryFacilities = (CategoryFacilities) obj;
                    FinderData finderData = new FinderData(this.$categoryListItem$inlined, this.$facilityFilter$inlined, categoryFacilities.d(), categoryFacilities.c(), categoryFacilities.b(), null, null, null, null, null, MapsKt.mapOf(TuplesKt.to("assetID", "default-map")), 992, null);
                    c0008a.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                    c0008a.L$1 = SpillingKt.nullOutSpilledVariable(c0008a);
                    c0008a.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                    c0008a.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                    c0008a.I$0 = 0;
                    c0008a.label = 1;
                    if (jVar.emit(finderData, c0008a) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public d(zm0.i iVar, CategoryListItem categoryListItem, ro.q qVar) {
            this.$this_unsafeTransform$inlined = iVar;
            this.$categoryListItem$inlined = categoryListItem;
            this.$facilityFilter$inlined = qVar;
        }

        public Object collect(zm0.j jVar, Continuation continuation) {
            Object objCollect = this.$this_unsafeTransform$inlined.collect(new a(jVar, this.$categoryListItem$inlined, this.$facilityFilter$inlined), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public x(@NotNull Context context, @NotNull com.disney.wdpro.facilityui.datasources.fetchers.h hVar, @NotNull com.disney.wdpro.facilityui.datasources.fetchers.j jVar, @NotNull com.disney.wdpro.facilityui.datasources.fetchers.d dVar, @NotNull com.disney.wdpro.facilityui.datasources.fetchers.a aVar, @NotNull com.disney.wdpro.facilityui.datasources.fetchers.n nVar, @NotNull com.disney.wdpro.facilityui.datasources.fetchers.l lVar, @NotNull com.disney.wdpro.facilityui.datasources.mappers.f fVar, @NotNull com.disney.wdpro.facilityui.datasources.mappers.i iVar, @NotNull com.disney.wdpro.facilityui.datasources.mappers.c cVar, @Named("WaitTimesSortingRegex") @NotNull String str, @NotNull com.disney.wdpro.facilityui.maps.provider.m mVar, @Named("ioDispatcher") @NotNull l0 l0Var, @Named("mainDispatcher") @NotNull l0 l0Var2, @NotNull t tVar) {
        super(context, nVar, lVar, fVar, iVar, cVar, str, mVar, l0Var, l0Var2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hVar, "finderCategoryFetcher");
        Intrinsics.checkNotNullParameter(jVar, "finderFiltersFetcher");
        Intrinsics.checkNotNullParameter(dVar, "facilityFetcher");
        Intrinsics.checkNotNullParameter(aVar, "charactersFetcher");
        Intrinsics.checkNotNullParameter(nVar, "waitTimesFetcher");
        Intrinsics.checkNotNullParameter(lVar, "schedulesFetcher");
        Intrinsics.checkNotNullParameter(fVar, "finderListItemMapper");
        Intrinsics.checkNotNullParameter(iVar, "finderMapPinMapper");
        Intrinsics.checkNotNullParameter(cVar, "characterMapper");
        Intrinsics.checkNotNullParameter(str, "waitTimesSortOrderRegex");
        Intrinsics.checkNotNullParameter(mVar, "travelTimeProvider");
        Intrinsics.checkNotNullParameter(l0Var, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(l0Var2, "mainDispatcher");
        Intrinsics.checkNotNullParameter(tVar, "facilityFlowProvider");
        this.finderCategoryFetcher = hVar;
        this.finderFiltersFetcher = jVar;
        this.facilityFetcher = dVar;
        this.charactersFetcher = aVar;
        this.backgroundDispatcher = l0Var;
        this.mainDispatcher = l0Var2;
        this.facilityFlowProvider = tVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 C(x xVar, CategoryListItem categoryListItem, ro.q qVar, com.disney.wdpro.facilityui.event.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "it");
        androidx.lifecycle.p0 p0Var = new androidx.lifecycle.p0();
        kotlinx.coroutines.i.d(q0.a(xVar.backgroundDispatcher), (CoroutineContext) null, (r0) null, new b(eVar, xVar, p0Var, categoryListItem, qVar, null), 3, (Object) null);
        return p0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 D(x xVar, CategoryListItem categoryListItem, ro.q qVar, com.disney.wdpro.facilityui.event.i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "it");
        androidx.lifecycle.p0 p0Var = new androidx.lifecycle.p0();
        kotlinx.coroutines.i.d(q0.a(xVar.backgroundDispatcher), (CoroutineContext) null, (r0) null, new c(iVar, xVar, p0Var, categoryListItem, qVar, null), 3, (Object) null);
        return p0Var;
    }

    @Override // com.disney.wdpro.facilityui.datasources.o, com.disney.wdpro.facilityui.datasources.z
    @NotNull
    public m0<List<CategoryItem>> fetchCategories() {
        return this.finderCategoryFetcher.d();
    }

    @Override // com.disney.wdpro.facilityui.datasources.o, com.disney.wdpro.facilityui.datasources.z
    @NotNull
    public m0<FilterState> fetchPersistentFilters(@NotNull CategoryItem categoryItem) {
        Intrinsics.checkNotNullParameter(categoryItem, "categoryItem");
        return this.finderFiltersFetcher.a(this.finderCategoryFetcher.f(categoryItem));
    }

    @Override // com.disney.wdpro.facilityui.datasources.o, com.disney.wdpro.facilityui.datasources.z
    @NotNull
    public m0<List<com.disney.wdpro.commons.utils.q>> fetchSelectedFilterLocationsBounds(@NotNull List<String> locationIds) {
        Intrinsics.checkNotNullParameter(locationIds, "locationIds");
        return this.facilityFetcher.f(locationIds);
    }

    @Override // com.disney.wdpro.facilityui.datasources.o
    @NotNull
    protected MapConfiguration l(@NotNull FinderData finderData) {
        Intrinsics.checkNotNullParameter(finderData, "finderData");
        return new MapConfiguration(null, null, false, finderData.j(), null, 23, null);
    }

    @Override // com.disney.wdpro.facilityui.datasources.o, com.disney.wdpro.facilityui.datasources.z
    public void saveFilters(@NotNull List<String> locationIds, @NotNull List<String> filterNameList, @NotNull List<String> filterIdList) {
        Intrinsics.checkNotNullParameter(locationIds, "locationIds");
        Intrinsics.checkNotNullParameter(filterNameList, "filterNameList");
        Intrinsics.checkNotNullParameter(filterIdList, "filterIdList");
        this.facilityFetcher.g(locationIds, filterNameList, filterIdList);
    }

    @Override // com.disney.wdpro.facilityui.datasources.o
    @NotNull
    protected m0<FinderData> t(@NotNull CategoryItem categoryItem, @Nullable final ro.q facilityFilter) {
        m0<FinderData> m0VarC;
        Intrinsics.checkNotNullParameter(categoryItem, "categoryItem");
        if (facilityFilter != null) {
            final CategoryListItem categoryListItemF = this.finderCategoryFetcher.f(categoryItem);
            CategoryListItem.ClientPopulated clientPopulated = categoryListItemF.getClientPopulated();
            int i = clientPopulated == null ? -1 : a.$EnumSwitchMapping$0[clientPopulated.ordinal()];
            if (i != 1) {
                m0VarC = i != 2 ? androidx.lifecycle.q.c(new d(this.facilityFlowProvider.x(categoryListItemF, facilityFilter), categoryListItemF, facilityFilter), (CoroutineContext) null, 0L, 3, (Object) null) : com.disney.wdpro.commons.livedata.k.c(this.facilityFetcher.e(categoryListItemF, facilityFilter), new Function1() { // from class: com.disney.wdpro.facilityui.datasources.w
                    public final Object invoke(Object obj) {
                        return x.D(this.a, categoryListItemF, facilityFilter, (com.disney.wdpro.facilityui.event.i) obj);
                    }
                });
            } else {
                ro.q qVarH = new ro.q.a(facilityFilter).k(ro.e.CHARACTERS).h();
                com.disney.wdpro.facilityui.datasources.fetchers.a aVar = this.charactersFetcher;
                Intrinsics.checkNotNull(qVarH);
                m0VarC = com.disney.wdpro.commons.livedata.k.c(aVar.c(qVarH), new Function1() { // from class: com.disney.wdpro.facilityui.datasources.v
                    public final Object invoke(Object obj) {
                        return x.C(this.a, categoryListItemF, facilityFilter, (com.disney.wdpro.facilityui.event.e) obj);
                    }
                });
            }
            if (m0VarC != null) {
                return m0VarC;
            }
        }
        return new androidx.lifecycle.p0();
    }
}
