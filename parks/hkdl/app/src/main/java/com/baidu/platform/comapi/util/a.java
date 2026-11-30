package com.baidu.platform.comapi.util;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a {
    public static final a a = new a();
    private final Map<Class<?>, CopyOnWriteArraySet<b>> b = new HashMap();
    private final Map<Class<?>, Object> c = new HashMap();

    /* JADX INFO: renamed from: com.baidu.platform.comapi.util.a$a, reason: collision with other inner class name */
    class RunnableC0126a implements Runnable {
        final /* synthetic */ b a;
        final /* synthetic */ Object b;

        RunnableC0126a(b bVar, Object obj) {
            this.a = bVar;
            this.b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.a(this.a, this.b);
        }
    }

    private class b implements c {
        private final c a;

        @Override // com.baidu.platform.comapi.util.a.c
        public void a(Object obj) {
            this.a.a(obj);
        }

        public boolean equals(Object obj) {
            return this.a.equals(obj);
        }
    }

    public interface c {
        void a(Object obj);
    }

    private a() {
    }

    public static a a() {
        return a;
    }

    public void a(Object obj) {
        CopyOnWriteArraySet<b> copyOnWriteArraySet;
        if (this.b.containsKey(obj.getClass())) {
            synchronized (this) {
                copyOnWriteArraySet = this.b.get(obj.getClass());
            }
            Iterator<b> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                j.a(new RunnableC0126a(it.next(), obj), 0L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(c cVar, Object obj) {
        cVar.a(obj);
    }
}
