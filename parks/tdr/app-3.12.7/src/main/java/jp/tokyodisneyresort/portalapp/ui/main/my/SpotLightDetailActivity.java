package jp.tokyodisneyresort.portalapp.ui.main.my;

import C8.User;
import L7.EnumC1451l;
import X8.AbstractC2020e;
import X8.ShowBeforeLoginDialogEvent;
import Y7.LoginSession;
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
import androidx.fragment.app.FragmentManager;
import com.densowave.qrdecodelib.BuildConfig;
import com.disney.id.android.Guest;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.io.Serializable;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterByCategory;
import jp.tokyodisneyresort.portalapp.domain.data.Spotlight;
import jp.tokyodisneyresort.portalapp.domain.data.SpotlightButton;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassMasterV2;
import jp.tokyodisneyresort.portalapp.flux.stores.SpotLightDetailScreenStore;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestActivity;
import jp.tokyodisneyresort.portalapp.ui.photo.PhotoActivity;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessActivity;
import jp.tokyodisneyresort.portalapp.ui.qr.TicketQRScanActivity;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC4367d0;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC4386o;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p256t7.AbstractC5119z0;
import p283v8.ActionCreate;
import p296w8.C5490b4;
import p296w8.Q4;
import p311xa.C5707a;

/* JADX INFO: compiled from: SpotLightDetailActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u008a\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t:\u0004\u008b\u0001\u008c\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0012\u001a\u00020\u00112\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u0015J\u000f\u0010\u001a\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u000bJ\u001f\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u0015J\u000f\u0010\u001c\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u000bJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0011H\u0002¢\u0006\u0004\b \u0010\u000bJ\u001b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020\u00112\b\u0010'\u001a\u0004\u0018\u00010&H\u0014¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0011H\u0014¢\u0006\u0004\b*\u0010\u000bJ\u000f\u0010+\u001a\u00020\u0011H\u0014¢\u0006\u0004\b+\u0010\u000bJ)\u00101\u001a\u00020\u00112\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,2\b\u00100\u001a\u0004\u0018\u00010/H\u0014¢\u0006\u0004\b1\u00102J\u0011\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0011H\u0016¢\u0006\u0004\b6\u0010\u000bJ\u001f\u0010:\u001a\u00020\u00112\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020#H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00112\u0006\u00109\u001a\u00020#H\u0016¢\u0006\u0004\b<\u0010=R\"\u0010E\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010M\u001a\u00020F8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010U\u001a\u00020N8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u001b\u0010[\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u001b\u0010`\u001a\u00020\\8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010X\u001a\u0004\b^\u0010_R\u0016\u0010d\u001a\u00020a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010g\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\"\u0010o\u001a\u00020h8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR.\u0010y\u001a\b\u0012\u0004\u0012\u00020q0p8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\br\u0010s\u0012\u0004\bx\u0010\u000b\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\u0016\u0010}\u001a\u00020z8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b{\u0010|R\u001d\u0010\u0081\u0001\u001a\u00020~8BX\u0082\u0084\u0002¢\u0006\r\n\u0004\bf\u0010X\u001a\u0005\b\u007f\u0010\u0080\u0001R\u0018\u00108\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001a\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001a\u0010\u0089\u0001\u001a\u00030\u0086\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001¨\u0006\u008d\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/SpotLightDetailActivity;", "LH8/p0;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/d;", "LL8/b$b;", "Ljp/tokyodisneyresort/portalapp/utils/o;", "Lha/D0;", "Ljp/tokyodisneyresort/portalapp/ui/prioritypass/b;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/c;", "Ljp/tokyodisneyresort/portalapp/utils/d0;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/d$c;", "<init>", "()V", "LL7/A0;", "spotlightButtonAction", "", "isLoggedIn", "isInPark", "Lza/G;", "U5", "(LL7/A0;ZZ)V", "W5", "(ZZ)V", "d6", "(Z)V", "V5", "Z5", "Y5", "e6", "b6", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterByCategory;", "k5", "()Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterByCategory;", "T5", "LL7/l;", "facilityCategory", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "h5", "(LL7/l;)Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "", "requestCode", "resultCode", "Landroid/content/Intent;", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/view/View;", "U2", "()Landroid/view/View;", "finish", "LL8/d;", "serviceType", "categoryType", "g0", "(LL8/d;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "J0", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "Lv8/d;", "E", "Lv8/d;", "i5", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/SpotLightDetailScreenStore;", "F", "Ljp/tokyodisneyresort/portalapp/flux/stores/SpotLightDetailScreenStore;", "n5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/SpotLightDetailScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/SpotLightDetailScreenStore;)V", "sharedStore", "Lw8/b4;", "G", "Lw8/b4;", "m5", "()Lw8/b4;", "setSharedActionCreator", "(Lw8/b4;)V", "sharedActionCreator", "Landroid/widget/Button;", "H", "Lza/k;", "l5", "()Landroid/widget/Button;", "retryButton", "Landroid/widget/RelativeLayout;", "I", "j5", "()Landroid/widget/RelativeLayout;", "errorContent", "Lt7/z0;", "J", "Lt7/z0;", "binding", "V", "Z", "shouldShowErrorContent", "Lw8/Q4;", "W", "Lw8/Q4;", "p5", "()Lw8/Q4;", "setUserActionCreator", "(Lw8/Q4;)V", "userActionCreator", "Lv8/r;", "LC8/P;", "X", "Lv8/r;", "q5", "()Lv8/r;", "setUserAsyncDispatcher", "(Lv8/r;)V", "getUserAsyncDispatcher$annotations", "userAsyncDispatcher", "Lic/b;", "Y", "Lic/b;", "subscriptions", "Ljp/tokyodisneyresort/portalapp/ui/main/my/SpotLightDetailActivity$b;", "o5", "()Ljp/tokyodisneyresort/portalapp/ui/main/my/SpotLightDetailActivity$b;", "spotlight", "i0", "LL8/d;", "j0", "LL7/l;", "Lio/realm/M;", "k0", "Lio/realm/M;", "realm", "l0", "a", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpotLightDetailActivity extends H8.p0 implements jp.tokyodisneyresort.portalapp.ui.entryrequest.d, L8.b.InterfaceC0077b, InterfaceC4386o, p103ha.D0, jp.tokyodisneyresort.portalapp.ui.prioritypass.b, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c, InterfaceC4367d0, jp.tokyodisneyresort.portalapp.ui.entryrequest.d.c {

    /* JADX INFO: renamed from: l0, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public SpotLightDetailScreenStore sharedStore;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public C5490b4 sharedActionCreator;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private AbstractC5119z0 binding;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private boolean shouldShowErrorContent;

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Q4 userActionCreator;

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.r<User> userAsyncDispatcher;

    /* JADX INFO: renamed from: Y, reason: collision with root package name and from kotlin metadata */
    private ic.b subscriptions;

    /* JADX INFO: renamed from: j0, reason: collision with root package name and from kotlin metadata */
    private EnumC1451l facilityCategory;

    /* JADX INFO: renamed from: k0, reason: collision with root package name and from kotlin metadata */
    private io.realm.M realm;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private final p337za.k retryButton = C4382l.d(this, R$id.retry);

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private final p337za.k errorContent = C4382l.d(this, R$id.error_content);

    /* JADX INFO: renamed from: Z, reason: collision with root package name and from kotlin metadata */
    private final p337za.k spotlight = p337za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.M3
        @Override // Ka.a
        public final Object invoke() {
            return SpotLightDetailActivity.S5(this.f44824a);
        }
    });

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    private L8.d serviceType = L8.d.STANDBY_PASS;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.SpotLightDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SpotLightDetailActivity.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u000fR\u0014\u0010\u0019\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u000f¨\u0006\u001a"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/SpotLightDetailActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljp/tokyodisneyresort/portalapp/domain/data/Spotlight;", "spotlight", "", "isStartFormTakeOver", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljp/tokyodisneyresort/portalapp/domain/data/Spotlight;Z)Landroid/content/Intent;", "", "KEY_SPOTLIGHT", "Ljava/lang/String;", "KEY_IS_START_FROM_TAKE_OVER", "", "REQUEST_LOGIN_SPOTLIGHT", "I", "REQUEST_CODE_SPOTLIGHT_DETAIL", "REQUEST_LOGIN_MOBILE_ORDER", "REQUEST_TICKET_SCAN_MOBILE_ORDER", "REQUEST_LOGIN_SPOTLIGHT_IN_WEB_VIEW", "KEY_WEB_VIEW_ACTION", "KEY_WEB_VIEW_MOBILE_ODER", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Intent a(Context context, Spotlight spotlight, boolean isStartFormTakeOver) {
            C4448t.f(context, "context");
            C4448t.f(spotlight, "spotlight");
            Intent intent = new Intent(context, (Class<?>) SpotLightDetailActivity.class);
            String strHn = spotlight.Hn();
            SpotlightButton spotlightButtonIn = spotlight.In();
            L7.A0 a0Fn = spotlightButtonIn != null ? spotlightButtonIn.Fn() : null;
            SpotlightButton spotlightButtonIn2 = spotlight.In();
            String strHn2 = spotlightButtonIn2 != null ? spotlightButtonIn2.Hn() : null;
            String strFn = spotlight.Fn();
            SpotlightButton spotlightButtonIn3 = spotlight.In();
            String strA4 = spotlightButtonIn3 != null ? spotlightButtonIn3.a4() : null;
            SpotlightButton spotlightButtonIn4 = spotlight.In();
            intent.putExtra("key_spotlight", new SpotlightSerializable(strHn, a0Fn, strHn2, strFn, strA4, spotlightButtonIn4 != null ? spotlightButtonIn4.a6() : null));
            intent.putExtra("key_is_start_from_take_over", isStartFormTakeOver);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.SpotLightDetailActivity$b, reason: from toString */
    /* JADX INFO: compiled from: SpotLightDetailActivity.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b\u0017\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b\u001d\u0010!¨\u0006\""}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/SpotLightDetailActivity$b;", "Ljava/io/Serializable;", "", "bodyTextUrl", "LL7/A0;", "spotlightButtonAction", "label", "analyticsName", "facilityCode", "LL7/l;", "facilityCategory", "<init>", "(Ljava/lang/String;LL7/A0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LL7/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "LL7/A0;", "f", "()LL7/A0;", "c", "e", "d", "LL7/l;", "()LL7/l;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SpotlightSerializable implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String bodyTextUrl;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final L7.A0 spotlightButtonAction;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final String label;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String analyticsName;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final String facilityCode;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
        private final EnumC1451l facilityCategory;

        public SpotlightSerializable(String bodyTextUrl, L7.A0 a10, String str, String analyticsName, String str2, EnumC1451l enumC1451l) {
            C4448t.f(bodyTextUrl, "bodyTextUrl");
            C4448t.f(analyticsName, "analyticsName");
            this.bodyTextUrl = bodyTextUrl;
            this.spotlightButtonAction = a10;
            this.label = str;
            this.analyticsName = analyticsName;
            this.facilityCode = str2;
            this.facilityCategory = enumC1451l;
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
        public final EnumC1451l getFacilityCategory() {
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
            return C4448t.a(this.bodyTextUrl, spotlightSerializable.bodyTextUrl) && this.spotlightButtonAction == spotlightSerializable.spotlightButtonAction && C4448t.a(this.label, spotlightSerializable.label) && C4448t.a(this.analyticsName, spotlightSerializable.analyticsName) && C4448t.a(this.facilityCode, spotlightSerializable.facilityCode) && this.facilityCategory == spotlightSerializable.facilityCategory;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final L7.A0 getSpotlightButtonAction() {
            return this.spotlightButtonAction;
        }

        public int hashCode() {
            int iHashCode = this.bodyTextUrl.hashCode() * 31;
            L7.A0 a10 = this.spotlightButtonAction;
            int iHashCode2 = (iHashCode + (a10 == null ? 0 : a10.hashCode())) * 31;
            String str = this.label;
            int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.analyticsName.hashCode()) * 31;
            String str2 = this.facilityCode;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            EnumC1451l enumC1451l = this.facilityCategory;
            return iHashCode4 + (enumC1451l != null ? enumC1451l.hashCode() : 0);
        }

        public String toString() {
            return "SpotlightSerializable(bodyTextUrl=" + this.bodyTextUrl + ", spotlightButtonAction=" + this.spotlightButtonAction + ", label=" + this.label + ", analyticsName=" + this.analyticsName + ", facilityCode=" + this.facilityCode + ", facilityCategory=" + this.facilityCategory + ")";
        }
    }

    /* JADX INFO: compiled from: SpotLightDetailActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44931a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f44932b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f44933c;

        static {
            int[] iArr = new int[L7.A0.values().length];
            try {
                iArr[L7.A0.ENTRY_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[L7.A0.PHOTO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[L7.A0.DISNEY_PREMIER_ACCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[L7.A0.FACILITY_DETAILS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[L7.A0.PRIORITY_PASS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[L7.A0.MOBILE_ORDER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f44931a = iArr;
            int[] iArr2 = new int[L8.d.values().length];
            try {
                iArr2[L8.d.ENTRY_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[L8.d.PREMIER_ACCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[L8.d.STANDBY_PASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[L8.d.MOBILE_ORDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            f44932b = iArr2;
            int[] iArr3 = new int[EnumC1451l.values().length];
            try {
                iArr3[EnumC1451l.ATTRACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[EnumC1451l.SHOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[EnumC1451l.RESTAURANT.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[EnumC1451l.ENTERTAINMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            f44933c = iArr3;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AbstractC5119z0 abstractC5119z0 = SpotLightDetailActivity.this.binding;
            if (abstractC5119z0 == null) {
                C4448t.w("binding");
                abstractC5119z0 = null;
            }
            abstractC5119z0.f54412z.reload();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SpotLightDetailActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f44936a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SpotLightDetailActivity f44937b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, p337za.G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f44938a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f44939b;

            public a(View view, f fVar) {
                this.f44938a = view;
                this.f44939b = fVar;
            }

            public final void a(Long l10) {
                this.f44938a.setOnClickListener(this.f44939b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p337za.G invoke(Long l10) {
                a(l10);
                return p337za.G.f62060a;
            }
        }

        public f(View view, SpotLightDetailActivity spotLightDetailActivity) {
            this.f44936a = view;
            this.f44937b = spotLightDetailActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f44936a.setOnClickListener(null);
            Tb.c.y(p311xa.s1.o(this.f44936a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f44936a, this)));
            SpotLightDetailActivity spotLightDetailActivity = this.f44937b;
            L7.A0 spotlightButtonAction = spotLightDetailActivity.o5().getSpotlightButtonAction();
            LoginSession loginSession = this.f44937b.f3().getUserStore().b().getLoginSession();
            spotLightDetailActivity.U5(spotlightButtonAction, loginSession != null ? loginSession.f() : false, this.f44937b.X2().getStore().b().getIsInPark());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G A5(String facilityCode) {
        C4448t.f(facilityCode, "facilityCode");
        W8.a.f12775a.b(new AbstractC2020e.ShowInAppFacilityDetailDeepLink(facilityCode));
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G B5(final SpotLightDetailActivity spotLightDetailActivity, p337za.q qVar) {
        C4448t.f(qVar, "<destruct>");
        PremierAccessMasterV3 premierAccessMasterV3 = (PremierAccessMasterV3) qVar.a();
        final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) qVar.b();
        p283v8.d.c(spotLightDetailActivity.i5(), new ActionCreate[]{spotLightDetailActivity.m5().b()}, null, null, 6, null);
        if (premierAccessMasterV3 == null || bVar == null) {
            return p337za.G.f62060a;
        }
        spotLightDetailActivity.R5(premierAccessMasterV3, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.c4
            @Override // Ka.a
            public final Object invoke() {
                return SpotLightDetailActivity.C5(this.f45014a, bVar);
            }
        }, spotLightDetailActivity.getSupportFragmentManager(), bVar);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G C5(SpotLightDetailActivity spotLightDetailActivity, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        spotLightDetailActivity.startActivityForResult(PremierAccessActivity.Companion.b(PremierAccessActivity.INSTANCE, spotLightDetailActivity, bVar, null, 4, null), 1022);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G D5(SpotLightDetailActivity spotLightDetailActivity, p337za.q qVar) {
        C4448t.f(qVar, "<destruct>");
        StandbyPassMasterV2 standbyPassMasterV2 = (StandbyPassMasterV2) qVar.a();
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) qVar.b();
        p283v8.d.c(spotLightDetailActivity.i5(), new ActionCreate[]{spotLightDetailActivity.m5().c()}, null, null, 6, null);
        if (standbyPassMasterV2 == null || bVar == null) {
            return p337za.G.f62060a;
        }
        FragmentManager supportFragmentManager = spotLightDetailActivity.getSupportFragmentManager();
        C4448t.e(supportFragmentManager, "getSupportFragmentManager(...)");
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c.b.h(spotLightDetailActivity, spotLightDetailActivity, 1013, standbyPassMasterV2, supportFragmentManager, bVar, null, 32, null);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G E5(SpotLightDetailActivity spotLightDetailActivity, EntryRequestMasterV2 entryRequestMasterV2) {
        boolean z10 = false;
        if (entryRequestMasterV2 != null && entryRequestMasterV2.Gn()) {
            z10 = true;
        }
        FragmentManager supportFragmentManager = spotLightDetailActivity.getSupportFragmentManager();
        C4448t.e(supportFragmentManager, "getSupportFragmentManager(...)");
        jp.tokyodisneyresort.portalapp.ui.entryrequest.d.b.d(spotLightDetailActivity, spotLightDetailActivity, 10001, entryRequestMasterV2, !z10, supportFragmentManager, null, 32, null);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G F5(SpotLightDetailActivity spotLightDetailActivity, androidx.view.B addCallback) {
        C4448t.f(addCallback, "$this$addCallback");
        AbstractC5119z0 abstractC5119z0 = spotLightDetailActivity.binding;
        AbstractC5119z0 abstractC5119z1 = null;
        if (abstractC5119z0 == null) {
            C4448t.w("binding");
            abstractC5119z0 = null;
        }
        if (abstractC5119z0.f54412z.canGoBack()) {
            AbstractC5119z0 abstractC5119z2 = spotLightDetailActivity.binding;
            if (abstractC5119z2 == null) {
                C4448t.w("binding");
            } else {
                abstractC5119z1 = abstractC5119z2;
            }
            abstractC5119z1.f54412z.goBack();
        } else {
            spotLightDetailActivity.finish();
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G G5(final SpotLightDetailActivity spotLightDetailActivity, Boolean bool) {
        if (bool == null) {
            return p337za.G.f62060a;
        }
        p283v8.r.g(spotLightDetailActivity.q5(), new Ka.a[]{spotLightDetailActivity.p5().E()}, null, null, 6, null);
        if (bool.booleanValue()) {
            spotLightDetailActivity.b6();
        } else {
            final K8.Z zB = K8.Z.INSTANCE.b(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.Y3
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return SpotLightDetailActivity.H5(this.f44977a, (K8.Z.a) obj);
                }
            });
            zB.p(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.Z3
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return SpotLightDetailActivity.I5(this.f44982a, zB, (String) obj);
                }
            });
            zB.L(spotLightDetailActivity.getSupportFragmentManager(), "OlcBlurDialogFragment");
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G H5(SpotLightDetailActivity spotLightDetailActivity, K8.Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(spotLightDetailActivity.getString(R$string.label_mobile_order_has_not_visited_ticket_dialog_message));
        build.d(false);
        build.c(true);
        String string = spotLightDetailActivity.getString(R$string.label_mobile_order_ticket_scan);
        C4448t.e(string, "getString(...)");
        build.a(string, K8.Z.b.PRIMARY);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G I5(SpotLightDetailActivity spotLightDetailActivity, K8.Z z10, String it) {
        C4448t.f(it, "it");
        L7.N parkType = spotLightDetailActivity.X2().getStore().b().getParkType();
        if (parkType == null) {
            parkType = L7.N.TDL;
        }
        TicketQRScanActivity.Companion aVar = TicketQRScanActivity.INSTANCE;
        Context contextRequireContext = z10.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        spotLightDetailActivity.startActivityForResult(aVar.a(contextRequireContext, p246sa.f.MOBILE_ORDER, parkType, sa.n.e.f51692b), 10003);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean K5(A8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean L5(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G M5(final SpotLightDetailActivity spotLightDetailActivity, final A8.a aVar) {
        p283v8.r.g(spotLightDetailActivity.q5(), new Ka.a[]{spotLightDetailActivity.p5().C()}, null, null, 6, null);
        spotLightDetailActivity.q();
        Ka.a aVar2 = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.a4
            @Override // Ka.a
            public final Object invoke() {
                return SpotLightDetailActivity.N5(this.f44991a, aVar);
            }
        };
        Throwable error = aVar.getError();
        Ka.a aVar3 = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.b4
            @Override // Ka.a
            public final Object invoke() {
                return SpotLightDetailActivity.O5();
            }
        };
        jp.tokyodisneyresort.portalapp.utils.N n10 = jp.tokyodisneyresort.portalapp.utils.N.DIALOG;
        String string = spotLightDetailActivity.getString(R$string.label_dialog_title_error);
        C4448t.e(string, "getString(...)");
        jp.tokyodisneyresort.portalapp.utils.M.s(spotLightDetailActivity, error, aVar3, aVar2, n10, string, false, 64, null);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G N5(SpotLightDetailActivity spotLightDetailActivity, A8.a aVar) {
        p283v8.r<User> rVarQ5 = spotLightDetailActivity.q5();
        Ka.a[] aVarArrA = aVar.a();
        p283v8.r.g(rVarQ5, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, null, 6, null);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G O5() {
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpotlightSerializable S5(SpotLightDetailActivity spotLightDetailActivity) {
        Serializable serializableExtra = spotLightDetailActivity.getIntent().getSerializableExtra("key_spotlight");
        C4448t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.main.my.SpotLightDetailActivity.SpotlightSerializable");
        return (SpotlightSerializable) serializableExtra;
    }

    private final void T5() {
        String string;
        LoginSession loginSession = f3().getUserStore().b().getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        boolean isInPark = X2().getStore().b().getIsInPark();
        L8.d dVar = this.serviceType;
        int[] iArr = c.f44932b;
        int i10 = iArr[dVar.ordinal()];
        if (i10 == 2) {
            string = getString(R$string.label_error_premier_access_within_park);
            C4448t.c(string);
        } else if (i10 == 3) {
            string = getString(R$string.label_fantasy_springs_spotlight_standby_pass_error);
            C4448t.c(string);
        } else if (i10 != 4) {
            string = getString(R$string.label_fantasy_springs_spotlight_standby_pass_error);
            C4448t.c(string);
        } else {
            string = getString(R$string.label_error_mobile_order_within_park);
            C4448t.c(string);
        }
        if (!zF || !isInPark) {
            if (zF) {
                K8.Z.INSTANCE.d(string).L(getSupportFragmentManager(), "OlcBlurDialogFragment");
                return;
            } else {
                W8.a.f12775a.b(new ShowBeforeLoginDialogEvent(10004));
                return;
            }
        }
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarH5 = h5(this.facilityCategory);
        int i11 = iArr[this.serviceType.ordinal()];
        if (i11 == 2) {
            if (bVarH5 != null) {
                p283v8.d.c(i5(), new ActionCreate[]{m5().e(bVarH5)}, null, null, 6, null);
                return;
            } else {
                L8.b.INSTANCE.a(this.serviceType).L(getSupportFragmentManager(), "OlcBlurDialogFragment");
                return;
            }
        }
        if (i11 != 3) {
            if (i11 != 4) {
                return;
            }
            p283v8.r.g(q5(), new Ka.a[]{Q4.A(p5(), null, 1, null)}, p283v8.v.FULL_SCREEN, null, 4, null);
        } else if (bVarH5 != null) {
            p283v8.d.c(i5(), new ActionCreate[]{m5().f(bVarH5)}, null, null, 6, null);
        } else {
            L8.b.INSTANCE.a(this.serviceType).L(getSupportFragmentManager(), "OlcBlurDialogFragment");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U5(L7.A0 spotlightButtonAction, boolean isLoggedIn, boolean isInPark) {
        switch (spotlightButtonAction == null ? -1 : c.f44931a[spotlightButtonAction.ordinal()]) {
            case BuildConfig.VERSION_CODE /* -1 */:
                return;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                W5(isLoggedIn, isInPark);
                return;
            case 2:
                d6(isLoggedIn);
                return;
            case 3:
                V5(isLoggedIn, isInPark);
                return;
            case 4:
                Y5();
                return;
            case 5:
                e6(isLoggedIn, isInPark);
                return;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                Z5(isLoggedIn, isInPark);
                return;
        }
    }

    private final void V5(boolean isLoggedIn, boolean isInPark) {
        if (isLoggedIn && isInPark) {
            L8.b.INSTANCE.a(L8.d.PREMIER_ACCESS).L(getSupportFragmentManager(), "OlcBlurDialogFragment");
            return;
        }
        if (!isLoggedIn || isInPark) {
            if (isLoggedIn) {
                return;
            }
            W8.a.f12775a.b(new ShowBeforeLoginDialogEvent(Integer.valueOf(ModuleDescriptor.MODULE_VERSION)));
        } else {
            K8.Z.Companion companion = K8.Z.INSTANCE;
            String string = getString(R$string.label_error_premier_access_within_park);
            C4448t.e(string, "getString(...)");
            companion.d(string).L(getSupportFragmentManager(), "OlcBlurDialogFragment");
        }
    }

    private final void W5(boolean isLoggedIn, boolean isInPark) {
        if (isLoggedIn && isInPark) {
            p283v8.d.c(i5(), new ActionCreate[]{m5().d()}, null, null, 6, null);
        } else if (!isLoggedIn || isInPark) {
            W8.a.f12775a.b(new ShowBeforeLoginDialogEvent(Integer.valueOf(ModuleDescriptor.MODULE_VERSION)));
        } else {
            K8.Z.INSTANCE.b(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.N3
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return SpotLightDetailActivity.X5(this.f44866a, (K8.Z.a) obj);
                }
            }).L(getSupportFragmentManager(), "OlcBlurDialogFragment");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G X5(SpotLightDetailActivity spotLightDetailActivity, K8.Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(spotLightDetailActivity.getString(R$string.label_error_entry_request_within_park));
        build.c(true);
        return p337za.G.f62060a;
    }

    private final void Y5() {
        Intent intentPutExtra = new Intent().putExtra("key_spotlight", o5());
        C4448t.e(intentPutExtra, "putExtra(...)");
        setResult(-1, intentPutExtra);
        finish();
    }

    private final void Z5(boolean isLoggedIn, boolean isInPark) {
        g5(this, isLoggedIn, isInPark, 10002, R$string.label_error_mobile_order_within_park, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.O3
            @Override // Ka.a
            public final Object invoke() {
                return SpotLightDetailActivity.a6(this.f44871a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G a6(SpotLightDetailActivity spotLightDetailActivity) {
        p283v8.r.g(spotLightDetailActivity.q5(), new Ka.a[]{Q4.A(spotLightDetailActivity.p5(), null, 1, null)}, p283v8.v.FULL_SCREEN, null, 4, null);
        return p337za.G.f62060a;
    }

    private final void b6() {
        L7.y0 y0Var = L7.y0.APP_MOBILE_ORDER_STORE;
        if (Ua.s.i0(p311xa.Z0.a(y0Var))) {
            K8.Z.INSTANCE.b(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.Q3
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return SpotLightDetailActivity.c6(this.f44884a, (K8.Z.a) obj);
                }
            }).L(getSupportFragmentManager(), "OlcBlurDialogFragment");
            return;
        }
        getIntent().putExtra("key_web_view_mobile_oder", y0Var);
        setResult(-1, getIntent());
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G c6(SpotLightDetailActivity spotLightDetailActivity, K8.Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(spotLightDetailActivity.getString(R$string.label_web_view_url_not_found_error));
        build.c(true);
        build.d(true);
        return p337za.G.f62060a;
    }

    private final void d6(boolean isLoggedIn) {
        if (isLoggedIn) {
            startActivityForResult(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, this, O9.j.MY_PHOTO, false, null, sa.n.c.f51690b, 12, null), 10001);
        } else {
            W8.a.f12775a.b(new ShowBeforeLoginDialogEvent(Integer.valueOf(ModuleDescriptor.MODULE_VERSION)));
        }
    }

    private final void e6(boolean isLoggedIn, boolean isInPark) {
        if (isLoggedIn && isInPark) {
            PriorityPassMasterByCategory priorityPassMasterByCategoryK5 = k5();
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            C4448t.e(supportFragmentManager, "getSupportFragmentManager(...)");
            Q5(this, 10001, priorityPassMasterByCategoryK5, supportFragmentManager);
            return;
        }
        if (isLoggedIn) {
            K8.Z.INSTANCE.b(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.P3
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return SpotLightDetailActivity.f6(this.f44881a, (K8.Z.a) obj);
                }
            }).L(getSupportFragmentManager(), "OlcBlurDialogFragment");
        } else {
            W8.a.f12775a.b(new ShowBeforeLoginDialogEvent(Integer.valueOf(ModuleDescriptor.MODULE_VERSION)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G f6(SpotLightDetailActivity spotLightDetailActivity, K8.Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(spotLightDetailActivity.getString(R$string.label_error_priority_pass_within_park));
        build.c(true);
        return p337za.G.f62060a;
    }

    private final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b h5(EnumC1451l facilityCategory) {
        int i10 = facilityCategory == null ? -1 : c.f44933c[facilityCategory.ordinal()];
        if (i10 == 1) {
            return jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44173g;
        }
        if (i10 == 2) {
            return jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44175i;
        }
        if (i10 == 3) {
            return jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44176j;
        }
        if (i10 != 4) {
            return null;
        }
        return jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44177k;
    }

    private final RelativeLayout j5() {
        return (RelativeLayout) this.errorContent.getValue();
    }

    private final PriorityPassMasterByCategory k5() {
        io.realm.M m10 = this.realm;
        io.realm.M m11 = null;
        if (m10 == null) {
            C4448t.w("realm");
            m10 = null;
        }
        PriorityPassMasterByCategory priorityPassMasterByCategory = (PriorityPassMasterByCategory) m10.x1(PriorityPassMasterByCategory.class).x();
        if (priorityPassMasterByCategory == null) {
            return null;
        }
        io.realm.M m12 = this.realm;
        if (m12 == null) {
            C4448t.w("realm");
        } else {
            m11 = m12;
        }
        return (PriorityPassMasterByCategory) m11.N0(priorityPassMasterByCategory);
    }

    private final Button l5() {
        return (Button) this.retryButton.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SpotlightSerializable o5() {
        return (SpotlightSerializable) this.spotlight.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r5(Uri it) {
        C4448t.f(it, "it");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G s5(SpotLightDetailActivity spotLightDetailActivity, String url) {
        C4448t.f(url, "url");
        spotLightDetailActivity.W2().n0(url);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G t5(SpotLightDetailActivity spotLightDetailActivity) {
        AbstractC5119z0 abstractC5119z0 = spotLightDetailActivity.binding;
        AbstractC5119z0 abstractC5119z1 = null;
        if (abstractC5119z0 == null) {
            C4448t.w("binding");
            abstractC5119z0 = null;
        }
        ImageView closeButton = abstractC5119z0.f54409w;
        C4448t.e(closeButton, "closeButton");
        closeButton.setVisibility(8);
        AbstractC5119z0 abstractC5119z2 = spotLightDetailActivity.binding;
        if (abstractC5119z2 == null) {
            C4448t.w("binding");
        } else {
            abstractC5119z1 = abstractC5119z2;
        }
        TextView startButton = abstractC5119z1.f54411y;
        C4448t.e(startButton, "startButton");
        startButton.setVisibility(8);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    public static final p337za.G u5(SpotLightDetailActivity spotLightDetailActivity) {
        boolean z10;
        AbstractC5119z0 abstractC5119z0 = spotLightDetailActivity.binding;
        AbstractC5119z0 abstractC5119z1 = null;
        if (abstractC5119z0 == null) {
            C4448t.w("binding");
            abstractC5119z0 = null;
        }
        ImageView closeButton = abstractC5119z0.f54409w;
        C4448t.e(closeButton, "closeButton");
        closeButton.setVisibility(0);
        AbstractC5119z0 abstractC5119z2 = spotLightDetailActivity.binding;
        if (abstractC5119z2 == null) {
            C4448t.w("binding");
        } else {
            abstractC5119z1 = abstractC5119z2;
        }
        TextView startButton = abstractC5119z1.f54411y;
        C4448t.e(startButton, "startButton");
        String label = spotLightDetailActivity.o5().getLabel();
        if (label != null) {
            z10 = (Ua.s.i0(label) ^ true) && spotLightDetailActivity.o5().getSpotlightButtonAction() != null;
        }
        startButton.setVisibility(z10 ? 0 : 8);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G v5(SpotLightDetailActivity spotLightDetailActivity) {
        spotLightDetailActivity.shouldShowErrorContent = false;
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G w5(SpotLightDetailActivity spotLightDetailActivity) {
        spotLightDetailActivity.shouldShowErrorContent = true;
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0045  */
    public static final p337za.G x5(SpotLightDetailActivity spotLightDetailActivity, WebView webView, String str) {
        boolean z10;
        String label;
        AbstractC5119z0 abstractC5119z0 = spotLightDetailActivity.binding;
        AbstractC5119z0 abstractC5119z1 = null;
        if (abstractC5119z0 == null) {
            C4448t.w("binding");
            abstractC5119z0 = null;
        }
        TextView startButton = abstractC5119z0.f54411y;
        C4448t.e(startButton, "startButton");
        if (!spotLightDetailActivity.shouldShowErrorContent && (label = spotLightDetailActivity.o5().getLabel()) != null) {
            if (!Ua.s.i0(label)) {
                AbstractC5119z0 abstractC5119z2 = spotLightDetailActivity.binding;
                if (abstractC5119z2 == null) {
                    C4448t.w("binding");
                } else {
                    abstractC5119z1 = abstractC5119z2;
                }
                z10 = (abstractC5119z1.f54412z.canGoBack() || spotLightDetailActivity.o5().getSpotlightButtonAction() == null) ? false : true;
            }
        }
        startButton.setVisibility(z10 ? 0 : 8);
        C4448t.c(webView);
        webView.setVisibility(!spotLightDetailActivity.shouldShowErrorContent ? 0 : 8);
        spotLightDetailActivity.j5().setVisibility(spotLightDetailActivity.shouldShowErrorContent ? 0 : 8);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean y5(Uri it) {
        C4448t.f(it, "it");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G z5(SpotLightDetailActivity spotLightDetailActivity, L8.d webViewServiceType, EnumC1451l enumC1451l) {
        C4448t.f(webViewServiceType, "webViewServiceType");
        spotLightDetailActivity.serviceType = webViewServiceType;
        spotLightDetailActivity.facilityCategory = enumC1451l;
        spotLightDetailActivity.T5();
        return p337za.G.f62060a;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.prioritypass.b
    public void B(Context context, int i10, PriorityPassMasterByCategory priorityPassMasterByCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, M7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.prioritypass.b.a.h(this, context, i10, priorityPassMasterByCategory, bVar, aVar);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.d.c
    public void J0(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType) {
        C4448t.f(categoryType, "categoryType");
        startActivityForResult(EntryRequestActivity.Companion.b(EntryRequestActivity.INSTANCE, this, categoryType, null, 4, null), 10001);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.d
    public void O0(Context context, int i10, EntryRequestMasterV2 entryRequestMasterV2, boolean z10, M7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.entryrequest.d.b.a(this, context, i10, entryRequestMasterV2, z10, aVar);
    }

    public void Q5(Context context, int i10, PriorityPassMasterByCategory priorityPassMasterByCategory, FragmentManager fragmentManager) {
        jp.tokyodisneyresort.portalapp.ui.prioritypass.b.a.g(this, context, i10, priorityPassMasterByCategory, fragmentManager);
    }

    public void R5(PremierAccessMasterV3 premierAccessMasterV3, Ka.a<p337za.G> aVar, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        ha.D0.a.c(this, premierAccessMasterV3, aVar, fragmentManager, bVar);
    }

    @Override // H8.p0
    public View U2() {
        AbstractC5119z0 abstractC5119z0 = this.binding;
        if (abstractC5119z0 == null) {
            C4448t.w("binding");
            abstractC5119z0 = null;
        }
        return abstractC5119z0.o();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c
    public void X(Context context, int i10, StandbyPassCategory standbyPassCategory, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, M7.a aVar, Ka.a<p337za.G> aVar2) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c.b.d(this, context, i10, standbyPassCategory, fragmentManager, bVar, aVar, aVar2);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c
    public void a0(Context context, int i10, StandbyPassCategory standbyPassCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, M7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c.b.b(this, context, i10, standbyPassCategory, bVar, aVar);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        C5707a.d(this);
    }

    @Override // L8.b.InterfaceC0077b
    public void g0(L8.d serviceType, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType) {
        C4448t.f(serviceType, "serviceType");
        C4448t.f(categoryType, "categoryType");
        int i10 = c.f44932b[serviceType.ordinal()];
        if (i10 == 1) {
            startActivityForResult(EntryRequestActivity.Companion.b(EntryRequestActivity.INSTANCE, this, categoryType, null, 4, null), 10001);
        } else if (i10 == 2) {
            p283v8.d.c(i5(), new ActionCreate[]{m5().e(categoryType)}, null, null, 6, null);
        } else {
            if (i10 != 3) {
                return;
            }
            p283v8.d.c(i5(), new ActionCreate[]{m5().f(categoryType)}, null, null, 6, null);
        }
    }

    public void g5(Object obj, boolean z10, boolean z11, int i10, int i11, Ka.a<p337za.G> aVar) {
        InterfaceC4386o.b.a(this, obj, z10, z11, i10, i11, aVar);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c
    public void h(Context context, int i10, StandbyPassMasterV2 standbyPassMasterV2, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, M7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c.b.g(this, context, i10, standbyPassMasterV2, fragmentManager, bVar, aVar);
    }

    public final p283v8.d i5() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.prioritypass.b
    public void j0(Context context, int i10, PriorityPassMasterByCategory priorityPassMasterByCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, FragmentManager fragmentManager, M7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.prioritypass.b.a.j(this, context, i10, priorityPassMasterByCategory, bVar, fragmentManager, aVar);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.d
    public void k0(Context context, int i10, EntryRequestMasterV2 entryRequestMasterV2, boolean z10, FragmentManager fragmentManager, M7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.entryrequest.d.b.c(this, context, i10, entryRequestMasterV2, z10, fragmentManager, aVar);
    }

    public final C5490b4 m5() {
        C5490b4 c5490b4 = this.sharedActionCreator;
        if (c5490b4 != null) {
            return c5490b4;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final SpotLightDetailScreenStore n5() {
        SpotLightDetailScreenStore spotLightDetailScreenStore = this.sharedStore;
        if (spotLightDetailScreenStore != null) {
            return spotLightDetailScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != -1) {
            if (requestCode == 1043 && resultCode == 0) {
                return;
            }
            finish();
            return;
        }
        LoginSession loginSession = f3().getUserStore().b().getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        boolean isInPark = X2().getStore().b().getIsInPark();
        if (requestCode == 1040) {
            if (K8.i0.INSTANCE.a(data) == K8.i0.MOBILE_ORDER_ADDED) {
                setResult(-1, data);
                finish();
                return;
            }
            return;
        }
        if (requestCode == 10000) {
            U5(o5().getSpotlightButtonAction(), zF, isInPark);
            return;
        }
        switch (requestCode) {
            case 10002:
                if (resultCode == -1) {
                    if (!X2().getStore().b().getIsInPark()) {
                        K8.Z.Companion companion = K8.Z.INSTANCE;
                        String string = getString(R$string.label_error_mobile_order_within_park);
                        C4448t.e(string, "getString(...)");
                        companion.d(string).L(getSupportFragmentManager(), "OlcBlurDialogFragment");
                    } else {
                        p283v8.r.g(q5(), new Ka.a[]{Q4.A(p5(), null, 1, null)}, p283v8.v.FULL_SCREEN, null, 4, null);
                    }
                }
                break;
            case 10003:
                if ((data != null ? data.getStringExtra("key_scanned_ticket_no") : null) != null) {
                    b6();
                }
                break;
            case 10004:
                T5();
                break;
            default:
                if (data != null) {
                    data.putExtra("key_spotlight", o5());
                }
                setResult(-1, data);
                finish();
                break;
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        this.binding = (AbstractC5119z0) androidx.databinding.f.g(this, R$layout.activity_spotlight_detail);
        C5707a.e(this);
        AbstractC5119z0 abstractC5119z0 = this.binding;
        if (abstractC5119z0 == null) {
            C4448t.w("binding");
            abstractC5119z0 = null;
        }
        final WebView webView = abstractC5119z0.f54412z;
        C4448t.c(webView);
        p311xa.v1.b(webView);
        p285va.D d10 = new p285va.D();
        d10.A(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.H3
            @Override // Ka.a
            public final Object invoke() {
                return SpotLightDetailActivity.v5(this.f44805a);
            }
        });
        d10.u(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.g4
            @Override // Ka.a
            public final Object invoke() {
                return SpotLightDetailActivity.w5(this.f45040a);
            }
        });
        d10.v(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.h4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SpotLightDetailActivity.x5(this.f45046a, webView, (String) obj);
            }
        });
        d10.y(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.i4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SpotLightDetailActivity.y5((Uri) obj));
            }
        });
        d10.B(new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.j4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return SpotLightDetailActivity.z5(this.f45117a, (L8.d) obj, (EnumC1451l) obj2);
            }
        });
        d10.z(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.k4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SpotLightDetailActivity.A5((String) obj);
            }
        });
        webView.setWebViewClient(d10);
        Window window = getWindow();
        C4448t.e(window, "getWindow(...)");
        p285va.y1 y1Var = new p285va.y1(window);
        y1Var.n(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.I3
            @Override // Ka.a
            public final Object invoke() {
                return SpotLightDetailActivity.t5(this.f44807a);
            }
        });
        y1Var.l(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.J3
            @Override // Ka.a
            public final Object invoke() {
                return SpotLightDetailActivity.u5(this.f44812a);
            }
        });
        y1Var.k(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.K3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SpotLightDetailActivity.r5((Uri) obj));
            }
        });
        y1Var.m(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.L3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SpotLightDetailActivity.s5(this.f44819a, (String) obj);
            }
        });
        webView.setWebChromeClient(y1Var);
        webView.loadUrl(o5().getBodyTextUrl());
        l5().setOnClickListener(new d());
        AbstractC5119z0 abstractC5119z1 = this.binding;
        if (abstractC5119z1 == null) {
            C4448t.w("binding");
            abstractC5119z1 = null;
        }
        ImageView closeButton = abstractC5119z1.f54409w;
        C4448t.e(closeButton, "closeButton");
        closeButton.setOnClickListener(new e());
        AbstractC5119z0 abstractC5119z2 = this.binding;
        if (abstractC5119z2 == null) {
            C4448t.w("binding");
            abstractC5119z2 = null;
        }
        TextView startButton = abstractC5119z2.f54411y;
        C4448t.e(startButton, "startButton");
        p311xa.f1.j(startButton, o5().getLabel());
        AbstractC5119z0 abstractC5119z3 = this.binding;
        if (abstractC5119z3 == null) {
            C4448t.w("binding");
            abstractC5119z3 = null;
        }
        TextView startButton2 = abstractC5119z3.f54411y;
        C4448t.e(startButton2, "startButton");
        startButton2.setOnClickListener(new f(startButton2, this));
        p311xa.A0.z(n5().I(), this, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.S3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SpotLightDetailActivity.B5(this.f44894a, (p337za.q) obj);
            }
        });
        p311xa.A0.z(n5().J(), this, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.d4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SpotLightDetailActivity.D5(this.f45019a, (p337za.q) obj);
            }
        });
        p311xa.A0.z(n5().H(), this, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.e4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SpotLightDetailActivity.E5(this.f45031a, (EntryRequestMasterV2) obj);
            }
        });
        this.realm = jp.tokyodisneyresort.portalapp.utils.B0.f46809a.c();
        if (o5().getAnalyticsName().length() > 0) {
            p243s7.U.x1(W2(), "Spotlight_" + o5().getAnalyticsName(), null, 2, null);
            C4877d.f51552a.q(this, o5().getAnalyticsName(), getIntent().getBooleanExtra("key_is_start_from_take_over", false));
        }
        androidx.view.D.b(getOnBackPressedDispatcher(), null, false, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.f4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SpotLightDetailActivity.F5(this.f45034a, (androidx.view.B) obj);
            }
        }, 3, null);
    }

    @Override // H8.p0, androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStart() {
        super.onStart();
        ic.b bVar = new ic.b();
        this.subscriptions = bVar;
        Tb.c<R> cVarF = f3().getUserStore().f1227m.f(new jp.tokyodisneyresort.portalapp.utils.E0());
        final Ka.l lVar = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.R3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SpotLightDetailActivity.G5(this.f44889a, (Boolean) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.T3
            @Override // Xb.b
            public final void a(Object obj) {
                SpotLightDetailActivity.J5(lVar, obj);
            }
        });
        C4448t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        ic.b bVar2 = this.subscriptions;
        if (bVar2 == null) {
            C4448t.w("subscriptions");
            bVar2 = null;
        }
        hc.a<A8.a<User>> aVar = f3().getUserStore().f1221g;
        final Ka.l lVar2 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.U3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SpotLightDetailActivity.K5((A8.a) obj);
            }
        };
        Tb.c<R> cVarF2 = aVar.k(new Xb.d() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.V3
            @Override // Xb.d
            public final Object a(Object obj) {
                return SpotLightDetailActivity.L5(lVar2, obj);
            }
        }).f(new jp.tokyodisneyresort.portalapp.utils.E0());
        final Ka.l lVar3 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.W3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return SpotLightDetailActivity.M5(this.f44970a, (A8.a) obj);
            }
        };
        Tb.h hVarV2 = cVarF2.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.X3
            @Override // Xb.b
            public final void a(Object obj) {
                SpotLightDetailActivity.P5(lVar3, obj);
            }
        });
        C4448t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStop() {
        super.onStop();
        ic.b bVar = this.subscriptions;
        if (bVar == null) {
            C4448t.w("subscriptions");
            bVar = null;
        }
        bVar.d();
    }

    public final Q4 p5() {
        Q4 q10 = this.userActionCreator;
        if (q10 != null) {
            return q10;
        }
        C4448t.w("userActionCreator");
        return null;
    }

    public final p283v8.r<User> q5() {
        p283v8.r<User> rVar = this.userAsyncDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("userAsyncDispatcher");
        return null;
    }
}
