package org.jxmpp.xml.splitter;

import java.io.IOException;
import kotlin.text.Typography;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class XmlPrettyPrinter extends XmlPrinter {
    private final int attributeIndent;
    private StringBuilder currentChunk;
    private StringBuilder currentChunkWithCurrentPart;
    private final int indent;
    private final PrettyPrintedXmlChunkSink prettyWriter;
    private final int tabWidth;

    public interface PrettyPrintedXmlChunkSink {
        void sink(StringBuilder sb);
    }

    public interface PrettyPrintedXmlChunkWithCurrentPartCallback {
    }

    public interface PrettyPrintedXmlPartCallback {
    }

    @Override // org.jxmpp.xml.splitter.XmlPrinter
    void onCompleteElement() {
    }

    /* synthetic */ XmlPrettyPrinter(Builder builder, AnonymousClass1 anonymousClass1) {
        this(builder);
    }

    private XmlPrettyPrinter(Builder builder) {
        this.indent = builder.indent;
        this.attributeIndent = builder.attributeIndent;
        this.tabWidth = builder.tabWidth;
        Builder.access$300(builder);
        Builder.access$400(builder);
        this.prettyWriter = builder.prettyWriter;
    }

    @Override // org.jxmpp.xml.splitter.XmlPrinter
    void onChunkStart() {
        if (this.prettyWriter != null) {
            this.currentChunk = new StringBuilder(1024);
        }
    }

    @Override // org.jxmpp.xml.splitter.XmlPrinter
    void onChunkEnd() {
        PrettyPrintedXmlChunkSink prettyPrintedXmlChunkSink = this.prettyWriter;
        if (prettyPrintedXmlChunkSink != null) {
            prettyPrintedXmlChunkSink.sink(this.currentChunk);
            this.currentChunk = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x003b  */
    @Override // org.jxmpp.xml.splitter.XmlPrinter
    void onNextChar(char c, int i, XmlSplitter.State state, XmlSplitter.State state2) throws IOException {
        int attributeIndent;
        int elementIndent = 0;
        boolean z = true;
        boolean z2 = state != state2;
        StringBuilder sb = new StringBuilder(z2 ? 16 : 1);
        if (z2) {
            int i2 = AnonymousClass1.$SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State[state2.ordinal()];
            if (i2 == 1) {
                return;
            }
            if (i2 == 2) {
                elementIndent = getElementIndent(i - 1);
            } else if (i2 == 3) {
                elementIndent = getElementIndent(i);
            } else if (i2 != 4) {
                if (i2 != 5) {
                    z = false;
                } else {
                    attributeIndent = getElementIndent(i);
                    z = false;
                    elementIndent = attributeIndent;
                }
            } else if (this.attributeIndent > 0) {
                attributeIndent = getAttributeIndent(i);
                z = false;
                elementIndent = attributeIndent;
            } else {
                z = false;
            }
            if (elementIndent > 0 || z) {
                sb.append('\n');
            }
            appendIndent(sb, elementIndent);
            if (z) {
                sb.append(Typography.less);
            }
        }
        sb.append(c);
        StringBuilder sb2 = this.currentChunkWithCurrentPart;
        if (sb2 != null) {
            sb2.append((CharSequence) sb);
        }
        if (this.prettyWriter != null) {
            this.currentChunk.append((CharSequence) sb);
        }
    }

    /* JADX INFO: renamed from: org.jxmpp.xml.splitter.XmlPrettyPrinter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State;

        static {
            int[] iArr = new int[XmlSplitter.State.values().length];
            $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State = iArr;
            try {
                iArr[XmlSplitter.State.TAG_LEFT_ANGLE_BRACKET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State[XmlSplitter.State.END_TAG_SOLIDUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State[XmlSplitter.State.IN_TAG_NAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State[XmlSplitter.State.IN_ATTRIBUTE_NAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State[XmlSplitter.State.START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private int getElementIndent(int i) {
        return this.indent * i;
    }

    private int getAttributeIndent(int i) {
        return getElementIndent(i) + this.attributeIndent;
    }

    private void appendIndent(StringBuilder sb, int i) {
        int i2 = this.tabWidth;
        if (i2 > 0) {
            int i3 = i % i2;
            int i4 = i / i2;
            for (int i5 = 0; i5 < i4; i5++) {
                sb.append('\t');
            }
            i = i3;
        }
        for (int i6 = 0; i6 < i; i6++) {
            sb.append(' ');
        }
    }

    public static Builder builder() {
        return new Builder(null);
    }

    public static final class Builder {
        private int attributeIndent;
        private int indent;
        private PrettyPrintedXmlChunkSink prettyWriter;
        private int tabWidth;

        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        static /* synthetic */ PrettyPrintedXmlChunkWithCurrentPartCallback access$300(Builder builder) {
            builder.getClass();
            return null;
        }

        static /* synthetic */ PrettyPrintedXmlPartCallback access$400(Builder builder) {
            builder.getClass();
            return null;
        }

        private Builder() {
            this.indent = 2;
        }

        public Builder setPrettyWriter(PrettyPrintedXmlChunkSink prettyPrintedXmlChunkSink) {
            this.prettyWriter = prettyPrintedXmlChunkSink;
            return this;
        }

        public XmlPrettyPrinter build() {
            return new XmlPrettyPrinter(this, null);
        }
    }
}
