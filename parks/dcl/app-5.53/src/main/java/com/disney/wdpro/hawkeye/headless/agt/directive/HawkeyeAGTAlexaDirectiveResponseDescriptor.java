package com.disney.wdpro.hawkeye.headless.agt.directive;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeAGTDirectiveResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0001\u0018\u0000 \u00052\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTAlexaDirectiveResponseDescriptor;", "", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponseDescriptor;", "(Ljava/lang/String;I)V", "DISCOVERY", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum HawkeyeAGTAlexaDirectiveResponseDescriptor implements HawkeyeAGTDirectiveResponseDescriptor {
    DISCOVERY { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTAlexaDirectiveResponseDescriptor.DISCOVERY
        private final String responseName = "Discover";
        private final String responseNamespace = HawkeyeAGTDirectivesNamespacePrefix.ALEXA.getValue() + ".Discovery";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveResponseDescriptor
        public String getResponseName() {
            return this.responseName;
        }
    };


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* synthetic */ HawkeyeAGTAlexaDirectiveResponseDescriptor(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirectiveResponse.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTAlexaDirectiveResponseDescriptor$Companion;", "", "()V", "matchForName", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTAlexaDirectiveResponseDescriptor;", "directiveName", "", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final HawkeyeAGTAlexaDirectiveResponseDescriptor matchForName(String directiveName) {
            Intrinsics.checkNotNullParameter(directiveName, "directiveName");
            for (HawkeyeAGTAlexaDirectiveResponseDescriptor hawkeyeAGTAlexaDirectiveResponseDescriptor : HawkeyeAGTAlexaDirectiveResponseDescriptor.values()) {
                if (Intrinsics.areEqual(hawkeyeAGTAlexaDirectiveResponseDescriptor.getResponseName(), directiveName)) {
                    return hawkeyeAGTAlexaDirectiveResponseDescriptor;
                }
            }
            return null;
        }
    }
}
