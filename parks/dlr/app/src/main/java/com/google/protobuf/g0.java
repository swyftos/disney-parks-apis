package com.google.protobuf;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.List;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DOUBLE' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class g0 {
    private static final /* synthetic */ g0[] $VALUES;
    public static final g0 BOOL;
    public static final g0 BOOL_LIST;
    public static final g0 BOOL_LIST_PACKED;
    public static final g0 BYTES;
    public static final g0 BYTES_LIST;
    public static final g0 DOUBLE;
    public static final g0 DOUBLE_LIST;
    public static final g0 DOUBLE_LIST_PACKED;
    private static final Type[] EMPTY_TYPES;
    public static final g0 ENUM;
    public static final g0 ENUM_LIST;
    public static final g0 ENUM_LIST_PACKED;
    public static final g0 FIXED32;
    public static final g0 FIXED32_LIST;
    public static final g0 FIXED32_LIST_PACKED;
    public static final g0 FIXED64;
    public static final g0 FIXED64_LIST;
    public static final g0 FIXED64_LIST_PACKED;
    public static final g0 FLOAT;
    public static final g0 FLOAT_LIST;
    public static final g0 FLOAT_LIST_PACKED;
    public static final g0 GROUP;
    public static final g0 GROUP_LIST;
    public static final g0 INT32;
    public static final g0 INT32_LIST;
    public static final g0 INT32_LIST_PACKED;
    public static final g0 INT64;
    public static final g0 INT64_LIST;
    public static final g0 INT64_LIST_PACKED;
    public static final g0 MAP;
    public static final g0 MESSAGE;
    public static final g0 MESSAGE_LIST;
    public static final g0 SFIXED32;
    public static final g0 SFIXED32_LIST;
    public static final g0 SFIXED32_LIST_PACKED;
    public static final g0 SFIXED64;
    public static final g0 SFIXED64_LIST;
    public static final g0 SFIXED64_LIST_PACKED;
    public static final g0 SINT32;
    public static final g0 SINT32_LIST;
    public static final g0 SINT32_LIST_PACKED;
    public static final g0 SINT64;
    public static final g0 SINT64_LIST;
    public static final g0 SINT64_LIST_PACKED;
    public static final g0 STRING;
    public static final g0 STRING_LIST;
    public static final g0 UINT32;
    public static final g0 UINT32_LIST;
    public static final g0 UINT32_LIST_PACKED;
    public static final g0 UINT64;
    public static final g0 UINT64_LIST;
    public static final g0 UINT64_LIST_PACKED;
    private static final g0[] VALUES;
    private final b collection;
    private final Class<?> elementType;
    private final int id;
    private final q0 javaType;
    private final boolean primitiveScalar;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[q0.values().length];
            b = iArr;
            try {
                iArr[q0.BYTE_STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[q0.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[q0.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            a = iArr2;
            try {
                iArr2[b.MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[b.VECTOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[b.SCALAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    enum b {
        SCALAR(false),
        VECTOR(true),
        PACKED_VECTOR(true),
        MAP(false);

        private final boolean isList;

        b(boolean z) {
            this.isList = z;
        }

        public boolean isList() {
            return this.isList;
        }
    }

    static {
        b bVar = b.SCALAR;
        q0 q0Var = q0.DOUBLE;
        g0 g0Var = new g0("DOUBLE", 0, 0, bVar, q0Var);
        DOUBLE = g0Var;
        q0 q0Var2 = q0.FLOAT;
        g0 g0Var2 = new g0("FLOAT", 1, 1, bVar, q0Var2);
        FLOAT = g0Var2;
        q0 q0Var3 = q0.LONG;
        g0 g0Var3 = new g0("INT64", 2, 2, bVar, q0Var3);
        INT64 = g0Var3;
        g0 g0Var4 = new g0("UINT64", 3, 3, bVar, q0Var3);
        UINT64 = g0Var4;
        q0 q0Var4 = q0.INT;
        g0 g0Var5 = new g0("INT32", 4, 4, bVar, q0Var4);
        INT32 = g0Var5;
        g0 g0Var6 = new g0("FIXED64", 5, 5, bVar, q0Var3);
        FIXED64 = g0Var6;
        g0 g0Var7 = new g0("FIXED32", 6, 6, bVar, q0Var4);
        FIXED32 = g0Var7;
        q0 q0Var5 = q0.BOOLEAN;
        g0 g0Var8 = new g0("BOOL", 7, 7, bVar, q0Var5);
        BOOL = g0Var8;
        q0 q0Var6 = q0.STRING;
        g0 g0Var9 = new g0("STRING", 8, 8, bVar, q0Var6);
        STRING = g0Var9;
        q0 q0Var7 = q0.MESSAGE;
        g0 g0Var10 = new g0("MESSAGE", 9, 9, bVar, q0Var7);
        MESSAGE = g0Var10;
        q0 q0Var8 = q0.BYTE_STRING;
        g0 g0Var11 = new g0("BYTES", 10, 10, bVar, q0Var8);
        BYTES = g0Var11;
        g0 g0Var12 = new g0("UINT32", 11, 11, bVar, q0Var4);
        UINT32 = g0Var12;
        q0 q0Var9 = q0.ENUM;
        g0 g0Var13 = new g0("ENUM", 12, 12, bVar, q0Var9);
        ENUM = g0Var13;
        g0 g0Var14 = new g0("SFIXED32", 13, 13, bVar, q0Var4);
        SFIXED32 = g0Var14;
        g0 g0Var15 = new g0("SFIXED64", 14, 14, bVar, q0Var3);
        SFIXED64 = g0Var15;
        g0 g0Var16 = new g0("SINT32", 15, 15, bVar, q0Var4);
        SINT32 = g0Var16;
        g0 g0Var17 = new g0("SINT64", 16, 16, bVar, q0Var3);
        SINT64 = g0Var17;
        g0 g0Var18 = new g0("GROUP", 17, 17, bVar, q0Var7);
        GROUP = g0Var18;
        b bVar2 = b.VECTOR;
        g0 g0Var19 = new g0("DOUBLE_LIST", 18, 18, bVar2, q0Var);
        DOUBLE_LIST = g0Var19;
        g0 g0Var20 = new g0("FLOAT_LIST", 19, 19, bVar2, q0Var2);
        FLOAT_LIST = g0Var20;
        g0 g0Var21 = new g0("INT64_LIST", 20, 20, bVar2, q0Var3);
        INT64_LIST = g0Var21;
        g0 g0Var22 = new g0("UINT64_LIST", 21, 21, bVar2, q0Var3);
        UINT64_LIST = g0Var22;
        g0 g0Var23 = new g0("INT32_LIST", 22, 22, bVar2, q0Var4);
        INT32_LIST = g0Var23;
        g0 g0Var24 = new g0("FIXED64_LIST", 23, 23, bVar2, q0Var3);
        FIXED64_LIST = g0Var24;
        g0 g0Var25 = new g0("FIXED32_LIST", 24, 24, bVar2, q0Var4);
        FIXED32_LIST = g0Var25;
        g0 g0Var26 = new g0("BOOL_LIST", 25, 25, bVar2, q0Var5);
        BOOL_LIST = g0Var26;
        g0 g0Var27 = new g0("STRING_LIST", 26, 26, bVar2, q0Var6);
        STRING_LIST = g0Var27;
        g0 g0Var28 = new g0("MESSAGE_LIST", 27, 27, bVar2, q0Var7);
        MESSAGE_LIST = g0Var28;
        g0 g0Var29 = new g0("BYTES_LIST", 28, 28, bVar2, q0Var8);
        BYTES_LIST = g0Var29;
        g0 g0Var30 = new g0("UINT32_LIST", 29, 29, bVar2, q0Var4);
        UINT32_LIST = g0Var30;
        g0 g0Var31 = new g0("ENUM_LIST", 30, 30, bVar2, q0Var9);
        ENUM_LIST = g0Var31;
        g0 g0Var32 = new g0("SFIXED32_LIST", 31, 31, bVar2, q0Var4);
        SFIXED32_LIST = g0Var32;
        g0 g0Var33 = new g0("SFIXED64_LIST", 32, 32, bVar2, q0Var3);
        SFIXED64_LIST = g0Var33;
        g0 g0Var34 = new g0("SINT32_LIST", 33, 33, bVar2, q0Var4);
        SINT32_LIST = g0Var34;
        g0 g0Var35 = new g0("SINT64_LIST", 34, 34, bVar2, q0Var3);
        SINT64_LIST = g0Var35;
        b bVar3 = b.PACKED_VECTOR;
        g0 g0Var36 = new g0("DOUBLE_LIST_PACKED", 35, 35, bVar3, q0Var);
        DOUBLE_LIST_PACKED = g0Var36;
        g0 g0Var37 = new g0("FLOAT_LIST_PACKED", 36, 36, bVar3, q0Var2);
        FLOAT_LIST_PACKED = g0Var37;
        g0 g0Var38 = new g0("INT64_LIST_PACKED", 37, 37, bVar3, q0Var3);
        INT64_LIST_PACKED = g0Var38;
        g0 g0Var39 = new g0("UINT64_LIST_PACKED", 38, 38, bVar3, q0Var3);
        UINT64_LIST_PACKED = g0Var39;
        g0 g0Var40 = new g0("INT32_LIST_PACKED", 39, 39, bVar3, q0Var4);
        INT32_LIST_PACKED = g0Var40;
        g0 g0Var41 = new g0("FIXED64_LIST_PACKED", 40, 40, bVar3, q0Var3);
        FIXED64_LIST_PACKED = g0Var41;
        g0 g0Var42 = new g0("FIXED32_LIST_PACKED", 41, 41, bVar3, q0Var4);
        FIXED32_LIST_PACKED = g0Var42;
        g0 g0Var43 = new g0("BOOL_LIST_PACKED", 42, 42, bVar3, q0Var5);
        BOOL_LIST_PACKED = g0Var43;
        g0 g0Var44 = new g0("UINT32_LIST_PACKED", 43, 43, bVar3, q0Var4);
        UINT32_LIST_PACKED = g0Var44;
        g0 g0Var45 = new g0("ENUM_LIST_PACKED", 44, 44, bVar3, q0Var9);
        ENUM_LIST_PACKED = g0Var45;
        g0 g0Var46 = new g0("SFIXED32_LIST_PACKED", 45, 45, bVar3, q0Var4);
        SFIXED32_LIST_PACKED = g0Var46;
        g0 g0Var47 = new g0("SFIXED64_LIST_PACKED", 46, 46, bVar3, q0Var3);
        SFIXED64_LIST_PACKED = g0Var47;
        g0 g0Var48 = new g0("SINT32_LIST_PACKED", 47, 47, bVar3, q0Var4);
        SINT32_LIST_PACKED = g0Var48;
        g0 g0Var49 = new g0("SINT64_LIST_PACKED", 48, 48, bVar3, q0Var3);
        SINT64_LIST_PACKED = g0Var49;
        g0 g0Var50 = new g0("GROUP_LIST", 49, 49, bVar2, q0Var7);
        GROUP_LIST = g0Var50;
        g0 g0Var51 = new g0("MAP", 50, 50, b.MAP, q0.VOID);
        MAP = g0Var51;
        $VALUES = new g0[]{g0Var, g0Var2, g0Var3, g0Var4, g0Var5, g0Var6, g0Var7, g0Var8, g0Var9, g0Var10, g0Var11, g0Var12, g0Var13, g0Var14, g0Var15, g0Var16, g0Var17, g0Var18, g0Var19, g0Var20, g0Var21, g0Var22, g0Var23, g0Var24, g0Var25, g0Var26, g0Var27, g0Var28, g0Var29, g0Var30, g0Var31, g0Var32, g0Var33, g0Var34, g0Var35, g0Var36, g0Var37, g0Var38, g0Var39, g0Var40, g0Var41, g0Var42, g0Var43, g0Var44, g0Var45, g0Var46, g0Var47, g0Var48, g0Var49, g0Var50, g0Var51};
        EMPTY_TYPES = new Type[0];
        g0[] g0VarArrValues = values();
        VALUES = new g0[g0VarArrValues.length];
        for (g0 g0Var52 : g0VarArrValues) {
            VALUES[g0Var52.id] = g0Var52;
        }
    }

    private g0(String str, int i, int i2, b bVar, q0 q0Var) {
        int i3;
        super(str, i);
        this.id = i2;
        this.collection = bVar;
        this.javaType = q0Var;
        int i4 = a.a[bVar.ordinal()];
        if (i4 == 1 || i4 == 2) {
            this.elementType = q0Var.getBoxedType();
        } else {
            this.elementType = null;
        }
        this.primitiveScalar = (bVar != b.SCALAR || (i3 = a.b[q0Var.ordinal()]) == 1 || i3 == 2 || i3 == 3) ? false : true;
    }

    public static g0 forId(int i) {
        if (i < 0) {
            return null;
        }
        g0[] g0VarArr = VALUES;
        if (i >= g0VarArr.length) {
            return null;
        }
        return g0VarArr[i];
    }

    private static Type getGenericSuperList(Class<?> cls) {
        for (Type type : cls.getGenericInterfaces()) {
            if ((type instanceof ParameterizedType) && List.class.isAssignableFrom((Class) ((ParameterizedType) type).getRawType())) {
                return type;
            }
        }
        Type genericSuperclass = cls.getGenericSuperclass();
        if ((genericSuperclass instanceof ParameterizedType) && List.class.isAssignableFrom((Class) ((ParameterizedType) genericSuperclass).getRawType())) {
            return genericSuperclass;
        }
        return null;
    }

    private static Type getListParameter(Class<?> cls, Type[] typeArr) {
        while (true) {
            int i = 0;
            if (cls == List.class) {
                if (typeArr.length == 1) {
                    return typeArr[0];
                }
                throw new RuntimeException("Unable to identify parameter type for List<T>");
            }
            Type genericSuperList = getGenericSuperList(cls);
            if (!(genericSuperList instanceof ParameterizedType)) {
                typeArr = EMPTY_TYPES;
                Class<?>[] interfaces = cls.getInterfaces();
                int length = interfaces.length;
                while (true) {
                    if (i >= length) {
                        cls = cls.getSuperclass();
                        break;
                    }
                    Class<?> cls2 = interfaces[i];
                    if (List.class.isAssignableFrom(cls2)) {
                        cls = cls2;
                        break;
                    }
                    i++;
                }
            } else {
                ParameterizedType parameterizedType = (ParameterizedType) genericSuperList;
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                for (int i2 = 0; i2 < actualTypeArguments.length; i2++) {
                    Type type = actualTypeArguments[i2];
                    if (type instanceof TypeVariable) {
                        TypeVariable<Class<?>>[] typeParameters = cls.getTypeParameters();
                        if (typeArr.length != typeParameters.length) {
                            throw new RuntimeException("Type array mismatch");
                        }
                        int i3 = 0;
                        while (true) {
                            if (i3 >= typeParameters.length) {
                                throw new RuntimeException("Unable to find replacement for " + type);
                            }
                            if (type == typeParameters[i3]) {
                                actualTypeArguments[i2] = typeArr[i3];
                                break;
                            }
                            i3++;
                        }
                    }
                }
                cls = (Class) parameterizedType.getRawType();
                typeArr = actualTypeArguments;
            }
        }
    }

    private boolean isValidForList(Field field) {
        Class<?> type = field.getType();
        if (!this.javaType.getType().isAssignableFrom(type)) {
            return false;
        }
        Type[] actualTypeArguments = EMPTY_TYPES;
        if (field.getGenericType() instanceof ParameterizedType) {
            actualTypeArguments = ((ParameterizedType) field.getGenericType()).getActualTypeArguments();
        }
        Type listParameter = getListParameter(type, actualTypeArguments);
        if (listParameter instanceof Class) {
            return this.elementType.isAssignableFrom((Class) listParameter);
        }
        return true;
    }

    public static g0 valueOf(String str) {
        return (g0) Enum.valueOf(g0.class, str);
    }

    public static g0[] values() {
        return (g0[]) $VALUES.clone();
    }

    public q0 getJavaType() {
        return this.javaType;
    }

    public int id() {
        return this.id;
    }

    public boolean isList() {
        return this.collection.isList();
    }

    public boolean isMap() {
        return this.collection == b.MAP;
    }

    public boolean isPacked() {
        return b.PACKED_VECTOR.equals(this.collection);
    }

    public boolean isPrimitiveScalar() {
        return this.primitiveScalar;
    }

    public boolean isScalar() {
        return this.collection == b.SCALAR;
    }

    public boolean isValidForField(Field field) {
        return b.VECTOR.equals(this.collection) ? isValidForList(field) : this.javaType.getType().isAssignableFrom(field.getType());
    }
}
