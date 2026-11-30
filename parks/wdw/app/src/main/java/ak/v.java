package ak;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public class v implements Function2<View, sg, h1> {

    @NotNull
    public final f2<ui.a> a;

    public v(@NotNull f2<ui.a> f2Var) {
        Intrinsics.checkNotNullParameter(f2Var, "composeInterfaceProvider");
        this.a = f2Var;
    }

    public void a(@NotNull ui.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "rootNode");
    }

    public final Object invoke(Object obj, Object obj2) {
        View view = (View) obj;
        sg sgVar = (sg) obj2;
        Intrinsics.checkNotNullParameter(view, "group");
        Intrinsics.checkNotNullParameter(sgVar, "viewBitmapProviderResult");
        ui.a aVar = this.a.get();
        if (aVar != null && aVar.b(view)) {
            ui.e eVarE = aVar.e(view, false, new k(sgVar));
            if (eVarE != null) {
                a(eVarE);
            }
            List listEmptyList = null;
            if (eVarE != null) {
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                if (viewGroup != null) {
                    le leVar = new le(new ze());
                    Intrinsics.checkNotNullParameter(viewGroup, "group");
                    Intrinsics.checkNotNullParameter(eVarE, "rootNode");
                    Intrinsics.checkNotNullParameter(leVar, "pathDescriptor");
                    listEmptyList = CollectionsKt.listOf(e0.a(eVarE, leVar.a(viewGroup)));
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
