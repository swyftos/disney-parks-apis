package p000;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.assaabloy.mobilekeys.api.EventReceiver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖϖχϖϖϖχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0591 {

    /* JADX INFO: renamed from: пп043F043F043Fпп, reason: contains not printable characters */
    private static C0591 f2688043F043F043F;

    /* JADX INFO: renamed from: п043F043F043F043Fпп, reason: contains not printable characters */
    private final Handler f2690043F043F043F043F;

    /* JADX INFO: renamed from: п043F043Fп043Fпп, reason: contains not printable characters */
    private static final Logger f2686043F043F043F = LoggerFactory.getLogger((Class<?>) C0591.class);

    /* JADX INFO: renamed from: ппп043F043Fпп, reason: contains not printable characters */
    private static final Object f2689043F043F = new Object();

    /* JADX INFO: renamed from: п043Fп043F043Fпп, reason: contains not printable characters */
    private static final Map<Class<?>, Set<EventReceiver>> f2687043F043F043F = new HashMap();

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖϖχϖϖϖχ$ϖϖϖχϖϖχ, reason: contains not printable characters */
    public private static class C0592 {

        /* JADX INFO: renamed from: п043Fппп043Fп, reason: contains not printable characters */
        public Object f2692043F043F;

        private C0592() {
        }
    }

    private C0591(Context context) {
        this.f2690043F043F043F043F = new Handler(context.getMainLooper()) { // from class: νεββρλνλοϕγώγθθ.ϖϖχϖϖϖχ.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (C0591.this.m2271040A((C0592) message.obj)) {
                    return;
                }
                super.handleMessage(message);
            }
        };
    }

    /* JADX INFO: renamed from: Њ040AЊЊЊ040AЊ, reason: contains not printable characters */
    public static C0591 m2270040A040A(Context context) {
        C0591 c0591;
        synchronized (f2689043F043F) {
            if (f2688043F043F043F == null) {
                f2688043F043F043F = new C0591(context.getApplicationContext());
            }
            c0591 = f2688043F043F043F;
        }
        return c0591;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ЊЊЊЊЊ040AЊ, reason: contains not printable characters */
    public boolean m2271040A(C0592 c0592) {
        boolean z;
        Map<Class<?>, Set<EventReceiver>> map = f2687043F043F043F;
        synchronized (map) {
            Set<EventReceiver> set = map.get(c0592.f2692043F043F.getClass());
            z = false;
            if (set != null && !set.isEmpty()) {
                ArrayList arrayList = new ArrayList(set);
                c0592.f2692043F043F.getClass().getSimpleName();
                Integer.valueOf(map.size());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((EventReceiver) it.next()).onEvent(c0592.f2692043F043F);
                    z = true;
                }
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: Њ040A040AЊЊ040AЊ, reason: contains not printable characters */
    public void m2272040A040A040A(Object obj) {
        Map<Class<?>, Set<EventReceiver>> map = f2687043F043F043F;
        synchronized (map) {
            if (map.get(obj.getClass()) != null) {
                C0592 c0592 = new C0592();
                c0592.f2692043F043F = obj;
                this.f2690043F043F043F043F.sendMessage(this.f2690043F043F043F043F.obtainMessage(0, c0592));
            }
        }
    }

    /* JADX INFO: renamed from: ЊЊ040AЊЊ040AЊ, reason: contains not printable characters */
    public void m2273040A040A(EventReceiver eventReceiver, Class<?> cls) {
        Map<Class<?>, Set<EventReceiver>> map = f2687043F043F043F;
        synchronized (map) {
            Set<EventReceiver> hashSet = map.get(cls);
            if (hashSet == null) {
                hashSet = new HashSet<>();
                map.put(cls, hashSet);
            }
            hashSet.add(eventReceiver);
        }
    }

    /* JADX INFO: renamed from: ЊЊЊ040AЊ040AЊ, reason: contains not printable characters */
    public void m2274040A040A(EventReceiver eventReceiver, Class<?> cls) {
        Map<Class<?>, Set<EventReceiver>> map = f2687043F043F043F;
        synchronized (map) {
            Set<EventReceiver> set = map.get(cls);
            if (set != null) {
                set.remove(eventReceiver);
                if (set.isEmpty()) {
                    map.remove(cls);
                }
            }
        }
    }
}
