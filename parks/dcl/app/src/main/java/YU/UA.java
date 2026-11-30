package YU;

import Flb.Mmh;
import KtM.GED.LNc.Tqe;
import android.content.Context;
import android.content.SharedPreferences;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class UA {
    private static final UA ASkEYG = new UA();
    public static int NTX = 6216;
    public static int ZZf = 1999;
    private Context VpZAan = null;
    private Mmh VMBrVf = new AtomicReference();
    private AtomicReference qDVSIQ = new AtomicReference();

    class AF implements Runnable {
        final /* synthetic */ Tqe qwaaue;

        AF(UA ua) {
            this.qwaaue = ua;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.qwaaue.AhkXRG();
        }
    }

    class Uq implements Runnable {
        Uq() {
        }

        @Override // java.lang.Runnable
        public void run() {
            UA.this.xbcaTu();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AhkXRG() {
        int i;
        int i2;
        String strZw = CircleProgressBar.zw("J`q|B[hJV@c~eLG");
        String strZw2 = CircleProgressBar.zw("Pkv{DH@BXHNx&GC@B\\");
        if ((ZZf ^ 1999) == 0) {
            O.i(strZw, strZw2, new Throwable[0]);
            UrexrV();
            return;
        }
        while (true) {
            int i3 = ZZf;
            int i4 = i3 + 13;
            if (i4 != 68) {
                if (i4 == 70) {
                    ZZf = ((ZZf * 5) + i3) % 86;
                } else if (i4 != 74) {
                    if (i4 != 201) {
                    }
                }
                do {
                    ZZf = ((ZZf ^ 3441) % 55) + i3;
                } while ((NTX ^ 6216) == 0);
                do {
                    i2 = NTX;
                } while (i2 + 78 != 56);
                while (true) {
                    NTX = (NTX >> 100) + i2;
                }
            } else {
                ZZf = ((i3 * 32) ^ 4325) >> 16;
                if ((NTX ^ 6216) != 0) {
                    while (true) {
                        i = NTX;
                        int i5 = i + 65;
                        if (i5 != 83) {
                            if (i5 == 95) {
                                break;
                            } else if (i5 == 175) {
                                NTX = ((i % 24) >> 22) % 20;
                            }
                        }
                        NTX = ((NTX ^ 2557) + i) * 31;
                    }
                    NTX = ((i ^ 1549) * 45) + i;
                }
            }
            ZZf = (ZZf + i3) * 98;
            ZZf = ((ZZf * 5) + i3) % 86;
            do {
                ZZf = ((ZZf ^ 3441) % 55) + i3;
            } while ((NTX ^ 6216) == 0);
            do {
                i2 = NTX;
            } while (i2 + 78 != 56);
            while (true) {
                NTX = (NTX >> 100) + i2;
            }
        }
    }

    /* JADX INFO: Infinite loop detected, blocks: 29, insns: 0 */
    private synchronized void UrexrV() {
        int i;
        try {
            Context context = this.VpZAan;
            if (context != null) {
                SharedPreferences sharedPreferences = context.getSharedPreferences(CircleProgressBar.zw("zjr!LBMFCH\u000e}iPOBD\u0017HEK[YIW_SJE"), 0);
                this.VMBrVf.set(sharedPreferences.getString(CircleProgressBar.zw("j`q|B[sOCUA"), null));
                this.qDVSIQ.set(sharedPreferences.getString(CircleProgressBar.zw("jv@|DNBJN"), null));
                return;
            }
            String strZw = CircleProgressBar.zw("J`q|B[hJV@c~eLG");
            if (ZZf > 1998) {
                O.w(strZw, CircleProgressBar.zw("uj~kiHXJ\u0018\u0001cphPG[^\u0019QD\u000eSIW^"), new Throwable[0]);
                return;
            }
            while (true) {
                int i2 = ZZf;
                int i3 = i2 + 26;
                if (i3 == 22) {
                    while (true) {
                        ZZf = (ZZf * 4650) >> OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
                    }
                } else if (i3 != 156) {
                    if (i3 == 238) {
                        ZZf = (i2 + i2) % 63;
                        break;
                    }
                } else {
                    break;
                }
            }
            do {
                ZZf = (ZZf % 106) >> 16;
            } while ((NTX ^ 6216) == 0);
            while (true) {
                i = NTX;
                int i4 = i + 65;
                if (i4 != 27) {
                    if (i4 == 114) {
                        NTX = (NTX + i) % OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
                        break;
                    }
                } else {
                    break;
                }
            }
            while (true) {
                NTX = ((NTX % 123) + i) ^ 3415;
                NTX = (NTX + i) % OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static UA getInstance() {
        return ASkEYG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void xbcaTu() {
        Context context = this.VpZAan;
        if (context == null) {
            O.w(CircleProgressBar.zw("J`q|B[hJV@c~eLG"), CircleProgressBar.zw("jdijiHXJ\u0018\u0001cphPG[^\u0019QD\u000eSIW^"), new Throwable[0]);
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(CircleProgressBar.zw("zjr!LBMFCH\u000e}iPOBD\u0017HEK[YIW_SJE"), 0).edit();
        editorEdit.putString(CircleProgressBar.zw("j`q|B[sOCUA"), (String) this.VMBrVf.get());
        editorEdit.putString(CircleProgressBar.zw("jv@|DNBJN"), (String) this.qDVSIQ.get());
        editorEdit.commit();
    }

    public String get() {
        return (String) this.VMBrVf.get();
    }

    public synchronized String getLastSSHash() {
        Context context = this.VpZAan;
        if (context == null) {
            O.w(CircleProgressBar.zw("J`q|B[hJV@c~eLG"), CircleProgressBar.zw("~`kCLZXxqiAln\u001e\u0002`EWLRVI\u001cRA\u0011^ZZY"), new Throwable[0]);
            return "";
        }
        String string = context.getSharedPreferences(CircleProgressBar.zw("zjr!LBMFCH\u000e}iPOBD\u0017HEK[YIW_SJE"), 0).getString(CircleProgressBar.zw("jv@gLZD"), null);
        if (string == null) {
            string = "";
        }
        return string;
    }

    public String getPoWResponse() {
        Context context = this.VpZAan;
        if (context == null) {
            O.w(CircleProgressBar.zw("J`q|B[hJV@c~eLG"), CircleProgressBar.zw("~`k_B~~NQQOquA\u0018\u0003iVVCKEH\u001b[B\u0010ACYX"), new Throwable[0]);
            return "";
        }
        String string = context.getSharedPreferences(CircleProgressBar.zw("zjr!LBMFCH\u000e}iPOBD\u0017HEK[YIW_SJE"), 0).getString(CircleProgressBar.zw("ijhP_L_[MOSz"), null);
        return string != null ? string : "";
    }

    public String getServerSignal() {
        return this.qDVSIQ.get() != null ? (String) this.qDVSIQ.get() : "";
    }

    public final void initialize(Context context) {
        this.VpZAan = context;
        new Thread(new AF(this)).start();
    }

    public boolean isValid() {
        return this.VMBrVf.get() != null;
    }

    public void put(String str, String str2) {
        this.VMBrVf.set(str);
        this.qDVSIQ.set(str2);
        new Thread(new Uq()).start();
    }

    public synchronized void savePoWResponse(String str) {
        Context context = this.VpZAan;
        if (context == null) {
            O.w(CircleProgressBar.zw("J`q|B[hJV@c~eLG"), CircleProgressBar.zw("jdij}F{yGRPphWG\u0019\nzWYZXDO\u0012XC\u000fX@X_"), new Throwable[0]);
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(CircleProgressBar.zw("zjr!LBMFCH\u000e}iPOBD\u0017HEK[YIW_SJE"), 0).edit();
        editorEdit.putString(CircleProgressBar.zw("ijhP_L_[MOSz"), str);
        editorEdit.commit();
    }

    public synchronized void saveSSHash(String str) {
        Context context = this.VpZAan;
        if (context == null) {
            O.w(CircleProgressBar.zw("J`q|B[hJV@c~eLG"), CircleProgressBar.zw("jdij~zdJQI\u001a?EKLWOAL\u0017GN\u001cUG]\\"), new Throwable[0]);
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(CircleProgressBar.zw("zjr!LBMFCH\u000e}iPOBD\u0017HEK[YIW_SJE"), 0).edit();
        editorEdit.putString(CircleProgressBar.zw("jv@gLZD"), str);
        editorEdit.commit();
    }
}
