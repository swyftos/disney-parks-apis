package org.slf4j.helpers;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.Logger;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class n implements gq0.a {
    volatile boolean a = false;
    final Map<String, m> b = new ConcurrentHashMap();
    final LinkedBlockingQueue<hq0.d> c = new LinkedBlockingQueue<>();

    @Override // gq0.a
    public synchronized Logger a(String str) {
        m mVar;
        mVar = this.b.get(str);
        if (mVar == null) {
            mVar = new m(str, this.c, this.a);
            this.b.put(str, mVar);
        }
        return mVar;
    }

    public void b() {
        this.b.clear();
        this.c.clear();
    }

    public LinkedBlockingQueue<hq0.d> c() {
        return this.c;
    }

    public List<m> d() {
        return new ArrayList(this.b.values());
    }

    public void e() {
        this.a = true;
    }
}
