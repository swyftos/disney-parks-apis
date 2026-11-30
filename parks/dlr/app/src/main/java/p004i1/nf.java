package p004i1;

import androidx.compose.ui.graphics.i0;
import b1.SelectionColors;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\bN\b\u0007\u0018\u00002\u00020\u0001Bß\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u0012\u0006\u0010\u001b\u001a\u00020\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u0002\u0012\u0006\u0010\u001d\u001a\u00020\u0002\u0012\u0006\u0010\u001e\u001a\u00020\u0002\u0012\u0006\u0010\u001f\u001a\u00020\u0002\u0012\u0006\u0010 \u001a\u00020\u0002\u0012\u0006\u0010!\u001a\u00020\u0002\u0012\u0006\u0010\"\u001a\u00020\u0002\u0012\u0006\u0010#\u001a\u00020\u0002\u0012\u0006\u0010$\u001a\u00020\u0002\u0012\u0006\u0010%\u001a\u00020\u0002\u0012\u0006\u0010&\u001a\u00020\u0002\u0012\u0006\u0010'\u001a\u00020\u0002\u0012\u0006\u0010(\u001a\u00020\u0002\u0012\u0006\u0010)\u001a\u00020\u0002\u0012\u0006\u0010*\u001a\u00020\u0002\u0012\u0006\u0010+\u001a\u00020\u0002\u0012\u0006\u0010,\u001a\u00020\u0002\u0012\u0006\u0010-\u001a\u00020\u0002\u0012\u0006\u0010.\u001a\u00020\u0002¢\u0006\u0004\b/\u00100J½\u0003\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u00022\b\b\u0002\u0010\u001c\u001a\u00020\u00022\b\b\u0002\u0010\u001d\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0002\u0010\u001f\u001a\u00020\u00022\b\b\u0002\u0010 \u001a\u00020\u00022\b\b\u0002\u0010!\u001a\u00020\u00022\b\b\u0002\u0010\"\u001a\u00020\u00022\b\b\u0002\u0010#\u001a\u00020\u00022\b\b\u0002\u0010$\u001a\u00020\u00022\b\b\u0002\u0010%\u001a\u00020\u00022\b\b\u0002\u0010&\u001a\u00020\u00022\b\b\u0002\u0010'\u001a\u00020\u00022\b\b\u0002\u0010(\u001a\u00020\u00022\b\b\u0002\u0010)\u001a\u00020\u00022\b\b\u0002\u0010*\u001a\u00020\u00022\b\b\u0002\u0010+\u001a\u00020\u00022\b\b\u0002\u0010,\u001a\u00020\u00022\b\b\u0002\u0010-\u001a\u00020\u00022\b\b\u0002\u0010.\u001a\u00020\u0002¢\u0006\u0004\b1\u00102J#\u00105\u001a\u00020\r*\u0004\u0018\u00010\r2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\r03H\u0000¢\u0006\u0004\b5\u00106J'\u0010;\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\b;\u0010<J'\u0010=\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\b=\u0010<J'\u0010>\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\b>\u0010<J'\u0010?\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\b?\u0010<J'\u0010@\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\b@\u0010<J'\u0010A\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\bA\u0010<J'\u0010B\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\bB\u0010<J'\u0010C\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\bC\u0010<J'\u0010D\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\bD\u0010<J'\u0010E\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\bE\u0010<J\u0017\u0010F\u001a\u00020\u00022\u0006\u00109\u001a\u000207H\u0001¢\u0006\u0004\bF\u0010GJ\u001a\u0010I\u001a\u0002072\b\u0010H\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bL\u0010MR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b?\u0010O\u001a\u0004\bR\u0010QR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010O\u001a\u0004\bS\u0010QR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bT\u0010O\u001a\u0004\bU\u0010QR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bV\u0010O\u001a\u0004\bW\u0010QR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bF\u0010O\u001a\u0004\bX\u0010QR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bY\u0010O\u001a\u0004\bZ\u0010QR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b>\u0010O\u001a\u0004\b[\u0010QR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bA\u0010O\u001a\u0004\b\\\u0010QR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b;\u0010O\u001a\u0004\b]\u0010QR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b@\u0010^\u001a\u0004\bY\u0010_R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bD\u0010O\u001a\u0004\b`\u0010QR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bE\u0010O\u001a\u0004\ba\u0010QR\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bC\u0010O\u001a\u0004\bb\u0010QR\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u0010O\u001a\u0004\bc\u0010QR\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bB\u0010O\u001a\u0004\bd\u0010QR\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b=\u0010O\u001a\u0004\be\u0010QR\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bf\u0010O\u001a\u0004\bg\u0010QR\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bh\u0010O\u001a\u0004\bi\u0010QR\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bj\u0010O\u001a\u0004\bk\u0010QR\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bl\u0010O\u001a\u0004\bm\u0010QR\u0017\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bn\u0010O\u001a\u0004\bo\u0010QR\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bp\u0010O\u001a\u0004\bq\u0010QR\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\br\u0010O\u001a\u0004\bs\u0010QR\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bt\u0010O\u001a\u0004\bu\u0010QR\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bv\u0010O\u001a\u0004\bw\u0010QR\u0017\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bx\u0010O\u001a\u0004\by\u0010QR\u0017\u0010\u001f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bz\u0010O\u001a\u0004\b{\u0010QR\u0017\u0010 \u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b|\u0010O\u001a\u0004\b}\u0010QR\u0017\u0010!\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b~\u0010O\u001a\u0004\b\u007f\u0010QR\u0019\u0010\"\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010O\u001a\u0005\b\u0081\u0001\u0010QR\u0019\u0010#\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010O\u001a\u0005\b\u0083\u0001\u0010QR\u0019\u0010$\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010O\u001a\u0005\b\u0085\u0001\u0010QR\u0019\u0010%\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010O\u001a\u0005\b\u0087\u0001\u0010QR\u0019\u0010&\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010O\u001a\u0005\b\u0089\u0001\u0010QR\u0018\u0010'\u001a\u00020\u00028\u0006¢\u0006\r\n\u0004\bO\u0010O\u001a\u0005\b\u008a\u0001\u0010QR\u0019\u0010(\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010O\u001a\u0005\b\u008c\u0001\u0010QR\u0019\u0010)\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010O\u001a\u0005\b\u008e\u0001\u0010QR\u0019\u0010*\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010O\u001a\u0005\b\u0090\u0001\u0010QR\u0019\u0010+\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0091\u0001\u0010O\u001a\u0005\b\u0092\u0001\u0010QR\u0019\u0010,\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0093\u0001\u0010O\u001a\u0005\b\u0094\u0001\u0010QR\u0019\u0010-\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0095\u0001\u0010O\u001a\u0005\b\u0096\u0001\u0010QR\u0019\u0010.\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0097\u0001\u0010O\u001a\u0005\b\u0098\u0001\u0010Q¨\u0006\u0099\u0001"}, d2 = {"Li1/nf;", "", "Landroidx/compose/ui/graphics/i0;", "focusedTextColor", "unfocusedTextColor", "disabledTextColor", "errorTextColor", "focusedContainerColor", "unfocusedContainerColor", "disabledContainerColor", "errorContainerColor", "cursorColor", "errorCursorColor", "Lb1/o2;", "textSelectionColors", "focusedIndicatorColor", "unfocusedIndicatorColor", "disabledIndicatorColor", "errorIndicatorColor", "focusedLeadingIconColor", "unfocusedLeadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "focusedTrailingIconColor", "unfocusedTrailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "focusedPlaceholderColor", "unfocusedPlaceholderColor", "disabledPlaceholderColor", "errorPlaceholderColor", "focusedSupportingTextColor", "unfocusedSupportingTextColor", "disabledSupportingTextColor", "errorSupportingTextColor", "focusedPrefixColor", "unfocusedPrefixColor", "disabledPrefixColor", "errorPrefixColor", "focusedSuffixColor", "unfocusedSuffixColor", "disabledSuffixColor", "errorSuffixColor", "<init>", "(JJJJJJJJJJLb1/o2;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "c", "(JJJJJJJJJJLb1/o2;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJ)Li1/nf;", "Lkotlin/Function0;", "block", "o", "(Lb1/o2;Lkotlin/jvm/functions/Function0;)Lb1/o2;", "", "enabled", "isError", "focused", "j", "(ZZZ)J", "q", "h", "b", "k", "i", "p", "n", "l", "m", "f", "(Z)J", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "J", "getFocusedTextColor-0d7_KjU", "()J", "getUnfocusedTextColor-0d7_KjU", "getDisabledTextColor-0d7_KjU", "d", "getErrorTextColor-0d7_KjU", "e", "getFocusedContainerColor-0d7_KjU", "getUnfocusedContainerColor-0d7_KjU", "g", "getDisabledContainerColor-0d7_KjU", "getErrorContainerColor-0d7_KjU", "getCursorColor-0d7_KjU", "getErrorCursorColor-0d7_KjU", "Lb1/o2;", "()Lb1/o2;", "getFocusedIndicatorColor-0d7_KjU", "getUnfocusedIndicatorColor-0d7_KjU", "getDisabledIndicatorColor-0d7_KjU", "getErrorIndicatorColor-0d7_KjU", "getFocusedLeadingIconColor-0d7_KjU", "getUnfocusedLeadingIconColor-0d7_KjU", "r", "getDisabledLeadingIconColor-0d7_KjU", "s", "getErrorLeadingIconColor-0d7_KjU", "t", "getFocusedTrailingIconColor-0d7_KjU", "u", "getUnfocusedTrailingIconColor-0d7_KjU", "v", "getDisabledTrailingIconColor-0d7_KjU", "w", "getErrorTrailingIconColor-0d7_KjU", "x", "getFocusedLabelColor-0d7_KjU", "y", "getUnfocusedLabelColor-0d7_KjU", "z", "getDisabledLabelColor-0d7_KjU", "A", "getErrorLabelColor-0d7_KjU", "B", "getFocusedPlaceholderColor-0d7_KjU", "C", "getUnfocusedPlaceholderColor-0d7_KjU", "D", "getDisabledPlaceholderColor-0d7_KjU", "E", "getErrorPlaceholderColor-0d7_KjU", "F", "getFocusedSupportingTextColor-0d7_KjU", "G", "getUnfocusedSupportingTextColor-0d7_KjU", "H", "getDisabledSupportingTextColor-0d7_KjU", "I", "getErrorSupportingTextColor-0d7_KjU", "getFocusedPrefixColor-0d7_KjU", "K", "getUnfocusedPrefixColor-0d7_KjU", "L", "getDisabledPrefixColor-0d7_KjU", "M", "getErrorPrefixColor-0d7_KjU", "N", "getFocusedSuffixColor-0d7_KjU", "O", "getUnfocusedSuffixColor-0d7_KjU", "P", "getDisabledSuffixColor-0d7_KjU", "Q", "getErrorSuffixColor-0d7_KjU", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material3/TextFieldColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,2045:1\n646#2:2046\n635#2:2047\n646#2:2048\n635#2:2049\n646#2:2050\n635#2:2051\n646#2:2052\n635#2:2053\n646#2:2054\n635#2:2055\n646#2:2056\n635#2:2057\n646#2:2058\n635#2:2059\n646#2:2060\n635#2:2061\n646#2:2062\n635#2:2063\n646#2:2064\n635#2:2065\n646#2:2066\n635#2:2067\n646#2:2068\n635#2:2069\n646#2:2070\n635#2:2071\n646#2:2072\n635#2:2073\n646#2:2074\n635#2:2075\n646#2:2076\n635#2:2077\n646#2:2078\n635#2:2079\n646#2:2080\n635#2:2081\n646#2:2082\n635#2:2083\n646#2:2084\n635#2:2085\n646#2:2086\n635#2:2087\n646#2:2088\n635#2:2089\n646#2:2090\n635#2:2091\n646#2:2092\n635#2:2093\n646#2:2094\n635#2:2095\n646#2:2096\n635#2:2097\n646#2:2098\n635#2:2099\n646#2:2100\n635#2:2101\n646#2:2102\n635#2:2103\n646#2:2104\n635#2:2105\n646#2:2106\n635#2:2107\n646#2:2108\n635#2:2109\n646#2:2110\n635#2:2111\n646#2:2112\n635#2:2113\n646#2:2114\n635#2:2115\n646#2:2116\n635#2:2117\n646#2:2118\n635#2:2119\n646#2:2120\n635#2:2121\n646#2:2122\n635#2:2123\n646#2:2124\n635#2:2125\n646#2:2126\n635#2:2127\n646#2:2128\n635#2:2129\n*S KotlinDebug\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material3/TextFieldColors\n*L\n1645#1:2046\n1645#1:2047\n1646#1:2048\n1646#1:2049\n1647#1:2050\n1647#1:2051\n1648#1:2052\n1648#1:2053\n1649#1:2054\n1649#1:2055\n1650#1:2056\n1650#1:2057\n1651#1:2058\n1651#1:2059\n1652#1:2060\n1652#1:2061\n1653#1:2062\n1653#1:2063\n1654#1:2064\n1654#1:2065\n1656#1:2066\n1656#1:2067\n1657#1:2068\n1657#1:2069\n1658#1:2070\n1658#1:2071\n1659#1:2072\n1659#1:2073\n1660#1:2074\n1660#1:2075\n1661#1:2076\n1661#1:2077\n1662#1:2078\n1662#1:2079\n1663#1:2080\n1663#1:2081\n1664#1:2082\n1664#1:2083\n1665#1:2084\n1665#1:2085\n1666#1:2086\n1666#1:2087\n1667#1:2088\n1667#1:2089\n1668#1:2090\n1668#1:2091\n1669#1:2092\n1669#1:2093\n1670#1:2094\n1670#1:2095\n1671#1:2096\n1671#1:2097\n1672#1:2098\n1672#1:2099\n1673#1:2100\n1673#1:2101\n1674#1:2102\n1674#1:2103\n1675#1:2104\n1675#1:2105\n1676#1:2106\n1676#1:2107\n1677#1:2108\n1677#1:2109\n1678#1:2110\n1678#1:2111\n1679#1:2112\n1679#1:2113\n1680#1:2114\n1680#1:2115\n1681#1:2116\n1681#1:2117\n1682#1:2118\n1682#1:2119\n1683#1:2120\n1683#1:2121\n1684#1:2122\n1684#1:2123\n1685#1:2124\n1685#1:2125\n1686#1:2126\n1686#1:2127\n1687#1:2128\n1687#1:2129\n*E\n"})
public final class nf {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final long errorLabelColor;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final long focusedPlaceholderColor;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final long unfocusedPlaceholderColor;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final long disabledPlaceholderColor;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final long errorPlaceholderColor;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final long focusedSupportingTextColor;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final long unfocusedSupportingTextColor;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final long disabledSupportingTextColor;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final long errorSupportingTextColor;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final long focusedPrefixColor;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private final long unfocusedPrefixColor;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final long disabledPrefixColor;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final long errorPrefixColor;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final long focusedSuffixColor;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private final long unfocusedSuffixColor;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final long disabledSuffixColor;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final long errorSuffixColor;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long focusedTextColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long unfocusedTextColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long disabledTextColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long errorTextColor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final long focusedContainerColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final long unfocusedContainerColor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final long disabledContainerColor;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final long errorContainerColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final long cursorColor;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final long errorCursorColor;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final SelectionColors textSelectionColors;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final long focusedIndicatorColor;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final long unfocusedIndicatorColor;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final long disabledIndicatorColor;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final long errorIndicatorColor;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final long focusedLeadingIconColor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final long unfocusedLeadingIconColor;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final long disabledLeadingIconColor;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final long errorLeadingIconColor;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final long focusedTrailingIconColor;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final long unfocusedTrailingIconColor;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final long disabledTrailingIconColor;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final long errorTrailingIconColor;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final long focusedLabelColor;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final long unfocusedLabelColor;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final long disabledLabelColor;

    public /* synthetic */ nf(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, SelectionColors selectionColors, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, selectionColors, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j40, j41, j42, j43, j44, j45, j46, j47);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SelectionColors e(nf nfVar) {
        return nfVar.textSelectionColors;
    }

    public final long b(boolean enabled, boolean isError, boolean focused) {
        if (!enabled) {
            return this.disabledContainerColor;
        }
        if (isError) {
            return this.errorContainerColor;
        }
        return focused ? this.focusedContainerColor : this.unfocusedContainerColor;
    }

    @NotNull
    public final nf c(long focusedTextColor, long unfocusedTextColor, long disabledTextColor, long errorTextColor, long focusedContainerColor, long unfocusedContainerColor, long disabledContainerColor, long errorContainerColor, long cursorColor, long errorCursorColor, @Nullable SelectionColors textSelectionColors, long focusedIndicatorColor, long unfocusedIndicatorColor, long disabledIndicatorColor, long errorIndicatorColor, long focusedLeadingIconColor, long unfocusedLeadingIconColor, long disabledLeadingIconColor, long errorLeadingIconColor, long focusedTrailingIconColor, long unfocusedTrailingIconColor, long disabledTrailingIconColor, long errorTrailingIconColor, long focusedLabelColor, long unfocusedLabelColor, long disabledLabelColor, long errorLabelColor, long focusedPlaceholderColor, long unfocusedPlaceholderColor, long disabledPlaceholderColor, long errorPlaceholderColor, long focusedSupportingTextColor, long unfocusedSupportingTextColor, long disabledSupportingTextColor, long errorSupportingTextColor, long focusedPrefixColor, long unfocusedPrefixColor, long disabledPrefixColor, long errorPrefixColor, long focusedSuffixColor, long unfocusedSuffixColor, long disabledSuffixColor, long errorSuffixColor) {
        return new nf(focusedTextColor != 16 ? focusedTextColor : this.focusedTextColor, unfocusedTextColor != 16 ? unfocusedTextColor : this.unfocusedTextColor, disabledTextColor != 16 ? disabledTextColor : this.disabledTextColor, errorTextColor != 16 ? errorTextColor : this.errorTextColor, focusedContainerColor != 16 ? focusedContainerColor : this.focusedContainerColor, unfocusedContainerColor != 16 ? unfocusedContainerColor : this.unfocusedContainerColor, disabledContainerColor != 16 ? disabledContainerColor : this.disabledContainerColor, errorContainerColor != 16 ? errorContainerColor : this.errorContainerColor, cursorColor != 16 ? cursorColor : this.cursorColor, errorCursorColor != 16 ? errorCursorColor : this.errorCursorColor, o(textSelectionColors, new Function0() { // from class: i1.mf
            public final Object invoke() {
                return nf.e(this.f14247a);
            }
        }), focusedIndicatorColor != 16 ? focusedIndicatorColor : this.focusedIndicatorColor, unfocusedIndicatorColor != 16 ? unfocusedIndicatorColor : this.unfocusedIndicatorColor, disabledIndicatorColor != 16 ? disabledIndicatorColor : this.disabledIndicatorColor, errorIndicatorColor != 16 ? errorIndicatorColor : this.errorIndicatorColor, focusedLeadingIconColor != 16 ? focusedLeadingIconColor : this.focusedLeadingIconColor, unfocusedLeadingIconColor != 16 ? unfocusedLeadingIconColor : this.unfocusedLeadingIconColor, disabledLeadingIconColor != 16 ? disabledLeadingIconColor : this.disabledLeadingIconColor, errorLeadingIconColor != 16 ? errorLeadingIconColor : this.errorLeadingIconColor, focusedTrailingIconColor != 16 ? focusedTrailingIconColor : this.focusedTrailingIconColor, unfocusedTrailingIconColor != 16 ? unfocusedTrailingIconColor : this.unfocusedTrailingIconColor, disabledTrailingIconColor != 16 ? disabledTrailingIconColor : this.disabledTrailingIconColor, errorTrailingIconColor != 16 ? errorTrailingIconColor : this.errorTrailingIconColor, focusedLabelColor != 16 ? focusedLabelColor : this.focusedLabelColor, unfocusedLabelColor != 16 ? unfocusedLabelColor : this.unfocusedLabelColor, disabledLabelColor != 16 ? disabledLabelColor : this.disabledLabelColor, errorLabelColor != 16 ? errorLabelColor : this.errorLabelColor, focusedPlaceholderColor != 16 ? focusedPlaceholderColor : this.focusedPlaceholderColor, unfocusedPlaceholderColor != 16 ? unfocusedPlaceholderColor : this.unfocusedPlaceholderColor, disabledPlaceholderColor != 16 ? disabledPlaceholderColor : this.disabledPlaceholderColor, errorPlaceholderColor != 16 ? errorPlaceholderColor : this.errorPlaceholderColor, focusedSupportingTextColor != 16 ? focusedSupportingTextColor : this.focusedSupportingTextColor, unfocusedSupportingTextColor != 16 ? unfocusedSupportingTextColor : this.unfocusedSupportingTextColor, disabledSupportingTextColor != 16 ? disabledSupportingTextColor : this.disabledSupportingTextColor, errorSupportingTextColor != 16 ? errorSupportingTextColor : this.errorSupportingTextColor, focusedPrefixColor != 16 ? focusedPrefixColor : this.focusedPrefixColor, unfocusedPrefixColor != 16 ? unfocusedPrefixColor : this.unfocusedPrefixColor, disabledPrefixColor != 16 ? disabledPrefixColor : this.disabledPrefixColor, errorPrefixColor != 16 ? errorPrefixColor : this.errorPrefixColor, focusedSuffixColor != 16 ? focusedSuffixColor : this.focusedSuffixColor, unfocusedSuffixColor != 16 ? unfocusedSuffixColor : this.unfocusedSuffixColor, disabledSuffixColor != 16 ? disabledSuffixColor : this.disabledSuffixColor, errorSuffixColor != 16 ? errorSuffixColor : this.errorSuffixColor, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof nf)) {
            return false;
        }
        nf nfVar = (nf) other;
        return i0.s(this.focusedTextColor, nfVar.focusedTextColor) && i0.s(this.unfocusedTextColor, nfVar.unfocusedTextColor) && i0.s(this.disabledTextColor, nfVar.disabledTextColor) && i0.s(this.errorTextColor, nfVar.errorTextColor) && i0.s(this.focusedContainerColor, nfVar.focusedContainerColor) && i0.s(this.unfocusedContainerColor, nfVar.unfocusedContainerColor) && i0.s(this.disabledContainerColor, nfVar.disabledContainerColor) && i0.s(this.errorContainerColor, nfVar.errorContainerColor) && i0.s(this.cursorColor, nfVar.cursorColor) && i0.s(this.errorCursorColor, nfVar.errorCursorColor) && Intrinsics.areEqual(this.textSelectionColors, nfVar.textSelectionColors) && i0.s(this.focusedIndicatorColor, nfVar.focusedIndicatorColor) && i0.s(this.unfocusedIndicatorColor, nfVar.unfocusedIndicatorColor) && i0.s(this.disabledIndicatorColor, nfVar.disabledIndicatorColor) && i0.s(this.errorIndicatorColor, nfVar.errorIndicatorColor) && i0.s(this.focusedLeadingIconColor, nfVar.focusedLeadingIconColor) && i0.s(this.unfocusedLeadingIconColor, nfVar.unfocusedLeadingIconColor) && i0.s(this.disabledLeadingIconColor, nfVar.disabledLeadingIconColor) && i0.s(this.errorLeadingIconColor, nfVar.errorLeadingIconColor) && i0.s(this.focusedTrailingIconColor, nfVar.focusedTrailingIconColor) && i0.s(this.unfocusedTrailingIconColor, nfVar.unfocusedTrailingIconColor) && i0.s(this.disabledTrailingIconColor, nfVar.disabledTrailingIconColor) && i0.s(this.errorTrailingIconColor, nfVar.errorTrailingIconColor) && i0.s(this.focusedLabelColor, nfVar.focusedLabelColor) && i0.s(this.unfocusedLabelColor, nfVar.unfocusedLabelColor) && i0.s(this.disabledLabelColor, nfVar.disabledLabelColor) && i0.s(this.errorLabelColor, nfVar.errorLabelColor) && i0.s(this.focusedPlaceholderColor, nfVar.focusedPlaceholderColor) && i0.s(this.unfocusedPlaceholderColor, nfVar.unfocusedPlaceholderColor) && i0.s(this.disabledPlaceholderColor, nfVar.disabledPlaceholderColor) && i0.s(this.errorPlaceholderColor, nfVar.errorPlaceholderColor) && i0.s(this.focusedSupportingTextColor, nfVar.focusedSupportingTextColor) && i0.s(this.unfocusedSupportingTextColor, nfVar.unfocusedSupportingTextColor) && i0.s(this.disabledSupportingTextColor, nfVar.disabledSupportingTextColor) && i0.s(this.errorSupportingTextColor, nfVar.errorSupportingTextColor) && i0.s(this.focusedPrefixColor, nfVar.focusedPrefixColor) && i0.s(this.unfocusedPrefixColor, nfVar.unfocusedPrefixColor) && i0.s(this.disabledPrefixColor, nfVar.disabledPrefixColor) && i0.s(this.errorPrefixColor, nfVar.errorPrefixColor) && i0.s(this.focusedSuffixColor, nfVar.focusedSuffixColor) && i0.s(this.unfocusedSuffixColor, nfVar.unfocusedSuffixColor) && i0.s(this.disabledSuffixColor, nfVar.disabledSuffixColor) && i0.s(this.errorSuffixColor, nfVar.errorSuffixColor);
    }

    public final long f(boolean isError) {
        return isError ? this.errorCursorColor : this.cursorColor;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final SelectionColors getTextSelectionColors() {
        return this.textSelectionColors;
    }

    public final long h(boolean enabled, boolean isError, boolean focused) {
        if (!enabled) {
            return this.disabledIndicatorColor;
        }
        if (isError) {
            return this.errorIndicatorColor;
        }
        return focused ? this.focusedIndicatorColor : this.unfocusedIndicatorColor;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((i0.y(this.focusedTextColor) * 31) + i0.y(this.unfocusedTextColor)) * 31) + i0.y(this.disabledTextColor)) * 31) + i0.y(this.errorTextColor)) * 31) + i0.y(this.focusedContainerColor)) * 31) + i0.y(this.unfocusedContainerColor)) * 31) + i0.y(this.disabledContainerColor)) * 31) + i0.y(this.errorContainerColor)) * 31) + i0.y(this.cursorColor)) * 31) + i0.y(this.errorCursorColor)) * 31) + this.textSelectionColors.hashCode()) * 31) + i0.y(this.focusedIndicatorColor)) * 31) + i0.y(this.unfocusedIndicatorColor)) * 31) + i0.y(this.disabledIndicatorColor)) * 31) + i0.y(this.errorIndicatorColor)) * 31) + i0.y(this.focusedLeadingIconColor)) * 31) + i0.y(this.unfocusedLeadingIconColor)) * 31) + i0.y(this.disabledLeadingIconColor)) * 31) + i0.y(this.errorLeadingIconColor)) * 31) + i0.y(this.focusedTrailingIconColor)) * 31) + i0.y(this.unfocusedTrailingIconColor)) * 31) + i0.y(this.disabledTrailingIconColor)) * 31) + i0.y(this.errorTrailingIconColor)) * 31) + i0.y(this.focusedLabelColor)) * 31) + i0.y(this.unfocusedLabelColor)) * 31) + i0.y(this.disabledLabelColor)) * 31) + i0.y(this.errorLabelColor)) * 31) + i0.y(this.focusedPlaceholderColor)) * 31) + i0.y(this.unfocusedPlaceholderColor)) * 31) + i0.y(this.disabledPlaceholderColor)) * 31) + i0.y(this.errorPlaceholderColor)) * 31) + i0.y(this.focusedSupportingTextColor)) * 31) + i0.y(this.unfocusedSupportingTextColor)) * 31) + i0.y(this.disabledSupportingTextColor)) * 31) + i0.y(this.errorSupportingTextColor)) * 31) + i0.y(this.focusedPrefixColor)) * 31) + i0.y(this.unfocusedPrefixColor)) * 31) + i0.y(this.disabledPrefixColor)) * 31) + i0.y(this.errorPrefixColor)) * 31) + i0.y(this.focusedSuffixColor)) * 31) + i0.y(this.unfocusedSuffixColor)) * 31) + i0.y(this.disabledSuffixColor)) * 31) + i0.y(this.errorSuffixColor);
    }

    public final long i(boolean enabled, boolean isError, boolean focused) {
        if (!enabled) {
            return this.disabledLabelColor;
        }
        if (isError) {
            return this.errorLabelColor;
        }
        return focused ? this.focusedLabelColor : this.unfocusedLabelColor;
    }

    public final long j(boolean enabled, boolean isError, boolean focused) {
        if (!enabled) {
            return this.disabledLeadingIconColor;
        }
        if (isError) {
            return this.errorLeadingIconColor;
        }
        return focused ? this.focusedLeadingIconColor : this.unfocusedLeadingIconColor;
    }

    public final long k(boolean enabled, boolean isError, boolean focused) {
        if (!enabled) {
            return this.disabledPlaceholderColor;
        }
        if (isError) {
            return this.errorPlaceholderColor;
        }
        return focused ? this.focusedPlaceholderColor : this.unfocusedPlaceholderColor;
    }

    public final long l(boolean enabled, boolean isError, boolean focused) {
        if (!enabled) {
            return this.disabledPrefixColor;
        }
        if (isError) {
            return this.errorPrefixColor;
        }
        return focused ? this.focusedPrefixColor : this.unfocusedPrefixColor;
    }

    public final long m(boolean enabled, boolean isError, boolean focused) {
        if (!enabled) {
            return this.disabledSuffixColor;
        }
        if (isError) {
            return this.errorSuffixColor;
        }
        return focused ? this.focusedSuffixColor : this.unfocusedSuffixColor;
    }

    public final long n(boolean enabled, boolean isError, boolean focused) {
        if (!enabled) {
            return this.disabledSupportingTextColor;
        }
        if (isError) {
            return this.errorSupportingTextColor;
        }
        return focused ? this.focusedSupportingTextColor : this.unfocusedSupportingTextColor;
    }

    @NotNull
    public final SelectionColors o(@Nullable SelectionColors selectionColors, @NotNull Function0<SelectionColors> function0) {
        return selectionColors == null ? (SelectionColors) function0.invoke() : selectionColors;
    }

    public final long p(boolean enabled, boolean isError, boolean focused) {
        if (!enabled) {
            return this.disabledTextColor;
        }
        if (isError) {
            return this.errorTextColor;
        }
        return focused ? this.focusedTextColor : this.unfocusedTextColor;
    }

    public final long q(boolean enabled, boolean isError, boolean focused) {
        if (!enabled) {
            return this.disabledTrailingIconColor;
        }
        if (isError) {
            return this.errorTrailingIconColor;
        }
        return focused ? this.focusedTrailingIconColor : this.unfocusedTrailingIconColor;
    }

    private nf(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, SelectionColors selectionColors, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47) {
        this.focusedTextColor = j6;
        this.unfocusedTextColor = j7;
        this.disabledTextColor = j8;
        this.errorTextColor = j9;
        this.focusedContainerColor = j10;
        this.unfocusedContainerColor = j11;
        this.disabledContainerColor = j12;
        this.errorContainerColor = j13;
        this.cursorColor = j14;
        this.errorCursorColor = j15;
        this.textSelectionColors = selectionColors;
        this.focusedIndicatorColor = j16;
        this.unfocusedIndicatorColor = j17;
        this.disabledIndicatorColor = j18;
        this.errorIndicatorColor = j19;
        this.focusedLeadingIconColor = j20;
        this.unfocusedLeadingIconColor = j21;
        this.disabledLeadingIconColor = j22;
        this.errorLeadingIconColor = j23;
        this.focusedTrailingIconColor = j24;
        this.unfocusedTrailingIconColor = j25;
        this.disabledTrailingIconColor = j26;
        this.errorTrailingIconColor = j27;
        this.focusedLabelColor = j28;
        this.unfocusedLabelColor = j29;
        this.disabledLabelColor = j30;
        this.errorLabelColor = j31;
        this.focusedPlaceholderColor = j32;
        this.unfocusedPlaceholderColor = j33;
        this.disabledPlaceholderColor = j34;
        this.errorPlaceholderColor = j35;
        this.focusedSupportingTextColor = j36;
        this.unfocusedSupportingTextColor = j37;
        this.disabledSupportingTextColor = j38;
        this.errorSupportingTextColor = j39;
        this.focusedPrefixColor = j40;
        this.unfocusedPrefixColor = j41;
        this.disabledPrefixColor = j42;
        this.errorPrefixColor = j43;
        this.focusedSuffixColor = j44;
        this.unfocusedSuffixColor = j45;
        this.disabledSuffixColor = j46;
        this.errorSuffixColor = j47;
    }
}
