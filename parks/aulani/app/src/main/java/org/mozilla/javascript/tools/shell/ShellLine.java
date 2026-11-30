package org.mozilla.javascript.tools.shell;

import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.Scriptable;

/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class ShellLine {
    public static InputStream getStream(Scriptable scriptable) {
        Class<?> clsClassOrNull;
        ClassLoader classLoader = ShellLine.class.getClassLoader();
        if (classLoader == null) {
            classLoader = ClassLoader.getSystemClassLoader();
        }
        if (classLoader == null || (clsClassOrNull = Kit.classOrNull(classLoader, "jline.ConsoleReader")) == null) {
            return null;
        }
        try {
            Object objNewInstance = clsClassOrNull.getConstructor(new Class[0]).newInstance(new Object[0]);
            clsClassOrNull.getMethod("setBellEnabled", Boolean.TYPE).invoke(objNewInstance, Boolean.FALSE);
            Class<?> clsClassOrNull2 = Kit.classOrNull(classLoader, "jline.Completor");
            clsClassOrNull.getMethod("addCompletor", clsClassOrNull2).invoke(objNewInstance, Proxy.newProxyInstance(classLoader, new Class[]{clsClassOrNull2}, new FlexibleCompletor(clsClassOrNull2, scriptable)));
            return (InputStream) Kit.classOrNull(classLoader, "jline.ConsoleReaderInputStream").getConstructor(clsClassOrNull).newInstance(objNewInstance);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }
}
