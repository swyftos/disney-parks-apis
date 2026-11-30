package com.disney.hkdlcore.viewmodels;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import androidx.lifecycle.u1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.analytics.AnalyticsTracker;
import com.disney.hkdlcore.di.HKDLCoreComponent;
import com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.di.managers.HKDLCoreManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ln0.d0;
import ln0.s0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001.B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0011\u001a\u00020\u00102\u001e\u0010\u000f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r0\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR2\u0010 \u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r0\f0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R5\u0010#\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r0\f0\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R,\u0010(\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R)\u0010-\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r0*8F¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/disney/hkdlcore/viewmodels/TextIconListViewModel;", "Landroidx/lifecycle/r1;", "Landroid/content/Context;", "applicationContext", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "commonResourceManager", "Lcom/disney/hkdlcore/di/managers/HKDLCoreManager;", "coreResourceManager", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "analyticsTracker", "<init>", "(Landroid/content/Context;Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;Lcom/disney/hkdlcore/di/managers/HKDLCoreManager;Lcom/disney/hkdlcore/analytics/AnalyticsTracker;)V", C4Constants.LogDomain.DEFAULT, "Lkotlin/Triple;", C4Constants.LogDomain.DEFAULT, "list", C4Constants.LogDomain.DEFAULT, "updateList", "(Ljava/util/List;)V", C4Constants.LogDomain.DEFAULT, "index", "onClick", "(I)V", "Landroid/content/Context;", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "getCommonResourceManager", "()Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "Lcom/disney/hkdlcore/di/managers/HKDLCoreManager;", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "getAnalyticsTracker", "()Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "Lln0/d0;", "_textIconList", "Lln0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "textIconList", "Lkotlinx/coroutines/flow/StateFlow;", "getTextIconList", "()Lkotlinx/coroutines/flow/StateFlow;", "Lkn0/g;", "_onClickTextIconEvent", "Lkn0/g;", "Lln0/i;", "getOnClickTextIconEvent", "()Lln0/i;", "onClickTextIconEvent", "Companion", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nTextIconListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextIconListViewModel.kt\ncom/disney/hkdlcore/viewmodels/TextIconListViewModel\n+ 2 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,67:1\n32#2:68\n69#2,2:69\n*S KotlinDebug\n*F\n+ 1 TextIconListViewModel.kt\ncom/disney/hkdlcore/viewmodels/TextIconListViewModel\n*L\n28#1:68\n29#1:69,2\n*E\n"})
public final class TextIconListViewModel extends r1 {
    private static final u1.c Factory;
    private final kn0.g<Triple<String, String, String>> _onClickTextIconEvent;
    private final d0<List<Triple<String, String, String>>> _textIconList;
    private final AnalyticsTracker analyticsTracker;
    private final Context applicationContext;
    private final HKDLCommonResourceManager commonResourceManager;
    private final HKDLCoreManager coreResourceManager;
    private final StateFlow<List<Triple<String, String, String>>> textIconList;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/hkdlcore/viewmodels/TextIconListViewModel$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroidx/lifecycle/u1$c;", "Factory", "Landroidx/lifecycle/u1$c;", "getFactory", "()Landroidx/lifecycle/u1$c;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final u1.c getFactory() {
            return TextIconListViewModel.Factory;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlcore.viewmodels.TextIconListViewModel$onClick$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlcore.viewmodels.TextIconListViewModel$onClick$1", f = "TextIconListViewModel.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $index;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$index = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TextIconListViewModel.this.new AnonymousClass1(this.$index, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kn0.g gVar = TextIconListViewModel.this._onClickTextIconEvent;
                Object obj2 = ((List) TextIconListViewModel.this._textIconList.getValue()).get(this.$index);
                this.label = 1;
                if (gVar.o(obj2, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.hkdlcore.viewmodels.TextIconListViewModel$updateList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlcore.viewmodels.TextIconListViewModel$updateList$1", f = "TextIconListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C03321 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Triple<String, String, String>> $list;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03321(List<Triple<String, String, String>> list, Continuation<? super C03321> continuation) {
            super(2, continuation);
            this.$list = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TextIconListViewModel.this.new C03321(this.$list, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TextIconListViewModel.this._textIconList.setValue(this.$list);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        t5.c cVar = new t5.c();
        cVar.a(Reflection.getOrCreateKotlinClass(TextIconListViewModel.class), new Function1() { // from class: com.disney.hkdlcore.viewmodels.n
            public final Object invoke(Object obj) {
                return TextIconListViewModel.Factory$lambda$0$0((t5.a) obj);
            }
        });
        Factory = cVar.b();
    }

    public TextIconListViewModel(Context context, HKDLCommonResourceManager hKDLCommonResourceManager, HKDLCoreManager hKDLCoreManager, AnalyticsTracker analyticsTracker) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(hKDLCommonResourceManager, "commonResourceManager");
        Intrinsics.checkNotNullParameter(hKDLCoreManager, "coreResourceManager");
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        this.applicationContext = context;
        this.commonResourceManager = hKDLCommonResourceManager;
        this.coreResourceManager = hKDLCoreManager;
        this.analyticsTracker = analyticsTracker;
        d0<List<Triple<String, String, String>>> d0VarA = s0.a(CollectionsKt.emptyList());
        this._textIconList = d0VarA;
        this.textIconList = d0VarA;
        this._onClickTextIconEvent = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextIconListViewModel Factory$lambda$0$0(t5.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "$this$initializer");
        Object objA = aVar.a(u1.a.e);
        if (objA == null) {
            throw new IllegalStateException("Required value was null.");
        }
        po.b bVar = (Application) objA;
        Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
        po.a aVarS = bVar.s();
        Object applicationContext = bVar.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider");
        HKDLCoreComponent hKDLCoreComponent = ((HKDLCoreComponentProvider) applicationContext).getHKDLCoreComponent();
        Context applicationContext2 = bVar.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        return new TextIconListViewModel(applicationContext2, hKDLCoreComponent.manager().getCommonResource(), hKDLCoreComponent.manager(), new AnalyticsTracker(aVarS.c()));
    }

    public final AnalyticsTracker getAnalyticsTracker() {
        return this.analyticsTracker;
    }

    public final HKDLCommonResourceManager getCommonResourceManager() {
        return this.commonResourceManager;
    }

    public final ln0.i<Triple<String, String, String>> getOnClickTextIconEvent() {
        return ln0.k.W(this._onClickTextIconEvent);
    }

    public final StateFlow<List<Triple<String, String, String>>> getTextIconList() {
        return this.textIconList;
    }

    public final void onClick(int index) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(index, null), 3, (Object) null);
    }

    public final void updateList(List<Triple<String, String, String>> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C03321(list, null), 3, (Object) null);
    }
}
