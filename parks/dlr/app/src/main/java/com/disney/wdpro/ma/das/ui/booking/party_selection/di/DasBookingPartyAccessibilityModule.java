package com.disney.wdpro.ma.das.ui.booking.party_selection.di;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.accessibility.MADefaultAccessibilityManager;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.ui.booking.party_selection.accessibility.DasBookingPartyAccessibilityFocusHelper;
import com.disney.wdpro.ma.das.ui.booking.party_selection.accessibility.DasBookingPartyAccessibilityMessageHelper;
import com.disney.wdpro.ma.das.ui.booking.party_selection.manager.DasBookingPartyManager;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAAccessibilityPartyMessageHelper;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAGuestAccessibilityFocusHelper;
import com.disney.wdpro.ma.support.choose_party.accessibility.manager.MADefaultPartySelectionAccessibilityManager;
import com.disney.wdpro.ma.support.choose_party.accessibility.manager.MAPartySelectionAccessibilityManager;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ'\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0010\u0010\u000b\u001a\f\u0012\u0004\u0012\u00020\r0\fj\u0002`\u000eH\u0001¢\u0006\u0002\b\u000fJ\u0015\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\nH\u0001¢\u0006\u0002\b\u0013J\u0015\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0001¢\u0006\u0002\b\u0018J%\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0011H\u0001¢\u0006\u0002\b\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/di/DasBookingPartyAccessibilityModule;", "", "<init>", "()V", "provideDasAccessibilityFocusHelper", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAGuestAccessibilityFocusHelper;", "partyManager", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/manager/DasBookingPartyManager;", "provideDasAccessibilityFocusHelper$ma_das_ui_release", "provideDasBookingPartyAccessibilityMessageHelper", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/accessibility/DasBookingPartyAccessibilityMessageHelper;", "dynamicData", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasCMSDocument;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasCMSDynamicData;", "provideDasBookingPartyAccessibilityMessageHelper$ma_das_ui_release", "provideMAAccessibilityMessageHelper", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAAccessibilityPartyMessageHelper;", "helper", "provideMAAccessibilityMessageHelper$ma_das_ui_release", "provideMAAccessibilityManager", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "context", "Landroid/content/Context;", "provideMAAccessibilityManager$ma_das_ui_release", "providePartySelectionAccessibilityManager", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/manager/MAPartySelectionAccessibilityManager;", "accessibilityManager", "focusHelper", "messageCreator", "providePartySelectionAccessibilityManager$ma_das_ui_release", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class DasBookingPartyAccessibilityModule {
    public static final int $stable = 0;

    @NotNull
    public final MAGuestAccessibilityFocusHelper provideDasAccessibilityFocusHelper$ma_das_ui_release(@NotNull DasBookingPartyManager partyManager) {
        Intrinsics.checkNotNullParameter(partyManager, "partyManager");
        return new DasBookingPartyAccessibilityFocusHelper(partyManager);
    }

    @NotNull
    public final DasBookingPartyAccessibilityMessageHelper provideDasBookingPartyAccessibilityMessageHelper$ma_das_ui_release(@NotNull DasBookingPartyManager partyManager, @NotNull MagicAccessDynamicData<DasCMSDocument> dynamicData) {
        Intrinsics.checkNotNullParameter(partyManager, "partyManager");
        Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
        return new DasBookingPartyAccessibilityMessageHelper(partyManager, dynamicData);
    }

    @NotNull
    public final MAAccessibilityManager provideMAAccessibilityManager$ma_das_ui_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        return new MADefaultAccessibilityManager((AccessibilityManager) systemService);
    }

    @NotNull
    public final MAAccessibilityPartyMessageHelper provideMAAccessibilityMessageHelper$ma_das_ui_release(@NotNull DasBookingPartyAccessibilityMessageHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        return helper;
    }

    @NotNull
    public final MAPartySelectionAccessibilityManager providePartySelectionAccessibilityManager$ma_das_ui_release(@NotNull MAAccessibilityManager accessibilityManager, @NotNull MAGuestAccessibilityFocusHelper focusHelper, @NotNull MAAccessibilityPartyMessageHelper messageCreator) {
        Intrinsics.checkNotNullParameter(accessibilityManager, "accessibilityManager");
        Intrinsics.checkNotNullParameter(focusHelper, "focusHelper");
        Intrinsics.checkNotNullParameter(messageCreator, "messageCreator");
        return new MADefaultPartySelectionAccessibilityManager(accessibilityManager, focusHelper, messageCreator);
    }
}
