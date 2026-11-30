package com.disney.wdpro.park.dashboard.sources;

import com.disney.wdpro.facility.model.DashboardConfiguration;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001/B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010!R \u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010&R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u00060"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/p;", "Lcom/disney/wdpro/support/dashboard/CardSource;", "Lyn/f;", "dashboardRepository", "Lcom/disney/wdpro/dash/dash_secure/c0;", "dashboardChannelRepository", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/park/settings/u;", "secretConfig", "Lcom/disney/wdpro/commons/n;", "parkConfig", "<init>", "(Lyn/f;Lcom/disney/wdpro/dash/dash_secure/c0;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/park/settings/u;Lcom/disney/wdpro/commons/n;)V", "Lcom/disney/wdpro/dash/g;", "", "result", "", "c", "(Lcom/disney/wdpro/dash/g;)Ljava/util/List;", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "Lcom/disney/wdpro/support/dashboard/Constraints;", "newConstraints", "", "onRefreshRequested", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;)V", "onStopRefresh", "()V", "Lyn/f;", "Lcom/disney/wdpro/dash/dash_secure/c0;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/park/settings/u;", "Lcom/disney/wdpro/commons/n;", "", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "modulesMap", "Ljava/util/Map;", "Lcom/disney/wdpro/dash/g;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "getScope", "()Lkotlinx/coroutines/p0;", "setScope", "(Lkotlinx/coroutines/p0;)V", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDashboardOrderingSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DashboardOrderingSource.kt\ncom/disney/wdpro/park/dashboard/sources/DashboardOrderingSource\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,116:1\n11561#2:117\n11896#2,3:118\n6572#2:134\n1617#3,9:121\n1869#3:130\n1870#3:132\n1626#3:133\n1563#3:135\n1634#3,3:136\n1#4:131\n*S KotlinDebug\n*F\n+ 1 DashboardOrderingSource.kt\ncom/disney/wdpro/park/dashboard/sources/DashboardOrderingSource\n*L\n44#1:117\n44#1:118,3\n112#1:134\n108#1:121,9\n108#1:130\n108#1:132\n108#1:133\n113#1:135\n113#1:136,3\n108#1:131\n*E\n"})
public final class p implements CardSource {

    @NotNull
    public static final String shuriVersionConfig = "shuriDashboardOrderMinAppVersion";

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final com.disney.wdpro.dash.dash_secure.c0 dashboardChannelRepository;

    @NotNull
    private final yn.f dashboardRepository;

    @NotNull
    private final Map<String, CardItem.Module> modulesMap;

    @NotNull
    private final com.disney.wdpro.commons.n parkConfig;

    @Nullable
    private com.disney.wdpro.dash.g<String> result;

    @NotNull
    private kotlinx.coroutines.p0 scope;

    @NotNull
    private final com.disney.wdpro.park.settings.u secretConfig;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 DashboardOrderingSource.kt\ncom/disney/wdpro/park/dashboard/sources/DashboardOrderingSource\n*L\n1#1,328:1\n112#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(((CardItem.Module) t).getId(), ((CardItem.Module) t2).getId());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.dashboard.sources.DashboardOrderingSource$onRefreshRequested$1", f = "DashboardOrderingSource.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CardsWriter $writer;
        int label;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final class a<T> implements zm0.j {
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
            return p.this.new c(this.$writer, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                zm0.i iVarD = p.this.dashboardChannelRepository.d();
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public p(@NotNull yn.f fVar, @NotNull com.disney.wdpro.dash.dash_secure.c0 c0Var, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull com.disney.wdpro.park.settings.u uVar, @NotNull com.disney.wdpro.commons.n nVar) {
        Intrinsics.checkNotNullParameter(fVar, "dashboardRepository");
        Intrinsics.checkNotNullParameter(c0Var, "dashboardChannelRepository");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(uVar, "secretConfig");
        Intrinsics.checkNotNullParameter(nVar, "parkConfig");
        this.dashboardRepository = fVar;
        this.dashboardChannelRepository = c0Var;
        this.appVersionUtils = aVar;
        this.secretConfig = uVar;
        this.parkConfig = nVar;
        CardItem.Module[] moduleArrValues = CardItem.Module.values();
        ArrayList arrayList = new ArrayList(moduleArrValues.length);
        for (CardItem.Module module : moduleArrValues) {
            arrayList.add(TuplesKt.to(module.getId(), module));
        }
        this.modulesMap = MapsKt.toMap(arrayList);
        this.scope = kotlinx.coroutines.q0.a(i2.b((f2) null, 1, (Object) null).plus(g1.a()));
    }

    private final List<String> c(com.disney.wdpro.dash.g<String> result) {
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
    public static final void d(CardsWriter cardsWriter, p pVar, com.disney.wdpro.dash.g gVar) {
        CardItem.Module module = CardItem.Module.ORDERING;
        CardItem.Feature feature = CardItem.Feature.DASHBOARD;
        Intrinsics.checkNotNull(gVar);
        cardsWriter.upsert(new OrderingItem(module, (String) null, (String) null, 0L, feature, (String) null, pVar.c(gVar), 46, (DefaultConstructorMarker) null));
    }

    @NotNull
    public /* bridge */ String getMinAppVersion(@NotNull Constraints constraints) {
        return super.getMinAppVersion(constraints);
    }

    public void onRefreshRequested(@NotNull final CardsWriter writer, @NotNull Constraints newConstraints) {
        DashboardConfiguration dashboardConfiguration;
        DashboardConfiguration.Configuration config;
        Map minAppVersions;
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        com.disney.wdpro.dash.g gVarC = this.dashboardRepository.c();
        String str = (gVarC == null || (dashboardConfiguration = (DashboardConfiguration) CollectionsKt.firstOrNull(gVarC)) == null || (config = dashboardConfiguration.getConfig()) == null || (minAppVersions = config.getMinAppVersions()) == null) ? null : (String) minAppVersions.get(shuriVersionConfig);
        if (!this.parkConfig.j()) {
            String forceShuriMinAppVersion = this.secretConfig.getForceShuriMinAppVersion();
            if (!com.google.common.base.y.b(forceShuriMinAppVersion)) {
                str = forceShuriMinAppVersion;
            }
        }
        if (this.appVersionUtils.b(str, false)) {
            if (!kotlinx.coroutines.q0.i(this.scope)) {
                this.scope = kotlinx.coroutines.q0.a(i2.b((f2) null, 1, (Object) null).plus(g1.a()));
            }
            kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new c(writer, null), 3, (Object) null);
        } else {
            com.disney.wdpro.dash.g<String> gVarB = this.dashboardRepository.b(newConstraints.getAuthenticated(), newConstraints.getOnProperty());
            gVarB.q1(new com.disney.wdpro.dash.a() { // from class: com.disney.wdpro.park.dashboard.sources.o
                public final void a(Object obj) {
                    p.d(writer, this, (com.disney.wdpro.dash.g) obj);
                }
            });
            this.result = gVarB;
        }
    }

    public void onStopRefresh() {
        kotlinx.coroutines.q0.f(this.scope, (CancellationException) null, 1, (Object) null);
        com.disney.wdpro.dash.g<String> gVar = this.result;
        if (gVar != null) {
            gVar.O1();
        }
        this.result = null;
    }
}
