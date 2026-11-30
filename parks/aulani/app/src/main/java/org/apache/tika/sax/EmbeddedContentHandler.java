package org.apache.tika.sax;

import org.xml.sax.ContentHandler;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class EmbeddedContentHandler extends ContentHandlerDecorator {
    @Override // org.apache.tika.sax.ContentHandlerDecorator, org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endDocument() {
    }

    @Override // org.apache.tika.sax.ContentHandlerDecorator, org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startDocument() {
    }

    public EmbeddedContentHandler(ContentHandler contentHandler) {
        super(contentHandler);
    }
}
