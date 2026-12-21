package cx.ujet.android.markdown.tags;

import android.text.Editable;
import android.text.Spannable;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ListTag.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcx/ujet/android/markdown/tags/ListTag;", "", "<init>", "()V", "Landroid/text/Editable;", "text", "", "index", "", "openItem", "(Landroid/text/Editable;I)V", "currentIndentation", "", "leadingTextContent", "", "isTextCentered", "closeItem", "(Landroid/text/Editable;ILjava/lang/String;Z)V", "appendNewLine", "(Landroid/text/Editable;)V", "Landroid/text/Spannable;", "Lcx/ujet/android/markdown/tags/Mark;", "mark", "styleSpan", "setSpanFromMark", "(Landroid/text/Spannable;Lcx/ujet/android/markdown/tags/Mark;Ljava/lang/Object;)V", "start", "(Landroid/text/Spannable;Lcx/ujet/android/markdown/tags/Mark;)V", "lastItem", "getUpdatedIndentation", "(Landroid/text/Editable;Ljava/lang/Object;)I", "markdown_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nListTag.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListTag.kt\ncx/ujet/android/markdown/tags/ListTag\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,89:1\n1099#2,3:90\n*S KotlinDebug\n*F\n+ 1 ListTag.kt\ncx/ujet/android/markdown/tags/ListTag\n*L\n81#1:90,3\n*E\n"})
public abstract class ListTag {
    public abstract void closeItem(Editable text, int currentIndentation, String leadingTextContent, boolean isTextCentered);

    public abstract void openItem(Editable text, int index);

    public final void appendNewLine(Editable text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() <= 0 || StringsKt.last(text) == '\n') {
            return;
        }
        text.append("\n");
    }

    public final void setSpanFromMark(Spannable text, Mark mark, Object styleSpan) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(mark, "mark");
        Intrinsics.checkNotNullParameter(styleSpan, "styleSpan");
        int spanStart = text.getSpanStart(mark);
        text.removeSpan(mark);
        int length = text.length();
        if (spanStart != length) {
            text.setSpan(styleSpan, spanStart, length, 33);
        }
    }

    public final void start(Spannable text, Mark mark) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(mark, "mark");
        int length = text.length();
        text.setSpan(mark, length, length, 17);
    }

    public final int getUpdatedIndentation(Editable text, Object lastItem) {
        Intrinsics.checkNotNullParameter(text, "text");
        int spanStart = text.getSpanStart(lastItem);
        if (spanStart <= 0) {
            return 0;
        }
        String string = text.subSequence(spanStart, text.length()).toString();
        int i = 0;
        for (int i2 = 0; i2 < string.length(); i2++) {
            if (string.charAt(i2) == '\t') {
                i++;
            }
        }
        return Math.max(0, i);
    }
}
