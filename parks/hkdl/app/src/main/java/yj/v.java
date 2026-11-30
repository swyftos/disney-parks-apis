package yj;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class v implements Function2<View, sg, h1> {
    public final f2<si.a> a;

    public v(f2<si.a> f2Var) {
        Intrinsics.checkNotNullParameter(f2Var, "composeInterfaceProvider");
        this.a = f2Var;
    }

    public void a(si.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "rootNode");
    }

    public final Object invoke(Object obj, Object obj2) {
        View view = (View) obj;
        sg sgVar = (sg) obj2;
        Intrinsics.checkNotNullParameter(view, "group");
        Intrinsics.checkNotNullParameter(sgVar, "viewBitmapProviderResult");
        si.a aVar = this.a.get();
        if (aVar != null && aVar.b(view)) {
            si.e eVarD = aVar.d(view, false, new k(sgVar));
            if (eVarD != null) {
                a(eVarD);
            }
            List listEmptyList = null;
            if (eVarD != null) {
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                if (viewGroup != null) {
                    le leVar = new le(new ze());
                    Intrinsics.checkNotNullParameter(viewGroup, "group");
                    Intrinsics.checkNotNullParameter(eVarD, "rootNode");
                    Intrinsics.checkNotNullParameter(leVar, "pathDescriptor");
                    listEmptyList = CollectionsKt.listOf(e0.a(eVarD, leVar.a(viewGroup)));
                }
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            return new h1.b(listEmptyList);
        }
        return h1.a.a;
    }
}
