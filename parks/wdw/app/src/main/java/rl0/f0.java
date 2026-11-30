package rl0;

import android.content.Context;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.salesforce.android.smi.common.api.Result;
import java.io.File;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import l2.C0073f;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;
import po0.n0;
import po0.s0;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000  2\u00020\u0001:\u0001\u0013B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0082@¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R \u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\b0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R#\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\b0\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lrl0/f0;", "Landroidx/lifecycle/r1;", "Lok0/l;", "globalState", "Lti0/d;", "conversationClient", "<init>", "(Lok0/l;Lti0/d;)V", "Lcom/salesforce/android/smi/common/api/Result;", "Ljava/io/InputStream;", "u", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "context", "", "fileName", "Lkotlinx/coroutines/f2;", "v", "(Landroid/content/Context;Ljava/lang/String;)Lkotlinx/coroutines/f2;", "a", "Lti0/d;", "Lpo0/d0;", "Ljava/io/File;", "b", "Lpo0/d0;", "_transcriptState", "Lkotlinx/coroutines/flow/StateFlow;", "c", "Lkotlinx/coroutines/flow/StateFlow;", "t", "()Lkotlinx/coroutines/flow/StateFlow;", "transcriptState", "d", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f0 extends r1 {
    public static final int e = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final ti0.d conversationClient;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final po0.d0<Result<File>> _transcriptState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<Result<File>> transcriptState;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<Continuation<? super Result<? extends InputStream>>, Object>, SuspendFunction {
        b(Object obj) {
            super(1, obj, l2.c0.class, "retrieveTranscript", "retrieveTranscript(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Result<? extends InputStream>> continuation) {
            return ((l2.c0) ((CallableReference) this).receiver).c(continuation);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.TranscriptViewerViewModel$retrieveTranscript$1", f = "TranscriptViewerViewModel.kt", i = {}, l = {BERTags.DATE_TIME, BERTags.RELATIVE_OID_IRI}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object o;
        int p;
        final /* synthetic */ Context r;
        final /* synthetic */ String s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context, String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.r = context;
            this.s = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f0.this.new c(this.r, this.s, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0085  */
        /* JADX WARN: Code duplicated, block: B:25:0x008d  */
        public final Object invokeSuspend(Object obj) {
            po0.d0 d0Var;
            Object objU;
            Result.Error error;
            po0.d0 d0Var2;
            File file;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.p;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                d0Var = f0.this._transcriptState;
                f0 f0Var = f0.this;
                this.o = d0Var;
                this.p = 1;
                objU = f0Var.u(this);
                if (objU != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                po0.d0 d0Var3 = (po0.d0) this.o;
                ResultKt.throwOnFailure(obj);
                objU = obj;
                d0Var = d0Var3;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d0Var2 = (po0.d0) this.o;
                ResultKt.throwOnFailure(obj);
            }
            file = (File) obj;
            if (file != null) {
                Result.Error success = new Result.Success(file);
                d0Var = d0Var2;
                error = success;
            } else {
                d0Var = d0Var2;
                error = Result.Empty.INSTANCE;
            }
            d0Var.setValue(error);
            return Unit.INSTANCE;
            Result.Error error2 = (Result) objU;
            if (error2 instanceof Result.Error) {
                error = new Result.Error(error2.getException());
            } else {
                if (error2 instanceof Result.Success) {
                    Context context = this.r;
                    InputStream inputStream = (InputStream) ((Result.Success) error2).getData();
                    String str = this.s + ".pdf";
                    this.o = d0Var;
                    this.p = 2;
                    Object objP = l2.j.p(context, inputStream, str, this);
                    if (objP != coroutine_suspended) {
                        po0.d0 d0Var4 = d0Var;
                        obj = objP;
                        d0Var2 = d0Var4;
                        file = (File) obj;
                        if (file != null) {
                            Result.Error success2 = new Result.Success(file);
                            d0Var = d0Var2;
                            error = success2;
                        } else {
                            d0Var = d0Var2;
                            error = Result.Empty.INSTANCE;
                        }
                    }
                    return coroutine_suspended;
                }
                error = new Result.Error(new Exception("Unknown error occurred."));
            }
            d0Var.setValue(error);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public f0(@NotNull ok0.l lVar, @NotNull ti0.d dVar) {
        Intrinsics.checkNotNullParameter(lVar, "globalState");
        Intrinsics.checkNotNullParameter(dVar, "conversationClient");
        this.conversationClient = dVar;
        Result.Loading loading = Result.Loading.INSTANCE;
        po0.d0<Result<File>> d0VarA = s0.a(loading);
        this._transcriptState = d0VarA;
        this.transcriptState = po0.k.e0(d0VarA, s1.a(this), n0.a.c(), loading);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object u(Continuation<? super Result<? extends InputStream>> continuation) {
        return l2.k.e(3000L, new b(C0073f.e(this.conversationClient)), continuation);
    }

    @NotNull
    public final StateFlow<Result<File>> t() {
        return this.transcriptState;
    }

    @NotNull
    public final f2 v(@NotNull Context context, @NotNull String fileName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new c(context, fileName, null), 3, (Object) null);
    }

    public /* synthetic */ f0(ok0.l lVar, ti0.d dVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(lVar, (i & 2) != 0 ? lVar.getConversationClient() : dVar);
    }
}
