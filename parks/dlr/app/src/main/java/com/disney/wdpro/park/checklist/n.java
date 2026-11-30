package com.disney.wdpro.park.checklist;

import android.content.Context;
import androidx.lifecycle.r0;
import com.disney.wdpro.facility.flex.CtaDTO;
import com.disney.wdpro.facility.flex.DynamicAnalytics;
import com.disney.wdpro.facility.flex.ModuleDTO;
import com.disney.wdpro.park.checklist.dao.ItemRefDto;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.Text;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p30.CompletedItemsDto;
import p30.ExploreGroupDto;
import p30.ExploreListDto;
import p30.ItemDto;
import p30.ItemsDto;
import p30.UiDto;
import q30.ChecklistModel;
import q30.Group;
import q30.Item;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000É\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0006*\u0001_\b\u0007\u0018\u0000 b2\u00020\u0001:\u0001cBM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u001c\u0010\u000e\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000b0\n\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b\u001a\u0010\u0015J\u0018\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001bH\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001bH\u0086@¢\u0006\u0004\b\u001f\u0010\u001eJ#\u0010#\u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\"\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%H\u0002¢\u0006\u0004\b'\u0010(JP\u00102\u001a\u00020\u00162\f\u0010*\u001a\b\u0012\u0004\u0012\u00020&0)2\u0006\u0010!\u001a\u00020 2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0+2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000+H\u0082@¢\u0006\u0004\b2\u00103JJ\u00105\u001a\u00020\u00162\f\u0010*\u001a\b\u0012\u0004\u0012\u00020&0)2\u0006\u0010!\u001a\u00020 2\u0006\u00104\u001a\u00020,2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0+2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000+H\u0082@¢\u0006\u0004\b5\u00106JD\u00108\u001a\u00020\u00162\f\u0010*\u001a\b\u0012\u0004\u0012\u00020&0)2\u0006\u0010!\u001a\u00020 2\u0006\u00104\u001a\u00020,2\u0006\u00107\u001a\u00020.2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000+H\u0082@¢\u0006\u0004\b8\u00109J/\u0010>\u001a\b\u0012\u0004\u0012\u00020=0<2\u0018\u0010;\u001a\u0014\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u0002000:H\u0002¢\u0006\u0004\b>\u0010?J\u001f\u0010B\u001a\u00020\u00132\u0006\u0010A\u001a\u00020@2\u0006\u00107\u001a\u00020.H\u0002¢\u0006\u0004\bB\u0010CJ!\u0010F\u001a\u0004\u0018\u00010E2\u0006\u0010D\u001a\u00020@2\u0006\u00104\u001a\u00020,H\u0002¢\u0006\u0004\bF\u0010GJ\u001b\u0010K\u001a\u0004\u0018\u00010J2\b\u0010I\u001a\u0004\u0018\u00010HH\u0002¢\u0006\u0004\bK\u0010LJ3\u0010N\u001a\b\u0012\u0004\u0012\u00020E0<2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020@0<2\u0006\u00104\u001a\u00020,2\u0006\u00107\u001a\u00020.H\u0002¢\u0006\u0004\bN\u0010OJ/\u0010P\u001a\b\u0012\u0004\u0012\u00020=0<2\u0018\u0010;\u001a\u0014\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u0002000:H\u0002¢\u0006\u0004\bP\u0010?J3\u0010Q\u001a\b\u0012\u0004\u0012\u00020E0<2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020@0<2\u0006\u00104\u001a\u00020,2\u0006\u00107\u001a\u00020.H\u0002¢\u0006\u0004\bQ\u0010OR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010RR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010SR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010TR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010UR*\u0010\u000e\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010VR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010WR\u0016\u0010X\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010[\u001a\u00020Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010]\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010`\u001a\u00020_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010a¨\u0006d"}, d2 = {"Lcom/disney/wdpro/park/checklist/n;", "", "Lkotlinx/coroutines/l0;", "backgroundDispatcher", "Lp30/e;", "repo", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/dash/dash_secure/k;", "dashSecureManager", "Landroidx/lifecycle/r0;", "Lkotlin/Pair;", "Lq30/a;", "Lcom/disney/wdpro/park/checklist/c;", p30.a.DOC_TYPE_VALUE, "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "<init>", "(Lkotlinx/coroutines/l0;Lp30/e;Landroid/content/Context;Lcom/disney/wdpro/dash/dash_secure/k;Landroidx/lifecycle/r0;Lcom/disney/wdpro/commons/utils/a;)V", "", "x", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "G", "()V", "", "F", "", "id", "o", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "C", "Lp30/s;", "uiDto", "error", "B", "(Lp30/s;Lcom/disney/wdpro/park/checklist/c;)V", "Lzm0/i;", "Lp30/c;", "p", "()Lzm0/i;", "Lzm0/j;", "flow", "Lkotlin/Result;", "Lp30/k;", "itemResult", "Lp30/f;", "completedResult", "Lp30/i;", "exploreResult", "w", "(Lzm0/j;Lp30/s;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "itemsDto", "u", "(Lzm0/j;Lp30/s;Lp30/k;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "completedItemsDto", "v", "(Lzm0/j;Lp30/s;Lp30/k;Lp30/f;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Triple;", "triple", "", "Lq30/c;", "t", "(Lkotlin/Triple;)Ljava/util/List;", "Lcom/disney/wdpro/park/checklist/dao/ItemRefDto;", "exploreItemDto", "y", "(Lcom/disney/wdpro/park/checklist/dao/ItemRefDto;Lp30/f;)Z", "itemRef", "Lq30/d;", "r", "(Lcom/disney/wdpro/park/checklist/dao/ItemRefDto;Lp30/k;)Lq30/d;", "Lcom/disney/wdpro/facility/flex/CtaDTO;", "ctasDto", "Lcom/disney/wdpro/support/dashboard/CTA;", "q", "(Lcom/disney/wdpro/facility/flex/CtaDTO;)Lcom/disney/wdpro/support/dashboard/CTA;", "exploreItemRefs", "A", "(Ljava/util/List;Lp30/k;Lp30/f;)Ljava/util/List;", "s", "z", "Lkotlinx/coroutines/l0;", "Lp30/e;", "Landroid/content/Context;", "Lcom/disney/wdpro/dash/dash_secure/k;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/commons/utils/a;", "initDone", "Z", "Lgn0/h;", "databaseAvailable", "Lgn0/h;", "retryCompletedItems", "I", "com/disney/wdpro/park/checklist/n$d", "dashSecureListener", "Lcom/disney/wdpro/park/checklist/n$d;", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChecklistRepositoryMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChecklistRepositoryMapper.kt\ncom/disney/wdpro/park/checklist/ChecklistRepositoryMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,383:1\n1869#2,2:384\n1869#2:386\n1870#2:388\n1869#2,2:389\n1869#2,2:391\n1#3:387\n*S KotlinDebug\n*F\n+ 1 ChecklistRepositoryMapper.kt\ncom/disney/wdpro/park/checklist/ChecklistRepositoryMapper\n*L\n231#1:384,2\n288#1:386\n288#1:388\n305#1:389,2\n322#1:391,2\n*E\n"})
public final class n {
    private static final int MAX_RETRY = 2;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final l0 backgroundDispatcher;

    @NotNull
    private final r0<Pair<ChecklistModel, ChecklistError>> checklist;

    @NotNull
    private final Context context;

    @NotNull
    private d dashSecureListener;

    @NotNull
    private final com.disney.wdpro.dash.dash_secure.k dashSecureManager;

    @NotNull
    private gn0.h databaseAvailable;
    private boolean initDone;

    @NotNull
    private final p30.e repo;
    private int retryCompletedItems;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.checklist.ChecklistRepositoryMapper", f = "ChecklistRepositoryMapper.kt", i = {0}, l = {338}, m = "addCompletedItem", n = {"id"}, s = {"L$0"}, v = 1)
    static final class b extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return n.this.o(null, this);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\f\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002H\n¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lzm0/j;", "Lp30/c;", "Lkotlin/Result;", "Lp30/k;", "itemResult", "Lp30/f;", "completedResult", "Lp30/i;", "exploreResult", "Lp30/s;", "uiResult", "", "<anonymous>", "(Lzm0/j;Lkotlin/Result;Lkotlin/Result;Lkotlin/Result;Lkotlin/Result;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.checklist.ChecklistRepositoryMapper$buildChecklistFlow$1", f = "ChecklistRepositoryMapper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {156}, m = "invokeSuspend", n = {"$this$combineTransform", "itemResult", "completedResult", "exploreResult", "uiResult", "flowResult", "it", "max", "min", "$i$a$-fold-ChecklistRepositoryMapper$buildChecklistFlow$1$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0"}, v = 1)
    static final class c extends SuspendLambda implements Function6<zm0.j<? super p30.c>, Result<? extends ItemsDto>, Result<? extends CompletedItemsDto>, Result<? extends ExploreListDto>, Result<? extends UiDto>, Continuation<? super Unit>, Object> {
        int I$0;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        /* synthetic */ Object L$3;
        /* synthetic */ Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;

        c(Continuation<? super c> continuation) {
            super(6, continuation);
        }

        public final Object a(zm0.j<? super p30.c> jVar, Object obj, Object obj2, Object obj3, Object obj4, Continuation<? super Unit> continuation) {
            c cVar = n.this.new c(continuation);
            cVar.L$0 = jVar;
            cVar.L$1 = obj;
            cVar.L$2 = obj2;
            cVar.L$3 = obj3;
            cVar.L$4 = obj4;
            return cVar.invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            return a((zm0.j) obj, ((Result) obj2).unbox-impl(), ((Result) obj3).unbox-impl(), ((Result) obj4).unbox-impl(), ((Result) obj5).unbox-impl(), (Continuation) obj6);
        }

        public final Object invokeSuspend(Object obj) {
            zm0.j jVar = (zm0.j) this.L$0;
            Object obj2 = this.L$1;
            Object obj3 = this.L$2;
            Object obj4 = this.L$3;
            Object obj5 = this.L$4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = "itemResult: " + Result.toString-impl(obj2) + " completedResult: " + Result.toString-impl(obj3) + " exploreResult: " + Result.toString-impl(obj4) + ")";
                n nVar = n.this;
                Throwable th = Result.exceptionOrNull-impl(obj5);
                if (th == null) {
                    UiDto uiDto = (UiDto) obj5;
                    ModuleDTO header = uiDto.getHeader();
                    String minAppVersion = header != null ? header.getMinAppVersion() : null;
                    ModuleDTO header2 = uiDto.getHeader();
                    String maxAppVersion = header2 != null ? header2.getMaxAppVersion() : null;
                    if (nVar.appVersionUtils.c(minAppVersion, maxAppVersion)) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(jVar);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(obj3);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(obj4);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(obj5);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(str);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(uiDto);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(maxAppVersion);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(minAppVersion);
                        this.I$0 = 0;
                        this.label = 1;
                        if (nVar.w(jVar, uiDto, obj2, obj3, obj4, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        nVar.B(null, new ChecklistError(o.Ui, new com.disney.wdpro.park.dashsecure.b("Bad version: min: " + minAppVersion + ", max: " + maxAppVersion)));
                    }
                } else {
                    nVar.B(null, new ChecklistError(o.Ui, th));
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

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"com/disney/wdpro/park/checklist/n$d", "Lcom/disney/wdpro/dash/dash_secure/j;", "", "onDatabaseAvailable", "()V", "onDatabaseRemoved", "onFailedDatabaseInitialization", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements com.disney.wdpro.dash.dash_secure.j {
        d() {
        }

        public void onDatabaseAvailable() {
            if (n.this.initDone) {
                return;
            }
            n.this.initDone = true;
            n.this.databaseAvailable.release();
        }

        public void onDatabaseRemoved() {
            new com.disney.wdpro.park.dashsecure.a("onDatabaseRemoved");
        }

        public void onFailedDatabaseInitialization() {
            new com.disney.wdpro.park.dashsecure.a("onFailedDatabaseInitialization");
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.checklist.ChecklistRepositoryMapper$init$2", f = "ChecklistRepositoryMapper.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Boolean>, Object> {
        int label;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n.this.new e(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                gn0.h hVar = n.this.databaseAvailable;
                this.label = 1;
                if (hVar.d(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(n.this.dashSecureManager.a(n.this.dashSecureListener));
        }

        public final Object invoke(p0 p0Var, Continuation<? super Boolean> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.checklist.ChecklistRepositoryMapper", f = "ChecklistRepositoryMapper.kt", i = {0}, l = {364}, m = "removeCompletedItem", n = {"id"}, s = {"L$0"}, v = 1)
    static final class f extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return n.this.C(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)I"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.checklist.ChecklistRepositoryMapper$run$2", f = "ChecklistRepositoryMapper.kt", i = {}, l = {122, 127}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super Integer>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lzm0/j;", "Lp30/c;", "", "e", "", "<anonymous>", "(Lzm0/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.checklist.ChecklistRepositoryMapper$run$2$1", f = "ChecklistRepositoryMapper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function3<zm0.j<? super p30.c>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;

            a(Continuation<? super a> continuation) {
                super(3, continuation);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(zm0.j<? super p30.c> jVar, Throwable th, Continuation<? super Unit> continuation) {
                a aVar = new a(continuation);
                aVar.L$0 = th;
                return aVar.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final class b<T> implements zm0.j {
            final /* synthetic */ n this$0;

            b(n nVar) {
                this.this$0 = nVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(p30.c cVar, Continuation<? super Unit> continuation) {
                Triple triple = new Triple(cVar.getItems(), cVar.getCompletedList(), cVar.getExploreList());
                List listT = this.this$0.t(triple);
                List listS = this.this$0.s(triple);
                if (listT.isEmpty() && listS.isEmpty()) {
                    this.this$0.B(cVar.getUi(), new ChecklistError(o.Item, new com.disney.wdpro.park.dashsecure.c("no items in explore or completed list")));
                } else {
                    this.this$0.checklist.postValue(new Pair(new ChecklistModel(cVar.getUi(), listT, listS), (Object) null));
                }
                return Unit.INSTANCE;
            }
        }

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n.this.new g(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
        
            if (r5.collect(r1, r4) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                gn0.h hVar = n.this.databaseAvailable;
                this.label = 1;
                if (hVar.d(this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxInt(gn.e.a("CHECKLIST_DEBUG: end of run()", new Object[0]));
            zm0.i iVarH = zm0.k.h(n.this.p(), new a(null));
            b bVar = new b(n.this);
            this.label = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Integer> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public n(@NotNull l0 l0Var, @NotNull p30.e eVar, @NotNull Context context, @NotNull com.disney.wdpro.dash.dash_secure.k kVar, @NotNull r0<Pair<ChecklistModel, ChecklistError>> r0Var, @NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(l0Var, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(eVar, "repo");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(kVar, "dashSecureManager");
        Intrinsics.checkNotNullParameter(r0Var, p30.a.DOC_TYPE_VALUE);
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        this.backgroundDispatcher = l0Var;
        this.repo = eVar;
        this.context = context;
        this.dashSecureManager = kVar;
        this.checklist = r0Var;
        this.appVersionUtils = aVar;
        this.databaseAvailable = gn0.l.b(1, 0, 2, (Object) null);
        this.dashSecureListener = new d();
    }

    private final List<Item> A(List<ItemRefDto> exploreItemRefs, ItemsDto itemsDto, CompletedItemsDto completedItemsDto) {
        Item itemR;
        ArrayList arrayList = new ArrayList();
        for (ItemRefDto itemRefDto : exploreItemRefs) {
            if (!y(itemRefDto, completedItemsDto) && (itemR = r(itemRefDto, itemsDto)) != null) {
                arrayList.add(itemR);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(UiDto uiDto, ChecklistError error) {
        this.checklist.postValue(new Pair(new ChecklistModel(uiDto, CollectionsKt.emptyList(), CollectionsKt.emptyList()), error));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D(String str, ItemRefDto itemRefDto) {
        Intrinsics.checkNotNullParameter(itemRefDto, "it");
        return Intrinsics.areEqual(itemRefDto.getId(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean E(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zm0.i<p30.c> p() {
        this.retryCompletedItems = 2;
        return zm0.k.p(this.repo.f(), this.repo.a(), this.repo.c(), this.repo.g(), new c(null));
    }

    private final CTA q(CtaDTO ctasDto) {
        return com.disney.wdpro.support.util.k.h(ctasDto, com.disney.wdpro.support.util.k.p(com.disney.wdpro.support.util.k.e(ctasDto != null ? ctasDto.getAnalytics() : null), (String) null, (String) null, 3, (Object) null), (Action) null, 2, (Object) null);
    }

    private final Item r(ItemRefDto itemRef, ItemsDto itemsDto) {
        ItemDto itemDto;
        String id = itemRef.getId();
        if (id == null || (itemDto = itemsDto.a().get(id)) == null) {
            new IllegalStateException(this.repo.d());
            return null;
        }
        Text textS = com.disney.wdpro.support.util.k.s(itemDto.getStatusInfo(), (String) null, 1, (Object) null);
        DynamicAnalytics dynamicAnalyticsE = com.disney.wdpro.support.util.k.e(itemDto.getCheckboxAnalytics());
        Boolean isActive = itemDto.getIsActive();
        Text textS2 = com.disney.wdpro.support.util.k.s(itemDto.getBody(), (String) null, 1, (Object) null);
        CTA ctaQ = q(itemDto.getCta());
        CtaDTO moduleCta = itemDto.getModuleCta();
        CtaDTO moduleCta2 = itemDto.getModuleCta();
        return new Item(id, textS, dynamicAnalyticsE, isActive, textS2, ctaQ, com.disney.wdpro.support.util.k.h(moduleCta, com.disney.wdpro.support.util.k.p(com.disney.wdpro.support.util.k.e(moduleCta2 != null ? moduleCta2.getAnalytics() : null), (String) null, (String) null, 3, (Object) null), (Action) null, 2, (Object) null), com.disney.wdpro.support.util.k.n(itemDto.getMedia(), this.context, 0, 2, (Object) null), com.disney.wdpro.support.util.k.s(itemDto.getSubtitle(), (String) null, 1, (Object) null), com.disney.wdpro.support.util.k.s(itemDto.getTitle(), (String) null, 1, (Object) null), itemDto.getAnalyticsListValue(), itemDto.getEntityType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Group> s(Triple<ItemsDto, CompletedItemsDto, ExploreListDto> triple) {
        ArrayList arrayList = new ArrayList();
        for (ExploreGroupDto exploreGroupDto : ((ExploreListDto) triple.getThird()).a()) {
            List<Item> listZ = z(exploreGroupDto.b(), (ItemsDto) triple.getFirst(), (CompletedItemsDto) triple.getSecond());
            if (!listZ.isEmpty()) {
                arrayList.add(new Group(exploreGroupDto.getId(), exploreGroupDto.getName(), com.disney.wdpro.support.util.k.e(exploreGroupDto.getAnalytics()), listZ));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Group> t(Triple<ItemsDto, CompletedItemsDto, ExploreListDto> triple) {
        ArrayList arrayList = new ArrayList();
        for (ExploreGroupDto exploreGroupDto : ((ExploreListDto) triple.getThird()).a()) {
            List<Item> listA = A(exploreGroupDto.b(), (ItemsDto) triple.getFirst(), (CompletedItemsDto) triple.getSecond());
            if (listA.size() > 0) {
                arrayList.add(new Group(exploreGroupDto.getId(), exploreGroupDto.getName(), com.disney.wdpro.support.util.k.e(exploreGroupDto.getAnalytics()), listA));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
    private final Object u(zm0.j<? super p30.c> jVar, UiDto uiDto, ItemsDto itemsDto, Object obj, Object obj2, Continuation<? super Unit> continuation) {
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th == null) {
            Object objV = v(jVar, uiDto, itemsDto, (CompletedItemsDto) obj, obj2, continuation);
            if (objV == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objV;
            }
        } else if (th instanceof com.disney.wdpro.park.dashsecure.b) {
            int i = this.retryCompletedItems;
            this.retryCompletedItems = i - 1;
            if (i <= 0) {
                B(uiDto, new ChecklistError(o.Completed, th));
            } else if (this.repo.e()) {
                Boxing.boxInt(gn.e.l("CHECKLIST_DEBUG: Already created Checklist document, waiting for success ...", new Object[0]));
            } else {
                this.repo.b();
            }
        } else {
            B(uiDto, new ChecklistError(o.Completed, th));
        }
        return Unit.INSTANCE;
    }

    private final Object v(zm0.j<? super p30.c> jVar, UiDto uiDto, ItemsDto itemsDto, CompletedItemsDto completedItemsDto, Object obj, Continuation<? super Unit> continuation) {
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th == null) {
            Object objEmit = jVar.emit(new p30.c(uiDto, itemsDto, completedItemsDto, (ExploreListDto) obj), continuation);
            if (objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objEmit;
            }
        } else {
            B(uiDto, new ChecklistError(o.Explore, th));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object w(zm0.j<? super p30.c> jVar, UiDto uiDto, Object obj, Object obj2, Object obj3, Continuation<? super Unit> continuation) {
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th == null) {
            Object objU = u(jVar, uiDto, (ItemsDto) obj, obj2, obj3, continuation);
            if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objU;
            }
        } else {
            B(uiDto, new ChecklistError(o.Item, th));
        }
        return Unit.INSTANCE;
    }

    private final boolean y(ItemRefDto exploreItemDto, CompletedItemsDto completedItemsDto) {
        Object next;
        Iterator<T> it = completedItemsDto.a().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(exploreItemDto.getId(), ((ItemRefDto) next).getId()));
        return ((ItemRefDto) next) != null;
    }

    private final List<Item> z(List<ItemRefDto> exploreItemRefs, ItemsDto itemsDto, CompletedItemsDto completedItemsDto) {
        Item itemR;
        ArrayList arrayList = new ArrayList();
        for (ItemRefDto itemRefDto : exploreItemRefs) {
            if (y(itemRefDto, completedItemsDto) && (itemR = r(itemRefDto, itemsDto)) != null) {
                arrayList.add(itemR);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object C(@NotNull final String str, @NotNull Continuation<? super Boolean> continuation) {
        f fVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i = fVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                fVar.label = i - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object objB = fVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = fVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            zm0.i<Result<CompletedItemsDto>> iVarA = this.repo.a();
            fVar.L$0 = str;
            fVar.label = 1;
            objB = zm0.k.B(iVarA, fVar);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) fVar.L$0;
            ResultKt.throwOnFailure(objB);
        }
        Object obj = ((Result) objB).unbox-impl();
        boolean zH = false;
        if (Result.exceptionOrNull-impl(obj) != null) {
            return Boxing.boxBoolean(false);
        }
        CompletedItemsDto completedItemsDto = (CompletedItemsDto) obj;
        List<ItemRefDto> listA = completedItemsDto.a();
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.park.checklist.l
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(n.D(str, (ItemRefDto) obj2));
            }
        };
        if (listA.removeIf(new Predicate() { // from class: com.disney.wdpro.park.checklist.m
            @Override // java.util.function.Predicate
            public final boolean test(Object obj2) {
                return n.E(function1, obj2);
            }
        })) {
            zH = this.repo.h(completedItemsDto);
        } else {
            new IllegalStateException(this.repo.d());
        }
        return Boxing.boxBoolean(zH);
    }

    @Nullable
    public final Object F(@NotNull Continuation<? super Integer> continuation) {
        return kotlinx.coroutines.i.g(this.backgroundDispatcher, new g(null), continuation);
    }

    public final void G() {
        this.dashSecureManager.c(this.dashSecureListener);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object o(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        b bVar;
        Object next;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.label = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objB = bVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            zm0.i<Result<CompletedItemsDto>> iVarA = this.repo.a();
            bVar.L$0 = str;
            bVar.label = 1;
            objB = zm0.k.B(iVarA, bVar);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) bVar.L$0;
            ResultKt.throwOnFailure(objB);
        }
        Object obj = ((Result) objB).unbox-impl();
        boolean zH = false;
        if (Result.exceptionOrNull-impl(obj) != null) {
            return Boxing.boxBoolean(false);
        }
        CompletedItemsDto completedItemsDto = (CompletedItemsDto) obj;
        List<ItemRefDto> listA = completedItemsDto.a();
        ItemRefDto itemRefDto = new ItemRefDto(str, Boxing.boxLong(System.currentTimeMillis()));
        Iterator<T> it = listA.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(itemRefDto.getId(), ((ItemRefDto) next).getId()));
        if (next == null) {
            listA.add(itemRefDto);
            zH = this.repo.h(completedItemsDto);
        } else {
            new IllegalStateException(this.repo.d());
        }
        return Boxing.boxBoolean(zH);
    }

    @Nullable
    public final Object x(@NotNull Continuation<? super Boolean> continuation) {
        return kotlinx.coroutines.i.g(this.backgroundDispatcher, new e(null), continuation);
    }
}
