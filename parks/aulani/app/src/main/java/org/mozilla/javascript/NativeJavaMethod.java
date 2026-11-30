package org.mozilla.javascript;

import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.LinkedList;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class NativeJavaMethod extends BaseFunction {
    private static final int PREFERENCE_AMBIGUOUS = 3;
    private static final int PREFERENCE_EQUAL = 0;
    private static final int PREFERENCE_FIRST_ARG = 1;
    private static final int PREFERENCE_SECOND_ARG = 2;
    private static final boolean debug = false;
    static final long serialVersionUID = -3440381785576412928L;
    private String functionName;
    MemberBox[] methods;
    private transient LinkedList<ResolvedOverload> overloadCache;

    private static void printDebug(String str, MemberBox memberBox, Object[] objArr) {
    }

    NativeJavaMethod(MemberBox[] memberBoxArr) {
        this.functionName = memberBoxArr[0].getName();
        this.methods = memberBoxArr;
    }

    NativeJavaMethod(MemberBox[] memberBoxArr, String str) {
        this.functionName = str;
        this.methods = memberBoxArr;
    }

    NativeJavaMethod(MemberBox memberBox, String str) {
        this.functionName = str;
        this.methods = new MemberBox[]{memberBox};
    }

    public NativeJavaMethod(Method method, String str) {
        this(new MemberBox(method), str);
    }

    @Override // org.mozilla.javascript.BaseFunction
    public String getFunctionName() {
        return this.functionName;
    }

    static String scriptSignature(Object[] objArr) {
        String strJavaSignature;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i != objArr.length; i++) {
            Object obj = objArr[i];
            if (obj == null) {
                strJavaSignature = "null";
            } else if (obj instanceof Boolean) {
                strJavaSignature = "boolean";
            } else if (obj instanceof String) {
                strJavaSignature = "string";
            } else if (obj instanceof Number) {
                strJavaSignature = "number";
            } else if (obj instanceof Scriptable) {
                if (obj instanceof Undefined) {
                    strJavaSignature = "undefined";
                } else if (obj instanceof Wrapper) {
                    strJavaSignature = ((Wrapper) obj).unwrap().getClass().getName();
                } else if (obj instanceof Function) {
                    strJavaSignature = "function";
                } else {
                    strJavaSignature = "object";
                }
            } else {
                strJavaSignature = JavaMembers.javaSignature(obj.getClass());
            }
            if (i != 0) {
                stringBuffer.append(',');
            }
            stringBuffer.append(strJavaSignature);
        }
        return stringBuffer.toString();
    }

    @Override // org.mozilla.javascript.BaseFunction
    String decompile(int i, int i2) {
        StringBuffer stringBuffer = new StringBuffer();
        boolean z = (i2 & 1) != 0;
        if (!z) {
            stringBuffer.append("function ");
            stringBuffer.append(getFunctionName());
            stringBuffer.append("() {");
        }
        stringBuffer.append("/*\n");
        stringBuffer.append(toString());
        stringBuffer.append(z ? "*/\n" : "*/}\n");
        return stringBuffer.toString();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        int length = this.methods.length;
        for (int i = 0; i != length; i++) {
            if (this.methods[i].isMethod()) {
                Method method = this.methods[i].method();
                stringBuffer.append(JavaMembers.javaSignature(method.getReturnType()));
                stringBuffer.append(' ');
                stringBuffer.append(method.getName());
            } else {
                stringBuffer.append(this.methods[i].getName());
            }
            stringBuffer.append(JavaMembers.liveConnectSignature(this.methods[i].argTypes));
            stringBuffer.append('\n');
        }
        return stringBuffer.toString();
    }

    @Override // org.mozilla.javascript.BaseFunction, org.mozilla.javascript.Function, org.mozilla.javascript.Callable
    public Object call(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        Object[] objArr2;
        Object obj;
        Object objJsToJava;
        if (this.methods.length == 0) {
            throw new RuntimeException("No methods defined for call");
        }
        int iFindCachedFunction = findCachedFunction(context, objArr);
        int i = 0;
        if (iFindCachedFunction < 0) {
            throw Context.reportRuntimeError1("msg.java.no_such_method", this.methods[0].method().getDeclaringClass().getName() + '.' + getFunctionName() + '(' + scriptSignature(objArr) + ')');
        }
        MemberBox memberBox = this.methods[iFindCachedFunction];
        Class<?>[] clsArr = memberBox.argTypes;
        if (memberBox.vararg) {
            objArr2 = new Object[clsArr.length];
            for (int i2 = 0; i2 < clsArr.length - 1; i2++) {
                objArr2[i2] = Context.jsToJava(objArr[i2], clsArr[i2]);
            }
            if (objArr.length == clsArr.length && (objArr[objArr.length - 1] == null || (objArr[objArr.length - 1] instanceof NativeArray) || (objArr[objArr.length - 1] instanceof NativeJavaArray))) {
                objJsToJava = Context.jsToJava(objArr[objArr.length - 1], clsArr[clsArr.length - 1]);
            } else {
                Class<?> componentType = clsArr[clsArr.length - 1].getComponentType();
                Object objNewInstance = Array.newInstance(componentType, (objArr.length - clsArr.length) + 1);
                while (i < Array.getLength(objNewInstance)) {
                    Array.set(objNewInstance, i, Context.jsToJava(objArr[(clsArr.length - 1) + i], componentType));
                    i++;
                }
                objJsToJava = objNewInstance;
            }
            objArr2[clsArr.length - 1] = objJsToJava;
        } else {
            objArr2 = objArr;
            while (i < objArr2.length) {
                Object obj2 = objArr2[i];
                Object objJsToJava2 = Context.jsToJava(obj2, clsArr[i]);
                if (objJsToJava2 != obj2) {
                    if (objArr == objArr2) {
                        objArr2 = (Object[]) objArr2.clone();
                    }
                    objArr2[i] = objJsToJava2;
                }
                i++;
            }
        }
        if (memberBox.isStatic()) {
            obj = null;
        } else {
            Class<?> declaringClass = memberBox.getDeclaringClass();
            Scriptable prototype = scriptable2;
            while (true) {
                if (prototype == null) {
                    throw Context.reportRuntimeError3("msg.nonjava.method", getFunctionName(), ScriptRuntime.toString(scriptable2), declaringClass.getName());
                }
                if (prototype instanceof Wrapper) {
                    Object objUnwrap = ((Wrapper) prototype).unwrap();
                    if (declaringClass.isInstance(objUnwrap)) {
                        obj = objUnwrap;
                        break;
                    }
                }
                prototype = prototype.getPrototype();
            }
        }
        Object objInvoke = memberBox.invoke(obj, objArr2);
        Class<?> returnType = memberBox.method().getReturnType();
        Object objWrap = context.getWrapFactory().wrap(context, scriptable, objInvoke, returnType);
        return (objWrap == null && returnType == Void.TYPE) ? Undefined.instance : objWrap;
    }

    int findCachedFunction(Context context, Object[] objArr) {
        MemberBox[] memberBoxArr = this.methods;
        if (memberBoxArr.length > 1) {
            LinkedList<ResolvedOverload> linkedList = this.overloadCache;
            if (linkedList != null) {
                for (ResolvedOverload resolvedOverload : linkedList) {
                    if (resolvedOverload.matches(objArr)) {
                        return resolvedOverload.index;
                    }
                }
            } else {
                this.overloadCache = new LinkedList<>();
            }
            int iFindFunction = findFunction(context, this.methods, objArr);
            if (this.overloadCache.size() >= this.methods.length * 2) {
                return iFindFunction;
            }
            synchronized (this.overloadCache) {
                ResolvedOverload resolvedOverload2 = new ResolvedOverload(objArr, iFindFunction);
                if (!this.overloadCache.contains(resolvedOverload2)) {
                    this.overloadCache.addFirst(resolvedOverload2);
                }
            }
            return iFindFunction;
        }
        return findFunction(context, memberBoxArr, objArr);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00b9  */
    static int findFunction(Context context, MemberBox[] memberBoxArr, Object[] objArr) {
        int i;
        int i2;
        int i3 = -1;
        if (memberBoxArr.length == 0) {
            return -1;
        }
        int i4 = 0;
        int i5 = 1;
        if (memberBoxArr.length == 1) {
            MemberBox memberBox = memberBoxArr[0];
            Class<?>[] clsArr = memberBox.argTypes;
            int length = clsArr.length;
            if (memberBox.vararg) {
                length--;
                if (length > objArr.length) {
                    return -1;
                }
            } else if (length != objArr.length) {
                return -1;
            }
            for (int i6 = 0; i6 != length; i6++) {
                if (!NativeJavaObject.canConvert(objArr[i6], clsArr[i6])) {
                    return -1;
                }
            }
            return 0;
        }
        int[] iArr = null;
        int i7 = -1;
        int i8 = 0;
        int i9 = 0;
        while (i8 < memberBoxArr.length) {
            MemberBox memberBox2 = memberBoxArr[i8];
            Class<?>[] clsArr2 = memberBox2.argTypes;
            int length2 = clsArr2.length;
            if (!memberBox2.vararg ? length2 == objArr.length : (length2 = length2 - 1) <= objArr.length) {
                int i10 = i4;
                while (true) {
                    if (i10 >= length2) {
                        if (i7 < 0) {
                            i = i4;
                        } else {
                            int i11 = i3;
                            int i12 = i4;
                            int i13 = i12;
                            while (true) {
                                if (i11 != i9) {
                                    MemberBox memberBox3 = memberBoxArr[i11 == i3 ? i7 : iArr[i11]];
                                    i = i4;
                                    if (context.hasFeature(13) && (memberBox3.member().getModifiers() & i5) != (memberBox2.member().getModifiers() & 1)) {
                                        if ((memberBox3.member().getModifiers() & i5) == 0) {
                                            i12++;
                                        } else {
                                            i13++;
                                        }
                                    } else {
                                        int iPreferSignature = preferSignature(objArr, clsArr2, memberBox2.vararg, memberBox3.argTypes, memberBox3.vararg);
                                        if (iPreferSignature != 3) {
                                            if (iPreferSignature == 1) {
                                                i12++;
                                            } else {
                                                if (iPreferSignature != 2) {
                                                    if (iPreferSignature != 0) {
                                                        Kit.codeBug();
                                                    }
                                                    if (memberBox3.isStatic() && memberBox3.getDeclaringClass().isAssignableFrom(memberBox2.getDeclaringClass())) {
                                                        if (i11 != -1) {
                                                            iArr[i11] = i8;
                                                        }
                                                    }
                                                }
                                                i13++;
                                            }
                                        }
                                        i2 = 1;
                                    }
                                    i11++;
                                    i4 = i;
                                    i3 = -1;
                                    i5 = 1;
                                } else {
                                    i = i4;
                                }
                                int i14 = i9 + 1;
                                if (i12 == i14) {
                                    i7 = i8;
                                    i9 = i;
                                } else if (i13 != i14) {
                                    if (iArr == null) {
                                        i2 = 1;
                                        iArr = new int[memberBoxArr.length - 1];
                                    } else {
                                        i2 = 1;
                                    }
                                    iArr[i9] = i8;
                                    i9 = i14;
                                }
                                i2 = 1;
                            }
                        }
                        i7 = i8;
                        i2 = 1;
                    } else if (NativeJavaObject.canConvert(objArr[i10], clsArr2[i10])) {
                        i10++;
                    } else {
                        i = i4;
                        i2 = 1;
                    }
                }
            } else {
                i = i4;
                i2 = 1;
            }
            i8++;
            i4 = i;
            i5 = i2;
            i3 = -1;
        }
        int i15 = i4;
        if (i7 < 0) {
            return -1;
        }
        if (i9 == 0) {
            return i7;
        }
        StringBuffer stringBuffer = new StringBuffer();
        int i16 = -1;
        while (i16 != i9) {
            int i17 = i16 == -1 ? i7 : iArr[i16];
            stringBuffer.append("\n    ");
            stringBuffer.append(memberBoxArr[i17].toJavaDeclaration());
            i16++;
        }
        MemberBox memberBox4 = memberBoxArr[i7];
        String name = memberBox4.getName();
        String name2 = memberBox4.getDeclaringClass().getName();
        if (memberBoxArr[i15].isCtor()) {
            throw Context.reportRuntimeError3("msg.constructor.ambiguous", name, scriptSignature(objArr), stringBuffer.toString());
        }
        throw Context.reportRuntimeError4("msg.method.ambiguous", name2, name, scriptSignature(objArr), stringBuffer.toString());
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0032  */
    /* JADX WARN: Code duplicated, block: B:31:0x0044  */
    private static int preferSignature(Object[] objArr, Class<?>[] clsArr, boolean z, Class<?>[] clsArr2, boolean z2) {
        int i = 0;
        int i2 = 0;
        while (i < objArr.length) {
            int i3 = 1;
            Class<?> cls = (!z || i < clsArr.length) ? clsArr[i] : clsArr[clsArr.length - 1];
            Class<?> cls2 = (!z2 || i < clsArr2.length) ? clsArr2[i] : clsArr2[clsArr2.length - 1];
            if (cls != cls2) {
                Object obj = objArr[i];
                int conversionWeight = NativeJavaObject.getConversionWeight(obj, cls);
                int conversionWeight2 = NativeJavaObject.getConversionWeight(obj, cls2);
                if (conversionWeight >= conversionWeight2) {
                    if (conversionWeight > conversionWeight2) {
                        i3 = 2;
                    } else if (conversionWeight != 0) {
                        i3 = 3;
                    } else if (cls.isAssignableFrom(cls2)) {
                        i3 = 2;
                    } else if (!cls2.isAssignableFrom(cls)) {
                        i3 = 3;
                    }
                }
                i2 |= i3;
                if (i2 == 3) {
                    return i2;
                }
            }
            i++;
        }
        return i2;
    }
}
