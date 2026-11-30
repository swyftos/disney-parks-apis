package com.disney.wdpro.reservations_linking_ui.model.rules;

import android.widget.TextView;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes26.dex */
public class f {
    List<String> mErrorMessages;
    Map<TextView, List<e>> mRulesMap;

    public f() {
        this.mErrorMessages = q1.i();
        this.mRulesMap = t1.t();
    }

    private void b() {
        Iterator<TextView> it = this.mRulesMap.keySet().iterator();
        while (it.hasNext()) {
            it.next().setError(null);
        }
        this.mErrorMessages.clear();
    }

    public f a(TextView textView, e eVar) {
        List<e> arrayList = this.mRulesMap.get(textView);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.mRulesMap.put(textView, arrayList);
        }
        arrayList.add(eVar);
        return this;
    }

    public boolean c() {
        b();
        boolean z = true;
        for (Map.Entry<TextView, List<e>> entry : this.mRulesMap.entrySet()) {
            for (e eVar : entry.getValue()) {
                if (!eVar.f(entry.getKey())) {
                    this.mErrorMessages.add(eVar.a());
                    z = false;
                    break;
                }
            }
        }
        return z;
    }

    @Deprecated
    public f(List<String> list) {
        this.mRulesMap = t1.t();
        this.mErrorMessages = list;
    }
}
