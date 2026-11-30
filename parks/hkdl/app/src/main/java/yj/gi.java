package yj;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class gi extends Lambda implements Function1<wi.c, Boolean> {
    public static final gi a = new gi();

    public gi() {
        super(1);
    }

    public final Object invoke(Object obj) {
        wi.c cVar = (wi.c) obj;
        Intrinsics.checkNotNullParameter(cVar, "it");
        return Boolean.valueOf(cVar.getIsClickable());
    }
}
