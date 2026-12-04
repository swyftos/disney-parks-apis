package jp.tokyodisneyresort.portalapp.ui.onlinecheckin;

import D9.AssignFragmentArgs;
import F9.AttentionFragmentArgs;
import G9.CheckInFragmentArgs;
import I8.q0;
import I9.OnlineCheckInGuideFragmentArgs;
import K9.SmartKeyFragmentArgs;
import Ka.l;
import L9.OnlineCheckInNoticeFragmentArgs;
import O1.m;
import O1.r;
import O1.s;
import O7.C;
import O7.G;
import O7.v;
import U7.C1913Y0;
import U7.C1960z0;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import dagger.android.DispatchingAndroidInjector;
import io.realm.F;
import io.realm.M;
import io.realm.f0;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.LocationType;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInActivity;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.assign.AssignFragment;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.MinimumAttendFragment;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attention.AttentionFragment;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.checkin.CheckInFragment;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.guide.OnlineCheckInGuideFragment;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.information.OnlineCheckInInformationFragment;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.key.SmartKeyFragment;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.notice.OnlineCheckInNoticeFragment;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.unlocktutorial.UnLockTutorialFragment;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.use.HowToUseOnlineCheckInFragment;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.z0;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.O;
import p066w8.ActionCreate;
import p066w8.d;
import p070x8.X2;

/* JADX INFO: compiled from: OnlineCheckInActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 T2\u00020\u00012\u00020\u0002:\u0001UB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0010\u0010\u0004J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0016¢\u0006\u0004\b!\u0010\"R(\u0010*\u001a\b\u0012\u0004\u0012\u00020 0#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u001c\u0010K\u001a\b\u0012\u0004\u0012\u00020H0G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010S\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010R¨\u0006V"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/OnlineCheckInActivity;", "LI8/q0;", "Ld7/b;", "<init>", "()V", "LO7/v;", "hotelCode", "Lza/G;", "R4", "(LO7/v;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "onDestroy", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "", "requestCode", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "finish", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Ldagger/android/a;", "", "f", "()Ldagger/android/a;", "Ldagger/android/DispatchingAndroidInjector;", "F", "Ldagger/android/DispatchingAndroidInjector;", "I4", "()Ldagger/android/DispatchingAndroidInjector;", "setDispatchingAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "dispatchingAndroidInjector", "Lw8/d;", "G", "Lw8/d;", "H4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "H", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "K4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;)V", "sharedStore", "Lx8/X2;", "I", "Lx8/X2;", "J4", "()Lx8/X2;", "setSharedActionCreator", "(Lx8/X2;)V", "sharedActionCreator", "Lio/realm/M;", "J", "Lio/realm/M;", "realm", "Lio/realm/f0;", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "V", "Lio/realm/f0;", "realmResult", "", "W", "Ljava/lang/String;", "id", "Landroidx/fragment/app/FragmentManager$k;", "X", "Landroidx/fragment/app/FragmentManager$k;", "fragmentCallbacks", "Y", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class OnlineCheckInActivity extends q0 implements d7.b {

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @a
    public DispatchingAndroidInjector<Object> dispatchingAndroidInjector;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @a
    public d dispatcher;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @a
    public OnlineCheckInScreenStore sharedStore;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @a
    public X2 sharedActionCreator;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private M realm;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private f0<SmartKeyRealmObject> realmResult;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private String id;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private FragmentManager.k fragmentCallbacks;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OnlineCheckInActivity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/OnlineCheckInActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "id", "Ljava/util/Date;", "selectedDate", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Date;)Landroid/content/Intent;", "KEY_ID", "Ljava/lang/String;", "SELECTED_DATE", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context, String id, Date selectedDate) {
            C1346t.f(context, "context");
            C1346t.f(id, "id");
            Intent intent = new Intent(context, (Class<?>) OnlineCheckInActivity.class);
            intent.addFlags(536870912);
            intent.putExtra("key_id", id);
            intent.putExtra("selected_date", selectedDate);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: OnlineCheckInActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[G.values().length];
            try {
                iArr[G.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[G.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[G.e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[G.d.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[G.f.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[G.j.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[G.k.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[G.i.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[G.g.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[G.h.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: OnlineCheckInActivity.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/OnlineCheckInActivity$c", "Landroidx/fragment/app/FragmentManager$k;", "Landroidx/fragment/app/FragmentManager;", "fm", "Landroidx/fragment/app/Fragment;", "f", "Landroid/view/View;", "v", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "m", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/view/View;Landroid/os/Bundle;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c extends FragmentManager.k {
        final /* synthetic */ v b;

        c(v vVar) {
            this.b = vVar;
        }

        public void m(FragmentManager fm, Fragment f, View v, Bundle savedInstanceState) {
            String str;
            C c;
            C1346t.f(fm, "fm");
            C1346t.f(f, "f");
            C1346t.f(v, "v");
            super.m(fm, f, v, savedInstanceState);
            if (f instanceof AssignFragment) {
                str = "OnlineCheckIn_Before_CheckIn_";
            } else if (f instanceof HowToUseOnlineCheckInFragment) {
                str = "OnlineCheckIn_HowToUse_";
            } else if (f instanceof CheckInFragment) {
                str = "OnlineCheckIn_CheckIn_";
            } else if (f instanceof OnlineCheckInInformationFragment) {
                str = "OnlineCheckIn_Information_";
            } else {
                if (f instanceof OnlineCheckInGuideFragment) {
                    OnlineCheckInGuideFragmentArgs.Companion companion = OnlineCheckInGuideFragmentArgs.INSTANCE;
                    Bundle bundleRequireArguments = f.requireArguments();
                    C1346t.e(bundleRequireArguments, "requireArguments(...)");
                    OnlineCheckInGuideFragmentArgs onlineCheckInGuideFragmentArgsA = companion.a(bundleRequireArguments);
                    LocationType locationType = onlineCheckInGuideFragmentArgsA.getLocationType();
                    if (locationType == G.d) {
                        str = "OnlineCheckIn_CheckIn_Tutorial_";
                    } else {
                        if (locationType != LocationType.c) {
                            C guideCode = onlineCheckInGuideFragmentArgsA.getGuideCode();
                            c = guideCode instanceof C ? guideCode : null;
                            if (c != null) {
                                OnlineCheckInActivity.this.X2().M0(c);
                                return;
                            }
                            return;
                        }
                        str = "OnlineCheckIn_Unlock_Tutorial_";
                    }
                } else {
                    if (f instanceof SmartKeyFragment) {
                        return;
                    }
                    if (f instanceof OnlineCheckInNoticeFragment) {
                        OnlineCheckInNoticeFragmentArgs.Companion companion2 = OnlineCheckInNoticeFragmentArgs.INSTANCE;
                        Bundle bundleRequireArguments2 = f.requireArguments();
                        C1346t.e(bundleRequireArguments2, "requireArguments(...)");
                        C cValueOf = Integer.valueOf(companion2.a(bundleRequireArguments2).getNoticeId());
                        c = cValueOf.intValue() != -1 ? cValueOf : null;
                        if (c != null) {
                            OnlineCheckInActivity.this.X2().T0(c.intValue());
                            return;
                        }
                        return;
                    }
                    if (f instanceof UnLockTutorialFragment) {
                        OnlineCheckInActivity.this.X2().M0(C.g);
                        return;
                    }
                    if (f instanceof MinimumAttendFragment) {
                        str = "OnlineCheckIn_MinimumAttend_";
                    } else {
                        if (!(f instanceof AttentionFragment)) {
                            if ((f instanceof jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.c) || (f instanceof jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.d)) {
                                return;
                            }
                            String str2 = "Unexpected fragment type: " + f.getClass().getSimpleName();
                            String simpleName = O.b(c.class).getSimpleName();
                            if (str2 == null) {
                                str2 = "Attempted to call method warning().";
                            }
                            com.google.firebase.crashlytics.a.a().d(new Exception(simpleName + " - " + str2));
                            return;
                        }
                        str = "OnlineCheckIn_Attention_";
                    }
                }
            }
            OnlineCheckInActivity.this.X2().U0(str, this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G L4(OnlineCheckInActivity onlineCheckInActivity, s sVar, m mVar, Date date, SmartKeyRealmObject smartKeyRealmObject) {
        onlineCheckInActivity.R4(smartKeyRealmObject != null ? smartKeyRealmObject.hn() : null);
        G gOn = smartKeyRealmObject != null ? smartKeyRealmObject.on() : null;
        switch (gOn == null ? -1 : b.a[gOn.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                if (smartKeyRealmObject.Zm()) {
                    sVar.V(R.id.assignFragment);
                    mVar.i0(sVar, new AssignFragmentArgs(smartKeyRealmObject.getId(), date).c());
                }
                break;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
            case 3:
                sVar.V(R.id.checkInFragment);
                mVar.i0(sVar, new CheckInFragmentArgs(smartKeyRealmObject.getId(), date).c());
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                sVar.V(R.id.smartKeyFragment);
                mVar.i0(sVar, new SmartKeyFragmentArgs(smartKeyRealmObject.getId(), date, false, 4, null).d());
                break;
            case 9:
            case 10:
                sVar.V(R.id.attentionFragment);
                mVar.i0(sVar, new AttentionFragmentArgs(smartKeyRealmObject.getId()).b());
                break;
            default:
                onlineCheckInActivity.getOnBackPressedDispatcher().l();
                break;
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G M4(final OnlineCheckInActivity onlineCheckInActivity, final B8.b it) {
        C1346t.f(it, "it");
        r rVarB = U7.a.a(onlineCheckInActivity, R.id.nav_host_fragment).B();
        Integer numValueOf = rVarB != null ? Integer.valueOf(rVarB.t()) : null;
        int i = R.id.assignFragment;
        if (numValueOf == null || numValueOf.intValue() != i) {
            int i2 = R.id.checkInFragment;
            if (numValueOf == null || numValueOf.intValue() != i2) {
                int i3 = R.id.smartKeyFragment;
                if (numValueOf == null || numValueOf.intValue() != i3) {
                    K.s(onlineCheckInActivity, it.getError(), new Ka.a() { // from class: C9.f
                        @Override // Ka.a
                        public final Object invoke() {
                            return OnlineCheckInActivity.O4();
                        }
                    }, new Ka.a() { // from class: C9.e
                        @Override // Ka.a
                        public final Object invoke() {
                            return OnlineCheckInActivity.N4(this.a, it);
                        }
                    }, null, null, false, 48, null);
                }
            }
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G N4(OnlineCheckInActivity onlineCheckInActivity, B8.b bVar) {
        d dVarH4 = onlineCheckInActivity.H4();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarH4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G O4() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void P4(OnlineCheckInActivity onlineCheckInActivity, f0 f0Var, F f) {
        Object next;
        G gOn;
        C1346t.c(f0Var);
        Iterator it = f0Var.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C1346t.a(((SmartKeyRealmObject) next).getId(), onlineCheckInActivity.id));
        SmartKeyRealmObject smartKeyRealmObject = (SmartKeyRealmObject) next;
        if ((smartKeyRealmObject == null || (gOn = smartKeyRealmObject.on()) == null) ? false : C1913Y0.C(gOn)) {
            O1.a.a(onlineCheckInActivity, R.id.nav_host_fragment).M(R.id.action_to_attentionFragment, new AttentionFragmentArgs(onlineCheckInActivity.id).b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q4(OnlineCheckInActivity onlineCheckInActivity, m mVar, r rVar, Bundle bundle) {
        C1346t.f(mVar, "<unused var>");
        C1346t.f(rVar, "<unused var>");
        onlineCheckInActivity.d3().c();
    }

    private final void R4(v hotelCode) {
        FragmentManager.k kVar = this.fragmentCallbacks;
        if (kVar != null) {
            getSupportFragmentManager().G1(kVar);
        }
        c cVar = new c(hotelCode);
        getSupportFragmentManager().k1(cVar, true);
        this.fragmentCallbacks = cVar;
    }

    public final d H4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final DispatchingAndroidInjector<Object> I4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.dispatchingAndroidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C1346t.w("dispatchingAndroidInjector");
        return null;
    }

    public final X2 J4() {
        X2 x2 = this.sharedActionCreator;
        if (x2 != null) {
            return x2;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final OnlineCheckInScreenStore K4() {
        OnlineCheckInScreenStore onlineCheckInScreenStore = this.sharedStore;
        if (onlineCheckInScreenStore != null) {
            return onlineCheckInScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        return findViewById(R.id.container);
    }

    public dagger.android.a<Object> f() {
        return I4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        U7.a.d(this);
    }

    @Override // I8.q0
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Fragment fragmentM0 = getSupportFragmentManager().m0(R.id.nav_host_fragment);
        if (fragmentM0 != null) {
            SmartKeyFragment smartKeyFragment = (Fragment) fragmentM0.getChildFragmentManager().B0().get(0);
            SmartKeyFragment smartKeyFragment2 = smartKeyFragment instanceof SmartKeyFragment ? smartKeyFragment : null;
            if (smartKeyFragment2 != null) {
                smartKeyFragment2.onActivityResult(requestCode, resultCode, data);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_online_check_in);
        U7.a.e(this);
        this.id = getIntent().getStringExtra("key_id");
        Serializable serializableExtra = getIntent().getSerializableExtra("selected_date");
        M m = null;
        final Date date = serializableExtra instanceof Date ? (Date) serializableExtra : null;
        final m mVarA = U7.a.a(this, R.id.nav_host_fragment);
        final s sVarB = mVarA.F().b(R.navigation.nav_graph_online_checkin);
        C1960z0.B(K4().Z(), this, new l() { // from class: C9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OnlineCheckInActivity.L4(this.a, sVarB, mVarA, date, (SmartKeyRealmObject) obj);
            }
        });
        C1960z0.z(K4().a(), this, new l() { // from class: C9.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OnlineCheckInActivity.M4(this.a, (B8.b) obj);
            }
        });
        M mC = z0.a.c();
        this.realm = mC;
        if (mC == null) {
            C1346t.w("realm");
        } else {
            m = mC;
        }
        f0<SmartKeyRealmObject> f0VarW = m.x1(SmartKeyRealmObject.class).w();
        f0VarW.g(new io.realm.G() { // from class: C9.c
            public final void a(Object obj, F f) {
                OnlineCheckInActivity.P4(this.a, (f0) obj, f);
            }
        });
        this.realmResult = f0VarW;
        String str = this.id;
        if (str != null) {
            d.c(H4(), new ActionCreate[]{J4().m(str)}, null, null, 6, null);
        }
        mVarA.p(new m.c() { // from class: C9.d
            public final void a(O1.m mVar, O1.r rVar, Bundle bundle) {
                OnlineCheckInActivity.Q4(this.a, mVar, rVar, bundle);
            }
        });
    }

    protected void onDestroy() {
        f0<SmartKeyRealmObject> f0Var = this.realmResult;
        M m = null;
        if (f0Var == null) {
            C1346t.w("realmResult");
            f0Var = null;
        }
        f0Var.k();
        M m2 = this.realm;
        if (m2 == null) {
            C1346t.w("realm");
        } else {
            m = m2;
        }
        m.close();
        super.onDestroy();
    }

    protected void onNewIntent(Intent intent) {
        C1346t.f(intent, "intent");
        super/*androidx.activity.ComponentActivity*/.onNewIntent(intent);
        String stringExtra = intent.getStringExtra("key_id");
        if (stringExtra != null) {
            this.id = stringExtra;
            d.c(H4(), new ActionCreate[]{J4().m(stringExtra)}, null, null, 6, null);
        }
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
}
