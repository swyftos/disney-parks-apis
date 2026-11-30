package org.chromium.net;

import android.content.Context;
import android.util.Log;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.chromium.net.impl.t0;

/* JADX INFO: loaded from: classes10.dex */
@Instrumented
public abstract class g {
    private static final String b = "g";
    protected final Context a;

    static final class a {
        public g a;
        public t0.d b;

        a() {
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && this.a.equals(((a) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    protected g(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("Context must not be null");
        }
        this.a = context;
    }

    private static boolean a(Context context, t0.d dVar, Set<a> set) {
        int identifier = context.getResources().getIdentifier("CronetProviderClassName", "string", context.getPackageName());
        boolean z = false;
        if (identifier == 0) {
            return false;
        }
        String string = context.getString(identifier);
        if (string != null && !string.equals("com.google.android.gms.net.PlayServicesCronetProvider") && !string.equals("com.google.android.gms.net.GmsCoreCronetProvider") && !string.equals("org.chromium.net.impl.JavaCronetProvider") && !string.equals("org.chromium.net.impl.NativeCronetProvider")) {
            z = true;
            if (!b(context, string, dVar, set, true)) {
                LogInstrumentation.e(b, "Unable to instantiate Cronet implementation class " + string + " that is listed as in the app string resource file under CronetProviderClassName key");
            }
        }
        return z;
    }

    private static boolean b(Context context, String str, t0.d dVar, Set<a> set, boolean z) {
        try {
            Constructor constructor = context.getClassLoader().loadClass(str).asSubclass(g.class).getConstructor(Context.class);
            a aVar = new a();
            aVar.a = (g) constructor.newInstance(context);
            aVar.b = dVar;
            set.add(aVar);
            return true;
        } catch (ClassNotFoundException e) {
            h(str, z, e);
            return false;
        } catch (IllegalAccessException e2) {
            h(str, z, e2);
            return false;
        } catch (InstantiationException e3) {
            h(str, z, e3);
            return false;
        } catch (NoSuchMethodException e4) {
            h(str, z, e4);
            return false;
        } catch (InvocationTargetException e5) {
            h(str, z, e5);
            return false;
        }
    }

    static List<a> d(Context context) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        a(context, t0.d.CRONET_SOURCE_UNSPECIFIED, linkedHashSet);
        t0.d dVar = t0.d.CRONET_SOURCE_PLAY_SERVICES;
        b(context, "com.google.android.gms.net.PlayServicesCronetProvider", dVar, linkedHashSet, false);
        b(context, "com.google.android.gms.net.GmsCoreCronetProvider", dVar, linkedHashSet, false);
        b(context, "org.chromium.net.impl.NativeCronetProvider", t0.d.CRONET_SOURCE_STATICALLY_LINKED, linkedHashSet, false);
        b(context, "org.chromium.net.impl.JavaCronetProvider", t0.d.CRONET_SOURCE_FALLBACK, linkedHashSet, false);
        return Collections.unmodifiableList(new ArrayList(linkedHashSet));
    }

    private static void h(String str, boolean z, Exception exc) {
        if (z) {
            LogInstrumentation.e(b, "Unable to load provider class: " + str, exc);
            return;
        }
        String str2 = b;
        if (Log.isLoggable(str2, 3)) {
            LogInstrumentation.d(str2, "Tried to load " + str + " provider class but it wasn't included in the app classpath");
        }
    }

    public abstract e.a c();

    public abstract String e();

    public abstract String f();

    public abstract boolean g();

    public String toString() {
        return "[class=" + getClass().getName() + ", name=" + e() + ", version=" + f() + ", enabled=" + g() + EADetailsManagerImpl.CLOSING_TOKEN;
    }
}
