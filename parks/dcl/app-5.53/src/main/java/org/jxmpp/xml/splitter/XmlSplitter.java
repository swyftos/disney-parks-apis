package org.jxmpp.xml.splitter;

import java.io.IOException;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class XmlSplitter extends Writer {
    private String attributeName;
    private AttributeValueQuotes attributeValueQuotes;
    protected final CompleteElementCallback completeElementCallback;
    private int depth;
    private String qName;
    private final StringBuilder splittedPartBuffer;
    private final XmlPrinter xmlPrinter;
    private final StringBuilder tokenBuffer = new StringBuilder(256);
    private final Map<String, String> attributes = new HashMap();
    private State state = State.START;

    enum State {
        START,
        TAG_LEFT_ANGLE_BRACKET,
        TAG_RIGHT_ANGLE_BRACKET,
        END_TAG_SOLIDUS,
        IN_TAG_NAME,
        IN_END_TAG,
        AFTER_START_NAME,
        IN_EMPTY_TAG,
        IN_ATTRIBUTE_NAME,
        AFTER_ATTRIBUTE_EQUALS,
        IN_ATTRIBUTE_VALUE,
        AFTER_COMMENT_BANG,
        AFTER_COMMENT_DASH1,
        AFTER_COMMENT_DASH2,
        AFTER_COMMENT,
        AFTER_COMMENT_CLOSING_DASH1,
        AFTER_COMMENT_CLOSING_DASH2,
        IN_PROCESSING_INSTRUCTION_OR_DECLARATION,
        IN_PROCESSING_INSTRUCTION_OR_DECLARATION_PSEUDO_ATTRIBUTE_VALUE,
        IN_PROCESSING_INSTRUCTION_OR_DECLARATION_QUESTION_MARK
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
    }

    protected void onEndTag(String str) {
        throw null;
    }

    protected void onNextChar() throws IOException {
        throw null;
    }

    protected void onStartTag(String str, String str2, Map<String, String> map) {
        throw null;
    }

    private enum AttributeValueQuotes {
        apos('\''),
        quot('\"');

        final char c;

        AttributeValueQuotes(char c) {
            this.c = c;
        }
    }

    public XmlSplitter(int i, CompleteElementCallback completeElementCallback, DeclarationCallback declarationCallback, ProcessingInstructionCallback processingInstructionCallback, XmlPrinter xmlPrinter) {
        this.splittedPartBuffer = new StringBuilder(i < 0 ? 128 : i);
        this.completeElementCallback = completeElementCallback;
        this.xmlPrinter = xmlPrinter;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) throws IOException {
        XmlPrinter xmlPrinter = this.xmlPrinter;
        if (xmlPrinter != null) {
            xmlPrinter.onChunkStart();
        }
        for (int i3 = i; i3 < i + i2; i3++) {
            processChar(cArr[i + i3]);
        }
        XmlPrinter xmlPrinter2 = this.xmlPrinter;
        if (xmlPrinter2 != null) {
            xmlPrinter2.onChunkEnd();
        }
    }

    public final int getCurrentSplittedPartSize() {
        return this.splittedPartBuffer.length();
    }

    protected final void newSplittedPart() {
        this.depth = 0;
        this.splittedPartBuffer.setLength(0);
        this.state = State.START;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:73:0x017c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0185  */
    /* JADX WARN: Code duplicated, block: B:79:0x018e  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    private void processChar(char c) throws IOException {
        XmlPrinter xmlPrinter;
        onNextChar();
        this.splittedPartBuffer.append(c);
        State state = this.state;
        boolean z = true;
        switch (AnonymousClass1.$SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State[state.ordinal()]) {
            case 1:
                this.state = State.START;
                if (c == '<') {
                    this.state = State.TAG_LEFT_ANGLE_BRACKET;
                }
                z = false;
                xmlPrinter = this.xmlPrinter;
                if (xmlPrinter != null) {
                    xmlPrinter.onNextChar(c, this.depth, state, this.state);
                }
                if (z) {
                    onEndTagFinished();
                    return;
                }
                return;
            case 2:
                if (c == '<') {
                    this.state = State.TAG_LEFT_ANGLE_BRACKET;
                }
                z = false;
                xmlPrinter = this.xmlPrinter;
                if (xmlPrinter != null) {
                    xmlPrinter.onNextChar(c, this.depth, state, this.state);
                }
                if (z) {
                    onEndTagFinished();
                    return;
                }
                return;
            case 3:
                if (c == '!') {
                    this.state = State.AFTER_COMMENT_BANG;
                } else if (c == '/') {
                    this.state = State.END_TAG_SOLIDUS;
                } else if (c == '?') {
                    this.state = State.IN_PROCESSING_INSTRUCTION_OR_DECLARATION;
                } else {
                    this.tokenBuffer.append(c);
                    this.state = State.IN_TAG_NAME;
                }
                z = false;
                xmlPrinter = this.xmlPrinter;
                if (xmlPrinter != null) {
                    xmlPrinter.onNextChar(c, this.depth, state, this.state);
                }
                if (z) {
                    onEndTagFinished();
                    return;
                }
                return;
            case 4:
                this.state = State.IN_END_TAG;
                this.tokenBuffer.append(c);
                z = false;
                xmlPrinter = this.xmlPrinter;
                if (xmlPrinter != null) {
                    xmlPrinter.onNextChar(c, this.depth, state, this.state);
                }
                if (z) {
                    onEndTagFinished();
                    return;
                }
                return;
            case 5:
                if (c == '\t' || c == '\n' || c == '\r' || c == ' ') {
                    this.qName = getToken();
                    this.state = State.AFTER_START_NAME;
                } else if (c == '/') {
                    this.qName = getToken();
                    onStartTagFinished();
                    this.state = State.IN_EMPTY_TAG;
                } else if (c == '>') {
                    this.qName = getToken();
                    onStartTagFinished();
                    this.state = State.TAG_RIGHT_ANGLE_BRACKET;
                } else {
                    this.tokenBuffer.append(c);
                }
                z = false;
                xmlPrinter = this.xmlPrinter;
                if (xmlPrinter != null) {
                    xmlPrinter.onNextChar(c, this.depth, state, this.state);
                }
                if (z) {
                    onEndTagFinished();
                    return;
                }
                return;
            case 6:
                if (c == '>') {
                    this.state = State.TAG_RIGHT_ANGLE_BRACKET;
                } else {
                    this.tokenBuffer.append(c);
                    z = false;
                }
                xmlPrinter = this.xmlPrinter;
                if (xmlPrinter != null) {
                    xmlPrinter.onNextChar(c, this.depth, state, this.state);
                }
                if (z) {
                    onEndTagFinished();
                    return;
                }
                return;
            case 7:
                if (c != '\t' && c != '\n' && c != '\r' && c != ' ') {
                    if (c == '/') {
                        onStartTagFinished();
                        this.state = State.IN_EMPTY_TAG;
                    } else if (c == '>') {
                        onStartTagFinished();
                        this.state = State.TAG_RIGHT_ANGLE_BRACKET;
                    } else {
                        this.tokenBuffer.append(c);
                        this.state = State.IN_ATTRIBUTE_NAME;
                    }
                }
                z = false;
                xmlPrinter = this.xmlPrinter;
                if (xmlPrinter != null) {
                    xmlPrinter.onNextChar(c, this.depth, state, this.state);
                }
                if (z) {
                    onEndTagFinished();
                    return;
                }
                return;
            case 8:
                if (c == '=') {
                    this.attributeName = getToken();
                    this.state = State.AFTER_ATTRIBUTE_EQUALS;
                } else {
                    this.tokenBuffer.append(c);
                }
                z = false;
                xmlPrinter = this.xmlPrinter;
                if (xmlPrinter != null) {
                    xmlPrinter.onNextChar(c, this.depth, state, this.state);
                }
                if (z) {
                    onEndTagFinished();
                    return;
                }
                return;
            case 9:
                if (c == '\"') {
                    this.attributeValueQuotes = AttributeValueQuotes.quot;
                    this.state = State.IN_ATTRIBUTE_VALUE;
                } else if (c == '\'') {
                    this.attributeValueQuotes = AttributeValueQuotes.apos;
                    this.state = State.IN_ATTRIBUTE_VALUE;
                } else {
                    throw InvalidXmlException.InvalidAttributeDeclarationException.create(c, this.splittedPartBuffer);
                }
                z = false;
                xmlPrinter = this.xmlPrinter;
                if (xmlPrinter != null) {
                    xmlPrinter.onNextChar(c, this.depth, state, this.state);
                }
                if (z) {
                    onEndTagFinished();
                    return;
                }
                return;
            case 10:
                if (c == this.attributeValueQuotes.c) {
                    this.attributes.put(this.attributeName, getToken());
                    this.state = State.AFTER_START_NAME;
                } else {
                    this.tokenBuffer.append(c);
                }
                z = false;
                xmlPrinter = this.xmlPrinter;
                if (xmlPrinter != null) {
                    xmlPrinter.onNextChar(c, this.depth, state, this.state);
                }
                if (z) {
                    onEndTagFinished();
                    return;
                }
                return;
            case 11:
                if (c == '>') {
                    this.state = State.TAG_RIGHT_ANGLE_BRACKET;
                    xmlPrinter = this.xmlPrinter;
                    if (xmlPrinter != null) {
                        xmlPrinter.onNextChar(c, this.depth, state, this.state);
                    }
                    if (z) {
                        onEndTagFinished();
                        return;
                    }
                    return;
                }
                throw InvalidXmlException.InvalidEmptyTagException.create(c, this.splittedPartBuffer);
            case 12:
                if (c == '\"') {
                    this.attributeValueQuotes = AttributeValueQuotes.quot;
                    this.state = State.IN_PROCESSING_INSTRUCTION_OR_DECLARATION_PSEUDO_ATTRIBUTE_VALUE;
                } else if (c == '\'') {
                    this.attributeValueQuotes = AttributeValueQuotes.apos;
                    this.state = State.IN_PROCESSING_INSTRUCTION_OR_DECLARATION_PSEUDO_ATTRIBUTE_VALUE;
                } else if (c == '?') {
                    this.state = State.IN_PROCESSING_INSTRUCTION_OR_DECLARATION_QUESTION_MARK;
                }
                z = false;
                xmlPrinter = this.xmlPrinter;
                if (xmlPrinter != null) {
                    xmlPrinter.onNextChar(c, this.depth, state, this.state);
                }
                if (z) {
                    onEndTagFinished();
                    return;
                }
                return;
            case 13:
                if (c == this.attributeValueQuotes.c) {
                    this.state = State.IN_PROCESSING_INSTRUCTION_OR_DECLARATION;
                }
                z = false;
                xmlPrinter = this.xmlPrinter;
                if (xmlPrinter != null) {
                    xmlPrinter.onNextChar(c, this.depth, state, this.state);
                }
                if (z) {
                    onEndTagFinished();
                    return;
                }
                return;
            case 14:
                if (c == '>') {
                    onProcessingInstructionOrDeclaration(this.splittedPartBuffer.toString());
                    newSplittedPart();
                } else {
                    this.state = State.IN_PROCESSING_INSTRUCTION_OR_DECLARATION;
                }
                z = false;
                xmlPrinter = this.xmlPrinter;
                if (xmlPrinter != null) {
                    xmlPrinter.onNextChar(c, this.depth, state, this.state);
                }
                if (z) {
                    onEndTagFinished();
                    return;
                }
                return;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
                throw new UnsupportedOperationException();
            default:
                z = false;
                xmlPrinter = this.xmlPrinter;
                if (xmlPrinter != null) {
                    xmlPrinter.onNextChar(c, this.depth, state, this.state);
                }
                if (z) {
                    onEndTagFinished();
                    return;
                }
                return;
        }
    }

    /* JADX INFO: renamed from: org.jxmpp.xml.splitter.XmlSplitter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State;

        static {
            int[] iArr = new int[State.values().length];
            $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State = iArr;
            try {
                iArr[State.TAG_RIGHT_ANGLE_BRACKET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State[State.START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State[State.TAG_LEFT_ANGLE_BRACKET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State[State.END_TAG_SOLIDUS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State[State.IN_TAG_NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State[State.IN_END_TAG.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State[State.AFTER_START_NAME.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State[State.IN_ATTRIBUTE_NAME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State[State.AFTER_ATTRIBUTE_EQUALS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State[State.IN_ATTRIBUTE_VALUE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State[State.IN_EMPTY_TAG.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State[State.IN_PROCESSING_INSTRUCTION_OR_DECLARATION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State[State.IN_PROCESSING_INSTRUCTION_OR_DECLARATION_PSEUDO_ATTRIBUTE_VALUE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State[State.IN_PROCESSING_INSTRUCTION_OR_DECLARATION_QUESTION_MARK.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State[State.AFTER_COMMENT_BANG.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State[State.AFTER_COMMENT_DASH1.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State[State.AFTER_COMMENT_DASH2.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State[State.AFTER_COMMENT.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State[State.AFTER_COMMENT_CLOSING_DASH1.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$org$jxmpp$xml$splitter$XmlSplitter$State[State.AFTER_COMMENT_CLOSING_DASH2.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
        }
    }

    private void onStartTagFinished() {
        this.depth++;
        onStartTag(extractPrefix(this.qName), extractLocalpart(this.qName), this.attributes);
        this.attributes.clear();
    }

    private void onEndTagFinished() {
        String token = getToken();
        if (token.length() == 0) {
            token = this.qName;
        }
        int i = this.depth - 1;
        this.depth = i;
        if (i == 0) {
            String string = this.splittedPartBuffer.toString();
            this.splittedPartBuffer.setLength(0);
            CompleteElementCallback completeElementCallback = this.completeElementCallback;
            if (completeElementCallback != null) {
                completeElementCallback.onCompleteElement(string);
            }
            XmlPrinter xmlPrinter = this.xmlPrinter;
            if (xmlPrinter != null) {
                xmlPrinter.onCompleteElement();
            }
        }
        onEndTag(token);
        this.state = State.START;
    }

    private String getToken() {
        String string = this.tokenBuffer.toString();
        this.tokenBuffer.setLength(0);
        return string;
    }

    private void onProcessingInstructionOrDeclaration(String str) {
        str.startsWith("<?xml ");
    }

    private static String extractPrefix(String str) {
        int iIndexOf = str.indexOf(58);
        return iIndexOf > -1 ? str.substring(0, iIndexOf) : str;
    }

    private static String extractLocalpart(String str) {
        int iIndexOf = str.indexOf(58);
        return iIndexOf > -1 ? str.substring(iIndexOf + 1) : str;
    }
}
