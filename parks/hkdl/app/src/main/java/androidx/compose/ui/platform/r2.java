package androidx.compose.ui.platform;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import g3.TextLayoutResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import p004d3.AccessibilityAction;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\f\u001a\u0004\u0018\u00010\t*\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Ld3/o;", "configuration", "Lg3/u2;", "c", "(Ld3/o;)Lg3/u2;", "", "b", "(Ld3/o;)Ljava/lang/Float;", "", "Landroidx/compose/ui/platform/p2;", "", "id", "a", "(Ljava/util/List;I)Landroidx/compose/ui/platform/p2;", "Ld3/j;", "", "e", "(I)Ljava/lang/String;", "Landroidx/compose/ui/platform/AndroidViewsHandler;", "Landroid/view/View;", "d", "(Landroidx/compose/ui/platform/AndroidViewsHandler;I)Landroid/view/View;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemanticsUtils.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsUtils.android.kt\nandroidx/compose/ui/platform/SemanticsUtils_androidKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,123:1\n295#2,2:124\n*S KotlinDebug\n*F\n+ 1 SemanticsUtils.android.kt\nandroidx/compose/ui/platform/SemanticsUtils_androidKt\n*L\n122#1:124,2\n*E\n"})
public final class r2 {
    public static final p2 a(List<p2> list, int i6) {
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (list.get(i7).getSemanticsNodeId() == i6) {
                return list.get(i7);
            }
        }
        return null;
    }

    @SuppressLint({"PrimitiveInCollection"})
    public static final Float b(p004d3.o oVar) {
        Function1 function1A;
        ArrayList arrayList = new ArrayList();
        AccessibilityAction accessibilityAction = (AccessibilityAction) p004d3.p.a(oVar, p004d3.n.f11821a.h());
        if (accessibilityAction == null || (function1A = accessibilityAction.a()) == null || !((Boolean) function1A.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (Float) arrayList.get(0);
    }

    public static final TextLayoutResult c(p004d3.o oVar) {
        Function1 function1A;
        ArrayList arrayList = new ArrayList();
        AccessibilityAction accessibilityAction = (AccessibilityAction) p004d3.p.a(oVar, p004d3.n.f11821a.i());
        if (accessibilityAction == null || (function1A = accessibilityAction.a()) == null || !((Boolean) function1A.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (TextLayoutResult) arrayList.get(0);
    }

    public static final View d(AndroidViewsHandler androidViewsHandler, int i6) {
        Object next;
        Iterator<T> it = androidViewsHandler.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((w2.j0) ((Map.Entry) next).getKey()).getSemanticsId() != i6);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (AndroidViewHolder) entry.getValue();
        }
        return null;
    }

    public static final String e(int i6) {
        p004d3.j.Companion companion = p004d3.j.INSTANCE;
        if (p004d3.j.m(i6, companion.a())) {
            return "android.widget.Button";
        }
        if (p004d3.j.m(i6, companion.c())) {
            return "android.widget.CheckBox";
        }
        if (p004d3.j.m(i6, companion.f())) {
            return "android.widget.RadioButton";
        }
        if (p004d3.j.m(i6, companion.e())) {
            return "android.widget.ImageView";
        }
        if (p004d3.j.m(i6, companion.d())) {
            return "android.widget.Spinner";
        }
        if (p004d3.j.m(i6, companion.i())) {
            return "android.widget.NumberPicker";
        }
        return null;
    }
}
