package mv;

import androidx.lifecycle.e0;
import androidx.lifecycle.m0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a3\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u0002*\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"", "T", "Landroidx/lifecycle/m0;", "L", "Landroidx/lifecycle/e0;", "liveData", "", "a", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/m0;)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n*L\n1#1,67:1\n50#1:68\n*S KotlinDebug\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n*L\n66#1:68\n*E\n"})
public final class a {
    public static final <T, L extends m0<T>> void a(e0 e0Var, L l) {
        Intrinsics.checkNotNullParameter(e0Var, "<this>");
        Intrinsics.checkNotNullParameter(l, "liveData");
        l.removeObservers(e0Var);
    }
}
