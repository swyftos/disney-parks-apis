package xg0;

import android.content.Context;
import android.webkit.URLUtil;
import com.microblink.blinkcard.licence.LicenceManager;
import com.microblink.blinkcard.licence.exception.LicenceLockedException;
import com.microblink.blinkcard.licence.exception.RemoteLicenceCheckException;
import com.microblink.blinkcard.recognition.Right;
import com.microblink.blinkcard.recognition.RightsManager;
import com.microblink.blinkcard.settings.NativeLibraryInfo;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class z1 implements e3 {
    public final o2 b = new o2();
    public g5 c;
    public final w4 d;

    public z1() {
        w4 w4Var = new w4("Baltazar");
        this.d = w4Var;
        w4Var.start();
    }

    @Override // xg0.e3
    public final void a(Context context) {
        if (this.c == null) {
            this.c = new g5(context);
        }
        boolean zE = true;
        if (!d(0) || !c(this.c.a.getString("com.microblink.blinkcard.baltazar.preferences.lastServerResponse", null)).a) {
            zE = e(context, true);
        }
        if (!zE) {
            throw new LicenceLockedException();
        }
    }

    @Override // xg0.e3
    public final void b(String str, Context context) {
        if (this.c == null) {
            this.c = new g5(context);
        }
        if (str != null && RightsManager.d(Right.ALLOW_BALTAZAR_PROXY)) {
            o2 o2Var = this.b;
            if (!URLUtil.isHttpsUrl(str)) {
                throw new IllegalArgumentException("Baltazar proxy URL must use HTTPS protocol.");
            }
            StringBuilder sb = new StringBuilder(str);
            if (sb.charAt(sb.length() - 1) != '/') {
                sb.append('/');
            }
            sb.append("api/v2/status/check");
            o2Var.a = sb.toString();
        }
        if (!d(3)) {
            this.d.b(new l(this, context));
            return;
        }
        zg0.e.a("Baltazar", "using baltazar cache", new Object[0]);
        int i = c(this.c.a.getString("com.microblink.blinkcard.baltazar.preferences.lastServerResponse", null)).c;
        if (i == 0 || i == 1) {
            return;
        }
        this.d.b(new l(this, context));
    }

    public final r4 c(String str) {
        this.c.c("com.microblink.blinkcard.baltazar.preferences.lastServerResponse", str);
        r4 r4VarB = LicenceManager.b(str);
        g5 g5Var = this.c;
        g5Var.getClass();
        g5Var.b(Boolean.valueOf(r4VarB.a));
        g5Var.a(r4VarB.b);
        return r4VarB;
    }

    public final boolean d(int i) {
        return TimeUnit.MILLISECONDS.toMinutes(this.c.a.getLong("com.microblink.blinkcard.baltazar.preferences.lease", 0L) - System.currentTimeMillis()) > ((long) i) && this.c.a.getBoolean("com.microblink.blinkcard.baltazar.preferences.licenceUnlocked", false);
    }

    public final boolean e(Context context, boolean z) {
        String str;
        try {
            y yVarA = this.b.a(new i4(NativeLibraryInfo.b(), RightsManager.a(), RightsManager.b(), RightsManager.e(), context.getPackageName()));
            if (yVarA.a != 200 || (str = yVarA.b) == null) {
                if (z) {
                    return e(context, false);
                }
                throw new RemoteLicenceCheckException("Unable to do remote licence check.");
            }
            r4 r4VarC = c(str);
            int i = r4VarC.c;
            if (i == 0 || i == 1) {
                return r4VarC.a;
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
