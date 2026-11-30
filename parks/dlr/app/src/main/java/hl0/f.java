package hl0;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0006J\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000bJ\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0006J\u0015\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0006J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lhl0/f;", Utils.Str.EMPTY_STRING, "<init>", "()V", Utils.Str.EMPTY_STRING, "b", "()Z", "d", "used", Utils.Str.EMPTY_STRING, "i", "(Z)V", "f", "enabled", "j", "e", "deferred", "h", Utils.Str.EMPTY_STRING, "a", "()Ljava/lang/String;", "c", "Lorg/json/JSONObject;", "g", "()Lorg/json/JSONObject;", "Branch-SDK_release"}, k = 1, mv = {1, 6, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class f {
    private final boolean b() {
        y yVar;
        c cVarP = c.P();
        if (cVarP == null || (yVar = cVarP.c) == null) {
            return false;
        }
        return yVar.s();
    }

    private final boolean d() {
        y yVar;
        c cVarP = c.P();
        if (cVarP == null || (yVar = cVarP.c) == null) {
            return false;
        }
        return yVar.m("bnc_defer_init_for_plugin_runtime");
    }

    @NotNull
    public final String a() {
        y yVar;
        c cVarP = c.P();
        String strO = (cVarP == null || (yVar = cVarP.c) == null) ? null : yVar.o();
        return strO == null ? "unknown" : strO;
    }

    public final boolean c() {
        return Intrinsics.areEqual(a(), "branchKey");
    }

    public final boolean e() {
        y yVar;
        c cVarP = c.P();
        if (cVarP == null || (yVar = cVarP.c) == null) {
            return false;
        }
        return yVar.m("bnc_instant_deep_linking_enabled");
    }

    public final boolean f() {
        return p.e();
    }

    @NotNull
    public final JSONObject g() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("expectDelayedSessionInitialization", b());
            jSONObject.put("testMode", f());
            jSONObject.put("instantDeepLinkingEnabled", e());
            jSONObject.put("deferInitForPluginRuntime", d());
            jSONObject.put("branch_key_source", a());
            jSONObject.put("branch_key_fallback_used", c());
            return jSONObject;
        } catch (NullPointerException e) {
            j.m("Error serializing configuration - null reference: " + e.getMessage());
            return new JSONObject();
        } catch (JSONException e2) {
            j.m("Error serializing configuration - JSON error: " + e2.getMessage());
            return new JSONObject();
        } catch (Exception e3) {
            j.m("Error serializing configuration - unexpected error: " + e3.getMessage());
            return new JSONObject();
        }
    }

    public final void h(boolean deferred) {
        y yVar;
        c cVarP = c.P();
        if (cVarP == null || (yVar = cVarP.c) == null) {
            return;
        }
        yVar.r0("bnc_defer_init_for_plugin_runtime", Boolean.valueOf(deferred));
    }

    public final void i(boolean used) {
        c cVarP = c.P();
        if (cVarP != null) {
            cVarP.c.v0(used);
        }
    }

    public final void j(boolean enabled) {
        p.q(enabled);
    }
}
