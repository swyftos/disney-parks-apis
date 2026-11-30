package com.disney.wdpro.park.cta;

import android.content.Context;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.m;
import com.disney.wdpro.commons.deeplink.o0;
import com.disney.wdpro.facility.model.CTAConfigurable;
import com.disney.wdpro.facility.model.ExperienceCTAsModel;
import com.disney.wdpro.park.a7;
import com.disney.wdpro.support.util.e0;
import com.disney.wdpro.support.views.f;
import com.disney.wdpro.support.views.j;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0015\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010 \u001a\u0006\u0012\u0002\b\u00030\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0003H\u0016¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020\u0003H\u0016¢\u0006\u0004\b%\u0010#J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0011H\u0016¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010+R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010,R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010-R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010.R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010/R\u0014\u00100\u001a\u00020\u00038\u0002X\u0082D¢\u0006\u0006\n\u0004\b0\u0010+R\u0014\u00101\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010+R\u0014\u00102\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010+R\u0014\u00103\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010+R\u0014\u00104\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010+R\u0014\u00105\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010+R\u0014\u00106\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010+R\u0014\u00107\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010+¨\u00068"}, d2 = {"Lcom/disney/wdpro/park/cta/b;", "Lcom/disney/wdpro/support/views/j;", "Lcom/disney/wdpro/support/views/f;", "", "ctaId", "Lcom/disney/wdpro/facility/model/ExperienceCTAsModel$CTASection;", "ctaSection", "Lro/x;", "finderItem", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/facility/model/ExperienceCTAsModel$CTASection;Lro/x;Landroid/content/Context;Lcom/disney/wdpro/analytics/k;)V", "", "contextMap", "", "h", "(Ljava/util/Map;)V", "input", "f", "(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;", "action", "i", "(Ljava/lang/String;)V", "", "textResource", "()I", "iconString", "(Landroid/content/Context;)Ljava/lang/String;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getNavigationEntry", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "getIdentifier", "()Ljava/lang/String;", "d", "b", "", "a", "()Z", "c", "()V", "Ljava/lang/String;", "Lcom/disney/wdpro/facility/model/ExperienceCTAsModel$CTASection;", "Lro/x;", "Landroid/content/Context;", "Lcom/disney/wdpro/analytics/k;", "EMPTY_STRING", "componentName", "title", "icon", "deeplink", "inlineTitle", "inlineText", "dismissFlagKey", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDynamicCTA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DynamicCTA.kt\ncom/disney/wdpro/park/cta/DynamicCTA\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,121:1\n216#2,2:122\n*S KotlinDebug\n*F\n+ 1 DynamicCTA.kt\ncom/disney/wdpro/park/cta/DynamicCTA\n*L\n65#1:122,2\n*E\n"})
public final class b extends j implements f {
    public static final int $stable = 8;

    @NotNull
    private final String EMPTY_STRING;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final String componentName;

    @NotNull
    private final Context context;

    @NotNull
    private final String ctaId;

    @NotNull
    private final ExperienceCTAsModel.CTASection ctaSection;

    @NotNull
    private final String deeplink;

    @NotNull
    private final String dismissFlagKey;

    @NotNull
    private final x finderItem;

    @NotNull
    private final String icon;

    @NotNull
    private final String inlineText;

    @NotNull
    private final String inlineTitle;

    @NotNull
    private final String title;

    public b(@NotNull String str, @NotNull ExperienceCTAsModel.CTASection cTASection, @NotNull x xVar, @NotNull Context context, @NotNull k kVar) {
        ExperienceCTAsModel.Title text;
        ExperienceCTAsModel.Title title;
        Intrinsics.checkNotNullParameter(str, "ctaId");
        Intrinsics.checkNotNullParameter(cTASection, "ctaSection");
        Intrinsics.checkNotNullParameter(xVar, "finderItem");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.ctaId = str;
        this.ctaSection = cTASection;
        this.finderItem = xVar;
        this.context = context;
        this.analyticsHelper = kVar;
        this.EMPTY_STRING = "";
        String componentName = cTASection.getComponentName();
        this.componentName = componentName == null ? "" : componentName;
        ExperienceCTAsModel.Title title2 = cTASection.getTitle();
        String text2 = null;
        String text3 = title2 != null ? title2.getText() : null;
        text3 = text3 == null ? "" : text3;
        this.title = text3;
        ExperienceCTAsModel.Icon icon = cTASection.getIcon();
        String hexCharacter = icon != null ? icon.getHexCharacter() : null;
        this.icon = hexCharacter == null ? "" : hexCharacter;
        ExperienceCTAsModel.DeeplinkCta deeplinkCta = cTASection.getDeeplinkCta();
        String deepLink = deeplinkCta != null ? deeplinkCta.getDeepLink() : null;
        this.deeplink = deepLink == null ? "" : deepLink;
        ExperienceCTAsModel.Tooltip tooltip = cTASection.getTooltip();
        String text4 = (tooltip == null || (title = tooltip.getTitle()) == null) ? null : title.getText();
        this.inlineTitle = text4 == null ? "" : text4;
        ExperienceCTAsModel.Tooltip tooltip2 = cTASection.getTooltip();
        if (tooltip2 != null && (text = tooltip2.getText()) != null) {
            text2 = text.getText();
        }
        this.inlineText = text2 != null ? text2 : "";
        this.dismissFlagKey = str + "_tooltip_dismissed";
        ((j) this).text = text3;
    }

    private final String f(String input, final Map<String, String> contextMap) {
        return (input == null || input.length() == 0) ? this.EMPTY_STRING : new Regex("\\{(.*?)\\}").replace(input, new Function1() { // from class: com.disney.wdpro.park.cta.a
            public final Object invoke(Object obj) {
                return b.g(contextMap, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence g(Map map, MatchResult matchResult) {
        Intrinsics.checkNotNullParameter(matchResult, "matchResult");
        MatchGroup matchGroup = matchResult.getGroups().get(1);
        String str = (String) map.get(matchGroup != null ? matchGroup.getValue() : null);
        return str != null ? str : matchResult.getValue();
    }

    private final void h(Map<String, String> contextMap) {
        String action;
        ExperienceCTAsModel.Analytics analytics = this.ctaSection.getAnalytics();
        if (analytics == null || (action = analytics.getAction()) == null || action.length() == 0) {
            return;
        }
        m.a aVar = new m.a(analytics.getAction());
        Map data = analytics.getData();
        if (data != null) {
            for (Map.Entry entry : data.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (str2 != null) {
                    aVar.c(str, f(str2, contextMap));
                }
            }
        }
        this.analyticsHelper.l(aVar.d());
    }

    private final void i(String action) {
        if (action.length() > 0) {
            this.analyticsHelper.l(new m.a(action).d());
        }
    }

    public boolean a() {
        ExperienceCTAsModel.Analytics analytics;
        boolean zC = com.disney.wdpro.commons.utils.x.c(this.context, this.dismissFlagKey, false);
        if (!zC && this.inlineText.length() > 0 && (analytics = this.ctaSection.getAnalytics()) != null) {
            i(analytics.getAction() + "_InlineNote");
        }
        return !zC && this.inlineText.length() > 0 && this.inlineTitle.length() > 0;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public String getInlineTitle() {
        return this.inlineTitle;
    }

    public void c() {
        com.disney.wdpro.commons.utils.x.n(this.context, this.dismissFlagKey, true);
        ExperienceCTAsModel.Analytics analytics = this.ctaSection.getAnalytics();
        if (analytics != null) {
            i(analytics.getAction() + "_InlineNoteClose");
        }
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public String getInlineText() {
        return this.inlineText;
    }

    @NotNull
    /* JADX INFO: renamed from: getIdentifier, reason: from getter */
    public String getComponentName() {
        return this.componentName;
    }

    @NotNull
    public NavigationEntry<?> getNavigationEntry() {
        Map mapEmptyMap;
        CTAConfigurable cTAConfigurableT1 = this.finderItem.t1();
        if (cTAConfigurableT1 == null || (mapEmptyMap = cTAConfigurableT1.getCommonContext()) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        Map<String, String> mutableMap = MapsKt.toMutableMap(mapEmptyMap);
        h(mutableMap);
        DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(o0.a(this.context, f(this.deeplink, mutableMap))).k();
        Intrinsics.checkNotNullExpressionValue(deepLinkNavigationEntryK, "build(...)");
        return deepLinkNavigationEntryK;
    }

    @NotNull
    public String iconString(@Nullable Context context) {
        String strQ = e0.q(context, this.icon, a7.icon_services);
        Intrinsics.checkNotNullExpressionValue(strQ, "peptasiaIconFromHex(...)");
        return strQ;
    }

    public int textResource() {
        return 0;
    }
}
