package javax.xml.bind;

import org.xml.sax.ContentHandler;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public interface UnmarshallerHandler extends ContentHandler {
    Object getResult() throws IllegalStateException, JAXBException;
}
