package jp.tokyodisneyresort.portalapp.utils;

import U7.C1946s;
import Y8.ShowBeforeLoginDialogEvent;
import Y8.ShowDialogEvent;
import Y8.ShowSnackbarEvent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: ErrorHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\u001aW\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a=\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\n2\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0011\u0010\u0012\u001a-\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\n2\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0013\u0010\u0014\u001a%\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\n2\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0015\u0010\u0016\u001aM\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001c\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001c\u0010\u001d\u001a9\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\n2\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Landroid/content/Context;", "context", "", "error", "Lkotlin/Function0;", "Lza/G;", "onClose", "retry", "Ljp/tokyodisneyresort/portalapp/utils/L;", "showType", "", "title", "", "continuable", "r", "(Landroid/content/Context;Ljava/lang/Throwable;LKa/a;LKa/a;Ljp/tokyodisneyresort/portalapp/utils/L;Ljava/lang/String;Z)V", "message", "z", "(Landroid/content/Context;Ljava/lang/String;LKa/a;LKa/a;)V", "M", "(Landroid/content/Context;Ljava/lang/String;LKa/a;)V", "D", "(Ljava/lang/String;LKa/a;)V", "close", "isShowCloseButton", "N", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;LKa/a;LKa/a;Z)V", "description", "S", "(Ljava/lang/String;)V", "G", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;LKa/a;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class K {

    /* JADX INFO: compiled from: ErrorHandler.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[L.values().length];
            try {
                iArr[L.SNACKBAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[L.DIALOG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[L.TEXT_DIALOG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static /* synthetic */ void A(Context context, String str, Ka.a aVar, Ka.a aVar2, int i, Object obj) {
        if ((i & 4) != 0) {
            aVar = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.B
                @Override // Ka.a
                public final Object invoke() {
                    return K.B();
                }
            };
        }
        if ((i & 8) != 0) {
            aVar2 = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.C
                @Override // Ka.a
                public final Object invoke() {
                    return K.C();
                }
            };
        }
        z(context, str, aVar, aVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G B() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G C() {
        return p079za.G.a;
    }

    public static final void D(String message, Ka.a<p079za.G> onClose) {
        C1346t.f(message, "message");
        C1346t.f(onClose, "onClose");
        X8.a.a.b(new ShowSnackbarEvent(new A9.a.ErrorWithoutTitleNotice("", message, onClose, null)));
    }

    public static /* synthetic */ void E(String str, Ka.a aVar, int i, Object obj) {
        if ((i & 2) != 0) {
            aVar = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.A
                @Override // Ka.a
                public final Object invoke() {
                    return K.F();
                }
            };
        }
        D(str, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G F() {
        return p079za.G.a;
    }

    public static final void G(Context context, final String str, final String message, final Ka.a<p079za.G> close) {
        C1346t.f(context, "context");
        C1346t.f(message, "message");
        C1346t.f(close, "close");
        L8.Y yB = L8.Y.INSTANCE.b(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.utils.x
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return K.J(str, message, (L8.Y.a) obj);
            }
        });
        yB.g0(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.y
            @Override // Ka.a
            public final Object invoke() {
                return K.K(close);
            }
        });
        yB.f0(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.z
            @Override // Ka.a
            public final Object invoke() {
                return K.L(close);
            }
        });
        X8.a.a.b(new ShowDialogEvent(yB, "OlcBlurDialogFragment"));
    }

    public static /* synthetic */ void H(Context context, String str, String str2, Ka.a aVar, int i, Object obj) {
        if ((i & 2) != 0) {
            str = context.getString(R.string.label_snack_bar_title_error);
        }
        if ((i & 8) != 0) {
            aVar = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.t
                @Override // Ka.a
                public final Object invoke() {
                    return K.I();
                }
            };
        }
        G(context, str, str2, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G I() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G J(String str, String str2, L8.Y.a build) {
        C1346t.f(build, "$this$build");
        if (str != null) {
            build.i(str);
        }
        build.f(str2);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G K(Ka.a aVar) {
        aVar.invoke();
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G L(Ka.a aVar) {
        aVar.invoke();
        return p079za.G.a;
    }

    public static final void M(Context context, String message, Ka.a<p079za.G> onClose) {
        C1346t.f(context, "context");
        C1346t.f(message, "message");
        C1346t.f(onClose, "onClose");
        String string = context.getString(R.string.label_snack_bar_title_error);
        C1346t.e(string, "getString(...)");
        X8.a.a.b(new ShowSnackbarEvent(new A9.a.ErrorNotice(string, message, onClose, null)));
    }

    public static final void N(final Context context, final String title, final String message, final Ka.a<p079za.G> retry, final Ka.a<p079za.G> close, final boolean z) {
        C1346t.f(context, "context");
        C1346t.f(title, "title");
        C1346t.f(message, "message");
        C1346t.f(retry, "retry");
        C1346t.f(close, "close");
        L8.Y yB = L8.Y.INSTANCE.b(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.utils.E
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return K.P(title, message, z, context, (L8.Y.a) obj);
            }
        });
        yB.o(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.utils.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return K.Q(retry, (String) obj);
            }
        });
        yB.f0(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.G
            @Override // Ka.a
            public final Object invoke() {
                return K.R(close);
            }
        });
        X8.a.a.b(new ShowDialogEvent(yB, "OlcBlurDialogFragment"));
    }

    public static /* synthetic */ void O(Context context, String str, String str2, Ka.a aVar, Ka.a aVar2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        if ((i & 32) != 0) {
            z = true;
        }
        N(context, str, str2, aVar, aVar2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G P(String str, String str2, boolean z, Context context, L8.Y.a build) {
        C1346t.f(build, "$this$build");
        build.i(str);
        build.f(str2);
        build.c(z);
        String string = context.getString(R.string.label_reload);
        C1346t.e(string, "getString(...)");
        build.a(string, L8.Y.b.PRIMARY);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G Q(Ka.a aVar, String it) {
        C1346t.f(it, "it");
        aVar.invoke();
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G R(Ka.a aVar) {
        aVar.invoke();
        return p079za.G.a;
    }

    public static final void S(final String str) {
        if (str == null) {
            return;
        }
        X8.a.a.b(new ShowDialogEvent(L8.Y.INSTANCE.b(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.utils.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return K.T(str, (L8.Y.a) obj);
            }
        }), "OlcBlurDialogFragment"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G T(String str, L8.Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(str);
        build.c(true);
        return p079za.G.a;
    }

    public static final void r(final Context context, final Throwable error, Ka.a<p079za.G> onClose, Ka.a<p079za.G> retry, L showType, String title, boolean z) {
        C1346t.f(context, "context");
        C1346t.f(error, "error");
        C1346t.f(onClose, "onClose");
        C1346t.f(retry, "retry");
        C1346t.f(showType, "showType");
        C1346t.f(title, "title");
        if (C1946s.P(error)) {
            final L8.Y yB = L8.Y.INSTANCE.b(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.utils.H
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return K.t(error, context, (L8.Y.a) obj);
                }
            });
            yB.f0(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.I
                @Override // Ka.a
                public final Object invoke() {
                    return K.u(yB);
                }
            });
            yB.o(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.utils.J
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return K.v(context, yB, (String) obj);
                }
            });
            X8.a.a.b(new ShowDialogEvent(yB, "OlcBlurDialogFragment"));
            return;
        }
        if (C1946s.O(error)) {
            L8.Y yB2 = L8.Y.INSTANCE.b(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.utils.u
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return K.w(context, (L8.Y.a) obj);
                }
            });
            yB2.o(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.utils.v
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return K.x((String) obj);
                }
            });
            yB2.f0(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.w
                @Override // Ka.a
                public final Object invoke() {
                    return K.y();
                }
            });
            X8.a.a.b(new ShowDialogEvent(yB2, "OlcBlurDialogFragment"));
            return;
        }
        if (C1946s.R(error)) {
            String string = context.getString(R.string.label_dialog_title_error);
            C1346t.e(string, "getString(...)");
            String strH = C1946s.h(error, context, z, null, 4, null);
            int i = a.a[showType.ordinal()];
            if (i == 1) {
                M(context, strH, onClose);
                return;
            } else if (i == 2) {
                G(context, string, strH, onClose);
                return;
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                S(strH);
                return;
            }
        }
        if (C1946s.p(error) || C1946s.q(error) || C1946s.r(error)) {
            G(context, null, C1946s.h(error, context, z, null, 4, null), onClose);
            return;
        }
        if (C1946s.s(error)) {
            String string2 = context.getString(R.string.label_dialog_title_error);
            C1346t.e(string2, "getString(...)");
            O(context, string2, C1946s.h(error, context, z, null, 4, null), retry, onClose, false, 32, null);
            return;
        }
        String strH2 = C1946s.h(error, context, z, null, 4, null);
        int i2 = a.a[showType.ordinal()];
        if (i2 == 1) {
            z(context, strH2, onClose, retry);
        } else if (i2 == 2) {
            O(context, title, strH2, retry, onClose, false, 32, null);
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            S(strH2);
        }
    }

    public static /* synthetic */ void s(Context context, Throwable th, Ka.a aVar, Ka.a aVar2, L l, String str, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            l = L.SNACKBAR;
        }
        L l2 = l;
        if ((i & 32) != 0) {
            str = "";
        }
        String str2 = str;
        if ((i & 64) != 0) {
            z = l2 == L.SNACKBAR;
        }
        r(context, th, aVar, aVar2, l2, str2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G t(Throwable th, Context context, L8.Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(C1946s.h(th, context, false, null, 6, null));
        build.c(false);
        build.d(false);
        String string = context.getString(R.string.label_dialog_button_store);
        C1346t.e(string, "getString(...)");
        build.a(string, L8.Y.b.TERTIARY);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G u(L8.Y y) {
        androidx.fragment.app.u activity = y.getActivity();
        C1346t.c(activity);
        activity.finish();
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G v(Context context, L8.Y y, String it) {
        C1346t.f(it, "it");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(context.getString(R.string.store_uri, context.getPackageName())));
        y.startActivity(intent);
        androidx.fragment.app.u activity = y.getActivity();
        C1346t.c(activity);
        activity.finish();
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G w(Context context, L8.Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(context.getString(R.string.label_invalid_refresh_token));
        build.c(true);
        String string = context.getString(R.string.label_dialog_button_ok);
        C1346t.e(string, "getString(...)");
        build.a(string, L8.Y.b.TERTIARY);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G x(String it) {
        C1346t.f(it, "it");
        X8.a.a.b(new ShowBeforeLoginDialogEvent(null, 1, null));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G y() {
        X8.a.a.b(new ShowBeforeLoginDialogEvent(null, 1, null));
        return p079za.G.a;
    }

    public static final void z(Context context, String message, Ka.a<p079za.G> onClose, Ka.a<p079za.G> retry) {
        C1346t.f(context, "context");
        C1346t.f(message, "message");
        C1346t.f(onClose, "onClose");
        C1346t.f(retry, "retry");
        String string = context.getString(R.string.label_snack_bar_title_error);
        C1346t.e(string, "getString(...)");
        X8.a.a.b(new ShowSnackbarEvent(new A9.a.ErrorNotice(string, message, onClose, retry)));
    }
}
