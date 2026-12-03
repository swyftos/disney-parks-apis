package jp.tokyodisneyresort.portalapp.ui.main.my;

import D8.LocationState;
import D8.User;
import U7.C1960z0;
import Y8.AbstractC0579e;
import Y8.ShowBeforeLoginDialogEvent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentManager;
import java.io.Serializable;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterByCategory;
import jp.tokyodisneyresort.portalapp.domain.data.Spotlight;
import jp.tokyodisneyresort.portalapp.domain.data.SpotlightButton;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassMaster;
import jp.tokyodisneyresort.portalapp.flux.stores.SpotLightDetailScreenStore;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestActivity;
import jp.tokyodisneyresort.portalapp.ui.photo.PhotoActivity;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessActivity;
import jp.tokyodisneyresort.portalapp.ui.qr.TicketQRScanActivity;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC1272b0;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC1291m;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;

/* JADX INFO: compiled from: SpotLightDetailActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u008a\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t:\u0004\u008b\u0001\u008c\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0012\u001a\u00020\u00112\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u0015J\u000f\u0010\u001a\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u000bJ\u001f\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u0015J\u000f\u0010\u001c\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u000bJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0011H\u0002¢\u0006\u0004\b \u0010\u000bJ\u001b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020\u00112\b\u0010'\u001a\u0004\u0018\u00010&H\u0014¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0011H\u0014¢\u0006\u0004\b*\u0010\u000bJ\u000f\u0010+\u001a\u00020\u0011H\u0014¢\u0006\u0004\b+\u0010\u000bJ)\u00101\u001a\u00020\u00112\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,2\b\u00100\u001a\u0004\u0018\u00010/H\u0014¢\u0006\u0004\b1\u00102J\u0011\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0011H\u0016¢\u0006\u0004\b6\u0010\u000bJ\u001f\u0010:\u001a\u00020\u00112\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020#H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00112\u0006\u00109\u001a\u00020#H\u0016¢\u0006\u0004\b<\u0010=R\"\u0010E\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010M\u001a\u00020F8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010U\u001a\u00020N8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u001b\u0010[\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u001b\u0010`\u001a\u00020\\8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010X\u001a\u0004\b^\u0010_R\u0016\u0010d\u001a\u00020a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010g\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\"\u0010o\u001a\u00020h8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR.\u0010y\u001a\b\u0012\u0004\u0012\u00020q0p8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\br\u0010s\u0012\u0004\bx\u0010\u000b\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\u0016\u0010|\u001a\u00020z8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010{R\u001d\u0010\u0081\u0001\u001a\u00020}8BX\u0082\u0084\u0002¢\u0006\r\n\u0004\b~\u0010X\u001a\u0005\b\u007f\u0010\u0080\u0001R\u0018\u00108\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001a\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001a\u0010\u0089\u0001\u001a\u00030\u0086\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001¨\u0006\u008d\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/SpotLightDetailActivity;", "LI8/q0;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/d;", "LM8/b$b;", "Ljp/tokyodisneyresort/portalapp/utils/m;", "Lia/C0;", "Ljp/tokyodisneyresort/portalapp/ui/prioritypass/b;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/c;", "Ljp/tokyodisneyresort/portalapp/utils/b0;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/d$c;", "<init>", "()V", "LO7/A0;", "spotlightButtonAction", "", "isLoggedIn", "isInPark", "Lza/G;", "W5", "(LO7/A0;ZZ)V", "Y5", "(ZZ)V", "f6", "(Z)V", "X5", "b6", "a6", "g6", "d6", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterByCategory;", "m5", "()Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterByCategory;", "V5", "LO7/l;", "facilityCategory", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "j5", "(LO7/l;)Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/view/View;", "V2", "()Landroid/view/View;", "finish", "LM8/d;", "serviceType", "categoryType", "O", "(LM8/d;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "J0", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "Lw8/d;", "F", "Lw8/d;", "k5", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/SpotLightDetailScreenStore;", "G", "Ljp/tokyodisneyresort/portalapp/flux/stores/SpotLightDetailScreenStore;", "p5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/SpotLightDetailScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/SpotLightDetailScreenStore;)V", "sharedStore", "Lx8/B3;", "H", "Lx8/B3;", "o5", "()Lx8/B3;", "setSharedActionCreator", "(Lx8/B3;)V", "sharedActionCreator", "Landroid/widget/Button;", "I", "Lza/k;", "n5", "()Landroid/widget/Button;", "retryButton", "Landroid/widget/RelativeLayout;", "J", "l5", "()Landroid/widget/RelativeLayout;", "errorContent", "Lx7/z0;", "V", "Lx7/z0;", "binding", "W", "Z", "shouldShowErrorContent", "Lx8/o4;", "X", "Lx8/o4;", "r5", "()Lx8/o4;", "setUserActionCreator", "(Lx8/o4;)V", "userActionCreator", "Lw8/q;", "LD8/O;", "Y", "Lw8/q;", "s5", "()Lw8/q;", "setUserAsyncDispatcher", "(Lw8/q;)V", "getUserAsyncDispatcher$annotations", "userAsyncDispatcher", "Lic/b;", "Lic/b;", "subscriptions", "Ljp/tokyodisneyresort/portalapp/ui/main/my/SpotLightDetailActivity$b;", "i0", "q5", "()Ljp/tokyodisneyresort/portalapp/ui/main/my/SpotLightDetailActivity$b;", "spotlight", "j0", "LM8/d;", "k0", "LO7/l;", "Lio/realm/M;", "l0", "Lio/realm/M;", "realm", "m0", "a", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class SpotLightDetailActivity extends I8.q0 implements jp.tokyodisneyresort.portalapp.ui.entryrequest.d, M8.b.InterfaceC0030b, InterfaceC1291m, p024ia.C0, jp.tokyodisneyresort.portalapp.ui.prioritypass.b, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c, InterfaceC1272b0, jp.tokyodisneyresort.portalapp.ui.entryrequest.d.c {

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @o7.a
    public SpotLightDetailScreenStore sharedStore;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @o7.a
    public p070x8.B3 sharedActionCreator;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private x7.z0 binding;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private boolean shouldShowErrorContent;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    @o7.a
    public p070x8.o4 userActionCreator;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    @o7.a
    public p066w8.q<User> userAsyncDispatcher;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private ic.b subscriptions;

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    private O7.l facilityCategory;

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    private io.realm.M realm;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final p079za.k retryButton = C1287j.d(this, R.id.retry);

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final p079za.k errorContent = C1287j.d(this, R.id.error_content);

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    private final p079za.k spotlight = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.M3
        @Override // Ka.a
        public final Object invoke() {
            return SpotLightDetailActivity.U5(this.a);
        }
    });

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    private M8.d serviceType = M8.d.STANDBY_PASS;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.SpotLightDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SpotLightDetailActivity.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u000fR\u0014\u0010\u0019\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u000f¨\u0006\u001a"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/SpotLightDetailActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljp/tokyodisneyresort/portalapp/domain/data/Spotlight;", "spotlight", "", "isStartFormTakeOver", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljp/tokyodisneyresort/portalapp/domain/data/Spotlight;Z)Landroid/content/Intent;", "", "KEY_SPOTLIGHT", "Ljava/lang/String;", "KEY_IS_START_FROM_TAKE_OVER", "", "REQUEST_LOGIN_SPOTLIGHT", "I", "REQUEST_CODE_SPOTLIGHT_DETAIL", "REQUEST_LOGIN_MOBILE_ORDER", "REQUEST_TICKET_SCAN_MOBILE_ORDER", "REQUEST_LOGIN_SPOTLIGHT_IN_WEB_VIEW", "KEY_WEB_VIEW_ACTION", "KEY_WEB_VIEW_MOBILE_ODER", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context, Spotlight spotlight, boolean isStartFormTakeOver) {
            C1346t.f(context, "context");
            C1346t.f(spotlight, "spotlight");
            Intent intent = new Intent(context, (Class<?>) SpotLightDetailActivity.class);
            String strBn = spotlight.bn();
            SpotlightButton spotlightButtonCn = spotlight.cn();
            O7.A0 a0Zm = spotlightButtonCn != null ? spotlightButtonCn.Zm() : null;
            SpotlightButton spotlightButtonCn2 = spotlight.cn();
            String strBn2 = spotlightButtonCn2 != null ? spotlightButtonCn2.bn() : null;
            String strZm = spotlight.Zm();
            SpotlightButton spotlightButtonCn3 = spotlight.cn();
            String strA4 = spotlightButtonCn3 != null ? spotlightButtonCn3.a4() : null;
            SpotlightButton spotlightButtonCn4 = spotlight.cn();
            intent.putExtra("key_spotlight", new SpotlightSerializable(strBn, a0Zm, strBn2, strZm, strA4, spotlightButtonCn4 != null ? spotlightButtonCn4.a6() : null));
            intent.putExtra("key_is_start_from_take_over", isStartFormTakeOver);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.SpotLightDetailActivity$b, reason: from toString */
    /* JADX INFO: compiled from: SpotLightDetailActivity.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b\u0017\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b\u001d\u0010!¨\u0006\""}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/SpotLightDetailActivity$b;", "Ljava/io/Serializable;", "", "bodyTextUrl", "LO7/A0;", "spotlightButtonAction", "label", "analyticsName", "facilityCode", "LO7/l;", "facilityCategory", "<init>", "(Ljava/lang/String;LO7/A0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LO7/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "LO7/A0;", "f", "()LO7/A0;", "c", "e", "d", "LO7/l;", "()LO7/l;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class SpotlightSerializable implements Serializable {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String bodyTextUrl;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final O7.A0 spotlightButtonAction;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final String label;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final String analyticsName;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        private final String facilityCode;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        private final O7.l facilityCategory;

        public SpotlightSerializable(String bodyTextUrl, O7.A0 a0, String str, String analyticsName, String str2, O7.l lVar) {
            C1346t.f(bodyTextUrl, "bodyTextUrl");
            C1346t.f(analyticsName, "analyticsName");
            this.bodyTextUrl = bodyTextUrl;
            this.spotlightButtonAction = a0;
            this.label = str;
            this.analyticsName = analyticsName;
            this.facilityCode = str2;
            this.facilityCategory = lVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAnalyticsName() {
            return this.analyticsName;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getBodyTextUrl() {
            return this.bodyTextUrl;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final O7.l getFacilityCategory() {
            return this.facilityCategory;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getFacilityCode() {
            return this.facilityCode;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SpotlightSerializable)) {
                return false;
            }
            SpotlightSerializable spotlightSerializable = (SpotlightSerializable) other;
            return C1346t.a(this.bodyTextUrl, spotlightSerializable.bodyTextUrl) && this.spotlightButtonAction == spotlightSerializable.spotlightButtonAction && C1346t.a(this.label, spotlightSerializable.label) && C1346t.a(this.analyticsName, spotlightSerializable.analyticsName) && C1346t.a(this.facilityCode, spotlightSerializable.facilityCode) && this.facilityCategory == spotlightSerializable.facilityCategory;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final O7.A0 getSpotlightButtonAction() {
            return this.spotlightButtonAction;
        }

        public int hashCode() {
            int iHashCode = this.bodyTextUrl.hashCode() * 31;
            O7.A0 a0 = this.spotlightButtonAction;
            int iHashCode2 = (iHashCode + (a0 == null ? 0 : a0.hashCode())) * 31;
            String str = this.label;
            int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.analyticsName.hashCode()) * 31;
            String str2 = this.facilityCode;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            O7.l lVar = this.facilityCategory;
            return iHashCode4 + (lVar != null ? lVar.hashCode() : 0);
        }

        public String toString() {
            return "SpotlightSerializable(bodyTextUrl=" + this.bodyTextUrl + ", spotlightButtonAction=" + this.spotlightButtonAction + ", label=" + this.label + ", analyticsName=" + this.analyticsName + ", facilityCode=" + this.facilityCode + ", facilityCategory=" + this.facilityCategory + ")";
        }
    }

    /* JADX INFO: compiled from: SpotLightDetailActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[O7.A0.values().length];
            try {
                iArr[O7.A0.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[O7.A0.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[O7.A0.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[O7.A0.e.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[O7.A0.f.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[O7.A0.g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            a = iArr;
            int[] iArr2 = new int[M8.d.values().length];
            try {
                iArr2[M8.d.ENTRY_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[M8.d.PREMIER_ACCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[M8.d.STANDBY_PASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[M8.d.MOBILE_ORDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            b = iArr2;
            int[] iArr3 = new int[O7.l.values().length];
            try {
                iArr3[O7.l.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[O7.l.e.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[O7.l.f.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[O7.l.c.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            c = iArr3;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            x7.z0 z0Var = SpotLightDetailActivity.this.binding;
            if (z0Var == null) {
                C1346t.w("binding");
                z0Var = null;
            }
            z0Var.z.reload();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SpotLightDetailActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ SpotLightDetailActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, p079za.G> {
            final /* synthetic */ View a;
            final /* synthetic */ f b;

            public a(View view, f fVar) {
                this.a = view;
                this.b = fVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p079za.G invoke(Long l) {
                a(l);
                return p079za.G.a;
            }
        }

        public f(View view, SpotLightDetailActivity spotLightDetailActivity) {
            this.a = view;
            this.b = spotLightDetailActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(U7.q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new jp.tokyodisneyresort.portalapp.utils.Z(new a(this.a, this)));
            SpotLightDetailActivity spotLightDetailActivity = this.b;
            O7.A0 spotlightButtonAction = spotLightDetailActivity.q5().getSpotlightButtonAction();
            Z7.g loginSession = ((User) this.b.g3().getUserStore().b()).getLoginSession();
            spotLightDetailActivity.W5(spotlightButtonAction, loginSession != null ? loginSession.f() : false, ((LocationState) this.b.Y2().getStore().b()).getIsInPark());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A5(Uri it) {
        C1346t.f(it, "it");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G B5(SpotLightDetailActivity spotLightDetailActivity, M8.d webViewServiceType, O7.l lVar) {
        C1346t.f(webViewServiceType, "webViewServiceType");
        spotLightDetailActivity.serviceType = webViewServiceType;
        spotLightDetailActivity.facilityCategory = lVar;
        spotLightDetailActivity.V5();
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G C5(String facilityCode) {
        C1346t.f(facilityCode, "facilityCode");
        X8.a.a.b(new AbstractC0579e.ShowInAppFacilityDetailDeepLink(facilityCode));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G D5(final SpotLightDetailActivity spotLightDetailActivity, p079za.q qVar) {
        C1346t.f(qVar, "<destruct>");
        PremierAccessMasterV3 premierAccessMasterV3 = (PremierAccessMasterV3) qVar.a();
        final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) qVar.b();
        p066w8.d.c(spotLightDetailActivity.k5(), new ActionCreate[]{spotLightDetailActivity.o5().b()}, null, null, 6, null);
        if (premierAccessMasterV3 == null || bVar == null) {
            return p079za.G.a;
        }
        spotLightDetailActivity.T5(premierAccessMasterV3, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.c4
            @Override // Ka.a
            public final Object invoke() {
                return SpotLightDetailActivity.E5(this.a, bVar);
            }
        }, spotLightDetailActivity.getSupportFragmentManager(), bVar);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G E5(SpotLightDetailActivity spotLightDetailActivity, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        spotLightDetailActivity.startActivityForResult(PremierAccessActivity.Companion.b(PremierAccessActivity.INSTANCE, spotLightDetailActivity, bVar, null, 4, null), 1022);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G F5(SpotLightDetailActivity spotLightDetailActivity, p079za.q qVar) {
        C1346t.f(qVar, "<destruct>");
        StandbyPassMaster standbyPassMaster = (StandbyPassMaster) qVar.a();
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) qVar.b();
        p066w8.d.c(spotLightDetailActivity.k5(), new ActionCreate[]{spotLightDetailActivity.o5().c()}, null, null, 6, null);
        if (standbyPassMaster == null || bVar == null) {
            return p079za.G.a;
        }
        FragmentManager supportFragmentManager = spotLightDetailActivity.getSupportFragmentManager();
        C1346t.e(supportFragmentManager, "getSupportFragmentManager(...)");
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c.b.h(spotLightDetailActivity, spotLightDetailActivity, 1013, standbyPassMaster, supportFragmentManager, bVar, null, 32, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G G5(SpotLightDetailActivity spotLightDetailActivity, EntryRequestMasterV2 entryRequestMasterV2) {
        boolean z = false;
        if (entryRequestMasterV2 != null && entryRequestMasterV2.an()) {
            z = true;
        }
        FragmentManager supportFragmentManager = spotLightDetailActivity.getSupportFragmentManager();
        C1346t.e(supportFragmentManager, "getSupportFragmentManager(...)");
        jp.tokyodisneyresort.portalapp.ui.entryrequest.d.b.d(spotLightDetailActivity, spotLightDetailActivity, 10001, entryRequestMasterV2, !z, supportFragmentManager, null, 32, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G H5(SpotLightDetailActivity spotLightDetailActivity, androidx.activity.B addCallback) {
        C1346t.f(addCallback, "$this$addCallback");
        x7.z0 z0Var = spotLightDetailActivity.binding;
        x7.z0 z0Var2 = null;
        if (z0Var == null) {
            C1346t.w("binding");
            z0Var = null;
        }
        if (z0Var.z.canGoBack()) {
            x7.z0 z0Var3 = spotLightDetailActivity.binding;
            if (z0Var3 == null) {
                C1346t.w("binding");
            } else {
                z0Var2 = z0Var3;
            }
            z0Var2.z.goBack();
        } else {
            spotLightDetailActivity.finish();
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G I5(final SpotLightDetailActivity spotLightDetailActivity, Boolean bool) {
        if (bool == null) {
            return p079za.G.a;
        }
        p066w8.q.g(spotLightDetailActivity.s5(), new Ka.a[]{spotLightDetailActivity.r5().D()}, null, null, 6, null);
        if (bool.booleanValue()) {
            spotLightDetailActivity.d6();
        } else {
            final L8.Y yB = L8.Y.INSTANCE.b(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.Y3
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return SpotLightDetailActivity.J5(this.a, (L8.Y.a) obj);
                }
            });
            yB.o(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.Z3
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return SpotLightDetailActivity.K5(this.a, yB, (String) obj);
                }
            });
            yB.N(spotLightDetailActivity.getSupportFragmentManager(), "OlcBlurDialogFragment");
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G J5(SpotLightDetailActivity spotLightDetailActivity, L8.Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(spotLightDetailActivity.getString(R.string.label_mobile_order_has_not_visited_ticket_dialog_message));
        build.d(false);
        build.c(true);
        String string = spotLightDetailActivity.getString(R.string.label_mobile_order_ticket_scan);
        C1346t.e(string, "getString(...)");
        build.a(string, L8.Y.b.PRIMARY);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G K5(SpotLightDetailActivity spotLightDetailActivity, L8.Y y, String it) {
        C1346t.f(it, "it");
        O7.N parkType = ((LocationState) spotLightDetailActivity.Y2().getStore().b()).getParkType();
        if (parkType == null) {
            parkType = O7.N.b;
        }
        TicketQRScanActivity.Companion companion = TicketQRScanActivity.INSTANCE;
        Context contextRequireContext = y.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        spotLightDetailActivity.startActivityForResult(companion.a(contextRequireContext, p058ta.f.MOBILE_ORDER, parkType, ta.n.e.b), 10003);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean M5(B8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean N5(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G O5(final SpotLightDetailActivity spotLightDetailActivity, final B8.a aVar) {
        p066w8.q.g(spotLightDetailActivity.s5(), new Ka.a[]{spotLightDetailActivity.r5().B()}, null, null, 6, null);
        spotLightDetailActivity.o();
        Ka.a aVar2 = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.a4
            @Override // Ka.a
            public final Object invoke() {
                return SpotLightDetailActivity.P5(this.a, aVar);
            }
        };
        Throwable error = aVar.getError();
        Ka.a aVar3 = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.b4
            @Override // Ka.a
            public final Object invoke() {
                return SpotLightDetailActivity.Q5();
            }
        };
        jp.tokyodisneyresort.portalapp.utils.L l = jp.tokyodisneyresort.portalapp.utils.L.DIALOG;
        String string = spotLightDetailActivity.getString(R.string.label_dialog_title_error);
        C1346t.e(string, "getString(...)");
        jp.tokyodisneyresort.portalapp.utils.K.s(spotLightDetailActivity, error, aVar3, aVar2, l, string, false, 64, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G P5(SpotLightDetailActivity spotLightDetailActivity, B8.a aVar) {
        p066w8.q<User> qVarS5 = spotLightDetailActivity.s5();
        Ka.a[] aVarArrA = aVar.a();
        p066w8.q.g(qVarS5, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, null, 6, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G Q5() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final SpotlightSerializable U5(SpotLightDetailActivity spotLightDetailActivity) {
        Serializable serializableExtra = spotLightDetailActivity.getIntent().getSerializableExtra("key_spotlight");
        C1346t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.main.my.SpotLightDetailActivity.SpotlightSerializable");
        return (SpotlightSerializable) serializableExtra;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void V5() {
        String string;
        Z7.g loginSession = ((User) g3().getUserStore().b()).getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        boolean isInPark = ((LocationState) Y2().getStore().b()).getIsInPark();
        M8.d dVar = this.serviceType;
        int[] iArr = c.b;
        int i = iArr[dVar.ordinal()];
        if (i == 2) {
            string = getString(R.string.label_error_premier_access_within_park);
            C1346t.c(string);
        } else if (i == 3) {
            string = getString(R.string.label_fantasy_springs_spotlight_standby_pass_error);
            C1346t.c(string);
        } else if (i != 4) {
            string = getString(R.string.label_fantasy_springs_spotlight_standby_pass_error);
            C1346t.c(string);
        } else {
            string = getString(R.string.label_error_mobile_order_within_park);
            C1346t.c(string);
        }
        if (!zF || !isInPark) {
            if (zF) {
                L8.Y.INSTANCE.d(string).N(getSupportFragmentManager(), "OlcBlurDialogFragment");
                return;
            } else {
                X8.a.a.b(new ShowBeforeLoginDialogEvent(10004));
                return;
            }
        }
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarJ5 = j5(this.facilityCategory);
        int i2 = iArr[this.serviceType.ordinal()];
        if (i2 == 2) {
            if (bVarJ5 != null) {
                p066w8.d.c(k5(), new ActionCreate[]{o5().e(bVarJ5)}, null, null, 6, null);
                return;
            } else {
                M8.b.INSTANCE.a(this.serviceType).N(getSupportFragmentManager(), "OlcBlurDialogFragment");
                return;
            }
        }
        if (i2 != 3) {
            if (i2 != 4) {
                return;
            }
            p066w8.q.g(s5(), new Ka.a[]{p070x8.o4.z(r5(), null, 1, null)}, p066w8.u.FULL_SCREEN, null, 4, null);
        } else if (bVarJ5 != null) {
            p066w8.d.c(k5(), new ActionCreate[]{o5().f(bVarJ5)}, null, null, 6, null);
        } else {
            M8.b.INSTANCE.a(this.serviceType).N(getSupportFragmentManager(), "OlcBlurDialogFragment");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W5(O7.A0 spotlightButtonAction, boolean isLoggedIn, boolean isInPark) {
        switch (spotlightButtonAction == null ? -1 : c.a[spotlightButtonAction.ordinal()]) {
            case -1:
                return;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY /* 0 */:
            default:
                throw new NoWhenBranchMatchedException();
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                Y5(isLoggedIn, isInPark);
                return;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                f6(isLoggedIn);
                return;
            case 3:
                X5(isLoggedIn, isInPark);
                return;
            case 4:
                a6();
                return;
            case 5:
                g6(isLoggedIn, isInPark);
                return;
            case 6:
                b6(isLoggedIn, isInPark);
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void X5(boolean isLoggedIn, boolean isInPark) {
        if (isLoggedIn && isInPark) {
            M8.b.INSTANCE.a(M8.d.PREMIER_ACCESS).N(getSupportFragmentManager(), "OlcBlurDialogFragment");
            return;
        }
        if (!isLoggedIn || isInPark) {
            if (isLoggedIn) {
                return;
            }
            X8.a.a.b(new ShowBeforeLoginDialogEvent(10000));
        } else {
            L8.Y.Companion companion = L8.Y.INSTANCE;
            String string = getString(R.string.label_error_premier_access_within_park);
            C1346t.e(string, "getString(...)");
            companion.d(string).N(getSupportFragmentManager(), "OlcBlurDialogFragment");
        }
    }

    private final void Y5(boolean isLoggedIn, boolean isInPark) {
        if (isLoggedIn && isInPark) {
            p066w8.d.c(k5(), new ActionCreate[]{o5().d()}, null, null, 6, null);
        } else if (!isLoggedIn || isInPark) {
            X8.a.a.b(new ShowBeforeLoginDialogEvent(10000));
        } else {
            L8.Y.INSTANCE.b(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.N3
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return SpotLightDetailActivity.Z5(this.a, (L8.Y.a) obj);
                }
            }).N(getSupportFragmentManager(), "OlcBlurDialogFragment");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G Z5(SpotLightDetailActivity spotLightDetailActivity, L8.Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(spotLightDetailActivity.getString(R.string.label_error_entry_request_within_park));
        build.c(true);
        return p079za.G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a6() {
        Intent intentPutExtra = new Intent().putExtra("key_spotlight", q5());
        C1346t.e(intentPutExtra, "putExtra(...)");
        setResult(-1, intentPutExtra);
        finish();
    }

    private final void b6(boolean isLoggedIn, boolean isInPark) {
        i5(this, isLoggedIn, isInPark, 10002, R.string.label_error_mobile_order_within_park, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.O3
            @Override // Ka.a
            public final Object invoke() {
                return SpotLightDetailActivity.c6(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G c6(SpotLightDetailActivity spotLightDetailActivity) {
        p066w8.q.g(spotLightDetailActivity.s5(), new Ka.a[]{p070x8.o4.z(spotLightDetailActivity.r5(), null, 1, null)}, p066w8.u.FULL_SCREEN, null, 4, null);
        return p079za.G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void d6() {
        Serializable serializable = O7.y0.G;
        if (Ua.s.i0(U7.y0.a(serializable))) {
            L8.Y.INSTANCE.b(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.Q3
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return SpotLightDetailActivity.e6(this.a, (L8.Y.a) obj);
                }
            }).N(getSupportFragmentManager(), "OlcBlurDialogFragment");
            return;
        }
        getIntent().putExtra("key_web_view_mobile_oder", serializable);
        setResult(-1, getIntent());
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G e6(SpotLightDetailActivity spotLightDetailActivity, L8.Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(spotLightDetailActivity.getString(R.string.label_web_view_url_not_found_error));
        build.c(true);
        build.d(true);
        return p079za.G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f6(boolean isLoggedIn) {
        if (isLoggedIn) {
            startActivityForResult(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, this, P9.j.MY_PHOTO, false, null, null, 28, null), 10001);
        } else {
            X8.a.a.b(new ShowBeforeLoginDialogEvent(10000));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void g6(boolean isLoggedIn, boolean isInPark) {
        if (isLoggedIn && isInPark) {
            PriorityPassMasterByCategory priorityPassMasterByCategoryM5 = m5();
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            C1346t.e(supportFragmentManager, "getSupportFragmentManager(...)");
            S5(this, 10001, priorityPassMasterByCategoryM5, supportFragmentManager);
            return;
        }
        if (isLoggedIn) {
            L8.Y.INSTANCE.b(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.P3
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return SpotLightDetailActivity.h6(this.a, (L8.Y.a) obj);
                }
            }).N(getSupportFragmentManager(), "OlcBlurDialogFragment");
        } else {
            X8.a.a.b(new ShowBeforeLoginDialogEvent(10000));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G h6(SpotLightDetailActivity spotLightDetailActivity, L8.Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(spotLightDetailActivity.getString(R.string.label_error_priority_pass_within_park));
        build.c(true);
        return p079za.G.a;
    }

    private final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b j5(O7.l facilityCategory) {
        int i = facilityCategory == null ? -1 : c.c[facilityCategory.ordinal()];
        if (i == 1) {
            return jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.g;
        }
        if (i == 2) {
            return jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.i;
        }
        if (i == 3) {
            return jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.j;
        }
        if (i != 4) {
            return null;
        }
        return jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.k;
    }

    private final RelativeLayout l5() {
        return (RelativeLayout) this.errorContent.getValue();
    }

    private final PriorityPassMasterByCategory m5() {
        io.realm.M m = this.realm;
        io.realm.M m2 = null;
        if (m == null) {
            C1346t.w("realm");
            m = null;
        }
        PriorityPassMasterByCategory priorityPassMasterByCategory = (PriorityPassMasterByCategory) m.x1(PriorityPassMasterByCategory.class).x();
        if (priorityPassMasterByCategory == null) {
            return null;
        }
        io.realm.M m3 = this.realm;
        if (m3 == null) {
            C1346t.w("realm");
        } else {
            m2 = m3;
        }
        return m2.U0(priorityPassMasterByCategory);
    }

    private final Button n5() {
        return (Button) this.retryButton.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SpotlightSerializable q5() {
        return (SpotlightSerializable) this.spotlight.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t5(Uri it) {
        C1346t.f(it, "it");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G u5(SpotLightDetailActivity spotLightDetailActivity, String url) {
        C1346t.f(url, "url");
        spotLightDetailActivity.X2().n0(url);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G v5(SpotLightDetailActivity spotLightDetailActivity) {
        x7.z0 z0Var = spotLightDetailActivity.binding;
        x7.z0 z0Var2 = null;
        if (z0Var == null) {
            C1346t.w("binding");
            z0Var = null;
        }
        ImageView closeButton = z0Var.w;
        C1346t.e(closeButton, "closeButton");
        closeButton.setVisibility(8);
        x7.z0 z0Var3 = spotLightDetailActivity.binding;
        if (z0Var3 == null) {
            C1346t.w("binding");
        } else {
            z0Var2 = z0Var3;
        }
        TextView startButton = z0Var2.y;
        C1346t.e(startButton, "startButton");
        startButton.setVisibility(8);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    public static final p079za.G w5(SpotLightDetailActivity spotLightDetailActivity) {
        boolean z;
        x7.z0 z0Var = spotLightDetailActivity.binding;
        x7.z0 z0Var2 = null;
        if (z0Var == null) {
            C1346t.w("binding");
            z0Var = null;
        }
        ImageView closeButton = z0Var.w;
        C1346t.e(closeButton, "closeButton");
        closeButton.setVisibility(0);
        x7.z0 z0Var3 = spotLightDetailActivity.binding;
        if (z0Var3 == null) {
            C1346t.w("binding");
        } else {
            z0Var2 = z0Var3;
        }
        TextView startButton = z0Var2.y;
        C1346t.e(startButton, "startButton");
        String label = spotLightDetailActivity.q5().getLabel();
        if (label != null) {
            z = (Ua.s.i0(label) ^ true) && spotLightDetailActivity.q5().getSpotlightButtonAction() != null;
        }
        startButton.setVisibility(z ? 0 : 8);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G x5(SpotLightDetailActivity spotLightDetailActivity) {
        spotLightDetailActivity.shouldShowErrorContent = false;
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G y5(SpotLightDetailActivity spotLightDetailActivity) {
        spotLightDetailActivity.shouldShowErrorContent = true;
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0045  */
    public static final p079za.G z5(SpotLightDetailActivity spotLightDetailActivity, WebView webView, String str) {
        boolean z;
        String label;
        x7.z0 z0Var = spotLightDetailActivity.binding;
        x7.z0 z0Var2 = null;
        if (z0Var == null) {
            C1346t.w("binding");
            z0Var = null;
        }
        TextView startButton = z0Var.y;
        C1346t.e(startButton, "startButton");
        if (!spotLightDetailActivity.shouldShowErrorContent && (label = spotLightDetailActivity.q5().getLabel()) != null) {
            if (!Ua.s.i0(label)) {
                x7.z0 z0Var3 = spotLightDetailActivity.binding;
                if (z0Var3 == null) {
                    C1346t.w("binding");
                } else {
                    z0Var2 = z0Var3;
                }
                z = (z0Var2.z.canGoBack() || spotLightDetailActivity.q5().getSpotlightButtonAction() == null) ? false : true;
            }
        }
        startButton.setVisibility(z ? 0 : 8);
        C1346t.c(webView);
        webView.setVisibility(!spotLightDetailActivity.shouldShowErrorContent ? 0 : 8);
        spotLightDetailActivity.l5().setVisibility(spotLightDetailActivity.shouldShowErrorContent ? 0 : 8);
        return p079za.G.a;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.prioritypass.b
    public void E(Context context, int i, PriorityPassMasterByCategory priorityPassMasterByCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, FragmentManager fragmentManager, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.prioritypass.b.a.j(this, context, i, priorityPassMasterByCategory, bVar, fragmentManager, aVar);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c
    public void I(Context context, int i, StandbyPassCategory standbyPassCategory, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar, Ka.a<p079za.G> aVar2) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c.b.d(this, context, i, standbyPassCategory, fragmentManager, bVar, aVar, aVar2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.d.c
    public void J0(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType) {
        C1346t.f(categoryType, "categoryType");
        startActivityForResult(EntryRequestActivity.Companion.b(EntryRequestActivity.INSTANCE, this, categoryType, null, 4, null), 10001);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // M8.b.InterfaceC0030b
    public void O(M8.d serviceType, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType) {
        C1346t.f(serviceType, "serviceType");
        C1346t.f(categoryType, "categoryType");
        int i = c.b[serviceType.ordinal()];
        if (i == 1) {
            startActivityForResult(EntryRequestActivity.Companion.b(EntryRequestActivity.INSTANCE, this, categoryType, null, 4, null), 10001);
        } else if (i == 2) {
            p066w8.d.c(k5(), new ActionCreate[]{o5().e(categoryType)}, null, null, 6, null);
        } else {
            if (i != 3) {
                return;
            }
            p066w8.d.c(k5(), new ActionCreate[]{o5().f(categoryType)}, null, null, 6, null);
        }
    }

    public void S5(Context context, int i, PriorityPassMasterByCategory priorityPassMasterByCategory, FragmentManager fragmentManager) {
        jp.tokyodisneyresort.portalapp.ui.prioritypass.b.a.g(this, context, i, priorityPassMasterByCategory, fragmentManager);
    }

    public void T5(PremierAccessMasterV3 premierAccessMasterV3, Ka.a<p079za.G> aVar, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        ia.C0.a.c(this, premierAccessMasterV3, aVar, fragmentManager, bVar);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c
    public void U(Context context, int i, StandbyPassMaster standbyPassMaster, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c.b.g(this, context, i, standbyPassMaster, fragmentManager, bVar, aVar);
    }

    @Override // I8.q0
    public View V2() {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding == null) {
            C1346t.w("binding");
            viewDataBinding = null;
        }
        return viewDataBinding.o();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        U7.a.d(this);
    }

    public void i5(Object obj, boolean z, boolean z2, int i, int i2, Ka.a<p079za.G> aVar) {
        InterfaceC1291m.b.a(this, obj, z, z2, i, i2, aVar);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.prioritypass.b
    public void k0(Context context, int i, PriorityPassMasterByCategory priorityPassMasterByCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.prioritypass.b.a.h(this, context, i, priorityPassMasterByCategory, bVar, aVar);
    }

    public final p066w8.d k5() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final p070x8.B3 o5() {
        p070x8.B3 b3 = this.sharedActionCreator;
        if (b3 != null) {
            return b3;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != -1) {
            if (requestCode == 1043 && resultCode == 0) {
                return;
            }
            finish();
            return;
        }
        Z7.g loginSession = ((User) g3().getUserStore().b()).getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        boolean isInPark = ((LocationState) Y2().getStore().b()).getIsInPark();
        if (requestCode == 1040) {
            if (L8.h0.INSTANCE.a(data) == L8.h0.MOBILE_ORDER_ADDED) {
                setResult(-1, data);
                finish();
                return;
            }
            return;
        }
        if (requestCode == 10000) {
            W5(q5().getSpotlightButtonAction(), zF, isInPark);
            return;
        }
        switch (requestCode) {
            case 10002:
                if (resultCode == -1) {
                    if (!((LocationState) Y2().getStore().b()).getIsInPark()) {
                        L8.Y.Companion companion = L8.Y.INSTANCE;
                        String string = getString(R.string.label_error_mobile_order_within_park);
                        C1346t.e(string, "getString(...)");
                        companion.d(string).N(getSupportFragmentManager(), "OlcBlurDialogFragment");
                    } else {
                        p066w8.q.g(s5(), new Ka.a[]{p070x8.o4.z(r5(), null, 1, null)}, p066w8.u.FULL_SCREEN, null, 4, null);
                    }
                }
                break;
            case 10003:
                if ((data != null ? data.getStringExtra("key_scanned_ticket_no") : null) != null) {
                    d6();
                }
                break;
            case 10004:
                V5();
                break;
            default:
                if (data != null) {
                    data.putExtra("key_spotlight", q5());
                }
                setResult(-1, data);
                finish();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        this.binding = androidx.databinding.f.g(this, R.layout.activity_spotlight_detail);
        U7.a.e(this);
        x7.z0 z0Var = this.binding;
        x7.z0 z0Var2 = null;
        if (z0Var == null) {
            C1346t.w("binding");
            z0Var = null;
        }
        final WebView webView = z0Var.z;
        C1346t.c(webView);
        U7.t1.b(webView);
        p068wa.D d2 = new p068wa.D();
        d2.A(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.H3
            @Override // Ka.a
            public final Object invoke() {
                return SpotLightDetailActivity.x5(this.a);
            }
        });
        d2.u(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.g4
            @Override // Ka.a
            public final Object invoke() {
                return SpotLightDetailActivity.y5(this.a);
            }
        });
        d2.v(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.h4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SpotLightDetailActivity.z5(this.a, webView, (String) obj);
            }
        });
        d2.y(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.i4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SpotLightDetailActivity.A5((Uri) obj));
            }
        });
        d2.B(new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.j4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return SpotLightDetailActivity.B5(this.a, (M8.d) obj, (O7.l) obj2);
            }
        });
        d2.z(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.k4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SpotLightDetailActivity.C5((String) obj);
            }
        });
        webView.setWebViewClient(d2);
        Window window = getWindow();
        C1346t.e(window, "getWindow(...)");
        p068wa.y1 y1Var = new p068wa.y1(window);
        y1Var.n(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.I3
            @Override // Ka.a
            public final Object invoke() {
                return SpotLightDetailActivity.v5(this.a);
            }
        });
        y1Var.l(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.J3
            @Override // Ka.a
            public final Object invoke() {
                return SpotLightDetailActivity.w5(this.a);
            }
        });
        y1Var.k(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.K3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SpotLightDetailActivity.t5((Uri) obj));
            }
        });
        y1Var.m(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.L3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SpotLightDetailActivity.u5(this.a, (String) obj);
            }
        });
        webView.setWebChromeClient(y1Var);
        webView.loadUrl(q5().getBodyTextUrl());
        n5().setOnClickListener(new d());
        x7.z0 z0Var3 = this.binding;
        if (z0Var3 == null) {
            C1346t.w("binding");
            z0Var3 = null;
        }
        ImageView closeButton = z0Var3.w;
        C1346t.e(closeButton, "closeButton");
        closeButton.setOnClickListener(new e());
        x7.z0 z0Var4 = this.binding;
        if (z0Var4 == null) {
            C1346t.w("binding");
            z0Var4 = null;
        }
        TextView startButton = z0Var4.y;
        C1346t.e(startButton, "startButton");
        U7.d1.j(startButton, q5().getLabel());
        x7.z0 z0Var5 = this.binding;
        if (z0Var5 == null) {
            C1346t.w("binding");
        } else {
            z0Var2 = z0Var5;
        }
        TextView startButton2 = z0Var2.y;
        C1346t.e(startButton2, "startButton");
        startButton2.setOnClickListener(new f(startButton2, this));
        C1960z0.z(p5().I(), this, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.S3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SpotLightDetailActivity.D5(this.a, (p079za.q) obj);
            }
        });
        C1960z0.z(p5().J(), this, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.d4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SpotLightDetailActivity.F5(this.a, (p079za.q) obj);
            }
        });
        C1960z0.z(p5().H(), this, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.e4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SpotLightDetailActivity.G5(this.a, (EntryRequestMasterV2) obj);
            }
        });
        this.realm = jp.tokyodisneyresort.portalapp.utils.z0.a.c();
        if (q5().getAnalyticsName().length() > 0) {
            X2().w1("Spotlight_" + q5().getAnalyticsName());
            w7.d.a.q(this, q5().getAnalyticsName(), getIntent().getBooleanExtra("key_is_start_from_take_over", false));
        }
        androidx.activity.D.b(getOnBackPressedDispatcher(), (androidx.lifecycle.m) null, false, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.f4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SpotLightDetailActivity.H5(this.a, (androidx.activity.B) obj);
            }
        }, 3, (Object) null);
    }

    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        ic.b bVar = new ic.b();
        this.subscriptions = bVar;
        Tb.c<R> cVarF = g3().getUserStore().m.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.R3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SpotLightDetailActivity.I5(this.a, (Boolean) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.T3
            @Override // Xb.b
            public final void a(Object obj) {
                SpotLightDetailActivity.L5(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        ic.b bVar2 = this.subscriptions;
        if (bVar2 == null) {
            C1346t.w("subscriptions");
            bVar2 = null;
        }
        hc.a<B8.a<User>> aVar = g3().getUserStore().g;
        final Ka.l lVar2 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.U3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SpotLightDetailActivity.M5((B8.a) obj);
            }
        };
        Tb.c<R> cVarF2 = aVar.k(new Xb.d() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.V3
            @Override // Xb.d
            public final Object a(Object obj) {
                return SpotLightDetailActivity.N5(lVar2, obj);
            }
        }).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar3 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.W3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SpotLightDetailActivity.O5(this.a, (B8.a) obj);
            }
        };
        Tb.h hVarV2 = cVarF2.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.X3
            @Override // Xb.b
            public final void a(Object obj) {
                SpotLightDetailActivity.R5(lVar3, obj);
            }
        });
        C1346t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
    }

    protected void onStop() {
        super.onStop();
        ic.b bVar = this.subscriptions;
        if (bVar == null) {
            C1346t.w("subscriptions");
            bVar = null;
        }
        bVar.d();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.d
    public void p(Context context, int i, EntryRequestMasterV2 entryRequestMasterV2, boolean z, FragmentManager fragmentManager, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.entryrequest.d.b.c(this, context, i, entryRequestMasterV2, z, fragmentManager, aVar);
    }

    public final SpotLightDetailScreenStore p5() {
        SpotLightDetailScreenStore spotLightDetailScreenStore = this.sharedStore;
        if (spotLightDetailScreenStore != null) {
            return spotLightDetailScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public final p070x8.o4 r5() {
        p070x8.o4 o4Var = this.userActionCreator;
        if (o4Var != null) {
            return o4Var;
        }
        C1346t.w("userActionCreator");
        return null;
    }

    public final p066w8.q<User> s5() {
        p066w8.q<User> qVar = this.userAsyncDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("userAsyncDispatcher");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.d
    public void w0(Context context, int i, EntryRequestMasterV2 entryRequestMasterV2, boolean z, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.entryrequest.d.b.a(this, context, i, entryRequestMasterV2, z, aVar);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c
    public void z(Context context, int i, StandbyPassCategory standbyPassCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c.b.b(this, context, i, standbyPassCategory, bVar, aVar);
    }
}
