package androidx.compose.ui.unit;

import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jivesoftware.smackx.jingle_filetransfer.element.JingleFileTransferChild;
import org.jivesoftware.smackx.jingle_filetransfer.element.Range;

/* JADX INFO: compiled from: Constraints.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a7\u0010\u0013\u001a\u00020\u000e2\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0013\u0010\u0010\u001a\u001c\u0010\u0017\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000eø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001e\u0010\u0017\u001a\u00020\u0018*\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0018H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0016\u001a\u001e\u0010\u001d\u001a\u00020\u0000*\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001e\u0010 \u001a\u00020\u0000*\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u001c\u001a*\u0010%\u001a\u00020\u000e*\u00020\u000e2\b\b\u0002\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\"\u001a\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006&"}, d2 = {"", "widthVal", "heightVal", "", "throwInvalidConstraintException", "(II)V", JingleFileTransferChild.ELEM_SIZE, "", "throwInvalidConstraintsSizeException", "(I)Ljava/lang/Void;", "minWidth", "maxWidth", "minHeight", "maxHeight", "Landroidx/compose/ui/unit/Constraints;", "createConstraints", "(IIII)J", "bitsNeedForSizeUnchecked", "(I)I", "Constraints", "otherConstraints", "constrain-N9IONVI", "(JJ)J", "constrain", "Landroidx/compose/ui/unit/IntSize;", "constrain-4WqzIAM", "width", "constrainWidth-K40F9xA", "(JI)I", "constrainWidth", "height", "constrainHeight-K40F9xA", "constrainHeight", "horizontal", PushTemplateConstants.DefaultValues.PRODUCT_CATALOG_VERTICAL_LAYOUT, "offset-NN6Ew-U", "(JII)J", Range.ATTR_OFFSET, "ui-unit_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConstraints.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Constraints.kt\nandroidx/compose/ui/unit/ConstraintsKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/unit/InlineClassHelperKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,634:1\n621#1:635\n627#1:636\n552#1,4:733\n552#1,4:739\n37#2,5:637\n101#3,10:642\n101#3,10:652\n101#3,10:662\n101#3,10:672\n101#3,10:684\n101#3,10:696\n101#3,10:708\n101#3,10:718\n105#3:732\n105#3:737\n105#3:738\n105#3:743\n105#3:744\n54#4:682\n59#4:694\n54#4:728\n59#4:730\n85#5:683\n90#5:695\n80#5:707\n85#5:729\n90#5:731\n30#6:706\n*S KotlinDebug\n*F\n+ 1 Constraints.kt\nandroidx/compose/ui/unit/ConstraintsKt\n*L\n440#1:635\n442#1:636\n546#1:733,4\n548#1:739,4\n486#1:637,5\n514#1:642,10\n515#1:652,10\n516#1:662,10\n517#1:672,10\n525#1:684,10\n526#1:696,10\n530#1:708,10\n533#1:718,10\n545#1:732\n546#1:737\n547#1:738\n548#1:743\n555#1:744\n525#1:682\n526#1:694\n538#1:728\n538#1:730\n525#1:683\n526#1:695\n524#1:707\n538#1:729\n538#1:731\n524#1:706\n*E\n"})
public final class ConstraintsKt {
    public static final int bitsNeedForSizeUnchecked(int i) {
        if (i < 8191) {
            return 13;
        }
        if (i < 32767) {
            return 15;
        }
        if (i < 65535) {
            return 16;
        }
        return i < 262143 ? 18 : 255;
    }

    public static final void throwInvalidConstraintException(int i, int i2) {
        throw new IllegalArgumentException("Can't represent a width of " + i + " and height of " + i2 + " in Constraints");
    }

    public static final Void throwInvalidConstraintsSizeException(int i) {
        throw new IllegalArgumentException("Can't represent a size of " + i + " in Constraints");
    }

    public static final long createConstraints(int i, int i2, int i3, int i4) {
        int i5 = i4 == Integer.MAX_VALUE ? i3 : i4;
        int iBitsNeedForSizeUnchecked = bitsNeedForSizeUnchecked(i5);
        int i6 = i2 == Integer.MAX_VALUE ? i : i2;
        int iBitsNeedForSizeUnchecked2 = bitsNeedForSizeUnchecked(i6);
        if (iBitsNeedForSizeUnchecked + iBitsNeedForSizeUnchecked2 > 31) {
            throwInvalidConstraintException(i6, i5);
        }
        int i7 = i2 + 1;
        int i8 = i4 + 1;
        int i9 = iBitsNeedForSizeUnchecked2 - 13;
        return Constraints.m2417constructorimpl((((long) (i7 & (~(i7 >> 31)))) << 33) | ((long) ((i9 >> 1) + (i9 & 1))) | (((long) i) << 2) | (((long) i3) << (iBitsNeedForSizeUnchecked2 + 2)) | (((long) (i8 & (~(i8 >> 31)))) << (iBitsNeedForSizeUnchecked2 + 33)));
    }

    public static /* synthetic */ long Constraints$default(int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = 0;
        }
        if ((i5 & 2) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        if ((i5 & 8) != 0) {
            i4 = Integer.MAX_VALUE;
        }
        return Constraints(i, i2, i3, i4);
    }

    public static final long Constraints(int i, int i2, int i3, int i4) {
        if (!((i3 >= 0) & (i2 >= i) & (i4 >= i3) & (i >= 0))) {
            InlineClassHelperKt.throwIllegalArgumentException("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return createConstraints(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: constrain-N9IONVI, reason: not valid java name */
    public static final long m2439constrainN9IONVI(long j, long j2) {
        int iM2429getMinWidthimpl = Constraints.m2429getMinWidthimpl(j);
        int iM2427getMaxWidthimpl = Constraints.m2427getMaxWidthimpl(j);
        int iM2428getMinHeightimpl = Constraints.m2428getMinHeightimpl(j);
        int iM2426getMaxHeightimpl = Constraints.m2426getMaxHeightimpl(j);
        int iM2429getMinWidthimpl2 = Constraints.m2429getMinWidthimpl(j2);
        if (iM2429getMinWidthimpl2 < iM2429getMinWidthimpl) {
            iM2429getMinWidthimpl2 = iM2429getMinWidthimpl;
        }
        if (iM2429getMinWidthimpl2 > iM2427getMaxWidthimpl) {
            iM2429getMinWidthimpl2 = iM2427getMaxWidthimpl;
        }
        int iM2427getMaxWidthimpl2 = Constraints.m2427getMaxWidthimpl(j2);
        if (iM2427getMaxWidthimpl2 >= iM2429getMinWidthimpl) {
            iM2429getMinWidthimpl = iM2427getMaxWidthimpl2;
        }
        if (iM2429getMinWidthimpl <= iM2427getMaxWidthimpl) {
            iM2427getMaxWidthimpl = iM2429getMinWidthimpl;
        }
        int iM2428getMinHeightimpl2 = Constraints.m2428getMinHeightimpl(j2);
        if (iM2428getMinHeightimpl2 < iM2428getMinHeightimpl) {
            iM2428getMinHeightimpl2 = iM2428getMinHeightimpl;
        }
        if (iM2428getMinHeightimpl2 > iM2426getMaxHeightimpl) {
            iM2428getMinHeightimpl2 = iM2426getMaxHeightimpl;
        }
        int iM2426getMaxHeightimpl2 = Constraints.m2426getMaxHeightimpl(j2);
        if (iM2426getMaxHeightimpl2 >= iM2428getMinHeightimpl) {
            iM2428getMinHeightimpl = iM2426getMaxHeightimpl2;
        }
        if (iM2428getMinHeightimpl <= iM2426getMaxHeightimpl) {
            iM2426getMaxHeightimpl = iM2428getMinHeightimpl;
        }
        return Constraints(iM2429getMinWidthimpl2, iM2427getMaxWidthimpl, iM2428getMinHeightimpl2, iM2426getMaxHeightimpl);
    }

    /* JADX INFO: renamed from: constrain-4WqzIAM, reason: not valid java name */
    public static final long m2438constrain4WqzIAM(long j, long j2) {
        int i = (int) (j2 >> 32);
        int iM2429getMinWidthimpl = Constraints.m2429getMinWidthimpl(j);
        int iM2427getMaxWidthimpl = Constraints.m2427getMaxWidthimpl(j);
        if (i < iM2429getMinWidthimpl) {
            i = iM2429getMinWidthimpl;
        }
        if (i <= iM2427getMaxWidthimpl) {
            iM2427getMaxWidthimpl = i;
        }
        int i2 = (int) (j2 & 4294967295L);
        int iM2428getMinHeightimpl = Constraints.m2428getMinHeightimpl(j);
        int iM2426getMaxHeightimpl = Constraints.m2426getMaxHeightimpl(j);
        if (i2 < iM2428getMinHeightimpl) {
            i2 = iM2428getMinHeightimpl;
        }
        if (i2 <= iM2426getMaxHeightimpl) {
            iM2426getMaxHeightimpl = i2;
        }
        return IntSize.m2495constructorimpl((((long) iM2427getMaxWidthimpl) << 32) | (((long) iM2426getMaxHeightimpl) & 4294967295L));
    }

    /* JADX INFO: renamed from: constrainWidth-K40F9xA, reason: not valid java name */
    public static final int m2441constrainWidthK40F9xA(long j, int i) {
        int iM2429getMinWidthimpl = Constraints.m2429getMinWidthimpl(j);
        int iM2427getMaxWidthimpl = Constraints.m2427getMaxWidthimpl(j);
        if (i < iM2429getMinWidthimpl) {
            i = iM2429getMinWidthimpl;
        }
        return i > iM2427getMaxWidthimpl ? iM2427getMaxWidthimpl : i;
    }

    /* JADX INFO: renamed from: constrainHeight-K40F9xA, reason: not valid java name */
    public static final int m2440constrainHeightK40F9xA(long j, int i) {
        int iM2428getMinHeightimpl = Constraints.m2428getMinHeightimpl(j);
        int iM2426getMaxHeightimpl = Constraints.m2426getMaxHeightimpl(j);
        if (i < iM2428getMinHeightimpl) {
            i = iM2428getMinHeightimpl;
        }
        return i > iM2426getMaxHeightimpl ? iM2426getMaxHeightimpl : i;
    }

    /* JADX INFO: renamed from: offset-NN6Ew-U, reason: not valid java name */
    public static final long m2442offsetNN6EwU(long j, int i, int i2) {
        int iM2429getMinWidthimpl = Constraints.m2429getMinWidthimpl(j) + i;
        if (iM2429getMinWidthimpl < 0) {
            iM2429getMinWidthimpl = 0;
        }
        int iM2427getMaxWidthimpl = Constraints.m2427getMaxWidthimpl(j);
        if (iM2427getMaxWidthimpl != Integer.MAX_VALUE && (iM2427getMaxWidthimpl = iM2427getMaxWidthimpl + i) < 0) {
            iM2427getMaxWidthimpl = 0;
        }
        int iM2428getMinHeightimpl = Constraints.m2428getMinHeightimpl(j) + i2;
        if (iM2428getMinHeightimpl < 0) {
            iM2428getMinHeightimpl = 0;
        }
        int iM2426getMaxHeightimpl = Constraints.m2426getMaxHeightimpl(j);
        return Constraints(iM2429getMinWidthimpl, iM2427getMaxWidthimpl, iM2428getMinHeightimpl, (iM2426getMaxHeightimpl == Integer.MAX_VALUE || (iM2426getMaxHeightimpl = iM2426getMaxHeightimpl + i2) >= 0) ? iM2426getMaxHeightimpl : 0);
    }
}
