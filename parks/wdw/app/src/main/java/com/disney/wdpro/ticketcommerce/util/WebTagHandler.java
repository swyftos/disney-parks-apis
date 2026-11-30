package com.disney.wdpro.ticketcommerce.util;

import android.text.Editable;
import android.text.Html;
import com.disney.wdpro.ticketcommerce.mvp.interactors.DescriptionInteractorImpl;
import org.xml.sax.XMLReader;

/* JADX INFO: loaded from: classes28.dex */
public class WebTagHandler implements Html.TagHandler {
    private static final String LI_TAG = "li";
    private static final String UL_TAG = "ul";

    @Override // android.text.Html.TagHandler
    public void handleTag(boolean z, String str, Editable editable, XMLReader xMLReader) {
        if (LI_TAG.equals(str) && z) {
            editable.append("•\t ");
        }
        if (LI_TAG.equals(str) && !z) {
            editable.append(DescriptionInteractorImpl.LINE_SEPARATOR);
        }
        if (UL_TAG.equals(str) && z) {
            editable.append(DescriptionInteractorImpl.LINE_SEPARATOR);
        }
    }
}
