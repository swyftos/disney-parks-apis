package com.snap.camerakit.internal;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class sm1 extends t40 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, sm1> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected du2 unknownFields = du2.f;

    public static sm1 f(sm1 sm1Var, byte[] bArr) throws hr1 {
        int length = bArr.length;
        lj ljVarA = lj.a();
        sm1 sm1VarR = sm1Var.r();
        try {
            xo xoVar = xo.c;
            xoVar.getClass();
            f32 f32VarA = xoVar.a(sm1VarR.getClass());
            f32VarA.h(sm1VarR, bArr, 0, length, new b60(ljVarA));
            f32VarA.b(sm1VarR);
            if (k(sm1VarR, true)) {
                return sm1VarR;
            }
            throw new hr1(new tp1().getMessage());
        } catch (hr1 e) {
            if (e.a) {
                throw new hr1(e);
            }
            throw e;
        } catch (tp1 e2) {
            throw new hr1(e2.getMessage());
        } catch (IOException e3) {
            if (e3.getCause() instanceof hr1) {
                throw ((hr1) e3.getCause());
            }
            throw new hr1(e3);
        } catch (IndexOutOfBoundsException unused) {
            throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public static sm1 g(Class cls) {
        sm1 sm1Var = defaultInstanceMap.get(cls);
        if (sm1Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                sm1Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (sm1Var != null) {
            return sm1Var;
        }
        sm1 sm1Var2 = (sm1) ((sm1) ca2.c(cls)).h(lc1.GET_DEFAULT_INSTANCE);
        if (sm1Var2 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, sm1Var2);
        return sm1Var2;
    }

    public static Object i(Method method, t40 t40Var, Object... objArr) {
        try {
            return method.invoke(t40Var, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static void j(Class cls, sm1 sm1Var) {
        sm1Var.memoizedSerializedSize &= IntCompanionObject.MAX_VALUE;
        defaultInstanceMap.put(cls, sm1Var);
    }

    public static final boolean k(sm1 sm1Var, boolean z) {
        byte bByteValue = ((Byte) sm1Var.h(lc1.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        xo xoVar = xo.c;
        xoVar.getClass();
        boolean zA = xoVar.a(sm1Var.getClass()).a(sm1Var);
        if (z) {
            sm1Var.h(lc1.SET_MEMOIZED_IS_INITIALIZED);
        }
        return zA;
    }

    @Override // com.snap.camerakit.internal.t40
    public final int a(f32 f32Var) {
        int iF;
        int iF2;
        if (o()) {
            if (f32Var == null) {
                xo xoVar = xo.c;
                xoVar.getClass();
                iF2 = xoVar.a(getClass()).f(this);
            } else {
                iF2 = f32Var.f(this);
            }
            if (iF2 >= 0) {
                return iF2;
            }
            throw new IllegalStateException(ue5.a(iF2, "serialized size must be non-negative, was "));
        }
        int i = this.memoizedSerializedSize & IntCompanionObject.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        if (f32Var == null) {
            xo xoVar2 = xo.c;
            xoVar2.getClass();
            iF = xoVar2.a(getClass()).f(this);
        } else {
            iF = f32Var.f(this);
        }
        if (iF < 0) {
            throw new IllegalStateException(ue5.a(iF, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (iF & IntCompanionObject.MAX_VALUE);
        return iF;
    }

    @Override // com.snap.camerakit.internal.t40
    public final void b(l26 l26Var) {
        xo xoVar = xo.c;
        xoVar.getClass();
        f32 f32VarA = xoVar.a(getClass());
        h hVar = l26Var.a;
        if (hVar == null) {
            hVar = new h(l26Var);
        }
        f32VarA.c(this, hVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        xo xoVar = xo.c;
        xoVar.getClass();
        return xoVar.a(getClass()).e(this, (sm1) obj);
    }

    public abstract Object h(lc1 lc1Var);

    public final int hashCode() {
        if (o()) {
            xo xoVar = xo.c;
            xoVar.getClass();
            return xoVar.a(getClass()).g(this);
        }
        if (this.memoizedHashCode == 0) {
            xo xoVar2 = xo.c;
            xoVar2.getClass();
            this.memoizedHashCode = xoVar2.a(getClass()).g(this);
        }
        return this.memoizedHashCode;
    }

    public final void l() {
        this.memoizedHashCode = 0;
    }

    public final void m() {
        this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | IntCompanionObject.MAX_VALUE;
    }

    public final os0 n() {
        return (os0) h(lc1.NEW_BUILDER);
    }

    public final boolean o() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public final void p() {
        xo xoVar = xo.c;
        xoVar.getClass();
        xoVar.a(getClass()).b(this);
        this.memoizedSerializedSize &= IntCompanionObject.MAX_VALUE;
    }

    public final void q() {
        this.memoizedSerializedSize &= IntCompanionObject.MAX_VALUE;
    }

    public final sm1 r() {
        return (sm1) h(lc1.NEW_MUTABLE_INSTANCE);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = m65.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        m65.a(this, sb, 0);
        return sb.toString();
    }
}
