package com.disney.wdpro.recommender.ui.park_time;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.recommender.core.extensions.ThrowableExtensionsKt;
import com.disney.wdpro.recommender.domain.park_hopping_hours.usecase.RecommenderParkHoppingHoursDataUseCase;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/ui/park_time/RecommenderParkTimeViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/recommender/domain/park_hopping_hours/usecase/RecommenderParkHoppingHoursDataUseCase;", "parkHoppingHoursDataUseCase", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/recommender/domain/park_hopping_hours/usecase/RecommenderParkHoppingHoursDataUseCase;Lcom/disney/wdpro/analytics/o;)V", "", "selectedDate", "", RecommenderServiceConstants.GUEST_IDS, "", "getParkHoppingHours", "(Ljava/lang/String;Ljava/util/List;)V", "Lcom/disney/wdpro/recommender/domain/park_hopping_hours/usecase/RecommenderParkHoppingHoursDataUseCase;", "Lcom/disney/wdpro/analytics/o;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/recommender/ui/park_time/ParkTimeResult;", "_state", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "getState", "()Landroidx/lifecycle/m0;", "state", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class RecommenderParkTimeViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<ParkTimeResult> _state;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final RecommenderParkHoppingHoursDataUseCase parkHoppingHoursDataUseCase;

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.ui.park_time.RecommenderParkTimeViewModel$getParkHoppingHours$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.park_time.RecommenderParkTimeViewModel$getParkHoppingHours$1", f = "RecommenderParkTimeViewModel.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $guestIds;
        final /* synthetic */ String $selectedDate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, List<String> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$selectedDate = str;
            this.$guestIds = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecommenderParkTimeViewModel.this.new AnonymousClass1(this.$selectedDate, this.$guestIds, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RecommenderParkHoppingHoursDataUseCase recommenderParkHoppingHoursDataUseCase = RecommenderParkTimeViewModel.this.parkHoppingHoursDataUseCase;
                String str = this.$selectedDate;
                List<String> list = this.$guestIds;
                this.label = 1;
                obj2 = recommenderParkHoppingHoursDataUseCase.invoke-0E7RQCE(str, list, this);
                if (obj2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                obj2 = ((Result) obj).unbox-impl();
            }
            RecommenderParkTimeViewModel recommenderParkTimeViewModel = RecommenderParkTimeViewModel.this;
            if (Result.isSuccess-impl(obj2)) {
                recommenderParkTimeViewModel._state.setValue(new ParkTimeResult.Success((List) obj2));
            }
            RecommenderParkTimeViewModel recommenderParkTimeViewModel2 = RecommenderParkTimeViewModel.this;
            Throwable th = Result.exceptionOrNull-impl(obj2);
            if (th != null) {
                recommenderParkTimeViewModel2.crashHelper.recordHandledException(ThrowableExtensionsKt.asException(th));
                recommenderParkTimeViewModel2._state.setValue(ParkTimeResult.Error.INSTANCE);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public RecommenderParkTimeViewModel(@NotNull RecommenderParkHoppingHoursDataUseCase recommenderParkHoppingHoursDataUseCase, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(recommenderParkHoppingHoursDataUseCase, "parkHoppingHoursDataUseCase");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.parkHoppingHoursDataUseCase = recommenderParkHoppingHoursDataUseCase;
        this.crashHelper = oVar;
        this._state = new r0<>();
    }

    public final void getParkHoppingHours(@NotNull String selectedDate, @NotNull List<String> guestIds) {
        Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
        Intrinsics.checkNotNullParameter(guestIds, RecommenderServiceConstants.GUEST_IDS);
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(selectedDate, guestIds, null), 3, (Object) null);
    }

    @NotNull
    public final m0<ParkTimeResult> getState() {
        return this._state;
    }
}
