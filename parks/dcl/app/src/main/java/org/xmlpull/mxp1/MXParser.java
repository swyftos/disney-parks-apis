package org.xmlpull.mxp1;

import apptentive.com.android.feedback.enjoyment.EnjoymentDialogViewModel;
import co.ujet.android.ui.textview.AutoResizeTextView;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jivesoftware.smackx.hoxt.packet.AbstractHttpOverXmpp;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public class MXParser implements XmlPullParser {
    protected static final String FEATURE_NAMES_INTERNED = "http://xmlpull.org/v1/doc/features.html#names-interned";
    protected static final String FEATURE_XML_ROUNDTRIP = "http://xmlpull.org/v1/doc/features.html#xml-roundtrip";
    protected static final int LOOKUP_MAX = 1024;
    protected static final char LOOKUP_MAX_CHAR = 1024;
    protected static final String PROPERTY_LOCATION = "http://xmlpull.org/v1/doc/properties.html#location";
    protected static final String PROPERTY_XMLDECL_CONTENT = "http://xmlpull.org/v1/doc/properties.html#xmldecl-content";
    protected static final String PROPERTY_XMLDECL_STANDALONE = "http://xmlpull.org/v1/doc/properties.html#xmldecl-standalone";
    protected static final String PROPERTY_XMLDECL_VERSION = "http://xmlpull.org/v1/doc/properties.html#xmldecl-version";
    protected static final int READ_CHUNK_SIZE = 8192;
    private static final boolean TRACE_SIZING = false;
    protected static final String XMLNS_URI = "http://www.w3.org/2000/xmlns/";
    protected static final String XML_URI = "http://www.w3.org/XML/1998/namespace";
    protected boolean allStringsInterned;
    protected int attributeCount;
    protected String[] attributeName;
    protected int[] attributeNameHash;
    protected String[] attributePrefix;
    protected String[] attributeUri;
    protected String[] attributeValue;
    protected char[] buf;
    protected int bufAbsoluteStart;
    protected int bufEnd;
    protected int bufLoadFactor = 95;
    protected int bufSoftLimit;
    protected int bufStart;
    protected char[] charRefOneCharBuf;
    protected int columnNumber;
    protected int depth;
    protected String[] elName;
    protected int[] elNamespaceCount;
    protected String[] elPrefix;
    protected char[][] elRawName;
    protected int[] elRawNameEnd;
    protected int[] elRawNameLine;
    protected String[] elUri;
    protected boolean emptyElementTag;
    protected int entityEnd;
    protected String[] entityName;
    protected char[][] entityNameBuf;
    protected int[] entityNameHash;
    protected String entityRefName;
    protected String[] entityReplacement;
    protected char[][] entityReplacementBuf;
    protected int eventType;
    protected String inputEncoding;
    protected InputStream inputStream;
    protected int lineNumber;
    protected String location;
    protected int namespaceEnd;
    protected String[] namespacePrefix;
    protected int[] namespacePrefixHash;
    protected String[] namespaceUri;
    protected boolean pastEndTag;
    protected char[] pc;
    protected int pcEnd;
    protected int pcStart;
    protected int pos;
    protected int posEnd;
    protected int posStart;
    protected boolean preventBufferCompaction;
    protected boolean processNamespaces;
    protected boolean reachedEnd;
    protected Reader reader;
    protected boolean roundtripSupported;
    protected boolean seenAmpersand;
    protected boolean seenDocdecl;
    protected boolean seenEndTag;
    protected boolean seenMarkup;
    protected boolean seenRoot;
    protected boolean seenStartTag;
    protected String text;
    protected boolean tokenize;
    protected boolean usePC;
    protected String xmlDeclContent;
    protected Boolean xmlDeclStandalone;
    protected String xmlDeclVersion;
    protected static final char[] VERSION = "version".toCharArray();
    protected static final char[] NCODING = "ncoding".toCharArray();
    protected static final char[] TANDALONE = "tandalone".toCharArray();
    protected static final char[] YES = EnjoymentDialogViewModel.CODE_POINT_YES.toCharArray();
    protected static final char[] NO = EnjoymentDialogViewModel.CODE_POINT_NO.toCharArray();
    protected static boolean[] lookupNameStartChar = new boolean[1024];
    protected static boolean[] lookupNameChar = new boolean[1024];

    protected boolean isS(char c) {
        return c == ' ' || c == '\n' || c == '\r' || c == '\t';
    }

    protected void resetStringCache() {
    }

    protected String newString(char[] cArr, int i, int i2) {
        return new String(cArr, i, i2);
    }

    protected String newStringIntern(char[] cArr, int i, int i2) {
        return new String(cArr, i, i2).intern();
    }

    protected void ensureElementsCapacity() {
        String[] strArr = this.elName;
        int length = strArr != null ? strArr.length : 0;
        int i = this.depth;
        if (i + 1 >= length) {
            int i2 = (i >= 7 ? i * 2 : 8) + 2;
            boolean z = length > 0;
            String[] strArr2 = new String[i2];
            if (z) {
                System.arraycopy(strArr, 0, strArr2, 0, length);
            }
            this.elName = strArr2;
            String[] strArr3 = new String[i2];
            if (z) {
                System.arraycopy(this.elPrefix, 0, strArr3, 0, length);
            }
            this.elPrefix = strArr3;
            String[] strArr4 = new String[i2];
            if (z) {
                System.arraycopy(this.elUri, 0, strArr4, 0, length);
            }
            this.elUri = strArr4;
            int[] iArr = new int[i2];
            if (z) {
                System.arraycopy(this.elNamespaceCount, 0, iArr, 0, length);
            } else {
                iArr[0] = 0;
            }
            this.elNamespaceCount = iArr;
            int[] iArr2 = new int[i2];
            if (z) {
                System.arraycopy(this.elRawNameEnd, 0, iArr2, 0, length);
            }
            this.elRawNameEnd = iArr2;
            int[] iArr3 = new int[i2];
            if (z) {
                System.arraycopy(this.elRawNameLine, 0, iArr3, 0, length);
            }
            this.elRawNameLine = iArr3;
            char[][] cArr = new char[i2][];
            if (z) {
                System.arraycopy(this.elRawName, 0, cArr, 0, length);
            }
            this.elRawName = cArr;
        }
    }

    protected void ensureAttributesCapacity(int i) {
        String[] strArr = this.attributeName;
        int length = strArr != null ? strArr.length : 0;
        if (i >= length) {
            int i2 = i > 7 ? i * 2 : 8;
            boolean z = length > 0;
            String[] strArr2 = new String[i2];
            if (z) {
                System.arraycopy(strArr, 0, strArr2, 0, length);
            }
            this.attributeName = strArr2;
            String[] strArr3 = new String[i2];
            if (z) {
                System.arraycopy(this.attributePrefix, 0, strArr3, 0, length);
            }
            this.attributePrefix = strArr3;
            String[] strArr4 = new String[i2];
            if (z) {
                System.arraycopy(this.attributeUri, 0, strArr4, 0, length);
            }
            this.attributeUri = strArr4;
            String[] strArr5 = new String[i2];
            if (z) {
                System.arraycopy(this.attributeValue, 0, strArr5, 0, length);
            }
            this.attributeValue = strArr5;
            if (this.allStringsInterned) {
                return;
            }
            int[] iArr = new int[i2];
            if (z) {
                System.arraycopy(this.attributeNameHash, 0, iArr, 0, length);
            }
            this.attributeNameHash = iArr;
        }
    }

    protected void ensureNamespacesCapacity(int i) {
        String[] strArr = this.namespacePrefix;
        if (i >= (strArr != null ? strArr.length : 0)) {
            int i2 = i > 7 ? i * 2 : 8;
            String[] strArr2 = new String[i2];
            String[] strArr3 = new String[i2];
            if (strArr != null) {
                System.arraycopy(strArr, 0, strArr2, 0, this.namespaceEnd);
                System.arraycopy(this.namespaceUri, 0, strArr3, 0, this.namespaceEnd);
            }
            this.namespacePrefix = strArr2;
            this.namespaceUri = strArr3;
            if (this.allStringsInterned) {
                return;
            }
            int[] iArr = new int[i2];
            int[] iArr2 = this.namespacePrefixHash;
            if (iArr2 != null) {
                System.arraycopy(iArr2, 0, iArr, 0, this.namespaceEnd);
            }
            this.namespacePrefixHash = iArr;
        }
    }

    protected static final int fastHash(char[] cArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = (cArr[i] << 7) + cArr[(i + i2) - 1];
        if (i2 > 16) {
            i3 = (i3 << 7) + cArr[(i2 / 4) + i];
        }
        return i2 > 8 ? (i3 << 7) + cArr[i + (i2 / 2)] : i3;
    }

    protected void ensureEntityCapacity() {
        char[][] cArr = this.entityReplacementBuf;
        int length = cArr != null ? cArr.length : 0;
        int i = this.entityEnd;
        if (i >= length) {
            int i2 = i > 7 ? i * 2 : 8;
            String[] strArr = new String[i2];
            char[][] cArr2 = new char[i2][];
            String[] strArr2 = new String[i2];
            char[][] cArr3 = new char[i2][];
            String[] strArr3 = this.entityName;
            if (strArr3 != null) {
                System.arraycopy(strArr3, 0, strArr, 0, i);
                System.arraycopy(this.entityNameBuf, 0, cArr2, 0, this.entityEnd);
                System.arraycopy(this.entityReplacement, 0, strArr2, 0, this.entityEnd);
                System.arraycopy(this.entityReplacementBuf, 0, cArr3, 0, this.entityEnd);
            }
            this.entityName = strArr;
            this.entityNameBuf = cArr2;
            this.entityReplacement = strArr2;
            this.entityReplacementBuf = cArr3;
            if (this.allStringsInterned) {
                return;
            }
            int[] iArr = new int[i2];
            int[] iArr2 = this.entityNameHash;
            if (iArr2 != null) {
                System.arraycopy(iArr2, 0, iArr, 0, this.entityEnd);
            }
            this.entityNameHash = iArr;
        }
    }

    protected void reset() {
        this.location = null;
        this.lineNumber = 1;
        this.columnNumber = 0;
        this.seenRoot = false;
        this.reachedEnd = false;
        this.eventType = 0;
        this.emptyElementTag = false;
        this.depth = 0;
        this.attributeCount = 0;
        this.namespaceEnd = 0;
        this.entityEnd = 0;
        this.reader = null;
        this.inputEncoding = null;
        this.preventBufferCompaction = false;
        this.bufAbsoluteStart = 0;
        this.bufStart = 0;
        this.bufEnd = 0;
        this.posEnd = 0;
        this.posStart = 0;
        this.pos = 0;
        this.pcStart = 0;
        this.pcEnd = 0;
        this.usePC = false;
        this.seenStartTag = false;
        this.seenEndTag = false;
        this.pastEndTag = false;
        this.seenAmpersand = false;
        this.seenMarkup = false;
        this.seenDocdecl = false;
        this.xmlDeclVersion = null;
        this.xmlDeclStandalone = null;
        this.xmlDeclContent = null;
        resetStringCache();
    }

    public MXParser() {
        char[] cArr = new char[Runtime.getRuntime().freeMemory() > Constants.Network.MAX_PAYLOAD_SIZE ? 8192 : 256];
        this.buf = cArr;
        this.bufSoftLimit = (this.bufLoadFactor * cArr.length) / 100;
        this.pc = new char[Runtime.getRuntime().freeMemory() <= Constants.Network.MAX_PAYLOAD_SIZE ? 64 : 8192];
        this.charRefOneCharBuf = new char[1];
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void setFeature(String str, boolean z) throws XmlPullParserException {
        if (str == null) {
            throw new IllegalArgumentException("feature name should not be null");
        }
        if (XmlPullParser.FEATURE_PROCESS_NAMESPACES.equals(str)) {
            if (this.eventType != 0) {
                throw new XmlPullParserException("namespace processing feature can only be changed before parsing", this, null);
            }
            this.processNamespaces = z;
        } else if (FEATURE_NAMES_INTERNED.equals(str)) {
            if (z) {
                throw new XmlPullParserException("interning names in this implementation is not supported");
            }
        } else if (XmlPullParser.FEATURE_PROCESS_DOCDECL.equals(str)) {
            if (z) {
                throw new XmlPullParserException("processing DOCDECL is not supported");
            }
        } else {
            if ("http://xmlpull.org/v1/doc/features.html#xml-roundtrip".equals(str)) {
                this.roundtripSupported = z;
                return;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("unsupported feature ");
            stringBuffer.append(str);
            throw new XmlPullParserException(stringBuffer.toString());
        }
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean getFeature(String str) {
        if (str == null) {
            throw new IllegalArgumentException("feature name should not be null");
        }
        if (XmlPullParser.FEATURE_PROCESS_NAMESPACES.equals(str)) {
            return this.processNamespaces;
        }
        if (FEATURE_NAMES_INTERNED.equals(str) || XmlPullParser.FEATURE_PROCESS_DOCDECL.equals(str) || !"http://xmlpull.org/v1/doc/features.html#xml-roundtrip".equals(str)) {
            return false;
        }
        return this.roundtripSupported;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void setProperty(String str, Object obj) throws XmlPullParserException {
        if (PROPERTY_LOCATION.equals(str)) {
            this.location = (String) obj;
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("unsupported property: '");
        stringBuffer.append(str);
        stringBuffer.append("'");
        throw new XmlPullParserException(stringBuffer.toString());
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public Object getProperty(String str) {
        if (str == null) {
            throw new IllegalArgumentException("property name should not be null");
        }
        if (PROPERTY_XMLDECL_VERSION.equals(str)) {
            return this.xmlDeclVersion;
        }
        if (PROPERTY_XMLDECL_STANDALONE.equals(str)) {
            return this.xmlDeclStandalone;
        }
        if (PROPERTY_XMLDECL_CONTENT.equals(str)) {
            return this.xmlDeclContent;
        }
        if (PROPERTY_LOCATION.equals(str)) {
            return this.location;
        }
        return null;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void setInput(Reader reader) throws XmlPullParserException {
        reset();
        this.reader = reader;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void setInput(InputStream inputStream, String str) throws XmlPullParserException {
        InputStreamReader inputStreamReader;
        if (inputStream == null) {
            throw new IllegalArgumentException("input stream can not be null");
        }
        this.inputStream = inputStream;
        try {
            if (str != null) {
                inputStreamReader = new InputStreamReader(inputStream, str);
            } else {
                inputStreamReader = new InputStreamReader(inputStream, "UTF-8");
            }
            setInput(inputStreamReader);
            this.inputEncoding = str;
        } catch (UnsupportedEncodingException e) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("could not create reader for encoding ");
            stringBuffer.append(str);
            stringBuffer.append(" : ");
            stringBuffer.append(e);
            throw new XmlPullParserException(stringBuffer.toString(), this, e);
        }
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getInputEncoding() {
        return this.inputEncoding;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void defineEntityReplacementText(String str, String str2) throws XmlPullParserException {
        ensureEntityCapacity();
        this.entityName[this.entityEnd] = newString(str.toCharArray(), 0, str.length());
        this.entityNameBuf[this.entityEnd] = str.toCharArray();
        String[] strArr = this.entityReplacement;
        int i = this.entityEnd;
        strArr[i] = str2;
        this.entityReplacementBuf[i] = str2.toCharArray();
        if (!this.allStringsInterned) {
            int[] iArr = this.entityNameHash;
            int i2 = this.entityEnd;
            char[] cArr = this.entityNameBuf[i2];
            iArr[i2] = fastHash(cArr, 0, cArr.length);
        }
        this.entityEnd++;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getNamespaceCount(int i) throws XmlPullParserException {
        if (!this.processNamespaces || i == 0) {
            return 0;
        }
        if (i < 0 || i > this.depth) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("allowed namespace depth 0..");
            stringBuffer.append(this.depth);
            stringBuffer.append(" not ");
            stringBuffer.append(i);
            throw new IllegalArgumentException(stringBuffer.toString());
        }
        return this.elNamespaceCount[i];
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getNamespacePrefix(int i) throws XmlPullParserException {
        if (i < this.namespaceEnd) {
            return this.namespacePrefix[i];
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("position ");
        stringBuffer.append(i);
        stringBuffer.append(" exceeded number of available namespaces ");
        stringBuffer.append(this.namespaceEnd);
        throw new XmlPullParserException(stringBuffer.toString());
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getNamespaceUri(int i) throws XmlPullParserException {
        if (i < this.namespaceEnd) {
            return this.namespaceUri[i];
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("position ");
        stringBuffer.append(i);
        stringBuffer.append(" exceeded number of available namespaces ");
        stringBuffer.append(this.namespaceEnd);
        throw new XmlPullParserException(stringBuffer.toString());
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getNamespace(String str) {
        if (str != null) {
            for (int i = this.namespaceEnd - 1; i >= 0; i--) {
                if (str.equals(this.namespacePrefix[i])) {
                    return this.namespaceUri[i];
                }
            }
            if (AbstractHttpOverXmpp.Xml.ELEMENT.equals(str)) {
                return XML_URI;
            }
            if ("xmlns".equals(str)) {
                return XMLNS_URI;
            }
            return null;
        }
        for (int i2 = this.namespaceEnd - 1; i2 >= 0; i2--) {
            if (this.namespacePrefix[i2] == null) {
                return this.namespaceUri[i2];
            }
        }
        return null;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getDepth() {
        return this.depth;
    }

    private static int findFragment(int i, char[] cArr, int i2, int i3) {
        if (i2 < i) {
            return i > i3 ? i3 : i;
        }
        if (i3 - i2 > 65) {
            i2 = i3 - 10;
        }
        int i4 = i2 + 1;
        while (true) {
            i4--;
            if (i4 <= i || i3 - i4 > 65 || (cArr[i4] == '<' && i2 - i4 > 10)) {
                break;
            }
        }
        return i4;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getPositionDescription() {
        String string;
        int i = this.posStart;
        int i2 = this.pos;
        String str = null;
        if (i <= i2) {
            int iFindFragment = findFragment(0, this.buf, i, i2);
            int i3 = this.pos;
            str = iFindFragment < i3 ? new String(this.buf, iFindFragment, i3 - iFindFragment) : null;
            if (this.bufAbsoluteStart > 0 || iFindFragment > 0) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(AutoResizeTextView.ELLIPSIS);
                stringBuffer.append(str);
                str = stringBuffer.toString();
            }
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(" ");
        stringBuffer2.append(XmlPullParser.TYPES[this.eventType]);
        if (str != null) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(" seen ");
            stringBuffer3.append(printable(str));
            stringBuffer3.append(AutoResizeTextView.ELLIPSIS);
            string = stringBuffer3.toString();
        } else {
            string = "";
        }
        stringBuffer2.append(string);
        stringBuffer2.append(" ");
        String str2 = this.location;
        stringBuffer2.append(str2 != null ? str2 : "");
        stringBuffer2.append("@");
        stringBuffer2.append(getLineNumber());
        stringBuffer2.append(":");
        stringBuffer2.append(getColumnNumber());
        return stringBuffer2.toString();
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getLineNumber() {
        return this.lineNumber;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getColumnNumber() {
        return this.columnNumber;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean isWhitespace() throws XmlPullParserException {
        int i = this.eventType;
        if (i != 4 && i != 5) {
            if (i == 7) {
                return true;
            }
            throw new XmlPullParserException("no content available to check for white spaces");
        }
        if (this.usePC) {
            for (int i2 = this.pcStart; i2 < this.pcEnd; i2++) {
                if (!isS(this.pc[i2])) {
                    return false;
                }
            }
            return true;
        }
        for (int i3 = this.posStart; i3 < this.posEnd; i3++) {
            if (!isS(this.buf[i3])) {
                return false;
            }
        }
        return true;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getText() {
        int i = this.eventType;
        if (i == 0 || i == 1) {
            return null;
        }
        if (i == 6) {
            return this.text;
        }
        if (this.text == null) {
            if (!this.usePC || i == 2 || i == 3) {
                char[] cArr = this.buf;
                int i2 = this.posStart;
                this.text = new String(cArr, i2, this.posEnd - i2);
            } else {
                char[] cArr2 = this.pc;
                int i3 = this.pcStart;
                this.text = new String(cArr2, i3, this.pcEnd - i3);
            }
        }
        return this.text;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public char[] getTextCharacters(int[] iArr) {
        int i = this.eventType;
        if (i == 4) {
            if (this.usePC) {
                int i2 = this.pcStart;
                iArr[0] = i2;
                iArr[1] = this.pcEnd - i2;
                return this.pc;
            }
            int i3 = this.posStart;
            iArr[0] = i3;
            iArr[1] = this.posEnd - i3;
            return this.buf;
        }
        if (i == 2 || i == 3 || i == 5 || i == 9 || i == 6 || i == 8 || i == 7 || i == 10) {
            int i4 = this.posStart;
            iArr[0] = i4;
            iArr[1] = this.posEnd - i4;
            return this.buf;
        }
        if (i == 0 || i == 1) {
            iArr[1] = -1;
            iArr[0] = -1;
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("unknown text eventType: ");
        stringBuffer.append(this.eventType);
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getNamespace() {
        int i = this.eventType;
        if (i == 2) {
            return this.processNamespaces ? this.elUri[this.depth] : "";
        }
        if (i == 3) {
            return this.processNamespaces ? this.elUri[this.depth] : "";
        }
        return null;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getName() {
        int i = this.eventType;
        if (i == 2) {
            return this.elName[this.depth];
        }
        if (i == 3) {
            return this.elName[this.depth];
        }
        if (i != 6) {
            return null;
        }
        if (this.entityRefName == null) {
            char[] cArr = this.buf;
            int i2 = this.posStart;
            this.entityRefName = newString(cArr, i2, this.posEnd - i2);
        }
        return this.entityRefName;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getPrefix() {
        int i = this.eventType;
        if (i == 2) {
            return this.elPrefix[this.depth];
        }
        if (i == 3) {
            return this.elPrefix[this.depth];
        }
        return null;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean isEmptyElementTag() throws XmlPullParserException {
        if (this.eventType != 2) {
            throw new XmlPullParserException("parser must be on START_TAG to check for empty element", this, null);
        }
        return this.emptyElementTag;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getAttributeCount() {
        if (this.eventType != 2) {
            return -1;
        }
        return this.attributeCount;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributeNamespace(int i) {
        if (this.eventType != 2) {
            throw new IndexOutOfBoundsException("only START_TAG can have attributes");
        }
        if (!this.processNamespaces) {
            return "";
        }
        if (i < 0 || i >= this.attributeCount) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("attribute position must be 0..");
            stringBuffer.append(this.attributeCount - 1);
            stringBuffer.append(" and not ");
            stringBuffer.append(i);
            throw new IndexOutOfBoundsException(stringBuffer.toString());
        }
        return this.attributeUri[i];
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributeName(int i) {
        if (this.eventType != 2) {
            throw new IndexOutOfBoundsException("only START_TAG can have attributes");
        }
        if (i < 0 || i >= this.attributeCount) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("attribute position must be 0..");
            stringBuffer.append(this.attributeCount - 1);
            stringBuffer.append(" and not ");
            stringBuffer.append(i);
            throw new IndexOutOfBoundsException(stringBuffer.toString());
        }
        return this.attributeName[i];
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributePrefix(int i) {
        if (this.eventType != 2) {
            throw new IndexOutOfBoundsException("only START_TAG can have attributes");
        }
        if (!this.processNamespaces) {
            return null;
        }
        if (i < 0 || i >= this.attributeCount) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("attribute position must be 0..");
            stringBuffer.append(this.attributeCount - 1);
            stringBuffer.append(" and not ");
            stringBuffer.append(i);
            throw new IndexOutOfBoundsException(stringBuffer.toString());
        }
        return this.attributePrefix[i];
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributeType(int i) {
        if (this.eventType != 2) {
            throw new IndexOutOfBoundsException("only START_TAG can have attributes");
        }
        if (i < 0 || i >= this.attributeCount) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("attribute position must be 0..");
            stringBuffer.append(this.attributeCount - 1);
            stringBuffer.append(" and not ");
            stringBuffer.append(i);
            throw new IndexOutOfBoundsException(stringBuffer.toString());
        }
        return "CDATA";
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean isAttributeDefault(int i) {
        if (this.eventType != 2) {
            throw new IndexOutOfBoundsException("only START_TAG can have attributes");
        }
        if (i >= 0 && i < this.attributeCount) {
            return false;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("attribute position must be 0..");
        stringBuffer.append(this.attributeCount - 1);
        stringBuffer.append(" and not ");
        stringBuffer.append(i);
        throw new IndexOutOfBoundsException(stringBuffer.toString());
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributeValue(int i) {
        if (this.eventType != 2) {
            throw new IndexOutOfBoundsException("only START_TAG can have attributes");
        }
        if (i < 0 || i >= this.attributeCount) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("attribute position must be 0..");
            stringBuffer.append(this.attributeCount - 1);
            stringBuffer.append(" and not ");
            stringBuffer.append(i);
            throw new IndexOutOfBoundsException(stringBuffer.toString());
        }
        return this.attributeValue[i];
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributeValue(String str, String str2) {
        if (this.eventType != 2) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("only START_TAG can have attributes");
            stringBuffer.append(getPositionDescription());
            throw new IndexOutOfBoundsException(stringBuffer.toString());
        }
        if (str2 == null) {
            throw new IllegalArgumentException("attribute name can not be null");
        }
        int i = 0;
        if (this.processNamespaces) {
            if (str == null) {
                str = "";
            }
            while (i < this.attributeCount) {
                String str3 = this.attributeUri[i];
                if ((str == str3 || str.equals(str3)) && str2.equals(this.attributeName[i])) {
                    return this.attributeValue[i];
                }
                i++;
            }
        } else {
            if (str != null && str.length() == 0) {
                str = null;
            }
            if (str != null) {
                throw new IllegalArgumentException("when namespaces processing is disabled attribute namespace must be null");
            }
            while (i < this.attributeCount) {
                if (str2.equals(this.attributeName[i])) {
                    return this.attributeValue[i];
                }
                i++;
            }
        }
        return null;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getEventType() throws XmlPullParserException {
        return this.eventType;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void require(int i, String str, String str2) throws XmlPullParserException, IOException {
        String string;
        String string2;
        String string3;
        String string4;
        if (!this.processNamespaces && str != null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("processing namespaces must be enabled on parser (or factory) to have possible namespaces declared on elements");
            stringBuffer.append(" (position:");
            stringBuffer.append(getPositionDescription());
            stringBuffer.append(")");
            throw new XmlPullParserException(stringBuffer.toString());
        }
        if (i == getEventType() && ((str == null || str.equals(getNamespace())) && (str2 == null || str2.equals(getName())))) {
            return;
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("expected event ");
        String[] strArr = XmlPullParser.TYPES;
        stringBuffer2.append(strArr[i]);
        String string5 = "";
        if (str2 != null) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(" with name '");
            stringBuffer3.append(str2);
            stringBuffer3.append("'");
            string = stringBuffer3.toString();
        } else {
            string = "";
        }
        stringBuffer2.append(string);
        stringBuffer2.append((str == null || str2 == null) ? "" : " and");
        if (str != null) {
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append(" with namespace '");
            stringBuffer4.append(str);
            stringBuffer4.append("'");
            string2 = stringBuffer4.toString();
        } else {
            string2 = "";
        }
        stringBuffer2.append(string2);
        stringBuffer2.append(" but got");
        if (i != getEventType()) {
            StringBuffer stringBuffer5 = new StringBuffer();
            stringBuffer5.append(" ");
            stringBuffer5.append(strArr[getEventType()]);
            string3 = stringBuffer5.toString();
        } else {
            string3 = "";
        }
        stringBuffer2.append(string3);
        if (str2 == null || getName() == null || str2.equals(getName())) {
            string4 = "";
        } else {
            StringBuffer stringBuffer6 = new StringBuffer();
            stringBuffer6.append(" name '");
            stringBuffer6.append(getName());
            stringBuffer6.append("'");
            string4 = stringBuffer6.toString();
        }
        stringBuffer2.append(string4);
        stringBuffer2.append((str == null || str2 == null || getName() == null || str2.equals(getName()) || getNamespace() == null || str.equals(getNamespace())) ? "" : " and");
        if (str != null && getNamespace() != null && !str.equals(getNamespace())) {
            StringBuffer stringBuffer7 = new StringBuffer();
            stringBuffer7.append(" namespace '");
            stringBuffer7.append(getNamespace());
            stringBuffer7.append("'");
            string5 = stringBuffer7.toString();
        }
        stringBuffer2.append(string5);
        stringBuffer2.append(" (position:");
        stringBuffer2.append(getPositionDescription());
        stringBuffer2.append(")");
        throw new XmlPullParserException(stringBuffer2.toString());
    }

    public void skipSubTree() throws XmlPullParserException, IOException {
        require(2, null, null);
        int i = 1;
        while (i > 0) {
            int next = next();
            if (next == 3) {
                i--;
            } else if (next == 2) {
                i++;
            }
        }
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String nextText() throws XmlPullParserException, IOException {
        if (getEventType() != 2) {
            throw new XmlPullParserException("parser must be on START_TAG to read next text", this, null);
        }
        int next = next();
        if (next != 4) {
            if (next == 3) {
                return "";
            }
            throw new XmlPullParserException("parser must be on START_TAG or TEXT to read text", this, null);
        }
        String text = getText();
        if (next() == 3) {
            return text;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("TEXT must be immediately followed by END_TAG and not ");
        stringBuffer.append(XmlPullParser.TYPES[getEventType()]);
        throw new XmlPullParserException(stringBuffer.toString(), this, null);
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int nextTag() throws XmlPullParserException, IOException {
        next();
        if (this.eventType == 4 && isWhitespace()) {
            next();
        }
        int i = this.eventType;
        if (i == 2 || i == 3) {
            return i;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("expected START_TAG or END_TAG not ");
        stringBuffer.append(XmlPullParser.TYPES[getEventType()]);
        throw new XmlPullParserException(stringBuffer.toString(), this, null);
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int next() throws XmlPullParserException, IOException {
        this.tokenize = false;
        return nextImpl();
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int nextToken() throws XmlPullParserException, IOException {
        this.tokenize = true;
        return nextImpl();
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    protected int nextImpl() throws XmlPullParserException, IOException {
        char cMore;
        this.text = null;
        this.pcStart = 0;
        this.pcEnd = 0;
        this.usePC = false;
        this.bufStart = this.posEnd;
        if (this.pastEndTag) {
            this.pastEndTag = false;
            int i = this.depth - 1;
            this.depth = i;
            this.namespaceEnd = this.elNamespaceCount[i];
        }
        if (this.emptyElementTag) {
            this.emptyElementTag = false;
            this.pastEndTag = true;
            this.eventType = 3;
            return 3;
        }
        if (this.depth > 0) {
            if (this.seenStartTag) {
                this.seenStartTag = false;
                int startTag = parseStartTag();
                this.eventType = startTag;
                return startTag;
            }
            if (this.seenEndTag) {
                this.seenEndTag = false;
                int endTag = parseEndTag();
                this.eventType = endTag;
                return endTag;
            }
            if (this.seenMarkup) {
                this.seenMarkup = false;
                cMore = '<';
            } else if (this.seenAmpersand) {
                this.seenAmpersand = false;
                cMore = '&';
            } else {
                cMore = more();
            }
            this.posStart = this.pos - 1;
            boolean z = false;
            boolean z2 = false;
            while (true) {
                if (cMore == '<') {
                    if (z && this.tokenize) {
                        this.seenMarkup = true;
                        this.eventType = 4;
                        return 4;
                    }
                    char cMore2 = more();
                    if (cMore2 == '/') {
                        if (!this.tokenize && z) {
                            this.seenEndTag = true;
                            this.eventType = 4;
                            return 4;
                        }
                        int endTag2 = parseEndTag();
                        this.eventType = endTag2;
                        return endTag2;
                    }
                    if (cMore2 == '!') {
                        char cMore3 = more();
                        if (cMore3 == '-') {
                            parseComment();
                            if (this.tokenize) {
                                this.eventType = 9;
                                return 9;
                            }
                            if (this.usePC || !z) {
                                this.posStart = this.pos;
                            } else {
                                z2 = true;
                            }
                        } else {
                            if (cMore3 != '[') {
                                StringBuffer stringBuffer = new StringBuffer();
                                stringBuffer.append("unexpected character in markup ");
                                stringBuffer.append(printable(cMore3));
                                throw new XmlPullParserException(stringBuffer.toString(), this, null);
                            }
                            parseCDSect(z);
                            if (this.tokenize) {
                                this.eventType = 5;
                                return 5;
                            }
                            if (this.posEnd - this.posStart > 0) {
                                if (!this.usePC) {
                                    z = true;
                                    z2 = true;
                                }
                            }
                        }
                    } else if (cMore2 == '?') {
                        parsePI();
                        if (this.tokenize) {
                            this.eventType = 8;
                            return 8;
                        }
                        if (this.usePC || !z) {
                            this.posStart = this.pos;
                        } else {
                            z2 = true;
                        }
                    } else {
                        if (!isNameStartChar(cMore2)) {
                            StringBuffer stringBuffer2 = new StringBuffer();
                            stringBuffer2.append("unexpected character in markup ");
                            stringBuffer2.append(printable(cMore2));
                            throw new XmlPullParserException(stringBuffer2.toString(), this, null);
                        }
                        if (!this.tokenize && z) {
                            this.seenStartTag = true;
                            this.eventType = 4;
                            return 4;
                        }
                        int startTag2 = parseStartTag();
                        this.eventType = startTag2;
                        return startTag2;
                    }
                    cMore = more();
                } else if (cMore == '&') {
                    if (this.tokenize && z) {
                        this.seenAmpersand = true;
                        this.eventType = 4;
                        return 4;
                    }
                    int i2 = this.posStart;
                    int i3 = this.bufAbsoluteStart;
                    int i4 = i2 + i3;
                    int i5 = this.posEnd + i3;
                    char[] entityRef = parseEntityRef();
                    if (this.tokenize) {
                        this.eventType = 6;
                        return 6;
                    }
                    if (entityRef == null) {
                        if (this.entityRefName == null) {
                            char[] cArr = this.buf;
                            int i6 = this.posStart;
                            this.entityRefName = newString(cArr, i6, this.posEnd - i6);
                        }
                        StringBuffer stringBuffer3 = new StringBuffer();
                        stringBuffer3.append("could not resolve entity named '");
                        stringBuffer3.append(printable(this.entityRefName));
                        stringBuffer3.append("'");
                        throw new XmlPullParserException(stringBuffer3.toString(), this, null);
                    }
                    int i7 = this.bufAbsoluteStart;
                    this.posStart = i4 - i7;
                    this.posEnd = i5 - i7;
                    if (!this.usePC) {
                        if (z) {
                            joinPC();
                            z2 = false;
                        } else {
                            this.usePC = true;
                            this.pcEnd = 0;
                            this.pcStart = 0;
                        }
                    }
                    for (char c : entityRef) {
                        int i8 = this.pcEnd;
                        if (i8 >= this.pc.length) {
                            ensurePC(i8);
                        }
                        char[] cArr2 = this.pc;
                        int i9 = this.pcEnd;
                        this.pcEnd = i9 + 1;
                        cArr2[i9] = c;
                    }
                } else {
                    if (z2) {
                        joinPC();
                        z2 = false;
                    }
                    boolean z3 = (this.tokenize && this.roundtripSupported) ? false : true;
                    boolean z4 = false;
                    boolean z5 = false;
                    boolean z6 = false;
                    do {
                        if (cMore != ']') {
                            if (z4 && cMore == '>') {
                                throw new XmlPullParserException("characters ]]> are not allowed in content", this, null);
                            }
                            if (z5) {
                                z4 = false;
                                z5 = false;
                            }
                        } else if (z5) {
                            z4 = true;
                        } else {
                            z5 = true;
                        }
                        if (z3) {
                            if (cMore == '\r') {
                                int i10 = this.pos - 1;
                                this.posEnd = i10;
                                if (!this.usePC) {
                                    if (i10 > this.posStart) {
                                        joinPC();
                                    } else {
                                        this.usePC = true;
                                        this.pcEnd = 0;
                                        this.pcStart = 0;
                                    }
                                }
                                int i11 = this.pcEnd;
                                if (i11 >= this.pc.length) {
                                    ensurePC(i11);
                                }
                                char[] cArr3 = this.pc;
                                int i12 = this.pcEnd;
                                this.pcEnd = i12 + 1;
                                cArr3[i12] = '\n';
                                z6 = true;
                            } else {
                                if (cMore == '\n') {
                                    if (!z6 && this.usePC) {
                                        int i13 = this.pcEnd;
                                        if (i13 >= this.pc.length) {
                                            ensurePC(i13);
                                        }
                                        char[] cArr4 = this.pc;
                                        int i14 = this.pcEnd;
                                        this.pcEnd = i14 + 1;
                                        cArr4[i14] = '\n';
                                    }
                                } else if (this.usePC) {
                                    int i15 = this.pcEnd;
                                    if (i15 >= this.pc.length) {
                                        ensurePC(i15);
                                    }
                                    char[] cArr5 = this.pc;
                                    int i16 = this.pcEnd;
                                    this.pcEnd = i16 + 1;
                                    cArr5[i16] = cMore;
                                }
                                z6 = false;
                            }
                        }
                        cMore = more();
                        if (cMore == '<') {
                            break;
                        }
                    } while (cMore != '&');
                    this.posEnd = this.pos - 1;
                    z = true;
                }
                z = true;
                cMore = more();
            }
        } else {
            if (this.seenRoot) {
                return parseEpilog();
            }
            return parseProlog();
        }
    }

    protected int parseProlog() throws XmlPullParserException, IOException {
        char cMore;
        if (this.seenMarkup) {
            cMore = this.buf[this.pos - 1];
        } else {
            cMore = more();
        }
        if (this.eventType == 0) {
            if (cMore == 65534) {
                throw new XmlPullParserException("first character in input was UNICODE noncharacter (0xFFFE)- input requires int swapping", this, null);
            }
            if (cMore == 65279) {
                cMore = more();
            }
        }
        this.seenMarkup = false;
        this.posStart = this.pos - 1;
        boolean z = this.tokenize && !this.roundtripSupported;
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            if (cMore == '<') {
                if (z2 && this.tokenize) {
                    this.posEnd = this.pos - 1;
                    this.seenMarkup = true;
                    this.eventType = 7;
                    return 7;
                }
                char cMore2 = more();
                if (cMore2 == '?') {
                    if (parsePI()) {
                        if (this.tokenize) {
                            this.eventType = 8;
                            return 8;
                        }
                    } else {
                        this.posStart = this.pos;
                        z2 = false;
                    }
                } else {
                    if (cMore2 != '!') {
                        if (cMore2 == '/') {
                            StringBuffer stringBuffer = new StringBuffer();
                            stringBuffer.append("expected start tag name and not ");
                            stringBuffer.append(printable(cMore2));
                            throw new XmlPullParserException(stringBuffer.toString(), this, null);
                        }
                        if (!isNameStartChar(cMore2)) {
                            StringBuffer stringBuffer2 = new StringBuffer();
                            stringBuffer2.append("expected start tag name and not ");
                            stringBuffer2.append(printable(cMore2));
                            throw new XmlPullParserException(stringBuffer2.toString(), this, null);
                        }
                        this.seenRoot = true;
                        return parseStartTag();
                    }
                    char cMore3 = more();
                    if (cMore3 == 'D') {
                        if (this.seenDocdecl) {
                            throw new XmlPullParserException("only one docdecl allowed in XML document", this, null);
                        }
                        this.seenDocdecl = true;
                        parseDocdecl();
                        if (this.tokenize) {
                            this.eventType = 10;
                            return 10;
                        }
                    } else if (cMore3 == '-') {
                        parseComment();
                        if (this.tokenize) {
                            this.eventType = 9;
                            return 9;
                        }
                    } else {
                        StringBuffer stringBuffer3 = new StringBuffer();
                        stringBuffer3.append("unexpected markup <!");
                        stringBuffer3.append(printable(cMore3));
                        throw new XmlPullParserException(stringBuffer3.toString(), this, null);
                    }
                }
            } else {
                if (!isS(cMore)) {
                    StringBuffer stringBuffer4 = new StringBuffer();
                    stringBuffer4.append("only whitespace content allowed before start tag and not ");
                    stringBuffer4.append(printable(cMore));
                    throw new XmlPullParserException(stringBuffer4.toString(), this, null);
                }
                if (!z) {
                    z2 = true;
                } else if (cMore == '\r') {
                    if (!this.usePC) {
                        int i = this.pos - 1;
                        this.posEnd = i;
                        if (i > this.posStart) {
                            joinPC();
                        } else {
                            this.usePC = true;
                            this.pcEnd = 0;
                            this.pcStart = 0;
                        }
                    }
                    int i2 = this.pcEnd;
                    if (i2 >= this.pc.length) {
                        ensurePC(i2);
                    }
                    char[] cArr = this.pc;
                    int i3 = this.pcEnd;
                    this.pcEnd = i3 + 1;
                    cArr[i3] = '\n';
                    z2 = true;
                    z3 = true;
                } else {
                    if (cMore == '\n') {
                        if (!z3 && this.usePC) {
                            int i4 = this.pcEnd;
                            if (i4 >= this.pc.length) {
                                ensurePC(i4);
                            }
                            char[] cArr2 = this.pc;
                            int i5 = this.pcEnd;
                            this.pcEnd = i5 + 1;
                            cArr2[i5] = '\n';
                        }
                    } else if (this.usePC) {
                        int i6 = this.pcEnd;
                        if (i6 >= this.pc.length) {
                            ensurePC(i6);
                        }
                        char[] cArr3 = this.pc;
                        int i7 = this.pcEnd;
                        this.pcEnd = i7 + 1;
                        cArr3[i7] = cMore;
                    }
                    z2 = true;
                    z3 = false;
                }
            }
            cMore = more();
        }
    }

    protected int parseEpilog() throws XmlPullParserException, IOException {
        char cMore;
        if (this.eventType == 1) {
            throw new XmlPullParserException("already reached end of XML input", this, null);
        }
        if (this.reachedEnd) {
            this.eventType = 1;
            return 1;
        }
        boolean z = false;
        boolean z2 = this.tokenize && !this.roundtripSupported;
        try {
            if (this.seenMarkup) {
                cMore = this.buf[this.pos - 1];
            } else {
                cMore = more();
            }
            this.seenMarkup = false;
            this.posStart = this.pos - 1;
            if (!this.reachedEnd) {
                boolean z3 = false;
                boolean z4 = false;
                do {
                    if (cMore == '<') {
                        if (z3) {
                            try {
                                if (this.tokenize) {
                                    this.posEnd = this.pos - 1;
                                    this.seenMarkup = true;
                                    this.eventType = 7;
                                    return 7;
                                }
                            } catch (EOFException unused) {
                                z = z3;
                                this.reachedEnd = true;
                            }
                        }
                        char cMore2 = more();
                        if (this.reachedEnd) {
                            break;
                        }
                        if (cMore2 == '?') {
                            parsePI();
                            if (this.tokenize) {
                                this.eventType = 8;
                                return 8;
                            }
                        } else {
                            if (cMore2 != '!') {
                                if (cMore2 == '/') {
                                    StringBuffer stringBuffer = new StringBuffer();
                                    stringBuffer.append("end tag not allowed in epilog but got ");
                                    stringBuffer.append(printable(cMore2));
                                    throw new XmlPullParserException(stringBuffer.toString(), this, null);
                                }
                                if (isNameStartChar(cMore2)) {
                                    StringBuffer stringBuffer2 = new StringBuffer();
                                    stringBuffer2.append("start tag not allowed in epilog but got ");
                                    stringBuffer2.append(printable(cMore2));
                                    throw new XmlPullParserException(stringBuffer2.toString(), this, null);
                                }
                                StringBuffer stringBuffer3 = new StringBuffer();
                                stringBuffer3.append("in epilog expected ignorable content and not ");
                                stringBuffer3.append(printable(cMore2));
                                throw new XmlPullParserException(stringBuffer3.toString(), this, null);
                            }
                            char cMore3 = more();
                            if (this.reachedEnd) {
                                break;
                            }
                            if (cMore3 == 'D') {
                                parseDocdecl();
                                if (this.tokenize) {
                                    this.eventType = 10;
                                    return 10;
                                }
                            } else if (cMore3 == '-') {
                                parseComment();
                                if (this.tokenize) {
                                    this.eventType = 9;
                                    return 9;
                                }
                            } else {
                                StringBuffer stringBuffer4 = new StringBuffer();
                                stringBuffer4.append("unexpected markup <!");
                                stringBuffer4.append(printable(cMore3));
                                throw new XmlPullParserException(stringBuffer4.toString(), this, null);
                            }
                        }
                        cMore = more();
                    } else {
                        if (!isS(cMore)) {
                            StringBuffer stringBuffer5 = new StringBuffer();
                            stringBuffer5.append("in epilog non whitespace content is not allowed but got ");
                            stringBuffer5.append(printable(cMore));
                            throw new XmlPullParserException(stringBuffer5.toString(), this, null);
                        }
                        if (!z2) {
                            z3 = true;
                        } else if (cMore == '\r') {
                            try {
                                if (!this.usePC) {
                                    int i = this.pos - 1;
                                    this.posEnd = i;
                                    if (i > this.posStart) {
                                        joinPC();
                                    } else {
                                        this.usePC = true;
                                        this.pcEnd = 0;
                                        this.pcStart = 0;
                                    }
                                }
                                int i2 = this.pcEnd;
                                if (i2 >= this.pc.length) {
                                    ensurePC(i2);
                                }
                                char[] cArr = this.pc;
                                int i3 = this.pcEnd;
                                this.pcEnd = i3 + 1;
                                cArr[i3] = '\n';
                                z3 = true;
                                z4 = true;
                            } catch (EOFException unused2) {
                                z = true;
                                this.reachedEnd = true;
                            }
                        } else {
                            if (cMore == '\n') {
                                if (!z4 && this.usePC) {
                                    int i4 = this.pcEnd;
                                    if (i4 >= this.pc.length) {
                                        ensurePC(i4);
                                    }
                                    char[] cArr2 = this.pc;
                                    int i5 = this.pcEnd;
                                    this.pcEnd = i5 + 1;
                                    cArr2[i5] = '\n';
                                }
                            } else if (this.usePC) {
                                int i6 = this.pcEnd;
                                if (i6 >= this.pc.length) {
                                    ensurePC(i6);
                                }
                                char[] cArr3 = this.pc;
                                int i7 = this.pcEnd;
                                this.pcEnd = i7 + 1;
                                cArr3[i7] = cMore;
                            }
                            z3 = true;
                            z4 = false;
                        }
                        cMore = more();
                    }
                } while (!this.reachedEnd);
                z = z3;
            }
        } catch (EOFException unused3) {
        }
        if (this.reachedEnd) {
            if (this.tokenize && z) {
                this.posEnd = this.pos;
                this.eventType = 7;
                return 7;
            }
            this.eventType = 1;
            return 1;
        }
        throw new XmlPullParserException("internal error in parseEpilog");
    }

    public int parseEndTag() throws XmlPullParserException, IOException {
        char cMore;
        char cMore2 = more();
        if (!isNameStartChar(cMore2)) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("expected name start and not ");
            stringBuffer.append(printable(cMore2));
            throw new XmlPullParserException(stringBuffer.toString(), this, null);
        }
        int i = this.pos;
        this.posStart = i - 3;
        int i2 = this.bufAbsoluteStart + (i - 1);
        do {
            cMore = more();
        } while (isNameChar(cMore));
        int i3 = i2 - this.bufAbsoluteStart;
        int i4 = (this.pos - 1) - i3;
        char[][] cArr = this.elRawName;
        int i5 = this.depth;
        char[] cArr2 = cArr[i5];
        int i6 = this.elRawNameEnd[i5];
        if (i6 != i4) {
            String str = new String(cArr2, 0, i6);
            String str2 = new String(this.buf, i3, i4);
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("end tag name </");
            stringBuffer2.append(str2);
            stringBuffer2.append("> must match start tag name <");
            stringBuffer2.append(str);
            stringBuffer2.append(">");
            stringBuffer2.append(" from line ");
            stringBuffer2.append(this.elRawNameLine[this.depth]);
            throw new XmlPullParserException(stringBuffer2.toString(), this, null);
        }
        int i7 = 0;
        while (i7 < i4) {
            int i8 = i3 + 1;
            if (this.buf[i3] != cArr2[i7]) {
                String str3 = new String(cArr2, 0, i4);
                String str4 = new String(this.buf, (i8 - i7) - 1, i4);
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("end tag name </");
                stringBuffer3.append(str4);
                stringBuffer3.append("> must be the same as start tag <");
                stringBuffer3.append(str3);
                stringBuffer3.append(">");
                stringBuffer3.append(" from line ");
                stringBuffer3.append(this.elRawNameLine[this.depth]);
                throw new XmlPullParserException(stringBuffer3.toString(), this, null);
            }
            i7++;
            i3 = i8;
        }
        while (isS(cMore)) {
            cMore = more();
        }
        if (cMore != '>') {
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append("expected > to finish end tag not ");
            stringBuffer4.append(printable(cMore));
            stringBuffer4.append(" from line ");
            stringBuffer4.append(this.elRawNameLine[this.depth]);
            throw new XmlPullParserException(stringBuffer4.toString(), this, null);
        }
        this.posEnd = this.pos;
        this.pastEndTag = true;
        this.eventType = 3;
        return 3;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0241  */
    /* JADX WARN: Code duplicated, block: B:105:0x025c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0265  */
    /* JADX WARN: Code duplicated, block: B:109:0x026b  */
    /* JADX WARN: Code duplicated, block: B:127:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x0274 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x00da A[EDGE_INSN: B:130:0x00da->B:36:0x00da BREAK  A[LOOP:1: B:24:0x00ba->B:132:0x00ba], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0121 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0176 A[EDGE_INSN: B:140:0x0176->B:72:0x0176 BREAK  A[LOOP:3: B:56:0x013f->B:81:0x01d7, LOOP_LABEL: LOOP:3: B:56:0x013f->B:81:0x01d7], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x0176 A[EDGE_INSN: B:141:0x0176->B:72:0x0176 BREAK  A[LOOP:3: B:56:0x013f->B:81:0x01d7, LOOP_LABEL: LOOP:3: B:56:0x013f->B:81:0x01d7], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x0232 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x020b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x020b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x022c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x022c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x022c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:47:0x0110  */
    /* JADX WARN: Code duplicated, block: B:49:0x0116  */
    /* JADX WARN: Code duplicated, block: B:51:0x011c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0138  */
    /* JADX WARN: Code duplicated, block: B:58:0x0143  */
    /* JADX WARN: Code duplicated, block: B:60:0x0146  */
    /* JADX WARN: Code duplicated, block: B:62:0x014e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0152  */
    /* JADX WARN: Code duplicated, block: B:68:0x0162  */
    /* JADX WARN: Code duplicated, block: B:70:0x016a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0182  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:82:0x01db A[LOOP:5: B:82:0x01db->B:100:0x022f, LOOP_START, PHI: r1
  0x01db: PHI (r1v1 int) = (r1v0 int), (r1v2 int) binds: [B:37:0x00e0, B:100:0x022f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:84:0x01df  */
    /* JADX WARN: Code duplicated, block: B:86:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:94:0x01fe  */
    public int parseStartTag() throws XmlPullParserException, IOException {
        String strNewString;
        int i;
        int[] iArr;
        Object[] objArr;
        Object[] objArr2;
        String namespace;
        int i2;
        int i3;
        String[] strArr;
        int[] iArr2;
        Object[] objArr3;
        String string;
        String string2;
        Object[] objArr4;
        String str;
        String namespace2;
        char cMore;
        int i4 = 1;
        this.depth++;
        int i5 = this.pos;
        this.posStart = i5 - 2;
        this.emptyElementTag = false;
        this.attributeCount = 0;
        int i6 = (i5 - 1) + this.bufAbsoluteStart;
        if (this.buf[i5 - 1] == ':' && this.processNamespaces) {
            throw new XmlPullParserException("when namespaces processing enabled colon can not be at element name start", this, null);
        }
        int i7 = -1;
        while (true) {
            char cMore2 = more();
            if (isNameChar(cMore2)) {
                if (cMore2 == ':' && this.processNamespaces) {
                    if (i7 != -1) {
                        throw new XmlPullParserException("only one colon is allowed in name of element when namespaces are enabled", this, null);
                    }
                    i7 = (this.pos - 1) + this.bufAbsoluteStart;
                }
            } else {
                ensureElementsCapacity();
                int i8 = this.pos - 1;
                int i9 = this.bufAbsoluteStart;
                int i10 = i8 - (i6 - i9);
                char[][] cArr = this.elRawName;
                int i11 = this.depth;
                char[] cArr2 = cArr[i11];
                if (cArr2 == null || cArr2.length < i10) {
                    cArr[i11] = new char[i10 * 2];
                }
                System.arraycopy(this.buf, i6 - i9, cArr[i11], 0, i10);
                int[] iArr3 = this.elRawNameEnd;
                int i12 = this.depth;
                iArr3[i12] = i10;
                this.elRawNameLine[i12] = this.lineNumber;
                if (!this.processNamespaces) {
                    this.elName[i12] = newString(this.buf, i6 - this.bufAbsoluteStart, i10);
                } else {
                    if (i7 != -1) {
                        String[] strArr2 = this.elPrefix;
                        strNewString = newString(this.buf, i6 - this.bufAbsoluteStart, i7 - i6);
                        strArr2[i12] = strNewString;
                        String[] strArr3 = this.elName;
                        int i13 = this.depth;
                        char[] cArr3 = this.buf;
                        int i14 = this.bufAbsoluteStart;
                        strArr3[i13] = newString(cArr3, (i7 + 1) - i14, (this.pos - 2) - (i7 - i14));
                    } else {
                        this.elPrefix[i12] = null;
                        this.elName[i12] = newString(this.buf, i6 - this.bufAbsoluteStart, i10);
                    }
                    while (true) {
                        if (isS(cMore2)) {
                            if (cMore2 != '>') {
                                break;
                            }
                            if (cMore2 == '/') {
                                if (!this.emptyElementTag) {
                                    throw new XmlPullParserException("repeated / in tag declaration", this, null);
                                }
                                this.emptyElementTag = true;
                                cMore = more();
                                if (cMore != '>') {
                                    break;
                                }
                                StringBuffer stringBuffer = new StringBuffer();
                                stringBuffer.append("expected > to end empty tag not ");
                                stringBuffer.append(printable(cMore));
                                throw new XmlPullParserException(stringBuffer.toString(), this, null);
                            }
                            if (isNameStartChar(cMore2)) {
                                parseAttribute();
                                cMore2 = more();
                            } else {
                                StringBuffer stringBuffer2 = new StringBuffer();
                                stringBuffer2.append("start tag unexpected character ");
                                stringBuffer2.append(printable(cMore2));
                                throw new XmlPullParserException(stringBuffer2.toString(), this, null);
                            }
                        } else {
                            cMore2 = more();
                        }
                    }
                    if (this.processNamespaces) {
                        namespace = getNamespace(strNewString);
                        if (namespace == null) {
                            if (strNewString == null) {
                                namespace = "";
                            } else {
                                StringBuffer stringBuffer3 = new StringBuffer();
                                stringBuffer3.append("could not determine namespace bound to element prefix ");
                                stringBuffer3.append(strNewString);
                                throw new XmlPullParserException(stringBuffer3.toString(), this, null);
                            }
                        }
                        this.elUri[this.depth] = namespace;
                        for (i2 = 0; i2 < this.attributeCount; i2++) {
                            str = this.attributePrefix[i2];
                            if (str != null) {
                                this.attributeUri[i2] = "";
                            } else {
                                namespace2 = getNamespace(str);
                                if (namespace2 != null) {
                                    StringBuffer stringBuffer4 = new StringBuffer();
                                    stringBuffer4.append("could not determine namespace bound to attribute prefix ");
                                    stringBuffer4.append(str);
                                    throw new XmlPullParserException(stringBuffer4.toString(), this, null);
                                }
                                this.attributeUri[i2] = namespace2;
                            }
                        }
                        loop3: while (true) {
                            if (i4 < this.attributeCount) {
                                i3 = 0;
                                while (i3 < i4) {
                                    strArr = this.attributeUri;
                                    if (strArr[i3] != strArr[i4]) {
                                        if (this.allStringsInterned) {
                                            objArr4 = this.attributeName;
                                            if (!objArr4[i3].equals(objArr4[i4])) {
                                                break loop3;
                                            }
                                        }
                                        if (this.allStringsInterned) {
                                            continue;
                                        } else {
                                            iArr2 = this.attributeNameHash;
                                            if (iArr2[i3] == iArr2[i4]) {
                                                objArr3 = this.attributeName;
                                                if (objArr3[i3].equals(objArr3[i4])) {
                                                    break loop3;
                                                }
                                            } else {
                                                continue;
                                            }
                                        }
                                    }
                                    i3++;
                                }
                                i4++;
                            }
                        }
                        string = this.attributeName[i3];
                        if (this.attributeUri[i3] != null) {
                            StringBuffer stringBuffer5 = new StringBuffer();
                            stringBuffer5.append(this.attributeUri[i3]);
                            stringBuffer5.append(":");
                            stringBuffer5.append(string);
                            string = stringBuffer5.toString();
                        }
                        string2 = this.attributeName[i4];
                        if (this.attributeUri[i4] != null) {
                            StringBuffer stringBuffer6 = new StringBuffer();
                            stringBuffer6.append(this.attributeUri[i4]);
                            stringBuffer6.append(":");
                            stringBuffer6.append(string2);
                            string2 = stringBuffer6.toString();
                        }
                        StringBuffer stringBuffer7 = new StringBuffer();
                        stringBuffer7.append("duplicated attributes ");
                        stringBuffer7.append(string);
                        stringBuffer7.append(" and ");
                        stringBuffer7.append(string2);
                        throw new XmlPullParserException(stringBuffer7.toString(), this, null);
                    }
                    while (i4 < this.attributeCount) {
                        for (i = 0; i < i4; i++) {
                            if (this.allStringsInterned) {
                                objArr2 = this.attributeName;
                                if (!objArr2[i].equals(objArr2[i4])) {
                                    if (!this.allStringsInterned) {
                                        iArr = this.attributeNameHash;
                                        if (iArr[i] == iArr[i4]) {
                                            objArr = this.attributeName;
                                            if (!objArr[i].equals(objArr[i4])) {
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                            } else {
                                if (!this.allStringsInterned) {
                                    iArr = this.attributeNameHash;
                                    if (iArr[i] == iArr[i4]) {
                                        objArr = this.attributeName;
                                        if (!objArr[i].equals(objArr[i4])) {
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                            String[] strArr4 = this.attributeName;
                            String str2 = strArr4[i];
                            String str3 = strArr4[i4];
                            StringBuffer stringBuffer8 = new StringBuffer();
                            stringBuffer8.append("duplicated attributes ");
                            stringBuffer8.append(str2);
                            stringBuffer8.append(" and ");
                            stringBuffer8.append(str3);
                            throw new XmlPullParserException(stringBuffer8.toString(), this, null);
                        }
                        i4++;
                    }
                    this.elNamespaceCount[this.depth] = this.namespaceEnd;
                    this.posEnd = this.pos;
                    this.eventType = 2;
                    return 2;
                }
                strNewString = null;
                while (true) {
                    if (isS(cMore2)) {
                        if (cMore2 != '>') {
                            break;
                            break;
                        }
                        if (cMore2 == '/') {
                            if (!this.emptyElementTag) {
                                throw new XmlPullParserException("repeated / in tag declaration", this, null);
                            }
                            this.emptyElementTag = true;
                            cMore = more();
                            if (cMore != '>') {
                                break;
                            }
                            StringBuffer stringBuffer9 = new StringBuffer();
                            stringBuffer9.append("expected > to end empty tag not ");
                            stringBuffer9.append(printable(cMore));
                            throw new XmlPullParserException(stringBuffer9.toString(), this, null);
                        }
                        if (isNameStartChar(cMore2)) {
                            parseAttribute();
                            cMore2 = more();
                        } else {
                            StringBuffer stringBuffer10 = new StringBuffer();
                            stringBuffer10.append("start tag unexpected character ");
                            stringBuffer10.append(printable(cMore2));
                            throw new XmlPullParserException(stringBuffer10.toString(), this, null);
                        }
                    } else {
                        cMore2 = more();
                    }
                }
                if (this.processNamespaces) {
                    namespace = getNamespace(strNewString);
                    if (namespace == null) {
                        if (strNewString == null) {
                            namespace = "";
                        } else {
                            StringBuffer stringBuffer11 = new StringBuffer();
                            stringBuffer11.append("could not determine namespace bound to element prefix ");
                            stringBuffer11.append(strNewString);
                            throw new XmlPullParserException(stringBuffer11.toString(), this, null);
                        }
                    }
                    this.elUri[this.depth] = namespace;
                    while (i2 < this.attributeCount) {
                        str = this.attributePrefix[i2];
                        if (str != null) {
                            this.attributeUri[i2] = "";
                        } else {
                            namespace2 = getNamespace(str);
                            if (namespace2 != null) {
                                StringBuffer stringBuffer12 = new StringBuffer();
                                stringBuffer12.append("could not determine namespace bound to attribute prefix ");
                                stringBuffer12.append(str);
                                throw new XmlPullParserException(stringBuffer12.toString(), this, null);
                            }
                            this.attributeUri[i2] = namespace2;
                        }
                    }
                    loop3: while (true) {
                        if (i4 < this.attributeCount) {
                            i3 = 0;
                            while (i3 < i4) {
                                strArr = this.attributeUri;
                                if (strArr[i3] != strArr[i4]) {
                                    if (this.allStringsInterned) {
                                        objArr4 = this.attributeName;
                                        if (!objArr4[i3].equals(objArr4[i4])) {
                                            break loop3;
                                            break loop3;
                                        }
                                    }
                                    if (this.allStringsInterned) {
                                        iArr2 = this.attributeNameHash;
                                        if (iArr2[i3] == iArr2[i4]) {
                                            objArr3 = this.attributeName;
                                            if (objArr3[i3].equals(objArr3[i4])) {
                                                break loop3;
                                                break loop3;
                                            }
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                                i3++;
                            }
                            i4++;
                        }
                    }
                    string = this.attributeName[i3];
                    if (this.attributeUri[i3] != null) {
                        StringBuffer stringBuffer13 = new StringBuffer();
                        stringBuffer13.append(this.attributeUri[i3]);
                        stringBuffer13.append(":");
                        stringBuffer13.append(string);
                        string = stringBuffer13.toString();
                    }
                    string2 = this.attributeName[i4];
                    if (this.attributeUri[i4] != null) {
                        StringBuffer stringBuffer14 = new StringBuffer();
                        stringBuffer14.append(this.attributeUri[i4]);
                        stringBuffer14.append(":");
                        stringBuffer14.append(string2);
                        string2 = stringBuffer14.toString();
                    }
                    StringBuffer stringBuffer15 = new StringBuffer();
                    stringBuffer15.append("duplicated attributes ");
                    stringBuffer15.append(string);
                    stringBuffer15.append(" and ");
                    stringBuffer15.append(string2);
                    throw new XmlPullParserException(stringBuffer15.toString(), this, null);
                }
                while (i4 < this.attributeCount) {
                    while (i < i4) {
                        if (this.allStringsInterned) {
                            objArr2 = this.attributeName;
                            if (!objArr2[i].equals(objArr2[i4])) {
                                if (!this.allStringsInterned) {
                                    iArr = this.attributeNameHash;
                                    if (iArr[i] == iArr[i4]) {
                                        objArr = this.attributeName;
                                        if (!objArr[i].equals(objArr[i4])) {
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        } else {
                            if (!this.allStringsInterned) {
                                iArr = this.attributeNameHash;
                                if (iArr[i] == iArr[i4]) {
                                    objArr = this.attributeName;
                                    if (!objArr[i].equals(objArr[i4])) {
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        String[] strArr5 = this.attributeName;
                        String str4 = strArr5[i];
                        String str5 = strArr5[i4];
                        StringBuffer stringBuffer16 = new StringBuffer();
                        stringBuffer16.append("duplicated attributes ");
                        stringBuffer16.append(str4);
                        stringBuffer16.append(" and ");
                        stringBuffer16.append(str5);
                        throw new XmlPullParserException(stringBuffer16.toString(), this, null);
                    }
                    i4++;
                }
                this.elNamespaceCount[this.depth] = this.namespaceEnd;
                this.posEnd = this.pos;
                this.eventType = 2;
                return 2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    protected char parseAttribute() throws XmlPullParserException, IOException {
        String strNewString;
        String strNewStringIntern;
        String string;
        int i = this.posStart;
        int i2 = this.bufAbsoluteStart;
        int i3 = i + i2;
        int i4 = this.pos;
        int i5 = (i4 - 1) + i2;
        char c = this.buf[i4 - 1];
        if (c == ':' && this.processNamespaces) {
            throw new XmlPullParserException("when namespaces processing enabled colon can not be at attribute name start", this, null);
        }
        boolean z = this.processNamespaces && c == 'x';
        char cMore = more();
        int iHashCode = -1;
        int i6 = 0;
        int i7 = -1;
        while (isNameChar(cMore)) {
            if (this.processNamespaces) {
                if (z && i6 < 5) {
                    i6++;
                    if (i6 == 1) {
                        if (cMore != 'm') {
                            z = false;
                        }
                    } else if (i6 == 2) {
                        if (cMore != 'l') {
                            z = false;
                        }
                    } else if (i6 == 3) {
                        if (cMore != 'n') {
                            z = false;
                        }
                    } else if (i6 == 4) {
                        if (cMore != 's') {
                            z = false;
                        }
                    } else if (i6 == 5 && cMore != ':') {
                        throw new XmlPullParserException("after xmlns in attribute name must be colonwhen namespaces are enabled", this, null);
                    }
                }
                if (cMore != ':') {
                    continue;
                } else {
                    if (i7 != -1) {
                        throw new XmlPullParserException("only one colon is allowed in attribute name when namespaces are enabled", this, null);
                    }
                    i7 = this.bufAbsoluteStart + (this.pos - 1);
                }
            }
            cMore = more();
        }
        ensureAttributesCapacity(this.attributeCount);
        if (this.processNamespaces) {
            if (i6 < 4) {
                z = false;
            }
            if (!z) {
                if (i7 != -1) {
                    this.attributePrefix[this.attributeCount] = newString(this.buf, i5 - this.bufAbsoluteStart, i7 - i5);
                    int i8 = this.pos - 2;
                    int i9 = this.bufAbsoluteStart;
                    String[] strArr = this.attributeName;
                    int i10 = this.attributeCount;
                    strNewString = newString(this.buf, (i7 - i9) + 1, i8 - (i7 - i9));
                    strArr[i10] = strNewString;
                } else {
                    String[] strArr2 = this.attributePrefix;
                    int i11 = this.attributeCount;
                    strArr2[i11] = null;
                    String[] strArr3 = this.attributeName;
                    char[] cArr = this.buf;
                    int i12 = this.bufAbsoluteStart;
                    strNewString = newString(cArr, i5 - i12, (this.pos - 1) - (i5 - i12));
                    strArr3[i11] = strNewString;
                }
                if (!this.allStringsInterned) {
                    this.attributeNameHash[this.attributeCount] = strNewString.hashCode();
                }
            } else if (i7 != -1) {
                int i13 = this.pos - 2;
                int i14 = this.bufAbsoluteStart;
                int i15 = i13 - (i7 - i14);
                if (i15 == 0) {
                    throw new XmlPullParserException("namespace prefix is required after xmlns:  when namespaces are enabled", this, null);
                }
                strNewString = newString(this.buf, (i7 - i14) + 1, i15);
            } else {
                strNewString = null;
            }
        } else {
            String[] strArr4 = this.attributeName;
            int i16 = this.attributeCount;
            char[] cArr2 = this.buf;
            int i17 = this.bufAbsoluteStart;
            strNewString = newString(cArr2, i5 - i17, (this.pos - 1) - (i5 - i17));
            strArr4[i16] = strNewString;
            if (!this.allStringsInterned) {
                this.attributeNameHash[this.attributeCount] = strNewString.hashCode();
            }
        }
        while (isS(cMore)) {
            cMore = more();
        }
        if (cMore != '=') {
            throw new XmlPullParserException("expected = after attribute name", this, null);
        }
        char cMore2 = more();
        while (isS(cMore2)) {
            cMore2 = more();
        }
        if (cMore2 != '\"' && cMore2 != '\'') {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("attribute value must start with quotation or apostrophe not ");
            stringBuffer.append(printable(cMore2));
            throw new XmlPullParserException(stringBuffer.toString(), this, null);
        }
        this.usePC = false;
        this.pcStart = this.pcEnd;
        this.posStart = this.pos;
        boolean z2 = false;
        while (true) {
            char cMore3 = more();
            if (cMore3 == cMore2) {
                if (this.processNamespaces && z) {
                    if (!this.usePC) {
                        char[] cArr3 = this.buf;
                        int i18 = this.posStart;
                        strNewStringIntern = newStringIntern(cArr3, i18, (this.pos - 1) - i18);
                    } else {
                        char[] cArr4 = this.pc;
                        int i19 = this.pcStart;
                        strNewStringIntern = newStringIntern(cArr4, i19, this.pcEnd - i19);
                    }
                    ensureNamespacesCapacity(this.namespaceEnd);
                    if (i7 != iHashCode) {
                        if (strNewStringIntern.length() == 0) {
                            throw new XmlPullParserException("non-default namespace can not be declared to be empty string", this, null);
                        }
                        String[] strArr5 = this.namespacePrefix;
                        int i20 = this.namespaceEnd;
                        strArr5[i20] = strNewString;
                        if (!this.allStringsInterned) {
                            int[] iArr = this.namespacePrefixHash;
                            iHashCode = strNewString.hashCode();
                            iArr[i20] = iHashCode;
                        }
                    } else {
                        String[] strArr6 = this.namespacePrefix;
                        int i21 = this.namespaceEnd;
                        strArr6[i21] = null;
                        if (!this.allStringsInterned) {
                            this.namespacePrefixHash[i21] = iHashCode;
                        }
                    }
                    String[] strArr7 = this.namespaceUri;
                    int i22 = this.namespaceEnd;
                    strArr7[i22] = strNewStringIntern;
                    int i23 = this.elNamespaceCount[this.depth - 1];
                    int i24 = i22 - 1;
                    while (true) {
                        if (i24 >= i23) {
                            boolean z3 = this.allStringsInterned;
                            if (((z3 || strNewString == null) && this.namespacePrefix[i24] == strNewString) || (!z3 && strNewString != null && this.namespacePrefixHash[i24] == iHashCode && strNewString.equals(this.namespacePrefix[i24]))) {
                                break;
                            }
                            i24--;
                        } else {
                            this.namespaceEnd++;
                        }
                    }
                    if (strNewString != null) {
                        StringBuffer stringBuffer2 = new StringBuffer();
                        stringBuffer2.append("'");
                        stringBuffer2.append(strNewString);
                        stringBuffer2.append("'");
                        string = stringBuffer2.toString();
                    } else {
                        string = "default";
                    }
                    StringBuffer stringBuffer3 = new StringBuffer();
                    stringBuffer3.append("duplicated namespace declaration for ");
                    stringBuffer3.append(string);
                    stringBuffer3.append(" prefix");
                    throw new XmlPullParserException(stringBuffer3.toString(), this, null);
                }
                if (!this.usePC) {
                    String[] strArr8 = this.attributeValue;
                    int i25 = this.attributeCount;
                    char[] cArr5 = this.buf;
                    int i26 = this.posStart;
                    strArr8[i25] = new String(cArr5, i26, (this.pos - 1) - i26);
                } else {
                    String[] strArr9 = this.attributeValue;
                    int i27 = this.attributeCount;
                    char[] cArr6 = this.pc;
                    int i28 = this.pcStart;
                    strArr9[i27] = new String(cArr6, i28, this.pcEnd - i28);
                }
                this.attributeCount++;
                this.posStart = i3 - this.bufAbsoluteStart;
                return cMore3;
            }
            if (cMore3 == '<') {
                throw new XmlPullParserException("markup not allowed inside attribute value - illegal < ", this, null);
            }
            if (cMore3 == '&') {
                int i29 = this.pos - 1;
                this.posEnd = i29;
                if (!this.usePC) {
                    if (i29 > this.posStart) {
                        joinPC();
                    } else {
                        this.usePC = true;
                        this.pcEnd = 0;
                        this.pcStart = 0;
                    }
                }
                char[] entityRef = parseEntityRef();
                if (entityRef == null) {
                    if (this.entityRefName == null) {
                        char[] cArr7 = this.buf;
                        int i30 = this.posStart;
                        this.entityRefName = newString(cArr7, i30, this.posEnd - i30);
                    }
                    StringBuffer stringBuffer4 = new StringBuffer();
                    stringBuffer4.append("could not resolve entity named '");
                    stringBuffer4.append(printable(this.entityRefName));
                    stringBuffer4.append("'");
                    throw new XmlPullParserException(stringBuffer4.toString(), this, null);
                }
                for (char c2 : entityRef) {
                    int i31 = this.pcEnd;
                    if (i31 >= this.pc.length) {
                        ensurePC(i31);
                    }
                    char[] cArr8 = this.pc;
                    int i32 = this.pcEnd;
                    this.pcEnd = i32 + 1;
                    cArr8[i32] = c2;
                }
            } else if (cMore3 == '\t' || cMore3 == '\n' || cMore3 == '\r') {
                if (!this.usePC) {
                    int i33 = this.pos - 1;
                    this.posEnd = i33;
                    if (i33 > this.posStart) {
                        joinPC();
                    } else {
                        this.usePC = true;
                        this.pcStart = 0;
                        this.pcEnd = 0;
                    }
                }
                int i34 = this.pcEnd;
                if (i34 >= this.pc.length) {
                    ensurePC(i34);
                }
                if (cMore3 != '\n' || !z2) {
                    char[] cArr9 = this.pc;
                    int i35 = this.pcEnd;
                    this.pcEnd = i35 + 1;
                    cArr9[i35] = SafeJsonPrimitive.NULL_CHAR;
                }
            } else if (this.usePC) {
                int i36 = this.pcEnd;
                if (i36 >= this.pc.length) {
                    ensurePC(i36);
                }
                char[] cArr10 = this.pc;
                int i37 = this.pcEnd;
                this.pcEnd = i37 + 1;
                cArr10[i37] = cMore3;
            }
            z2 = cMore3 == '\r';
            iHashCode = -1;
        }
    }

    protected char[] parseEntityRef() throws XmlPullParserException, IOException {
        char cMore;
        char c;
        char cMore2;
        int i;
        int i2;
        this.entityRefName = null;
        this.posStart = this.pos;
        char cMore3 = more();
        if (cMore3 == '#') {
            char cMore4 = more();
            if (cMore4 == 'x') {
                c = 0;
                while (true) {
                    cMore2 = more();
                    if (cMore2 >= '0' && cMore2 <= '9') {
                        i = c * 16;
                        i2 = cMore2 - '0';
                    } else if (cMore2 >= 'a' && cMore2 <= 'f') {
                        i = c * 16;
                        i2 = cMore2 - 'W';
                    } else {
                        if (cMore2 < 'A' || cMore2 > 'F') {
                            break;
                        }
                        i = c * 16;
                        i2 = cMore2 - '7';
                    }
                    c = (char) (i + i2);
                }
                if (cMore2 != ';') {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("character reference (with hex value) may not contain ");
                    stringBuffer.append(printable(cMore2));
                    throw new XmlPullParserException(stringBuffer.toString(), this, null);
                }
            } else {
                char c2 = 0;
                while (cMore4 >= '0' && cMore4 <= '9') {
                    c2 = (char) ((c2 * '\n') + (cMore4 - '0'));
                    cMore4 = more();
                }
                if (cMore4 != ';') {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("character reference (with decimal value) may not contain ");
                    stringBuffer2.append(printable(cMore4));
                    throw new XmlPullParserException(stringBuffer2.toString(), this, null);
                }
                c = c2;
            }
            this.posEnd = this.pos - 1;
            char[] cArr = this.charRefOneCharBuf;
            cArr[0] = c;
            if (this.tokenize) {
                this.text = newString(cArr, 0, 1);
            }
            return this.charRefOneCharBuf;
        }
        if (!isNameStartChar(cMore3)) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("entity reference names can not start with character '");
            stringBuffer3.append(printable(cMore3));
            stringBuffer3.append("'");
            throw new XmlPullParserException(stringBuffer3.toString(), this, null);
        }
        do {
            cMore = more();
            if (cMore == ';') {
                int i3 = this.pos - 1;
                this.posEnd = i3;
                int i4 = this.posStart;
                int i5 = i3 - i4;
                if (i5 == 2) {
                    char[] cArr2 = this.buf;
                    if (cArr2[i4] == 'l' && cArr2[i4 + 1] == 't') {
                        if (this.tokenize) {
                            this.text = "<";
                        }
                        char[] cArr3 = this.charRefOneCharBuf;
                        cArr3[0] = Typography.less;
                        return cArr3;
                    }
                }
                if (i5 == 3) {
                    char[] cArr4 = this.buf;
                    if (cArr4[i4] == 'a' && cArr4[i4 + 1] == 'm' && cArr4[i4 + 2] == 'p') {
                        if (this.tokenize) {
                            this.text = "&";
                        }
                        char[] cArr5 = this.charRefOneCharBuf;
                        cArr5[0] = Typography.amp;
                        return cArr5;
                    }
                }
                if (i5 == 2) {
                    char[] cArr6 = this.buf;
                    if (cArr6[i4] == 'g' && cArr6[i4 + 1] == 't') {
                        if (this.tokenize) {
                            this.text = ">";
                        }
                        char[] cArr7 = this.charRefOneCharBuf;
                        cArr7[0] = Typography.greater;
                        return cArr7;
                    }
                }
                if (i5 == 4) {
                    char[] cArr8 = this.buf;
                    if (cArr8[i4] == 'a' && cArr8[i4 + 1] == 'p' && cArr8[i4 + 2] == 'o' && cArr8[i4 + 3] == 's') {
                        if (this.tokenize) {
                            this.text = "'";
                        }
                        char[] cArr9 = this.charRefOneCharBuf;
                        cArr9[0] = '\'';
                        return cArr9;
                    }
                }
                if (i5 == 4) {
                    char[] cArr10 = this.buf;
                    if (cArr10[i4] == 'q' && cArr10[i4 + 1] == 'u' && cArr10[i4 + 2] == 'o' && cArr10[i4 + 3] == 't') {
                        if (this.tokenize) {
                            this.text = "\"";
                        }
                        char[] cArr11 = this.charRefOneCharBuf;
                        cArr11[0] = '\"';
                        return cArr11;
                    }
                }
                char[] cArrLookuEntityReplacement = lookuEntityReplacement(i5);
                if (cArrLookuEntityReplacement != null) {
                    return cArrLookuEntityReplacement;
                }
                if (this.tokenize) {
                    this.text = null;
                }
                return null;
            }
        } while (isNameChar(cMore));
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append("entity reference name can not contain character ");
        stringBuffer4.append(printable(cMore));
        stringBuffer4.append("'");
        throw new XmlPullParserException(stringBuffer4.toString(), this, null);
    }

    protected char[] lookuEntityReplacement(int i) throws XmlPullParserException, IOException {
        if (!this.allStringsInterned) {
            char[] cArr = this.buf;
            int i2 = this.posStart;
            int iFastHash = fastHash(cArr, i2, this.posEnd - i2);
            for (int i3 = this.entityEnd - 1; i3 >= 0; i3--) {
                if (iFastHash == this.entityNameHash[i3]) {
                    char[] cArr2 = this.entityNameBuf[i3];
                    if (i == cArr2.length) {
                        int i4 = 0;
                        while (true) {
                            if (i4 < i) {
                                if (this.buf[this.posStart + i4] != cArr2[i4]) {
                                    break;
                                }
                                i4++;
                            } else {
                                if (this.tokenize) {
                                    this.text = this.entityReplacement[i3];
                                }
                                return this.entityReplacementBuf[i3];
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
            return null;
        }
        char[] cArr3 = this.buf;
        int i5 = this.posStart;
        this.entityRefName = newString(cArr3, i5, this.posEnd - i5);
        for (int i6 = this.entityEnd - 1; i6 >= 0; i6--) {
            if (this.entityRefName == this.entityName[i6]) {
                if (this.tokenize) {
                    this.text = this.entityReplacement[i6];
                }
                return this.entityReplacementBuf[i6];
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    protected void parseComment() throws XmlPullParserException, IOException {
        boolean z;
        if (more() != '-') {
            throw new XmlPullParserException("expected <!-- for comment start", this, null);
        }
        boolean z2 = this.tokenize;
        if (z2) {
            this.posStart = this.pos;
        }
        int i = this.lineNumber;
        int i2 = this.columnNumber;
        if (z2) {
            try {
                if (this.roundtripSupported) {
                    z = false;
                } else {
                    z = true;
                }
            } catch (EOFException e) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("comment started on line ");
                stringBuffer.append(i);
                stringBuffer.append(" and column ");
                stringBuffer.append(i2);
                stringBuffer.append(" was not closed");
                throw new XmlPullParserException(stringBuffer.toString(), this, e);
            }
        } else {
            z = false;
        }
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            char cMore = more();
            if (z3 && cMore != '>') {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("in comment after two dashes (--) next character must be > not ");
                stringBuffer2.append(printable(cMore));
                throw new XmlPullParserException(stringBuffer2.toString(), this, null);
            }
            if (cMore == '-') {
                if (z4) {
                    z3 = true;
                    z4 = false;
                } else {
                    z4 = true;
                }
            } else if (cMore != '>') {
                z4 = false;
            } else {
                if (z3) {
                    if (this.tokenize) {
                        this.posEnd = this.pos - 3;
                        if (this.usePC) {
                            this.pcEnd -= 2;
                            return;
                        }
                        return;
                    }
                    return;
                }
                z3 = false;
                z4 = false;
            }
            if (z) {
                if (cMore == '\r') {
                    if (!this.usePC) {
                        int i3 = this.pos - 1;
                        this.posEnd = i3;
                        if (i3 > this.posStart) {
                            joinPC();
                        } else {
                            this.usePC = true;
                            this.pcEnd = 0;
                            this.pcStart = 0;
                        }
                    }
                    int i4 = this.pcEnd;
                    if (i4 >= this.pc.length) {
                        ensurePC(i4);
                    }
                    char[] cArr = this.pc;
                    int i5 = this.pcEnd;
                    this.pcEnd = i5 + 1;
                    cArr[i5] = '\n';
                    z5 = true;
                } else {
                    if (cMore == '\n') {
                        if (!z5 && this.usePC) {
                            int i6 = this.pcEnd;
                            if (i6 >= this.pc.length) {
                                ensurePC(i6);
                            }
                            char[] cArr2 = this.pc;
                            int i7 = this.pcEnd;
                            this.pcEnd = i7 + 1;
                            cArr2[i7] = '\n';
                        }
                    } else if (this.usePC) {
                        int i8 = this.pcEnd;
                        if (i8 >= this.pc.length) {
                            ensurePC(i8);
                        }
                        char[] cArr3 = this.pc;
                        int i9 = this.pcEnd;
                        this.pcEnd = i9 + 1;
                        cArr3[i9] = cMore;
                    }
                    z5 = false;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0072 A[PHI: r10
  0x0072: PHI (r10v2 int) = (r10v1 int), (r10v1 int), (r10v6 int), (r10v6 int) binds: [B:28:0x0052, B:30:0x0058, B:32:0x0063, B:36:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00db A[Catch: EOFException -> 0x00a5, TryCatch #0 {EOFException -> 0x00a5, blocks: (B:11:0x001d, B:67:0x00db, B:69:0x00df, B:71:0x00e9, B:73:0x00f1, B:74:0x00fb, B:76:0x0102, B:77:0x0105, B:95:0x0150, B:81:0x0119, B:83:0x011d, B:85:0x0124, B:86:0x0127, B:88:0x0133, B:90:0x0137, B:92:0x013e, B:93:0x0141, B:29:0x0054, B:31:0x005a, B:33:0x0065, B:39:0x0077, B:43:0x0087, B:52:0x009c, B:53:0x00a4, B:56:0x00a8, B:58:0x00af, B:59:0x00b5, B:61:0x00c7, B:62:0x00d0, B:96:0x0158, B:97:0x0161), top: B:100:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:69:0x00df A[Catch: EOFException -> 0x00a5, TryCatch #0 {EOFException -> 0x00a5, blocks: (B:11:0x001d, B:67:0x00db, B:69:0x00df, B:71:0x00e9, B:73:0x00f1, B:74:0x00fb, B:76:0x0102, B:77:0x0105, B:95:0x0150, B:81:0x0119, B:83:0x011d, B:85:0x0124, B:86:0x0127, B:88:0x0133, B:90:0x0137, B:92:0x013e, B:93:0x0141, B:29:0x0054, B:31:0x005a, B:33:0x0065, B:39:0x0077, B:43:0x0087, B:52:0x009c, B:53:0x00a4, B:56:0x00a8, B:58:0x00af, B:59:0x00b5, B:61:0x00c7, B:62:0x00d0, B:96:0x0158, B:97:0x0161), top: B:100:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:71:0x00e9 A[Catch: EOFException -> 0x00a5, TryCatch #0 {EOFException -> 0x00a5, blocks: (B:11:0x001d, B:67:0x00db, B:69:0x00df, B:71:0x00e9, B:73:0x00f1, B:74:0x00fb, B:76:0x0102, B:77:0x0105, B:95:0x0150, B:81:0x0119, B:83:0x011d, B:85:0x0124, B:86:0x0127, B:88:0x0133, B:90:0x0137, B:92:0x013e, B:93:0x0141, B:29:0x0054, B:31:0x005a, B:33:0x0065, B:39:0x0077, B:43:0x0087, B:52:0x009c, B:53:0x00a4, B:56:0x00a8, B:58:0x00af, B:59:0x00b5, B:61:0x00c7, B:62:0x00d0, B:96:0x0158, B:97:0x0161), top: B:100:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:72:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f1 A[Catch: EOFException -> 0x00a5, TryCatch #0 {EOFException -> 0x00a5, blocks: (B:11:0x001d, B:67:0x00db, B:69:0x00df, B:71:0x00e9, B:73:0x00f1, B:74:0x00fb, B:76:0x0102, B:77:0x0105, B:95:0x0150, B:81:0x0119, B:83:0x011d, B:85:0x0124, B:86:0x0127, B:88:0x0133, B:90:0x0137, B:92:0x013e, B:93:0x0141, B:29:0x0054, B:31:0x005a, B:33:0x0065, B:39:0x0077, B:43:0x0087, B:52:0x009c, B:53:0x00a4, B:56:0x00a8, B:58:0x00af, B:59:0x00b5, B:61:0x00c7, B:62:0x00d0, B:96:0x0158, B:97:0x0161), top: B:100:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0102 A[Catch: EOFException -> 0x00a5, TryCatch #0 {EOFException -> 0x00a5, blocks: (B:11:0x001d, B:67:0x00db, B:69:0x00df, B:71:0x00e9, B:73:0x00f1, B:74:0x00fb, B:76:0x0102, B:77:0x0105, B:95:0x0150, B:81:0x0119, B:83:0x011d, B:85:0x0124, B:86:0x0127, B:88:0x0133, B:90:0x0137, B:92:0x013e, B:93:0x0141, B:29:0x0054, B:31:0x005a, B:33:0x0065, B:39:0x0077, B:43:0x0087, B:52:0x009c, B:53:0x00a4, B:56:0x00a8, B:58:0x00af, B:59:0x00b5, B:61:0x00c7, B:62:0x00d0, B:96:0x0158, B:97:0x0161), top: B:100:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0111  */
    /* JADX WARN: Code duplicated, block: B:80:0x0117  */
    /* JADX WARN: Code duplicated, block: B:85:0x0124 A[Catch: EOFException -> 0x00a5, TryCatch #0 {EOFException -> 0x00a5, blocks: (B:11:0x001d, B:67:0x00db, B:69:0x00df, B:71:0x00e9, B:73:0x00f1, B:74:0x00fb, B:76:0x0102, B:77:0x0105, B:95:0x0150, B:81:0x0119, B:83:0x011d, B:85:0x0124, B:86:0x0127, B:88:0x0133, B:90:0x0137, B:92:0x013e, B:93:0x0141, B:29:0x0054, B:31:0x005a, B:33:0x0065, B:39:0x0077, B:43:0x0087, B:52:0x009c, B:53:0x00a4, B:56:0x00a8, B:58:0x00af, B:59:0x00b5, B:61:0x00c7, B:62:0x00d0, B:96:0x0158, B:97:0x0161), top: B:100:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0133 A[Catch: EOFException -> 0x00a5, TryCatch #0 {EOFException -> 0x00a5, blocks: (B:11:0x001d, B:67:0x00db, B:69:0x00df, B:71:0x00e9, B:73:0x00f1, B:74:0x00fb, B:76:0x0102, B:77:0x0105, B:95:0x0150, B:81:0x0119, B:83:0x011d, B:85:0x0124, B:86:0x0127, B:88:0x0133, B:90:0x0137, B:92:0x013e, B:93:0x0141, B:29:0x0054, B:31:0x005a, B:33:0x0065, B:39:0x0077, B:43:0x0087, B:52:0x009c, B:53:0x00a4, B:56:0x00a8, B:58:0x00af, B:59:0x00b5, B:61:0x00c7, B:62:0x00d0, B:96:0x0158, B:97:0x0161), top: B:100:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0137 A[Catch: EOFException -> 0x00a5, TryCatch #0 {EOFException -> 0x00a5, blocks: (B:11:0x001d, B:67:0x00db, B:69:0x00df, B:71:0x00e9, B:73:0x00f1, B:74:0x00fb, B:76:0x0102, B:77:0x0105, B:95:0x0150, B:81:0x0119, B:83:0x011d, B:85:0x0124, B:86:0x0127, B:88:0x0133, B:90:0x0137, B:92:0x013e, B:93:0x0141, B:29:0x0054, B:31:0x005a, B:33:0x0065, B:39:0x0077, B:43:0x0087, B:52:0x009c, B:53:0x00a4, B:56:0x00a8, B:58:0x00af, B:59:0x00b5, B:61:0x00c7, B:62:0x00d0, B:96:0x0158, B:97:0x0161), top: B:100:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:92:0x013e A[Catch: EOFException -> 0x00a5, TryCatch #0 {EOFException -> 0x00a5, blocks: (B:11:0x001d, B:67:0x00db, B:69:0x00df, B:71:0x00e9, B:73:0x00f1, B:74:0x00fb, B:76:0x0102, B:77:0x0105, B:95:0x0150, B:81:0x0119, B:83:0x011d, B:85:0x0124, B:86:0x0127, B:88:0x0133, B:90:0x0137, B:92:0x013e, B:93:0x0141, B:29:0x0054, B:31:0x005a, B:33:0x0065, B:39:0x0077, B:43:0x0087, B:52:0x009c, B:53:0x00a4, B:56:0x00a8, B:58:0x00af, B:59:0x00b5, B:61:0x00c7, B:62:0x00d0, B:96:0x0158, B:97:0x0161), top: B:100:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:94:0x014c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v6 */
    protected boolean parsePI() throws XmlPullParserException, IOException {
        ?? r17;
        int i;
        ?? r11;
        char[] cArr;
        char c;
        ?? r18;
        ?? r19;
        ?? r12;
        ?? r110;
        ?? r5;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z = this.tokenize;
        if (z) {
            this.posStart = this.pos;
        }
        int i6 = this.lineNumber;
        int i7 = this.columnNumber;
        int i8 = this.pos + this.bufAbsoluteStart;
        ?? r6 = 1;
        boolean z2 = z && !this.roundtripSupported;
        try {
            char cMore = more();
            if (isS(cMore)) {
                throw new XmlPullParserException("processing instruction PITarget must be exactly after <? and not white space character", this, null);
            }
            int i9 = -1;
            int i10 = -1;
            ?? r13 = 0;
            int i11 = 0;
            while (true) {
                if (cMore == '?') {
                    ?? r14 = r6;
                    r19 = r14 == true ? 1 : 0;
                    r12 = r14;
                } else {
                    if (cMore != '>') {
                        if (i10 == i9 && isS(cMore)) {
                            i10 = (this.pos - r6) + this.bufAbsoluteStart;
                            if (i10 - i8 == 3 && ((c = (cArr = this.buf)[i8]) == 'x' || c == 'X')) {
                                char c2 = cArr[i8 + 1];
                                i = 0;
                                r18 = r6;
                                if (c2 == 'm' || c2 == 'M') {
                                    r17 = r18;
                                    char c3 = cArr[i8 + 2];
                                    if (c3 == 'l' || c3 == 'L') {
                                        if (i8 > 3) {
                                            r17 = r18;
                                            throw new XmlPullParserException("processing instruction can not have PITarget with reserveld xml name", this, null);
                                        }
                                        if (c != 'x' && c2 != 'm' && c3 != 'l') {
                                            throw new XmlPullParserException("XMLDecl must have xml name in lowercase", this, null);
                                        }
                                        parseXmlDecl(cMore);
                                        if (this.tokenize) {
                                            this.posEnd = this.pos - 2;
                                        }
                                        int i12 = (i8 - this.bufAbsoluteStart) + 3;
                                        this.xmlDeclContent = newString(this.buf, i12, (this.pos - 2) - i12);
                                        return false;
                                    }
                                }
                            } else {
                                r17 = r6;
                                i = 0;
                            }
                        } else {
                            r17 = r6;
                            i = 0;
                        }
                        r17 = r18;
                        r17 = r18;
                        r11 = i;
                        r110 = r17;
                    } else {
                        if (r13 != 0) {
                            if (this.tokenize) {
                                this.posEnd = this.pos - 2;
                                if (z2) {
                                    this.pcEnd -= r6;
                                }
                            }
                            return r6;
                        }
                        r19 = r6;
                        r12 = 0;
                    }
                    if (z2) {
                        r5 = r110;
                    } else if (cMore == '\r') {
                        if (this.usePC) {
                            r5 = r110;
                        } else {
                            i5 = this.pos - 1;
                            this.posEnd = i5;
                            if (i5 > this.posStart) {
                                joinPC();
                                r5 = r110;
                            } else {
                                ?? r7 = r110;
                                this.usePC = r7;
                                int i13 = i;
                                this.pcEnd = i13;
                                this.pcStart = i13;
                                r5 = r7;
                            }
                        }
                        i4 = this.pcEnd;
                        if (i4 >= this.pc.length) {
                            ensurePC(i4);
                        }
                        char[] cArr2 = this.pc;
                        int i14 = this.pcEnd;
                        this.pcEnd = i14 + 1;
                        cArr2[i14] = '\n';
                        i11 = r5 == true ? 1 : 0;
                    } else {
                        int i15 = i;
                        r5 = r110;
                        if (cMore == '\n') {
                            if (i11 == 0 && this.usePC) {
                                i3 = this.pcEnd;
                                if (i3 >= this.pc.length) {
                                    ensurePC(i3);
                                }
                                char[] cArr3 = this.pc;
                                int i16 = this.pcEnd;
                                this.pcEnd = i16 + 1;
                                cArr3[i16] = '\n';
                            }
                        } else if (this.usePC) {
                            i2 = this.pcEnd;
                            if (i2 >= this.pc.length) {
                                ensurePC(i2);
                            }
                            char[] cArr4 = this.pc;
                            int i17 = this.pcEnd;
                            this.pcEnd = i17 + 1;
                            cArr4[i17] = cMore;
                        }
                        i11 = i15;
                    }
                    cMore = more();
                    r6 = r5;
                    i9 = -1;
                    r13 = r11;
                }
                i = 0;
                r11 = r12;
                r110 = r19;
                if (z2) {
                    r5 = r110;
                } else if (cMore == '\r') {
                    if (this.usePC) {
                        i5 = this.pos - 1;
                        this.posEnd = i5;
                        if (i5 > this.posStart) {
                            joinPC();
                            r5 = r110;
                        } else {
                            ?? r8 = r110;
                            this.usePC = r8;
                            int i18 = i;
                            this.pcEnd = i18;
                            this.pcStart = i18;
                            r5 = r8;
                        }
                    } else {
                        r5 = r110;
                    }
                    i4 = this.pcEnd;
                    if (i4 >= this.pc.length) {
                        ensurePC(i4);
                    }
                    char[] cArr5 = this.pc;
                    int i19 = this.pcEnd;
                    this.pcEnd = i19 + 1;
                    cArr5[i19] = '\n';
                    i11 = r5 == true ? 1 : 0;
                } else {
                    int i110 = i;
                    r5 = r110;
                    if (cMore == '\n') {
                        if (i11 == 0) {
                            i3 = this.pcEnd;
                            if (i3 >= this.pc.length) {
                                ensurePC(i3);
                            }
                            char[] cArr6 = this.pc;
                            int i111 = this.pcEnd;
                            this.pcEnd = i111 + 1;
                            cArr6[i111] = '\n';
                        }
                    } else if (this.usePC) {
                        i2 = this.pcEnd;
                        if (i2 >= this.pc.length) {
                            ensurePC(i2);
                        }
                        char[] cArr7 = this.pc;
                        int i112 = this.pcEnd;
                        this.pcEnd = i112 + 1;
                        cArr7[i112] = cMore;
                    }
                    i11 = i110;
                }
                cMore = more();
                r6 = r5;
                i9 = -1;
                r13 = r11;
            }
        } catch (EOFException e) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("processing instruction started on line ");
            stringBuffer.append(i6);
            stringBuffer.append(" and column ");
            stringBuffer.append(i7);
            stringBuffer.append(" was not closed");
            throw new XmlPullParserException(stringBuffer.toString(), this, e);
        }
    }

    static {
        setNameStart(AbstractJsonLexerKt.COLON);
        for (char c = 'A'; c <= 'Z'; c = (char) (c + 1)) {
            setNameStart(c);
        }
        setNameStart('_');
        for (char c2 = 'a'; c2 <= 'z'; c2 = (char) (c2 + 1)) {
            setNameStart(c2);
        }
        for (char c3 = 192; c3 <= 767; c3 = (char) (c3 + 1)) {
            setNameStart(c3);
        }
        for (char c4 = 880; c4 <= 893; c4 = (char) (c4 + 1)) {
            setNameStart(c4);
        }
        for (char c5 = 895; c5 < 1024; c5 = (char) (c5 + 1)) {
            setNameStart(c5);
        }
        setName('-');
        setName('.');
        for (char c6 = '0'; c6 <= '9'; c6 = (char) (c6 + 1)) {
            setName(c6);
        }
        setName(Typography.middleDot);
        for (char c7 = 768; c7 <= 879; c7 = (char) (c7 + 1)) {
            setName(c7);
        }
    }

    protected void parseXmlDecl(char c) throws XmlPullParserException, IOException {
        this.preventBufferCompaction = true;
        this.bufStart = 0;
        char cSkipS = skipS(requireInput(skipS(c), VERSION));
        if (cSkipS != '=') {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("expected equals sign (=) after version and not ");
            stringBuffer.append(printable(cSkipS));
            throw new XmlPullParserException(stringBuffer.toString(), this, null);
        }
        char cSkipS2 = skipS(more());
        if (cSkipS2 != '\'' && cSkipS2 != '\"') {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("expected apostrophe (') or quotation mark (\") after version and not ");
            stringBuffer2.append(printable(cSkipS2));
            throw new XmlPullParserException(stringBuffer2.toString(), this, null);
        }
        int i = this.pos;
        char cMore = more();
        while (cMore != cSkipS2) {
            if ((cMore < 'a' || cMore > 'z') && ((cMore < 'A' || cMore > 'Z') && ((cMore < '0' || cMore > '9') && cMore != '_' && cMore != '.' && cMore != ':' && cMore != '-'))) {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("<?xml version value expected to be in ([a-zA-Z0-9_.:] | '-') not ");
                stringBuffer3.append(printable(cMore));
                throw new XmlPullParserException(stringBuffer3.toString(), this, null);
            }
            cMore = more();
        }
        parseXmlDeclWithVersion(i, this.pos - 1);
        this.preventBufferCompaction = false;
    }

    protected void parseXmlDeclWithVersion(int i, int i2) throws XmlPullParserException, IOException {
        char cRequireInput;
        int i3 = i2 - i;
        if (i3 == 3) {
            char[] cArr = this.buf;
            if (cArr[i] == '1' && cArr[i + 1] == '.') {
                char c = '0';
                if (cArr[i + 2] == '0') {
                    this.xmlDeclVersion = newString(cArr, i, i3);
                    char cSkipS = skipS(more());
                    if (cSkipS == 'e') {
                        char cSkipS2 = skipS(requireInput(more(), NCODING));
                        if (cSkipS2 != '=') {
                            StringBuffer stringBuffer = new StringBuffer();
                            stringBuffer.append("expected equals sign (=) after encoding and not ");
                            stringBuffer.append(printable(cSkipS2));
                            throw new XmlPullParserException(stringBuffer.toString(), this, null);
                        }
                        char cSkipS3 = skipS(more());
                        if (cSkipS3 != '\'' && cSkipS3 != '\"') {
                            StringBuffer stringBuffer2 = new StringBuffer();
                            stringBuffer2.append("expected apostrophe (') or quotation mark (\") after encoding and not ");
                            stringBuffer2.append(printable(cSkipS3));
                            throw new XmlPullParserException(stringBuffer2.toString(), this, null);
                        }
                        int i4 = this.pos;
                        char cMore = more();
                        if ((cMore < 'a' || cMore > 'z') && (cMore < 'A' || cMore > 'Z')) {
                            StringBuffer stringBuffer3 = new StringBuffer();
                            stringBuffer3.append("<?xml encoding name expected to start with [A-Za-z] not ");
                            stringBuffer3.append(printable(cMore));
                            throw new XmlPullParserException(stringBuffer3.toString(), this, null);
                        }
                        char cMore2 = more();
                        while (cMore2 != cSkipS3) {
                            if ((cMore2 < 'a' || cMore2 > 'z') && ((cMore2 < 'A' || cMore2 > 'Z') && ((cMore2 < c || cMore2 > '9') && cMore2 != '.' && cMore2 != '_' && cMore2 != '-'))) {
                                StringBuffer stringBuffer4 = new StringBuffer();
                                stringBuffer4.append("<?xml encoding value expected to be in ([A-Za-z0-9._] | '-') not ");
                                stringBuffer4.append(printable(cMore2));
                                throw new XmlPullParserException(stringBuffer4.toString(), this, null);
                            }
                            cMore2 = more();
                            c = '0';
                        }
                        this.inputEncoding = newString(this.buf, i4, (this.pos - 1) - i4);
                        cSkipS = more();
                    }
                    char cSkipS4 = skipS(cSkipS);
                    if (cSkipS4 == 's') {
                        char cSkipS5 = skipS(requireInput(more(), TANDALONE));
                        if (cSkipS5 != '=') {
                            StringBuffer stringBuffer5 = new StringBuffer();
                            stringBuffer5.append("expected equals sign (=) after standalone and not ");
                            stringBuffer5.append(printable(cSkipS5));
                            throw new XmlPullParserException(stringBuffer5.toString(), this, null);
                        }
                        char cSkipS6 = skipS(more());
                        if (cSkipS6 != '\'' && cSkipS6 != '\"') {
                            StringBuffer stringBuffer6 = new StringBuffer();
                            stringBuffer6.append("expected apostrophe (') or quotation mark (\") after encoding and not ");
                            stringBuffer6.append(printable(cSkipS6));
                            throw new XmlPullParserException(stringBuffer6.toString(), this, null);
                        }
                        char cMore3 = more();
                        if (cMore3 == 'y') {
                            cRequireInput = requireInput(cMore3, YES);
                            this.xmlDeclStandalone = new Boolean(true);
                        } else if (cMore3 == 'n') {
                            cRequireInput = requireInput(cMore3, NO);
                            this.xmlDeclStandalone = new Boolean(false);
                        } else {
                            StringBuffer stringBuffer7 = new StringBuffer();
                            stringBuffer7.append("expected 'yes' or 'no' after standalone and not ");
                            stringBuffer7.append(printable(cMore3));
                            throw new XmlPullParserException(stringBuffer7.toString(), this, null);
                        }
                        if (cRequireInput != cSkipS6) {
                            StringBuffer stringBuffer8 = new StringBuffer();
                            stringBuffer8.append("expected ");
                            stringBuffer8.append(cSkipS6);
                            stringBuffer8.append(" after standalone value not ");
                            stringBuffer8.append(printable(cRequireInput));
                            throw new XmlPullParserException(stringBuffer8.toString(), this, null);
                        }
                        cSkipS4 = more();
                    }
                    char cSkipS7 = skipS(cSkipS4);
                    if (cSkipS7 != '?') {
                        StringBuffer stringBuffer9 = new StringBuffer();
                        stringBuffer9.append("expected ?> as last part of <?xml not ");
                        stringBuffer9.append(printable(cSkipS7));
                        throw new XmlPullParserException(stringBuffer9.toString(), this, null);
                    }
                    char cMore4 = more();
                    if (cMore4 == '>') {
                        return;
                    }
                    StringBuffer stringBuffer10 = new StringBuffer();
                    stringBuffer10.append("expected ?> as last part of <?xml not ");
                    stringBuffer10.append(printable(cMore4));
                    throw new XmlPullParserException(stringBuffer10.toString(), this, null);
                }
            }
        }
        StringBuffer stringBuffer11 = new StringBuffer();
        stringBuffer11.append("only 1.0 is supported as <?xml version not '");
        stringBuffer11.append(printable(new String(this.buf, i, i3)));
        stringBuffer11.append("'");
        throw new XmlPullParserException(stringBuffer11.toString(), this, null);
    }

    protected void parseDocdecl() throws XmlPullParserException, IOException {
        if (more() != 'O') {
            throw new XmlPullParserException("expected <!DOCTYPE", this, null);
        }
        if (more() != 'C') {
            throw new XmlPullParserException("expected <!DOCTYPE", this, null);
        }
        if (more() != 'T') {
            throw new XmlPullParserException("expected <!DOCTYPE", this, null);
        }
        if (more() != 'Y') {
            throw new XmlPullParserException("expected <!DOCTYPE", this, null);
        }
        if (more() != 'P') {
            throw new XmlPullParserException("expected <!DOCTYPE", this, null);
        }
        if (more() != 'E') {
            throw new XmlPullParserException("expected <!DOCTYPE", this, null);
        }
        this.posStart = this.pos;
        boolean z = this.tokenize && !this.roundtripSupported;
        int i = 0;
        boolean z2 = false;
        while (true) {
            char cMore = more();
            if (cMore == '[') {
                i++;
            }
            if (cMore == ']') {
                i--;
            }
            if (cMore == '>' && i == 0) {
                this.posEnd = this.pos - 1;
                return;
            }
            if (z) {
                if (cMore == '\r') {
                    if (!this.usePC) {
                        int i2 = this.pos - 1;
                        this.posEnd = i2;
                        if (i2 > this.posStart) {
                            joinPC();
                        } else {
                            this.usePC = true;
                            this.pcEnd = 0;
                            this.pcStart = 0;
                        }
                    }
                    int i3 = this.pcEnd;
                    if (i3 >= this.pc.length) {
                        ensurePC(i3);
                    }
                    char[] cArr = this.pc;
                    int i4 = this.pcEnd;
                    this.pcEnd = i4 + 1;
                    cArr[i4] = '\n';
                    z2 = true;
                } else {
                    if (cMore == '\n') {
                        if (!z2 && this.usePC) {
                            int i5 = this.pcEnd;
                            if (i5 >= this.pc.length) {
                                ensurePC(i5);
                            }
                            char[] cArr2 = this.pc;
                            int i6 = this.pcEnd;
                            this.pcEnd = i6 + 1;
                            cArr2[i6] = '\n';
                        }
                    } else if (this.usePC) {
                        int i7 = this.pcEnd;
                        if (i7 >= this.pc.length) {
                            ensurePC(i7);
                        }
                        char[] cArr3 = this.pc;
                        int i8 = this.pcEnd;
                        this.pcEnd = i8 + 1;
                        cArr3[i8] = cMore;
                    }
                    z2 = false;
                }
            }
        }
    }

    protected void parseCDSect(boolean z) throws XmlPullParserException, IOException {
        if (more() != 'C') {
            throw new XmlPullParserException("expected <[CDATA[ for comment start", this, null);
        }
        if (more() != 'D') {
            throw new XmlPullParserException("expected <[CDATA[ for comment start", this, null);
        }
        if (more() != 'A') {
            throw new XmlPullParserException("expected <[CDATA[ for comment start", this, null);
        }
        if (more() != 'T') {
            throw new XmlPullParserException("expected <[CDATA[ for comment start", this, null);
        }
        if (more() != 'A') {
            throw new XmlPullParserException("expected <[CDATA[ for comment start", this, null);
        }
        if (more() != '[') {
            throw new XmlPullParserException("expected <![CDATA[ for comment start", this, null);
        }
        int i = this.pos + this.bufAbsoluteStart;
        int i2 = this.lineNumber;
        int i3 = this.columnNumber;
        boolean z2 = (this.tokenize && this.roundtripSupported) ? false : true;
        if (z2 && z) {
            try {
                if (!this.usePC) {
                    if (this.posEnd > this.posStart) {
                        joinPC();
                    } else {
                        this.usePC = true;
                        this.pcEnd = 0;
                        this.pcStart = 0;
                    }
                }
            } catch (EOFException e) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("CDATA section started on line ");
                stringBuffer.append(i2);
                stringBuffer.append(" and column ");
                stringBuffer.append(i3);
                stringBuffer.append(" was not closed");
                throw new XmlPullParserException(stringBuffer.toString(), this, e);
            }
        }
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            char cMore = more();
            if (cMore == ']') {
                if (z3) {
                    z4 = true;
                } else {
                    z3 = true;
                }
            } else if (cMore == '>') {
                if (z3 && z4) {
                    break;
                }
                z3 = false;
                z4 = false;
            } else if (z3) {
                z3 = false;
            }
            if (z2) {
                if (cMore == '\r') {
                    int i4 = i - this.bufAbsoluteStart;
                    this.posStart = i4;
                    int i5 = this.pos - 1;
                    this.posEnd = i5;
                    if (!this.usePC) {
                        if (i5 > i4) {
                            joinPC();
                        } else {
                            this.usePC = true;
                            this.pcEnd = 0;
                            this.pcStart = 0;
                        }
                    }
                    int i6 = this.pcEnd;
                    if (i6 >= this.pc.length) {
                        ensurePC(i6);
                    }
                    char[] cArr = this.pc;
                    int i7 = this.pcEnd;
                    this.pcEnd = i7 + 1;
                    cArr[i7] = '\n';
                    z5 = true;
                } else {
                    if (cMore == '\n') {
                        if (!z5 && this.usePC) {
                            int i8 = this.pcEnd;
                            if (i8 >= this.pc.length) {
                                ensurePC(i8);
                            }
                            char[] cArr2 = this.pc;
                            int i9 = this.pcEnd;
                            this.pcEnd = i9 + 1;
                            cArr2[i9] = '\n';
                        }
                    } else if (this.usePC) {
                        int i10 = this.pcEnd;
                        if (i10 >= this.pc.length) {
                            ensurePC(i10);
                        }
                        char[] cArr3 = this.pc;
                        int i11 = this.pcEnd;
                        this.pcEnd = i11 + 1;
                        cArr3[i11] = cMore;
                    }
                    z5 = false;
                }
            }
        }
        if (z2 && this.usePC) {
            this.pcEnd -= 2;
        }
        this.posStart = i - this.bufAbsoluteStart;
        this.posEnd = this.pos - 3;
    }

    protected void fillBuf() throws XmlPullParserException, IOException {
        boolean z;
        if (this.reader == null) {
            throw new XmlPullParserException("reader must be set before parsing is started");
        }
        int i = this.bufEnd;
        int i2 = this.bufSoftLimit;
        if (i > i2) {
            int i3 = this.bufStart;
            boolean z2 = i3 > i2;
            if (this.preventBufferCompaction) {
                z = true;
                z2 = false;
            } else if (z2) {
                z = false;
            } else if (i3 < this.buf.length / 2) {
                z = true;
            } else {
                z2 = true;
                z = false;
            }
            if (z2) {
                char[] cArr = this.buf;
                System.arraycopy(cArr, i3, cArr, 0, i - i3);
            } else if (z) {
                char[] cArr2 = this.buf;
                char[] cArr3 = new char[cArr2.length * 2];
                System.arraycopy(cArr2, i3, cArr3, 0, i - i3);
                this.buf = cArr3;
                int i4 = this.bufLoadFactor;
                if (i4 > 0) {
                    this.bufSoftLimit = (int) ((((long) i4) * ((long) cArr3.length)) / 100);
                }
            } else {
                throw new XmlPullParserException("internal error in fillBuffer()");
            }
            int i5 = this.bufEnd;
            int i6 = this.bufStart;
            this.bufEnd = i5 - i6;
            this.pos -= i6;
            this.posStart -= i6;
            this.posEnd -= i6;
            this.bufAbsoluteStart += i6;
            this.bufStart = 0;
        }
        char[] cArr4 = this.buf;
        int length = cArr4.length;
        int i7 = this.bufEnd;
        int i8 = this.reader.read(cArr4, i7, length - i7 <= 8192 ? cArr4.length - i7 : 8192);
        if (i8 > 0) {
            this.bufEnd += i8;
            return;
        }
        if (i8 == -1) {
            if (this.bufAbsoluteStart == 0 && this.pos == 0) {
                throw new EOFException("input contained no data");
            }
            if (this.seenRoot && this.depth == 0) {
                this.reachedEnd = true;
                return;
            }
            StringBuffer stringBuffer = new StringBuffer();
            if (this.depth > 0) {
                stringBuffer.append(" - expected end tag");
                if (this.depth > 1) {
                    stringBuffer.append(com.braze.Constants.BRAZE_PUSH_SUMMARY_TEXT_KEY);
                }
                stringBuffer.append(" ");
                for (int i9 = this.depth; i9 > 0; i9--) {
                    String str = new String(this.elRawName[i9], 0, this.elRawNameEnd[i9]);
                    stringBuffer.append("</");
                    stringBuffer.append(str);
                    stringBuffer.append(Typography.greater);
                }
                stringBuffer.append(" to close");
                for (int i10 = this.depth; i10 > 0; i10--) {
                    if (i10 != this.depth) {
                        stringBuffer.append(" and");
                    }
                    String str2 = new String(this.elRawName[i10], 0, this.elRawNameEnd[i10]);
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append(" start tag <");
                    stringBuffer2.append(str2);
                    stringBuffer2.append(">");
                    stringBuffer.append(stringBuffer2.toString());
                    StringBuffer stringBuffer3 = new StringBuffer();
                    stringBuffer3.append(" from line ");
                    stringBuffer3.append(this.elRawNameLine[i10]);
                    stringBuffer.append(stringBuffer3.toString());
                }
                stringBuffer.append(", parser stopped on");
            }
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append("no more data available");
            stringBuffer4.append(stringBuffer.toString());
            stringBuffer4.append(getPositionDescription());
            throw new EOFException(stringBuffer4.toString());
        }
        StringBuffer stringBuffer5 = new StringBuffer();
        stringBuffer5.append("error reading input, returned ");
        stringBuffer5.append(i8);
        throw new IOException(stringBuffer5.toString());
    }

    protected char more() throws XmlPullParserException, IOException {
        if (this.pos >= this.bufEnd) {
            fillBuf();
            if (this.reachedEnd) {
                return CharCompanionObject.MAX_VALUE;
            }
        }
        char[] cArr = this.buf;
        int i = this.pos;
        this.pos = i + 1;
        char c = cArr[i];
        if (c == '\n') {
            this.lineNumber++;
            this.columnNumber = 1;
            return c;
        }
        this.columnNumber++;
        return c;
    }

    protected void ensurePC(int i) {
        char[] cArr = new char[i > 8192 ? i * 2 : 16384];
        System.arraycopy(this.pc, 0, cArr, 0, this.pcEnd);
        this.pc = cArr;
    }

    protected void joinPC() {
        int i = this.posEnd - this.posStart;
        int i2 = this.pcEnd + i + 1;
        if (i2 >= this.pc.length) {
            ensurePC(i2);
        }
        System.arraycopy(this.buf, this.posStart, this.pc, this.pcEnd, i);
        this.pcEnd += i;
        this.usePC = true;
    }

    protected char requireInput(char c, char[] cArr) throws XmlPullParserException, IOException {
        for (int i = 0; i < cArr.length; i++) {
            if (c != cArr[i]) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("expected ");
                stringBuffer.append(printable(cArr[i]));
                stringBuffer.append(" in ");
                stringBuffer.append(new String(cArr));
                stringBuffer.append(" and not ");
                stringBuffer.append(printable(c));
                throw new XmlPullParserException(stringBuffer.toString(), this, null);
            }
            c = more();
        }
        return c;
    }

    protected char requireNextS() throws XmlPullParserException, IOException {
        char cMore = more();
        if (!isS(cMore)) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("white space is required and not ");
            stringBuffer.append(printable(cMore));
            throw new XmlPullParserException(stringBuffer.toString(), this, null);
        }
        return skipS(cMore);
    }

    protected char skipS(char c) throws XmlPullParserException, IOException {
        while (isS(c)) {
            c = more();
        }
        return c;
    }

    private static final void setName(char c) {
        lookupNameChar[c] = true;
    }

    private static final void setNameStart(char c) {
        lookupNameStartChar[c] = true;
        setName(c);
    }

    protected boolean isNameStartChar(char c) {
        if (c < 1024 && lookupNameStartChar[c]) {
            return true;
        }
        if (c >= 1024 && c <= 8231) {
            return true;
        }
        if (c < 8234 || c > 8591) {
            return c >= 10240 && c <= 65519;
        }
        return true;
    }

    protected boolean isNameChar(char c) {
        if (c < 1024 && lookupNameChar[c]) {
            return true;
        }
        if (c >= 1024 && c <= 8231) {
            return true;
        }
        if (c < 8234 || c > 8591) {
            return c >= 10240 && c <= 65519;
        }
        return true;
    }

    protected String printable(char c) {
        if (c == '\n') {
            return "\\n";
        }
        if (c == '\r') {
            return "\\r";
        }
        if (c == '\t') {
            return "\\t";
        }
        if (c == '\'') {
            return "\\'";
        }
        if (c > 127 || c < ' ') {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("\\u");
            stringBuffer.append(Integer.toHexString(c));
            return stringBuffer.toString();
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("");
        stringBuffer2.append(c);
        return stringBuffer2.toString();
    }

    protected String printable(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer(length + 10);
        for (int i = 0; i < length; i++) {
            stringBuffer.append(printable(str.charAt(i)));
        }
        return stringBuffer.toString();
    }
}
