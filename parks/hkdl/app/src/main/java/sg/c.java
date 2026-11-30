package sg;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.bumptech.glide.n;
import com.bumptech.glide.o;
import kn0.t;
import kn0.v;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ln0.k;
import ph.l;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a7\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a7\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\t\u0010\b\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "ResourceT", "Lcom/bumptech/glide/n;", "Lsg/g;", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "Lln0/i;", "Lsg/d;", "b", "(Lcom/bumptech/glide/n;Lsg/g;)Lln0/i;", "a", "", "", "c", "(I)Z", "ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class c {

    /* JADX INFO: Add missing generic type declarations: [ResourceT] */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "ResourceT", "Lkn0/v;", "Lsg/d;", "", "<anonymous>", "(Lkn0/v;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.bumptech.glide.integration.ktx.FlowsKt$flow$2", f = "Flows.kt", i = {}, l = {236}, m = "invokeSuspend", n = {}, s = {})
    static final class a<ResourceT> extends SuspendLambda implements Function2<v<? super d<ResourceT>>, Continuation<? super Unit>, Object> {
        int j;
        private /* synthetic */ Object k;
        final /* synthetic */ g l;
        final /* synthetic */ n<ResourceT> m;
        final /* synthetic */ o n;

        /* JADX INFO: renamed from: sg.c$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "ResourceT", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        static final class C0245a extends Lambda implements Function0<Unit> {
            final /* synthetic */ o a;
            final /* synthetic */ b<ResourceT> b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0245a(o oVar, b<ResourceT> bVar) {
                super(0);
                this.a = oVar;
                this.b = bVar;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m51invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m51invoke() {
                this.a.f(this.b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(g gVar, n<ResourceT> nVar, o oVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.l = gVar;
            this.m = nVar;
            this.n = oVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.l, this.m, this.n, continuation);
            aVar.k = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                v vVar = (v) this.k;
                b bVar = new b(vVar, this.l);
                com.bumptech.glide.g.b(this.m, bVar);
                C0245a c0245a = new C0245a(this.n, bVar);
                this.j = 1;
                if (t.b(vVar, c0245a, this) == coroutine_suspended) {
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

        public final Object invoke(v<? super d<ResourceT>> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private static final <ResourceT> ln0.i<d<ResourceT>> a(n<ResourceT> nVar, g gVar) {
        return k.f(new a(gVar, nVar, com.bumptech.glide.g.d(nVar), null));
    }

    public static final <ResourceT> ln0.i<d<ResourceT>> b(n<ResourceT> nVar, g gVar) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        Intrinsics.checkNotNullParameter(gVar, MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE);
        return a(nVar, gVar);
    }

    public static final boolean c(int i) {
        return l.t(i);
    }
}
