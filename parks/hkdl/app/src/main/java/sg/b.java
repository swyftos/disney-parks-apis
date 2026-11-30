package sg;

import android.graphics.drawable.Drawable;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kn0.v;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import wg.q;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\b\u0003\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B#\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J)\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00028\u00002\u0010\u0010\u0019\u001a\f\u0012\u0006\b\u0000\u0012\u00028\u0000\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u0014J\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b!\u0010 J\u0019\u0010$\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J\u0011\u0010&\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b&\u0010'J9\u0010\u0016\u001a\u00020,2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010*\u001a\u0004\u0018\u00010\u00012\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b\u0016\u0010.J=\u0010\u001a\u001a\u00020,2\u0006\u0010\u0017\u001a\u00028\u00002\u0006\u0010*\u001a\u00020\u00012\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u00100\u001a\u00020/2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b\u001a\u00101R \u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010<\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u001e\u0010?\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010>R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u001d0@8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006D"}, d2 = {"Lsg/b;", "", "ResourceT", "Lmh/i;", "Lcom/bumptech/glide/request/f;", "Lkn0/v;", "Lsg/d;", "scope", "Lsg/g;", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "<init>", "(Lkn0/v;Lsg/g;)V", "", "onStart", "()V", "onStop", "onDestroy", "Landroid/graphics/drawable/Drawable;", "placeholder", "onLoadStarted", "(Landroid/graphics/drawable/Drawable;)V", "errorDrawable", "onLoadFailed", "resource", "Lnh/b;", "transition", "onResourceReady", "(Ljava/lang/Object;Lnh/b;)V", "onLoadCleared", "Lmh/h;", "cb", "getSize", "(Lmh/h;)V", "removeCallback", "Lcom/bumptech/glide/request/d;", "request", "setRequest", "(Lcom/bumptech/glide/request/d;)V", "getRequest", "()Lcom/bumptech/glide/request/d;", "Lwg/q;", "e", "model", "target", "", "isFirstResource", "(Lwg/q;Ljava/lang/Object;Lmh/i;Z)Z", "Lug/a;", "dataSource", "(Ljava/lang/Object;Ljava/lang/Object;Lmh/i;Lug/a;Z)Z", "a", "Lkn0/v;", "b", "Lsg/g;", "Lsg/i;", "c", "Lsg/i;", "resolvedSize", com.baidu.mapsdkplatform.comapi.d.a, "Lcom/bumptech/glide/request/d;", "currentRequest", "Lsg/h;", "Lsg/h;", "lastResource", "", "f", "Ljava/util/List;", "sizeReadyCallbacks", "ktx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlows.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Flows.kt\ncom/bumptech/glide/integration/ktx/FlowTarget\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,415:1\n1#2:416\n*E\n"})
final class b<ResourceT> implements mh.i<ResourceT>, com.bumptech.glide.request.f<ResourceT> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final v<d<ResourceT>> scope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final g size;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private volatile Size resolvedSize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private volatile com.bumptech.glide.request.d currentRequest;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private volatile Resource<ResourceT> lastResource;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final List<mh.h> sizeReadyCallbacks;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "ResourceT", "Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.bumptech.glide.integration.ktx.FlowTarget$1", f = "Flows.kt", i = {0}, l = {287}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nFlows.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Flows.kt\ncom/bumptech/glide/integration/ktx/FlowTarget$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,415:1\n1855#2,2:416\n*S KotlinDebug\n*F\n+ 1 Flows.kt\ncom/bumptech/glide/integration/ktx/FlowTarget$1\n*L\n294#1:416,2\n*E\n"})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        private /* synthetic */ Object k;
        final /* synthetic */ b<ResourceT> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(b<ResourceT> bVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.l = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.l, continuation);
            aVar.k = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                p0 p0Var2 = (p0) this.k;
                sg.a aVar = (sg.a) ((b) this.l).size;
                this.k = p0Var2;
                this.j = 1;
                Object objA = aVar.a(this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                p0Var = p0Var2;
                obj = objA;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p0Var = (p0) this.k;
                ResultKt.throwOnFailure(obj);
            }
            Size size = (Size) obj;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            b<ResourceT> bVar = this.l;
            synchronized (p0Var) {
                ((b) bVar).resolvedSize = size;
                objectRef.element = new ArrayList(((b) bVar).sizeReadyCallbacks);
                ((b) bVar).sizeReadyCallbacks.clear();
                Unit unit = Unit.INSTANCE;
            }
            Iterator it = ((Iterable) objectRef.element).iterator();
            while (it.hasNext()) {
                ((mh.h) it.next()).e(size.getWidth(), size.getHeight());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(v<? super d<ResourceT>> vVar, g gVar) {
        Intrinsics.checkNotNullParameter(vVar, "scope");
        Intrinsics.checkNotNullParameter(gVar, MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE);
        this.scope = vVar;
        this.size = gVar;
        this.sizeReadyCallbacks = new ArrayList();
        if (gVar instanceof ImmediateGlideSize) {
            this.resolvedSize = ((ImmediateGlideSize) gVar).getSize();
        } else if (gVar instanceof sg.a) {
            kotlinx.coroutines.i.d(vVar, (CoroutineContext) null, (r0) null, new a(this, null), 3, (Object) null);
        }
    }

    @Override // mh.i
    /* JADX INFO: renamed from: getRequest, reason: from getter */
    public com.bumptech.glide.request.d getCurrentRequest() {
        return this.currentRequest;
    }

    @Override // mh.i
    public void getSize(mh.h cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        Size size = this.resolvedSize;
        if (size != null) {
            cb.e(size.getWidth(), size.getHeight());
            return;
        }
        synchronized (this) {
            try {
                Size size2 = this.resolvedSize;
                if (size2 != null) {
                    cb.e(size2.getWidth(), size2.getHeight());
                    Unit unit = Unit.INSTANCE;
                } else {
                    this.sizeReadyCallbacks.add(cb);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // jh.l
    public void onDestroy() {
    }

    @Override // mh.i
    public void onLoadCleared(Drawable placeholder) {
        this.lastResource = null;
        this.scope.d(new Placeholder(j.CLEARED, placeholder));
    }

    @Override // mh.i
    public void onLoadFailed(Drawable errorDrawable) {
        this.scope.d(new Placeholder(j.FAILED, errorDrawable));
    }

    @Override // mh.i
    public void onLoadStarted(Drawable placeholder) {
        this.lastResource = null;
        this.scope.d(new Placeholder(j.RUNNING, placeholder));
    }

    @Override // mh.i
    public void onResourceReady(ResourceT resource, nh.b<? super ResourceT> transition) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        throw new UnsupportedOperationException();
    }

    @Override // jh.l
    public void onStart() {
    }

    @Override // jh.l
    public void onStop() {
    }

    @Override // mh.i
    public void removeCallback(mh.h cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        synchronized (this) {
            this.sizeReadyCallbacks.remove(cb);
        }
    }

    @Override // mh.i
    public void setRequest(com.bumptech.glide.request.d request) {
        this.currentRequest = request;
    }

    @Override // com.bumptech.glide.request.f
    public boolean onLoadFailed(q e, Object model, mh.i<ResourceT> target, boolean isFirstResource) {
        Intrinsics.checkNotNullParameter(target, "target");
        Resource<ResourceT> resource = this.lastResource;
        com.bumptech.glide.request.d dVar = this.currentRequest;
        if (resource == null || dVar == null || dVar.a() || dVar.isRunning()) {
            return false;
        }
        this.scope.V().d(resource.b());
        return false;
    }

    @Override // com.bumptech.glide.request.f
    public boolean onResourceReady(ResourceT resource, Object model, mh.i<ResourceT> target, ug.a dataSource, boolean isFirstResource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        com.bumptech.glide.request.d dVar = this.currentRequest;
        Resource<ResourceT> resource2 = new Resource<>((dVar == null || !dVar.a()) ? j.RUNNING : j.SUCCEEDED, resource, isFirstResource, dataSource);
        this.lastResource = resource2;
        this.scope.d(resource2);
        return true;
    }
}
