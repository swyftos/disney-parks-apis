package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qf5 {
    public final bi5 a;
    public final List b;

    public qf5(bi5 bi5Var, List list) {
        vc0.j(list, "arguments");
        this.a = bi5Var;
        this.b = list;
    }

    public final String a(boolean z) {
        String name;
        Class clsA = this.a.a();
        vc0.g(clsA, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        if (!clsA.isArray()) {
            name = (z && clsA.isPrimitive()) ? u71.a(this.a).getName() : clsA.getName();
        } else if (clsA.equals(boolean[].class)) {
            name = "kotlin.BooleanArray";
        } else if (clsA.equals(char[].class)) {
            name = "kotlin.CharArray";
        } else if (clsA.equals(byte[].class)) {
            name = "kotlin.ByteArray";
        } else if (clsA.equals(short[].class)) {
            name = "kotlin.ShortArray";
        } else if (clsA.equals(int[].class)) {
            name = "kotlin.IntArray";
        } else if (clsA.equals(float[].class)) {
            name = "kotlin.FloatArray";
        } else if (clsA.equals(long[].class)) {
            name = "kotlin.LongArray";
        } else {
            name = clsA.equals(double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
        }
        return name + (this.b.isEmpty() ? Utils.Str.EMPTY_STRING : wy4.i(this.b, ", ", "<", ">", new t55(this), 24)) + Utils.Str.EMPTY_STRING;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qf5)) {
            return false;
        }
        qf5 qf5Var = (qf5) obj;
        return this.a.equals(qf5Var.a) && vc0.f(this.b, qf5Var.b) && vc0.f(null, null);
    }

    public final int hashCode() {
        return Integer.hashCode(0) + ((this.b.hashCode() + (u71.a(this.a).hashCode() * 31)) * 31);
    }

    public final String toString() {
        return a(false) + " (Kotlin reflection is not available)";
    }
}
