package com.disney.wdpro.hawkeye.headless.agt.directive;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00052\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/b;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/a;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "DISCOVERY", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum b implements a {
    DISCOVERY { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.b.b

        @NotNull
        private final String directiveName = "Discover";

        @NotNull
        private final String directiveNamespace = k.ALEXA.getValue() + ".Discovery";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.b, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.b, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public static EnumEntries<b> getEntries() {
        return $ENTRIES;
    }

    @Override // com.disney.wdpro.hawkeye.headless.agt.directive.a
    @NotNull
    public abstract /* synthetic */ String getDirectiveName();

    @Override // com.disney.wdpro.hawkeye.headless.agt.directive.a
    @NotNull
    public abstract /* synthetic */ String getDirectiveNamespace();
}
