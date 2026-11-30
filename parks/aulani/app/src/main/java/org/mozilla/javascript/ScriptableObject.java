package org.mozilla.javascript;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.mozilla.javascript.annotations.JSConstructor;
import org.mozilla.javascript.annotations.JSFunction;
import org.mozilla.javascript.annotations.JSGetter;
import org.mozilla.javascript.annotations.JSSetter;
import org.mozilla.javascript.annotations.JSStaticFunction;
import org.mozilla.javascript.debug.DebuggableObject;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public abstract class ScriptableObject implements Scriptable, Serializable, DebuggableObject, ConstProperties {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int CONST = 13;
    public static final int DONTENUM = 2;
    public static final int EMPTY = 0;
    private static final int INITIAL_SLOT_SIZE = 4;
    public static final int PERMANENT = 4;
    public static final int READONLY = 1;
    private static final int SLOT_CONVERT_ACCESSOR_TO_DATA = 5;
    private static final int SLOT_MODIFY = 2;
    private static final int SLOT_MODIFY_CONST = 3;
    private static final int SLOT_MODIFY_GETTER_SETTER = 4;
    private static final int SLOT_QUERY = 1;
    public static final int UNINITIALIZED_CONST = 8;
    static final long serialVersionUID = 2829861078851942586L;
    private volatile Map<Object, Object> associatedValues;
    private int count;
    private transient Slot firstAdded;
    private boolean isExtensible = true;
    private transient Slot lastAdded;
    private Scriptable parentScopeObject;
    private Scriptable prototypeObject;
    private transient Slot[] slots;

    private static int getSlotIndex(int i, int i2) {
        return (i - 1) & i2;
    }

    public boolean avoidObjectDetection() {
        return false;
    }

    @Override // org.mozilla.javascript.Scriptable
    public abstract String getClassName();

    private static class Slot implements Serializable {
        private static final long serialVersionUID = -6090581677123995491L;
        private volatile short attributes;
        int indexOrHash;
        String name;
        transient Slot next;
        volatile transient Slot orderedNext;
        volatile Object value;
        volatile transient boolean wasDeleted;

        Slot(String str, int i, int i2) {
            this.name = str;
            this.indexOrHash = i;
            this.attributes = (short) i2;
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            String str = this.name;
            if (str != null) {
                this.indexOrHash = str.hashCode();
            }
        }

        boolean setValue(Object obj, Scriptable scriptable, Scriptable scriptable2) {
            if ((this.attributes & 1) != 0) {
                return true;
            }
            if (scriptable != scriptable2) {
                return false;
            }
            this.value = obj;
            return true;
        }

        Object getValue(Scriptable scriptable) {
            return this.value;
        }

        int getAttributes() {
            return this.attributes;
        }

        synchronized void setAttributes(int i) {
            ScriptableObject.checkValidAttributes(i);
            this.attributes = (short) i;
        }

        void markDeleted() {
            this.wasDeleted = true;
            this.value = null;
            this.name = null;
        }

        ScriptableObject getPropertyDescriptor(Context context, Scriptable scriptable) {
            return ScriptableObject.buildDataDescriptor(scriptable, this.value, this.attributes);
        }
    }

    protected static ScriptableObject buildDataDescriptor(Scriptable scriptable, Object obj, int i) {
        NativeObject nativeObject = new NativeObject();
        ScriptRuntime.setBuiltinProtoAndParent(nativeObject, scriptable, TopLevel.Builtins.Object);
        nativeObject.defineProperty(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, obj, 0);
        nativeObject.defineProperty("writable", Boolean.valueOf((i & 1) == 0), 0);
        nativeObject.defineProperty("enumerable", Boolean.valueOf((i & 2) == 0), 0);
        nativeObject.defineProperty("configurable", Boolean.valueOf((i & 4) == 0), 0);
        return nativeObject;
    }

    private static final class GetterSlot extends Slot {
        static final long serialVersionUID = -4900574849788797588L;
        Object getter;
        Object setter;

        GetterSlot(String str, int i, int i2) {
            super(str, i, i2);
        }

        @Override // org.mozilla.javascript.ScriptableObject.Slot
        ScriptableObject getPropertyDescriptor(Context context, Scriptable scriptable) {
            int attributes = getAttributes();
            NativeObject nativeObject = new NativeObject();
            ScriptRuntime.setBuiltinProtoAndParent(nativeObject, scriptable, TopLevel.Builtins.Object);
            nativeObject.defineProperty("enumerable", Boolean.valueOf((attributes & 2) == 0), 0);
            nativeObject.defineProperty("configurable", Boolean.valueOf((attributes & 4) == 0), 0);
            Object obj = this.getter;
            if (obj != null) {
                nativeObject.defineProperty("get", obj, 0);
            }
            Object obj2 = this.setter;
            if (obj2 != null) {
                nativeObject.defineProperty("set", obj2, 0);
            }
            return nativeObject;
        }

        @Override // org.mozilla.javascript.ScriptableObject.Slot
        boolean setValue(Object obj, Scriptable scriptable, Scriptable scriptable2) {
            Object obj2;
            Object[] objArr;
            if (this.setter == null) {
                if (this.getter != null) {
                    if (Context.getContext().hasFeature(11)) {
                        throw ScriptRuntime.typeError1("msg.set.prop.no.setter", this.name);
                    }
                    return true;
                }
                return super.setValue(obj, scriptable, scriptable2);
            }
            Context context = Context.getContext();
            Object obj3 = this.setter;
            if (obj3 instanceof MemberBox) {
                MemberBox memberBox = (MemberBox) obj3;
                Class<?>[] clsArr = memberBox.argTypes;
                Object objConvertArg = FunctionObject.convertArg(context, scriptable2, obj, FunctionObject.getTypeTag(clsArr[clsArr.length - 1]));
                if (memberBox.delegateTo == null) {
                    objArr = new Object[]{objConvertArg};
                    obj2 = scriptable2;
                } else {
                    Object[] objArr2 = {scriptable2, objConvertArg};
                    obj2 = memberBox.delegateTo;
                    objArr = objArr2;
                }
                memberBox.invoke(obj2, objArr);
            } else if (obj3 instanceof Function) {
                Function function = (Function) obj3;
                function.call(context, function.getParentScope(), scriptable2, new Object[]{obj});
            }
            return true;
        }

        @Override // org.mozilla.javascript.ScriptableObject.Slot
        Object getValue(Scriptable scriptable) {
            Object obj;
            Object[] objArr;
            Object obj2 = this.getter;
            if (obj2 != null) {
                if (obj2 instanceof MemberBox) {
                    MemberBox memberBox = (MemberBox) obj2;
                    if (memberBox.delegateTo == null) {
                        objArr = ScriptRuntime.emptyArgs;
                        obj = scriptable;
                    } else {
                        Object[] objArr2 = {scriptable};
                        obj = memberBox.delegateTo;
                        objArr = objArr2;
                    }
                    return memberBox.invoke(obj, objArr);
                }
                if (obj2 instanceof Function) {
                    Function function = (Function) obj2;
                    return function.call(Context.getContext(), function.getParentScope(), scriptable, ScriptRuntime.emptyArgs);
                }
            }
            Object obj3 = this.value;
            if (!(obj3 instanceof LazilyLoadedCtor)) {
                return obj3;
            }
            LazilyLoadedCtor lazilyLoadedCtor = (LazilyLoadedCtor) obj3;
            try {
                lazilyLoadedCtor.init();
                return lazilyLoadedCtor.getValue();
            } finally {
                this.value = lazilyLoadedCtor.getValue();
            }
        }

        @Override // org.mozilla.javascript.ScriptableObject.Slot
        void markDeleted() {
            super.markDeleted();
            this.getter = null;
            this.setter = null;
        }
    }

    private static class RelinkedSlot extends Slot {
        final Slot slot;

        RelinkedSlot(Slot slot) {
            super(slot.name, slot.indexOrHash, slot.attributes);
            this.slot = ScriptableObject.unwrapSlot(slot);
        }

        @Override // org.mozilla.javascript.ScriptableObject.Slot
        boolean setValue(Object obj, Scriptable scriptable, Scriptable scriptable2) {
            return this.slot.setValue(obj, scriptable, scriptable2);
        }

        @Override // org.mozilla.javascript.ScriptableObject.Slot
        Object getValue(Scriptable scriptable) {
            return this.slot.getValue(scriptable);
        }

        @Override // org.mozilla.javascript.ScriptableObject.Slot
        ScriptableObject getPropertyDescriptor(Context context, Scriptable scriptable) {
            return this.slot.getPropertyDescriptor(context, scriptable);
        }

        @Override // org.mozilla.javascript.ScriptableObject.Slot
        int getAttributes() {
            return this.slot.getAttributes();
        }

        @Override // org.mozilla.javascript.ScriptableObject.Slot
        void setAttributes(int i) {
            this.slot.setAttributes(i);
        }

        @Override // org.mozilla.javascript.ScriptableObject.Slot
        void markDeleted() {
            super.markDeleted();
            this.slot.markDeleted();
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeObject(this.slot);
        }
    }

    static void checkValidAttributes(int i) {
        if ((i & (-16)) != 0) {
            throw new IllegalArgumentException(String.valueOf(i));
        }
    }

    public ScriptableObject() {
    }

    public ScriptableObject(Scriptable scriptable, Scriptable scriptable2) {
        if (scriptable == null) {
            throw new IllegalArgumentException();
        }
        this.parentScopeObject = scriptable;
        this.prototypeObject = scriptable2;
    }

    public String getTypeOf() {
        return avoidObjectDetection() ? "undefined" : "object";
    }

    @Override // org.mozilla.javascript.Scriptable
    public boolean has(String str, Scriptable scriptable) {
        return getSlot(str, 0, 1) != null;
    }

    @Override // org.mozilla.javascript.Scriptable
    public boolean has(int i, Scriptable scriptable) {
        return getSlot((String) null, i, 1) != null;
    }

    @Override // org.mozilla.javascript.Scriptable
    public Object get(String str, Scriptable scriptable) {
        Slot slot = getSlot(str, 0, 1);
        if (slot == null) {
            return Scriptable.NOT_FOUND;
        }
        return slot.getValue(scriptable);
    }

    @Override // org.mozilla.javascript.Scriptable
    public Object get(int i, Scriptable scriptable) {
        Slot slot = getSlot((String) null, i, 1);
        if (slot == null) {
            return Scriptable.NOT_FOUND;
        }
        return slot.getValue(scriptable);
    }

    @Override // org.mozilla.javascript.Scriptable
    public void put(String str, Scriptable scriptable, Object obj) {
        if (putImpl(str, 0, scriptable, obj)) {
            return;
        }
        if (scriptable == this) {
            throw Kit.codeBug();
        }
        scriptable.put(str, scriptable, obj);
    }

    @Override // org.mozilla.javascript.Scriptable
    public void put(int i, Scriptable scriptable, Object obj) {
        if (putImpl(null, i, scriptable, obj)) {
            return;
        }
        if (scriptable == this) {
            throw Kit.codeBug();
        }
        scriptable.put(i, scriptable, obj);
    }

    @Override // org.mozilla.javascript.Scriptable
    public void delete(String str) {
        checkNotSealed(str, 0);
        removeSlot(str, 0);
    }

    @Override // org.mozilla.javascript.Scriptable
    public void delete(int i) {
        checkNotSealed(null, i);
        removeSlot(null, i);
    }

    @Override // org.mozilla.javascript.ConstProperties
    public void putConst(String str, Scriptable scriptable, Object obj) {
        if (putConstImpl(str, 0, scriptable, obj, 1)) {
            return;
        }
        if (scriptable == this) {
            throw Kit.codeBug();
        }
        if (scriptable instanceof ConstProperties) {
            ((ConstProperties) scriptable).putConst(str, scriptable, obj);
        } else {
            scriptable.put(str, scriptable, obj);
        }
    }

    @Override // org.mozilla.javascript.ConstProperties
    public void defineConst(String str, Scriptable scriptable) {
        if (putConstImpl(str, 0, scriptable, Undefined.instance, 8)) {
            return;
        }
        if (scriptable == this) {
            throw Kit.codeBug();
        }
        if (scriptable instanceof ConstProperties) {
            ((ConstProperties) scriptable).defineConst(str, scriptable);
        }
    }

    @Override // org.mozilla.javascript.ConstProperties
    public boolean isConst(String str) {
        Slot slot = getSlot(str, 0, 1);
        return slot != null && (slot.getAttributes() & 5) == 5;
    }

    public final int getAttributes(String str, Scriptable scriptable) {
        return getAttributes(str);
    }

    public final int getAttributes(int i, Scriptable scriptable) {
        return getAttributes(i);
    }

    public final void setAttributes(String str, Scriptable scriptable, int i) {
        setAttributes(str, i);
    }

    public void setAttributes(int i, Scriptable scriptable, int i2) {
        setAttributes(i, i2);
    }

    public int getAttributes(String str) {
        return findAttributeSlot(str, 0, 1).getAttributes();
    }

    public int getAttributes(int i) {
        return findAttributeSlot(null, i, 1).getAttributes();
    }

    public void setAttributes(String str, int i) {
        checkNotSealed(str, 0);
        findAttributeSlot(str, 0, 2).setAttributes(i);
    }

    public void setAttributes(int i, int i2) {
        checkNotSealed(null, i);
        findAttributeSlot(null, i, 2).setAttributes(i2);
    }

    public void setGetterOrSetter(String str, int i, Callable callable, boolean z) {
        setGetterOrSetter(str, i, callable, z, false);
    }

    private void setGetterOrSetter(String str, int i, Callable callable, boolean z, boolean z2) {
        GetterSlot getterSlot;
        if (str != null && i != 0) {
            throw new IllegalArgumentException(str);
        }
        if (!z2) {
            checkNotSealed(str, i);
        }
        if (isExtensible()) {
            getterSlot = (GetterSlot) getSlot(str, i, 4);
        } else {
            Slot slotUnwrapSlot = unwrapSlot(getSlot(str, i, 1));
            if (!(slotUnwrapSlot instanceof GetterSlot)) {
                return;
            } else {
                getterSlot = (GetterSlot) slotUnwrapSlot;
            }
        }
        if (!z2 && (getterSlot.getAttributes() & 1) != 0) {
            throw Context.reportRuntimeError1("msg.modify.readonly", str);
        }
        if (z) {
            getterSlot.setter = callable;
        } else {
            getterSlot.getter = callable;
        }
        getterSlot.value = Undefined.instance;
    }

    public Object getGetterOrSetter(String str, int i, boolean z) {
        if (str != null && i != 0) {
            throw new IllegalArgumentException(str);
        }
        Slot slotUnwrapSlot = unwrapSlot(getSlot(str, i, 1));
        if (slotUnwrapSlot == null) {
            return null;
        }
        if (slotUnwrapSlot instanceof GetterSlot) {
            GetterSlot getterSlot = (GetterSlot) slotUnwrapSlot;
            Object obj = z ? getterSlot.setter : getterSlot.getter;
            return obj != null ? obj : Undefined.instance;
        }
        return Undefined.instance;
    }

    protected boolean isGetterOrSetter(String str, int i, boolean z) {
        Slot slotUnwrapSlot = unwrapSlot(getSlot(str, i, 1));
        if (!(slotUnwrapSlot instanceof GetterSlot)) {
            return false;
        }
        if (!z || ((GetterSlot) slotUnwrapSlot).setter == null) {
            return (z || ((GetterSlot) slotUnwrapSlot).getter == null) ? false : true;
        }
        return true;
    }

    void addLazilyInitializedValue(String str, int i, LazilyLoadedCtor lazilyLoadedCtor, int i2) {
        if (str != null && i != 0) {
            throw new IllegalArgumentException(str);
        }
        checkNotSealed(str, i);
        GetterSlot getterSlot = (GetterSlot) getSlot(str, i, 4);
        getterSlot.setAttributes(i2);
        getterSlot.getter = null;
        getterSlot.setter = null;
        getterSlot.value = lazilyLoadedCtor;
    }

    @Override // org.mozilla.javascript.Scriptable
    public Scriptable getPrototype() {
        return this.prototypeObject;
    }

    @Override // org.mozilla.javascript.Scriptable
    public void setPrototype(Scriptable scriptable) {
        this.prototypeObject = scriptable;
    }

    @Override // org.mozilla.javascript.Scriptable
    public Scriptable getParentScope() {
        return this.parentScopeObject;
    }

    @Override // org.mozilla.javascript.Scriptable
    public void setParentScope(Scriptable scriptable) {
        this.parentScopeObject = scriptable;
    }

    @Override // org.mozilla.javascript.Scriptable
    public Object[] getIds() {
        return getIds(false);
    }

    public Object[] getAllIds() {
        return getIds(true);
    }

    @Override // org.mozilla.javascript.Scriptable
    public Object getDefaultValue(Class<?> cls) {
        return getDefaultValue(this, cls);
    }

    public static Object getDefaultValue(Scriptable scriptable, Class<?> cls) {
        Object[] objArr;
        String str;
        Context context = null;
        int i = 0;
        while (true) {
            String name = "undefined";
            if (i < 2) {
                boolean z = true;
                if (cls != ScriptRuntime.StringClass ? i != 1 : i != 0) {
                    z = false;
                }
                if (z) {
                    objArr = ScriptRuntime.emptyArgs;
                    str = "toString";
                } else {
                    if (cls != null) {
                        if (cls == ScriptRuntime.StringClass) {
                            name = "string";
                        } else if (cls == ScriptRuntime.ScriptableClass) {
                            name = "object";
                        } else if (cls == ScriptRuntime.FunctionClass) {
                            name = "function";
                        } else if (cls == ScriptRuntime.BooleanClass || cls == Boolean.TYPE) {
                            name = "boolean";
                        } else if (cls == ScriptRuntime.NumberClass || cls == ScriptRuntime.ByteClass || cls == Byte.TYPE || cls == ScriptRuntime.ShortClass || cls == Short.TYPE || cls == ScriptRuntime.IntegerClass || cls == Integer.TYPE || cls == ScriptRuntime.FloatClass || cls == Float.TYPE || cls == ScriptRuntime.DoubleClass || cls == Double.TYPE) {
                            name = "number";
                        } else {
                            throw Context.reportRuntimeError1("msg.invalid.type", cls.toString());
                        }
                    }
                    objArr = new Object[]{name};
                    str = "valueOf";
                }
                Object property = getProperty(scriptable, str);
                if (property instanceof Function) {
                    Function function = (Function) property;
                    if (context == null) {
                        context = Context.getContext();
                    }
                    Object objCall = function.call(context, function.getParentScope(), scriptable, objArr);
                    if (objCall != null) {
                        if ((objCall instanceof Scriptable) && cls != ScriptRuntime.ScriptableClass && cls != ScriptRuntime.FunctionClass) {
                            if (z && (objCall instanceof Wrapper)) {
                                objCall = ((Wrapper) objCall).unwrap();
                                if (objCall instanceof String) {
                                }
                            }
                        }
                        return objCall;
                    }
                    continue;
                }
                i++;
            } else {
                if (cls != null) {
                    name = cls.getName();
                }
                throw ScriptRuntime.typeError1("msg.default.value", name);
            }
        }
    }

    @Override // org.mozilla.javascript.Scriptable
    public boolean hasInstance(Scriptable scriptable) {
        return ScriptRuntime.jsDelegatesTo(scriptable, this);
    }

    protected Object equivalentValues(Object obj) {
        return this == obj ? Boolean.TRUE : Scriptable.NOT_FOUND;
    }

    public static <T extends Scriptable> void defineClass(Scriptable scriptable, Class<T> cls) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        defineClass(scriptable, cls, false, false);
    }

    public static <T extends Scriptable> void defineClass(Scriptable scriptable, Class<T> cls, boolean z) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        defineClass(scriptable, cls, z, false);
    }

    public static <T extends Scriptable> String defineClass(Scriptable scriptable, Class<T> cls, boolean z, boolean z2) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        BaseFunction baseFunctionBuildClassCtor = buildClassCtor(scriptable, cls, z, z2);
        if (baseFunctionBuildClassCtor == null) {
            return null;
        }
        String className = baseFunctionBuildClassCtor.getClassPrototype().getClassName();
        defineProperty(scriptable, className, baseFunctionBuildClassCtor, 2);
        return className;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x019c  */
    /* JADX WARN: Code duplicated, block: B:106:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:112:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:113:0x01be  */
    /* JADX WARN: Code duplicated, block: B:115:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:116:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:118:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:119:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:122:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:128:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:130:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:131:0x0201  */
    /* JADX WARN: Code duplicated, block: B:133:0x0207  */
    /* JADX WARN: Code duplicated, block: B:134:0x0209 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x020c  */
    /* JADX WARN: Code duplicated, block: B:142:0x0219  */
    /* JADX WARN: Code duplicated, block: B:144:0x021d  */
    /* JADX WARN: Code duplicated, block: B:145:0x0220  */
    /* JADX WARN: Code duplicated, block: B:148:0x022d  */
    /* JADX WARN: Code duplicated, block: B:168:0x0271  */
    /* JADX WARN: Code duplicated, block: B:170:0x0277  */
    /* JADX WARN: Code duplicated, block: B:172:0x027f  */
    /* JADX WARN: Code duplicated, block: B:173:0x0282  */
    /* JADX WARN: Code duplicated, block: B:200:0x02b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x02a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00e6  */
    static <T extends Scriptable> BaseFunction buildClassCtor(Scriptable scriptable, Class<T> cls, boolean z, boolean z2) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Constructor<?> constructor;
        Class<T> cls2;
        Scriptable objectPrototype;
        Member member;
        Annotation annotation;
        Member member2;
        String str;
        int i;
        HashSet hashSet;
        String propertyName;
        int i2;
        Method methodFindSetterMethod;
        int i3;
        Constructor<?> constructor2;
        Method methodFindSingleMethod;
        String strDefineClass;
        BaseFunction baseFunction;
        Object prototypeProperty;
        Method[] methodList = FunctionObject.getMethodList(cls);
        int i4 = 0;
        while (true) {
            int i5 = 3;
            int i6 = 2;
            int i7 = 1;
            if (i4 < methodList.length) {
                Method method = methodList[i4];
                if (method.getName().equals("init")) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if (parameterTypes.length == 3 && parameterTypes[0] == ScriptRuntime.ContextClass && parameterTypes[1] == ScriptRuntime.ScriptableClass && parameterTypes[2] == Boolean.TYPE && Modifier.isStatic(method.getModifiers())) {
                        method.invoke(null, Context.getContext(), scriptable, z ? Boolean.TRUE : Boolean.FALSE);
                        return null;
                    }
                    if (parameterTypes.length == 1 && parameterTypes[0] == ScriptRuntime.ScriptableClass && Modifier.isStatic(method.getModifiers())) {
                        method.invoke(null, scriptable);
                        return null;
                    }
                }
                i4++;
            } else {
                Constructor<?>[] constructors = cls.getConstructors();
                int i8 = 0;
                while (true) {
                    if (i8 >= constructors.length) {
                        constructor = null;
                        break;
                    }
                    if (constructors[i8].getParameterTypes().length == 0) {
                        constructor = constructors[i8];
                        break;
                    }
                    i8++;
                }
                if (constructor == null) {
                    throw Context.reportRuntimeError1("msg.zero.arg.ctor", cls.getName());
                }
                Scriptable scriptable2 = (Scriptable) constructor.newInstance(ScriptRuntime.emptyArgs);
                String className = scriptable2.getClassName();
                Object property = getProperty(getTopLevelScope(scriptable), className);
                if (!(property instanceof BaseFunction) || (prototypeProperty = (baseFunction = (BaseFunction) property).getPrototypeProperty()) == null) {
                    cls2 = cls;
                } else {
                    cls2 = cls;
                    if (cls2.equals(prototypeProperty.getClass())) {
                        return baseFunction;
                    }
                }
                if (z2) {
                    Class<? super T> superclass = cls2.getSuperclass();
                    if (!ScriptRuntime.ScriptableClass.isAssignableFrom(superclass) || Modifier.isAbstract(superclass.getModifiers()) || (strDefineClass = defineClass(scriptable, extendsScriptable(superclass), z, z2)) == null) {
                        objectPrototype = null;
                    } else {
                        objectPrototype = getClassPrototype(scriptable, strDefineClass);
                    }
                } else {
                    objectPrototype = null;
                }
                if (objectPrototype == null) {
                    objectPrototype = getObjectPrototype(scriptable);
                }
                scriptable2.setPrototype(objectPrototype);
                Member memberFindAnnotatedMember = findAnnotatedMember(methodList, JSConstructor.class);
                Member memberFindAnnotatedMember2 = memberFindAnnotatedMember;
                if (memberFindAnnotatedMember == null) {
                    memberFindAnnotatedMember2 = findAnnotatedMember(constructors, JSConstructor.class);
                }
                Member member3 = memberFindAnnotatedMember2;
                if (memberFindAnnotatedMember2 == null) {
                    methodFindSingleMethod = FunctionObject.findSingleMethod(methodList, "jsConstructor");
                }
                if (member3 == null) {
                    if (constructors.length == 1) {
                        constructor2 = constructors[0];
                    } else if (constructors.length == 2) {
                        if (constructors[0].getParameterTypes().length == 0) {
                            member3 = methodFindSingleMethod;
                            member3 = member3;
                            member3 = constructors[1];
                        } else if (constructors[1].getParameterTypes().length == 0) {
                            member3 = methodFindSingleMethod;
                            member3 = member3;
                            member3 = member3;
                            member3 = constructors[0];
                        }
                    }
                    if (member3 == null) {
                        member3 = methodFindSingleMethod;
                        member3 = constructor2;
                        throw Context.reportRuntimeError1("msg.ctor.multiple.parms", cls2.getName());
                    }
                }
                member3 = methodFindSingleMethod;
                member3 = constructor2;
                member3 = methodFindSingleMethod;
                FunctionObject functionObject = new FunctionObject(className, member3, scriptable);
                if (functionObject.isVarArgsMethod()) {
                    throw Context.reportRuntimeError1("msg.varargs.ctor", member3.getName());
                }
                functionObject.initAsConstructor(scriptable, scriptable2);
                HashSet hashSet2 = new HashSet();
                HashSet hashSet3 = new HashSet();
                int length = methodList.length;
                int i9 = 0;
                Method method2 = null;
                while (i9 < length) {
                    int i10 = i7;
                    Method method3 = methodList[i9];
                    if (method3 == member) {
                        member = member3;
                        member2 = member;
                        i2 = i6;
                        hashSet2 = hashSet2;
                    } else {
                        String name = method3.getName();
                        int i11 = i6;
                        if (name.equals("finishInit")) {
                            Class<?>[] parameterTypes2 = method3.getParameterTypes();
                            if (parameterTypes2.length == i5 && parameterTypes2[0] == ScriptRuntime.ScriptableClass && parameterTypes2[i10] == FunctionObject.class && parameterTypes2[i11] == ScriptRuntime.ScriptableClass && Modifier.isStatic(method3.getModifiers())) {
                                member = member3;
                                member2 = member;
                                method2 = method3;
                            } else {
                                member = member3;
                                member = member3;
                                member = member3;
                                member = member3;
                                member = member3;
                                member = member3;
                                if (name.indexOf(36) == -1 || name.equals("jsConstructor")) {
                                    member2 = member;
                                } else {
                                    if (method3.isAnnotationPresent(JSFunction.class)) {
                                        annotation = method3.getAnnotation(JSFunction.class);
                                    } else if (method3.isAnnotationPresent(JSStaticFunction.class)) {
                                        annotation = method3.getAnnotation(JSStaticFunction.class);
                                    } else if (method3.isAnnotationPresent(JSGetter.class)) {
                                        annotation = method3.getAnnotation(JSGetter.class);
                                    } else if (method3.isAnnotationPresent(JSSetter.class)) {
                                        member2 = member;
                                    } else {
                                        annotation = null;
                                    }
                                    member2 = member;
                                    if (annotation == null) {
                                        str = "jsFunction_";
                                        if (!name.startsWith("jsFunction_")) {
                                            if (name.startsWith("jsStaticFunction_")) {
                                                str = "jsStaticFunction_";
                                            } else if (name.startsWith("jsGet_")) {
                                                member2 = member2;
                                                str = "jsGet_";
                                            } else if (annotation != null) {
                                                str = null;
                                            }
                                        }
                                    } else {
                                        str = null;
                                    }
                                    if (!(annotation instanceof JSStaticFunction) || str == "jsStaticFunction_") {
                                        i = i10;
                                    } else {
                                        i = 0;
                                    }
                                    if (i != 0) {
                                        hashSet = hashSet2;
                                    } else {
                                        hashSet = hashSet3;
                                    }
                                    int i12 = i;
                                    propertyName = getPropertyName(name, str, annotation);
                                    if (!hashSet.contains(propertyName)) {
                                        throw Context.reportRuntimeError2("duplicate.defineClass.name", name, propertyName);
                                    }
                                    hashSet.add(propertyName);
                                    if (!(annotation instanceof JSGetter) || str == "jsGet_") {
                                        i2 = i11;
                                        if (!(scriptable2 instanceof ScriptableObject)) {
                                            throw Context.reportRuntimeError2("msg.extend.scriptable", scriptable2.getClass().toString(), propertyName);
                                        }
                                        methodFindSetterMethod = findSetterMethod(methodList, propertyName, "jsSet_");
                                        if (methodFindSetterMethod != null) {
                                            i3 = 0;
                                        } else {
                                            i3 = i10;
                                        }
                                        ((ScriptableObject) scriptable2).defineProperty(propertyName, null, method3, methodFindSetterMethod, i3 | 6);
                                    } else {
                                        if (i12 != 0 && !Modifier.isStatic(method3.getModifiers())) {
                                            throw Context.reportRuntimeError("jsStaticFunction must be used with static method.");
                                        }
                                        FunctionObject functionObject2 = new FunctionObject(propertyName, method3, scriptable2);
                                        if (functionObject2.isVarArgsConstructor()) {
                                            throw Context.reportRuntimeError1("msg.varargs.fun", member2.getName());
                                        }
                                        i2 = i11;
                                        defineProperty(i12 != 0 ? functionObject : scriptable2, propertyName, functionObject2, i2);
                                        if (z) {
                                            functionObject2.sealObject();
                                        }
                                    }
                                }
                            }
                            hashSet2 = hashSet2;
                            i2 = i11;
                        } else {
                            member = member3;
                            member = member3;
                            member = member3;
                            member = member3;
                            member = member3;
                            member = member3;
                            if (name.indexOf(36) == -1) {
                                member2 = member;
                                hashSet2 = hashSet2;
                                i2 = i11;
                            } else {
                                if (method3.isAnnotationPresent(JSFunction.class)) {
                                    annotation = method3.getAnnotation(JSFunction.class);
                                } else if (method3.isAnnotationPresent(JSStaticFunction.class)) {
                                    annotation = method3.getAnnotation(JSStaticFunction.class);
                                } else if (method3.isAnnotationPresent(JSGetter.class)) {
                                    annotation = method3.getAnnotation(JSGetter.class);
                                } else {
                                    if (method3.isAnnotationPresent(JSSetter.class)) {
                                        member2 = member;
                                    } else {
                                        annotation = null;
                                    }
                                    hashSet2 = hashSet2;
                                    i2 = i11;
                                }
                                member2 = member;
                                if (annotation == null) {
                                    str = "jsFunction_";
                                    if (!name.startsWith("jsFunction_")) {
                                        if (name.startsWith("jsStaticFunction_")) {
                                            str = "jsStaticFunction_";
                                        } else if (name.startsWith("jsGet_")) {
                                            member2 = member2;
                                            str = "jsGet_";
                                        } else if (annotation != null) {
                                            hashSet2 = hashSet2;
                                            i2 = i11;
                                        } else {
                                            str = null;
                                        }
                                    }
                                } else {
                                    str = null;
                                }
                                if (annotation instanceof JSStaticFunction) {
                                    i = i10;
                                } else {
                                    i = i10;
                                }
                                if (i != 0) {
                                    hashSet = hashSet2;
                                } else {
                                    hashSet = hashSet3;
                                }
                                int i13 = i;
                                propertyName = getPropertyName(name, str, annotation);
                                if (!hashSet.contains(propertyName)) {
                                    throw Context.reportRuntimeError2("duplicate.defineClass.name", name, propertyName);
                                }
                                hashSet.add(propertyName);
                                if (!(annotation instanceof JSGetter)) {
                                    i2 = i11;
                                    if (!(scriptable2 instanceof ScriptableObject)) {
                                        throw Context.reportRuntimeError2("msg.extend.scriptable", scriptable2.getClass().toString(), propertyName);
                                    }
                                    methodFindSetterMethod = findSetterMethod(methodList, propertyName, "jsSet_");
                                    if (methodFindSetterMethod != null) {
                                        i3 = 0;
                                    } else {
                                        i3 = i10;
                                    }
                                    ((ScriptableObject) scriptable2).defineProperty(propertyName, null, method3, methodFindSetterMethod, i3 | 6);
                                } else {
                                    i2 = i11;
                                    if (!(scriptable2 instanceof ScriptableObject)) {
                                        throw Context.reportRuntimeError2("msg.extend.scriptable", scriptable2.getClass().toString(), propertyName);
                                    }
                                    methodFindSetterMethod = findSetterMethod(methodList, propertyName, "jsSet_");
                                    if (methodFindSetterMethod != null) {
                                        i3 = 0;
                                    } else {
                                        i3 = i10;
                                    }
                                    ((ScriptableObject) scriptable2).defineProperty(propertyName, null, method3, methodFindSetterMethod, i3 | 6);
                                }
                            }
                        }
                    }
                    i9++;
                    member = member2;
                    hashSet2 = hashSet2;
                    i6 = i2;
                    i7 = i10;
                    i5 = 3;
                }
                if (method2 != null) {
                    member = member3;
                    method2.invoke(null, scriptable, functionObject, scriptable2);
                }
                if (z) {
                    functionObject.sealObject();
                    if (scriptable2 instanceof ScriptableObject) {
                        ((ScriptableObject) scriptable2).sealObject();
                    }
                }
                return functionObject;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Member findAnnotatedMember(AccessibleObject[] accessibleObjectArr, Class<? extends Annotation> cls) {
        for (Method method : accessibleObjectArr) {
            if (method.isAnnotationPresent(cls)) {
                return method;
            }
        }
        return null;
    }

    private static Method findSetterMethod(Method[] methodArr, String str, String str2) {
        String str3 = "set" + Character.toUpperCase(str.charAt(0)) + str.substring(1);
        for (Method method : methodArr) {
            JSSetter jSSetter = (JSSetter) method.getAnnotation(JSSetter.class);
            if (jSSetter != null && (str.equals(jSSetter.value()) || ("".equals(jSSetter.value()) && str3.equals(method.getName())))) {
                return method;
            }
        }
        String str4 = str2 + str;
        for (Method method2 : methodArr) {
            if (str4.equals(method2.getName())) {
                return method2;
            }
        }
        return null;
    }

    private static String getPropertyName(String str, String str2, Annotation annotation) {
        String strValue;
        if (str2 != null) {
            return str.substring(str2.length());
        }
        if (annotation instanceof JSGetter) {
            strValue = ((JSGetter) annotation).value();
            if ((strValue == null || strValue.length() == 0) && str.length() > 3 && str.startsWith("get")) {
                strValue = str.substring(3);
                if (Character.isUpperCase(strValue.charAt(0))) {
                    if (strValue.length() == 1) {
                        strValue = strValue.toLowerCase();
                    } else if (!Character.isUpperCase(strValue.charAt(1))) {
                        strValue = Character.toLowerCase(strValue.charAt(0)) + strValue.substring(1);
                    }
                }
            }
        } else if (annotation instanceof JSFunction) {
            strValue = ((JSFunction) annotation).value();
        } else {
            strValue = annotation instanceof JSStaticFunction ? ((JSStaticFunction) annotation).value() : null;
        }
        return (strValue == null || strValue.length() == 0) ? str : strValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T extends Scriptable> Class<T> extendsScriptable(Class<?> cls) {
        if (ScriptRuntime.ScriptableClass.isAssignableFrom(cls)) {
            return cls;
        }
        return null;
    }

    public void defineProperty(String str, Object obj, int i) {
        checkNotSealed(str, 0);
        put(str, this, obj);
        setAttributes(str, i);
    }

    public static void defineProperty(Scriptable scriptable, String str, Object obj, int i) {
        if (!(scriptable instanceof ScriptableObject)) {
            scriptable.put(str, scriptable, obj);
        } else {
            ((ScriptableObject) scriptable).defineProperty(str, obj, i);
        }
    }

    public static void defineConstProperty(Scriptable scriptable, String str) {
        if (scriptable instanceof ConstProperties) {
            ((ConstProperties) scriptable).defineConst(str, scriptable);
        } else {
            defineProperty(scriptable, str, Undefined.instance, 13);
        }
    }

    public void defineProperty(String str, Class<?> cls, int i) {
        int length = str.length();
        if (length == 0) {
            throw new IllegalArgumentException();
        }
        char[] cArr = new char[length + 3];
        str.getChars(0, length, cArr, 3);
        cArr[3] = Character.toUpperCase(cArr[3]);
        cArr[0] = 'g';
        cArr[1] = 'e';
        cArr[2] = 't';
        String str2 = new String(cArr);
        cArr[0] = 's';
        String str3 = new String(cArr);
        Method[] methodList = FunctionObject.getMethodList(cls);
        Method methodFindSingleMethod = FunctionObject.findSingleMethod(methodList, str2);
        Method methodFindSingleMethod2 = FunctionObject.findSingleMethod(methodList, str3);
        if (methodFindSingleMethod2 == null) {
            i |= 1;
        }
        int i2 = i;
        if (methodFindSingleMethod2 == null) {
            methodFindSingleMethod2 = null;
        }
        defineProperty(str, null, methodFindSingleMethod, methodFindSingleMethod2, i2);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    public void defineProperty(String str, Object obj, Method method, Method method2, int i) {
        MemberBox memberBox;
        boolean z;
        String str2;
        boolean z2;
        String str3;
        Class<?> cls;
        MemberBox memberBox2 = null;
        str = null;
        String str4 = null;
        if (method != null) {
            memberBox = new MemberBox(method);
            if (!Modifier.isStatic(method.getModifiers())) {
                boolean z3 = obj != null;
                memberBox.delegateTo = obj;
                z2 = z3;
            } else {
                memberBox.delegateTo = Void.TYPE;
                z2 = true;
            }
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (parameterTypes.length == 0) {
                if (z2) {
                    str3 = "msg.obj.getter.parms";
                } else {
                    str3 = null;
                }
            } else if (parameterTypes.length == 1 && (((cls = parameterTypes[0]) == ScriptRuntime.ScriptableClass || cls == ScriptRuntime.ScriptableObjectClass) && z2)) {
                str3 = null;
            } else {
                str3 = "msg.bad.getter.parms";
            }
            if (str3 != null) {
                throw Context.reportRuntimeError1(str3, method.toString());
            }
        } else {
            memberBox = null;
        }
        if (method2 != null) {
            if (method2.getReturnType() != Void.TYPE) {
                throw Context.reportRuntimeError1("msg.setter.return", method2.toString());
            }
            MemberBox memberBox3 = new MemberBox(method2);
            if (!Modifier.isStatic(method2.getModifiers())) {
                boolean z4 = obj != null;
                memberBox3.delegateTo = obj;
                z = z4;
            } else {
                memberBox3.delegateTo = Void.TYPE;
                z = true;
            }
            Class<?>[] parameterTypes2 = method2.getParameterTypes();
            if (parameterTypes2.length == 1) {
                if (z) {
                    str4 = "msg.setter2.expected";
                }
            } else if (parameterTypes2.length == 2) {
                Class<?> cls2 = parameterTypes2[0];
                if (cls2 != ScriptRuntime.ScriptableClass && cls2 != ScriptRuntime.ScriptableObjectClass) {
                    str2 = "msg.setter2.parms";
                } else if (!z) {
                    str2 = "msg.setter1.parms";
                }
                str4 = str2;
            } else {
                str4 = "msg.setter.parms";
            }
            if (str4 != null) {
                throw Context.reportRuntimeError1(str4, method2.toString());
            }
            memberBox2 = memberBox3;
        }
        GetterSlot getterSlot = (GetterSlot) getSlot(str, 0, 4);
        getterSlot.setAttributes(i);
        getterSlot.getter = memberBox;
        getterSlot.setter = memberBox2;
    }

    public void defineOwnProperties(Context context, ScriptableObject scriptableObject) {
        Object[] ids = scriptableObject.getIds();
        for (Object obj : ids) {
            checkPropertyDefinition(ensureScriptableObject(scriptableObject.get(obj)));
        }
        for (Object obj2 : ids) {
            defineOwnProperty(context, obj2, (ScriptableObject) scriptableObject.get(obj2));
        }
    }

    public void defineOwnProperty(Context context, Object obj, ScriptableObject scriptableObject) {
        checkPropertyDefinition(scriptableObject);
        defineOwnProperty(context, obj, scriptableObject, true);
    }

    protected void defineOwnProperty(Context context, Object obj, ScriptableObject scriptableObject, boolean z) {
        int iApplyDescriptorToAttributeBitset;
        Slot slot = getSlot(context, obj, 1);
        boolean z2 = slot == null;
        if (z) {
            checkPropertyChange(ScriptRuntime.toString(obj), slot == null ? null : slot.getPropertyDescriptor(context, this), scriptableObject);
        }
        boolean zIsAccessorDescriptor = isAccessorDescriptor(scriptableObject);
        if (slot == null) {
            slot = getSlot(context, obj, zIsAccessorDescriptor ? 4 : 2);
            iApplyDescriptorToAttributeBitset = applyDescriptorToAttributeBitset(7, scriptableObject);
        } else {
            iApplyDescriptorToAttributeBitset = applyDescriptorToAttributeBitset(slot.getAttributes(), scriptableObject);
        }
        Slot slotUnwrapSlot = unwrapSlot(slot);
        if (zIsAccessorDescriptor) {
            if (!(slotUnwrapSlot instanceof GetterSlot)) {
                slotUnwrapSlot = getSlot(context, obj, 4);
            }
            GetterSlot getterSlot = (GetterSlot) slotUnwrapSlot;
            Object property = getProperty(scriptableObject, "get");
            if (property != NOT_FOUND) {
                getterSlot.getter = property;
            }
            Object property2 = getProperty(scriptableObject, "set");
            if (property2 != NOT_FOUND) {
                getterSlot.setter = property2;
            }
            getterSlot.value = Undefined.instance;
            getterSlot.setAttributes(iApplyDescriptorToAttributeBitset);
            return;
        }
        if ((slotUnwrapSlot instanceof GetterSlot) && isDataDescriptor(scriptableObject)) {
            slotUnwrapSlot = getSlot(context, obj, 5);
        }
        Object property3 = getProperty(scriptableObject, MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
        if (property3 != NOT_FOUND) {
            slotUnwrapSlot.value = property3;
        } else if (z2) {
            slotUnwrapSlot.value = Undefined.instance;
        }
        slotUnwrapSlot.setAttributes(iApplyDescriptorToAttributeBitset);
    }

    protected void checkPropertyDefinition(ScriptableObject scriptableObject) {
        Object property = getProperty(scriptableObject, "get");
        if (property != NOT_FOUND && property != Undefined.instance && !(property instanceof Callable)) {
            throw ScriptRuntime.notFunctionError(property);
        }
        Object property2 = getProperty(scriptableObject, "set");
        if (property2 != NOT_FOUND && property2 != Undefined.instance && !(property2 instanceof Callable)) {
            throw ScriptRuntime.notFunctionError(property2);
        }
        if (isDataDescriptor(scriptableObject) && isAccessorDescriptor(scriptableObject)) {
            throw ScriptRuntime.typeError0("msg.both.data.and.accessor.desc");
        }
    }

    protected void checkPropertyChange(String str, ScriptableObject scriptableObject, ScriptableObject scriptableObject2) {
        if (scriptableObject == null) {
            if (!isExtensible()) {
                throw ScriptRuntime.typeError0("msg.not.extensible");
            }
            return;
        }
        if (isFalse(scriptableObject.get("configurable", scriptableObject))) {
            if (isTrue(getProperty(scriptableObject2, "configurable"))) {
                throw ScriptRuntime.typeError1("msg.change.configurable.false.to.true", str);
            }
            if (isTrue(scriptableObject.get("enumerable", scriptableObject)) != isTrue(getProperty(scriptableObject2, "enumerable"))) {
                throw ScriptRuntime.typeError1("msg.change.enumerable.with.configurable.false", str);
            }
            boolean zIsDataDescriptor = isDataDescriptor(scriptableObject2);
            boolean zIsAccessorDescriptor = isAccessorDescriptor(scriptableObject2);
            if (zIsDataDescriptor || zIsAccessorDescriptor) {
                if (zIsDataDescriptor && isDataDescriptor(scriptableObject)) {
                    if (isFalse(scriptableObject.get("writable", scriptableObject))) {
                        if (isTrue(getProperty(scriptableObject2, "writable"))) {
                            throw ScriptRuntime.typeError1("msg.change.writable.false.to.true.with.configurable.false", str);
                        }
                        if (!sameValue(getProperty(scriptableObject2, MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), scriptableObject.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, scriptableObject))) {
                            throw ScriptRuntime.typeError1("msg.change.value.with.writable.false", str);
                        }
                        return;
                    }
                    return;
                }
                if (zIsAccessorDescriptor && isAccessorDescriptor(scriptableObject)) {
                    if (!sameValue(getProperty(scriptableObject2, "set"), scriptableObject.get("set", scriptableObject))) {
                        throw ScriptRuntime.typeError1("msg.change.setter.with.configurable.false", str);
                    }
                    if (!sameValue(getProperty(scriptableObject2, "get"), scriptableObject.get("get", scriptableObject))) {
                        throw ScriptRuntime.typeError1("msg.change.getter.with.configurable.false", str);
                    }
                    return;
                }
                if (isDataDescriptor(scriptableObject)) {
                    throw ScriptRuntime.typeError1("msg.change.property.data.to.accessor.with.configurable.false", str);
                }
                throw ScriptRuntime.typeError1("msg.change.property.accessor.to.data.with.configurable.false", str);
            }
        }
    }

    protected static boolean isTrue(Object obj) {
        return obj != NOT_FOUND && ScriptRuntime.toBoolean(obj);
    }

    protected static boolean isFalse(Object obj) {
        return !isTrue(obj);
    }

    protected boolean sameValue(Object obj, Object obj2) {
        if (obj == NOT_FOUND) {
            return true;
        }
        if (obj2 == NOT_FOUND) {
            obj2 = Undefined.instance;
        }
        if ((obj2 instanceof Number) && (obj instanceof Number)) {
            double dDoubleValue = ((Number) obj2).doubleValue();
            double dDoubleValue2 = ((Number) obj).doubleValue();
            if (Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2)) {
                return true;
            }
            if (dDoubleValue == 0.0d && Double.doubleToLongBits(dDoubleValue) != Double.doubleToLongBits(dDoubleValue2)) {
                return false;
            }
        }
        return ScriptRuntime.shallowEq(obj2, obj);
    }

    protected int applyDescriptorToAttributeBitset(int i, ScriptableObject scriptableObject) {
        Object property = getProperty(scriptableObject, "enumerable");
        if (property != NOT_FOUND) {
            i = ScriptRuntime.toBoolean(property) ? i & (-3) : i | 2;
        }
        Object property2 = getProperty(scriptableObject, "writable");
        if (property2 != NOT_FOUND) {
            i = ScriptRuntime.toBoolean(property2) ? i & (-2) : i | 1;
        }
        Object property3 = getProperty(scriptableObject, "configurable");
        if (property3 != NOT_FOUND) {
            return ScriptRuntime.toBoolean(property3) ? i & (-5) : i | 4;
        }
        return i;
    }

    protected boolean isDataDescriptor(ScriptableObject scriptableObject) {
        return hasProperty(scriptableObject, MimeTypesReaderMetKeys.MATCH_VALUE_ATTR) || hasProperty(scriptableObject, "writable");
    }

    protected boolean isAccessorDescriptor(ScriptableObject scriptableObject) {
        return hasProperty(scriptableObject, "get") || hasProperty(scriptableObject, "set");
    }

    protected boolean isGenericDescriptor(ScriptableObject scriptableObject) {
        return (isDataDescriptor(scriptableObject) || isAccessorDescriptor(scriptableObject)) ? false : true;
    }

    protected static Scriptable ensureScriptable(Object obj) {
        if (!(obj instanceof Scriptable)) {
            throw ScriptRuntime.typeError1("msg.arg.not.object", ScriptRuntime.typeof(obj));
        }
        return (Scriptable) obj;
    }

    protected static ScriptableObject ensureScriptableObject(Object obj) {
        if (!(obj instanceof ScriptableObject)) {
            throw ScriptRuntime.typeError1("msg.arg.not.object", ScriptRuntime.typeof(obj));
        }
        return (ScriptableObject) obj;
    }

    public void defineFunctionProperties(String[] strArr, Class<?> cls, int i) {
        Method[] methodList = FunctionObject.getMethodList(cls);
        for (String str : strArr) {
            Method methodFindSingleMethod = FunctionObject.findSingleMethod(methodList, str);
            if (methodFindSingleMethod == null) {
                throw Context.reportRuntimeError2("msg.method.not.found", str, cls.getName());
            }
            defineProperty(str, new FunctionObject(str, methodFindSingleMethod, this), i);
        }
    }

    public static Scriptable getObjectPrototype(Scriptable scriptable) {
        return TopLevel.getBuiltinPrototype(getTopLevelScope(scriptable), TopLevel.Builtins.Object);
    }

    public static Scriptable getFunctionPrototype(Scriptable scriptable) {
        return TopLevel.getBuiltinPrototype(getTopLevelScope(scriptable), TopLevel.Builtins.Function);
    }

    public static Scriptable getArrayPrototype(Scriptable scriptable) {
        return TopLevel.getBuiltinPrototype(getTopLevelScope(scriptable), TopLevel.Builtins.Array);
    }

    public static Scriptable getClassPrototype(Scriptable scriptable, String str) {
        Object prototypeProperty;
        Object property = getProperty(getTopLevelScope(scriptable), str);
        if (property instanceof BaseFunction) {
            prototypeProperty = ((BaseFunction) property).getPrototypeProperty();
        } else {
            if (property instanceof Scriptable) {
                Scriptable scriptable2 = (Scriptable) property;
                prototypeProperty = scriptable2.get("prototype", scriptable2);
            }
            return null;
        }
        if (prototypeProperty instanceof Scriptable) {
            return (Scriptable) prototypeProperty;
        }
        return null;
    }

    public static Scriptable getTopLevelScope(Scriptable scriptable) {
        while (true) {
            Scriptable parentScope = scriptable.getParentScope();
            if (parentScope == null) {
                return scriptable;
            }
            scriptable = parentScope;
        }
    }

    public boolean isExtensible() {
        return this.isExtensible;
    }

    public void preventExtensions() {
        this.isExtensible = false;
    }

    public synchronized void sealObject() {
        if (this.count >= 0) {
            for (Slot slot = this.firstAdded; slot != null; slot = slot.orderedNext) {
                Object obj = slot.value;
                if (obj instanceof LazilyLoadedCtor) {
                    LazilyLoadedCtor lazilyLoadedCtor = (LazilyLoadedCtor) obj;
                    try {
                        lazilyLoadedCtor.init();
                        slot.value = lazilyLoadedCtor.getValue();
                    } catch (Throwable th) {
                        slot.value = lazilyLoadedCtor.getValue();
                        throw th;
                    }
                }
            }
            this.count = ~this.count;
        }
    }

    public final boolean isSealed() {
        return this.count < 0;
    }

    private void checkNotSealed(String str, int i) {
        if (isSealed()) {
            if (str == null) {
                str = Integer.toString(i);
            }
            throw Context.reportRuntimeError1("msg.modify.sealed", str);
        }
    }

    public static Object getProperty(Scriptable scriptable, String str) {
        Object obj;
        Scriptable prototype = scriptable;
        do {
            obj = prototype.get(str, scriptable);
            if (obj != Scriptable.NOT_FOUND) {
                break;
            }
            prototype = prototype.getPrototype();
        } while (prototype != null);
        return obj;
    }

    public static <T> T getTypedProperty(Scriptable scriptable, int i, Class<T> cls) {
        Object property = getProperty(scriptable, i);
        if (property == Scriptable.NOT_FOUND) {
            property = null;
        }
        return cls.cast(Context.jsToJava(property, cls));
    }

    public static Object getProperty(Scriptable scriptable, int i) {
        Object obj;
        Scriptable prototype = scriptable;
        do {
            obj = prototype.get(i, scriptable);
            if (obj != Scriptable.NOT_FOUND) {
                break;
            }
            prototype = prototype.getPrototype();
        } while (prototype != null);
        return obj;
    }

    public static <T> T getTypedProperty(Scriptable scriptable, String str, Class<T> cls) {
        Object property = getProperty(scriptable, str);
        if (property == Scriptable.NOT_FOUND) {
            property = null;
        }
        return cls.cast(Context.jsToJava(property, cls));
    }

    public static boolean hasProperty(Scriptable scriptable, String str) {
        return getBase(scriptable, str) != null;
    }

    public static void redefineProperty(Scriptable scriptable, String str, boolean z) {
        Scriptable base = getBase(scriptable, str);
        if (base == null) {
            return;
        }
        if ((base instanceof ConstProperties) && ((ConstProperties) base).isConst(str)) {
            throw Context.reportRuntimeError1("msg.const.redecl", str);
        }
        if (z) {
            throw Context.reportRuntimeError1("msg.var.redecl", str);
        }
    }

    public static boolean hasProperty(Scriptable scriptable, int i) {
        return getBase(scriptable, i) != null;
    }

    public static void putProperty(Scriptable scriptable, String str, Object obj) {
        Scriptable base = getBase(scriptable, str);
        if (base == null) {
            base = scriptable;
        }
        base.put(str, scriptable, obj);
    }

    public static void putConstProperty(Scriptable scriptable, String str, Object obj) {
        Scriptable base = getBase(scriptable, str);
        if (base == null) {
            base = scriptable;
        }
        if (base instanceof ConstProperties) {
            ((ConstProperties) base).putConst(str, scriptable, obj);
        }
    }

    public static void putProperty(Scriptable scriptable, int i, Object obj) {
        Scriptable base = getBase(scriptable, i);
        if (base == null) {
            base = scriptable;
        }
        base.put(i, scriptable, obj);
    }

    public static boolean deleteProperty(Scriptable scriptable, String str) {
        Scriptable base = getBase(scriptable, str);
        if (base == null) {
            return true;
        }
        base.delete(str);
        return !base.has(str, scriptable);
    }

    public static boolean deleteProperty(Scriptable scriptable, int i) {
        Scriptable base = getBase(scriptable, i);
        if (base == null) {
            return true;
        }
        base.delete(i);
        return !base.has(i, scriptable);
    }

    public static Object[] getPropertyIds(Scriptable scriptable) {
        if (scriptable == null) {
            return ScriptRuntime.emptyArgs;
        }
        Object[] ids = scriptable.getIds();
        ObjToIntMap objToIntMap = null;
        while (true) {
            scriptable = scriptable.getPrototype();
            if (scriptable == null) {
                break;
            }
            Object[] ids2 = scriptable.getIds();
            if (ids2.length != 0) {
                if (objToIntMap == null) {
                    if (ids.length == 0) {
                        ids = ids2;
                    } else {
                        objToIntMap = new ObjToIntMap(ids.length + ids2.length);
                        for (int i = 0; i != ids.length; i++) {
                            objToIntMap.intern(ids[i]);
                        }
                        ids = null;
                    }
                }
                for (int i2 = 0; i2 != ids2.length; i2++) {
                    objToIntMap.intern(ids2[i2]);
                }
            }
        }
        return objToIntMap != null ? objToIntMap.getKeys() : ids;
    }

    public static Object callMethod(Scriptable scriptable, String str, Object[] objArr) {
        return callMethod(null, scriptable, str, objArr);
    }

    public static Object callMethod(Context context, Scriptable scriptable, String str, Object[] objArr) {
        Object property = getProperty(scriptable, str);
        if (!(property instanceof Function)) {
            throw ScriptRuntime.notFunctionError(scriptable, str);
        }
        Function function = (Function) property;
        Scriptable topLevelScope = getTopLevelScope(scriptable);
        if (context != null) {
            return function.call(context, topLevelScope, scriptable, objArr);
        }
        return Context.call(null, function, topLevelScope, scriptable, objArr);
    }

    private static Scriptable getBase(Scriptable scriptable, String str) {
        while (!scriptable.has(str, scriptable)) {
            scriptable = scriptable.getPrototype();
            if (scriptable == null) {
                return scriptable;
            }
        }
        return scriptable;
    }

    private static Scriptable getBase(Scriptable scriptable, int i) {
        while (!scriptable.has(i, scriptable)) {
            scriptable = scriptable.getPrototype();
            if (scriptable == null) {
                return scriptable;
            }
        }
        return scriptable;
    }

    public final Object getAssociatedValue(Object obj) {
        Map<Object, Object> map = this.associatedValues;
        if (map == null) {
            return null;
        }
        return map.get(obj);
    }

    public static Object getTopScopeValue(Scriptable scriptable, Object obj) {
        Object associatedValue;
        Scriptable topLevelScope = getTopLevelScope(scriptable);
        do {
            if ((topLevelScope instanceof ScriptableObject) && (associatedValue = ((ScriptableObject) topLevelScope).getAssociatedValue(obj)) != null) {
                return associatedValue;
            }
            topLevelScope = topLevelScope.getPrototype();
        } while (topLevelScope != null);
        return null;
    }

    public final synchronized Object associateValue(Object obj, Object obj2) {
        Map map;
        try {
            if (obj2 == null) {
                throw new IllegalArgumentException();
            }
            map = this.associatedValues;
            if (map == null) {
                map = new HashMap();
                this.associatedValues = map;
            }
        } catch (Throwable th) {
            throw th;
        }
        return Kit.initHash(map, obj, obj2);
    }

    private boolean putImpl(String str, int i, Scriptable scriptable, Object obj) {
        Slot slot;
        if (this != scriptable) {
            slot = getSlot(str, i, 1);
            if (slot == null) {
                return false;
            }
        } else if (!this.isExtensible) {
            slot = getSlot(str, i, 1);
            if (slot == null) {
                return true;
            }
        } else {
            if (this.count < 0) {
                checkNotSealed(str, i);
            }
            slot = getSlot(str, i, 2);
        }
        return slot.setValue(obj, this, scriptable);
    }

    private boolean putConstImpl(String str, int i, Scriptable scriptable, Object obj, int i2) {
        Slot slot;
        if (this != scriptable) {
            slot = getSlot(str, i, 1);
            if (slot == null) {
                return false;
            }
        } else if (!isExtensible()) {
            slot = getSlot(str, i, 1);
            if (slot == null) {
                return true;
            }
        } else {
            checkNotSealed(str, i);
            Slot slotUnwrapSlot = unwrapSlot(getSlot(str, i, 3));
            int attributes = slotUnwrapSlot.getAttributes();
            if ((attributes & 1) == 0) {
                throw Context.reportRuntimeError1("msg.var.redecl", str);
            }
            if ((attributes & 8) != 0) {
                slotUnwrapSlot.value = obj;
                if (i2 != 8) {
                    slotUnwrapSlot.setAttributes(attributes & (-9));
                }
            }
            return true;
        }
        return slot.setValue(obj, this, scriptable);
    }

    private Slot findAttributeSlot(String str, int i, int i2) {
        Slot slot = getSlot(str, i, i2);
        if (slot != null) {
            return slot;
        }
        if (str == null) {
            str = Integer.toString(i);
        }
        throw Context.reportRuntimeError1("msg.prop.not.found", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Slot unwrapSlot(Slot slot) {
        return slot instanceof RelinkedSlot ? ((RelinkedSlot) slot).slot : slot;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x004f, code lost:
    
        if (r0 != null) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Slot getSlot(String str, int i, int i2) {
        Slot[] slotArr = this.slots;
        if (slotArr == null && i2 == 1) {
            return null;
        }
        if (str != null) {
            i = str.hashCode();
        }
        if (slotArr != null) {
            Slot slot = slotArr[getSlotIndex(slotArr.length, i)];
            while (slot != null) {
                String str2 = slot.name;
                if (i == slot.indexOrHash && (str2 == str || (str != null && str.equals(str2)))) {
                    break;
                }
                slot = slot.next;
            }
            if (i2 != 1) {
                if (i2 != 2 && i2 != 3) {
                    if (i2 == 4) {
                        Slot slotUnwrapSlot = unwrapSlot(slot);
                        if (slotUnwrapSlot instanceof GetterSlot) {
                            return slotUnwrapSlot;
                        }
                    } else if (i2 == 5) {
                        Slot slotUnwrapSlot2 = unwrapSlot(slot);
                        if (!(slotUnwrapSlot2 instanceof GetterSlot)) {
                            return slotUnwrapSlot2;
                        }
                    }
                }
            }
            return slot;
        }
        return createSlot(str, i, i2);
    }

    private synchronized Slot createSlot(String str, int i, int i2) {
        int slotIndex;
        Slot slot;
        Slot[] slotArr = this.slots;
        if (this.count == 0) {
            slotArr = new Slot[4];
            this.slots = slotArr;
            slotIndex = getSlotIndex(4, i);
        } else {
            slotIndex = getSlotIndex(slotArr.length, i);
            Slot slot2 = slotArr[slotIndex];
            Slot slot3 = slot2;
            while (slot2 != null && (slot2.indexOrHash != i || (slot2.name != str && (str == null || !str.equals(slot2.name))))) {
                slot3 = slot2;
                slot2 = slot2.next;
            }
            if (slot2 != null) {
                Slot slotUnwrapSlot = unwrapSlot(slot2);
                if (i2 == 4 && !(slotUnwrapSlot instanceof GetterSlot)) {
                    slot = new GetterSlot(str, i, slotUnwrapSlot.getAttributes());
                } else {
                    if (i2 != 5 || !(slotUnwrapSlot instanceof GetterSlot)) {
                        if (i2 == 3) {
                            return null;
                        }
                        return slotUnwrapSlot;
                    }
                    slot = new Slot(str, i, slotUnwrapSlot.getAttributes());
                }
                slot.value = slotUnwrapSlot.value;
                slot.next = slot2.next;
                Slot slot4 = this.lastAdded;
                if (slot4 != null) {
                    slot4.orderedNext = slot;
                }
                if (this.firstAdded == null) {
                    this.firstAdded = slot;
                }
                this.lastAdded = slot;
                if (slot3 == slot2) {
                    slotArr[slotIndex] = slot;
                } else {
                    slot3.next = slot;
                }
                slot2.markDeleted();
                return slot;
            }
            int i3 = this.count;
            if ((i3 + 1) * 4 > slotArr.length * 3) {
                int length = slotArr.length * 2;
                Slot[] slotArr2 = new Slot[length];
                copyTable(this.slots, slotArr2, i3);
                this.slots = slotArr2;
                slotIndex = getSlotIndex(length, i);
                slotArr = slotArr2;
            }
        }
        Slot getterSlot = i2 == 4 ? new GetterSlot(str, i, 0) : new Slot(str, i, 0);
        if (i2 == 3) {
            getterSlot.setAttributes(13);
        }
        this.count++;
        Slot slot5 = this.lastAdded;
        if (slot5 != null) {
            slot5.orderedNext = getterSlot;
        }
        if (this.firstAdded == null) {
            this.firstAdded = getterSlot;
        }
        this.lastAdded = getterSlot;
        addKnownAbsentSlot(slotArr, getterSlot, slotIndex);
        return getterSlot;
    }

    private synchronized void removeSlot(String str, int i) {
        if (str != null) {
            try {
                i = str.hashCode();
            } catch (Throwable th) {
                throw th;
            }
        }
        Slot[] slotArr = this.slots;
        if (this.count != 0) {
            int slotIndex = getSlotIndex(slotArr.length, i);
            Slot slot = slotArr[slotIndex];
            Slot slot2 = slot;
            while (slot != null && (slot.indexOrHash != i || (slot.name != str && (str == null || !str.equals(slot.name))))) {
                slot2 = slot;
                slot = slot.next;
            }
            if (slot != null && (slot.getAttributes() & 4) == 0) {
                this.count--;
                if (slot2 == slot) {
                    slotArr[slotIndex] = slot.next;
                } else {
                    slot2.next = slot.next;
                }
                Slot slotUnwrapSlot = unwrapSlot(slot);
                Slot slot3 = this.firstAdded;
                if (slotUnwrapSlot == slot3) {
                    this.firstAdded = slotUnwrapSlot.orderedNext;
                    slot3 = null;
                } else {
                    while (slot3.orderedNext != slotUnwrapSlot) {
                        slot3 = slot3.orderedNext;
                    }
                    slot3.orderedNext = slotUnwrapSlot.orderedNext;
                }
                if (slotUnwrapSlot == this.lastAdded) {
                    this.lastAdded = slot3;
                }
                slot.markDeleted();
            }
        }
    }

    private static void copyTable(Slot[] slotArr, Slot[] slotArr2, int i) {
        if (i == 0) {
            throw Kit.codeBug();
        }
        int length = slotArr2.length;
        int length2 = slotArr.length;
        while (true) {
            length2--;
            Slot slot = slotArr[length2];
            while (slot != null) {
                addKnownAbsentSlot(slotArr2, slot.next == null ? slot : new RelinkedSlot(slot), getSlotIndex(length, slot.indexOrHash));
                slot = slot.next;
                i--;
                if (i == 0) {
                    return;
                }
            }
        }
    }

    private static void addKnownAbsentSlot(Slot[] slotArr, Slot slot, int i) {
        Slot slot2 = slotArr[i];
        if (slot2 == null) {
            slotArr[i] = slot;
            return;
        }
        Slot slot3 = slot2.next;
        while (true) {
            Slot slot4 = slot2;
            slot2 = slot3;
            if (slot2 != null) {
                slot3 = slot2.next;
            } else {
                slot4.next = slot;
                return;
            }
        }
    }

    Object[] getIds(boolean z) {
        Slot[] slotArr = this.slots;
        Object[] objArr = ScriptRuntime.emptyArgs;
        if (slotArr == null) {
            return objArr;
        }
        Slot slot = this.firstAdded;
        while (slot != null && slot.wasDeleted) {
            slot = slot.orderedNext;
        }
        int i = 0;
        while (slot != null) {
            if (z || (slot.getAttributes() & 2) == 0) {
                if (i == 0) {
                    objArr = new Object[slotArr.length];
                }
                int i2 = i + 1;
                objArr[i] = slot.name != null ? slot.name : Integer.valueOf(slot.indexOrHash);
                i = i2;
            }
            slot = slot.orderedNext;
            while (slot != null && slot.wasDeleted) {
                slot = slot.orderedNext;
            }
        }
        if (i == objArr.length) {
            return objArr;
        }
        Object[] objArr2 = new Object[i];
        System.arraycopy(objArr, 0, objArr2, 0, i);
        return objArr2;
    }

    private synchronized void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        int i = this.count;
        if (i < 0) {
            i = ~i;
        }
        if (i == 0) {
            objectOutputStream.writeInt(0);
        } else {
            objectOutputStream.writeInt(this.slots.length);
            Slot slot = this.firstAdded;
            while (slot != null && slot.wasDeleted) {
                slot = slot.orderedNext;
            }
            this.firstAdded = slot;
            while (slot != null) {
                objectOutputStream.writeObject(slot);
                Slot slot2 = slot.orderedNext;
                while (slot2 != null && slot2.wasDeleted) {
                    slot2 = slot2.orderedNext;
                }
                slot.orderedNext = slot2;
                slot = slot2;
            }
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        if (i != 0) {
            if (((i - 1) & i) != 0) {
                if (i > 1073741824) {
                    throw new RuntimeException("Property table overflow");
                }
                int i2 = 4;
                while (i2 < i) {
                    i2 <<= 1;
                }
                i = i2;
            }
            this.slots = new Slot[i];
            int i3 = this.count;
            if (i3 < 0) {
                i3 = ~i3;
            }
            Slot slot = null;
            for (int i4 = 0; i4 != i3; i4++) {
                Slot slot2 = (Slot) objectInputStream.readObject();
                this.lastAdded = slot2;
                if (i4 == 0) {
                    this.firstAdded = slot2;
                } else {
                    slot.orderedNext = slot2;
                }
                addKnownAbsentSlot(this.slots, this.lastAdded, getSlotIndex(i, this.lastAdded.indexOrHash));
                slot = this.lastAdded;
            }
        }
    }

    protected ScriptableObject getOwnPropertyDescriptor(Context context, Object obj) {
        Slot slot = getSlot(context, obj, 1);
        if (slot == null) {
            return null;
        }
        Scriptable parentScope = getParentScope();
        if (parentScope != null) {
            this = parentScope;
        }
        return slot.getPropertyDescriptor(context, this);
    }

    protected Slot getSlot(Context context, Object obj, int i) {
        String stringIdOrIndex = ScriptRuntime.toStringIdOrIndex(context, obj);
        if (stringIdOrIndex == null) {
            return getSlot((String) null, ScriptRuntime.lastIndexResult(context), i);
        }
        return getSlot(stringIdOrIndex, 0, i);
    }

    public int size() {
        int i = this.count;
        return i < 0 ? ~i : i;
    }

    public boolean isEmpty() {
        int i = this.count;
        return i == 0 || i == -1;
    }

    public Object get(Object obj) {
        Object obj2;
        if (obj instanceof String) {
            obj2 = get((String) obj, this);
        } else {
            obj2 = obj instanceof Number ? get(((Number) obj).intValue(), this) : null;
        }
        if (obj2 == Scriptable.NOT_FOUND || obj2 == Undefined.instance) {
            return null;
        }
        return obj2 instanceof Wrapper ? ((Wrapper) obj2).unwrap() : obj2;
    }
}
