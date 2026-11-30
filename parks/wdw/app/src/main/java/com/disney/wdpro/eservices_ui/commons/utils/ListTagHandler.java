package com.disney.wdpro.eservices_ui.commons.utils;

import android.text.Editable;
import android.text.Html;
import android.text.style.BulletSpan;
import android.text.style.LeadingMarginSpan;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.xml.sax.XMLReader;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/ListTagHandler;", "Landroid/text/Html$TagHandler;", "<init>", "()V", "parents", "Ljava/util/Stack;", "", "starts", "", "handleTag", "", "opening", "", "tag", "output", "Landroid/text/Editable;", "xmlReader", "Lorg/xml/sax/XMLReader;", "newParagraph", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ListTagHandler implements Html.TagHandler {
    private static final int DEFAULT_BULLET_MARGIN_PX = new BulletSpan(16).getLeadingMargin(true);

    @NotNull
    private static final String HTML_LI = "li";

    @NotNull
    private static final String HTML_UL = "ul";
    private static final int INDENT_PX = 16;
    private static final int LIST_ITEM_INDENT_PX = 32;

    @NotNull
    private Stack<String> parents = new Stack<>();

    @NotNull
    private Stack<Integer> starts = new Stack<>();

    private final void newParagraph(Editable output) {
        output.append("\n");
    }

    @Override // android.text.Html.TagHandler
    public void handleTag(boolean opening, @NotNull String tag, @NotNull Editable output, @NotNull XMLReader xmlReader) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(xmlReader, "xmlReader");
        if (StringsKt.equals(HTML_UL, tag, true)) {
            if (opening) {
                this.parents.push(tag);
                newParagraph(output);
                return;
            } else {
                if (this.parents.isEmpty()) {
                    return;
                }
                this.parents.pop();
                return;
            }
        }
        if (StringsKt.equals(HTML_LI, tag, true)) {
            if (opening) {
                this.starts.push(Integer.valueOf(output.length()));
                return;
            }
            newParagraph(output);
            int size = this.parents.size() - 1;
            int i = 16 - (DEFAULT_BULLET_MARGIN_PX * size);
            Integer numPop = ListUtils.isEmpty(this.starts) ? 0 : this.starts.pop();
            int length = output.length();
            LeadingMarginSpan.Standard standard = new LeadingMarginSpan.Standard(size * LIST_ITEM_INDENT_PX);
            Intrinsics.checkNotNull(numPop);
            output.setSpan(standard, numPop.intValue(), length, 33);
            output.setSpan(new BulletSpan(i), numPop.intValue(), length, 33);
        }
    }
}
