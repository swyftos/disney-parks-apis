package p005a4;

import U3.C1869d;
import com.disney.id.android.services.LogGoService;
import java.io.IOException;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: LogGoSender.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u000f\u001a\u00020\t8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u00108\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"La4/e;", "La4/m;", "<init>", "()V", "La4/k;", "event", "La4/m$a;", "a", "(La4/k;)La4/m$a;", "LX3/a;", "LX3/a;", "c", "()LX3/a;", "setLogger$OneID_release", "(LX3/a;)V", "logger", "Lcom/disney/id/android/services/LogGoService;", "b", "Lcom/disney/id/android/services/LogGoService;", "()Lcom/disney/id/android/services/LogGoService;", "setLogGoService$OneID_release", "(Lcom/disney/id/android/services/LogGoService;)V", "logGoService", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class e implements m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f14694d = e.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @a
    public X3.a logger;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @a
    public LogGoService logGoService;

    public e() {
        C1869d.a().H(this);
    }

    @Override // p005a4.m
    public m.a a(k event) {
        C4448t.f(event, "event");
        if (event.d().isEmpty()) {
            X3.a aVarC = c();
            String TAG = f14694d;
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.b(aVarC, TAG, "Provided event has no parameters", null, 4, null);
            return m.a.FAILURE_PERMANENT;
        }
        event.d().put("appid", "DTCI-ONEID-UI");
        try {
            b().sendEvent(event.d()).execute();
            X3.a aVarC2 = c();
            String TAG2 = f14694d;
            C4448t.e(TAG2, "TAG");
            X3.a.C0149a.a(aVarC2, TAG2, "Event sent // " + ((Object) event.d().get("action_name")), null, 4, null);
            return m.a.SUCCESS;
        } catch (IOException e10) {
            X3.a aVarC3 = c();
            String TAG3 = f14694d;
            C4448t.e(TAG3, "TAG");
            aVarC3.c(TAG3, "Event send failed // " + ((Object) event.d().get("action_name")), e10);
            return m.a.FAILURE;
        }
    }

    public final LogGoService b() {
        LogGoService logGoService = this.logGoService;
        if (logGoService != null) {
            return logGoService;
        }
        C4448t.w("logGoService");
        return null;
    }

    public final X3.a c() {
        X3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        C4448t.w("logger");
        return null;
    }
}
