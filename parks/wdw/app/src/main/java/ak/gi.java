package ak;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class gi extends Lambda implements Function1<yi.c, Boolean> {
    public static final gi l = new gi();

    public gi() {
        super(1);
    }

    public final Object invoke(Object obj) {
        yi.c cVar = (yi.c) obj;
        Intrinsics.checkNotNullParameter(cVar, "it");
        return Boolean.valueOf(cVar.getIsClickable());
    }
}
