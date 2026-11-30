package f0;

import android.text.Annotation;
import android.text.SpannableString;
import android.text.Spanned;
import androidx.compose.ui.platform.c1;
import g3.SpanStyle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\u001a\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0080@¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0007\u001a\u00020\u0006*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\f\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/platform/c1;", "Lg3/e;", "d", "(Landroidx/compose/ui/platform/c1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(Lg3/e;)Landroidx/compose/ui/platform/c1;", "", "c", "(Landroidx/compose/ui/platform/c1;)Z", "", "b", "(Lg3/e;)Ljava/lang/CharSequence;", "a", "(Ljava/lang/CharSequence;)Lg3/e;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nClipboardUtils.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClipboardUtils.android.kt\nandroidx/compose/foundation/internal/ClipboardUtils_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,557:1\n35#2,5:558\n*S KotlinDebug\n*F\n+ 1 ClipboardUtils.android.kt\nandroidx/compose/foundation/internal/ClipboardUtils_androidKt\n*L\n95#1:558,5\n*E\n"})
public final class b {
    public static final g3.e a(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        if (!(charSequence instanceof Spanned)) {
            return new g3.e(charSequence.toString(), null, 2, null);
        }
        Spanned spanned = (Spanned) charSequence;
        int i6 = 0;
        Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, spanned.length(), Annotation.class);
        ArrayList arrayList = new ArrayList();
        int lastIndex = ArraysKt.getLastIndex(annotationArr);
        if (lastIndex >= 0) {
            while (true) {
                Annotation annotation = annotationArr[i6];
                if (Intrinsics.areEqual(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                    arrayList.add(new g3.e.Range(new c(annotation.getValue()).k(), spanned.getSpanStart(annotation), spanned.getSpanEnd(annotation)));
                }
                if (i6 == lastIndex) {
                    break;
                }
                i6++;
            }
        }
        return new g3.e(charSequence.toString(), arrayList, null, 4, null);
    }

    public static final CharSequence b(g3.e eVar) {
        if (eVar.h().isEmpty()) {
            return eVar.getText();
        }
        SpannableString spannableString = new SpannableString(eVar.getText());
        d dVar = new d();
        List<g3.e.Range<SpanStyle>> listH = eVar.h();
        int size = listH.size();
        for (int i6 = 0; i6 < size; i6++) {
            g3.e.Range<SpanStyle> range = listH.get(i6);
            SpanStyle spanStyleA = range.a();
            int start = range.getStart();
            int end = range.getEnd();
            dVar.q();
            dVar.e(spanStyleA);
            spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", dVar.p()), start, end, 33);
        }
        return spannableString;
    }

    public static final boolean c(c1 c1Var) {
        return a.a(c1Var);
    }

    public static final Object d(c1 c1Var, Continuation<? super g3.e> continuation) {
        return a.b(c1Var);
    }

    public static final c1 e(g3.e eVar) {
        return a.c(eVar);
    }
}
