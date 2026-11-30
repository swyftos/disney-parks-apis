package com.disney.wdpro.park.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.facility.model.MobileThumbnailUrl;
import com.disney.wdpro.facility.model.ThankYouModel;
import com.disney.wdpro.park.s6;
import com.disney.wdpro.park.x6;
import com.disney.wdpro.park.z6;
import com.disney.wdpro.support.views.HyperionButton;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/disney/wdpro/park/fragments/q0;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "", "imageUrl", "", "l0", "(Ljava/lang/String;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Loo/y;", "healthRepository", "Loo/y;", "k0", "()Loo/y;", "setHealthRepository", "(Loo/y;)V", "Lcom/disney/wdpro/park/helpers/h;", "healthCheckStateHelper", "Lcom/disney/wdpro/park/helpers/h;", "j0", "()Lcom/disney/wdpro/park/helpers/h;", "setHealthCheckStateHelper", "(Lcom/disney/wdpro/park/helpers/h;)V", "Lg40/j;", "binding", "Lg40/j;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHealthThankYouFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthThankYouFragment.kt\ncom/disney/wdpro/park/fragments/HealthThankYouFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,83:1\n1#2:84\n*E\n"})
public final class q0 extends com.disney.wdpro.commons.f {
    public static final int $stable = 8;

    @Nullable
    private g40.j binding;

    @Inject
    public com.disney.wdpro.park.helpers.h healthCheckStateHelper;

    @Inject
    public oo.y healthRepository;

    private final void l0(String imageUrl) {
        RequestCreator requestCreatorLoad = Picasso.get().load(imageUrl);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        String string = getString(z6.icon_information);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        requestCreatorLoad.placeholder(new r80.a(contextRequireContext, 0, string, 30.0f, Integer.valueOf(s6.disney_blue), 2, (DefaultConstructorMarker) null));
        g40.j jVar = this.binding;
        requestCreatorLoad.into(jVar != null ? jVar.tmpshowcaseImgvwRight : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(q0 q0Var, View view) {
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.f) q0Var).childNavigator;
        Context contextRequireContext = q0Var.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        cVar.t(com.disney.wdpro.commons.deeplink.q0.a(contextRequireContext, com.disney.wdpro.support.bottombar.q0.TAB_TYPE_HOME)).navigate();
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "HealthThankYouScreen";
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
        ConstraintLayout root;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        g40.j jVarC = g40.j.c(inflater, container, false);
        this.binding = jVarC;
        return (jVarC == null || (root = jVarC.getRoot()) == null) ? inflater.inflate(x6.fragment_health_thank_you, container, false) : root;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        String statusDeniedTitle;
        String statusDeniedBody;
        MobileThumbnailUrl unconfirmedImage;
        HyperionButton hyperionButton;
        g40.j jVar;
        WebView webView;
        TextView textView;
        MobileThumbnailUrl confirmedImage;
        String headerTitle;
        com.disney.wdpro.support.activities.n stackComponent;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        ThankYouModel thankYouModelB = k0().b();
        String url = null;
        if (thankYouModelB != null && (headerTitle = thankYouModelB.getHeaderTitle()) != null) {
            com.disney.wdpro.support.activities.f activity = getActivity();
            com.disney.wdpro.support.activities.f fVar = activity instanceof com.disney.wdpro.support.activities.f ? activity : null;
            if (fVar != null && (stackComponent = fVar.getStackComponent()) != null) {
                stackComponent.v(headerTitle);
            }
        }
        if (j0().k() == com.disney.wdpro.park.helpers.j.USER_CONFIRMED) {
            statusDeniedTitle = thankYouModelB != null ? thankYouModelB.getStatusConfirmedTitle() : null;
            statusDeniedBody = thankYouModelB != null ? thankYouModelB.getStatusConfirmedBody() : null;
            if (thankYouModelB != null && (confirmedImage = thankYouModelB.getConfirmedImage()) != null) {
                url = confirmedImage.getUrl();
            }
            l0(url);
        } else {
            statusDeniedTitle = thankYouModelB != null ? thankYouModelB.getStatusDeniedTitle() : null;
            statusDeniedBody = thankYouModelB != null ? thankYouModelB.getStatusDeniedBody() : null;
            if (thankYouModelB != null && (unconfirmedImage = thankYouModelB.getUnconfirmedImage()) != null) {
                url = unconfirmedImage.getUrl();
            }
            l0(url);
        }
        String str = statusDeniedBody;
        g40.j jVar2 = this.binding;
        if (jVar2 != null && (textView = jVar2.headerTitle) != null) {
            textView.setText(statusDeniedTitle);
        }
        if (str != null && (jVar = this.binding) != null && (webView = jVar.webView) != null) {
            webView.loadDataWithBaseURL(null, str, "text/html", "UTF-8", null);
        }
        g40.j jVar3 = this.binding;
        if (jVar3 == null || (hyperionButton = jVar3.confirmButton) == null) {
            return;
        }
        hyperionButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.fragments.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                q0.m0(this.a, view2);
            }
        });
    }
}
