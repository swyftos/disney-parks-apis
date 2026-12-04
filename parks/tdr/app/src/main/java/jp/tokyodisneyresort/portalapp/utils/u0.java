package jp.tokyodisneyresort.portalapp.utils;

import U7.C1936n;
import Y8.ShowSnackbarEvent;
import android.content.Context;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInActivity;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: OnlineCheckInUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a1\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroid/content/Context;", "context", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "smartKey", "Lza/G;", "m", "(Landroid/content/Context;Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;)V", "", "attentionClearedSmartKeyDataList", "preCheckInSmartKeyDataList", "i", "(Landroid/content/Context;Ljava/util/List;Ljava/util/List;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class u0 {

    /* JADX INFO: compiled from: OnlineCheckInUtil.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[O7.G.values().length];
            try {
                iArr[O7.G.e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[O7.G.f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[O7.G.g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[O7.G.h.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[O7.G.j.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[O7.G.k.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            a = iArr;
        }
    }

    public static final void i(final Context context, List<? extends SmartKeyRealmObject> attentionClearedSmartKeyDataList, List<? extends SmartKeyRealmObject> preCheckInSmartKeyDataList) {
        C1346t.f(context, "context");
        C1346t.f(attentionClearedSmartKeyDataList, "attentionClearedSmartKeyDataList");
        C1346t.f(preCheckInSmartKeyDataList, "preCheckInSmartKeyDataList");
        for (SmartKeyRealmObject smartKeyRealmObject : attentionClearedSmartKeyDataList) {
            String string = context.getString(R.string.label_smart_key_attention_clear_title);
            C1346t.e(string, "getString(...)");
            String string2 = context.getString(R.string.label_smart_key_attention_clear_message);
            C1346t.e(string2, "getString(...)");
            X8.a.a.b(new ShowSnackbarEvent(new A9.a.OnlineCheckInNotice(string, string2, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.r0
                @Override // Ka.a
                public final Object invoke() {
                    return u0.l();
                }
            }, null)));
        }
        for (final SmartKeyRealmObject smartKeyRealmObject2 : preCheckInSmartKeyDataList) {
            String string3 = context.getString(R.string.label_smart_key_pre_check_in_snack_bar_title);
            C1346t.e(string3, "getString(...)");
            String string4 = context.getString(R.string.label_smart_key_pre_check_in_snack_bar_message);
            C1346t.e(string4, "getString(...)");
            X8.a.a.b(new ShowSnackbarEvent(new A9.a.OnlineCheckInNotice(string3, string4, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.s0
                @Override // Ka.a
                public final Object invoke() {
                    return u0.j();
                }
            }, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.t0
                @Override // Ka.a
                public final Object invoke() {
                    return u0.k(context, smartKeyRealmObject2);
                }
            })));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G j() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G k(Context context, SmartKeyRealmObject smartKeyRealmObject) {
        context.startActivity(OnlineCheckInActivity.INSTANCE.a(context, smartKeyRealmObject.getId(), null));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G l() {
        return p079za.G.a;
    }

    public static final void m(final Context context, final SmartKeyRealmObject smartKey) {
        A9.a.OnlineCheckInNotice onlineCheckInNotice;
        A9.a.OnlineCheckInNotice onlineCheckInNotice2;
        C1346t.f(context, "context");
        C1346t.f(smartKey, "smartKey");
        if (C1936n.w(context)) {
            Ka.a aVar = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.m0
                @Override // Ka.a
                public final Object invoke() {
                    return u0.n(context, smartKey);
                }
            };
            O7.G gOn = smartKey.on();
            switch (gOn == null ? -1 : a.a[gOn.ordinal()]) {
                case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                    String string = context.getString(R.string.label_smart_key_download_push_message);
                    C1346t.e(string, "getString(...)");
                    onlineCheckInNotice = new A9.a.OnlineCheckInNotice(string, "", new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.n0
                        @Override // Ka.a
                        public final Object invoke() {
                            return u0.o();
                        }
                    }, aVar);
                    onlineCheckInNotice2 = onlineCheckInNotice;
                    break;
                case 3:
                case 4:
                    String string2 = context.getString(R.string.label_smart_check_in_attention_title);
                    C1346t.e(string2, "getString(...)");
                    String string3 = context.getString(R.string.label_smart_check_in_attention_push_message);
                    C1346t.e(string3, "getString(...)");
                    onlineCheckInNotice = new A9.a.OnlineCheckInNotice(string2, string3, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.o0
                        @Override // Ka.a
                        public final Object invoke() {
                            return u0.p();
                        }
                    }, aVar);
                    onlineCheckInNotice2 = onlineCheckInNotice;
                    break;
                case 5:
                    String string4 = context.getString(R.string.label_smart_key_snack_bar_change_title);
                    C1346t.e(string4, "getString(...)");
                    String string5 = context.getString(R.string.label_smart_key_snack_bar_room_change_push_message);
                    C1346t.e(string5, "getString(...)");
                    onlineCheckInNotice = new A9.a.OnlineCheckInNotice(string4, string5, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.p0
                        @Override // Ka.a
                        public final Object invoke() {
                            return u0.q();
                        }
                    }, aVar);
                    onlineCheckInNotice2 = onlineCheckInNotice;
                    break;
                case 6:
                    String string6 = context.getString(R.string.label_smart_key_snack_bar_change_title);
                    C1346t.e(string6, "getString(...)");
                    String string7 = context.getString(R.string.label_smart_key_snack_bar_departure_change_push_message);
                    C1346t.e(string7, "getString(...)");
                    onlineCheckInNotice = new A9.a.OnlineCheckInNotice(string6, string7, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.q0
                        @Override // Ka.a
                        public final Object invoke() {
                            return u0.r();
                        }
                    }, aVar);
                    onlineCheckInNotice2 = onlineCheckInNotice;
                    break;
                default:
                    onlineCheckInNotice2 = null;
                    break;
            }
            if (onlineCheckInNotice2 != null) {
                X8.a.a.b(new ShowSnackbarEvent(onlineCheckInNotice2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G n(Context context, SmartKeyRealmObject smartKeyRealmObject) {
        context.startActivity(OnlineCheckInActivity.INSTANCE.a(context, smartKeyRealmObject.getId(), null));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G o() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G p() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G q() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G r() {
        return p079za.G.a;
    }
}
