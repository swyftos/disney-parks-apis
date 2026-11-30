package xg0;

import com.microblink.blinkcard.entities.recognizers.SignedPayload;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class o4 {
    public static o4 d;
    public d4 a;
    public k6 b;
    public boolean c;

    public static o4 a() {
        if (d == null) {
            d = new o4();
        }
        return d;
    }

    public final void b(int i, tg0.b bVar, SignedPayload signedPayload) {
        if (this.a == null) {
            throw new IllegalStateException("PingManager.setup wasn't called and pingRepository instance is null.");
        }
        int iB = q.b(i);
        if (iB == 0) {
            if (this.c) {
                this.a.d(signedPayload, this.b);
                this.c = false;
                return;
            }
            return;
        }
        if (iB == 1) {
            this.a.d(signedPayload, this.b);
        } else if (iB == 2 && this.c && bVar == tg0.b.SUCCESSFUL) {
            this.a.d(signedPayload, this.b);
            this.c = false;
        }
    }

    public final void c(String str, String str2) {
        List arrayList;
        List arrayList2;
        k6 k6Var = this.b;
        if (k6Var == null) {
            throw new IllegalStateException("PingManager.setup wasn't called and pingExtras instance is null.");
        }
        List list = (List) k6Var.a.get(str);
        String strConcat = str.concat("Time");
        List list2 = (List) k6Var.a.get(strConcat);
        if (list == null || list2 == null) {
            synchronized (d4.class) {
                try {
                    List list3 = (List) k6Var.a.get(str);
                    if (list3 == null || list2 == null) {
                        arrayList = new ArrayList();
                        arrayList2 = new ArrayList();
                        if (k6Var.a.isEmpty()) {
                            k6Var.c = System.currentTimeMillis();
                        }
                        k6Var.a.put(str, arrayList);
                        k6Var.a.put(strConcat, arrayList2);
                    } else {
                        arrayList2 = list2;
                        arrayList = list3;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            list = arrayList;
            list2 = arrayList2;
        }
        list.add(str2);
        list2.add(String.format(Locale.US, "%.2f", Float.valueOf((System.currentTimeMillis() - k6Var.c) / 1000.0f)));
    }
}
