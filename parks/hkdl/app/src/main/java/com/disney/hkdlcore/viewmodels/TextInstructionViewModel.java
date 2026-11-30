package com.disney.hkdlcore.viewmodels;

import android.app.Application;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import androidx.lifecycle.u1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.datasource.entity.AkamaiUDSErrorResponse;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider;
import com.disney.hkdlcore.domain.StandardRemoteAssetsUseCase;
import com.disney.hkdlcore.models.ui.EmptyStatus;
import com.disney.hkdlcore.networks.HKDLCoreApiErrorHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u000fR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0013R\u001c\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u000fR\u001f\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00108\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u0013¨\u0006\u001c"}, d2 = {"Lcom/disney/hkdlcore/viewmodels/TextInstructionViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/hkdlcore/domain/StandardRemoteAssetsUseCase;", "standardRemoteAssetsUseCase", "<init>", "(Lcom/disney/hkdlcore/domain/StandardRemoteAssetsUseCase;)V", C4Constants.LogDomain.DEFAULT, "url", C4Constants.LogDomain.DEFAULT, "getTextFromUrl", "(Ljava/lang/String;)V", "Lcom/disney/hkdlcore/domain/StandardRemoteAssetsUseCase;", "Lln0/d0;", C4Constants.LogDomain.DEFAULT, "_isLoading", "Lln0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "isLoading", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "_content", "content", "getContent", "Lcom/disney/hkdlcore/models/ui/EmptyStatus;", "_emptyViewStatus", "emptyViewStatus", "getEmptyViewStatus", "Companion", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nTextInstructionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextInstructionViewModel.kt\ncom/disney/hkdlcore/viewmodels/TextInstructionViewModel\n+ 2 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,80:1\n32#2:81\n69#2,2:82\n*S KotlinDebug\n*F\n+ 1 TextInstructionViewModel.kt\ncom/disney/hkdlcore/viewmodels/TextInstructionViewModel\n*L\n27#1:81\n28#1:82,2\n*E\n"})
public final class TextInstructionViewModel extends r1 {
    private static final u1.c Factory;
    private final d0<String> _content;
    private final d0<EmptyStatus> _emptyViewStatus;
    private final d0<Boolean> _isLoading;
    private final StateFlow<String> content;
    private final StateFlow<EmptyStatus> emptyViewStatus;
    private final StateFlow<Boolean> isLoading;
    private final StandardRemoteAssetsUseCase standardRemoteAssetsUseCase;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/hkdlcore/viewmodels/TextInstructionViewModel$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroidx/lifecycle/u1$c;", "Factory", "Landroidx/lifecycle/u1$c;", "getFactory", "()Landroidx/lifecycle/u1$c;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final u1.c getFactory() {
            return TextInstructionViewModel.Factory;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlcore.viewmodels.TextInstructionViewModel$getTextFromUrl$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlcore.viewmodels.TextInstructionViewModel$getTextFromUrl$1", f = "TextInstructionViewModel.kt", i = {0, 0, 0}, l = {58}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-TextInstructionViewModel$getTextFromUrl$1$1"}, s = {"L$0", "L$1", "I$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $url;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$url = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = TextInstructionViewModel.this.new AnonymousClass1(this.$url, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            AkamaiUDSErrorResponse<?> errorResponse;
            d0 d0Var;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    TextInstructionViewModel.this._emptyViewStatus.setValue((Object) null);
                    TextInstructionViewModel.this._isLoading.setValue(Boxing.boxBoolean(true));
                    TextInstructionViewModel textInstructionViewModel = TextInstructionViewModel.this;
                    String str = this.$url;
                    Result.Companion companion = Result.Companion;
                    d0 d0Var2 = textInstructionViewModel._content;
                    StandardRemoteAssetsUseCase standardRemoteAssetsUseCase = textInstructionViewModel.standardRemoteAssetsUseCase;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$2 = d0Var2;
                    this.I$0 = 0;
                    this.label = 1;
                    obj = standardRemoteAssetsUseCase.getTextFromUrl(str, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    d0Var = d0Var2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    d0Var = (d0) this.L$2;
                    ResultKt.throwOnFailure(obj);
                }
                d0Var.setValue(obj);
                obj2 = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            TextInstructionViewModel textInstructionViewModel2 = TextInstructionViewModel.this;
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                d0 d0Var3 = textInstructionViewModel2._emptyViewStatus;
                EmptyStatus emptyStatus = EmptyStatus.SystemError;
                if ((th2 instanceof CustomError) && (errorResponse = ((CustomError) th2).getErrorResponse()) != null) {
                    Pair<String, String> errorTitleResAndDescriptionRes = HKDLCoreApiErrorHelper.INSTANCE.getErrorTitleResAndDescriptionRes(errorResponse, "tnc");
                    String str2 = (String) errorTitleResAndDescriptionRes.component1();
                    String str3 = (String) errorTitleResAndDescriptionRes.component2();
                    emptyStatus.setTitle(str2);
                    emptyStatus.setContent(str3);
                }
                d0Var3.setValue(emptyStatus);
                textInstructionViewModel2._content.setValue(C4Constants.LogDomain.DEFAULT);
                th2.getLocalizedMessage();
            }
            TextInstructionViewModel.this._isLoading.setValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        t5.c cVar = new t5.c();
        cVar.a(Reflection.getOrCreateKotlinClass(TextInstructionViewModel.class), new Function1() { // from class: com.disney.hkdlcore.viewmodels.o
            public final Object invoke(Object obj) {
                return TextInstructionViewModel.Factory$lambda$0$0((t5.a) obj);
            }
        });
        Factory = cVar.b();
    }

    @Inject
    public TextInstructionViewModel(StandardRemoteAssetsUseCase standardRemoteAssetsUseCase) {
        Intrinsics.checkNotNullParameter(standardRemoteAssetsUseCase, "standardRemoteAssetsUseCase");
        this.standardRemoteAssetsUseCase = standardRemoteAssetsUseCase;
        d0<Boolean> d0VarA = s0.a(Boolean.FALSE);
        this._isLoading = d0VarA;
        this.isLoading = d0VarA;
        d0<String> d0VarA2 = s0.a(C4Constants.LogDomain.DEFAULT);
        this._content = d0VarA2;
        this.content = d0VarA2;
        d0<EmptyStatus> d0VarA3 = s0.a((Object) null);
        this._emptyViewStatus = d0VarA3;
        this.emptyViewStatus = d0VarA3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextInstructionViewModel Factory$lambda$0$0(t5.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "$this$initializer");
        Object objA = aVar.a(u1.a.e);
        Intrinsics.checkNotNull(objA, "null cannot be cast to non-null type android.app.Application");
        Object applicationContext = ((Application) objA).getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider");
        return new TextInstructionViewModel(((HKDLCoreComponentProvider) applicationContext).getHKDLCoreComponent().manager().getStandardRemoteAssetsUseCase());
    }

    public final StateFlow<String> getContent() {
        return this.content;
    }

    public final StateFlow<EmptyStatus> getEmptyViewStatus() {
        return this.emptyViewStatus;
    }

    public final void getTextFromUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(url, null), 3, (Object) null);
    }

    public final StateFlow<Boolean> isLoading() {
        return this.isLoading;
    }
}
