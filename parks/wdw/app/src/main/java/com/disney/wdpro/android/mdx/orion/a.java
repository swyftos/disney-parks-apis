package com.disney.wdpro.android.mdx.orion;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.virtual_queue.OrionVQCustomContentProvider;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.virtualqueue.core.interfaces.VirtualQueueContentProvider;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J2\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u000bj\b\u0012\u0004\u0012\u00020\b`\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\bH\u0096@¢\u0006\u0004\b\n\u0010\rJX\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\b0\u000bj\b\u0012\u0004\u0012\u00020\b`\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\bH\u0096@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/android/mdx/orion/a;", "Lcom/disney/wdpro/ma/orion/domain/repositories/virtual_queue/OrionVQCustomContentProvider;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueContentProvider;", "vqContentProvider", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueContentProvider;Lcom/disney/wdpro/analytics/o;)V", "", "contentId", "groupDisplayName", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "groupingType", "groupingIdentifier", "", "isAnonymous", "isPlanningPartyPreselectionEnabled", "completionDeeplink", "joinDeeplink", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueContentProvider;", "Lcom/disney/wdpro/analytics/o;", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements OrionVQCustomContentProvider {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final VirtualQueueContentProvider vqContentProvider;

    /* JADX INFO: renamed from: com.disney.wdpro.android.mdx.orion.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.android.mdx.orion.OrionVQCustomContentProviderImpl$groupDisplayName$2", f = "OrionVQCustomContentProviderImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionVQCustomContentProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionVQCustomContentProviderImpl.kt\ncom/disney/wdpro/android/mdx/orion/OrionVQCustomContentProviderImpl$groupDisplayName$2\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,52:1\n27#2,5:53\n*S KotlinDebug\n*F\n+ 1 OrionVQCustomContentProviderImpl.kt\ncom/disney/wdpro/android/mdx/orion/OrionVQCustomContentProviderImpl$groupDisplayName$2\n*L\n21#1:53,5\n*E\n"})
    static final class C0010a extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends String>>, Object> {
        final /* synthetic */ String $contentId;
        final /* synthetic */ String $groupDisplayName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0010a(String str, String str2, Continuation<? super C0010a> continuation) {
            super(2, continuation);
            this.$contentId = str;
            this.$groupDisplayName = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new C0010a(this.$contentId, this.$groupDisplayName, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            o oVar = a.this.crashHelper;
            a aVar = a.this;
            try {
                return new Result.Success(aVar.vqContentProvider.groupDisplayName(this.$contentId, this.$groupDisplayName));
            } catch (Exception e) {
                oVar.recordHandledException(e);
                return new Result.Failure(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<String>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.android.mdx.orion.OrionVQCustomContentProviderImpl$joinDeeplink$2", f = "OrionVQCustomContentProviderImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionVQCustomContentProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionVQCustomContentProviderImpl.kt\ncom/disney/wdpro/android/mdx/orion/OrionVQCustomContentProviderImpl$joinDeeplink$2\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,52:1\n27#2,5:53\n*S KotlinDebug\n*F\n+ 1 OrionVQCustomContentProviderImpl.kt\ncom/disney/wdpro/android/mdx/orion/OrionVQCustomContentProviderImpl$joinDeeplink$2\n*L\n39#1:53,5\n*E\n"})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends String>>, Object> {
        final /* synthetic */ String $completionDeeplink;
        final /* synthetic */ String $contentId;
        final /* synthetic */ String $groupingIdentifier;
        final /* synthetic */ String $groupingType;
        final /* synthetic */ Boolean $isAnonymous;
        final /* synthetic */ Boolean $isPlanningPartyPreselectionEnabled;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, String str2, String str3, Boolean bool, Boolean bool2, String str4, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$contentId = str;
            this.$groupingType = str2;
            this.$groupingIdentifier = str3;
            this.$isAnonymous = bool;
            this.$isPlanningPartyPreselectionEnabled = bool2;
            this.$completionDeeplink = str4;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new b(this.$contentId, this.$groupingType, this.$groupingIdentifier, this.$isAnonymous, this.$isPlanningPartyPreselectionEnabled, this.$completionDeeplink, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            o oVar = a.this.crashHelper;
            a aVar = a.this;
            try {
                return new Result.Success(aVar.vqContentProvider.joinDeeplink(this.$contentId, this.$groupingType, this.$groupingIdentifier, this.$isAnonymous, this.$isPlanningPartyPreselectionEnabled, this.$completionDeeplink));
            } catch (Exception e) {
                oVar.recordHandledException(e);
                return new Result.Failure(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<String>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public a(@NotNull VirtualQueueContentProvider virtualQueueContentProvider, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(virtualQueueContentProvider, "vqContentProvider");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.vqContentProvider = virtualQueueContentProvider;
        this.crashHelper = oVar;
    }

    @Nullable
    public Object groupDisplayName(@Nullable String str, @NotNull String str2, @NotNull Continuation<? super Result<String>> continuation) {
        return i.g(g1.b(), new C0010a(str, str2, null), continuation);
    }

    @Nullable
    public Object joinDeeplink(@Nullable String str, @NotNull String str2, @NotNull String str3, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str4, @NotNull Continuation<? super Result<String>> continuation) {
        return i.g(g1.b(), new b(str, str2, str3, bool, bool2, str4, null), continuation);
    }
}
