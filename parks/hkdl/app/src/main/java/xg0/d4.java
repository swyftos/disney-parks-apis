package xg0;

import android.content.Context;
import com.microblink.blinkcard.entities.recognizers.SignedPayload;
import com.microblink.blinkcard.ping.Ping;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class d4 {
    public final e4 a = new e4();
    public final q5 b;
    public final w4 c;

    public d4(Context context) {
        this.b = new q5(context);
        w4 w4Var = new w4("Ping");
        this.c = w4Var;
        w4Var.start();
    }

    public final void a() {
        this.c.b(new Runnable() { // from class: xg0.c4
            @Override // java.lang.Runnable
            public final void run() {
                this.a.c();
            }
        });
    }

    public final void b(SignedPayload signedPayload, k6 k6Var) {
        int i;
        Ping ping = new Ping(signedPayload.a(), signedPayload.b(), signedPayload.c());
        if (signedPayload.d()) {
            HashMap map = new HashMap();
            map.put("platform", "Android");
            ping.c(map);
        } else if (!k6Var.a.isEmpty() || !k6Var.b.isEmpty()) {
            HashMap map2 = new HashMap(k6Var.b);
            for (Map.Entry entry : k6Var.a.entrySet()) {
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
            d2 d2VarD = d2.d(this.a.a);
            d2VarD.c().setConnectTimeout(10000);
            d2VarD.e(ping.b());
            if (d2VarD.a() != 201) {
                q5 q5Var = this.b;
                ArrayList arrayListD = q5Var.d();
                arrayListD.add(ping);
                q5Var.e(arrayListD);
            }
        } catch (Exception e) {
            zg0.e.c(d4.class, e, "Failed to send Ping!", e.getMessage());
            q5 q5Var2 = this.b;
            ArrayList arrayListD2 = q5Var2.d();
            arrayListD2.add(ping);
            q5Var2.e(arrayListD2);
        }
        e(this.b.d());
    }

    public final /* synthetic */ void c() {
        e(this.b.d());
    }

    public final void d(final SignedPayload signedPayload, final k6 k6Var) {
        this.c.b(new Runnable() { // from class: xg0.b4
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b(signedPayload, k6Var);
            }
        });
    }

    public final void e(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        try {
            ArrayList<m3> arrayList2 = new ArrayList();
            int i = 0;
            while (i < arrayList.size()) {
                int i2 = i + 400;
                arrayList2.add(new m3(arrayList.subList(i, Math.min(i2, arrayList.size()))));
                i = i2;
            }
            for (m3 m3Var : arrayList2) {
                if (this.a.a(m3Var).a == 201) {
                    q5 q5Var = this.b;
                    List list = m3Var.a;
                    ArrayList arrayListD = q5Var.d();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayListD.remove((Ping) it.next());
                    }
                    q5Var.e(arrayListD);
                }
            }
        } catch (Exception e) {
            zg0.e.c(d4.class, e, "Failed to send multi Ping!", e.getMessage());
        }
    }

    public final void finalize() throws Throwable {
        super.finalize();
        this.c.d();
    }
}
