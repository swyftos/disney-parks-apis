package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import K8.AbstractC0970a;
import L7.EnumC1451l;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.utils.O;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC5085v1;
import p256t7.F3;
import p256t7.H3;
import p311xa.f1;

/* JADX INFO: compiled from: EntryRequestTimeViewHolder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u000e\u000f\u0010B\u0019\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\r\u0082\u0001\u0003\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/c;", "LK8/a;", "Landroidx/databinding/ViewDataBinding;", "Landroid/view/ViewGroup;", "parent", "", "layoutRes", "<init>", "(Landroid/view/ViewGroup;I)V", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;", "entryRequestTimeitem", "Lza/G;", "g", "(Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;)V", "b", "c", "a", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/c$a;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/c$b;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/c$c;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class c extends AbstractC0970a<ViewDataBinding> {

    /* JADX INFO: compiled from: EntryRequestTimeViewHolder.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/c$a;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/c;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;", "entryRequestTimeitem", "Lza/G;", "g", "(Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;)V", "b", "Landroid/view/ViewGroup;", "getParent", "()Landroid/view/ViewGroup;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final ViewGroup parent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ViewGroup parent) {
            super(parent, R$layout.custom_time_select_caution, null);
            C4448t.f(parent, "parent");
            this.parent = parent;
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.c
        public void g(jp.tokyodisneyresort.portalapp.ui.entryrequest.a entryRequestTimeitem) {
            C4448t.f(entryRequestTimeitem, "entryRequestTimeitem");
            ViewDataBinding viewDataBindingF = f();
            F3 f10 = viewDataBindingF instanceof F3 ? (F3) viewDataBindingF : null;
            if (f10 == null) {
                return;
            }
            jp.tokyodisneyresort.portalapp.ui.entryrequest.a.Caution caution = entryRequestTimeitem instanceof jp.tokyodisneyresort.portalapp.ui.entryrequest.a.Caution ? (jp.tokyodisneyresort.portalapp.ui.entryrequest.a.Caution) entryRequestTimeitem : null;
            if (caution == null) {
                return;
            }
            TextView cautionText = f10.f52082w;
            C4448t.e(cautionText, "cautionText");
            f1.j(cautionText, caution.getCaution());
        }
    }

    /* JADX INFO: compiled from: EntryRequestTimeViewHolder.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/c$b;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/c;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;", "entryRequestTimeitem", "Lza/G;", "g", "(Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;)V", "b", "Landroid/view/ViewGroup;", "getParent", "()Landroid/view/ViewGroup;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final ViewGroup parent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ViewGroup parent) {
            super(parent, R$layout.custom_time_select_header, null);
            C4448t.f(parent, "parent");
            this.parent = parent;
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.c
        public void g(jp.tokyodisneyresort.portalapp.ui.entryrequest.a entryRequestTimeitem) {
            C4448t.f(entryRequestTimeitem, "entryRequestTimeitem");
            ViewDataBinding viewDataBindingF = f();
            H3 h10 = viewDataBindingF instanceof H3 ? (H3) viewDataBindingF : null;
            if (h10 == null) {
                return;
            }
            jp.tokyodisneyresort.portalapp.ui.entryrequest.a.Header header = entryRequestTimeitem instanceof jp.tokyodisneyresort.portalapp.ui.entryrequest.a.Header ? (jp.tokyodisneyresort.portalapp.ui.entryrequest.a.Header) entryRequestTimeitem : null;
            if (header == null) {
                return;
            }
            TextView titleText = h10.f52158y;
            C4448t.e(titleText, "titleText");
            f1.j(titleText, header.getEntryRequestFacility().Tn());
            FacilityIconView facilityIconView = h10.f52157x;
            Entertainment entertainmentLn = header.getEntryRequestFacility().Ln();
            String strHh = entertainmentLn != null ? entertainmentLn.Hh() : null;
            Entertainment entertainmentLn2 = header.getEntryRequestFacility().Ln();
            facilityIconView.K(strHh, entertainmentLn2 != null ? entertainmentLn2.getParkType() : null, R$drawable.icon_showparade_02);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.entryrequest.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EntryRequestTimeViewHolder.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/c$c;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/c;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;", "stage", "Lza/G;", "k", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;)V", "j", "i", "", "isEnable", "m", "(ZLjp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;)V", "Landroid/content/Context;", "context", "Ljava/util/Date;", "openAt", "curtainAt", "LL7/l;", "facilityCategory", "", "l", "(Landroid/content/Context;Ljava/util/Date;Ljava/util/Date;LL7/l;)Ljava/lang/String;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;", "entryRequestTimeitem", "g", "(Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;)V", "item", "selectedItem", "h", "(Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;)V", "b", "Landroid/view/ViewGroup;", "getParent", "()Landroid/view/ViewGroup;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0376c extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final ViewGroup parent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0376c(ViewGroup parent) {
            super(parent, R$layout.custom_entry_request_time, null);
            C4448t.f(parent, "parent");
            this.parent = parent;
        }

        private final void i(EntryRequestFacilityStage stage) {
            ViewDataBinding viewDataBindingF = f();
            C4448t.d(viewDataBindingF, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.databinding.CustomEntryRequestTimeBinding");
            AbstractC5085v1 abstractC5085v1 = (AbstractC5085v1) viewDataBindingF;
            this.itemView.setClickable(false);
            ImageView disableRadioImage = abstractC5085v1.f54187z;
            C4448t.e(disableRadioImage, "disableRadioImage");
            disableRadioImage.setVisibility(0);
            TextView curtainTimeText = abstractC5085v1.f54186y;
            C4448t.e(curtainTimeText, "curtainTimeText");
            f1.d(curtainTimeText, R$color.f37729g3);
            TextView statusText = abstractC5085v1.f54183C;
            C4448t.e(statusText, "statusText");
            f1.d(statusText, R$color.f37729g3);
            TextView announceText = abstractC5085v1.f54184w;
            C4448t.e(announceText, "announceText");
            f1.d(announceText, R$color.f37729g3);
            m(false, stage);
        }

        private final void j(EntryRequestFacilityStage stage) {
            ViewDataBinding viewDataBindingF = f();
            C4448t.d(viewDataBindingF, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.databinding.CustomEntryRequestTimeBinding");
            AbstractC5085v1 abstractC5085v1 = (AbstractC5085v1) viewDataBindingF;
            this.itemView.setClickable(false);
            ImageView disableRadioImage = abstractC5085v1.f54187z;
            C4448t.e(disableRadioImage, "disableRadioImage");
            disableRadioImage.setVisibility(0);
            TextView curtainTimeText = abstractC5085v1.f54186y;
            C4448t.e(curtainTimeText, "curtainTimeText");
            f1.d(curtainTimeText, R$color.f37726b4);
            TextView statusText = abstractC5085v1.f54183C;
            C4448t.e(statusText, "statusText");
            f1.d(statusText, R$color.f37726b4);
            m(true, stage);
        }

        private final void k(EntryRequestFacilityStage stage) {
            ViewDataBinding viewDataBindingF = f();
            C4448t.d(viewDataBindingF, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.databinding.CustomEntryRequestTimeBinding");
            AbstractC5085v1 abstractC5085v1 = (AbstractC5085v1) viewDataBindingF;
            this.itemView.setClickable(true);
            ImageView disableRadioImage = abstractC5085v1.f54187z;
            C4448t.e(disableRadioImage, "disableRadioImage");
            disableRadioImage.setVisibility(8);
            TextView curtainTimeText = abstractC5085v1.f54186y;
            C4448t.e(curtainTimeText, "curtainTimeText");
            f1.d(curtainTimeText, R$color.f37726b4);
            TextView statusText = abstractC5085v1.f54183C;
            C4448t.e(statusText, "statusText");
            f1.d(statusText, R$color.f37726b4);
            m(true, stage);
        }

        private final String l(Context context, Date openAt, Date curtainAt, EnumC1451l facilityCategory) {
            String strA;
            String strA2;
            if (openAt != null) {
                String string = this.parent.getContext().getString(R$string.label_time);
                C4448t.e(string, "getString(...)");
                strA = O.a(openAt, string);
            } else {
                strA = null;
            }
            if (curtainAt != null) {
                String string2 = this.parent.getContext().getString(R$string.label_time);
                C4448t.e(string2, "getString(...)");
                strA2 = O.a(curtainAt, string2);
            } else {
                strA2 = null;
            }
            boolean z10 = facilityCategory == EnumC1451l.ENTERTAINMENT;
            if (strA == null && strA2 == null) {
                return null;
            }
            if (strA2 == null) {
                if (strA != null) {
                    return context.getString(z10 ? R$string.label_time_admission : R$string.label_return_time_open, strA);
                }
                return null;
            }
            if (strA == null) {
                return context.getString(z10 ? R$string.label_time_performance : R$string.label_return_time_curtain, strA2);
            }
            return context.getString(z10 ? R$string.label_time_admission_and_performance : R$string.label_return_time_open_to_curtain, strA, strA2);
        }

        private final void m(boolean isEnable, EntryRequestFacilityStage stage) {
            ViewDataBinding viewDataBindingF = f();
            C4448t.d(viewDataBindingF, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.databinding.CustomEntryRequestTimeBinding");
            AbstractC5085v1 abstractC5085v1 = (AbstractC5085v1) viewDataBindingF;
            int childCount = abstractC5085v1.f54182B.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = abstractC5085v1.f54182B.getChildAt(i10);
                C4448t.d(childAt, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView = (TextView) childAt;
                f1.d(textView, isEnable ? R$color.f37726b4 : R$color.f37729g3);
                textView.setEnabled(isEnable);
                if (i10 < 0 || i10 > C4423q.m(stage.Hn())) {
                    textView.setVisibility(8);
                } else {
                    EntryRequestAreaInfo entryRequestAreaInfo = stage.Hn().get(i10);
                    f1.j(textView, entryRequestAreaInfo != null ? entryRequestAreaInfo.Gn() : null);
                }
            }
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.c
        public void g(jp.tokyodisneyresort.portalapp.ui.entryrequest.a entryRequestTimeitem) {
            C4448t.f(entryRequestTimeitem, "entryRequestTimeitem");
            ViewDataBinding viewDataBindingF = f();
            AbstractC5085v1 abstractC5085v1 = viewDataBindingF instanceof AbstractC5085v1 ? (AbstractC5085v1) viewDataBindingF : null;
            if (abstractC5085v1 == null) {
                return;
            }
            jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow timeRow = entryRequestTimeitem instanceof jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow ? (jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow) entryRequestTimeitem : null;
            if (timeRow == null) {
                return;
            }
            EntryRequestFacilityStage entryRequestFacilityStage = timeRow.getEntryRequestFacilityStage();
            Context context = this.parent.getContext();
            C4448t.e(context, "getContext(...)");
            String strL = l(context, entryRequestFacilityStage.Mn(), entryRequestFacilityStage.In(), timeRow.getFacilityCategory());
            TextView curtainTimeText = abstractC5085v1.f54186y;
            C4448t.e(curtainTimeText, "curtainTimeText");
            f1.j(curtainTimeText, strL);
            TextView statusText = abstractC5085v1.f54183C;
            C4448t.e(statusText, "statusText");
            f1.j(statusText, entryRequestFacilityStage.Pn());
            TextView announceText = abstractC5085v1.f54184w;
            C4448t.e(announceText, "announceText");
            f1.j(announceText, entryRequestFacilityStage.Fn());
            int i10 = C4448t.a(entryRequestFacilityStage.Gn(), Boolean.TRUE) ? R$color.f37732o2 : R$color.f37726b4;
            TextView announceText2 = abstractC5085v1.f54184w;
            C4448t.e(announceText2, "announceText");
            f1.d(announceText2, i10);
            Boolean boolJn = entryRequestFacilityStage.Jn();
            boolean zBooleanValue = boolJn != null ? boolJn.booleanValue() : false;
            Boolean boolNn = entryRequestFacilityStage.Nn();
            boolean zBooleanValue2 = boolNn != null ? boolNn.booleanValue() : false;
            if (zBooleanValue && zBooleanValue2) {
                k(entryRequestFacilityStage);
            } else if (zBooleanValue2) {
                j(entryRequestFacilityStage);
            } else {
                i(entryRequestFacilityStage);
            }
        }

        public final void h(jp.tokyodisneyresort.portalapp.ui.entryrequest.a item, jp.tokyodisneyresort.portalapp.ui.entryrequest.a selectedItem) {
            C4448t.f(item, "item");
            if (selectedItem != null) {
                ViewDataBinding viewDataBindingF = f();
                C4448t.d(viewDataBindingF, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.databinding.CustomEntryRequestTimeBinding");
                ((AbstractC5085v1) viewDataBindingF).f54181A.setChecked(C4448t.a(item, selectedItem));
            }
        }
    }

    public /* synthetic */ c(ViewGroup viewGroup, int i10, C4440k c4440k) {
        this(viewGroup, i10);
    }

    public abstract void g(jp.tokyodisneyresort.portalapp.ui.entryrequest.a entryRequestTimeitem);

    private c(ViewGroup viewGroup, int i10) {
        super(viewGroup, i10);
    }
}
