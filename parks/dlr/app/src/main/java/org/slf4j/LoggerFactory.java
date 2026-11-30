package org.slf4j;

import hq0.d;
import iq0.b;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.helpers.i;
import org.slf4j.helpers.l;
import org.slf4j.helpers.m;
import org.slf4j.helpers.o;
import org.slf4j.helpers.q;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public final class LoggerFactory {
    static volatile int a;
    static volatile b e;
    static final o b = new o();
    static final i c = new i();
    static boolean d = q.d("slf4j.detectLoggerNameMismatch");
    private static final String[] f = {"2.0"};

    private LoggerFactory() {
    }

    private static final void b() {
        try {
            List<b> listI = i();
            w(listI);
            if (listI == null || listI.isEmpty()) {
                a = 4;
                l.i("No SLF4J providers were found.");
                l.i("Defaulting to no-operation (NOP) logger implementation");
                l.i("See https://www.slf4j.org/codes.html#noProviders for further details.");
                v(h());
            } else {
                e = listI.get(0);
                c();
                e.initialize();
                a = 3;
                u(listI);
            }
            r();
        } catch (Exception e2) {
            g(e2);
            throw new IllegalStateException("Unexpected initialization failure", e2);
        }
    }

    private static void c() {
        iq0.a aVarB = e.b();
        if (aVarB != null) {
            a.a(aVarB);
        }
    }

    private static void d(d dVar, int i) {
        if (dVar.c().i()) {
            e(i);
        } else {
            if (dVar.c().j()) {
                return;
            }
            f();
        }
    }

    private static void e(int i) {
        l.i("A number (" + i + ") of logging calls during the initialization phase have been intercepted and are");
        l.i("now being replayed. These are subject to the filtering rules of the underlying logging system.");
        l.i("See also https://www.slf4j.org/codes.html#replay");
    }

    private static void f() {
        l.i("The following set of substitute loggers may have been accessed");
        l.i("during the initialization phase. Logging calls during this");
        l.i("phase were not honored. However, subsequent logging calls to these");
        l.i("loggers will work as normally expected.");
        l.i("See also https://www.slf4j.org/codes.html#substituteLogger");
    }

    static void g(Throwable th) {
        a = 2;
        l.c("Failed to instantiate SLF4J LoggerFactory", th);
    }

    public static Logger getLogger(String str) {
        return k().a(str);
    }

    static Set<URL> h() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            ClassLoader classLoader = LoggerFactory.class.getClassLoader();
            Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources("org/slf4j/impl/StaticLoggerBinder.class") : classLoader.getResources("org/slf4j/impl/StaticLoggerBinder.class");
            while (systemResources.hasMoreElements()) {
                linkedHashSet.add(systemResources.nextElement());
            }
            return linkedHashSet;
        } catch (IOException e2) {
            l.c("Error getting resources from path", e2);
            return linkedHashSet;
        }
    }

    static List<b> i() {
        ArrayList arrayList = new ArrayList();
        ClassLoader classLoader = LoggerFactory.class.getClassLoader();
        b bVarO = o(classLoader);
        if (bVarO != null) {
            arrayList.add(bVarO);
            return arrayList;
        }
        Iterator<b> it = m(classLoader).iterator();
        while (it.hasNext()) {
            x(arrayList, it);
        }
        return arrayList;
    }

    private static void j() {
        o oVar = b;
        synchronized (oVar) {
            try {
                oVar.d().e();
                for (m mVar : oVar.d().d()) {
                    mVar.m(getLogger(mVar.getName()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static gq0.a k() {
        return l().a();
    }

    static b l() {
        if (a == 0) {
            synchronized (LoggerFactory.class) {
                try {
                    if (a == 0) {
                        a = 1;
                        q();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        int i = a;
        if (i == 1) {
            return b;
        }
        if (i == 2) {
            throw new IllegalStateException("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also https://www.slf4j.org/codes.html#unsuccessfulInit");
        }
        if (i == 3) {
            return e;
        }
        if (i == 4) {
            return c;
        }
        throw new IllegalStateException("Unreachable code");
    }

    private static ServiceLoader<b> m(final ClassLoader classLoader) {
        return System.getSecurityManager() == null ? ServiceLoader.load(b.class, classLoader) : (ServiceLoader) AccessController.doPrivileged(new PrivilegedAction() { // from class: gq0.c
            @Override // java.security.PrivilegedAction
            public final Object run() {
                return ServiceLoader.load(iq0.b.class, classLoader);
            }
        });
    }

    private static boolean n(List<b> list) {
        return list.size() > 1;
    }

    static b o(ClassLoader classLoader) {
        String property = System.getProperty("slf4j.provider");
        if (property != null && !property.isEmpty()) {
            try {
                l.f(String.format("Attempting to load provider \"%s\" specified via \"%s\" system property", property, "slf4j.provider"));
                return (b) classLoader.loadClass(property).getConstructor(null).newInstance(null);
            } catch (ClassCastException e2) {
                l.c(String.format("Specified SLF4JServiceProvider (%s) does not implement SLF4JServiceProvider interface", property), e2);
                return null;
            } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e3) {
                l.c(String.format("Failed to instantiate the specified SLF4JServiceProvider (%s)", property), e3);
            }
        }
        return null;
    }

    private static boolean p(Class<?> cls, Class<?> cls2) {
        return !cls2.isAssignableFrom(cls);
    }

    private static final void q() {
        b();
        if (a == 3) {
            y();
        }
    }

    private static void r() {
        j();
        s();
        b.d().b();
    }

    private static void s() {
        LinkedBlockingQueue<d> linkedBlockingQueueC = b.d().c();
        int size = linkedBlockingQueueC.size();
        ArrayList<d> arrayList = new ArrayList(128);
        int i = 0;
        while (linkedBlockingQueueC.drainTo(arrayList, 128) != 0) {
            for (d dVar : arrayList) {
                t(dVar);
                int i2 = i + 1;
                if (i == 0) {
                    d(dVar, size);
                }
                i = i2;
            }
            arrayList.clear();
        }
    }

    private static void t(d dVar) {
        if (dVar == null) {
            return;
        }
        m mVarC = dVar.c();
        String name = mVarC.getName();
        if (mVarC.k()) {
            throw new IllegalStateException("Delegate logger cannot be null at this state.");
        }
        if (mVarC.j()) {
            return;
        }
        if (!mVarC.i()) {
            l.i(name);
        } else if (mVarC.c(dVar.b())) {
            mVarC.l(dVar);
        }
    }

    private static void u(List<b> list) {
        if (list.isEmpty()) {
            throw new IllegalStateException("No providers were found which is impossible after successful initialization.");
        }
        if (n(list)) {
            l.f("Actual provider is of type [" + list.get(0) + "]");
            return;
        }
        l.a("Connected with provider of type [" + list.get(0).getClass().getName() + "]");
    }

    private static void v(Set<URL> set) {
        if (set.isEmpty()) {
            return;
        }
        l.i("Class path contains SLF4J bindings targeting slf4j-api versions 1.7.x or earlier.");
        Iterator<URL> it = set.iterator();
        while (it.hasNext()) {
            l.i("Ignoring binding found at [" + it.next() + "]");
        }
        l.i("See https://www.slf4j.org/codes.html#ignoredBindings for an explanation.");
    }

    private static void w(List<b> list) {
        if (n(list)) {
            l.i("Class path contains multiple SLF4J providers.");
            Iterator<b> it = list.iterator();
            while (it.hasNext()) {
                l.i("Found provider [" + it.next() + "]");
            }
            l.i("See https://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }

    private static void x(List<b> list, Iterator<b> it) {
        try {
            list.add(it.next());
        } catch (ServiceConfigurationError e2) {
            l.b("A service provider failed to instantiate:\n" + e2.getMessage());
        }
    }

    private static final void y() {
        try {
            String strC = e.c();
            boolean z = false;
            for (String str : f) {
                if (strC.startsWith(str)) {
                    z = true;
                }
            }
            if (z) {
                return;
            }
            l.i("The requested version " + strC + " by your slf4j provider is not compatible with " + Arrays.asList(f).toString());
            l.i("See https://www.slf4j.org/codes.html#version_mismatch for further details.");
        } catch (Throwable th) {
            l.c("Unexpected problem occurred during version sanity check", th);
        }
    }

    public static Logger getLogger(Class<?> cls) {
        Class<?> clsA;
        Logger logger = getLogger(cls.getName());
        if (d && (clsA = q.a()) != null && p(cls, clsA)) {
            l.i(String.format("Detected logger name mismatch. Given name: \"%s\"; computed name: \"%s\".", logger.getName(), clsA.getName()));
            l.i("See https://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
        }
        return logger;
    }
}
