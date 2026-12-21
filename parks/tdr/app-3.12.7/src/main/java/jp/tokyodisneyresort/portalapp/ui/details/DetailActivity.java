package jp.tokyodisneyresort.portalapp.ui.details;

import C8.User;
import K8.InterfaceC0990v;
import L7.EnumC1451l;
import L7.y0;
import X8.ActivityResultEvent;
import X8.ShowDialogEvent;
import Y7.LoginSession;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.transition.Transition;
import android.transition.TransitionInflater;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.disney.id.android.Guest;
import io.realm.RealmQuery;
import java.io.Serializable;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.R$transition;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterByCategory;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassMasterV2;
import jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapActivity;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestActivity;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessActivity;
import jp.tokyodisneyresort.portalapp.ui.qr.TicketQRScanActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.B0;
import jp.tokyodisneyresort.portalapp.utils.E0;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC4367d0;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC4386o;
import p103ha.D0;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.RequestStatus;
import p296w8.Q4;
import p311xa.C5707a;
import p311xa.C5750w;
import p311xa.T0;
import p311xa.U0;
import p311xa.X0;

/* JADX INFO: compiled from: DetailActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u0080\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t:\u0002\u0081\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001eH\u0014¢\u0006\u0004\b%\u0010\u000bJ\u000f\u0010&\u001a\u00020\u001eH\u0014¢\u0006\u0004\b&\u0010\u000bJ\u000f\u0010'\u001a\u00020\u001eH\u0014¢\u0006\u0004\b'\u0010\u000bJ\u000f\u0010(\u001a\u00020\u001eH\u0014¢\u0006\u0004\b(\u0010\u000bJ\u000f\u0010)\u001a\u00020\u001eH\u0014¢\u0006\u0004\b)\u0010\u000bJ\u0011\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u00101\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u001eH\u0016¢\u0006\u0004\b3\u0010\u000bJ)\u00109\u001a\u00020\u001e2\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u0002042\b\u00108\u001a\u0004\u0018\u000107H\u0014¢\u0006\u0004\b9\u0010:J\u001f\u0010@\u001a\u00020?2\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b@\u0010AR\"\u0010I\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR.\u0010S\u001a\b\u0012\u0004\u0012\u00020K0J8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bL\u0010M\u0012\u0004\bR\u0010\u000b\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0016\u0010W\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u001b\u0010]\u001a\u00020X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u001d\u0010a\u001a\u0004\u0018\u00010\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b^\u0010Z\u001a\u0004\b_\u0010`R\u001b\u0010\r\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bb\u0010Z\u001a\u0004\bc\u0010dR\u001b\u0010h\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\be\u0010Z\u001a\u0004\bf\u0010gR\u001b\u0010k\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bi\u0010Z\u001a\u0004\bj\u0010gR\u001d\u0010p\u001a\u0004\u0018\u00010l8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bm\u0010Z\u001a\u0004\bn\u0010oR\u001b\u0010s\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010Z\u001a\u0004\br\u0010gR\u001d\u0010x\u001a\u0004\u0018\u00010t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bu\u0010Z\u001a\u0004\bv\u0010wR\u0016\u0010{\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010\u007f\u001a\u00020|8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b}\u0010~¨\u0006\u0082\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/DetailActivity;", "LH8/p0;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/d;", "Ljp/tokyodisneyresort/portalapp/utils/o;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/c;", "LL8/b$b;", "Ljp/tokyodisneyresort/portalapp/utils/d0;", "LK8/v;", "Lha/D0;", "Ljp/tokyodisneyresort/portalapp/ui/prioritypass/b;", "<init>", "()V", "LQ7/h;", "facilityType", "Ljp/tokyodisneyresort/portalapp/ui/details/t;", "n5", "(LQ7/h;)Ljp/tokyodisneyresort/portalapp/ui/details/t;", "Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassCategory;", "z5", "()Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassCategory;", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterByCategory;", "y5", "()Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterByCategory;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "t5", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "LL7/y0;", "reservationSiteId", "", "facilityCodeForReservation", "Lza/G;", "m6", "(LL7/y0;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "onStart", "onStop", "onDestroy", "Landroid/view/View;", "U2", "()Landroid/view/View;", "LL8/d;", "serviceType", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "g0", "(LL8/d;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "finish", "", "requestCode", "resultCode", "Landroid/content/Intent;", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "LK8/v$a;", "launchType", "", "launchInfo", "", "z0", "(LK8/v$a;Ljava/lang/Object;)Z", "Lw8/Q4;", "E", "Lw8/Q4;", "B5", "()Lw8/Q4;", "setUserActionCreator", "(Lw8/Q4;)V", "userActionCreator", "Lv8/r;", "LC8/P;", "F", "Lv8/r;", "C5", "()Lv8/r;", "setUserAsyncDispatcher", "(Lv8/r;)V", "getUserAsyncDispatcher$annotations", "userAsyncDispatcher", "Lic/b;", "G", "Lic/b;", "subscriptions", "", "H", "Lza/k;", "v5", "()J", "facilityId", "I", "u5", "()Ljava/lang/String;", "facilityCode", "J", "x5", "()LQ7/h;", "V", "F5", "()Z", "isSnapPhoto", "W", "s5", "canOrder", "LL7/N;", "X", "w5", "()LL7/N;", "facilityParkType", "Y", "D5", "isMobileOrder", "Lsa/n;", "Z", "A5", "()Lsa/n;", "transitionType", "i0", "Ljp/tokyodisneyresort/portalapp/ui/details/t;", "view", "Lio/realm/M;", "j0", "Lio/realm/M;", "realm", "k0", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DetailActivity extends H8.p0 implements jp.tokyodisneyresort.portalapp.ui.entryrequest.d, InterfaceC4386o, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c, L8.b.InterfaceC0077b, InterfaceC4367d0, InterfaceC0990v, D0, jp.tokyodisneyresort.portalapp.ui.prioritypass.b {

    /* JADX INFO: renamed from: k0, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Q4 userActionCreator;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.r<User> userAsyncDispatcher;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private ic.b subscriptions;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private final p337za.k facilityId = p337za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.w
        @Override // Ka.a
        public final Object invoke() {
            return Long.valueOf(DetailActivity.p5(this.f43804a));
        }
    });

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private final p337za.k facilityCode = p337za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.H
        @Override // Ka.a
        public final Object invoke() {
            return DetailActivity.o5(this.f43544a);
        }
    });

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final p337za.k facilityType = p337za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.T
        @Override // Ka.a
        public final Object invoke() {
            return DetailActivity.r5(this.f43562a);
        }
    });

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private final p337za.k isSnapPhoto = p337za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.c0
        @Override // Ka.a
        public final Object invoke() {
            return Boolean.valueOf(DetailActivity.G5(this.f43606a));
        }
    });

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private final p337za.k canOrder = p337za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.d0
        @Override // Ka.a
        public final Object invoke() {
            return Boolean.valueOf(DetailActivity.l5(this.f43607a));
        }
    });

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    private final p337za.k facilityParkType = p337za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.e0
        @Override // Ka.a
        public final Object invoke() {
            return DetailActivity.q5(this.f43608a);
        }
    });

    /* JADX INFO: renamed from: Y, reason: collision with root package name and from kotlin metadata */
    private final p337za.k isMobileOrder = p337za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.f0
        @Override // Ka.a
        public final Object invoke() {
            return Boolean.valueOf(DetailActivity.E5(this.f43609a));
        }
    });

    /* JADX INFO: renamed from: Z, reason: collision with root package name and from kotlin metadata */
    private final p337za.k transitionType = p337za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.g0
        @Override // Ka.a
        public final Object invoke() {
            return DetailActivity.n6(this.f43621a);
        }
    });

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    private AbstractC4217t view;

    /* JADX INFO: renamed from: j0, reason: collision with root package name and from kotlin metadata */
    private io.realm.M realm;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.DetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DetailActivity.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JW\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017R\u0014\u0010\u001d\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017R\u0014\u0010\u001e\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017R\u0014\u0010\u001f\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017R\u0014\u0010 \u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0017R\u0014\u0010!\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u0017R\u0014\u0010\"\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u0017R\u0014\u0010$\u001a\u00020#8\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020#8\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010%R\u0014\u0010'\u001a\u00020#8\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010%R\u0014\u0010(\u001a\u00020#8\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010%R\u0014\u0010)\u001a\u00020#8\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010%R\u0014\u0010*\u001a\u00020#8\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010%R\u0014\u0010+\u001a\u00020#8\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010%R\u0014\u0010,\u001a\u00020#8\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010%R\u0014\u0010-\u001a\u00020#8\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010%R\u0014\u0010.\u001a\u00020#8\u0006X\u0086T¢\u0006\u0006\n\u0004\b.\u0010%R\u0014\u0010/\u001a\u00020#8\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u0010%R\u0014\u00100\u001a\u00020#8\u0006X\u0086T¢\u0006\u0006\n\u0004\b0\u0010%R\u0014\u00101\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b1\u0010\u0017¨\u00062"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/DetailActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "facilityId", "LQ7/h;", "facilityType", "", "isSnapPhoto", "LL7/N;", "facilityParkType", "canOrder", "isMobileOrder", "Lsa/n;", "transitionType", "Landroid/content/Intent;", "a", "(Landroid/content/Context;JLQ7/h;ZLL7/N;ZZLsa/n;)Landroid/content/Intent;", "", "KEY_FACILITY_ID", "Ljava/lang/String;", "KEY_FACILITY_CODE", "KEY_FACILITY_TYPE", "KEY_SNAP_PHOTO", "KEY_FACILITY_PARKTYPE", "KEY_MOBILE_ORDER", "KEY_IS_MOBILE_ORDER", "KEY_TRANSITION_TYPE", "KEY_RESULT_SERVICE_OFFERED_MESSAGE", "KEY_RESULT_SERVICE_OFFERED_ENTITLEMENT_ID", "KEY_RESULT_SERVICE_TYPE", "KEY_RESULT_SERVICE_IS_VISIBLE_SNACK_BAR_TITLE", "", "REQUEST_CODE_TVC2_RESERVATION", "I", "REQUEST_CODE_ENTRY_REQUEST", "REQUEST_CODE_FASTPASS", "REQUEST_CODE_LOGIN_ENTRY_REQUEST", "REQUEST_CODE_LOGIN_FAST_PASS", "REQUEST_CODE_LOGIN_PERMIER_ACCESS", "REQUEST_CODE_PERMIER_ACCESS", "REQUEST_CODE_LOGIN_PRIORITY_PASS", "REQUEST_CODE_PRIORITY_PASS", "REQUEST_CODE_RESERVATION", "REQUEST_TICKET_SCAN_MOBILE_ORDER", "REQUEST_LOGIN_MOBILE_ORDER", "KEY_RESULT_REACQUIRE_CACHE", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, long j10, Q7.h hVar, boolean z10, L7.N n10, boolean z11, boolean z12, p246sa.n nVar, int i10, Object obj) {
            if ((i10 & 8) != 0) {
                z10 = false;
            }
            if ((i10 & 16) != 0) {
                n10 = null;
            }
            if ((i10 & 32) != 0) {
                z11 = false;
            }
            if ((i10 & 64) != 0) {
                z12 = false;
            }
            return companion.a(context, j10, hVar, z10, n10, z11, z12, nVar);
        }

        public final Intent a(Context context, long facilityId, Q7.h facilityType, boolean isSnapPhoto, L7.N facilityParkType, boolean canOrder, boolean isMobileOrder, p246sa.n transitionType) {
            C4448t.f(context, "context");
            C4448t.f(facilityType, "facilityType");
            C4448t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) DetailActivity.class);
            intent.putExtra("key_facility_id", facilityId);
            intent.putExtra("key_facility_type", facilityType);
            intent.putExtra("key_snap_photo", isSnapPhoto);
            intent.putExtra("key_facility_parktype", facilityParkType);
            intent.putExtra("key_mobile_order", canOrder);
            intent.putExtra("key_is_mobile_order", isMobileOrder);
            intent.putExtra("key_transition_type", transitionType);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DetailActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f43538b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f43539c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f43540d;

        static {
            int[] iArr = new int[L7.N.values().length];
            try {
                iArr[L7.N.TDL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[L7.N.TDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f43537a = iArr;
            int[] iArr2 = new int[L8.d.values().length];
            try {
                iArr2[L8.d.ENTRY_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            f43538b = iArr2;
            int[] iArr3 = new int[Q7.h.values().length];
            try {
                iArr3[Q7.h.ATTRACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr3[Q7.h.ENTERTAINMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[Q7.h.GREETING.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[Q7.h.SHOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[Q7.h.RESTAURANT.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[Q7.h.SNAP_PHOTO.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[Q7.h.SERVICE_SPOT.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            f43539c = iArr3;
            int[] iArr4 = new int[InterfaceC0990v.a.values().length];
            try {
                iArr4[InterfaceC0990v.a.DEEP_LINK_RESTAURANT_DETAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr4[InterfaceC0990v.a.DEEP_LINK_ATTRACTION_DETAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            f43540d = iArr4;
        }
    }

    private final p246sa.n A5() {
        return (p246sa.n) this.transitionType.getValue();
    }

    private final boolean D5() {
        return ((Boolean) this.isMobileOrder.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean E5(DetailActivity detailActivity) {
        return detailActivity.getIntent().getBooleanExtra("key_is_mobile_order", false);
    }

    private final boolean F5() {
        return ((Boolean) this.isSnapPhoto.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean G5(DetailActivity detailActivity) {
        return detailActivity.getIntent().getBooleanExtra("key_snap_photo", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G H5(DetailActivity detailActivity, String message) {
        C4448t.f(message, "message");
        detailActivity.c3().f(new p336z9.a.ErrorNotice("データ取得失敗", message, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.S
            @Override // Ka.a
            public final Object invoke() {
                return DetailActivity.I5();
            }
        }, null));
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G I5() {
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G J5(final AbstractC4217t abstractC4217t, final DetailActivity detailActivity, final AbstractC4217t view) {
        C4448t.f(view, "view");
        LoginSession loginSession = abstractC4217t.getUserStoreWrapper().getUserStore().b().getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        boolean isInPark = abstractC4217t.getLocationStoreWrapper().getStore().b().getIsInPark();
        Context context = abstractC4217t.getContext();
        C4448t.e(context, "getContext(...)");
        detailActivity.m5(context, zF, isInPark, 1004, R$string.label_details_not_use_fast_pass, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.Y
            @Override // Ka.a
            public final Object invoke() {
                return DetailActivity.K5(view, detailActivity, abstractC4217t);
            }
        });
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G K5(AbstractC4217t abstractC4217t, DetailActivity detailActivity, AbstractC4217t abstractC4217t2) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType = abstractC4217t.getCategoryType();
        if (categoryType != null) {
            Context context = abstractC4217t2.getContext();
            C4448t.e(context, "getContext(...)");
            detailActivity.a0(context, 1002, detailActivity.z5(), categoryType, abstractC4217t.getFacility());
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G L5(final AbstractC4217t abstractC4217t, final DetailActivity detailActivity, final AbstractC4217t view) {
        C4448t.f(view, "view");
        LoginSession loginSession = abstractC4217t.getUserStoreWrapper().getUserStore().b().getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        boolean isInPark = abstractC4217t.getLocationStoreWrapper().getStore().b().getIsInPark();
        Context context = abstractC4217t.getContext();
        C4448t.e(context, "getContext(...)");
        detailActivity.m5(context, zF, isInPark, 1003, R$string.label_error_entry_request_within_park, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.a0
            @Override // Ka.a
            public final Object invoke() {
                return DetailActivity.M5(this.f43573a, abstractC4217t, view);
            }
        });
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G M5(DetailActivity detailActivity, AbstractC4217t abstractC4217t, AbstractC4217t abstractC4217t2) {
        Context context = abstractC4217t.getContext();
        C4448t.e(context, "getContext(...)");
        detailActivity.O0(context, 1001, detailActivity.t5(), false, abstractC4217t2.getFacility());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G N5(final AbstractC4217t abstractC4217t, DetailActivity detailActivity, AbstractC4217t abstractC4217t2) {
        C4448t.f(abstractC4217t2, "<unused var>");
        LoginSession loginSession = abstractC4217t.getUserStoreWrapper().getUserStore().b().getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        boolean isInPark = abstractC4217t.getLocationStoreWrapper().getStore().b().getIsInPark();
        Context context = abstractC4217t.getContext();
        C4448t.e(context, "getContext(...)");
        detailActivity.m5(context, zF, isInPark, 1005, R$string.label_error_premier_access_within_park, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.Z
            @Override // Ka.a
            public final Object invoke() {
                return DetailActivity.O5(abstractC4217t);
            }
        });
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G O5(AbstractC4217t abstractC4217t) {
        abstractC4217t.getPremierAccessMaster();
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G P5(final DetailActivity detailActivity, final AbstractC4217t abstractC4217t, PremierAccessMasterV3 premierAccessMaster) {
        C4448t.f(premierAccessMaster, "premierAccessMaster");
        AbstractC4217t abstractC4217t2 = detailActivity.view;
        if (abstractC4217t2 == null) {
            C4448t.w("view");
            abstractC4217t2 = null;
        }
        final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType = abstractC4217t2.getCategoryType();
        if (categoryType != null) {
            detailActivity.l6(premierAccessMaster, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.b0
                @Override // Ka.a
                public final Object invoke() {
                    return DetailActivity.Q5(this.f43602a, abstractC4217t, categoryType);
                }
            }, detailActivity.getSupportFragmentManager(), categoryType);
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G Q5(DetailActivity detailActivity, AbstractC4217t abstractC4217t, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        PremierAccessActivity.Companion aVar = PremierAccessActivity.INSTANCE;
        Context context = abstractC4217t.getContext();
        C4448t.e(context, "getContext(...)");
        AbstractC4217t abstractC4217t2 = detailActivity.view;
        if (abstractC4217t2 == null) {
            C4448t.w("view");
            abstractC4217t2 = null;
        }
        detailActivity.startActivityForResult(aVar.a(context, bVar, abstractC4217t2.getFacility()), 1006);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G R5(final AbstractC4217t abstractC4217t, final DetailActivity detailActivity, AbstractC4217t abstractC4217t2) {
        C4448t.f(abstractC4217t2, "<unused var>");
        LoginSession loginSession = abstractC4217t.getUserStoreWrapper().getUserStore().b().getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        boolean isInPark = abstractC4217t.getLocationStoreWrapper().getStore().b().getIsInPark();
        Context context = abstractC4217t.getContext();
        C4448t.e(context, "getContext(...)");
        detailActivity.m5(context, zF, isInPark, 1007, R$string.label_error_priority_pass_within_park, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.U
            @Override // Ka.a
            public final Object invoke() {
                return DetailActivity.S5(this.f43563a, abstractC4217t);
            }
        });
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G S5(DetailActivity detailActivity, AbstractC4217t abstractC4217t) {
        AbstractC4217t abstractC4217t2 = detailActivity.view;
        AbstractC4217t abstractC4217t3 = null;
        if (abstractC4217t2 == null) {
            C4448t.w("view");
            abstractC4217t2 = null;
        }
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType = abstractC4217t2.getCategoryType();
        if (categoryType != null) {
            Context context = abstractC4217t.getContext();
            C4448t.e(context, "getContext(...)");
            PriorityPassMasterByCategory priorityPassMasterByCategoryY5 = detailActivity.y5();
            AbstractC4217t abstractC4217t4 = detailActivity.view;
            if (abstractC4217t4 == null) {
                C4448t.w("view");
            } else {
                abstractC4217t3 = abstractC4217t4;
            }
            detailActivity.B(context, 1008, priorityPassMasterByCategoryY5, categoryType, abstractC4217t3.getFacility());
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G T5(AbstractC4217t abstractC4217t, final DetailActivity detailActivity, AbstractC4217t abstractC4217t2) {
        C4448t.f(abstractC4217t2, "<unused var>");
        boolean isInPark = abstractC4217t.getLocationStoreWrapper().getStore().b().getIsInPark();
        LoginSession loginSession = abstractC4217t.getUserStoreWrapper().getUserStore().b().getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        Context context = abstractC4217t.getContext();
        C4448t.e(context, "getContext(...)");
        detailActivity.m5(context, zF, isInPark, 1011, R$string.label_error_mobile_order_within_park, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.X
            @Override // Ka.a
            public final Object invoke() {
                return DetailActivity.U5(this.f43567a);
            }
        });
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G U5(DetailActivity detailActivity) {
        p283v8.r.g(detailActivity.C5(), new Ka.a[]{detailActivity.B5().z(detailActivity.w5())}, p283v8.v.FULL_SCREEN, null, 4, null);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G V5(DetailActivity detailActivity) {
        detailActivity.getOnBackPressedDispatcher().l();
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G W5(DetailActivity detailActivity) {
        detailActivity.startActivity(DetailMapActivity.INSTANCE.a(detailActivity, detailActivity.v5(), detailActivity.x5(), (240 & 8) != 0 ? false : detailActivity.F5(), (240 & 16) != 0 ? null : null, (240 & 32) != 0 ? sa.n.e.f51692b : null, (240 & 64) != 0 ? null : null, (240 & 128) != 0 ? null : null));
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G X5(final DetailActivity detailActivity, Boolean bool) {
        final String string;
        if (bool == null) {
            return p337za.G.f62060a;
        }
        p283v8.r.g(detailActivity.C5(), new Ka.a[]{detailActivity.B5().E()}, null, null, 6, null);
        if (bool.booleanValue()) {
            y0 y0Var = y0.APP_MOBILE_ORDER_TIME;
            AbstractC4217t abstractC4217t = detailActivity.view;
            if (abstractC4217t == null) {
                C4448t.w("view");
                abstractC4217t = null;
            }
            M7.a facility = abstractC4217t.getFacility();
            InterfaceC4367d0.a.d(detailActivity, detailActivity, y0Var, null, facility != null ? facility.a4() : null, sa.n.c.f51690b, 4, null);
        } else {
            L7.N nW5 = detailActivity.w5();
            int i10 = nW5 == null ? -1 : b.f43537a[nW5.ordinal()];
            if (i10 != 1) {
                string = i10 != 2 ? detailActivity.getString(R$string.label_mobile_order_has_not_visited_ticket_dialog_message) : detailActivity.getString(R$string.label_mobile_order_has_not_visited_ticket_dialog_message_tds);
            } else {
                string = detailActivity.getString(R$string.label_mobile_order_has_not_visited_ticket_dialog_message_tdl);
            }
            C4448t.c(string);
            final K8.Z zB = K8.Z.INSTANCE.b(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.P
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return DetailActivity.Y5(string, detailActivity, (K8.Z.a) obj);
                }
            });
            zB.p(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.Q
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return DetailActivity.Z5(this.f43560a, zB, (String) obj);
                }
            });
            W8.a.f12775a.b(new ShowDialogEvent(zB, "OlcBlurDialogFragment"));
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G Y5(String str, DetailActivity detailActivity, K8.Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(str);
        build.d(false);
        build.c(true);
        String string = detailActivity.getString(R$string.label_mobile_order_ticket_scan);
        C4448t.e(string, "getString(...)");
        build.a(string, K8.Z.b.PRIMARY);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G Z5(DetailActivity detailActivity, K8.Z z10, String it) {
        C4448t.f(it, "it");
        TicketQRScanActivity.Companion aVar = TicketQRScanActivity.INSTANCE;
        Context contextRequireContext = z10.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        p246sa.f fVar = p246sa.f.MOBILE_ORDER_PARK;
        L7.N nW5 = detailActivity.w5();
        if (nW5 == null) {
            nW5 = L7.N.TDL;
        }
        detailActivity.startActivityForResult(aVar.a(contextRequireContext, fVar, nW5, sa.n.e.f51692b), 1010);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a6(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G b6(DetailActivity detailActivity, p297w9.i0 i0Var) {
        detailActivity.setResult(-1, null);
        detailActivity.finish();
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c6(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G d6(DetailActivity detailActivity, RequestStatus requestStatus) {
        p283v8.t progress = requestStatus.getProgress();
        p283v8.v displayType = requestStatus.getDisplayType();
        p283v8.v vVar = p283v8.v.FULL_SCREEN;
        if (displayType == vVar && progress == p283v8.t.REQUESTING) {
            detailActivity.v4(detailActivity);
        } else if (displayType == vVar && progress == p283v8.t.SUCCEEDED) {
            detailActivity.q();
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e6(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean f6(A8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean g6(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G h6(final DetailActivity detailActivity, final A8.a aVar) {
        p283v8.r.g(detailActivity.C5(), new Ka.a[]{detailActivity.B5().C()}, null, null, 6, null);
        detailActivity.q();
        Ka.a aVar2 = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.V
            @Override // Ka.a
            public final Object invoke() {
                return DetailActivity.i6(this.f43565a, aVar);
            }
        };
        Throwable error = aVar.getError();
        Ka.a aVar3 = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.W
            @Override // Ka.a
            public final Object invoke() {
                return DetailActivity.j6();
            }
        };
        jp.tokyodisneyresort.portalapp.utils.N n10 = jp.tokyodisneyresort.portalapp.utils.N.DIALOG;
        String string = detailActivity.getString(R$string.label_dialog_title_error);
        C4448t.e(string, "getString(...)");
        jp.tokyodisneyresort.portalapp.utils.M.s(detailActivity, error, aVar3, aVar2, n10, string, false, 64, null);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G i6(DetailActivity detailActivity, A8.a aVar) {
        p283v8.r<User> rVarC5 = detailActivity.C5();
        Ka.a[] aVarArrA = aVar.a();
        p283v8.r.g(rVarC5, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, null, 6, null);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G j6() {
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k6(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l5(DetailActivity detailActivity) {
        return detailActivity.getIntent().getBooleanExtra("key_mobile_order", false);
    }

    private final void m6(y0 reservationSiteId, String facilityCodeForReservation) {
        startActivityForResult(Tvc2WebViewActivity.Companion.b(Tvc2WebViewActivity.INSTANCE, this, reservationSiteId, null, facilityCodeForReservation, 4, null), 1000);
    }

    private final AbstractC4217t n5(Q7.h facilityType) {
        switch (b.f43539c[facilityType.ordinal()]) {
            case 1:
                return new C4191b(this, F5());
            case 2:
                return new k0(this, null, 0, 6, null);
            case 3:
                return new m0(this, F5());
            case 4:
                return new v0(this, F5());
            case 5:
                return new s0(this, F5(), s5(), D5());
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return new x0(this, null, 0, 6, null);
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return new t0(this, null, 0, 6, null);
            default:
                throw new IllegalStateException("No FacilityDetail: " + this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p246sa.n n6(DetailActivity detailActivity) {
        Serializable serializableExtra = detailActivity.getIntent().getSerializableExtra("key_transition_type");
        if (serializableExtra instanceof p246sa.n) {
            return (p246sa.n) serializableExtra;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String o5(DetailActivity detailActivity) {
        return detailActivity.getIntent().getStringExtra("key_facility_code");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long p5(DetailActivity detailActivity) {
        return detailActivity.getIntent().getLongExtra("key_facility_id", -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final L7.N q5(DetailActivity detailActivity) {
        Serializable serializableExtra = detailActivity.getIntent().getSerializableExtra("key_facility_parktype");
        if (serializableExtra instanceof L7.N) {
            return (L7.N) serializableExtra;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Q7.h r5(DetailActivity detailActivity) {
        Serializable serializableExtra = detailActivity.getIntent().getSerializableExtra("key_facility_type");
        C4448t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.facility.FacilityType");
        return (Q7.h) serializableExtra;
    }

    private final boolean s5() {
        return ((Boolean) this.canOrder.getValue()).booleanValue();
    }

    private final EntryRequestMasterV2 t5() {
        io.realm.M m10 = this.realm;
        io.realm.M m11 = null;
        if (m10 == null) {
            C4448t.w("realm");
            m10 = null;
        }
        EntryRequestMasterV2 entryRequestMasterV2 = (EntryRequestMasterV2) m10.x1(EntryRequestMasterV2.class).x();
        if (entryRequestMasterV2 == null) {
            return null;
        }
        io.realm.M m12 = this.realm;
        if (m12 == null) {
            C4448t.w("realm");
        } else {
            m11 = m12;
        }
        return (EntryRequestMasterV2) m11.N0(entryRequestMasterV2);
    }

    private final String u5() {
        return (String) this.facilityCode.getValue();
    }

    private final long v5() {
        return ((Number) this.facilityId.getValue()).longValue();
    }

    private final L7.N w5() {
        return (L7.N) this.facilityParkType.getValue();
    }

    private final Q7.h x5() {
        return (Q7.h) this.facilityType.getValue();
    }

    private final PriorityPassMasterByCategory y5() {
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

    private final StandbyPassCategory z5() {
        EnumC1451l enumC1451lC;
        io.realm.M m10 = this.realm;
        io.realm.M m11 = null;
        if (m10 == null) {
            C4448t.w("realm");
            m10 = null;
        }
        RealmQuery realmQueryX1 = m10.x1(StandbyPassCategory.class);
        AbstractC4217t abstractC4217t = this.view;
        if (abstractC4217t == null) {
            C4448t.w("view");
            abstractC4217t = null;
        }
        M7.a facility = abstractC4217t.getFacility();
        StandbyPassCategory standbyPassCategory = (StandbyPassCategory) realmQueryX1.t("facilityCategoryValue", (facility == null || (enumC1451lC = C5750w.c(facility)) == null) ? null : enumC1451lC.getValue()).x();
        if (standbyPassCategory == null) {
            return null;
        }
        io.realm.M m12 = this.realm;
        if (m12 == null) {
            C4448t.w("realm");
        } else {
            m11 = m12;
        }
        return (StandbyPassCategory) m11.N0(standbyPassCategory);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.prioritypass.b
    public void B(Context context, int i10, PriorityPassMasterByCategory priorityPassMasterByCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, M7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.prioritypass.b.a.h(this, context, i10, priorityPassMasterByCategory, bVar, aVar);
    }

    public final Q4 B5() {
        Q4 q10 = this.userActionCreator;
        if (q10 != null) {
            return q10;
        }
        C4448t.w("userActionCreator");
        return null;
    }

    public final p283v8.r<User> C5() {
        p283v8.r<User> rVar = this.userAsyncDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("userAsyncDispatcher");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.d
    public void O0(Context context, int i10, EntryRequestMasterV2 entryRequestMasterV2, boolean z10, M7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.entryrequest.d.b.a(this, context, i10, entryRequestMasterV2, z10, aVar);
    }

    @Override // H8.p0
    public View U2() {
        AbstractC4217t abstractC4217t = this.view;
        if (abstractC4217t == null) {
            C4448t.w("view");
            abstractC4217t = null;
        }
        return abstractC4217t.getContainer();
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
        p246sa.n nVarA5 = A5();
        if (nVarA5 != null) {
            nVarA5.a(this);
        }
    }

    @Override // L8.b.InterfaceC0077b
    public void g0(L8.d serviceType, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType) {
        C4448t.f(serviceType, "serviceType");
        C4448t.f(categoryType, "categoryType");
        if (b.f43538b[serviceType.ordinal()] == 1) {
            EntryRequestActivity.Companion aVar = EntryRequestActivity.INSTANCE;
            AbstractC4217t abstractC4217t = this.view;
            if (abstractC4217t == null) {
                C4448t.w("view");
                abstractC4217t = null;
            }
            startActivityForResult(aVar.a(this, categoryType, abstractC4217t.getFacility()), 1001);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c
    public void h(Context context, int i10, StandbyPassMasterV2 standbyPassMasterV2, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, M7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c.b.g(this, context, i10, standbyPassMasterV2, fragmentManager, bVar, aVar);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.prioritypass.b
    public void j0(Context context, int i10, PriorityPassMasterByCategory priorityPassMasterByCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, FragmentManager fragmentManager, M7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.prioritypass.b.a.j(this, context, i10, priorityPassMasterByCategory, bVar, fragmentManager, aVar);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.d
    public void k0(Context context, int i10, EntryRequestMasterV2 entryRequestMasterV2, boolean z10, FragmentManager fragmentManager, M7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.entryrequest.d.b.c(this, context, i10, entryRequestMasterV2, z10, fragmentManager, aVar);
    }

    public void l6(PremierAccessMasterV3 premierAccessMasterV3, Ka.a<p337za.G> aVar, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        D0.a.c(this, premierAccessMasterV3, aVar, fragmentManager, bVar);
    }

    public void m5(Object obj, boolean z10, boolean z11, int i10, int i11, Ka.a<p337za.G> aVar) {
        InterfaceC4386o.b.a(this, obj, z10, z11, i10, i11, aVar);
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        ServiceSpot serviceSpot;
        y0 y0VarB;
        Shop shop;
        y0 y0VarS;
        Restaurant restaurant;
        y0 y0VarS2;
        Entertainment entertainment;
        y0 y0VarU;
        super.onActivityResult(requestCode, resultCode, data);
        AbstractC4217t abstractC4217t = null;
        AbstractC4217t abstractC4217t2 = null;
        AbstractC4217t abstractC4217t3 = null;
        AbstractC4217t abstractC4217t4 = null;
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
                int i10 = 65535 & requestCode;
                if (i10 == 1002) {
                    if (resultCode == -1) {
                        if (data == null || data.hasExtra("key_offered_standby_pass_message")) {
                            Intent intent2 = new Intent();
                            intent2.putExtra("key_service_offered_message", data != null ? data.getStringExtra("key_offered_standby_pass_message") : null);
                            intent2.putExtra("key_service_offered_entitlement_id", data != null ? data.getStringExtra("key_offered_entitlement_id") : null);
                            intent2.putExtra("key_service_is_visible_snack_bar_title", data != null ? Boolean.valueOf(data.getBooleanExtra("key_is_visible_standby_pass_snack_bar_title", true)) : null);
                            intent2.putExtra("key_service_type", L8.d.STANDBY_PASS);
                            setResult(-1, intent2);
                            finish();
                        }
                    }
                } else if (i10 == 1006) {
                    if (resultCode == -1) {
                        Intent intent3 = new Intent();
                        intent3.putExtra("key_service_offered_message", data != null ? data.getStringExtra("key_offered_next_selection_time") : null);
                        intent3.putExtra("key_service_offered_entitlement_id", data != null ? data.getStringExtra("key_offered_entitlement_id") : null);
                        intent3.putExtra("key_service_is_visible_snack_bar_title", data != null ? Boolean.valueOf(data.getBooleanExtra("key_is_visible_premier_access_snack_bar_title", true)) : null);
                        intent3.putExtra("key_service_type", L8.d.PREMIER_ACCESS);
                        setResult(-1, intent3);
                        finish();
                    }
                } else if (i10 == 1008) {
                    if (resultCode == -1) {
                        if (data == null || data.hasExtra("key_offered_next_selection_time_priority_pass")) {
                            Intent intent4 = new Intent();
                            intent4.putExtra("key_service_offered_message", data != null ? data.getStringExtra("key_offered_next_selection_time_priority_pass") : null);
                            intent4.putExtra("key_service_offered_entitlement_id", data != null ? data.getStringExtra("key_offered_entitlement_id_priority_pass") : null);
                            intent4.putExtra("key_service_type", L8.d.PRIORITY_PASS);
                            setResult(-1, intent4);
                            finish();
                        }
                    }
                } else if (i10 != 1040) {
                    W8.a.f12775a.b(new ActivityResultEvent(requestCode, resultCode, data));
                } else if (K8.i0.INSTANCE.a(data) == K8.i0.MOBILE_ORDER_ADDED) {
                    setResult(resultCode, data);
                    finish();
                }
                break;
            case 1003:
                if (resultCode == -1) {
                    if (!X2().getStore().b().getIsInPark()) {
                        K8.Z.Companion companion = K8.Z.INSTANCE;
                        String string = getString(R$string.label_error_entry_request_within_park);
                        C4448t.e(string, "getString(...)");
                        companion.d(string).L(getSupportFragmentManager(), "OlcBlurDialogFragment");
                    } else {
                        EntryRequestMasterV2 entryRequestMasterV2T5 = t5();
                        AbstractC4217t abstractC4217t5 = this.view;
                        if (abstractC4217t5 == null) {
                            C4448t.w("view");
                        } else {
                            abstractC4217t = abstractC4217t5;
                        }
                        M7.a facility = abstractC4217t.getFacility();
                        FragmentManager supportFragmentManager = getSupportFragmentManager();
                        C4448t.e(supportFragmentManager, "getSupportFragmentManager(...)");
                        k0(this, 1001, entryRequestMasterV2T5, false, supportFragmentManager, facility);
                    }
                }
                break;
            case 1004:
                if (resultCode == -1) {
                    if (!X2().getStore().b().getIsInPark()) {
                        K8.Z.Companion companion2 = K8.Z.INSTANCE;
                        String string2 = getString(R$string.label_details_not_use_fast_pass);
                        C4448t.e(string2, "getString(...)");
                        companion2.d(string2).L(getSupportFragmentManager(), "OlcBlurDialogFragment");
                    } else {
                        AbstractC4217t abstractC4217t6 = this.view;
                        if (abstractC4217t6 == null) {
                            C4448t.w("view");
                            abstractC4217t6 = null;
                        }
                        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType = abstractC4217t6.getCategoryType();
                        if (categoryType != null) {
                            StandbyPassCategory standbyPassCategoryZ5 = z5();
                            AbstractC4217t abstractC4217t7 = this.view;
                            if (abstractC4217t7 == null) {
                                C4448t.w("view");
                            } else {
                                abstractC4217t4 = abstractC4217t7;
                            }
                            M7.a facility2 = abstractC4217t4.getFacility();
                            FragmentManager supportFragmentManager2 = getSupportFragmentManager();
                            C4448t.e(supportFragmentManager2, "getSupportFragmentManager(...)");
                            jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c.b.e(this, this, 1002, standbyPassCategoryZ5, supportFragmentManager2, categoryType, facility2, null, 64, null);
                        }
                    }
                }
                break;
            case 1005:
                if (resultCode == -1) {
                    if (!X2().getStore().b().getIsInPark()) {
                        K8.Z.Companion companion3 = K8.Z.INSTANCE;
                        String string3 = getString(R$string.label_error_premier_access_within_park);
                        C4448t.e(string3, "getString(...)");
                        companion3.d(string3).L(getSupportFragmentManager(), "OlcBlurDialogFragment");
                    } else {
                        AbstractC4217t abstractC4217t8 = this.view;
                        if (abstractC4217t8 == null) {
                            C4448t.w("view");
                        } else {
                            abstractC4217t3 = abstractC4217t8;
                        }
                        abstractC4217t3.getPremierAccessMaster();
                    }
                }
                break;
            case 1007:
                if (resultCode == -1) {
                    if (!X2().getStore().b().getIsInPark()) {
                        K8.Z.Companion companion4 = K8.Z.INSTANCE;
                        String string4 = getString(R$string.label_error_priority_pass_within_park);
                        C4448t.e(string4, "getString(...)");
                        companion4.d(string4).L(getSupportFragmentManager(), "OlcBlurDialogFragment");
                    } else {
                        AbstractC4217t abstractC4217t9 = this.view;
                        if (abstractC4217t9 == null) {
                            C4448t.w("view");
                            abstractC4217t9 = null;
                        }
                        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType2 = abstractC4217t9.getCategoryType();
                        if (categoryType2 != null) {
                            PriorityPassMasterByCategory priorityPassMasterByCategoryY5 = y5();
                            FragmentManager supportFragmentManager3 = getSupportFragmentManager();
                            C4448t.e(supportFragmentManager3, "getSupportFragmentManager(...)");
                            AbstractC4217t abstractC4217t10 = this.view;
                            if (abstractC4217t10 == null) {
                                C4448t.w("view");
                            } else {
                                abstractC4217t2 = abstractC4217t10;
                            }
                            j0(this, 1008, priorityPassMasterByCategoryY5, categoryType2, supportFragmentManager3, abstractC4217t2.getFacility());
                        }
                    }
                }
                break;
            case 1009:
                if (resultCode == -1) {
                    AbstractC4217t abstractC4217t11 = this.view;
                    if (abstractC4217t11 == null) {
                        C4448t.w("view");
                        abstractC4217t11 = null;
                    }
                    if (abstractC4217t11 instanceof k0) {
                        AbstractC4217t abstractC4217t12 = this.view;
                        if (abstractC4217t12 == null) {
                            C4448t.w("view");
                            abstractC4217t12 = null;
                        }
                        k0 k0Var = abstractC4217t12 instanceof k0 ? (k0) abstractC4217t12 : null;
                        if (k0Var != null && (entertainment = k0Var.getEntertainment()) != null && (y0VarU = p311xa.r.u(entertainment)) != null) {
                            m6(y0VarU, entertainment.Kn());
                            break;
                        }
                    } else if (abstractC4217t11 instanceof s0) {
                        AbstractC4217t abstractC4217t13 = this.view;
                        if (abstractC4217t13 == null) {
                            C4448t.w("view");
                            abstractC4217t13 = null;
                        }
                        s0 s0Var = abstractC4217t13 instanceof s0 ? (s0) abstractC4217t13 : null;
                        if (s0Var != null && (restaurant = s0Var.getRestaurant()) != null && (y0VarS2 = T0.s(restaurant)) != null) {
                            m6(y0VarS2, restaurant.Jn());
                            break;
                        }
                    } else if (abstractC4217t11 instanceof v0) {
                        AbstractC4217t abstractC4217t14 = this.view;
                        if (abstractC4217t14 == null) {
                            C4448t.w("view");
                            abstractC4217t14 = null;
                        }
                        v0 v0Var = abstractC4217t14 instanceof v0 ? (v0) abstractC4217t14 : null;
                        if (v0Var != null && (shop = v0Var.getShop()) != null && (y0VarS = X0.s(shop)) != null) {
                            m6(y0VarS, shop.Jn());
                            break;
                        }
                    } else if (abstractC4217t11 instanceof t0) {
                        AbstractC4217t abstractC4217t15 = this.view;
                        if (abstractC4217t15 == null) {
                            C4448t.w("view");
                            abstractC4217t15 = null;
                        }
                        t0 t0Var = abstractC4217t15 instanceof t0 ? (t0) abstractC4217t15 : null;
                        if (t0Var != null && (serviceSpot = t0Var.getServiceSpot()) != null && (y0VarB = U0.b(serviceSpot)) != null) {
                            m6(y0VarB, serviceSpot.Hn());
                            break;
                        }
                    }
                }
                break;
            case 1010:
                if ((data != null ? data.getStringExtra("key_scanned_ticket_no") : null) != null) {
                    y0 y0Var = y0.APP_MOBILE_ORDER_TIME;
                    AbstractC4217t abstractC4217t16 = this.view;
                    if (abstractC4217t16 == null) {
                        C4448t.w("view");
                        abstractC4217t16 = null;
                    }
                    M7.a facility3 = abstractC4217t16.getFacility();
                    InterfaceC4367d0.a.d(this, this, y0Var, null, facility3 != null ? facility3.a4() : null, sa.n.c.f51690b, 4, null);
                }
                break;
            case 1011:
                if (resultCode == -1) {
                    if (!X2().getStore().b().getIsInPark()) {
                        K8.Z.Companion companion5 = K8.Z.INSTANCE;
                        String string5 = getString(R$string.label_error_mobile_order_within_park);
                        C4448t.e(string5, "getString(...)");
                        companion5.d(string5).L(getSupportFragmentManager(), "OlcBlurDialogFragment");
                    } else {
                        p283v8.r.g(C5(), new Ka.a[]{B5().z(w5())}, p283v8.v.FULL_SCREEN, null, 4, null);
                    }
                }
                break;
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        getWindow().requestFeature(12);
        Transition transitionInflateTransition = TransitionInflater.from(this).inflateTransition(R$transition.shared_element);
        getWindow().setSharedElementEnterTransition(transitionInflateTransition);
        getWindow().setSharedElementExitTransition(transitionInflateTransition);
        super.onCreate(savedInstanceState);
        final AbstractC4217t abstractC4217tN5 = n5(x5());
        abstractC4217tN5.setBackClickListener(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.F
            @Override // Ka.a
            public final Object invoke() {
                return DetailActivity.V5(this.f43542a);
            }
        });
        abstractC4217tN5.setErrorDataCallBack(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.G
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailActivity.H5(this.f43543a, (String) obj);
            }
        });
        abstractC4217tN5.setStandbyPassClickListener(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.I
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailActivity.J5(abstractC4217tN5, this, (AbstractC4217t) obj);
            }
        });
        abstractC4217tN5.setEntryRequestClickListener(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.J
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailActivity.L5(abstractC4217tN5, this, (AbstractC4217t) obj);
            }
        });
        abstractC4217tN5.setPremierAccessClickListener(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.K
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailActivity.N5(abstractC4217tN5, this, (AbstractC4217t) obj);
            }
        });
        abstractC4217tN5.setPremierAccessMasterCompletionListener(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.L
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailActivity.P5(this.f43551a, abstractC4217tN5, (PremierAccessMasterV3) obj);
            }
        });
        abstractC4217tN5.setPriorityPassClickListener(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.M
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailActivity.R5(abstractC4217tN5, this, (AbstractC4217t) obj);
            }
        });
        abstractC4217tN5.setMobileOrderClickListener(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.N
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailActivity.T5(abstractC4217tN5, this, (AbstractC4217t) obj);
            }
        });
        abstractC4217tN5.O(v5(), u5(), x5());
        p246sa.n nVarA5 = A5();
        AbstractC4217t abstractC4217t = null;
        abstractC4217tN5.setBackButtonIcon(nVarA5 != null ? Integer.valueOf(nVarA5.getNaviIconResId()) : null);
        this.view = abstractC4217tN5;
        setContentView(abstractC4217tN5);
        AbstractC4217t abstractC4217t2 = this.view;
        if (abstractC4217t2 == null) {
            C4448t.w("view");
        } else {
            abstractC4217t = abstractC4217t2;
        }
        abstractC4217t.setOnMapButtonClickListener(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.O
            @Override // Ka.a
            public final Object invoke() {
                return DetailActivity.W5(this.f43557a);
            }
        });
        this.realm = B0.f46809a.c();
        p246sa.n nVarA6 = A5();
        if (nVarA6 != null) {
            nVarA6.c(this);
        }
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onDestroy() {
        io.realm.M m10 = this.realm;
        if (m10 == null) {
            C4448t.w("realm");
            m10 = null;
        }
        m10.close();
        super.onDestroy();
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onPause() {
        super.onPause();
        AbstractC4217t abstractC4217t = this.view;
        if (abstractC4217t == null) {
            C4448t.w("view");
            abstractC4217t = null;
        }
        C4191b c4191b = abstractC4217t instanceof C4191b ? (C4191b) abstractC4217t : null;
        if (c4191b != null) {
            c4191b.U();
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onResume() {
        super.onResume();
        AbstractC4217t abstractC4217t = this.view;
        if (abstractC4217t == null) {
            C4448t.w("view");
            abstractC4217t = null;
        }
        C4191b c4191b = abstractC4217t instanceof C4191b ? (C4191b) abstractC4217t : null;
        if (c4191b != null) {
            c4191b.V();
        }
    }

    @Override // H8.p0, androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStart() {
        super.onStart();
        w4();
        ic.b bVar = new ic.b();
        this.subscriptions = bVar;
        Tb.c<R> cVarF = f3().getUserStore().f1227m.f(new E0());
        final Ka.l lVar = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.h0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailActivity.X5(this.f43622a, (Boolean) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.details.i0
            @Override // Xb.b
            public final void a(Object obj) {
                DetailActivity.a6(lVar, obj);
            }
        });
        C4448t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        ic.b bVar2 = this.subscriptions;
        ic.b bVar3 = null;
        if (bVar2 == null) {
            C4448t.w("subscriptions");
            bVar2 = null;
        }
        Tb.c cVarF2 = W8.a.f12775a.a(p297w9.i0.class).f(new E0());
        final Ka.l lVar2 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.x
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailActivity.b6(this.f43806a, (p297w9.i0) obj);
            }
        };
        Tb.h hVarV2 = cVarF2.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.details.y
            @Override // Xb.b
            public final void a(Object obj) {
                DetailActivity.c6(lVar2, obj);
            }
        });
        C4448t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
        ic.b bVar4 = this.subscriptions;
        if (bVar4 == null) {
            C4448t.w("subscriptions");
            bVar4 = null;
        }
        Tb.c<R> cVarF3 = f3().getUserStore().f1216b.f(new E0());
        final Ka.l lVar3 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailActivity.d6(this.f43810a, (RequestStatus) obj);
            }
        };
        Tb.h hVarV3 = cVarF3.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.details.A
            @Override // Xb.b
            public final void a(Object obj) {
                DetailActivity.e6(lVar3, obj);
            }
        });
        C4448t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVar4, hVarV3);
        ic.b bVar5 = this.subscriptions;
        if (bVar5 == null) {
            C4448t.w("subscriptions");
        } else {
            bVar3 = bVar5;
        }
        hc.a<A8.a<User>> aVar = f3().getUserStore().f1221g;
        final Ka.l lVar4 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailActivity.f6((A8.a) obj);
            }
        };
        Tb.c<R> cVarF4 = aVar.k(new Xb.d() { // from class: jp.tokyodisneyresort.portalapp.ui.details.C
            @Override // Xb.d
            public final Object a(Object obj) {
                return DetailActivity.g6(lVar4, obj);
            }
        }).f(new E0());
        final Ka.l lVar5 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DetailActivity.h6(this.f43522a, (A8.a) obj);
            }
        };
        Tb.h hVarV4 = cVarF4.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.details.E
            @Override // Xb.b
            public final void a(Object obj) {
                DetailActivity.k6(lVar5, obj);
            }
        });
        C4448t.e(hVarV4, "subscribe(...)");
        dc.b.a(bVar3, hVarV4);
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStop() {
        C5707a.f(this);
        super.onStop();
        y4();
        ic.b bVar = this.subscriptions;
        if (bVar == null) {
            C4448t.w("subscriptions");
            bVar = null;
        }
        bVar.d();
    }

    @Override // K8.InterfaceC0990v
    public boolean z0(InterfaceC0990v.a launchType, Object launchInfo) {
        C4448t.f(launchType, "launchType");
        C4448t.f(launchInfo, "launchInfo");
        int i10 = b.f43540d[launchType.ordinal()];
        if (i10 != 1 && i10 != 2) {
            return true;
        }
        String str = launchInfo instanceof String ? (String) launchInfo : null;
        if (str == null) {
            return true;
        }
        AbstractC4217t abstractC4217t = this.view;
        if (abstractC4217t == null) {
            C4448t.w("view");
            abstractC4217t = null;
        }
        M7.a facility = abstractC4217t.getFacility();
        return !C4448t.a(facility != null ? facility.a4() : null, str);
    }
}
