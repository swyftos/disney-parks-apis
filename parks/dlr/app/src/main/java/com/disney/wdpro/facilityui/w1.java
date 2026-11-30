package com.disney.wdpro.facilityui;

import com.disney.wdpro.facility.model.FacilityWaitTimeForecast;
import com.disney.wdpro.facility.model.ForecastedWaitTime;
import com.google.android.exoplayer2.audio.AacUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/facilityui/w1;", "Lcom/disney/wdpro/facilityui/fragments/detail/n$e;", "Lyn/q;", "repository", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lkotlinx/coroutines/p0;", "coroutineScope", "<init>", "(Lyn/q;Lcom/disney/wdpro/commons/utils/a;Lkotlinx/coroutines/p0;)V", "", "Lo70/a;", "data", "Lcom/disney/wdpro/facilityui/fragments/detail/n$d;", "callback", "", "h", "(Ljava/util/List;Lcom/disney/wdpro/facilityui/fragments/detail/n$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/facility/model/FacilityWaitTimeForecast;", "model", "g", "(Lcom/disney/wdpro/facility/model/FacilityWaitTimeForecast;)Lo70/a;", "", "facilityId", "a", "(Ljava/lang/String;Lcom/disney/wdpro/facilityui/fragments/detail/n$d;)V", "f", "()Ljava/util/List;", "Lyn/q;", "Lcom/disney/wdpro/commons/utils/a;", "Lkotlinx/coroutines/p0;", "cache", "Ljava/util/List;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class w1 implements com.disney.wdpro.facilityui.fragments.detail.n.e {

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @Nullable
    private List<o70.a> cache;

    @NotNull
    private final kotlinx.coroutines.p0 coroutineScope;

    @NotNull
    private final yn.q repository;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.facilityui.ForecastedWaitTimeDataProviderImpl$getForecastedWaitTimeData$1", f = "ForecastedWaitTimeDataProviderImpl.kt", i = {0, 0, 1, 1}, l = {AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE, 44}, m = "invokeSuspend", n = {"forecastedWaitTime", "versionCheck", "forecastedWaitTime", "versionCheck"}, s = {"L$0", "Z$0", "L$0", "Z$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nForecastedWaitTimeDataProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ForecastedWaitTimeDataProviderImpl.kt\ncom/disney/wdpro/facilityui/ForecastedWaitTimeDataProviderImpl$getForecastedWaitTimeData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,75:1\n1586#2:76\n1661#2,3:77\n*S KotlinDebug\n*F\n+ 1 ForecastedWaitTimeDataProviderImpl.kt\ncom/disney/wdpro/facilityui/ForecastedWaitTimeDataProviderImpl$getForecastedWaitTimeData$1\n*L\n42#1:76\n42#1:77,3\n*E\n"})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ com.disney.wdpro.facilityui.fragments.detail.n.d $callback;
        final /* synthetic */ String $facilityId;
        Object L$0;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, com.disney.wdpro.facilityui.fragments.detail.n.d dVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$facilityId = str;
            this.$callback = dVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return w1.this.new a(this.$facilityId, this.$callback, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x008d, code lost:
        
            if (r2.h(r4, r5, r8) == r0) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00a2, code lost:
        
            if (r3.h(null, r5, r8) == r0) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00a4, code lost:
        
            return r0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            List forecasts;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ForecastedWaitTime forecastedWaitTimeA = w1.this.repository.a(this.$facilityId);
                List list = null;
                boolean zB = w1.this.appVersionUtils.b(forecastedWaitTimeA != null ? forecastedWaitTimeA.getMinAppVersion() : null, false);
                if (zB) {
                    w1 w1Var = w1.this;
                    if (forecastedWaitTimeA != null && (forecasts = forecastedWaitTimeA.getForecasts()) != null) {
                        List<FacilityWaitTimeForecast> list2 = forecasts;
                        w1 w1Var2 = w1.this;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        for (FacilityWaitTimeForecast facilityWaitTimeForecast : list2) {
                            Intrinsics.checkNotNull(facilityWaitTimeForecast);
                            arrayList.add(w1Var2.g(facilityWaitTimeForecast));
                        }
                        list = CollectionsKt.toList(arrayList);
                    }
                    com.disney.wdpro.facilityui.fragments.detail.n.d dVar = this.$callback;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(forecastedWaitTimeA);
                    this.Z$0 = zB;
                    this.label = 1;
                } else {
                    w1 w1Var3 = w1.this;
                    com.disney.wdpro.facilityui.fragments.detail.n.d dVar2 = this.$callback;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(forecastedWaitTimeA);
                    this.Z$0 = zB;
                    this.label = 2;
                }
            } else {
                if (i != 1 && i != 2) {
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.facilityui.ForecastedWaitTimeDataProviderImpl$postData$2", f = "ForecastedWaitTimeDataProviderImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ com.disney.wdpro.facilityui.fragments.detail.n.d $callback;
        int label;
        final /* synthetic */ w1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.disney.wdpro.facilityui.fragments.detail.n.d dVar, w1 w1Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$callback = dVar;
            this.this$0 = w1Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$callback, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$callback.a(this.this$0.f());
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public w1(@NotNull yn.q qVar, @NotNull com.disney.wdpro.commons.utils.a aVar) {
        this(qVar, aVar, null, 4, null);
        Intrinsics.checkNotNullParameter(qVar, "repository");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final o70.a g(FacilityWaitTimeForecast model) {
        int percentage = model.getPercentage();
        int forecastedWaitMinutes = model.getForecastedWaitMinutes();
        String timeDisplayValue12h = model.getTimeDisplayValue12h();
        Intrinsics.checkNotNullExpressionValue(timeDisplayValue12h, "getTimeDisplayValue12h(...)");
        String timeDisplayValue24h = model.getTimeDisplayValue24h();
        Intrinsics.checkNotNullExpressionValue(timeDisplayValue24h, "getTimeDisplayValue24h(...)");
        return new o70.a(forecastedWaitMinutes, percentage, timeDisplayValue12h, timeDisplayValue24h, model.getTimestamp(), model.isTimeExpired(System.currentTimeMillis()) ? o70.b.TIME_EXPIRED : o70.b.TIME_REMAINING, model.getAccessibility12h(), model.getAccessibility24h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object h(List<o70.a> list, com.disney.wdpro.facilityui.fragments.detail.n.d dVar, Continuation<? super Unit> continuation) {
        this.cache = list;
        Object objG = kotlinx.coroutines.i.g(kotlinx.coroutines.g1.c(), new b(dVar, this, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.n.e
    public void a(@Nullable String facilityId, @NotNull com.disney.wdpro.facilityui.fragments.detail.n.d callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (facilityId != null) {
            kotlinx.coroutines.i.d(this.coroutineScope, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(facilityId, callback, null), 3, (Object) null);
        } else {
            this.cache = null;
            callback.a(null);
        }
    }

    @Nullable
    public List<o70.a> f() {
        return this.cache;
    }

    @JvmOverloads
    public w1(@NotNull yn.q qVar, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull kotlinx.coroutines.p0 p0Var) {
        Intrinsics.checkNotNullParameter(qVar, "repository");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(p0Var, "coroutineScope");
        this.repository = qVar;
        this.appVersionUtils = aVar;
        this.coroutineScope = p0Var;
    }

    public /* synthetic */ w1(yn.q qVar, com.disney.wdpro.commons.utils.a aVar, kotlinx.coroutines.p0 p0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(qVar, aVar, (i & 4) != 0 ? kotlinx.coroutines.q0.a(kotlinx.coroutines.g1.b()) : p0Var);
    }
}
