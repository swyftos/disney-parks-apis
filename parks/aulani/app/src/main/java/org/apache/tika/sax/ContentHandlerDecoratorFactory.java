package org.apache.tika.sax;

import java.io.Serializable;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.ParseContext;
import org.xml.sax.ContentHandler;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public interface ContentHandlerDecoratorFactory extends Serializable {
    ContentHandler decorate(ContentHandler contentHandler, Metadata metadata, ParseContext parseContext);
}
