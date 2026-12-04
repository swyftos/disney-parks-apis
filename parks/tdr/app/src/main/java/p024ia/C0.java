package p024ia;

import L8.Y;
import O7.l;
import androidx.fragment.app.FragmentManager;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterByCategoryV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: PremierAccessNotesDialog.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lia/C0;", "", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface C0 {

    /* JADX INFO: compiled from: PremierAccessNotesDialog.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a {
        public static void c(C0 c0, PremierAccessMasterV3 premierAccessMaster, final Ka.a<G> onClick, FragmentManager fragmentManager, b categoryType) {
            Object objB;
            Object next;
            C1346t.f(premierAccessMaster, "premierAccessMaster");
            C1346t.f(onClick, "onClick");
            C1346t.f(categoryType, "categoryType");
            if (fragmentManager == null) {
                return;
            }
            Iterator it = premierAccessMaster.Zm().iterator();
            do {
                objB = null;
                if (it.hasNext()) {
                    next = it.next();
                    l lVarA6 = ((PremierAccessMasterByCategoryV2) next).a6();
                    if (lVarA6 != null) {
                        objB = b.INSTANCE.b(lVarA6);
                    }
                }
                final PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV2 = (PremierAccessMasterByCategoryV2) objB;
                Y yB = Y.INSTANCE.b(new Ka.l() { // from class: ia.A0
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return C0.a.d(premierAccessMasterByCategoryV2, (Y.a) obj);
                    }
                });
                yB.o(new Ka.l() { // from class: ia.B0
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return C0.a.e(onClick, (String) obj);
                    }
                });
                yB.N(fragmentManager, "OlcBlurDialogFragment");
            } while (objB != categoryType);
            objB = next;
            final PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV3 = (PremierAccessMasterByCategoryV2) objB;
            Y yB2 = Y.INSTANCE.b(new Ka.l() { // from class: ia.A0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return C0.a.d(premierAccessMasterByCategoryV3, (Y.a) obj);
                }
            });
            yB2.o(new Ka.l() { // from class: ia.B0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return C0.a.e(onClick, (String) obj);
                }
            });
            yB2.N(fragmentManager, "OlcBlurDialogFragment");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G d(PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV2, Y.a build) {
            String title;
            String strC4;
            String strZm;
            C1346t.f(build, "$this$build");
            String str = "";
            if (premierAccessMasterByCategoryV2 == null || (title = premierAccessMasterByCategoryV2.getTitle()) == null) {
                title = "";
            }
            build.i(title);
            if (premierAccessMasterByCategoryV2 == null || (strC4 = premierAccessMasterByCategoryV2.c4()) == null) {
                strC4 = "";
            }
            build.f(strC4);
            build.g(8388611);
            build.c(true);
            build.h(true);
            if (premierAccessMasterByCategoryV2 != null && (strZm = premierAccessMasterByCategoryV2.Zm()) != null) {
                str = strZm;
            }
            build.a(str, Y.b.TERTIARY);
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G e(Ka.a aVar, String it) {
            C1346t.f(it, "it");
            aVar.invoke();
            return G.a;
        }
    }
}
