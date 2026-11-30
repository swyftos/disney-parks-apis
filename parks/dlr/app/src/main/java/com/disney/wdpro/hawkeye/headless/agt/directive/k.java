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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/k;", StringUtils.EMPTY, StringUtils.EMPTY, "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "Companion", "a", "ALEXA", "CUSTOM", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum k {
    ALEXA("Alexa"),
    CUSTOM("Custom");


    @NotNull
    private final String value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.k$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/k$a;", StringUtils.EMPTY, "<init>", "()V", StringUtils.EMPTY, "prefix", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/k;", "a", "(Ljava/lang/String;)Lcom/disney/wdpro/hawkeye/headless/agt/directive/k;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHawkeyeAGTDirective.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAGTDirective.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectivesNamespacePrefix$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,327:1\n1400#2,2:328\n*S KotlinDebug\n*F\n+ 1 HawkeyeAGTDirective.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectivesNamespacePrefix$Companion\n*L\n323#1:328,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final k a(@NotNull String prefix) {
            Intrinsics.checkNotNullParameter(prefix, "prefix");
            for (k kVar : k.values()) {
                if (Intrinsics.areEqual(kVar.getValue(), prefix)) {
                    return kVar;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    k(String str) {
        this.value = str;
    }

    @NotNull
    public static EnumEntries<k> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
