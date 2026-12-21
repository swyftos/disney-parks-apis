package com.disney.wdpro.hawkeye.headless.agt.directive;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0001\u0018\u0000 \u00052\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTAlexaDirectiveDescriptor;", "", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/AGTDirectiveRequestDescriptor;", "(Ljava/lang/String;I)V", "DISCOVERY", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum HawkeyeAGTAlexaDirectiveDescriptor implements AGTDirectiveRequestDescriptor {
    DISCOVERY { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTAlexaDirectiveDescriptor.DISCOVERY
        private final String directiveName = "Discover";
        private final String directiveNamespace = HawkeyeAGTDirectivesNamespacePrefix.ALEXA.getValue() + ".Discovery";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.AGTDirectiveRequestDescriptor
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.AGTDirectiveRequestDescriptor
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    };

    /* synthetic */ HawkeyeAGTAlexaDirectiveDescriptor(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
