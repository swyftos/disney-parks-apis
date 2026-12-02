package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import L8.AbstractC0360a;
import O7.l;
import U7.d1;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.utils.M;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import x7.H3;
import x7.J3;
import x7.x1;

/* JADX INFO: compiled from: EntryRequestTimeViewHolder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u000e\u000f\u0010B\u0019\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\r\u0082\u0001\u0003\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/c;", "LL8/a;", "Landroidx/databinding/ViewDataBinding;", "Landroid/view/ViewGroup;", "parent", "", "layoutRes", "<init>", "(Landroid/view/ViewGroup;I)V", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;", "entryRequestTimeitem", "Lza/G;", "g", "(Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;)V", "b", "c", "a", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/c$a;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/c$b;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/c$c;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class c extends AbstractC0360a<ViewDataBinding> {

    /* JADX INFO: compiled from: EntryRequestTimeViewHolder.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/c$a;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/c;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;", "entryRequestTimeitem", "Lza/G;", "g", "(Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;)V", "b", "Landroid/view/ViewGroup;", "getParent", "()Landroid/view/ViewGroup;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a extends c {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final ViewGroup parent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ViewGroup parent) {
            super(parent, R.layout.custom_time_select_caution, null);
            C1346t.f(parent, "parent");
            this.parent = parent;
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.c
        public void g(jp.tokyodisneyresort.portalapp.ui.entryrequest.a entryRequestTimeitem) {
            C1346t.f(entryRequestTimeitem, "entryRequestTimeitem");
            H3 h3F = f();
            H3 h3 = h3F instanceof H3 ? h3F : null;
            if (h3 == null) {
                return;
            }
            jp.tokyodisneyresort.portalapp.ui.entryrequest.a.Caution caution = entryRequestTimeitem instanceof jp.tokyodisneyresort.portalapp.ui.entryrequest.a.Caution ? (jp.tokyodisneyresort.portalapp.ui.entryrequest.a.Caution) entryRequestTimeitem : null;
            if (caution == null) {
                return;
            }
            TextView cautionText = h3.w;
            C1346t.e(cautionText, "cautionText");
            d1.j(cautionText, caution.getCaution());
        }
    }

    /* JADX INFO: compiled from: EntryRequestTimeViewHolder.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/c$b;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/c;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;", "entryRequestTimeitem", "Lza/G;", "g", "(Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;)V", "b", "Landroid/view/ViewGroup;", "getParent", "()Landroid/view/ViewGroup;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b extends c {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final ViewGroup parent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ViewGroup parent) {
            super(parent, R.layout.custom_time_select_header, null);
            C1346t.f(parent, "parent");
            this.parent = parent;
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.c
        public void g(jp.tokyodisneyresort.portalapp.ui.entryrequest.a entryRequestTimeitem) {
            C1346t.f(entryRequestTimeitem, "entryRequestTimeitem");
            J3 j3F = f();
            J3 j3 = j3F instanceof J3 ? j3F : null;
            if (j3 == null) {
                return;
            }
            jp.tokyodisneyresort.portalapp.ui.entryrequest.a.Header header = entryRequestTimeitem instanceof jp.tokyodisneyresort.portalapp.ui.entryrequest.a.Header ? (jp.tokyodisneyresort.portalapp.ui.entryrequest.a.Header) entryRequestTimeitem : null;
            if (header == null) {
                return;
            }
            TextView titleText = j3.y;
            C1346t.e(titleText, "titleText");
            d1.j(titleText, header.getEntryRequestFacility().nn());
            FacilityIconView facilityIconView = j3.x;
            Entertainment entertainmentFn = header.getEntryRequestFacility().fn();
            String strMh = entertainmentFn != null ? entertainmentFn.mh() : null;
            Entertainment entertainmentFn2 = header.getEntryRequestFacility().fn();
            facilityIconView.J(strMh, entertainmentFn2 != null ? entertainmentFn2.K6() : null, R.drawable.icon_showparade_02);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.entryrequest.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EntryRequestTimeViewHolder.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/c$c;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/c;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;", "stage", "Lza/G;", "k", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;)V", "j", "i", "", "isEnable", "m", "(ZLjp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;)V", "Landroid/content/Context;", "context", "Ljava/util/Date;", "openAt", "curtainAt", "LO7/l;", "facilityCategory", "", "l", "(Landroid/content/Context;Ljava/util/Date;Ljava/util/Date;LO7/l;)Ljava/lang/String;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;", "entryRequestTimeitem", "g", "(Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;)V", "item", "selectedItem", "h", "(Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;)V", "b", "Landroid/view/ViewGroup;", "getParent", "()Landroid/view/ViewGroup;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0107c extends c {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final ViewGroup parent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0107c(ViewGroup parent) {
            super(parent, R.layout.custom_entry_request_time, null);
            C1346t.f(parent, "parent");
            this.parent = parent;
        }

        private final void i(EntryRequestFacilityStage stage) {
            x1 x1VarF = f();
            C1346t.d(x1VarF, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.databinding.CustomEntryRequestTimeBinding");
            x1 x1Var = x1VarF;
            ((RecyclerView.F) this).itemView.setClickable(false);
            ImageView disableRadioImage = x1Var.z;
            C1346t.e(disableRadioImage, "disableRadioImage");
            disableRadioImage.setVisibility(0);
            TextView curtainTimeText = x1Var.y;
            C1346t.e(curtainTimeText, "curtainTimeText");
            d1.d(curtainTimeText, R.color.g3);
            TextView statusText = x1Var.C;
            C1346t.e(statusText, "statusText");
            d1.d(statusText, R.color.g3);
            TextView announceText = x1Var.w;
            C1346t.e(announceText, "announceText");
            d1.d(announceText, R.color.g3);
            m(false, stage);
        }

        private final void j(EntryRequestFacilityStage stage) {
            x1 x1VarF = f();
            C1346t.d(x1VarF, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.databinding.CustomEntryRequestTimeBinding");
            x1 x1Var = x1VarF;
            ((RecyclerView.F) this).itemView.setClickable(false);
            ImageView disableRadioImage = x1Var.z;
            C1346t.e(disableRadioImage, "disableRadioImage");
            disableRadioImage.setVisibility(0);
            TextView curtainTimeText = x1Var.y;
            C1346t.e(curtainTimeText, "curtainTimeText");
            d1.d(curtainTimeText, R.color.b4);
            TextView statusText = x1Var.C;
            C1346t.e(statusText, "statusText");
            d1.d(statusText, R.color.b4);
            m(true, stage);
        }

        private final void k(EntryRequestFacilityStage stage) {
            x1 x1VarF = f();
            C1346t.d(x1VarF, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.databinding.CustomEntryRequestTimeBinding");
            x1 x1Var = x1VarF;
            ((RecyclerView.F) this).itemView.setClickable(true);
            ImageView disableRadioImage = x1Var.z;
            C1346t.e(disableRadioImage, "disableRadioImage");
            disableRadioImage.setVisibility(8);
            TextView curtainTimeText = x1Var.y;
            C1346t.e(curtainTimeText, "curtainTimeText");
            d1.d(curtainTimeText, R.color.b4);
            TextView statusText = x1Var.C;
            C1346t.e(statusText, "statusText");
            d1.d(statusText, R.color.b4);
            m(true, stage);
        }

        private final String l(Context context, Date openAt, Date curtainAt, l facilityCategory) {
            String strA;
            String strA2;
            if (openAt != null) {
                String string = this.parent.getContext().getString(R.string.label_time);
                C1346t.e(string, "getString(...)");
                strA = M.a(openAt, string);
            } else {
                strA = null;
            }
            if (curtainAt != null) {
                String string2 = this.parent.getContext().getString(R.string.label_time);
                C1346t.e(string2, "getString(...)");
                strA2 = M.a(curtainAt, string2);
            } else {
                strA2 = null;
            }
            boolean z = facilityCategory == l.c;
            if (strA == null && strA2 == null) {
                return null;
            }
            if (strA2 == null) {
                if (strA != null) {
                    return context.getString(z ? R.string.label_time_admission : R.string.label_return_time_open, strA);
                }
                return null;
            }
            if (strA == null) {
                return context.getString(z ? R.string.label_time_performance : R.string.label_return_time_curtain, strA2);
            }
            return context.getString(z ? R.string.label_time_admission_and_performance : R.string.label_return_time_open_to_curtain, strA, strA2);
        }

        private final void m(boolean isEnable, EntryRequestFacilityStage stage) {
            x1 x1VarF = f();
            C1346t.d(x1VarF, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.databinding.CustomEntryRequestTimeBinding");
            x1 x1Var = x1VarF;
            int childCount = x1Var.B.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = x1Var.B.getChildAt(i);
                C1346t.d(childAt, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView = (TextView) childAt;
                d1.d(textView, isEnable ? R.color.b4 : R.color.g3);
                textView.setEnabled(isEnable);
                if (i < 0 || i > C1321q.m(stage.bn())) {
                    textView.setVisibility(8);
                } else {
                    EntryRequestAreaInfo entryRequestAreaInfo = (EntryRequestAreaInfo) stage.bn().get(i);
                    d1.j(textView, entryRequestAreaInfo != null ? entryRequestAreaInfo.an() : null);
                }
            }
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.c
        public void g(jp.tokyodisneyresort.portalapp.ui.entryrequest.a entryRequestTimeitem) {
            C1346t.f(entryRequestTimeitem, "entryRequestTimeitem");
            x1 x1VarF = f();
            x1 x1Var = x1VarF instanceof x1 ? x1VarF : null;
            if (x1Var == null) {
                return;
            }
            jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow timeRow = entryRequestTimeitem instanceof jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow ? (jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow) entryRequestTimeitem : null;
            if (timeRow == null) {
                return;
            }
            EntryRequestFacilityStage entryRequestFacilityStage = timeRow.getEntryRequestFacilityStage();
            Context context = this.parent.getContext();
            C1346t.e(context, "getContext(...)");
            String strL = l(context, entryRequestFacilityStage.gn(), entryRequestFacilityStage.cn(), timeRow.getFacilityCategory());
            TextView curtainTimeText = x1Var.y;
            C1346t.e(curtainTimeText, "curtainTimeText");
            d1.j(curtainTimeText, strL);
            TextView statusText = x1Var.C;
            C1346t.e(statusText, "statusText");
            d1.j(statusText, entryRequestFacilityStage.jn());
            TextView announceText = x1Var.w;
            C1346t.e(announceText, "announceText");
            d1.j(announceText, entryRequestFacilityStage.Zm());
            int i = C1346t.a(entryRequestFacilityStage.an(), Boolean.TRUE) ? R.color.o2 : R.color.b4;
            TextView announceText2 = x1Var.w;
            C1346t.e(announceText2, "announceText");
            d1.d(announceText2, i);
            Boolean boolDn = entryRequestFacilityStage.dn();
            boolean zBooleanValue = boolDn != null ? boolDn.booleanValue() : false;
            Boolean boolHn = entryRequestFacilityStage.hn();
            boolean zBooleanValue2 = boolHn != null ? boolHn.booleanValue() : false;
            if (zBooleanValue && zBooleanValue2) {
                k(entryRequestFacilityStage);
            } else if (zBooleanValue2) {
                j(entryRequestFacilityStage);
            } else {
                i(entryRequestFacilityStage);
            }
        }

        public final void h(jp.tokyodisneyresort.portalapp.ui.entryrequest.a item, jp.tokyodisneyresort.portalapp.ui.entryrequest.a selectedItem) {
            C1346t.f(item, "item");
            if (selectedItem != null) {
                x1 x1VarF = f();
                C1346t.d(x1VarF, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.databinding.CustomEntryRequestTimeBinding");
                x1VarF.A.setChecked(C1346t.a(item, selectedItem));
            }
        }
    }

    public /* synthetic */ c(ViewGroup viewGroup, int i, C1338k c1338k) {
        this(viewGroup, i);
    }

    public abstract void g(jp.tokyodisneyresort.portalapp.ui.entryrequest.a entryRequestTimeitem);

    private c(ViewGroup viewGroup, int i) {
        super(viewGroup, i);
    }
}
