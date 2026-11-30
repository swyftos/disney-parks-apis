package bn;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.commons.f;
import jn.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import zm.d;
import zm.e;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 62\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010&\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%R$\u0010)\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010!\u001a\u0004\b*\u0010#\"\u0004\b+\u0010%R$\u0010,\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010!\u001a\u0004\b-\u0010#\"\u0004\b.\u0010%R\"\u00100\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u00068"}, d2 = {"Lbn/a;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "", "p2", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/app/Activity;", "activity", "onAttach", "(Landroid/app/Activity;)V", "Landroid/widget/FrameLayout;", "goToUrlButton", "Landroid/widget/FrameLayout;", "getGoToUrlButton", "()Landroid/widget/FrameLayout;", "setGoToUrlButton", "(Landroid/widget/FrameLayout;)V", "Landroid/widget/TextView;", "downMessage", "Landroid/widget/TextView;", "getDownMessage", "()Landroid/widget/TextView;", "setDownMessage", "(Landroid/widget/TextView;)V", "buttonText", "getButtonText", "setButtonText", "messageText", "getMessageText", "setMessageText", "alertIcon", "getAlertIcon", "setAlertIcon", "Lkn/a;", "globalResourceManager", "Lkn/a;", "q2", "()Lkn/a;", "setGlobalResourceManager", "(Lkn/a;)V", "Companion", "a", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAPHybridDownFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 APHybridDownFragment.kt\ncom/disney/wdpro/commerce_hybrid_ui/annual_passes/fragments/APHybridDownFragment\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,156:1\n29#2:157\n*S KotlinDebug\n*F\n+ 1 APHybridDownFragment.kt\ncom/disney/wdpro/commerce_hybrid_ui/annual_passes/fragments/APHybridDownFragment\n*L\n143#1:157\n*E\n"})
public final class a extends f {
    private TextView alertIcon;
    private TextView buttonText;
    private TextView downMessage;
    private FrameLayout goToUrlButton;
    private TextView messageText;

    private final void p2() {
        q2();
        throw null;
    }

    @Override // com.disney.wdpro.commons.f
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        p2();
    }

    public void onAttach(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onAttach(activity);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider");
        ((b) application).a();
        throw null;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(e.fragment_ap_hybrid_down, container, false);
        this.goToUrlButton = (FrameLayout) viewInflate.findViewById(d.btn_go_to_url);
        this.downMessage = (TextView) viewInflate.findViewById(d.ticket_sales_down_message);
        this.buttonText = (TextView) viewInflate.findViewById(d.btn_go_to_url_text);
        this.messageText = (TextView) viewInflate.findViewById(d.buy_tickets_message);
        this.alertIcon = (TextView) viewInflate.findViewById(d.ap_dfm_icon);
        return viewInflate;
    }

    public final kn.a q2() {
        Intrinsics.throwUninitializedPropertyAccessException("globalResourceManager");
        return null;
    }
}
