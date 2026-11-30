package sl;

import android.content.Context;
import android.graphics.Bitmap;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.commons.deeplink.k0;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.eservices_ui.commons.domain.ResortCardManager;
import com.disney.wdpro.eservices_ui.commons.ui.model.ResortCardViewModel;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.park.analytics.f;
import com.disney.wdpro.park.util.o;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardSource;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.ShowcaseSmallCardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import java.io.IOException;
import java.util.Date;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vk.k;

/* JADX INFO: loaded from: classes32.dex */
@Singleton
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 62\u00020\u0001:\u0001'B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\"\u0010!J5\u0010'\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#0&2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010%\u001a\u00020#H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010.\u001a\u00020-2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00102R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00103R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00104R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00105¨\u00067"}, d2 = {"Lsl/a;", "Lcom/disney/wdpro/support/dashboard/CardSource;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/android/mdx/dashboard/commands/a;", "myPlansIDCManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardManager;", "resortCardManager", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "Lcom/disney/wdpro/park/util/o;", "localizationUtils", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/android/mdx/dashboard/commands/a;Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardManager;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/park/analytics/f;Lcom/disney/wdpro/park/util/o;)V", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "Lcom/disney/wdpro/support/dashboard/ShowcaseSmallCardItem;", "d", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)Lcom/disney/wdpro/support/dashboard/ShowcaseSmallCardItem;", "Ljava/util/Date;", "startTime", "endTime", "Lcom/disney/wdpro/support/dashboard/Text;", "f", "(Ljava/util/Date;Ljava/util/Date;)Lcom/disney/wdpro/support/dashboard/Text;", "Lcom/disney/wdpro/eservices_ui/commons/ui/model/ResortCardViewModel;", "resortCardViewModel", "Lcom/disney/wdpro/support/dashboard/CTA;", "c", "(Lcom/disney/wdpro/eservices_ui/commons/ui/model/ResortCardViewModel;Lcom/disney/wdpro/service/model/resort/ResortItem;)Lcom/disney/wdpro/support/dashboard/CTA;", "e", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)Lcom/disney/wdpro/support/dashboard/CTA;", "b", "", "ctaText", "buttonType", "", "a", "(Ljava/lang/String;Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;)Ljava/util/Map;", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "Lcom/disney/wdpro/support/dashboard/Constraints;", "newConstraints", "", "onRefreshRequested", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;)V", "Landroid/content/Context;", "Lcom/disney/wdpro/android/mdx/dashboard/commands/a;", "Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardManager;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/park/analytics/f;", "Lcom/disney/wdpro/park/util/o;", "Companion", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class a implements CardSource {

    @NotNull
    private static final String EMPTY_STRING = "";

    @NotNull
    private static final String HYPHEN = "-";

    @NotNull
    private final f analyticsUtil;

    @NotNull
    private final Context context;

    @NotNull
    private final o localizationUtils;

    @NotNull
    private final com.disney.wdpro.android.mdx.dashboard.commands.a myPlansIDCManager;

    @NotNull
    private final ResortCardManager resortCardManager;

    @NotNull
    private final x time;

    @Inject
    public a(@NotNull Context context, @NotNull com.disney.wdpro.android.mdx.dashboard.commands.a aVar, @NotNull ResortCardManager resortCardManager, @NotNull x xVar, @NotNull f fVar, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(aVar, "myPlansIDCManager");
        Intrinsics.checkNotNullParameter(resortCardManager, "resortCardManager");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(fVar, "analyticsUtil");
        Intrinsics.checkNotNullParameter(oVar, "localizationUtils");
        this.context = context;
        this.myPlansIDCManager = aVar;
        this.resortCardManager = resortCardManager;
        this.time = xVar;
        this.analyticsUtil = fVar;
        this.localizationUtils = oVar;
    }

    private final Map<String, String> a(String ctaText, ResortItem resortItem, String buttonType) {
        Map<String, String> mapI = f.i(this.analyticsUtil, ctaText, resortItem.getName(), "", CardItem.Module.RESORT_RESERVATION, buttonType, (String) null, (String) null, (String) null, 224, (Object) null);
        mapI.put("booking.date", this.time.h(resortItem.getStartDateTime(), "yyyy/MM/dd"));
        x xVar = this.time;
        mapI.put("booking.window", String.valueOf(xVar.f(xVar.w(), resortItem.getStartDateTime())));
        return mapI;
    }

    private final CTA b(ResortItem resortItem) {
        String reservationNumber = resortItem.getReservationNumber();
        if (reservationNumber == null) {
            return null;
        }
        String str = k0.RESORT_DETAILS.getLink() + "?tpsId=" + reservationNumber;
        String strA = this.localizationUtils.a(k.cb_dashboardConfig_resortReservationMyResort);
        return new CTA(new Text(strA, strA, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null), new Action.DeepLink(str, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), a("", resortItem, "Content"), (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
    }

    private final CTA c(ResortCardViewModel resortCardViewModel, ResortItem resortItem) {
        if (!resortCardViewModel.isMainCtaAvailable()) {
            return null;
        }
        String mainCtaText = resortCardViewModel.getMainCtaText();
        Text text = new Text(mainCtaText == null ? "" : mainCtaText, resortCardViewModel.getMainCtaAccessibilityText(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null);
        String mainCtaDeeplink = resortCardViewModel.getMainCtaDeeplink();
        return new CTA(text, new Action.DeepLink(mainCtaDeeplink == null ? "" : mainCtaDeeplink, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), a(resortCardViewModel.getMainCtaText(), resortItem, "PrimaryButton"), (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
    }

    private final ShowcaseSmallCardItem d(ResortItem resortItem) {
        ResortCardViewModel resortCardViewModel = this.resortCardManager.getResortCardViewModel(resortItem);
        TextStyle textStyle = resortCardViewModel.needsExplanatoryTextCheckmark() ? TextStyle.VERIFIED : TextStyle.DEFAULT;
        String strA = this.localizationUtils.a(k.cb_dashboardConfig_resortReservationModuleName);
        CardItem.Module module = CardItem.Module.RESORT_RESERVATION;
        String name = resortItem.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        Text text = new Text(name, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
        Text textF = f(resortItem.getStartDateTime(), resortItem.getEndDateTime());
        Text text2 = new Text(strA, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
        String explanatoryText = resortCardViewModel.getExplanatoryText();
        Text text3 = explanatoryText != null ? new Text(explanatoryText, resortCardViewModel.getExplanatoryAccessibilityText(), textStyle, (String) null, (ColorUI) null, (ColorUI) null, 56, (DefaultConstructorMarker) null) : null;
        ImageDefinition imageDefinition = new ImageDefinition("dashboard/resortReservation.json", ImageType.ANIMATION, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null);
        CTA ctaC = c(resortCardViewModel, resortItem);
        CTA ctaE = e(resortItem);
        CTA ctaB = b(resortItem);
        Pair pair = TuplesKt.to("link.category", "Dashboard");
        Pair pair2 = TuplesKt.to("page.detailname", resortItem.getName());
        x xVar = this.time;
        return new ShowcaseSmallCardItem(module, (String) null, (String) null, text2, 0L, ctaC, ctaE, ctaB, imageDefinition, text, textF, text3, (Integer) null, MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to("booking.window", String.valueOf(xVar.f(xVar.w(), resortItem.getStartDateTime()))), TuplesKt.to("confirmation", resortItem.getConfirmationNumber()), TuplesKt.to("trackDashboard", UXProxyConstants.FlowControl.TRUE_VALUE)}), 4118, (DefaultConstructorMarker) null);
    }

    private final CTA e(ResortItem resortItem) {
        String reservationNumber = resortItem.getReservationNumber();
        if (reservationNumber == null) {
            return null;
        }
        String str = k0.RESORT_DETAILS.getLink() + "?tpsId=" + reservationNumber;
        String strA = this.localizationUtils.a(k.cb_dashboardConfig_resortReservationMyResort);
        return new CTA(new Text(strA, strA, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null), new Action.DeepLink(str, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), a(strA, resortItem, "SecondaryButton"), (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
    }

    private final Text f(Date startTime, Date endTime) {
        if (startTime == null || endTime == null) {
            return null;
        }
        String str = this.time.A(startTime) + " - " + this.time.A(endTime);
        return new Text(str, StringsKt.replace$default(str, HYPHEN, this.localizationUtils.a(k.cb_dashboardConfig_accessibilityTo), false, 4, (Object) null), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null);
    }

    @NotNull
    public /* bridge */ String getMinAppVersion(@NotNull Constraints constraints) {
        return super.getMinAppVersion(constraints);
    }

    public void onRefreshRequested(@NotNull CardsWriter writer, @NotNull Constraints newConstraints) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        if (!newConstraints.getAuthenticated()) {
            writer.delete(CardItem.Module.RESORT_RESERVATION);
            return;
        }
        try {
            ResortItem resortItem = (ResortItem) this.myPlansIDCManager.c().h();
            if (resortItem != null) {
                writer.upsert(d(resortItem));
            } else {
                writer.delete(CardItem.Module.RESORT_RESERVATION);
            }
        } catch (IOException unused) {
        }
    }

    public /* bridge */ void onStopRefresh() {
        super.onStopRefresh();
    }
}
