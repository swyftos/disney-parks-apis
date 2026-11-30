package wl0;

import fm0.NodeInfo;
import io.heap.core.Heap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\u00020\b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lwl0/b;", "", "<init>", "()V", "", "Lfm0/a;", "invisibleToVisible", "visibleToInvisible", "", "a", "(Ljava/util/List;Ljava/util/List;)V", "autocapture_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b {
    public static final b a = new b();

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lwl0/c;", "it", "", "a", "(Lwl0/c;)V"}, k = 3, mv = {1, 8, 0})
    static final class a extends Lambda implements Function1<ComponentTransitionEvent, Unit> {
        a(gm0.a aVar) {
            super(1);
        }

        public final void a(ComponentTransitionEvent it) {
            Intrinsics.checkNotNullParameter(it, "it");
            Heap.trackComponentTransition$default(it.c(), it.d(), null, vl0.a.INSTANCE.b(), null, it.b(), 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ComponentTransitionEvent componentTransitionEvent) {
            a(componentTransitionEvent);
            return Unit.INSTANCE;
        }
    }

    private b() {
    }

    public final void a(List<NodeInfo> invisibleToVisible, List<NodeInfo> visibleToInvisible) {
        Intrinsics.checkNotNullParameter(invisibleToVisible, "invisibleToVisible");
        Intrinsics.checkNotNullParameter(visibleToInvisible, "visibleToInvisible");
        if (vl0.a.INSTANCE.c()) {
            ComponentTransitionEvent componentTransitionEvent = new ComponentTransitionEvent(invisibleToVisible, visibleToInvisible, wl0.a.a.a());
            bm0.a.a.b();
            zl0.a.a.c(componentTransitionEvent, new am0.a(), new a(null));
        }
    }
}
