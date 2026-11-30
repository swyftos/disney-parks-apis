package com.disney.wdpro.tangram;

import android.content.Context;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.location.BDLocation;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.viewModel.TangramViewModel;
import com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter;
import com.disney.wdpro.tangram.core.service.CoroutinesManager;
import com.disney.wdpro.tangram.core.service.ServiceManager;
import com.disney.wdpro.tangram.dataparser.DataParser;
import com.disney.wdpro.tangram.dataparser.IAdapterBuilder;
import com.disney.wdpro.tangram.support.ClickEventsSupport;
import com.disney.wdpro.tangram.support.TrackEventsSupport;
import com.disney.wdpro.tangram.vlayout.LayoutViewFactory;
import com.disney.wdpro.tangram.vlayout.VirtualLayoutManager;
import com.disney.wdpro.tangram.vlayout.extend.InnerRecycledViewPool;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u00032\u00020\u0004B7\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u0004J\u000e\u0010 \u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010:\u001a\u00020\u001f2\u0006\u0010;\u001a\u00020&H\u0016J\b\u0010<\u001a\u00020\u001fH\u0016J\b\u0010=\u001a\u00020\u001fH\u0002J\b\u0010>\u001a\u00020\u001fH\u0016J\u001a\u0010?\u001a\u00020\u001f2\u0010\u0010@\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010B\u0018\u00010AH\u0017J \u0010C\u001a\u00020\u001f2\u000e\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010B0A2\u0006\u0010D\u001a\u00020EH\u0002J(\u0010F\u001a\b\u0012\u0004\u0012\u00028\u00000A2\u0012\u0010G\u001a\n\u0012\u0006\b\u0001\u0012\u00020B0H\"\u00020BH\u0086@¢\u0006\u0002\u0010IJ\u0016\u0010J\u001a\u00020\u001f2\f\u0010K\u001a\b\u0012\u0004\u0012\u00028\u00000AH\u0017J\u0014\u0010L\u001a\u00020\u001f2\f\u0010K\u001a\b\u0012\u0004\u0012\u00028\u00000AJ\u001c\u0010M\u001a\u00020\u001f2\u0006\u0010N\u001a\u00020O2\f\u0010K\u001a\b\u0012\u0004\u0012\u00028\u00000AJ\u0010\u0010P\u001a\u0004\u0018\u00010\u001fH\u0086@¢\u0006\u0002\u0010QJ)\u0010R\u001a\u00020\u001f\"\u0004\b\u0002\u0010S2\f\u0010T\u001a\b\u0012\u0004\u0012\u0002HS0#2\u0006\u0010U\u001a\u0002HSH\u0016¢\u0006\u0002\u0010VJ#\u0010W\u001a\u0004\u0018\u0001HS\"\u0004\b\u0002\u0010S2\f\u0010T\u001a\b\u0012\u0004\u0012\u0002HS0#H\u0016¢\u0006\u0002\u0010XJ\b\u0010Y\u001a\u00020ZH\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010!\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030#\u0012\u0004\u0012\u00020$0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010'\u001a\u0004\u0018\u00010&2\b\u0010%\u001a\u0004\u0018\u00010&@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001b\u00100\u001a\u0002018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\u0015\u001a\u0004\b2\u00103R\u001c\u00105\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u00107\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001068F¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006["}, d2 = {"Lcom/disney/wdpro/tangram/BaseTangramEngine;", "C", NBSSpanMetricUnit.Byte, "Lcom/disney/wdpro/tangram/core/service/ServiceManager;", "Landroidx/lifecycle/LifecycleOwner;", "context", "Landroid/content/Context;", "mDataParser", "Lcom/disney/wdpro/tangram/dataparser/DataParser;", "mAdapterBuilder", "Lcom/disney/wdpro/tangram/dataparser/IAdapterBuilder;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/tangram/dataparser/DataParser;Lcom/disney/wdpro/tangram/dataparser/IAdapterBuilder;)V", "getContext", "()Landroid/content/Context;", "lifecycleOwner", "observable", "Landroidx/lifecycle/LifecycleObserver;", "getObservable", "()Landroidx/lifecycle/LifecycleObserver;", "observable$delegate", "Lkotlin/Lazy;", "refreshJob", "Lkotlinx/coroutines/Job;", "viewModel", "Lcom/disney/wdpro/tangram/config/viewModel/TangramViewModel;", "getViewModel", "()Lcom/disney/wdpro/tangram/config/viewModel/TangramViewModel;", "setViewModel", "(Lcom/disney/wdpro/tangram/config/viewModel/TangramViewModel;)V", "bindLifecycleOwner", "", "bindViewModel", "mServices", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/Class;", "", UIProperty.action_value, "Landroidx/recyclerview/widget/RecyclerView;", "contentView", "getContentView", "()Landroidx/recyclerview/widget/RecyclerView;", "workerDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "getWorkerDispatcher", "()Lkotlinx/coroutines/CoroutineDispatcher;", "setWorkerDispatcher", "(Lkotlinx/coroutines/CoroutineDispatcher;)V", "virtualLayoutManager", "Lcom/disney/wdpro/tangram/vlayout/VirtualLayoutManager;", "getVirtualLayoutManager", "()Lcom/disney/wdpro/tangram/vlayout/VirtualLayoutManager;", "virtualLayoutManager$delegate", "_groupBasicAdapter", "Lcom/disney/wdpro/tangram/core/adapter/GroupBasicAdapter;", "groupBasicAdapter", "getGroupBasicAdapter", "()Lcom/disney/wdpro/tangram/core/adapter/GroupBasicAdapter;", "bindView", "recyclerView", "unbindView", "clearContentView", "destroy", "setListDataAsync", "segmentBeanList", "", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "refreshDataAsync", "contextScope", "Lkotlinx/coroutines/CoroutineScope;", "parseGroupAsync", "segmentBeans", "", "([Lcom/disney/wdpro/tangram/config/model/SegmentBean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setData", "data", "appendData", "replaceData", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "loadFromCache", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "register", "S", "type", NotificationCompat.CATEGORY_SERVICE, "(Ljava/lang/Class;Ljava/lang/Object;)V", "getService", "(Ljava/lang/Class;)Ljava/lang/Object;", "getLifecycle", "Landroidx/lifecycle/Lifecycle;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class BaseTangramEngine<C, B> implements ServiceManager, LifecycleOwner {
    private GroupBasicAdapter<C, B> _groupBasicAdapter;
    private RecyclerView contentView;
    private final Context context;
    private LifecycleOwner lifecycleOwner;
    private final IAdapterBuilder<C, B> mAdapterBuilder;
    private final DataParser<C, B> mDataParser;
    private final ConcurrentHashMap<Class<?>, Object> mServices;

    /* JADX INFO: renamed from: observable$delegate, reason: from kotlin metadata */
    private final Lazy observable;
    private Job refreshJob;
    public TangramViewModel viewModel;

    /* JADX INFO: renamed from: virtualLayoutManager$delegate, reason: from kotlin metadata */
    private final Lazy virtualLayoutManager;
    private CoroutineDispatcher workerDispatcher;

    /* JADX INFO: renamed from: com.disney.wdpro.tangram.BaseTangramEngine$loadFromCache$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram.BaseTangramEngine$loadFromCache$2", f = "BaseTangramEngine.kt", l = {209, 210, 211, 212}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ BaseTangramEngine<C, B> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(BaseTangramEngine<C, B> baseTangramEngine, Continuation continuation) {
            super(2, continuation);
            this.this$0 = baseTangramEngine;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x005b  */
        /* JADX WARN: Code duplicated, block: B:26:0x0067  */
        /* JADX WARN: Code duplicated, block: B:29:0x0070  */
        /* JADX WARN: Code duplicated, block: B:31:0x007c  */
        /* JADX WARN: Code duplicated, block: B:36:0x0088 A[RETURN] */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0082, code lost:
        
            if (r7.loadFromCache(r6) == r0) goto L33;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L2e
                if (r1 == r5) goto L2a
                if (r1 == r4) goto L26
                if (r1 == r3) goto L22
                if (r1 != r2) goto L19
                kotlin.ResultKt.throwOnFailure(r7)
                goto L85
            L19:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L22:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L70
            L26:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L5b
            L2a:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L46
            L2e:
                kotlin.ResultKt.throwOnFailure(r7)
                com.disney.wdpro.tangram.BaseTangramEngine<C, B> r7 = r6.this$0
                java.lang.Class<com.disney.wdpro.tangram.core.service.SourceDataManager> r1 = com.disney.wdpro.tangram.core.service.SourceDataManager.class
                java.lang.Object r7 = r7.getService(r1)
                com.disney.wdpro.tangram.core.service.SourceDataManager r7 = (com.disney.wdpro.tangram.core.service.SourceDataManager) r7
                if (r7 == 0) goto L46
                r6.label = r5
                java.lang.Object r7 = r7.loadFromCache(r6)
                if (r7 != r0) goto L46
                goto L84
            L46:
                com.disney.wdpro.tangram.BaseTangramEngine<C, B> r7 = r6.this$0
                java.lang.Class<com.disney.wdpro.tangram.core.service.StyleDataManager> r1 = com.disney.wdpro.tangram.core.service.StyleDataManager.class
                java.lang.Object r7 = r7.getService(r1)
                com.disney.wdpro.tangram.core.service.StyleDataManager r7 = (com.disney.wdpro.tangram.core.service.StyleDataManager) r7
                if (r7 == 0) goto L5b
                r6.label = r4
                java.lang.Object r7 = r7.loadFromCache(r6)
                if (r7 != r0) goto L5b
                goto L84
            L5b:
                com.disney.wdpro.tangram.BaseTangramEngine<C, B> r7 = r6.this$0
                java.lang.Class<com.disney.wdpro.tangram.core.service.PageDataManager> r1 = com.disney.wdpro.tangram.core.service.PageDataManager.class
                java.lang.Object r7 = r7.getService(r1)
                com.disney.wdpro.tangram.core.service.PageDataManager r7 = (com.disney.wdpro.tangram.core.service.PageDataManager) r7
                if (r7 == 0) goto L70
                r6.label = r3
                java.lang.Object r7 = r7.loadFromCache(r6)
                if (r7 != r0) goto L70
                goto L84
            L70:
                com.disney.wdpro.tangram.BaseTangramEngine<C, B> r7 = r6.this$0
                java.lang.Class<com.disney.wdpro.tangram.core.service.TabDataManager> r1 = com.disney.wdpro.tangram.core.service.TabDataManager.class
                java.lang.Object r7 = r7.getService(r1)
                com.disney.wdpro.tangram.core.service.TabDataManager r7 = (com.disney.wdpro.tangram.core.service.TabDataManager) r7
                if (r7 == 0) goto L88
                r6.label = r2
                java.lang.Object r6 = r7.loadFromCache(r6)
                if (r6 != r0) goto L85
            L84:
                return r0
            L85:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            L88:
                r6 = 0
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.tangram.BaseTangramEngine.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.tangram.BaseTangramEngine$parseGroupAsync$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram.BaseTangramEngine", f = "BaseTangramEngine.kt", l = {173}, m = "parseGroupAsync")
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ BaseTangramEngine<C, B> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(BaseTangramEngine<C, B> baseTangramEngine, Continuation continuation) {
            super(continuation);
            this.this$0 = baseTangramEngine;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.parseGroupAsync(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.tangram.BaseTangramEngine$parseGroupAsync$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u0001H\u0002H\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u0001H\u0002H\u0002\u0018\u00010\u00040\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "C", "kotlin.jvm.PlatformType", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram.BaseTangramEngine$parseGroupAsync$2", f = "BaseTangramEngine.kt", l = {}, m = "invokeSuspend")
    static final class C04512 extends SuspendLambda implements Function2 {
        final /* synthetic */ SegmentBean[] $segmentBeans;
        int label;
        final /* synthetic */ BaseTangramEngine<C, B> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04512(BaseTangramEngine<C, B> baseTangramEngine, SegmentBean[] segmentBeanArr, Continuation continuation) {
            super(2, continuation);
            this.this$0 = baseTangramEngine;
            this.$segmentBeans = segmentBeanArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C04512(this.this$0, this.$segmentBeans, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04512) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((BaseTangramEngine) this.this$0).mDataParser.parseGroup(ArraysKt.toList(this.$segmentBeans), this.this$0);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.tangram.BaseTangramEngine$refreshDataAsync$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram.BaseTangramEngine$refreshDataAsync$1", f = "BaseTangramEngine.kt", l = {164, BDLocation.TypeServerError}, m = "invokeSuspend")
    static final class C04521 extends SuspendLambda implements Function2 {
        final /* synthetic */ Job $preRefreshJob;
        final /* synthetic */ List<SegmentBean> $segmentBeanList;
        int label;
        final /* synthetic */ BaseTangramEngine<C, B> this$0;

        /* JADX INFO: renamed from: com.disney.wdpro.tangram.BaseTangramEngine$refreshDataAsync$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.tangram.BaseTangramEngine$refreshDataAsync$1$1", f = "BaseTangramEngine.kt", l = {168}, m = "invokeSuspend")
        static final class C01651 extends SuspendLambda implements Function2 {
            final /* synthetic */ SegmentBean[] $segmentBeans;
            Object L$0;
            int label;
            final /* synthetic */ BaseTangramEngine<C, B> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01651(BaseTangramEngine<C, B> baseTangramEngine, SegmentBean[] segmentBeanArr, Continuation continuation) {
                super(2, continuation);
                this.this$0 = baseTangramEngine;
                this.$segmentBeans = segmentBeanArr;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C01651(this.this$0, this.$segmentBeans, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((C01651) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                BaseTangramEngine<C, B> baseTangramEngine;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    BaseTangramEngine<C, B> baseTangramEngine2 = this.this$0;
                    SegmentBean[] segmentBeanArr = this.$segmentBeans;
                    SegmentBean[] segmentBeanArr2 = (SegmentBean[]) Arrays.copyOf(segmentBeanArr, segmentBeanArr.length);
                    this.L$0 = baseTangramEngine2;
                    this.label = 1;
                    Object groupAsync = baseTangramEngine2.parseGroupAsync(segmentBeanArr2, this);
                    if (groupAsync == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = groupAsync;
                    baseTangramEngine = baseTangramEngine2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    baseTangramEngine = (BaseTangramEngine) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                baseTangramEngine.setData((List) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04521(Job job, List<SegmentBean> list, BaseTangramEngine<C, B> baseTangramEngine, Continuation continuation) {
            super(2, continuation);
            this.$preRefreshJob = job;
            this.$segmentBeanList = list;
            this.this$0 = baseTangramEngine;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C04521(this.$preRefreshJob, this.$segmentBeanList, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04521) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r1, r3, r6) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L5d
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1b:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L35
            L1f:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlinx.coroutines.Job r7 = r6.$preRefreshJob
                boolean r7 = r7.isActive()
                if (r7 == 0) goto L35
                kotlinx.coroutines.Job r7 = r6.$preRefreshJob
                r6.label = r3
                java.lang.Object r7 = kotlinx.coroutines.JobKt.cancelAndJoin(r7, r6)
                if (r7 != r0) goto L35
                goto L5c
            L35:
                java.util.List<com.disney.wdpro.tangram.config.model.SegmentBean> r7 = r6.$segmentBeanList
                java.lang.Iterable r7 = (java.lang.Iterable) r7
                java.util.List r7 = kotlin.collections.CollectionsKt.filterNotNull(r7)
                java.util.Collection r7 = (java.util.Collection) r7
                r1 = 0
                com.disney.wdpro.tangram.config.model.SegmentBean[] r1 = new com.disney.wdpro.tangram.config.model.SegmentBean[r1]
                java.lang.Object[] r7 = r7.toArray(r1)
                com.disney.wdpro.tangram.config.model.SegmentBean[] r7 = (com.disney.wdpro.tangram.config.model.SegmentBean[]) r7
                kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
                com.disney.wdpro.tangram.BaseTangramEngine$refreshDataAsync$1$1 r3 = new com.disney.wdpro.tangram.BaseTangramEngine$refreshDataAsync$1$1
                com.disney.wdpro.tangram.BaseTangramEngine<C, B> r4 = r6.this$0
                r5 = 0
                r3.<init>(r4, r7, r5)
                r6.label = r2
                java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r1, r3, r6)
                if (r6 != r0) goto L5d
            L5c:
                return r0
            L5d:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.tangram.BaseTangramEngine.C04521.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public BaseTangramEngine(Context context, DataParser<C, B> mDataParser, IAdapterBuilder<C, B> mAdapterBuilder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mDataParser, "mDataParser");
        Intrinsics.checkNotNullParameter(mAdapterBuilder, "mAdapterBuilder");
        this.context = context;
        this.mDataParser = mDataParser;
        this.mAdapterBuilder = mAdapterBuilder;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.observable = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.disney.wdpro.tangram.BaseTangramEngine$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return BaseTangramEngine.observable_delegate$lambda$0(this.f$0);
            }
        });
        this.refreshJob = JobKt__JobKt.Job$default(null, 1, null);
        this.mServices = new ConcurrentHashMap<>();
        this.workerDispatcher = Dispatchers.getDefault();
        this.virtualLayoutManager = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.disney.wdpro.tangram.BaseTangramEngine$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return BaseTangramEngine.virtualLayoutManager_delegate$lambda$3(this.f$0);
            }
        });
    }

    private final void clearContentView() {
        RecyclerView recyclerView = this.contentView;
        if (recyclerView != null) {
            recyclerView.setAdapter(null);
            recyclerView.setLayoutManager(null);
        }
        this.contentView = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LifecycleObserver getObservable() {
        return (LifecycleObserver) this.observable.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.disney.wdpro.tangram.BaseTangramEngine$observable$2$1] */
    public static final BaseTangramEngine$observable$2$1 observable_delegate$lambda$0(final BaseTangramEngine baseTangramEngine) {
        return new DefaultLifecycleObserver(baseTangramEngine) { // from class: com.disney.wdpro.tangram.BaseTangramEngine$observable$2$1
            final /* synthetic */ BaseTangramEngine<C, B> this$0;

            {
                this.this$0 = baseTangramEngine;
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* bridge */ /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
                super.onCreate(lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onDestroy(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                this.this$0.destroy();
                LifecycleOwner lifecycleOwner = ((BaseTangramEngine) this.this$0).lifecycleOwner;
                if (lifecycleOwner == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
                    lifecycleOwner = null;
                }
                lifecycleOwner.getLifecycle().removeObserver(this.this$0.getObservable());
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* bridge */ /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
                super.onPause(lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* bridge */ /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
                super.onResume(lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* bridge */ /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
                super.onStart(lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* bridge */ /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
                super.onStop(lifecycleOwner);
            }
        };
    }

    private final void refreshDataAsync(List<SegmentBean> segmentBeanList, CoroutineScope contextScope) {
        this.refreshJob = BuildersKt__Builders_commonKt.launch$default(contextScope, null, null, new C04521(this.refreshJob, segmentBeanList, this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VirtualLayoutManager virtualLayoutManager_delegate$lambda$3(BaseTangramEngine baseTangramEngine) {
        VirtualLayoutManager virtualLayoutManager = new VirtualLayoutManager(baseTangramEngine.context);
        virtualLayoutManager.setLayoutViewFactory(new LayoutViewFactory() { // from class: com.disney.wdpro.tangram.BaseTangramEngine$$ExternalSyntheticLambda2
            @Override // com.disney.wdpro.tangram.vlayout.LayoutViewFactory
            public final View generateLayoutView(Context context) {
                return BaseTangramEngine.virtualLayoutManager_delegate$lambda$3$lambda$2$lambda$1(context);
            }
        });
        return virtualLayoutManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View virtualLayoutManager_delegate$lambda$3$lambda$2$lambda$1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new View(context);
    }

    public final void appendData(List<? extends C> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        getGroupBasicAdapter().appendGroup(data);
    }

    public final void bindLifecycleOwner(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.lifecycleOwner = lifecycleOwner;
        lifecycleOwner.getLifecycle().addObserver(getObservable());
    }

    public void bindView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView recyclerView2 = this.contentView;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(null);
            recyclerView2.setLayoutManager(null);
        }
        if (this._groupBasicAdapter == null) {
            this._groupBasicAdapter = this.mAdapterBuilder.newAdapter(this.context, getVirtualLayoutManager(), this);
        }
        recyclerView.setLayoutManager(getVirtualLayoutManager());
        recyclerView.setRecycledViewPool(new InnerRecycledViewPool(recyclerView.getRecycledViewPool()));
        recyclerView.setAdapter(getGroupBasicAdapter());
        register(GroupBasicAdapter.class, getGroupBasicAdapter());
        register(RecyclerView.RecycledViewPool.class, recyclerView.getRecycledViewPool());
        this.contentView = recyclerView;
    }

    public final void bindViewModel(TangramViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        setViewModel(viewModel);
    }

    public void destroy() {
        clearContentView();
        ClickEventsSupport clickEventsSupport = (ClickEventsSupport) getService(ClickEventsSupport.class);
        if (clickEventsSupport != null) {
            clickEventsSupport.destroy();
        }
        TrackEventsSupport trackEventsSupport = (TrackEventsSupport) getService(TrackEventsSupport.class);
        if (trackEventsSupport != null) {
            trackEventsSupport.destroy();
        }
        CoroutinesManager coroutinesManager = (CoroutinesManager) getService(CoroutinesManager.class);
        if (coroutinesManager != null) {
            coroutinesManager.destroy();
        }
    }

    public final RecyclerView getContentView() {
        return this.contentView;
    }

    public final Context getContext() {
        return this.context;
    }

    public final GroupBasicAdapter<C, B> getGroupBasicAdapter() {
        GroupBasicAdapter<C, B> groupBasicAdapter = this._groupBasicAdapter;
        if (groupBasicAdapter != null) {
            return groupBasicAdapter;
        }
        throw new IllegalStateException("Must call bindView() first");
    }

    public Lifecycle getLifecycle() {
        LifecycleOwner lifecycleOwner = this.lifecycleOwner;
        if (lifecycleOwner == null) {
            throw new RuntimeException("Muster bind lifecycleOwner first.");
        }
        if (lifecycleOwner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
            lifecycleOwner = null;
        }
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "getLifecycle(...)");
        return lifecycle;
    }

    @Override // com.disney.wdpro.tangram.core.service.ServiceManager
    public <S> S getService(Class<S> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Object obj = this.mServices.get(type);
        if (obj == null) {
            return null;
        }
        return type.cast(obj);
    }

    public final TangramViewModel getViewModel() {
        TangramViewModel tangramViewModel = this.viewModel;
        if (tangramViewModel != null) {
            return tangramViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final VirtualLayoutManager getVirtualLayoutManager() {
        return (VirtualLayoutManager) this.virtualLayoutManager.getValue();
    }

    public final CoroutineDispatcher getWorkerDispatcher() {
        return this.workerDispatcher;
    }

    public final Object loadFromCache(Continuation continuation) {
        return SupervisorKt.supervisorScope(new AnonymousClass2(this, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object parseGroupAsync(SegmentBean[] segmentBeanArr, Continuation continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(this, continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(this, continuation);
        }
        Object objWithContext = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher coroutineDispatcher = this.workerDispatcher;
            C04512 c04512 = new C04512(this, segmentBeanArr, null);
            anonymousClass1.label = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcher, c04512, anonymousClass1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    @Override // com.disney.wdpro.tangram.core.service.ServiceManager
    public <S> void register(Class<S> type, S service) {
        Intrinsics.checkNotNullParameter(type, "type");
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = this.mServices;
        S sCast = type.cast(service);
        Intrinsics.checkNotNull(sCast, "null cannot be cast to non-null type kotlin.Any");
        concurrentHashMap.put(type, sCast);
    }

    public final void replaceData(int position, List<? extends C> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        getGroupBasicAdapter().replaceGroup(position, data);
    }

    public void setData(List<? extends C> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Object obj = this.mServices.get(MVHelper.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.tangram.MVHelper");
        ((MVHelper) obj).reset();
        getGroupBasicAdapter().setData(data);
    }

    public void setListDataAsync(List<SegmentBean> segmentBeanList) {
        if (segmentBeanList == null) {
            return;
        }
        LifecycleOwner lifecycleOwner = this.lifecycleOwner;
        if (lifecycleOwner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
            lifecycleOwner = null;
        }
        refreshDataAsync(segmentBeanList, LifecycleOwnerKt.getLifecycleScope(lifecycleOwner));
    }

    public final void setViewModel(TangramViewModel tangramViewModel) {
        Intrinsics.checkNotNullParameter(tangramViewModel, "<set-?>");
        this.viewModel = tangramViewModel;
    }

    public final synchronized void setWorkerDispatcher(CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "<set-?>");
        this.workerDispatcher = coroutineDispatcher;
    }

    public void unbindView() {
        clearContentView();
    }
}
