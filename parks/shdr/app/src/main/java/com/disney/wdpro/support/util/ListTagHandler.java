package com.disney.wdpro.support.util;

import android.text.Editable;
import android.text.Html;
import android.text.style.BulletSpan;
import android.text.style.LeadingMarginSpan;
import java.util.Stack;
import org.xml.sax.XMLReader;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class ListTagHandler implements Html.TagHandler {
    private static final int DEFAULT_BULLET_MARGIN = new BulletSpan(16).getLeadingMargin(true);
    private static final String HTML_LI = "li";
    private static final String HTML_OL = "ol";
    private static final String HTML_UL = "ul";
    private static final int INDENT = 16;
    private static final int LIST_ITEM_INDENT = 32;
    private final Stack<String> parents = new Stack<>();
    private final Stack<Integer> starts = new Stack<>();
    private int index = 1;

    private void newParagraph(Editable editable) {
        editable.append("\n");
    }

    @Override // android.text.Html.TagHandler
    public void handleTag(boolean z, String str, Editable editable, XMLReader xMLReader) {
        if (str.equalsIgnoreCase(HTML_UL) || str.equalsIgnoreCase(HTML_OL)) {
            if (z) {
                this.parents.push(str);
                newParagraph(editable);
                return;
            } else {
                this.parents.pop();
                if (str.equalsIgnoreCase(HTML_OL)) {
                    this.index = 1;
                    return;
                }
                return;
            }
        }
        if (str.equalsIgnoreCase(HTML_LI)) {
            if (z) {
                this.starts.push(Integer.valueOf(editable.length()));
                return;
            }
            newParagraph(editable);
            int size = this.parents.size() - 1;
            int i = 16 - (DEFAULT_BULLET_MARGIN * size);
            int iIntValue = this.starts.pop().intValue();
            int length = editable.length();
            if (this.parents.peek().equalsIgnoreCase(HTML_OL)) {
                editable.insert(iIntValue, this.index + ". ");
                this.index = this.index + 1;
            }
            editable.setSpan(new LeadingMarginSpan.Standard(size * 32), iIntValue, length, 33);
            if (this.parents.peek().equalsIgnoreCase(HTML_UL)) {
                editable.setSpan(new BulletSpan(i), iIntValue, length, 33);
            }
        }
    }
}
