package gw;

import android.graphics.Bitmap;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.domain.UiConfigUseCase;
import com.disney.hkdlfulfillment.data.model.MyExpItem;
import com.disney.hkdlfulfillment.data.model.MyExpOrderItem;
import com.disney.hkdlfulfillment.data.model.MyExperienceResponse;
import com.disney.hkdlfulfillment.data.model.RedemptionOrder;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardSource;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.DashboardMobileOrderCardItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.OrderStatusListItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import il.a0;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import javax.inject.Singleton;
import js.j;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Singleton
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u0000 I2\u00020\u0001:\u0001JBA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J(\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0012H\u0082@¢\u0006\u0004\b \u0010\u0018J9\u0010(\u001a\b\u0012\u0004\u0012\u00020'0!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0014\u0010&\u001a\u0010\u0012\u0004\u0012\u00020%\u0012\u0006\u0012\u0004\u0018\u00010%0$H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u001cH\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0012H\u0016¢\u0006\u0004\b-\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010/R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00100R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00101R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00102R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00103R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00104R\u0018\u00106\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00108\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010:\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\"\u0010=\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001c\u0010D\u001a\b\u0012\u0004\u0012\u00020%0C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\"\u0010G\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020F0$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006K"}, d2 = {"Lgw/a;", "Lcom/disney/wdpro/support/dashboard/CardSource;", "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "Lfl/a;", "myExperienceRepository", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "hKDLCommonResourceManager", "Lil/a0;", "translationUseCase", "Lcom/disney/hkdlcore/domain/UiConfigUseCase;", "uiConfigUseCase", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "authenticationDataProvider", "Lcw/a;", "hubCampaignAuxiliaryDataProvider", "<init>", "(Lcom/disney/wdpro/park/analytics/f;Lfl/a;Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;Lil/a0;Lcom/disney/hkdlcore/domain/UiConfigUseCase;Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;Lcw/a;)V", "", "p", "()V", "q", "Lcom/disney/hkdlfulfillment/data/model/MyExperienceResponse;", "m", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "response", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "Lcom/disney/wdpro/support/dashboard/Constraints;", "constraints", "o", "(Lcom/disney/hkdlfulfillment/data/model/MyExperienceResponse;Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "", "Lcom/disney/hkdlfulfillment/data/model/MyExpItem;", "items", "", "", "orderFlowMap", "Lcom/disney/wdpro/support/dashboard/OrderStatusListItem;", "l", "(Ljava/util/List;Ljava/util/Map;)Ljava/util/List;", "newConstraints", "onRefreshRequested", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;)V", "onStopRefresh", "Lcom/disney/wdpro/park/analytics/f;", "Lfl/a;", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "Lil/a0;", "Lcom/disney/hkdlcore/domain/UiConfigUseCase;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "Lcw/a;", "Lkotlinx/coroutines/f2;", "pollingJob", "Lkotlinx/coroutines/f2;", "currentWriter", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "currentConstraints", "Lcom/disney/wdpro/support/dashboard/Constraints;", "Ljs/j;", "experienceRepository", "Ljs/j;", "n", "()Ljs/j;", "setExperienceRepository", "(Ljs/j;)V", "", "lastOrderIds", "Ljava/util/Set;", "", "lastRedemptionStatuses", "Ljava/util/Map;", "Companion", "a", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderCardDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderCardDataSource.kt\ncom/disney/wdpro/hkdl/orderstatus/MobileOrderCardDataSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,212:1\n1#2:213\n1205#3,2:214\n1282#3,4:216\n777#3:220\n873#3,2:221\n1596#3:223\n1629#3,4:224\n*S KotlinDebug\n*F\n+ 1 MobileOrderCardDataSource.kt\ncom/disney/wdpro/hkdl/orderstatus/MobileOrderCardDataSource\n*L\n132#1:214,2\n132#1:216,4\n136#1:220\n136#1:221,2\n176#1:223\n176#1:224,4\n*E\n"})
public final class a implements CardSource {
    private final com.disney.wdpro.park.analytics.f analyticsUtil;
    private final AuthenticationDataProvider authenticationDataProvider;
    private Constraints currentConstraints;
    private CardsWriter currentWriter;

    @Inject
    public j experienceRepository;
    private final HKDLCommonResourceManager hKDLCommonResourceManager;
    private final cw.a hubCampaignAuxiliaryDataProvider;
    private Set<String> lastOrderIds;
    private Map<String, Integer> lastRedemptionStatuses;
    private final fl.a myExperienceRepository;
    private f2 pollingJob;
    private final a0 translationUseCase;
    private final UiConfigUseCase uiConfigUseCase;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hkdl.orderstatus.MobileOrderCardDataSource$clearOrderStatus$2", f = "MobileOrderCardDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CardsWriter cardsWriter = a.this.currentWriter;
            if (cardsWriter != null) {
                cardsWriter.delete(CardItem.Module.ORDER_STATUS);
            }
            a.this.lastOrderIds = SetsKt.emptySet();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hkdl.orderstatus.MobileOrderCardDataSource", f = "MobileOrderCardDataSource.kt", i = {}, l = {117, 121}, m = "fetchMyExperience", n = {}, s = {}, v = 1)
    static final class c extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.m(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hkdl.orderstatus.MobileOrderCardDataSource", f = "MobileOrderCardDataSource.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {133, 142}, m = "processAndDisplayOrders", n = {"response", "writer", "constraints", "$this$associate$iv", "$this$associateTo$iv$iv", "destination$iv$iv", "element$iv$iv", "it", "$i$f$associate", "capacity$iv", "$i$f$associateTo", "$i$a$-associate-MobileOrderCardDataSource$processAndDisplayOrders$orderFlowMap$1", "response", "writer", "constraints", "orderFlowMap", "mobileOrders"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$9", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 1)
    static final class d extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.o(null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hkdl.orderstatus.MobileOrderCardDataSource$processAndDisplayOrders$2", f = "MobileOrderCardDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nMobileOrderCardDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderCardDataSource.kt\ncom/disney/wdpro/hkdl/orderstatus/MobileOrderCardDataSource$processAndDisplayOrders$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,212:1\n1586#2:213\n1661#2,3:214\n1205#2,2:217\n1282#2,4:219\n1080#2:223\n*S KotlinDebug\n*F\n+ 1 MobileOrderCardDataSource.kt\ncom/disney/wdpro/hkdl/orderstatus/MobileOrderCardDataSource$processAndDisplayOrders$2\n*L\n150#1:213\n150#1:214,3\n151#1:217,2\n151#1:219,4\n158#1:223\n*E\n"})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<MyExpItem> $mobileOrders;
        final /* synthetic */ Map<String, String> $orderFlowMap;
        final /* synthetic */ CardsWriter $writer;
        int label;
        final /* synthetic */ a this$0;

        /* JADX INFO: renamed from: gw.a$e$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 MobileOrderCardDataSource.kt\ncom/disney/wdpro/hkdl/orderstatus/MobileOrderCardDataSource$processAndDisplayOrders$2\n*L\n1#1,328:1\n158#2:329\n*E\n"})
        public static final class C0082a<T> implements Comparator {
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((MyExpItem) t2).getCreatedDatetime(), ((MyExpItem) t).getCreatedDatetime());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(List<MyExpItem> list, CardsWriter cardsWriter, a aVar, Map<String, String> map, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$mobileOrders = list;
            this.$writer = cardsWriter;
            this.this$0 = aVar;
            this.$orderFlowMap = map;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.$mobileOrders, this.$writer, this.this$0, this.$orderFlowMap, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            RedemptionOrder redemptionOrder;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$mobileOrders.isEmpty()) {
                this.$writer.delete(CardItem.Module.ORDER_STATUS);
                this.this$0.lastOrderIds = SetsKt.emptySet();
                this.this$0.lastRedemptionStatuses = MapsKt.emptyMap();
                return Unit.INSTANCE;
            }
            List<MyExpItem> list = this.$mobileOrders;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((MyExpItem) it.next()).getOrderId());
            }
            Set set = CollectionsKt.toSet(arrayList);
            List<MyExpItem> list2 = this.$mobileOrders;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
            for (MyExpItem myExpItem : list2) {
                String orderId = myExpItem.getOrderId();
                List redemptionOrders = myExpItem.getRedemptionOrders();
                Pair pair = TuplesKt.to(orderId, Boxing.boxInt((redemptionOrders == null || (redemptionOrder = (RedemptionOrder) CollectionsKt.firstOrNull(redemptionOrders)) == null) ? 0 : redemptionOrder.getRedemptionStatus()));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            if (!Intrinsics.areEqual(set, this.this$0.lastOrderIds) || !Intrinsics.areEqual(linkedHashMap, this.this$0.lastRedemptionStatuses)) {
                this.this$0.lastOrderIds = set;
                this.this$0.lastRedemptionStatuses = linkedHashMap;
                this.$writer.upsert(new DashboardMobileOrderCardItem(CardItem.Module.ORDER_STATUS, (String) null, 0L, (String) null, (Text) null, (String) null, (Text) null, (Text) null, (Text) null, (ImageDefinition) null, (CTA) null, (CTA) null, this.this$0.l(CollectionsKt.sortedWith(this.$mobileOrders, new C0082a()), this.$orderFlowMap), (CTA) null, (CardItem.Feature) null, 28670, (DefaultConstructorMarker) null));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hkdl.orderstatus.MobileOrderCardDataSource$startPolling$1", f = "MobileOrderCardDataSource.kt", i = {0, 1, 1, 1, 1, 1, 1, 1, 2, 3}, l = {86, 89, 92, 101}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "response", "writer", "constraints", "$i$a$-let-MobileOrderCardDataSource$startPolling$1$1", "$i$a$-let-MobileOrderCardDataSource$startPolling$1$1$1", "$i$a$-let-MobileOrderCardDataSource$startPolling$1$1$1$1", "$this$launch", "$this$launch"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "L$0", "L$0"}, v = 1)
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $pollingDuration;
        int I$0;
        int I$1;
        int I$2;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(long j, Continuation<? super f> continuation) {
            super(2, continuation);
            this.$pollingDuration = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = a.this.new f(this.$pollingDuration, continuation);
            fVar.L$0 = obj;
            return fVar;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x003e  */
        /* JADX WARN: Code duplicated, block: B:20:0x0044 A[Catch: A2SAccessTokenNotFoundError | Exception -> 0x00a0, A2SAccessTokenNotFoundError | Exception -> 0x00a0, ForbiddenError -> 0x00b3, TRY_ENTER, TryCatch #0 {ForbiddenError -> 0x00b3, blocks: (B:11:0x0022, B:20:0x0044, B:23:0x0051, B:25:0x0055, B:27:0x005d, B:29:0x0063, B:32:0x0087, B:35:0x008d, B:14:0x0033, B:15:0x0037), top: B:45:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:22:0x0050  */
        /* JADX WARN: Code duplicated, block: B:23:0x0051 A[Catch: A2SAccessTokenNotFoundError | Exception -> 0x00a0, A2SAccessTokenNotFoundError | Exception -> 0x00a0, ForbiddenError -> 0x00b3, PHI: r12
  0x0051: PHI (r12v5 java.lang.Object) = (r12v11 java.lang.Object), (r12v0 java.lang.Object) binds: [B:21:0x004e, B:15:0x0037] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {ForbiddenError -> 0x00b3, blocks: (B:11:0x0022, B:20:0x0044, B:23:0x0051, B:25:0x0055, B:27:0x005d, B:29:0x0063, B:32:0x0087, B:35:0x008d, B:14:0x0033, B:15:0x0037), top: B:45:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:35:0x008d A[Catch: A2SAccessTokenNotFoundError | Exception -> 0x00a0, A2SAccessTokenNotFoundError | Exception -> 0x00a0, ForbiddenError -> 0x00b3, TRY_LEAVE, TryCatch #0 {ForbiddenError -> 0x00b3, blocks: (B:11:0x0022, B:20:0x0044, B:23:0x0051, B:25:0x0055, B:27:0x005d, B:29:0x0063, B:32:0x0087, B:35:0x008d, B:14:0x0033, B:15:0x0037), top: B:45:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:38:0x00a0  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00b0 -> B:18:0x003e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = r11.L$0
                kotlinx.coroutines.p0 r0 = (kotlinx.coroutines.p0) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r11.label
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                r7 = 0
                if (r2 == 0) goto L3b
                if (r2 == r6) goto L37
                if (r2 == r5) goto L27
                if (r2 == r4) goto L22
                if (r2 != r3) goto L1a
                goto L3b
            L1a:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L22:
                kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                goto La0
            L27:
                java.lang.Object r2 = r11.L$3
                com.disney.wdpro.support.dashboard.Constraints r2 = (com.disney.wdpro.support.dashboard.Constraints) r2
                java.lang.Object r2 = r11.L$2
                com.disney.wdpro.support.dashboard.CardsWriter r2 = (com.disney.wdpro.support.dashboard.CardsWriter) r2
                java.lang.Object r2 = r11.L$1
                com.disney.hkdlfulfillment.data.model.MyExperienceResponse r2 = (com.disney.hkdlfulfillment.data.model.MyExperienceResponse) r2
                kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                goto L87
            L37:
                kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                goto L51
            L3b:
                kotlin.ResultKt.throwOnFailure(r12)
            L3e:
                boolean r12 = kotlinx.coroutines.q0.i(r0)
                if (r12 == 0) goto Lb3
                gw.a r12 = gw.a.this     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                r11.L$0 = r0     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                r11.label = r6     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                java.lang.Object r12 = gw.a.c(r12, r11)     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                if (r12 != r1) goto L51
                goto Lb2
            L51:
                com.disney.hkdlfulfillment.data.model.MyExperienceResponse r12 = (com.disney.hkdlfulfillment.data.model.MyExperienceResponse) r12     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                if (r12 == 0) goto L8d
                gw.a r2 = gw.a.this     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                com.disney.wdpro.support.dashboard.CardsWriter r8 = gw.a.e(r2)     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                if (r8 == 0) goto L8a
                com.disney.wdpro.support.dashboard.Constraints r9 = gw.a.d(r2)     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                if (r9 == 0) goto L8a
                r11.L$0 = r0     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                r11.L$1 = r10     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                r11.L$2 = r10     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                r11.L$3 = r10     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                r10 = 0
                r11.I$0 = r10     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                r11.I$1 = r10     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                r11.I$2 = r10     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                r11.label = r5     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                java.lang.Object r12 = gw.a.h(r2, r12, r8, r9, r11)     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                if (r12 != r1) goto L87
                goto Lb2
            L87:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                goto L8b
            L8a:
                r12 = r7
            L8b:
                if (r12 != 0) goto La0
            L8d:
                gw.a r12 = gw.a.this     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                r11.L$0 = r0     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                r11.L$1 = r7     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                r11.L$2 = r7     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                r11.L$3 = r7     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                r11.label = r4     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                java.lang.Object r12 = gw.a.a(r12, r11)     // Catch: java.lang.Throwable -> La0 java.lang.Throwable -> La0 com.disney.hkdlcore.data.datasource.entity.ForbiddenError -> Lb3
                if (r12 != r1) goto La0
                goto Lb2
            La0:
                long r8 = r11.$pollingDuration
                r11.L$0 = r0
                r11.L$1 = r7
                r11.L$2 = r7
                r11.L$3 = r7
                r11.label = r3
                java.lang.Object r12 = kotlinx.coroutines.z0.b(r8, r11)
                if (r12 != r1) goto L3e
            Lb2:
                return r1
            Lb3:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: gw.a.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public a(com.disney.wdpro.park.analytics.f fVar, fl.a aVar, HKDLCommonResourceManager hKDLCommonResourceManager, a0 a0Var, UiConfigUseCase uiConfigUseCase, AuthenticationDataProvider authenticationDataProvider, cw.a aVar2) {
        Intrinsics.checkNotNullParameter(fVar, "analyticsUtil");
        Intrinsics.checkNotNullParameter(aVar, "myExperienceRepository");
        Intrinsics.checkNotNullParameter(hKDLCommonResourceManager, "hKDLCommonResourceManager");
        Intrinsics.checkNotNullParameter(a0Var, "translationUseCase");
        Intrinsics.checkNotNullParameter(uiConfigUseCase, "uiConfigUseCase");
        Intrinsics.checkNotNullParameter(authenticationDataProvider, "authenticationDataProvider");
        Intrinsics.checkNotNullParameter(aVar2, "hubCampaignAuxiliaryDataProvider");
        this.analyticsUtil = fVar;
        this.myExperienceRepository = aVar;
        this.hKDLCommonResourceManager = hKDLCommonResourceManager;
        this.translationUseCase = a0Var;
        this.uiConfigUseCase = uiConfigUseCase;
        this.authenticationDataProvider = authenticationDataProvider;
        this.hubCampaignAuxiliaryDataProvider = aVar2;
        this.lastOrderIds = SetsKt.emptySet();
        this.lastRedemptionStatuses = MapsKt.emptyMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object k(Continuation<? super Unit> continuation) {
        Object objG = i.g(g1.c(), new b(null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<OrderStatusListItem> l(List<MyExpItem> items, Map<String, String> orderFlowMap) {
        String thumbnailUrl;
        RedemptionOrder redemptionOrder;
        List<MyExpItem> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MyExpItem myExpItem = (MyExpItem) obj;
            this.hKDLCommonResourceManager.setPageDynamicProperties(myExpItem.getPoiCode(), myExpItem.getType());
            List redemptionOrders = myExpItem.getRedemptionOrders();
            int redemptionStatus = (redemptionOrders == null || (redemptionOrder = (RedemptionOrder) CollectionsKt.firstOrNull(redemptionOrders)) == null) ? 0 : redemptionOrder.getRedemptionStatus();
            String str = orderFlowMap.get(myExpItem.getPoiCode());
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String strA = this.translationUseCase.a("pickup_status.title." + str + "_" + redemptionStatus + ".text");
            MyExpOrderItem myExpOrderItem = (MyExpOrderItem) CollectionsKt.firstOrNull(myExpItem.getMyExpOrderItems());
            if (myExpOrderItem != null && (thumbnailUrl = myExpOrderItem.getThumbnailUrl()) != null) {
                str2 = thumbnailUrl;
            }
            Text text = new Text(strA, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
            Text text2 = new Text(this.translationUseCase.a("pickup_status.description." + str + "_" + redemptionStatus + ".text"), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
            Text text3 = new Text(this.translationUseCase.a("store_listing.title.storename.text"), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
            Text text4 = new Text(this.translationUseCase.a("home_page.cta.view_order_detail.text"), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
            Text text5 = new Text(str2, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
            Text text6 = new Text(myExpItem.getPoiCode(), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
            Text text7 = new Text(myExpItem.getOrderId(), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
            Text text8 = new Text(myExpItem.getTxnhubId(), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
            arrayList.add(new OrderStatusListItem((CTA) null, (CTA) null, new CTA(new Text(strA, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Action.DeepLink("", (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), com.disney.wdpro.park.analytics.f.g(this.analyticsUtil, strA, strA, "", CardItem.Module.MOBILE_ORDER, "Content", (String) null, "", i2 + ":" + items.size(), 32, (Object) null), (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null), (String) null, new ImageDefinition("", ImageType.PEPTASIA, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null), text, text2, text3, text4, text5, text6, Integer.valueOf(redemptionStatus), text7, text8, (Map) null, 0L, 49163, (DefaultConstructorMarker) null));
            i = i2;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
    
        if (r6.b(r0) == r1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(Continuation<? super MyExperienceResponse> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.label = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.authenticationDataProvider.isUserLoggedIn()) {
                    q();
                    return null;
                }
                fl.a aVar = this.myExperienceRepository;
                cVar.label = 1;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (i0 e2) {
            e2.getMessage();
        }
        fl.a aVar2 = this.myExperienceRepository;
        cVar.label = 2;
        Object objA = aVar2.a(cVar);
        return objA == coroutine_suspended ? coroutine_suspended : objA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:22:0x010e  */
    /* JADX WARN: Code duplicated, block: B:25:0x011c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0128  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x010e -> B:23:0x0118). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object o(com.disney.hkdlfulfillment.data.model.MyExperienceResponse r17, com.disney.wdpro.support.dashboard.CardsWriter r18, com.disney.wdpro.support.dashboard.Constraints r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
        /*
            Method dump skipped, instruction units count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gw.a.o(com.disney.hkdlfulfillment.data.model.MyExperienceResponse, com.disney.wdpro.support.dashboard.CardsWriter, com.disney.wdpro.support.dashboard.Constraints, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void p() {
        ExperienceInfo.MobileOrderConfig mobileOrderConfig;
        String pollingDashboard;
        Integer intOrNull;
        f2 f2Var = this.pollingJob;
        if (f2Var == null || !f2Var.isActive()) {
            ExperienceInfo.Config configuration = n().getConfiguration();
            long jIntValue = (configuration == null || (mobileOrderConfig = configuration.getMobileOrderConfig()) == null || (pollingDashboard = mobileOrderConfig.getPollingDashboard()) == null || (intOrNull = StringsKt.toIntOrNull(pollingDashboard)) == null) ? 10000L : ((long) intOrNull.intValue()) * 1000;
            f2 f2Var2 = this.pollingJob;
            if (f2Var2 != null) {
                f2.a.b(f2Var2, (CancellationException) null, 1, (Object) null);
            }
            this.pollingJob = i.d(q0.a(g1.b()), (CoroutineContext) null, (r0) null, new f(jIntValue, null), 3, (Object) null);
        }
    }

    private final void q() {
        f2 f2Var = this.pollingJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.pollingJob = null;
    }

    public /* bridge */ String getMinAppVersion(Constraints constraints) {
        return super.getMinAppVersion(constraints);
    }

    public final j n() {
        j jVar = this.experienceRepository;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("experienceRepository");
        return null;
    }

    public void onRefreshRequested(CardsWriter writer, Constraints newConstraints) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        this.currentWriter = writer;
        this.currentConstraints = newConstraints;
        p();
    }

    public void onStopRefresh() {
        super.onStopRefresh();
        q();
    }
}
