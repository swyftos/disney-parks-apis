package jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring;

import O1.m;
import O7.N;
import U7.r;
import U7.v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.u;
import p070x8.C1847v3;

/* JADX INFO: compiled from: BackToStandbyPassSelectHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J;\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/a;", "", "LO1/m;", "navController", "Lx8/v3;", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "sharedStore", "Lw8/d;", "dispatcher", "Ljava/util/Date;", "targetDate", "Lza/G;", "T", "(LO1/m;Lx8/v3;Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;Lw8/d;Ljava/util/Date;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BackToStandbyPassSelectHandler.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0111a {
        public static void a(a aVar, m navController, C1847v3 actionCreator, RefactoredFastPassScreenStore sharedStore, p066w8.d dispatcher, Date date) {
            P7.a aVarL4;
            C1346t.f(navController, "navController");
            C1346t.f(actionCreator, "actionCreator");
            C1346t.f(sharedStore, "sharedStore");
            C1346t.f(dispatcher, "dispatcher");
            jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) sharedStore.c().e();
            String str = (String) sharedStore.d().e();
            if (str == null) {
                str = "";
            }
            ArrayList arrayListG = C1321q.g(actionCreator.J(str, bVar), actionCreator.f());
            int i = bVar == null ? -1 : b.a[bVar.ordinal()];
            if (i == 1) {
                N n = (N) sharedStore.j().e();
                if (n == null) {
                    n = N.b;
                }
                List<r> listK = (List) sharedStore.b().e();
                if (listK == null) {
                    listK = C1321q.k();
                }
                arrayListG.add(actionCreator.R(n, listK));
                ActionCreate[] actionCreateArr = (ActionCreate[]) arrayListG.toArray(new ActionCreate[0]);
                p066w8.d.c(dispatcher, (ActionCreate[]) Arrays.copyOf(actionCreateArr, actionCreateArr.length), null, null, 6, null);
                navController.U(R.id.standbyPassFacilitySelectFragment, false);
                return;
            }
            if (i == 2 || i == 3) {
                v vVar = (v) sharedStore.e().e();
                String strA4 = (vVar == null || (aVarL4 = vVar.L4()) == null) ? null : aVarL4.a4();
                List list = (List) sharedStore.b().e();
                if (strA4 != null && list != null) {
                    arrayListG.add(actionCreator.T(strA4, list.size(), null, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.INSTANCE.a(bVar)));
                }
                ActionCreate[] actionCreateArr2 = (ActionCreate[]) arrayListG.toArray(new ActionCreate[0]);
                p066w8.d.c(dispatcher, (ActionCreate[]) Arrays.copyOf(actionCreateArr2, actionCreateArr2.length), u.FULL_SCREEN, null, 4, null);
                navController.U(R.id.refactoredStandbyPassTimeSelectFragment, false);
            }
        }

        public static /* synthetic */ void b(a aVar, m mVar, C1847v3 c1847v3, RefactoredFastPassScreenStore refactoredFastPassScreenStore, p066w8.d dVar, Date date, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onBack");
            }
            if ((i & 16) != 0) {
                date = null;
            }
            aVar.T(mVar, c1847v3, refactoredFastPassScreenStore, dVar, date);
        }
    }

    /* JADX INFO: compiled from: BackToStandbyPassSelectHandler.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.values().length];
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    void T(m navController, C1847v3 actionCreator, RefactoredFastPassScreenStore sharedStore, p066w8.d dispatcher, Date targetDate);
}
