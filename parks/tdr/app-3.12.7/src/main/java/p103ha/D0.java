package p103ha;

import K8.Z;
import Ka.l;
import L7.EnumC1451l;
import androidx.fragment.app.FragmentManager;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterByCategoryV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: PremierAccessNotesDialog.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lha/D0;", "", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface D0 {

    /* JADX INFO: compiled from: PremierAccessNotesDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static void c(D0 d10, PremierAccessMasterV3 premierAccessMaster, final Ka.a<G> onClick, FragmentManager fragmentManager, b categoryType) {
            Object objB;
            Object next;
            C4448t.f(premierAccessMaster, "premierAccessMaster");
            C4448t.f(onClick, "onClick");
            C4448t.f(categoryType, "categoryType");
            if (fragmentManager == null) {
                return;
            }
            Iterator<PremierAccessMasterByCategoryV2> it = premierAccessMaster.Fn().iterator();
            do {
                objB = null;
                if (it.hasNext()) {
                    next = it.next();
                    EnumC1451l enumC1451lA6 = ((PremierAccessMasterByCategoryV2) next).a6();
                    if (enumC1451lA6 != null) {
                        objB = b.INSTANCE.b(enumC1451lA6);
                    }
                }
                final PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV2 = (PremierAccessMasterByCategoryV2) objB;
                Z zB = Z.INSTANCE.b(new l() { // from class: ha.B0
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return D0.a.d(premierAccessMasterByCategoryV2, (Z.a) obj);
                    }
                });
                zB.p(new l() { // from class: ha.C0
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return D0.a.e(onClick, (String) obj);
                    }
                });
                zB.L(fragmentManager, "OlcBlurDialogFragment");
            } while (objB != categoryType);
            objB = next;
            final PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV3 = (PremierAccessMasterByCategoryV2) objB;
            Z zB2 = Z.INSTANCE.b(new l() { // from class: ha.B0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return D0.a.d(premierAccessMasterByCategoryV3, (Z.a) obj);
                }
            });
            zB2.p(new l() { // from class: ha.C0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return D0.a.e(onClick, (String) obj);
                }
            });
            zB2.L(fragmentManager, "OlcBlurDialogFragment");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G d(PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV2, Z.a build) {
            String title;
            String strC4;
            String strFn;
            C4448t.f(build, "$this$build");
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
            if (premierAccessMasterByCategoryV2 != null && (strFn = premierAccessMasterByCategoryV2.Fn()) != null) {
                str = strFn;
            }
            build.a(str, Z.b.TERTIARY);
            return G.f62060a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G e(Ka.a aVar, String it) {
            C4448t.f(it, "it");
            aVar.invoke();
            return G.f62060a;
        }
    }
}
