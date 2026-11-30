package dg0;

import android.content.Context;
import com.microblink.blinkcard.entities.recognizers.SignedPayload;
import com.microblink.blinkcard.ping.Ping;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class e4 {
    public final f4 a = new f4();
    public final r5 b;
    public final x4 c;

    public e4(Context context) {
        this.b = new r5(context);
        x4 x4Var = new x4("Ping");
        this.c = x4Var;
        x4Var.start();
    }

    public final void a() {
        this.c.b(new Runnable() { // from class: dg0.c4
            @Override // java.lang.Runnable
            public final void run() {
                this.a.c();
            }
        });
    }

    public final void b(SignedPayload signedPayload, l6 l6Var) {
        int i;
        Ping ping = new Ping(signedPayload.a(), signedPayload.b(), signedPayload.c());
        if (signedPayload.d()) {
            HashMap map = new HashMap();
            map.put(AnalyticsAttribute.APPLICATION_PLATFORM_ATTRIBUTE, "Android");
            ping.c(map);
        } else if (!l6Var.a.isEmpty() || !l6Var.b.isEmpty()) {
            HashMap map2 = new HashMap(l6Var.b);
            for (Map.Entry entry : l6Var.a.entrySet()) {
                List list = (List) entry.getValue();
                int i2 = 0;
                List listSubList = list.subList(Math.max(0, list.size() - 20), list.size());
                StringBuilder sb = new StringBuilder();
                int size = listSubList.size();
                while (true) {
                    i = size - 1;
                    if (i2 >= i) {
                        break;
                    }
                    sb.append((String) listSubList.get(i2));
                    sb.append(",");
                    i2++;
                }
                if (size > 0) {
                    sb.append((String) listSubList.get(i));
                }
                map2.put((String) entry.getKey(), sb.toString());
            }
            ping.c(map2);
        }
        try {
            e2 e2VarC = e2.c(this.a.a);
            e2VarC.d().setConnectTimeout(10000);
            e2VarC.e(ping.b());
            if (e2VarC.a() != 201) {
                r5 r5Var = this.b;
                ArrayList arrayListD = r5Var.d();
                arrayListD.add(ping);
                r5Var.e(arrayListD);
            }
        } catch (Exception e) {
            com.microblink.blinkcard.util.b.c(e4.class, e, "Failed to send Ping!", e.getMessage());
            r5 r5Var2 = this.b;
            ArrayList arrayListD2 = r5Var2.d();
            arrayListD2.add(ping);
            r5Var2.e(arrayListD2);
        }
        e(this.b.d());
    }

    public final /* synthetic */ void c() {
        e(this.b.d());
    }

    public final void d(final SignedPayload signedPayload, final l6 l6Var) {
        this.c.b(new Runnable() { // from class: dg0.d4
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b(signedPayload, l6Var);
            }
        });
    }

    public final void e(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        try {
            ArrayList<n3> arrayList2 = new ArrayList();
            int i = 0;
            while (i < arrayList.size()) {
                int i2 = i + 400;
                arrayList2.add(new n3(arrayList.subList(i, Math.min(i2, arrayList.size()))));
                i = i2;
            }
            for (n3 n3Var : arrayList2) {
                if (this.a.a(n3Var).a == 201) {
                    r5 r5Var = this.b;
                    List list = n3Var.a;
                    ArrayList arrayListD = r5Var.d();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayListD.remove((Ping) it.next());
                    }
                    r5Var.e(arrayListD);
                }
            }
        } catch (Exception e) {
            com.microblink.blinkcard.util.b.c(e4.class, e, "Failed to send multi Ping!", e.getMessage());
        }
    }

    public final void finalize() throws Throwable {
        super.finalize();
        this.c.d();
    }
}
