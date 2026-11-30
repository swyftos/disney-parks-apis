package com.disney.wdpro.ma.orion.ui.common.deeplinks.reporting;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/reporting/OrionNewRelicAttributeNameConstants;", "", "<init>", "()V", "ATTRIBUTE_TYPE", "", "ATTRIBUTE_MESSAGE", "ATTRIBUTE_DESTINATION", "ATTRIBUTE_INTENT_NAVIGATION_ENTRY_TARGET", "ATTRIBUTE_INTENT_NAVIGATION_ENTRY_EXTRAS", "ATTRIBUTE_URI", "ATTRIBUTE_EXCEPTION_TYPE", "ATTRIBUTE_EXCEPTION_MESSAGE", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionNewRelicAttributeNameConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String ATTRIBUTE_DESTINATION = "Destination";

    @NotNull
    public static final String ATTRIBUTE_EXCEPTION_MESSAGE = "Exception Message";

    @NotNull
    public static final String ATTRIBUTE_EXCEPTION_TYPE = "Exception Type";

    @NotNull
    public static final String ATTRIBUTE_INTENT_NAVIGATION_ENTRY_EXTRAS = "IntentNavigationEntry_Extras";

    @NotNull
    public static final String ATTRIBUTE_INTENT_NAVIGATION_ENTRY_TARGET = "IntentNavigationEntry_Target";

    @NotNull
    public static final String ATTRIBUTE_MESSAGE = "Message";

    @NotNull
    public static final String ATTRIBUTE_TYPE = "Type";

    @NotNull
    public static final String ATTRIBUTE_URI = "Uri";

    @NotNull
    public static final OrionNewRelicAttributeNameConstants INSTANCE = new OrionNewRelicAttributeNameConstants();

    private OrionNewRelicAttributeNameConstants() {
    }
}
