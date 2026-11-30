package l10;

import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardSource;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.DasCardListItem;
import com.disney.wdpro.support.dashboard.DashboardDasCardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import w40.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Singleton
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Ll10/b;", "Lcom/disney/wdpro/support/dashboard/CardSource;", "Ll10/a$a;", "dashboardDasService", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Ll10/a$a;Lkotlinx/coroutines/l0;)V", "", "Ll10/a;", "cards", "Lcom/disney/wdpro/support/dashboard/DashboardDasCardItem;", "c", "(Ljava/util/List;)Lcom/disney/wdpro/support/dashboard/DashboardDasCardItem;", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "Lcom/disney/wdpro/support/dashboard/Constraints;", "newConstraints", "", "onRefreshRequested", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;)V", "onStopRefresh", "()V", "Ll10/a$a;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "Lkotlinx/coroutines/f2;", "job", "Lkotlinx/coroutines/f2;", "Companion", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasDashboardCardSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasDashboardCardSource.kt\ncom/disney/wdpro/park/das/dashboard/DasDashboardCardSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n1563#2:116\n1634#2,2:117\n1636#2:120\n1#3:119\n*S KotlinDebug\n*F\n+ 1 DasDashboardCardSource.kt\ncom/disney/wdpro/park/das/dashboard/DasDashboardCardSource\n*L\n78#1:116\n78#1:117,2\n78#1:120\n*E\n"})
public final class b implements CardSource {
    private final a.InterfaceC0053a dashboardDasService;
    private f2 job;
    private final p0 scope;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: l10.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.das.dashboard.DasDashboardCardSource$onRefreshRequested$1", f = "DasDashboardCardSource.kt", i = {MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, 2}, l = {52, 54, 64}, m = "invokeSuspend", n = {"cards", "e"}, s = {"L$0", "L$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class C0054b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CardsWriter $writer;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: l10.b$b$a */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.das.dashboard.DasDashboardCardSource$onRefreshRequested$1$1", f = "DasDashboardCardSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        @SourceDebugExtension({"SMAP\nDasDashboardCardSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasDashboardCardSource.kt\ncom/disney/wdpro/park/das/dashboard/DasDashboardCardSource$onRefreshRequested$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,115:1\n1208#2,2:116\n1236#2,4:118\n*S KotlinDebug\n*F\n+ 1 DasDashboardCardSource.kt\ncom/disney/wdpro/park/das/dashboard/DasDashboardCardSource$onRefreshRequested$1$1\n*L\n58#1:116,2\n58#1:118,4\n*E\n"})
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<l10.a> $cards;
            final /* synthetic */ CardsWriter $writer;
            int label;
            final /* synthetic */ b this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(List<? extends l10.a> list, CardsWriter cardsWriter, b bVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$cards = list;
                this.$writer = cardsWriter;
                this.this$0 = bVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$cards, this.$writer, this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (this.$cards.isEmpty()) {
                    this.$writer.delete(CardItem.Module.DAS_BOOKING);
                } else {
                    List<l10.a> list = this.$cards;
                    LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
                    for (Object obj2 : list) {
                        linkedHashMap.put(((l10.a) obj2).b(), obj2);
                    }
                    this.$writer.upsert(this.this$0.c(CollectionsKt.toList(linkedHashMap.values())));
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: l10.b$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.das.dashboard.DasDashboardCardSource$onRefreshRequested$1$2", f = "DasDashboardCardSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class C0055b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ CardsWriter $writer;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0055b(CardsWriter cardsWriter, Continuation<? super C0055b> continuation) {
                super(2, continuation);
                this.$writer = cardsWriter;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0055b(this.$writer, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$writer.delete(CardItem.Module.DAS_BOOKING);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0054b(CardsWriter cardsWriter, Continuation<? super C0054b> continuation) {
            super(2, continuation);
            this.$writer = cardsWriter;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new C0054b(this.$writer, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0074, code lost:
        
            if (kotlinx.coroutines.i.g(r1, r5, r8) == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x008e, code lost:
        
            if (kotlinx.coroutines.i.g(r1, r4, r8) == r0) goto L25;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    l10.a.InterfaceC0053a interfaceC0053a = b.this.dashboardDasService;
                    this.label = 1;
                    obj = interfaceC0053a.a(this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
                List list = (List) obj;
                int size = list.size();
                StringBuilder sb = new StringBuilder();
                sb.append("getDASCardsData returned ");
                sb.append(size);
                sb.append(" cards");
                p2 p2VarC = g1.c();
                a aVar = new a(list, this.$writer, b.this, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(list);
                this.label = 2;
            } catch (Exception e) {
                p2 p2VarC2 = g1.c();
                C0055b c0055b = new C0055b(this.$writer, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(e);
                this.label = 3;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public b(a.InterfaceC0053a interfaceC0053a, @Named("ioDispatcher") l0 l0Var) {
        Intrinsics.checkNotNullParameter(interfaceC0053a, "dashboardDasService");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        this.dashboardDasService = interfaceC0053a;
        this.scope = q0.a(b3.b((f2) null, 1, (Object) null).plus(l0Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DashboardDasCardItem c(List<? extends a> cards) {
        CTA cta;
        List<? extends a> list = cards;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (a aVar : list) {
            String strR = aVar.r();
            String strJ = aVar.j();
            Text text = strJ != null ? new Text(strJ, aVar.m(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null) : null;
            String strG = aVar.g();
            Text text2 = strG != null ? new Text(strG, aVar.o(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null) : null;
            String strC = aVar.c();
            e eVarQ = aVar.q();
            String type = eVarQ != null ? eVarQ.getType() : null;
            String strF = aVar.f();
            Text text3 = strF != null ? new Text(strF, aVar.h(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null) : null;
            String strK = aVar.k();
            Text text4 = strK != null ? new Text(strK, aVar.e(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null) : null;
            String strD = aVar.d();
            Text text5 = strD != null ? new Text(strD, aVar.i(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null) : null;
            String strP = aVar.p();
            if (strP == null || strP.length() == 0) {
                cta = null;
            } else {
                String strG2 = aVar.g();
                if (strG2 == null) {
                    strG2 = "";
                }
                Text text6 = new Text(strG2, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
                String strP2 = aVar.p();
                Intrinsics.checkNotNull(strP2);
                cta = new CTA(text6, new Action.DeepLink(strP2, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), aVar.n(), (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
            }
            arrayList.add(new DasCardListItem(strR, text, text2, strC, type, text3, text4, text5, cta, aVar.b(), aVar.a(), 0L, 2048, (DefaultConstructorMarker) null));
        }
        CardItem.Module module = CardItem.Module.DAS_BOOKING;
        a aVar2 = (a) CollectionsKt.firstOrNull(cards);
        return new DashboardDasCardItem(module, (String) null, 0L, (String) null, (Text) null, aVar2 != null ? aVar2.l() : null, arrayList, (CardItem.Feature) null, 158, (DefaultConstructorMarker) null);
    }

    public /* bridge */ String getMinAppVersion(Constraints constraints) {
        return super.getMinAppVersion(constraints);
    }

    public void onRefreshRequested(CardsWriter writer, Constraints newConstraints) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        if (!newConstraints.getAuthenticated()) {
            writer.delete(CardItem.Module.DAS_BOOKING);
            return;
        }
        f2 f2Var = this.job;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.job = i.d(this.scope, (CoroutineContext) null, (r0) null, new C0054b(writer, null), 3, (Object) null);
    }

    public void onStopRefresh() {
        super.onStopRefresh();
        f2 f2Var = this.job;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.job = null;
    }
}
