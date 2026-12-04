package kotlinx.p000serialization.internal;

import java.lang.ref.SoftReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes6.dex */
final class MutableSoftReference {
    public volatile SoftReference reference = new SoftReference(null);

    public final synchronized Object getOrSetWithLock(Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "factory");
        Object obj = this.reference.get();
        if (obj != null) {
            return obj;
        }
        Object objInvoke = function0.invoke();
        this.reference = new SoftReference(objInvoke);
        return objInvoke;
    }
}
