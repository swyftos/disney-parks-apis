package org.mozilla.javascript;

import java.lang.reflect.Member;
import java.util.Iterator;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public abstract class VMBridge {
    static final VMBridge instance = makeInstance();

    protected abstract Context getContext(Object obj);

    protected abstract ClassLoader getCurrentThreadClassLoader();

    protected abstract Object getThreadContextHelper();

    protected abstract boolean isVarArgs(Member member);

    protected abstract void setContext(Object obj, Context context);

    protected abstract boolean tryToMakeAccessible(Object obj);

    private static VMBridge makeInstance() {
        VMBridge vMBridge;
        String[] strArr = {"org.mozilla.javascript.VMBridge_custom", "org.mozilla.javascript.jdk15.VMBridge_jdk15", "org.mozilla.javascript.jdk13.VMBridge_jdk13", "org.mozilla.javascript.jdk11.VMBridge_jdk11"};
        for (int i = 0; i != 4; i++) {
            Class<?> clsClassOrNull = Kit.classOrNull(strArr[i]);
            if (clsClassOrNull != null && (vMBridge = (VMBridge) Kit.newInstanceOrNull(clsClassOrNull)) != null) {
                return vMBridge;
            }
        }
        throw new IllegalStateException("Failed to create VMBridge instance");
    }

    protected Object getInterfaceProxyHelper(ContextFactory contextFactory, Class<?>[] clsArr) {
        throw Context.reportRuntimeError("VMBridge.getInterfaceProxyHelper is not supported");
    }

    protected Object newInterfaceProxy(Object obj, ContextFactory contextFactory, InterfaceAdapter interfaceAdapter, Object obj2, Scriptable scriptable) {
        throw Context.reportRuntimeError("VMBridge.newInterfaceProxy is not supported");
    }

    public Iterator<?> getJavaIterator(Context context, Scriptable scriptable, Object obj) {
        if (obj instanceof Wrapper) {
            Object objUnwrap = ((Wrapper) obj).unwrap();
            if (objUnwrap instanceof Iterator) {
                return (Iterator) objUnwrap;
            }
        }
        return null;
    }
}
