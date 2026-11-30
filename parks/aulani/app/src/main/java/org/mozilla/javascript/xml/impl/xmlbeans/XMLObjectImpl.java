package org.mozilla.javascript.xml.impl.xmlbeans;

import org.apache.xmlbeans.XmlObject;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.EcmaError;
import org.mozilla.javascript.IdFunctionObject;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.NativeWith;
import org.mozilla.javascript.Ref;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Undefined;
import org.mozilla.javascript.xml.XMLLib;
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
    private static final int Id_getXmlObject = 41;
    private static final int Id_hasComplexContent = 17;
    private static final int Id_hasOwnProperty = 16;
    private static final int Id_hasSimpleContent = 18;
    private static final int Id_inScopeNamespaces = 13;
    private static final int Id_insertChildAfter = 14;
    private static final int Id_insertChildBefore = 15;
    private static final int Id_length = 19;
    private static final int Id_localName = 20;
    private static final int Id_name = 21;
    private static final int Id_namespace = 22;
    private static final int Id_namespaceDeclarations = 23;
    private static final int Id_nodeKind = 24;
    private static final int Id_normalize = 25;
    private static final int Id_parent = 26;
    private static final int Id_prependChild = 27;
    private static final int Id_processingInstructions = 28;
    private static final int Id_propertyIsEnumerable = 29;
    private static final int Id_removeNamespace = 30;
    private static final int Id_replace = 31;
    private static final int Id_setChildren = 32;
    private static final int Id_setLocalName = 33;
    private static final int Id_setName = 34;
    private static final int Id_setNamespace = 35;
    private static final int Id_text = 36;
    private static final int Id_toSource = 38;
    private static final int Id_toString = 37;
    private static final int Id_toXMLString = 39;
    private static final int Id_valueOf = 40;
    private static final int MAX_PROTOTYPE_ID = 41;
    private static final Object XMLOBJECT_TAG = "XMLObject";
    protected final XMLLibImpl lib;
    protected boolean prototypeFlag;

    abstract XML addNamespace(Namespace namespace);

    abstract XML appendChild(Object obj);

    abstract XMLList attribute(XMLName xMLName);

    abstract XMLList attributes();

    abstract XMLList child(long j);

    abstract XMLList child(XMLName xMLName);

    abstract int childIndex();

    abstract XMLList children();

    abstract XMLList comments();

    abstract boolean contains(Object obj);

    abstract Object copy();

    abstract void deleteXMLProperty(XMLName xMLName);

    abstract XMLList descendants(XMLName xMLName);

    abstract boolean equivalentXml(Object obj);

    abstract Object getXMLProperty(XMLName xMLName);

    abstract XmlObject getXmlObject();

    abstract boolean hasComplexContent();

    abstract boolean hasOwnProperty(XMLName xMLName);

    abstract boolean hasSimpleContent();

    abstract boolean hasXMLProperty(XMLName xMLName);

    abstract Object[] inScopeNamespaces();

    abstract XML insertChildAfter(Object obj, Object obj2);

    abstract XML insertChildBefore(Object obj, Object obj2);

    protected abstract Object jsConstructor(Context context, boolean z, Object[] objArr);

    abstract int length();

    abstract String localName();

    abstract QName name();

    abstract Object namespace(String str);

    abstract Object[] namespaceDeclarations();

    abstract Object nodeKind();

    abstract void normalize();

    abstract Object parent();

    abstract XML prependChild(Object obj);

    abstract Object processingInstructions(XMLName xMLName);

    abstract boolean propertyIsEnumerable(Object obj);

    abstract void putXMLProperty(XMLName xMLName, Object obj);

    abstract XML removeNamespace(Namespace namespace);

    abstract XML replace(long j, Object obj);

    abstract XML replace(XMLName xMLName, Object obj);

    abstract XML setChildren(Object obj);

    abstract void setLocalName(String str);

    abstract void setName(QName qName);

    abstract void setNamespace(Namespace namespace);

    abstract XMLList text();

    abstract String toSource(int i);

    public abstract String toString();

    abstract String toXMLString(int i);

    abstract Object valueOf();

    protected XMLObjectImpl(XMLLibImpl xMLLibImpl, XMLObject xMLObject) {
        super(xMLLibImpl.globalScope(), xMLObject);
        this.lib = xMLLibImpl;
    }

    public final Object getDefaultValue(Class cls) {
        return toString();
    }

    protected final Object equivalentValues(Object obj) {
        return equivalentXml(obj) ? Boolean.TRUE : Boolean.FALSE;
    }

    public final XMLLib lib() {
        return this.lib;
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
        if (this.prototypeFlag) {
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
        if (this.prototypeFlag) {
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
        XMLName xMLName;
        if ((i & 2) != 0) {
            xMLName = this.lib.toAttributeName(context, obj);
        } else {
            if ((i & 4) == 0) {
                throw Kit.codeBug();
            }
            xMLName = this.lib.toXMLName(context, obj);
        }
        if ((i & 4) != 0) {
            xMLName.setIsDescendants();
        }
        xMLName.initXMLObject(this);
        return xMLName;
    }

    @Override // org.mozilla.javascript.xml.XMLObject
    public Ref memberRef(Context context, Object obj, Object obj2, int i) {
        XMLName qualifiedName = this.lib.toQualifiedName(context, obj, obj2);
        if ((i & 2) != 0 && !qualifiedName.isAttributeName()) {
            qualifiedName.setAttributeName();
        }
        if ((i & 4) != 0) {
            qualifiedName.setIsDescendants();
        }
        qualifiedName.initXMLObject(this);
        return qualifiedName;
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
        exportAsJSClass(41, this.lib.globalScope(), z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:104:0x0193  */
    protected int findPrototypeId(String str) {
        String str2;
        int i = 2;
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
                    i = Id_length;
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
                    i = 31;
                } else if (cCharAt3 == 's') {
                    str2 = "setName";
                    i = Id_setName;
                } else if (cCharAt3 != 'v') {
                    str2 = null;
                    i = 0;
                } else {
                    str2 = "valueOf";
                    i = 40;
                }
                break;
            case 8:
                char cCharAt4 = str.charAt(4);
                if (cCharAt4 == 'K') {
                    str2 = "nodeKind";
                    i = Id_nodeKind;
                } else if (cCharAt4 == 'a') {
                    str2 = "contains";
                    i = 10;
                } else if (cCharAt4 == 'r') {
                    str2 = "toString";
                    i = Id_toString;
                } else if (cCharAt4 == 'u') {
                    str2 = "toSource";
                    i = Id_toSource;
                } else if (cCharAt4 == 'd') {
                    str2 = "children";
                    i = 8;
                } else if (cCharAt4 == 'e') {
                    str2 = "comments";
                    i = Id_comments;
                } else {
                    str2 = null;
                    i = 0;
                }
                break;
            case Id_comments /* 9 */:
                char cCharAt5 = str.charAt(2);
                if (cCharAt5 == 'c') {
                    str2 = "localName";
                    i = 20;
                } else if (cCharAt5 == 'm') {
                    str2 = "namespace";
                    i = Id_namespace;
                } else if (cCharAt5 == 'r') {
                    str2 = "normalize";
                    i = Id_normalize;
                } else if (cCharAt5 == 't') {
                    str2 = "attribute";
                    i = 4;
                } else {
                    str2 = null;
                    i = 0;
                }
                break;
            case 10:
                char cCharAt6 = str.charAt(0);
                if (cCharAt6 == 'a') {
                    str2 = "attributes";
                    i = 5;
                } else if (cCharAt6 != 'c') {
                    str2 = null;
                    i = 0;
                } else {
                    str2 = "childIndex";
                    i = Id_childIndex;
                }
                break;
            case Id_copy /* 11 */:
                char cCharAt7 = str.charAt(0);
                if (cCharAt7 == 'a') {
                    str2 = "appendChild";
                    i = 3;
                } else if (cCharAt7 == 'c') {
                    str2 = "constructor";
                    i = 1;
                } else if (cCharAt7 == 'd') {
                    str2 = "descendants";
                    i = Id_descendants;
                } else if (cCharAt7 == 's') {
                    str2 = "setChildren";
                    i = Id_setChildren;
                } else if (cCharAt7 == 't') {
                    str2 = "toXMLString";
                    i = Id_toXMLString;
                } else {
                    str2 = null;
                    i = 0;
                }
                break;
            case Id_descendants /* 12 */:
                char cCharAt8 = str.charAt(0);
                if (cCharAt8 == 'a') {
                    str2 = "addNamespace";
                } else if (cCharAt8 == 'g') {
                    str2 = "getXmlObject";
                    i = 41;
                } else if (cCharAt8 == 'p') {
                    str2 = "prependChild";
                    i = Id_prependChild;
                } else if (cCharAt8 != 's') {
                    str2 = null;
                    i = 0;
                } else {
                    char cCharAt9 = str.charAt(3);
                    if (cCharAt9 == 'L') {
                        str2 = "setLocalName";
                        i = Id_setLocalName;
                    } else if (cCharAt9 != 'N') {
                        str2 = null;
                        i = 0;
                    } else {
                        str2 = "setNamespace";
                        i = Id_setNamespace;
                    }
                }
                break;
            case Id_inScopeNamespaces /* 13 */:
            case Id_hasSimpleContent /* 18 */:
            case Id_length /* 19 */:
            default:
                str2 = null;
                i = 0;
                break;
            case Id_insertChildAfter /* 14 */:
                str2 = "hasOwnProperty";
                i = 16;
                break;
            case Id_insertChildBefore /* 15 */:
                str2 = "removeNamespace";
                i = 30;
                break;
            case 16:
                char cCharAt10 = str.charAt(0);
                if (cCharAt10 == 'h') {
                    str2 = "hasSimpleContent";
                    i = Id_hasSimpleContent;
                } else if (cCharAt10 != 'i') {
                    str2 = null;
                    i = 0;
                } else {
                    str2 = "insertChildAfter";
                    i = Id_insertChildAfter;
                }
                break;
            case Id_hasComplexContent /* 17 */:
                char cCharAt11 = str.charAt(3);
                if (cCharAt11 == 'C') {
                    str2 = "hasComplexContent";
                    i = Id_hasComplexContent;
                } else if (cCharAt11 == 'c') {
                    str2 = "inScopeNamespaces";
                    i = Id_inScopeNamespaces;
                } else if (cCharAt11 != 'e') {
                    str2 = null;
                    i = 0;
                } else {
                    str2 = "insertChildBefore";
                    i = Id_insertChildBefore;
                }
                break;
            case 20:
                str2 = "propertyIsEnumerable";
                i = Id_propertyIsEnumerable;
                break;
            case Id_name /* 21 */:
                str2 = "namespaceDeclarations";
                i = 23;
                break;
            case Id_namespace /* 22 */:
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
        int i2 = 0;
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
                i2 = 1;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case 3:
                str = "appendChild";
                i2 = 1;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case 4:
                str = "attribute";
                i2 = 1;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case 5:
                str = "attributes";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_child /* 6 */:
                str = "child";
                i2 = 1;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_childIndex /* 7 */:
                str = "childIndex";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case 8:
                str = "children";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_comments /* 9 */:
                str = "comments";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case 10:
                str = "contains";
                i2 = 1;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_copy /* 11 */:
                str = "copy";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_descendants /* 12 */:
                str = "descendants";
                i2 = 1;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_inScopeNamespaces /* 13 */:
                str = "inScopeNamespaces";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_insertChildAfter /* 14 */:
                str2 = "insertChildAfter";
                String str3 = str2;
                i2 = 2;
                str = str3;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_insertChildBefore /* 15 */:
                str2 = "insertChildBefore";
                String str4 = str2;
                i2 = 2;
                str = str4;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case 16:
                str = "hasOwnProperty";
                i2 = 1;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_hasComplexContent /* 17 */:
                str = "hasComplexContent";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_hasSimpleContent /* 18 */:
                str = "hasSimpleContent";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_length /* 19 */:
                str = "length";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case 20:
                str = "localName";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_name /* 21 */:
                str = "name";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_namespace /* 22 */:
                str = "namespace";
                i2 = 1;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case 23:
                str = "namespaceDeclarations";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_nodeKind /* 24 */:
                str = "nodeKind";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_normalize /* 25 */:
                str = "normalize";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_parent /* 26 */:
                str = "parent";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_prependChild /* 27 */:
                str = "prependChild";
                i2 = 1;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_processingInstructions /* 28 */:
                str = "processingInstructions";
                i2 = 1;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_propertyIsEnumerable /* 29 */:
                str = "propertyIsEnumerable";
                i2 = 1;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case 30:
                str = "removeNamespace";
                i2 = 1;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case 31:
                str2 = "replace";
                String str5 = str2;
                i2 = 2;
                str = str5;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_setChildren /* 32 */:
                str = "setChildren";
                i2 = 1;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_setLocalName /* 33 */:
                str = "setLocalName";
                i2 = 1;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_setName /* 34 */:
                str = "setName";
                i2 = 1;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_setNamespace /* 35 */:
                str = "setNamespace";
                i2 = 1;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_text /* 36 */:
                str = "text";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_toString /* 37 */:
                str = "toString";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_toSource /* 38 */:
                str = "toSource";
                i2 = 1;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case Id_toXMLString /* 39 */:
                str = "toXMLString";
                i2 = 1;
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case 40:
                str = "valueOf";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            case 41:
                str = "getXmlObject";
                initPrototypeMethod(XMLOBJECT_TAG, i, str, i2);
                return;
            default:
                throw new IllegalArgumentException(String.valueOf(i));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.mozilla.javascript.EcmaError */
    public Object execIdCall(IdFunctionObject idFunctionObject, Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) throws EcmaError {
        String string;
        QName qNameConstructQName;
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
        switch (iMethodId) {
            case 2:
                return xMLObjectImpl.addNamespace(this.lib.castToNamespace(context, arg(objArr, 0)));
            case 3:
                return xMLObjectImpl.appendChild(arg(objArr, 0));
            case 4:
                return xMLObjectImpl.attribute(this.lib.toAttributeName(context, arg(objArr, 0)));
            case 5:
                return xMLObjectImpl.attributes();
            case Id_child /* 6 */:
                XMLName xMLNameOrIndex = this.lib.toXMLNameOrIndex(context, arg(objArr, 0));
                if (xMLNameOrIndex == null) {
                    return xMLObjectImpl.child(ScriptRuntime.lastUint32Result(context));
                }
                return xMLObjectImpl.child(xMLNameOrIndex);
            case Id_childIndex /* 7 */:
                return ScriptRuntime.wrapInt(xMLObjectImpl.childIndex());
            case 8:
                return xMLObjectImpl.children();
            case Id_comments /* 9 */:
                return xMLObjectImpl.comments();
            case 10:
                return ScriptRuntime.wrapBoolean(xMLObjectImpl.contains(arg(objArr, 0)));
            case Id_copy /* 11 */:
                return xMLObjectImpl.copy();
            case Id_descendants /* 12 */:
                return xMLObjectImpl.descendants(objArr.length == 0 ? XMLName.formStar() : this.lib.toXMLName(context, objArr[0]));
            case Id_inScopeNamespaces /* 13 */:
                return context.newArray(scriptable, xMLObjectImpl.inScopeNamespaces());
            case Id_insertChildAfter /* 14 */:
                return xMLObjectImpl.insertChildAfter(arg(objArr, 0), arg(objArr, 1));
            case Id_insertChildBefore /* 15 */:
                return xMLObjectImpl.insertChildBefore(arg(objArr, 0), arg(objArr, 1));
            case 16:
                return ScriptRuntime.wrapBoolean(xMLObjectImpl.hasOwnProperty(this.lib.toXMLName(context, arg(objArr, 0))));
            case Id_hasComplexContent /* 17 */:
                return ScriptRuntime.wrapBoolean(xMLObjectImpl.hasComplexContent());
            case Id_hasSimpleContent /* 18 */:
                return ScriptRuntime.wrapBoolean(xMLObjectImpl.hasSimpleContent());
            case Id_length /* 19 */:
                return ScriptRuntime.wrapInt(xMLObjectImpl.length());
            case 20:
                return xMLObjectImpl.localName();
            case Id_name /* 21 */:
                return xMLObjectImpl.name();
            case Id_namespace /* 22 */:
                return xMLObjectImpl.namespace(objArr.length > 0 ? ScriptRuntime.toString(objArr[0]) : null);
            case 23:
                return context.newArray(scriptable, xMLObjectImpl.namespaceDeclarations());
            case Id_nodeKind /* 24 */:
                return xMLObjectImpl.nodeKind();
            case Id_normalize /* 25 */:
                xMLObjectImpl.normalize();
                return Undefined.instance;
            case Id_parent /* 26 */:
                return xMLObjectImpl.parent();
            case Id_prependChild /* 27 */:
                return xMLObjectImpl.prependChild(arg(objArr, 0));
            case Id_processingInstructions /* 28 */:
                return xMLObjectImpl.processingInstructions(objArr.length > 0 ? this.lib.toXMLName(context, objArr[0]) : XMLName.formStar());
            case Id_propertyIsEnumerable /* 29 */:
                return ScriptRuntime.wrapBoolean(xMLObjectImpl.propertyIsEnumerable(arg(objArr, 0)));
            case 30:
                return xMLObjectImpl.removeNamespace(this.lib.castToNamespace(context, arg(objArr, 0)));
            case 31:
                XMLName xMLNameOrIndex2 = this.lib.toXMLNameOrIndex(context, arg(objArr, 0));
                Object objArg = arg(objArr, 1);
                if (xMLNameOrIndex2 == null) {
                    return xMLObjectImpl.replace(ScriptRuntime.lastUint32Result(context), objArg);
                }
                return xMLObjectImpl.replace(xMLNameOrIndex2, objArg);
            case Id_setChildren /* 32 */:
                return xMLObjectImpl.setChildren(arg(objArr, 0));
            case Id_setLocalName /* 33 */:
                Object objArg2 = arg(objArr, 0);
                if (objArg2 instanceof QName) {
                    string = ((QName) objArg2).localName();
                } else {
                    string = ScriptRuntime.toString(objArg2);
                }
                xMLObjectImpl.setLocalName(string);
                return Undefined.instance;
            case Id_setName /* 34 */:
                Object obj = objArr.length != 0 ? objArr[0] : Undefined.instance;
                if (obj instanceof QName) {
                    QName qName = (QName) obj;
                    if (qName.uri() == null) {
                        qNameConstructQName = this.lib.constructQNameFromString(context, qName.localName());
                    } else {
                        qNameConstructQName = this.lib.constructQName(context, qName);
                    }
                } else {
                    qNameConstructQName = this.lib.constructQName(context, obj);
                }
                xMLObjectImpl.setName(qNameConstructQName);
                return Undefined.instance;
            case Id_setNamespace /* 35 */:
                xMLObjectImpl.setNamespace(this.lib.castToNamespace(context, arg(objArr, 0)));
                return Undefined.instance;
            case Id_text /* 36 */:
                return xMLObjectImpl.text();
            case Id_toString /* 37 */:
                return xMLObjectImpl.toString();
            case Id_toSource /* 38 */:
                return xMLObjectImpl.toSource(ScriptRuntime.toInt32(objArr, 0));
            case Id_toXMLString /* 39 */:
                return xMLObjectImpl.toXMLString(ScriptRuntime.toInt32(objArr, 0));
            case 40:
                return xMLObjectImpl.valueOf();
            case 41:
                return Context.javaToJS(xMLObjectImpl.getXmlObject(), scriptable);
            default:
                throw new IllegalArgumentException(String.valueOf(iMethodId));
        }
    }

    private static Object arg(Object[] objArr, int i) {
        return i < objArr.length ? objArr[i] : Undefined.instance;
    }
}
