package dg0;

import com.microblink.blinkcard.entities.recognizers.SignedPayload;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public final class p4 {
    public static p4 d;
    public e4 a;
    public l6 b;
    public boolean c;

    public static p4 a() {
        if (d == null) {
            d = new p4();
        }
        return d;
    }

    public final void b(int i, zf0.b bVar, SignedPayload signedPayload) {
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
        } else if (iB == 2 && this.c && bVar == zf0.b.SUCCESSFUL) {
            this.a.d(signedPayload, this.b);
            this.c = false;
        }
    }

    public final void c(String str, String str2) {
        List arrayList;
        List arrayList2;
        l6 l6Var = this.b;
        if (l6Var == null) {
            throw new IllegalStateException("PingManager.setup wasn't called and pingExtras instance is null.");
        }
        List list = (List) l6Var.a.get(str);
        String strConcat = str.concat("Time");
        List list2 = (List) l6Var.a.get(strConcat);
        if (list == null || list2 == null) {
            synchronized (e4.class) {
                try {
                    List list3 = (List) l6Var.a.get(str);
                    if (list3 == null || list2 == null) {
                        arrayList = new ArrayList();
                        arrayList2 = new ArrayList();
                        if (l6Var.a.isEmpty()) {
                            l6Var.c = System.currentTimeMillis();
                        }
                        l6Var.a.put(str, arrayList);
                        l6Var.a.put(strConcat, arrayList2);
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
        list2.add(String.format(Locale.US, ComposeSessionReplayConstants.Formats.FLOAT_TWO_DECIMAL, Float.valueOf((System.currentTimeMillis() - l6Var.c) / 1000.0f)));
    }
}
