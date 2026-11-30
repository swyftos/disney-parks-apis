package c30;

import android.content.Context;
import androidx.lifecycle.r0;
import androidx.lifecycle.s0;
import androidx.lifecycle.s1;
import au.w;
import au.x;
import au.y;
import bp.l;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.fragments.o;
import com.disney.wdpro.mmdp.common.analytics.MmdpAnalyticsConstants;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import gu.n;
import gu.s;
import iu.e2;
import iu.i1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import qm.j;
import qt.i;
import qt.m;
import w00.o6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 B2\u00020\u0001:\u0001CBs\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u001d\u0010'\u001a\u00020\u001e2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001c0%H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u0011\u00100\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u001e2\u0006\u00103\u001a\u000202H\u0007¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u001eH\u0014¢\u0006\u0004\b6\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00108R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00109R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010:R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010;R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010;R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010<R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010=R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010>R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010?R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010@R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010A¨\u0006D"}, d2 = {"Lc30/c;", "Liu/i1;", "Lqt/m;", "facilityManager", "Ljs/m;", "facilityRepository", "Lcom/squareup/otto/StickyEventBus;", "stickyEventBus", "Lkotlinx/coroutines/l0;", "ioDispatcher", "mainDispatcher", "Lqt/j;", "facilityTypeContainer", "Landroid/content/Context;", "context", "Lbp/l;", "glueTextUtil", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/google/common/base/m;", "Lk20/a;", "flexibleFacilityProvider", "Lau/y;", "finderItemSorter", "Lqm/j;", "analyticsHelper", "<init>", "(Lqt/m;Ljs/m;Lcom/squareup/otto/StickyEventBus;Lkotlinx/coroutines/l0;Lkotlinx/coroutines/l0;Lqt/j;Landroid/content/Context;Lbp/l;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/google/common/base/m;Lau/y;Lqm/j;)V", "Lau/x;", "item", "", "m0", "(Lau/x;)V", "", "count", "n0", "(Ljava/lang/String;)V", "", "finderItems", "l0", "(Ljava/util/List;)V", "", "index", "N", "(Lau/x;I)V", "Lgu/s;", "I", "()Lgu/s;", "J", "()Ljava/lang/String;", "Lws/g;", "event", "onSchedulesUpdate", "(Lws/g;)V", "onCleared", "()V", "Lqt/m;", "Ljs/m;", "Lcom/squareup/otto/StickyEventBus;", "Lkotlinx/coroutines/l0;", "Lqt/j;", "Landroid/content/Context;", "Lbp/l;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lau/y;", "Lqm/j;", "Companion", "b", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFDSFacilityListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FDSFacilityListViewModel.kt\ncom/disney/wdpro/park/viewmodels/FDSFacilityListViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,167:1\n774#2:168\n865#2,2:169\n1563#2:171\n1634#2,3:172\n1803#2,2:175\n1805#2:178\n18#3:177\n*S KotlinDebug\n*F\n+ 1 FDSFacilityListViewModel.kt\ncom/disney/wdpro/park/viewmodels/FDSFacilityListViewModel\n*L\n152#1:168\n152#1:169,2\n153#1:171\n153#1:172,3\n155#1:175,2\n155#1:178\n156#1:177\n*E\n"})
public final class c extends i1 {
    private static final String TAG;
    private final j analyticsHelper;
    private final Context context;
    private final m facilityManager;
    private final js.m facilityRepository;
    private final qt.j facilityTypeContainer;
    private final y finderItemSorter;
    private final l glueTextUtil;
    private final l0 ioDispatcher;
    private final LiveConfigurations liveConfigurations;
    private final l0 mainDispatcher;
    private final StickyEventBus stickyEventBus;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.viewmodels.FDSFacilityListViewModel$2", f = "FDSFacilityListViewModel.kt", i = {MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE}, l = {68, 77}, m = "invokeSuspend", n = {"facilities", "it", "result", "$i$a$-let-FDSFacilityListViewModel$2$1"}, s = {"L$0", "L$2", "L$3", "I$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ com.google.common.base.m<k20.a> $flexibleFacilityProvider;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ c this$0;

        /* JADX INFO: renamed from: c30.c$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.viewmodels.FDSFacilityListViewModel$2$1$1", f = "FDSFacilityListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class C0007a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<x> $result;
            int label;
            final /* synthetic */ c this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0007a(c cVar, List<x> list, Continuation<? super C0007a> continuation) {
                super(2, continuation);
                this.this$0 = cVar;
                this.$result = list;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0007a(this.this$0, this.$result, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                c cVar = this.this$0;
                List<x> list = this.$result;
                Intrinsics.checkNotNull(list);
                cVar.l0(list);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.google.common.base.m<k20.a> mVar, c cVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$flexibleFacilityProvider = mVar;
            this.this$0 = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$flexibleFacilityProvider, this.this$0, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0055 A[Catch: all -> 0x0027, b -> 0x002a, Merged into TryCatch #1 {all -> 0x0027, b -> 0x002a, blocks: (B:7:0x0022, B:32:0x00ad, B:35:0x00fd, B:15:0x0035, B:23:0x004f, B:26:0x0055, B:28:0x0080, B:33:0x00b9, B:18:0x003c, B:20:0x0046), top: B:41:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:28:0x0080 A[Catch: all -> 0x0027, b -> 0x002a, Merged into TryCatch #1 {all -> 0x0027, b -> 0x002a, blocks: (B:7:0x0022, B:32:0x00ad, B:35:0x00fd, B:15:0x0035, B:23:0x004f, B:26:0x0055, B:28:0x0080, B:33:0x00b9, B:18:0x003c, B:20:0x0046), top: B:41:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:31:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:33:0x00b9 A[Catch: all -> 0x0027, b -> 0x002a, Merged into TryCatch #1 {all -> 0x0027, b -> 0x002a, blocks: (B:7:0x0022, B:32:0x00ad, B:35:0x00fd, B:15:0x0035, B:23:0x004f, B:26:0x0055, B:28:0x0080, B:33:0x00b9, B:18:0x003c, B:20:0x0046), top: B:41:0x000c }, TRY_LEAVE] */
        public final Object invokeSuspend(Object obj) {
            List list;
            c cVar;
            List listSort;
            l0 l0Var;
            C0007a c0007a;
            c cVar2;
            List list2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        list2 = (List) this.L$3;
                        cVar2 = (c) this.L$1;
                        ResultKt.throwOnFailure(obj);
                    }
                    cVar2.n0(String.valueOf(list2.size()));
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                k20.a aVar = (k20.a) this.$flexibleFacilityProvider.g();
                if (aVar == null) {
                    list = null;
                    if (list != null) {
                        cVar = this.this$0;
                        y yVar = cVar.finderItemSorter;
                        List listB = cVar.facilityRepository.b(list, false);
                        Intrinsics.checkNotNullExpressionValue(listB, "findWithIdList(...)");
                        listSort = yVar.sort(i.d(listB, cVar.facilityTypeContainer));
                        Intrinsics.checkNotNull(listSort);
                        if (listSort.isEmpty()) {
                            to.b bVarT = cVar.T();
                            l lVar = cVar.glueTextUtil;
                            String string = cVar.context.getString(o6.cb_fds_list_empty_error_title);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            String strC = lVar.c(string);
                            l lVar2 = cVar.glueTextUtil;
                            String string2 = cVar.context.getString(o6.cb_fds_list_empty_error_message);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            bVarT.postValue(new e2(strC, lVar2.c(string2)));
                        } else {
                            cVar.U().postValue(listSort);
                            l0Var = cVar.mainDispatcher;
                            c0007a = new C0007a(cVar, listSort, null);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(list);
                            this.L$1 = cVar;
                            this.L$2 = SpillingKt.nullOutSpilledVariable(list);
                            this.L$3 = listSort;
                            this.I$0 = 0;
                            this.label = 2;
                            if (kotlinx.coroutines.i.g(l0Var, c0007a, this) != coroutine_suspended) {
                                cVar2 = cVar;
                                list2 = listSort;
                                cVar2.n0(String.valueOf(list2.size()));
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
                this.label = 1;
                obj = aVar.a(this);
                if (obj == coroutine_suspended) {
                }
                return coroutine_suspended;
                list = (List) obj;
                if (list != null) {
                    cVar = this.this$0;
                    y yVar2 = cVar.finderItemSorter;
                    List listB2 = cVar.facilityRepository.b(list, false);
                    Intrinsics.checkNotNullExpressionValue(listB2, "findWithIdList(...)");
                    listSort = yVar2.sort(i.d(listB2, cVar.facilityTypeContainer));
                    Intrinsics.checkNotNull(listSort);
                    if (listSort.isEmpty()) {
                        cVar.U().postValue(listSort);
                        l0Var = cVar.mainDispatcher;
                        c0007a = new C0007a(cVar, listSort, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(list);
                        this.L$1 = cVar;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(list);
                        this.L$3 = listSort;
                        this.I$0 = 0;
                        this.label = 2;
                        if (kotlinx.coroutines.i.g(l0Var, c0007a, this) != coroutine_suspended) {
                            cVar2 = cVar;
                            list2 = listSort;
                            cVar2.n0(String.valueOf(list2.size()));
                        }
                        return coroutine_suspended;
                    }
                    to.b bVarT2 = cVar.T();
                    l lVar3 = cVar.glueTextUtil;
                    String string3 = cVar.context.getString(o6.cb_fds_list_empty_error_title);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    String strC2 = lVar3.c(string3);
                    l lVar4 = cVar.glueTextUtil;
                    String string4 = cVar.context.getString(o6.cb_fds_list_empty_error_message);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    bVarT2.postValue(new e2(strC2, lVar4.c(string4)));
                }
            } catch (k20.b e) {
                this.this$0.T().postValue(new e2(e.getErrorTitle(), e.getErrorMessage()));
            } finally {
                this.this$0.W().postValue(Boxing.boxBoolean(false));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: c30.c$c, reason: collision with other inner class name */
    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    static final class C0008c implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        C0008c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    static {
        String simpleName = c.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        TAG = simpleName;
    }

    @Inject
    public c(m mVar, js.m mVar2, StickyEventBus stickyEventBus, @Named("ioDispatcher") l0 l0Var, @Named("mainDispatcher") l0 l0Var2, qt.j jVar, Context context, l lVar, LiveConfigurations liveConfigurations, com.google.common.base.m<k20.a> mVar3, y yVar, j jVar2) {
        Intrinsics.checkNotNullParameter(mVar, "facilityManager");
        Intrinsics.checkNotNullParameter(mVar2, "facilityRepository");
        Intrinsics.checkNotNullParameter(stickyEventBus, "stickyEventBus");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        Intrinsics.checkNotNullParameter(l0Var2, "mainDispatcher");
        Intrinsics.checkNotNullParameter(jVar, "facilityTypeContainer");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(mVar3, "flexibleFacilityProvider");
        Intrinsics.checkNotNullParameter(yVar, "finderItemSorter");
        Intrinsics.checkNotNullParameter(jVar2, "analyticsHelper");
        this.facilityManager = mVar;
        this.facilityRepository = mVar2;
        this.stickyEventBus = stickyEventBus;
        this.ioDispatcher = l0Var;
        this.mainDispatcher = l0Var2;
        this.facilityTypeContainer = jVar;
        this.context = context;
        this.glueTextUtil = lVar;
        this.liveConfigurations = liveConfigurations;
        this.finderItemSorter = yVar;
        this.analyticsHelper = jVar2;
        stickyEventBus.register(this);
        L().addSource(mVar.i(), new C0008c(new Function1() { // from class: c30.b
            public final Object invoke(Object obj) {
                return c.Z(this.a, (ws.i) obj);
            }
        }));
        r0 r0VarV = V();
        String string = context.getString(o6.cb_fds_list_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        r0VarV.setValue(lVar.c(string));
        W().setValue(Boolean.TRUE);
        kotlinx.coroutines.i.d(s1.a(this), l0Var, (kotlinx.coroutines.r0) null, new a(mVar3, this, null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z(c cVar, ws.i iVar) {
        cVar.L().setValue(iVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l0(List<? extends x> finderItems) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : finderItems) {
            if (((x) obj).F1() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((x) it.next()).F1().getType());
        }
        Facility.FacilityDataType[] facilityDataTypeArr = new Facility.FacilityDataType[0];
        for (w.a aVar : CollectionsKt.toSet(arrayList2)) {
            n.a aVar2 = n.Companion;
            Intrinsics.checkNotNull(aVar);
            Facility.FacilityDataType[] facilityDataTypeArrC = aVar2.c(aVar);
            if (facilityDataTypeArrC == null) {
                facilityDataTypeArrC = new Facility.FacilityDataType[0];
            }
            facilityDataTypeArr = (Facility.FacilityDataType[]) ArraysKt.plus(facilityDataTypeArr, facilityDataTypeArrC);
        }
        this.facilityManager.m(TAG, (Facility.FacilityDataType[]) Arrays.copyOf(facilityDataTypeArr, facilityDataTypeArr.length));
    }

    private final void m0(x item) {
        String listAnalyticsSelectionActionName;
        List listSplit$default;
        ExperienceInfo.FDS fDSSection = this.liveConfigurations.getFDSSection();
        if (fDSSection == null || (listAnalyticsSelectionActionName = fDSSection.getListAnalyticsSelectionActionName()) == null) {
            return;
        }
        String listAnalyticsCategory = fDSSection.getListAnalyticsCategory();
        if (listAnalyticsCategory == null) {
            listAnalyticsCategory = "";
        }
        Pair pair = TuplesKt.to(MmdpAnalyticsConstants.KEY_LINK_CATEGORY, listAnalyticsCategory);
        Pair pair2 = TuplesKt.to("page.detailname", item.getName());
        Pair pair3 = TuplesKt.to("location", item.getAncestorLand());
        String id = item.getId();
        String str = (id == null || (listSplit$default = StringsKt.split$default(id, new String[]{";"}, false, 0, 6, (Object) null)) == null) ? null : (String) listSplit$default.get(0);
        this.analyticsHelper.b(listAnalyticsSelectionActionName, MapsKt.mutableMapOf(new Pair[]{pair, pair2, pair3, TuplesKt.to("onesourceid", str != null ? str : ""), TuplesKt.to("entity.type", item.getType().getType()), TuplesKt.to("view.type", "List")}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n0(String count) {
        ExperienceInfo.FDS fDSSection = this.liveConfigurations.getFDSSection();
        this.analyticsHelper.d(fDSSection != null ? fDSSection.getListAnalyticsPageName() : null, o.class.getSimpleName(), MapsKt.hashMapOf(new Pair[]{TuplesKt.to("search.results", count)}));
    }

    public s I() {
        return s.HIDDEN;
    }

    public String J() {
        ExperienceInfo.FDS fDSSection = this.liveConfigurations.getFDSSection();
        if (fDSSection != null) {
            return fDSSection.getListAnalyticsCategory();
        }
        return null;
    }

    public void N(x item, int index) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.N(item, index);
        m0(item);
    }

    protected void onCleared() {
        this.stickyEventBus.unregister(this);
        super/*androidx.lifecycle.r1*/.onCleared();
    }

    @Subscribe
    public final void onSchedulesUpdate(ws.g event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.a(), TAG)) {
            K().setValue(event);
        }
    }
}
