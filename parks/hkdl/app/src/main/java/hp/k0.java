package hp;

import com.disney.wdpro.facility.dto.ContextDTO;
import com.disney.wdpro.facility.dto.ModuleContentDTO;
import com.disney.wdpro.facility.dto.OnBoardingCTAContentDTO;
import com.disney.wdpro.facility.dto.OnBoardingDTO;
import com.disney.wdpro.facility.dto.OnBoardingMediaDTO;
import com.disney.wdpro.facility.dto.OnBoardingModuleDTO;
import com.disney.wdpro.facility.dto.OnBoardingPlaceholder;
import com.disney.wdpro.facility.dto.OnBoardingStatesDTO;
import com.disney.wdpro.facility.model.CTA;
import com.disney.wdpro.facility.model.DashboardOnBoardingModule;
import com.disney.wdpro.facility.model.DashboardPermissionItem;
import com.disney.wdpro.facility.model.PermissionCardGuestStage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00102\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0011"}, d2 = {"Lhp/k0;", "Ljs/c0;", "Lep/w;", "database", "Lep/i;", "channel", "<init>", "(Lep/w;Lep/i;)V", "Lcom/disney/wdpro/facility/dto/OnBoardingDTO;", "b", "()Lcom/disney/wdpro/facility/dto/OnBoardingDTO;", "Lcom/disney/wdpro/facility/model/DashboardOnBoardingModule;", "a", "()Lcom/disney/wdpro/facility/model/DashboardOnBoardingModule;", "Lep/w;", "Lep/i;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBOnBoardingDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBOnBoardingDAO.kt\ncom/disney/wdpro/dash/dao/CBOnBoardingDAO\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,95:1\n1869#2:96\n1869#2:97\n1869#2:98\n1869#2,2:99\n1870#2:101\n1870#2:102\n1870#2:103\n*S KotlinDebug\n*F\n+ 1 CBOnBoardingDAO.kt\ncom/disney/wdpro/dash/dao/CBOnBoardingDAO\n*L\n37#1:96\n45#1:97\n49#1:98\n50#1:99,2\n49#1:101\n45#1:102\n37#1:103\n*E\n"})
public final class k0 implements js.c0 {
    private final ln0.i channel;
    private final ln0.w database;

    public k0(ln0.w wVar, ln0.i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        this.database = wVar;
        this.channel = iVar;
    }

    private final OnBoardingDTO b() {
        ln0.w wVar = this.database;
        dp.g document = wVar.getDocument(wVar.getDocumentMetaId("dashboard-onboarding-card-module", this.channel), OnBoardingDTO.class, null);
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        return (OnBoardingDTO) CollectionsKt.firstOrNull(document);
    }

    @Override // js.c0
    public DashboardOnBoardingModule a() {
        DashboardOnBoardingModule dashboardOnBoardingModule;
        OnBoardingModuleDTO onBoardingModuleDTO;
        OnBoardingModuleDTO onBoardingModuleDTO2;
        Iterator it;
        OnBoardingDTO onBoardingDTOB = b();
        if (onBoardingDTOB == null) {
            return null;
        }
        try {
            OnBoardingModuleDTO module = onBoardingDTOB.getModule();
            ContextDTO context = module.getContext();
            List<ModuleContentDTO> module_content = module.getModule_content();
            ArrayList arrayList = new ArrayList();
            if (module_content != null) {
                for (ModuleContentDTO moduleContentDTO : module_content) {
                    OnBoardingMediaDTO media = moduleContentDTO.getMedia();
                    ContextDTO context2 = moduleContentDTO.getContext();
                    ArrayList arrayList2 = new ArrayList();
                    Map<String, String> serviceResponse = moduleContentDTO.getServiceResponse();
                    List<OnBoardingStatesDTO> states = moduleContentDTO.getStates();
                    if (states != null) {
                        CTA cta = null;
                        CTA cta2 = null;
                        CTA cta3 = null;
                        for (OnBoardingStatesDTO onBoardingStatesDTO : states) {
                            List<String> stateIDs = onBoardingStatesDTO.getStateIDs();
                            if (stateIDs == null || stateIDs.isEmpty()) {
                                onBoardingModuleDTO = module;
                                moduleContentDTO.getId();
                                onBoardingStatesDTO.getStateID();
                            } else {
                                List<String> stateIDs2 = onBoardingStatesDTO.getStateIDs();
                                dashboardOnBoardingModule = null;
                                try {
                                    Intrinsics.checkNotNullExpressionValue(stateIDs2, "getStateIDs(...)");
                                    Iterator it2 = stateIDs2.iterator();
                                    while (it2.hasNext()) {
                                        String str = (String) it2.next();
                                        List<OnBoardingCTAContentDTO> ctas = onBoardingStatesDTO.getCtas();
                                        if (ctas != null) {
                                            for (OnBoardingCTAContentDTO onBoardingCTAContentDTO : ctas) {
                                                if (onBoardingCTAContentDTO.getCtaType() != null) {
                                                    onBoardingModuleDTO2 = module;
                                                    String ctaType = onBoardingCTAContentDTO.getCtaType();
                                                    it = it2;
                                                    Intrinsics.checkNotNullExpressionValue(ctaType, "getCtaType(...)");
                                                    if (ctaType.length() != 0 && !Intrinsics.areEqual(onBoardingCTAContentDTO.getCtaType(), "primary")) {
                                                        if (Intrinsics.areEqual(onBoardingCTAContentDTO.getCtaType(), "learnMoreLabel")) {
                                                            cta3 = new CTA(onBoardingCTAContentDTO.getTitleAccessibility(), onBoardingCTAContentDTO.getAnalyticsLinkId(), onBoardingCTAContentDTO.getTitle(), onBoardingCTAContentDTO.getUrl(), onBoardingCTAContentDTO.getIcon(), null);
                                                        }
                                                    }
                                                    it2 = it;
                                                    module = onBoardingModuleDTO2;
                                                } else {
                                                    onBoardingModuleDTO2 = module;
                                                    it = it2;
                                                }
                                                String stateID = onBoardingCTAContentDTO.getStateID();
                                                if (Intrinsics.areEqual(stateID, "completed_cta")) {
                                                    cta = new CTA(onBoardingCTAContentDTO.getTitleAccessibility(), onBoardingCTAContentDTO.getAnalyticsLinkId(), onBoardingCTAContentDTO.getTitle(), onBoardingCTAContentDTO.getUrl(), onBoardingCTAContentDTO.getIcon(), null);
                                                } else if (Intrinsics.areEqual(stateID, "uncompleted_cta")) {
                                                    cta2 = new CTA(onBoardingCTAContentDTO.getTitleAccessibility(), onBoardingCTAContentDTO.getAnalyticsLinkId(), onBoardingCTAContentDTO.getTitle(), onBoardingCTAContentDTO.getUrl(), onBoardingCTAContentDTO.getIcon(), null);
                                                }
                                                it2 = it;
                                                module = onBoardingModuleDTO2;
                                            }
                                        }
                                        CTA cta4 = cta;
                                        CTA cta5 = cta2;
                                        CTA cta6 = cta3;
                                        arrayList2.add(new PermissionCardGuestStage(str, onBoardingStatesDTO.getTitle(), onBoardingStatesDTO.getSubtitle(), onBoardingStatesDTO.getTitleAccessibility(), onBoardingStatesDTO.getSubtitleAccessibility(), cta5, cta4, cta6));
                                        it2 = it2;
                                        cta2 = cta5;
                                        cta = cta4;
                                        cta3 = cta6;
                                        module = module;
                                    }
                                    onBoardingModuleDTO = module;
                                } catch (Exception e) {
                                    e = e;
                                    e.getMessage();
                                    return dashboardOnBoardingModule;
                                }
                            }
                            module = onBoardingModuleDTO;
                        }
                    }
                    OnBoardingModuleDTO onBoardingModuleDTO3 = module;
                    String id = moduleContentDTO.getId();
                    String accessibility = media.getAccessibility();
                    OnBoardingPlaceholder placeholder = media.getPlaceholder();
                    String image = placeholder != null ? placeholder.getImage() : null;
                    arrayList.add(new DashboardPermissionItem(id, accessibility, image, media.getUrl(), "#" + context2.getBackgroundHexStart(), "#" + context2.getBackgroundHexEnd(), context2.getOsEnabled(), moduleContentDTO.getMinAppVersion(), serviceResponse, arrayList2));
                    module = onBoardingModuleDTO3;
                }
            }
            OnBoardingModuleDTO onBoardingModuleDTO4 = module;
            dashboardOnBoardingModule = null;
            return new DashboardOnBoardingModule(onBoardingModuleDTO4.getId(), onBoardingModuleDTO4.getTemplateId(), onBoardingModuleDTO4.getMinAppVersion(), onBoardingModuleDTO4.getAnalyticsListValue(), context.getAutoPaginate(), context.getCloseButtonOnLastCard(), context.getHoursBetweenShowing(), arrayList);
        } catch (Exception e2) {
            e = e2;
            dashboardOnBoardingModule = null;
        }
    }
}
