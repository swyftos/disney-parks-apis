package j3;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a%\u0010\u0005\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\t\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a9\u0010\u0010\u001a\u00020\u000e2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000e0\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a%\u0010\u0013\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0013\u0010\u0006¨\u0006\u0014"}, d2 = {"", "Lj3/c0;", "paragraphInfoList", "", "index", "b", "(Ljava/util/List;I)I", "", "y", "e", "(Ljava/util/List;F)I", "Lj3/e3;", "range", "Lkotlin/Function1;", "", "action", "f", "(Ljava/util/List;JLkotlin/jvm/functions/Function1;)V", "lineIndex", "d", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiParagraph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiParagraph.kt\nandroidx/compose/ui/text/MultiParagraphKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,1227:1\n1092#1,11:1232\n1092#1,11:1247\n1092#1,11:1258\n118#2,4:1228\n118#2,4:1243\n*S KotlinDebug\n*F\n+ 1 MultiParagraph.kt\nandroidx/compose/ui/text/MultiParagraphKt\n*L\n1022#1:1232,11\n1048#1:1247,11\n1082#1:1258,11\n1018#1:1228,4\n1029#1:1243,4\n*E\n"})
public final class z {
    public static final int b(@NotNull List<ParagraphInfo> list, int i6) {
        int i7;
        byte b6;
        int endIndex = ((ParagraphInfo) CollectionsKt.last(list)).getEndIndex();
        boolean z5 = false;
        if (!(i6 <= ((ParagraphInfo) CollectionsKt.last(list)).getEndIndex())) {
            p3.a.a("Index " + i6 + " should be less or equal than last line's end " + endIndex);
        }
        int size = list.size() - 1;
        int i8 = 0;
        while (true) {
            if (i8 > size) {
                i7 = -(i8 + 1);
                break;
            }
            i7 = (i8 + size) >>> 1;
            ParagraphInfo paragraphInfo = list.get(i7);
            if (paragraphInfo.getStartIndex() > i6) {
                b6 = 1;
            } else {
                b6 = paragraphInfo.getEndIndex() <= i6 ? (byte) -1 : (byte) 0;
            }
            if (b6 >= 0) {
                if (b6 <= 0) {
                    break;
                }
                size = i7 - 1;
            } else {
                i8 = i7 + 1;
            }
        }
        if (i7 >= 0 && i7 < list.size()) {
            z5 = true;
        }
        if (!z5) {
            p3.a.a("Found paragraph index " + i7 + " should be in range [0, " + list.size() + ").\nDebug info: index=" + i6 + ", paragraphs=[" + z3.b.e(list, null, null, null, 0, null, new Function1() { // from class: j3.y
                public final Object invoke(Object obj) {
                    return z.c((ParagraphInfo) obj);
                }
            }, 31, null) + ']');
        }
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence c(ParagraphInfo paragraphInfo) {
        return '[' + paragraphInfo.getStartIndex() + ", " + paragraphInfo.getEndIndex() + ')';
    }

    public static final int d(@NotNull List<ParagraphInfo> list, int i6) {
        byte b6;
        int size = list.size() - 1;
        int i7 = 0;
        while (i7 <= size) {
            int i8 = (i7 + size) >>> 1;
            ParagraphInfo paragraphInfo = list.get(i8);
            if (paragraphInfo.getStartLineIndex() > i6) {
                b6 = 1;
            } else {
                b6 = paragraphInfo.getEndLineIndex() <= i6 ? (byte) -1 : (byte) 0;
            }
            if (b6 < 0) {
                i7 = i8 + 1;
            } else {
                if (b6 <= 0) {
                    return i8;
                }
                size = i8 - 1;
            }
        }
        return -(i7 + 1);
    }

    public static final int e(@NotNull List<ParagraphInfo> list, float f6) {
        byte b6;
        if (f6 <= 0.0f) {
            return 0;
        }
        if (f6 >= ((ParagraphInfo) CollectionsKt.last(list)).getBottom()) {
            return CollectionsKt.getLastIndex(list);
        }
        int size = list.size() - 1;
        int i6 = 0;
        while (i6 <= size) {
            int i7 = (i6 + size) >>> 1;
            ParagraphInfo paragraphInfo = list.get(i7);
            if (paragraphInfo.getTop() > f6) {
                b6 = 1;
            } else {
                b6 = paragraphInfo.getBottom() <= f6 ? (byte) -1 : (byte) 0;
            }
            if (b6 < 0) {
                i6 = i7 + 1;
            } else {
                if (b6 <= 0) {
                    return i7;
                }
                size = i7 - 1;
            }
        }
        return -(i6 + 1);
    }

    public static final void f(@NotNull List<ParagraphInfo> list, long j6, @NotNull Function1<? super ParagraphInfo, Unit> function1) {
        int size = list.size();
        for (int iB = b(list, e3.l(j6)); iB < size; iB++) {
            ParagraphInfo paragraphInfo = list.get(iB);
            if (paragraphInfo.getStartIndex() >= e3.k(j6)) {
                return;
            }
            if (paragraphInfo.getStartIndex() != paragraphInfo.getEndIndex()) {
                function1.invoke(paragraphInfo);
            }
        }
    }
}
