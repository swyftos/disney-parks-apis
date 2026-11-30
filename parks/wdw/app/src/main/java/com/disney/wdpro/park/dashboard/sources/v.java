package com.disney.wdpro.park.dashboard.sources;

import android.content.Context;
import android.graphics.Bitmap;
import com.disney.wdpro.facility.model.DashboardCardModule;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.facility.model.MobileThumbnailUrl;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.c7;
import com.disney.wdpro.park.s6;
import com.disney.wdpro.park.z6;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.resort.Accommodation;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardSource;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageOrientation;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.ShowcaseBaseCardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B?\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0018\u001a\u00020\u00172\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00122\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010,R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010-R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010.R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010/¨\u00060"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/v;", "Lcom/disney/wdpro/support/dashboard/CardSource;", "Landroid/content/Context;", "context", "Loo/g;", "dashboardRepository", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/park/helpers/h;", "healthCheckStateHelper", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/google/common/base/p;", "Lcom/disney/wdpro/park/c7;", "resortItemsProvider", "<init>", "(Landroid/content/Context;Loo/g;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/park/helpers/h;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/google/common/base/p;)V", "", "", "enabledResorts", "", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resorts", "", "b", "(Ljava/util/List;Ljava/util/List;)Z", "title", "href", "", "analyticsContext", "Lcom/disney/wdpro/support/dashboard/CTA;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lcom/disney/wdpro/support/dashboard/CTA;", "Lcom/disney/wdpro/support/dashboard/Constraints;", "newConstraints", "getMinAppVersion", "(Lcom/disney/wdpro/support/dashboard/Constraints;)Ljava/lang/String;", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "", "onRefreshRequested", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;)V", "Landroid/content/Context;", "Loo/g;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/park/helpers/h;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/google/common/base/p;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHealthSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthSource.kt\ncom/disney/wdpro/park/dashboard/sources/HealthSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,125:1\n1#2:126\n1#2:145\n1374#3:127\n1460#3,5:128\n774#3:133\n865#3:134\n1617#3,9:135\n1869#3:144\n1870#3:146\n1626#3:147\n866#3:148\n*S KotlinDebug\n*F\n+ 1 HealthSource.kt\ncom/disney/wdpro/park/dashboard/sources/HealthSource\n*L\n115#1:145\n112#1:127\n112#1:128,5\n114#1:133\n114#1:134\n115#1:135,9\n115#1:144\n115#1:146\n115#1:147\n114#1:148\n*E\n"})
public final class v implements CardSource {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final Context context;

    @NotNull
    private final oo.g dashboardRepository;

    @NotNull
    private final com.disney.wdpro.park.helpers.h healthCheckStateHelper;

    @NotNull
    private final com.google.common.base.p<c7> resortItemsProvider;

    @Inject
    public v(@NotNull Context context, @NotNull oo.g gVar, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull com.disney.wdpro.park.helpers.h hVar, @NotNull AuthenticationManager authenticationManager, @NotNull com.google.common.base.p<c7> pVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gVar, "dashboardRepository");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(hVar, "healthCheckStateHelper");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(pVar, "resortItemsProvider");
        this.context = context;
        this.dashboardRepository = gVar;
        this.appVersionUtils = aVar;
        this.healthCheckStateHelper = hVar;
        this.authenticationManager = authenticationManager;
        this.resortItemsProvider = pVar;
    }

    private final CTA a(String title, String href, Map<String, String> analyticsContext) {
        return new CTA(new Text(title, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Action.DeepLink(href, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), analyticsContext, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
    }

    private final boolean b(List<String> enabledResorts, List<? extends ResortItem> resorts) {
        if (enabledResorts == null || resorts == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = resorts.iterator();
        while (it.hasNext()) {
            List accommodations = ((ResortItem) it.next()).getAccommodations();
            Intrinsics.checkNotNullExpressionValue(accommodations, "getAccommodations(...)");
            CollectionsKt.addAll(arrayList, accommodations);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            Accommodation accommodation = (Accommodation) obj;
            List guests = accommodation.getGuests();
            Intrinsics.checkNotNullExpressionValue(guests, "getGuests(...)");
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = guests.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Guest guest = (Guest) it2.next();
                String xid = guest != null ? guest.getXid() : null;
                if (xid != null) {
                    arrayList3.add(xid);
                }
            }
            UserMinimumProfile userMinimumProfile = (UserMinimumProfile) this.authenticationManager.getUserData();
            if (enabledResorts.isEmpty() || enabledResorts.contains(accommodation.getFacilityId())) {
                if (CollectionsKt.contains(arrayList3, userMinimumProfile != null ? userMinimumProfile.getXid() : null)) {
                    arrayList2.add(obj);
                }
            }
        }
        return !arrayList2.isEmpty();
    }

    @NotNull
    public String getMinAppVersion(@NotNull Constraints newConstraints) {
        String minAppVersion;
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        DashboardCardModule dashboardCardModuleD = this.dashboardRepository.d(CardItem.Module.HEALTH_CHECK.getId(), newConstraints.getAuthenticated(), newConstraints.getOnProperty());
        return (dashboardCardModuleD == null || (minAppVersion = dashboardCardModuleD.getMinAppVersion()) == null) ? super.getMinAppVersion(newConstraints) : minAppVersion;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:50:0x013c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0152  */
    /* JADX WARN: Code duplicated, block: B:54:0x015a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0170  */
    /* JADX WARN: Code duplicated, block: B:58:0x0178  */
    public void onRefreshRequested(@NotNull CardsWriter writer, @NotNull Constraints newConstraints) throws NoWhenBranchMatchedException {
        Object obj;
        Object obj2;
        CTA ctaA;
        CTA ctaA2;
        String str;
        Text text;
        String str2;
        Text text2;
        String analyticsListValue;
        List list;
        MobileThumbnailUrl mobileThumbnailUrl;
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        if (!this.appVersionUtils.b(getMinAppVersion(newConstraints), false)) {
            writer.delete(CardItem.Module.HEALTH_CHECK);
            return;
        }
        oo.g gVar = this.dashboardRepository;
        CardItem.Module module = CardItem.Module.HEALTH_CHECK;
        DashboardCardModule dashboardCardModuleD = gVar.d(module.getId(), newConstraints.getAuthenticated(), newConstraints.getOnProperty());
        if (dashboardCardModuleD == null) {
            writer.delete(module);
            return;
        }
        c7 c7Var = (c7) this.resortItemsProvider.h();
        if (!b(dashboardCardModuleD.getEnabledResorts(), c7Var != null ? c7Var.b() : null)) {
            writer.delete(module);
            return;
        }
        com.disney.wdpro.park.helpers.j jVarK = this.healthCheckStateHelper.k();
        String strI = this.healthCheckStateHelper.i(true, newConstraints.getOnProperty());
        Map statusImages = dashboardCardModuleD.getStatusImages();
        ImageDefinition imageDefinition = (statusImages == null || (mobileThumbnailUrl = (MobileThumbnailUrl) statusImages.get(strI)) == null) ? null : new ImageDefinition(mobileThumbnailUrl.getUrl(), (ImageType) null, this.context.getString(z6.icon_information), Integer.valueOf(s6.disney_blue), (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4082, (DefaultConstructorMarker) null);
        Map statusCopies = dashboardCardModuleD.getStatusCopies();
        if (statusCopies == null || (list = (List) statusCopies.get(strI)) == null) {
            obj = null;
            obj2 = null;
        } else {
            obj2 = list.get(0);
            obj = list.get(1);
        }
        if (!dashboardCardModuleD.getHideActionsIfReviewed().booleanValue() || (dashboardCardModuleD.getHideActionsIfReviewed().booleanValue() && jVarK == com.disney.wdpro.park.helpers.j.UNKNOWN)) {
            com.disney.wdpro.facility.model.CTA primaryCta = dashboardCardModuleD.getPrimaryCta();
            if (primaryCta != null) {
                String text3 = primaryCta.getText();
                Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
                String deeplink = primaryCta.getDeeplink();
                Intrinsics.checkNotNullExpressionValue(deeplink, "getDeeplink(...)");
                ctaA = a(text3, deeplink, this.healthCheckStateHelper.e(primaryCta, com.disney.wdpro.park.analytics.a.PRIMARY_BUTTON_ID, imageDefinition != null ? imageDefinition.getImageRef() : null, (String) obj2, module));
            } else {
                ctaA = null;
            }
            com.disney.wdpro.facility.model.CTA secondaryCta = dashboardCardModuleD.getSecondaryCta();
            if (secondaryCta != null) {
                String text4 = secondaryCta.getText();
                Intrinsics.checkNotNullExpressionValue(text4, "getText(...)");
                String deeplink2 = secondaryCta.getDeeplink();
                Intrinsics.checkNotNullExpressionValue(deeplink2, "getDeeplink(...)");
                ctaA2 = a(text4, deeplink2, this.healthCheckStateHelper.e(secondaryCta, com.disney.wdpro.park.analytics.a.SECONDARY_BUTTON_ID, imageDefinition != null ? imageDefinition.getImageRef() : null, (String) obj2, module));
            }
            ImageOrientation imageOrientation = ImageOrientation.RIGHT;
            str = (String) obj2;
            if (str != null) {
                text = new Text(str, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
            } else {
                text = null;
            }
            str2 = (String) obj;
            if (str2 != null) {
                text2 = new Text(str2, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
            } else {
                text2 = null;
            }
            analyticsListValue = dashboardCardModuleD.getAnalyticsListValue();
            if (analyticsListValue == null) {
                analyticsListValue = com.disney.wdpro.park.analytics.a.UNDEFINED;
            }
            writer.upsert(new ShowcaseBaseCardItem(module, (String) null, (String) null, (Text) null, analyticsListValue, ctaA, ctaA2, (CTA) null, imageDefinition, text, text2, (Text) null, imageOrientation, (Map) null, (CardItem.Feature) null, 26766, (DefaultConstructorMarker) null));
        }
        ctaA = null;
        ctaA2 = null;
        ImageOrientation imageOrientation2 = ImageOrientation.RIGHT;
        str = (String) obj2;
        if (str != null) {
            text = new Text(str, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
        } else {
            text = null;
        }
        str2 = (String) obj;
        if (str2 != null) {
            text2 = new Text(str2, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
        } else {
            text2 = null;
        }
        analyticsListValue = dashboardCardModuleD.getAnalyticsListValue();
        if (analyticsListValue == null) {
            analyticsListValue = com.disney.wdpro.park.analytics.a.UNDEFINED;
        }
        writer.upsert(new ShowcaseBaseCardItem(module, (String) null, (String) null, (Text) null, analyticsListValue, ctaA, ctaA2, (CTA) null, imageDefinition, text, text2, (Text) null, imageOrientation2, (Map) null, (CardItem.Feature) null, 26766, (DefaultConstructorMarker) null));
    }

    public /* bridge */ void onStopRefresh() {
        super.onStopRefresh();
    }
}
