package org.jxmpp.xml.splitter;

import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class XmppXmlSplitter extends XmlSplitter {
    private final int maxElementSize;
    private String streamPrefix;
    private final XmppElementCallback xmppElementCallback;

    public XmppXmlSplitter(XmlPrinter xmlPrinter) {
        this(-1, null, xmlPrinter);
    }

    public XmppXmlSplitter(int i, XmppElementCallback xmppElementCallback, XmlPrinter xmlPrinter) {
        this(i, xmppElementCallback, null, null, xmlPrinter);
    }

    public XmppXmlSplitter(int i, XmppElementCallback xmppElementCallback, DeclarationCallback declarationCallback, ProcessingInstructionCallback processingInstructionCallback, XmlPrinter xmlPrinter) {
        super(i, xmppElementCallback, declarationCallback, processingInstructionCallback, xmlPrinter);
        this.maxElementSize = i;
        this.xmppElementCallback = xmppElementCallback;
    }

    @Override // org.jxmpp.xml.splitter.XmlSplitter
    protected void onNextChar() throws IOException {
        if (this.maxElementSize > 0 && getCurrentSplittedPartSize() >= this.maxElementSize) {
            throw new IOException("Max element size exceeded");
        }
    }

    @Override // org.jxmpp.xml.splitter.XmlSplitter
    protected void onStartTag(String str, String str2, Map<String, String> map) {
        if ("stream".equals(str2)) {
            if ("http://etherx.jabber.org/streams".equals(map.get("xmlns:" + str))) {
                this.streamPrefix = str;
                newSplittedPart();
                XmppElementCallback xmppElementCallback = this.xmppElementCallback;
                if (xmppElementCallback != null) {
                    xmppElementCallback.streamOpened(str, Collections.unmodifiableMap(map));
                }
            }
        }
    }

    @Override // org.jxmpp.xml.splitter.XmlSplitter
    protected void onEndTag(String str) {
        XmppElementCallback xmppElementCallback;
        String str2 = this.streamPrefix;
        if (str2 == null || !str.startsWith(str2)) {
            return;
        }
        if (!(this.streamPrefix + ":stream").equals(str) || (xmppElementCallback = this.xmppElementCallback) == null) {
            return;
        }
        xmppElementCallback.streamClosed();
    }
}
