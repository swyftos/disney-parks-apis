package org.mozilla.javascript.xml.impl.xmlbeans;

import java.io.Serializable;
import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.XmlObject;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.EcmaError;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.Ref;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Undefined;
import org.mozilla.javascript.xml.XMLLib;
import org.mozilla.javascript.xml.XMLObject;
import org.slf4j.Marker;

/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class XMLLibImpl extends XMLLib implements Serializable {
    private static final long serialVersionUID = 1;
    private Scriptable globalScope;
    boolean ignoreComments;
    boolean ignoreProcessingInstructions;
    boolean ignoreWhitespace;
    Namespace namespacePrototype;
    int prettyIndent;
    boolean prettyPrinting;
    QName qnamePrototype;
    XMLList xmlListPrototype;
    XML xmlPrototype;

    private static boolean isNCNameStartChar(int i) {
        if ((i & (-128)) == 0) {
            if (i >= 97) {
                return i <= 122;
            }
            if (i >= 65) {
                return i <= 90 || i == 95;
            }
        } else if ((i & (-8192)) == 0) {
            return (192 <= i && i <= 214) || (216 <= i && i <= 246) || ((248 <= i && i <= 767) || ((880 <= i && i <= 893) || 895 <= i));
        }
        return (8204 <= i && i <= 8205) || (8304 <= i && i <= 8591) || ((11264 <= i && i <= 12271) || ((12289 <= i && i <= 55295) || ((63744 <= i && i <= 64975) || ((65008 <= i && i <= 65533) || (65536 <= i && i <= 983039)))));
    }

    Scriptable globalScope() {
        return this.globalScope;
    }

    private XMLLibImpl(Scriptable scriptable) {
        this.globalScope = scriptable;
        defaultSettings();
    }

    public static void init(Context context, Scriptable scriptable, boolean z) {
        XMLLibImpl xMLLibImpl = new XMLLibImpl(scriptable);
        if (xMLLibImpl.bindToScope(scriptable) == xMLLibImpl) {
            xMLLibImpl.exportToScope(z);
        }
    }

    private void exportToScope(boolean z) {
        this.xmlPrototype = XML.createEmptyXML(this);
        this.xmlListPrototype = new XMLList(this);
        this.namespacePrototype = new Namespace(this, "", "");
        this.qnamePrototype = new QName(this, "", "", "");
        this.xmlPrototype.exportAsJSClass(z);
        this.xmlListPrototype.exportAsJSClass(z);
        this.namespacePrototype.exportAsJSClass(z);
        this.qnamePrototype.exportAsJSClass(z);
    }

    void defaultSettings() {
        this.ignoreComments = true;
        this.ignoreProcessingInstructions = true;
        this.ignoreWhitespace = true;
        this.prettyPrinting = true;
        this.prettyIndent = 2;
    }

    XMLName toAttributeName(Context context, Object obj) {
        String string;
        String strUri = "";
        if (obj instanceof String) {
            string = (String) obj;
        } else {
            if (obj instanceof XMLName) {
                XMLName xMLName = (XMLName) obj;
                if (!xMLName.isAttributeName()) {
                    xMLName.setAttributeName();
                }
                return xMLName;
            }
            if (obj instanceof QName) {
                QName qName = (QName) obj;
                strUri = qName.uri();
                string = qName.localName();
            } else {
                if ((obj instanceof Boolean) || (obj instanceof Number) || obj == Undefined.instance || obj == null) {
                    throw badXMLName(obj);
                }
                string = ScriptRuntime.toString(obj);
            }
        }
        XMLName xMLNameFormProperty = XMLName.formProperty(strUri, string);
        xMLNameFormProperty.setAttributeName();
        return xMLNameFormProperty;
    }

    private static RuntimeException badXMLName(Object obj) {
        String str;
        if (obj instanceof Number) {
            str = "Can not construct XML name from number: ";
        } else if (obj instanceof Boolean) {
            str = "Can not construct XML name from boolean: ";
        } else if (obj == Undefined.instance || obj == null) {
            str = "Can not construct XML name from ";
        } else {
            throw new IllegalArgumentException(obj.toString());
        }
        return ScriptRuntime.typeError(str + ScriptRuntime.toString(obj));
    }

    XMLName toXMLName(Context context, Object obj) {
        if (obj instanceof XMLName) {
            return (XMLName) obj;
        }
        if (obj instanceof QName) {
            QName qName = (QName) obj;
            return XMLName.formProperty(qName.uri(), qName.localName());
        }
        if (obj instanceof String) {
            return toXMLNameFromString(context, (String) obj);
        }
        if ((obj instanceof Boolean) || (obj instanceof Number) || obj == Undefined.instance || obj == null) {
            throw badXMLName(obj);
        }
        return toXMLNameFromString(context, ScriptRuntime.toString(obj));
    }

    XMLName toXMLNameOrIndex(Context context, Object obj) {
        if (obj instanceof XMLName) {
            return (XMLName) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            long jTestUint32String = ScriptRuntime.testUint32String(str);
            if (jTestUint32String >= 0) {
                ScriptRuntime.storeUint32Result(context, jTestUint32String);
                return null;
            }
            return toXMLNameFromString(context, str);
        }
        if (obj instanceof Number) {
            double dDoubleValue = ((Number) obj).doubleValue();
            long j = (long) dDoubleValue;
            if (j == dDoubleValue && 0 <= j && j <= 4294967295L) {
                ScriptRuntime.storeUint32Result(context, j);
                return null;
            }
            throw badXMLName(obj);
        }
        if (obj instanceof QName) {
            QName qName = (QName) obj;
            String strUri = qName.uri();
            if (strUri != null && strUri.length() == 0) {
                long jTestUint32String2 = ScriptRuntime.testUint32String(strUri);
                if (jTestUint32String2 >= 0) {
                    ScriptRuntime.storeUint32Result(context, jTestUint32String2);
                    return null;
                }
            }
            return XMLName.formProperty(strUri, qName.localName());
        }
        if ((obj instanceof Boolean) || obj == Undefined.instance || obj == null) {
            throw badXMLName(obj);
        }
        String string = ScriptRuntime.toString(obj);
        long jTestUint32String3 = ScriptRuntime.testUint32String(string);
        if (jTestUint32String3 >= 0) {
            ScriptRuntime.storeUint32Result(context, jTestUint32String3);
            return null;
        }
        return toXMLNameFromString(context, string);
    }

    XMLName toXMLNameFromString(Context context, String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        int length = str.length();
        if (length != 0) {
            char cCharAt = str.charAt(0);
            if (cCharAt == '*') {
                if (length == 1) {
                    return XMLName.formStar();
                }
            } else if (cCharAt == '@') {
                XMLName xMLNameFormProperty = XMLName.formProperty("", str.substring(1));
                xMLNameFormProperty.setAttributeName();
                return xMLNameFormProperty;
            }
        }
        return XMLName.formProperty(getDefaultNamespaceURI(context), str);
    }

    Namespace constructNamespace(Context context, Object obj) {
        String string;
        String strPrefix;
        if (obj instanceof Namespace) {
            Namespace namespace = (Namespace) obj;
            strPrefix = namespace.prefix();
            string = namespace.uri();
        } else if (obj instanceof QName) {
            QName qName = (QName) obj;
            String strUri = qName.uri();
            if (strUri != null) {
                String strPrefix2 = qName.prefix();
                string = strUri;
                strPrefix = strPrefix2;
            } else {
                string = qName.toString();
            }
        } else {
            string = ScriptRuntime.toString(obj);
            strPrefix = string.length() == 0 ? "" : null;
        }
        return new Namespace(this, strPrefix, string);
    }

    Namespace castToNamespace(Context context, Object obj) {
        if (obj instanceof Namespace) {
            return (Namespace) obj;
        }
        return constructNamespace(context, obj);
    }

    Namespace constructNamespace(Context context) {
        return new Namespace(this, "", "");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.mozilla.javascript.EcmaError */
    public Namespace constructNamespace(Context context, Object obj, Object obj2) throws EcmaError {
        String string;
        if (obj2 instanceof QName) {
            QName qName = (QName) obj2;
            string = qName.uri();
            if (string == null) {
                string = qName.toString();
            }
        } else {
            string = ScriptRuntime.toString(obj2);
        }
        String string2 = "";
        if (string.length() == 0) {
            if (obj != Undefined.instance) {
                string2 = ScriptRuntime.toString(obj);
                if (string2.length() != 0) {
                    throw ScriptRuntime.typeError("Illegal prefix '" + string2 + "' for 'no namespace'.");
                }
            }
        } else if (obj != Undefined.instance && isXMLName(context, obj)) {
            string2 = ScriptRuntime.toString(obj);
        }
        return new Namespace(this, string2, string);
    }

    String getDefaultNamespaceURI(Context context) {
        Object objSearchDefaultNamespace;
        if (context == null) {
            context = Context.getCurrentContext();
        }
        if (context != null && (objSearchDefaultNamespace = ScriptRuntime.searchDefaultNamespace(context)) != null && (objSearchDefaultNamespace instanceof Namespace)) {
            return ((Namespace) objSearchDefaultNamespace).uri();
        }
        return "";
    }

    Namespace getDefaultNamespace(Context context) {
        if (context == null && (context = Context.getCurrentContext()) == null) {
            return this.namespacePrototype;
        }
        Object objSearchDefaultNamespace = ScriptRuntime.searchDefaultNamespace(context);
        if (objSearchDefaultNamespace == null) {
            return this.namespacePrototype;
        }
        if (objSearchDefaultNamespace instanceof Namespace) {
            return (Namespace) objSearchDefaultNamespace;
        }
        return this.namespacePrototype;
    }

    QName castToQName(Context context, Object obj) {
        if (obj instanceof QName) {
            return (QName) obj;
        }
        return constructQName(context, obj);
    }

    QName constructQName(Context context, Object obj) {
        if (obj instanceof QName) {
            QName qName = (QName) obj;
            return new QName(this, qName.uri(), qName.localName(), qName.prefix());
        }
        return constructQNameFromString(context, ScriptRuntime.toString(obj));
    }

    QName constructQNameFromString(Context context, String str) {
        String strPrefix;
        String str2;
        if (str == null) {
            throw new IllegalArgumentException();
        }
        if (Marker.ANY_MARKER.equals(str)) {
            str2 = null;
            strPrefix = null;
        } else {
            Namespace defaultNamespace = getDefaultNamespace(context);
            String strUri = defaultNamespace.uri();
            strPrefix = defaultNamespace.prefix();
            str2 = strUri;
        }
        return new QName(this, str2, str, strPrefix);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    QName constructQName(Context context, Object obj, Object obj2) {
        String string;
        Namespace namespaceConstructNamespace;
        String strPrefix;
        if (obj2 instanceof QName) {
            string = ((QName) obj2).localName();
        } else {
            string = ScriptRuntime.toString(obj2);
        }
        String strUri = null;
        if (obj == Undefined.instance) {
            if (Marker.ANY_MARKER.equals(string)) {
                namespaceConstructNamespace = null;
            } else {
                namespaceConstructNamespace = getDefaultNamespace(context);
            }
        } else if (obj == null) {
            namespaceConstructNamespace = null;
        } else if (obj instanceof Namespace) {
            namespaceConstructNamespace = (Namespace) obj;
        } else {
            namespaceConstructNamespace = constructNamespace(context, obj);
        }
        if (namespaceConstructNamespace == null) {
            strPrefix = null;
        } else {
            strUri = namespaceConstructNamespace.uri();
            strPrefix = namespaceConstructNamespace.prefix();
        }
        return new QName(this, strUri, string, strPrefix);
    }

    Object addXMLObjects(Context context, XMLObject xMLObject, XMLObject xMLObject2) {
        XMLList xMLList = new XMLList(this);
        if (xMLObject instanceof XMLList) {
            XMLList xMLList2 = (XMLList) xMLObject;
            if (xMLList2.length() == 1) {
                xMLList.addToList(xMLList2.item(0));
            } else {
                xMLList = new XMLList(this, xMLObject);
            }
        } else {
            xMLList.addToList(xMLObject);
        }
        if (xMLObject2 instanceof XMLList) {
            XMLList xMLList3 = (XMLList) xMLObject2;
            for (int i = 0; i < xMLList3.length(); i++) {
                xMLList.addToList(xMLList3.item(i));
            }
        } else if (xMLObject2 instanceof XML) {
            xMLList.addToList(xMLObject2);
        }
        return xMLList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.mozilla.javascript.EcmaError */
    @Override // org.mozilla.javascript.xml.XMLLib
    public boolean isXMLName(Context context, Object obj) throws EcmaError {
        try {
            String string = ScriptRuntime.toString(obj);
            int length = string.length();
            if (length == 0 || !isNCNameStartChar(string.charAt(0))) {
                return false;
            }
            for (int i = 1; i != length; i++) {
                if (!isNCNameChar(string.charAt(i))) {
                    return false;
                }
            }
            return true;
        } catch (EcmaError e) {
            if ("TypeError".equals(e.getName())) {
                return false;
            }
            throw e;
        }
    }

    private static boolean isNCNameChar(int i) {
        if ((i & (-128)) != 0) {
            if ((i & (-8192)) == 0) {
                return isNCNameStartChar(i) || i == 183 || (768 <= i && i <= 879);
            }
            return isNCNameStartChar(i) || (8255 <= i && i <= 8256);
        }
        if (i >= 97) {
            return i <= 122;
        }
        if (i >= 65) {
            return i <= 90 || i == 95;
        }
        if (i >= 48) {
            return i <= 57;
        }
        return i == 45 || i == 46;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    XMLName toQualifiedName(Context context, Object obj, Object obj2) {
        String string;
        Namespace namespaceConstructNamespace;
        if (obj2 instanceof QName) {
            string = ((QName) obj2).localName();
        } else {
            string = ScriptRuntime.toString(obj2);
        }
        if (obj == Undefined.instance) {
            if (Marker.ANY_MARKER.equals(string)) {
                namespaceConstructNamespace = null;
            } else {
                namespaceConstructNamespace = getDefaultNamespace(context);
            }
        } else if (obj == null) {
            namespaceConstructNamespace = null;
        } else if (obj instanceof Namespace) {
            namespaceConstructNamespace = (Namespace) obj;
        } else {
            namespaceConstructNamespace = constructNamespace(context, obj);
        }
        return XMLName.formProperty(namespaceConstructNamespace != null ? namespaceConstructNamespace.uri() : null, string);
    }

    @Override // org.mozilla.javascript.xml.XMLLib
    public Ref nameRef(Context context, Object obj, Scriptable scriptable, int i) {
        if ((i & 2) == 0) {
            throw Kit.codeBug();
        }
        return xmlPrimaryReference(context, toAttributeName(context, obj), scriptable);
    }

    @Override // org.mozilla.javascript.xml.XMLLib
    public Ref nameRef(Context context, Object obj, Object obj2, Scriptable scriptable, int i) {
        XMLName qualifiedName = toQualifiedName(context, obj, obj2);
        if ((i & 2) != 0 && !qualifiedName.isAttributeName()) {
            qualifiedName.setAttributeName();
        }
        return xmlPrimaryReference(context, qualifiedName, scriptable);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x001b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:? A[LOOP:0: B:3:0x0001->B:18:?, LOOP_END, SYNTHETIC] */
    private Ref xmlPrimaryReference(Context context, XMLName xMLName, Scriptable scriptable) {
        XMLObjectImpl xMLObjectImpl;
        XMLObjectImpl xMLObjectImpl2 = null;
        while (true) {
            if (scriptable instanceof XMLWithScope) {
                xMLObjectImpl = (XMLObjectImpl) scriptable.getPrototype();
                if (xMLObjectImpl.hasXMLProperty(xMLName)) {
                    break;
                }
                if (xMLObjectImpl2 == null) {
                    xMLObjectImpl2 = xMLObjectImpl;
                }
                scriptable = scriptable.getParentScope();
                if (scriptable == null) {
                    xMLObjectImpl = xMLObjectImpl2;
                    break;
                }
            } else {
                scriptable = scriptable.getParentScope();
                if (scriptable == null) {
                    xMLObjectImpl = xMLObjectImpl2;
                    break;
                }
            }
        }
        if (xMLObjectImpl != null) {
            xMLName.initXMLObject(xMLObjectImpl);
        }
        return xMLName;
    }

    @Override // org.mozilla.javascript.xml.XMLLib
    public String escapeAttributeValue(Object obj) {
        String string = ScriptRuntime.toString(obj);
        if (string.length() == 0) {
            return "";
        }
        XmlObject xmlObjectNewInstance = XmlObject.Factory.newInstance();
        XmlCursor xmlCursorNewCursor = xmlObjectNewInstance.newCursor();
        xmlCursorNewCursor.toNextToken();
        xmlCursorNewCursor.beginElement("a");
        xmlCursorNewCursor.insertAttributeWithValue("a", string);
        xmlCursorNewCursor.dispose();
        String string2 = xmlObjectNewInstance.toString();
        return string2.substring(string2.indexOf(34) + 1, string2.lastIndexOf(34));
    }

    @Override // org.mozilla.javascript.xml.XMLLib
    public String escapeTextValue(Object obj) {
        if (obj instanceof XMLObjectImpl) {
            return ((XMLObjectImpl) obj).toXMLString(0);
        }
        String string = ScriptRuntime.toString(obj);
        if (string.length() == 0) {
            return string;
        }
        XmlObject xmlObjectNewInstance = XmlObject.Factory.newInstance();
        XmlCursor xmlCursorNewCursor = xmlObjectNewInstance.newCursor();
        xmlCursorNewCursor.toNextToken();
        xmlCursorNewCursor.beginElement("a");
        xmlCursorNewCursor.insertChars(string);
        xmlCursorNewCursor.dispose();
        String string2 = xmlObjectNewInstance.toString();
        int iIndexOf = string2.indexOf(62) + 1;
        int iLastIndexOf = string2.lastIndexOf(60);
        return iIndexOf < iLastIndexOf ? string2.substring(iIndexOf, iLastIndexOf) : "";
    }

    @Override // org.mozilla.javascript.xml.XMLLib
    public Object toDefaultXmlNamespace(Context context, Object obj) {
        return constructNamespace(context, obj);
    }
}
