package com.disney.wdpro.hawkeye.headless.agt.directive;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00052\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/c;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/j;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "DISCOVERY", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum c implements j {
    DISCOVERY { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.c.b

        @NotNull
        private final String responseName = "Discover";

        @NotNull
        private final String responseNamespace = k.ALEXA.getValue() + ".Discovery";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.c
        @NotNull
        public String getResponseName() {
            return this.responseName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.c
        @NotNull
        public String getResponseNamespace() {
            return this.responseNamespace;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/c$a;", StringUtils.EMPTY, "<init>", "()V", StringUtils.EMPTY, "directiveName", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/c;", "a", "(Ljava/lang/String;)Lcom/disney/wdpro/hawkeye/headless/agt/directive/c;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHawkeyeAGTDirectiveResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAGTDirectiveResponse.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTAlexaDirectiveResponseDescriptor$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,206:1\n1400#2,2:207\n*S KotlinDebug\n*F\n+ 1 HawkeyeAGTDirectiveResponse.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTAlexaDirectiveResponseDescriptor$Companion\n*L\n202#1:207,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final c a(@NotNull String directiveName) {
            Intrinsics.checkNotNullParameter(directiveName, "directiveName");
            for (c cVar : c.values()) {
                if (Intrinsics.areEqual(cVar.getResponseName(), directiveName)) {
                    return cVar;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public static EnumEntries<c> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public abstract /* synthetic */ String getResponseName();

    @NotNull
    public abstract /* synthetic */ String getResponseNamespace();
}
