package org.mozilla.javascript;

import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class NativeObject extends IdScriptableObject implements Map {
    private static final int ConstructorId_create = -9;
    private static final int ConstructorId_defineProperties = -8;
    private static final int ConstructorId_defineProperty = -5;
    private static final int ConstructorId_freeze = -13;
    private static final int ConstructorId_getOwnPropertyDescriptor = -4;
    private static final int ConstructorId_getOwnPropertyNames = -3;
    private static final int ConstructorId_getPrototypeOf = -1;
    private static final int ConstructorId_isExtensible = -6;
    private static final int ConstructorId_isFrozen = -11;
    private static final int ConstructorId_isSealed = -10;
    private static final int ConstructorId_keys = -2;
    private static final int ConstructorId_preventExtensions = -7;
    private static final int ConstructorId_seal = -12;
    private static final int Id___defineGetter__ = 9;
    private static final int Id___defineSetter__ = 10;
    private static final int Id___lookupGetter__ = 11;
    private static final int Id___lookupSetter__ = 12;
    private static final int Id_constructor = 1;
    private static final int Id_hasOwnProperty = 5;
    private static final int Id_isPrototypeOf = 7;
    private static final int Id_propertyIsEnumerable = 6;
    private static final int Id_toLocaleString = 3;
    private static final int Id_toSource = 8;
    private static final int Id_toString = 2;
    private static final int Id_valueOf = 4;
    private static final int MAX_PROTOTYPE_ID = 12;
    private static final Object OBJECT_TAG = "Object";
    static final long serialVersionUID = -6345305608474346996L;

    static void init(Scriptable scriptable, boolean z) {
        new NativeObject().exportAsJSClass(12, scriptable, z);
    }

    @Override // org.mozilla.javascript.ScriptableObject, org.mozilla.javascript.Scriptable
    public String getClassName() {
        return "Object";
    }

    public String toString() {
        return ScriptRuntime.defaultObjectToString(this);
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    protected void fillConstructorProperties(IdFunctionObject idFunctionObject) {
        Object obj = OBJECT_TAG;
        addIdFunctionProperty(idFunctionObject, obj, -1, "getPrototypeOf", 1);
        addIdFunctionProperty(idFunctionObject, obj, -2, "keys", 1);
        addIdFunctionProperty(idFunctionObject, obj, -3, "getOwnPropertyNames", 1);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_getOwnPropertyDescriptor, "getOwnPropertyDescriptor", 2);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_defineProperty, "defineProperty", 3);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_isExtensible, "isExtensible", 1);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_preventExtensions, "preventExtensions", 1);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_defineProperties, "defineProperties", 2);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_create, "create", 2);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_isSealed, "isSealed", 1);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_isFrozen, "isFrozen", 1);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_seal, "seal", 1);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_freeze, "freeze", 1);
        super.fillConstructorProperties(idFunctionObject);
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    protected void initPrototypeId(int i) {
        String str;
        String str2;
        int i2 = 1;
        switch (i) {
            case 1:
                str = "constructor";
                initPrototypeMethod(OBJECT_TAG, i, str, i2);
                return;
            case 2:
                str = "toString";
                i2 = 0;
                initPrototypeMethod(OBJECT_TAG, i, str, i2);
                return;
            case 3:
                str = "toLocaleString";
                i2 = 0;
                initPrototypeMethod(OBJECT_TAG, i, str, i2);
                return;
            case 4:
                str = "valueOf";
                i2 = 0;
                initPrototypeMethod(OBJECT_TAG, i, str, i2);
                return;
            case 5:
                str = "hasOwnProperty";
                initPrototypeMethod(OBJECT_TAG, i, str, i2);
                return;
            case 6:
                str = "propertyIsEnumerable";
                initPrototypeMethod(OBJECT_TAG, i, str, i2);
                return;
            case 7:
                str = "isPrototypeOf";
                initPrototypeMethod(OBJECT_TAG, i, str, i2);
                return;
            case 8:
                str = "toSource";
                i2 = 0;
                initPrototypeMethod(OBJECT_TAG, i, str, i2);
                return;
            case 9:
                str2 = "__defineGetter__";
                i2 = 2;
                str = str2;
                initPrototypeMethod(OBJECT_TAG, i, str, i2);
                return;
            case 10:
                str2 = "__defineSetter__";
                i2 = 2;
                str = str2;
                initPrototypeMethod(OBJECT_TAG, i, str, i2);
                return;
            case 11:
                str = "__lookupGetter__";
                initPrototypeMethod(OBJECT_TAG, i, str, i2);
                return;
            case 12:
                str = "__lookupSetter__";
                initPrototypeMethod(OBJECT_TAG, i, str, i2);
                return;
            default:
                throw new IllegalArgumentException(String.valueOf(i));
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0115 A[PHI: r8
  0x0115: PHI (r8v48 boolean) = (r8v47 boolean), (r8v47 boolean), (r8v49 boolean), (r8v49 boolean) binds: [B:93:0x0102, B:95:0x0106, B:86:0x00ee, B:88:0x00f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:77:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:99:0x0112  */
    @Override // org.mozilla.javascript.IdScriptableObject, org.mozilla.javascript.IdFunctionCall
    public Object execIdCall(IdFunctionObject idFunctionObject, Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        Object obj;
        boolean zHas;
        Object getterOrSetter;
        Scriptable prototype;
        if (!idFunctionObject.hasTag(OBJECT_TAG)) {
            return super.execIdCall(idFunctionObject, context, scriptable, scriptable2, objArr);
        }
        int iMethodId = idFunctionObject.methodId();
        boolean z = true;
        boolean z2 = false;
        boolean zHas2 = false;
        switch (iMethodId) {
            case ConstructorId_freeze /* -13 */:
                ScriptableObject scriptableObjectEnsureScriptableObject = ensureScriptableObject(objArr.length < 1 ? Undefined.instance : objArr[0]);
                for (Object obj2 : scriptableObjectEnsureScriptableObject.getAllIds()) {
                    ScriptableObject ownPropertyDescriptor = scriptableObjectEnsureScriptableObject.getOwnPropertyDescriptor(context, obj2);
                    if (isDataDescriptor(ownPropertyDescriptor) && Boolean.TRUE.equals(ownPropertyDescriptor.get("writable"))) {
                        ownPropertyDescriptor.put("writable", ownPropertyDescriptor, Boolean.FALSE);
                    }
                    if (Boolean.TRUE.equals(ownPropertyDescriptor.get("configurable"))) {
                        ownPropertyDescriptor.put("configurable", ownPropertyDescriptor, Boolean.FALSE);
                    }
                    scriptableObjectEnsureScriptableObject.defineOwnProperty(context, obj2, ownPropertyDescriptor, false);
                }
                scriptableObjectEnsureScriptableObject.preventExtensions();
                return scriptableObjectEnsureScriptableObject;
            case ConstructorId_seal /* -12 */:
                ScriptableObject scriptableObjectEnsureScriptableObject2 = ensureScriptableObject(objArr.length < 1 ? Undefined.instance : objArr[0]);
                for (Object obj3 : scriptableObjectEnsureScriptableObject2.getAllIds()) {
                    ScriptableObject ownPropertyDescriptor2 = scriptableObjectEnsureScriptableObject2.getOwnPropertyDescriptor(context, obj3);
                    if (Boolean.TRUE.equals(ownPropertyDescriptor2.get("configurable"))) {
                        ownPropertyDescriptor2.put("configurable", ownPropertyDescriptor2, Boolean.FALSE);
                        scriptableObjectEnsureScriptableObject2.defineOwnProperty(context, obj3, ownPropertyDescriptor2, false);
                    }
                }
                scriptableObjectEnsureScriptableObject2.preventExtensions();
                return scriptableObjectEnsureScriptableObject2;
            case ConstructorId_isFrozen /* -11 */:
                ScriptableObject scriptableObjectEnsureScriptableObject3 = ensureScriptableObject(objArr.length < 1 ? Undefined.instance : objArr[0]);
                if (scriptableObjectEnsureScriptableObject3.isExtensible()) {
                    return Boolean.FALSE;
                }
                for (Object obj4 : scriptableObjectEnsureScriptableObject3.getAllIds()) {
                    ScriptableObject ownPropertyDescriptor3 = scriptableObjectEnsureScriptableObject3.getOwnPropertyDescriptor(context, obj4);
                    if (Boolean.TRUE.equals(ownPropertyDescriptor3.get("configurable"))) {
                        return Boolean.FALSE;
                    }
                    if (isDataDescriptor(ownPropertyDescriptor3) && Boolean.TRUE.equals(ownPropertyDescriptor3.get("writable"))) {
                        return Boolean.FALSE;
                    }
                }
                return Boolean.TRUE;
            case ConstructorId_isSealed /* -10 */:
                ScriptableObject scriptableObjectEnsureScriptableObject4 = ensureScriptableObject(objArr.length < 1 ? Undefined.instance : objArr[0]);
                if (scriptableObjectEnsureScriptableObject4.isExtensible()) {
                    return Boolean.FALSE;
                }
                for (Object obj5 : scriptableObjectEnsureScriptableObject4.getAllIds()) {
                    if (Boolean.TRUE.equals(scriptableObjectEnsureScriptableObject4.getOwnPropertyDescriptor(context, obj5).get("configurable"))) {
                        return Boolean.FALSE;
                    }
                }
                return Boolean.TRUE;
            case ConstructorId_create /* -9 */:
                Object obj6 = objArr.length < 1 ? Undefined.instance : objArr[0];
                Scriptable scriptableEnsureScriptable = obj6 == null ? null : ensureScriptable(obj6);
                NativeObject nativeObject = new NativeObject();
                nativeObject.setParentScope(getParentScope());
                nativeObject.setPrototype(scriptableEnsureScriptable);
                if (objArr.length > 1 && objArr[1] != Undefined.instance) {
                    nativeObject.defineOwnProperties(context, ensureScriptableObject(Context.toObject(objArr[1], getParentScope())));
                }
                return nativeObject;
            case ConstructorId_defineProperties /* -8 */:
                ScriptableObject scriptableObjectEnsureScriptableObject5 = ensureScriptableObject(objArr.length < 1 ? Undefined.instance : objArr[0]);
                scriptableObjectEnsureScriptableObject5.defineOwnProperties(context, ensureScriptableObject(Context.toObject(objArr.length < 2 ? Undefined.instance : objArr[1], getParentScope())));
                return scriptableObjectEnsureScriptableObject5;
            case ConstructorId_preventExtensions /* -7 */:
                ScriptableObject scriptableObjectEnsureScriptableObject6 = ensureScriptableObject(objArr.length < 1 ? Undefined.instance : objArr[0]);
                scriptableObjectEnsureScriptableObject6.preventExtensions();
                return scriptableObjectEnsureScriptableObject6;
            case ConstructorId_isExtensible /* -6 */:
                return Boolean.valueOf(ensureScriptableObject(objArr.length < 1 ? Undefined.instance : objArr[0]).isExtensible());
            case ConstructorId_defineProperty /* -5 */:
                ScriptableObject scriptableObjectEnsureScriptableObject7 = ensureScriptableObject(objArr.length < 1 ? Undefined.instance : objArr[0]);
                scriptableObjectEnsureScriptableObject7.defineOwnProperty(context, objArr.length < 2 ? Undefined.instance : objArr[1], ensureScriptableObject(objArr.length < 3 ? Undefined.instance : objArr[2]));
                return scriptableObjectEnsureScriptableObject7;
            case ConstructorId_getOwnPropertyDescriptor /* -4 */:
                ScriptableObject ownPropertyDescriptor4 = ensureScriptableObject(objArr.length < 1 ? Undefined.instance : objArr[0]).getOwnPropertyDescriptor(context, ScriptRuntime.toString(objArr.length < 2 ? Undefined.instance : objArr[1]));
                return ownPropertyDescriptor4 == null ? Undefined.instance : ownPropertyDescriptor4;
            case -3:
                Object[] allIds = ensureScriptableObject(objArr.length < 1 ? Undefined.instance : objArr[0]).getAllIds();
                for (int i = 0; i < allIds.length; i++) {
                    allIds[i] = ScriptRuntime.toString(allIds[i]);
                }
                return context.newArray(scriptable, allIds);
            case -2:
                Object[] ids = ensureScriptable(objArr.length < 1 ? Undefined.instance : objArr[0]).getIds();
                for (int i2 = 0; i2 < ids.length; i2++) {
                    ids[i2] = ScriptRuntime.toString(ids[i2]);
                }
                return context.newArray(scriptable, ids);
            case -1:
                return ensureScriptable(objArr.length < 1 ? Undefined.instance : objArr[0]).getPrototype();
            case 0:
            default:
                throw new IllegalArgumentException(String.valueOf(iMethodId));
            case 1:
                if (scriptable2 != null) {
                    return idFunctionObject.construct(context, scriptable, objArr);
                }
                if (objArr.length == 0 || (obj = objArr[0]) == null || obj == Undefined.instance) {
                    return new NativeObject();
                }
                return ScriptRuntime.toObject(context, scriptable, objArr[0]);
            case 2:
            case 3:
                if (context.hasFeature(4)) {
                    String strDefaultObjectToSource = ScriptRuntime.defaultObjectToSource(context, scriptable, scriptable2, objArr);
                    int length = strDefaultObjectToSource.length();
                    if (length == 0 || strDefaultObjectToSource.charAt(0) != '(') {
                        return strDefaultObjectToSource;
                    }
                    int i3 = length - 1;
                    return strDefaultObjectToSource.charAt(i3) == ')' ? strDefaultObjectToSource.substring(1, i3) : strDefaultObjectToSource;
                }
                return ScriptRuntime.defaultObjectToString(scriptable2);
            case 4:
                return scriptable2;
            case 5:
                if (objArr.length != 0) {
                    String stringIdOrIndex = ScriptRuntime.toStringIdOrIndex(context, objArr[0]);
                    if (stringIdOrIndex == null) {
                        zHas2 = scriptable2.has(ScriptRuntime.lastIndexResult(context), scriptable2);
                    } else {
                        zHas2 = scriptable2.has(stringIdOrIndex, scriptable2);
                    }
                }
                return ScriptRuntime.wrapBoolean(zHas2);
            case 6:
                if (objArr.length != 0) {
                    String stringIdOrIndex2 = ScriptRuntime.toStringIdOrIndex(context, objArr[0]);
                    if (stringIdOrIndex2 == null) {
                        int iLastIndexResult = ScriptRuntime.lastIndexResult(context);
                        zHas = scriptable2.has(iLastIndexResult, scriptable2);
                        if (zHas && (scriptable2 instanceof ScriptableObject)) {
                            if ((((ScriptableObject) scriptable2).getAttributes(iLastIndexResult) & 2) != 0) {
                                z = false;
                            }
                            z2 = z;
                        } else {
                            z2 = zHas;
                        }
                    } else {
                        zHas = scriptable2.has(stringIdOrIndex2, scriptable2);
                        if (zHas && (scriptable2 instanceof ScriptableObject)) {
                            if ((((ScriptableObject) scriptable2).getAttributes(stringIdOrIndex2) & 2) != 0) {
                                z = false;
                            }
                            z2 = z;
                        } else {
                            z2 = zHas;
                        }
                    }
                }
                return ScriptRuntime.wrapBoolean(z2);
            case 7:
                if (objArr.length != 0) {
                    Object obj7 = objArr[0];
                    if (obj7 instanceof Scriptable) {
                        Scriptable prototype2 = (Scriptable) obj7;
                        do {
                            prototype2 = prototype2.getPrototype();
                            if (prototype2 == scriptable2) {
                            }
                        } while (prototype2 != null);
                        z = false;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return ScriptRuntime.wrapBoolean(z);
            case 8:
                return ScriptRuntime.defaultObjectToSource(context, scriptable, scriptable2, objArr);
            case 9:
            case 10:
                if (objArr.length < 2 || !(objArr[1] instanceof Callable)) {
                    throw ScriptRuntime.notFunctionError(objArr.length >= 2 ? objArr[1] : Undefined.instance);
                }
                if (!(scriptable2 instanceof ScriptableObject)) {
                    throw Context.reportRuntimeError2("msg.extend.scriptable", scriptable2.getClass().getName(), String.valueOf(objArr[0]));
                }
                ScriptableObject scriptableObject = (ScriptableObject) scriptable2;
                String stringIdOrIndex3 = ScriptRuntime.toStringIdOrIndex(context, objArr[0]);
                scriptableObject.setGetterOrSetter(stringIdOrIndex3, stringIdOrIndex3 != null ? 0 : ScriptRuntime.lastIndexResult(context), (Callable) objArr[1], iMethodId == 10);
                if (scriptableObject instanceof NativeArray) {
                    ((NativeArray) scriptableObject).setDenseOnly(false);
                }
                return Undefined.instance;
            case 11:
            case 12:
                if (objArr.length < 1 || !(scriptable2 instanceof ScriptableObject)) {
                    return Undefined.instance;
                }
                ScriptableObject scriptableObject2 = (ScriptableObject) scriptable2;
                String stringIdOrIndex4 = ScriptRuntime.toStringIdOrIndex(context, objArr[0]);
                int iLastIndexResult2 = stringIdOrIndex4 != null ? 0 : ScriptRuntime.lastIndexResult(context);
                z = iMethodId == 12;
                while (true) {
                    getterOrSetter = scriptableObject2.getGetterOrSetter(stringIdOrIndex4, iLastIndexResult2, z);
                    if (getterOrSetter == null && (prototype = scriptableObject2.getPrototype()) != null && (prototype instanceof ScriptableObject)) {
                        scriptableObject2 = (ScriptableObject) prototype;
                    }
                }
                return getterOrSetter != null ? getterOrSetter : Undefined.instance;
        }
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        if (obj instanceof String) {
            return has((String) obj, this);
        }
        if (obj instanceof Number) {
            return has(((Number) obj).intValue(), this);
        }
        return false;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        for (Object obj2 : values()) {
            if (obj == obj2) {
                return true;
            }
            if (obj != null && obj.equals(obj2)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        Object obj2 = get(obj);
        if (obj instanceof String) {
            delete((String) obj);
            return obj2;
        }
        if (obj instanceof Number) {
            delete(((Number) obj).intValue());
        }
        return obj2;
    }

    @Override // java.util.Map
    public Set<Object> keySet() {
        return new KeySet();
    }

    @Override // java.util.Map
    public Collection<Object> values() {
        return new ValueCollection();
    }

    @Override // java.util.Map
    public Set<Map.Entry<Object, Object>> entrySet() {
        return new EntrySet();
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException();
    }

    class EntrySet extends AbstractSet<Map.Entry<Object, Object>> {
        EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<Object, Object>> iterator() {
            return new Iterator<Map.Entry<Object, Object>>() { // from class: org.mozilla.javascript.NativeObject.EntrySet.1
                Object[] ids;
                Object key = null;
                int index = 0;

                {
                    this.ids = NativeObject.this.getIds();
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.index < this.ids.length;
                }

                @Override // java.util.Iterator
                public Map.Entry<Object, Object> next() {
                    Object[] objArr = this.ids;
                    int i = this.index;
                    this.index = i + 1;
                    final Object obj = objArr[i];
                    this.key = obj;
                    final Object obj2 = NativeObject.this.get(this.key);
                    return new Map.Entry<Object, Object>() { // from class: org.mozilla.javascript.NativeObject.EntrySet.1.1
                        @Override // java.util.Map.Entry
                        public Object getKey() {
                            return obj;
                        }

                        @Override // java.util.Map.Entry
                        public Object getValue() {
                            return obj2;
                        }

                        @Override // java.util.Map.Entry
                        public Object setValue(Object obj3) {
                            throw new UnsupportedOperationException();
                        }

                        @Override // java.util.Map.Entry
                        public boolean equals(Object obj3) {
                            if (!(obj3 instanceof Map.Entry)) {
                                return false;
                            }
                            Map.Entry entry = (Map.Entry) obj3;
                            Object obj4 = obj;
                            if (obj4 != null ? obj4.equals(entry.getKey()) : entry.getKey() == null) {
                                Object obj5 = obj2;
                                if (obj5 == null) {
                                    if (entry.getValue() == null) {
                                        return true;
                                    }
                                } else if (obj5.equals(entry.getValue())) {
                                    return true;
                                }
                            }
                            return false;
                        }

                        @Override // java.util.Map.Entry
                        public int hashCode() {
                            Object obj3 = obj;
                            int iHashCode = obj3 == null ? 0 : obj3.hashCode();
                            Object obj4 = obj2;
                            return iHashCode ^ (obj4 != null ? obj4.hashCode() : 0);
                        }

                        public String toString() {
                            return obj + "=" + obj2;
                        }
                    };
                }

                @Override // java.util.Iterator
                public void remove() {
                    if (this.key == null) {
                        throw new IllegalStateException();
                    }
                    NativeObject.this.remove(this.key);
                    this.key = null;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return NativeObject.this.size();
        }
    }

    class KeySet extends AbstractSet<Object> {
        KeySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return NativeObject.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Object> iterator() {
            return new Iterator<Object>() { // from class: org.mozilla.javascript.NativeObject.KeySet.1
                Object[] ids;
                int index = 0;
                Object key;

                {
                    this.ids = NativeObject.this.getIds();
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.index < this.ids.length;
                }

                @Override // java.util.Iterator
                public Object next() {
                    try {
                        Object[] objArr = this.ids;
                        int i = this.index;
                        this.index = i + 1;
                        Object obj = objArr[i];
                        this.key = obj;
                        return obj;
                    } catch (ArrayIndexOutOfBoundsException unused) {
                        this.key = null;
                        throw new NoSuchElementException();
                    }
                }

                @Override // java.util.Iterator
                public void remove() {
                    if (this.key == null) {
                        throw new IllegalStateException();
                    }
                    NativeObject.this.remove(this.key);
                    this.key = null;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return NativeObject.this.size();
        }
    }

    class ValueCollection extends AbstractCollection<Object> {
        ValueCollection() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Object> iterator() {
            return new Iterator<Object>() { // from class: org.mozilla.javascript.NativeObject.ValueCollection.1
                Object[] ids;
                int index = 0;
                Object key;

                {
                    this.ids = NativeObject.this.getIds();
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.index < this.ids.length;
                }

                @Override // java.util.Iterator
                public Object next() {
                    NativeObject nativeObject = NativeObject.this;
                    Object[] objArr = this.ids;
                    int i = this.index;
                    this.index = i + 1;
                    Object obj = objArr[i];
                    this.key = obj;
                    return nativeObject.get(obj);
                }

                @Override // java.util.Iterator
                public void remove() {
                    if (this.key == null) {
                        throw new IllegalStateException();
                    }
                    NativeObject.this.remove(this.key);
                    this.key = null;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return NativeObject.this.size();
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0089  */
    @Override // org.mozilla.javascript.IdScriptableObject
    protected int findPrototypeId(String str) {
        String str2;
        int length = str.length();
        int i = 7;
        if (length == 7) {
            str2 = "valueOf";
            i = 4;
        } else if (length == 8) {
            char cCharAt = str.charAt(3);
            if (cCharAt == 'o') {
                str2 = "toSource";
                i = 8;
            } else if (cCharAt == 't') {
                str2 = "toString";
                i = 2;
            } else {
                str2 = null;
                i = 0;
            }
        } else if (length == 11) {
            str2 = "constructor";
            i = 1;
        } else if (length == 16) {
            char cCharAt2 = str.charAt(2);
            if (cCharAt2 == 'd') {
                char cCharAt3 = str.charAt(8);
                if (cCharAt3 == 'G') {
                    str2 = "__defineGetter__";
                    i = 9;
                } else if (cCharAt3 == 'S') {
                    str2 = "__defineSetter__";
                    i = 10;
                } else {
                    str2 = null;
                    i = 0;
                }
            } else if (cCharAt2 != 'l') {
                str2 = null;
                i = 0;
            } else {
                char cCharAt4 = str.charAt(8);
                if (cCharAt4 == 'G') {
                    str2 = "__lookupGetter__";
                    i = 11;
                } else if (cCharAt4 == 'S') {
                    str2 = "__lookupSetter__";
                    i = 12;
                } else {
                    str2 = null;
                    i = 0;
                }
            }
        } else if (length == 20) {
            str2 = "propertyIsEnumerable";
            i = 6;
        } else if (length == 13) {
            str2 = "isPrototypeOf";
        } else if (length == 14) {
            char cCharAt5 = str.charAt(0);
            if (cCharAt5 == 'h') {
                str2 = "hasOwnProperty";
                i = 5;
            } else if (cCharAt5 == 't') {
                str2 = "toLocaleString";
                i = 3;
            } else {
                str2 = null;
                i = 0;
            }
        } else {
            str2 = null;
            i = 0;
        }
        if (str2 == null || str2 == str || str2.equals(str)) {
            return i;
        }
        return 0;
    }
}
