package androidx.view;

import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a.\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME, "Lkotlin/Function1;", "Landroidx/navigation/c0;", "", "Lkotlin/ExtensionFunctionType;", "builder", "Landroidx/navigation/u;", "a", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Landroidx/navigation/u;", "navigation-common_release"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/navigation/NamedNavArgumentKt")
final /* synthetic */ class w {
    public static final u a(String str, Function1<? super c0, Unit> function1) {
        Intrinsics.checkNotNullParameter(str, MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME);
        Intrinsics.checkNotNullParameter(function1, "builder");
        c0 c0Var = new c0();
        function1.invoke(c0Var);
        return new u(str, c0Var.a());
    }
}
