package bd;

import ae.n;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.security.SecureRandom;
import java.util.List;
import java.util.Map;
import kd.x;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\f\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u001a\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lbd/l;", "Lkd/x;", "Lcom/adobe/marketing/mobile/Event;", TextModalViewModel.CODE_POINT_EVENT, "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "<init>", "(Lcom/adobe/marketing/mobile/Event;Lcom/adobe/marketing/mobile/ExtensionApi;)V", "", "key", "", "b", "(Ljava/lang/String;)Ljava/lang/Object;", "a", "get", "Lcom/adobe/marketing/mobile/Event;", "getEvent", "()Lcom/adobe/marketing/mobile/Event;", "Lcom/adobe/marketing/mobile/ExtensionApi;", "getExtensionApi", "()Lcom/adobe/marketing/mobile/ExtensionApi;", "c", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@Instrumented
public final class l implements x {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Event event;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final ExtensionApi extensionApi;

    public l(@NotNull Event event, @NotNull ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        this.event = event;
        this.extensionApi = extensionApi;
    }

    private final Object a(String key) {
        if (this.event.o() == null) {
            return "";
        }
        Map<String, Object> mapO = this.event.o();
        Intrinsics.checkNotNullExpressionValue(mapO, "event.eventData");
        return com.adobe.marketing.mobile.internal.util.j.b(mapO, null, false, 3, null).get(key);
    }

    private final Object b(String key) {
        Map<String, Object> mapB;
        String strSubstring = key.substring(7);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
        if (StringsKt.isBlank(strSubstring) || !StringsKt.contains$default(strSubstring, "/", false, 2, (Object) null)) {
            return null;
        }
        List listSplit$default = StringsKt.split$default(strSubstring, new String[]{"/"}, false, 0, 6, (Object) null);
        String str = (String) listSplit$default.get(0);
        String str2 = (String) listSplit$default.get(1);
        SharedStateResult sharedStateResultG = this.extensionApi.g(str, this.event, false, SharedStateResolution.ANY);
        Map mapB2 = (sharedStateResultG == null || (mapB = sharedStateResultG.b()) == null) ? null : com.adobe.marketing.mobile.internal.util.j.b(mapB, null, false, 3, null);
        if (mapB2 == null || mapB2.isEmpty() || StringsKt.isBlank(str2) || !mapB2.containsKey(str2)) {
            return null;
        }
        return mapB2.get(str2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // kd.x
    @Nullable
    public Object get(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = StringsKt.trim(key).toString();
        switch (string.hashCode()) {
            case -1368656616:
                if (string.equals("~timestampp")) {
                    return n.f(null, 1, null);
                }
                break;
            case -1368656611:
                if (string.equals("~timestampu")) {
                    return String.valueOf(n.h());
                }
                break;
            case -1368656606:
                if (string.equals("~timestampz")) {
                    return n.d(null, 1, null);
                }
                break;
            case -750644441:
                if (string.equals("~sdkver")) {
                    return MobileCore.f();
                }
                break;
            case -740191719:
                if (string.equals("~source")) {
                    return this.event.t();
                }
                break;
            case -361051245:
                if (string.equals("~all_url")) {
                    if (this.event.o() != null) {
                        Map<String, Object> mapO = this.event.o();
                        Intrinsics.checkNotNullExpressionValue(mapO, "event.eventData");
                        return com.adobe.marketing.mobile.internal.util.j.i(com.adobe.marketing.mobile.internal.util.j.b(mapO, null, false, 1, null));
                    }
                    t.a("LaunchRulesEngine", "LaunchTokenFinder", "Triggering event " + this.event.x() + " - Event data is null, can not use it to generate an url query string", new Object[0]);
                    return "";
                }
                break;
            case Apptentive.PUSH_PROVIDER_APPTENTIVE /* 0 */:
                if (string.equals("")) {
                    return null;
                }
                break;
            case 119939256:
                if (string.equals("~type")) {
                    return this.event.w();
                }
                break;
            case 455941560:
                if (string.equals("~cachebust")) {
                    return String.valueOf(new SecureRandom().nextInt(100000000));
                }
                break;
            case 1691986756:
                if (string.equals("~all_json")) {
                    if (this.event.o() == null) {
                        t.a("LaunchRulesEngine", "LaunchTokenFinder", "Triggering event " + this.event.x() + " - Event data is null, can not use it to generate a json string", new Object[0]);
                        return "";
                    }
                    try {
                        return JSONObjectInstrumentation.toString(new JSONObject(this.event.o()));
                    } catch (Exception e) {
                        t.a("LaunchRulesEngine", "LaunchTokenFinder", "Triggering event " + this.event.x() + " - Failed to generate a json string " + e.getMessage(), new Object[0]);
                        return "";
                    }
                }
                break;
        }
        return StringsKt.startsWith$default(key, "~state.", false, 2, (Object) null) ? b(key) : a(key);
    }
}
