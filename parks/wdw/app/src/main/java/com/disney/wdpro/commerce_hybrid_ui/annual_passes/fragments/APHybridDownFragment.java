package com.disney.wdpro.commerce_hybrid_ui.annual_passes.fragments;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.commerce_hybrid_ui.R;
import com.disney.wdpro.commerce_hybrid_ui.annual_passes.fragments.APHybridDownFragment;
import com.disney.wdpro.commerce_hybrid_ui.common.couchbase.CommerceGlobal;
import com.disney.wdpro.commerce_hybrid_ui.common.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.common.utils.StringUtils;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.commons.j;
import com.disney.wdpro.support.util.b;
import com.disney.wdpro.support.util.p;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 D2\u00020\u0001:\u0002EDB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010&\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%R$\u0010)\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010!\u001a\u0004\b*\u0010#\"\u0004\b+\u0010%R$\u0010,\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010!\u001a\u0004\b-\u0010#\"\u0004\b.\u0010%R$\u00100\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00107\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010>\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C¨\u0006F"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/annual_passes/fragments/APHybridDownFragment;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "", "displayDownUI", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/app/Activity;", "activity", "onAttach", "(Landroid/app/Activity;)V", "Landroid/widget/FrameLayout;", "goToUrlButton", "Landroid/widget/FrameLayout;", "getGoToUrlButton", "()Landroid/widget/FrameLayout;", "setGoToUrlButton", "(Landroid/widget/FrameLayout;)V", "Landroid/widget/TextView;", "downMessage", "Landroid/widget/TextView;", "getDownMessage", "()Landroid/widget/TextView;", "setDownMessage", "(Landroid/widget/TextView;)V", "buttonText", "getButtonText", "setButtonText", "messageText", "getMessageText", "setMessageText", "alertIcon", "getAlertIcon", "setAlertIcon", "Lcom/disney/wdpro/commerce_hybrid_ui/annual_passes/fragments/APHybridDownFragment$SalesDownActions;", "actionListener", "Lcom/disney/wdpro/commerce_hybrid_ui/annual_passes/fragments/APHybridDownFragment$SalesDownActions;", "getActionListener", "()Lcom/disney/wdpro/commerce_hybrid_ui/annual_passes/fragments/APHybridDownFragment$SalesDownActions;", "setActionListener", "(Lcom/disney/wdpro/commerce_hybrid_ui/annual_passes/fragments/APHybridDownFragment$SalesDownActions;)V", "Lcom/disney/wdpro/commons/j;", "commonsEnvironment", "Lcom/disney/wdpro/commons/j;", "getCommonsEnvironment", "()Lcom/disney/wdpro/commons/j;", "setCommonsEnvironment", "(Lcom/disney/wdpro/commons/j;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "globalResourceManager", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "getGlobalResourceManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "setGlobalResourceManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;)V", "Companion", "SalesDownActions", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAPHybridDownFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 APHybridDownFragment.kt\ncom/disney/wdpro/commerce_hybrid_ui/annual_passes/fragments/APHybridDownFragment\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,156:1\n29#2:157\n*S KotlinDebug\n*F\n+ 1 APHybridDownFragment.kt\ncom/disney/wdpro/commerce_hybrid_ui/annual_passes/fragments/APHybridDownFragment\n*L\n143#1:157\n*E\n"})
public final class APHybridDownFragment extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private SalesDownActions actionListener;

    @Nullable
    private TextView alertIcon;

    @Nullable
    private TextView buttonText;

    @Inject
    public j commonsEnvironment;

    @Nullable
    private TextView downMessage;

    @Inject
    public GlobalResourceManager globalResourceManager;

    @Nullable
    private FrameLayout goToUrlButton;

    @Nullable
    private TextView messageText;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/annual_passes/fragments/APHybridDownFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/commerce_hybrid_ui/annual_passes/fragments/APHybridDownFragment;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final APHybridDownFragment newInstance() {
            return new APHybridDownFragment();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u001a\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/annual_passes/fragments/APHybridDownFragment$SalesDownActions;", "", "goToBrowserAP", "", "uri", "Landroid/net/Uri;", "getMobileWebTicketsUrlAP", "", "setTitle", CheckoutCouchbaseConstants.TITLE, "", "fragmentView", "Landroid/view/View;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface SalesDownActions {
        @Nullable
        String getMobileWebTicketsUrlAP();

        void goToBrowserAP(@Nullable Uri uri);

        void setTitle(@NotNull CharSequence title, @Nullable View fragmentView);
    }

    private final void displayDownUI() {
        CommerceGlobal.DfmSection dfmSection = getGlobalResourceManager().getDfmSection(CouchbaseResourceConstants.DfmConstants.AP_TO_AP_UPGRADES);
        SalesDownActions salesDownActions = this.actionListener;
        Intrinsics.checkNotNull(salesDownActions);
        salesDownActions.setTitle(String.valueOf(dfmSection.getTitle()), getView());
        TextView textView = this.downMessage;
        Intrinsics.checkNotNull(textView);
        textView.setText(dfmSection.getMessage());
        TextView textView2 = this.alertIcon;
        if (textView2 != null) {
            textView2.setText(p.c(dfmSection.getIcon(), (String) null, 1, (Object) null));
        }
        final String url = dfmSection.getUrl();
        String buttonText = dfmSection.getButtonText();
        if (buttonText == null || buttonText.length() == 0) {
            FrameLayout frameLayout = this.goToUrlButton;
            Intrinsics.checkNotNull(frameLayout);
            frameLayout.setVisibility(8);
            return;
        }
        FrameLayout frameLayout2 = this.goToUrlButton;
        Intrinsics.checkNotNull(frameLayout2);
        frameLayout2.setVisibility(0);
        TextView textView3 = this.buttonText;
        Intrinsics.checkNotNull(textView3);
        if (url != null && url.length() != 0) {
            buttonText = String.format(buttonText, Arrays.copyOf(new Object[]{url}, 1));
            Intrinsics.checkNotNullExpressionValue(buttonText, "format(...)");
        }
        textView3.setText(buttonText);
        FrameLayout frameLayout3 = this.goToUrlButton;
        Intrinsics.checkNotNull(frameLayout3);
        TextView textView4 = this.buttonText;
        Intrinsics.checkNotNull(textView4);
        b.h(frameLayout3, textView4.getText().toString());
        FrameLayout frameLayout4 = this.goToUrlButton;
        Intrinsics.checkNotNull(frameLayout4);
        frameLayout4.setOnClickListener(new View.OnClickListener() { // from class: lm.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                APHybridDownFragment.displayDownUI$lambda$0(url, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayDownUI$lambda$0(String str, APHybridDownFragment aPHybridDownFragment, View view) {
        if (str == null) {
            SalesDownActions salesDownActions = aPHybridDownFragment.actionListener;
            Intrinsics.checkNotNull(salesDownActions);
            str = salesDownActions.getMobileWebTicketsUrlAP();
        }
        String strAddBaseUrlToLink = StringUtils.addBaseUrlToLink(str, aPHybridDownFragment.getCommonsEnvironment().getWebBaseUrl());
        SalesDownActions salesDownActions2 = aPHybridDownFragment.actionListener;
        Intrinsics.checkNotNull(salesDownActions2);
        salesDownActions2.goToBrowserAP(strAddBaseUrlToLink != null ? Uri.parse(strAddBaseUrlToLink) : null);
    }

    @Nullable
    public final SalesDownActions getActionListener() {
        return this.actionListener;
    }

    @Nullable
    public final TextView getAlertIcon() {
        return this.alertIcon;
    }

    @Override // com.disney.wdpro.commons.f
    @Nullable
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Nullable
    public final TextView getButtonText() {
        return this.buttonText;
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

    @Nullable
    public final TextView getDownMessage() {
        return this.downMessage;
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

    @Nullable
    public final FrameLayout getGoToUrlButton() {
        return this.goToUrlButton;
    }

    @Nullable
    public final TextView getMessageText() {
        return this.messageText;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        displayDownUI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onAttach(activity);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider");
        ((CommerceHybridComponentProvider) application).getCommerceHybridComponent().inject(this);
        try {
            this.actionListener = (SalesDownActions) activity;
        } catch (ClassCastException unused) {
            throw new ClassCastException(activity + " must implement SalesDownActions");
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_ap_hybrid_down, container, false);
        this.goToUrlButton = (FrameLayout) viewInflate.findViewById(R.id.btn_go_to_url);
        this.downMessage = (TextView) viewInflate.findViewById(R.id.ticket_sales_down_message);
        this.buttonText = (TextView) viewInflate.findViewById(R.id.btn_go_to_url_text);
        this.messageText = (TextView) viewInflate.findViewById(R.id.buy_tickets_message);
        this.alertIcon = (TextView) viewInflate.findViewById(R.id.ap_dfm_icon);
        return viewInflate;
    }

    public final void setActionListener(@Nullable SalesDownActions salesDownActions) {
        this.actionListener = salesDownActions;
    }

    public final void setAlertIcon(@Nullable TextView textView) {
        this.alertIcon = textView;
    }

    public final void setButtonText(@Nullable TextView textView) {
        this.buttonText = textView;
    }

    public final void setCommonsEnvironment(@NotNull j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "<set-?>");
        this.commonsEnvironment = jVar;
    }

    public final void setDownMessage(@Nullable TextView textView) {
        this.downMessage = textView;
    }

    public final void setGlobalResourceManager(@NotNull GlobalResourceManager globalResourceManager) {
        Intrinsics.checkNotNullParameter(globalResourceManager, "<set-?>");
        this.globalResourceManager = globalResourceManager;
    }

    public final void setGoToUrlButton(@Nullable FrameLayout frameLayout) {
        this.goToUrlButton = frameLayout;
    }

    public final void setMessageText(@Nullable TextView textView) {
        this.messageText = textView;
    }
}
