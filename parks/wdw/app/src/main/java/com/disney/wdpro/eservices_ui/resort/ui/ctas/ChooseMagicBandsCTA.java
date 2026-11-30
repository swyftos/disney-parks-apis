package com.disney.wdpro.eservices_ui.resort.ui.ctas;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAnalyticsUtils;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\f\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/ChooseMagicBandsCTA;", "Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/ResortCallToAction;", "resortAnalyticsUtils", "Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "starDateReservation", "Ljava/util/Date;", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Ljava/util/Date;)V", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "iconResource", "", "textResource", "text", "", "context", "Landroid/content/Context;", "contentDescriptionResource", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChooseMagicBandsCTA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChooseMagicBandsCTA.kt\ncom/disney/wdpro/eservices_ui/resort/ui/ctas/ChooseMagicBandsCTA\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n1#2:68\n*E\n"})
public final class ChooseMagicBandsCTA extends ResortCallToAction {

    @NotNull
    private static final String CTA_BANDS_CARDS_URL = "https://disneyworld.disney.go.com/plan/bands-cards/";
    private static final long VIEW_COPY_CTA_LOWER_BOUND = 0;
    private static final long VIEW_COPY_CTA_UPPER_BOUND = 10;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final ResortAnalyticsUtils resortAnalyticsUtils;

    @Nullable
    private final Date starDateReservation;

    public ChooseMagicBandsCTA(@NotNull ResortAnalyticsUtils resortAnalyticsUtils, @NotNull DateTimeUtils dateTimeUtils, @Nullable Date date) {
        Intrinsics.checkNotNullParameter(resortAnalyticsUtils, "resortAnalyticsUtils");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        this.resortAnalyticsUtils = resortAnalyticsUtils;
        this.dateTimeUtils = dateTimeUtils;
        this.starDateReservation = date;
    }

    public int contentDescriptionResource() {
        long jDaysUntil = this.dateTimeUtils.daysUntil(this.starDateReservation);
        return (VIEW_COPY_CTA_LOWER_BOUND > jDaysUntil || jDaysUntil >= 11) ? R.string.choose_magic_bands_cta_accessibility : R.string.view_magic_bands_cta_accessibility;
    }

    @NotNull
    public NavigationEntry<?> getNavigationEntry() {
        this.resortAnalyticsUtils.trackMagicBandClickedAction();
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(CTA_BANDS_CARDS_URL));
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(intent).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    public int iconResource() {
        return R.drawable.room_access_icon;
    }

    @Nullable
    public String text(@Nullable Context context) {
        String strAsEServicesGlueText = GlueTextUtilKt.asEServicesGlueText(context != null ? context.getString(textResource()) : null);
        if (strAsEServicesGlueText != null) {
            return addLineBreak(strAsEServicesGlueText);
        }
        return null;
    }

    public int textResource() {
        long jDaysUntil = this.dateTimeUtils.daysUntil(this.starDateReservation);
        return (VIEW_COPY_CTA_LOWER_BOUND > jDaysUntil || jDaysUntil >= 11) ? R.string.choose_magic_bands_cta_name : R.string.view_magic_bands_cta_name;
    }
}
