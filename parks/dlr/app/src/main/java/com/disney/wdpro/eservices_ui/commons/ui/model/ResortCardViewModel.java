package com.disney.wdpro.eservices_ui.commons.ui.model;

import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\b\u001a\u00020\u0003H&J\n\u0010\t\u001a\u0004\u0018\u00010\u0005H&J\u0018\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u000bH&J\n\u0010\f\u001a\u0004\u0018\u00010\u0005H&J\n\u0010\r\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/ui/model/ResortCardViewModel;", "", "isMainCtaAvailable", "", "getMainCtaText", "", "getMainCtaAccessibilityText", "getMainCtaDeeplink", "needsExplanatoryTextCheckmark", "getMainCtaAnalyticsAction", "getMainCtaAnalyticsContext", "", "getExplanatoryText", "getExplanatoryAccessibilityText", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ResortCardViewModel {
    @Nullable
    String getExplanatoryAccessibilityText();

    @Nullable
    String getExplanatoryText();

    @Nullable
    String getMainCtaAccessibilityText();

    @Nullable
    String getMainCtaAnalyticsAction();

    @Nullable
    Map<String, String> getMainCtaAnalyticsContext();

    @Nullable
    String getMainCtaDeeplink();

    @Nullable
    String getMainCtaText();

    boolean isMainCtaAvailable();

    boolean needsExplanatoryTextCheckmark();
}
