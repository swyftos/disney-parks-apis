package com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment;

import android.content.ActivityNotFoundException;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.r;
import com.disney.wdpro.commerce.admissionsoverview.constants.AdmissionOverviewConstants;
import com.disney.wdpro.commerce_hybrid_ui.R;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.couchbase.CommerceGlobal;
import com.disney.wdpro.commerce_hybrid_ui.common.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.common.utils.StringUtils;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.config.TicketSalesHybridConstants;
import com.disney.wdpro.commons.j;
import com.disney.wdpro.support.util.p;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 42\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00101R\u0016\u00103\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00101¨\u00065"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/fragment/TicketSalesDownScreenFragment;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "configuration", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "getConfiguration", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "setConfiguration", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "globalResourceManager", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "getGlobalResourceManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "setGlobalResourceManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;)V", "Lcom/disney/wdpro/commons/j;", "commonsEnvironment", "Lcom/disney/wdpro/commons/j;", "getCommonsEnvironment", "()Lcom/disney/wdpro/commons/j;", "setCommonsEnvironment", "(Lcom/disney/wdpro/commons/j;)V", "entryPointId", "Ljava/lang/String;", "Landroid/widget/FrameLayout;", "goToUrlButton", "Landroid/widget/FrameLayout;", "Landroid/widget/TextView;", "downMessage", "Landroid/widget/TextView;", "buttonText", "alertIcon", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TicketSalesDownScreenFragment extends com.disney.wdpro.commons.f {

    @NotNull
    private static final String ARG_ENTRY_POINT_ID = "ARG_ENTRY_POINT_ID";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private TextView alertIcon;
    private TextView buttonText;

    @Inject
    public j commonsEnvironment;

    @Inject
    public CommerceHybridConfiguration configuration;
    private TextView downMessage;

    @Nullable
    private String entryPointId;

    @Inject
    public GlobalResourceManager globalResourceManager;
    private FrameLayout goToUrlButton;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/fragment/TicketSalesDownScreenFragment$Companion;", "", "<init>", "()V", TicketSalesDownScreenFragment.ARG_ENTRY_POINT_ID, "", "newInstance", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/fragment/TicketSalesDownScreenFragment;", "entryPointId", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final TicketSalesDownScreenFragment newInstance(@NotNull String entryPointId) {
            Intrinsics.checkNotNullParameter(entryPointId, "entryPointId");
            TicketSalesDownScreenFragment ticketSalesDownScreenFragment = new TicketSalesDownScreenFragment();
            Bundle bundle = new Bundle();
            bundle.putString(TicketSalesDownScreenFragment.ARG_ENTRY_POINT_ID, entryPointId);
            ticketSalesDownScreenFragment.setArguments(bundle);
            return ticketSalesDownScreenFragment;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final TicketSalesDownScreenFragment newInstance(@NotNull String str) {
        return INSTANCE.newInstance(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$1(String str, TicketSalesDownScreenFragment ticketSalesDownScreenFragment, View view) {
        try {
            ticketSalesDownScreenFragment.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (ActivityNotFoundException unused) {
        }
    }

    @Override // com.disney.wdpro.commons.f
    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final j getCommonsEnvironment() {
        j jVar = this.commonsEnvironment;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commonsEnvironment");
        return null;
    }

    @NotNull
    public final CommerceHybridConfiguration getConfiguration() {
        CommerceHybridConfiguration commerceHybridConfiguration = this.configuration;
        if (commerceHybridConfiguration != null) {
            return commerceHybridConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("configuration");
        return null;
    }

    @NotNull
    public final GlobalResourceManager getGlobalResourceManager() {
        GlobalResourceManager globalResourceManager = this.globalResourceManager;
        if (globalResourceManager != null) {
            return globalResourceManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("globalResourceManager");
        return null;
    }

    @Override // com.disney.wdpro.commons.f
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNull(rVarRequireActivity);
        ComponentCallbacks2 application = rVarRequireActivity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider");
        ((CommerceHybridComponentProvider) application).getCommerceHybridComponent().inject(this);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.entryPointId = arguments.getString(ARG_ENTRY_POINT_ID);
        }
        View viewInflate = inflater.inflate(R.layout.ticket_sales_fragment_hybrid_down_screen, container, false);
        View viewFindViewById = viewInflate.findViewById(R.id.btn_go_to_url);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.goToUrlButton = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.ticket_sales_down_message);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.downMessage = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.btn_go_to_url_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.buttonText = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.ticket_sales_down_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.alertIcon = (TextView) viewFindViewById4;
        CommerceGlobal.DfmSection dfmSection = getGlobalResourceManager().getDfmSection(StringsKt.equals(TicketSalesHybridConstants.TICKET_SALES_ENTRYPOINT, this.entryPointId, true) ? CouchbaseResourceConstants.DfmConstants.TICKET_SALES : CouchbaseResourceConstants.DfmConstants.TICKET_MODS);
        String title = dfmSection.getTitle();
        String message = dfmSection.getMessage();
        final String url = dfmSection.getUrl();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String buttonText = dfmSection.getButtonText();
        Intrinsics.checkNotNull(buttonText);
        String str = String.format(buttonText, Arrays.copyOf(new Object[]{url}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        com.disney.wdpro.support.activities.f activity = getActivity();
        Intrinsics.checkNotNull(activity);
        activity.getStackComponent().setTitleAndContentDescription(title, title);
        TextView textView = this.downMessage;
        FrameLayout frameLayout = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downMessage");
            textView = null;
        }
        textView.setText(message);
        TextView textView2 = this.buttonText;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonText");
            textView2 = null;
        }
        textView2.setText(str);
        TextView textView3 = this.alertIcon;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("alertIcon");
            textView3 = null;
        }
        textView3.setText(p.c(dfmSection.getIcon(), (String) null, 1, (Object) null));
        if (str.length() == 0) {
            FrameLayout frameLayout2 = this.goToUrlButton;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("goToUrlButton");
            } else {
                frameLayout = frameLayout2;
            }
            frameLayout.setVisibility(8);
            return viewInflate;
        }
        FrameLayout frameLayout3 = this.goToUrlButton;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("goToUrlButton");
            frameLayout3 = null;
        }
        frameLayout3.setVisibility(0);
        FrameLayout frameLayout4 = this.goToUrlButton;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("goToUrlButton");
            frameLayout4 = null;
        }
        com.disney.wdpro.support.util.b.h(frameLayout4, str);
        if (url != null && url.length() != 0) {
            if (!StringsKt.startsWith$default(url, AdmissionOverviewConstants.HTTP, false, 2, (Object) null) && !StringUtils.isDeepLinkValid(url)) {
                url = getCommonsEnvironment().getWebBaseUrl() + url;
            }
            FrameLayout frameLayout5 = this.goToUrlButton;
            if (frameLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("goToUrlButton");
            } else {
                frameLayout = frameLayout5;
            }
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TicketSalesDownScreenFragment.onCreateView$lambda$1(url, this, view);
                }
            });
        }
        return viewInflate;
    }

    public final void setCommonsEnvironment(@NotNull j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "<set-?>");
        this.commonsEnvironment = jVar;
    }

    public final void setConfiguration(@NotNull CommerceHybridConfiguration commerceHybridConfiguration) {
        Intrinsics.checkNotNullParameter(commerceHybridConfiguration, "<set-?>");
        this.configuration = commerceHybridConfiguration;
    }

    public final void setGlobalResourceManager(@NotNull GlobalResourceManager globalResourceManager) {
        Intrinsics.checkNotNullParameter(globalResourceManager, "<set-?>");
        this.globalResourceManager = globalResourceManager;
    }
}
