package bw;

import android.content.Context;
import c20.e;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.facility.flex.CtaDTO;
import com.disney.wdpro.facility.flex.ModuleDTO;
import com.disney.wdpro.facility.flex.TextDTO;
import com.disney.wdpro.facility.flex.TypeDTO;
import com.disney.wdpro.facility.flex.WaitTimeDTO;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.park.hubcampaign.HubCampaignUserPreferencesManager;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.HubFacilityCardItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import com.disney.wdpro.support.flex.Icon;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import v80.i;
import w00.o6;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lbw/a;", "Lc20/e;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/park/hubcampaign/HubCampaignUserPreferencesManager;", "hubCampaignUserPreferencesManager", "Lbp/a;", "appVersionUtils", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/park/hubcampaign/HubCampaignUserPreferencesManager;Lbp/a;)V", "", "index", "Lcom/disney/wdpro/facility/flex/ModuleDTO;", "module", "", "isLargeFacility", "Lcom/disney/wdpro/support/dashboard/CardItem;", "b", "(ILcom/disney/wdpro/facility/flex/ModuleDTO;Z)Lcom/disney/wdpro/support/dashboard/CardItem;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public a(Context context, HubCampaignUserPreferencesManager hubCampaignUserPreferencesManager, bp.a aVar) {
        super(context, hubCampaignUserPreferencesManager, aVar);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(hubCampaignUserPreferencesManager, "hubCampaignUserPreferencesManager");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
    }

    public CardItem b(int index, ModuleDTO module, boolean isLargeFacility) {
        String strColor$default;
        ColorUI iconColor;
        String strColor;
        Intrinsics.checkNotNullParameter(module, "module");
        TypeDTO entityType = module.getEntityType();
        Icon iconL = i.l(entityType != null ? entityType.getIcon() : null);
        TextDTO status = module.getStatus();
        ColorUI colorUIB = i.b(i.j(status != null ? status.getTextColor() : null));
        WaitTimeDTO waitTime = module.getWaitTime();
        Text textS = i.s(waitTime != null ? waitTime.getWaitNumber() : null, (String) null, 1, (Object) null);
        CardItem.Template template = isLargeFacility ? CardItem.Template.HUB_FACILITY_LARGE : CardItem.Template.HUB_FACILITY;
        ColorUI colorUIJ = i.j(module.getBackgroundColor());
        String strColor$default2 = colorUIJ != null ? ColorUI.color$default(colorUIJ, (String) null, 1, (Object) null) : null;
        TypeDTO entityType2 = module.getEntityType();
        Text textR = i.r(entityType2 != null ? entityType2.getTitle() : null, "000000");
        String strQ = i.q(iconL != null ? iconL.getHexCharacter() : null, k(), o6.icon_guest_services);
        String str = (iconL == null || (iconColor = iconL.getIconColor()) == null || (strColor = iconColor.color("000000")) == null) ? "000000" : strColor;
        Text textS2 = i.s(module.getTitle(), (String) null, 1, (Object) null);
        Text textS3 = i.s(module.getSubtitle(), (String) null, 1, (Object) null);
        CtaDTO primaryCta = module.getPrimaryCta();
        CTA ctaH = primaryCta != null ? i.h(primaryCta, i.p(i.e(primaryCta.getAnalytics()), i(index, module), (String) null, 2, (Object) null), (Action) null, 2, (Object) null) : null;
        CtaDTO secondaryCta = module.getSecondaryCta();
        CTA ctaH2 = secondaryCta != null ? i.h(secondaryCta, i.p(i.e(secondaryCta.getAnalytics()), i(index, module), (String) null, 2, (Object) null), (Action) null, 2, (Object) null) : null;
        CtaDTO moduleCta = module.getModuleCta();
        CTA cta = moduleCta != null ? new CTA(new Text("", (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), i.d(moduleCta.getDeepLink()), i.p(i.e(moduleCta.getAnalytics()), i(index, module), (String) null, 2, (Object) null), (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null) : null;
        ColorUI colorUIJ2 = i.j(module.getDividerColor());
        String strColor$default3 = colorUIJ2 != null ? ColorUI.color$default(colorUIJ2, (String) null, 1, (Object) null) : null;
        ImageDefinition imageDefinitionN = i.n(module.getFull(), k(), 0, 2, (Object) null);
        ImageDefinition imageDefinitionN2 = i.n(module.getTop(), k(), 0, 2, (Object) null);
        ImageDefinition imageDefinitionN3 = i.n(module.getBottom(), k(), 0, 2, (Object) null);
        TextDTO status2 = module.getStatus();
        ColorUI colorUIJ3 = i.j(status2 != null ? status2.getBackgroundColor() : null);
        return new HubFacilityCardItem((CardItem.Module) null, (String) null, (String) null, (Text) null, 0L, (String) null, textR, strQ, str, textS2, textS3, ctaH, ctaH2, cta, "line", module.getMobileOrderWaitTime(), module.getMobileOrderServeMethod(), strColor$default3, new Text("", "", (TextStyle) null, ColorUI.color$default(colorUIB, (String) null, 1, (Object) null), (ColorUI) null, colorUIB, 20, (DefaultConstructorMarker) null), (colorUIJ3 == null || (strColor$default = ColorUI.color$default(colorUIJ3, (String) null, 1, (Object) null)) == null) ? "000000" : strColor$default, imageDefinitionN2, imageDefinitionN3, imageDefinitionN, textS, textS, textS, (String) null, (String) null, module.getFacilityId(), strColor$default2, (CardItem.Feature) null, template, 1073741871, (DefaultConstructorMarker) null);
    }
}
