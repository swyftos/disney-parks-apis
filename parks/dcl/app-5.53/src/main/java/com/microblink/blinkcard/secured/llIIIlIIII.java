package com.microblink.blinkcard.secured;

import android.content.Context;
import com.microblink.blinkcard.entities.recognizers.SignedPayload;
import com.microblink.blinkcard.ping.Ping;
import com.microblink.blinkcard.util.Log;
import com.twilio.voice.MetricEventConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class llIIIlIIII {
    public final llllIIIIll IlIllIlIIl;
    public final llIlIlllll IllIIIllII;
    public final llIIIllIlI llIIlIlIIl = new llIIIllIlI();

    public llIIIlIIII(Context context) {
        this.IlIllIlIIl = new llllIIIIll(context);
        llIlIlllll llililllll = new llIlIlllll("Ping");
        this.IllIIIllII = llililllll;
        llililllll.start();
    }

    public final void IlIllIlIIl() {
        this.IllIIIllII.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.llIIIlIIII$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.llIIlIlIIl();
            }
        });
    }

    public final void finalize() throws Throwable {
        super.finalize();
        this.IllIIIllII.IllIIIllII();
    }

    public final /* synthetic */ void llIIlIlIIl() {
        llIIlIlIIl(this.IlIllIlIIl.llIIlIlIIl());
    }

    public final void IlIllIlIIl(SignedPayload signedPayload, lllllllIll lllllllill) {
        int i;
        Ping ping = new Ping(signedPayload.getBase64EncodedPayload(), signedPayload.getSignature(), signedPayload.getSignatureVersion());
        if (signedPayload.isEmpty()) {
            HashMap map = new HashMap();
            map.put("platform", "Android");
            ping.llIIlIlIIl(map);
        } else if (!lllllllill.llIIlIlIIl.isEmpty() || !lllllllill.IlIllIlIIl.isEmpty()) {
            HashMap map2 = new HashMap(lllllllill.IlIllIlIIl);
            for (Map.Entry entry : lllllllill.llIIlIlIIl.entrySet()) {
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
            ping.llIIlIlIIl(map2);
        }
        try {
            IllIllllII illIllllIILlIIlIlIIl = IllIllllII.llIIlIlIIl(this.llIIlIlIIl.llIIlIlIIl);
            illIllllIILlIIlIlIIl.llIIlIlIIl().setConnectTimeout(10000);
            illIllllIILlIIlIlIIl.llIIlIlIIl(ping.llIIlIlIIl());
            if (illIllllIILlIIlIlIIl.IlIllIlIIl() != 201) {
                llllIIIIll lllliiiill = this.IlIllIlIIl;
                ArrayList arrayListLlIIlIlIIl = lllliiiill.llIIlIlIIl();
                arrayListLlIIlIlIIl.add(ping);
                lllliiiill.llIIlIlIIl(arrayListLlIIlIlIIl);
            }
        } catch (Exception e) {
            Log.e(llIIIlIIII.class, e, "Failed to send Ping!", e.getMessage());
            llllIIIIll lllliiiill2 = this.IlIllIlIIl;
            ArrayList arrayListLlIIlIlIIl2 = lllliiiill2.llIIlIlIIl();
            arrayListLlIIlIlIIl2.add(ping);
            lllliiiill2.llIIlIlIIl(arrayListLlIIlIlIIl2);
        }
        llIIlIlIIl(this.IlIllIlIIl.llIIlIlIIl());
    }

    public final void llIIlIlIIl(final SignedPayload signedPayload, final lllllllIll lllllllill) {
        this.IllIIIllII.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.llIIIlIIII$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.IlIllIlIIl(signedPayload, lllllllill);
            }
        });
    }

    public final void llIIlIlIIl(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        try {
            ArrayList<lIlIlIIIII> arrayList2 = new ArrayList();
            int i = 0;
            while (i < arrayList.size()) {
                int i2 = i + MetricEventConstants.ThresholdsValue.MAX_RTT_THRESHOLD;
                arrayList2.add(new lIlIlIIIII(arrayList.subList(i, Math.min(i2, arrayList.size()))));
                i = i2;
            }
            for (lIlIlIIIII lililiiiii : arrayList2) {
                if (this.llIIlIlIIl.llIIlIlIIl(lililiiiii).llIIlIlIIl == 201) {
                    llllIIIIll lllliiiill = this.IlIllIlIIl;
                    List list = lililiiiii.llIIlIlIIl;
                    ArrayList arrayListLlIIlIlIIl = lllliiiill.llIIlIlIIl();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayListLlIIlIlIIl.remove((Ping) it.next());
                    }
                    lllliiiill.llIIlIlIIl(arrayListLlIIlIlIIl);
                }
            }
        } catch (Exception e) {
            Log.e(llIIIlIIII.class, e, "Failed to send multi Ping!", e.getMessage());
        }
    }
}
