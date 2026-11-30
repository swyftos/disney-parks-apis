package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.facility.model.Schedule;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/facilityui/manager/i;", "", "Loo/e0;", "schedulesRepository", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Loo/e0;Lkotlinx/coroutines/l0;)V", "Ljava/util/Date;", "date", "", "facilityId", "", "Lcom/disney/wdpro/facility/model/Schedule;", "b", "(Ljava/util/Date;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Loo/e0;", "Lkotlinx/coroutines/l0;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i {

    @NotNull
    private final kotlinx.coroutines.l0 ioDispatcher;

    @NotNull
    private final oo.e0 schedulesRepository;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "", "Lcom/disney/wdpro/facility/model/Schedule;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.facilityui.manager.CalendarSchedulesFacilityManager$lookupSchedulesForFacilityByDate$2", f = "CalendarSchedulesFacilityManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super List<? extends Schedule>>, Object> {
        final /* synthetic */ Date $date;
        final /* synthetic */ String $facilityId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Date date, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$facilityId = str;
            this.$date = date;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Comparable d(Schedule schedule) {
            return Long.valueOf(schedule.getStartDate());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Comparable e(Schedule schedule) {
            return Long.valueOf(schedule.getStartDate());
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return i.this.new a(this.$facilityId, this.$date, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<Schedule> listH = i.this.schedulesRepository.h(this.$facilityId, this.$date);
            Intrinsics.checkNotNullExpressionValue(listH, "findCalendarSchedulesByFacilityIdAndDate(...)");
            return CollectionsKt.sortedWith(listH, ComparisonsKt.compareBy(new Function1[]{new Function1() { // from class: com.disney.wdpro.facilityui.manager.g
                public final Object invoke(Object obj2) {
                    return i.a.d((Schedule) obj2);
                }
            }, new Function1() { // from class: com.disney.wdpro.facilityui.manager.h
                public final Object invoke(Object obj2) {
                    return i.a.e((Schedule) obj2);
                }
            }}));
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super List<Schedule>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public i(@NotNull oo.e0 e0Var, @NotNull kotlinx.coroutines.l0 l0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "schedulesRepository");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        this.schedulesRepository = e0Var;
        this.ioDispatcher = l0Var;
    }

    @Nullable
    public final Object b(@NotNull Date date, @NotNull String str, @NotNull Continuation<? super List<Schedule>> continuation) {
        return kotlinx.coroutines.i.g(this.ioDispatcher, new a(str, date, null), continuation);
    }
}
