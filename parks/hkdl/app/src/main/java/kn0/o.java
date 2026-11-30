package kn0;

import android.content.Context;
import androidx.lifecycle.m0;
import androidx.lifecycle.q1;
import androidx.lifecycle.r0;
import androidx.lifecycle.s0;
import au.d0;
import au.q;
import au.x;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.facility.model.CategoryListItem;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.extended_categories.ExtendedCategory;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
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
import ls.h2;
import ls.m2;
import ls.n2;
import ns.d;
import to.j;
import ts.CategoryItem;
import ts.FinderData;
import ts.MapConfiguration;
import ts.MapDataResult;
import ts.MapListData;
import ts.MapPinCTA;
import ts.MapPinModel;
import ts.k;
import us.l;
import us.n;
import vs.f;
import vs.i;
import ws.e;
import ws.g;
import wt.m;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0001\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u0019H\u0002¢\u0006\u0004\b\"\u0010#J'\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00170\u00192\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&H$¢\u0006\u0004\b(\u0010)J)\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b*\u0010)J\u0017\u0010,\u001a\u00020+2\u0006\u0010\u0018\u001a\u00020\u0017H$¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020.2\u0006\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b/\u00100J\u001d\u00104\u001a\b\u0012\u0004\u0012\u0002030\u00192\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00106R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00107R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00108R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00109R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010:R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010;R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010<R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010=R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010>R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010>R!\u0010D\u001a\b\u0012\u0004\u0012\u00020?0\u00198DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lss/o;", "Lss/z;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lus/n;", "waitTimesFetcher", "Lus/l;", "schedulesFetcher", "Lvs/f;", "finderListItemMapper", "Lvs/i;", "finderMapPinMapper", "Lvs/c;", "characterMapper", "", "waitTimesSortOrderRegex", "Lwt/m;", "travelTimeProvider", "Lkotlinx/coroutines/l0;", "backgroundDispatcher", "mainDispatcher", "<init>", "(Landroid/content/Context;Lus/n;Lus/l;Lvs/f;Lvs/i;Lvs/c;Ljava/lang/String;Lwt/m;Lkotlinx/coroutines/l0;Lkotlinx/coroutines/l0;)V", "Lts/c;", "finderData", "Landroidx/lifecycle/m0;", "Lts/i;", "x", "(Lts/c;)Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "categoryListItem", "Lws/g;", "schedules", "Lau/d0;", "F", "(Lcom/disney/wdpro/facility/model/CategoryListItem;Landroidx/lifecycle/m0;)Landroidx/lifecycle/m0;", "Lts/b;", "categoryItem", "Lau/q;", "facilityFilter", "D", "(Lts/b;Lau/q;)Landroidx/lifecycle/m0;", "f", "Lts/h;", UXProxyConstants.DeviceCapabilities.VERSION_KEY, "(Lts/c;)Lts/h;", "Lts/j;", "w", "(Lts/c;)Lts/j;", "Lts/o;", "mapPinModel", "Lss/d0;", "g", "(Lts/o;)Landroidx/lifecycle/m0;", "Landroid/content/Context;", "Lus/n;", "Lus/l;", "Lvs/f;", "Lvs/i;", "Lvs/c;", "Ljava/lang/String;", "Lwt/m;", "Lkotlinx/coroutines/l0;", "Lws/i;", "waitTimes$delegate", "Lkotlin/Lazy;", "E", "()Landroidx/lifecycle/m0;", "waitTimes", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFacilityDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityDataSource.kt\ncom/disney/wdpro/facilityui/datasources/FacilityDataSource\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,232:1\n37#2,2:233\n1586#3:235\n1661#3,3:236\n777#3:239\n873#3,2:240\n1586#3:242\n1661#3,3:243\n1080#3:246\n*S KotlinDebug\n*F\n+ 1 FacilityDataSource.kt\ncom/disney/wdpro/facilityui/datasources/FacilityDataSource\n*L\n83#1:233,2\n184#1:235\n184#1:236,3\n102#1:239\n102#1:240,2\n128#1:242\n128#1:243,3\n141#1:246\n*E\n"})
public abstract class o implements z {
    private final l0 backgroundDispatcher;
    private final vs.c characterMapper;
    private final Context context;
    private final f finderListItemMapper;
    private final i finderMapPinMapper;
    private final l0 mainDispatcher;
    private final l schedulesFetcher;
    private final m travelTimeProvider;

    /* JADX INFO: renamed from: waitTimes$delegate, reason: from kotlin metadata */
    private final Lazy waitTimes;
    private final n waitTimesFetcher;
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
                m mVar = o.this.travelTimeProvider;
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
                k mapPinItemBubble = this.$mapPinModel.getMapPinItemBubble();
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

    public o(Context context, n nVar, l lVar, f fVar, i iVar, vs.c cVar, @Named("WaitTimesSortingRegex") String str, m mVar, @Named("ioDispatcher") l0 l0Var, @Named("mainDispatcher") l0 l0Var2) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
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
        this.waitTimes = LazyKt.lazy(new Function0() { // from class: ss.h
            public final Object invoke() {
                return o.I(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(androidx.lifecycle.p0 p0Var, ws.i iVar) {
        FinderData finderData = (FinderData) p0Var.getValue();
        p0Var.setValue(finderData != null ? FinderData.b(finderData, null, null, null, null, null, null, iVar, null, null, null, null, 1983, null) : null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(androidx.lifecycle.p0 p0Var, o oVar, FinderData finderData, FinderData finderData2) {
        com.disney.wdpro.facility.model.extended_categories.Context context;
        List<x> listG = finderData2.g();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listG, 10));
        for (x xVar : listG) {
            i iVar = oVar.finderMapPinMapper;
            ws.i waitTimesEvent = finderData2.getWaitTimesEvent();
            g schedulesEvent = finderData2.getSchedulesEvent();
            ExtendedCategory extendedCategory = finderData2.getExtendedCategory();
            arrayList.add(iVar.p(xVar, waitTimesEvent, schedulesEvent, (extendedCategory == null || (context = extendedCategory.getContext()) == null) ? null : context.getPin(), finderData.getFacilityFilter(), finderData.j()));
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new a());
        Intrinsics.checkNotNull(finderData2);
        p0Var.setValue(new MapDataResult(listSortedWith, oVar.w(finderData2), oVar.v(finderData2), finderData.getVersionError()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 C(o oVar, FinderData finderData) {
        Intrinsics.checkNotNullParameter(finderData, "it");
        return oVar.x(finderData);
    }

    private final m0<d0> F(final CategoryListItem categoryListItem, m0<g> schedules) {
        return to.k.b(j.INSTANCE.c(CollectionsKt.listOf(new m0[]{E(), schedules}), new Function1() { // from class: ss.m
            public final Object invoke(Object obj) {
                return o.G((List) obj);
            }
        }), new Function1() { // from class: ss.n
            public final Object invoke(Object obj) {
                return o.H(categoryListItem, this, (Pair) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair G(List list) {
        Intrinsics.checkNotNullParameter(list, "results");
        Object obj = list.get(0);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.facilityui.event.WaitTimesEvent");
        Object obj2 = list.get(1);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.disney.wdpro.facilityui.event.SchedulesEvent");
        return new Pair((ws.i) obj, (g) obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 H(CategoryListItem categoryListItem, o oVar, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "waitTimesAndSchedules");
        if (CategoryListItem.ClientPopulated.WAIT_TIMES == categoryListItem.getClientPopulated()) {
            return new d0(oVar.waitTimesSortOrderRegex, (ws.i) pair.getFirst(), (g) pair.getSecond());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 I(o oVar) {
        return oVar.waitTimesFetcher.b();
    }

    private final m0<MapDataResult> x(final FinderData finderData) {
        m0<g> m0VarE;
        if (finderData.h() != null) {
            l lVar = this.schedulesFetcher;
            List<Facility.FacilityDataType> listH = finderData.h();
            Intrinsics.checkNotNull(listH);
            Facility.FacilityDataType[] facilityDataTypeArr = (Facility.FacilityDataType[]) listH.toArray(new Facility.FacilityDataType[0]);
            m0VarE = lVar.e((Facility.FacilityDataType[]) Arrays.copyOf(facilityDataTypeArr, facilityDataTypeArr.length));
        } else {
            m0VarE = null;
        }
        finderData.o((ws.i) E().getValue());
        finderData.n(m0VarE != null ? (g) m0VarE.getValue() : null);
        final androidx.lifecycle.p0 p0Var = new androidx.lifecycle.p0();
        p0Var.setValue(finderData);
        if (finderData.getCategoryListItem() != null && m0VarE != null) {
            CategoryListItem categoryListItem = finderData.getCategoryListItem();
            Intrinsics.checkNotNull(categoryListItem);
            p0Var.addSource(F(categoryListItem, m0VarE), new b(new Function1() { // from class: ss.i
                public final Object invoke(Object obj) {
                    return o.y(finderData, p0Var, (d0) obj);
                }
            }));
        }
        if (m0VarE != null) {
            p0Var.addSource(m0VarE, new b(new Function1() { // from class: ss.j
                public final Object invoke(Object obj) {
                    return o.z(p0Var, (g) obj);
                }
            }));
        }
        p0Var.addSource(E(), new b(new Function1() { // from class: ss.k
            public final Object invoke(Object obj) {
                return o.A(p0Var, (ws.i) obj);
            }
        }));
        final androidx.lifecycle.p0 p0Var2 = new androidx.lifecycle.p0();
        p0Var2.addSource(p0Var, new b(new Function1() { // from class: ss.l
            public final Object invoke(Object obj) {
                return o.B(p0Var2, this, finderData, (FinderData) obj);
            }
        }));
        return p0Var2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(FinderData finderData, androidx.lifecycle.p0 p0Var, d0 d0Var) {
        if (d0Var != null) {
            List<x> listSort = d0Var.sort(finderData.g());
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSort) {
                if (((x) obj).getType() != Facility.FacilityDataType.POINT_OF_INTEREST) {
                    arrayList.add(obj);
                }
            }
            List<x> listD = d.d(listSort);
            Intrinsics.checkNotNullExpressionValue(listD, "filterOutPOIsParents(...)");
            FinderData finderData2 = (FinderData) p0Var.getValue();
            g schedulesEvent = finderData2 != null ? finderData2.getSchedulesEvent() : null;
            FinderData finderData3 = (FinderData) p0Var.getValue();
            p0Var.setValue(FinderData.b(finderData, null, null, null, listD, arrayList, null, finderData3 != null ? finderData3.getWaitTimesEvent() : null, schedulesEvent, null, null, null, 1831, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(androidx.lifecycle.p0 p0Var, g gVar) {
        FinderData finderData = (FinderData) p0Var.getValue();
        p0Var.setValue(finderData != null ? FinderData.b(finderData, null, null, null, null, null, null, null, gVar, null, null, null, 1919, null) : null);
        return Unit.INSTANCE;
    }

    protected abstract m0<FinderData> D(CategoryItem categoryItem, q facilityFilter);

    protected final m0<ws.i> E() {
        return (m0) this.waitTimes.getValue();
    }

    @Override // kn0.z
    public /* bridge */ boolean a() {
        return super.a();
    }

    @Override // kn0.z
    public /* bridge */ rt.a b() {
        return super.b();
    }

    @Override // kn0.z
    public /* bridge */ boolean c() {
        return super.c();
    }

    @Override // kn0.z
    public /* bridge */ boolean d() {
        return super.d();
    }

    @Override // kn0.z
    public /* bridge */ m0<List<bp.q>> e(List<String> list) {
        return super.e(list);
    }

    @Override // kn0.z
    public m0<MapDataResult> f(CategoryItem categoryItem, q facilityFilter) {
        m0<MapDataResult> m0VarI;
        return (categoryItem == null || (m0VarI = q1.i(D(categoryItem, facilityFilter), new Function1() { // from class: ss.g
            public final Object invoke(Object obj) {
                return o.C(this.a, (FinderData) obj);
            }
        })) == null) ? new r0() : m0VarI;
    }

    @Override // kn0.z
    public m0<d0> g(MapPinModel mapPinModel) {
        MapPinCTA primaryCta;
        MapPinCTA primaryCta2;
        Intrinsics.checkNotNullParameter(mapPinModel, "mapPinModel");
        r0 r0Var = new r0();
        k mapPinItemBubble = mapPinModel.getMapPinItemBubble();
        if (((mapPinItemBubble == null || (primaryCta2 = mapPinItemBubble.getPrimaryCta()) == null) ? null : primaryCta2.getCtaType()) != ts.m.GET_DIRECTION) {
            r0Var.setValue(d0.FETCHED);
            return r0Var;
        }
        k mapPinItemBubble2 = mapPinModel.getMapPinItemBubble();
        if (mapPinItemBubble2 != null) {
            k mapPinItemBubble3 = mapPinModel.getMapPinItemBubble();
            mapPinItemBubble2.c((mapPinItemBubble3 == null || (primaryCta = mapPinItemBubble3.getPrimaryCta()) == null) ? null : MapPinCTA.b(primaryCta, bp.m.a(this.context.getString(n2.get_directions)), null, null, null, null, null, null, null, 252, null));
        }
        r0Var.setValue(d0.FETCHING);
        kotlinx.coroutines.i.d(q0.a(this.backgroundDispatcher), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new c(mapPinModel, r0Var, null), 3, (Object) null);
        return r0Var;
    }

    @Override // kn0.z
    public /* bridge */ void h(List<String> list, List<String> list2, List<String> list3) {
        super.h(list, list2, list3);
    }

    @Override // kn0.z
    public /* bridge */ m0<List<CategoryItem>> i() {
        return super.i();
    }

    @Override // kn0.z
    public /* bridge */ m0<FilterState> j(CategoryItem categoryItem) {
        return super.j(categoryItem);
    }

    protected abstract MapConfiguration v(FinderData finderData);

    protected MapListData w(FinderData finderData) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(finderData, "finderData");
        CategoryListItem.ClientPopulated clientPopulated = CategoryListItem.ClientPopulated.CHARACTERS;
        CategoryListItem categoryListItem = finderData.getCategoryListItem();
        if (clientPopulated == (categoryListItem != null ? categoryListItem.getClientPopulated() : null)) {
            e charactersEvent = finderData.getCharactersEvent();
            if (charactersEvent == null) {
                return new MapListData(null, null, 3, null);
            }
            Pair<List<k>, com.google.common.collect.k<String, k>> pairJ = this.characterMapper.j(charactersEvent, finderData.getFacilityFilter(), finderData.j());
            return new MapListData((List) pairJ.getFirst(), (com.google.common.collect.k) pairJ.getSecond());
        }
        List<x> listF = finderData.f();
        if (listF != null) {
            List<x> list = listF;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listEmptyList.add(this.finderListItemMapper.i((x) it.next(), finderData.getWaitTimesEvent(), finderData.getSchedulesEvent(), finderData.getFacilityFilter(), finderData.j()));
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new MapListData(listEmptyList, null, 2, null);
    }
}
