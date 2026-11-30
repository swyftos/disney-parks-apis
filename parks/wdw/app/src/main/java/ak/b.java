package ak;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nComposeGestureTargetResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeGestureTargetResolver.kt\ncom/contentsquare/android/analytics/internal/uigestureinterceptor/compose/ComposeGestureTargetResolver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,86:1\n533#2,6:87\n533#2,6:93\n1855#2,2:99\n*S KotlinDebug\n*F\n+ 1 ComposeGestureTargetResolver.kt\ncom/contentsquare/android/analytics/internal/uigestureinterceptor/compose/ComposeGestureTargetResolver\n*L\n64#1:87,6\n65#1:93,6\n80#1:99,2\n*E\n"})
public final class b implements vl {

    @NotNull
    public final f2<ui.a> a;

    public b(@NotNull f2<ui.a> f2Var) {
        Intrinsics.checkNotNullParameter(f2Var, "composeInterfaceProvider");
        this.a = f2Var;
    }

    public static void b(ui.e eVar, ArrayList arrayList, bn bnVar) {
        if (((Boolean) bnVar.invoke(eVar)).booleanValue()) {
            arrayList.add(eVar);
            Iterator<T> it = eVar.g().iterator();
            while (it.hasNext()) {
                b((ui.e) it.next(), arrayList, bnVar);
            }
        }
    }

    @Override // ak.vl
    @Nullable
    public final dl a(@NotNull vl.a aVar) {
        View view;
        Object objPrevious;
        Intrinsics.checkNotNullParameter(aVar, "request");
        ui.a aVar2 = this.a.get();
        Object obj = null;
        if (aVar2 == null) {
            return null;
        }
        w3<View> w3Var = aVar.a;
        w3Var.getClass();
        ArrayList arrayList = new ArrayList();
        for (w3.a aVar3 = w3Var.b; aVar3 != null; aVar3 = aVar3.c) {
            Object obj2 = aVar3.a.get();
            if (obj2 != null) {
                arrayList.add(obj2);
            }
        }
        boolean z = false;
        View view2 = (View) CollectionsKt.getOrNull(arrayList, 0);
        if (view2 == null || (view = (View) CollectionsKt.getOrNull(arrayList, 1)) == null) {
            return null;
        }
        if (!aVar2.b(view2)) {
            view2 = (aVar2.g(view2) && aVar2.b(view)) ? view : null;
        }
        if (view2 == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        ui.e eVarB = ui.a.C0319a.b(aVar2, view2, true, null, 4, null);
        if (eVarB != null) {
            b(eVarB, arrayList2, new bn(aVar));
        }
        ListIterator listIterator = arrayList2.listIterator(arrayList2.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((ui.e) objPrevious).getIsClickable());
        ui.e eVar = (ui.e) objPrevious;
        if (eVar == null) {
            ListIterator listIterator2 = arrayList2.listIterator(arrayList2.size());
            while (listIterator2.hasPrevious()) {
                Object objPrevious2 = listIterator2.previous();
                if (!((ui.e) objPrevious2).getIsEmptyOverlay()) {
                    obj = objPrevious2;
                    break;
                }
            }
            eVar = (ui.e) obj;
        }
        dl.b pmVar = eVar == null ? dl.d : new pm(eVar);
        if ((pmVar instanceof pm) && ((pm) pmVar).a.getIsClickable()) {
            z = true;
        }
        return new dl(view2, pmVar, !z);
    }
}
