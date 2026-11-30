package com.disney.wdpro.park.fragments;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.facility.model.CTA;
import com.disney.wdpro.facility.model.HealthAdvisoryModel;
import com.disney.wdpro.park.x6;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u0003R\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/disney/wdpro/park/fragments/l0;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "", "url", "", "navigateToDeeplink", "(Ljava/lang/String;)V", "action", "buttonId", "r0", "(Ljava/lang/String;Ljava/lang/String;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Loo/y;", "healthRepository", "Loo/y;", "o0", "()Loo/y;", "setHealthRepository", "(Loo/y;)V", "Lcom/disney/wdpro/park/helpers/h;", "healthCheckStateHelper", "Lcom/disney/wdpro/park/helpers/h;", "m0", "()Lcom/disney/wdpro/park/helpers/h;", "setHealthCheckStateHelper", "(Lcom/disney/wdpro/park/helpers/h;)V", "Lg40/i;", "binding", "Lg40/i;", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHealthAdvisoryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthAdvisoryFragment.kt\ncom/disney/wdpro/park/fragments/HealthAdvisoryFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,150:1\n1#2:151\n*E\n"})
public final class l0 extends com.disney.wdpro.commons.f {

    @NotNull
    public static final String ANALYTICS_ADVISORY_CATEGORY = "HealthAdvisory";

    @Nullable
    private g40.i binding;

    @Inject
    public com.disney.wdpro.park.helpers.h healthCheckStateHelper;

    @Inject
    public oo.y healthRepository;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.park.fragments.l0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/park/fragments/l0$a;", "", "<init>", "()V", "Lcom/disney/wdpro/park/fragments/l0;", "a", "()Lcom/disney/wdpro/park/fragments/l0;", "", "ANALYTICS_ADVISORY_CATEGORY", "Ljava/lang/String;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final synchronized l0 a() {
            return new l0();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/wdpro/park/fragments/l0$b", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "", "url", "", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Ljava/lang/String;)Z", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends WebViewClient {
        b() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            l0.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("link.category", l0.ANALYTICS_ADVISORY_CATEGORY);
            if (url != null) {
                linkedHashMap.put(com.disney.wdpro.park.analytics.a.PAGE_DETAILNAME, url);
            }
            ((com.disney.wdpro.commons.f) l0.this).analyticsHelper.b(com.disney.wdpro.park.analytics.a.WEB_LINK_ACTION, linkedHashMap);
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/park/fragments/l0$c", "Lcom/disney/wdpro/support/views/n;", "Landroid/view/View;", "v", "", "onDebouncedClick", "(Landroid/view/View;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends com.disney.wdpro.support.views.n {
        final /* synthetic */ CTA $acknowledgeCTA;
        final /* synthetic */ HealthAdvisoryModel $advisoryData;

        c(HealthAdvisoryModel healthAdvisoryModel, CTA cta) {
            this.$advisoryData = healthAdvisoryModel;
            this.$acknowledgeCTA = cta;
        }

        public void onDebouncedClick(View v) {
            l0.this.m0().n(com.disney.wdpro.park.helpers.j.USER_CONFIRMED, this.$advisoryData.getConfirmedId());
            l0 l0Var = l0.this;
            String analyticsAction = this.$acknowledgeCTA.getAnalyticsAction();
            Intrinsics.checkNotNullExpressionValue(analyticsAction, "getAnalyticsAction(...)");
            String confirmedId = this.$advisoryData.getConfirmedId();
            Intrinsics.checkNotNullExpressionValue(confirmedId, "getConfirmedId(...)");
            l0Var.r0(analyticsAction, confirmedId);
            androidx.fragment.app.r activity = l0.this.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class d implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        d(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    private final void navigateToDeeplink(String url) {
        ((com.disney.wdpro.commons.f) this).childNavigator.g();
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.f) this).childNavigator;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        cVar.t(com.disney.wdpro.commons.deeplink.q0.a(contextRequireContext, url)).navigate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p0(l0 l0Var, HealthAdvisoryModel healthAdvisoryModel, CTA cta, View view) {
        l0Var.m0().n(com.disney.wdpro.park.helpers.j.USER_DENIED, healthAdvisoryModel.getUnconfirmedId());
        String analyticsAction = cta.getAnalyticsAction();
        Intrinsics.checkNotNullExpressionValue(analyticsAction, "getAnalyticsAction(...)");
        String unconfirmedId = healthAdvisoryModel.getUnconfirmedId();
        Intrinsics.checkNotNullExpressionValue(unconfirmedId, "getUnconfirmedId(...)");
        l0Var.r0(analyticsAction, unconfirmedId);
        String deeplink = cta.getDeeplink();
        Intrinsics.checkNotNullExpressionValue(deeplink, "getDeeplink(...)");
        l0Var.navigateToDeeplink(deeplink);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q0(l0 l0Var, HealthAdvisoryModel healthAdvisoryModel, CTA cta, View view) {
        l0Var.m0().n(com.disney.wdpro.park.helpers.j.USER_CONFIRMED, healthAdvisoryModel.getConfirmedId());
        String analyticsAction = cta.getAnalyticsAction();
        Intrinsics.checkNotNullExpressionValue(analyticsAction, "getAnalyticsAction(...)");
        String confirmedId = healthAdvisoryModel.getConfirmedId();
        Intrinsics.checkNotNullExpressionValue(confirmedId, "getConfirmedId(...)");
        l0Var.r0(analyticsAction, confirmedId);
        String deeplink = cta.getDeeplink();
        Intrinsics.checkNotNullExpressionValue(deeplink, "getDeeplink(...)");
        l0Var.navigateToDeeplink(deeplink);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r0(final String action, String buttonId) {
        m0().g(ANALYTICS_ADVISORY_CATEGORY, buttonId).observe(getViewLifecycleOwner(), new d(new Function1() { // from class: com.disney.wdpro.park.fragments.k0
            public final Object invoke(Object obj) {
                return l0.s0(this.a, action, (Map) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s0(l0 l0Var, String str, Map map) {
        ((com.disney.wdpro.commons.f) l0Var).analyticsHelper.b(str, map);
        return Unit.INSTANCE;
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "content/healthadvisoryscreen";
    }

    @NotNull
    public final com.disney.wdpro.park.helpers.h m0() {
        com.disney.wdpro.park.helpers.h hVar = this.healthCheckStateHelper;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("healthCheckStateHelper");
        return null;
    }

    @NotNull
    public final oo.y o0() {
        oo.y yVar = this.healthRepository;
        if (yVar != null) {
            return yVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("healthRepository");
        return null;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        ConstraintLayout root;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        g40.i iVarC = g40.i.c(inflater, container, false);
        this.binding = iVarC;
        return (iVarC == null || (root = iVarC.getRoot()) == null) ? inflater.inflate(x6.fragment_health_advisory, container, false) : root;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        WebView webView;
        WebView webView2;
        com.disney.wdpro.support.activities.n stackComponent;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        final HealthAdvisoryModel healthAdvisoryModelA = o0().a();
        if (healthAdvisoryModelA != null) {
            String headerTitle = healthAdvisoryModelA.getHeaderTitle();
            if (headerTitle != null) {
                com.disney.wdpro.support.activities.f activity = getActivity();
                com.disney.wdpro.support.activities.f fVar = activity instanceof com.disney.wdpro.support.activities.f ? activity : null;
                if (fVar != null && (stackComponent = fVar.getStackComponent()) != null) {
                    stackComponent.v(headerTitle);
                }
            }
            final CTA confirmCTA = healthAdvisoryModelA.getConfirmCTA();
            final CTA unConfirmCTA = healthAdvisoryModelA.getUnConfirmCTA();
            g40.i iVar = this.binding;
            if (iVar != null && (webView2 = iVar.webView) != null) {
                webView2.loadDataWithBaseURL(null, healthAdvisoryModelA.getHtmlContent(), "text/html", "UTF-8", null);
            }
            g40.i iVar2 = this.binding;
            if (iVar2 != null && (webView = iVar2.webView) != null) {
                webView.setWebViewClient(new b());
            }
            g40.i iVar3 = this.binding;
            if (iVar3 != null) {
                com.disney.wdpro.park.helpers.j jVarK = m0().k();
                if (healthAdvisoryModelA.getHideActionsIfReviewed().booleanValue() && (!healthAdvisoryModelA.getHideActionsIfReviewed().booleanValue() || jVarK != com.disney.wdpro.park.helpers.j.UNKNOWN)) {
                    iVar3.negativeButton.setVisibility(8);
                    iVar3.positiveButton.setVisibility(8);
                    iVar3.acknowledgeButton.setVisibility(8);
                    return;
                }
                if (confirmCTA != null && unConfirmCTA != null) {
                    iVar3.acknowledgeButton.setVisibility(8);
                    iVar3.negativeButton.setVisibility(0);
                    iVar3.positiveButton.setVisibility(0);
                    iVar3.negativeButton.setText(unConfirmCTA.getText());
                    iVar3.negativeButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.fragments.i0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            l0.p0(this.a, healthAdvisoryModelA, unConfirmCTA, view2);
                        }
                    });
                    iVar3.positiveButton.setText(confirmCTA.getText());
                    iVar3.positiveButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.fragments.j0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            l0.q0(this.a, healthAdvisoryModelA, confirmCTA, view2);
                        }
                    });
                    return;
                }
                iVar3.negativeButton.setVisibility(8);
                iVar3.positiveButton.setVisibility(8);
                if (confirmCTA == null) {
                    confirmCTA = unConfirmCTA;
                }
                if (confirmCTA != null) {
                    iVar3.acknowledgeButton.setVisibility(0);
                    iVar3.acknowledgeButton.setText(confirmCTA.getText());
                    iVar3.acknowledgeButton.setOnClickListener(new c(healthAdvisoryModelA, confirmCTA));
                }
            }
        }
    }
}
