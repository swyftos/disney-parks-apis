package com.disney.wdpro.park.dashboard.sources;

import android.graphics.Bitmap;
import com.disney.wdpro.facility.model.CountdownCardModule;
import com.disney.wdpro.facility.model.CountdownState;
import com.disney.wdpro.facility.model.CountdownTime;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.facility.model.StylizedCTA;
import com.disney.wdpro.facility.model.TextProperties;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardSource;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageOrientation;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.ShowcaseBaseCountdownCardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.dashboard.countdown.CountdownDigits;
import com.disney.wdpro.support.dashboard.countdown.Digit;
import com.disney.wdpro.support.flex.ColorUI;
import java.util.Date;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001\u0017B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ9\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J9\u0010\u001b\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010!\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010(\u001a\u00020'2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010,¨\u0006."}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/e;", "Lcom/disney/wdpro/support/dashboard/CardSource;", "Lyn/f;", "countDownRepository", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "<init>", "(Lyn/f;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/park/analytics/f;)V", "Lcom/disney/wdpro/facility/model/CountdownCardModule;", "countdownCardItem", "Lcom/disney/wdpro/support/dashboard/ShowcaseBaseCountdownCardItem;", "e", "(Lcom/disney/wdpro/facility/model/CountdownCardModule;)Lcom/disney/wdpro/support/dashboard/ShowcaseBaseCountdownCardItem;", "Lcom/disney/wdpro/facility/model/TextProperties;", "title", "", "imageRef", "Lcom/disney/wdpro/facility/model/StylizedCTA;", "cta", "buttonType", "Lcom/disney/wdpro/support/dashboard/CTA;", "a", "(Lcom/disney/wdpro/facility/model/TextProperties;Ljava/lang/String;Lcom/disney/wdpro/facility/model/StylizedCTA;Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/CTA;", "stringText", "Lcom/disney/wdpro/facility/model/CTA;", "b", "(Lcom/disney/wdpro/facility/model/TextProperties;Ljava/lang/String;Lcom/disney/wdpro/facility/model/CTA;Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/CTA;", "Lcom/disney/wdpro/support/dashboard/Text;", "c", "(Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/Text;", "textProperties", "d", "(Lcom/disney/wdpro/facility/model/TextProperties;)Lcom/disney/wdpro/support/dashboard/Text;", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "Lcom/disney/wdpro/support/dashboard/Constraints;", "newConstraints", "", "onRefreshRequested", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;)V", "Lyn/f;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/park/analytics/f;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e implements CardSource {

    @NotNull
    private static final String EMPTY_STRING = "";

    @NotNull
    private final com.disney.wdpro.park.analytics.f analyticsUtil;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final yn.f countDownRepository;
    public static final int $stable = 8;

    @Inject
    public e(@NotNull yn.f fVar, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull com.disney.wdpro.park.analytics.f fVar2) {
        Intrinsics.checkNotNullParameter(fVar, "countDownRepository");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(fVar2, "analyticsUtil");
        this.countDownRepository = fVar;
        this.appVersionUtils = aVar;
        this.analyticsUtil = fVar2;
    }

    private final CTA a(TextProperties title, String imageRef, StylizedCTA cta, String buttonType) {
        String deeplink;
        String text;
        if (cta == null || (deeplink = cta.getDeeplink()) == null || StringsKt.isBlank(deeplink) || (text = cta.getText()) == null || StringsKt.isBlank(text)) {
            return null;
        }
        Map mapI = com.disney.wdpro.park.analytics.f.i(this.analyticsUtil, cta.getText(), title != null ? title.getText() : null, imageRef, CardItem.Module.COUNTDOWN, buttonType, null, null, null, 224, null);
        String deeplink2 = cta.getDeeplink();
        Intrinsics.checkNotNullExpressionValue(deeplink2, "getDeeplink(...)");
        return new CTA(cta, mapI, new Action.DeepLink(deeplink2, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null));
    }

    private final CTA b(TextProperties stringText, String imageRef, com.disney.wdpro.facility.model.CTA cta, String buttonType) {
        String deeplink;
        String text;
        if (cta == null || (deeplink = cta.getDeeplink()) == null || StringsKt.isBlank(deeplink)) {
            return null;
        }
        if (stringText == null || (text = stringText.getText()) == null) {
            text = "";
        }
        Text text2 = new Text(text, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
        String deeplink2 = cta.getDeeplink();
        Intrinsics.checkNotNullExpressionValue(deeplink2, "getDeeplink(...)");
        return new CTA(text2, new Action.DeepLink(deeplink2, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), com.disney.wdpro.park.analytics.f.i(this.analyticsUtil, cta.getText(), stringText != null ? stringText.getText() : null, imageRef, CardItem.Module.COUNTDOWN, buttonType, null, null, null, 224, null), (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
    }

    private final Text c(String stringText) {
        if (stringText == null || stringText.length() <= 0) {
            return null;
        }
        return new Text(stringText, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
    }

    private final Text d(TextProperties textProperties) {
        if (textProperties == null) {
            return null;
        }
        String text = textProperties.getText();
        if (text == null) {
            text = "";
        }
        return new Text(text, textProperties.getAccessibility(), (TextStyle) null, textProperties.getColor(), (ColorUI) null, (ColorUI) null, 52, (DefaultConstructorMarker) null);
    }

    private final ShowcaseBaseCountdownCardItem e(CountdownCardModule countdownCardItem) {
        CountdownDigits countdownDigits;
        TextProperties digits;
        TextProperties digits2;
        TextProperties digits3;
        TextProperties digits4;
        CountdownTime seconds;
        CountdownTime minutes;
        CountdownTime hours;
        CountdownTime days;
        Date timestamp;
        CardItem.Module module = CardItem.Module.COUNTDOWN;
        CountdownState beforeState = countdownCardItem.getBeforeState();
        Text textD = d(beforeState != null ? beforeState.getTitle() : null);
        CountdownState beforeState2 = countdownCardItem.getBeforeState();
        Text textD2 = d(beforeState2 != null ? beforeState2.getSubtitle() : null);
        ImageDefinition imageDefinition = new ImageDefinition(countdownCardItem.getBackgroundImage(), (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null);
        CountdownState beforeState3 = countdownCardItem.getBeforeState();
        TextProperties title = beforeState3 != null ? beforeState3.getTitle() : null;
        CountdownState beforeState4 = countdownCardItem.getBeforeState();
        String image = beforeState4 != null ? beforeState4.getImage() : null;
        CountdownState beforeState5 = countdownCardItem.getBeforeState();
        CTA ctaA = a(title, image, beforeState5 != null ? beforeState5.getPrimaryCta() : null, com.disney.wdpro.park.analytics.a.PRIMARY_BUTTON_ID);
        CountdownState beforeState6 = countdownCardItem.getBeforeState();
        TextProperties title2 = beforeState6 != null ? beforeState6.getTitle() : null;
        CountdownState beforeState7 = countdownCardItem.getBeforeState();
        String image2 = beforeState7 != null ? beforeState7.getImage() : null;
        CountdownState beforeState8 = countdownCardItem.getBeforeState();
        CTA ctaA2 = a(title2, image2, beforeState8 != null ? beforeState8.getSecondaryCta() : null, com.disney.wdpro.park.analytics.a.SECONDARY_BUTTON_ID);
        CountdownState beforeState9 = countdownCardItem.getBeforeState();
        TextProperties title3 = beforeState9 != null ? beforeState9.getTitle() : null;
        CountdownState beforeState10 = countdownCardItem.getBeforeState();
        String image3 = beforeState10 != null ? beforeState10.getImage() : null;
        CountdownState beforeState11 = countdownCardItem.getBeforeState();
        CTA ctaB = b(title3, image3, beforeState11 != null ? beforeState11.getModuleCta() : null, com.disney.wdpro.park.analytics.a.LINK_TYPE_CONTENT);
        String analyticsListValue = countdownCardItem.getAnalyticsListValue();
        CountdownCardModule.CountDown countdown = countdownCardItem.getCountdown();
        Long lValueOf = (countdown == null || (timestamp = countdown.getTimestamp()) == null) ? null : Long.valueOf(timestamp.getTime());
        CountdownState beforeState12 = countdownCardItem.getBeforeState();
        ImageDefinition imageDefinition2 = new ImageDefinition(beforeState12 != null ? beforeState12.getImage() : null, (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null);
        CountdownState afterState = countdownCardItem.getAfterState();
        ImageDefinition imageDefinition3 = new ImageDefinition(afterState != null ? afterState.getImage() : null, (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null);
        CountdownState afterState2 = countdownCardItem.getAfterState();
        TextProperties title4 = afterState2 != null ? afterState2.getTitle() : null;
        CountdownState afterState3 = countdownCardItem.getAfterState();
        String image4 = afterState3 != null ? afterState3.getImage() : null;
        CountdownState afterState4 = countdownCardItem.getAfterState();
        CTA ctaA3 = a(title4, image4, afterState4 != null ? afterState4.getPrimaryCta() : null, com.disney.wdpro.park.analytics.a.PRIMARY_BUTTON_ID);
        CountdownState afterState5 = countdownCardItem.getAfterState();
        TextProperties title5 = afterState5 != null ? afterState5.getTitle() : null;
        CountdownState afterState6 = countdownCardItem.getAfterState();
        String image5 = afterState6 != null ? afterState6.getImage() : null;
        CountdownState afterState7 = countdownCardItem.getAfterState();
        CTA ctaA4 = a(title5, image5, afterState7 != null ? afterState7.getSecondaryCta() : null, com.disney.wdpro.park.analytics.a.SECONDARY_BUTTON_ID);
        CountdownState afterState8 = countdownCardItem.getAfterState();
        TextProperties title6 = afterState8 != null ? afterState8.getTitle() : null;
        CountdownState afterState9 = countdownCardItem.getAfterState();
        String image6 = afterState9 != null ? afterState9.getImage() : null;
        CountdownState afterState10 = countdownCardItem.getAfterState();
        CTA ctaB2 = b(title6, image6, afterState10 != null ? afterState10.getModuleCta() : null, com.disney.wdpro.park.analytics.a.LINK_TYPE_CONTENT);
        CountdownState afterState11 = countdownCardItem.getAfterState();
        Text textD3 = d(afterState11 != null ? afterState11.getTitle() : null);
        CountdownCardModule.CountDown countdown2 = countdownCardItem.getCountdown();
        Text textD4 = d((countdown2 == null || (days = countdown2.getDays()) == null) ? null : days.getLabel());
        CountdownCardModule.CountDown countdown3 = countdownCardItem.getCountdown();
        Text textD5 = d((countdown3 == null || (hours = countdown3.getHours()) == null) ? null : hours.getLabel());
        CountdownCardModule.CountDown countdown4 = countdownCardItem.getCountdown();
        Text textD6 = d((countdown4 == null || (minutes = countdown4.getMinutes()) == null) ? null : minutes.getLabel());
        CountdownCardModule.CountDown countdown5 = countdownCardItem.getCountdown();
        Text textD7 = d((countdown5 == null || (seconds = countdown5.getSeconds()) == null) ? null : seconds.getLabel());
        CountdownState beforeState13 = countdownCardItem.getBeforeState();
        Text textC = c(beforeState13 != null ? beforeState13.getImageAccessibility() : null);
        CountdownState afterState12 = countdownCardItem.getAfterState();
        Text textC2 = c(afterState12 != null ? afterState12.getImageAccessibility() : null);
        CountdownCardModule.CountDown countdown6 = countdownCardItem.getCountdown();
        if (countdown6 != null) {
            CountdownTime days2 = countdown6.getDays();
            Digit digit = (days2 == null || (digits4 = days2.getDigits()) == null) ? null : new Digit(digits4.getColor(), Boolean.valueOf(digits4.isHasSubstituteForZero()), Boolean.valueOf(digits4.isHideNonSignificantZeros()), digits4.getZeroImages());
            CountdownTime hours2 = countdown6.getHours();
            Digit digit2 = (hours2 == null || (digits3 = hours2.getDigits()) == null) ? null : new Digit(digits3.getColor(), Boolean.valueOf(digits3.isHasSubstituteForZero()), (Boolean) null, digits3.getZeroImages(), 4, (DefaultConstructorMarker) null);
            CountdownTime minutes2 = countdown6.getMinutes();
            Digit digit3 = (minutes2 == null || (digits2 = minutes2.getDigits()) == null) ? null : new Digit(digits2.getColor(), Boolean.valueOf(digits2.isHasSubstituteForZero()), (Boolean) null, digits2.getZeroImages(), 4, (DefaultConstructorMarker) null);
            CountdownTime seconds2 = countdown6.getSeconds();
            Digit digit4 = (seconds2 == null || (digits = seconds2.getDigits()) == null) ? null : new Digit(digits.getColor(), Boolean.valueOf(digits.isHasSubstituteForZero()), (Boolean) null, digits.getZeroImages(), 4, (DefaultConstructorMarker) null);
            CountdownCardModule.CountDown countdown7 = countdownCardItem.getCountdown();
            countdownDigits = new CountdownDigits(digit, digit2, digit3, digit4, countdown7 != null ? countdown7.getZeroImage() : null);
        } else {
            countdownDigits = null;
        }
        return new ShowcaseBaseCountdownCardItem(module, (String) null, (String) null, (Text) null, ctaA, ctaA2, ctaB, imageDefinition, textD, textD2, (Text) null, (ImageOrientation) null, (Map) null, (CardItem.Feature) null, analyticsListValue, lValueOf, imageDefinition2, imageDefinition3, ctaA3, ctaA4, ctaB2, textD3, textD4, textD5, textD6, textD7, textC, textC2, countdownDigits, (String) null, 536886286, (DefaultConstructorMarker) null);
    }

    @NotNull
    public /* bridge */ String getMinAppVersion(@NotNull Constraints constraints) {
        return super.getMinAppVersion(constraints);
    }

    public void onRefreshRequested(@NotNull CardsWriter writer, @NotNull Constraints newConstraints) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        CountdownCardModule countdownCardModuleF = this.countDownRepository.f();
        Date date = new Date();
        Date beginShowing = countdownCardModuleF != null ? countdownCardModuleF.getBeginShowing() : null;
        Date stopShowing = countdownCardModuleF != null ? countdownCardModuleF.getStopShowing() : null;
        String minAppVersion = countdownCardModuleF != null ? countdownCardModuleF.getMinAppVersion() : null;
        if (beginShowing == null || stopShowing == null) {
            writer.delete(CardItem.Module.COUNTDOWN);
            return;
        }
        if (!date.after(beginShowing) || !date.before(stopShowing) || !this.appVersionUtils.b(minAppVersion, false)) {
            writer.delete(CardItem.Module.COUNTDOWN);
            return;
        }
        ShowcaseBaseCountdownCardItem showcaseBaseCountdownCardItemE = e(countdownCardModuleF);
        Intrinsics.checkNotNull(showcaseBaseCountdownCardItemE, "null cannot be cast to non-null type com.disney.wdpro.support.dashboard.CardItem");
        writer.upsert(showcaseBaseCountdownCardItemE);
    }

    public /* bridge */ void onStopRefresh() {
        super.onStopRefresh();
    }
}
