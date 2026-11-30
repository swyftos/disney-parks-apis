package com.github.mustachejava.reflect;

import com.github.mustachejava.Binding;
import com.github.mustachejava.Code;
import com.github.mustachejava.ObjectHandler;
import com.github.mustachejava.TemplateContext;
import com.github.mustachejava.reflect.guards.ClassGuard;
import com.github.mustachejava.reflect.guards.DepthGuard;
import com.github.mustachejava.reflect.guards.DotGuard;
import com.github.mustachejava.reflect.guards.MapGuard;
import com.github.mustachejava.reflect.guards.NullGuard;
import com.github.mustachejava.reflect.guards.WrappedGuard;
import com.github.mustachejava.util.GuardException;
import com.github.mustachejava.util.Wrapper;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class ReflectionObjectHandler extends BaseObjectHandler {
    protected static final Method MAP_METHOD;

    protected boolean areMethodsAccessible(Map<?, ?> map) {
        return false;
    }

    public static Object unwrap(ObjectHandler objectHandler, int i, Wrapper[] wrapperArr, Object[] objArr) throws GuardException {
        Object objCoerce = objectHandler.coerce(objArr[i]);
        if (wrapperArr != null) {
            for (Wrapper wrapper : wrapperArr) {
                objCoerce = objectHandler.coerce(wrapper.call(new Object[]{objCoerce}));
            }
        }
        return objCoerce;
    }

    static {
        try {
            MAP_METHOD = Map.class.getMethod("get", Object.class);
        } catch (NoSuchMethodException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d8 A[RETURN] */
    @Override // com.github.mustachejava.ObjectHandler
    public Wrapper find(String str, Object[] objArr) {
        ArrayList arrayList;
        String str2;
        int i;
        Wrapper wrapperFindWrapper;
        int length = objArr.length;
        ArrayList arrayList2 = new ArrayList(objArr.length);
        arrayList2.add(createDepthGuard(length));
        int i2 = length - 1;
        Wrapper wrapperFindWrapper2 = null;
        while (i2 >= 0) {
            Object obj = objArr[i2];
            if (obj == null) {
                wrapperFindWrapper = wrapperFindWrapper2;
                arrayList = arrayList2;
                i = i2;
            } else {
                arrayList2.add(createClassGuard(i2, obj));
                String str3 = str;
                Object objCoerce = obj;
                ArrayList arrayList3 = null;
                while (true) {
                    int iIndexOf = str3.indexOf(46);
                    if (iIndexOf != -1) {
                        String strSubstring = str3.substring(0, iIndexOf);
                        String strSubstring2 = str3.substring(iIndexOf + 1);
                        arrayList2.add(createDotGuard(i2, objCoerce, strSubstring));
                        ArrayList arrayList4 = new ArrayList(1);
                        wrapperFindWrapper2 = findWrapper(0, null, arrayList4, objCoerce, strSubstring);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        if (wrapperFindWrapper2 != null) {
                            arrayList3.add(wrapperFindWrapper2);
                            try {
                                objCoerce = coerce(wrapperFindWrapper2.call(new Object[]{objCoerce}));
                                if (objCoerce == null) {
                                    arrayList2.add(createWrappedGuard(i2, arrayList3, Arrays.asList(createNullGuard())));
                                    str2 = strSubstring2;
                                } else {
                                    str3 = strSubstring2;
                                }
                            } catch (GuardException e) {
                                throw new AssertionError(e);
                            }
                        } else {
                            arrayList4.add(createClassGuard(0, objCoerce));
                            arrayList2.add(createWrappedGuard(i2, arrayList3, arrayList4));
                            wrapperFindWrapper = wrapperFindWrapper2;
                            arrayList = arrayList2;
                            i = i2;
                        }
                    } else {
                        str2 = str3;
                    }
                    if (arrayList3 != null) {
                        arrayList2.add(createWrappedGuard(i2, arrayList3, Arrays.asList(createClassGuard(0, objCoerce))));
                    }
                    arrayList = arrayList2;
                    i = i2;
                    wrapperFindWrapper = findWrapper(i, arrayList3 == null ? null : (Wrapper[]) arrayList3.toArray(new Wrapper[arrayList3.size()]), arrayList, objCoerce, str2);
                    if (wrapperFindWrapper != null) {
                        wrapperFindWrapper2 = wrapperFindWrapper;
                        if (wrapperFindWrapper2 == null) {
                            return createMissingWrapper(str, arrayList);
                        }
                        return wrapperFindWrapper2;
                    }
                }
            }
            i2 = i - 1;
            wrapperFindWrapper2 = wrapperFindWrapper;
            arrayList2 = arrayList;
        }
        arrayList = arrayList2;
        if (wrapperFindWrapper2 == null) {
            return createMissingWrapper(str, arrayList);
        }
        return wrapperFindWrapper2;
    }

    protected Wrapper findWrapper(int i, Wrapper[] wrapperArr, List<Guard> list, Object obj, String str) {
        int i2;
        Wrapper[] wrapperArr2;
        List<Guard> list2;
        Wrapper wrapper;
        ReflectionObjectHandler reflectionObjectHandler;
        Object objCoerce = coerce(obj);
        if (objCoerce == null) {
            return null;
        }
        if (objCoerce instanceof Map) {
            Map<?, ?> map = (Map) objCoerce;
            if (map.containsKey(str)) {
                list.add(createMapGuard(i, wrapperArr, str, true));
                return createWrapper(i, wrapperArr, list, MAP_METHOD, new Object[]{str});
            }
            reflectionObjectHandler = this;
            i2 = i;
            wrapper = null;
            wrapperArr2 = wrapperArr;
            list2 = list;
            list2.add(reflectionObjectHandler.createMapGuard(i2, wrapperArr2, str, false));
            if (!reflectionObjectHandler.areMethodsAccessible(map)) {
                return null;
            }
        } else {
            i2 = i;
            wrapperArr2 = wrapperArr;
            list2 = list;
            wrapper = null;
            reflectionObjectHandler = this;
        }
        AccessibleObject accessibleObjectFindMember = reflectionObjectHandler.findMember(objCoerce.getClass(), str);
        return accessibleObjectFindMember == null ? wrapper : reflectionObjectHandler.createWrapper(i2, wrapperArr2, list2, accessibleObjectFindMember, null);
    }

    protected MissingWrapper createMissingWrapper(String str, List<Guard> list) {
        return new MissingWrapper(str, (Guard[]) list.toArray(new Guard[list.size()]));
    }

    protected DotGuard createDotGuard(int i, Object obj, String str) {
        return new DotGuard(str, i, obj);
    }

    protected WrappedGuard createWrappedGuard(int i, List<Wrapper> list, List<Guard> list2) {
        return new WrappedGuard(this, i, list, list2);
    }

    protected NullGuard createNullGuard() {
        return new NullGuard();
    }

    protected DepthGuard createDepthGuard(int i) {
        return new DepthGuard(i);
    }

    protected ClassGuard createClassGuard(int i, Object obj) {
        return new ClassGuard(i, obj);
    }

    protected MapGuard createMapGuard(int i, Wrapper[] wrapperArr, String str, boolean z) {
        return new MapGuard(this, i, str, z, wrapperArr);
    }

    protected Wrapper createWrapper(int i, Wrapper[] wrapperArr, List<? extends Guard> list, AccessibleObject accessibleObject, Object[] objArr) {
        return new ReflectionWrapper(i, wrapperArr, (Guard[]) list.toArray(new Guard[list.size()]), accessibleObject, objArr, this);
    }

    @Override // com.github.mustachejava.reflect.BaseObjectHandler, com.github.mustachejava.ObjectHandler
    public Binding createBinding(String str, TemplateContext templateContext, Code code) {
        return new GuardedBinding(this, str, templateContext, code);
    }
}
