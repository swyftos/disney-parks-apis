package com.disney.wdpro.support.bottombar;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.q;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.config.FlagFilter;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.facility.flex.DynamicAnalyticsDTO;
import com.disney.wdpro.facility.flex.GlobalNavDTO;
import com.disney.wdpro.facility.flex.GlobalNavTabDTO;
import com.disney.wdpro.facility.flex.ImageDTO;
import com.disney.wdpro.facility.flex.LabelDTO;
import com.disney.wdpro.park.activities.FinderActivity;
import com.disney.wdpro.park.s6;
import com.disney.wdpro.park.settings.b0;
import com.disney.wdpro.park.settings.n;
import com.disney.wdpro.park.settings.o;
import com.disney.wdpro.park.settings.x;
import com.disney.wdpro.support.badging.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import yn.r;
import zm0.d0;
import zm0.k;
import zm0.n0;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 72\u00020\u0001:\u00018BY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0001\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00170\"H\u0016¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0017¢\u0006\u0004\b%\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010(R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010)R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010*R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010+R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010,R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010-R\u001c\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u0017018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106¨\u00069"}, d2 = {"Lcom/disney/wdpro/park/di/q0;", "Lcom/disney/wdpro/support/bottombar/x;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/park/settings/x;", "searchConfig", "Lcom/disney/wdpro/park/settings/o;", "homeFragmentProvider", "Ljava/util/Optional;", "Lcom/disney/wdpro/park/settings/b0;", "tripsFragmentProvider", "Lcom/disney/wdpro/park/settings/n;", "featureMenuFragmentProvider", "Lyn/r;", "globalNavRepository", "Lcom/disney/wdpro/commons/config/FlagFilter;", "flagFilter", "Lcom/disney/wdpro/support/badging/u;", "badgeCounterViewModel", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/park/settings/x;Lcom/disney/wdpro/park/settings/o;Ljava/util/Optional;Lcom/disney/wdpro/park/settings/n;Lyn/r;Lcom/disney/wdpro/commons/config/FlagFilter;Lcom/disney/wdpro/support/badging/u;Lkotlinx/coroutines/l0;)V", "Lcom/disney/wdpro/support/bottombar/w;", "p", "()Lcom/disney/wdpro/support/bottombar/w;", "Lcom/disney/wdpro/facility/flex/GlobalNavTabDTO;", "dto", "Lcom/disney/wdpro/support/bottombar/k0;", "r", "(Lcom/disney/wdpro/facility/flex/GlobalNavTabDTO;)Lcom/disney/wdpro/support/bottombar/k0;", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "n", "()Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Lzm0/i;", "getConfiguration", "()Lzm0/i;", "o", "Landroid/content/Context;", "Lcom/disney/wdpro/park/settings/x;", "Lcom/disney/wdpro/park/settings/o;", "Ljava/util/Optional;", "Lcom/disney/wdpro/park/settings/n;", "Lyn/r;", "Lcom/disney/wdpro/commons/config/FlagFilter;", "Lcom/disney/wdpro/support/badging/u;", "Lzm0/d0;", "_staticConfiguration", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "_combinedConfiguration", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "Companion", "c", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParkLibNavigationBarConfigurationSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkLibNavigationBarConfigurationSource.kt\ncom/disney/wdpro/park/di/ParkLibNavigationBarConfigurationSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,247:1\n1617#2,9:248\n1869#2:257\n1870#2:259\n1626#2:260\n1252#2,4:271\n1#3:258\n1#3:261\n504#4,7:262\n463#4:269\n413#4:270\n*S KotlinDebug\n*F\n+ 1 ParkLibNavigationBarConfigurationSource.kt\ncom/disney/wdpro/park/di/ParkLibNavigationBarConfigurationSource\n*L\n139#1:248,9\n139#1:257\n139#1:259\n139#1:260\n216#1:271,4\n139#1:258\n216#1:262,7\n216#1:269\n216#1:270\n*E\n"})
public final class q0 implements x {

    @NotNull
    public static final String TAB_TYPE_EXPLORE = "explore";

    @NotNull
    public static final String TAB_TYPE_FINDER = "finder";

    @NotNull
    public static final String TAB_TYPE_HOME = "home";

    @NotNull
    public static final String TAB_TYPE_MORE = "more";

    @NotNull
    public static final String TAB_TYPE_TRIP = "trip";

    @NotNull
    private final StateFlow<com.disney.wdpro.support.bottombar.w> _combinedConfiguration;

    @NotNull
    private final d0<com.disney.wdpro.support.bottombar.w> _staticConfiguration;

    @NotNull
    private final u badgeCounterViewModel;

    @NotNull
    private final Context context;

    @NotNull
    private final n featureMenuFragmentProvider;

    @NotNull
    private final FlagFilter flagFilter;

    @NotNull
    private final r globalNavRepository;

    @NotNull
    private final o homeFragmentProvider;

    @NotNull
    private final p0 scope;

    @NotNull
    private final x searchConfig;

    @NotNull
    private final Optional<b0> tripsFragmentProvider;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.di.ParkLibNavigationBarConfigurationSource$1", f = "ParkLibNavigationBarConfigurationSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return q0.this.new a(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            q0.this._staticConfiguration.setValue(q0.this.p());
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.di.q0$b, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/disney/wdpro/support/bottombar/w;", "config", "", "showBadge", "", "badgeCount", "<anonymous>", "(Lcom/disney/wdpro/support/bottombar/w;ZI)Lcom/disney/wdpro/support/bottombar/w;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.di.ParkLibNavigationBarConfigurationSource$2", f = "ParkLibNavigationBarConfigurationSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nParkLibNavigationBarConfigurationSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkLibNavigationBarConfigurationSource.kt\ncom/disney/wdpro/park/di/ParkLibNavigationBarConfigurationSource$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,247:1\n1563#2:248\n1634#2,2:249\n1636#2:252\n1#3:251\n*S KotlinDebug\n*F\n+ 1 ParkLibNavigationBarConfigurationSource.kt\ncom/disney/wdpro/park/di/ParkLibNavigationBarConfigurationSource$2\n*L\n89#1:248\n89#1:249,2\n89#1:252\n*E\n"})
    static final class w extends SuspendLambda implements Function4<com.disney.wdpro.support.bottombar.w, Boolean, Integer, Continuation<? super com.disney.wdpro.support.bottombar.w>, Object> {
        /* synthetic */ int I$0;
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        w(Continuation<? super w> continuation) {
            super(4, continuation);
        }

        public final Object a(com.disney.wdpro.support.bottombar.w wVar, boolean z, int i, Continuation<? super com.disney.wdpro.support.bottombar.w> continuation) {
            w wVar2 = new w(continuation);
            wVar2.L$0 = wVar;
            wVar2.Z$0 = z;
            wVar2.I$0 = i;
            return wVar2.invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return a((com.disney.wdpro.support.bottombar.w) obj, ((Boolean) obj2).booleanValue(), ((Number) obj3).intValue(), (Continuation) obj4);
        }

        public final Object invokeSuspend(Object obj) {
            int i;
            ArrayList arrayList;
            com.disney.wdpro.support.bottombar.w wVar = (com.disney.wdpro.support.bottombar.w) this.L$0;
            boolean z = this.Z$0;
            int i2 = this.I$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List listB = wVar.b();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
            for (Iterator it = listB.iterator(); it.hasNext(); it = it) {
                k0 k0VarB = (k0) it.next();
                if (Intrinsics.areEqual(k0VarB.e(), q0.TAB_TYPE_MORE)) {
                    Integer numBoxInt = Boxing.boxInt(i2);
                    if (!(numBoxInt.intValue() > 0)) {
                        numBoxInt = null;
                    }
                    i = i2;
                    arrayList = arrayList2;
                    k0VarB = k0.b(k0VarB, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, z, numBoxInt, (String) null, (String) null, (Function0) null, (Function0) null, (Pair) null, false, false, 32575, (Object) null);
                } else {
                    i = i2;
                    arrayList = arrayList2;
                }
                arrayList.add(k0VarB);
                arrayList2 = arrayList;
                i2 = i;
            }
            return wVar.a(arrayList2);
        }
    }

    @Inject
    public q0(@NotNull Context context, @NotNull x xVar, @NotNull o oVar, @NotNull Optional<b0> optional, @NotNull n nVar, @NotNull r rVar, @NotNull FlagFilter flagFilter, @NotNull u uVar, @Named("ioDispatcher") @NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(xVar, "searchConfig");
        Intrinsics.checkNotNullParameter(oVar, "homeFragmentProvider");
        Intrinsics.checkNotNullParameter(optional, "tripsFragmentProvider");
        Intrinsics.checkNotNullParameter(nVar, "featureMenuFragmentProvider");
        Intrinsics.checkNotNullParameter(rVar, "globalNavRepository");
        Intrinsics.checkNotNullParameter(flagFilter, "flagFilter");
        Intrinsics.checkNotNullParameter(uVar, "badgeCounterViewModel");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        this.context = context;
        this.searchConfig = xVar;
        this.homeFragmentProvider = oVar;
        this.tripsFragmentProvider = optional;
        this.featureMenuFragmentProvider = nVar;
        this.globalNavRepository = rVar;
        this.flagFilter = flagFilter;
        this.badgeCounterViewModel = uVar;
        d0<com.disney.wdpro.support.bottombar.w> d0VarA = s0.a((Object) null);
        this._staticConfiguration = d0VarA;
        p0 p0VarA = kotlinx.coroutines.q0.a(l0Var.plus(b3.b((f2) null, 1, (Object) null)));
        this.scope = p0VarA;
        i.d(p0VarA, (CoroutineContext) null, (r0) null, new a(null), 3, (Object) null);
        this._combinedConfiguration = k.e0(k.n(k.A(d0VarA), q.a(uVar.K()), q.a(uVar.N()), new w(null)), p0VarA, n0.a.c(), new com.disney.wdpro.support.bottombar.w(CollectionsKt.emptyList()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Fragment A(q0 q0Var) {
        return q0Var.featureMenuFragmentProvider.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry B(q0 q0Var) {
        return q0Var.n();
    }

    private final IntentNavigationEntry n() {
        IntentNavigationEntry.b bVarQ = new IntentNavigationEntry.b(new Intent(this.context, (Class<?>) FinderActivity.class)).o().q();
        int i = s6.do_nothing;
        IntentNavigationEntry intentNavigationEntryM = bVarQ.withAnimations(new NavigationEntry.b(i, i)).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.disney.wdpro.support.bottombar.w p() {
        g gVarA = this.globalNavRepository.a();
        if (!gVarA.z0() || gVarA.isEmpty()) {
            gVarA.z0();
            gVarA.isEmpty();
            return new com.disney.wdpro.support.bottombar.w(CollectionsKt.emptyList());
        }
        GlobalNavDTO globalNavDTO = (GlobalNavDTO) CollectionsKt.firstOrNull(gVarA);
        if (globalNavDTO == null) {
            return new com.disney.wdpro.support.bottombar.w(CollectionsKt.emptyList());
        }
        List tabs = globalNavDTO.getTabs();
        if (tabs == null) {
            tabs = CollectionsKt.emptyList();
        }
        List<GlobalNavTabDTO> listFilter = this.flagFilter.filter(tabs, new Function1() { // from class: com.disney.wdpro.park.di.f0
            public final Object invoke(Object obj) {
                return q0.q((GlobalNavTabDTO) obj);
            }
        });
        ArrayList arrayList = new ArrayList();
        for (GlobalNavTabDTO globalNavTabDTO : listFilter) {
            k0 k0VarR = r(globalNavTabDTO);
            if (k0VarR == null) {
                globalNavTabDTO.getType();
            }
            if (k0VarR != null) {
                arrayList.add(k0VarR);
            }
        }
        return arrayList.isEmpty() ? new com.disney.wdpro.support.bottombar.w(CollectionsKt.emptyList()) : new com.disney.wdpro.support.bottombar.w(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String q(GlobalNavTabDTO globalNavTabDTO) {
        Intrinsics.checkNotNullParameter(globalNavTabDTO, "tab");
        return "Tab " + globalNavTabDTO.getType();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:60:0x0127 A[LOOP:1: B:58:0x0121->B:60:0x0127, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x0144  */
    /* JADX WARN: Code duplicated, block: B:64:0x0147  */
    /* JADX WARN: Code duplicated, block: B:67:0x0150  */
    /* JADX WARN: Code duplicated, block: B:68:0x0155  */
    /* JADX WARN: Code duplicated, block: B:71:0x015c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0161  */
    /* JADX WARN: Code duplicated, block: B:75:0x0192  */
    /* JADX WARN: Code duplicated, block: B:76:0x0198  */
    /* JADX WARN: Code duplicated, block: B:79:0x019f  */
    /* JADX WARN: Code duplicated, block: B:82:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00ea A[SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final k0 r(GlobalNavTabDTO dto) {
        Pair pair;
        String localImageType;
        DynamicAnalyticsDTO analytics;
        Pair pair2;
        ImageDTO selectedImage;
        String src;
        ImageDTO unselectedImage;
        String src2;
        LabelDTO hasNotificationSingular;
        String text;
        Boolean boolIsDefault;
        boolean zBooleanValue;
        String state;
        Pair pair3;
        Map data;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        String type = dto.getType();
        LabelDTO label = dto.getLabel();
        String text2 = label != null ? label.getText() : null;
        if (type == null || text2 == null) {
            return null;
        }
        switch (type.hashCode()) {
            case -1309148525:
                if (type.equals("explore")) {
                    pair = new Pair(new Function0() { // from class: com.disney.wdpro.park.di.n0
                        public final Object invoke() {
                            return q0.y(this.a);
                        }
                    }, new Function0() { // from class: com.disney.wdpro.park.di.o0
                        public final Object invoke() {
                            return q0.z(this.a);
                        }
                    });
                    Function0 function0 = (Function0) pair.component1();
                    Function0 function1 = (Function0) pair.component2();
                    localImageType = dto.getLocalImageType();
                    if (localImageType == null) {
                        localImageType = type;
                    }
                    analytics = dto.getAnalytics();
                    if (analytics != null) {
                        state = analytics.getState();
                        if (state == null) {
                            pair3 = null;
                        } else {
                            if (state.length() <= 0) {
                                state = null;
                            }
                            if (state != null) {
                                data = analytics.getData();
                                if (data == null) {
                                    data = MapsKt.emptyMap();
                                }
                                linkedHashMap = new LinkedHashMap();
                                for (Map.Entry entry : data.entrySet()) {
                                    if (((String) entry.getValue()) != null) {
                                        linkedHashMap.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                    Object key = entry2.getKey();
                                    Object value = entry2.getValue();
                                    Intrinsics.checkNotNull(value);
                                    linkedHashMap2.put(key, (String) value);
                                }
                                pair3 = new Pair(state, linkedHashMap2);
                            } else {
                                pair3 = null;
                            }
                        }
                        pair2 = pair3;
                    } else {
                        pair2 = null;
                    }
                    selectedImage = dto.getSelectedImage();
                    if (selectedImage != null) {
                        src = selectedImage.getSrc();
                    } else {
                        src = null;
                    }
                    unselectedImage = dto.getUnselectedImage();
                    if (unselectedImage != null) {
                        src2 = unselectedImage.getSrc();
                    } else {
                        src2 = null;
                    }
                    String str = "global-nav-icons/" + localImageType + "_selected.png";
                    String str2 = "global-nav-icons/" + localImageType + "_unselected.png";
                    hasNotificationSingular = dto.getHasNotificationSingular();
                    if (hasNotificationSingular != null) {
                        text = hasNotificationSingular.getText();
                    } else {
                        text = null;
                    }
                    LabelDTO hasNotificationPlural = dto.getHasNotificationPlural();
                    String text3 = hasNotificationPlural != null ? hasNotificationPlural.getText() : null;
                    boolIsDefault = dto.isDefault();
                    if (boolIsDefault != null) {
                        zBooleanValue = boolIsDefault.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    return new k0(type, text2, src, src2, str, str2, false, (Integer) null, text, text3, function1, function0, pair2, zBooleanValue, true, 192, (DefaultConstructorMarker) null);
                }
                return null;
            case -1274447834:
                if (type.equals(TAB_TYPE_FINDER)) {
                    pair = new Pair(new Function0() { // from class: com.disney.wdpro.park.di.l0
                        public final Object invoke() {
                            return q0.w();
                        }
                    }, new Function0() { // from class: com.disney.wdpro.park.di.m0
                        public final Object invoke() {
                            return q0.x(this.a);
                        }
                    });
                    Function0 function2 = (Function0) pair.component1();
                    Function0 function3 = (Function0) pair.component2();
                    localImageType = dto.getLocalImageType();
                    if (localImageType == null) {
                        localImageType = type;
                    }
                    analytics = dto.getAnalytics();
                    if (analytics != null) {
                        state = analytics.getState();
                        if (state == null) {
                            pair3 = null;
                        } else {
                            if (state.length() <= 0) {
                                state = null;
                            }
                            if (state != null) {
                                data = analytics.getData();
                                if (data == null) {
                                    data = MapsKt.emptyMap();
                                }
                                linkedHashMap = new LinkedHashMap();
                                while (r4.hasNext()) {
                                    if (((String) entry.getValue()) != null) {
                                        linkedHashMap.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                                while (r6.hasNext()) {
                                    Object key2 = entry2.getKey();
                                    Object value2 = entry2.getValue();
                                    Intrinsics.checkNotNull(value2);
                                    linkedHashMap2.put(key2, (String) value2);
                                }
                                pair3 = new Pair(state, linkedHashMap2);
                            } else {
                                pair3 = null;
                            }
                        }
                        pair2 = pair3;
                    } else {
                        pair2 = null;
                    }
                    selectedImage = dto.getSelectedImage();
                    if (selectedImage != null) {
                        src = selectedImage.getSrc();
                    } else {
                        src = null;
                    }
                    unselectedImage = dto.getUnselectedImage();
                    if (unselectedImage != null) {
                        src2 = unselectedImage.getSrc();
                    } else {
                        src2 = null;
                    }
                    String str3 = "global-nav-icons/" + localImageType + "_selected.png";
                    String str4 = "global-nav-icons/" + localImageType + "_unselected.png";
                    hasNotificationSingular = dto.getHasNotificationSingular();
                    if (hasNotificationSingular != null) {
                        text = hasNotificationSingular.getText();
                    } else {
                        text = null;
                    }
                    LabelDTO hasNotificationPlural2 = dto.getHasNotificationPlural();
                    String text4 = hasNotificationPlural2 != null ? hasNotificationPlural2.getText() : null;
                    boolIsDefault = dto.isDefault();
                    if (boolIsDefault != null) {
                        zBooleanValue = boolIsDefault.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    return new k0(type, text2, src, src2, str3, str4, false, (Integer) null, text, text4, function3, function2, pair2, zBooleanValue, true, 192, (DefaultConstructorMarker) null);
                }
                return null;
            case 3208415:
                if (type.equals(TAB_TYPE_HOME)) {
                    pair = new Pair(new Function0() { // from class: com.disney.wdpro.park.di.h0
                        public final Object invoke() {
                            return q0.s(this.a);
                        }
                    }, new Function0() { // from class: com.disney.wdpro.park.di.i0
                        public final Object invoke() {
                            return q0.t(this.a);
                        }
                    });
                    Function0 function4 = (Function0) pair.component1();
                    Function0 function5 = (Function0) pair.component2();
                    localImageType = dto.getLocalImageType();
                    if (localImageType == null) {
                        localImageType = type;
                    }
                    analytics = dto.getAnalytics();
                    if (analytics != null) {
                        state = analytics.getState();
                        if (state == null) {
                            pair3 = null;
                        } else {
                            if (state.length() <= 0) {
                                state = null;
                            }
                            if (state != null) {
                                data = analytics.getData();
                                if (data == null) {
                                    data = MapsKt.emptyMap();
                                }
                                linkedHashMap = new LinkedHashMap();
                                while (r4.hasNext()) {
                                    if (((String) entry.getValue()) != null) {
                                        linkedHashMap.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                                while (r6.hasNext()) {
                                    Object key3 = entry2.getKey();
                                    Object value3 = entry2.getValue();
                                    Intrinsics.checkNotNull(value3);
                                    linkedHashMap2.put(key3, (String) value3);
                                }
                                pair3 = new Pair(state, linkedHashMap2);
                            } else {
                                pair3 = null;
                            }
                        }
                        pair2 = pair3;
                    } else {
                        pair2 = null;
                    }
                    selectedImage = dto.getSelectedImage();
                    if (selectedImage != null) {
                        src = selectedImage.getSrc();
                    } else {
                        src = null;
                    }
                    unselectedImage = dto.getUnselectedImage();
                    if (unselectedImage != null) {
                        src2 = unselectedImage.getSrc();
                    } else {
                        src2 = null;
                    }
                    String str5 = "global-nav-icons/" + localImageType + "_selected.png";
                    String str6 = "global-nav-icons/" + localImageType + "_unselected.png";
                    hasNotificationSingular = dto.getHasNotificationSingular();
                    if (hasNotificationSingular != null) {
                        text = hasNotificationSingular.getText();
                    } else {
                        text = null;
                    }
                    LabelDTO hasNotificationPlural3 = dto.getHasNotificationPlural();
                    String text5 = hasNotificationPlural3 != null ? hasNotificationPlural3.getText() : null;
                    boolIsDefault = dto.isDefault();
                    if (boolIsDefault != null) {
                        zBooleanValue = boolIsDefault.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    return new k0(type, text2, src, src2, str5, str6, false, (Integer) null, text, text5, function5, function4, pair2, zBooleanValue, true, 192, (DefaultConstructorMarker) null);
                }
                return null;
            case 3357525:
                if (type.equals(TAB_TYPE_MORE)) {
                    pair = new Pair(new Function0() { // from class: com.disney.wdpro.park.di.p0
                        public final Object invoke() {
                            return q0.A(this.a);
                        }
                    }, new Function0() { // from class: com.disney.wdpro.park.di.g0
                        public final Object invoke() {
                            return q0.B(this.a);
                        }
                    });
                    Function0 function6 = (Function0) pair.component1();
                    Function0 function7 = (Function0) pair.component2();
                    localImageType = dto.getLocalImageType();
                    if (localImageType == null) {
                        localImageType = type;
                    }
                    analytics = dto.getAnalytics();
                    if (analytics != null) {
                        state = analytics.getState();
                        if (state == null) {
                            pair3 = null;
                        } else {
                            if (state.length() <= 0) {
                                state = null;
                            }
                            if (state != null) {
                                data = analytics.getData();
                                if (data == null) {
                                    data = MapsKt.emptyMap();
                                }
                                linkedHashMap = new LinkedHashMap();
                                while (r4.hasNext()) {
                                    if (((String) entry.getValue()) != null) {
                                        linkedHashMap.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                                while (r6.hasNext()) {
                                    Object key4 = entry2.getKey();
                                    Object value4 = entry2.getValue();
                                    Intrinsics.checkNotNull(value4);
                                    linkedHashMap2.put(key4, (String) value4);
                                }
                                pair3 = new Pair(state, linkedHashMap2);
                            } else {
                                pair3 = null;
                            }
                        }
                        pair2 = pair3;
                    } else {
                        pair2 = null;
                    }
                    selectedImage = dto.getSelectedImage();
                    if (selectedImage != null) {
                        src = selectedImage.getSrc();
                    } else {
                        src = null;
                    }
                    unselectedImage = dto.getUnselectedImage();
                    if (unselectedImage != null) {
                        src2 = unselectedImage.getSrc();
                    } else {
                        src2 = null;
                    }
                    String str7 = "global-nav-icons/" + localImageType + "_selected.png";
                    String str8 = "global-nav-icons/" + localImageType + "_unselected.png";
                    hasNotificationSingular = dto.getHasNotificationSingular();
                    if (hasNotificationSingular != null) {
                        text = hasNotificationSingular.getText();
                    } else {
                        text = null;
                    }
                    LabelDTO hasNotificationPlural4 = dto.getHasNotificationPlural();
                    String text6 = hasNotificationPlural4 != null ? hasNotificationPlural4.getText() : null;
                    boolIsDefault = dto.isDefault();
                    if (boolIsDefault != null) {
                        zBooleanValue = boolIsDefault.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    return new k0(type, text2, src, src2, str7, str8, false, (Integer) null, text, text6, function7, function6, pair2, zBooleanValue, true, 192, (DefaultConstructorMarker) null);
                }
                return null;
            case 3568677:
                if (!type.equals(TAB_TYPE_TRIP) || !this.tripsFragmentProvider.isPresent()) {
                    return null;
                }
                pair = new Pair(new Function0() { // from class: com.disney.wdpro.park.di.j0
                    public final Object invoke() {
                        return q0.u(this.a);
                    }
                }, new Function0() { // from class: com.disney.wdpro.park.di.k0
                    public final Object invoke() {
                        return q0.v(this.a);
                    }
                });
                Function0 function8 = (Function0) pair.component1();
                Function0 function9 = (Function0) pair.component2();
                localImageType = dto.getLocalImageType();
                if (localImageType == null) {
                    localImageType = type;
                }
                analytics = dto.getAnalytics();
                if (analytics != null) {
                    state = analytics.getState();
                    if (state == null) {
                        pair3 = null;
                    } else {
                        if (state.length() <= 0) {
                            state = null;
                        }
                        if (state != null) {
                            data = analytics.getData();
                            if (data == null) {
                                data = MapsKt.emptyMap();
                            }
                            linkedHashMap = new LinkedHashMap();
                            while (r4.hasNext()) {
                                if (((String) entry.getValue()) != null) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                            while (r6.hasNext()) {
                                Object key5 = entry2.getKey();
                                Object value5 = entry2.getValue();
                                Intrinsics.checkNotNull(value5);
                                linkedHashMap2.put(key5, (String) value5);
                            }
                            pair3 = new Pair(state, linkedHashMap2);
                        } else {
                            pair3 = null;
                        }
                    }
                    pair2 = pair3;
                } else {
                    pair2 = null;
                }
                selectedImage = dto.getSelectedImage();
                if (selectedImage != null) {
                    src = selectedImage.getSrc();
                } else {
                    src = null;
                }
                unselectedImage = dto.getUnselectedImage();
                if (unselectedImage != null) {
                    src2 = unselectedImage.getSrc();
                } else {
                    src2 = null;
                }
                String str9 = "global-nav-icons/" + localImageType + "_selected.png";
                String str10 = "global-nav-icons/" + localImageType + "_unselected.png";
                hasNotificationSingular = dto.getHasNotificationSingular();
                if (hasNotificationSingular != null) {
                    text = hasNotificationSingular.getText();
                } else {
                    text = null;
                }
                LabelDTO hasNotificationPlural5 = dto.getHasNotificationPlural();
                String text7 = hasNotificationPlural5 != null ? hasNotificationPlural5.getText() : null;
                boolIsDefault = dto.isDefault();
                if (boolIsDefault != null) {
                    zBooleanValue = boolIsDefault.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                return new k0(type, text2, src, src2, str9, str10, false, (Integer) null, text, text7, function9, function8, pair2, zBooleanValue, true, 192, (DefaultConstructorMarker) null);
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Fragment s(q0 q0Var) {
        return q0Var.homeFragmentProvider.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry t(q0 q0Var) {
        return q0Var.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Fragment u(q0 q0Var) {
        return q0Var.tripsFragmentProvider.get().a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry v(q0 q0Var) {
        return q0Var.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.facilityui.fragments.f2 w() {
        return com.disney.wdpro.facilityui.fragments.f2.a.b(com.disney.wdpro.facilityui.fragments.f2.Companion, "FinderMap", (String) null, false, 6, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry x(q0 q0Var) {
        return q0Var.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Fragment y(q0 q0Var) {
        return q0Var.searchConfig.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry z(q0 q0Var) {
        return q0Var.n();
    }

    @NotNull
    public zm0.i<com.disney.wdpro.support.bottombar.w> getConfiguration() {
        return this._combinedConfiguration;
    }

    @NotNull
    public final com.disney.wdpro.support.bottombar.w o() {
        return (com.disney.wdpro.support.bottombar.w) this._combinedConfiguration.getValue();
    }
}
