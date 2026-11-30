package sv;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import au.j;
import au.x;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.fragments.PinBubbleCTAFacilityConfig;
import com.disney.wdpro.facilityui.fragments.r3;
import com.squareup.otto.Bus;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ps.f;
import qt.h;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Singleton
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001\u001fB)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0016\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$¨\u0006&"}, d2 = {"Lsv/d;", "Lcom/disney/wdpro/facilityui/fragments/r3;", "Lps/c;", "analyticsTracker", "Lcom/squareup/otto/Bus;", "bus", "Lqt/h;", "facetCategoryConfig", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "<init>", "(Lps/c;Lcom/squareup/otto/Bus;Lqt/h;Lcom/disney/wdpro/commons/config/LiveConfigurations;)V", "Lau/x;", "finderItem", "Lau/j$a;", "faceCategoryType", "Lcom/disney/wdpro/facilityui/fragments/p3;", "c", "(Lau/x;Lau/j$a;)Lcom/disney/wdpro/facilityui/fragments/p3;", "Lcom/disney/wdpro/facility/model/ExperienceInfo$CTASection;", "cta", "Lcom/disney/wdpro/aligator/NavigationEntry;", "e", "(Lcom/disney/wdpro/facility/model/ExperienceInfo$CTASection;Lau/x;)Lcom/disney/wdpro/aligator/NavigationEntry;", "", "facetId", "", "f", "(Lau/x;Ljava/lang/String;)Z", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "a", "(Landroid/content/Context;Lau/x;)Lcom/disney/wdpro/facilityui/fragments/p3;", "Lps/c;", "Lcom/squareup/otto/Bus;", "Lqt/h;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Companion", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMapPinBubbleCtaProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapPinBubbleCtaProvider.kt\ncom/disney/wdpro/hkdl/cta/MapPinBubbleCtaProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,147:1\n1#2:148\n*E\n"})
public final class d implements r3 {
    private final ps.c analyticsTracker;
    private final Bus bus;
    private final h facetCategoryConfig;
    private final LiveConfigurations liveConfigurations;

    @Inject
    public d(ps.c cVar, Bus bus, h hVar, LiveConfigurations liveConfigurations) {
        Intrinsics.checkNotNullParameter(cVar, "analyticsTracker");
        Intrinsics.checkNotNullParameter(bus, "bus");
        Intrinsics.checkNotNullParameter(hVar, "facetCategoryConfig");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        this.analyticsTracker = cVar;
        this.bus = bus;
        this.facetCategoryConfig = hVar;
        this.liveConfigurations = liveConfigurations;
    }

    private final PinBubbleCTAFacilityConfig c(final x finderItem, j.a faceCategoryType) {
        Object next;
        ExperienceInfo.DetailCTAs detailSection;
        ExperienceInfo.Ctas ctasInfo = this.liveConfigurations.getCtasInfo();
        List<ExperienceInfo.CTASection> cTASection = (ctasInfo == null || (detailSection = ctasInfo.getDetailSection()) == null) ? null : detailSection.getCTASection();
        if (cTASection != null) {
            Iterator<T> it = cTASection.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((ExperienceInfo.CTASection) next).getId(), this.facetCategoryConfig.j(faceCategoryType)));
            final ExperienceInfo.CTASection cTASection2 = (ExperienceInfo.CTASection) next;
            if (cTASection2 != null) {
                return new PinBubbleCTAFacilityConfig.a().c(cTASection2.getTitle()).d(e(cTASection2, finderItem)).b(new Function0() { // from class: sv.c
                    public final Object invoke() {
                        return d.d(this.a, cTASection2, finderItem);
                    }
                }).a();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(d dVar, ExperienceInfo.CTASection cTASection, x xVar) {
        dVar.analyticsTracker.c(cTASection.getAnalytics(), new f(xVar));
        dVar.bus.post(new b(xVar));
        return Unit.INSTANCE;
    }

    private final NavigationEntry<?> e(ExperienceInfo.CTASection cta, x finderItem) {
        String string = cta.getDeeplink().toString();
        String strQ0 = finderItem.q0();
        Intrinsics.checkNotNullExpressionValue(strQ0, "getBaseFacilityId(...)");
        return new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(StringsKt.replace$default(string, "[facilityId]", strQ0, false, 4, (Object) null)))).build();
    }

    private final boolean f(x finderItem, String facetId) {
        List<FacilityFacet> listFilterById = FacilityFacet.filterById(finderItem.getFacets(), facetId);
        Intrinsics.checkNotNullExpressionValue(listFilterById, "filterById(...)");
        return !listFilterById.isEmpty();
    }

    @Override // com.disney.wdpro.facilityui.fragments.r3
    public PinBubbleCTAFacilityConfig a(Context context, x finderItem) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        h hVar = this.facetCategoryConfig;
        j.a aVar = j.a.MAKE_RESERVATION;
        if (f(finderItem, hVar.j(aVar))) {
            return c(finderItem, aVar);
        }
        h hVar2 = this.facetCategoryConfig;
        j.a aVar2 = j.a.RESERVE_DINING;
        if (f(finderItem, hVar2.j(aVar2))) {
            return c(finderItem, aVar2);
        }
        h hVar3 = this.facetCategoryConfig;
        j.a aVar3 = j.a.MOBILE_ORDER;
        if (f(finderItem, hVar3.j(aVar3))) {
            return c(finderItem, aVar3);
        }
        h hVar4 = this.facetCategoryConfig;
        j.a aVar4 = j.a.STAND_BY_PASS;
        if (f(finderItem, hVar4.j(aVar4))) {
            return c(finderItem, aVar4);
        }
        h hVar5 = this.facetCategoryConfig;
        j.a aVar5 = j.a.DISNEY_PREMIER_ACCESS_PACKAGE;
        if (f(finderItem, hVar5.j(aVar5))) {
            return c(finderItem, aVar5);
        }
        h hVar6 = this.facetCategoryConfig;
        j.a aVar6 = j.a.DISNEY_PREMIER_ACCESS_PRODUCT_DETAIL;
        if (f(finderItem, hVar6.j(aVar6))) {
            return c(finderItem, aVar6);
        }
        h hVar7 = this.facetCategoryConfig;
        j.a aVar7 = j.a.DISNEY_PREMIER_ACCESS_SINGLE;
        if (f(finderItem, hVar7.j(aVar7))) {
            return c(finderItem, aVar7);
        }
        h hVar8 = this.facetCategoryConfig;
        j.a aVar8 = j.a.BUY_ADMISSION_PASS;
        if (f(finderItem, hVar8.j(aVar8))) {
            return c(finderItem, aVar8);
        }
        h hVar9 = this.facetCategoryConfig;
        j.a aVar9 = j.a.DISNEY_AR_CAMERA;
        if (f(finderItem, hVar9.j(aVar9))) {
            return c(finderItem, aVar9);
        }
        h hVar10 = this.facetCategoryConfig;
        j.a aVar10 = j.a.QUEUE_STATUS;
        if (f(finderItem, hVar10.j(aVar10))) {
            return c(finderItem, aVar10);
        }
        return null;
    }
}
