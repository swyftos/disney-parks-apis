package am0;

import fm0.NodeInfo;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import wl0.ComponentTransitionEvent;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lam0/a;", "Lyl0/a;", "Lwl0/c;", "<init>", "()V", "obfuscated", "", "", "classMap", "b", "(Lwl0/c;Ljava/util/Map;)Lwl0/c;", "a", "autocapture_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a implements yl0.a<ComponentTransitionEvent> {
    private static final c b = new c();

    @Override // yl0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ComponentTransitionEvent a(ComponentTransitionEvent obfuscated, Map<String, String> classMap) {
        Intrinsics.checkNotNullParameter(obfuscated, "obfuscated");
        Intrinsics.checkNotNullParameter(classMap, "classMap");
        List<NodeInfo> listC = obfuscated.c();
        c cVar = b;
        return obfuscated.a(b.a(listC, cVar, classMap), b.a(obfuscated.d(), cVar, classMap), b.a(obfuscated.b(), cVar, classMap));
    }
}
