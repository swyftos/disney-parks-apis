package org.jxmpp.xml.splitter;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class XmlPrinter {
    abstract void onChunkEnd();

    abstract void onChunkStart();

    abstract void onCompleteElement();

    abstract void onNextChar(char c, int i, XmlSplitter.State state, XmlSplitter.State state2) throws IOException;
}
