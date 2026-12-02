package jp.tokyodisneyresort.portalapp.ui.prioritypass;

import Ka.l;
import L8.Y;
import Y8.ShowDialogEvent;
import android.content.Context;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.u;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterByCategory;
import jp.tokyodisneyresort.portalapp.ui.prioritypass.b;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: PriorityPassExplanationDialog.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J=\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJE\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J=\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/prioritypass/b;", "", "Landroid/content/Context;", "context", "", "requestCode", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterByCategory;", "priorityPassMasterByCategory", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "LP7/a;", "facility", "Lza/G;", "k0", "(Landroid/content/Context;ILjp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterByCategory;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;LP7/a;)V", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "E", "(Landroid/content/Context;ILjp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterByCategory;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;Landroidx/fragment/app/FragmentManager;LP7/a;)V", "LL8/Y;", "build", "(Landroid/content/Context;ILjp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterByCategory;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;LP7/a;)LL8/Y;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface b {

    /* JADX INFO: compiled from: PriorityPassExplanationDialog.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a {
        private static Y c(b bVar, final Context context, final int i, final PriorityPassMasterByCategory priorityPassMasterByCategory, final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar2, final P7.a aVar) {
            final Y yB = Y.INSTANCE.b(new l() { // from class: ja.E
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return b.a.e(priorityPassMasterByCategory, (Y.a) obj);
                }
            });
            yB.o(new l() { // from class: ja.F
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return b.a.f(yB, context, bVar2, aVar, i, (String) obj);
                }
            });
            return yB;
        }

        public static /* synthetic */ Y d(b bVar, Context context, int i, PriorityPassMasterByCategory priorityPassMasterByCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar2, P7.a aVar, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: build");
            }
            if ((i2 & 16) != 0) {
                aVar = null;
            }
            return c(bVar, context, i, priorityPassMasterByCategory, bVar2, aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G e(PriorityPassMasterByCategory priorityPassMasterByCategory, Y.a build) {
            String title;
            String strC4;
            String strZm;
            C1346t.f(build, "$this$build");
            String str = "";
            if (priorityPassMasterByCategory == null || (title = priorityPassMasterByCategory.getTitle()) == null) {
                title = "";
            }
            build.i(title);
            if (priorityPassMasterByCategory == null || (strC4 = priorityPassMasterByCategory.c4()) == null) {
                strC4 = "";
            }
            build.f(strC4);
            build.g(8388611);
            build.c(true);
            build.h(true);
            if (priorityPassMasterByCategory != null && (strZm = priorityPassMasterByCategory.Zm()) != null) {
                str = strZm;
            }
            build.a(str, Y.b.TERTIARY);
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G f(Y y, Context context, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar, int i, String it) {
            C1346t.f(it, "it");
            u activity = y.getActivity();
            if (activity != null) {
                activity.startActivityForResult(PriorityPassActivity.INSTANCE.a(context, bVar, aVar), i);
            }
            return G.a;
        }

        public static void g(b bVar, Context context, int i, PriorityPassMasterByCategory priorityPassMasterByCategory, FragmentManager fragmentManager) {
            C1346t.f(context, "context");
            C1346t.f(fragmentManager, "fragmentManager");
            d(bVar, context, i, priorityPassMasterByCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.g, null, 16, null).N(fragmentManager, "OlcBlurDialogFragment");
        }

        public static void h(b bVar, Context context, int i, PriorityPassMasterByCategory priorityPassMasterByCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, P7.a aVar) {
            C1346t.f(context, "context");
            C1346t.f(categoryType, "categoryType");
            X8.a.a.b(new ShowDialogEvent(c(bVar, context, i, priorityPassMasterByCategory, categoryType, aVar), "OlcBlurDialogFragment"));
        }

        public static /* synthetic */ void i(b bVar, Context context, int i, PriorityPassMasterByCategory priorityPassMasterByCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar2, P7.a aVar, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postPriorityPassExplanationShowEvent");
            }
            if ((i2 & 16) != 0) {
                aVar = null;
            }
            bVar.k0(context, i, priorityPassMasterByCategory, bVar2, aVar);
        }

        public static void j(b bVar, Context context, int i, PriorityPassMasterByCategory priorityPassMasterByCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, FragmentManager fragmentManager, P7.a aVar) {
            C1346t.f(context, "context");
            C1346t.f(categoryType, "categoryType");
            C1346t.f(fragmentManager, "fragmentManager");
            c(bVar, context, i, priorityPassMasterByCategory, categoryType, aVar).N(fragmentManager, "OlcBlurDialogFragment");
        }

        public static /* synthetic */ void k(b bVar, Context context, int i, PriorityPassMasterByCategory priorityPassMasterByCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar2, FragmentManager fragmentManager, P7.a aVar, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showPriorityPassExplanationDialog");
            }
            if ((i2 & 32) != 0) {
                aVar = null;
            }
            bVar.E(context, i, priorityPassMasterByCategory, bVar2, fragmentManager, aVar);
        }
    }

    void E(Context context, int requestCode, PriorityPassMasterByCategory priorityPassMasterByCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, FragmentManager fragmentManager, P7.a facility);

    void k0(Context context, int requestCode, PriorityPassMasterByCategory priorityPassMasterByCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, P7.a facility);
}
