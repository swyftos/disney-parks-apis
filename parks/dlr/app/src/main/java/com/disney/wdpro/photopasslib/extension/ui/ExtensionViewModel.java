package com.disney.wdpro.photopasslib.extension.ui;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBAnalytics;
import com.disney.wdpro.photopass.services.dto.CBConditions;
import com.disney.wdpro.photopass.services.dto.CBExpirationExtensionScreen;
import com.disney.wdpro.photopass.services.dto.CBExpirationExtensionScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBLinkedText;
import com.disney.wdpro.photopass.services.dto.CBText;
import com.disney.wdpro.photopass.services.model.ExtensionEligibility;
import com.disney.wdpro.photopass.services.model.RedemptionResult;
import com.disney.wdpro.photopasslib.extension.manager.ExtensionManager;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.c0;
import zm0.d0;
import zm0.h0;
import zm0.j0;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\rJ\r\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\rJ#\u0010 \u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0004\u0012\u00020\u001f0\u001d2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b \u0010!R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010#R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010$R\u001c\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001f\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R \u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0.0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010(R#\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0.0)8\u0006¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b1\u0010-R\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010(R\u001d\u00104\u001a\b\u0012\u0004\u0012\u0002020)8\u0006¢\u0006\f\n\u0004\b4\u0010+\u001a\u0004\b5\u0010-R\"\u00107\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000206\u0018\u00010.0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010(R%\u00108\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000206\u0018\u00010.0)8\u0006¢\u0006\f\n\u0004\b8\u0010+\u001a\u0004\b9\u0010-R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020;0>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00110:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010=R\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00110>8\u0006¢\u0006\f\n\u0004\bD\u0010@\u001a\u0004\bE\u0010BR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020F0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010=R\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00020F0>8\u0006¢\u0006\f\n\u0004\bH\u0010@\u001a\u0004\bI\u0010BR0\u0010L\u001a\b\u0012\u0004\u0012\u00020\u001e0J2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u001e0J8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O¨\u0006P"}, d2 = {"Lcom/disney/wdpro/photopasslib/extension/ui/ExtensionViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBExpirationExtensionScreenDocument;", "extensionScreenDocument", "Lcom/disney/wdpro/photopasslib/extension/manager/ExtensionManager;", "extensionManager", "Lkotlin/coroutines/CoroutineContext;", "coroutineCtx", "<init>", "(Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;Lcom/disney/wdpro/photopasslib/extension/manager/ExtensionManager;Lkotlin/coroutines/CoroutineContext;)V", "", "fetchScreenInfo", "()V", "Lkotlinx/coroutines/f2;", "fetchExtensionEligibility", "()Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "analytics", "activateExtensionEntitlement", "(Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;)Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/photopass/services/dto/CBLinkedText;", "linkedText", "navigateFromLinkedText", "(Lcom/disney/wdpro/photopass/services/dto/CBLinkedText;)Lkotlinx/coroutines/f2;", "onRedemptionErrorRetry", "clearRedemptionError", "Lcom/disney/wdpro/photopass/services/model/ExtensionEligibility;", "eligibility", "Lkotlin/Pair;", "Lcom/disney/wdpro/photopass/services/dto/CBConditions;", "Lcom/disney/wdpro/photopasslib/extension/ui/ExtensionButtonState;", "resolveCondition", "(Lcom/disney/wdpro/photopass/services/model/ExtensionEligibility;)Lkotlin/Pair;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopasslib/extension/manager/ExtensionManager;", "Lkotlin/coroutines/CoroutineContext;", "Lzm0/d0;", "Lcom/disney/wdpro/photopasslib/extension/ui/ExtensionScreenUiData;", "_extensionScreenUiData", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "extensionScreenUiData", "Lkotlinx/coroutines/flow/StateFlow;", "getExtensionScreenUiData", "()Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/wdpro/photopasscommons/ext/m;", "_extensionEligibility", "extensionEligibility", "getExtensionEligibility", "", "_toolbarTitle", "toolbarTitle", "getToolbarTitle", "Lcom/disney/wdpro/photopass/services/model/RedemptionResult;", "_redemptionResult", "redemptionResult", "getRedemptionResult", "Lzm0/c0;", "Lcom/disney/wdpro/photopasslib/extension/ui/ExtensionNavigationEvent;", "_navigationEvent", "Lzm0/c0;", "Lzm0/h0;", "navigationEvent", "Lzm0/h0;", "getNavigationEvent", "()Lzm0/h0;", "_analyticsEvent", "analyticsEvent", "getAnalyticsEvent", "Lcom/disney/wdpro/photopasslib/extension/ui/ExtensionErrorEvent;", "_errorEvent", "errorEvent", "getErrorEvent", "", "value", "conditionsList", "Ljava/util/List;", "getConditionsList", "()Ljava/util/List;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtensionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtensionViewModel.kt\ncom/disney/wdpro/photopasslib/extension/ui/ExtensionViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,163:1\n295#2,2:164\n295#2,2:166\n295#2,2:168\n*S KotlinDebug\n*F\n+ 1 ExtensionViewModel.kt\ncom/disney/wdpro/photopasslib/extension/ui/ExtensionViewModel\n*L\n132#1:164,2\n135#1:166,2\n138#1:168,2\n*E\n"})
public final class ExtensionViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final c0<CBAnalytics> _analyticsEvent;

    @NotNull
    private final c0<ExtensionErrorEvent> _errorEvent;

    @NotNull
    private final d0<com.disney.wdpro.photopasscommons.ext.m<ExtensionEligibility>> _extensionEligibility;

    @NotNull
    private final d0<ExtensionScreenUiData> _extensionScreenUiData;

    @NotNull
    private final c0<ExtensionNavigationEvent> _navigationEvent;

    @NotNull
    private final d0<com.disney.wdpro.photopasscommons.ext.m<RedemptionResult>> _redemptionResult;

    @NotNull
    private final d0<String> _toolbarTitle;

    @NotNull
    private final h0<CBAnalytics> analyticsEvent;

    @NotNull
    private List<CBConditions> conditionsList;

    @NotNull
    private final CoroutineContext coroutineCtx;

    @NotNull
    private final h0<ExtensionErrorEvent> errorEvent;

    @NotNull
    private final StateFlow<com.disney.wdpro.photopasscommons.ext.m<ExtensionEligibility>> extensionEligibility;

    @NotNull
    private final ExtensionManager extensionManager;

    @NotNull
    private final CBPhotoPassDocumentRepository<CBExpirationExtensionScreenDocument> extensionScreenDocument;

    @NotNull
    private final StateFlow<ExtensionScreenUiData> extensionScreenUiData;

    @NotNull
    private final h0<ExtensionNavigationEvent> navigationEvent;

    @NotNull
    private final StateFlow<com.disney.wdpro.photopasscommons.ext.m<RedemptionResult>> redemptionResult;

    @NotNull
    private final StateFlow<String> toolbarTitle;

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.extension.ui.ExtensionViewModel$activateExtensionEntitlement$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.extension.ui.ExtensionViewModel$activateExtensionEntitlement$1", f = "ExtensionViewModel.kt", i = {0, 0, 2, 3}, l = {100, 102, 104, 107}, m = "invokeSuspend", n = {"it", "$i$a$-let-ExtensionViewModel$activateExtensionEntitlement$1$1", "result", "result"}, s = {"L$0", "I$0", "L$0", "L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nExtensionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtensionViewModel.kt\ncom/disney/wdpro/photopasslib/extension/ui/ExtensionViewModel$activateExtensionEntitlement$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,163:1\n1#2:164\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CBAnalytics $analytics;
        int I$0;
        Object L$0;
        int label;
        final /* synthetic */ ExtensionViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(CBAnalytics cBAnalytics, ExtensionViewModel extensionViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$analytics = cBAnalytics;
            this.this$0 = extensionViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$analytics, this.this$0, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:24:0x0086  */
        /* JADX WARN: Code duplicated, block: B:27:0x009d  */
        /* JADX WARN: Code duplicated, block: B:29:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:31:0x00aa  */
        /* JADX WARN: Code duplicated, block: B:36:0x00d3  */
        /* JADX WARN: Code duplicated, block: B:40:0x00da  */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x009a, code lost:
        
            if (r1.emit(r2, r8) == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00c1, code lost:
        
            if (r1.emit(r3, r8) == r0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            com.disney.wdpro.photopasscommons.ext.m.a aVar;
            Throwable thA;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CBAnalytics cBAnalytics = this.$analytics;
                if (cBAnalytics != null) {
                    c0 c0Var = this.this$0._analyticsEvent;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(cBAnalytics);
                    this.I$0 = 0;
                    this.label = 1;
                    if (c0Var.emit(cBAnalytics, this) != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                ResultKt.throwOnFailure(obj);
                aVar = (com.disney.wdpro.photopasscommons.ext.m) obj;
                if (!(aVar instanceof com.disney.wdpro.photopasscommons.ext.m.c)) {
                    c0 c0Var2 = this.this$0._navigationEvent;
                    ExtensionNavigationEvent.NavigateToGallery navigateToGallery = ExtensionNavigationEvent.NavigateToGallery.INSTANCE;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
                    this.label = 3;
                } else if (aVar instanceof com.disney.wdpro.photopasscommons.ext.m.a) {
                    thA = aVar.a();
                    if (thA != null) {
                        thA.getMessage();
                    }
                    c0 c0Var3 = this.this$0._errorEvent;
                    ExtensionErrorEvent.RedemptionError redemptionError = ExtensionErrorEvent.RedemptionError.INSTANCE;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
                    this.label = 4;
                } else if (!(aVar instanceof com.disney.wdpro.photopasscommons.ext.m.b)) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (i == 3) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0._redemptionResult.setValue(new com.disney.wdpro.photopasscommons.ext.m.a((Object) null, (Throwable) null, 3, (DefaultConstructorMarker) null));
            }
            return Unit.INSTANCE;
            this.this$0._redemptionResult.setValue(new com.disney.wdpro.photopasscommons.ext.m.b((Object) null, 1, (DefaultConstructorMarker) null));
            CoroutineContext coroutineContext = this.this$0.coroutineCtx;
            ExtensionViewModel$activateExtensionEntitlement$1$result$1 extensionViewModel$activateExtensionEntitlement$1$result$1 = new ExtensionViewModel$activateExtensionEntitlement$1$result$1(this.this$0, null);
            this.L$0 = null;
            this.label = 2;
            obj = kotlinx.coroutines.i.g(coroutineContext, extensionViewModel$activateExtensionEntitlement$1$result$1, this);
            if (obj != coroutine_suspended) {
                aVar = (com.disney.wdpro.photopasscommons.ext.m) obj;
                if (!(aVar instanceof com.disney.wdpro.photopasscommons.ext.m.c)) {
                    if (aVar instanceof com.disney.wdpro.photopasscommons.ext.m.a) {
                        thA = aVar.a();
                        if (thA != null) {
                            thA.getMessage();
                        }
                        c0 c0Var4 = this.this$0._errorEvent;
                        ExtensionErrorEvent.RedemptionError redemptionError2 = ExtensionErrorEvent.RedemptionError.INSTANCE;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
                        this.label = 4;
                    } else if (!(aVar instanceof com.disney.wdpro.photopasscommons.ext.m.b)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return Unit.INSTANCE;
                }
                c0 c0Var5 = this.this$0._navigationEvent;
                ExtensionNavigationEvent.NavigateToGallery navigateToGallery2 = ExtensionNavigationEvent.NavigateToGallery.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
                this.label = 3;
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.extension.ui.ExtensionViewModel$fetchExtensionEligibility$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.extension.ui.ExtensionViewModel$fetchExtensionEligibility$1", f = "ExtensionViewModel.kt", i = {1}, l = {83, 92}, m = "invokeSuspend", n = {"result"}, s = {"L$0"}, v = 1)
    static final class C00701 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        C00701(Continuation<? super C00701> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExtensionViewModel.this.new C00701(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            d0 d0Var;
            com.disney.wdpro.photopasscommons.ext.m.a bVar;
            d0 d0Var2;
            String screenTitle;
            CBText title;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ExtensionViewModel.this._extensionEligibility.setValue(new com.disney.wdpro.photopasscommons.ext.m.b((Object) null, 1, (DefaultConstructorMarker) null));
                CoroutineContext coroutineContext = ExtensionViewModel.this.coroutineCtx;
                ExtensionViewModel$fetchExtensionEligibility$1$result$1 extensionViewModel$fetchExtensionEligibility$1$result$1 = new ExtensionViewModel$fetchExtensionEligibility$1$result$1(ExtensionViewModel.this, null);
                this.label = 1;
                obj = kotlinx.coroutines.i.g(coroutineContext, extensionViewModel$fetchExtensionEligibility$1$result$1, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d0Var2 = (d0) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            bVar = new com.disney.wdpro.photopasscommons.ext.m.a((Object) null, (Throwable) null, 3, (DefaultConstructorMarker) null);
            d0Var = d0Var2;
            d0Var.setValue(bVar);
            return Unit.INSTANCE;
            com.disney.wdpro.photopasscommons.ext.m.c cVar = (com.disney.wdpro.photopasscommons.ext.m) obj;
            d0Var = ExtensionViewModel.this._extensionEligibility;
            if (cVar instanceof com.disney.wdpro.photopasscommons.ext.m.c) {
                com.disney.wdpro.photopasscommons.ext.m.c cVar2 = cVar;
                CBConditions cBConditions = (CBConditions) ExtensionViewModel.this.resolveCondition((ExtensionEligibility) cVar2.a()).component1();
                d0 d0Var3 = ExtensionViewModel.this._toolbarTitle;
                if (cBConditions == null || (title = cBConditions.getTitle()) == null || (screenTitle = title.getText()) == null) {
                    ExtensionScreenUiData extensionScreenUiData = (ExtensionScreenUiData) ExtensionViewModel.this._extensionScreenUiData.getValue();
                    screenTitle = extensionScreenUiData != null ? extensionScreenUiData.getScreenTitle() : "";
                }
                d0Var3.setValue(screenTitle);
                bVar = new com.disney.wdpro.photopasscommons.ext.m.c(cVar2.a());
            } else {
                if (cVar instanceof com.disney.wdpro.photopasscommons.ext.m.a) {
                    Throwable thA = ((com.disney.wdpro.photopasscommons.ext.m.a) cVar).a();
                    if (thA != null) {
                        thA.getMessage();
                    }
                    c0 c0Var = ExtensionViewModel.this._errorEvent;
                    ExtensionErrorEvent.EligibilityError eligibilityError = ExtensionErrorEvent.EligibilityError.INSTANCE;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(cVar);
                    this.L$1 = d0Var;
                    this.label = 2;
                    if (c0Var.emit(eligibilityError, this) != coroutine_suspended) {
                        d0Var2 = d0Var;
                        bVar = new com.disney.wdpro.photopasscommons.ext.m.a((Object) null, (Throwable) null, 3, (DefaultConstructorMarker) null);
                        d0Var = d0Var2;
                    }
                    return coroutine_suspended;
                }
                if (!(cVar instanceof com.disney.wdpro.photopasscommons.ext.m.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                bVar = new com.disney.wdpro.photopasscommons.ext.m.b((Object) null, 1, (DefaultConstructorMarker) null);
            }
            d0Var.setValue(bVar);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.extension.ui.ExtensionViewModel$navigateFromLinkedText$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.extension.ui.ExtensionViewModel$navigateFromLinkedText$1", f = "ExtensionViewModel.kt", i = {}, l = {115}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00711 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CBLinkedText $linkedText;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00711(CBLinkedText cBLinkedText, Continuation<? super C00711> continuation) {
            super(2, continuation);
            this.$linkedText = cBLinkedText;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExtensionViewModel.this.new C00711(this.$linkedText, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0Var = ExtensionViewModel.this._navigationEvent;
                ExtensionNavigationEvent.NavigateFromLinkedText navigateFromLinkedText = new ExtensionNavigationEvent.NavigateFromLinkedText(this.$linkedText);
                this.label = 1;
                if (c0Var.emit(navigateFromLinkedText, this) == coroutine_suspended) {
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

    @Inject
    public ExtensionViewModel(@NotNull CBPhotoPassDocumentRepository<CBExpirationExtensionScreenDocument> cBPhotoPassDocumentRepository, @NotNull ExtensionManager extensionManager, @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(cBPhotoPassDocumentRepository, "extensionScreenDocument");
        Intrinsics.checkNotNullParameter(extensionManager, "extensionManager");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineCtx");
        this.extensionScreenDocument = cBPhotoPassDocumentRepository;
        this.extensionManager = extensionManager;
        this.coroutineCtx = coroutineContext;
        d0<ExtensionScreenUiData> d0VarA = s0.a((Object) null);
        this._extensionScreenUiData = d0VarA;
        this.extensionScreenUiData = zm0.k.c(d0VarA);
        d0<com.disney.wdpro.photopasscommons.ext.m<ExtensionEligibility>> d0VarA2 = s0.a(new com.disney.wdpro.photopasscommons.ext.m.b((Object) null, 1, (DefaultConstructorMarker) null));
        this._extensionEligibility = d0VarA2;
        this.extensionEligibility = zm0.k.c(d0VarA2);
        d0<String> d0VarA3 = s0.a("");
        this._toolbarTitle = d0VarA3;
        this.toolbarTitle = zm0.k.c(d0VarA3);
        d0<com.disney.wdpro.photopasscommons.ext.m<RedemptionResult>> d0VarA4 = s0.a((Object) null);
        this._redemptionResult = d0VarA4;
        this.redemptionResult = zm0.k.c(d0VarA4);
        c0<ExtensionNavigationEvent> c0VarB = j0.b(0, 1, (ym0.a) null, 5, (Object) null);
        this._navigationEvent = c0VarB;
        this.navigationEvent = zm0.k.b(c0VarB);
        c0<CBAnalytics> c0VarB2 = j0.b(0, 1, (ym0.a) null, 5, (Object) null);
        this._analyticsEvent = c0VarB2;
        this.analyticsEvent = zm0.k.b(c0VarB2);
        c0<ExtensionErrorEvent> c0VarB3 = j0.b(0, 1, (ym0.a) null, 5, (Object) null);
        this._errorEvent = c0VarB3;
        this.errorEvent = zm0.k.b(c0VarB3);
        this.conditionsList = CollectionsKt.emptyList();
        fetchScreenInfo();
    }

    @NotNull
    public final f2 activateExtensionEntitlement(@Nullable CBAnalytics analytics) {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(analytics, this, null), 3, (Object) null);
    }

    public final void clearRedemptionError() {
        this._redemptionResult.setValue((Object) null);
    }

    @NotNull
    public final f2 fetchExtensionEligibility() {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00701(null), 3, (Object) null);
    }

    public final void fetchScreenInfo() {
        List<CBConditions> listEmptyList;
        String text;
        String text2;
        String text3;
        String text4;
        CBText screenTitle;
        String text5;
        CBText successMessage;
        CBText screenTitle2;
        CBText header;
        CBText errorMessage;
        CBExpirationExtensionScreenDocument document = this.extensionScreenDocument.getDocument();
        if (document != null) {
            CBExpirationExtensionScreen expirationExtensionScreen = document.getExpirationExtensionScreen();
            if (expirationExtensionScreen == null || (listEmptyList = expirationExtensionScreen.getConditions()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            this.conditionsList = listEmptyList;
            d0<ExtensionScreenUiData> d0Var = this._extensionScreenUiData;
            List<CBConditions> list = this.conditionsList;
            String str = "";
            if (expirationExtensionScreen == null || (errorMessage = expirationExtensionScreen.getErrorMessage()) == null || (text = errorMessage.getText()) == null) {
                text = "";
            }
            if (expirationExtensionScreen == null || (header = expirationExtensionScreen.getHeader()) == null || (text2 = header.getText()) == null) {
                text2 = "";
            }
            CBAnalytics screenAnalytics = expirationExtensionScreen != null ? expirationExtensionScreen.getScreenAnalytics() : null;
            if (expirationExtensionScreen == null || (screenTitle2 = expirationExtensionScreen.getScreenTitle()) == null || (text3 = screenTitle2.getText()) == null) {
                text3 = "";
            }
            if (expirationExtensionScreen == null || (successMessage = expirationExtensionScreen.getSuccessMessage()) == null || (text4 = successMessage.getText()) == null) {
                text4 = "";
            }
            d0Var.setValue(new ExtensionScreenUiData(list, text, text2, screenAnalytics, text3, text4));
            d0<String> d0Var2 = this._toolbarTitle;
            if (expirationExtensionScreen != null && (screenTitle = expirationExtensionScreen.getScreenTitle()) != null && (text5 = screenTitle.getText()) != null) {
                str = text5;
            }
            d0Var2.setValue(str);
        }
    }

    @NotNull
    public final h0<CBAnalytics> getAnalyticsEvent() {
        return this.analyticsEvent;
    }

    @NotNull
    public final List<CBConditions> getConditionsList() {
        return this.conditionsList;
    }

    @NotNull
    public final h0<ExtensionErrorEvent> getErrorEvent() {
        return this.errorEvent;
    }

    @NotNull
    public final StateFlow<com.disney.wdpro.photopasscommons.ext.m<ExtensionEligibility>> getExtensionEligibility() {
        return this.extensionEligibility;
    }

    @NotNull
    public final StateFlow<ExtensionScreenUiData> getExtensionScreenUiData() {
        return this.extensionScreenUiData;
    }

    @NotNull
    public final h0<ExtensionNavigationEvent> getNavigationEvent() {
        return this.navigationEvent;
    }

    @NotNull
    public final StateFlow<com.disney.wdpro.photopasscommons.ext.m<RedemptionResult>> getRedemptionResult() {
        return this.redemptionResult;
    }

    @NotNull
    public final StateFlow<String> getToolbarTitle() {
        return this.toolbarTitle;
    }

    @NotNull
    public final f2 navigateFromLinkedText(@NotNull CBLinkedText linkedText) {
        Intrinsics.checkNotNullParameter(linkedText, "linkedText");
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00711(linkedText, null), 3, (Object) null);
    }

    public final void onRedemptionErrorRetry() {
        ExtensionScreenUiData extensionScreenUiData = (ExtensionScreenUiData) this.extensionScreenUiData.getValue();
        activateExtensionEntitlement(extensionScreenUiData != null ? extensionScreenUiData.getScreenAnalytics() : null);
    }

    @NotNull
    public final Pair<CBConditions, ExtensionButtonState> resolveCondition(@NotNull ExtensionEligibility eligibility) {
        Intrinsics.checkNotNullParameter(eligibility, "eligibility");
        Object obj = null;
        if (!eligibility.getHasNoneCompExt()) {
            for (Object obj2 : this.conditionsList) {
                if (Intrinsics.areEqual(((CBConditions) obj2).getType(), ExtensionEntitlementStatus.USED.getValue())) {
                    obj = obj2;
                    break;
                }
            }
            return TuplesKt.to(obj, ExtensionButtonState.DISABLED);
        }
        if (eligibility.getHasEligibleMediaCompExt()) {
            for (Object obj3 : this.conditionsList) {
                if (Intrinsics.areEqual(((CBConditions) obj3).getType(), ExtensionEntitlementStatus.AVAILABLE.getValue())) {
                    obj = obj3;
                    break;
                }
            }
            return TuplesKt.to(obj, ExtensionButtonState.ENABLED);
        }
        for (Object obj4 : this.conditionsList) {
            if (Intrinsics.areEqual(((CBConditions) obj4).getType(), ExtensionEntitlementStatus.NONE.getValue())) {
                obj = obj4;
                break;
            }
        }
        return TuplesKt.to(obj, ExtensionButtonState.DISABLED);
    }
}
