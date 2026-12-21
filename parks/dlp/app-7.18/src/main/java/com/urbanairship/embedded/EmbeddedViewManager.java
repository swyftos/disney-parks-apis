package com.urbanairship.embedded;

import androidx.annotation.RestrictTo;
import com.urbanairship.UALog;
import com.urbanairship.android.layout.AirshipEmbeddedViewManager;
import com.urbanairship.android.layout.EmbeddedDisplayRequest;
import com.urbanairship.android.layout.EmbeddedDisplayRequestResult;
import com.urbanairship.android.layout.display.DisplayArgs;
import com.urbanairship.android.layout.info.LayoutInfo;
import com.urbanairship.json.JsonMap;
import expo.modules.interfaces.permissions.PermissionsResponse;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JF\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017H\u0016J\u0014\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u001cH\u0017J\u0018\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0016J\u0010\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J:\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u001c2\u0006\u0010\u0010\u001a\u00020\u00052\u001a\u0010!\u001a\u0016\u0012\u0004\u0012\u00020#\u0018\u00010\"j\n\u0012\u0004\u0012\u00020#\u0018\u0001`$2\u0006\u0010%\u001a\u00020&H\u0017R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u000b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/urbanairship/embedded/EmbeddedViewManager;", "Lcom/urbanairship/android/layout/AirshipEmbeddedViewManager;", "()V", "lastViewed", "", "", "lastViewedLock", "Ljava/util/concurrent/locks/ReentrantLock;", "pending", "", "Lcom/urbanairship/android/layout/EmbeddedDisplayRequest;", "viewsFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "addPending", "", "embeddedViewId", "viewInstanceId", "priority", "", "extras", "Lcom/urbanairship/json/JsonMap;", "layoutInfoProvider", "Lkotlin/Function0;", "Lcom/urbanairship/android/layout/info/LayoutInfo;", "displayArgsProvider", "Lcom/urbanairship/android/layout/display/DisplayArgs;", "allPending", "Lkotlinx/coroutines/flow/Flow;", "dismiss", "dismissAll", "displayRequests", "Lcom/urbanairship/android/layout/EmbeddedDisplayRequestResult;", "comparator", "Ljava/util/Comparator;", "Lcom/urbanairship/embedded/AirshipEmbeddedInfo;", "Lkotlin/Comparator;", PermissionsResponse.SCOPE_KEY, "Lkotlinx/coroutines/CoroutineScope;", "urbanairship-automation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
@SourceDebugExtension({"SMAP\nEmbeddedViewManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmbeddedViewManager.kt\ncom/urbanairship/embedded/EmbeddedViewManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 4 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 5 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,145:1\n819#2:146\n847#2,2:147\n49#3:149\n51#3:153\n49#3:154\n51#3:158\n46#4:150\n51#4:152\n46#4:155\n51#4:157\n105#5:151\n105#5:156\n*S KotlinDebug\n*F\n+ 1 EmbeddedViewManager.kt\ncom/urbanairship/embedded/EmbeddedViewManager\n*L\n77#1:146\n77#1:147,2\n106#1:149\n106#1:153\n127#1:154\n127#1:158\n106#1:150\n106#1:152\n127#1:155\n127#1:157\n106#1:151\n127#1:156\n*E\n"})
public final class EmbeddedViewManager implements AirshipEmbeddedViewManager {

    @NotNull
    public static final EmbeddedViewManager INSTANCE = new EmbeddedViewManager();
    private static final Map pending = new LinkedHashMap();
    private static final MutableStateFlow viewsFlow = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
    private static final Map lastViewed = new LinkedHashMap();
    private static final ReentrantLock lastViewedLock = new ReentrantLock();

    private EmbeddedViewManager() {
    }

    @Override // com.urbanairship.android.layout.AirshipEmbeddedViewManager
    public void addPending(@NotNull final String embeddedViewId, @NotNull String viewInstanceId, int priority, @NotNull JsonMap extras, @NotNull Function0<LayoutInfo> layoutInfoProvider, @NotNull Function0<DisplayArgs> displayArgsProvider) {
        Intrinsics.checkNotNullParameter(embeddedViewId, "embeddedViewId");
        Intrinsics.checkNotNullParameter(viewInstanceId, "viewInstanceId");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(layoutInfoProvider, "layoutInfoProvider");
        Intrinsics.checkNotNullParameter(displayArgsProvider, "displayArgsProvider");
        Map map = pending;
        List list = (List) map.get(embeddedViewId);
        EmbeddedDisplayRequest embeddedDisplayRequest = new EmbeddedDisplayRequest(embeddedViewId, viewInstanceId, priority, extras, layoutInfoProvider, displayArgsProvider);
        if (list == null || list.isEmpty()) {
            map.put(embeddedViewId, CollectionsKt.listOf(embeddedDisplayRequest));
        } else {
            map.put(embeddedViewId, CollectionsKt.plus(list, embeddedDisplayRequest));
        }
        UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.embedded.EmbeddedViewManager.addPending.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder();
                sb.append("Embedded view '");
                sb.append(embeddedViewId);
                sb.append("' has ");
                List list2 = (List) EmbeddedViewManager.pending.get(embeddedViewId);
                sb.append(list2 != null ? Integer.valueOf(list2.size()) : null);
                sb.append(" pending");
                return sb.toString();
            }
        }, 1, (Object) null);
        viewsFlow.setValue(MapsKt.toMap(map));
    }

    @Override // com.urbanairship.android.layout.AirshipEmbeddedViewManager
    public void dismissAll(@NotNull final String embeddedViewId) {
        Intrinsics.checkNotNullParameter(embeddedViewId, "embeddedViewId");
        Map map = pending;
        map.put(embeddedViewId, CollectionsKt.emptyList());
        UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.embedded.EmbeddedViewManager.dismissAll.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder();
                sb.append("Embedded view '");
                sb.append(embeddedViewId);
                sb.append("' has ");
                List list = (List) EmbeddedViewManager.pending.get(embeddedViewId);
                sb.append(list != null ? Integer.valueOf(list.size()) : null);
                sb.append(" pending");
                return sb.toString();
            }
        }, 1, (Object) null);
        viewsFlow.setValue(MapsKt.toMap(map));
    }

    @Override // com.urbanairship.android.layout.AirshipEmbeddedViewManager
    public void dismiss(@NotNull final String embeddedViewId, @NotNull String viewInstanceId) {
        Intrinsics.checkNotNullParameter(embeddedViewId, "embeddedViewId");
        Intrinsics.checkNotNullParameter(viewInstanceId, "viewInstanceId");
        Map map = pending;
        List list = (List) map.get(embeddedViewId);
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(((EmbeddedDisplayRequest) obj).getViewInstanceId(), viewInstanceId)) {
                arrayList.add(obj);
            }
        }
        map.put(embeddedViewId, arrayList);
        UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.embedded.EmbeddedViewManager.dismiss.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder();
                sb.append("Embedded view '");
                sb.append(embeddedViewId);
                sb.append("' has ");
                List list2 = (List) EmbeddedViewManager.pending.get(embeddedViewId);
                sb.append(list2 != null ? Integer.valueOf(list2.size()) : null);
                sb.append(" pending");
                return sb.toString();
            }
        }, 1, (Object) null);
        viewsFlow.setValue(MapsKt.toMap(pending));
    }

    /* JADX INFO: renamed from: com.urbanairship.embedded.EmbeddedViewManager$allPending$1, reason: invalid class name and case insensitive filesystem */
    static final class C06531 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        C06531(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C06531 c06531 = new C06531(continuation);
            c06531.L$0 = obj;
            return c06531;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Map map, Continuation continuation) {
            return ((C06531) create(map, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return FlowKt.flowOf(CollectionsKt.flatten(((Map) this.L$0).values()));
        }
    }

    @Override // com.urbanairship.android.layout.AirshipEmbeddedViewManager
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @NotNull
    public Flow<List<EmbeddedDisplayRequest>> allPending() {
        return FlowKt.flatMapConcat(viewsFlow, new C06531(null));
    }

    @Override // com.urbanairship.android.layout.AirshipEmbeddedViewManager
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @NotNull
    public Flow<EmbeddedDisplayRequestResult> displayRequests(@NotNull final String embeddedViewId, @Nullable final Comparator<AirshipEmbeddedInfo> comparator, @NotNull CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(embeddedViewId, "embeddedViewId");
        Intrinsics.checkNotNullParameter(scope, "scope");
        final MutableStateFlow mutableStateFlow = viewsFlow;
        final Flow<List<? extends EmbeddedDisplayRequest>> flow = new Flow<List<? extends EmbeddedDisplayRequest>>() { // from class: com.urbanairship.embedded.EmbeddedViewManager$displayRequests$$inlined$map$1

            /* JADX INFO: renamed from: com.urbanairship.embedded.EmbeddedViewManager$displayRequests$$inlined$map$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 EmbeddedViewManager.kt\ncom/urbanairship/embedded/EmbeddedViewManager\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,218:1\n50#2:219\n107#3,4:220\n111#3,6:227\n118#3,3:234\n122#3,4:241\n1549#4:224\n1620#4,2:225\n1622#4:233\n1549#4:237\n1620#4,3:238\n*S KotlinDebug\n*F\n+ 1 EmbeddedViewManager.kt\ncom/urbanairship/embedded/EmbeddedViewManager\n*L\n110#1:224\n110#1:225,2\n110#1:233\n120#1:237\n120#1:238,3\n*E\n"})
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ Comparator $comparator$inlined;
                final /* synthetic */ String $embeddedViewId$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.urbanairship.embedded.EmbeddedViewManager$displayRequests$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.urbanairship.embedded.EmbeddedViewManager$displayRequests$$inlined$map$1$2", f = "EmbeddedViewManager.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= IntCompanionObject.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, Comparator comparator, String str) {
                    this.$this_unsafeFlow = flowCollector;
                    this.$comparator$inlined = comparator;
                    this.$embeddedViewId$inlined = str;
                }

                /* JADX WARN: Code duplicated, block: B:28:0x00c0  */
                /* JADX WARN: Code duplicated, block: B:7:0x0017  */
                @Nullable
                public final Object emit(Object obj, @NotNull Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    List listEmptyList;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        Map map = (Map) obj;
                        if (this.$comparator$inlined != null) {
                            List<EmbeddedDisplayRequest> list = (List) map.get(this.$embeddedViewId$inlined);
                            if (list != null) {
                                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                                for (EmbeddedDisplayRequest embeddedDisplayRequest : list) {
                                    arrayList.add(new Pair(new AirshipEmbeddedInfo(embeddedDisplayRequest.getViewInstanceId(), embeddedDisplayRequest.getEmbeddedViewId(), 0, embeddedDisplayRequest.getExtras(), 4, null), embeddedDisplayRequest));
                                }
                                final Comparator comparator = this.$comparator$inlined;
                                final Function2 function2 = 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x008f: CONSTRUCTOR (r4v12 'function2' kotlin.jvm.functions.Function2) = (r0v5 'comparator' java.util.Comparator A[DONT_INLINE]) A[DECLARE_VAR, MD:(java.util.Comparator):void (m)] (LINE:234) call: com.urbanairship.embedded.EmbeddedViewManager$displayRequests$1$sorted$2.<init>(java.util.Comparator):void type: CONSTRUCTOR in method: com.urbanairship.embedded.EmbeddedViewManager$displayRequests$$inlined$map$1.2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object, file: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.urbanairship.embedded.EmbeddedViewManager$displayRequests$1$sorted$2, state: NOT_LOADED
                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	... 33 more
                                    */
                                /*
                                    Method dump skipped, instruction units count: 222
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.embedded.EmbeddedViewManager$displayRequests$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                            }
                        }

                        @Nullable
                        public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                            Object objCollect = mutableStateFlow.collect(new AnonymousClass2(flowCollector, comparator, embeddedViewId), continuation);
                            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                        }
                    };
                    return FlowKt.shareIn(FlowKt.distinctUntilChanged(new Flow<EmbeddedDisplayRequestResult>() { // from class: com.urbanairship.embedded.EmbeddedViewManager$displayRequests$$inlined$map$2

                        /* JADX INFO: renamed from: com.urbanairship.embedded.EmbeddedViewManager$displayRequests$$inlined$map$2$2, reason: invalid class name */
                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
                        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 EmbeddedViewManager.kt\ncom/urbanairship/embedded/EmbeddedViewManager\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,218:1\n50#2:219\n128#3,6:220\n134#3:227\n135#3,4:242\n1#4:226\n2333#5,14:228\n*S KotlinDebug\n*F\n+ 1 EmbeddedViewManager.kt\ncom/urbanairship/embedded/EmbeddedViewManager\n*L\n134#1:228,14\n*E\n"})
                        public static final class AnonymousClass2<T> implements FlowCollector {
                            final /* synthetic */ Comparator $comparator$inlined;
                            final /* synthetic */ String $embeddedViewId$inlined;
                            final /* synthetic */ FlowCollector $this_unsafeFlow;

                            /* JADX INFO: renamed from: com.urbanairship.embedded.EmbeddedViewManager$displayRequests$$inlined$map$2$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                            @DebugMetadata(c = "com.urbanairship.embedded.EmbeddedViewManager$displayRequests$$inlined$map$2$2", f = "EmbeddedViewManager.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
                            public static final class AnonymousClass1 extends ContinuationImpl {
                                int label;
                                /* synthetic */ Object result;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                @Nullable
                                public final Object invokeSuspend(@NotNull Object obj) {
                                    this.result = obj;
                                    this.label |= IntCompanionObject.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(FlowCollector flowCollector, Comparator comparator, String str) {
                                this.$this_unsafeFlow = flowCollector;
                                this.$comparator$inlined = comparator;
                                this.$embeddedViewId$inlined = str;
                            }

                            /* JADX WARN: Code duplicated, block: B:35:0x0090  */
                            /* JADX WARN: Code duplicated, block: B:36:0x0092 A[Catch: all -> 0x007c, TryCatch #0 {all -> 0x007c, blocks: (B:18:0x0051, B:20:0x0060, B:21:0x0064, B:23:0x006a, B:29:0x007f, B:33:0x0086, B:45:0x00b9, B:47:0x00bd, B:36:0x0092, B:39:0x009d, B:40:0x00a4, B:43:0x00b3), top: B:57:0x0051 }] */
                            /* JADX WARN: Code duplicated, block: B:38:0x009c  */
                            /* JADX WARN: Code duplicated, block: B:39:0x009d A[Catch: all -> 0x007c, TryCatch #0 {all -> 0x007c, blocks: (B:18:0x0051, B:20:0x0060, B:21:0x0064, B:23:0x006a, B:29:0x007f, B:33:0x0086, B:45:0x00b9, B:47:0x00bd, B:36:0x0092, B:39:0x009d, B:40:0x00a4, B:43:0x00b3), top: B:57:0x0051 }] */
                            /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
                            /* JADX WARN: Code duplicated, block: B:47:0x00bd A[Catch: all -> 0x007c, TRY_LEAVE, TryCatch #0 {all -> 0x007c, blocks: (B:18:0x0051, B:20:0x0060, B:21:0x0064, B:23:0x006a, B:29:0x007f, B:33:0x0086, B:45:0x00b9, B:47:0x00bd, B:36:0x0092, B:39:0x009d, B:40:0x00a4, B:43:0x00b3), top: B:57:0x0051 }] */
                            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                            @Nullable
                            public final Object emit(Object obj, @NotNull Continuation continuation) {
                                AnonymousClass1 anonymousClass1;
                                Iterator<T> it;
                                T next;
                                int priority;
                                T next2;
                                int priority2;
                                EmbeddedDisplayRequest embeddedDisplayRequest;
                                EmbeddedDisplayRequestResult embeddedDisplayRequestResult;
                                T next3;
                                if (continuation instanceof AnonymousClass1) {
                                    anonymousClass1 = (AnonymousClass1) continuation;
                                    int i = anonymousClass1.label;
                                    if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                                        anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                                Object obj2 = anonymousClass1.result;
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                int i2 = anonymousClass1.label;
                                if (i2 == 0) {
                                    ResultKt.throwOnFailure(obj2);
                                    FlowCollector flowCollector = this.$this_unsafeFlow;
                                    List list = (List) obj;
                                    if (this.$comparator$inlined == null) {
                                        ReentrantLock reentrantLock = EmbeddedViewManager.lastViewedLock;
                                        reentrantLock.lock();
                                        try {
                                            String str = (String) EmbeddedViewManager.lastViewed.get(this.$embeddedViewId$inlined);
                                            EmbeddedDisplayRequest embeddedDisplayRequest2 = null;
                                            if (str != null) {
                                                Iterator<T> it2 = list.iterator();
                                                do {
                                                    if (!it2.hasNext()) {
                                                        next3 = (T) null;
                                                        break;
                                                    }
                                                    next3 = it2.next();
                                                } while (!Intrinsics.areEqual(((EmbeddedDisplayRequest) next3).getViewInstanceId(), str));
                                                EmbeddedDisplayRequest embeddedDisplayRequest3 = next3;
                                                if (embeddedDisplayRequest3 == null) {
                                                    it = list.iterator();
                                                    if (it.hasNext()) {
                                                        next = it.next();
                                                        if (!it.hasNext()) {
                                                            priority = ((EmbeddedDisplayRequest) next).getPriority();
                                                            do {
                                                                next2 = it.next();
                                                                priority2 = ((EmbeddedDisplayRequest) next2).getPriority();
                                                                if (priority > priority2) {
                                                                    next = next2;
                                                                    priority = priority2;
                                                                }
                                                            } while (it.hasNext());
                                                        }
                                                    } else {
                                                        next = (T) null;
                                                    }
                                                    embeddedDisplayRequest = next;
                                                    if (embeddedDisplayRequest != null) {
                                                        EmbeddedViewManager.lastViewed.put(this.$embeddedViewId$inlined, embeddedDisplayRequest.getViewInstanceId());
                                                        embeddedDisplayRequest2 = embeddedDisplayRequest;
                                                    }
                                                } else {
                                                    embeddedDisplayRequest2 = embeddedDisplayRequest3;
                                                }
                                            } else {
                                                it = list.iterator();
                                                if (it.hasNext()) {
                                                    next = (T) null;
                                                } else {
                                                    next = it.next();
                                                    if (!it.hasNext()) {
                                                        priority = ((EmbeddedDisplayRequest) next).getPriority();
                                                        do {
                                                            next2 = it.next();
                                                            priority2 = ((EmbeddedDisplayRequest) next2).getPriority();
                                                            if (priority > priority2) {
                                                                next = next2;
                                                                priority = priority2;
                                                            }
                                                        } while (it.hasNext());
                                                    }
                                                }
                                                embeddedDisplayRequest = next;
                                                if (embeddedDisplayRequest != null) {
                                                    EmbeddedViewManager.lastViewed.put(this.$embeddedViewId$inlined, embeddedDisplayRequest.getViewInstanceId());
                                                    embeddedDisplayRequest2 = embeddedDisplayRequest;
                                                }
                                            }
                                            reentrantLock.unlock();
                                            embeddedDisplayRequestResult = new EmbeddedDisplayRequestResult(embeddedDisplayRequest2, list);
                                        } catch (Throwable th) {
                                            reentrantLock.unlock();
                                            throw th;
                                        }
                                    } else {
                                        embeddedDisplayRequestResult = new EmbeddedDisplayRequestResult((EmbeddedDisplayRequest) CollectionsKt.firstOrNull(list), list);
                                    }
                                    anonymousClass1.label = 1;
                                    if (flowCollector.emit(embeddedDisplayRequestResult, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                } else {
                                    if (i2 != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    ResultKt.throwOnFailure(obj2);
                                }
                                return Unit.INSTANCE;
                            }
                        }

                        @Nullable
                        public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                            Object objCollect = flow.collect(new AnonymousClass2(flowCollector, comparator, embeddedViewId), continuation);
                            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                        }
                    }), scope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 0L, 3, (Object) null), 1);
                }
            }
