package cx.ujet.android.markdown.tags.ol;

import android.text.Editable;
import com.couchbase.lite.internal.core.C4Constants;
import cx.ujet.android.markdown.span.TextLeadingMarginSpan;
import cx.ujet.android.markdown.tags.ListTag;
import cx.ujet.android.markdown.tags.Mark;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Ol.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\bH\u0016¨\u0006\u000f"}, d2 = {"Lcx/ujet/android/markdown/tags/ol/Ol;", "Lcx/ujet/android/markdown/tags/ListTag;", "()V", "closeItem", "", "text", "Landroid/text/Editable;", "currentIndentation", "", "leadingTextContent", "", "isTextCentered", "", "openItem", "index", "markdown_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nOl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ol.kt\ncx/ujet/android/markdown/tags/ol/Ol\n+ 2 ListTag.kt\ncx/ujet/android/markdown/tags/ListTag\n*L\n1#1,26:1\n40#2:27\n*S KotlinDebug\n*F\n+ 1 Ol.kt\ncx/ujet/android/markdown/tags/ol/Ol\n*L\n21#1:27\n*E\n"})
public final class Ol extends ListTag {
    @Override // cx.ujet.android.markdown.tags.ListTag
    public void openItem(Editable text, int index) {
        Intrinsics.checkNotNullParameter(text, "text");
        appendNewLine(text);
        start(text, new NumberListItem(index));
    }

    @Override // cx.ujet.android.markdown.tags.ListTag
    public void closeItem(Editable text, int currentIndentation, String leadingTextContent, boolean isTextCentered) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(leadingTextContent, "leadingTextContent");
        appendNewLine(text);
        Object[] spans = text.getSpans(0, text.length(), NumberListItem.class);
        Intrinsics.checkNotNullExpressionValue(spans, "text.getSpans(0, text.length, T::class.java)");
        NumberListItem numberListItem = (NumberListItem) ((Mark) ArraysKt.lastOrNull(spans));
        if (numberListItem != null) {
            setSpanFromMark(text, numberListItem, new TextLeadingMarginSpan(currentIndentation, leadingTextContent, isTextCentered));
        }
    }
}
