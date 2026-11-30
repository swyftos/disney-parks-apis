package p001qg0;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002rg0.C0106c;
import zm0.d0;
import zm0.k;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0006¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u000b\u0010\u0014R(\u0010\u0019\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00160\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0010R+\u0010\u001c\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00160\u00128\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\u0014¨\u0006\u001d"}, d2 = {"Lqg0/g0;", "", "Lqg0/m;", "input", "<init>", "(Lqg0/m;)V", "Lqg0/n0;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "()Lqg0/n0;", "a", "Lqg0/m;", "getInput", "()Lqg0/m;", "Lzm0/d0;", "Lzm0/d0;", "stateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "state", "", "", "d", "linkStateFlow", "e", "getLinks", "links", "multiplatform-markdown-renderer_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownState.kt\ncom/mikepenz/markdown/model/MarkdownState\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n640#2:179\n1#3:180\n*S KotlinDebug\n*F\n+ 1 MarkdownState.kt\ncom/mikepenz/markdown/model/MarkdownState\n*L\n88#1:179\n88#1:180\n*E\n"})
public final class g0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Input input;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final d0<n0> stateFlow;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<n0> state;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final d0<Map<String, String>> linkStateFlow;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<Map<String, String>> links;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lqg0/n0;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lqg0/n0;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.mikepenz.markdown.model.MarkdownState$parse$2", f = "MarkdownState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super n0>, Object> {
        int o;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return g0.this.new a(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return g0.this.c();
        }

        public final Object invoke(p0 p0Var, Continuation<? super n0> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public g0(@NotNull Input input) {
        Intrinsics.checkNotNullParameter(input, "input");
        this.input = input;
        d0<n0> d0VarA = s0.a(new n0.Loading(input.getReferenceLinkHandler()));
        this.stateFlow = d0VarA;
        this.state = k.c(d0VarA);
        d0<Map<String, String>> d0VarA2 = s0.a(MapsKt.emptyMap());
        this.linkStateFlow = d0VarA2;
        this.links = k.c(d0VarA2);
    }

    @NotNull
    public final StateFlow<n0> a() {
        return this.state;
    }

    @Nullable
    public final Object b(@NotNull Continuation<? super n0> continuation) {
        return i.g(g1.a(), new a(null), continuation);
    }

    @NotNull
    public final n0 c() {
        n0 error;
        try {
            ro0.a aVarA = this.input.getParser().a(this.input.getContent());
            if (this.input.getLookupLinks()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C0106c.f(linkedHashMap, aVarA, this.input.getContent(), true, false, 16, null);
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    this.input.getReferenceLinkHandler().a((String) entry.getKey(), (String) entry.getValue());
                }
                this.linkStateFlow.setValue(linkedHashMap);
            }
            error = new n0.Success(aVarA, this.input.getContent(), this.input.getLookupLinks(), this.input.getReferenceLinkHandler());
        } catch (Throwable th) {
            error = new n0.Error(th, this.input.getReferenceLinkHandler());
        }
        this.stateFlow.setValue(error);
        return error;
    }
}
