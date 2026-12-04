package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import Ka.l;
import L8.Y;
import U7.C1952v;
import Y8.ShowDialogEvent;
import android.content.Context;
import androidx.fragment.app.FragmentManager;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: PreEntryExplanationDialog.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000 \u00132\u00020\u0001:\u0002\u0014\u0015J=\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJE\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/d;", "", "Landroid/content/Context;", "context", "", "requestCode", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "entryRequestMaster", "", "shouldNavigateToEntertainmentEntryRequestActivity", "LP7/a;", "facility", "Lza/G;", "w0", "(Landroid/content/Context;ILjp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;ZLP7/a;)V", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "p", "(Landroid/content/Context;ILjp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;ZLandroidx/fragment/app/FragmentManager;LP7/a;)V", "b0", "a", "c", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface d {

    /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.entryrequest.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PreEntryExplanationDialog.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/d$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "requestCode", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "entryRequestMaster", "", "shouldNavigateToEntertainmentEntryRequestActivity", "LP7/a;", "facility", "LL8/Y;", "d", "(Landroid/content/Context;ILjp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;ZLP7/a;)LL8/Y;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion a = new Companion();

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Y d(final Context context, final int requestCode, final EntryRequestMasterV2 entryRequestMaster, final boolean shouldNavigateToEntertainmentEntryRequestActivity, final P7.a facility) {
            final Y yB = Y.INSTANCE.b(new l() { // from class: W8.z1
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return jp.tokyodisneyresort.portalapp.ui.entryrequest.d.Companion.e(entryRequestMaster, (L8.Y.a) obj);
                }
            });
            yB.o(new l() { // from class: W8.A1
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return jp.tokyodisneyresort.portalapp.ui.entryrequest.d.Companion.f(shouldNavigateToEntertainmentEntryRequestActivity, context, facility, yB, requestCode, (String) obj);
                }
            });
            return yB;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G e(EntryRequestMasterV2 entryRequestMasterV2, Y.a build) {
            String title;
            String strC4;
            String strZm;
            C1346t.f(build, "$this$build");
            String str = "";
            if (entryRequestMasterV2 == null || (title = entryRequestMasterV2.getTitle()) == null) {
                title = "";
            }
            build.i(title);
            if (entryRequestMasterV2 == null || (strC4 = entryRequestMasterV2.c4()) == null) {
                strC4 = "";
            }
            build.f(strC4);
            build.g(8388611);
            build.c(true);
            build.h(true);
            if (entryRequestMasterV2 != null && (strZm = entryRequestMasterV2.Zm()) != null) {
                str = strZm;
            }
            build.a(str, Y.b.TERTIARY);
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:14:0x0032  */
        /* JADX WARN: Multi-variable type inference failed */
        public static final G f(boolean z, Context context, P7.a aVar, Y y, int i, String str) {
            C1346t.f(str, "<unused var>");
            G g = null;
            if (z) {
                c cVar = context instanceof c ? (c) context : null;
                if (cVar != null) {
                    cVar.J0(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.k);
                }
            } else if (aVar == null) {
                X8.a.a.b(new ShowDialogEvent(M8.b.INSTANCE.a(M8.d.ENTRY_REQUEST), "CategorySelectBottomSheetDialogFragment"));
            } else {
                jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarB = jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.INSTANCE.b(C1952v.c(aVar));
                if (bVarB != null) {
                    y.startActivityForResult(EntryRequestActivity.INSTANCE.a(context, bVarB, aVar), i);
                    g = G.a;
                }
                if (g == null) {
                    X8.a.a.b(new ShowDialogEvent(M8.b.INSTANCE.a(M8.d.ENTRY_REQUEST), "CategorySelectBottomSheetDialogFragment"));
                }
            }
            return G.a;
        }
    }

    /* JADX INFO: compiled from: PreEntryExplanationDialog.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b {
        public static void a(d dVar, Context context, int i, EntryRequestMasterV2 entryRequestMasterV2, boolean z, P7.a aVar) {
            C1346t.f(context, "context");
            X8.a.a.b(new ShowDialogEvent(d.INSTANCE.d(context, i, entryRequestMasterV2, z, aVar), "OlcBlurDialogFragment"));
        }

        public static /* synthetic */ void b(d dVar, Context context, int i, EntryRequestMasterV2 entryRequestMasterV2, boolean z, P7.a aVar, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postPreEntryExplanationShowEvent");
            }
            if ((i2 & 16) != 0) {
                aVar = null;
            }
            dVar.w0(context, i, entryRequestMasterV2, z, aVar);
        }

        public static void c(d dVar, Context context, int i, EntryRequestMasterV2 entryRequestMasterV2, boolean z, FragmentManager fragmentManager, P7.a aVar) {
            C1346t.f(context, "context");
            C1346t.f(fragmentManager, "fragmentManager");
            d.INSTANCE.d(context, i, entryRequestMasterV2, z, aVar).N(fragmentManager, "OlcBlurDialogFragment");
        }

        public static /* synthetic */ void d(d dVar, Context context, int i, EntryRequestMasterV2 entryRequestMasterV2, boolean z, FragmentManager fragmentManager, P7.a aVar, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showPreEntryExplanation");
            }
            if ((i2 & 32) != 0) {
                aVar = null;
            }
            dVar.p(context, i, entryRequestMasterV2, z, fragmentManager, aVar);
        }
    }

    /* JADX INFO: compiled from: PreEntryExplanationDialog.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/d$c;", "", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "Lza/G;", "J0", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public interface c {
        void J0(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType);
    }

    void p(Context context, int requestCode, EntryRequestMasterV2 entryRequestMaster, boolean shouldNavigateToEntertainmentEntryRequestActivity, FragmentManager fragmentManager, P7.a facility);

    void w0(Context context, int requestCode, EntryRequestMasterV2 entryRequestMaster, boolean shouldNavigateToEntertainmentEntryRequestActivity, P7.a facility);
}
