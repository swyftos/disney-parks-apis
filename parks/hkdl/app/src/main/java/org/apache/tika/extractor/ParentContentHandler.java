package org.apache.tika.extractor;

import org.xml.sax.ContentHandler;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class ParentContentHandler {
    private final ContentHandler contentHandler;

    public ParentContentHandler(ContentHandler contentHandler) {
        this.contentHandler = contentHandler;
    }

    public ContentHandler getContentHandler() {
        return this.contentHandler;
    }
}
