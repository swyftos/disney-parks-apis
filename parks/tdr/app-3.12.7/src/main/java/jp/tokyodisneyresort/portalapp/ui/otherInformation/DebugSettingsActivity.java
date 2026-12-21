package jp.tokyodisneyresort.portalapp.ui.otherInformation;

import C8.LocationState;
import C8.User;
import H8.p0;
import Ka.l;
import L7.N;
import L7.y0;
import Ua.s;
import Y7.LoginSession;
import android.R;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import jp.tokyodisneyresort.portalapp.flux.stores.DebugSettingsScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.news.BrazeRoutingActivity;
import jp.tokyodisneyresort.portalapp.ui.otherInformation.DebugSettingsActivity;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.C4372g;
import jp.tokyodisneyresort.portalapp.utils.ShortMessage;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC4985k;
import p283v8.r;
import p296w8.C5613x;
import p296w8.C5615x1;
import p296w8.Q4;
import p311xa.C5733n;
import p311xa.G0;
import p311xa.Z0;
import p311xa.s1;
import p337za.G;
import p337za.v;

/* JADX INFO: compiled from: DebugSettingsActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 X2\u00020\u0001:\u0001YB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u0013\u0010\r\u001a\u00020\u0004*\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R.\u00101\u001a\b\u0012\u0004\u0012\u00020)0(8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b*\u0010+\u0012\u0004\b0\u0010\u0003\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00109\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R.\u0010?\u001a\b\u0012\u0004\u0012\u00020:0(8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b;\u0010+\u0012\u0004\b>\u0010\u0003\u001a\u0004\b<\u0010-\"\u0004\b=\u0010/R\"\u0010G\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010O\u001a\u00020H8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010W\u001a\u00020P8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010V¨\u0006Z"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/otherInformation/DebugSettingsActivity;", "LH8/p0;", "<init>", "()V", "Lza/G;", "P4", "", "brazeActionTypeString", "Z4", "(Ljava/lang/String;)V", "actionTypeString", "Y4", "Landroid/widget/TextView;", "K4", "(Landroid/widget/TextView;)V", "", "Q4", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onStart", "onStop", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Lt7/k;", "E", "Lt7/k;", "binding", "Lw8/x1;", "F", "Lw8/x1;", "L4", "()Lw8/x1;", "setLocationActionCreator", "(Lw8/x1;)V", "locationActionCreator", "Lv8/r;", "LC8/u;", "G", "Lv8/r;", "M4", "()Lv8/r;", "setLocationDispatcher", "(Lv8/r;)V", "getLocationDispatcher$annotations", "locationDispatcher", "Lw8/Q4;", "H", "Lw8/Q4;", "N4", "()Lw8/Q4;", "setUserActions", "(Lw8/Q4;)V", "userActions", "LC8/P;", "I", "O4", "setUserAsyncDispatcher", "getUserAsyncDispatcher$annotations", "userAsyncDispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/DebugSettingsScreenStore;", "J", "Ljp/tokyodisneyresort/portalapp/flux/stores/DebugSettingsScreenStore;", "getSharedStore", "()Ljp/tokyodisneyresort/portalapp/flux/stores/DebugSettingsScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/DebugSettingsScreenStore;)V", "sharedStore", "Lw8/x;", "V", "Lw8/x;", "getActionCreator", "()Lw8/x;", "setActionCreator", "(Lw8/x;)V", "actionCreator", "Lv8/d;", "W", "Lv8/d;", "getDispatcher", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "X", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DebugSettingsActivity extends p0 {

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private AbstractC4985k binding;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @a
    public C5615x1 locationActionCreator;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @a
    public r<LocationState> locationDispatcher;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @a
    public Q4 userActions;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    @a
    public r<User> userAsyncDispatcher;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    @a
    public DebugSettingsScreenStore sharedStore;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    @a
    public C5613x actionCreator;

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    @a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.otherInformation.DebugSettingsActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DebugSettingsActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/otherInformation/DebugSettingsActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "a", "(Landroid/content/Context;)Landroid/content/Intent;", "", "CLIP_DATA_LABEL", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Intent a(Context context) {
            C4448t.f(context, "context");
            return new Intent(context, (Class<?>) DebugSettingsActivity.class);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DebugSettingsActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f45699b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f45700c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f45701d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final /* synthetic */ int[] f45702e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int[] f45703f;

        static {
            int[] iArr = new int[R8.a.values().length];
            try {
                iArr[R8.a.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[R8.a.TDL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[R8.a.TDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[R8.a.TDR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[R8.a.OUT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f45698a = iArr;
            int[] iArr2 = new int[R8.c.values().length];
            try {
                iArr2[R8.c.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[R8.c.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[R8.c.CLOSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            f45699b = iArr2;
            int[] iArr3 = new int[R8.b.values().length];
            try {
                iArr3[R8.b.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[R8.b.ENTRY_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[R8.b.TVC.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            f45700c = iArr3;
            int[] iArr4 = new int[R8.d.values().length];
            try {
                iArr4[R8.d.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr4[R8.d.SHOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr4[R8.d.HIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            f45701d = iArr4;
            int[] iArr5 = new int[C4372g.b.values().length];
            try {
                iArr5[C4372g.b.MESSAGE_DETAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr5[C4372g.b.WEB_VIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr5[C4372g.b.OPEN_BY_BROWSER.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr5[C4372g.b.WEB_VIEW_FOR_RESERVATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr5[C4372g.b.WEB_VIEW_DETAIL_TPS.ordinal()] = 5;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr5[C4372g.b.FACILITY_DETAIL_ATTRACTION.ordinal()] = 6;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr5[C4372g.b.FACILITY_DETAIL_ENTERTAINMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr5[C4372g.b.FACILITY_DETAIL_GREETING.ordinal()] = 8;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr5[C4372g.b.FACILITY_DETAIL_RESTAURANT.ordinal()] = 9;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr5[C4372g.b.FACILITY_DETAIL_SHOP.ordinal()] = 10;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr5[C4372g.b.WEB_VIEW_FACILITY_RESTAURANT.ordinal()] = 11;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr5[C4372g.b.PHOTO_LIST.ordinal()] = 12;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr5[C4372g.b.BRAZE_CONTENT_CARDS.ordinal()] = 13;
            } catch (NoSuchFieldError unused27) {
            }
            f45702e = iArr5;
            int[] iArr6 = new int[C4372g.a.values().length];
            try {
                iArr6[C4372g.a.WEB_VIEW_TYPE_0.ordinal()] = 1;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr6[C4372g.a.WEB_VIEW_TYPE_1.ordinal()] = 2;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr6[C4372g.a.OPEN_BY_BROWSER.ordinal()] = 3;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr6[C4372g.a.WEB_VIEW_FOR_RESERVATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr6[C4372g.a.WEB_VIEW_DETAIL_TPS.ordinal()] = 5;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr6[C4372g.a.FACILITY_DETAIL_ATTRACTION.ordinal()] = 6;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr6[C4372g.a.FACILITY_DETAIL_ENTERTAINMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr6[C4372g.a.FACILITY_DETAIL_GREETING.ordinal()] = 8;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr6[C4372g.a.FACILITY_DETAIL_RESTAURANT.ordinal()] = 9;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr6[C4372g.a.FACILITY_DETAIL_SHOP.ordinal()] = 10;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr6[C4372g.a.WEB_VIEW_FACILITY_RESTAURANT.ordinal()] = 11;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr6[C4372g.a.PHOTO_LIST.ordinal()] = 12;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr6[C4372g.a.BRAZE_CONTENT_CARDS.ordinal()] = 13;
            } catch (NoSuchFieldError unused40) {
            }
            f45703f = iArr6;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DebugSettingsActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DebugSettingsActivity f45708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TextView f45709c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f45710a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f45711b;

            public a(View view, f fVar) {
                this.f45710a = view;
                this.f45711b = fVar;
            }

            public final void a(Long l10) {
                this.f45710a.setOnClickListener(this.f45711b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public f(View view, DebugSettingsActivity debugSettingsActivity, TextView textView) {
            this.f45707a = view;
            this.f45708b = debugSettingsActivity;
            this.f45709c = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f45707a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f45707a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f45707a, this)));
            DebugSettingsActivity debugSettingsActivity = this.f45708b;
            C4448t.c(this.f45709c);
            debugSettingsActivity.K4(this.f45709c);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45712a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DebugSettingsActivity f45713b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TextView f45714c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f45715a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g f45716b;

            public a(View view, g gVar) {
                this.f45715a = view;
                this.f45716b = gVar;
            }

            public final void a(Long l10) {
                this.f45715a.setOnClickListener(this.f45716b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public g(View view, DebugSettingsActivity debugSettingsActivity, TextView textView) {
            this.f45712a = view;
            this.f45713b = debugSettingsActivity;
            this.f45714c = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f45712a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f45712a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f45712a, this)));
            DebugSettingsActivity debugSettingsActivity = this.f45713b;
            C4448t.c(this.f45714c);
            debugSettingsActivity.K4(this.f45714c);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class h implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DebugSettingsActivity f45718b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f45719a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f45720b;

            public a(View view, h hVar) {
                this.f45719a = view;
                this.f45720b = hVar;
            }

            public final void a(Long l10) {
                this.f45719a.setOnClickListener(this.f45720b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public h(View view, DebugSettingsActivity debugSettingsActivity) {
            this.f45717a = view;
            this.f45718b = debugSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f45717a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f45717a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f45717a, this)));
            r.g(this.f45718b.O4(), new Ka.a[]{this.f45718b.N4().n0(C4372g.f46868a.v(new C7.a().a()))}, null, null, 6, null);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class i implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45721a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DebugSettingsActivity f45722b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TextView f45723c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f45724a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ i f45725b;

            public a(View view, i iVar) {
                this.f45724a = view;
                this.f45725b = iVar;
            }

            public final void a(Long l10) {
                this.f45724a.setOnClickListener(this.f45725b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public i(View view, DebugSettingsActivity debugSettingsActivity, TextView textView) {
            this.f45721a = view;
            this.f45722b = debugSettingsActivity;
            this.f45723c = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f45721a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f45721a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f45721a, this)));
            DebugSettingsActivity debugSettingsActivity = this.f45722b;
            C4448t.c(this.f45723c);
            debugSettingsActivity.K4(this.f45723c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K4(TextView textView) {
        CharSequence text = textView.getText();
        C4448t.e(text, "getText(...)");
        if (text.length() > 0) {
            Object systemService = getSystemService("clipboard");
            C4448t.d(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("label", textView.getText()));
            ShortMessage.Companion companion = ShortMessage.INSTANCE;
            AbstractC4985k abstractC4985k = this.binding;
            if (abstractC4985k == null) {
                C4448t.w("binding");
                abstractC4985k = null;
            }
            View viewO = abstractC4985k.o();
            C4448t.e(viewO, "getRoot(...)");
            ShortMessage.Companion.d(companion, viewO, R$string.label_debug_setting_copy_message, -1, 0, 8, null).Q();
        }
    }

    private final void P4() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        R8.e eVar = R8.e.f10734a;
        int i15 = b.f45698a[eVar.b().ordinal()];
        if (i15 == 1) {
            i10 = R$id.location_normal;
        } else if (i15 == 2) {
            i10 = R$id.location_land;
        } else if (i15 == 3) {
            i10 = R$id.location_sea;
        } else if (i15 == 4) {
            i10 = R$id.location_out_park;
        } else {
            if (i15 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            i10 = R$id.location_out_range;
        }
        AbstractC4985k abstractC4985k = this.binding;
        AbstractC4985k abstractC4985k2 = null;
        if (abstractC4985k == null) {
            C4448t.w("binding");
            abstractC4985k = null;
        }
        abstractC4985k.f53575R.check(i10);
        R8.c cVarA = eVar.a();
        int[] iArr = b.f45699b;
        int i16 = iArr[cVarA.ordinal()];
        if (i16 == 1) {
            i11 = R$id.land_normal;
        } else if (i16 == 2) {
            i11 = R$id.land_open;
        } else {
            if (i16 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i11 = R$id.land_close;
        }
        AbstractC4985k abstractC4985k3 = this.binding;
        if (abstractC4985k3 == null) {
            C4448t.w("binding");
            abstractC4985k3 = null;
        }
        abstractC4985k3.f53569L.check(i11);
        int i17 = iArr[eVar.f().ordinal()];
        if (i17 == 1) {
            i12 = R$id.sea_normal;
        } else if (i17 == 2) {
            i12 = R$id.sea_open;
        } else {
            if (i17 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i12 = R$id.sea_close;
        }
        AbstractC4985k abstractC4985k4 = this.binding;
        if (abstractC4985k4 == null) {
            C4448t.w("binding");
            abstractC4985k4 = null;
        }
        abstractC4985k4.f53595l0.check(i12);
        int i18 = b.f45700c[eVar.c().ordinal()];
        if (i18 == 1) {
            i13 = R$id.maintenance_normal;
        } else if (i18 == 2) {
            i13 = R$id.maintenance_entry_request_disable;
        } else {
            if (i18 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i13 = R$id.maintenance_tvc_disable;
        }
        AbstractC4985k abstractC4985k5 = this.binding;
        if (abstractC4985k5 == null) {
            C4448t.w("binding");
            abstractC4985k5 = null;
        }
        abstractC4985k5.f53580W.check(i13);
        int i19 = b.f45701d[eVar.g().ordinal()];
        if (i19 == 1) {
            i14 = R$id.tps_normal;
        } else if (i19 == 2) {
            i14 = R$id.tps_show;
        } else {
            if (i19 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i14 = R$id.tps_hide;
        }
        AbstractC4985k abstractC4985k6 = this.binding;
        if (abstractC4985k6 == null) {
            C4448t.w("binding");
            abstractC4985k6 = null;
        }
        abstractC4985k6.f53601r0.check(i14);
        int i20 = eVar.e() ? R$id.photo_disability_enable : R$id.photo_disability_disable;
        AbstractC4985k abstractC4985k7 = this.binding;
        if (abstractC4985k7 == null) {
            C4448t.w("binding");
            abstractC4985k7 = null;
        }
        abstractC4985k7.f53589f0.check(i20);
        int i21 = eVar.d() ? R$id.photo_confirm_disability_enable : R$id.photo_confirm_disability_disable;
        AbstractC4985k abstractC4985k8 = this.binding;
        if (abstractC4985k8 == null) {
            C4448t.w("binding");
        } else {
            abstractC4985k2 = abstractC4985k8;
        }
        abstractC4985k2.f53585b0.check(i21);
    }

    private final boolean Q4() {
        Object systemService = getSystemService("location");
        LocationManager locationManager = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        if (locationManager == null) {
            return false;
        }
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R4(DebugSettingsActivity debugSettingsActivity, RadioGroup radioGroup, int i10) {
        C4448t.f(radioGroup, "<unused var>");
        if (i10 == R$id.location_normal) {
            R8.e.f10734a.j(R8.a.NORMAL);
            return;
        }
        if (i10 == R$id.location_land) {
            r.g(debugSettingsActivity.M4(), new Ka.a[]{debugSettingsActivity.L4().n(G0.e(N.TDL))}, null, null, 6, null);
            R8.e.f10734a.j(R8.a.TDL);
            return;
        }
        if (i10 == R$id.location_sea) {
            r.g(debugSettingsActivity.M4(), new Ka.a[]{debugSettingsActivity.L4().n(G0.e(N.TDS))}, null, null, 6, null);
            R8.e.f10734a.j(R8.a.TDS);
        } else if (i10 == R$id.location_out_park) {
            r.g(debugSettingsActivity.M4(), new Ka.a[]{debugSettingsActivity.L4().n(G0.e(N.TDL))}, null, null, 6, null);
            R8.e.f10734a.j(R8.a.TDR);
        } else if (i10 == R$id.location_out_range) {
            r.g(debugSettingsActivity.M4(), new Ka.a[]{debugSettingsActivity.L4().n(new LatLng(0.0d, 0.0d))}, null, null, 6, null);
            R8.e.f10734a.j(R8.a.OUT);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S4(DebugSettingsActivity debugSettingsActivity, RadioGroup radioGroup, int i10) {
        C4448t.f(radioGroup, "<unused var>");
        if (i10 == R$id.land_normal) {
            R8.e.f10734a.i(R8.c.NORMAL);
        } else if (i10 == R$id.land_open) {
            R8.e.f10734a.i(R8.c.OPEN);
        } else if (i10 == R$id.land_close) {
            R8.e.f10734a.i(R8.c.CLOSE);
        }
        r.g(debugSettingsActivity.M4(), new Ka.a[]{debugSettingsActivity.L4().g()}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T4(DebugSettingsActivity debugSettingsActivity, RadioGroup radioGroup, int i10) {
        C4448t.f(radioGroup, "<unused var>");
        if (i10 == R$id.sea_normal) {
            R8.e.f10734a.n(R8.c.NORMAL);
        } else if (i10 == R$id.sea_open) {
            R8.e.f10734a.n(R8.c.OPEN);
        } else if (i10 == R$id.sea_close) {
            R8.e.f10734a.n(R8.c.CLOSE);
        }
        r.g(debugSettingsActivity.M4(), new Ka.a[]{debugSettingsActivity.L4().g()}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U4(RadioGroup radioGroup, int i10) {
        C4448t.f(radioGroup, "<unused var>");
        if (i10 == R$id.maintenance_normal) {
            R8.e.f10734a.k(R8.b.NORMAL);
        } else if (i10 == R$id.maintenance_entry_request_disable) {
            R8.e.f10734a.k(R8.b.ENTRY_REQUEST);
        } else if (i10 == R$id.maintenance_tvc_disable) {
            R8.e.f10734a.k(R8.b.TVC);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V4(RadioGroup radioGroup, int i10) {
        C4448t.f(radioGroup, "<unused var>");
        if (i10 == R$id.tps_normal) {
            R8.e.f10734a.o(R8.d.NORMAL);
        } else if (i10 == R$id.tps_show) {
            R8.e.f10734a.o(R8.d.SHOW);
        } else if (i10 == R$id.tps_hide) {
            R8.e.f10734a.o(R8.d.HIDE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W4(RadioGroup radioGroup, int i10) {
        C4448t.f(radioGroup, "<unused var>");
        if (i10 == R$id.photo_disability_enable) {
            R8.e.f10734a.m(true);
        } else if (i10 == R$id.photo_disability_disable) {
            R8.e.f10734a.m(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X4(RadioGroup radioGroup, int i10) {
        C4448t.f(radioGroup, "<unused var>");
        if (i10 == R$id.photo_confirm_disability_enable) {
            R8.e.f10734a.l(true);
        } else if (i10 == R$id.photo_confirm_disability_disable) {
            R8.e.f10734a.l(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y4(String actionTypeString) {
        C4372g.a next;
        v vVar;
        Iterator<C4372g.a> it = C4372g.a.b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C4448t.a(next.name(), actionTypeString));
        C4372g.a aVar = next;
        if (aVar == null) {
            return;
        }
        LoginSession gVarG = f3().getUserStore().b().getLoginSession();
        if (gVarG != null && !gVarG.f()) {
            C5733n.G(this, "Please login.", 0, 2, null);
            return;
        }
        switch (b.f45703f[aVar.ordinal()]) {
            case 1:
            case 2:
                vVar = new v("アプリ内WebView", "アプリ内WebView本文", "https://www.tokyodisneyresort.jp/topics/tdrapp.html");
                break;
            case 3:
                vVar = new v("外部ブラウザ", "外部ブラウザ本文", "https://www.tokyodisneyresort.jp/topics/tdrapp.html");
                break;
            case 4:
                vVar = new v("予約サイト(WebView)", "予約サイト本文", Z0.a(y0.TVC2_RES_RESTAURANT));
                break;
            case 5:
                vVar = new v("TPS 商品詳細(WebView)", "TPS 商品詳細本文", "https://api-portal.tokyodisneyresort.jp/public/test-external/tps/landing.html");
                break;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                vVar = new v("アトラクション施設詳細画面", "アトラクション施設詳細本文", "151");
                break;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                vVar = new v("パレード・ショー施設詳細画面", "パレード・ショー施設詳細本文", "205");
                break;
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                vVar = new v("キャラクターグリーティング施設詳細画面", "キャラクターグリーティング施設詳細本文", "272");
                break;
            case 9:
                vVar = new v("レストラン・軽食・ワゴン施設詳細画面", "レストラン・軽食・ワゴン施設本文", "290");
                break;
            case 10:
                vVar = new v("ショップ施設詳細画面", "ショップ施設詳細本文", "500");
                break;
            case 11:
                vVar = new v("レストラン施設メニューページ(WebView)", "レストラン施設メニューページ本文", "352");
                break;
            case 12:
                vVar = new v("マイフォト", "マイフォト", "");
                break;
            case 13:
                vVar = new v("コンテンツカード", "コンテンツカード", "");
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String str = (String) vVar.a();
        String str2 = (String) vVar.b();
        String str3 = (String) vVar.c();
        String string = UUID.randomUUID().toString();
        C4448t.e(string, "toString(...)");
        UserInfoRealmObject userInfoRealmObjectO = f3().getUserStore().b().getUserInfo();
        startActivity(BrazeRoutingActivity.INSTANCE.a(this, new jp.tokyodisneyresort.portalapp.ui.news.a.BrazeDeepLink(string, userInfoRealmObjectO != null ? userInfoRealmObjectO.Kn() : null, new Date(), str, str2, false, str3, aVar, "", "", 32, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z4(String brazeActionTypeString) {
        C4372g.b next;
        v vVar;
        Iterator<C4372g.b> it = C4372g.b.b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C4448t.a(next.name(), brazeActionTypeString));
        C4372g.b bVar = next;
        if (bVar == null) {
            return;
        }
        LoginSession gVarG = f3().getUserStore().b().getLoginSession();
        if (gVarG != null && !gVarG.f()) {
            C5733n.G(this, "Please login.", 0, 2, null);
            return;
        }
        switch (b.f45702e[bVar.ordinal()]) {
            case 1:
                vVar = new v("メッセージ詳細画面", "お知らせ本文", "");
                break;
            case 2:
                vVar = new v("アプリ内WebView", "アプリ内WebView本文", "https://www.tokyodisneyresort.jp/topics/tdrapp.html");
                break;
            case 3:
                vVar = new v("外部ブラウザ", "外部ブラウザ本文", "https://www.tokyodisneyresort.jp/topics/tdrapp.html");
                break;
            case 4:
                vVar = new v("予約サイト(WebView)", "予約サイト本文", Z0.a(y0.TVC2_RES_RESTAURANT));
                break;
            case 5:
                vVar = new v("TPS 商品詳細(WebView)", "TPS 商品詳細本文", "https://api-portal.tokyodisneyresort.jp/public/test-external/tps/landing.html");
                break;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                vVar = new v("アトラクション施設詳細画面", "アトラクション施設詳細本文", "151");
                break;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                vVar = new v("パレード・ショー施設詳細画面", "パレード・ショー施設詳細本文", "205");
                break;
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                vVar = new v("キャラクターグリーティング施設詳細画面", "キャラクターグリーティング施設詳細本文", "272");
                break;
            case 9:
                vVar = new v("レストラン・軽食・ワゴン施設詳細画面", "レストラン・軽食・ワゴン施設本文", "290");
                break;
            case 10:
                vVar = new v("ショップ施設詳細画面", "ショップ施設詳細本文", "500");
                break;
            case 11:
                vVar = new v("レストラン施設メニューページ(WebView)", "レストラン施設メニューページ本文", "352");
                break;
            case 12:
                vVar = new v("マイフォト", "マイフォト", "");
                break;
            case 13:
                vVar = new v("コンテンツカード", "コンテンツカード", "");
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String str = (String) vVar.a();
        String str2 = (String) vVar.b();
        String str3 = (String) vVar.c();
        String string = UUID.randomUUID().toString();
        C4448t.e(string, "toString(...)");
        UserInfoRealmObject userInfoRealmObjectO = f3().getUserStore().b().getUserInfo();
        startActivity(BrazeRoutingActivity.INSTANCE.a(this, new jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry(string, userInfoRealmObjectO != null ? userInfoRealmObjectO.Kn() : null, new Date(), str, str2, false, str3, bVar, 32, null)));
    }

    public final C5615x1 L4() {
        C5615x1 c5615x1 = this.locationActionCreator;
        if (c5615x1 != null) {
            return c5615x1;
        }
        C4448t.w("locationActionCreator");
        return null;
    }

    public final r<LocationState> M4() {
        r<LocationState> rVar = this.locationDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("locationDispatcher");
        return null;
    }

    public final Q4 N4() {
        Q4 q10 = this.userActions;
        if (q10 != null) {
            return q10;
        }
        C4448t.w("userActions");
        return null;
    }

    public final r<User> O4() {
        r<User> rVar = this.userAsyncDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("userAsyncDispatcher");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        AbstractC4985k abstractC4985k = this.binding;
        if (abstractC4985k == null) {
            C4448t.w("binding");
            abstractC4985k = null;
        }
        ConstraintLayout container = abstractC4985k.f53559B;
        C4448t.e(container, "container");
        return container;
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Z6.a.a(this);
        AbstractC4985k abstractC4985kD = AbstractC4985k.D(getLayoutInflater());
        this.binding = abstractC4985kD;
        if (abstractC4985kD == null) {
            C4448t.w("binding");
            abstractC4985kD = null;
        }
        setContentView(abstractC4985kD.o());
        AbstractC4985k abstractC4985k = this.binding;
        if (abstractC4985k == null) {
            C4448t.w("binding");
            abstractC4985k = null;
        }
        OlcToolbar toolbar = abstractC4985k.f53598o0;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new c());
        P4();
        AbstractC4985k abstractC4985k2 = this.binding;
        if (abstractC4985k2 == null) {
            C4448t.w("binding");
            abstractC4985k2 = null;
        }
        abstractC4985k2.f53563F.setText(getString(R$string.label_debug_setting_environment));
        AbstractC4985k abstractC4985k3 = this.binding;
        if (abstractC4985k3 == null) {
            C4448t.w("binding");
            abstractC4985k3 = null;
        }
        abstractC4985k3.f53575R.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: M9.a
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i10) {
                DebugSettingsActivity.R4(this.f8849a, radioGroup, i10);
            }
        });
        AbstractC4985k abstractC4985k4 = this.binding;
        if (abstractC4985k4 == null) {
            C4448t.w("binding");
            abstractC4985k4 = null;
        }
        abstractC4985k4.f53569L.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: M9.b
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i10) {
                DebugSettingsActivity.S4(this.f8850a, radioGroup, i10);
            }
        });
        AbstractC4985k abstractC4985k5 = this.binding;
        if (abstractC4985k5 == null) {
            C4448t.w("binding");
            abstractC4985k5 = null;
        }
        abstractC4985k5.f53595l0.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: M9.c
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i10) {
                DebugSettingsActivity.T4(this.f8851a, radioGroup, i10);
            }
        });
        AbstractC4985k abstractC4985k6 = this.binding;
        if (abstractC4985k6 == null) {
            C4448t.w("binding");
            abstractC4985k6 = null;
        }
        abstractC4985k6.f53580W.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: M9.d
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i10) {
                DebugSettingsActivity.U4(radioGroup, i10);
            }
        });
        AbstractC4985k abstractC4985k7 = this.binding;
        if (abstractC4985k7 == null) {
            C4448t.w("binding");
            abstractC4985k7 = null;
        }
        abstractC4985k7.f53601r0.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: M9.e
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i10) {
                DebugSettingsActivity.V4(radioGroup, i10);
            }
        });
        AbstractC4985k abstractC4985k8 = this.binding;
        if (abstractC4985k8 == null) {
            C4448t.w("binding");
            abstractC4985k8 = null;
        }
        abstractC4985k8.f53589f0.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: M9.f
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i10) {
                DebugSettingsActivity.W4(radioGroup, i10);
            }
        });
        AbstractC4985k abstractC4985k9 = this.binding;
        if (abstractC4985k9 == null) {
            C4448t.w("binding");
            abstractC4985k9 = null;
        }
        abstractC4985k9.f53585b0.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: M9.g
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i10) {
                DebugSettingsActivity.X4(radioGroup, i10);
            }
        });
        AbstractC4985k abstractC4985k10 = this.binding;
        if (abstractC4985k10 == null) {
            C4448t.w("binding");
            abstractC4985k10 = null;
        }
        TextView textView = abstractC4985k10.f53604u0;
        UserInfoRealmObject userInfoRealmObjectO = f3().getUserStore().b().getUserInfo();
        textView.setText(userInfoRealmObjectO != null ? userInfoRealmObjectO.Kn() : null);
        C4448t.c(textView);
        textView.setOnClickListener(new i(textView, this, textView));
        AbstractC4985k abstractC4985k11 = this.binding;
        if (abstractC4985k11 == null) {
            C4448t.w("binding");
            abstractC4985k11 = null;
        }
        TextView textView2 = abstractC4985k11.f53591h0;
        textView2.setText(jp.tokyodisneyresort.portalapp.ui.a.INSTANCE.b());
        C4448t.c(textView2);
        textView2.setOnClickListener(new f(textView2, this, textView2));
        AbstractC4985k abstractC4985k12 = this.binding;
        if (abstractC4985k12 == null) {
            C4448t.w("binding");
            abstractC4985k12 = null;
        }
        TextView textView3 = abstractC4985k12.f53561D;
        textView3.setText(p230r7.g.f51057a.j());
        C4448t.c(textView3);
        textView3.setOnClickListener(new g(textView3, this, textView3));
        AbstractC4985k abstractC4985k13 = this.binding;
        if (abstractC4985k13 == null) {
            C4448t.w("binding");
            abstractC4985k13 = null;
        }
        Button button = abstractC4985k13.f53560C;
        C4448t.c(button);
        button.setVisibility(s.T("prd", "dev", false, 2, null) ? 0 : 8);
        button.setOnClickListener(new h(button, this));
        AbstractC4985k abstractC4985k14 = this.binding;
        if (abstractC4985k14 == null) {
            C4448t.w("binding");
            abstractC4985k14 = null;
        }
        TextView brazeNotificationText = abstractC4985k14.f53558A;
        C4448t.e(brazeNotificationText, "brazeNotificationText");
        brazeNotificationText.setVisibility(s.T("prd", "dev", false, 2, null) ? 0 : 8);
        AbstractC4985k abstractC4985k15 = this.binding;
        if (abstractC4985k15 == null) {
            C4448t.w("binding");
            abstractC4985k15 = null;
        }
        Spinner spinner = abstractC4985k15.f53608z;
        C4448t.c(spinner);
        spinner.setVisibility(s.T("prd", "dev", false, 2, null) ? 0 : 8);
        ArrayList arrayListG = C4423q.g("NONE");
        Ea.a<C4372g.b> aVarB = C4372g.b.b();
        ArrayList arrayList = new ArrayList(C4423q.v(aVarB, 10));
        Iterator<C4372g.b> it = aVarB.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().name());
        }
        arrayListG.addAll(arrayList);
        spinner.setAdapter((SpinnerAdapter) new ArrayAdapter(this, R.layout.simple_spinner_item, C4423q.c1(arrayListG)));
        spinner.setOnItemSelectedListener(new d());
        AbstractC4985k abstractC4985k16 = this.binding;
        if (abstractC4985k16 == null) {
            C4448t.w("binding");
            abstractC4985k16 = null;
        }
        TextView brazeDeeplinkText = abstractC4985k16.f53607y;
        C4448t.e(brazeDeeplinkText, "brazeDeeplinkText");
        brazeDeeplinkText.setVisibility(s.T("prd", "dev", false, 2, null) ? 0 : 8);
        AbstractC4985k abstractC4985k17 = this.binding;
        if (abstractC4985k17 == null) {
            C4448t.w("binding");
            abstractC4985k17 = null;
        }
        Spinner spinner2 = abstractC4985k17.f53606x;
        C4448t.c(spinner2);
        spinner2.setVisibility(s.T("prd", "dev", false, 2, null) ? 0 : 8);
        ArrayList arrayListG2 = C4423q.g("NONE");
        Ea.a<C4372g.a> aVarB2 = C4372g.a.b();
        ArrayList arrayList2 = new ArrayList(C4423q.v(aVarB2, 10));
        Iterator<C4372g.a> it2 = aVarB2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(it2.next().name());
        }
        arrayListG2.addAll(arrayList2);
        spinner2.setAdapter((SpinnerAdapter) new ArrayAdapter(this, R.layout.simple_spinner_item, C4423q.c1(arrayListG2)));
        spinner2.setOnItemSelectedListener(new e());
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (Q4()) {
            return;
        }
        AbstractC4985k abstractC4985k = this.binding;
        if (abstractC4985k == null) {
            C4448t.w("binding");
            abstractC4985k = null;
        }
        abstractC4985k.f53575R.check(R$id.location_normal);
    }

    @Override // H8.p0, androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStart() {
        super.onStart();
        w4();
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStop() {
        super.onStop();
        y4();
    }

    /* JADX INFO: compiled from: DebugSettingsActivity.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J7\u0010\u000b\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/otherInformation/DebugSettingsActivity$d", "Landroid/widget/AdapterView$OnItemSelectedListener;", "Landroid/widget/AdapterView;", "parent", "Landroid/view/View;", "view", "", "position", "", "id", "Lza/G;", "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "onNothingSelected", "(Landroid/widget/AdapterView;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements AdapterView.OnItemSelectedListener {
        d() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
            DebugSettingsActivity debugSettingsActivity = DebugSettingsActivity.this;
            AbstractC4985k abstractC4985k = debugSettingsActivity.binding;
            if (abstractC4985k == null) {
                C4448t.w("binding");
                abstractC4985k = null;
            }
            debugSettingsActivity.Z4(abstractC4985k.f53608z.getSelectedItem().toString());
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> parent) {
        }
    }

    /* JADX INFO: compiled from: DebugSettingsActivity.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J7\u0010\u000b\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/otherInformation/DebugSettingsActivity$e", "Landroid/widget/AdapterView$OnItemSelectedListener;", "Landroid/widget/AdapterView;", "parent", "Landroid/view/View;", "view", "", "position", "", "id", "Lza/G;", "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "onNothingSelected", "(Landroid/widget/AdapterView;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e implements AdapterView.OnItemSelectedListener {
        e() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
            DebugSettingsActivity debugSettingsActivity = DebugSettingsActivity.this;
            AbstractC4985k abstractC4985k = debugSettingsActivity.binding;
            if (abstractC4985k == null) {
                C4448t.w("binding");
                abstractC4985k = null;
            }
            debugSettingsActivity.Y4(abstractC4985k.f53606x.getSelectedItem().toString());
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> parent) {
        }
    }
}
