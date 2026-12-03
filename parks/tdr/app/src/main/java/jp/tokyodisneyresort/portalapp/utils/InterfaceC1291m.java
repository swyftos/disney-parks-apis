package jp.tokyodisneyresort.portalapp.utils;

import Y8.ShowDialogEvent;
import android.content.Context;
import androidx.fragment.app.Fragment;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p039n9.C1423e;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ContentAvailableView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/m;", "", "e0", "c", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface InterfaceC1291m {

    /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.m$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ContentAvailableView.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/m$a;", "", "<init>", "()V", "activityOrFragment", "", "notInParkResId", "Lza/G;", "e", "(Ljava/lang/Object;I)V", "loginRequestCode", "f", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion a = new Companion();

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(Object activityOrFragment, int notInParkResId) {
            L8.Y yD;
            if (activityOrFragment instanceof androidx.appcompat.app.c) {
                L8.Y.Companion cVar = L8.Y.INSTANCE;
                String string = ((androidx.appcompat.app.c) activityOrFragment).getString(notInParkResId);
                C1346t.e(string, "getString(...)");
                yD = cVar.d(string);
            } else if (activityOrFragment instanceof Fragment) {
                L8.Y.Companion cVar2 = L8.Y.INSTANCE;
                String string2 = ((Fragment) activityOrFragment).getString(notInParkResId);
                C1346t.e(string2, "getString(...)");
                yD = cVar2.d(string2);
            } else {
                yD = null;
            }
            if (yD != null) {
                X8.a.a.b(new ShowDialogEvent(yD, "OlcBlurDialogFragment"));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void f(final Object activityOrFragment, final int loginRequestCode) {
            Fragment fragment;
            final Context context;
            if (activityOrFragment instanceof androidx.appcompat.app.c) {
                new C1423e(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.k
                    @Override // Ka.a
                    public final Object invoke() {
                        return InterfaceC1291m.Companion.g(activityOrFragment, loginRequestCode);
                    }
                }).N(((androidx.appcompat.app.c) activityOrFragment).getSupportFragmentManager(), "BeforeLoginDialogFragment");
            } else {
                if (!(activityOrFragment instanceof Fragment) || (context = (fragment = (Fragment) activityOrFragment).getContext()) == null) {
                    return;
                }
                new C1423e(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.utils.l
                    @Override // Ka.a
                    public final Object invoke() {
                        return InterfaceC1291m.Companion.h(activityOrFragment, context, loginRequestCode);
                    }
                }).N(fragment.getChildFragmentManager(), "BeforeLoginDialogFragment");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p079za.G g(Object obj, int i) {
            ((androidx.appcompat.app.c) obj).startActivityForResult(jp.tokyodisneyresort.portalapp.ui.login.a.INSTANCE.a((Context) obj), i);
            return p079za.G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p079za.G h(Object obj, Context context, int i) {
            ((Fragment) obj).startActivityForResult(jp.tokyodisneyresort.portalapp.ui.login.a.INSTANCE.a(context), i);
            return p079za.G.a;
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.m$b */
    /* JADX INFO: compiled from: ContentAvailableView.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b {
        public static void a(InterfaceC1291m interfaceC1291m, Object context, boolean z, boolean z2, int i, int i2, Ka.a<p079za.G> availableContent) {
            C1346t.f(context, "context");
            C1346t.f(availableContent, "availableContent");
            androidx.appcompat.app.c cVar = context instanceof androidx.appcompat.app.c ? (androidx.appcompat.app.c) context : null;
            if (cVar == null) {
                androidx.appcompat.app.c cVar2 = context instanceof Fragment ? (Fragment) context : null;
                if (cVar2 == null) {
                    return;
                } else {
                    cVar = cVar2;
                }
            }
            int i3 = d.a[c.INSTANCE.a(z, z2).ordinal()];
            if (i3 == 1) {
                availableContent.invoke();
            } else if (i3 == 2) {
                InterfaceC1291m.INSTANCE.e(cVar, i2);
            } else {
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                InterfaceC1291m.INSTANCE.f(cVar, i);
            }
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.m$c */
    /* JADX INFO: compiled from: ContentAvailableView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/m$c;", "", "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "d", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    private enum c {
        LOGGEDIN_IN_PARK,
        LOGGEDIN_OUT_PARK,
        NOT_LOGGED;

        private static final /* synthetic */ Ea.a f = Ea.b.a(a());

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.m$c$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: ContentAvailableView.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/m$c$a;", "", "<init>", "()V", "", "isLoggedIn", "isInPark", "Ljp/tokyodisneyresort/portalapp/utils/m$c;", "a", "(ZZ)Ljp/tokyodisneyresort/portalapp/utils/m$c;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C1338k c1338k) {
                this();
            }

            public final c a(boolean isLoggedIn, boolean isInPark) {
                if (isLoggedIn) {
                    return isInPark ? c.LOGGEDIN_IN_PARK : c.LOGGEDIN_OUT_PARK;
                }
                return c.NOT_LOGGED;
            }

            private Companion() {
            }
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.m$d */
    /* JADX INFO: compiled from: ContentAvailableView.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.LOGGEDIN_IN_PARK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.LOGGEDIN_OUT_PARK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.NOT_LOGGED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }
}
