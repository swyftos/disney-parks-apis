package org.jivesoftware.smack.debugger;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import org.jivesoftware.smack.XMPPConnection;
import org.jivesoftware.smack.packet.TopLevelStreamElement;
import org.jivesoftware.smack.util.ObservableReader;
import org.jivesoftware.smack.util.ObservableWriter;
import org.jivesoftware.smack.util.ReaderListener;
import org.jivesoftware.smack.util.WriterListener;
import org.jxmpp.jid.EntityFullJid;
import org.jxmpp.xml.splitter.XmlPrettyPrinter;
import org.jxmpp.xml.splitter.XmppXmlSplitter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public abstract class SmackDebugger {
    protected final XMPPConnection connection;
    private XmppXmlSplitter incomingStreamSplitterForPrettyPrinting;
    private XmppXmlSplitter outgoingStreamSplitterForPrettyPrinting;

    public abstract void incomingStreamSink(CharSequence charSequence);

    public void onIncomingElementCompleted() {
    }

    public abstract void onIncomingStreamElement(TopLevelStreamElement topLevelStreamElement);

    public void onOutgoingElementCompleted() {
    }

    public abstract void onOutgoingStreamElement(TopLevelStreamElement topLevelStreamElement);

    public abstract void outgoingStreamSink(CharSequence charSequence);

    public abstract void userHasLogged(EntityFullJid entityFullJid);

    protected SmackDebugger(XMPPConnection xMPPConnection) {
        this.connection = xMPPConnection;
    }

    public final Reader newConnectionReader(Reader reader) {
        this.incomingStreamSplitterForPrettyPrinting = new XmppXmlSplitter(XmlPrettyPrinter.builder().setPrettyWriter(new XmlPrettyPrinter.PrettyPrintedXmlChunkSink() { // from class: org.jivesoftware.smack.debugger.SmackDebugger$$ExternalSyntheticLambda0
            @Override // org.jxmpp.xml.splitter.XmlPrettyPrinter.PrettyPrintedXmlChunkSink
            public final void sink(StringBuilder sb) {
                this.f$0.incomingStreamSink(sb);
            }
        }).build());
        ObservableReader observableReader = new ObservableReader(reader);
        observableReader.addReaderListener(new ReaderListener() { // from class: org.jivesoftware.smack.debugger.SmackDebugger$$ExternalSyntheticLambda1
            @Override // org.jivesoftware.smack.util.ReaderListener
            public final void read(String str) {
                SmackDebugger.m729$r8$lambda$_y5vKds6Q5gnWyYyOflKMA79Fg(this.f$0, str);
            }
        });
        return observableReader;
    }

    /* JADX INFO: renamed from: $r8$lambda$_y5vKd-s6Q5gnWyYyOflKMA79Fg, reason: not valid java name */
    public static /* synthetic */ void m729$r8$lambda$_y5vKds6Q5gnWyYyOflKMA79Fg(SmackDebugger smackDebugger, String str) {
        smackDebugger.getClass();
        try {
            smackDebugger.incomingStreamSplitterForPrettyPrinting.append((CharSequence) str);
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public final Writer newConnectionWriter(Writer writer) {
        this.outgoingStreamSplitterForPrettyPrinting = new XmppXmlSplitter(XmlPrettyPrinter.builder().setPrettyWriter(new XmlPrettyPrinter.PrettyPrintedXmlChunkSink() { // from class: org.jivesoftware.smack.debugger.SmackDebugger$$ExternalSyntheticLambda2
            @Override // org.jxmpp.xml.splitter.XmlPrettyPrinter.PrettyPrintedXmlChunkSink
            public final void sink(StringBuilder sb) {
                this.f$0.outgoingStreamSink(sb);
            }
        }).build());
        ObservableWriter observableWriter = new ObservableWriter(writer);
        observableWriter.addWriterListener(new WriterListener() { // from class: org.jivesoftware.smack.debugger.SmackDebugger$$ExternalSyntheticLambda3
            @Override // org.jivesoftware.smack.util.WriterListener
            public final void write(String str) {
                SmackDebugger.$r8$lambda$STPQoepYjPdFml02YLonpxSNPhk(this.f$0, str);
            }
        });
        return observableWriter;
    }

    public static /* synthetic */ void $r8$lambda$STPQoepYjPdFml02YLonpxSNPhk(SmackDebugger smackDebugger, String str) {
        smackDebugger.getClass();
        try {
            smackDebugger.outgoingStreamSplitterForPrettyPrinting.append((CharSequence) str);
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
