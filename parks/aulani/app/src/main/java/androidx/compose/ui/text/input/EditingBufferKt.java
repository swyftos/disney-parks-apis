package androidx.compose.ui.text.input;

import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;

/* JADX INFO: compiled from: EditingBuffer.kt */
/* JADX INFO: loaded from: aulani-dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"updateRangeAfterDelete", "Landroidx/compose/ui/text/TextRange;", TypedValues.AttributesType.S_TARGET, "deleted", "updateRangeAfterDelete-pWDy79M", "(JJ)J", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class EditingBufferKt {
    /* JADX INFO: renamed from: updateRangeAfterDelete-pWDy79M, reason: not valid java name */
    public static final long m5910updateRangeAfterDeletepWDy79M(long j, long j2) {
        int iM5741getLengthimpl;
        int iM5743getMinimpl = TextRange.m5743getMinimpl(j);
        int iM5742getMaximpl = TextRange.m5742getMaximpl(j);
        if (TextRange.m5747intersects5zctL8(j2, j)) {
            if (TextRange.m5735contains5zctL8(j2, j)) {
                iM5743getMinimpl = TextRange.m5743getMinimpl(j2);
                iM5742getMaximpl = iM5743getMinimpl;
            } else {
                if (TextRange.m5735contains5zctL8(j, j2)) {
                    iM5741getLengthimpl = TextRange.m5741getLengthimpl(j2);
                } else if (TextRange.m5736containsimpl(j2, iM5743getMinimpl)) {
                    iM5743getMinimpl = TextRange.m5743getMinimpl(j2);
                    iM5741getLengthimpl = TextRange.m5741getLengthimpl(j2);
                } else {
                    iM5742getMaximpl = TextRange.m5743getMinimpl(j2);
                }
                iM5742getMaximpl -= iM5741getLengthimpl;
            }
        } else if (iM5742getMaximpl > TextRange.m5743getMinimpl(j2)) {
            iM5743getMinimpl -= TextRange.m5741getLengthimpl(j2);
            iM5741getLengthimpl = TextRange.m5741getLengthimpl(j2);
            iM5742getMaximpl -= iM5741getLengthimpl;
        }
        return TextRangeKt.TextRange(iM5743getMinimpl, iM5742getMaximpl);
    }
}
