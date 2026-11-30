package com.disney.wdpro.facilityui.viewmodels;

import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/s2;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/facilityui/manager/i;", "calendarSchedulesFacilityManager", "<init>", "(Lcom/disney/wdpro/facilityui/manager/i;)V", "Ljava/util/Date;", "date", "", "facilityId", "", "t", "(Ljava/util/Date;Ljava/lang/String;)V", "Lcom/disney/wdpro/facilityui/manager/i;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/facilityui/viewmodels/r2;", "_uiState", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "uiState", "Landroidx/lifecycle/m0;", "getUiState", "()Landroidx/lifecycle/m0;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class s2 extends androidx.lifecycle.r1 {

    @NotNull
    private final androidx.lifecycle.r0<r2> _uiState;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.i calendarSchedulesFacilityManager;

    @NotNull
    private final androidx.lifecycle.m0<r2> uiState;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.facilityui.viewmodels.SelectDateAndTimeViewModel$getCalendarSchedules$1", f = "SelectDateAndTimeViewModel.kt", i = {}, l = {27}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Date $date;
        final /* synthetic */ String $facilityId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Date date, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$date = date;
            this.$facilityId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return s2.this.new a(this.$date, this.$facilityId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    com.disney.wdpro.facilityui.manager.i iVar = s2.this.calendarSchedulesFacilityManager;
                    Date date = this.$date;
                    String str = this.$facilityId;
                    this.label = 1;
                    obj = iVar.b(date, str, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                List list = (List) obj;
                if (list.isEmpty()) {
                    s2.this._uiState.setValue(r2.c.INSTANCE);
                } else {
                    s2.this._uiState.setValue(new r2.GetCalendarSchedules(list));
                }
            } catch (Exception unused) {
                s2.this._uiState.setValue(r2.c.INSTANCE);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public s2(@NotNull com.disney.wdpro.facilityui.manager.i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "calendarSchedulesFacilityManager");
        this.calendarSchedulesFacilityManager = iVar;
        androidx.lifecycle.r0<r2> r0Var = new androidx.lifecycle.r0<>(r2.a.INSTANCE);
        this._uiState = r0Var;
        this.uiState = r0Var;
    }

    @NotNull
    public final androidx.lifecycle.m0<r2> getUiState() {
        return this.uiState;
    }

    public final void t(@NotNull Date date, @NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(date, facilityId, null), 3, (Object) null);
    }
}
