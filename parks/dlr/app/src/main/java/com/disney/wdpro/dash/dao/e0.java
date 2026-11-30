package com.disney.wdpro.dash.dao;

import com.disney.wdpro.facility.dto.DscribeDeeplinkDTO;
import com.disney.wdpro.facility.dto.DscribeMediaDTO;
import com.disney.wdpro.facility.dto.HealthCheckModuleDTO;
import com.disney.wdpro.facility.dto.HealthCheckModuleId;
import com.disney.wdpro.facility.dto.KnowBeforeModuleId;
import com.disney.wdpro.facility.model.CTA;
import com.disney.wdpro.facility.model.DashboardCardModule;
import com.disney.wdpro.facility.model.HealthAdvisoryModel;
import com.disney.wdpro.facility.model.HealthGuidelines;
import com.disney.wdpro.facility.model.HealthGuidelinesHeader;
import com.disney.wdpro.facility.model.MobileThumbnailUrl;
import com.disney.wdpro.facility.model.ThankYouModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00192\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0015\u001a\u00020\u0014*\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/dash/dao/e0;", "Lyn/x;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;)V", "Lcom/disney/wdpro/facility/dto/HealthCheckModuleDTO;", "e", "()Lcom/disney/wdpro/facility/dto/HealthCheckModuleDTO;", "Lcom/disney/wdpro/facility/model/ThankYouModel;", "b", "()Lcom/disney/wdpro/facility/model/ThankYouModel;", "Lcom/disney/wdpro/facility/model/HealthAdvisoryModel;", "a", "()Lcom/disney/wdpro/facility/model/HealthAdvisoryModel;", "Lcom/disney/wdpro/facility/model/HealthGuidelines;", "c", "()Lcom/disney/wdpro/facility/model/HealthGuidelines;", "", "d", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBHealthCheckDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBHealthCheckDAO.kt\ncom/disney/wdpro/dash/dao/CBHealthCheckDAO\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,164:1\n1#2:165\n1869#3,2:166\n1869#3,2:168\n1869#3:170\n1869#3,2:171\n1252#3,4:173\n1870#3:177\n*S KotlinDebug\n*F\n+ 1 CBHealthCheckDAO.kt\ncom/disney/wdpro/dash/dao/CBHealthCheckDAO\n*L\n46#1:166,2\n72#1:168,2\n100#1:170\n111#1:171,2\n125#1:173,4\n100#1:177\n*E\n"})
public final class e0 implements yn.x {

    @NotNull
    private static final String CONFIRMED_CTA_ID = "confirmed_cta";

    @NotNull
    private static final String CONFIRMED_IMAGE_ID = "confirmedImage";

    @NotNull
    private static final String DOC_HEALTH_ID = "health-check";

    @NotNull
    private static final String MODULE_ADVISOR_ID = "healthAdvisory";

    @NotNull
    private static final String MODULE_GUIDELINES_ID = "knowBeforeYouGo";

    @NotNull
    private static final String MODULE_THANKYOU_ID = "thankYou";

    @NotNull
    private static final String SUBMODULE_ADVISORY_ID = "healthAdvisoryModule";

    @NotNull
    private static final String SUBMODULE_HEADER_ID = "header";

    @NotNull
    private static final String UNCONFIRMED_CTA_ID = "not_confirmed_cta";

    @NotNull
    private static final String UNCONFIRMED_IMAGE_ID = "deniedImage";

    @NotNull
    private final com.disney.wdpro.dash.couchbase.i channel;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.w database;

    public e0(@NotNull com.disney.wdpro.dash.couchbase.w wVar, @NotNull com.disney.wdpro.dash.couchbase.i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        this.database = wVar;
        this.channel = iVar;
    }

    private final HealthCheckModuleDTO e() {
        com.disney.wdpro.dash.couchbase.w wVar = this.database;
        com.disney.wdpro.dash.g document = wVar.getDocument(wVar.getDocumentMetaId(DOC_HEALTH_ID, this.channel), HealthCheckModuleDTO.class, null);
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        return (HealthCheckModuleDTO) CollectionsKt.firstOrNull(document);
    }

    @Nullable
    public HealthAdvisoryModel a() {
        Object next;
        CTA cta;
        CTA cta2;
        HealthCheckModuleId.HealthCheckConfigurations configurations;
        HealthCheckModuleId.HealthCheckConfigurations configurations2;
        HealthCheckModuleId.HealthCheckConfigurations configurations3;
        String hideActionsIfReviewed;
        HealthCheckModuleId.HealthCheckSections sections;
        HealthCheckModuleId.HealthCheckSections sections2;
        String body;
        List<DscribeDeeplinkDTO> deepLinks;
        HealthCheckModuleDTO healthCheckModuleDTOE = e();
        String negativeActionId = null;
        if (healthCheckModuleDTOE == null) {
            return null;
        }
        List modules = healthCheckModuleDTOE.getModules();
        Intrinsics.checkNotNullExpressionValue(modules, "getModules(...)");
        Iterator it = modules.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(MODULE_ADVISOR_ID, ((HealthCheckModuleId) next).getId()));
        HealthCheckModuleId healthCheckModuleId = (HealthCheckModuleId) next;
        if (healthCheckModuleId == null || (deepLinks = healthCheckModuleId.getDeepLinks()) == null) {
            cta = null;
            cta2 = null;
        } else {
            CTA cta3 = null;
            CTA cta4 = null;
            for (DscribeDeeplinkDTO dscribeDeeplinkDTO : deepLinks) {
                String str = dscribeDeeplinkDTO.id;
                if (Intrinsics.areEqual(str, CONFIRMED_CTA_ID)) {
                    String str2 = dscribeDeeplinkDTO.title;
                    cta4 = new CTA(str2, dscribeDeeplinkDTO.analyticsLinkId, str2, dscribeDeeplinkDTO.href);
                } else if (Intrinsics.areEqual(str, UNCONFIRMED_CTA_ID)) {
                    String str3 = dscribeDeeplinkDTO.title;
                    cta3 = new CTA(str3, dscribeDeeplinkDTO.analyticsLinkId, str3, dscribeDeeplinkDTO.href);
                }
            }
            cta2 = cta3;
            cta = cta4;
        }
        String strD = (healthCheckModuleId == null || (sections2 = healthCheckModuleId.getSections()) == null || (body = sections2.getBody()) == null) ? null : d(body);
        String headerTitle = (healthCheckModuleId == null || (sections = healthCheckModuleId.getSections()) == null) ? null : sections.getHeaderTitle();
        Boolean boolValueOf = (healthCheckModuleId == null || (configurations3 = healthCheckModuleId.getConfigurations()) == null || (hideActionsIfReviewed = configurations3.getHideActionsIfReviewed()) == null) ? null : Boolean.valueOf(Boolean.parseBoolean(hideActionsIfReviewed));
        String positiveActionId = (healthCheckModuleId == null || (configurations2 = healthCheckModuleId.getConfigurations()) == null) ? null : configurations2.getPositiveActionId();
        if (healthCheckModuleId != null && (configurations = healthCheckModuleId.getConfigurations()) != null) {
            negativeActionId = configurations.getNegativeActionId();
        }
        return new HealthAdvisoryModel(strD, headerTitle, cta, cta2, boolValueOf, positiveActionId, negativeActionId);
    }

    @Nullable
    public ThankYouModel b() {
        Object next;
        MobileThumbnailUrl mobileThumbnailUrl;
        MobileThumbnailUrl mobileThumbnailUrl2;
        HealthCheckModuleId.HealthCheckSections sections;
        HealthCheckModuleId.HealthCheckSections sections2;
        String statusDeniedBody;
        HealthCheckModuleId.HealthCheckSections sections3;
        HealthCheckModuleId.HealthCheckSections sections4;
        String statusConfirmedBody;
        HealthCheckModuleId.HealthCheckSections sections5;
        List<DscribeMediaDTO> media;
        List deepLinks;
        HealthCheckModuleDTO healthCheckModuleDTOE = e();
        String statusDeniedTitle = null;
        if (healthCheckModuleDTOE == null) {
            return null;
        }
        List modules = healthCheckModuleDTOE.getModules();
        Intrinsics.checkNotNullExpressionValue(modules, "getModules(...)");
        Iterator it = modules.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual("thankYou", ((HealthCheckModuleId) next).getId()));
        HealthCheckModuleId healthCheckModuleId = (HealthCheckModuleId) next;
        DscribeDeeplinkDTO dscribeDeeplinkDTO = (healthCheckModuleId == null || (deepLinks = healthCheckModuleId.getDeepLinks()) == null) ? null : (DscribeDeeplinkDTO) deepLinks.get(0);
        CTA cta = new CTA(dscribeDeeplinkDTO != null ? dscribeDeeplinkDTO.title : null, dscribeDeeplinkDTO != null ? dscribeDeeplinkDTO.analyticsLinkId : null, dscribeDeeplinkDTO != null ? dscribeDeeplinkDTO.title : null, dscribeDeeplinkDTO != null ? dscribeDeeplinkDTO.href : null);
        if (healthCheckModuleId == null || (media = healthCheckModuleId.getMedia()) == null) {
            mobileThumbnailUrl = null;
            mobileThumbnailUrl2 = null;
        } else {
            MobileThumbnailUrl mobileThumbnailUrl3 = null;
            MobileThumbnailUrl mobileThumbnailUrl4 = null;
            for (DscribeMediaDTO dscribeMediaDTO : media) {
                String str = dscribeMediaDTO.id;
                if (Intrinsics.areEqual(str, "confirmedImage")) {
                    mobileThumbnailUrl3 = new MobileThumbnailUrl(dscribeMediaDTO.getUrl(), dscribeMediaDTO.type, dscribeMediaDTO.transcodeTemplate);
                } else if (Intrinsics.areEqual(str, "deniedImage")) {
                    mobileThumbnailUrl4 = new MobileThumbnailUrl(dscribeMediaDTO.getUrl(), dscribeMediaDTO.type, dscribeMediaDTO.transcodeTemplate);
                }
            }
            mobileThumbnailUrl = mobileThumbnailUrl3;
            mobileThumbnailUrl2 = mobileThumbnailUrl4;
        }
        String headerTitle = (healthCheckModuleId == null || (sections5 = healthCheckModuleId.getSections()) == null) ? null : sections5.getHeaderTitle();
        String strD = (healthCheckModuleId == null || (sections4 = healthCheckModuleId.getSections()) == null || (statusConfirmedBody = sections4.getStatusConfirmedBody()) == null) ? null : d(statusConfirmedBody);
        String statusConfirmedTitle = (healthCheckModuleId == null || (sections3 = healthCheckModuleId.getSections()) == null) ? null : sections3.getStatusConfirmedTitle();
        String strD2 = (healthCheckModuleId == null || (sections2 = healthCheckModuleId.getSections()) == null || (statusDeniedBody = sections2.getStatusDeniedBody()) == null) ? null : d(statusDeniedBody);
        if (healthCheckModuleId != null && (sections = healthCheckModuleId.getSections()) != null) {
            statusDeniedTitle = sections.getStatusDeniedTitle();
        }
        return new ThankYouModel(headerTitle, strD, statusConfirmedTitle, strD2, statusDeniedTitle, mobileThumbnailUrl, mobileThumbnailUrl2, cta);
    }

    @Nullable
    public HealthGuidelines c() {
        Object next;
        HealthGuidelinesHeader healthGuidelinesHeader;
        DashboardCardModule dashboardCardModule;
        HealthCheckModuleId.HealthCheckSections sections;
        HealthCheckModuleId.HealthCheckSections sections2;
        String body;
        List<KnowBeforeModuleId> modules;
        CTA cta;
        CTA cta2;
        HealthCheckModuleDTO healthCheckModuleDTOE = e();
        String headerTitle = null;
        if (healthCheckModuleDTOE == null) {
            return null;
        }
        List modules2 = healthCheckModuleDTOE.getModules();
        Intrinsics.checkNotNullExpressionValue(modules2, "getModules(...)");
        Iterator it = modules2.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(MODULE_GUIDELINES_ID, ((HealthCheckModuleId) next).getId()));
        HealthCheckModuleId healthCheckModuleId = (HealthCheckModuleId) next;
        String analyticsListValue = healthCheckModuleDTOE.getConfigurations().getAnalyticsListValue();
        if (healthCheckModuleId == null || (modules = healthCheckModuleId.getModules()) == null) {
            healthGuidelinesHeader = null;
            dashboardCardModule = null;
        } else {
            healthGuidelinesHeader = null;
            dashboardCardModule = null;
            for (KnowBeforeModuleId knowBeforeModuleId : modules) {
                String id = knowBeforeModuleId.getId();
                if (id != null) {
                    int iHashCode = id.hashCode();
                    if (iHashCode != -1221270899) {
                        if (iHashCode == 1841592833 && id.equals(SUBMODULE_ADVISORY_ID)) {
                            List<DscribeDeeplinkDTO> deepLinks = knowBeforeModuleId.getDeepLinks();
                            if (deepLinks != null) {
                                CTA cta3 = null;
                                CTA cta4 = null;
                                for (DscribeDeeplinkDTO dscribeDeeplinkDTO : deepLinks) {
                                    String str = dscribeDeeplinkDTO.id;
                                    if (Intrinsics.areEqual(str, p.PRIMARY_CTA)) {
                                        String str2 = dscribeDeeplinkDTO.title;
                                        cta3 = new CTA(str2, dscribeDeeplinkDTO.analyticsLinkId, str2, dscribeDeeplinkDTO.href);
                                    } else if (Intrinsics.areEqual(str, p.SECONDARY_CTA)) {
                                        String str3 = dscribeDeeplinkDTO.title;
                                        cta4 = new CTA(str3, dscribeDeeplinkDTO.analyticsLinkId, str3, dscribeDeeplinkDTO.href);
                                    }
                                }
                                cta = cta3;
                                cta2 = cta4;
                            } else {
                                cta = null;
                                cta2 = null;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            List<DscribeMediaDTO> media = knowBeforeModuleId.getMedia();
                            if (media != null) {
                                for (DscribeMediaDTO dscribeMediaDTO : media) {
                                    linkedHashMap.put(dscribeMediaDTO.id, new MobileThumbnailUrl(dscribeMediaDTO.getUrl(), dscribeMediaDTO.type, dscribeMediaDTO.transcodeTemplate));
                                }
                            }
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            KnowBeforeModuleId.KnowBeforeSections sections3 = knowBeforeModuleId.getSections();
                            if (sections3 != null) {
                                linkedHashMap2.put("confirmedImage", CollectionsKt.listOf(new String[]{sections3.getConfirmedStateCardTitle(), sections3.getConfirmedStateCardSubtitle()}));
                                linkedHashMap2.put("deniedImage", CollectionsKt.listOf(new String[]{sections3.getDeniedStateCardTitle(), sections3.getDeniedStateCardSubtitle()}));
                                linkedHashMap2.put(p.USER_UNDECIDED, CollectionsKt.listOf(new String[]{sections3.getUnknownStateCardTitle(), sections3.getUnknownStateCardSubtitle()}));
                                linkedHashMap2.put(p.USER_OFFPROPERTY, CollectionsKt.listOf(new String[]{sections3.getUnknownStateCardTitle(), sections3.getUnknownStateCardSubtitle()}));
                            }
                            dashboardCardModule = new DashboardCardModule(knowBeforeModuleId.getId(), (String) null, analyticsListValue, (String) null, (String) null, cta, cta2, linkedHashMap, linkedHashMap2, (List) null, (Boolean) null);
                        }
                    } else if (id.equals("header")) {
                        KnowBeforeModuleId.KnowBeforeSections sections4 = knowBeforeModuleId.getSections();
                        String templateId = sections4 != null ? sections4.getTemplateId() : null;
                        KnowBeforeModuleId.KnowBeforeSections sections5 = knowBeforeModuleId.getSections();
                        String title = sections5 != null ? sections5.getTitle() : null;
                        KnowBeforeModuleId.KnowBeforeSections sections6 = knowBeforeModuleId.getSections();
                        healthGuidelinesHeader = new HealthGuidelinesHeader(templateId, title, sections6 != null ? sections6.getAccessibilityTitle() : null);
                    }
                }
            }
        }
        String strD = (healthCheckModuleId == null || (sections2 = healthCheckModuleId.getSections()) == null || (body = sections2.getBody()) == null) ? null : d(body);
        if (healthCheckModuleId != null && (sections = healthCheckModuleId.getSections()) != null) {
            headerTitle = sections.getHeaderTitle();
        }
        return new HealthGuidelines(strD, headerTitle, healthGuidelinesHeader, dashboardCardModule);
    }

    @NotNull
    public final String d(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (StringsKt.startsWith$default(str, "<html><header>", false, 2, (Object) null) || StringsKt.endsWith$default(str, "</body></html>", false, 2, (Object) null)) {
            return str;
        }
        return "<html><header><meta name='viewport' content='width=device-width, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0, user-scalable=no'></header><body style=\"margin: 0; padding: 0; \">" + str + "</body></html>";
    }
}
