package org.mozilla.javascript.xml.impl.xmlbeans;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.EcmaError;
import org.mozilla.javascript.ObjArray;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Undefined;
import org.mozilla.javascript.Wrapper;
import org.slf4j.Marker;

/* JADX INFO: loaded from: aulani-dex\classes8.dex */
class XML extends XMLObjectImpl {
    private static final int APPEND_CHILD = 1;
    private static final int PREPEND_CHILD = 2;
    static final long serialVersionUID = -630969919086449092L;
    private XScriptAnnotation _anno;

    public boolean has(int i, Scriptable scriptable) {
        return i == 0;
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    int length() {
        return 1;
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    Object valueOf() {
        return this;
    }

    static final class XScriptAnnotation extends XmlCursor.XmlBookmark implements Serializable {
        private static final long serialVersionUID = 1;
        javax.xml.namespace.QName _name;
        XML _xScriptXML;

        XScriptAnnotation(XmlCursor xmlCursor) {
            this._name = xmlCursor.getName();
        }
    }

    static final class NamespaceDeclarations {
        private String _defaultNSURI;
        private int _prefixIdx = 0;
        private StringBuffer _namespaceDecls = new StringBuffer();

        NamespaceDeclarations(XmlCursor xmlCursor) {
            XML.skipNonElements(xmlCursor);
            this._defaultNSURI = xmlCursor.namespaceForPrefix("");
            if (isAnyDefaultNamespace()) {
                addDecl("", this._defaultNSURI);
            }
        }

        private void addDecl(String str, String str2) {
            this._namespaceDecls.append((str.length() > 0 ? "declare namespace " + str : "default element namespace") + " = \"" + str2 + "\"\n");
        }

        String getNextPrefix(String str) {
            StringBuilder sb = new StringBuilder("NS");
            int i = this._prefixIdx;
            this._prefixIdx = i + 1;
            String string = sb.append(i).toString();
            this._namespaceDecls.append("declare namespace " + string + " = \"" + str + "\"\n");
            return string;
        }

        boolean isAnyDefaultNamespace() {
            String str = this._defaultNSURI;
            return str != null && str.length() > 0;
        }

        String getDeclarations() {
            return this._namespaceDecls.toString();
        }
    }

    private XML(XMLLibImpl xMLLibImpl, XScriptAnnotation xScriptAnnotation) {
        super(xMLLibImpl, xMLLibImpl.xmlPrototype);
        this._anno = xScriptAnnotation;
        xScriptAnnotation._xScriptXML = this;
    }

    static XML createEmptyXML(XMLLibImpl xMLLibImpl) {
        XmlCursor xmlCursorNewCursor = XmlObject.Factory.newInstance().newCursor();
        try {
            XScriptAnnotation xScriptAnnotation = new XScriptAnnotation(xmlCursorNewCursor);
            xmlCursorNewCursor.setBookmark(xScriptAnnotation);
            return new XML(xMLLibImpl, xScriptAnnotation);
        } finally {
            xmlCursorNewCursor.dispose();
        }
    }

    private static XML createXML(XMLLibImpl xMLLibImpl, XmlCursor xmlCursor) {
        if (xmlCursor.currentTokenType().isStartdoc()) {
            xmlCursor.toFirstContentToken();
        }
        return new XML(xMLLibImpl, findAnnotation(xmlCursor));
    }

    private static XML createAttributeXML(XMLLibImpl xMLLibImpl, XmlCursor xmlCursor) {
        if (!xmlCursor.isAttr()) {
            throw new IllegalArgumentException();
        }
        XScriptAnnotation xScriptAnnotation = new XScriptAnnotation(xmlCursor);
        xmlCursor.setBookmark(xScriptAnnotation);
        return new XML(xMLLibImpl, xScriptAnnotation);
    }

    static XML createTextElement(XMLLibImpl xMLLibImpl, javax.xml.namespace.QName qName, String str) {
        XmlCursor xmlCursorNewCursor = XmlObject.Factory.newInstance().newCursor();
        try {
            xmlCursorNewCursor.toNextToken();
            xmlCursorNewCursor.beginElement(qName.getLocalPart(), qName.getNamespaceURI());
            xmlCursorNewCursor.insertChars(str);
            xmlCursorNewCursor.toStartDoc();
            xmlCursorNewCursor.toNextToken();
            XScriptAnnotation xScriptAnnotation = new XScriptAnnotation(xmlCursorNewCursor);
            xmlCursorNewCursor.setBookmark(xScriptAnnotation);
            return new XML(xMLLibImpl, xScriptAnnotation);
        } finally {
            xmlCursorNewCursor.dispose();
        }
    }

    static XML createFromXmlObject(XMLLibImpl xMLLibImpl, XmlObject xmlObject) {
        XmlCursor xmlCursorNewCursor = xmlObject.newCursor();
        if (xmlCursorNewCursor.currentTokenType().isStartdoc()) {
            xmlCursorNewCursor.toFirstContentToken();
        }
        try {
            XScriptAnnotation xScriptAnnotation = new XScriptAnnotation(xmlCursorNewCursor);
            xmlCursorNewCursor.setBookmark(xScriptAnnotation);
            return new XML(xMLLibImpl, xScriptAnnotation);
        } finally {
            xmlCursorNewCursor.dispose();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.mozilla.javascript.EcmaError */
    static XML createFromJS(XMLLibImpl xMLLibImpl, Object obj) throws EcmaError {
        String string;
        boolean z;
        XmlObject xmlObjectNewInstance;
        boolean z2;
        if (obj == null || obj == Undefined.instance) {
            string = "";
        } else if (obj instanceof XMLObjectImpl) {
            string = ((XMLObjectImpl) obj).toXMLString(0);
        } else {
            if (obj instanceof Wrapper) {
                Object objUnwrap = ((Wrapper) obj).unwrap();
                if (objUnwrap instanceof XmlObject) {
                    return createFromXmlObject(xMLLibImpl, (XmlObject) objUnwrap);
                }
            }
            string = ScriptRuntime.toString(obj);
        }
        if (string.trim().startsWith("<>")) {
            throw ScriptRuntime.typeError("Invalid use of XML object anonymous tags <></>.");
        }
        if (string.indexOf("<") == -1) {
            string = "<textFragment>" + string + "</textFragment>";
            z = true;
        } else {
            z = false;
        }
        XmlOptions xmlOptions = new XmlOptions();
        if (xMLLibImpl.ignoreComments) {
            xmlOptions.put("LOAD_STRIP_COMMENTS");
        }
        if (xMLLibImpl.ignoreProcessingInstructions) {
            xmlOptions.put("LOAD_STRIP_PROCINSTS");
        }
        if (xMLLibImpl.ignoreWhitespace) {
            xmlOptions.put("LOAD_STRIP_WHITESPACE");
        }
        try {
            xmlObjectNewInstance = XmlObject.Factory.parse(string, xmlOptions);
            String defaultNamespaceURI = xMLLibImpl.getDefaultNamespaceURI(Context.getCurrentContext());
            if (defaultNamespaceURI.length() > 0) {
                XmlCursor xmlCursorNewCursor = xmlObjectNewInstance.newCursor();
                boolean z3 = true;
                while (!xmlCursorNewCursor.toNextToken().isEnddoc()) {
                    if (xmlCursorNewCursor.isStart()) {
                        xmlCursorNewCursor.push();
                        while (true) {
                            if (!xmlCursorNewCursor.toNextToken().isAnyAttr()) {
                                z2 = false;
                                break;
                            }
                            if (xmlCursorNewCursor.isNamespace() && xmlCursorNewCursor.getName().getLocalPart().length() == 0) {
                                z2 = true;
                                break;
                            }
                        }
                        xmlCursorNewCursor.pop();
                        if (z2) {
                            xmlCursorNewCursor.toEndToken();
                        } else {
                            javax.xml.namespace.QName name = xmlCursorNewCursor.getName();
                            if (name.getNamespaceURI().length() == 0) {
                                xmlCursorNewCursor.setName(new javax.xml.namespace.QName(defaultNamespaceURI, name.getLocalPart()));
                            }
                            if (z3) {
                                xmlCursorNewCursor.push();
                                xmlCursorNewCursor.toNextToken();
                                xmlCursorNewCursor.insertNamespace("", defaultNamespaceURI);
                                xmlCursorNewCursor.pop();
                                z3 = false;
                            }
                        }
                    }
                }
                xmlCursorNewCursor.dispose();
            }
        } catch (XmlException e) {
            if (e.getMessage().equals("error: Unexpected end of file after null")) {
                xmlObjectNewInstance = XmlObject.Factory.newInstance();
            } else {
                throw ScriptRuntime.typeError(e.getMessage());
            }
        } catch (Throwable unused) {
            throw ScriptRuntime.typeError("Not Parsable as XML");
        }
        XmlCursor xmlCursorNewCursor2 = xmlObjectNewInstance.newCursor();
        if (xmlCursorNewCursor2.currentTokenType().isStartdoc()) {
            xmlCursorNewCursor2.toFirstContentToken();
        }
        if (z) {
            xmlCursorNewCursor2.toFirstContentToken();
        }
        try {
            XScriptAnnotation xScriptAnnotation = new XScriptAnnotation(xmlCursorNewCursor2);
            xmlCursorNewCursor2.setBookmark(xScriptAnnotation);
            return new XML(xMLLibImpl, xScriptAnnotation);
        } finally {
            xmlCursorNewCursor2.dispose();
        }
    }

    static XML getFromAnnotation(XMLLibImpl xMLLibImpl, XScriptAnnotation xScriptAnnotation) {
        if (xScriptAnnotation._xScriptXML == null) {
            xScriptAnnotation._xScriptXML = new XML(xMLLibImpl, xScriptAnnotation);
        }
        return xScriptAnnotation._xScriptXML;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static XmlCursor.TokenType skipNonElements(XmlCursor xmlCursor) {
        XmlCursor.TokenType tokenTypeCurrentTokenType = xmlCursor.currentTokenType();
        while (true) {
            if (!tokenTypeCurrentTokenType.isComment() && !tokenTypeCurrentTokenType.isProcinst()) {
                return tokenTypeCurrentTokenType;
            }
            tokenTypeCurrentTokenType = xmlCursor.toNextToken();
        }
    }

    protected static XScriptAnnotation findAnnotation(XmlCursor xmlCursor) {
        XmlCursor.XmlBookmark bookmark = xmlCursor.getBookmark(XScriptAnnotation.class);
        if (bookmark == null) {
            bookmark = new XScriptAnnotation(xmlCursor);
            xmlCursor.setBookmark(bookmark);
        }
        return (XScriptAnnotation) bookmark;
    }

    private XmlOptions getOptions() {
        XmlOptions xmlOptions = new XmlOptions();
        if (this.lib.ignoreComments) {
            xmlOptions.put("LOAD_STRIP_COMMENTS");
        }
        if (this.lib.ignoreProcessingInstructions) {
            xmlOptions.put("LOAD_STRIP_PROCINSTS");
        }
        if (this.lib.ignoreWhitespace) {
            xmlOptions.put("LOAD_STRIP_WHITESPACE");
        }
        if (this.lib.prettyPrinting) {
            xmlOptions.put("SAVE_PRETTY_PRINT", (Object) null);
            xmlOptions.put("SAVE_PRETTY_PRINT_INDENT", new Integer(this.lib.prettyIndent));
        }
        return xmlOptions;
    }

    private static String dumpNode(XmlCursor xmlCursor, XmlOptions xmlOptions) {
        if (xmlCursor.isText()) {
            return xmlCursor.getChars();
        }
        if (xmlCursor.isFinish()) {
            return "";
        }
        xmlCursor.push();
        boolean z = xmlCursor.isStartdoc() && !xmlCursor.toFirstChild();
        xmlCursor.pop();
        return z ? xmlCursor.getTextValue() : xmlCursor.xmlText(xmlOptions);
    }

    private XmlCursor newCursor() {
        XScriptAnnotation xScriptAnnotation = this._anno;
        if (xScriptAnnotation != null) {
            XmlCursor xmlCursorCreateCursor = xScriptAnnotation.createCursor();
            if (xmlCursorCreateCursor == null) {
                xmlCursorCreateCursor = XmlObject.Factory.newInstance().newCursor();
                if (this._anno._name != null) {
                    xmlCursorCreateCursor.toNextToken();
                    xmlCursorCreateCursor.insertElement(this._anno._name);
                    xmlCursorCreateCursor.toPrevSibling();
                }
                xmlCursorCreateCursor.setBookmark(this._anno);
            }
            return xmlCursorCreateCursor;
        }
        return XmlObject.Factory.newInstance().newCursor();
    }

    private boolean moveToChild(XmlCursor xmlCursor, long j, boolean z, boolean z2) {
        long j2 = 0;
        if (j < 0) {
            throw new IllegalArgumentException();
        }
        if (!z2 && xmlCursor.currentTokenType().isStartdoc()) {
            xmlCursor.toFirstContentToken();
        }
        XmlCursor.TokenType firstContentToken = xmlCursor.toFirstContentToken();
        if (firstContentToken.isNone() || firstContentToken.isEnd()) {
            return z && j == 0;
        }
        while (j != j2) {
            XmlCursor.TokenType tokenTypeCurrentTokenType = xmlCursor.currentTokenType();
            if (tokenTypeCurrentTokenType.isText()) {
                xmlCursor.toNextToken();
            } else if (tokenTypeCurrentTokenType.isStart()) {
                xmlCursor.toEndToken();
                xmlCursor.toNextToken();
            } else if (!tokenTypeCurrentTokenType.isComment() && !tokenTypeCurrentTokenType.isProcinst()) {
                return false;
            }
            j2++;
        }
        return true;
    }

    XmlCursor.TokenType tokenType() {
        XmlCursor xmlCursorNewCursor = newCursor();
        if (xmlCursorNewCursor.isStartdoc()) {
            xmlCursorNewCursor.toFirstContentToken();
        }
        XmlCursor.TokenType tokenTypeCurrentTokenType = xmlCursorNewCursor.currentTokenType();
        xmlCursorNewCursor.dispose();
        return tokenTypeCurrentTokenType;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.mozilla.javascript.EcmaError */
    private boolean moveSrcToDest(XmlCursor xmlCursor, XmlCursor xmlCursor2, boolean z) throws EcmaError {
        XmlCursor.TokenType tokenTypeCurrentTokenType;
        do {
            if (z && xmlCursor.isInSameDocument(xmlCursor2) && xmlCursor.comparePosition(xmlCursor2) == 0) {
                return false;
            }
            if (xmlCursor2.currentTokenType().isStartdoc()) {
                xmlCursor2.toNextToken();
            }
            XmlCursor xmlCursorCopy = copy(xmlCursor);
            xmlCursorCopy.moveXml(xmlCursor2);
            xmlCursorCopy.dispose();
            tokenTypeCurrentTokenType = xmlCursor.currentTokenType();
            if (tokenTypeCurrentTokenType.isStart() || tokenTypeCurrentTokenType.isEnd()) {
                return true;
            }
        } while (!tokenTypeCurrentTokenType.isEnddoc());
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.mozilla.javascript.EcmaError */
    private XmlCursor copy(XmlCursor xmlCursor) throws EcmaError {
        XmlCursor xmlCursorNewCursor;
        XmlObject xmlObjectNewInstance = XmlObject.Factory.newInstance();
        if (xmlCursor.currentTokenType().isText()) {
            try {
                xmlCursorNewCursor = XmlObject.Factory.parse("<x:fragment xmlns:x=\"http://www.openuri.org/fragment\">" + xmlCursor.getChars() + "</x:fragment>").newCursor();
                if (!xmlCursor.toNextSibling() && xmlCursor.currentTokenType().isText()) {
                    xmlCursor.toNextToken();
                }
            } catch (Exception e) {
                throw ScriptRuntime.typeError(e.getMessage());
            }
        } else {
            xmlCursorNewCursor = xmlObjectNewInstance.newCursor();
            xmlCursorNewCursor.toFirstContentToken();
            if (xmlCursor.currentTokenType() == XmlCursor.TokenType.STARTDOC) {
                xmlCursor.toNextToken();
            }
            xmlCursor.copyXml(xmlCursorNewCursor);
            if (!xmlCursor.toNextSibling() && xmlCursor.currentTokenType().isText()) {
                xmlCursor.toNextToken();
            }
        }
        xmlCursorNewCursor.toStartDoc();
        xmlCursorNewCursor.toFirstContentToken();
        return xmlCursorNewCursor;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.mozilla.javascript.EcmaError */
    private void insertChild(XmlCursor xmlCursor, Object obj) throws EcmaError {
        if (obj == null || (obj instanceof Undefined)) {
            return;
        }
        if (obj instanceof XmlCursor) {
            moveSrcToDest((XmlCursor) obj, xmlCursor, true);
            return;
        }
        if (obj instanceof XML) {
            XML xml = (XML) obj;
            if (xml.tokenType() == XmlCursor.TokenType.ATTR) {
                insertChild(xmlCursor, xml.toString());
                return;
            }
            XmlCursor xmlCursorNewCursor = xml.newCursor();
            moveSrcToDest(xmlCursorNewCursor, xmlCursor, true);
            xmlCursorNewCursor.dispose();
            return;
        }
        if (obj instanceof XMLList) {
            XMLList xMLList = (XMLList) obj;
            for (int i = 0; i < xMLList.length(); i++) {
                insertChild(xmlCursor, xMLList.item(i));
            }
            return;
        }
        String string = ScriptRuntime.toString(obj);
        XmlCursor xmlCursorNewCursor2 = XmlObject.Factory.newInstance().newCursor();
        xmlCursorNewCursor2.toNextToken();
        xmlCursorNewCursor2.insertChars(string);
        xmlCursorNewCursor2.toPrevToken();
        moveSrcToDest(xmlCursorNewCursor2, xmlCursor, true);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.mozilla.javascript.EcmaError */
    private void insertChild(XML xml, Object obj, int i) throws EcmaError {
        XmlCursor xmlCursorNewCursor = newCursor();
        XmlCursor.TokenType tokenTypeCurrentTokenType = xmlCursorNewCursor.currentTokenType();
        XmlCursor xmlCursorNewCursor2 = xml.newCursor();
        if (tokenTypeCurrentTokenType.isStartdoc()) {
            tokenTypeCurrentTokenType = xmlCursorNewCursor.toFirstContentToken();
        }
        if (tokenTypeCurrentTokenType.isContainer()) {
            for (XmlCursor.TokenType nextToken = xmlCursorNewCursor.toNextToken(); !nextToken.isEnd(); nextToken = xmlCursorNewCursor.toNextToken()) {
                if (nextToken.isStart() && xmlCursorNewCursor.comparePosition(xmlCursorNewCursor2) == 0) {
                    if (i == 1) {
                        xmlCursorNewCursor.toEndToken();
                        xmlCursorNewCursor.toNextToken();
                    }
                    insertChild(xmlCursorNewCursor, obj);
                    break;
                }
                if (nextToken.isStart()) {
                    xmlCursorNewCursor.toEndToken();
                }
            }
        }
        xmlCursorNewCursor2.dispose();
        xmlCursorNewCursor.dispose();
    }

    protected void removeToken(XmlCursor xmlCursor) {
        XmlCursor xmlCursorNewCursor = XmlObject.Factory.newInstance().newCursor();
        xmlCursorNewCursor.toFirstContentToken();
        xmlCursor.moveXml(xmlCursorNewCursor);
        xmlCursorNewCursor.dispose();
    }

    protected void removeChild(long j) {
        XmlCursor xmlCursorNewCursor = newCursor();
        if (moveToChild(xmlCursorNewCursor, j, false, false)) {
            removeToken(xmlCursorNewCursor);
        }
        xmlCursorNewCursor.dispose();
    }

    protected static javax.xml.namespace.QName computeQName(Object obj) {
        int iIndexOf;
        String strSubstring = null;
        if (!(obj instanceof String)) {
            return null;
        }
        String strSubstring2 = (String) obj;
        if (strSubstring2.startsWith("\"") && (iIndexOf = strSubstring2.indexOf(":")) != -1) {
            strSubstring = strSubstring2.substring(1, iIndexOf - 1);
            strSubstring2 = strSubstring2.substring(iIndexOf + 1);
        }
        if (strSubstring == null) {
            return new javax.xml.namespace.QName(strSubstring2);
        }
        return new javax.xml.namespace.QName(strSubstring, strSubstring2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.mozilla.javascript.EcmaError */
    private void replace(XmlCursor xmlCursor, XML xml) throws EcmaError {
        if (xmlCursor.isStartdoc()) {
            xmlCursor.toFirstContentToken();
        }
        removeToken(xmlCursor);
        XmlCursor xmlCursorNewCursor = xml.newCursor();
        if (xmlCursorNewCursor.currentTokenType().isStartdoc()) {
            xmlCursorNewCursor.toFirstContentToken();
        }
        moveSrcToDest(xmlCursorNewCursor, xmlCursor, false);
        if (!xmlCursor.toPrevSibling()) {
            xmlCursor.toPrevToken();
        }
        xmlCursor.setBookmark(new XScriptAnnotation(xmlCursor));
        xmlCursor.toEndToken();
        xmlCursor.toNextToken();
        xmlCursorNewCursor.dispose();
    }

    private boolean doPut(XMLName xMLName, XML xml, XMLObjectImpl xMLObjectImpl) {
        XML xmlMakeXmlFromString;
        XmlCursor xmlCursorNewCursor = xml.newCursor();
        try {
            try {
                int length = xMLObjectImpl.length();
                for (int i = 0; i < length; i++) {
                    if (xMLObjectImpl instanceof XMLList) {
                        xmlMakeXmlFromString = ((XMLList) xMLObjectImpl).item(i);
                    } else {
                        xmlMakeXmlFromString = (XML) xMLObjectImpl;
                    }
                    XmlCursor.TokenType tokenType = xmlMakeXmlFromString.tokenType();
                    if (tokenType == XmlCursor.TokenType.ATTR || tokenType == XmlCursor.TokenType.TEXT) {
                        xmlMakeXmlFromString = makeXmlFromString(this.lib, xMLName, xmlMakeXmlFromString.toString());
                    }
                    if (i == 0) {
                        replace(xmlCursorNewCursor, xmlMakeXmlFromString);
                    } else {
                        insertChild(xmlCursorNewCursor, xmlMakeXmlFromString);
                    }
                }
                xmlCursorNewCursor.dispose();
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                throw ScriptRuntime.typeError(e.getMessage());
            }
        } catch (Throwable th) {
            xmlCursorNewCursor.dispose();
            throw th;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.mozilla.javascript.EcmaError */
    private XML makeXmlFromString(XMLLibImpl xMLLibImpl, XMLName xMLName, String str) throws EcmaError {
        try {
            return createTextElement(xMLLibImpl, new javax.xml.namespace.QName(xMLName.uri(), xMLName.localName()), str);
        } catch (Exception e) {
            throw ScriptRuntime.typeError(e.getMessage());
        }
    }

    private XMLList matchAttributes(XMLName xMLName) {
        XMLList xMLList = new XMLList(this.lib);
        XmlCursor xmlCursorNewCursor = newCursor();
        if (xmlCursorNewCursor.currentTokenType().isStartdoc()) {
            xmlCursorNewCursor.toFirstContentToken();
        }
        if (xmlCursorNewCursor.isStart() && xmlCursorNewCursor.toFirstAttribute()) {
            do {
                if (qnameMatches(xMLName, xmlCursorNewCursor.getName())) {
                    xMLList.addToList(createAttributeObject(xmlCursorNewCursor));
                }
            } while (xmlCursorNewCursor.toNextAttribute());
        }
        xmlCursorNewCursor.dispose();
        return xMLList;
    }

    private XML createAttributeObject(XmlCursor xmlCursor) {
        if (xmlCursor.currentTokenType().isAttr()) {
            return createAttributeXML(this.lib, xmlCursor);
        }
        return null;
    }

    public String getClassName() {
        return "XML";
    }

    public Object get(int i, Scriptable scriptable) {
        return i == 0 ? this : Scriptable.NOT_FOUND;
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    boolean hasXMLProperty(XMLName xMLName) {
        return getPropertyList(xMLName).length() > 0;
    }

    public Object[] getIds() {
        if (this.prototypeFlag) {
            return new Object[0];
        }
        return new Object[]{new Integer(0)};
    }

    public Object[] getIdsForDebug() {
        return getIds();
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    Object getXMLProperty(XMLName xMLName) {
        return getPropertyList(xMLName);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.mozilla.javascript.EcmaError */
    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    void putXMLProperty(XMLName xMLName, Object obj) throws EcmaError {
        XMLObjectImpl xMLObjectImplMakeXmlFromString;
        if (this.prototypeFlag) {
            return;
        }
        if (obj == null) {
            obj = "null";
        } else if (obj instanceof Undefined) {
            obj = "undefined";
        }
        if (xMLName.isAttributeName()) {
            setAttribute(xMLName, obj);
            return;
        }
        if (xMLName.uri() == null && xMLName.localName().equals(Marker.ANY_MARKER)) {
            setChildren(obj);
            return;
        }
        if (obj instanceof XMLObjectImpl) {
            xMLObjectImplMakeXmlFromString = (XMLObjectImpl) obj;
            if ((xMLObjectImplMakeXmlFromString instanceof XML) && ((XML) xMLObjectImplMakeXmlFromString).tokenType() == XmlCursor.TokenType.ATTR) {
                xMLObjectImplMakeXmlFromString = makeXmlFromString(this.lib, xMLName, xMLObjectImplMakeXmlFromString.toString());
            }
            if (xMLObjectImplMakeXmlFromString instanceof XMLList) {
                for (int i = 0; i < xMLObjectImplMakeXmlFromString.length(); i++) {
                    XMLList xMLList = (XMLList) xMLObjectImplMakeXmlFromString;
                    XML xmlItem = xMLList.item(i);
                    if (xmlItem.tokenType() == XmlCursor.TokenType.ATTR) {
                        xMLList.replace(i, makeXmlFromString(this.lib, xMLName, xmlItem.toString()));
                    }
                }
            }
        } else {
            xMLObjectImplMakeXmlFromString = makeXmlFromString(this.lib, xMLName, ScriptRuntime.toString(obj));
        }
        XMLList propertyList = getPropertyList(xMLName);
        if (propertyList.length() == 0) {
            appendChild(xMLObjectImplMakeXmlFromString);
            return;
        }
        for (int i2 = 1; i2 < propertyList.length(); i2++) {
            removeChild(propertyList.item(i2).childIndex());
        }
        doPut(xMLName, propertyList.item(0), xMLObjectImplMakeXmlFromString);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.mozilla.javascript.EcmaError */
    public void put(int i, Scriptable scriptable, Object obj) throws EcmaError {
        throw ScriptRuntime.typeError("Assignment to indexed XML is not allowed");
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    void deleteXMLProperty(XMLName xMLName) {
        if (!xMLName.isDescendants() && xMLName.isAttributeName()) {
            XmlCursor xmlCursorNewCursor = newCursor();
            if (xMLName.localName().equals(Marker.ANY_MARKER)) {
                if (xmlCursorNewCursor.toFirstAttribute()) {
                    while (xmlCursorNewCursor.currentTokenType().isAttr()) {
                        xmlCursorNewCursor.removeXml();
                    }
                }
            } else {
                xmlCursorNewCursor.removeAttribute(new javax.xml.namespace.QName(xMLName.uri(), xMLName.localName()));
            }
            xmlCursorNewCursor.dispose();
            return;
        }
        getPropertyList(xMLName).remove();
    }

    public void delete(int i) {
        if (i == 0) {
            remove();
        }
    }

    protected XScriptAnnotation getAnnotation() {
        return this._anno;
    }

    protected void changeNS(String str, String str2) {
        XmlCursor xmlCursorNewCursor = newCursor();
        while (xmlCursorNewCursor.toParent()) {
        }
        XmlCursor.TokenType tokenTypeCurrentTokenType = xmlCursorNewCursor.currentTokenType();
        if (tokenTypeCurrentTokenType.isStartdoc()) {
            tokenTypeCurrentTokenType = xmlCursorNewCursor.toFirstContentToken();
        }
        if (tokenTypeCurrentTokenType.isStart()) {
            do {
                if (tokenTypeCurrentTokenType.isStart() || tokenTypeCurrentTokenType.isAttr() || tokenTypeCurrentTokenType.isNamespace()) {
                    javax.xml.namespace.QName name = xmlCursorNewCursor.getName();
                    if (str.equals(name.getNamespaceURI())) {
                        xmlCursorNewCursor.setName(new javax.xml.namespace.QName(str2, name.getLocalPart()));
                    }
                }
                tokenTypeCurrentTokenType = xmlCursorNewCursor.toNextToken();
                if (tokenTypeCurrentTokenType.isEnddoc()) {
                    break;
                }
            } while (!tokenTypeCurrentTokenType.isNone());
        }
        xmlCursorNewCursor.dispose();
    }

    void remove() {
        XmlCursor xmlCursorNewCursor = newCursor();
        if (xmlCursorNewCursor.currentTokenType().isStartdoc()) {
            for (XmlCursor.TokenType firstContentToken = xmlCursorNewCursor.toFirstContentToken(); !firstContentToken.isEnd() && !firstContentToken.isEnddoc(); firstContentToken = xmlCursorNewCursor.currentTokenType()) {
                removeToken(xmlCursorNewCursor);
            }
        } else {
            removeToken(xmlCursorNewCursor);
        }
        xmlCursorNewCursor.dispose();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.mozilla.javascript.EcmaError */
    void replaceAll(XML xml) throws EcmaError {
        XmlCursor xmlCursorNewCursor = newCursor();
        replace(xmlCursorNewCursor, xml);
        this._anno = xml._anno;
        xmlCursorNewCursor.dispose();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.mozilla.javascript.EcmaError */
    void setAttribute(XMLName xMLName, Object obj) throws EcmaError {
        if (xMLName.uri() == null && xMLName.localName().equals(Marker.ANY_MARKER)) {
            throw ScriptRuntime.typeError("@* assignment not supported.");
        }
        XmlCursor xmlCursorNewCursor = newCursor();
        String string = ScriptRuntime.toString(obj);
        if (xmlCursorNewCursor.currentTokenType().isStartdoc()) {
            xmlCursorNewCursor.toFirstContentToken();
        }
        try {
            javax.xml.namespace.QName qName = new javax.xml.namespace.QName(xMLName.uri(), xMLName.localName());
            if (!xmlCursorNewCursor.setAttributeText(qName, string)) {
                if (xmlCursorNewCursor.currentTokenType().isStart()) {
                    xmlCursorNewCursor.toNextToken();
                }
                xmlCursorNewCursor.insertAttributeWithValue(qName, string);
            }
            xmlCursorNewCursor.dispose();
        } catch (Exception e) {
            throw ScriptRuntime.typeError(e.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0090 A[SYNTHETIC] */
    private XMLList allChildNodes(String str) {
        XMLList xMLList = new XMLList(this.lib);
        XmlCursor xmlCursorNewCursor = newCursor();
        XmlCursor.TokenType tokenTypeCurrentTokenType = xmlCursorNewCursor.currentTokenType();
        javax.xml.namespace.QName qName = new javax.xml.namespace.QName(str, Marker.ANY_MARKER);
        if (tokenTypeCurrentTokenType.isStartdoc()) {
            tokenTypeCurrentTokenType = xmlCursorNewCursor.toFirstContentToken();
        }
        if (tokenTypeCurrentTokenType.isContainer()) {
            for (XmlCursor.TokenType firstContentToken = xmlCursorNewCursor.toFirstContentToken(); !firstContentToken.isEnd(); firstContentToken = xmlCursorNewCursor.toNextToken()) {
                if (!firstContentToken.isStart()) {
                    xMLList.addToList(findAnnotation(xmlCursorNewCursor));
                } else {
                    if (str == null || str.length() == 0 || str.equals(Marker.ANY_MARKER) || xmlCursorNewCursor.getName().getNamespaceURI().equals(str)) {
                        xMLList.addToList(findAnnotation(xmlCursorNewCursor));
                        if (qName != null) {
                            if (qName.getLocalPart().equals(Marker.ANY_MARKER)) {
                                qName = xmlCursorNewCursor.getName();
                            } else if (!qName.getLocalPart().equals(xmlCursorNewCursor.getName().getLocalPart())) {
                            }
                        }
                    }
                    if (firstContentToken.isStart()) {
                        xmlCursorNewCursor.toEndToken();
                    }
                }
                qName = null;
                if (firstContentToken.isStart()) {
                    xmlCursorNewCursor.toEndToken();
                }
            }
        }
        xmlCursorNewCursor.dispose();
        xMLList.setTargets(this, qName);
        return xMLList;
    }

    private XMLList matchDescendantAttributes(XMLName xMLName) {
        XMLList xMLList = new XMLList(this.lib);
        XmlCursor xmlCursorNewCursor = newCursor();
        XmlCursor.TokenType tokenTypeCurrentTokenType = xmlCursorNewCursor.currentTokenType();
        xMLList.setTargets(this, null);
        if (tokenTypeCurrentTokenType.isStartdoc()) {
            tokenTypeCurrentTokenType = xmlCursorNewCursor.toFirstContentToken();
        }
        if (tokenTypeCurrentTokenType.isContainer()) {
            int i = 1;
            while (i > 0) {
                XmlCursor.TokenType nextToken = xmlCursorNewCursor.toNextToken();
                if (nextToken.isAttr() && qnameMatches(xMLName, xmlCursorNewCursor.getName())) {
                    xMLList.addToList(findAnnotation(xmlCursorNewCursor));
                }
                if (nextToken.isStart()) {
                    i++;
                } else if (nextToken.isEnd()) {
                    i--;
                } else if (nextToken.isEnddoc()) {
                    break;
                }
            }
        }
        xmlCursorNewCursor.dispose();
        return xMLList;
    }

    private XMLList matchDescendantChildren(XMLName xMLName) {
        XMLList xMLList = new XMLList(this.lib);
        XmlCursor xmlCursorNewCursor = newCursor();
        XmlCursor.TokenType tokenTypeCurrentTokenType = xmlCursorNewCursor.currentTokenType();
        xMLList.setTargets(this, null);
        if (tokenTypeCurrentTokenType.isStartdoc()) {
            tokenTypeCurrentTokenType = xmlCursorNewCursor.toFirstContentToken();
        }
        if (tokenTypeCurrentTokenType.isContainer()) {
            int i = 1;
            while (i > 0) {
                XmlCursor.TokenType nextToken = xmlCursorNewCursor.toNextToken();
                if (!nextToken.isAttr() && !nextToken.isEnd() && !nextToken.isEnddoc()) {
                    if (!nextToken.isStart() && !nextToken.isProcinst()) {
                        if (xMLName.localName().equals(Marker.ANY_MARKER)) {
                            xMLList.addToList(findAnnotation(xmlCursorNewCursor));
                        }
                    } else if (qnameMatches(xMLName, xmlCursorNewCursor.getName())) {
                        xMLList.addToList(findAnnotation(xmlCursorNewCursor));
                    }
                }
                if (nextToken.isStart()) {
                    i++;
                } else if (nextToken.isEnd()) {
                    i--;
                } else if (nextToken.isEnddoc()) {
                    break;
                }
            }
        }
        xmlCursorNewCursor.dispose();
        return xMLList;
    }

    private XMLList matchChildren(XmlCursor.TokenType tokenType) {
        return matchChildren(tokenType, XMLName.formStar());
    }

    private XMLList matchChildren(XmlCursor.TokenType tokenType, XMLName xMLName) {
        XMLList xMLList = new XMLList(this.lib);
        XmlCursor xmlCursorNewCursor = newCursor();
        XmlCursor.TokenType tokenTypeCurrentTokenType = xmlCursorNewCursor.currentTokenType();
        javax.xml.namespace.QName qName = new javax.xml.namespace.QName(xMLName.uri(), xMLName.localName());
        if (tokenTypeCurrentTokenType.isStartdoc()) {
            tokenTypeCurrentTokenType = xmlCursorNewCursor.toFirstContentToken();
        }
        if (tokenTypeCurrentTokenType.isContainer()) {
            for (XmlCursor.TokenType firstContentToken = xmlCursorNewCursor.toFirstContentToken(); !firstContentToken.isEnd(); firstContentToken = xmlCursorNewCursor.toNextToken()) {
                if (firstContentToken == tokenType) {
                    if (!firstContentToken.isStart() && !firstContentToken.isProcinst()) {
                        xMLList.addToList(findAnnotation(xmlCursorNewCursor));
                    } else if (qnameMatches(xMLName, xmlCursorNewCursor.getName())) {
                        xMLList.addToList(findAnnotation(xmlCursorNewCursor));
                        if (qName != null) {
                            if (qName.getLocalPart().equals(Marker.ANY_MARKER)) {
                                qName = xmlCursorNewCursor.getName();
                            } else if (!qName.getLocalPart().equals(xmlCursorNewCursor.getName().getLocalPart())) {
                            }
                        }
                    }
                    qName = null;
                }
                if (firstContentToken.isStart()) {
                    xmlCursorNewCursor.toEndToken();
                }
            }
        }
        xmlCursorNewCursor.dispose();
        if (tokenType == XmlCursor.TokenType.START) {
            xMLList.setTargets(this, qName);
        }
        return xMLList;
    }

    private boolean qnameMatches(XMLName xMLName, javax.xml.namespace.QName qName) {
        if (xMLName.uri() == null || xMLName.uri().equals(qName.getNamespaceURI())) {
            return xMLName.localName().equals(Marker.ANY_MARKER) || xMLName.localName().equals(qName.getLocalPart());
        }
        return false;
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    XML addNamespace(Namespace namespace) {
        String strPrefix = namespace.prefix();
        if (strPrefix == null) {
            return this;
        }
        XmlCursor xmlCursorNewCursor = newCursor();
        try {
            if (!xmlCursorNewCursor.isContainer()) {
                return this;
            }
            if (xmlCursorNewCursor.getName().getNamespaceURI().equals("") && strPrefix.equals("")) {
                return this;
            }
            String str = (String) NamespaceHelper.getAllNamespaces(this.lib, xmlCursorNewCursor).get(strPrefix);
            if (str != null) {
                if (str.equals(namespace.uri())) {
                    return this;
                }
                xmlCursorNewCursor.push();
                while (xmlCursorNewCursor.toNextToken().isAnyAttr()) {
                    if (xmlCursorNewCursor.isNamespace() && xmlCursorNewCursor.getName().getLocalPart().equals(strPrefix)) {
                        xmlCursorNewCursor.removeXml();
                        break;
                    }
                }
                xmlCursorNewCursor.pop();
            }
            xmlCursorNewCursor.toNextToken();
            xmlCursorNewCursor.insertNamespace(strPrefix, namespace.uri());
            return this;
        } finally {
            xmlCursorNewCursor.dispose();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.mozilla.javascript.EcmaError */
    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    XML appendChild(Object obj) throws EcmaError {
        XmlCursor xmlCursorNewCursor = newCursor();
        if (xmlCursorNewCursor.isStartdoc()) {
            xmlCursorNewCursor.toFirstContentToken();
        }
        if (xmlCursorNewCursor.isStart()) {
            xmlCursorNewCursor.toEndToken();
        }
        insertChild(xmlCursorNewCursor, obj);
        xmlCursorNewCursor.dispose();
        return this;
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    XMLList attribute(XMLName xMLName) {
        return matchAttributes(xMLName);
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    XMLList attributes() {
        return matchAttributes(XMLName.formStar());
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    XMLList child(long j) {
        XMLList xMLList = new XMLList(this.lib);
        xMLList.setTargets(this, null);
        xMLList.addToList(getXmlChild(j));
        return xMLList;
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    XMLList child(XMLName xMLName) {
        if (xMLName == null) {
            return new XMLList(this.lib);
        }
        if (xMLName.localName().equals(Marker.ANY_MARKER)) {
            return allChildNodes(xMLName.uri());
        }
        return matchChildren(XmlCursor.TokenType.START, xMLName);
    }

    XML getXmlChild(long j) {
        XmlCursor xmlCursorNewCursor = newCursor();
        XML xmlCreateXML = moveToChild(xmlCursorNewCursor, j, false, true) ? createXML(this.lib, xmlCursorNewCursor) : null;
        xmlCursorNewCursor.dispose();
        return xmlCreateXML;
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    int childIndex() {
        XmlCursor xmlCursorNewCursor = newCursor();
        XmlCursor.TokenType tokenTypeCurrentTokenType = xmlCursorNewCursor.currentTokenType();
        int i = 0;
        while (true) {
            if (tokenTypeCurrentTokenType.isText()) {
                i++;
                if (!xmlCursorNewCursor.toPrevSibling()) {
                    break;
                }
                tokenTypeCurrentTokenType = xmlCursorNewCursor.currentTokenType();
            } else if (tokenTypeCurrentTokenType.isStart()) {
                if (!xmlCursorNewCursor.toPrevToken().isEnd()) {
                    break;
                }
                xmlCursorNewCursor.toNextToken();
                if (!xmlCursorNewCursor.toPrevSibling()) {
                    break;
                }
                i++;
                tokenTypeCurrentTokenType = xmlCursorNewCursor.currentTokenType();
            } else {
                if (!tokenTypeCurrentTokenType.isComment() && !tokenTypeCurrentTokenType.isProcinst()) {
                    break;
                }
                xmlCursorNewCursor.toPrevToken();
                tokenTypeCurrentTokenType = xmlCursorNewCursor.currentTokenType();
            }
        }
        if (xmlCursorNewCursor.currentTokenType().isStartdoc()) {
            i = -1;
        }
        xmlCursorNewCursor.dispose();
        return i;
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    XMLList children() {
        return allChildNodes(null);
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    XMLList comments() {
        return matchChildren(XmlCursor.TokenType.COMMENT);
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    boolean contains(Object obj) {
        if (obj instanceof XML) {
            return equivalentXml(obj);
        }
        return false;
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    Object copy() {
        XmlCursor xmlCursorNewCursor = newCursor();
        if (xmlCursorNewCursor.isStartdoc()) {
            xmlCursorNewCursor.toFirstContentToken();
        }
        XML xmlCreateEmptyXML = createEmptyXML(this.lib);
        XmlCursor xmlCursorNewCursor2 = xmlCreateEmptyXML.newCursor();
        xmlCursorNewCursor2.toFirstContentToken();
        xmlCursorNewCursor.copyXml(xmlCursorNewCursor2);
        xmlCursorNewCursor2.dispose();
        xmlCursorNewCursor.dispose();
        return xmlCreateEmptyXML;
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    XMLList descendants(XMLName xMLName) {
        if (xMLName.isAttributeName()) {
            return matchDescendantAttributes(xMLName);
        }
        return matchDescendantChildren(xMLName);
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    Object[] inScopeNamespaces() {
        XmlCursor xmlCursorNewCursor = newCursor();
        Object[] objArrInScopeNamespaces = NamespaceHelper.inScopeNamespaces(this.lib, xmlCursorNewCursor);
        xmlCursorNewCursor.dispose();
        return objArrInScopeNamespaces;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.mozilla.javascript.EcmaError */
    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    XML insertChildAfter(Object obj, Object obj2) throws EcmaError {
        if (obj == null) {
            prependChild(obj2);
            return this;
        }
        if (obj instanceof XML) {
            insertChild((XML) obj, obj2, 1);
        }
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.mozilla.javascript.EcmaError */
    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    XML insertChildBefore(Object obj, Object obj2) throws EcmaError {
        if (obj == null) {
            appendChild(obj2);
            return this;
        }
        if (obj instanceof XML) {
            insertChild((XML) obj, obj2, 2);
        }
        return this;
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    boolean hasOwnProperty(XMLName xMLName) {
        if (this.prototypeFlag) {
            return findPrototypeId(xMLName.localName()) != 0;
        }
        return getPropertyList(xMLName).length() > 0;
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    boolean hasComplexContent() {
        return !hasSimpleContent();
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    boolean hasSimpleContent() {
        XmlCursor xmlCursorNewCursor = newCursor();
        if (xmlCursorNewCursor.isAttr() || xmlCursorNewCursor.isText()) {
            return true;
        }
        if (xmlCursorNewCursor.isStartdoc()) {
            xmlCursorNewCursor.toFirstContentToken();
        }
        boolean z = !xmlCursorNewCursor.toFirstChild();
        xmlCursorNewCursor.dispose();
        return z;
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    String localName() {
        XmlCursor xmlCursorNewCursor = newCursor();
        if (xmlCursorNewCursor.isStartdoc()) {
            xmlCursorNewCursor.toFirstContentToken();
        }
        String localPart = (xmlCursorNewCursor.isStart() || xmlCursorNewCursor.isAttr() || xmlCursorNewCursor.isProcinst()) ? xmlCursorNewCursor.getName().getLocalPart() : null;
        xmlCursorNewCursor.dispose();
        return localPart;
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    QName name() {
        QName qName;
        XmlCursor xmlCursorNewCursor = newCursor();
        if (xmlCursorNewCursor.isStartdoc()) {
            xmlCursorNewCursor.toFirstContentToken();
        }
        if (xmlCursorNewCursor.isStart() || xmlCursorNewCursor.isAttr() || xmlCursorNewCursor.isProcinst()) {
            javax.xml.namespace.QName name = xmlCursorNewCursor.getName();
            if (xmlCursorNewCursor.isProcinst()) {
                qName = new QName(this.lib, "", name.getLocalPart(), "");
            } else {
                qName = new QName(this.lib, name.getNamespaceURI(), name.getLocalPart(), name.getPrefix());
            }
        } else {
            qName = null;
        }
        xmlCursorNewCursor.dispose();
        return qName;
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    Object namespace(String str) {
        Object namespace;
        XmlCursor xmlCursorNewCursor = newCursor();
        if (xmlCursorNewCursor.isStartdoc()) {
            xmlCursorNewCursor.toFirstContentToken();
        }
        if (str == null) {
            if (xmlCursorNewCursor.isStart() || xmlCursorNewCursor.isAttr()) {
                Object[] objArrInScopeNamespaces = NamespaceHelper.inScopeNamespaces(this.lib, xmlCursorNewCursor);
                XmlCursor xmlCursorNewCursor2 = newCursor();
                if (xmlCursorNewCursor2.isStartdoc()) {
                    xmlCursorNewCursor2.toFirstContentToken();
                }
                namespace = NamespaceHelper.getNamespace(this.lib, xmlCursorNewCursor2, objArrInScopeNamespaces);
                xmlCursorNewCursor2.dispose();
            } else {
                namespace = null;
            }
        } else {
            String str2 = (String) NamespaceHelper.getAllNamespaces(this.lib, xmlCursorNewCursor).get(str);
            namespace = str2 == null ? Undefined.instance : new Namespace(this.lib, str, str2);
        }
        xmlCursorNewCursor.dispose();
        return namespace;
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    Object[] namespaceDeclarations() {
        XmlCursor xmlCursorNewCursor = newCursor();
        Object[] objArrNamespaceDeclarations = NamespaceHelper.namespaceDeclarations(this.lib, xmlCursorNewCursor);
        xmlCursorNewCursor.dispose();
        return objArrNamespaceDeclarations;
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    Object nodeKind() {
        XmlCursor.TokenType tokenType = tokenType();
        if (tokenType == XmlCursor.TokenType.ATTR) {
            return "attribute";
        }
        if (tokenType == XmlCursor.TokenType.TEXT) {
            return "text";
        }
        if (tokenType == XmlCursor.TokenType.COMMENT) {
            return "comment";
        }
        if (tokenType == XmlCursor.TokenType.PROCINST) {
            return "processing-instruction";
        }
        return tokenType == XmlCursor.TokenType.START ? "element" : "text";
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    void normalize() {
        XmlCursor xmlCursorNewCursor = newCursor();
        XmlCursor.TokenType tokenTypeCurrentTokenType = xmlCursorNewCursor.currentTokenType();
        if (tokenTypeCurrentTokenType.isStartdoc()) {
            tokenTypeCurrentTokenType = xmlCursorNewCursor.toFirstContentToken();
        }
        if (tokenTypeCurrentTokenType.isContainer()) {
            int i = 1;
            String str = null;
            while (i > 0) {
                XmlCursor.TokenType nextToken = xmlCursorNewCursor.toNextToken();
                if (nextToken == XmlCursor.TokenType.TEXT) {
                    String strTrim = xmlCursorNewCursor.getChars().trim();
                    if (strTrim.trim().length() == 0) {
                        removeToken(xmlCursorNewCursor);
                        xmlCursorNewCursor.toPrevToken();
                    } else if (str == null) {
                        str = strTrim;
                    } else {
                        xmlCursorNewCursor.toPrevToken();
                        removeToken(xmlCursorNewCursor);
                        removeToken(xmlCursorNewCursor);
                        xmlCursorNewCursor.insertChars(str + strTrim);
                    }
                } else {
                    str = null;
                }
                if (nextToken.isStart()) {
                    i++;
                } else if (nextToken.isEnd()) {
                    i--;
                } else if (nextToken.isEnddoc()) {
                    break;
                }
            }
        }
        xmlCursorNewCursor.dispose();
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    Object parent() {
        Object fromAnnotation;
        XmlCursor xmlCursorNewCursor = newCursor();
        if (xmlCursorNewCursor.isStartdoc() || !xmlCursorNewCursor.toParent() || xmlCursorNewCursor.isStartdoc()) {
            fromAnnotation = Undefined.instance;
        } else {
            fromAnnotation = getFromAnnotation(this.lib, findAnnotation(xmlCursorNewCursor));
        }
        xmlCursorNewCursor.dispose();
        return fromAnnotation;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.mozilla.javascript.EcmaError */
    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    XML prependChild(Object obj) throws EcmaError {
        XmlCursor xmlCursorNewCursor = newCursor();
        if (xmlCursorNewCursor.isStartdoc()) {
            xmlCursorNewCursor.toFirstContentToken();
        }
        xmlCursorNewCursor.toFirstContentToken();
        insertChild(xmlCursorNewCursor, obj);
        xmlCursorNewCursor.dispose();
        return this;
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    Object processingInstructions(XMLName xMLName) {
        return matchChildren(XmlCursor.TokenType.PROCINST, xMLName);
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    boolean propertyIsEnumerable(Object obj) {
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue() == 0;
        }
        if (obj instanceof Number) {
            double dDoubleValue = ((Number) obj).doubleValue();
            return dDoubleValue == 0.0d && 1.0d / dDoubleValue > 0.0d;
        }
        return ScriptRuntime.toString(obj).equals("0");
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    XML removeNamespace(Namespace namespace) {
        XmlCursor xmlCursorNewCursor = newCursor();
        try {
            if (xmlCursorNewCursor.isStartdoc()) {
                xmlCursorNewCursor.toFirstContentToken();
            }
            if (!xmlCursorNewCursor.isStart()) {
                return this;
            }
            String strPrefix = namespace.prefix();
            String strUri = namespace.uri();
            HashMap map = new HashMap();
            int i = 1;
            while (true) {
                if (xmlCursorNewCursor.isEnd() && i == 0) {
                    return this;
                }
                if (xmlCursorNewCursor.isStart()) {
                    map.clear();
                    NamespaceHelper.getNamespaces(xmlCursorNewCursor, map);
                    ObjArray objArray = new ObjArray();
                    for (Map.Entry entry : map.entrySet()) {
                        objArray.add(new Namespace(this.lib, (String) entry.getKey(), (String) entry.getValue()));
                    }
                    objArray.add(new Namespace(this.lib, strUri));
                    Object[] array = objArray.toArray();
                    Namespace namespace2 = NamespaceHelper.getNamespace(this.lib, xmlCursorNewCursor, array);
                    if (strUri.equals(namespace2.uri()) && (strPrefix == null || strPrefix.equals(namespace2.prefix()))) {
                        return this;
                    }
                    xmlCursorNewCursor.push();
                    for (boolean firstAttribute = xmlCursorNewCursor.toFirstAttribute(); firstAttribute; firstAttribute = xmlCursorNewCursor.toNextAttribute()) {
                        Namespace namespace3 = NamespaceHelper.getNamespace(this.lib, xmlCursorNewCursor, array);
                        if (strUri.equals(namespace3.uri()) && (strPrefix == null || strPrefix.equals(namespace3.prefix()))) {
                            return this;
                        }
                    }
                    xmlCursorNewCursor.pop();
                    if (strPrefix == null) {
                        for (Map.Entry entry2 : map.entrySet()) {
                            if (entry2.getValue().equals(strUri)) {
                                NamespaceHelper.removeNamespace(xmlCursorNewCursor, (String) entry2.getKey());
                            }
                        }
                    } else if (strUri.equals(map.get(strPrefix))) {
                        NamespaceHelper.removeNamespace(xmlCursorNewCursor, String.valueOf(strPrefix));
                    }
                }
                int iIntValue = xmlCursorNewCursor.toNextToken().intValue();
                if (iIntValue == 3) {
                    i++;
                } else if (iIntValue == 4) {
                    i--;
                }
            }
        } finally {
            xmlCursorNewCursor.dispose();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.mozilla.javascript.EcmaError */
    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    XML replace(long j, Object obj) throws EcmaError {
        XMLList xMLListChild = child(j);
        if (xMLListChild.length() > 0) {
            insertChildAfter(xMLListChild.item(0), obj);
            removeChild(j);
        }
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.mozilla.javascript.EcmaError */
    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    XML replace(XMLName xMLName, Object obj) throws EcmaError {
        putXMLProperty(xMLName, obj);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.mozilla.javascript.EcmaError */
    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    XML setChildren(Object obj) throws EcmaError {
        getPropertyList(XMLName.formStar()).remove();
        appendChild(obj);
        return this;
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    void setLocalName(String str) {
        XmlCursor xmlCursorNewCursor = newCursor();
        try {
            if (xmlCursorNewCursor.isStartdoc()) {
                xmlCursorNewCursor.toFirstContentToken();
            }
            if (!xmlCursorNewCursor.isText() && !xmlCursorNewCursor.isComment()) {
                javax.xml.namespace.QName name = xmlCursorNewCursor.getName();
                xmlCursorNewCursor.setName(new javax.xml.namespace.QName(name.getNamespaceURI(), str, name.getPrefix()));
            }
        } finally {
            xmlCursorNewCursor.dispose();
        }
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    void setName(QName qName) {
        XmlCursor xmlCursorNewCursor = newCursor();
        try {
            if (xmlCursorNewCursor.isStartdoc()) {
                xmlCursorNewCursor.toFirstContentToken();
            }
            if (!xmlCursorNewCursor.isText() && !xmlCursorNewCursor.isComment()) {
                if (xmlCursorNewCursor.isProcinst()) {
                    xmlCursorNewCursor.setName(new javax.xml.namespace.QName(qName.localName()));
                } else {
                    String strPrefix = qName.prefix();
                    if (strPrefix == null) {
                        strPrefix = "";
                    }
                    xmlCursorNewCursor.setName(new javax.xml.namespace.QName(qName.uri(), qName.localName(), strPrefix));
                }
            }
        } finally {
            xmlCursorNewCursor.dispose();
        }
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    void setNamespace(Namespace namespace) {
        XmlCursor xmlCursorNewCursor = newCursor();
        try {
            if (xmlCursorNewCursor.isStartdoc()) {
                xmlCursorNewCursor.toFirstContentToken();
            }
            if (!xmlCursorNewCursor.isText() && !xmlCursorNewCursor.isComment() && !xmlCursorNewCursor.isProcinst()) {
                String strPrefix = namespace.prefix();
                if (strPrefix == null) {
                    strPrefix = "";
                }
                xmlCursorNewCursor.setName(new javax.xml.namespace.QName(namespace.uri(), localName(), strPrefix));
            }
        } finally {
            xmlCursorNewCursor.dispose();
        }
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    XMLList text() {
        return matchChildren(XmlCursor.TokenType.TEXT);
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    public String toString() {
        XmlCursor xmlCursorNewCursor = newCursor();
        if (xmlCursorNewCursor.isStartdoc()) {
            xmlCursorNewCursor.toFirstContentToken();
        }
        if (xmlCursorNewCursor.isText()) {
            return xmlCursorNewCursor.getChars();
        }
        if (xmlCursorNewCursor.isStart() && hasSimpleContent()) {
            return xmlCursorNewCursor.getTextValue();
        }
        return toXMLString(0);
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    String toSource(int i) {
        return toXMLString(i);
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    String toXMLString(int i) {
        String strDumpNode;
        XmlCursor xmlCursorNewCursor = newCursor();
        if (xmlCursorNewCursor.isStartdoc()) {
            xmlCursorNewCursor.toFirstContentToken();
        }
        try {
            if (xmlCursorNewCursor.isText()) {
                strDumpNode = xmlCursorNewCursor.getChars();
            } else if (xmlCursorNewCursor.isAttr()) {
                strDumpNode = xmlCursorNewCursor.getTextValue();
            } else if (xmlCursorNewCursor.isComment() || xmlCursorNewCursor.isProcinst()) {
                strDumpNode = dumpNode(xmlCursorNewCursor, getOptions());
                if (strDumpNode.startsWith("<xml-fragment>")) {
                    strDumpNode = strDumpNode.substring("<xml-fragment>".length());
                }
                if (strDumpNode.endsWith("</xml-fragment>")) {
                    strDumpNode = strDumpNode.substring(0, strDumpNode.length() - "</xml-fragment>".length());
                }
            } else {
                strDumpNode = dumpNode(xmlCursorNewCursor, getOptions());
            }
            return strDumpNode;
        } finally {
            xmlCursorNewCursor.dispose();
        }
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    boolean equivalentXml(Object obj) {
        if (obj instanceof XML) {
            XML xml = (XML) obj;
            XmlCursor.TokenType tokenType = tokenType();
            XmlCursor.TokenType tokenType2 = xml.tokenType();
            if (tokenType == XmlCursor.TokenType.ATTR || tokenType2 == XmlCursor.TokenType.ATTR || tokenType == XmlCursor.TokenType.TEXT || tokenType2 == XmlCursor.TokenType.TEXT) {
                return toString().equals(xml.toString());
            }
            XmlCursor xmlCursorNewCursor = newCursor();
            XmlCursor xmlCursorNewCursor2 = xml.newCursor();
            boolean zNodesEqual = LogicalEquality.nodesEqual(xmlCursorNewCursor, xmlCursorNewCursor2);
            xmlCursorNewCursor.dispose();
            xmlCursorNewCursor2.dispose();
            return zNodesEqual;
        }
        if (obj instanceof XMLList) {
            XMLList xMLList = (XMLList) obj;
            if (xMLList.length() == 1) {
                return equivalentXml(xMLList.getXmlFromAnnotation(0));
            }
        } else if (hasSimpleContent()) {
            return toString().equals(ScriptRuntime.toString(obj));
        }
        return false;
    }

    XMLList getPropertyList(XMLName xMLName) {
        if (xMLName.isDescendants()) {
            return descendants(xMLName);
        }
        if (xMLName.isAttributeName()) {
            return attribute(xMLName);
        }
        return child(xMLName);
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    protected Object jsConstructor(Context context, boolean z, Object[] objArr) {
        if (objArr.length == 0) {
            return createFromJS(this.lib, "");
        }
        Object obj = objArr[0];
        return (z || !(obj instanceof XML)) ? createFromJS(this.lib, obj) : obj;
    }

    @Override // org.mozilla.javascript.xml.XMLObject
    public Scriptable getExtraMethodSource(Context context) {
        if (hasSimpleContent()) {
            return ScriptRuntime.toObjectOrNull(context, toString());
        }
        return null;
    }

    @Override // org.mozilla.javascript.xml.impl.xmlbeans.XMLObjectImpl
    XmlObject getXmlObject() {
        XmlCursor xmlCursorNewCursor = newCursor();
        try {
            return xmlCursorNewCursor.getObject();
        } finally {
            xmlCursorNewCursor.dispose();
        }
    }
}
