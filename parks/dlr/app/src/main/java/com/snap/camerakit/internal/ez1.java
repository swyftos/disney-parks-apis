package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.ReflectionFactoryImpl;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ez1 {
    public static final ej2 a;

    static {
        ej2 ej2Var;
        try {
            ej2Var = (ej2) ReflectionFactoryImpl.class.newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
            ej2Var = null;
        }
        if (ej2Var == null) {
            ej2Var = new ej2();
        }
        a = ej2Var;
    }

    public static qf5 a(iw2 iw2Var) {
        ej2 ej2Var = a;
        bi5 bi5VarB = b(Consumer.class);
        List listSingletonList = Collections.singletonList(iw2Var);
        ej2Var.getClass();
        return new qf5(bi5VarB, listSingletonList);
    }

    public static bi5 b(Class cls) {
        a.getClass();
        return new bi5(cls);
    }

    public static qf5 c(Class cls) {
        ej2 ej2Var = a;
        bi5 bi5VarB = b(cls);
        List list = Collections.EMPTY_LIST;
        ej2Var.getClass();
        return new qf5(bi5VarB, list);
    }
}
