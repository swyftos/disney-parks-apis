package org.mozilla.javascript.xmlimpl;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.EcmaError;
import org.mozilla.javascript.IdFunctionObject;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.NativeWith;
import org.mozilla.javascript.Ref;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Undefined;
import org.mozilla.javascript.xml.XMLObject;

/* JADX INFO: loaded from: aulani-dex\classes8.dex */
abstract class XMLObjectImpl extends XMLObject {
    private static final int Id_addNamespace = 2;
    private static final int Id_appendChild = 3;
    private static final int Id_attribute = 4;
    private static final int Id_attributes = 5;
    private static final int Id_child = 6;
    private static final int Id_childIndex = 7;
    private static final int Id_children = 8;
    private static final int Id_comments = 9;
    private static final int Id_constructor = 1;
    private static final int Id_contains = 10;
    private static final int Id_copy = 11;
    private static final int Id_descendants = 12;
    private static final int Id_elements = 13;
    private static final int Id_hasComplexContent = 18;
    private static final int Id_hasOwnProperty = 17;
    private static final int Id_hasSimpleContent = 19;
    private static final int Id_inScopeNamespaces = 14;
    private static final int Id_insertChildAfter = 15;
    private static final int Id_insertChildBefore = 16;
    private static final int Id_length = 20;
    private static final int Id_localName = 21;
    private static final int Id_name = 22;
    private static final int Id_namespace = 23;
    private static final int Id_namespaceDeclarations = 24;
    private static final int Id_nodeKind = 25;
    private static final int Id_normalize = 26;
    private static final int Id_parent = 27;
    private static final int Id_prependChild = 28;
    private static final int Id_processingInstructions = 29;
    private static final int Id_propertyIsEnumerable = 30;
    private static final int Id_removeNamespace = 31;
    private static final int Id_replace = 32;
    private static final int Id_setChildren = 33;
    private static final int Id_setLocalName = 34;
    private static final int Id_setName = 35;
    private static final int Id_setNamespace = 36;
    private static final int Id_text = 37;
    private static final int Id_toSource = 39;
    private static final int Id_toString = 38;
    private static final int Id_toXMLString = 40;
    private static final int Id_valueOf = 41;
    private static final int MAX_PROTOTYPE_ID = 41;
    private static final Object XMLOBJECT_TAG = "XMLObject";
    private XMLLibImpl lib;
    private boolean prototypeFlag;

    abstract void addMatches(XMLList xMLList, XMLName xMLName);

    abstract XMLList child(int i);

    abstract XMLList child(XMLName xMLName);

    abstract XMLList children();

    abstract XMLList comments();

    abstract boolean contains(Object obj);

    abstract XMLObjectImpl copy();

    abstract void deleteXMLProperty(XMLName xMLName);

    abstract XMLList elements(XMLName xMLName);

    abstract boolean equivalentXml(Object obj);

    abstract XML getXML();

    abstract Object getXMLProperty(XMLName xMLName);

    abstract boolean hasComplexContent();

    abstract boolean hasOwnProperty(XMLName xMLName);

    abstract boolean hasSimpleContent();

    abstract boolean hasXMLProperty(XMLName xMLName);

    protected abstract Object jsConstructor(Context context, boolean z, Object[] objArr);

    abstract int length();

    abstract void normalize();

    abstract Object parent();

    abstract XMLList processingInstructions(XMLName xMLName);

    abstract boolean propertyIsEnumerable(Object obj);

    abstract void putXMLProperty(XMLName xMLName, Object obj);

    abstract XMLList text();

    abstract String toSource(int i);

    public abstract String toString();

    abstract String toXMLString();

    abstract Object valueOf();

    protected XMLObjectImpl(XMLLibImpl xMLLibImpl, Scriptable scriptable, XMLObject xMLObject) {
        initialize(xMLLibImpl, scriptable, xMLObject);
    }

    final void initialize(XMLLibImpl xMLLibImpl, Scriptable scriptable, XMLObject xMLObject) {
        setParentScope(scriptable);
        setPrototype(xMLObject);
        this.prototypeFlag = xMLObject == null;
        this.lib = xMLLibImpl;
    }

    final boolean isPrototype() {
        return this.prototypeFlag;
    }

    XMLLibImpl getLib() {
        return this.lib;
    }

    final XML newXML(XmlNode xmlNode) {
        return this.lib.newXML(xmlNode);
    }

    XML xmlFromNode(XmlNode xmlNode) {
        if (xmlNode.getXml() == null) {
            xmlNode.setXml(newXML(xmlNode));
        }
        return xmlNode.getXml();
    }

    final XMLList newXMLList() {
        return this.lib.newXMLList();
    }

    final XMLList newXMLListFrom(Object obj) {
        return this.lib.newXMLListFrom(obj);
    }

    final XmlProcessor getProcessor() {
        return this.lib.getProcessor();
    }

    final QName newQName(String str, String str2, String str3) {
        return this.lib.newQName(str, str2, str3);
    }

    final QName newQName(XmlNode.QName qName) {
        return this.lib.newQName(qName);
    }

    final Namespace createNamespace(XmlNode.Namespace namespace) {
        if (namespace == null) {
            return null;
        }
        return this.lib.createNamespaces(new XmlNode.Namespace[]{namespace})[0];
    }

    final Namespace[] createNamespaces(XmlNode.Namespace[] namespaceArr) {
        return this.lib.createNamespaces(namespaceArr);
    }

    public final Scriptable getPrototype() {
        return super.getPrototype();
    }

    public final void setPrototype(Scriptable scriptable) {
        super.setPrototype(scriptable);
    }

    public final Scriptable getParentScope() {
        return super.getParentScope();
    }

    public final void setParentScope(Scriptable scriptable) {
        super.setParentScope(scriptable);
    }

    public final Object getDefaultValue(Class<?> cls) {
        return toString();
    }

    public final boolean hasInstance(Scriptable scriptable) {
        return super.hasInstance(scriptable);
    }

    private XMLList getMatches(XMLName xMLName) {
        XMLList xMLListNewXMLList = newXMLList();
        addMatches(xMLListNewXMLList, xMLName);
        return xMLListNewXMLList;
    }

    protected final Object equivalentValues(Object obj) {
        return equivalentXml(obj) ? Boolean.TRUE : Boolean.FALSE;
    }

    @Override // org.mozilla.javascript.xml.XMLObject
    public final boolean has(Context context, Object obj) {
        if (context == null) {
            context = Context.getCurrentContext();
        }
        XMLName xMLNameOrIndex = this.lib.toXMLNameOrIndex(context, obj);
        if (xMLNameOrIndex == null) {
            return has((int) ScriptRuntime.lastUint32Result(context), (Scriptable) this);
        }
        return hasXMLProperty(xMLNameOrIndex);
    }

    public boolean has(String str, Scriptable scriptable) {
        return hasXMLProperty(this.lib.toXMLNameFromString(Context.getCurrentContext(), str));
    }

    @Override // org.mozilla.javascript.xml.XMLObject
    public final Object get(Context context, Object obj) {
        if (context == null) {
            context = Context.getCurrentContext();
        }
        XMLName xMLNameOrIndex = this.lib.toXMLNameOrIndex(context, obj);
        if (xMLNameOrIndex == null) {
            Object obj2 = get((int) ScriptRuntime.lastUint32Result(context), (Scriptable) this);
            return obj2 == Scriptable.NOT_FOUND ? Undefined.instance : obj2;
        }
        return getXMLProperty(xMLNameOrIndex);
    }

    public Object get(String str, Scriptable scriptable) {
        return getXMLProperty(this.lib.toXMLNameFromString(Context.getCurrentContext(), str));
    }

    @Override // org.mozilla.javascript.xml.XMLObject
    public final void put(Context context, Object obj, Object obj2) {
        if (context == null) {
            context = Context.getCurrentContext();
        }
        XMLName xMLNameOrIndex = this.lib.toXMLNameOrIndex(context, obj);
        if (xMLNameOrIndex == null) {
            put((int) ScriptRuntime.lastUint32Result(context), (Scriptable) this, obj2);
        } else {
            putXMLProperty(xMLNameOrIndex, obj2);
        }
    }

    public void put(String str, Scriptable scriptable, Object obj) {
        putXMLProperty(this.lib.toXMLNameFromString(Context.getCurrentContext(), str), obj);
    }

    @Override // org.mozilla.javascript.xml.XMLObject
    public final boolean delete(Context context, Object obj) {
        if (context == null) {
            context = Context.getCurrentContext();
        }
        XMLName xMLNameOrIndex = this.lib.toXMLNameOrIndex(context, obj);
        if (xMLNameOrIndex == null) {
            delete((int) ScriptRuntime.lastUint32Result(context));
            return true;
        }
        deleteXMLProperty(xMLNameOrIndex);
        return true;
    }

    public void delete(String str) {
        deleteXMLProperty(this.lib.toXMLNameFromString(Context.getCurrentContext(), str));
    }

    @Override // org.mozilla.javascript.xml.XMLObject
    public Object getFunctionProperty(Context context, int i) {
        if (isPrototype()) {
            return super.get(i, (Scriptable) this);
        }
        XMLObject prototype = getPrototype();
        if (prototype instanceof XMLObject) {
            return prototype.getFunctionProperty(context, i);
        }
        return NOT_FOUND;
    }

    @Override // org.mozilla.javascript.xml.XMLObject
    public Object getFunctionProperty(Context context, String str) {
        if (isPrototype()) {
            return super.get(str, (Scriptable) this);
        }
        XMLObject prototype = getPrototype();
        if (prototype instanceof XMLObject) {
            return prototype.getFunctionProperty(context, str);
        }
        return NOT_FOUND;
    }

    @Override // org.mozilla.javascript.xml.XMLObject
    public Ref memberRef(Context context, Object obj, int i) {
        boolean z = (i & 2) != 0;
        boolean z2 = (i & 4) != 0;
        if (!z && !z2) {
            throw Kit.codeBug();
        }
        XMLName xMLNameCreate = XMLName.create(this.lib.toNodeQName(context, obj, z), z, z2);
        xMLNameCreate.initXMLObject(this);
        return xMLNameCreate;
    }

    @Override // org.mozilla.javascript.xml.XMLObject
    public Ref memberRef(Context context, Object obj, Object obj2, int i) {
        XMLName xMLNameCreate = XMLName.create(this.lib.toNodeQName(context, obj, obj2), (i & 2) != 0, (i & 4) != 0);
        xMLNameCreate.initXMLObject(this);
        return xMLNameCreate;
    }

    @Override // org.mozilla.javascript.xml.XMLObject
    public NativeWith enterWith(Scriptable scriptable) {
        return new XMLWithScope(this.lib, scriptable, this);
    }

    @Override // org.mozilla.javascript.xml.XMLObject
    public NativeWith enterDotQuery(Scriptable scriptable) {
        XMLWithScope xMLWithScope = new XMLWithScope(this.lib, scriptable, this);
        xMLWithScope.initAsDotQuery();
        return xMLWithScope;
    }

    @Override // org.mozilla.javascript.xml.XMLObject
    public final Object addValues(Context context, boolean z, Object obj) {
        XMLObject xMLObject;
        XMLObject xMLObject2;
        if (obj instanceof XMLObject) {
            if (z) {
                xMLObject2 = (XMLObject) obj;
                xMLObject = this;
            } else {
                xMLObject = (XMLObject) obj;
                xMLObject2 = this;
            }
            return this.lib.addXMLObjects(context, xMLObject, xMLObject2);
        }
        if (obj == Undefined.instance) {
            return ScriptRuntime.toString(this);
        }
        return super.addValues(context, z, obj);
    }

    final void exportAsJSClass(boolean z) {
        this.prototypeFlag = true;
        exportAsJSClass(41, getParentScope(), z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x0199  */
    protected int findPrototypeId(String str) {
        String str2;
        int i;
        switch (str.length()) {
            case 4:
                char cCharAt = str.charAt(0);
                if (cCharAt == 'c') {
                    str2 = "copy";
                    i = Id_copy;
                } else if (cCharAt == 'n') {
                    str2 = "name";
                    i = Id_name;
                } else if (cCharAt != 't') {
                    str2 = null;
                    i = 0;
                } else {
                    str2 = "text";
                    i = Id_text;
                }
                break;
            case 5:
                str2 = "child";
                i = Id_child;
                break;
            case Id_child /* 6 */:
                char cCharAt2 = str.charAt(0);
                if (cCharAt2 == 'l') {
                    str2 = "length";
                    i = 20;
                } else if (cCharAt2 != 'p') {
                    str2 = null;
                    i = 0;
                } else {
                    str2 = "parent";
                    i = Id_parent;
                }
                break;
            case Id_childIndex /* 7 */:
                char cCharAt3 = str.charAt(0);
                if (cCharAt3 == 'r') {
                    str2 = "replace";
                    i = Id_replace;
                } else if (cCharAt3 == 's') {
                    str2 = "setName";
                    i = Id_setName;
                } else if (cCharAt3 != 'v') {
                    str2 = null;
                    i = 0;
                } else {
                    str2 = "valueOf";
                    i = 41;
                }
                break;
            case 8:
                char cCharAt4 = str.charAt(2);
                if (cCharAt4 == 'S') {
                    char cCharAt5 = str.charAt(Id_childIndex);
                    if (cCharAt5 == 'e') {
                        str2 = "toSource";
                        i = Id_toSource;
                    } else if (cCharAt5 != 'g') {
                        str2 = null;
                        i = 0;
                    } else {
                        str2 = "toString";
                        i = Id_toString;
                    }
                } else if (cCharAt4 == 'i') {
                    str2 = "children";
                    i = 8;
                } else if (cCharAt4 == 'd') {
                    str2 = "nodeKind";
                    i = Id_nodeKind;
                } else if (cCharAt4 == 'e') {
                    str2 = "elements";
                    i = Id_elements;
                } else if (cCharAt4 == 'm') {
                    str2 = "comments";
                    i = Id_comments;
                } else if (cCharAt4 == 'n') {
                    str2 = "contains";
                    i = 10;
                } else {
                    str2 = null;
                    i = 0;
                }
                break;
            case Id_comments /* 9 */:
                char cCharAt6 = str.charAt(2);
                if (cCharAt6 == 'c') {
                    str2 = "localName";
                    i = Id_localName;
                } else if (cCharAt6 == 'm') {
                    str2 = "namespace";
                    i = 23;
                } else if (cCharAt6 == 'r') {
                    str2 = "normalize";
                    i = Id_normalize;
                } else if (cCharAt6 == 't') {
                    str2 = "attribute";
                    i = 4;
                } else {
                    str2 = null;
                    i = 0;
                }
                break;
            case 10:
                char cCharAt7 = str.charAt(0);
                if (cCharAt7 == 'a') {
                    str2 = "attributes";
                    i = 5;
                } else if (cCharAt7 != 'c') {
                    str2 = null;
                    i = 0;
                } else {
                    str2 = "childIndex";
                    i = Id_childIndex;
                }
                break;
            case Id_copy /* 11 */:
                char cCharAt8 = str.charAt(0);
                if (cCharAt8 == 'a') {
                    str2 = "appendChild";
                    i = 3;
                } else if (cCharAt8 == 'c') {
                    str2 = "constructor";
                    i = 1;
                } else if (cCharAt8 == 'd') {
                    str2 = "descendants";
                    i = Id_descendants;
                } else if (cCharAt8 == 's') {
                    str2 = "setChildren";
                    i = Id_setChildren;
                } else if (cCharAt8 == 't') {
                    str2 = "toXMLString";
                    i = 40;
                } else {
                    str2 = null;
                    i = 0;
                }
                break;
            case Id_descendants /* 12 */:
                char cCharAt9 = str.charAt(0);
                if (cCharAt9 == 'a') {
                    str2 = "addNamespace";
                    i = 2;
                } else if (cCharAt9 == 'p') {
                    str2 = "prependChild";
                    i = Id_prependChild;
                } else if (cCharAt9 == 's') {
                    char cCharAt10 = str.charAt(3);
                    if (cCharAt10 == 'L') {
                        str2 = "setLocalName";
                        i = Id_setLocalName;
                    } else if (cCharAt10 != 'N') {
                        str2 = null;
                        i = 0;
                    } else {
                        str2 = "setNamespace";
                        i = Id_setNamespace;
                    }
                } else {
                    str2 = null;
                    i = 0;
                }
                break;
            case Id_elements /* 13 */:
            case Id_hasComplexContent /* 18 */:
            case Id_hasSimpleContent /* 19 */:
            default:
                str2 = null;
                i = 0;
                break;
            case Id_inScopeNamespaces /* 14 */:
                str2 = "hasOwnProperty";
                i = Id_hasOwnProperty;
                break;
            case Id_insertChildAfter /* 15 */:
                str2 = "removeNamespace";
                i = 31;
                break;
            case 16:
                char cCharAt11 = str.charAt(0);
                if (cCharAt11 == 'h') {
                    str2 = "hasSimpleContent";
                    i = Id_hasSimpleContent;
                } else if (cCharAt11 != 'i') {
                    str2 = null;
                    i = 0;
                } else {
                    str2 = "insertChildAfter";
                    i = Id_insertChildAfter;
                }
                break;
            case Id_hasOwnProperty /* 17 */:
                char cCharAt12 = str.charAt(3);
                if (cCharAt12 == 'C') {
                    str2 = "hasComplexContent";
                    i = Id_hasComplexContent;
                } else if (cCharAt12 == 'c') {
                    str2 = "inScopeNamespaces";
                    i = Id_inScopeNamespaces;
                } else if (cCharAt12 != 'e') {
                    str2 = null;
                    i = 0;
                } else {
                    str2 = "insertChildBefore";
                    i = 16;
                }
                break;
            case 20:
                str2 = "propertyIsEnumerable";
                i = 30;
                break;
            case Id_localName /* 21 */:
                str2 = "namespaceDeclarations";
                i = Id_namespaceDeclarations;
                break;
            case Id_name /* 22 */:
                str2 = "processingInstructions";
                i = Id_processingInstructions;
                break;
        }
        if (str2 == null || str2 == str || str2.equals(str)) {
            return i;
        }
        return 0;
    }

    protected void initPrototypeId(int i) {
        IdFunctionObject idFunctionObject;
        String str;
        String str2;
        int i2 = 1;
        switch (i) {
            case 1:
                if (this instanceof XML) {
                    idFunctionObject = new XMLCtor((XML) this, XMLOBJECT_TAG, i, 1);
                } else {
                    idFunctionObject = new IdFunctionObject(this, XMLOBJECT_TAG, i, 1);
                }
                initPrototypeConstructor(idFunctionObject);
                return;
            case 2:
                str = "addNamespace";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case 3:
                str = "appendChild";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case 4:
                str = "attribute";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case 5:
                str = "attributes";
                i2 = 0;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_child /* 6 */:
                str = "child";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_childIndex /* 7 */:
                str = "childIndex";
                i2 = 0;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case 8:
                str = "children";
                i2 = 0;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_comments /* 9 */:
                str = "comments";
                i2 = 0;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case 10:
                str = "contains";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_copy /* 11 */:
                str = "copy";
                i2 = 0;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_descendants /* 12 */:
                str = "descendants";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_elements /* 13 */:
                str = "elements";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_inScopeNamespaces /* 14 */:
                str = "inScopeNamespaces";
                i2 = 0;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_insertChildAfter /* 15 */:
                str2 = "insertChildAfter";
                i2 = 2;
                str = str2;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case 16:
                str2 = "insertChildBefore";
                i2 = 2;
                str = str2;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_hasOwnProperty /* 17 */:
                str = "hasOwnProperty";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_hasComplexContent /* 18 */:
                str = "hasComplexContent";
                i2 = 0;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_hasSimpleContent /* 19 */:
                str = "hasSimpleContent";
                i2 = 0;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case 20:
                str = "length";
                i2 = 0;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_localName /* 21 */:
                str = "localName";
                i2 = 0;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_name /* 22 */:
                str = "name";
                i2 = 0;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case 23:
                str = "namespace";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_namespaceDeclarations /* 24 */:
                str = "namespaceDeclarations";
                i2 = 0;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_nodeKind /* 25 */:
                str = "nodeKind";
                i2 = 0;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_normalize /* 26 */:
                str = "normalize";
                i2 = 0;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_parent /* 27 */:
                str = "parent";
                i2 = 0;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_prependChild /* 28 */:
                str = "prependChild";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_processingInstructions /* 29 */:
                str = "processingInstructions";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case 30:
                str = "propertyIsEnumerable";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case 31:
                str = "removeNamespace";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_replace /* 32 */:
                str2 = "replace";
                i2 = 2;
                str = str2;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_setChildren /* 33 */:
                str = "setChildren";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_setLocalName /* 34 */:
                str = "setLocalName";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_setName /* 35 */:
                str = "setName";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_setNamespace /* 36 */:
                str = "setNamespace";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_text /* 37 */:
                str = "text";
                i2 = 0;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_toString /* 38 */:
                str = "toString";
                i2 = 0;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_toSource /* 39 */:
                str = "toSource";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case 40:
                str = "toXMLString";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case 41:
                str = "valueOf";
                i2 = 0;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            default:
                throw new IllegalArgumentException(String.valueOf(i));
        }
    }

    private Object[] toObjectArray(Object[] objArr) {
        int length = objArr.length;
        Object[] objArr2 = new Object[length];
        for (int i = 0; i < length; i++) {
            objArr2[i] = objArr[i];
        }
        return objArr2;
    }

    private void xmlMethodNotFound(Object obj, String str) {
        throw ScriptRuntime.notFunctionError(obj, str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.mozilla.javascript.EcmaError */
    public Object execIdCall(IdFunctionObject idFunctionObject, Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) throws EcmaError {
        String string;
        if (!idFunctionObject.hasTag(XMLOBJECT_TAG)) {
            return super.execIdCall(idFunctionObject, context, scriptable, scriptable2, objArr);
        }
        int iMethodId = idFunctionObject.methodId();
        if (iMethodId == 1) {
            return jsConstructor(context, scriptable2 == null, objArr);
        }
        if (!(scriptable2 instanceof XMLObjectImpl)) {
            throw incompatibleCallError(idFunctionObject);
        }
        XMLObjectImpl xMLObjectImpl = (XMLObjectImpl) scriptable2;
        XML xml = xMLObjectImpl.getXML();
        switch (iMethodId) {
            case 2:
                if (xml == null) {
                    xmlMethodNotFound(xMLObjectImpl, "addNamespace");
                }
                return xml.addNamespace(this.lib.castToNamespace(context, arg(objArr, 0)));
            case 3:
                if (xml == null) {
                    xmlMethodNotFound(xMLObjectImpl, "appendChild");
                }
                return xml.appendChild(arg(objArr, 0));
            case 4:
                return xMLObjectImpl.getMatches(XMLName.create(this.lib.toNodeQName(context, arg(objArr, 0), true), true, false));
            case 5:
                return xMLObjectImpl.getMatches(XMLName.create(XmlNode.QName.create(null, null), true, false));
            case Id_child /* 6 */:
                XMLName xMLNameOrIndex = this.lib.toXMLNameOrIndex(context, arg(objArr, 0));
                if (xMLNameOrIndex == null) {
                    return xMLObjectImpl.child((int) ScriptRuntime.lastUint32Result(context));
                }
                return xMLObjectImpl.child(xMLNameOrIndex);
            case Id_childIndex /* 7 */:
                if (xml == null) {
                    xmlMethodNotFound(xMLObjectImpl, "childIndex");
                }
                return ScriptRuntime.wrapInt(xml.childIndex());
            case 8:
                return xMLObjectImpl.children();
            case Id_comments /* 9 */:
                return xMLObjectImpl.comments();
            case 10:
                return ScriptRuntime.wrapBoolean(xMLObjectImpl.contains(arg(objArr, 0)));
            case Id_copy /* 11 */:
                return xMLObjectImpl.copy();
            case Id_descendants /* 12 */:
                return xMLObjectImpl.getMatches(XMLName.create(objArr.length == 0 ? XmlNode.QName.create(null, null) : this.lib.toNodeQName(context, objArr[0], false), false, true));
            case Id_elements /* 13 */:
                return xMLObjectImpl.elements(objArr.length == 0 ? XMLName.formStar() : this.lib.toXMLName(context, objArr[0]));
            case Id_inScopeNamespaces /* 14 */:
                if (xml == null) {
                    xmlMethodNotFound(xMLObjectImpl, "inScopeNamespaces");
                }
                return context.newArray(scriptable, toObjectArray(xml.inScopeNamespaces()));
            case Id_insertChildAfter /* 15 */:
                if (xml == null) {
                    xmlMethodNotFound(xMLObjectImpl, "insertChildAfter");
                }
                Object objArg = arg(objArr, 0);
                if (objArg == null || (objArg instanceof XML)) {
                    return xml.insertChildAfter((XML) objArg, arg(objArr, 1));
                }
                return Undefined.instance;
            case 16:
                if (xml == null) {
                    xmlMethodNotFound(xMLObjectImpl, "insertChildBefore");
                }
                Object objArg2 = arg(objArr, 0);
                if (objArg2 == null || (objArg2 instanceof XML)) {
                    return xml.insertChildBefore((XML) objArg2, arg(objArr, 1));
                }
                return Undefined.instance;
            case Id_hasOwnProperty /* 17 */:
                return ScriptRuntime.wrapBoolean(xMLObjectImpl.hasOwnProperty(this.lib.toXMLName(context, arg(objArr, 0))));
            case Id_hasComplexContent /* 18 */:
                return ScriptRuntime.wrapBoolean(xMLObjectImpl.hasComplexContent());
            case Id_hasSimpleContent /* 19 */:
                return ScriptRuntime.wrapBoolean(xMLObjectImpl.hasSimpleContent());
            case 20:
                return ScriptRuntime.wrapInt(xMLObjectImpl.length());
            case Id_localName /* 21 */:
                if (xml == null) {
                    xmlMethodNotFound(xMLObjectImpl, "localName");
                }
                return xml.localName();
            case Id_name /* 22 */:
                if (xml == null) {
                    xmlMethodNotFound(xMLObjectImpl, "name");
                }
                return xml.name();
            case 23:
                if (xml == null) {
                    xmlMethodNotFound(xMLObjectImpl, "namespace");
                }
                Namespace namespace = xml.namespace(objArr.length > 0 ? ScriptRuntime.toString(objArr[0]) : null);
                return namespace == null ? Undefined.instance : namespace;
            case Id_namespaceDeclarations /* 24 */:
                if (xml == null) {
                    xmlMethodNotFound(xMLObjectImpl, "namespaceDeclarations");
                }
                return context.newArray(scriptable, toObjectArray(xml.namespaceDeclarations()));
            case Id_nodeKind /* 25 */:
                if (xml == null) {
                    xmlMethodNotFound(xMLObjectImpl, "nodeKind");
                }
                return xml.nodeKind();
            case Id_normalize /* 26 */:
                xMLObjectImpl.normalize();
                return Undefined.instance;
            case Id_parent /* 27 */:
                return xMLObjectImpl.parent();
            case Id_prependChild /* 28 */:
                if (xml == null) {
                    xmlMethodNotFound(xMLObjectImpl, "prependChild");
                }
                return xml.prependChild(arg(objArr, 0));
            case Id_processingInstructions /* 29 */:
                return xMLObjectImpl.processingInstructions(objArr.length > 0 ? this.lib.toXMLName(context, objArr[0]) : XMLName.formStar());
            case 30:
                return ScriptRuntime.wrapBoolean(xMLObjectImpl.propertyIsEnumerable(arg(objArr, 0)));
            case 31:
                if (xml == null) {
                    xmlMethodNotFound(xMLObjectImpl, "removeNamespace");
                }
                return xml.removeNamespace(this.lib.castToNamespace(context, arg(objArr, 0)));
            case Id_replace /* 32 */:
                if (xml == null) {
                    xmlMethodNotFound(xMLObjectImpl, "replace");
                }
                XMLName xMLNameOrIndex2 = this.lib.toXMLNameOrIndex(context, arg(objArr, 0));
                Object objArg3 = arg(objArr, 1);
                if (xMLNameOrIndex2 == null) {
                    return xml.replace((int) ScriptRuntime.lastUint32Result(context), objArg3);
                }
                return xml.replace(xMLNameOrIndex2, objArg3);
            case Id_setChildren /* 33 */:
                if (xml == null) {
                    xmlMethodNotFound(xMLObjectImpl, "setChildren");
                }
                return xml.setChildren(arg(objArr, 0));
            case Id_setLocalName /* 34 */:
                if (xml == null) {
                    xmlMethodNotFound(xMLObjectImpl, "setLocalName");
                }
                Object objArg4 = arg(objArr, 0);
                if (objArg4 instanceof QName) {
                    string = ((QName) objArg4).localName();
                } else {
                    string = ScriptRuntime.toString(objArg4);
                }
                xml.setLocalName(string);
                return Undefined.instance;
            case Id_setName /* 35 */:
                if (xml == null) {
                    xmlMethodNotFound(xMLObjectImpl, "setName");
                }
                xml.setName(this.lib.constructQName(context, objArr.length != 0 ? objArr[0] : Undefined.instance));
                return Undefined.instance;
            case Id_setNamespace /* 36 */:
                if (xml == null) {
                    xmlMethodNotFound(xMLObjectImpl, "setNamespace");
                }
                xml.setNamespace(this.lib.castToNamespace(context, arg(objArr, 0)));
                return Undefined.instance;
            case Id_text /* 37 */:
                return xMLObjectImpl.text();
            case Id_toString /* 38 */:
                return xMLObjectImpl.toString();
            case Id_toSource /* 39 */:
                return xMLObjectImpl.toSource(ScriptRuntime.toInt32(objArr, 0));
            case 40:
                return xMLObjectImpl.toXMLString();
            case 41:
                return xMLObjectImpl.valueOf();
            default:
                throw new IllegalArgumentException(String.valueOf(iMethodId));
        }
    }

    private static Object arg(Object[] objArr, int i) {
        return i < objArr.length ? objArr[i] : Undefined.instance;
    }

    final XML newTextElementXML(XmlNode xmlNode, XmlNode.QName qName, String str) {
        return this.lib.newTextElementXML(xmlNode, qName, str);
    }

    final XML newXMLFromJs(Object obj) {
        return this.lib.newXMLFromJs(obj);
    }

    final XML ecmaToXml(Object obj) {
        return this.lib.ecmaToXml(obj);
    }

    final String ecmaEscapeAttributeValue(String str) {
        String strEscapeAttributeValue = this.lib.escapeAttributeValue(str);
        return strEscapeAttributeValue.substring(1, strEscapeAttributeValue.length() - 1);
    }

    final XML createEmptyXML() {
        return newXML(XmlNode.createEmpty(getProcessor()));
    }
}
