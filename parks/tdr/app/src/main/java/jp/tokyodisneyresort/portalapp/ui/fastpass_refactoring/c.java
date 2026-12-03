package jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring;

import Ka.l;
import L8.Y;
import Y8.ShowDialogEvent;
import android.content.Context;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.u;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassMaster;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: StandbyPassNotesDialog.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aJ=\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJU\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014JC\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/c;", "", "Landroid/content/Context;", "context", "", "requestCode", "Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassCategory;", "standbyPassCategory", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "LP7/a;", "facility", "Lza/G;", "z", "(Landroid/content/Context;ILjp/tokyodisneyresort/portalapp/domain/data/StandbyPassCategory;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;LP7/a;)V", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Lkotlin/Function0;", "onClick", "I", "(Landroid/content/Context;ILjp/tokyodisneyresort/portalapp/domain/data/StandbyPassCategory;Landroidx/fragment/app/FragmentManager;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;LP7/a;LKa/a;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassMaster;", "standbyPassMaster", "U", "(Landroid/content/Context;ILjp/tokyodisneyresort/portalapp/domain/data/StandbyPassMaster;Landroidx/fragment/app/FragmentManager;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;LP7/a;)V", "c0", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface c {

    /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: StandbyPassNotesDialog.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/c$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "requestCode", "Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassCategory;", "standbyPassCategory", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "LP7/a;", "facility", "Lkotlin/Function0;", "Lza/G;", "onClick", "LL8/Y;", "e", "(Landroid/content/Context;ILjp/tokyodisneyresort/portalapp/domain/data/StandbyPassCategory;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;LP7/a;LKa/a;)LL8/Y;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion a = new Companion();

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Y e(final Context context, final int requestCode, final StandbyPassCategory standbyPassCategory, final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, final P7.a facility, final Ka.a<G> onClick) {
            final Y yB = Y.INSTANCE.b(new l() { // from class: e9.b0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return c.Companion.h(standbyPassCategory, (Y.a) obj);
                }
            });
            yB.o(new l() { // from class: e9.c0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return c.Companion.i(onClick, yB, context, categoryType, facility, requestCode, (String) obj);
                }
            });
            return yB;
        }

        /* JADX WARN: Multi-variable type inference failed */
        static /* synthetic */ Y f(Companion companion, Context context, int i, StandbyPassCategory standbyPassCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar, Ka.a aVar2, int i2, Object obj) {
            if ((i2 & 32) != 0) {
                aVar2 = new Ka.a() { // from class: e9.a0
                    @Override // Ka.a
                    public final Object invoke() {
                        return c.Companion.g();
                    }
                };
            }
            return companion.e(context, i, standbyPassCategory, bVar, aVar, aVar2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G g() {
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G h(StandbyPassCategory standbyPassCategory, Y.a build) {
            String title;
            String strC4;
            String strZm;
            C1346t.f(build, "$this$build");
            String str = "";
            if (standbyPassCategory == null || (title = standbyPassCategory.getTitle()) == null) {
                title = "";
            }
            build.i(title);
            if (standbyPassCategory == null || (strC4 = standbyPassCategory.c4()) == null) {
                strC4 = "";
            }
            build.f(strC4);
            build.g(8388611);
            build.c(true);
            build.h(true);
            if (standbyPassCategory != null && (strZm = standbyPassCategory.Zm()) != null) {
                str = strZm;
            }
            build.a(str, Y.b.TERTIARY);
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G i(Ka.a aVar, Y y, Context context, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar2, int i, String it) {
            C1346t.f(it, "it");
            aVar.invoke();
            u activity = y.getActivity();
            if (activity != null) {
                activity.startActivityForResult(RefactoredFastPassActivity.INSTANCE.a(context, bVar, aVar2), i);
            }
            return G.a;
        }
    }

    /* JADX INFO: compiled from: StandbyPassNotesDialog.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b {
        public static void b(c cVar, Context context, int i, StandbyPassCategory standbyPassCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, P7.a aVar) {
            C1346t.f(context, "context");
            C1346t.f(categoryType, "categoryType");
            X8.a.a.b(new ShowDialogEvent(Companion.f(c.INSTANCE, context, i, standbyPassCategory, categoryType, aVar, null, 32, null), "OlcBlurDialogFragment"));
        }

        public static /* synthetic */ void c(c cVar, Context context, int i, StandbyPassCategory standbyPassCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postStandbyPassNotesShowEvent");
            }
            if ((i2 & 16) != 0) {
                aVar = null;
            }
            cVar.z(context, i, standbyPassCategory, bVar, aVar);
        }

        public static void d(c cVar, Context context, int i, StandbyPassCategory standbyPassCategory, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, P7.a aVar, Ka.a<G> onClick) {
            C1346t.f(context, "context");
            C1346t.f(fragmentManager, "fragmentManager");
            C1346t.f(categoryType, "categoryType");
            C1346t.f(onClick, "onClick");
            c.INSTANCE.e(context, i, standbyPassCategory, categoryType, aVar, onClick).N(fragmentManager, "OlcBlurDialogFragment");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void e(c cVar, Context context, int i, StandbyPassCategory standbyPassCategory, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar, Ka.a aVar2, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showStandbyPassNotes");
            }
            if ((i2 & 32) != 0) {
                aVar = null;
            }
            cVar.I(context, i, standbyPassCategory, fragmentManager, bVar, aVar, (i2 & 64) != 0 ? new Ka.a() { // from class: e9.d0
                @Override // Ka.a
                public final Object invoke() {
                    return c.b.f();
                }
            } : aVar2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G f() {
            return G.a;
        }

        public static void g(c cVar, Context context, int i, StandbyPassMaster standbyPassMaster, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, P7.a aVar) {
            C1346t.f(context, "context");
            C1346t.f(standbyPassMaster, "standbyPassMaster");
            C1346t.f(fragmentManager, "fragmentManager");
            C1346t.f(categoryType, "categoryType");
            for (Object obj : standbyPassMaster.Zm()) {
                if (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.INSTANCE.b(((StandbyPassCategory) obj).a6()) == categoryType) {
                    Companion.f(c.INSTANCE, context, i, (StandbyPassCategory) obj, categoryType, aVar, null, 32, null).N(fragmentManager, "OlcBlurDialogFragment");
                }
            }
            obj = null;
            Companion.f(c.INSTANCE, context, i, (StandbyPassCategory) obj, categoryType, aVar, null, 32, null).N(fragmentManager, "OlcBlurDialogFragment");
        }

        public static /* synthetic */ void h(c cVar, Context context, int i, StandbyPassMaster standbyPassMaster, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showStandbyPassNotesInWebView");
            }
            if ((i2 & 32) != 0) {
                aVar = null;
            }
            cVar.U(context, i, standbyPassMaster, fragmentManager, bVar, aVar);
        }
    }

    void I(Context context, int requestCode, StandbyPassCategory standbyPassCategory, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, P7.a facility, Ka.a<G> onClick);

    void U(Context context, int requestCode, StandbyPassMaster standbyPassMaster, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, P7.a facility);

    void z(Context context, int requestCode, StandbyPassCategory standbyPassCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, P7.a facility);
}
