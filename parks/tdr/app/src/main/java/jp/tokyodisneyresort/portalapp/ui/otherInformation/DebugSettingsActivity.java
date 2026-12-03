package jp.tokyodisneyresort.portalapp.ui.otherInformation;

import D8.LocationState;
import D8.User;
import I8.q0;
import Ka.l;
import U7.C1936n;
import U7.N;
import U7.q1;
import U7.y0;
import Ua.s;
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
import androidx.databinding.ViewDataBinding;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import jp.tokyodisneyresort.portalapp.flux.stores.DebugSettingsScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.news.BrazeRoutingActivity;
import jp.tokyodisneyresort.portalapp.ui.otherInformation.DebugSettingsActivity;
import jp.tokyodisneyresort.portalapp.utils.C1277e;
import jp.tokyodisneyresort.portalapp.utils.ShortMessage;
import jp.tokyodisneyresort.portalapp.utils.Z;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.q;
import p070x8.C1830s1;
import p070x8.C1853x;
import p070x8.o4;
import p079za.G;
import p079za.v;
import x7.k;

/* JADX INFO: compiled from: DebugSettingsActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 X2\u00020\u0001:\u0001YB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u0013\u0010\r\u001a\u00020\u0004*\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R.\u00101\u001a\b\u0012\u0004\u0012\u00020)0(8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b*\u0010+\u0012\u0004\b0\u0010\u0003\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00109\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R.\u0010?\u001a\b\u0012\u0004\u0012\u00020:0(8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b;\u0010+\u0012\u0004\b>\u0010\u0003\u001a\u0004\b<\u0010-\"\u0004\b=\u0010/R\"\u0010G\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010O\u001a\u00020H8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010W\u001a\u00020P8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010V¨\u0006Z"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/otherInformation/DebugSettingsActivity;", "LI8/q0;", "<init>", "()V", "Lza/G;", "R4", "", "brazeActionTypeString", "b5", "(Ljava/lang/String;)V", "actionTypeString", "a5", "Landroid/widget/TextView;", "M4", "(Landroid/widget/TextView;)V", "", "S4", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onStart", "onStop", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Lx7/k;", "F", "Lx7/k;", "binding", "Lx8/s1;", "G", "Lx8/s1;", "N4", "()Lx8/s1;", "setLocationActionCreator", "(Lx8/s1;)V", "locationActionCreator", "Lw8/q;", "LD8/u;", "H", "Lw8/q;", "O4", "()Lw8/q;", "setLocationDispatcher", "(Lw8/q;)V", "getLocationDispatcher$annotations", "locationDispatcher", "Lx8/o4;", "I", "Lx8/o4;", "P4", "()Lx8/o4;", "setUserActions", "(Lx8/o4;)V", "userActions", "LD8/O;", "J", "Q4", "setUserAsyncDispatcher", "getUserAsyncDispatcher$annotations", "userAsyncDispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/DebugSettingsScreenStore;", "V", "Ljp/tokyodisneyresort/portalapp/flux/stores/DebugSettingsScreenStore;", "getSharedStore", "()Ljp/tokyodisneyresort/portalapp/flux/stores/DebugSettingsScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/DebugSettingsScreenStore;)V", "sharedStore", "Lx8/x;", "W", "Lx8/x;", "getActionCreator", "()Lx8/x;", "setActionCreator", "(Lx8/x;)V", "actionCreator", "Lw8/d;", "X", "Lw8/d;", "getDispatcher", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Y", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class DebugSettingsActivity extends q0 {

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private k binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @a
    public C1830s1 locationActionCreator;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @a
    public q<LocationState> locationDispatcher;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @a
    public o4 userActions;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @a
    public q<User> userAsyncDispatcher;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    @a
    public DebugSettingsScreenStore sharedStore;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    @a
    public C1853x actionCreator;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    @a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.otherInformation.DebugSettingsActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DebugSettingsActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/otherInformation/DebugSettingsActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "a", "(Landroid/content/Context;)Landroid/content/Intent;", "", "CLIP_DATA_LABEL", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context) {
            C1346t.f(context, "context");
            return new Intent(context, (Class<?>) DebugSettingsActivity.class);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DebugSettingsActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;
        public static final /* synthetic */ int[] e;
        public static final /* synthetic */ int[] f;

        static {
            int[] iArr = new int[S8.a.values().length];
            try {
                iArr[S8.a.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[S8.a.TDL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[S8.a.TDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[S8.a.TDR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[S8.a.OUT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
            int[] iArr2 = new int[S8.c.values().length];
            try {
                iArr2[S8.c.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[S8.c.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[S8.c.CLOSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            b = iArr2;
            int[] iArr3 = new int[S8.b.values().length];
            try {
                iArr3[S8.b.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[S8.b.ENTRY_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[S8.b.TVC.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            c = iArr3;
            int[] iArr4 = new int[S8.d.values().length];
            try {
                iArr4[S8.d.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr4[S8.d.SHOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr4[S8.d.HIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            d = iArr4;
            int[] iArr5 = new int[C1277e.b.values().length];
            try {
                iArr5[C1277e.b.MESSAGE_DETAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr5[C1277e.b.WEB_VIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr5[C1277e.b.OPEN_BY_BROWSER.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr5[C1277e.b.WEB_VIEW_FOR_RESERVATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr5[C1277e.b.WEB_VIEW_DETAIL_TPS.ordinal()] = 5;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr5[C1277e.b.FACILITY_DETAIL_ATTRACTION.ordinal()] = 6;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr5[C1277e.b.FACILITY_DETAIL_ENTERTAINMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr5[C1277e.b.FACILITY_DETAIL_GREETING.ordinal()] = 8;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr5[C1277e.b.FACILITY_DETAIL_RESTAURANT.ordinal()] = 9;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr5[C1277e.b.FACILITY_DETAIL_SHOP.ordinal()] = 10;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr5[C1277e.b.WEB_VIEW_FACILITY_RESTAURANT.ordinal()] = 11;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr5[C1277e.b.PHOTO_LIST.ordinal()] = 12;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr5[C1277e.b.BRAZE_CONTENT_CARDS.ordinal()] = 13;
            } catch (NoSuchFieldError unused27) {
            }
            e = iArr5;
            int[] iArr6 = new int[C1277e.a.values().length];
            try {
                iArr6[C1277e.a.WEB_VIEW_TYPE_0.ordinal()] = 1;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr6[C1277e.a.WEB_VIEW_TYPE_1.ordinal()] = 2;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr6[C1277e.a.OPEN_BY_BROWSER.ordinal()] = 3;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr6[C1277e.a.WEB_VIEW_FOR_RESERVATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr6[C1277e.a.WEB_VIEW_DETAIL_TPS.ordinal()] = 5;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr6[C1277e.a.FACILITY_DETAIL_ATTRACTION.ordinal()] = 6;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr6[C1277e.a.FACILITY_DETAIL_ENTERTAINMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr6[C1277e.a.FACILITY_DETAIL_GREETING.ordinal()] = 8;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr6[C1277e.a.FACILITY_DETAIL_RESTAURANT.ordinal()] = 9;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr6[C1277e.a.FACILITY_DETAIL_SHOP.ordinal()] = 10;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr6[C1277e.a.WEB_VIEW_FACILITY_RESTAURANT.ordinal()] = 11;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr6[C1277e.a.PHOTO_LIST.ordinal()] = 12;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr6[C1277e.a.BRAZE_CONTENT_CARDS.ordinal()] = 13;
            } catch (NoSuchFieldError unused40) {
            }
            f = iArr6;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DebugSettingsActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ DebugSettingsActivity b;
        final /* synthetic */ TextView c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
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
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public f(View view, DebugSettingsActivity debugSettingsActivity, TextView textView) {
            this.a = view;
            this.b = debugSettingsActivity;
            this.c = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            DebugSettingsActivity debugSettingsActivity = this.b;
            C1346t.c(this.c);
            debugSettingsActivity.M4(this.c);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class g implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ DebugSettingsActivity b;
        final /* synthetic */ TextView c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ g b;

            public a(View view, g gVar) {
                this.a = view;
                this.b = gVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public g(View view, DebugSettingsActivity debugSettingsActivity, TextView textView) {
            this.a = view;
            this.b = debugSettingsActivity;
            this.c = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            DebugSettingsActivity debugSettingsActivity = this.b;
            C1346t.c(this.c);
            debugSettingsActivity.M4(this.c);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class h implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ DebugSettingsActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ h b;

            public a(View view, h hVar) {
                this.a = view;
                this.b = hVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public h(View view, DebugSettingsActivity debugSettingsActivity) {
            this.a = view;
            this.b = debugSettingsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            q.g(this.b.Q4(), new Ka.a[]{this.b.P4().m0(C1277e.a.v(new F7.a().a()))}, null, null, 6, null);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class i implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ DebugSettingsActivity b;
        final /* synthetic */ TextView c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ i b;

            public a(View view, i iVar) {
                this.a = view;
                this.b = iVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public i(View view, DebugSettingsActivity debugSettingsActivity, TextView textView) {
            this.a = view;
            this.b = debugSettingsActivity;
            this.c = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            DebugSettingsActivity debugSettingsActivity = this.b;
            C1346t.c(this.c);
            debugSettingsActivity.M4(this.c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void M4(TextView textView) {
        CharSequence text = textView.getText();
        C1346t.e(text, "getText(...)");
        if (text.length() > 0) {
            Object systemService = getSystemService("clipboard");
            C1346t.d(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("label", textView.getText()));
            ShortMessage.Companion companion = ShortMessage.INSTANCE;
            ViewDataBinding viewDataBinding = this.binding;
            if (viewDataBinding == null) {
                C1346t.w("binding");
                viewDataBinding = null;
            }
            View viewO = viewDataBinding.o();
            C1346t.e(viewO, "getRoot(...)");
            ShortMessage.Companion.d(companion, viewO, R.string.label_debug_setting_copy_message, -1, 0, 8, null).Q();
        }
    }

    private final void R4() {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        S8.e eVar = S8.e.a;
        int i7 = b.a[eVar.b().ordinal()];
        if (i7 == 1) {
            i2 = R.id.location_normal;
        } else if (i7 == 2) {
            i2 = R.id.location_land;
        } else if (i7 == 3) {
            i2 = R.id.location_sea;
        } else if (i7 == 4) {
            i2 = R.id.location_out_park;
        } else {
            if (i7 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = R.id.location_out_range;
        }
        k kVar = this.binding;
        k kVar2 = null;
        if (kVar == null) {
            C1346t.w("binding");
            kVar = null;
        }
        kVar.R.check(i2);
        S8.c cVarA = eVar.a();
        int[] iArr = b.b;
        int i8 = iArr[cVarA.ordinal()];
        if (i8 == 1) {
            i3 = R.id.land_normal;
        } else if (i8 == 2) {
            i3 = R.id.land_open;
        } else {
            if (i8 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i3 = R.id.land_close;
        }
        k kVar3 = this.binding;
        if (kVar3 == null) {
            C1346t.w("binding");
            kVar3 = null;
        }
        kVar3.L.check(i3);
        int i10 = iArr[eVar.f().ordinal()];
        if (i10 == 1) {
            i4 = R.id.sea_normal;
        } else if (i10 == 2) {
            i4 = R.id.sea_open;
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i4 = R.id.sea_close;
        }
        k kVar4 = this.binding;
        if (kVar4 == null) {
            C1346t.w("binding");
            kVar4 = null;
        }
        kVar4.l0.check(i4);
        int i11 = b.c[eVar.c().ordinal()];
        if (i11 == 1) {
            i5 = R.id.maintenance_normal;
        } else if (i11 == 2) {
            i5 = R.id.maintenance_entry_request_disable;
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i5 = R.id.maintenance_tvc_disable;
        }
        k kVar5 = this.binding;
        if (kVar5 == null) {
            C1346t.w("binding");
            kVar5 = null;
        }
        kVar5.W.check(i5);
        int i12 = b.d[eVar.g().ordinal()];
        if (i12 == 1) {
            i6 = R.id.tps_normal;
        } else if (i12 == 2) {
            i6 = R.id.tps_show;
        } else {
            if (i12 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i6 = R.id.tps_hide;
        }
        k kVar6 = this.binding;
        if (kVar6 == null) {
            C1346t.w("binding");
            kVar6 = null;
        }
        kVar6.r0.check(i6);
        int i13 = eVar.e() ? R.id.photo_disability_enable : R.id.photo_disability_disable;
        k kVar7 = this.binding;
        if (kVar7 == null) {
            C1346t.w("binding");
            kVar7 = null;
        }
        kVar7.f0.check(i13);
        int i14 = eVar.d() ? R.id.photo_confirm_disability_enable : R.id.photo_confirm_disability_disable;
        k kVar8 = this.binding;
        if (kVar8 == null) {
            C1346t.w("binding");
        } else {
            kVar2 = kVar8;
        }
        kVar2.b0.check(i14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean S4() {
        Object systemService = getSystemService("location");
        LocationManager locationManager = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        if (locationManager == null) {
            return false;
        }
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T4(DebugSettingsActivity debugSettingsActivity, RadioGroup radioGroup, int i2) {
        C1346t.f(radioGroup, "<unused var>");
        if (i2 == R.id.location_normal) {
            S8.e.a.j(S8.a.NORMAL);
            return;
        }
        if (i2 == R.id.location_land) {
            q.g(debugSettingsActivity.O4(), new Ka.a[]{debugSettingsActivity.N4().n(N.e(O7.N.b))}, null, null, 6, null);
            S8.e.a.j(S8.a.TDL);
            return;
        }
        if (i2 == R.id.location_sea) {
            q.g(debugSettingsActivity.O4(), new Ka.a[]{debugSettingsActivity.N4().n(N.e(O7.N.c))}, null, null, 6, null);
            S8.e.a.j(S8.a.TDS);
        } else if (i2 == R.id.location_out_park) {
            q.g(debugSettingsActivity.O4(), new Ka.a[]{debugSettingsActivity.N4().n(N.e(O7.N.b))}, null, null, 6, null);
            S8.e.a.j(S8.a.TDR);
        } else if (i2 == R.id.location_out_range) {
            q.g(debugSettingsActivity.O4(), new Ka.a[]{debugSettingsActivity.N4().n(new LatLng(0.0d, 0.0d))}, null, null, 6, null);
            S8.e.a.j(S8.a.OUT);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U4(DebugSettingsActivity debugSettingsActivity, RadioGroup radioGroup, int i2) {
        C1346t.f(radioGroup, "<unused var>");
        if (i2 == R.id.land_normal) {
            S8.e.a.i(S8.c.NORMAL);
        } else if (i2 == R.id.land_open) {
            S8.e.a.i(S8.c.OPEN);
        } else if (i2 == R.id.land_close) {
            S8.e.a.i(S8.c.CLOSE);
        }
        q.g(debugSettingsActivity.O4(), new Ka.a[]{debugSettingsActivity.N4().g()}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V4(DebugSettingsActivity debugSettingsActivity, RadioGroup radioGroup, int i2) {
        C1346t.f(radioGroup, "<unused var>");
        if (i2 == R.id.sea_normal) {
            S8.e.a.n(S8.c.NORMAL);
        } else if (i2 == R.id.sea_open) {
            S8.e.a.n(S8.c.OPEN);
        } else if (i2 == R.id.sea_close) {
            S8.e.a.n(S8.c.CLOSE);
        }
        q.g(debugSettingsActivity.O4(), new Ka.a[]{debugSettingsActivity.N4().g()}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W4(RadioGroup radioGroup, int i2) {
        C1346t.f(radioGroup, "<unused var>");
        if (i2 == R.id.maintenance_normal) {
            S8.e.a.k(S8.b.NORMAL);
        } else if (i2 == R.id.maintenance_entry_request_disable) {
            S8.e.a.k(S8.b.ENTRY_REQUEST);
        } else if (i2 == R.id.maintenance_tvc_disable) {
            S8.e.a.k(S8.b.TVC);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X4(RadioGroup radioGroup, int i2) {
        C1346t.f(radioGroup, "<unused var>");
        if (i2 == R.id.tps_normal) {
            S8.e.a.o(S8.d.NORMAL);
        } else if (i2 == R.id.tps_show) {
            S8.e.a.o(S8.d.SHOW);
        } else if (i2 == R.id.tps_hide) {
            S8.e.a.o(S8.d.HIDE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y4(RadioGroup radioGroup, int i2) {
        C1346t.f(radioGroup, "<unused var>");
        if (i2 == R.id.photo_disability_enable) {
            S8.e.a.m(true);
        } else if (i2 == R.id.photo_disability_disable) {
            S8.e.a.m(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z4(RadioGroup radioGroup, int i2) {
        C1346t.f(radioGroup, "<unused var>");
        if (i2 == R.id.photo_confirm_disability_enable) {
            S8.e.a.l(true);
        } else if (i2 == R.id.photo_confirm_disability_disable) {
            S8.e.a.l(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a5(String actionTypeString) {
        C1277e.a next;
        v vVar;
        Iterator<C1277e.a> it = C1277e.a.b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C1346t.a(next.name(), actionTypeString));
        C1277e.a aVar = next;
        if (aVar == null) {
            return;
        }
        Z7.g loginSession = ((User) g3().getUserStore().b()).getLoginSession();
        if (loginSession != null && !loginSession.f()) {
            C1936n.J(this, "Please login.", 0, 2, null);
            return;
        }
        switch (b.f[aVar.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                vVar = new v("アプリ内WebView", "アプリ内WebView本文", "https://www.tokyodisneyresort.jp/topics/tdrapp.html");
                break;
            case 3:
                vVar = new v("外部ブラウザ", "外部ブラウザ本文", "https://www.tokyodisneyresort.jp/topics/tdrapp.html");
                break;
            case 4:
                vVar = new v("予約サイト(WebView)", "予約サイト本文", y0.a(O7.y0.c));
                break;
            case 5:
                vVar = new v("TPS 商品詳細(WebView)", "TPS 商品詳細本文", "https://api-portal.tokyodisneyresort.jp/public/test-external/tps/landing.html");
                break;
            case 6:
                vVar = new v("アトラクション施設詳細画面", "アトラクション施設詳細本文", "151");
                break;
            case 7:
                vVar = new v("パレード・ショー施設詳細画面", "パレード・ショー施設詳細本文", "205");
                break;
            case 8:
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
        C1346t.e(string, "toString(...)");
        UserInfoRealmObject userInfo = ((User) g3().getUserStore().b()).getUserInfo();
        startActivity(BrazeRoutingActivity.INSTANCE.a(this, new jp.tokyodisneyresort.portalapp.ui.news.a.BrazeDeepLink(string, userInfo != null ? userInfo.en() : null, new Date(), str, str2, false, str3, aVar, "", "", 32, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b5(String brazeActionTypeString) {
        C1277e.b next;
        v vVar;
        Iterator<C1277e.b> it = C1277e.b.b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C1346t.a(next.name(), brazeActionTypeString));
        C1277e.b bVar = next;
        if (bVar == null) {
            return;
        }
        Z7.g loginSession = ((User) g3().getUserStore().b()).getLoginSession();
        if (loginSession != null && !loginSession.f()) {
            C1936n.J(this, "Please login.", 0, 2, null);
            return;
        }
        switch (b.e[bVar.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                vVar = new v("メッセージ詳細画面", "お知らせ本文", "");
                break;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                vVar = new v("アプリ内WebView", "アプリ内WebView本文", "https://www.tokyodisneyresort.jp/topics/tdrapp.html");
                break;
            case 3:
                vVar = new v("外部ブラウザ", "外部ブラウザ本文", "https://www.tokyodisneyresort.jp/topics/tdrapp.html");
                break;
            case 4:
                vVar = new v("予約サイト(WebView)", "予約サイト本文", y0.a(O7.y0.c));
                break;
            case 5:
                vVar = new v("TPS 商品詳細(WebView)", "TPS 商品詳細本文", "https://api-portal.tokyodisneyresort.jp/public/test-external/tps/landing.html");
                break;
            case 6:
                vVar = new v("アトラクション施設詳細画面", "アトラクション施設詳細本文", "151");
                break;
            case 7:
                vVar = new v("パレード・ショー施設詳細画面", "パレード・ショー施設詳細本文", "205");
                break;
            case 8:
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
        C1346t.e(string, "toString(...)");
        UserInfoRealmObject userInfo = ((User) g3().getUserStore().b()).getUserInfo();
        startActivity(BrazeRoutingActivity.INSTANCE.a(this, new jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry(string, userInfo != null ? userInfo.en() : null, new Date(), str, str2, false, str3, bVar, 32, null)));
    }

    public final C1830s1 N4() {
        C1830s1 c1830s1 = this.locationActionCreator;
        if (c1830s1 != null) {
            return c1830s1;
        }
        C1346t.w("locationActionCreator");
        return null;
    }

    public final q<LocationState> O4() {
        q<LocationState> qVar = this.locationDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("locationDispatcher");
        return null;
    }

    public final o4 P4() {
        o4 o4Var = this.userActions;
        if (o4Var != null) {
            return o4Var;
        }
        C1346t.w("userActions");
        return null;
    }

    public final q<User> Q4() {
        q<User> qVar = this.userAsyncDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("userAsyncDispatcher");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        k kVar = this.binding;
        if (kVar == null) {
            C1346t.w("binding");
            kVar = null;
        }
        ConstraintLayout container = kVar.B;
        C1346t.e(container, "container");
        return container;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        d7.a.a(this);
        ViewDataBinding viewDataBindingD = k.D(getLayoutInflater());
        this.binding = viewDataBindingD;
        if (viewDataBindingD == null) {
            C1346t.w("binding");
            viewDataBindingD = null;
        }
        setContentView(viewDataBindingD.o());
        k kVar = this.binding;
        if (kVar == null) {
            C1346t.w("binding");
            kVar = null;
        }
        OlcToolbar toolbar = kVar.o0;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new c());
        R4();
        k kVar2 = this.binding;
        if (kVar2 == null) {
            C1346t.w("binding");
            kVar2 = null;
        }
        kVar2.F.setText(getString(R.string.label_debug_setting_environment));
        k kVar3 = this.binding;
        if (kVar3 == null) {
            C1346t.w("binding");
            kVar3 = null;
        }
        kVar3.R.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: N9.a
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i2) {
                DebugSettingsActivity.T4(this.a, radioGroup, i2);
            }
        });
        k kVar4 = this.binding;
        if (kVar4 == null) {
            C1346t.w("binding");
            kVar4 = null;
        }
        kVar4.L.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: N9.b
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i2) {
                DebugSettingsActivity.U4(this.a, radioGroup, i2);
            }
        });
        k kVar5 = this.binding;
        if (kVar5 == null) {
            C1346t.w("binding");
            kVar5 = null;
        }
        kVar5.l0.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: N9.c
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i2) {
                DebugSettingsActivity.V4(this.a, radioGroup, i2);
            }
        });
        k kVar6 = this.binding;
        if (kVar6 == null) {
            C1346t.w("binding");
            kVar6 = null;
        }
        kVar6.W.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: N9.d
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i2) {
                DebugSettingsActivity.W4(radioGroup, i2);
            }
        });
        k kVar7 = this.binding;
        if (kVar7 == null) {
            C1346t.w("binding");
            kVar7 = null;
        }
        kVar7.r0.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: N9.e
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i2) {
                DebugSettingsActivity.X4(radioGroup, i2);
            }
        });
        k kVar8 = this.binding;
        if (kVar8 == null) {
            C1346t.w("binding");
            kVar8 = null;
        }
        kVar8.f0.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: N9.f
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i2) {
                DebugSettingsActivity.Y4(radioGroup, i2);
            }
        });
        k kVar9 = this.binding;
        if (kVar9 == null) {
            C1346t.w("binding");
            kVar9 = null;
        }
        kVar9.b0.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: N9.g
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i2) {
                DebugSettingsActivity.Z4(radioGroup, i2);
            }
        });
        k kVar10 = this.binding;
        if (kVar10 == null) {
            C1346t.w("binding");
            kVar10 = null;
        }
        TextView textView = kVar10.u0;
        UserInfoRealmObject userInfo = ((User) g3().getUserStore().b()).getUserInfo();
        textView.setText(userInfo != null ? userInfo.en() : null);
        C1346t.c(textView);
        textView.setOnClickListener(new i(textView, this, textView));
        k kVar11 = this.binding;
        if (kVar11 == null) {
            C1346t.w("binding");
            kVar11 = null;
        }
        TextView textView2 = kVar11.h0;
        textView2.setText(jp.tokyodisneyresort.portalapp.ui.a.INSTANCE.b());
        C1346t.c(textView2);
        textView2.setOnClickListener(new f(textView2, this, textView2));
        k kVar12 = this.binding;
        if (kVar12 == null) {
            C1346t.w("binding");
            kVar12 = null;
        }
        TextView textView3 = kVar12.D;
        textView3.setText(v7.f.a.j());
        C1346t.c(textView3);
        textView3.setOnClickListener(new g(textView3, this, textView3));
        k kVar13 = this.binding;
        if (kVar13 == null) {
            C1346t.w("binding");
            kVar13 = null;
        }
        Button button = kVar13.C;
        C1346t.c(button);
        button.setVisibility(s.T("prd", "dev", false, 2, null) ? 0 : 8);
        button.setOnClickListener(new h(button, this));
        k kVar14 = this.binding;
        if (kVar14 == null) {
            C1346t.w("binding");
            kVar14 = null;
        }
        TextView brazeNotificationText = kVar14.A;
        C1346t.e(brazeNotificationText, "brazeNotificationText");
        brazeNotificationText.setVisibility(s.T("prd", "dev", false, 2, null) ? 0 : 8);
        k kVar15 = this.binding;
        if (kVar15 == null) {
            C1346t.w("binding");
            kVar15 = null;
        }
        Spinner spinner = kVar15.z;
        C1346t.c(spinner);
        spinner.setVisibility(s.T("prd", "dev", false, 2, null) ? 0 : 8);
        ArrayList arrayListG = C1321q.g("NONE");
        Ea.a<C1277e.b> aVarB = C1277e.b.b();
        ArrayList arrayList = new ArrayList(C1321q.v(aVarB, 10));
        Iterator<C1277e.b> it = aVarB.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().name());
        }
        arrayListG.addAll(arrayList);
        spinner.setAdapter((SpinnerAdapter) new ArrayAdapter((Context) this, android.R.layout.simple_spinner_item, C1321q.c1(arrayListG)));
        spinner.setOnItemSelectedListener(new d());
        k kVar16 = this.binding;
        if (kVar16 == null) {
            C1346t.w("binding");
            kVar16 = null;
        }
        TextView brazeDeeplinkText = kVar16.y;
        C1346t.e(brazeDeeplinkText, "brazeDeeplinkText");
        brazeDeeplinkText.setVisibility(s.T("prd", "dev", false, 2, null) ? 0 : 8);
        k kVar17 = this.binding;
        if (kVar17 == null) {
            C1346t.w("binding");
            kVar17 = null;
        }
        Spinner spinner2 = kVar17.x;
        C1346t.c(spinner2);
        spinner2.setVisibility(s.T("prd", "dev", false, 2, null) ? 0 : 8);
        ArrayList arrayListG2 = C1321q.g("NONE");
        Ea.a<C1277e.a> aVarB2 = C1277e.a.b();
        ArrayList arrayList2 = new ArrayList(C1321q.v(aVarB2, 10));
        Iterator<C1277e.a> it2 = aVarB2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(it2.next().name());
        }
        arrayListG2.addAll(arrayList2);
        spinner2.setAdapter((SpinnerAdapter) new ArrayAdapter((Context) this, android.R.layout.simple_spinner_item, C1321q.c1(arrayListG2)));
        spinner2.setOnItemSelectedListener(new e());
    }

    @Override // I8.q0
    protected void onResume() {
        super.onResume();
        if (S4()) {
            return;
        }
        k kVar = this.binding;
        if (kVar == null) {
            C1346t.w("binding");
            kVar = null;
        }
        kVar.R.check(R.id.location_normal);
    }

    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        y4();
    }

    protected void onStop() {
        super.onStop();
        A4();
    }

    /* JADX INFO: compiled from: DebugSettingsActivity.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J7\u0010\u000b\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/otherInformation/DebugSettingsActivity$d", "Landroid/widget/AdapterView$OnItemSelectedListener;", "Landroid/widget/AdapterView;", "parent", "Landroid/view/View;", "view", "", "position", "", "id", "Lza/G;", "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "onNothingSelected", "(Landroid/widget/AdapterView;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements AdapterView.OnItemSelectedListener {
        d() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
            DebugSettingsActivity debugSettingsActivity = DebugSettingsActivity.this;
            k kVar = debugSettingsActivity.binding;
            if (kVar == null) {
                C1346t.w("binding");
                kVar = null;
            }
            debugSettingsActivity.b5(kVar.z.getSelectedItem().toString());
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> parent) {
        }
    }

    /* JADX INFO: compiled from: DebugSettingsActivity.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J7\u0010\u000b\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/otherInformation/DebugSettingsActivity$e", "Landroid/widget/AdapterView$OnItemSelectedListener;", "Landroid/widget/AdapterView;", "parent", "Landroid/view/View;", "view", "", "position", "", "id", "Lza/G;", "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "onNothingSelected", "(Landroid/widget/AdapterView;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements AdapterView.OnItemSelectedListener {
        e() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
            DebugSettingsActivity debugSettingsActivity = DebugSettingsActivity.this;
            k kVar = debugSettingsActivity.binding;
            if (kVar == null) {
                C1346t.w("binding");
                kVar = null;
            }
            debugSettingsActivity.a5(kVar.x.getSelectedItem().toString());
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> parent) {
        }
    }
}
