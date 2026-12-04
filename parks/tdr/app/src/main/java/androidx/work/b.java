package androidx.work;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import p019d2.l;

/* JADX INFO: compiled from: Data.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f12944b = l.f("Data");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f12945c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Map<String, Object> f12946a;

    /* JADX INFO: compiled from: Data.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map<String, Object> f12947a = new HashMap();

        public b a() throws Throwable {
            b bVar = new b((Map<String, ?>) this.f12947a);
            b.m(bVar);
            return bVar;
        }

        public a b(String str, Object obj) {
            if (obj == null) {
                this.f12947a.put(str, null);
                return this;
            }
            Class<?> cls = obj.getClass();
            if (cls == Boolean.class || cls == Byte.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == String.class || cls == Boolean[].class || cls == Byte[].class || cls == Integer[].class || cls == Long[].class || cls == Float[].class || cls == Double[].class || cls == String[].class) {
                this.f12947a.put(str, obj);
                return this;
            }
            if (cls == boolean[].class) {
                this.f12947a.put(str, b.a((boolean[]) obj));
                return this;
            }
            if (cls == byte[].class) {
                this.f12947a.put(str, b.b((byte[]) obj));
                return this;
            }
            if (cls == int[].class) {
                this.f12947a.put(str, b.e((int[]) obj));
                return this;
            }
            if (cls == long[].class) {
                this.f12947a.put(str, b.f((long[]) obj));
                return this;
            }
            if (cls == float[].class) {
                this.f12947a.put(str, b.d((float[]) obj));
                return this;
            }
            if (cls != double[].class) {
                throw new IllegalArgumentException(String.format("Key %s has invalid type %s", str, cls));
            }
            this.f12947a.put(str, b.c((double[]) obj));
            return this;
        }

        public a c(Map<String, Object> map) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                b(entry.getKey(), entry.getValue());
            }
            return this;
        }

        public a d(String str, int i5) {
            this.f12947a.put(str, Integer.valueOf(i5));
            return this;
        }

        public a e(String str, String[] strArr) {
            this.f12947a.put(str, strArr);
            return this;
        }
    }

    b() {
    }

    public static Boolean[] a(boolean[] zArr) {
        Boolean[] boolArr = new Boolean[zArr.length];
        for (int i5 = 0; i5 < zArr.length; i5++) {
            boolArr[i5] = Boolean.valueOf(zArr[i5]);
        }
        return boolArr;
    }

    public static Byte[] b(byte[] bArr) {
        Byte[] bArr2 = new Byte[bArr.length];
        for (int i5 = 0; i5 < bArr.length; i5++) {
            bArr2[i5] = Byte.valueOf(bArr[i5]);
        }
        return bArr2;
    }

    public static Double[] c(double[] dArr) {
        Double[] dArr2 = new Double[dArr.length];
        for (int i5 = 0; i5 < dArr.length; i5++) {
            dArr2[i5] = Double.valueOf(dArr[i5]);
        }
        return dArr2;
    }

    public static Float[] d(float[] fArr) {
        Float[] fArr2 = new Float[fArr.length];
        for (int i5 = 0; i5 < fArr.length; i5++) {
            fArr2[i5] = Float.valueOf(fArr[i5]);
        }
        return fArr2;
    }

    public static Integer[] e(int[] iArr) {
        Integer[] numArr = new Integer[iArr.length];
        for (int i5 = 0; i5 < iArr.length; i5++) {
            numArr[i5] = Integer.valueOf(iArr[i5]);
        }
        return numArr;
    }

    public static Long[] f(long[] jArr) {
        Long[] lArr = new Long[jArr.length];
        for (int i5 = 0; i5 < jArr.length; i5++) {
            lArr[i5] = Long.valueOf(jArr[i5]);
        }
        return lArr;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static b g(byte[] bArr) throws Throwable {
        Throwable th;
        ObjectInputStream objectInputStream;
        Throwable e5;
        if (bArr.length > 10240) {
            throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
        }
        HashMap map = new HashMap();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ObjectInputStream objectInputStream2 = null;
        try {
            try {
                try {
                    objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        for (int i5 = objectInputStream.readInt(); i5 > 0; i5--) {
                            map.put(objectInputStream.readUTF(), objectInputStream.readObject());
                        }
                        try {
                            objectInputStream.close();
                        } catch (IOException e6) {
                            Log.e(f12944b, "Error in Data#fromByteArray: ", e6);
                        }
                        byteArrayInputStream.close();
                    } catch (IOException | ClassNotFoundException e7) {
                        e5 = e7;
                        Log.e(f12944b, "Error in Data#fromByteArray: ", e5);
                        if (objectInputStream != null) {
                            try {
                                objectInputStream.close();
                            } catch (IOException e8) {
                                Log.e(f12944b, "Error in Data#fromByteArray: ", e8);
                            }
                        }
                        byteArrayInputStream.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (0 != 0) {
                        try {
                            objectInputStream2.close();
                        } catch (IOException e9) {
                            Log.e(f12944b, "Error in Data#fromByteArray: ", e9);
                        }
                    }
                    try {
                        byteArrayInputStream.close();
                        throw th;
                    } catch (IOException e10) {
                        Log.e(f12944b, "Error in Data#fromByteArray: ", e10);
                        throw th;
                    }
                }
            } catch (IOException | ClassNotFoundException e11) {
                objectInputStream = null;
                e5 = e11;
            } catch (Throwable th3) {
                th = th3;
                if (0 != 0) {
                    objectInputStream2.close();
                }
                byteArrayInputStream.close();
                throw th;
            }
        } catch (IOException e12) {
            Log.e(f12944b, "Error in Data#fromByteArray: ", e12);
        }
        return new b(map);
    }

    public static byte[] m(b bVar) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = null;
        try {
            try {
                ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    objectOutputStream2.writeInt(bVar.l());
                    for (Map.Entry<String, Object> entry : bVar.f12946a.entrySet()) {
                        objectOutputStream2.writeUTF(entry.getKey());
                        objectOutputStream2.writeObject(entry.getValue());
                    }
                    try {
                        objectOutputStream2.close();
                    } catch (IOException e5) {
                        Log.e(f12944b, "Error in Data#toByteArray: ", e5);
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e6) {
                        Log.e(f12944b, "Error in Data#toByteArray: ", e6);
                    }
                    if (byteArrayOutputStream.size() <= 10240) {
                        return byteArrayOutputStream.toByteArray();
                    }
                    throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                } catch (IOException e7) {
                    e = e7;
                    objectOutputStream = objectOutputStream2;
                    Log.e(f12944b, "Error in Data#toByteArray: ", e);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException e8) {
                            Log.e(f12944b, "Error in Data#toByteArray: ", e8);
                        }
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e9) {
                        Log.e(f12944b, "Error in Data#toByteArray: ", e9);
                    }
                    return byteArray;
                } catch (Throwable th) {
                    th = th;
                    objectOutputStream = objectOutputStream2;
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException e10) {
                            Log.e(f12944b, "Error in Data#toByteArray: ", e10);
                        }
                    }
                    try {
                        byteArrayOutputStream.close();
                        throw th;
                    } catch (IOException e11) {
                        Log.e(f12944b, "Error in Data#toByteArray: ", e11);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e12) {
            e = e12;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        Set<String> setKeySet = this.f12946a.keySet();
        if (!setKeySet.equals(bVar.f12946a.keySet())) {
            return false;
        }
        for (String str : setKeySet) {
            Object obj2 = this.f12946a.get(str);
            Object obj3 = bVar.f12946a.get(str);
            if (!((obj2 == null || obj3 == null) ? obj2 == obj3 : ((obj2 instanceof Object[]) && (obj3 instanceof Object[])) ? Arrays.deepEquals((Object[]) obj2, (Object[]) obj3) : obj2.equals(obj3))) {
                return false;
            }
        }
        return true;
    }

    public int h(String str, int i5) {
        Object obj = this.f12946a.get(str);
        return obj instanceof Integer ? ((Integer) obj).intValue() : i5;
    }

    public int hashCode() {
        return this.f12946a.hashCode() * 31;
    }

    public Map<String, Object> i() {
        return Collections.unmodifiableMap(this.f12946a);
    }

    public String j(String str) {
        Object obj = this.f12946a.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public String[] k(String str) {
        Object obj = this.f12946a.get(str);
        if (obj instanceof String[]) {
            return (String[]) obj;
        }
        return null;
    }

    public int l() {
        return this.f12946a.size();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Data {");
        if (!this.f12946a.isEmpty()) {
            for (String str : this.f12946a.keySet()) {
                sb.append(str);
                sb.append(" : ");
                Object obj = this.f12946a.get(str);
                if (obj instanceof Object[]) {
                    sb.append(Arrays.toString((Object[]) obj));
                } else {
                    sb.append(obj);
                }
                sb.append(", ");
            }
        }
        sb.append("}");
        return sb.toString();
    }

    public b(b bVar) {
        this.f12946a = new HashMap(bVar.f12946a);
    }

    public b(Map<String, ?> map) {
        this.f12946a = new HashMap(map);
    }
}
