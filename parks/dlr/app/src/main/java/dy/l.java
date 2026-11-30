package dy;

import com.disney.wdpro.hawkeye.ui.link.HawkeyeLinkingFlowPassThroughInformation;

/* JADX INFO: loaded from: classes32.dex */
public final class l implements tk0.e<HawkeyeLinkingFlowPassThroughInformation> {
    private final g module;

    private l(g gVar) {
        this.module = gVar;
    }

    public static l a(g gVar) {
        return new l(gVar);
    }

    public static HawkeyeLinkingFlowPassThroughInformation c(g gVar) {
        return (HawkeyeLinkingFlowPassThroughInformation) tk0.i.e(gVar.e());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HawkeyeLinkingFlowPassThroughInformation get() {
        return c(this.module);
    }
}
