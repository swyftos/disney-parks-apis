package jp.tokyodisneyresort.portalapp.ui.onlinecheckin;

import C9.AssignFragmentArgs;
import E9.AttentionFragmentArgs;
import F9.CheckInFragmentArgs;
import H8.p0;
import H9.OnlineCheckInGuideFragmentArgs;
import J9.SmartKeyFragmentArgs;
import K9.OnlineCheckInNoticeFragmentArgs;
import Ka.l;
import L7.C;
import L7.EnumC1461v;
import L7.G;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.disney.id.android.Guest;
import dagger.android.DispatchingAndroidInjector;
import io.realm.C3483f0;
import io.realm.F;
import io.realm.M;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$navigation;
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
import jp.tokyodisneyresort.portalapp.utils.B0;
import kotlin.C1653a;
import kotlin.m;
import kotlin.r;
import kotlin.s;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.O;
import p283v8.ActionCreate;
import p283v8.d;
import p296w8.C5617x3;
import p311xa.A0;
import p311xa.C5707a;
import p311xa.a1;
import p314y0.e;

/* JADX INFO: compiled from: OnlineCheckInActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 T2\u00020\u00012\u00020\u0002:\u0001UB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0010\u0010\u0004J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0016¢\u0006\u0004\b!\u0010\"R(\u0010*\u001a\b\u0012\u0004\u0012\u00020 0#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u001c\u0010K\u001a\b\u0012\u0004\u0012\u00020H0G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010S\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010R¨\u0006V"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/OnlineCheckInActivity;", "LH8/p0;", "LZ6/b;", "<init>", "()V", "LL7/v;", "hotelCode", "Lza/G;", "P4", "(LL7/v;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "onDestroy", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "", "requestCode", "resultCode", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "finish", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Ldagger/android/a;", "", "f", "()Ldagger/android/a;", "Ldagger/android/DispatchingAndroidInjector;", "E", "Ldagger/android/DispatchingAndroidInjector;", "G4", "()Ldagger/android/DispatchingAndroidInjector;", "setDispatchingAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "dispatchingAndroidInjector", "Lv8/d;", "F", "Lv8/d;", "F4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "G", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "I4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;)V", "sharedStore", "Lw8/x3;", "H", "Lw8/x3;", "H4", "()Lw8/x3;", "setSharedActionCreator", "(Lw8/x3;)V", "sharedActionCreator", "Lio/realm/M;", "I", "Lio/realm/M;", "realm", "Lio/realm/f0;", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "J", "Lio/realm/f0;", "realmResult", "", "V", "Ljava/lang/String;", "id", "Landroidx/fragment/app/FragmentManager$k;", "W", "Landroidx/fragment/app/FragmentManager$k;", "fragmentCallbacks", "X", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnlineCheckInActivity extends p0 implements Z6.b {

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    @a
    public DispatchingAndroidInjector<Object> dispatchingAndroidInjector;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @a
    public d dispatcher;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @a
    public OnlineCheckInScreenStore sharedStore;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @a
    public C5617x3 sharedActionCreator;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private M realm;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private C3483f0<SmartKeyRealmObject> realmResult;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private String id;

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private FragmentManager.k fragmentCallbacks;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OnlineCheckInActivity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/OnlineCheckInActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "id", "Ljava/util/Date;", "selectedDate", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Date;)Landroid/content/Intent;", "KEY_ID", "Ljava/lang/String;", "SELECTED_DATE", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Intent a(Context context, String id, Date selectedDate) {
            C4448t.f(context, "context");
            C4448t.f(id, "id");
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
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45438a;

        static {
            int[] iArr = new int[G.values().length];
            try {
                iArr[G.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[G.PRECHECKIN_ENABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[G.SYSTEM_CHECKIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[G.TOUCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[G.CHECKIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[G.ROOM_CHANGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[G.DEPARTURE_CHANGE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[G.DONE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[G.ATTENTION_SYSTEM_CHECKIN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[G.ATTENTION_TOUCH.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            f45438a = iArr;
        }
    }

    /* JADX INFO: compiled from: OnlineCheckInActivity.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/OnlineCheckInActivity$c", "Landroidx/fragment/app/FragmentManager$k;", "Landroidx/fragment/app/FragmentManager;", "fm", "Landroidx/fragment/app/Fragment;", "f", "Landroid/view/View;", "v", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "m", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/view/View;Landroid/os/Bundle;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends FragmentManager.k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EnumC1461v f45440b;

        c(EnumC1461v enumC1461v) {
            this.f45440b = enumC1461v;
        }

        @Override // androidx.fragment.app.FragmentManager.k
        public void m(FragmentManager fm, Fragment f10, View v10, Bundle savedInstanceState) {
            String str;
            C4448t.f(fm, "fm");
            C4448t.f(f10, "f");
            C4448t.f(v10, "v");
            super.m(fm, f10, v10, savedInstanceState);
            if (f10 instanceof AssignFragment) {
                str = "OnlineCheckIn_Before_CheckIn_";
            } else if (f10 instanceof HowToUseOnlineCheckInFragment) {
                str = "OnlineCheckIn_HowToUse_";
            } else if (f10 instanceof CheckInFragment) {
                str = "OnlineCheckIn_CheckIn_";
            } else if (f10 instanceof OnlineCheckInInformationFragment) {
                str = "OnlineCheckIn_Information_";
            } else {
                if (f10 instanceof OnlineCheckInGuideFragment) {
                    OnlineCheckInGuideFragmentArgs.Companion companion = OnlineCheckInGuideFragmentArgs.INSTANCE;
                    Bundle bundleRequireArguments = f10.requireArguments();
                    C4448t.e(bundleRequireArguments, "requireArguments(...)");
                    OnlineCheckInGuideFragmentArgs onlineCheckInGuideFragmentArgsA = companion.a(bundleRequireArguments);
                    Serializable locationType = onlineCheckInGuideFragmentArgsA.getLocationType();
                    if (locationType == G.TOUCH) {
                        str = "OnlineCheckIn_CheckIn_Tutorial_";
                    } else {
                        if (locationType != LocationType.UNLOCK) {
                            Serializable guideCode = onlineCheckInGuideFragmentArgsA.getGuideCode();
                            C c10 = guideCode instanceof C ? (C) guideCode : null;
                            if (c10 != null) {
                                OnlineCheckInActivity.this.W2().M0(c10);
                                return;
                            }
                            return;
                        }
                        str = "OnlineCheckIn_Unlock_Tutorial_";
                    }
                } else {
                    if (f10 instanceof SmartKeyFragment) {
                        return;
                    }
                    if (f10 instanceof OnlineCheckInNoticeFragment) {
                        OnlineCheckInNoticeFragmentArgs.Companion companion2 = OnlineCheckInNoticeFragmentArgs.INSTANCE;
                        Bundle bundleRequireArguments2 = f10.requireArguments();
                        C4448t.e(bundleRequireArguments2, "requireArguments(...)");
                        Integer numValueOf = Integer.valueOf(companion2.a(bundleRequireArguments2).getNoticeId());
                        Integer num = numValueOf.intValue() != -1 ? numValueOf : null;
                        if (num != null) {
                            OnlineCheckInActivity.this.W2().T0(num.intValue());
                            return;
                        }
                        return;
                    }
                    if (f10 instanceof UnLockTutorialFragment) {
                        OnlineCheckInActivity.this.W2().M0(C.ROOM_KEY);
                        return;
                    }
                    if (f10 instanceof MinimumAttendFragment) {
                        str = "OnlineCheckIn_MinimumAttend_";
                    } else {
                        if (!(f10 instanceof AttentionFragment)) {
                            if ((f10 instanceof jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.c) || (f10 instanceof jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.d)) {
                                return;
                            }
                            String str2 = "Unexpected fragment type: " + f10.getClass().getSimpleName();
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
            OnlineCheckInActivity.this.W2().U0(str, this.f45440b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G J4(OnlineCheckInActivity onlineCheckInActivity, s sVar, m mVar, Date date, SmartKeyRealmObject smartKeyRealmObject) {
        onlineCheckInActivity.P4(smartKeyRealmObject != null ? smartKeyRealmObject.Nn() : null);
        G gUn = smartKeyRealmObject != null ? smartKeyRealmObject.Un() : null;
        switch (gUn == null ? -1 : b.f45438a[gUn.ordinal()]) {
            case 1:
                if (smartKeyRealmObject.Fn()) {
                    sVar.V(R$id.assignFragment);
                    mVar.i0(sVar, new AssignFragmentArgs(smartKeyRealmObject.getId(), date).c());
                }
                break;
            case 2:
            case 3:
                sVar.V(R$id.checkInFragment);
                mVar.i0(sVar, new CheckInFragmentArgs(smartKeyRealmObject.getId(), date).c());
                break;
            case 4:
            case 5:
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
            case e.BYTES_FIELD_NUMBER /* 8 */:
                sVar.V(R$id.smartKeyFragment);
                mVar.i0(sVar, new SmartKeyFragmentArgs(smartKeyRealmObject.getId(), date, false, 4, null).d());
                break;
            case 9:
            case 10:
                sVar.V(R$id.attentionFragment);
                mVar.i0(sVar, new AttentionFragmentArgs(smartKeyRealmObject.getId()).b());
                break;
            default:
                onlineCheckInActivity.getOnBackPressedDispatcher().l();
                break;
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G K4(final OnlineCheckInActivity onlineCheckInActivity, final A8.b it) {
        C4448t.f(it, "it");
        r rVarB = C5707a.a(onlineCheckInActivity, R$id.nav_host_fragment).B();
        Integer numValueOf = rVarB != null ? Integer.valueOf(rVarB.getId()) : null;
        int i10 = R$id.assignFragment;
        if (numValueOf == null || numValueOf.intValue() != i10) {
            int i11 = R$id.checkInFragment;
            if (numValueOf == null || numValueOf.intValue() != i11) {
                int i12 = R$id.smartKeyFragment;
                if (numValueOf == null || numValueOf.intValue() != i12) {
                    jp.tokyodisneyresort.portalapp.utils.M.s(onlineCheckInActivity, it.getError(), new Ka.a() { // from class: B9.f
                        @Override // Ka.a
                        public final Object invoke() {
                            return OnlineCheckInActivity.M4();
                        }
                    }, new Ka.a() { // from class: B9.e
                        @Override // Ka.a
                        public final Object invoke() {
                            return OnlineCheckInActivity.L4(this.f770a, it);
                        }
                    }, null, null, false, 48, null);
                }
            }
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G L4(OnlineCheckInActivity onlineCheckInActivity, A8.b bVar) {
        d dVarF4 = onlineCheckInActivity.F4();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarF4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G M4() {
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N4(OnlineCheckInActivity onlineCheckInActivity, C3483f0 c3483f0, F f10) {
        Object next;
        G gUn;
        C4448t.c(c3483f0);
        Iterator<E> it = c3483f0.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C4448t.a(((SmartKeyRealmObject) next).getId(), onlineCheckInActivity.id));
        SmartKeyRealmObject smartKeyRealmObject = (SmartKeyRealmObject) next;
        if ((smartKeyRealmObject == null || (gUn = smartKeyRealmObject.Un()) == null) ? false : a1.C(gUn)) {
            C1653a.a(onlineCheckInActivity, R$id.nav_host_fragment).M(R$id.action_to_attentionFragment, new AttentionFragmentArgs(onlineCheckInActivity.id).b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O4(OnlineCheckInActivity onlineCheckInActivity, m mVar, r rVar, Bundle bundle) {
        C4448t.f(mVar, "<unused var>");
        C4448t.f(rVar, "<unused var>");
        onlineCheckInActivity.c3().c();
    }

    private final void P4(EnumC1461v hotelCode) {
        FragmentManager.k kVar = this.fragmentCallbacks;
        if (kVar != null) {
            getSupportFragmentManager().G1(kVar);
        }
        c cVar = new c(hotelCode);
        getSupportFragmentManager().k1(cVar, true);
        this.fragmentCallbacks = cVar;
    }

    public final d F4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final DispatchingAndroidInjector<Object> G4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.dispatchingAndroidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C4448t.w("dispatchingAndroidInjector");
        return null;
    }

    public final C5617x3 H4() {
        C5617x3 c5617x3 = this.sharedActionCreator;
        if (c5617x3 != null) {
            return c5617x3;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final OnlineCheckInScreenStore I4() {
        OnlineCheckInScreenStore onlineCheckInScreenStore = this.sharedStore;
        if (onlineCheckInScreenStore != null) {
            return onlineCheckInScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        return findViewById(R$id.container);
    }

    @Override // Z6.b
    public dagger.android.a<Object> f() {
        return G4();
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        C5707a.d(this);
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Fragment fragmentM0 = getSupportFragmentManager().m0(R$id.nav_host_fragment);
        if (fragmentM0 != null) {
            Fragment fragment = fragmentM0.getChildFragmentManager().B0().get(0);
            SmartKeyFragment smartKeyFragment = fragment instanceof SmartKeyFragment ? (SmartKeyFragment) fragment : null;
            if (smartKeyFragment != null) {
                smartKeyFragment.onActivityResult(requestCode, resultCode, data);
            }
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        setContentView(R$layout.activity_online_check_in);
        C5707a.e(this);
        this.id = getIntent().getStringExtra("key_id");
        Serializable serializableExtra = getIntent().getSerializableExtra("selected_date");
        M m10 = null;
        final Date date = serializableExtra instanceof Date ? (Date) serializableExtra : null;
        final m mVarA = C5707a.a(this, R$id.nav_host_fragment);
        final s sVarB = mVarA.F().b(R$navigation.nav_graph_online_checkin);
        A0.B(I4().Z(), this, new l() { // from class: B9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OnlineCheckInActivity.J4(this.f763a, sVarB, mVarA, date, (SmartKeyRealmObject) obj);
            }
        });
        A0.z(I4().a(), this, new l() { // from class: B9.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OnlineCheckInActivity.K4(this.f767a, (A8.b) obj);
            }
        });
        M mC = B0.f46809a.c();
        this.realm = mC;
        if (mC == null) {
            C4448t.w("realm");
        } else {
            m10 = mC;
        }
        C3483f0<SmartKeyRealmObject> c3483f0W = m10.x1(SmartKeyRealmObject.class).w();
        c3483f0W.g(new io.realm.G() { // from class: B9.c
            @Override // io.realm.G
            public final void a(Object obj, F f10) {
                OnlineCheckInActivity.N4(this.f768a, (C3483f0) obj, f10);
            }
        });
        this.realmResult = c3483f0W;
        String str = this.id;
        if (str != null) {
            d.c(F4(), new ActionCreate[]{H4().m(str)}, null, null, 6, null);
        }
        mVarA.p(new m.c() { // from class: B9.d
            @Override // N1.m.c
            public final void a(kotlin.m mVar, kotlin.r rVar, Bundle bundle) {
                OnlineCheckInActivity.O4(this.f769a, mVar, rVar, bundle);
            }
        });
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onDestroy() {
        C3483f0<SmartKeyRealmObject> c3483f0 = this.realmResult;
        M m10 = null;
        if (c3483f0 == null) {
            C4448t.w("realmResult");
            c3483f0 = null;
        }
        c3483f0.k();
        M m11 = this.realm;
        if (m11 == null) {
            C4448t.w("realm");
        } else {
            m10 = m11;
        }
        m10.close();
        super.onDestroy();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        C4448t.f(intent, "intent");
        super.onNewIntent(intent);
        String stringExtra = intent.getStringExtra("key_id");
        if (stringExtra != null) {
            this.id = stringExtra;
            d.c(F4(), new ActionCreate[]{H4().m(stringExtra)}, null, null, 6, null);
        }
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
}
