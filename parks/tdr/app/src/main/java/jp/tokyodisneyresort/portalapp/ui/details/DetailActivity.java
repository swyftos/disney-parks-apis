package jp.tokyodisneyresort.portalapp.ui.details;

import D8.LocationState;
import D8.User;
import L8.InterfaceC0380v;
import U7.C1944r;
import U7.C1952v;
import U7.R0;
import U7.S0;
import U7.V0;
import Y8.ActivityResultEvent;
import Y8.ShowDialogEvent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.transition.Transition;
import android.transition.TransitionInflater;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import io.realm.RealmQuery;
import java.io.Serializable;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterByCategory;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassMaster;
import jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapActivity;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestActivity;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessActivity;
import jp.tokyodisneyresort.portalapp.ui.qr.TicketQRScanActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC1272b0;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC1291m;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.RequestStatus;
import p070x8.o4;

/* JADX INFO: compiled from: DetailActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u007f2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t:\u0002\u0080\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001eH\u0014¢\u0006\u0004\b%\u0010\u000bJ\u000f\u0010&\u001a\u00020\u001eH\u0014¢\u0006\u0004\b&\u0010\u000bJ\u000f\u0010'\u001a\u00020\u001eH\u0014¢\u0006\u0004\b'\u0010\u000bJ\u000f\u0010(\u001a\u00020\u001eH\u0014¢\u0006\u0004\b(\u0010\u000bJ\u000f\u0010)\u001a\u00020\u001eH\u0014¢\u0006\u0004\b)\u0010\u000bJ\u0011\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u00101\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u001eH\u0016¢\u0006\u0004\b3\u0010\u000bJ)\u00109\u001a\u00020\u001e2\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u0002042\b\u00108\u001a\u0004\u0018\u000107H\u0014¢\u0006\u0004\b9\u0010:J\u001f\u0010@\u001a\u00020?2\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b@\u0010AR\"\u0010I\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR.\u0010S\u001a\b\u0012\u0004\u0012\u00020K0J8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bL\u0010M\u0012\u0004\bR\u0010\u000b\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0016\u0010W\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u001b\u0010]\u001a\u00020X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u001d\u0010`\u001a\u0004\u0018\u00010\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010Z\u001a\u0004\b^\u0010_R\u001b\u0010\r\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010Z\u001a\u0004\bb\u0010cR\u001b\u0010g\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010Z\u001a\u0004\be\u0010fR\u001b\u0010j\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bh\u0010Z\u001a\u0004\bi\u0010fR\u001d\u0010o\u001a\u0004\u0018\u00010k8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u0010Z\u001a\u0004\bm\u0010nR\u001b\u0010r\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bp\u0010Z\u001a\u0004\bq\u0010fR\u001d\u0010w\u001a\u0004\u0018\u00010s8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bt\u0010Z\u001a\u0004\bu\u0010vR\u0016\u0010z\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010~\u001a\u00020{8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b|\u0010}¨\u0006\u0081\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/DetailActivity;", "LI8/q0;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/d;", "Ljp/tokyodisneyresort/portalapp/utils/m;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/c;", "LM8/b$b;", "Ljp/tokyodisneyresort/portalapp/utils/b0;", "LL8/v;", "Lia/C0;", "Ljp/tokyodisneyresort/portalapp/ui/prioritypass/b;", "<init>", "()V", "LT7/h;", "facilityType", "Ljp/tokyodisneyresort/portalapp/ui/details/u;", "p5", "(LT7/h;)Ljp/tokyodisneyresort/portalapp/ui/details/u;", "Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassCategory;", "B5", "()Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassCategory;", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterByCategory;", "A5", "()Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterByCategory;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "v5", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "LO7/y0;", "reservationSiteId", "", "facilityCodeForReservation", "Lza/G;", "o6", "(LO7/y0;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "onStart", "onStop", "onDestroy", "Landroid/view/View;", "V2", "()Landroid/view/View;", "LM8/d;", "serviceType", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "O", "(LM8/d;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "finish", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "LL8/v$a;", "launchType", "", "launchInfo", "", "J", "(LL8/v$a;Ljava/lang/Object;)Z", "Lx8/o4;", "F", "Lx8/o4;", "D5", "()Lx8/o4;", "setUserActionCreator", "(Lx8/o4;)V", "userActionCreator", "Lw8/q;", "LD8/O;", "G", "Lw8/q;", "E5", "()Lw8/q;", "setUserAsyncDispatcher", "(Lw8/q;)V", "getUserAsyncDispatcher$annotations", "userAsyncDispatcher", "Lic/b;", "H", "Lic/b;", "subscriptions", "", "I", "Lza/k;", "x5", "()J", "facilityId", "w5", "()Ljava/lang/String;", "facilityCode", "V", "z5", "()LT7/h;", "W", "H5", "()Z", "isSnapPhoto", "X", "u5", "canOrder", "LO7/N;", "Y", "y5", "()LO7/N;", "facilityParkType", "Z", "F5", "isMobileOrder", "Lta/n;", "i0", "C5", "()Lta/n;", "transitionType", "j0", "Ljp/tokyodisneyresort/portalapp/ui/details/u;", "view", "Lio/realm/M;", "k0", "Lio/realm/M;", "realm", "l0", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class DetailActivity extends I8.q0 implements jp.tokyodisneyresort.portalapp.ui.entryrequest.d, InterfaceC1291m, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c, M8.b.InterfaceC0030b, InterfaceC1272b0, InterfaceC0380v, p024ia.C0, jp.tokyodisneyresort.portalapp.ui.prioritypass.b {

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @o7.a
    public o4 userActionCreator;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @o7.a
    public p066w8.q<User> userAsyncDispatcher;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private ic.b subscriptions;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final p079za.k facilityId = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.x
        @Override // Ka.a
        public final Object invoke() {
            return Long.valueOf(DetailActivity.r5(this.a));
        }
    });

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final p079za.k facilityCode = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.I
        @Override // Ka.a
        public final Object invoke() {
            return DetailActivity.q5(this.a);
        }
    });

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final p079za.k facilityType = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.U
        @Override // Ka.a
        public final Object invoke() {
            return DetailActivity.t5(this.a);
        }
    });

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final p079za.k isSnapPhoto = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.d0
        @Override // Ka.a
        public final Object invoke() {
            return Boolean.valueOf(DetailActivity.I5(this.a));
        }
    });

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final p079za.k canOrder = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.e0
        @Override // Ka.a
        public final Object invoke() {
            return Boolean.valueOf(DetailActivity.n5(this.a));
        }
    });

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final p079za.k facilityParkType = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.f0
        @Override // Ka.a
        public final Object invoke() {
            return DetailActivity.s5(this.a);
        }
    });

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final p079za.k isMobileOrder = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.g0
        @Override // Ka.a
        public final Object invoke() {
            return Boolean.valueOf(DetailActivity.G5(this.a));
        }
    });

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    private final p079za.k transitionType = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.h0
        @Override // Ka.a
        public final Object invoke() {
            return DetailActivity.p6(this.a);
        }
    });

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    private AbstractC1127u view;

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    private io.realm.M realm;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.DetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DetailActivity.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JW\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017R\u0014\u0010\u001d\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017R\u0014\u0010\u001e\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017R\u0014\u0010\u001f\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017R\u0014\u0010 \u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0017R\u0014\u0010!\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u0017R\u0014\u0010\"\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u0017R\u0014\u0010$\u001a\u00020#8\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020#8\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010%R\u0014\u0010'\u001a\u00020#8\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010%R\u0014\u0010(\u001a\u00020#8\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010%R\u0014\u0010)\u001a\u00020#8\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010%R\u0014\u0010*\u001a\u00020#8\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010%R\u0014\u0010+\u001a\u00020#8\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010%R\u0014\u0010,\u001a\u00020#8\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010%R\u0014\u0010-\u001a\u00020#8\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010%R\u0014\u0010.\u001a\u00020#8\u0006X\u0086T¢\u0006\u0006\n\u0004\b.\u0010%R\u0014\u0010/\u001a\u00020#8\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u0010%R\u0014\u00100\u001a\u00020#8\u0006X\u0086T¢\u0006\u0006\n\u0004\b0\u0010%R\u0014\u00101\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b1\u0010\u0017¨\u00062"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/DetailActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "facilityId", "LT7/h;", "facilityType", "", "isSnapPhoto", "LO7/N;", "facilityParkType", "canOrder", "isMobileOrder", "Lta/n;", "transitionType", "Landroid/content/Intent;", "a", "(Landroid/content/Context;JLT7/h;ZLO7/N;ZZLta/n;)Landroid/content/Intent;", "", "KEY_FACILITY_ID", "Ljava/lang/String;", "KEY_FACILITY_CODE", "KEY_FACILITY_TYPE", "KEY_SNAP_PHOTO", "KEY_FACILITY_PARKTYPE", "KEY_MOBILE_ORDER", "KEY_IS_MOBILE_ORDER", "KEY_TRANSITION_TYPE", "KEY_RESULT_SERVICE_OFFERED_MESSAGE", "KEY_RESULT_SERVICE_OFFERED_ENTITLEMENT_ID", "KEY_RESULT_SERVICE_TYPE", "KEY_RESULT_SERVICE_IS_VISIBLE_SNACK_BAR_TITLE", "", "REQUEST_CODE_TVC2_RESERVATION", "I", "REQUEST_CODE_ENTRY_REQUEST", "REQUEST_CODE_FASTPASS", "REQUEST_CODE_LOGIN_ENTRY_REQUEST", "REQUEST_CODE_LOGIN_FAST_PASS", "REQUEST_CODE_LOGIN_PERMIER_ACCESS", "REQUEST_CODE_PERMIER_ACCESS", "REQUEST_CODE_LOGIN_PRIORITY_PASS", "REQUEST_CODE_PRIORITY_PASS", "REQUEST_CODE_RESERVATION", "REQUEST_TICKET_SCAN_MOBILE_ORDER", "REQUEST_LOGIN_MOBILE_ORDER", "KEY_RESULT_REACQUIRE_CACHE", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, long j, T7.h hVar, boolean z, O7.N n, boolean z2, boolean z3, p058ta.n nVar, int i, Object obj) {
            if ((i & 8) != 0) {
                z = false;
            }
            if ((i & 16) != 0) {
                n = null;
            }
            if ((i & 32) != 0) {
                z2 = false;
            }
            if ((i & 64) != 0) {
                z3 = false;
            }
            return companion.a(context, j, hVar, z, n, z2, z3, nVar);
        }

        public final Intent a(Context context, long facilityId, T7.h facilityType, boolean isSnapPhoto, O7.N facilityParkType, boolean canOrder, boolean isMobileOrder, p058ta.n transitionType) {
            C1346t.f(context, "context");
            C1346t.f(facilityType, "facilityType");
            C1346t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) DetailActivity.class);
            intent.putExtra("key_facility_id", facilityId);
            intent.putExtra("key_facility_type", (Serializable) facilityType);
            intent.putExtra("key_snap_photo", isSnapPhoto);
            intent.putExtra("key_facility_parktype", (Serializable) facilityParkType);
            intent.putExtra("key_mobile_order", canOrder);
            intent.putExtra("key_is_mobile_order", isMobileOrder);
            intent.putExtra("key_transition_type", transitionType);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DetailActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[O7.N.values().length];
            try {
                iArr[O7.N.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[O7.N.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
            int[] iArr2 = new int[M8.d.values().length];
            try {
                iArr2[M8.d.ENTRY_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            b = iArr2;
            int[] iArr3 = new int[T7.h.values().length];
            try {
                iArr3[T7.h.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr3[T7.h.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[T7.h.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[T7.h.f.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[T7.h.e.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[T7.h.h.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[T7.h.g.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            c = iArr3;
            int[] iArr4 = new int[InterfaceC0380v.a.values().length];
            try {
                iArr4[InterfaceC0380v.a.DEEP_LINK_RESTAURANT_DETAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr4[InterfaceC0380v.a.DEEP_LINK_ATTRACTION_DETAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            d = iArr4;
        }
    }

    private final PriorityPassMasterByCategory A5() {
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

    private final StandbyPassCategory B5() {
        O7.l lVarC;
        io.realm.M m = this.realm;
        io.realm.M m2 = null;
        if (m == null) {
            C1346t.w("realm");
            m = null;
        }
        RealmQuery realmQueryX1 = m.x1(StandbyPassCategory.class);
        AbstractC1127u abstractC1127u = this.view;
        if (abstractC1127u == null) {
            C1346t.w("view");
            abstractC1127u = null;
        }
        P7.a facility = abstractC1127u.getFacility();
        StandbyPassCategory standbyPassCategory = (StandbyPassCategory) realmQueryX1.t("facilityCategoryValue", (facility == null || (lVarC = C1952v.c(facility)) == null) ? null : lVarC.b()).x();
        if (standbyPassCategory == null) {
            return null;
        }
        io.realm.M m3 = this.realm;
        if (m3 == null) {
            C1346t.w("realm");
        } else {
            m2 = m3;
        }
        return m2.U0(standbyPassCategory);
    }

    private final p058ta.n C5() {
        return (p058ta.n) this.transitionType.getValue();
    }

    private final boolean F5() {
        return ((Boolean) this.isMobileOrder.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean G5(DetailActivity detailActivity) {
        return detailActivity.getIntent().getBooleanExtra("key_is_mobile_order", false);
    }

    private final boolean H5() {
        return ((Boolean) this.isSnapPhoto.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean I5(DetailActivity detailActivity) {
        return detailActivity.getIntent().getBooleanExtra("key_snap_photo", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G J5(DetailActivity detailActivity, String message) {
        C1346t.f(message, "message");
        detailActivity.d3().f(new A9.a.ErrorNotice("データ取得失敗", message, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.T
            @Override // Ka.a
            public final Object invoke() {
                return DetailActivity.K5();
            }
        }, null));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G K5() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G L5(final AbstractC1127u abstractC1127u, final DetailActivity detailActivity, final AbstractC1127u view) {
        C1346t.f(view, "view");
        Z7.g loginSession = ((User) abstractC1127u.getUserStoreWrapper().getUserStore().b()).getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        boolean isInPark = ((LocationState) abstractC1127u.getLocationStoreWrapper().getStore().b()).getIsInPark();
        Context context = abstractC1127u.getContext();
        C1346t.e(context, "getContext(...)");
        detailActivity.o5(context, zF, isInPark, 1004, R.string.label_details_not_use_fast_pass, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.Z
            @Override // Ka.a
            public final Object invoke() {
                return DetailActivity.M5(view, detailActivity, abstractC1127u);
            }
        });
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G M5(AbstractC1127u abstractC1127u, DetailActivity detailActivity, AbstractC1127u abstractC1127u2) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType = abstractC1127u.getCategoryType();
        if (categoryType != null) {
            Context context = abstractC1127u2.getContext();
            C1346t.e(context, "getContext(...)");
            detailActivity.z(context, 1002, detailActivity.B5(), categoryType, abstractC1127u.getFacility());
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G N5(final AbstractC1127u abstractC1127u, final DetailActivity detailActivity, final AbstractC1127u view) {
        C1346t.f(view, "view");
        Z7.g loginSession = ((User) abstractC1127u.getUserStoreWrapper().getUserStore().b()).getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        boolean isInPark = ((LocationState) abstractC1127u.getLocationStoreWrapper().getStore().b()).getIsInPark();
        Context context = abstractC1127u.getContext();
        C1346t.e(context, "getContext(...)");
        detailActivity.o5(context, zF, isInPark, 1003, R.string.label_error_entry_request_within_park, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.b0
            @Override // Ka.a
            public final Object invoke() {
                return DetailActivity.O5(this.a, abstractC1127u, view);
            }
        });
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G O5(DetailActivity detailActivity, AbstractC1127u abstractC1127u, AbstractC1127u abstractC1127u2) {
        Context context = abstractC1127u.getContext();
        C1346t.e(context, "getContext(...)");
        detailActivity.w0(context, 1001, detailActivity.v5(), false, abstractC1127u2.getFacility());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G P5(final AbstractC1127u abstractC1127u, DetailActivity detailActivity, AbstractC1127u abstractC1127u2) {
        C1346t.f(abstractC1127u2, "<unused var>");
        Z7.g loginSession = ((User) abstractC1127u.getUserStoreWrapper().getUserStore().b()).getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        boolean isInPark = ((LocationState) abstractC1127u.getLocationStoreWrapper().getStore().b()).getIsInPark();
        Context context = abstractC1127u.getContext();
        C1346t.e(context, "getContext(...)");
        detailActivity.o5(context, zF, isInPark, 1005, R.string.label_error_premier_access_within_park, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.a0
            @Override // Ka.a
            public final Object invoke() {
                return DetailActivity.Q5(abstractC1127u);
            }
        });
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G Q5(AbstractC1127u abstractC1127u) {
        abstractC1127u.getPremierAccessMaster();
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G R5(final DetailActivity detailActivity, final AbstractC1127u abstractC1127u, PremierAccessMasterV3 premierAccessMaster) {
        C1346t.f(premierAccessMaster, "premierAccessMaster");
        AbstractC1127u abstractC1127u2 = detailActivity.view;
        if (abstractC1127u2 == null) {
            C1346t.w("view");
            abstractC1127u2 = null;
        }
        final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType = abstractC1127u2.getCategoryType();
        if (categoryType != null) {
            detailActivity.n6(premierAccessMaster, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.c0
                @Override // Ka.a
                public final Object invoke() {
                    return DetailActivity.S5(this.a, abstractC1127u, categoryType);
                }
            }, detailActivity.getSupportFragmentManager(), categoryType);
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G S5(DetailActivity detailActivity, AbstractC1127u abstractC1127u, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        PremierAccessActivity.Companion aVar = PremierAccessActivity.INSTANCE;
        Context context = abstractC1127u.getContext();
        C1346t.e(context, "getContext(...)");
        AbstractC1127u abstractC1127u2 = detailActivity.view;
        if (abstractC1127u2 == null) {
            C1346t.w("view");
            abstractC1127u2 = null;
        }
        detailActivity.startActivityForResult(aVar.a(context, bVar, abstractC1127u2.getFacility()), 1006);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G T5(final AbstractC1127u abstractC1127u, final DetailActivity detailActivity, AbstractC1127u abstractC1127u2) {
        C1346t.f(abstractC1127u2, "<unused var>");
        Z7.g loginSession = ((User) abstractC1127u.getUserStoreWrapper().getUserStore().b()).getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        boolean isInPark = ((LocationState) abstractC1127u.getLocationStoreWrapper().getStore().b()).getIsInPark();
        Context context = abstractC1127u.getContext();
        C1346t.e(context, "getContext(...)");
        detailActivity.o5(context, zF, isInPark, 1007, R.string.label_error_priority_pass_within_park, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.V
            @Override // Ka.a
            public final Object invoke() {
                return DetailActivity.U5(this.a, abstractC1127u);
            }
        });
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G U5(DetailActivity detailActivity, AbstractC1127u abstractC1127u) {
        AbstractC1127u abstractC1127u2 = detailActivity.view;
        AbstractC1127u abstractC1127u3 = null;
        if (abstractC1127u2 == null) {
            C1346t.w("view");
            abstractC1127u2 = null;
        }
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType = abstractC1127u2.getCategoryType();
        if (categoryType != null) {
            Context context = abstractC1127u.getContext();
            C1346t.e(context, "getContext(...)");
            PriorityPassMasterByCategory priorityPassMasterByCategoryA5 = detailActivity.A5();
            AbstractC1127u abstractC1127u4 = detailActivity.view;
            if (abstractC1127u4 == null) {
                C1346t.w("view");
            } else {
                abstractC1127u3 = abstractC1127u4;
            }
            detailActivity.k0(context, 1008, priorityPassMasterByCategoryA5, categoryType, abstractC1127u3.getFacility());
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G V5(AbstractC1127u abstractC1127u, final DetailActivity detailActivity, AbstractC1127u abstractC1127u2) {
        C1346t.f(abstractC1127u2, "<unused var>");
        boolean isInPark = ((LocationState) abstractC1127u.getLocationStoreWrapper().getStore().b()).getIsInPark();
        Z7.g loginSession = ((User) abstractC1127u.getUserStoreWrapper().getUserStore().b()).getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        Context context = abstractC1127u.getContext();
        C1346t.e(context, "getContext(...)");
        detailActivity.o5(context, zF, isInPark, 1011, R.string.label_error_mobile_order_within_park, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.Y
            @Override // Ka.a
            public final Object invoke() {
                return DetailActivity.W5(this.a);
            }
        });
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G W5(DetailActivity detailActivity) {
        p066w8.q.g(detailActivity.E5(), new Ka.a[]{detailActivity.D5().y(detailActivity.y5())}, p066w8.u.FULL_SCREEN, null, 4, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G X5(DetailActivity detailActivity) {
        detailActivity.getOnBackPressedDispatcher().l();
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G Y5(DetailActivity detailActivity) {
        detailActivity.startActivity(DetailMapActivity.INSTANCE.a(detailActivity, detailActivity.x5(), detailActivity.z5(), (240 & 8) != 0 ? false : detailActivity.H5(), (240 & 16) != 0 ? null : null, (240 & 32) != 0 ? ta.n.e.b : null, (240 & 64) != 0 ? null : null, (240 & 128) != 0 ? null : null));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G Z5(final DetailActivity detailActivity, Boolean bool) {
        final String string;
        if (bool == null) {
            return p079za.G.a;
        }
        p066w8.q.g(detailActivity.E5(), new Ka.a[]{detailActivity.D5().D()}, null, null, 6, null);
        if (bool.booleanValue()) {
            O7.y0 y0Var = O7.y0.H;
            AbstractC1127u abstractC1127u = detailActivity.view;
            if (abstractC1127u == null) {
                C1346t.w("view");
                abstractC1127u = null;
            }
            P7.a facility = abstractC1127u.getFacility();
            InterfaceC1272b0.a.d(detailActivity, detailActivity, y0Var, null, facility != null ? facility.a4() : null, ta.n.c.b, 4, null);
        } else {
            O7.N nY5 = detailActivity.y5();
            int i = nY5 == null ? -1 : b.a[nY5.ordinal()];
            if (i != 1) {
                string = i != 2 ? detailActivity.getString(R.string.label_mobile_order_has_not_visited_ticket_dialog_message) : detailActivity.getString(R.string.label_mobile_order_has_not_visited_ticket_dialog_message_tds);
            } else {
                string = detailActivity.getString(R.string.label_mobile_order_has_not_visited_ticket_dialog_message_tdl);
            }
            C1346t.c(string);
            final L8.Y yB = L8.Y.INSTANCE.b(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.Q
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return DetailActivity.a6(string, detailActivity, (L8.Y.a) obj);
                }
            });
            yB.o(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.S
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return DetailActivity.b6(this.a, yB, (String) obj);
                }
            });
            X8.a.a.b(new ShowDialogEvent(yB, "OlcBlurDialogFragment"));
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G a6(String str, DetailActivity detailActivity, L8.Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(str);
        build.d(false);
        build.c(true);
        String string = detailActivity.getString(R.string.label_mobile_order_ticket_scan);
        C1346t.e(string, "getString(...)");
        build.a(string, L8.Y.b.PRIMARY);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G b6(DetailActivity detailActivity, L8.Y y, String it) {
        C1346t.f(it, "it");
        TicketQRScanActivity.Companion aVar = TicketQRScanActivity.INSTANCE;
        Context contextRequireContext = y.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        p058ta.f fVar = p058ta.f.MOBILE_ORDER_PARK;
        O7.N nY5 = detailActivity.y5();
        if (nY5 == null) {
            nY5 = O7.N.b;
        }
        detailActivity.startActivityForResult(aVar.a(contextRequireContext, fVar, nY5, ta.n.e.b), 1010);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c6(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G d6(DetailActivity detailActivity, p071x9.i0 i0Var) {
        detailActivity.setResult(-1, null);
        detailActivity.finish();
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e6(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G f6(DetailActivity detailActivity, RequestStatus requestStatus) {
        p066w8.s progress = requestStatus.getProgress();
        p066w8.u displayType = requestStatus.getDisplayType();
        p066w8.u uVar = p066w8.u.FULL_SCREEN;
        if (displayType == uVar && progress == p066w8.s.REQUESTING) {
            detailActivity.x4(detailActivity);
        } else if (displayType == uVar && progress == p066w8.s.SUCCEEDED) {
            detailActivity.o();
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g6(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean h6(B8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean i6(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G j6(final DetailActivity detailActivity, final B8.a aVar) {
        p066w8.q.g(detailActivity.E5(), new Ka.a[]{detailActivity.D5().B()}, null, null, 6, null);
        detailActivity.o();
        Ka.a aVar2 = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.W
            @Override // Ka.a
            public final Object invoke() {
                return DetailActivity.k6(this.a, aVar);
            }
        };
        Throwable error = aVar.getError();
        Ka.a aVar3 = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.X
            @Override // Ka.a
            public final Object invoke() {
                return DetailActivity.l6();
            }
        };
        jp.tokyodisneyresort.portalapp.utils.L l = jp.tokyodisneyresort.portalapp.utils.L.DIALOG;
        String string = detailActivity.getString(R.string.label_dialog_title_error);
        C1346t.e(string, "getString(...)");
        jp.tokyodisneyresort.portalapp.utils.K.s(detailActivity, error, aVar3, aVar2, l, string, false, 64, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G k6(DetailActivity detailActivity, B8.a aVar) {
        p066w8.q<User> qVarE5 = detailActivity.E5();
        Ka.a[] aVarArrA = aVar.a();
        p066w8.q.g(qVarE5, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, null, 6, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G l6() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m6(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean n5(DetailActivity detailActivity) {
        return detailActivity.getIntent().getBooleanExtra("key_mobile_order", false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void o6(O7.y0 reservationSiteId, String facilityCodeForReservation) {
        startActivityForResult(Tvc2WebViewActivity.Companion.b(Tvc2WebViewActivity.INSTANCE, this, reservationSiteId, null, facilityCodeForReservation, 4, null), 1000);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final AbstractC1127u p5(T7.h facilityType) {
        switch (b.c[facilityType.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                return new C1100c(this, H5());
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                return new l0(this, null, 0, 6, null);
            case 3:
                return new o0(this, H5());
            case 4:
                return new z0(this, H5());
            case 5:
                return new v0(this, H5(), u5(), F5());
            case 6:
                return new C0(this, null, 0, 6, null);
            case 7:
                return new w0(this, null, 0, 6, null);
            default:
                throw new IllegalStateException("No FacilityDetail: " + this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p058ta.n p6(DetailActivity detailActivity) {
        Serializable serializableExtra = detailActivity.getIntent().getSerializableExtra("key_transition_type");
        if (serializableExtra instanceof p058ta.n) {
            return (p058ta.n) serializableExtra;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String q5(DetailActivity detailActivity) {
        return detailActivity.getIntent().getStringExtra("key_facility_code");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final long r5(DetailActivity detailActivity) {
        return detailActivity.getIntent().getLongExtra("key_facility_id", -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final O7.N s5(DetailActivity detailActivity) {
        O7.N serializableExtra = detailActivity.getIntent().getSerializableExtra("key_facility_parktype");
        if (serializableExtra instanceof O7.N) {
            return serializableExtra;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final T7.h t5(DetailActivity detailActivity) {
        T7.h serializableExtra = detailActivity.getIntent().getSerializableExtra("key_facility_type");
        C1346t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.facility.FacilityType");
        return serializableExtra;
    }

    private final boolean u5() {
        return ((Boolean) this.canOrder.getValue()).booleanValue();
    }

    private final EntryRequestMasterV2 v5() {
        io.realm.M m = this.realm;
        io.realm.M m2 = null;
        if (m == null) {
            C1346t.w("realm");
            m = null;
        }
        EntryRequestMasterV2 entryRequestMasterV2 = (EntryRequestMasterV2) m.x1(EntryRequestMasterV2.class).x();
        if (entryRequestMasterV2 == null) {
            return null;
        }
        io.realm.M m3 = this.realm;
        if (m3 == null) {
            C1346t.w("realm");
        } else {
            m2 = m3;
        }
        return m2.U0(entryRequestMasterV2);
    }

    private final String w5() {
        return (String) this.facilityCode.getValue();
    }

    private final long x5() {
        return ((Number) this.facilityId.getValue()).longValue();
    }

    private final O7.N y5() {
        return (O7.N) this.facilityParkType.getValue();
    }

    private final T7.h z5() {
        return (T7.h) this.facilityType.getValue();
    }

    public final o4 D5() {
        o4 o4Var = this.userActionCreator;
        if (o4Var != null) {
            return o4Var;
        }
        C1346t.w("userActionCreator");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.prioritypass.b
    public void E(Context context, int i, PriorityPassMasterByCategory priorityPassMasterByCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, FragmentManager fragmentManager, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.prioritypass.b.a.j(this, context, i, priorityPassMasterByCategory, bVar, fragmentManager, aVar);
    }

    public final p066w8.q<User> E5() {
        p066w8.q<User> qVar = this.userAsyncDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("userAsyncDispatcher");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c
    public void I(Context context, int i, StandbyPassCategory standbyPassCategory, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar, Ka.a<p079za.G> aVar2) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c.b.d(this, context, i, standbyPassCategory, fragmentManager, bVar, aVar, aVar2);
    }

    @Override // L8.InterfaceC0380v
    public boolean J(InterfaceC0380v.a launchType, Object launchInfo) {
        C1346t.f(launchType, "launchType");
        C1346t.f(launchInfo, "launchInfo");
        int i = b.d[launchType.ordinal()];
        if (i != 1 && i != 2) {
            return true;
        }
        String str = launchInfo instanceof String ? (String) launchInfo : null;
        if (str == null) {
            return true;
        }
        AbstractC1127u abstractC1127u = this.view;
        if (abstractC1127u == null) {
            C1346t.w("view");
            abstractC1127u = null;
        }
        P7.a facility = abstractC1127u.getFacility();
        return !C1346t.a(facility != null ? facility.a4() : null, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // M8.b.InterfaceC0030b
    public void O(M8.d serviceType, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType) {
        C1346t.f(serviceType, "serviceType");
        C1346t.f(categoryType, "categoryType");
        if (b.b[serviceType.ordinal()] == 1) {
            EntryRequestActivity.Companion aVar = EntryRequestActivity.INSTANCE;
            AbstractC1127u abstractC1127u = this.view;
            if (abstractC1127u == null) {
                C1346t.w("view");
                abstractC1127u = null;
            }
            startActivityForResult(aVar.a(this, categoryType, abstractC1127u.getFacility()), 1001);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c
    public void U(Context context, int i, StandbyPassMaster standbyPassMaster, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c.b.g(this, context, i, standbyPassMaster, fragmentManager, bVar, aVar);
    }

    @Override // I8.q0
    public View V2() {
        AbstractC1127u abstractC1127u = this.view;
        if (abstractC1127u == null) {
            C1346t.w("view");
            abstractC1127u = null;
        }
        return abstractC1127u.getContainer();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        p058ta.n nVarC5 = C5();
        if (nVarC5 != null) {
            nVarC5.a(this);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.prioritypass.b
    public void k0(Context context, int i, PriorityPassMasterByCategory priorityPassMasterByCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.prioritypass.b.a.h(this, context, i, priorityPassMasterByCategory, bVar, aVar);
    }

    public void n6(PremierAccessMasterV3 premierAccessMasterV3, Ka.a<p079za.G> aVar, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        ia.C0.a.c(this, premierAccessMasterV3, aVar, fragmentManager, bVar);
    }

    public void o5(Object obj, boolean z, boolean z2, int i, int i2, Ka.a<p079za.G> aVar) {
        InterfaceC1291m.b.a(this, obj, z, z2, i, i2, aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        ServiceSpot serviceSpot;
        O7.y0 y0VarB;
        Shop shop;
        O7.y0 y0VarS;
        Restaurant restaurant;
        O7.y0 y0VarS2;
        Entertainment entertainment;
        O7.y0 y0VarU;
        super.onActivityResult(requestCode, resultCode, data);
        AbstractC1127u abstractC1127u = null;
        AbstractC1127u abstractC1127u2 = null;
        AbstractC1127u abstractC1127u3 = null;
        AbstractC1127u abstractC1127u4 = null;
        switch (requestCode) {
            case 1000:
                if (resultCode == -1) {
                    if (data != null) {
                        setResult(-1, data);
                    }
                    finish();
                }
                break;
            case 1001:
                if (resultCode == -1) {
                    boolean booleanExtra = data != null ? data.getBooleanExtra("key_result_reacquire_cache", false) : false;
                    Intent intent = new Intent();
                    intent.putExtra("key_result_reacquire_cache", booleanExtra);
                    setResult(-1, intent);
                }
                break;
            case 1002:
            case 1006:
            case 1008:
            default:
                int i = 65535 & requestCode;
                if (i == 1002) {
                    if (resultCode == -1) {
                        if (data == null || data.hasExtra("key_offered_standby_pass_message")) {
                            Intent intent2 = new Intent();
                            intent2.putExtra("key_service_offered_message", data != null ? data.getStringExtra("key_offered_standby_pass_message") : null);
                            intent2.putExtra("key_service_offered_entitlement_id", data != null ? data.getStringExtra("key_offered_entitlement_id") : null);
                            intent2.putExtra("key_service_is_visible_snack_bar_title", data != null ? Boolean.valueOf(data.getBooleanExtra("key_is_visible_standby_pass_snack_bar_title", true)) : null);
                            intent2.putExtra("key_service_type", M8.d.STANDBY_PASS);
                            setResult(-1, intent2);
                            finish();
                        }
                    }
                } else if (i == 1006) {
                    if (resultCode == -1) {
                        Intent intent3 = new Intent();
                        intent3.putExtra("key_service_offered_message", data != null ? data.getStringExtra("key_offered_next_selection_time") : null);
                        intent3.putExtra("key_service_offered_entitlement_id", data != null ? data.getStringExtra("key_offered_entitlement_id") : null);
                        intent3.putExtra("key_service_is_visible_snack_bar_title", data != null ? Boolean.valueOf(data.getBooleanExtra("key_is_visible_premier_access_snack_bar_title", true)) : null);
                        intent3.putExtra("key_service_type", M8.d.PREMIER_ACCESS);
                        setResult(-1, intent3);
                        finish();
                    }
                } else if (i == 1008) {
                    if (resultCode == -1) {
                        if (data == null || data.hasExtra("key_offered_next_selection_time_priority_pass")) {
                            Intent intent4 = new Intent();
                            intent4.putExtra("key_service_offered_message", data != null ? data.getStringExtra("key_offered_next_selection_time_priority_pass") : null);
                            intent4.putExtra("key_service_offered_entitlement_id", data != null ? data.getStringExtra("key_offered_entitlement_id_priority_pass") : null);
                            intent4.putExtra("key_service_type", M8.d.PRIORITY_PASS);
                            setResult(-1, intent4);
                            finish();
                        }
                    }
                } else if (i != 1040) {
                    X8.a.a.b(new ActivityResultEvent(requestCode, resultCode, data));
                } else if (L8.h0.INSTANCE.a(data) == L8.h0.MOBILE_ORDER_ADDED) {
                    setResult(resultCode, data);
                    finish();
                }
                break;
            case 1003:
                if (resultCode == -1) {
                    if (!((LocationState) Y2().getStore().b()).getIsInPark()) {
                        L8.Y.Companion cVar = L8.Y.INSTANCE;
                        String string = getString(R.string.label_error_entry_request_within_park);
                        C1346t.e(string, "getString(...)");
                        cVar.d(string).N(getSupportFragmentManager(), "OlcBlurDialogFragment");
                    } else {
                        EntryRequestMasterV2 entryRequestMasterV2V5 = v5();
                        AbstractC1127u abstractC1127u5 = this.view;
                        if (abstractC1127u5 == null) {
                            C1346t.w("view");
                        } else {
                            abstractC1127u = abstractC1127u5;
                        }
                        P7.a facility = abstractC1127u.getFacility();
                        FragmentManager supportFragmentManager = getSupportFragmentManager();
                        C1346t.e(supportFragmentManager, "getSupportFragmentManager(...)");
                        p(this, 1001, entryRequestMasterV2V5, false, supportFragmentManager, facility);
                    }
                }
                break;
            case 1004:
                if (resultCode == -1) {
                    if (!((LocationState) Y2().getStore().b()).getIsInPark()) {
                        L8.Y.Companion cVar2 = L8.Y.INSTANCE;
                        String string2 = getString(R.string.label_details_not_use_fast_pass);
                        C1346t.e(string2, "getString(...)");
                        cVar2.d(string2).N(getSupportFragmentManager(), "OlcBlurDialogFragment");
                    } else {
                        AbstractC1127u abstractC1127u6 = this.view;
                        if (abstractC1127u6 == null) {
                            C1346t.w("view");
                            abstractC1127u6 = null;
                        }
                        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType = abstractC1127u6.getCategoryType();
                        if (categoryType != null) {
                            StandbyPassCategory standbyPassCategoryB5 = B5();
                            AbstractC1127u abstractC1127u7 = this.view;
                            if (abstractC1127u7 == null) {
                                C1346t.w("view");
                            } else {
                                abstractC1127u4 = abstractC1127u7;
                            }
                            P7.a facility2 = abstractC1127u4.getFacility();
                            FragmentManager supportFragmentManager2 = getSupportFragmentManager();
                            C1346t.e(supportFragmentManager2, "getSupportFragmentManager(...)");
                            jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c.b.e(this, this, 1002, standbyPassCategoryB5, supportFragmentManager2, categoryType, facility2, null, 64, null);
                        }
                    }
                }
                break;
            case 1005:
                if (resultCode == -1) {
                    if (!((LocationState) Y2().getStore().b()).getIsInPark()) {
                        L8.Y.Companion cVar3 = L8.Y.INSTANCE;
                        String string3 = getString(R.string.label_error_premier_access_within_park);
                        C1346t.e(string3, "getString(...)");
                        cVar3.d(string3).N(getSupportFragmentManager(), "OlcBlurDialogFragment");
                    } else {
                        AbstractC1127u abstractC1127u8 = this.view;
                        if (abstractC1127u8 == null) {
                            C1346t.w("view");
                        } else {
                            abstractC1127u3 = abstractC1127u8;
                        }
                        abstractC1127u3.getPremierAccessMaster();
                    }
                }
                break;
            case 1007:
                if (resultCode == -1) {
                    if (!((LocationState) Y2().getStore().b()).getIsInPark()) {
                        L8.Y.Companion cVar4 = L8.Y.INSTANCE;
                        String string4 = getString(R.string.label_error_priority_pass_within_park);
                        C1346t.e(string4, "getString(...)");
                        cVar4.d(string4).N(getSupportFragmentManager(), "OlcBlurDialogFragment");
                    } else {
                        AbstractC1127u abstractC1127u9 = this.view;
                        if (abstractC1127u9 == null) {
                            C1346t.w("view");
                            abstractC1127u9 = null;
                        }
                        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType2 = abstractC1127u9.getCategoryType();
                        if (categoryType2 != null) {
                            PriorityPassMasterByCategory priorityPassMasterByCategoryA5 = A5();
                            FragmentManager supportFragmentManager3 = getSupportFragmentManager();
                            C1346t.e(supportFragmentManager3, "getSupportFragmentManager(...)");
                            AbstractC1127u abstractC1127u10 = this.view;
                            if (abstractC1127u10 == null) {
                                C1346t.w("view");
                            } else {
                                abstractC1127u2 = abstractC1127u10;
                            }
                            E(this, 1008, priorityPassMasterByCategoryA5, categoryType2, supportFragmentManager3, abstractC1127u2.getFacility());
                        }
                    }
                }
                break;
            case 1009:
                if (resultCode == -1) {
                    AbstractC1127u abstractC1127u11 = this.view;
                    if (abstractC1127u11 == null) {
                        C1346t.w("view");
                        abstractC1127u11 = null;
                    }
                    if (abstractC1127u11 instanceof l0) {
                        AbstractC1127u abstractC1127u12 = this.view;
                        if (abstractC1127u12 == null) {
                            C1346t.w("view");
                            abstractC1127u12 = null;
                        }
                        l0 l0Var = abstractC1127u12 instanceof l0 ? (l0) abstractC1127u12 : null;
                        if (l0Var != null && (entertainment = l0Var.getEntertainment()) != null && (y0VarU = C1944r.u(entertainment)) != null) {
                            o6(y0VarU, entertainment.en());
                            break;
                        }
                    } else if (abstractC1127u11 instanceof v0) {
                        AbstractC1127u abstractC1127u13 = this.view;
                        if (abstractC1127u13 == null) {
                            C1346t.w("view");
                            abstractC1127u13 = null;
                        }
                        v0 v0Var = abstractC1127u13 instanceof v0 ? (v0) abstractC1127u13 : null;
                        if (v0Var != null && (restaurant = v0Var.getRestaurant()) != null && (y0VarS2 = R0.s(restaurant)) != null) {
                            o6(y0VarS2, restaurant.dn());
                            break;
                        }
                    } else if (abstractC1127u11 instanceof z0) {
                        AbstractC1127u abstractC1127u14 = this.view;
                        if (abstractC1127u14 == null) {
                            C1346t.w("view");
                            abstractC1127u14 = null;
                        }
                        z0 z0Var = abstractC1127u14 instanceof z0 ? (z0) abstractC1127u14 : null;
                        if (z0Var != null && (shop = z0Var.getShop()) != null && (y0VarS = V0.s(shop)) != null) {
                            o6(y0VarS, shop.dn());
                            break;
                        }
                    } else if (abstractC1127u11 instanceof w0) {
                        AbstractC1127u abstractC1127u15 = this.view;
                        if (abstractC1127u15 == null) {
                            C1346t.w("view");
                            abstractC1127u15 = null;
                        }
                        w0 w0Var = abstractC1127u15 instanceof w0 ? (w0) abstractC1127u15 : null;
                        if (w0Var != null && (serviceSpot = w0Var.getServiceSpot()) != null && (y0VarB = S0.b(serviceSpot)) != null) {
                            o6(y0VarB, serviceSpot.bn());
                            break;
                        }
                    }
                }
                break;
            case 1010:
                if ((data != null ? data.getStringExtra("key_scanned_ticket_no") : null) != null) {
                    O7.y0 y0Var = O7.y0.H;
                    AbstractC1127u abstractC1127u16 = this.view;
                    if (abstractC1127u16 == null) {
                        C1346t.w("view");
                        abstractC1127u16 = null;
                    }
                    P7.a facility3 = abstractC1127u16.getFacility();
                    InterfaceC1272b0.a.d(this, this, y0Var, null, facility3 != null ? facility3.a4() : null, ta.n.c.b, 4, null);
                }
                break;
            case 1011:
                if (resultCode == -1) {
                    if (!((LocationState) Y2().getStore().b()).getIsInPark()) {
                        L8.Y.Companion cVar5 = L8.Y.INSTANCE;
                        String string5 = getString(R.string.label_error_mobile_order_within_park);
                        C1346t.e(string5, "getString(...)");
                        cVar5.d(string5).N(getSupportFragmentManager(), "OlcBlurDialogFragment");
                    } else {
                        p066w8.q.g(E5(), new Ka.a[]{D5().y(y5())}, p066w8.u.FULL_SCREEN, null, 4, null);
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        getWindow().requestFeature(12);
        Transition transitionInflateTransition = TransitionInflater.from(this).inflateTransition(R.transition.shared_element);
        getWindow().setSharedElementEnterTransition(transitionInflateTransition);
        getWindow().setSharedElementExitTransition(transitionInflateTransition);
        super.onCreate(savedInstanceState);
        final AbstractC1127u abstractC1127uP5 = p5(z5());
        abstractC1127uP5.setBackClickListener(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.G
            @Override // Ka.a
            public final Object invoke() {
                return DetailActivity.X5(this.a);
            }
        });
        abstractC1127uP5.setErrorDataCallBack(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.H
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailActivity.J5(this.a, (String) obj);
            }
        });
        abstractC1127uP5.setStandbyPassClickListener(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.J
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailActivity.L5(abstractC1127uP5, this, (AbstractC1127u) obj);
            }
        });
        abstractC1127uP5.setEntryRequestClickListener(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.K
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailActivity.N5(abstractC1127uP5, this, (AbstractC1127u) obj);
            }
        });
        abstractC1127uP5.setPremierAccessClickListener(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.L
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailActivity.P5(abstractC1127uP5, this, (AbstractC1127u) obj);
            }
        });
        abstractC1127uP5.setPremierAccessMasterCompletionListener(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.M
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailActivity.R5(this.a, abstractC1127uP5, (PremierAccessMasterV3) obj);
            }
        });
        abstractC1127uP5.setPriorityPassClickListener(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.N
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailActivity.T5(abstractC1127uP5, this, (AbstractC1127u) obj);
            }
        });
        abstractC1127uP5.setMobileOrderClickListener(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.O
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailActivity.V5(abstractC1127uP5, this, (AbstractC1127u) obj);
            }
        });
        abstractC1127uP5.Q(x5(), w5(), z5());
        p058ta.n nVarC5 = C5();
        AbstractC1127u abstractC1127u = null;
        abstractC1127uP5.setBackButtonIcon(nVarC5 != null ? Integer.valueOf(nVarC5.getNaviIconResId()) : null);
        this.view = abstractC1127uP5;
        setContentView(abstractC1127uP5);
        AbstractC1127u abstractC1127u2 = this.view;
        if (abstractC1127u2 == null) {
            C1346t.w("view");
        } else {
            abstractC1127u = abstractC1127u2;
        }
        abstractC1127u.setOnMapButtonClickListener(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.P
            @Override // Ka.a
            public final Object invoke() {
                return DetailActivity.Y5(this.a);
            }
        });
        this.realm = jp.tokyodisneyresort.portalapp.utils.z0.a.c();
        p058ta.n nVarC6 = C5();
        if (nVarC6 != null) {
            nVarC6.c(this);
        }
    }

    protected void onDestroy() {
        io.realm.M m = this.realm;
        if (m == null) {
            C1346t.w("realm");
            m = null;
        }
        m.close();
        super.onDestroy();
    }

    @Override // I8.q0
    protected void onPause() {
        super.onPause();
        AbstractC1127u abstractC1127u = this.view;
        if (abstractC1127u == null) {
            C1346t.w("view");
            abstractC1127u = null;
        }
        C1100c c1100c = abstractC1127u instanceof C1100c ? (C1100c) abstractC1127u : null;
        if (c1100c != null) {
            c1100c.Y();
        }
    }

    @Override // I8.q0
    protected void onResume() {
        super.onResume();
        AbstractC1127u abstractC1127u = this.view;
        if (abstractC1127u == null) {
            C1346t.w("view");
            abstractC1127u = null;
        }
        C1100c c1100c = abstractC1127u instanceof C1100c ? (C1100c) abstractC1127u : null;
        if (c1100c != null) {
            c1100c.Z();
        }
    }

    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        y4();
        ic.b bVar = new ic.b();
        this.subscriptions = bVar;
        Tb.c<R> cVarF = g3().getUserStore().m.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.i0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailActivity.Z5(this.a, (Boolean) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.details.j0
            @Override // Xb.b
            public final void a(Object obj) {
                DetailActivity.c6(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        ic.b bVar2 = this.subscriptions;
        ic.b bVar3 = null;
        if (bVar2 == null) {
            C1346t.w("subscriptions");
            bVar2 = null;
        }
        Tb.c cVarF2 = X8.a.a.a(p071x9.i0.class).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar2 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailActivity.d6(this.a, (p071x9.i0) obj);
            }
        };
        Tb.h hVarV2 = cVarF2.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.details.z
            @Override // Xb.b
            public final void a(Object obj) {
                DetailActivity.e6(lVar2, obj);
            }
        });
        C1346t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
        ic.b bVar4 = this.subscriptions;
        if (bVar4 == null) {
            C1346t.w("subscriptions");
            bVar4 = null;
        }
        Tb.c<R> cVarF3 = g3().getUserStore().b.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar3 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.A
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailActivity.f6(this.a, (RequestStatus) obj);
            }
        };
        Tb.h hVarV3 = cVarF3.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.details.B
            @Override // Xb.b
            public final void a(Object obj) {
                DetailActivity.g6(lVar3, obj);
            }
        });
        C1346t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVar4, hVarV3);
        ic.b bVar5 = this.subscriptions;
        if (bVar5 == null) {
            C1346t.w("subscriptions");
        } else {
            bVar3 = bVar5;
        }
        hc.a<B8.a<User>> aVar = g3().getUserStore().g;
        final Ka.l lVar4 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.C
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailActivity.h6((B8.a) obj);
            }
        };
        Tb.c<R> cVarF4 = aVar.k(new Xb.d() { // from class: jp.tokyodisneyresort.portalapp.ui.details.D
            @Override // Xb.d
            public final Object a(Object obj) {
                return DetailActivity.i6(lVar4, obj);
            }
        }).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar5 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.E
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailActivity.j6(this.a, (B8.a) obj);
            }
        };
        Tb.h hVarV4 = cVarF4.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.details.F
            @Override // Xb.b
            public final void a(Object obj) {
                DetailActivity.m6(lVar5, obj);
            }
        });
        C1346t.e(hVarV4, "subscribe(...)");
        dc.b.a(bVar3, hVarV4);
    }

    protected void onStop() {
        U7.a.f(this);
        super.onStop();
        A4();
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

    @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.d
    public void w0(Context context, int i, EntryRequestMasterV2 entryRequestMasterV2, boolean z, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.entryrequest.d.b.a(this, context, i, entryRequestMasterV2, z, aVar);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c
    public void z(Context context, int i, StandbyPassCategory standbyPassCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c.b.b(this, context, i, standbyPassCategory, bVar, aVar);
    }
}
