package dg0;

import android.content.Context;
import android.webkit.URLUtil;
import com.microblink.blinkcard.licence.LicenceManager;
import com.microblink.blinkcard.licence.exception.LicenceLockedException;
import com.microblink.blinkcard.licence.exception.RemoteLicenceCheckException;
import com.microblink.blinkcard.recognition.Right;
import com.microblink.blinkcard.recognition.RightsManager;
import com.microblink.blinkcard.settings.NativeLibraryInfo;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public final class a2 implements f3 {
    public final p2 b = new p2();
    public h5 c;
    public final x4 d;

    public a2() {
        x4 x4Var = new x4("Baltazar");
        this.d = x4Var;
        x4Var.start();
    }

    @Override // dg0.f3
    public final void a(Context context) {
        if (this.c == null) {
            this.c = new h5(context);
        }
        boolean zE = true;
        if (!d(0) || !c(this.c.a.getString("com.microblink.blinkcard.baltazar.preferences.lastServerResponse", null)).a) {
            zE = e(context, true);
        }
        if (!zE) {
            throw new LicenceLockedException();
        }
    }

    @Override // dg0.f3
    public final void b(String str, Context context) {
        if (this.c == null) {
            this.c = new h5(context);
        }
        if (str != null && RightsManager.d(Right.ALLOW_BALTAZAR_PROXY)) {
            p2 p2Var = this.b;
            if (!URLUtil.isHttpsUrl(str)) {
                throw new IllegalArgumentException("Baltazar proxy URL must use HTTPS protocol.");
            }
            StringBuilder sb = new StringBuilder(str);
            if (sb.charAt(sb.length() - 1) != '/') {
                sb.append('/');
            }
            sb.append("api/v2/status/check");
            p2Var.a = sb.toString();
        }
        if (!d(3)) {
            this.d.b(new l(this, context));
            return;
        }
        com.microblink.blinkcard.util.b.a("Baltazar", "using baltazar cache", new Object[0]);
        int i = c(this.c.a.getString("com.microblink.blinkcard.baltazar.preferences.lastServerResponse", null)).c;
        if (i == 0 || i == 1) {
            return;
        }
        this.d.b(new l(this, context));
    }

    public final s4 c(String str) {
        this.c.c("com.microblink.blinkcard.baltazar.preferences.lastServerResponse", str);
        s4 s4VarB = LicenceManager.b(str);
        h5 h5Var = this.c;
        h5Var.getClass();
        h5Var.b(Boolean.valueOf(s4VarB.a));
        h5Var.a(s4VarB.b);
        return s4VarB;
    }

    public final boolean d(int i) {
        return TimeUnit.MILLISECONDS.toMinutes(this.c.a.getLong("com.microblink.blinkcard.baltazar.preferences.lease", 0L) - System.currentTimeMillis()) > ((long) i) && this.c.a.getBoolean("com.microblink.blinkcard.baltazar.preferences.licenceUnlocked", false);
    }

    public final boolean e(Context context, boolean z) {
        String str;
        try {
            y yVarA = this.b.a(new j4(NativeLibraryInfo.b(), RightsManager.a(), RightsManager.b(), RightsManager.e(), context.getPackageName()));
            if (yVarA.a != 200 || (str = yVarA.b) == null) {
                if (z) {
                    return e(context, false);
                }
                throw new RemoteLicenceCheckException("Unable to do remote licence check.");
            }
            s4 s4VarC = c(str);
            int i = s4VarC.c;
            if (i == 0 || i == 1) {
                return s4VarC.a;
            }
            if (z) {
                return e(context, false);
            }
            throw new RemoteLicenceCheckException("Unable to do remote licence check.");
        } catch (Exception unused) {
            if (z) {
                return e(context, false);
            }
            throw new RemoteLicenceCheckException("Unable to do remote licence check.");
        }
    }
}
