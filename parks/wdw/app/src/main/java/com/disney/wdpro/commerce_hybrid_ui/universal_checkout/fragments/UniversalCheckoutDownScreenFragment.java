package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.commerce_hybrid_ui.R;
import com.disney.wdpro.commerce_hybrid_ui.common.couchbase.CommerceGlobal;
import com.disney.wdpro.commerce_hybrid_ui.common.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.support.activities.n;
import com.disney.wdpro.support.util.p;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/fragments/UniversalCheckoutDownScreenFragment;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "globalResourceManager", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "getGlobalResourceManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "setGlobalResourceManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;)V", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UniversalCheckoutDownScreenFragment extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public GlobalResourceManager globalResourceManager;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/fragments/UniversalCheckoutDownScreenFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/fragments/UniversalCheckoutDownScreenFragment;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final UniversalCheckoutDownScreenFragment newInstance() {
            return new UniversalCheckoutDownScreenFragment();
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final UniversalCheckoutDownScreenFragment newInstance() {
        return INSTANCE.newInstance();
    }

    @Override // com.disney.wdpro.commons.f
    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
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
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider");
        ((CommerceHybridComponentProvider) application).getCommerceHybridComponent().inject(this);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        n stackComponent;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.universal_checkout_down_screen, container, false);
        CommerceGlobal.DfmSection dfmSection = getGlobalResourceManager().getDfmSection(CouchbaseResourceConstants.DfmConstants.TICKET_SALES);
        String title = dfmSection.getTitle();
        String message = dfmSection.getMessage();
        com.disney.wdpro.support.activities.f activity = getActivity();
        com.disney.wdpro.support.activities.f fVar = activity instanceof com.disney.wdpro.support.activities.f ? activity : null;
        if (fVar != null && (stackComponent = fVar.getStackComponent()) != null) {
            stackComponent.setTitleAndContentDescription(title, title);
        }
        ((TextView) viewInflate.findViewById(R.id.txt_screen_name)).setText(title);
        ((TextView) viewInflate.findViewById(R.id.down_screen_message)).setText(message);
        TextView textView = (TextView) viewInflate.findViewById(R.id.uc_down_icon);
        String icon = dfmSection.getIcon();
        if (icon == null) {
            icon = "";
        }
        textView.setText(p.c(icon, (String) null, 1, (Object) null));
        return viewInflate;
    }

    public final void setGlobalResourceManager(@NotNull GlobalResourceManager globalResourceManager) {
        Intrinsics.checkNotNullParameter(globalResourceManager, "<set-?>");
        this.globalResourceManager = globalResourceManager;
    }
}
