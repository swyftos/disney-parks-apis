package com.disney.wdpro.park.dashboard.module.onboarding;

import android.graphics.Bitmap;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.httpclient.k0;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.OnboardingItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b\u0017\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJC\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J;\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017JC\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00152\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\"\u0010\u000e\u001a\u00020\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/disney/wdpro/park/dashboard/module/onboarding/h;", "", "Lcom/disney/wdpro/park/dashboard/module/onboarding/b;", "cardModel", "Lcom/disney/wdpro/park/dashboard/module/onboarding/p;", "permissionModel", "Lcom/disney/wdpro/park/dashboard/module/onboarding/j;", "textModel", "<init>", "(Lcom/disney/wdpro/park/dashboard/module/onboarding/b;Lcom/disney/wdpro/park/dashboard/module/onboarding/p;Lcom/disney/wdpro/park/dashboard/module/onboarding/j;)V", "", "str", "g", "(Ljava/lang/String;)Ljava/lang/String;", "text", "", "optedIn", "moduleContext", "", "a", "(Lcom/disney/wdpro/park/dashboard/module/onboarding/b;Lcom/disney/wdpro/park/dashboard/module/onboarding/p;Lcom/disney/wdpro/park/dashboard/module/onboarding/j;ZLjava/lang/String;)Ljava/util/Map;", "", "e", "(Lcom/disney/wdpro/park/dashboard/module/onboarding/b;Lcom/disney/wdpro/park/dashboard/module/onboarding/p;Lcom/disney/wdpro/park/dashboard/module/onboarding/j;Z)Ljava/util/Map;", "analyticAction", "b", "(Ljava/lang/String;Lcom/disney/wdpro/park/dashboard/module/onboarding/b;Lcom/disney/wdpro/park/dashboard/module/onboarding/p;Lcom/disney/wdpro/park/dashboard/module/onboarding/j;Z)Ljava/util/Map;", "f", "()Z", "Lcom/disney/wdpro/support/dashboard/OnboardingItem;", "c", "()Lcom/disney/wdpro/support/dashboard/OnboardingItem;", "d", "(Z)Lcom/disney/wdpro/support/dashboard/OnboardingItem;", "Lcom/disney/wdpro/park/dashboard/module/onboarding/b;", "Lcom/disney/wdpro/park/dashboard/module/onboarding/p;", "Lcom/disney/wdpro/park/dashboard/module/onboarding/j;", "getText", "()Lcom/disney/wdpro/park/dashboard/module/onboarding/j;", "h", "(Lcom/disney/wdpro/park/dashboard/module/onboarding/j;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOnboardingCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnboardingCard.kt\ncom/disney/wdpro/park/dashboard/module/onboarding/GenericCard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,162:1\n1#2:163\n*E\n"})
public class h {
    public static final int $stable = 8;

    @NotNull
    private final CardModel cardModel;

    @NotNull
    private final PermissionModel permissionModel;

    @NotNull
    private GuestStageTextModel text;

    public h(@NotNull CardModel cardModel, @NotNull PermissionModel permissionModel, @NotNull GuestStageTextModel guestStageTextModel) {
        Intrinsics.checkNotNullParameter(cardModel, "cardModel");
        Intrinsics.checkNotNullParameter(permissionModel, "permissionModel");
        Intrinsics.checkNotNullParameter(guestStageTextModel, "textModel");
        this.cardModel = cardModel;
        this.permissionModel = permissionModel;
        this.text = guestStageTextModel;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Map<String, String> a(CardModel cardModel, PermissionModel permissionModel, GuestStageTextModel text, boolean optedIn, String moduleContext) throws NoWhenBranchMatchedException {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("link.category", "Dashboard");
        linkedHashMap.put("assetid", k0.s(permissionModel.getImageRef()).i());
        linkedHashMap.put(com.disney.wdpro.park.analytics.a.PAGE_DETAILNAME, String.valueOf(text.getTitle().getText()));
        linkedHashMap.put(com.disney.wdpro.park.analytics.a.MODULE_ID, cardModel.getId());
        linkedHashMap.put("s.list1", ":" + cardModel.getAnalyticsListValue());
        linkedHashMap.put(com.disney.wdpro.park.analytics.a.MODULE_CONTEXT, moduleContext);
        Map<String, String> mapI = permissionModel.i();
        if (mapI != null) {
            if (optedIn) {
                str = mapI.get("completed");
            } else {
                if (optedIn) {
                    throw new NoWhenBranchMatchedException();
                }
                str = mapI.get(m.KEY_SERVICE_RESPONSE_INCOMPLETE);
            }
            if (str != null) {
                return linkedHashMap;
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Map<String, String> b(String analyticAction, CardModel cardModel, PermissionModel permissionModel, GuestStageTextModel text, boolean optedIn) throws NoWhenBranchMatchedException {
        Map<String, String> mapA = a(cardModel, permissionModel, text, optedIn, analyticAction);
        mapA.put("action", "ModuleClick");
        return mapA;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Map<String, String> e(CardModel cardModel, PermissionModel permissionModel, GuestStageTextModel text, boolean optedIn) throws NoWhenBranchMatchedException {
        Map<String, String> mapA = a(cardModel, permissionModel, text, optedIn, permissionModel.getId());
        mapA.put("action", "Onboarding.swipe");
        return mapA;
    }

    private final String g(String str) {
        if (str.charAt(0) == '#') {
            return str;
        }
        return "#" + str;
    }

    @NotNull
    public OnboardingItem c() {
        return d(false);
    }

    @NotNull
    protected OnboardingItem d(boolean optedIn) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s?%s=%s", Arrays.copyOf(new Object[]{"cancelModule", "moduleId", CardItem.Module.ONBOARDING}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Action.DeepLink deepLink = new Action.DeepLink(str, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
        PermissionModel permissionModel = this.permissionModel;
        String strG = g(permissionModel.getStartGradient());
        String strG2 = g(permissionModel.getEndGradient());
        String id = permissionModel.getId();
        Text title = this.text.getTitle();
        Text subtitle = this.text.getSubtitle();
        String subtitleCtaUrl = permissionModel.getSubtitleCtaUrl();
        Action.DeepLink deepLink2 = new Action.DeepLink(subtitleCtaUrl == null ? "" : subtitleCtaUrl, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
        String subtitleCtaIcon = permissionModel.getSubtitleCtaIcon();
        String subtitleCtaAnalytics = permissionModel.getSubtitleCtaAnalytics();
        if (subtitleCtaAnalytics == null) {
            subtitleCtaAnalytics = "";
        }
        return new OnboardingItem(id, strG, strG2, new CTA(this.text.getPrimaryCta(), new Action.DeepLink(permissionModel.getPrimaryCtaUrl(), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), b(permissionModel.getPrimaryCtaAnalytics(), this.cardModel, this.permissionModel, this.text, optedIn), (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null), new CTA(this.text.getPrimaryCtaCompleted(), new Action.DeepLink("", (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), (Map) null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131068, (DefaultConstructorMarker) null), permissionModel.getPrimaryCtaCompletedIcon(), new CTA(this.text.getSecondaryCta(), new Action.DeepLink("", (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), (Map) null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131068, (DefaultConstructorMarker) null), (CTA) null, new CTA(new Text("", (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), deepLink, (Map) null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131068, (DefaultConstructorMarker) null), new ImageDefinition(permissionModel.getImageRef(), (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, permissionModel.getImageAccessibility(), (String) null, 0, (Bitmap) null, (String) null, 3966, (DefaultConstructorMarker) null), title, new CTA(subtitle, deepLink2, b(subtitleCtaAnalytics, this.cardModel, this.permissionModel, this.text, optedIn), (String) null, subtitleCtaIcon, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131048, (DefaultConstructorMarker) null), e(this.cardModel, this.permissionModel, this.text, optedIn), optedIn, 128, (DefaultConstructorMarker) null);
    }

    public boolean f() {
        return true;
    }

    protected final void h(@NotNull GuestStageTextModel guestStageTextModel) {
        Intrinsics.checkNotNullParameter(guestStageTextModel, "<set-?>");
        this.text = guestStageTextModel;
    }
}
