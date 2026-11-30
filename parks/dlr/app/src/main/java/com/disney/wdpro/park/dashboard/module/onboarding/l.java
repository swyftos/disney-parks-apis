package com.disney.wdpro.park.dashboard.module.onboarding;

import android.content.Context;
import com.disney.wdpro.commons.utils.x;
import com.disney.wdpro.facility.model.CTA;
import com.disney.wdpro.facility.model.DashboardOnBoardingModule;
import com.disney.wdpro.facility.model.DashboardPermissionItem;
import com.disney.wdpro.facility.model.PermissionCardGuestStage;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.dashboard.module.onboarding.GuestStage;
import com.disney.wdpro.support.flex.ColorUI;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yn.b0;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001&B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u001d¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020%2\u0006\u0010\u001c\u001a\u00020\u0017¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020%¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010,R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010-¨\u0006/"}, d2 = {"Lcom/disney/wdpro/park/dashboard/module/onboarding/l;", "", "Landroid/content/Context;", "context", "Lyn/b0;", "onboardingRepository", "Lcom/disney/wdpro/park/dashboard/module/onboarding/i;", "guestStageManager", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "<init>", "(Landroid/content/Context;Lyn/b0;Lcom/disney/wdpro/park/dashboard/module/onboarding/i;Lcom/disney/wdpro/commons/utils/a;)V", "", "Lcom/disney/wdpro/facility/model/PermissionCardGuestStage;", "permissionCardGuestStages", "Lcom/disney/wdpro/park/dashboard/module/onboarding/j;", "i", "(Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/park/dashboard/module/onboarding/b;", "c", "()Lcom/disney/wdpro/park/dashboard/module/onboarding/b;", "Lcom/disney/wdpro/support/dashboard/Constraints;", "constraints", "Lcom/disney/wdpro/support/dashboard/module/onboarding/GuestStage;", "f", "(Lcom/disney/wdpro/support/dashboard/Constraints;)Lcom/disney/wdpro/support/dashboard/module/onboarding/GuestStage;", "d", "()Lcom/disney/wdpro/support/dashboard/module/onboarding/GuestStage;", "guestStage", "", "g", "(Lcom/disney/wdpro/support/dashboard/module/onboarding/GuestStage;)V", "", "e", "()J", "h", "()V", "", "a", "(Lcom/disney/wdpro/support/dashboard/module/onboarding/GuestStage;)Z", "b", "()Z", "Landroid/content/Context;", "Lyn/b0;", "Lcom/disney/wdpro/park/dashboard/module/onboarding/i;", "Lcom/disney/wdpro/commons/utils/a;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOnboardingManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnboardingManager.kt\ncom/disney/wdpro/park/dashboard/module/onboarding/OnboardingManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,179:1\n1878#2,3:180\n1869#2,2:183\n*S KotlinDebug\n*F\n+ 1 OnboardingManager.kt\ncom/disney/wdpro/park/dashboard/module/onboarding/OnboardingManager\n*L\n31#1:180,3\n60#1:183,2\n*E\n"})
public final class l {

    @NotNull
    public static final String ALL = "All";

    @NotNull
    public static final String ANDROID = "Android";

    @NotNull
    public static final String GENERAL = "general";

    @NotNull
    public static final String PLANNING = "planning";

    @NotNull
    public static final String PREF_LAST_GUEST_STAGE = "onboarding.last_guest_stage";

    @NotNull
    public static final String PREF_LAST_SHOWN_TIME = "onboarding.last_shown_time";

    @NotNull
    public static final String PREF_ONBOARDING_RESTART = "onboarding.restart_session";

    @NotNull
    public static final String VISIT = "duringVisit";

    @NotNull
    public static final String VISIT_LOCATION_BACKGROUND = "duringVisitLocationBackground";

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final Context context;

    @NotNull
    private final i guestStageManager;

    @NotNull
    private final b0 onboardingRepository;
    public static final int $stable = 8;

    @Inject
    public l(@NotNull Context context, @NotNull b0 b0Var, @NotNull i iVar, @NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(b0Var, "onboardingRepository");
        Intrinsics.checkNotNullParameter(iVar, "guestStageManager");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        this.context = context;
        this.onboardingRepository = b0Var;
        this.guestStageManager = iVar;
        this.appVersionUtils = aVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x006c  */
    private final List<GuestStageTextModel> i(List<? extends PermissionCardGuestStage> permissionCardGuestStages) {
        String string;
        String str;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        for (Object obj : permissionCardGuestStages) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            PermissionCardGuestStage permissionCardGuestStage = (PermissionCardGuestStage) obj;
            String stageId = permissionCardGuestStage.getStageId();
            if (stageId != null) {
                switch (stageId) {
                    case "duringVisit":
                        string = GuestStage.DURING_VISIT.toString();
                    case "duringVisitLocationBackground":
                        str = VISIT_LOCATION_BACKGROUND;
                        break;
                    case "general":
                        string = GuestStage.GENERAL.toString();
                    case "planning":
                        string = GuestStage.PLANNING.toString();
                    default:
                        string = "";
                }
            } else {
                string = "";
            }
            if (str.length() > 0) {
                String title = permissionCardGuestStage.getTitle();
                Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
                Text text = new Text(title, permissionCardGuestStage.getTitleAccessibility(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null);
                String subTitle = permissionCardGuestStage.getSubTitle();
                Intrinsics.checkNotNullExpressionValue(subTitle, "getSubTitle(...)");
                Text text2 = new Text(subTitle, permissionCardGuestStage.getSubTitleAccessibility(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null);
                String text3 = permissionCardGuestStage.getUncompletedCTA().getText();
                Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
                Text text4 = new Text(text3, permissionCardGuestStage.getUncompletedCTA().getAccessibleText(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null);
                String text5 = permissionCardGuestStage.getCompletedCTA().getText();
                Intrinsics.checkNotNullExpressionValue(text5, "getText(...)");
                arrayList.add(i2, new GuestStageTextModel(str, text, text2, text4, new Text(text5, permissionCardGuestStage.getCompletedCTA().getAccessibleText(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null), new Text("", (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null)));
                i2++;
            }
            i = i3;
        }
        return arrayList;
    }

    public final boolean a(@NotNull GuestStage guestStage) {
        Intrinsics.checkNotNullParameter(guestStage, "guestStage");
        if (!x.c(this.context, "onboarding.closed", false)) {
            return false;
        }
        x.u(this.context, "onboarding.closed");
        g(guestStage);
        h();
        return true;
    }

    public final boolean b() {
        boolean zC = x.c(this.context, PREF_ONBOARDING_RESTART, false);
        if (zC) {
            x.u(this.context, PREF_ONBOARDING_RESTART);
        }
        return zC;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Nullable
    public final CardModel c() {
        l lVar = this;
        DashboardOnBoardingModule dashboardOnBoardingModuleA = lVar.onboardingRepository.a();
        ArrayList arrayList = new ArrayList();
        if (dashboardOnBoardingModuleA == null) {
            return null;
        }
        List<DashboardPermissionItem> permissionCards = dashboardOnBoardingModuleA.getPermissionCards();
        Intrinsics.checkNotNullExpressionValue(permissionCards, "getPermissionCards(...)");
        ?? r4 = 0;
        int i = 0;
        for (DashboardPermissionItem dashboardPermissionItem : permissionCards) {
            if ((Intrinsics.areEqual(dashboardPermissionItem.getOsEnabled(), ALL) || Intrinsics.areEqual(dashboardPermissionItem.getOsEnabled(), ANDROID)) && lVar.appVersionUtils.b(dashboardPermissionItem.getMinAppVersion(), (boolean) r4)) {
                List<? extends PermissionCardGuestStage> permissionCardGuestStages = dashboardPermissionItem.getPermissionCardGuestStages();
                Intrinsics.checkNotNullExpressionValue(permissionCardGuestStages, "getPermissionCardGuestStages(...)");
                List<GuestStageTextModel> listI = lVar.i(permissionCardGuestStages);
                CTA uncompletedCTA = ((PermissionCardGuestStage) dashboardPermissionItem.getPermissionCardGuestStages().get(r4)).getUncompletedCTA();
                CTA completedCTA = ((PermissionCardGuestStage) dashboardPermissionItem.getPermissionCardGuestStages().get(r4)).getCompletedCTA();
                CTA subTitleCTA = ((PermissionCardGuestStage) dashboardPermissionItem.getPermissionCardGuestStages().get(r4)).getSubTitleCTA();
                String id = dashboardPermissionItem.getId();
                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                String startBackgroundColor = dashboardPermissionItem.getStartBackgroundColor();
                Intrinsics.checkNotNullExpressionValue(startBackgroundColor, "getStartBackgroundColor(...)");
                String endBackgroundColor = dashboardPermissionItem.getEndBackgroundColor();
                Intrinsics.checkNotNullExpressionValue(endBackgroundColor, "getEndBackgroundColor(...)");
                String imageUrl = dashboardPermissionItem.getImageUrl();
                Intrinsics.checkNotNullExpressionValue(imageUrl, "getImageUrl(...)");
                String imagePlaceholder = dashboardPermissionItem.getImagePlaceholder();
                Intrinsics.checkNotNullExpressionValue(imagePlaceholder, "getImagePlaceholder(...)");
                String imageAccessibility = dashboardPermissionItem.getImageAccessibility();
                Intrinsics.checkNotNullExpressionValue(imageAccessibility, "getImageAccessibility(...)");
                String deeplink = subTitleCTA != null ? subTitleCTA.getDeeplink() : null;
                String icon = subTitleCTA != null ? subTitleCTA.getIcon() : null;
                String analyticsAction = subTitleCTA != null ? subTitleCTA.getAnalyticsAction() : null;
                String deeplink2 = uncompletedCTA.getDeeplink();
                String str = deeplink2 == null ? "" : deeplink2;
                String icon2 = completedCTA.getIcon();
                String str2 = icon2 == null ? "" : icon2;
                String analyticsAction2 = uncompletedCTA.getAnalyticsAction();
                String str3 = analyticsAction2 == null ? "" : analyticsAction2;
                String analyticsAction3 = uncompletedCTA.getAnalyticsAction();
                Intrinsics.checkNotNullExpressionValue(analyticsAction3, "getAnalyticsAction(...)");
                arrayList.add(i, new PermissionModel(id, startBackgroundColor, endBackgroundColor, imageUrl, imagePlaceholder, imageAccessibility, deeplink, icon, analyticsAction, str, str2, str3, analyticsAction3, listI, dashboardPermissionItem.getServiceResponses()));
                i++;
            }
            lVar = this;
            r4 = 0;
        }
        String id2 = dashboardOnBoardingModuleA.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        String minAppVersion = dashboardOnBoardingModuleA.getMinAppVersion();
        Intrinsics.checkNotNullExpressionValue(minAppVersion, "getMinAppVersion(...)");
        return new CardModel(id2, minAppVersion, dashboardOnBoardingModuleA.getAnalyticsListValue(), dashboardOnBoardingModuleA.shouldAutoPaginate(), dashboardOnBoardingModuleA.isCloseButtonOnLastCard(), dashboardOnBoardingModuleA.getHoursBetweenShowing(), arrayList);
    }

    @NotNull
    public final GuestStage d() {
        return GuestStage.valueOf(x.l(this.context, PREF_LAST_GUEST_STAGE, "GENERAL"));
    }

    public final long e() {
        return x.i(this.context, PREF_LAST_SHOWN_TIME, 0L);
    }

    @NotNull
    public final GuestStage f(@NotNull Constraints constraints) {
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        return this.guestStageManager.a(constraints);
    }

    public final void g(@NotNull GuestStage guestStage) {
        Intrinsics.checkNotNullParameter(guestStage, "guestStage");
        x.s(this.context, PREF_LAST_GUEST_STAGE, guestStage.toString());
    }

    public final void h() {
        x.p(this.context, PREF_LAST_SHOWN_TIME, System.currentTimeMillis());
    }
}
