package com.disney.wdpro.park.dashboard.sources;

import com.disney.wdpro.facility.model.DashboardConfiguration;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardSource;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.OrderingItem;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001/B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010!R \u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010&R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u00060"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/n;", "Lcom/disney/wdpro/support/dashboard/CardSource;", "Ljs/f;", "dashboardRepository", "Lcom/disney/wdpro/dash/dash_secure/z;", "dashboardChannelRepository", "Lbp/a;", "appVersionUtils", "Ly20/u;", "secretConfig", "Lcom/disney/wdpro/commons/n;", "parkConfig", "<init>", "(Ljs/f;Lcom/disney/wdpro/dash/dash_secure/z;Lbp/a;Ly20/u;Lcom/disney/wdpro/commons/n;)V", "Ldp/g;", "", "result", "", "c", "(Ldp/g;)Ljava/util/List;", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "Lcom/disney/wdpro/support/dashboard/Constraints;", "newConstraints", "", "onRefreshRequested", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;)V", "onStopRefresh", "()V", "Ljs/f;", "Lcom/disney/wdpro/dash/dash_secure/z;", "Lbp/a;", "Ly20/u;", "Lcom/disney/wdpro/commons/n;", "", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "modulesMap", "Ljava/util/Map;", "Ldp/g;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "getScope", "()Lkotlinx/coroutines/p0;", "setScope", "(Lkotlinx/coroutines/p0;)V", "Companion", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDashboardOrderingSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DashboardOrderingSource.kt\ncom/disney/wdpro/park/dashboard/sources/DashboardOrderingSource\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,116:1\n11561#2:117\n11896#2,3:118\n6572#2:134\n1617#3,9:121\n1869#3:130\n1870#3:132\n1626#3:133\n1563#3:135\n1634#3,3:136\n1#4:131\n*S KotlinDebug\n*F\n+ 1 DashboardOrderingSource.kt\ncom/disney/wdpro/park/dashboard/sources/DashboardOrderingSource\n*L\n44#1:117\n44#1:118,3\n112#1:134\n108#1:121,9\n108#1:130\n108#1:132\n108#1:133\n113#1:135\n113#1:136,3\n108#1:131\n*E\n"})
public final class n implements CardSource {
    private final bp.a appVersionUtils;
    private final com.disney.wdpro.dash.dash_secure.z dashboardChannelRepository;
    private final js.f dashboardRepository;
    private final Map<String, CardItem.Module> modulesMap;
    private final com.disney.wdpro.commons.n parkConfig;
    private dp.g<String> result;
    private p0 scope;
    private final y20.u secretConfig;
    public static final int $stable = 8;

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 DashboardOrderingSource.kt\ncom/disney/wdpro/park/dashboard/sources/DashboardOrderingSource\n*L\n1#1,328:1\n112#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(((CardItem.Module) t).getId(), ((CardItem.Module) t2).getId());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.dashboard.sources.DashboardOrderingSource$onRefreshRequested$1", f = "DashboardOrderingSource.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CardsWriter $writer;
        int label;

        @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
        static final class a<T> implements ln0.j {
            final /* synthetic */ CardsWriter $writer;

            a(CardsWriter cardsWriter) {
                this.$writer = cardsWriter;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<String> list, Continuation<? super Unit> continuation) {
                Objects.toString(list);
                this.$writer.upsert(new OrderingItem(CardItem.Module.ORDERING, (String) null, (String) null, 0L, CardItem.Feature.DASHBOARD, (String) null, list, 46, (DefaultConstructorMarker) null));
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(CardsWriter cardsWriter, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$writer = cardsWriter;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n.this.new c(this.$writer, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i iVarD = n.this.dashboardChannelRepository.d();
                a aVar = new a(this.$writer);
                this.label = 1;
                if (iVarD.collect(aVar, this) == coroutine_suspended) {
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

    @Inject
    public n(js.f fVar, com.disney.wdpro.dash.dash_secure.z zVar, bp.a aVar, y20.u uVar, com.disney.wdpro.commons.n nVar) {
        Intrinsics.checkNotNullParameter(fVar, "dashboardRepository");
        Intrinsics.checkNotNullParameter(zVar, "dashboardChannelRepository");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(uVar, "secretConfig");
        Intrinsics.checkNotNullParameter(nVar, "parkConfig");
        this.dashboardRepository = fVar;
        this.dashboardChannelRepository = zVar;
        this.appVersionUtils = aVar;
        this.secretConfig = uVar;
        this.parkConfig = nVar;
        CardItem.Module[] moduleArrValues = CardItem.Module.values();
        ArrayList arrayList = new ArrayList(moduleArrValues.length);
        for (CardItem.Module module : moduleArrValues) {
            arrayList.add(TuplesKt.to(module.getId(), module));
        }
        this.modulesMap = MapsKt.toMap(arrayList);
        this.scope = q0.a(i2.b((f2) null, 1, (Object) null).plus(g1.a()));
    }

    private final List<String> c(dp.g<String> result) {
        if (result.isEmpty()) {
            List listSortedWith = ArraysKt.sortedWith(CardItem.Module.values(), new b());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
            Iterator it = listSortedWith.iterator();
            while (it.hasNext()) {
                arrayList.add(((CardItem.Module) it.next()).getId());
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str : result) {
            if (str != null) {
                arrayList2.add(str);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(CardsWriter cardsWriter, n nVar, dp.g gVar) {
        CardItem.Module module = CardItem.Module.ORDERING;
        CardItem.Feature feature = CardItem.Feature.DASHBOARD;
        Intrinsics.checkNotNull(gVar);
        cardsWriter.upsert(new OrderingItem(module, (String) null, (String) null, 0L, feature, (String) null, nVar.c(gVar), 46, (DefaultConstructorMarker) null));
    }

    public /* bridge */ String getMinAppVersion(Constraints constraints) {
        return super.getMinAppVersion(constraints);
    }

    public void onRefreshRequested(final CardsWriter writer, Constraints newConstraints) {
        DashboardConfiguration dashboardConfiguration;
        DashboardConfiguration.Configuration config;
        Map minAppVersions;
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        dp.g gVarC = this.dashboardRepository.c();
        String str = (gVarC == null || (dashboardConfiguration = (DashboardConfiguration) CollectionsKt.firstOrNull(gVarC)) == null || (config = dashboardConfiguration.getConfig()) == null || (minAppVersions = config.getMinAppVersions()) == null) ? null : (String) minAppVersions.get("shuriDashboardOrderMinAppVersion");
        if (!this.parkConfig.j()) {
            String forceShuriMinAppVersion = this.secretConfig.getForceShuriMinAppVersion();
            if (!com.google.common.base.v.b(forceShuriMinAppVersion)) {
                str = forceShuriMinAppVersion;
            }
        }
        if (this.appVersionUtils.b(str, false)) {
            if (!q0.i(this.scope)) {
                this.scope = q0.a(i2.b((f2) null, 1, (Object) null).plus(g1.a()));
            }
            kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new c(writer, null), 3, (Object) null);
        } else {
            dp.g<String> gVarB = this.dashboardRepository.b(newConstraints.getAuthenticated(), newConstraints.getOnProperty());
            gVarB.V(new dp.a() { // from class: com.disney.wdpro.park.dashboard.sources.m
                public final void a(Object obj) {
                    n.d(writer, this, (dp.g) obj);
                }
            });
            this.result = gVarB;
        }
    }

    public void onStopRefresh() {
        q0.f(this.scope, (CancellationException) null, 1, (Object) null);
        dp.g<String> gVar = this.result;
        if (gVar != null) {
            gVar.S1();
        }
        this.result = null;
    }
}
