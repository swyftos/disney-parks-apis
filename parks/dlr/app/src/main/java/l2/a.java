package l2;

import java.text.BreakIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ljava/text/BreakIterator;", "", "currentIndex", "a", "(Ljava/text/BreakIterator;I)I", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class a {
    public static final int a(@NotNull BreakIterator breakIterator, int i) {
        Intrinsics.checkNotNullParameter(breakIterator, "<this>");
        try {
            int endIndex = breakIterator.getText().getEndIndex();
            if (i >= 0 && i <= endIndex) {
                return breakIterator.following(RangesKt.coerceIn(i - 1, 0, endIndex));
            }
        } catch (Exception unused) {
        }
        return -1;
    }
}
