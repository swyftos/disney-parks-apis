package com.disney.wdpro.ma.orion.cms.dynamicdata.common;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionIneligibleMessageHandler;", "", "", AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getNotEligibleDescription", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/o;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "additionalReason", "getIneligibleMessage", "(Lcom/disney/wdpro/analytics/o;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionPartyIneligibleReason;", "getIneligibleReasons", "()Ljava/util/Map;", "ineligibleReasons", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionIneligibleMessageHandler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionIneligibleMessageHandler$Companion;", "", "<init>", "()V", "TIME", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final String TIME = "{time}";

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        @NotNull
        public static TextWithAccessibility getIneligibleMessage(@NotNull OrionIneligibleMessageHandler orionIneligibleMessageHandler, @NotNull o oVar, @Nullable String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(oVar, "crashHelper");
            return OrionIneligibleMessageHandler.super.getIneligibleMessage(oVar, str, str2);
        }
    }

    static /* synthetic */ TextWithAccessibility getIneligibleMessage$default(OrionIneligibleMessageHandler orionIneligibleMessageHandler, o oVar, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getIneligibleMessage");
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return orionIneligibleMessageHandler.getIneligibleMessage(oVar, str, str2);
    }

    private default TextWithAccessibility getNotEligibleDescription(String reason, o crashHelper) {
        OrionPartyIneligibleReason orionPartyIneligibleReason = getIneligibleReasons().get(reason);
        if (orionPartyIneligibleReason == null) {
            crashHelper.recordHandledException(new RuntimeException(reason + " is missing in the cms"));
            orionPartyIneligibleReason = new OrionPartyIneligibleReason(new TextWithAccessibility("Unknown Conflict", (String) null, 2, (DefaultConstructorMarker) null));
        }
        return orionPartyIneligibleReason.getDescription();
    }

    @NotNull
    default TextWithAccessibility getIneligibleMessage(@NotNull o crashHelper, @Nullable String reason, @Nullable String additionalReason) {
        TextWithAccessibility notEligibleDescription;
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        if (reason != null) {
            if (Intrinsics.areEqual(reason, "TOO_EARLY")) {
                TextWithAccessibility notEligibleDescription2 = getNotEligibleDescription(reason, crashHelper);
                if (additionalReason == null) {
                    crashHelper.recordHandledException(new RuntimeException("Too Early displayEligibleAfter is Null"));
                    additionalReason = "";
                }
                String str = additionalReason;
                notEligibleDescription = new TextWithAccessibility(StringsKt.replace$default(notEligibleDescription2.getText(), "{time}", str, false, 4, (Object) null), StringsKt.replace$default(notEligibleDescription2.getAccessibilityText(), "{time}", str, false, 4, (Object) null));
            } else {
                notEligibleDescription = getNotEligibleDescription(reason, crashHelper);
            }
            if (notEligibleDescription != null) {
                return notEligibleDescription;
            }
        }
        return new TextWithAccessibility("Unknown Conflict", (String) null, 2, (DefaultConstructorMarker) null);
    }

    @NotNull
    Map<String, OrionPartyIneligibleReason> getIneligibleReasons();
}
