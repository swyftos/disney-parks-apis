package cx.ujet.android.markdown.tags;

import android.text.Editable;
import android.text.Html;
import com.couchbase.lite.internal.core.C4Constants;
import cx.ujet.android.markdown.tags.ol.NumberListItem;
import cx.ujet.android.markdown.tags.ol.Ol;
import cx.ujet.android.markdown.tags.ul.BulletListItem;
import cx.ujet.android.markdown.tags.ul.Ul;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.xml.sax.XMLReader;

/* JADX INFO: compiled from: ListTagHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J(\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcx/ujet/android/markdown/tags/ListTagHandler;", "Landroid/text/Html$TagHandler;", "isTextCentered", "", "(Z)V", "lists", "Ljava/util/Stack;", "Lcx/ujet/android/markdown/tags/ListTag;", "orderedListCurrentIndentation", "", "orderedListIndexMap", "", "handleCloseItem", "", "output", "Landroid/text/Editable;", "handleTag", "opening", "tag", "", "xmlReader", "Lorg/xml/sax/XMLReader;", "markdown_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nListTagHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListTagHandler.kt\ncx/ujet/android/markdown/tags/ListTagHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListTag.kt\ncx/ujet/android/markdown/tags/ListTag\n*L\n1#1,119:1\n1#2:120\n40#3:121\n40#3:122\n40#3:123\n40#3:124\n*S KotlinDebug\n*F\n+ 1 ListTagHandler.kt\ncx/ujet/android/markdown/tags/ListTagHandler\n*L\n62#1:121\n63#1:122\n86#1:123\n87#1:124\n*E\n"})
public final class ListTagHandler implements Html.TagHandler {
    private final boolean isTextCentered;
    private final Stack<ListTag> lists = new Stack<>();
    private int orderedListCurrentIndentation;
    private Map<Integer, Integer> orderedListIndexMap;

    public ListTagHandler(boolean z) {
        this.isTextCentered = z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.orderedListIndexMap = linkedHashMap;
        this.orderedListCurrentIndentation = 0;
        linkedHashMap.put(0, 1);
    }

    @Override // android.text.Html.TagHandler
    public void handleTag(boolean opening, String tag, Editable output, XMLReader xmlReader) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(xmlReader, "xmlReader");
        int iHashCode = tag.hashCode();
        if (iHashCode == -1207109523) {
            if (tag.equals("ordered")) {
                if (opening) {
                    this.lists.push(new Ol());
                    return;
                } else {
                    this.lists.pop();
                    return;
                }
            }
            return;
        }
        if (iHashCode == 504691636) {
            if (tag.equals("unordered")) {
                if (opening) {
                    this.lists.push(new Ul());
                    return;
                } else {
                    this.lists.pop();
                    return;
                }
            }
            return;
        }
        if (iHashCode == 1346284721 && tag.equals("listitem")) {
            if (opening) {
                Integer num = this.orderedListIndexMap.get(Integer.valueOf(this.orderedListCurrentIndentation));
                if (num != null) {
                    this.lists.peek().openItem(output, num.intValue());
                    return;
                }
                return;
            }
            handleCloseItem(output);
        }
    }

    private final void handleCloseItem(Editable output) {
        int updatedIndentation;
        String str;
        ListTag listTagPeek = this.lists.peek();
        int iIntValue = 0;
        String str2 = "";
        if (!(listTagPeek instanceof Ol)) {
            if (listTagPeek instanceof Ul) {
                ListTag listTagPeek2 = this.lists.peek();
                this.lists.peek();
                Object[] spans = output.getSpans(0, output.length(), BulletListItem.class);
                Intrinsics.checkNotNullExpressionValue(spans, "text.getSpans(0, text.length, T::class.java)");
                updatedIndentation = listTagPeek2.getUpdatedIndentation(output, (Mark) ArraysKt.lastOrNull(spans));
                this.lists.peek();
                Object[] spans2 = output.getSpans(0, output.length(), BulletListItem.class);
                Intrinsics.checkNotNullExpressionValue(spans2, "text.getSpans(0, text.length, T::class.java)");
                BulletListItem bulletListItem = (BulletListItem) ((Mark) ArraysKt.lastOrNull(spans2));
                int i = this.orderedListCurrentIndentation;
                if (i < updatedIndentation) {
                    if (bulletListItem != null) {
                        this.orderedListIndexMap.put(Integer.valueOf(updatedIndentation), 2);
                    }
                } else if (i <= updatedIndentation) {
                    Map<Integer, Integer> map = this.orderedListIndexMap;
                    Integer numValueOf = Integer.valueOf(updatedIndentation);
                    Integer num = this.orderedListIndexMap.get(Integer.valueOf(updatedIndentation));
                    map.put(numValueOf, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                } else if (bulletListItem != null) {
                    Integer num2 = this.orderedListIndexMap.get(Integer.valueOf(updatedIndentation));
                    this.orderedListIndexMap.put(Integer.valueOf(updatedIndentation), Integer.valueOf((num2 != null ? num2.intValue() : 0) + 1));
                }
                this.orderedListCurrentIndentation = updatedIndentation;
                if (updatedIndentation != 0) {
                    str = updatedIndentation != 1 ? "▪" : "◦";
                } else {
                    str = "•";
                }
                str2 = str;
            }
            this.lists.peek().closeItem(output, iIntValue, str2, this.isTextCentered);
        }
        ListTag listTagPeek3 = this.lists.peek();
        this.lists.peek();
        Object[] spans3 = output.getSpans(0, output.length(), NumberListItem.class);
        Intrinsics.checkNotNullExpressionValue(spans3, "text.getSpans(0, text.length, T::class.java)");
        updatedIndentation = listTagPeek3.getUpdatedIndentation(output, (Mark) ArraysKt.lastOrNull(spans3));
        this.lists.peek();
        Object[] spans4 = output.getSpans(0, output.length(), NumberListItem.class);
        Intrinsics.checkNotNullExpressionValue(spans4, "text.getSpans(0, text.length, T::class.java)");
        NumberListItem numberListItem = (NumberListItem) ((Mark) ArraysKt.lastOrNull(spans4));
        int i2 = this.orderedListCurrentIndentation;
        if (i2 < updatedIndentation) {
            if (numberListItem != null) {
                numberListItem.setNumber(1);
                this.orderedListIndexMap.put(Integer.valueOf(updatedIndentation), 2);
            }
        } else if (i2 <= updatedIndentation) {
            Map<Integer, Integer> map2 = this.orderedListIndexMap;
            Integer numValueOf2 = Integer.valueOf(updatedIndentation);
            Integer num3 = this.orderedListIndexMap.get(Integer.valueOf(updatedIndentation));
            map2.put(numValueOf2, Integer.valueOf((num3 != null ? num3.intValue() : 0) + 1));
        } else if (numberListItem != null) {
            Integer num4 = this.orderedListIndexMap.get(Integer.valueOf(updatedIndentation));
            iIntValue = num4 != null ? num4.intValue() : 0;
            numberListItem.setNumber(iIntValue);
            this.orderedListIndexMap.put(Integer.valueOf(updatedIndentation), Integer.valueOf(iIntValue + 1));
        }
        this.orderedListCurrentIndentation = updatedIndentation;
        if (numberListItem != null) {
            str2 = numberListItem.getNumber() + ".";
        }
        iIntValue = updatedIndentation;
        this.lists.peek().closeItem(output, iIntValue, str2, this.isTextCentered);
    }
}
