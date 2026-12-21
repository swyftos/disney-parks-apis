package androidx.compose.ui.text.input;

import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: EditingBuffer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0006"}, d2 = {"updateRangeAfterDelete", "Landroidx/compose/ui/text/TextRange;", "target", "deleted", "updateRangeAfterDelete-pWDy79M", "(JJ)J", "ui-text_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class EditingBufferKt {
    /* JADX INFO: renamed from: updateRangeAfterDelete-pWDy79M, reason: not valid java name */
    public static final long m2494updateRangeAfterDeletepWDy79M(long j, long j2) {
        int iM2402getLengthimpl;
        int iM2404getMinimpl = TextRange.m2404getMinimpl(j);
        int iM2403getMaximpl = TextRange.m2403getMaximpl(j);
        if (TextRange.m2408intersects5zctL8(j2, j)) {
            if (TextRange.m2396contains5zctL8(j2, j)) {
                iM2404getMinimpl = TextRange.m2404getMinimpl(j2);
                iM2403getMaximpl = iM2404getMinimpl;
            } else {
                if (TextRange.m2396contains5zctL8(j, j2)) {
                    iM2402getLengthimpl = TextRange.m2402getLengthimpl(j2);
                } else if (TextRange.m2397containsimpl(j2, iM2404getMinimpl)) {
                    iM2404getMinimpl = TextRange.m2404getMinimpl(j2);
                    iM2402getLengthimpl = TextRange.m2402getLengthimpl(j2);
                } else {
                    iM2403getMaximpl = TextRange.m2404getMinimpl(j2);
                }
                iM2403getMaximpl -= iM2402getLengthimpl;
            }
        } else if (iM2403getMaximpl > TextRange.m2404getMinimpl(j2)) {
            iM2404getMinimpl -= TextRange.m2402getLengthimpl(j2);
            iM2402getLengthimpl = TextRange.m2402getLengthimpl(j2);
            iM2403getMaximpl -= iM2402getLengthimpl;
        }
        return TextRangeKt.TextRange(iM2404getMinimpl, iM2403getMaximpl);
    }
}
