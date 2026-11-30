package com.disney.wdpro.park.viewmodels;

import android.content.Context;
import androidx.lifecycle.r0;
import androidx.lifecycle.s0;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.fragments.o;
import com.disney.wdpro.facilityui.manager.j;
import com.disney.wdpro.facilityui.manager.n;
import com.disney.wdpro.facilityui.util.s;
import com.disney.wdpro.facilityui.viewmodels.e2;
import com.disney.wdpro.facilityui.viewmodels.i1;
import com.disney.wdpro.park.a7;
import com.disney.wdpro.photopass_plus.abtesting.ExperienceConstants;
import com.google.common.base.p;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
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
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.w;
import ro.x;
import ro.y;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 B2\u00020\u0001:\u0001CBs\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u001d\u0010'\u001a\u00020\u001e2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001c0%H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u0011\u00100\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u001e2\u0006\u00103\u001a\u000202H\u0007¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u001eH\u0014¢\u0006\u0004\b6\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00108R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00109R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010:R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010;R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010;R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010<R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010=R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010>R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010?R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010@R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010A¨\u0006D"}, d2 = {"Lcom/disney/wdpro/park/viewmodels/c;", "Lcom/disney/wdpro/facilityui/viewmodels/i1;", "Lcom/disney/wdpro/facilityui/manager/n;", "facilityManager", "Lyn/l;", "facilityRepository", "Lcom/squareup/otto/StickyEventBus;", "stickyEventBus", "Lkotlinx/coroutines/l0;", "ioDispatcher", "mainDispatcher", "Lcom/disney/wdpro/facilityui/manager/k;", "facilityTypeContainer", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/google/common/base/p;", "Lc40/a;", "flexibleFacilityProvider", "Lro/y;", "finderItemSorter", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/facilityui/manager/n;Lyn/l;Lcom/squareup/otto/StickyEventBus;Lkotlinx/coroutines/l0;Lkotlinx/coroutines/l0;Lcom/disney/wdpro/facilityui/manager/k;Landroid/content/Context;Lcom/disney/wdpro/commons/utils/l;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/google/common/base/p;Lro/y;Lcom/disney/wdpro/analytics/k;)V", "Lro/x;", "item", "", "b0", "(Lro/x;)V", "", "count", "c0", "(Ljava/lang/String;)V", "", "finderItems", "a0", "(Ljava/util/List;)V", "", "index", "A", "(Lro/x;I)V", "Lcom/disney/wdpro/facilityui/util/s;", "v", "()Lcom/disney/wdpro/facilityui/util/s;", "w", "()Ljava/lang/String;", "Lcom/disney/wdpro/facilityui/event/g;", "event", "Z", "(Lcom/disney/wdpro/facilityui/event/g;)V", "onCleared", "()V", "Lcom/disney/wdpro/facilityui/manager/n;", "Lyn/l;", "Lcom/squareup/otto/StickyEventBus;", "Lkotlinx/coroutines/l0;", "Lcom/disney/wdpro/facilityui/manager/k;", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/utils/l;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lro/y;", "Lcom/disney/wdpro/analytics/k;", "Companion", "b", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFDSFacilityListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FDSFacilityListViewModel.kt\ncom/disney/wdpro/park/viewmodels/FDSFacilityListViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,167:1\n774#2:168\n865#2,2:169\n1563#2:171\n1634#2,3:172\n1803#2,2:175\n1805#2:178\n18#3:177\n*S KotlinDebug\n*F\n+ 1 FDSFacilityListViewModel.kt\ncom/disney/wdpro/park/viewmodels/FDSFacilityListViewModel\n*L\n152#1:168\n152#1:169,2\n153#1:171\n153#1:172,3\n155#1:175,2\n155#1:178\n156#1:177\n*E\n"})
public final class c extends i1 {

    @NotNull
    private static final String TAG;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final Context context;

    @NotNull
    private final n facilityManager;

    @NotNull
    private final l facilityRepository;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.k facilityTypeContainer;

    @NotNull
    private final y finderItemSorter;

    @NotNull
    private final com.disney.wdpro.commons.utils.l glueTextUtil;

    @NotNull
    private final l0 ioDispatcher;

    @NotNull
    private final LiveConfigurations liveConfigurations;

    @NotNull
    private final l0 mainDispatcher;

    @NotNull
    private final StickyEventBus stickyEventBus;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.viewmodels.FDSFacilityListViewModel$2", f = "FDSFacilityListViewModel.kt", i = {1, 1, 1, 1}, l = {68, 77}, m = "invokeSuspend", n = {"facilities", "it", "result", "$i$a$-let-FDSFacilityListViewModel$2$1"}, s = {"L$0", "L$2", "L$3", "I$0"}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ p<c40.a> $flexibleFacilityProvider;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ c this$0;

        /* JADX INFO: renamed from: com.disney.wdpro.park.viewmodels.c$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.viewmodels.FDSFacilityListViewModel$2$1$1", f = "FDSFacilityListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0034a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<x> $result;
            int label;
            final /* synthetic */ c this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0034a(c cVar, List<x> list, Continuation<? super C0034a> continuation) {
                super(2, continuation);
                this.this$0 = cVar;
                this.$result = list;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0034a(this.this$0, this.$result, continuation);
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
                cVar.a0(list);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(p<c40.a> pVar, c cVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$flexibleFacilityProvider = pVar;
            this.this$0 = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$flexibleFacilityProvider, this.this$0, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0055 A[Catch: all -> 0x0027, b -> 0x002a, Merged into TryCatch #0 {all -> 0x0027, b -> 0x002a, blocks: (B:7:0x0022, B:32:0x00ad, B:35:0x00fd, B:15:0x0035, B:23:0x004f, B:26:0x0055, B:28:0x0080, B:33:0x00b9, B:18:0x003c, B:20:0x0046), top: B:41:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:28:0x0080 A[Catch: all -> 0x0027, b -> 0x002a, Merged into TryCatch #0 {all -> 0x0027, b -> 0x002a, blocks: (B:7:0x0022, B:32:0x00ad, B:35:0x00fd, B:15:0x0035, B:23:0x004f, B:26:0x0055, B:28:0x0080, B:33:0x00b9, B:18:0x003c, B:20:0x0046), top: B:41:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:31:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:33:0x00b9 A[Catch: all -> 0x0027, b -> 0x002a, Merged into TryCatch #0 {all -> 0x0027, b -> 0x002a, blocks: (B:7:0x0022, B:32:0x00ad, B:35:0x00fd, B:15:0x0035, B:23:0x004f, B:26:0x0055, B:28:0x0080, B:33:0x00b9, B:18:0x003c, B:20:0x0046), top: B:41:0x000c }, TRY_LEAVE] */
        public final Object invokeSuspend(Object obj) {
            List list;
            c cVar;
            List listSort;
            l0 l0Var;
            C0034a c0034a;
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
                    cVar2.c0(String.valueOf(list2.size()));
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                c40.a aVar = (c40.a) this.$flexibleFacilityProvider.h();
                if (aVar == null) {
                    list = null;
                    if (list != null) {
                        cVar = this.this$0;
                        y yVar = cVar.finderItemSorter;
                        List listB = cVar.facilityRepository.b(list, false);
                        Intrinsics.checkNotNullExpressionValue(listB, "findWithIdList(...)");
                        listSort = yVar.sort(j.e(listB, cVar.facilityTypeContainer));
                        Intrinsics.checkNotNull(listSort);
                        if (listSort.isEmpty()) {
                            com.disney.wdpro.commons.livedata.b bVarG = cVar.G();
                            com.disney.wdpro.commons.utils.l lVar = cVar.glueTextUtil;
                            String string = cVar.context.getString(a7.cb_fds_list_empty_error_title);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            String strC = lVar.c(string);
                            com.disney.wdpro.commons.utils.l lVar2 = cVar.glueTextUtil;
                            String string2 = cVar.context.getString(a7.cb_fds_list_empty_error_message);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            bVarG.postValue(new e2(strC, lVar2.c(string2)));
                        } else {
                            cVar.H().postValue(listSort);
                            l0Var = cVar.mainDispatcher;
                            c0034a = new C0034a(cVar, listSort, null);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(list);
                            this.L$1 = cVar;
                            this.L$2 = SpillingKt.nullOutSpilledVariable(list);
                            this.L$3 = listSort;
                            this.I$0 = 0;
                            this.label = 2;
                            if (i.g(l0Var, c0034a, this) != coroutine_suspended) {
                                cVar2 = cVar;
                                list2 = listSort;
                                cVar2.c0(String.valueOf(list2.size()));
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
                    listSort = yVar2.sort(j.e(listB2, cVar.facilityTypeContainer));
                    Intrinsics.checkNotNull(listSort);
                    if (listSort.isEmpty()) {
                        cVar.H().postValue(listSort);
                        l0Var = cVar.mainDispatcher;
                        c0034a = new C0034a(cVar, listSort, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(list);
                        this.L$1 = cVar;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(list);
                        this.L$3 = listSort;
                        this.I$0 = 0;
                        this.label = 2;
                        if (i.g(l0Var, c0034a, this) != coroutine_suspended) {
                            cVar2 = cVar;
                            list2 = listSort;
                            cVar2.c0(String.valueOf(list2.size()));
                        }
                        return coroutine_suspended;
                    }
                    com.disney.wdpro.commons.livedata.b bVarG2 = cVar.G();
                    com.disney.wdpro.commons.utils.l lVar3 = cVar.glueTextUtil;
                    String string3 = cVar.context.getString(a7.cb_fds_list_empty_error_title);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    String strC2 = lVar3.c(string3);
                    com.disney.wdpro.commons.utils.l lVar4 = cVar.glueTextUtil;
                    String string4 = cVar.context.getString(a7.cb_fds_list_empty_error_message);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    bVarG2.postValue(new e2(strC2, lVar4.c(string4)));
                }
            } catch (c40.b e) {
                this.this$0.G().postValue(new e2(e.getErrorTitle(), e.getErrorMessage()));
            } finally {
                this.this$0.J().postValue(Boxing.boxBoolean(false));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.viewmodels.c$c, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class C0035c implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        C0035c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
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
    public c(@NotNull n nVar, @NotNull l lVar, @NotNull StickyEventBus stickyEventBus, @Named("ioDispatcher") @NotNull l0 l0Var, @Named("mainDispatcher") @NotNull l0 l0Var2, @NotNull com.disney.wdpro.facilityui.manager.k kVar, @NotNull Context context, @NotNull com.disney.wdpro.commons.utils.l lVar2, @NotNull LiveConfigurations liveConfigurations, @NotNull p<c40.a> pVar, @NotNull y yVar, @NotNull k kVar2) {
        Intrinsics.checkNotNullParameter(nVar, "facilityManager");
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(stickyEventBus, "stickyEventBus");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        Intrinsics.checkNotNullParameter(l0Var2, "mainDispatcher");
        Intrinsics.checkNotNullParameter(kVar, "facilityTypeContainer");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lVar2, "glueTextUtil");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(pVar, "flexibleFacilityProvider");
        Intrinsics.checkNotNullParameter(yVar, "finderItemSorter");
        Intrinsics.checkNotNullParameter(kVar2, "analyticsHelper");
        this.facilityManager = nVar;
        this.facilityRepository = lVar;
        this.stickyEventBus = stickyEventBus;
        this.ioDispatcher = l0Var;
        this.mainDispatcher = l0Var2;
        this.facilityTypeContainer = kVar;
        this.context = context;
        this.glueTextUtil = lVar2;
        this.liveConfigurations = liveConfigurations;
        this.finderItemSorter = yVar;
        this.analyticsHelper = kVar2;
        stickyEventBus.register(this);
        y().addSource(nVar.i(), new C0035c(new Function1() { // from class: com.disney.wdpro.park.viewmodels.b
            public final Object invoke(Object obj) {
                return c.M(this.a, (com.disney.wdpro.facilityui.event.i) obj);
            }
        }));
        r0 r0VarI = I();
        String string = context.getString(a7.cb_fds_list_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        r0VarI.setValue(lVar2.c(string));
        J().setValue(Boolean.TRUE);
        i.d(s1.a(this), l0Var, (kotlinx.coroutines.r0) null, new a(pVar, this, null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M(c cVar, com.disney.wdpro.facilityui.event.i iVar) {
        cVar.y().setValue(iVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a0(List<? extends x> finderItems) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : finderItems) {
            if (((x) obj).v1() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((x) it.next()).v1().getType());
        }
        Facility.FacilityDataType[] facilityDataTypeArr = new Facility.FacilityDataType[0];
        for (w.a aVar : CollectionsKt.toSet(arrayList2)) {
            com.disney.wdpro.facilityui.util.n.a aVar2 = com.disney.wdpro.facilityui.util.n.Companion;
            Intrinsics.checkNotNull(aVar);
            Facility.FacilityDataType[] facilityDataTypeArrC = aVar2.c(aVar);
            if (facilityDataTypeArrC == null) {
                facilityDataTypeArrC = new Facility.FacilityDataType[0];
            }
            facilityDataTypeArr = (Facility.FacilityDataType[]) ArraysKt.plus(facilityDataTypeArr, facilityDataTypeArrC);
        }
        this.facilityManager.m(TAG, (Facility.FacilityDataType[]) Arrays.copyOf(facilityDataTypeArr, facilityDataTypeArr.length));
    }

    private final void b0(x item) {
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
        Pair pair = TuplesKt.to("link.category", listAnalyticsCategory);
        Pair pair2 = TuplesKt.to(com.disney.wdpro.park.analytics.a.PAGE_DETAILNAME, item.getName());
        Pair pair3 = TuplesKt.to("location", item.getAncestorLand());
        String id = item.getId();
        String str = (id == null || (listSplit$default = StringsKt.split$default(id, new String[]{ExperienceConstants.CONTENT_SEPARATOR}, false, 0, 6, (Object) null)) == null) ? null : (String) listSplit$default.get(0);
        this.analyticsHelper.b(listAnalyticsSelectionActionName, MapsKt.mutableMapOf(new Pair[]{pair, pair2, pair3, TuplesKt.to(com.disney.wdpro.park.analytics.a.ONE_SOURCE_ID, str != null ? str : ""), TuplesKt.to(com.disney.wdpro.park.analytics.a.ENTITY_TYPE, item.getType().getType()), TuplesKt.to(com.disney.wdpro.park.analytics.a.VIEW_TYPE, "List")}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c0(String count) {
        ExperienceInfo.FDS fDSSection = this.liveConfigurations.getFDSSection();
        this.analyticsHelper.d(fDSSection != null ? fDSSection.getListAnalyticsPageName() : null, o.class.getSimpleName(), MapsKt.hashMapOf(new Pair[]{TuplesKt.to("search.results", count)}));
    }

    public void A(@NotNull x item, int index) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.A(item, index);
        b0(item);
    }

    @Subscribe
    public final void Z(@NotNull com.disney.wdpro.facilityui.event.g event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.a(), TAG)) {
            x().setValue(event);
        }
    }

    protected void onCleared() {
        this.stickyEventBus.unregister(this);
        super/*androidx.lifecycle.r1*/.onCleared();
    }

    @NotNull
    public s v() {
        return s.HIDDEN;
    }

    @Nullable
    public String w() {
        ExperienceInfo.FDS fDSSection = this.liveConfigurations.getFDSSection();
        if (fDSSection != null) {
            return fDSSection.getListAnalyticsCategory();
        }
        return null;
    }
}
