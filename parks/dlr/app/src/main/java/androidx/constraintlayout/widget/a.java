package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f6915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f6916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f6917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f6919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f6920f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f6921g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6922h;

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0083a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6923a;

        static {
            int[] iArr = new int[b.values().length];
            f6923a = iArr;
            try {
                iArr[b.REFERENCE_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6923a[b.BOOLEAN_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6923a[b.STRING_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6923a[b.COLOR_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6923a[b.COLOR_DRAWABLE_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6923a[b.INT_TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6923a[b.FLOAT_TYPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6923a[b.DIMENSION_TYPE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public enum b {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE,
        REFERENCE_TYPE
    }

    public a(String str, b bVar, Object obj, boolean z5) {
        this.f6916b = str;
        this.f6917c = bVar;
        this.f6915a = z5;
        k(obj);
    }

    public static HashMap<String, a> b(HashMap<String, a> map, View view) {
        HashMap<String, a> map2 = new HashMap<>();
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            a aVar = map.get(str);
            try {
                if (str.equals("BackgroundColor")) {
                    map2.put(str, new a(aVar, Integer.valueOf(((ColorDrawable) view.getBackground()).getColor())));
                } else {
                    map2.put(str, new a(aVar, cls.getMethod("getMap" + str, null).invoke(view, null)));
                }
            } catch (IllegalAccessException e6) {
                e6.printStackTrace();
            } catch (NoSuchMethodException e7) {
                e7.printStackTrace();
            } catch (InvocationTargetException e8) {
                e8.printStackTrace();
            }
        }
        return map2;
    }

    public static void i(Context context, XmlPullParser xmlPullParser, HashMap<String, a> map) {
        b bVar;
        Object objValueOf;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), f.X4);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        Object objValueOf2 = null;
        b bVar2 = null;
        boolean z5 = false;
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i6);
            if (index == f.Y4) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == f.f7113i5) {
                string = typedArrayObtainStyledAttributes.getString(index);
                z5 = true;
            } else if (index == f.Z4) {
                objValueOf2 = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                bVar2 = b.BOOLEAN_TYPE;
            } else {
                if (index == f.f7064b5) {
                    bVar = b.COLOR_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == f.f7057a5) {
                    bVar = b.COLOR_DRAWABLE_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == f.f7092f5) {
                    bVar = b.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                } else if (index == f.f7071c5) {
                    bVar = b.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == f.f7078d5) {
                    bVar = b.FLOAT_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                } else if (index == f.f7085e5) {
                    bVar = b.INT_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                } else if (index == f.f7106h5) {
                    bVar = b.STRING_TYPE;
                    objValueOf = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == f.f7099g5) {
                    bVar = b.REFERENCE_TYPE;
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    if (resourceId == -1) {
                        resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    objValueOf = Integer.valueOf(resourceId);
                }
                Object obj = objValueOf;
                bVar2 = bVar;
                objValueOf2 = obj;
            }
        }
        if (string != null && objValueOf2 != null) {
            map.put(string, new a(string, bVar2, objValueOf2, z5));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void j(View view, HashMap<String, a> map) {
        Class<?> cls = view.getClass();
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            String next = it.next();
            a aVar = map.get(next);
            if (!aVar.f6915a) {
                next = "set" + next;
            }
            try {
                int i6 = C0083a.f6923a[aVar.f6917c.ordinal()];
                Class cls2 = Float.TYPE;
                Class cls3 = Integer.TYPE;
                switch (i6) {
                    case 1:
                        cls.getMethod(next, cls3).invoke(view, Integer.valueOf(aVar.f6918d));
                        break;
                    case 2:
                        cls.getMethod(next, Boolean.TYPE).invoke(view, Boolean.valueOf(aVar.f6921g));
                        break;
                    case 3:
                        cls.getMethod(next, CharSequence.class).invoke(view, aVar.f6920f);
                        break;
                    case 4:
                        cls.getMethod(next, cls3).invoke(view, Integer.valueOf(aVar.f6922h));
                        break;
                    case 5:
                        Method method = cls.getMethod(next, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(aVar.f6922h);
                        method.invoke(view, colorDrawable);
                        break;
                    case 6:
                        cls.getMethod(next, cls3).invoke(view, Integer.valueOf(aVar.f6918d));
                        break;
                    case 7:
                        cls.getMethod(next, cls2).invoke(view, Float.valueOf(aVar.f6919e));
                        break;
                    case 8:
                        cls.getMethod(next, cls2).invoke(view, Float.valueOf(aVar.f6919e));
                        break;
                }
            } catch (IllegalAccessException e6) {
                e6.printStackTrace();
            } catch (NoSuchMethodException e7) {
                e7.getMessage();
            } catch (InvocationTargetException e8) {
                e8.printStackTrace();
            }
        }
    }

    public void a(View view) {
        Class<?> cls = view.getClass();
        String str = this.f6916b;
        if (!this.f6915a) {
            str = "set" + str;
        }
        try {
            int i6 = C0083a.f6923a[this.f6917c.ordinal()];
            Class cls2 = Integer.TYPE;
            Class cls3 = Float.TYPE;
            switch (i6) {
                case 1:
                case 6:
                    cls.getMethod(str, cls2).invoke(view, Integer.valueOf(this.f6918d));
                    break;
                case 2:
                    cls.getMethod(str, Boolean.TYPE).invoke(view, Boolean.valueOf(this.f6921g));
                    break;
                case 3:
                    cls.getMethod(str, CharSequence.class).invoke(view, this.f6920f);
                    break;
                case 4:
                    cls.getMethod(str, cls2).invoke(view, Integer.valueOf(this.f6922h));
                    break;
                case 5:
                    Method method = cls.getMethod(str, Drawable.class);
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(this.f6922h);
                    method.invoke(view, colorDrawable);
                    break;
                case 7:
                    cls.getMethod(str, cls3).invoke(view, Float.valueOf(this.f6919e));
                    break;
                case 8:
                    cls.getMethod(str, cls3).invoke(view, Float.valueOf(this.f6919e));
                    break;
            }
        } catch (IllegalAccessException e6) {
            e6.printStackTrace();
        } catch (NoSuchMethodException e7) {
            e7.getMessage();
        } catch (InvocationTargetException e8) {
            e8.printStackTrace();
        }
    }

    public String c() {
        return this.f6916b;
    }

    public b d() {
        return this.f6917c;
    }

    public float e() {
        switch (C0083a.f6923a[this.f6917c.ordinal()]) {
            case 2:
                return this.f6921g ? 1.0f : 0.0f;
            case 3:
                throw new RuntimeException("Cannot interpolate String");
            case 4:
            case 5:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 6:
                return this.f6918d;
            case 7:
                return this.f6919e;
            case 8:
                return this.f6919e;
            default:
                return Float.NaN;
        }
    }

    public void f(float[] fArr) {
        switch (C0083a.f6923a[this.f6917c.ordinal()]) {
            case 2:
                fArr[0] = this.f6921g ? 1.0f : 0.0f;
                return;
            case 3:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 4:
            case 5:
                int i6 = this.f6922h;
                int i7 = (i6 >> 24) & 255;
                float fPow = (float) Math.pow(((i6 >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((i6 >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((i6 & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i7 / 255.0f;
                return;
            case 6:
                fArr[0] = this.f6918d;
                return;
            case 7:
                fArr[0] = this.f6919e;
                return;
            case 8:
                fArr[0] = this.f6919e;
                return;
            default:
                return;
        }
    }

    public boolean g() {
        int i6 = C0083a.f6923a[this.f6917c.ordinal()];
        return (i6 == 1 || i6 == 2 || i6 == 3) ? false : true;
    }

    public int h() {
        int i6 = C0083a.f6923a[this.f6917c.ordinal()];
        return (i6 == 4 || i6 == 5) ? 4 : 1;
    }

    public void k(Object obj) {
        switch (C0083a.f6923a[this.f6917c.ordinal()]) {
            case 1:
            case 6:
                this.f6918d = ((Integer) obj).intValue();
                break;
            case 2:
                this.f6921g = ((Boolean) obj).booleanValue();
                break;
            case 3:
                this.f6920f = (String) obj;
                break;
            case 4:
            case 5:
                this.f6922h = ((Integer) obj).intValue();
                break;
            case 7:
                this.f6919e = ((Float) obj).floatValue();
                break;
            case 8:
                this.f6919e = ((Float) obj).floatValue();
                break;
        }
    }

    public a(a aVar, Object obj) {
        this.f6915a = false;
        this.f6916b = aVar.f6916b;
        this.f6917c = aVar.f6917c;
        k(obj);
    }
}
