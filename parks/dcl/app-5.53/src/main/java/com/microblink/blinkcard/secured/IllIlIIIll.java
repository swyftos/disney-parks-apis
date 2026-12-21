package com.microblink.blinkcard.secured;

import android.content.Context;
import android.webkit.URLUtil;
import com.microblink.blinkcard.licence.LicenceManager;
import com.microblink.blinkcard.licence.exception.LicenceLockedException;
import com.microblink.blinkcard.licence.exception.RemoteLicenceCheckException;
import com.microblink.blinkcard.recognition.Right;
import com.microblink.blinkcard.recognition.RightsManager;
import com.microblink.blinkcard.settings.NativeLibraryInfo;
import com.microblink.blinkcard.util.Log;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IllIlIIIll implements lIlIIIIIll {
    public final lIIIIIllll IlIllIlIIl = new lIIIIIllll();
    public lllIIIlIlI IllIIIllII;
    public final llIlIlllll llIIIlllll;

    public IllIlIIIll() {
        llIlIlllll llililllll = new llIlIlllll("Baltazar");
        this.llIIIlllll = llililllll;
        llililllll.start();
    }

    @Override // com.microblink.blinkcard.secured.lIlIIIIIll
    public final void llIIlIlIIl(Context context) {
        if (this.IllIIIllII == null) {
            this.IllIIIllII = new lllIIIlIlI(context);
        }
        boolean zLlIIlIlIIl = true;
        if (!llIIlIlIIl(0) || !llIIlIlIIl(this.IllIIIllII.llIIlIlIIl.getString("com.microblink.blinkcard.baltazar.preferences.lastServerResponse", null)).llIIlIlIIl) {
            zLlIIlIlIIl = llIIlIlIIl(context, true);
        }
        if (!zLlIIlIlIIl) {
            throw new LicenceLockedException();
        }
    }

    @Override // com.microblink.blinkcard.secured.lIlIIIIIll
    public final void llIIlIlIIl(String str, Context context) {
        if (this.IllIIIllII == null) {
            this.IllIIIllII = new lllIIIlIlI(context);
        }
        if (str != null && RightsManager.llIIlIlIIl(Right.ALLOW_BALTAZAR_PROXY)) {
            lIIIIIllll liiiiillll = this.IlIllIlIIl;
            if (URLUtil.isHttpsUrl(str)) {
                StringBuilder sb = new StringBuilder(str);
                if (sb.charAt(sb.length() - 1) != '/') {
                    sb.append('/');
                }
                sb.append("api/v2/status/check");
                liiiiillll.llIIlIlIIl = sb.toString();
            } else {
                throw new IllegalArgumentException("Baltazar proxy URL must use HTTPS protocol.");
            }
        }
        if (llIIlIlIIl(3)) {
            Log.d("Baltazar", "using baltazar cache", new Object[0]);
            int i = llIIlIlIIl(this.IllIIIllII.llIIlIlIIl.getString("com.microblink.blinkcard.baltazar.preferences.lastServerResponse", null)).IllIIIllII;
            if (i == 0 || i == 1) {
                return;
            }
            this.llIIIlllll.llIIlIlIIl(new IIIIllIlIl(this, context));
            return;
        }
        this.llIIIlllll.llIIlIlIIl(new IIIIllIlIl(this, context));
    }

    public final boolean llIIlIlIIl(int i) {
        return TimeUnit.MILLISECONDS.toMinutes(this.IllIIIllII.llIIlIlIIl.getLong("com.microblink.blinkcard.baltazar.preferences.lease", 0L) - System.currentTimeMillis()) > ((long) i) && this.IllIIIllII.llIIlIlIIl.getBoolean("com.microblink.blinkcard.baltazar.preferences.licenceUnlocked", false);
    }

    public final boolean llIIlIlIIl(Context context, boolean z) {
        String str;
        try {
            IIlIIIllIl iIlIIIllIlLlIIlIlIIl = this.IlIllIlIIl.llIIlIlIIl(new llIIlIIlll(NativeLibraryInfo.IllIIIllII(), RightsManager.IlIllIlIIl(), RightsManager.IllIIIllII(), RightsManager.llIIlIlIIl(), context.getPackageName()));
            if (iIlIIIllIlLlIIlIlIIl.llIIlIlIIl != 200 || (str = iIlIIIllIlLlIIlIlIIl.IlIllIlIIl) == null) {
                if (z) {
                    return llIIlIlIIl(context, false);
                }
                throw new RemoteLicenceCheckException("Unable to do remote licence check.");
            }
            llIlIlIlII llilililiiLlIIlIlIIl = llIIlIlIIl(str);
            int i = llilililiiLlIIlIlIIl.IllIIIllII;
            if (i == 0 || i == 1) {
                return llilililiiLlIIlIlIIl.llIIlIlIIl;
            }
            if (z) {
                return llIIlIlIIl(context, false);
            }
            throw new RemoteLicenceCheckException("Unable to do remote licence check.");
        } catch (Exception unused) {
            if (z) {
                return llIIlIlIIl(context, false);
            }
            throw new RemoteLicenceCheckException("Unable to do remote licence check.");
        }
    }

    public final llIlIlIlII llIIlIlIIl(String str) {
        this.IllIIIllII.llIIlIlIIl("com.microblink.blinkcard.baltazar.preferences.lastServerResponse", str);
        llIlIlIlII llilililiiLlIIlIlIIl = LicenceManager.llIIlIlIIl(str);
        lllIIIlIlI llliiilili = this.IllIIIllII;
        llliiilili.getClass();
        llliiilili.llIIlIlIIl(Boolean.valueOf(llilililiiLlIIlIlIIl.llIIlIlIIl));
        llliiilili.llIIlIlIIl(llilililiiLlIIlIlIIl.IlIllIlIIl);
        return llilililiiLlIIlIlIIl;
    }
}
