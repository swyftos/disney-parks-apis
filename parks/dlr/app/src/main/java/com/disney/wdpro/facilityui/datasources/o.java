package com.disney.wdpro.facilityui.datasources;

import android.content.Context;
import androidx.lifecycle.m0;
import androidx.lifecycle.q1;
import androidx.lifecycle.r0;
import androidx.lifecycle.s0;
import co.CategoryItem;
import co.FinderData;
import co.MapConfiguration;
import co.MapDataResult;
import co.MapListData;
import co.MapPinCTA;
import co.MapPinModel;
import com.disney.wdpro.facility.model.CategoryListItem;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.extended_categories.ExtendedCategory;
import com.disney.wdpro.facilityui.h2;
import com.disney.wdpro.facilityui.m2;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import com.disney.wdpro.facilityui.n2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import javax.inject.Named;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0001\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u0019H\u0002¢\u0006\u0004\b\"\u0010#J'\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00170\u00192\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&H$¢\u0006\u0004\b(\u0010)J)\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b*\u0010)J\u0017\u0010,\u001a\u00020+2\u0006\u0010\u0018\u001a\u00020\u0017H$¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020.2\u0006\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b/\u00100J\u001d\u00104\u001a\b\u0012\u0004\u0012\u0002030\u00192\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00106R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00107R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00108R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00109R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010:R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010;R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010<R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010=R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010>R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010>R!\u0010D\u001a\b\u0012\u0004\u0012\u00020?0\u00198DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lcom/disney/wdpro/facilityui/datasources/o;", "Lcom/disney/wdpro/facilityui/datasources/z;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/facilityui/datasources/fetchers/n;", "waitTimesFetcher", "Lcom/disney/wdpro/facilityui/datasources/fetchers/l;", "schedulesFetcher", "Lcom/disney/wdpro/facilityui/datasources/mappers/f;", "finderListItemMapper", "Lcom/disney/wdpro/facilityui/datasources/mappers/i;", "finderMapPinMapper", "Lcom/disney/wdpro/facilityui/datasources/mappers/c;", "characterMapper", "", "waitTimesSortOrderRegex", "Lcom/disney/wdpro/facilityui/maps/provider/m;", "travelTimeProvider", "Lkotlinx/coroutines/l0;", "backgroundDispatcher", "mainDispatcher", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/facilityui/datasources/fetchers/n;Lcom/disney/wdpro/facilityui/datasources/fetchers/l;Lcom/disney/wdpro/facilityui/datasources/mappers/f;Lcom/disney/wdpro/facilityui/datasources/mappers/i;Lcom/disney/wdpro/facilityui/datasources/mappers/c;Ljava/lang/String;Lcom/disney/wdpro/facilityui/maps/provider/m;Lkotlinx/coroutines/l0;Lkotlinx/coroutines/l0;)V", "Lco/c;", "finderData", "Landroidx/lifecycle/m0;", "Lco/i;", "n", "(Lco/c;)Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "categoryListItem", "Lcom/disney/wdpro/facilityui/event/g;", "schedules", "Lro/d0;", "v", "(Lcom/disney/wdpro/facility/model/CategoryListItem;Landroidx/lifecycle/m0;)Landroidx/lifecycle/m0;", "Lco/b;", "categoryItem", "Lro/q;", com.disney.wdpro.facilityui.maps.d.FACILITY_FILTER, "t", "(Lco/b;Lro/q;)Landroidx/lifecycle/m0;", "fetchData", "Lco/h;", "l", "(Lco/c;)Lco/h;", "Lco/j;", "m", "(Lco/c;)Lco/j;", "Lco/o;", "mapPinModel", "Lcom/disney/wdpro/facilityui/datasources/d0;", "updateTravelTimeInfo", "(Lco/o;)Landroidx/lifecycle/m0;", "Landroid/content/Context;", "Lcom/disney/wdpro/facilityui/datasources/fetchers/n;", "Lcom/disney/wdpro/facilityui/datasources/fetchers/l;", "Lcom/disney/wdpro/facilityui/datasources/mappers/f;", "Lcom/disney/wdpro/facilityui/datasources/mappers/i;", "Lcom/disney/wdpro/facilityui/datasources/mappers/c;", "Ljava/lang/String;", "Lcom/disney/wdpro/facilityui/maps/provider/m;", "Lkotlinx/coroutines/l0;", "Lcom/disney/wdpro/facilityui/event/i;", "waitTimes$delegate", "Lkotlin/Lazy;", "u", "()Landroidx/lifecycle/m0;", "waitTimes", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFacilityDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityDataSource.kt\ncom/disney/wdpro/facilityui/datasources/FacilityDataSource\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,232:1\n37#2,2:233\n1586#3:235\n1661#3,3:236\n777#3:239\n873#3,2:240\n1586#3:242\n1661#3,3:243\n1080#3:246\n*S KotlinDebug\n*F\n+ 1 FacilityDataSource.kt\ncom/disney/wdpro/facilityui/datasources/FacilityDataSource\n*L\n83#1:233,2\n184#1:235\n184#1:236,3\n102#1:239\n102#1:240,2\n128#1:242\n128#1:243,3\n141#1:246\n*E\n"})
public abstract class o implements z {

    @NotNull
    private final l0 backgroundDispatcher;

    @NotNull
    private final com.disney.wdpro.facilityui.datasources.mappers.c characterMapper;

    @NotNull
    private final Context context;

    @NotNull
    private final com.disney.wdpro.facilityui.datasources.mappers.f finderListItemMapper;

    @NotNull
    private final com.disney.wdpro.facilityui.datasources.mappers.i finderMapPinMapper;

    @NotNull
    private final l0 mainDispatcher;

    @NotNull
    private final com.disney.wdpro.facilityui.datasources.fetchers.l schedulesFetcher;

    @NotNull
    private final com.disney.wdpro.facilityui.maps.provider.m travelTimeProvider;

    /* JADX INFO: renamed from: waitTimes$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy waitTimes;

    @NotNull
    private final com.disney.wdpro.facilityui.datasources.fetchers.n waitTimesFetcher;

    @NotNull
    private final String waitTimesSortOrderRegex;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 FacilityDataSource.kt\ncom/disney/wdpro/facilityui/datasources/FacilityDataSource\n*L\n1#1,328:1\n142#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((MapPinModel) t2).getPinType().ordinal()), Integer.valueOf(((MapPinModel) t).getPinType().ordinal()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class b implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        b(Function1 function1) {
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.facilityui.datasources.FacilityDataSource$updateTravelTimeInfo$1", f = "FacilityDataSource.kt", i = {1, 1, 1, 1, 1, 2}, l = {203, 214, 220}, m = "invokeSuspend", n = {"walkTime", "$this$invokeSuspend_u24lambda_u240", "label", "$i$a$-apply-FacilityDataSource$updateTravelTimeInfo$1$1", "icon", "walkTime"}, s = {"L$0", "L$2", "L$3", "I$0", "I$1", "L$0"}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapPinModel $mapPinModel;
        final /* synthetic */ r0<d0> $response;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.facilityui.datasources.FacilityDataSource$updateTravelTimeInfo$1$1$1", f = "FacilityDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ r0<d0> $response;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(r0<d0> r0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$response = r0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$response, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$response.setValue(d0.FETCHED);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.facilityui.datasources.FacilityDataSource$updateTravelTimeInfo$1$2", f = "FacilityDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ r0<d0> $response;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(r0<d0> r0Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.$response = r0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.$response, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$response.setValue(d0.FETCHED);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(MapPinModel mapPinModel, r0<d0> r0Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$mapPinModel = mapPinModel;
            this.$response = r0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return o.this.new c(this.$mapPinModel, this.$response, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x00e2, code lost:
        
            if (kotlinx.coroutines.i.g(r3, r9, r21) == r6) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00fe, code lost:
        
            if (kotlinx.coroutines.i.g(r2, r3, r21) == r6) goto L31;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objA;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.facilityui.maps.provider.m mVar = o.this.travelTimeProvider;
                double latitude = this.$mapPinModel.getLatitude();
                double longitude = this.$mapPinModel.getLongitude();
                this.label = 1;
                objA = mVar.a(latitude, longitude, this);
                if (objA != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i == 2) {
                } else if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                objA = obj;
            }
            return Unit.INSTANCE;
            Long l = (Long) objA;
            if (l != null) {
                co.k mapPinItemBubble = this.$mapPinModel.getMapPinItemBubble();
                if (mapPinItemBubble != null) {
                    o oVar = o.this;
                    r0<d0> r0Var = this.$response;
                    if (mapPinItemBubble.getPrimaryCta() != null) {
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        String quantityString = oVar.context.getResources().getQuantityString(m2.n_mins, (int) l.longValue());
                        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                        String str = String.format(quantityString, Arrays.copyOf(new Object[]{l}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        int i2 = h2.ic_walking_blue;
                        MapPinCTA primaryCta = mapPinItemBubble.getPrimaryCta();
                        mapPinItemBubble.c(primaryCta != null ? MapPinCTA.b(primaryCta, str, Boxing.boxInt(i2), null, null, null, null, null, null, 252, null) : null);
                        l0 l0Var = oVar.mainDispatcher;
                        a aVar = new a(r0Var, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(l);
                        this.L$1 = mapPinItemBubble;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(mapPinItemBubble);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(str);
                        this.I$0 = 0;
                        this.I$1 = i2;
                        this.label = 2;
                    }
                }
                return Unit.INSTANCE;
            }
            l0 l0Var2 = o.this.mainDispatcher;
            b bVar = new b(this.$response, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(l);
            this.label = 3;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public o(@NotNull Context context, @NotNull com.disney.wdpro.facilityui.datasources.fetchers.n nVar, @NotNull com.disney.wdpro.facilityui.datasources.fetchers.l lVar, @NotNull com.disney.wdpro.facilityui.datasources.mappers.f fVar, @NotNull com.disney.wdpro.facilityui.datasources.mappers.i iVar, @NotNull com.disney.wdpro.facilityui.datasources.mappers.c cVar, @Named("WaitTimesSortingRegex") @NotNull String str, @NotNull com.disney.wdpro.facilityui.maps.provider.m mVar, @Named("ioDispatcher") @NotNull l0 l0Var, @Named("mainDispatcher") @NotNull l0 l0Var2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nVar, "waitTimesFetcher");
        Intrinsics.checkNotNullParameter(lVar, "schedulesFetcher");
        Intrinsics.checkNotNullParameter(fVar, "finderListItemMapper");
        Intrinsics.checkNotNullParameter(iVar, "finderMapPinMapper");
        Intrinsics.checkNotNullParameter(cVar, "characterMapper");
        Intrinsics.checkNotNullParameter(str, "waitTimesSortOrderRegex");
        Intrinsics.checkNotNullParameter(mVar, "travelTimeProvider");
        Intrinsics.checkNotNullParameter(l0Var, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(l0Var2, "mainDispatcher");
        this.context = context;
        this.waitTimesFetcher = nVar;
        this.schedulesFetcher = lVar;
        this.finderListItemMapper = fVar;
        this.finderMapPinMapper = iVar;
        this.characterMapper = cVar;
        this.waitTimesSortOrderRegex = str;
        this.travelTimeProvider = mVar;
        this.backgroundDispatcher = l0Var;
        this.mainDispatcher = l0Var2;
        this.waitTimes = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.facilityui.datasources.g
            public final Object invoke() {
                return o.y(this.a);
            }
        });
    }

    private final m0<MapDataResult> n(final FinderData finderData) {
        m0<com.disney.wdpro.facilityui.event.g> m0VarE;
        if (finderData.h() != null) {
            com.disney.wdpro.facilityui.datasources.fetchers.l lVar = this.schedulesFetcher;
            List<Facility.FacilityDataType> listH = finderData.h();
            Intrinsics.checkNotNull(listH);
            Facility.FacilityDataType[] facilityDataTypeArr = (Facility.FacilityDataType[]) listH.toArray(new Facility.FacilityDataType[0]);
            m0VarE = lVar.e((Facility.FacilityDataType[]) Arrays.copyOf(facilityDataTypeArr, facilityDataTypeArr.length));
        } else {
            m0VarE = null;
        }
        finderData.o((com.disney.wdpro.facilityui.event.i) u().getValue());
        finderData.n(m0VarE != null ? (com.disney.wdpro.facilityui.event.g) m0VarE.getValue() : null);
        final androidx.lifecycle.p0 p0Var = new androidx.lifecycle.p0();
        p0Var.setValue(finderData);
        if (finderData.getCategoryListItem() != null && m0VarE != null) {
            CategoryListItem categoryListItem = finderData.getCategoryListItem();
            Intrinsics.checkNotNull(categoryListItem);
            p0Var.addSource(v(categoryListItem, m0VarE), new b(new Function1() { // from class: com.disney.wdpro.facilityui.datasources.i
                public final Object invoke(Object obj) {
                    return o.o(finderData, p0Var, (ro.d0) obj);
                }
            }));
        }
        if (m0VarE != null) {
            p0Var.addSource(m0VarE, new b(new Function1() { // from class: com.disney.wdpro.facilityui.datasources.j
                public final Object invoke(Object obj) {
                    return o.p(p0Var, (com.disney.wdpro.facilityui.event.g) obj);
                }
            }));
        }
        p0Var.addSource(u(), new b(new Function1() { // from class: com.disney.wdpro.facilityui.datasources.k
            public final Object invoke(Object obj) {
                return o.q(p0Var, (com.disney.wdpro.facilityui.event.i) obj);
            }
        }));
        final androidx.lifecycle.p0 p0Var2 = new androidx.lifecycle.p0();
        p0Var2.addSource(p0Var, new b(new Function1() { // from class: com.disney.wdpro.facilityui.datasources.l
            public final Object invoke(Object obj) {
                return o.r(p0Var2, this, finderData, (FinderData) obj);
            }
        }));
        return p0Var2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(FinderData finderData, androidx.lifecycle.p0 p0Var, ro.d0 d0Var) {
        if (d0Var != null) {
            List<ro.x> listSort = d0Var.sort(finderData.g());
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSort) {
                if (((ro.x) obj).getType() != Facility.FacilityDataType.POINT_OF_INTEREST) {
                    arrayList.add(obj);
                }
            }
            List<ro.x> listD = com.disney.wdpro.facilityui.adapters.d.d(listSort);
            Intrinsics.checkNotNullExpressionValue(listD, "filterOutPOIsParents(...)");
            FinderData finderData2 = (FinderData) p0Var.getValue();
            com.disney.wdpro.facilityui.event.g schedulesEvent = finderData2 != null ? finderData2.getSchedulesEvent() : null;
            FinderData finderData3 = (FinderData) p0Var.getValue();
            p0Var.setValue(FinderData.b(finderData, null, null, null, listD, arrayList, null, finderData3 != null ? finderData3.getWaitTimesEvent() : null, schedulesEvent, null, null, null, 1831, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(androidx.lifecycle.p0 p0Var, com.disney.wdpro.facilityui.event.g gVar) {
        FinderData finderData = (FinderData) p0Var.getValue();
        p0Var.setValue(finderData != null ? FinderData.b(finderData, null, null, null, null, null, null, null, gVar, null, null, null, 1919, null) : null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(androidx.lifecycle.p0 p0Var, com.disney.wdpro.facilityui.event.i iVar) {
        FinderData finderData = (FinderData) p0Var.getValue();
        p0Var.setValue(finderData != null ? FinderData.b(finderData, null, null, null, null, null, null, iVar, null, null, null, null, 1983, null) : null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(androidx.lifecycle.p0 p0Var, o oVar, FinderData finderData, FinderData finderData2) {
        com.disney.wdpro.facility.model.extended_categories.Context context;
        List<ro.x> listG = finderData2.g();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listG, 10));
        for (ro.x xVar : listG) {
            com.disney.wdpro.facilityui.datasources.mappers.i iVar = oVar.finderMapPinMapper;
            com.disney.wdpro.facilityui.event.i waitTimesEvent = finderData2.getWaitTimesEvent();
            com.disney.wdpro.facilityui.event.g schedulesEvent = finderData2.getSchedulesEvent();
            ExtendedCategory extendedCategory = finderData2.getExtendedCategory();
            arrayList.add(iVar.i(xVar, waitTimesEvent, schedulesEvent, (extendedCategory == null || (context = extendedCategory.getContext()) == null) ? null : context.getPin(), finderData.getFacilityFilter(), finderData.j()));
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new a());
        Intrinsics.checkNotNull(finderData2);
        p0Var.setValue(new MapDataResult(listSortedWith, oVar.m(finderData2), oVar.l(finderData2), finderData.getVersionError()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 s(o oVar, FinderData finderData) {
        Intrinsics.checkNotNullParameter(finderData, "it");
        return oVar.n(finderData);
    }

    private final m0<ro.d0> v(final CategoryListItem categoryListItem, m0<com.disney.wdpro.facilityui.event.g> schedules) {
        return com.disney.wdpro.commons.livedata.k.b(com.disney.wdpro.commons.livedata.j.INSTANCE.c(CollectionsKt.listOf(new m0[]{u(), schedules}), new Function1() { // from class: com.disney.wdpro.facilityui.datasources.m
            public final Object invoke(Object obj) {
                return o.w((List) obj);
            }
        }), new Function1() { // from class: com.disney.wdpro.facilityui.datasources.n
            public final Object invoke(Object obj) {
                return o.x(categoryListItem, this, (Pair) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair w(List list) {
        Intrinsics.checkNotNullParameter(list, "results");
        Object obj = list.get(0);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.facilityui.event.WaitTimesEvent");
        Object obj2 = list.get(1);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.disney.wdpro.facilityui.event.SchedulesEvent");
        return new Pair((com.disney.wdpro.facilityui.event.i) obj, (com.disney.wdpro.facilityui.event.g) obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ro.d0 x(CategoryListItem categoryListItem, o oVar, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "waitTimesAndSchedules");
        if (CategoryListItem.ClientPopulated.WAIT_TIMES == categoryListItem.getClientPopulated()) {
            return new ro.d0(oVar.waitTimesSortOrderRegex, (com.disney.wdpro.facilityui.event.i) pair.getFirst(), (com.disney.wdpro.facilityui.event.g) pair.getSecond());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 y(o oVar) {
        return oVar.waitTimesFetcher.b();
    }

    @Override // com.disney.wdpro.facilityui.datasources.z
    public /* bridge */ boolean cleanMapPinCacheBeforeUpdate() {
        return super.cleanMapPinCacheBeforeUpdate();
    }

    @Override // com.disney.wdpro.facilityui.datasources.z
    @NotNull
    public /* bridge */ m0<List<CategoryItem>> fetchCategories() {
        return super.fetchCategories();
    }

    @Override // com.disney.wdpro.facilityui.datasources.z
    @NotNull
    public m0<MapDataResult> fetchData(@Nullable CategoryItem categoryItem, @Nullable ro.q facilityFilter) {
        m0<MapDataResult> m0VarI;
        return (categoryItem == null || (m0VarI = q1.i(t(categoryItem, facilityFilter), new Function1() { // from class: com.disney.wdpro.facilityui.datasources.h
            public final Object invoke(Object obj) {
                return o.s(this.a, (FinderData) obj);
            }
        })) == null) ? new r0() : m0VarI;
    }

    @Override // com.disney.wdpro.facilityui.datasources.z
    @NotNull
    public /* bridge */ m0<FilterState> fetchPersistentFilters(@NotNull CategoryItem categoryItem) {
        return super.fetchPersistentFilters(categoryItem);
    }

    @Override // com.disney.wdpro.facilityui.datasources.z
    @NotNull
    public /* bridge */ m0<List<com.disney.wdpro.commons.utils.q>> fetchSelectedFilterLocationsBounds(@NotNull List<String> list) {
        return super.fetchSelectedFilterLocationsBounds(list);
    }

    @NotNull
    protected abstract MapConfiguration l(@NotNull FinderData finderData);

    @NotNull
    protected MapListData m(@NotNull FinderData finderData) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(finderData, "finderData");
        CategoryListItem.ClientPopulated clientPopulated = CategoryListItem.ClientPopulated.CHARACTERS;
        CategoryListItem categoryListItem = finderData.getCategoryListItem();
        if (clientPopulated == (categoryListItem != null ? categoryListItem.getClientPopulated() : null)) {
            com.disney.wdpro.facilityui.event.e charactersEvent = finderData.getCharactersEvent();
            if (charactersEvent == null) {
                return new MapListData(null, null, 3, null);
            }
            Pair<List<co.k>, com.google.common.collect.m<String, co.k>> pairC = this.characterMapper.c(charactersEvent, finderData.getFacilityFilter(), finderData.j());
            return new MapListData((List) pairC.getFirst(), (com.google.common.collect.m) pairC.getSecond());
        }
        List<ro.x> listF = finderData.f();
        if (listF != null) {
            List<ro.x> list = listF;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listEmptyList.add(this.finderListItemMapper.b((ro.x) it.next(), finderData.getWaitTimesEvent(), finderData.getSchedulesEvent(), finderData.getFacilityFilter(), finderData.j()));
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new MapListData(listEmptyList, null, 2, null);
    }

    @Override // com.disney.wdpro.facilityui.datasources.z
    @NotNull
    public /* bridge */ mo.a mapBubbleCTAStyle() {
        return super.mapBubbleCTAStyle();
    }

    @Override // com.disney.wdpro.facilityui.datasources.z
    public /* bridge */ void saveFilters(@NotNull List<String> list, @NotNull List<String> list2, @NotNull List<String> list3) {
        super.saveFilters(list, list2, list3);
    }

    @Override // com.disney.wdpro.facilityui.datasources.z
    public /* bridge */ boolean shouldDisplayShowListButton() {
        return super.shouldDisplayShowListButton();
    }

    @Override // com.disney.wdpro.facilityui.datasources.z
    public /* bridge */ boolean shouldTrackAnalyticsState() {
        return super.shouldTrackAnalyticsState();
    }

    @NotNull
    protected abstract m0<FinderData> t(@NotNull CategoryItem categoryItem, @Nullable ro.q facilityFilter);

    @NotNull
    protected final m0<com.disney.wdpro.facilityui.event.i> u() {
        return (m0) this.waitTimes.getValue();
    }

    @Override // com.disney.wdpro.facilityui.datasources.z
    @NotNull
    public m0<d0> updateTravelTimeInfo(@NotNull MapPinModel mapPinModel) {
        MapPinCTA primaryCta;
        MapPinCTA primaryCta2;
        Intrinsics.checkNotNullParameter(mapPinModel, "mapPinModel");
        r0 r0Var = new r0();
        co.k mapPinItemBubble = mapPinModel.getMapPinItemBubble();
        if (((mapPinItemBubble == null || (primaryCta2 = mapPinItemBubble.getPrimaryCta()) == null) ? null : primaryCta2.getCtaType()) != co.m.GET_DIRECTION) {
            r0Var.setValue(d0.FETCHED);
            return r0Var;
        }
        co.k mapPinItemBubble2 = mapPinModel.getMapPinItemBubble();
        if (mapPinItemBubble2 != null) {
            co.k mapPinItemBubble3 = mapPinModel.getMapPinItemBubble();
            mapPinItemBubble2.c((mapPinItemBubble3 == null || (primaryCta = mapPinItemBubble3.getPrimaryCta()) == null) ? null : MapPinCTA.b(primaryCta, com.disney.wdpro.commons.utils.m.a(this.context.getString(n2.get_directions)), null, null, null, null, null, null, null, 252, null));
        }
        r0Var.setValue(d0.FETCHING);
        kotlinx.coroutines.i.d(q0.a(this.backgroundDispatcher), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new c(mapPinModel, r0Var, null), 3, (Object) null);
        return r0Var;
    }
}
