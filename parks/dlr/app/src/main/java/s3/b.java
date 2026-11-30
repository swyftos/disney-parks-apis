package s3;

import android.text.Spannable;
import androidx.emoji2.text.i;
import j3.Placeholder;
import j3.k0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import m3.j;
import org.jetbrains.annotations.NotNull;
import x3.v;
import x3.x;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a/\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a3\u0010\u000e\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\"\u001e\u0010\u0015\u001a\u00020\u000b*\u00020\u00108BX\u0082\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012\"\u001e\u0010\u001b\u001a\u00020\u000b*\u00020\u00168BX\u0082\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Landroid/text/Spannable;", "", "Lj3/e$d;", "Lj3/j0;", "placeholders", "Lx3/d;", "density", "", "d", "(Landroid/text/Spannable;Ljava/util/List;Lx3/d;)V", "placeholder", "", "start", "end", "c", "(Landroid/text/Spannable;Lj3/j0;IILx3/d;)V", "Lx3/v;", "a", "(J)I", "getSpanUnit--R2X_6o$annotations", "(J)V", "spanUnit", "Lj3/k0;", "b", "(I)I", "getSpanVerticalAlign-do9X-Gg$annotations", "(I)V", "spanVerticalAlign", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlaceholderExtensions.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaceholderExtensions.android.kt\nandroidx/compose/ui/text/platform/extensions/PlaceholderExtensions_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,93:1\n35#2,5:94\n13409#3,2:99\n*S KotlinDebug\n*F\n+ 1 PlaceholderExtensions.android.kt\nandroidx/compose/ui/text/platform/extensions/PlaceholderExtensions_androidKt\n*L\n35#1:94,5\n48#1:99,2\n*E\n"})
public final class b {
    private static final int a(long j6) {
        long jG = v.g(j6);
        x.Companion companion = x.INSTANCE;
        if (x.g(jG, companion.b())) {
            return 0;
        }
        return x.g(jG, companion.a()) ? 1 : 2;
    }

    private static final int b(int i6) {
        k0.Companion companion = k0.INSTANCE;
        if (k0.i(i6, companion.a())) {
            return 0;
        }
        if (k0.i(i6, companion.g())) {
            return 1;
        }
        if (k0.i(i6, companion.b())) {
            return 2;
        }
        if (k0.i(i6, companion.c())) {
            return 3;
        }
        if (k0.i(i6, companion.f())) {
            return 4;
        }
        if (k0.i(i6, companion.d())) {
            return 5;
        }
        if (k0.i(i6, companion.e())) {
            return 6;
        }
        throw new IllegalStateException("Invalid PlaceholderVerticalAlign");
    }

    private static final void c(Spannable spannable, Placeholder placeholder, int i6, int i7, x3.d dVar) {
        for (Object obj : spannable.getSpans(i6, i7, i.class)) {
            spannable.removeSpan((i) obj);
        }
        d.y(spannable, new j(v.h(placeholder.getWidth()), a(placeholder.getWidth()), v.h(placeholder.getHeight()), a(placeholder.getHeight()), dVar.getFontScale() * dVar.getDensity(), b(placeholder.getPlaceholderVerticalAlign())), i6, i7);
    }

    public static final void d(@NotNull Spannable spannable, @NotNull List<j3.e.Range<Placeholder>> list, @NotNull x3.d dVar) {
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            j3.e.Range<Placeholder> range = list.get(i6);
            c(spannable, range.a(), range.getStart(), range.getEnd(), dVar);
        }
    }
}
