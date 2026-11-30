package com.disney.wdpro.park.dashboard.module.onboarding;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.photopass_plus.activities.PhotoPassPlusActivityWDW;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardSource;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.OnboardingCardItem;
import com.disney.wdpro.support.dashboard.OnboardingItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.module.onboarding.ClientCardSource;
import com.disney.wdpro.support.dashboard.module.onboarding.GuestStage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0011\b\u0007\u0018\u0000 N2\u00020\u0001:\u0002)OB)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000eH\u0002¢\u0006\u0004\b&\u0010 J%\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010+\u001a\u00020\fH\u0016¢\u0006\u0004\b,\u0010-J-\u0010.\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00102R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00103R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\r\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u0010\u0010R\"\u00109\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R0\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u0017\u0018\u00010?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010%\"\u0004\bC\u0010DR.\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010A\u001a\u0004\bF\u0010%\"\u0004\bG\u0010DR\"\u0010H\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010M¨\u0006P"}, d2 = {"Lcom/disney/wdpro/park/dashboard/module/onboarding/m;", "Lcom/disney/wdpro/support/dashboard/CardSource;", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/park/dashboard/module/onboarding/l;", "onboardingManager", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/park/dashboard/module/onboarding/d;", "clientCardSources", "<init>", "(Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/park/dashboard/module/onboarding/l;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/park/dashboard/module/onboarding/d;)V", "Lcom/disney/wdpro/support/dashboard/Constraints;", "constraints", "", "i", "(Lcom/disney/wdpro/support/dashboard/Constraints;)V", "Lcom/disney/wdpro/park/dashboard/module/onboarding/b;", "cardModel", "Lcom/disney/wdpro/support/dashboard/module/onboarding/GuestStage;", "guestStage", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "", "h", "(Lcom/disney/wdpro/park/dashboard/module/onboarding/b;Lcom/disney/wdpro/support/dashboard/module/onboarding/GuestStage;Lcom/disney/wdpro/support/dashboard/Constraints;Lcom/disney/wdpro/support/dashboard/CardsWriter;)Z", "f", "(Lcom/disney/wdpro/park/dashboard/module/onboarding/b;Lcom/disney/wdpro/support/dashboard/module/onboarding/GuestStage;Lcom/disney/wdpro/support/dashboard/Constraints;Lcom/disney/wdpro/support/dashboard/CardsWriter;)V", "Lcom/disney/wdpro/support/dashboard/CardItem;", "e", "(Lcom/disney/wdpro/park/dashboard/module/onboarding/b;Lcom/disney/wdpro/support/dashboard/module/onboarding/GuestStage;)Lcom/disney/wdpro/support/dashboard/CardItem;", "j", "()V", "", "", "", "g", "()Ljava/util/Map;", "k", "", "Lcom/disney/wdpro/support/dashboard/OnboardingItem;", "b", "(Lcom/disney/wdpro/park/dashboard/module/onboarding/b;Lcom/disney/wdpro/support/dashboard/module/onboarding/GuestStage;)Ljava/util/List;", "newConstraints", "onRefreshRequested", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;)V", "c", "(Lcom/disney/wdpro/park/dashboard/module/onboarding/b;Lcom/disney/wdpro/support/dashboard/module/onboarding/GuestStage;Lcom/disney/wdpro/commons/x;)Ljava/util/List;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/park/dashboard/module/onboarding/l;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/park/dashboard/module/onboarding/d;", "Lcom/disney/wdpro/support/dashboard/Constraints;", "d", "()Lcom/disney/wdpro/support/dashboard/Constraints;", "l", "Lcom/disney/wdpro/park/dashboard/module/onboarding/m$b;", PaymentsConstants.EXTRA_SESSION, "Lcom/disney/wdpro/park/dashboard/module/onboarding/m$b;", "getSession", "()Lcom/disney/wdpro/park/dashboard/module/onboarding/m$b;", "setSession", "(Lcom/disney/wdpro/park/dashboard/module/onboarding/m$b;)V", "", "startOptedInState", "Ljava/util/Map;", "getStartOptedInState", "setStartOptedInState", "(Ljava/util/Map;)V", "startSubLevel", "getStartSubLevel", "setStartSubLevel", "refreshDone", "Z", "getRefreshDone", "()Z", "setRefreshDone", "(Z)V", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOnboardingSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnboardingSource.kt\ncom/disney/wdpro/park/dashboard/module/onboarding/OnboardingSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,362:1\n1869#2,2:363\n774#2:365\n865#2,2:366\n1563#2:368\n1634#2,3:369\n1869#2:372\n295#2,2:373\n1870#2:375\n*S KotlinDebug\n*F\n+ 1 OnboardingSource.kt\ncom/disney/wdpro/park/dashboard/module/onboarding/OnboardingSource\n*L\n249#1:363,2\n271#1:365\n271#1:366,2\n271#1:368\n271#1:369,3\n312#1:372\n313#1:373,2\n312#1:375\n*E\n"})
public final class m implements CardSource {

    @NotNull
    public static final String BLUETOOTH_ITEM = "bluetooth_permissions";

    @NotNull
    public static final String DIGITAL_PASS_ITEM = "digital_pass";

    @NotNull
    public static final String KEY_SERVICE_RESPONSE_COMPLETE = "completed";

    @NotNull
    public static final String KEY_SERVICE_RESPONSE_INCOMPLETE = "incomplete";

    @NotNull
    public static final String LOCATION_ITEM = "location_permissions";

    @NotNull
    public static final String NOTIFICATIONS_ITEM = "notifications_permissions";
    public static final long ONE_HOUR_MILLIS = 3600000;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final com.disney.wdpro.park.dashboard.module.onboarding.d clientCardSources;
    public Constraints constraints;

    @NotNull
    private final l onboardingManager;
    private boolean refreshDone;

    @NotNull
    private b session;

    @Nullable
    private Map<String, Boolean> startOptedInState;

    @NotNull
    private Map<String, Integer> startSubLevel;

    @NotNull
    private final x time;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/park/dashboard/module/onboarding/m$b;", "", "<init>", "(Ljava/lang/String;I)V", "START", "CONTINUE", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b {
        START,
        CONTINUE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.CONTINUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.dashboard.module.onboarding.OnboardingSource$onRefreshRequested$1$1", f = "OnboardingSource.kt", i = {}, l = {198}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Constraints $newConstraints;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Constraints constraints, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$newConstraints = constraints;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return m.this.new d(this.$newConstraints, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.park.dashboard.module.onboarding.d dVar = m.this.clientCardSources;
                Constraints constraints = this.$newConstraints;
                this.label = 1;
                if (dVar.c(constraints, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.dashboard.module.onboarding.OnboardingSource$recheckAllServices$1", f = "OnboardingSource.kt", i = {}, l = {PhotoPassPlusActivityWDW.MEMORYMAKER_PENDED_ORDER}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Constraints $constraints;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Constraints constraints, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$constraints = constraints;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return m.this.new e(this.$constraints, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.park.dashboard.module.onboarding.d dVar = m.this.clientCardSources;
                Constraints constraints = this.$constraints;
                this.label = 1;
                if (dVar.c(constraints, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.dashboard.module.onboarding.OnboardingSource$refreshClients$1", f = "OnboardingSource.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {126}, m = "invokeSuspend", n = {"$this$forEach$iv", "element$iv", "it", "sourceWrapper", "$i$f$forEach", "$i$a$-forEach-OnboardingSource$refreshClients$1$2", "$i$a$-let-OnboardingSource$refreshClients$1$2$1"}, s = {"L$0", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2"}, v = 1)
    @SourceDebugExtension({"SMAP\nOnboardingSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnboardingSource.kt\ncom/disney/wdpro/park/dashboard/module/onboarding/OnboardingSource$refreshClients$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,362:1\n774#2:363\n865#2,2:364\n1869#2,2:366\n*S KotlinDebug\n*F\n+ 1 OnboardingSource.kt\ncom/disney/wdpro/park/dashboard/module/onboarding/OnboardingSource$refreshClients$1\n*L\n121#1:363\n121#1:364,2\n124#1:366,2\n*E\n"})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Constraints $constraints;
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Constraints constraints, Continuation<? super f> continuation) {
            super(2, continuation);
            this.$constraints = constraints;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return m.this.new f(this.$constraints, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Constraints constraints;
            Iterator it;
            m mVar;
            Iterable iterable;
            int i;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Set<String> setKeySet = m.this.clientCardSources.d().keySet();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : setKeySet) {
                    if (!Intrinsics.areEqual((String) obj2, m.DIGITAL_PASS_ITEM)) {
                        arrayList.add(obj2);
                    }
                }
                m mVar2 = m.this;
                constraints = this.$constraints;
                it = arrayList.iterator();
                mVar = mVar2;
                iterable = arrayList;
                i = 0;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = this.I$0;
                it = (Iterator) this.L$3;
                constraints = (Constraints) this.L$2;
                mVar = (m) this.L$1;
                iterable = (Iterable) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            while (it.hasNext()) {
                Object next = it.next();
                String str = (String) next;
                com.disney.wdpro.park.dashboard.module.onboarding.c cVarB = mVar.clientCardSources.b(str);
                this.L$0 = SpillingKt.nullOutSpilledVariable(iterable);
                this.L$1 = mVar;
                this.L$2 = constraints;
                this.L$3 = it;
                this.L$4 = SpillingKt.nullOutSpilledVariable(next);
                this.L$5 = SpillingKt.nullOutSpilledVariable(str);
                this.L$6 = SpillingKt.nullOutSpilledVariable(cVarB);
                this.I$0 = i;
                this.I$1 = 0;
                this.I$2 = 0;
                this.label = 1;
                if (cVarB.d(constraints, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public m(@NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull l lVar, @NotNull x xVar, @NotNull com.disney.wdpro.park.dashboard.module.onboarding.d dVar) {
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(lVar, "onboardingManager");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(dVar, "clientCardSources");
        this.appVersionUtils = aVar;
        this.onboardingManager = lVar;
        this.time = xVar;
        this.clientCardSources = dVar;
        this.session = b.START;
        this.startSubLevel = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(LOCATION_ITEM, 0)});
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0057 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:23:0x007c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0086  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d9 A[PHI: r5
  0x00d9: PHI (r5v10 com.disney.wdpro.park.dashboard.module.onboarding.b) = 
  (r5v2 com.disney.wdpro.park.dashboard.module.onboarding.b)
  (r5v3 com.disney.wdpro.park.dashboard.module.onboarding.b)
  (r5v4 com.disney.wdpro.park.dashboard.module.onboarding.b)
  (r5v11 com.disney.wdpro.park.dashboard.module.onboarding.b)
 binds: [B:32:0x00d7, B:28:0x00b7, B:24:0x0083, B:18:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x00df  */
    /* JADX WARN: Code duplicated, block: B:37:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:38:0x0102  */
    /* JADX WARN: Code duplicated, block: B:43:0x0103 A[SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v11 java.lang.Object, still in use, count: 2, list:
          (r4v11 java.lang.Object) from 0x0047: PHI (r4 I:??) = (r4v1 java.lang.Object), (r4v11 java.lang.Object) binds: [B:13:0x0046, B:46:0x0047] A[DONT_GENERATE, DONT_INLINE]
          (r4v11 java.lang.Object) from 0x0035: CHECK_CAST (com.disney.wdpro.park.dashboard.module.onboarding.j) (r4v11 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    private final java.util.List<com.disney.wdpro.support.dashboard.OnboardingItem> b(com.disney.wdpro.park.dashboard.module.onboarding.CardModel r13, com.disney.wdpro.support.dashboard.module.onboarding.GuestStage r14) {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.park.dashboard.module.onboarding.m.b(com.disney.wdpro.park.dashboard.module.onboarding.b, com.disney.wdpro.support.dashboard.module.onboarding.GuestStage):java.util.List");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final CardItem e(CardModel cardModel, GuestStage guestStage) throws NoWhenBranchMatchedException {
        List<OnboardingItem> listC = c(cardModel, guestStage, this.time);
        if (listC.isEmpty()) {
            return null;
        }
        CardItem.Module module = CardItem.Module.ONBOARDING;
        boolean shouldAutoPaginate = cardModel.getShouldAutoPaginate();
        boolean closeButtonOnLastCard = cardModel.getCloseButtonOnLastCard();
        String analyticsListValue = cardModel.getAnalyticsListValue();
        if (analyticsListValue == null) {
            analyticsListValue = com.disney.wdpro.park.analytics.a.UNDEFINED;
        }
        return new OnboardingCardItem(module, (String) null, (String) null, (Text) null, analyticsListValue, shouldAutoPaginate, closeButtonOnLastCard, listC, (CardItem.Feature) null, 270, (DefaultConstructorMarker) null);
    }

    private final void f(CardModel cardModel, GuestStage guestStage, Constraints constraints, CardsWriter writer) {
        if (h(cardModel, guestStage, constraints, writer)) {
            return;
        }
        writer.delete(CardItem.Module.ONBOARDING);
    }

    private final Map<String, Integer> g() {
        ClientCardSource clientCardSource = this.clientCardSources.b(LOCATION_ITEM).getClientCardSource();
        Intrinsics.checkNotNull(clientCardSource, "null cannot be cast to non-null type com.disney.wdpro.park.dashboard.module.onboarding.client.LocationSource");
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(LOCATION_ITEM, Integer.valueOf(((com.disney.wdpro.park.dashboard.module.onboarding.client.e) clientCardSource).b()))});
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final boolean h(CardModel cardModel, GuestStage guestStage, Constraints constraints, CardsWriter writer) throws NoWhenBranchMatchedException {
        boolean z = false;
        if (this.session == b.START) {
            kotlinx.coroutines.i.f((CoroutineContext) null, new e(constraints, null), 1, (Object) null);
            OnboardingCardItem onboardingCardItemE = e(cardModel, guestStage);
            if (onboardingCardItemE != null) {
                onboardingCardItemE.getItems().size();
                writer.upsert(onboardingCardItemE);
                z = true;
            }
            this.session = b.CONTINUE;
        }
        return z;
    }

    private final void i(Constraints constraints) {
        if (this.refreshDone) {
            return;
        }
        kotlinx.coroutines.i.f((CoroutineContext) null, new f(constraints, null), 1, (Object) null);
        this.refreshDone = true;
    }

    private final void j() {
        this.session = b.START;
        this.startOptedInState = null;
        this.startSubLevel = g();
        this.refreshDone = false;
    }

    private final void k() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.startOptedInState = linkedHashMap;
        for (String str : this.clientCardSources.d().keySet()) {
            TypeIntrinsics.asMutableMap(linkedHashMap).put(str, Boolean.valueOf(this.clientCardSources.b(str).get_isOptedIn()));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final List<OnboardingItem> c(@NotNull CardModel cardModel, @NotNull GuestStage guestStage, @NotNull x time) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(cardModel, "cardModel");
        Intrinsics.checkNotNullParameter(guestStage, "guestStage");
        Intrinsics.checkNotNullParameter(time, "time");
        if (this.onboardingManager.a(guestStage)) {
            j();
        }
        GuestStage guestStageD = this.onboardingManager.d();
        long jE = this.onboardingManager.e();
        Collection<com.disney.wdpro.park.dashboard.module.onboarding.c> collectionValues = this.clientCardSources.d().values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((com.disney.wdpro.park.dashboard.module.onboarding.c) obj).get_isEnabled()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Boolean.valueOf(((com.disney.wdpro.park.dashboard.module.onboarding.c) it.next()).get_isOptedIn()));
        }
        boolean zContains = arrayList2.contains(Boolean.FALSE);
        long timeInMillis = time.i().getTimeInMillis() - jE;
        int i = c.$EnumSwitchMapping$0[this.session.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return b(cardModel, guestStage);
            }
            throw new NoWhenBranchMatchedException();
        }
        if (zContains && (jE == 0 || guestStage != guestStageD || timeInMillis > ((long) cardModel.getHoursBetweenShowing()) * ONE_HOUR_MILLIS)) {
            k();
            return b(cardModel, guestStage);
        }
        this.startOptedInState = null;
        cardModel.getHoursBetweenShowing();
        Objects.toString(guestStage);
        Objects.toString(guestStageD);
        return CollectionsKt.emptyList();
    }

    @NotNull
    public final Constraints d() {
        Constraints constraints = this.constraints;
        if (constraints != null) {
            return constraints;
        }
        Intrinsics.throwUninitializedPropertyAccessException("constraints");
        return null;
    }

    @NotNull
    public /* bridge */ String getMinAppVersion(@NotNull Constraints constraints) {
        return super.getMinAppVersion(constraints);
    }

    public final void l(@NotNull Constraints constraints) {
        Intrinsics.checkNotNullParameter(constraints, "<set-?>");
        this.constraints = constraints;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onRefreshRequested(@NotNull CardsWriter writer, @NotNull Constraints newConstraints) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        Objects.toString(this.session);
        l(newConstraints);
        if (this.onboardingManager.b()) {
            j();
        }
        i(newConstraints);
        CardModel cardModelC = this.onboardingManager.c();
        if (cardModelC != null) {
            if (!this.appVersionUtils.b(cardModelC.getMinAppVersion(), false)) {
                writer.delete(CardItem.Module.ONBOARDING);
                return;
            }
            GuestStage guestStageF = this.onboardingManager.f(newConstraints);
            if (this.session == b.CONTINUE) {
                kotlinx.coroutines.i.f((CoroutineContext) null, new d(newConstraints, null), 1, (Object) null);
            }
            CardItem cardItemE = e(cardModelC, guestStageF);
            if (cardItemE == null) {
                f(cardModelC, guestStageF, newConstraints, writer);
            } else {
                writer.upsert(cardItemE);
                h(cardModelC, guestStageF, newConstraints, writer);
            }
        }
    }

    public /* bridge */ void onStopRefresh() {
        super.onStopRefresh();
    }
}
