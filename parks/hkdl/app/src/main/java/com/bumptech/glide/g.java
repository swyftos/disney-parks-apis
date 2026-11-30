package com.bumptech.glide;

import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001aA\u0010\u000b\u001a\u00020\n\"\u0004\b\u0000\u0010\u0005\"\u0018\b\u0001\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u0006*\b\u0012\u0004\u0012\u00028\u00000\u0007*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\t\u001a\u00028\u0001H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/bumptech/glide/n;", "Lcom/bumptech/glide/o;", "kotlin.jvm.PlatformType", com.baidu.mapsdkplatform.comapi.d.a, "(Lcom/bumptech/glide/n;)Lcom/bumptech/glide/o;", "ResourceT", "Lmh/i;", "Lcom/bumptech/glide/request/f;", "TargetAndRequestListenerT", "targetAndRequestListener", "", "b", "(Lcom/bumptech/glide/n;Lmh/i;)V", "ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class g {
    /* JADX WARN: Incorrect types in method signature: <ResourceT:Ljava/lang/Object;TargetAndRequestListenerT::Lmh/i<TResourceT;>;:Lcom/bumptech/glide/request/f<TResourceT;>;>(Lcom/bumptech/glide/n<TResourceT;>;TTargetAndRequestListenerT;)V */
    public static final void b(n nVar, mh.i iVar) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        Intrinsics.checkNotNullParameter(iVar, "targetAndRequestListener");
        nVar.N0(iVar, (com.bumptech.glide.request.f) iVar, new Executor() { // from class: com.bumptech.glide.f
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                g.c(runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(Runnable runnable) {
        runnable.run();
    }

    public static final o d(n<?> nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        return nVar.I0();
    }
}
