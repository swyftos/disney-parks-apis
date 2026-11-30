package com.disney.wdpro.park.fragments;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facility.model.LinkToAccountRowItem;
import com.disney.wdpro.facility.model.TextProperties;
import com.disney.wdpro.park.model.About;
import com.disney.wdpro.park.s6;
import com.disney.wdpro.park.x6;
import com.disney.wdpro.park.z6;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 G2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002HIB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J-\u0010)\u001a\u0004\u0018\u00010\u000f2\u0006\u0010&\u001a\u00020%2\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0007H\u0016¢\u0006\u0004\b.\u0010\u0004R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b0\u00101R\"\u00103\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0018\u0010:\u001a\u0004\u0018\u0001098\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010C\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010E\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006J"}, d2 = {"Lcom/disney/wdpro/park/fragments/d;", "Lcom/disney/wdpro/commons/viewmodels/b;", "Lcom/disney/wdpro/park/fragments/f;", "<init>", "()V", "Lcom/disney/wdpro/park/model/About;", "model", "", "p0", "(Lcom/disney/wdpro/park/model/About;)V", "", "Lcom/disney/wdpro/facility/model/LinkToAccountRowItem;", "links", "u0", "(Ljava/util/List;)V", "Landroid/view/View;", "view", "item", "", "isDeepLink", "r0", "(Landroid/view/View;Lcom/disney/wdpro/facility/model/LinkToAccountRowItem;Z)V", "link", "l0", "(Lcom/disney/wdpro/facility/model/LinkToAccountRowItem;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroidx/lifecycle/u1$c;", "factory", "m0", "(Landroidx/lifecycle/u1$c;)Lcom/disney/wdpro/park/fragments/f;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "getAnalyticsPageName", "()Ljava/lang/String;", "onDestroyView", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils", "()Lcom/disney/wdpro/commons/utils/a;", "setAppVersionUtils", "(Lcom/disney/wdpro/commons/utils/a;)V", "Loo/j;", "experienceRepository", "Loo/j;", "", "secretSettingsCount", "S", "Lcom/disney/wdpro/park/fragments/d$a;", "aboutCallback", "Lcom/disney/wdpro/park/fragments/d$a;", "Lg40/e;", "binding", "Lg40/e;", "showHelpInfo", "Z", "Companion", "a", "b", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAboutFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AboutFragment.kt\ncom/disney/wdpro/park/fragments/AboutFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,281:1\n1#2:282\n13805#3,2:283\n*S KotlinDebug\n*F\n+ 1 AboutFragment.kt\ncom/disney/wdpro/park/fragments/AboutFragment\n*L\n223#1:283,2\n*E\n"})
public final class d extends com.disney.wdpro.commons.viewmodels.b<f> {
    public static final int UNLOCK_SECRET_COUNT = 10;
    private a aboutCallback;

    @Inject
    public com.disney.wdpro.commons.utils.a appVersionUtils;

    @Nullable
    private g40.e binding;

    @Inject
    @JvmField
    @Nullable
    public oo.j experienceRepository;

    @Inject
    @JvmField
    @Nullable
    public com.disney.wdpro.commons.n parkAppConfiguration;
    private short secretSettingsCount;
    private boolean showHelpInfo = true;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\b\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/park/fragments/d$a;", "", "", "t0", "()V", "", "title", "accessibility", "setTitle", "(Ljava/lang/String;Ljava/lang/String;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void setTitle(@Nullable String title, @Nullable String accessibility);

        void t0();
    }

    private final void l0(LinkToAccountRowItem link) {
        g40.e eVar = this.binding;
        if (eVar != null) {
            String text = link.getTitle().getText();
            if (text == null || text.length() == 0) {
                eVar.blockedOutMessageContainer.setVisibility(8);
                return;
            }
            String text2 = link.getTitle().getText();
            Intrinsics.checkNotNull(text2);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text2);
            String[] clickableTextArea = link.getTitle().getClickableTextArea();
            if (clickableTextArea != null) {
                for (String str : clickableTextArea) {
                    Intrinsics.checkNotNull(str);
                    int iIndexOf$default = StringsKt.indexOf$default(text2, str, 0, false, 6, (Object) null);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(androidx.core.content.a.getColor(requireContext(), s6.disney_blue)), iIndexOf$default, str.length() + iIndexOf$default, 0);
                }
            }
            eVar.blockedOutCalendarAssistance.setText(spannableStringBuilder);
            eVar.blockedOutMessageContainer.setVisibility(0);
            TextView textView = eVar.blockedOutCalendarAssistance;
            Intrinsics.checkNotNullExpressionValue(textView, "blockedOutCalendarAssistance");
            s0(this, textView, link, false, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(d dVar, com.disney.wdpro.dash.g gVar) {
        Intrinsics.checkNotNull(gVar);
        About about = (About) CollectionsKt.getOrNull(gVar, 0);
        if (about != null) {
            dVar.p0(about);
            com.disney.wdpro.analytics.k kVar = ((com.disney.wdpro.commons.f) dVar).analyticsHelper;
            DynamicAnalytics analytics = about.getAnalytics();
            kVar.i(analytics != null ? analytics.getState() : null, Reflection.getOrCreateKotlinClass(d.class).getSimpleName(), new Map.Entry[0]);
        }
    }

    private final void p0(About model) {
        String strF;
        String note;
        List<LinkToAccountRowItem> links;
        LinkToAccountRowItem feedbackCta;
        String url;
        String feedback;
        ExperienceInfo.Config configuration;
        g40.e eVar = this.binding;
        if (eVar != null) {
            oo.j jVar = this.experienceRepository;
            a aVar = null;
            ExperienceInfo.AboutThisAppConfig aboutThisAppConfig = (jVar == null || (configuration = jVar.getConfiguration()) == null) ? null : configuration.getAboutThisAppConfig();
            if (aboutThisAppConfig == null || (strF = aboutThisAppConfig.getMaxAppVersionForHelpInfo()) == null) {
                com.disney.wdpro.commons.n nVar = this.parkAppConfiguration;
                Intrinsics.checkNotNull(nVar);
                strF = nVar.f();
            }
            com.disney.wdpro.commons.utils.a appVersionUtils = getAppVersionUtils();
            com.disney.wdpro.commons.n nVar2 = this.parkAppConfiguration;
            Intrinsics.checkNotNull(nVar2);
            boolean zC = appVersionUtils.c(nVar2.f(), strF);
            this.showHelpInfo = zC;
            boolean z = zC && (feedback = model.getFeedback()) != null && feedback.length() > 0;
            boolean z2 = this.showHelpInfo && (feedbackCta = model.getFeedbackCta()) != null && (url = feedbackCta.getUrl()) != null && url.length() > 0;
            boolean z3 = this.showHelpInfo && (links = model.getLinks()) != null && (links.isEmpty() ^ true);
            boolean z4 = this.showHelpInfo && (note = model.getNote()) != null && note.length() > 0;
            if (z || z2 || z3 || z4) {
                eVar.dividerViewAbout.setVisibility(0);
            } else {
                eVar.dividerViewAbout.setVisibility(8);
            }
            if (z) {
                eVar.txtLoveHearing.setVisibility(0);
            } else {
                eVar.txtLoveHearing.setVisibility(8);
            }
            if (z2) {
                LinkToAccountRowItem feedbackCta2 = model.getFeedbackCta();
                if (feedbackCta2 != null) {
                    eVar.btnEmailUs.setText(feedbackCta2.getTitle().getText());
                    eVar.btnEmailUs.setTypeface(com.disney.wdpro.support.font.a.g(getContext()), 1);
                    String accessibility = feedbackCta2.getTitle().getAccessibility();
                    if (accessibility != null) {
                        eVar.btnEmailUs.setContentDescription(accessibility);
                    }
                    Button button = eVar.btnEmailUs;
                    Intrinsics.checkNotNullExpressionValue(button, "btnEmailUs");
                    s0(this, button, feedbackCta2, false, 4, null);
                }
                eVar.btnEmailUs.setVisibility(0);
            } else {
                eVar.btnEmailUs.setVisibility(8);
            }
            eVar.aboutLogo.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.fragments.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d.q0(this.a, view);
                }
            });
            TextProperties header = model.getHeader();
            if (header != null) {
                a aVar2 = this.aboutCallback;
                if (aVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("aboutCallback");
                } else {
                    aVar = aVar2;
                }
                aVar.setTitle(header.getText(), header.getAccessibility());
            }
            eVar.versionNameLabel.setText(model.getVersionLabel());
            eVar.buildNameLabel.setText(model.getBuildLabel());
            TextView textView = eVar.versionName;
            com.disney.wdpro.commons.n nVar3 = this.parkAppConfiguration;
            Intrinsics.checkNotNull(nVar3);
            textView.setText(nVar3.f());
            TextView textView2 = eVar.buildName;
            com.disney.wdpro.commons.n nVar4 = this.parkAppConfiguration;
            Intrinsics.checkNotNull(nVar4);
            textView2.setText(nVar4.b());
            eVar.txtCopyright.setText(model.getCopyright());
            eVar.txtAppName.setText(model.getAppName());
            eVar.txtLoveHearing.setText(model.getFeedback());
            if (z4) {
                String note2 = model.getNote();
                if (note2 != null) {
                    eVar.aboutPolicy.setText(Html.fromHtml(note2, 63));
                }
                eVar.aboutPolicy.setVisibility(0);
            } else {
                eVar.aboutPolicy.setVisibility(8);
            }
            LinkToAccountRowItem blockoutLink = model.getBlockoutLink();
            if (blockoutLink != null) {
                l0(blockoutLink);
            }
            com.disney.wdpro.support.accessibility.d dVarM = new com.disney.wdpro.support.accessibility.d(getContext()).a(z6.about_app_name_trademark).m(model.getVersionLabel());
            com.disney.wdpro.commons.n nVar5 = this.parkAppConfiguration;
            Intrinsics.checkNotNull(nVar5);
            com.disney.wdpro.support.accessibility.d dVarM2 = dVarM.f(nVar5.f()).m(model.getBuildLabel());
            com.disney.wdpro.commons.n nVar6 = this.parkAppConfiguration;
            Intrinsics.checkNotNull(nVar6);
            eVar.disneylandVersionLayout.setContentDescription(dVarM2.f(nVar6.b()).m(model.getCopyright()).toString());
            if (!z3) {
                eVar.aboutLegalElements.setVisibility(8);
                return;
            }
            List<LinkToAccountRowItem> links2 = model.getLinks();
            if (links2 != null) {
                u0(links2);
            }
            eVar.aboutLegalElements.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q0(d dVar, View view) {
        short s = (short) (dVar.secretSettingsCount + 1);
        dVar.secretSettingsCount = s;
        if (s == 10) {
            dVar.secretSettingsCount = (short) 0;
            a aVar = dVar.aboutCallback;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("aboutCallback");
                aVar = null;
            }
            aVar.t0();
        }
    }

    private final void r0(View view, final LinkToAccountRowItem item, final boolean isDeepLink) {
        final String url = item.getUrl();
        if (url != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.fragments.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    d.t0(isDeepLink, this, url, item, view2);
                }
            });
        }
    }

    static /* synthetic */ void s0(d dVar, View view, LinkToAccountRowItem linkToAccountRowItem, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        dVar.r0(view, linkToAccountRowItem, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t0(boolean z, d dVar, String str, LinkToAccountRowItem linkToAccountRowItem, View view) {
        PackageManager packageManager;
        String action;
        if (z) {
            com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.f) dVar).childNavigator;
            Context contextRequireContext = dVar.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            cVar.t(com.disney.wdpro.commons.deeplink.q0.a(contextRequireContext, str)).navigate();
        } else {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            androidx.fragment.app.r activity = dVar.getActivity();
            if (activity != null && (packageManager = activity.getPackageManager()) != null && intent.resolveActivity(packageManager) != null) {
                ((com.disney.wdpro.commons.f) dVar).childNavigator.w(intent).navigate();
            }
        }
        DynamicAnalytics analytics = linkToAccountRowItem.getAnalytics();
        if (analytics == null || (action = analytics.getAction()) == null) {
            return;
        }
        ((com.disney.wdpro.commons.f) dVar).analyticsHelper.b(action, analytics.getData());
    }

    private final void u0(List<? extends LinkToAccountRowItem> links) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        g40.e eVar = this.binding;
        if (eVar != null && (linearLayout2 = eVar.aboutLegalElements) != null) {
            linearLayout2.removeAllViews();
        }
        for (LinkToAccountRowItem linkToAccountRowItem : links) {
            com.disney.wdpro.commons.utils.a appVersionUtils = getAppVersionUtils();
            String minAppVersion = linkToAccountRowItem.getMinAppVersion();
            if (minAppVersion == null) {
                minAppVersion = "";
            }
            if (appVersionUtils.b(minAppVersion, false)) {
                int i = x6.about_legal_element;
                g40.e eVar2 = this.binding;
                View viewInflate = layoutInflaterFrom.inflate(i, (ViewGroup) (eVar2 != null ? eVar2.aboutLegalElements : null), false);
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView = (TextView) viewInflate;
                textView.setText(linkToAccountRowItem.getTitle().getText());
                textView.setTypeface(com.disney.wdpro.support.font.a.g(getContext()));
                textView.setContentDescription(linkToAccountRowItem.getTitle().getAccessibility());
                r0(textView, linkToAccountRowItem, false);
                g40.e eVar3 = this.binding;
                if (eVar3 != null && (linearLayout = eVar3.aboutLegalElements) != null) {
                    linearLayout.addView(textView);
                }
            }
        }
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final com.disney.wdpro.commons.utils.a getAppVersionUtils() {
        com.disney.wdpro.commons.utils.a aVar = this.appVersionUtils;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appVersionUtils");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public f getOrCreateViewModel(@NotNull androidx.lifecycle.u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (f) androidx.lifecycle.v1.f(requireActivity(), factory).a(f.class);
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        a activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.park.fragments.AboutFragment.AboutCallback");
        this.aboutCallback = activity;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*com.disney.wdpro.commons.f*/.onCreate(savedInstanceState);
        ((f) getViewModel()).r().observe(this, new androidx.lifecycle.s0() { // from class: com.disney.wdpro.park.fragments.a
            public final void onChanged(Object obj) {
                d.o0(this.a, (com.disney.wdpro.dash.g) obj);
            }
        });
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        ScrollView root;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        g40.e eVarC = g40.e.c(inflater, container, false);
        this.binding = eVarC;
        return (eVarC == null || (root = eVarC.getRoot()) == null) ? inflater.inflate(x6.fragment_about, container, false) : root;
    }

    public void onDestroyView() {
        super/*com.disney.wdpro.commons.f*/.onDestroyView();
        this.binding = null;
    }
}
