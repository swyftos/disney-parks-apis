package com.disney.wdpro.android.mdx.business;

import android.content.Context;
import android.widget.TextView;
import com.google.common.collect.t1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes32.dex */
public class n {
    private final Context context;
    private final Map<TextView, List<m>> rulesMap = t1.t();

    public n(Context context) {
        this.context = context;
    }

    private void b() {
        Iterator<TextView> it = this.rulesMap.keySet().iterator();
        while (it.hasNext()) {
            it.next().setError(null);
        }
    }

    public n a(TextView textView, m mVar) {
        List<m> arrayList = this.rulesMap.get(textView);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.rulesMap.put(textView, arrayList);
        }
        arrayList.add(mVar);
        return this;
    }

    public boolean c() {
        b();
        boolean z = true;
        for (Map.Entry<TextView, List<m>> entry : this.rulesMap.entrySet()) {
            for (m mVar : entry.getValue()) {
                TextView key = entry.getKey();
                if (!mVar.f(key.getText())) {
                    key.setError(com.disney.wdpro.commons.utils.m.a(this.context.getString(mVar.a())));
                    z = false;
                    break;
                }
            }
        }
        return z;
    }
}
