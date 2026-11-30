package com.disney.wdpro.park.fragments;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;
import com.disney.wdpro.facility.model.DashboardCardModule;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.facility.model.HealthGuidelines;
import com.disney.wdpro.facility.model.HealthGuidelinesHeader;
import com.disney.wdpro.facility.model.MobileThumbnailUrl;
import com.disney.wdpro.park.s6;
import com.disney.wdpro.park.v6;
import com.disney.wdpro.park.x6;
import com.disney.wdpro.park.z6;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageOrientation;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.ShowcaseBaseCardItem;
import com.disney.wdpro.support.dashboard.TemplateViewHolderShowcase;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010 \u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010\u0004J-\u0010&\u001a\u00020\t2\u0006\u0010$\u001a\u00020#2\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000fH\u0016¢\u0006\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00100\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0016\u00106\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00109\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010A\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u00107¨\u0006B"}, d2 = {"Lcom/disney/wdpro/park/fragments/n0;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "<init>", "()V", "Landroid/view/View;", "view", "Lcom/disney/wdpro/facility/model/DashboardCardModule;", "cardSection", "", "h0", "(Landroid/view/View;Lcom/disney/wdpro/facility/model/DashboardCardModule;)V", "", "title", "href", "", "analyticsContext", "Lcom/disney/wdpro/support/dashboard/CTA;", "l0", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lcom/disney/wdpro/support/dashboard/CTA;", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Lcom/disney/wdpro/support/dashboard/Action;", "action", "analytics", "handleAction", "(Lcom/disney/wdpro/support/dashboard/Action;Ljava/util/Map;)V", "Loo/y;", "healthRepository", "Loo/y;", "k0", "()Loo/y;", "setHealthRepository", "(Loo/y;)V", "Lcom/disney/wdpro/park/helpers/h;", "healthCheckStateHelper", "Lcom/disney/wdpro/park/helpers/h;", "j0", "()Lcom/disney/wdpro/park/helpers/h;", "setHealthCheckStateHelper", "(Lcom/disney/wdpro/park/helpers/h;)V", "cardView", "Landroid/view/View;", "Lcom/disney/wdpro/facility/model/HealthGuidelines;", "guidelinesModule", "Lcom/disney/wdpro/facility/model/HealthGuidelines;", "Landroid/widget/TextView;", "headerTitle", "Landroid/widget/TextView;", "Landroid/webkit/WebView;", "webView", "Landroid/webkit/WebView;", "cardSeparator", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHealthGuidelinesFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthGuidelinesFragment.kt\ncom/disney/wdpro/park/fragments/HealthGuidelinesFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,168:1\n1#2:169\n561#3:170\n546#3,6:171\n*S KotlinDebug\n*F\n+ 1 HealthGuidelinesFragment.kt\ncom/disney/wdpro/park/fragments/HealthGuidelinesFragment\n*L\n163#1:170\n163#1:171,6\n*E\n"})
public final class n0 extends com.disney.wdpro.commons.f implements ActionHandler {
    public static final int $stable = 8;
    private View cardSeparator;
    private View cardView;

    @Nullable
    private HealthGuidelines guidelinesModule;
    private TextView headerTitle;

    @Inject
    public com.disney.wdpro.park.helpers.h healthCheckStateHelper;

    @Inject
    public oo.y healthRepository;
    private WebView webView;

    private final void h0(View view, DashboardCardModule cardSection) {
        ImageDefinition imageDefinition;
        Object obj;
        Object obj2;
        CTA ctaL0;
        List list;
        MobileThumbnailUrl mobileThumbnailUrl;
        TemplateViewHolderShowcase templateViewHolderShowcase = new TemplateViewHolderShowcase(view, this);
        String strL0 = null;
        String strJ = com.disney.wdpro.park.helpers.h.j(j0(), true, false, 2, null);
        Map statusImages = cardSection.getStatusImages();
        if (statusImages == null || (mobileThumbnailUrl = (MobileThumbnailUrl) statusImages.get(strJ)) == null) {
            imageDefinition = null;
        } else {
            String url = mobileThumbnailUrl.getUrl();
            Context context = getContext();
            imageDefinition = new ImageDefinition(url, (ImageType) null, context != null ? context.getString(z6.icon_information) : null, Integer.valueOf(s6.disney_blue), (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4082, (DefaultConstructorMarker) null);
        }
        Map statusCopies = cardSection.getStatusCopies();
        if (statusCopies == null || (list = (List) statusCopies.get(strJ)) == null) {
            obj = null;
            obj2 = null;
        } else {
            obj2 = list.get(0);
            obj = list.get(1);
        }
        com.disney.wdpro.facility.model.CTA primaryCta = cardSection.getPrimaryCta();
        if (primaryCta != null) {
            Map<String, String> mapE = j0().e(primaryCta, com.disney.wdpro.park.analytics.a.PRIMARY_BUTTON_ID, imageDefinition != null ? imageDefinition.getImageRef() : null, (String) obj2, CardItem.Module.HEALTH_CHECK);
            String text = primaryCta.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            String deeplink = primaryCta.getDeeplink();
            Intrinsics.checkNotNullExpressionValue(deeplink, "getDeeplink(...)");
            ctaL0 = l0(text, deeplink, mapE);
        } else {
            ctaL0 = null;
        }
        com.disney.wdpro.facility.model.CTA secondaryCta = cardSection.getSecondaryCta();
        if (secondaryCta != null) {
            Map<String, String> mapE2 = j0().e(secondaryCta, com.disney.wdpro.park.analytics.a.SECONDARY_BUTTON_ID, imageDefinition != null ? imageDefinition.getImageRef() : null, (String) obj2, CardItem.Module.HEALTH_CHECK);
            String text2 = secondaryCta.getText();
            Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
            String deeplink2 = secondaryCta.getDeeplink();
            Intrinsics.checkNotNullExpressionValue(deeplink2, "getDeeplink(...)");
            strL0 = l0(text2, deeplink2, mapE2);
        }
        String str = strL0;
        CardItem.Module module = CardItem.Module.HEALTH_CHECK;
        ImageOrientation imageOrientation = ImageOrientation.RIGHT;
        String analyticsListValue = cardSection.getAnalyticsListValue();
        if (analyticsListValue == null) {
            analyticsListValue = com.disney.wdpro.park.analytics.a.UNDEFINED;
        }
        Intrinsics.checkNotNull(obj2);
        Text text3 = new Text((String) obj2, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNull(obj);
        templateViewHolderShowcase.bind(CardViewItem.Companion.newInstance(new ShowcaseBaseCardItem(module, (String) null, (String) null, (Text) null, analyticsListValue, ctaL0, str, (CTA) null, imageDefinition, text3, new Text((String) obj, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), (Text) null, imageOrientation, (Map) null, (CardItem.Feature) null, 26766, (DefaultConstructorMarker) null)));
    }

    private final CTA l0(String title, String href, Map<String, String> analyticsContext) {
        return new CTA(new Text(title, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Action.DeepLink(href, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), analyticsContext, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "HealthGuidelinesScreen";
    }

    public /* bridge */ void handleAction(@NotNull Action action, @Nullable Map<String, String> map, @NotNull Set<String> set) {
        super.handleAction(action, map, set);
    }

    @NotNull
    public final com.disney.wdpro.park.helpers.h j0() {
        com.disney.wdpro.park.helpers.h hVar = this.healthCheckStateHelper;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("healthCheckStateHelper");
        return null;
    }

    @NotNull
    public final oo.y k0() {
        oo.y yVar = this.healthRepository;
        if (yVar != null) {
            return yVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("healthRepository");
        return null;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(x6.fragment_know_before_you_go, container, false);
        View viewFindViewById = viewInflate.findViewById(v6.header_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.headerTitle = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(v6.web_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.webView = (WebView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(v6.card_separator);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.cardSeparator = viewFindViewById3;
        return viewInflate;
    }

    public void onResume() {
        DashboardCardModule cardSection;
        super.onResume();
        HealthGuidelines healthGuidelines = this.guidelinesModule;
        View view = null;
        if (healthGuidelines == null || (cardSection = healthGuidelines.getCardSection()) == null) {
            View view2 = this.cardView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cardView");
                view2 = null;
            }
            view2.setVisibility(8);
            View view3 = this.cardSeparator;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cardSeparator");
            } else {
                view = view3;
            }
            view.setVisibility(8);
            return;
        }
        View view4 = this.cardSeparator;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardSeparator");
            view4 = null;
        }
        view4.setVisibility(0);
        View view5 = this.cardView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardView");
        } else {
            view = view5;
        }
        h0(view, cardSection);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        String htmlContent;
        WebView webView;
        HealthGuidelinesHeader headerSection;
        String headerTitle;
        com.disney.wdpro.support.activities.n stackComponent;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        HealthGuidelines healthGuidelinesC = k0().c();
        this.guidelinesModule = healthGuidelinesC;
        if (healthGuidelinesC != null && (headerTitle = healthGuidelinesC.getHeaderTitle()) != null) {
            com.disney.wdpro.support.activities.f activity = getActivity();
            com.disney.wdpro.support.activities.f fVar = activity instanceof com.disney.wdpro.support.activities.f ? activity : null;
            if (fVar != null && (stackComponent = fVar.getStackComponent()) != null) {
                stackComponent.v(headerTitle);
            }
        }
        TextView textView = this.headerTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
            textView = null;
        }
        HealthGuidelines healthGuidelines = this.guidelinesModule;
        textView.setText((healthGuidelines == null || (headerSection = healthGuidelines.getHeaderSection()) == null) ? null : headerSection.getTitle());
        HealthGuidelines healthGuidelines2 = this.guidelinesModule;
        if (healthGuidelines2 != null && (htmlContent = healthGuidelines2.getHtmlContent()) != null) {
            WebView webView2 = this.webView;
            if (webView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
                webView = null;
            } else {
                webView = webView2;
            }
            webView.loadDataWithBaseURL(null, htmlContent, "text/html", "UTF-8", null);
        }
        View viewFindViewById = view.findViewById(v6.card_health_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.cardView = viewFindViewById;
    }

    public void handleAction(@NotNull Action action, @Nullable Map<String, String> analytics) {
        String str;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof Action.DeepLink) {
            Action.DeepLink deepLink = (Action.DeepLink) action;
            if (Patterns.WEB_URL.matcher(deepLink.getUrl()).matches()) {
                ((com.disney.wdpro.commons.f) this).childNavigator.t(Uri.parse(deepLink.getUrl())).l().navigate();
            } else {
                com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.f) this).childNavigator;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                cVar.t(com.disney.wdpro.commons.deeplink.q0.a(contextRequireContext, deepLink.getUrl())).navigate();
            }
        }
        if (analytics == null || (str = analytics.get("action")) == null || StringsKt.isBlank(str)) {
            return;
        }
        com.disney.wdpro.analytics.k kVar = ((com.disney.wdpro.commons.f) this).analyticsHelper;
        String str2 = analytics.get("action");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : analytics.entrySet()) {
            if (!Intrinsics.areEqual(entry.getKey(), "action")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        kVar.b(str2, linkedHashMap);
    }
}
