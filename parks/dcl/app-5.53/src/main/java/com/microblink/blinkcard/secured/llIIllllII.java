package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.entities.recognizers.SignedPayload;
import com.microblink.blinkcard.recognition.RecognitionSuccessType;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class llIIllllII {
    public static llIIllllII llIIIlllll;
    public lllllllIll IlIllIlIIl;
    public boolean IllIIIllII;
    public llIIIlIIII llIIlIlIIl;

    public static llIIllllII llIIlIlIIl() {
        if (llIIIlllll == null) {
            llIIIlllll = new llIIllllII();
        }
        return llIIIlllll;
    }

    public final void llIIlIlIIl(int i, RecognitionSuccessType recognitionSuccessType, SignedPayload signedPayload) {
        if (this.llIIlIlIIl != null) {
            int iLlIIlIlIIl = IIIlIllllI.llIIlIlIIl(i);
            if (iLlIIlIlIIl == 0) {
                if (this.IllIIIllII) {
                    this.llIIlIlIIl.llIIlIlIIl(signedPayload, this.IlIllIlIIl);
                    this.IllIIIllII = false;
                    return;
                }
                return;
            }
            if (iLlIIlIlIIl != 1) {
                if (iLlIIlIlIIl == 2 && this.IllIIIllII && recognitionSuccessType == RecognitionSuccessType.SUCCESSFUL) {
                    this.llIIlIlIIl.llIIlIlIIl(signedPayload, this.IlIllIlIIl);
                    this.IllIIIllII = false;
                    return;
                }
                return;
            }
            this.llIIlIlIIl.llIIlIlIIl(signedPayload, this.IlIllIlIIl);
            return;
        }
        throw new IllegalStateException("PingManager.setup wasn't called and pingRepository instance is null.");
    }

    public final void llIIlIlIIl(String str, String str2) {
        List arrayList;
        List arrayList2;
        lllllllIll lllllllill = this.IlIllIlIIl;
        if (lllllllill != null) {
            List list = (List) lllllllill.llIIlIlIIl.get(str);
            String strConcat = str.concat("Time");
            List list2 = (List) lllllllill.llIIlIlIIl.get(strConcat);
            if (list == null || list2 == null) {
                synchronized (llIIIlIIII.class) {
                    try {
                        List list3 = (List) lllllllill.llIIlIlIIl.get(str);
                        if (list3 == null || list2 == null) {
                            arrayList = new ArrayList();
                            arrayList2 = new ArrayList();
                            if (lllllllill.llIIlIlIIl.isEmpty()) {
                                lllllllill.IllIIIllII = System.currentTimeMillis();
                            }
                            lllllllill.llIIlIlIIl.put(str, arrayList);
                            lllllllill.llIIlIlIIl.put(strConcat, arrayList2);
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
            list2.add(String.format(Locale.US, "%.2f", Float.valueOf((System.currentTimeMillis() - lllllllill.IllIIIllII) / 1000.0f)));
            return;
        }
        throw new IllegalStateException("PingManager.setup wasn't called and pingExtras instance is null.");
    }
}
