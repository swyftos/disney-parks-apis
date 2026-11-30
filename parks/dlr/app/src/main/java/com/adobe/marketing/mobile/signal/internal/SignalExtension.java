package com.adobe.marketing.mobile.signal.internal;

import ae.b;
import ae.i;
import ae.p;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import com.adobe.marketing.mobile.Signal;
import com.adobe.marketing.mobile.signal.internal.SignalExtension;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ld.f0;
import ld.k0;
import ld.n;
import ld.t;
import org.jetbrains.annotations.NotNull;
import zd.a;
import zd.e;
import zd.g;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0011\u0010\u000bJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u0010J\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u001b\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u001c\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001d¨\u0006 "}, d2 = {"Lcom/adobe/marketing/mobile/signal/internal/SignalExtension;", "Lcom/adobe/marketing/mobile/Extension;", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "<init>", "(Lcom/adobe/marketing/mobile/ExtensionApi;)V", "Lld/n;", "hitQueue", "(Lcom/adobe/marketing/mobile/ExtensionApi;Lld/n;)V", "", "l", "()V", "Lcom/adobe/marketing/mobile/Event;", TextModalViewModel.CODE_POINT_EVENT, "", "s", "(Lcom/adobe/marketing/mobile/Event;)Z", "g", "", "e", "()Ljava/lang/String;", "b", "f", "m", "(Lcom/adobe/marketing/mobile/Event;)V", "p", "i", "n", "o", "Lld/n;", "c", "a", "signal_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SignalExtension extends Extension {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final n hitQueue;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignalExtension(@NotNull ExtensionApi extensionApi) {
        super(extensionApi);
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        this.hitQueue = new f0(k0.f().c().a("com.adobe.module.signal"), new g());
    }

    private final void l() {
        i.a("ADBMobileSignalDataCache.sqlite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(SignalExtension signalExtension, Event event) {
        Intrinsics.checkNotNullParameter(signalExtension, "this$0");
        Intrinsics.checkNotNullParameter(event, "it");
        signalExtension.p(event);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(SignalExtension signalExtension, Event event) {
        Intrinsics.checkNotNullParameter(signalExtension, "this$0");
        Intrinsics.checkNotNullParameter(event, "it");
        signalExtension.m(event);
    }

    private final boolean s(Event event) {
        Map<String, Object> mapB;
        Object objE;
        SharedStateResult sharedStateResultG = a().g("com.adobe.module.configuration", event, false, SharedStateResolution.ANY);
        if (sharedStateResultG == null || (mapB = sharedStateResultG.b()) == null) {
            return true;
        }
        try {
            objE = b.e(mapB, "global.privacy");
        } catch (Exception unused) {
            objE = MobilePrivacyStatus.UNKNOWN;
        }
        return MobilePrivacyStatus.OPT_OUT == objE;
    }

    @Override // com.adobe.marketing.mobile.Extension
    @NotNull
    protected String b() {
        return "Signal";
    }

    @Override // com.adobe.marketing.mobile.Extension
    @NotNull
    protected String e() {
        return "com.adobe.module.signal";
    }

    @Override // com.adobe.marketing.mobile.Extension
    @NotNull
    protected String f() {
        String strA = Signal.a();
        Intrinsics.checkNotNullExpressionValue(strA, "extensionVersion()");
        return strA;
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void g() {
        a().j("com.adobe.eventType.rulesEngine", "com.adobe.eventSource.responseContent", new ExtensionEventListener() { // from class: zd.c
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                SignalExtension.q(this.a, event);
            }
        });
        a().j("com.adobe.eventType.configuration", "com.adobe.eventSource.responseContent", new ExtensionEventListener() { // from class: zd.d
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                SignalExtension.r(this.a, event);
            }
        });
        l();
    }

    @Override // com.adobe.marketing.mobile.Extension
    public boolean i(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        SharedStateResult sharedStateResultG = a().g("com.adobe.module.configuration", event, false, SharedStateResolution.LAST_SET);
        return (sharedStateResultG != null ? sharedStateResultG.a() : null) == SharedStateStatus.SET;
    }

    public final void m(@NotNull Event event) {
        MobilePrivacyStatus mobilePrivacyStatusFromString;
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        try {
            mobilePrivacyStatusFromString = MobilePrivacyStatus.fromString(b.e(event.o(), "global.privacy"));
        } catch (Exception unused) {
            mobilePrivacyStatusFromString = MobilePrivacyStatus.UNKNOWN;
        }
        this.hitQueue.d(mobilePrivacyStatusFromString);
        if (mobilePrivacyStatusFromString == MobilePrivacyStatus.OPT_OUT) {
            t.a("Signal", "SignalExtension", "Device has opted-out of tracking. Clearing the Signal queue.", new Object[0]);
        }
    }

    public final void n(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        String strK = a.k(event);
        if (strK == null) {
            t.f("Signal", "SignalExtension", "Unable to process OpenURL consequence - no URL was found in EventData.", new Object[0]);
            return;
        }
        t.a("Signal", "SignalExtension", "Opening URL " + strK + '.', new Object[0]);
        k0.f().j().a(strK);
    }

    public final void o(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        String strI = a.i(event);
        if (strI == null) {
            t.f("Signal", "SignalExtension", "Rule consequence Event for Signal doesn't contain url.", new Object[0]);
            return;
        }
        if (!p.a(strI)) {
            t.f("Signal", "SignalExtension", "Rule consequence Event for Signal will not be processed, url (" + strI + ") is malformed.", new Object[0]);
            return;
        }
        if (a.e(event) && !StringsKt.startsWith$default(strI, "https", false, 2, (Object) null)) {
            t.f("Signal", "SignalExtension", "Rule consequence Event for Signal will not be processed, url must be https.", new Object[0]);
            return;
        }
        String strH = a.h(event);
        if (strH == null) {
            strH = "";
        }
        this.hitQueue.e(new e(strI, strH, a.c(event), a.j(event)).e());
    }

    public final void p(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        if (s(event)) {
            return;
        }
        if (a.e(event) || a.g(event)) {
            o(event);
        } else if (a.f(event)) {
            n(event);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignalExtension(@NotNull ExtensionApi extensionApi, @NotNull n nVar) {
        super(extensionApi);
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        Intrinsics.checkNotNullParameter(nVar, "hitQueue");
        this.hitQueue = nVar;
    }
}
