package com.disney.wdpro.wayfindingui.ui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.wayfinding.model.e;
import com.disney.wdpro.wayfinding.model.g;
import com.disney.wdpro.wayfindingui.dataModels.d;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.common.collect.q1;
import gp.w;
import java.util.ArrayList;
import java.util.List;
import r90.c;
import r90.f;
import r90.h;
import r90.i;
import r90.j;

/* JADX INFO: loaded from: classes30.dex */
public class a extends RecyclerView.h<RecyclerView.g0> {
    private final Context context;
    private int currentStep;
    private final String destinationFacilityText;
    private final w destinationFacilityType;
    private Animation fadeInAnimation;
    private Animation fadeOutAnimation;
    private final l glueTextUtil;
    private List<com.disney.wdpro.wayfindingui.dataModels.b> stepInfoList = q1.i();

    /* JADX INFO: renamed from: com.disney.wdpro.wayfindingui.ui.adapters.a$a, reason: collision with other inner class name */
    public static class C0007a extends RecyclerView.g0 {
        protected TextView departureHeader;
        protected TextView departureText;
        protected TextView destinationHeader;
        protected TextView destinationText;
        protected TextView transportationIcon;
        protected TextView transportationScheduleText;

        public C0007a(View view) {
            super(view);
            this.transportationIcon = (TextView) view.findViewById(f.transportation_icon);
            this.transportationScheduleText = (TextView) view.findViewById(f.transportation_schedule);
            this.departureText = (TextView) view.findViewById(f.step_departure);
            this.destinationText = (TextView) view.findViewById(f.step_destination);
            this.departureHeader = (TextView) view.findViewById(f.step_departure_header);
            this.destinationHeader = (TextView) view.findViewById(f.step_destination_header);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(com.disney.wdpro.wayfindingui.dataModels.b bVar) {
            d dVarK = bVar.k();
            boolean zM = bVar.m();
            if (dVarK != null) {
                this.transportationIcon.setText(dVarK.getIconResource());
                TextView textView = this.transportationIcon;
                textView.setTextColor(androidx.core.content.a.getColor(textView.getContext(), c.dark_blue));
            }
            if (zM) {
                this.departureText.setText(bVar.c());
            } else {
                this.departureText.setText(bVar.h());
                this.destinationText.setText(bVar.g());
                this.transportationScheduleText.setText(bVar.j());
                this.departureHeader.setText(bVar.i());
            }
            this.destinationHeader.setVisibility(zM ? 8 : 0);
            this.departureHeader.setVisibility(zM ? 8 : 0);
            this.destinationText.setVisibility(zM ? 8 : 0);
            this.transportationScheduleText.setVisibility(zM ? 8 : 0);
        }
    }

    public class b extends RecyclerView.g0 {
        protected TextView detailIcon;
        protected TextView detailIconSubtext;
        protected View detailStroke;
        protected TextView detailTextAdditional;
        protected TextView detailTextDestination;
        protected TextView detailTextDirection;
        private View legalDisclaimer;
        protected LinearLayout listItem;
        protected View pathDotDestination;
        protected View pathLineBottom;
        protected View pathLineTop;

        public b(View view) {
            super(view);
            this.listItem = (LinearLayout) view.findViewById(f.route_list_item);
            this.pathLineTop = view.findViewById(f.route_path_line_top);
            this.pathLineBottom = view.findViewById(f.route_path_line_bottom);
            this.pathDotDestination = view.findViewById(f.route_path_dot_destination);
            this.detailIcon = (TextView) view.findViewById(f.route_detail_icon);
            this.detailIconSubtext = (TextView) view.findViewById(f.route_detail_icon_subtext);
            this.detailTextDirection = (TextView) view.findViewById(f.route_detail_text_direction);
            this.detailTextAdditional = (TextView) view.findViewById(f.route_detail_text_additional);
            this.detailTextDestination = (TextView) view.findViewById(f.route_detail_text_destination);
            this.detailStroke = view.findViewById(f.route_detail_stroke);
            this.legalDisclaimer = view.findViewById(f.legal_disclaimer);
        }

        private void e(boolean z) {
            if (z) {
                this.legalDisclaimer.setVisibility(0);
                this.detailStroke.setVisibility(8);
            } else {
                this.detailStroke.setVisibility(0);
                this.legalDisclaimer.setVisibility(8);
            }
        }

        public CharSequence c() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.detailTextDirection.getText());
            sb.append(' ');
            sb.append(this.detailTextDestination.getText());
            sb.append(this.detailTextAdditional.getText());
            return sb.subSequence(0, sb.length());
        }

        public void d(com.disney.wdpro.wayfindingui.dataModels.b bVar, boolean z, boolean z2) {
            int iconResource;
            String strD = bVar.d();
            if (strD == null || strD.isEmpty()) {
                this.detailTextAdditional.setVisibility(8);
            } else {
                this.detailTextAdditional.setVisibility(0);
                this.detailTextAdditional.setText(strD);
            }
            String strE = bVar.e();
            if (strE.isEmpty()) {
                this.detailTextDirection.setVisibility(8);
            } else {
                this.detailTextDirection.setText(strE);
                this.detailTextDirection.setVisibility(0);
            }
            if (!strE.isEmpty() || bVar.n()) {
                this.detailTextDestination.setText(bVar.f().isEmpty() ? a.this.destinationFacilityText : bVar.f());
                this.detailTextDirection.setVisibility(0);
            } else {
                this.detailTextDestination.setText(bVar.e().isEmpty() ? a.this.destinationFacilityText : bVar.e());
                this.detailTextDirection.setVisibility(8);
            }
            if (z) {
                this.detailTextDirection.setTextAppearance(a.this.context, j.Step_Direction_Selected);
                this.detailTextDestination.setTextAppearance(a.this.context, j.Step_Destination_Selected);
                this.detailTextAdditional.setTextAppearance(a.this.context, j.Step_Direction_Selected);
            } else {
                this.detailTextDirection.setTextAppearance(a.this.context, j.Step_Direction);
                this.detailTextDestination.setTextAppearance(a.this.context, j.Step_Destination);
                this.detailTextAdditional.setTextAppearance(a.this.context, j.Step_Direction);
            }
            int color = androidx.core.content.a.getColor(a.this.context, z2 ? c.text_gray : c.text_dark_blue);
            this.detailTextDirection.setTextColor(color);
            this.detailTextDestination.setTextColor(color);
            this.detailTextAdditional.setTextColor(color);
            if (bVar.o()) {
                this.pathLineBottom.setVisibility(0);
                this.pathLineTop.setVisibility(4);
                this.pathDotDestination.setVisibility(0);
                this.listItem.setPadding(0, 40, 0, 0);
            } else if (bVar.n()) {
                this.pathLineBottom.setVisibility(4);
                this.pathLineTop.setVisibility(0);
                this.pathDotDestination.setVisibility(0);
                this.listItem.setPadding(0, 0, 0, 0);
            } else {
                this.pathLineBottom.setVisibility(0);
                this.pathLineTop.setVisibility(0);
                this.pathDotDestination.setVisibility(8);
                this.listItem.setPadding(0, 0, 0, 0);
            }
            this.pathLineBottom.setBackgroundColor(androidx.core.content.a.getColor(a.this.context, c.color_route_path_walking));
            String strC = a.this.glueTextUtil.c(a.this.context.getResources().getString(i.cb_maneuver_continue_check));
            if (!bVar.m() && !bVar.f().contains(strC) && !bVar.d().contains(strC)) {
                if (bVar.n()) {
                    iconResource = a.this.destinationFacilityType != null ? a.this.destinationFacilityType.getFinderIcon() : i.icon_location_pin;
                } else {
                    iconResource = bVar.k().getIconResource();
                }
                this.detailIcon.setText(iconResource);
                this.detailIcon.setTextColor(color);
                this.detailIcon.setVisibility(0);
                this.detailIconSubtext.setVisibility(8);
            } else if (bVar.l() == null || bVar.l().getIconResource() == 0) {
                this.detailIcon.setVisibility(8);
            } else {
                this.detailIcon.setText(bVar.n() ? a.this.destinationFacilityType.getFinderIcon() : bVar.l().getIconResource());
                this.detailIcon.setTextColor(color);
                this.detailIcon.setVisibility(0);
            }
            this.detailStroke.setVisibility(0);
            if (z) {
                a.g0(this.listItem, c());
            }
            e(bVar.n());
        }
    }

    public a(Context context, List<e> list, int i, String str, w wVar, l lVar) {
        this.currentStep = 0;
        this.glueTextUtil = lVar;
        this.context = context;
        f0(list);
        this.destinationFacilityText = str;
        this.currentStep = i;
        this.destinationFacilityType = wVar;
        if (this.fadeInAnimation == null) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(BitmapDescriptorFactory.HUE_RED, 1.0f);
            this.fadeInAnimation = alphaAnimation;
            alphaAnimation.setFillAfter(true);
            this.fadeInAnimation.setDuration(500L);
            this.fadeInAnimation.setInterpolator(new AccelerateInterpolator());
        }
        if (this.fadeOutAnimation == null) {
            AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, BitmapDescriptorFactory.HUE_RED);
            this.fadeOutAnimation = alphaAnimation2;
            alphaAnimation2.setFillAfter(true);
            this.fadeOutAnimation.setDuration(500L);
            this.fadeOutAnimation.setInterpolator(new AccelerateInterpolator());
        }
    }

    private void f0(List<e> list) {
        ArrayList arrayListI = q1.i();
        for (int i = 0; i < list.size(); i++) {
            e eVar = list.get(i);
            com.disney.wdpro.wayfindingui.dataModels.b bVar = new com.disney.wdpro.wayfindingui.dataModels.b(eVar, this.context, this.glueTextUtil);
            if (i == 0) {
                bVar.r(com.disney.wdpro.wayfindingui.dataModels.c.TRIP_START);
            } else {
                bVar.r(com.disney.wdpro.wayfindingui.dataModels.c.MIDWAY);
            }
            if (bVar.a()) {
                bVar.q(eVar.j());
            }
            arrayListI.add(bVar);
        }
        arrayListI.add(arrayListI.size(), new com.disney.wdpro.wayfindingui.dataModels.b(this.destinationFacilityText, this.context, this.glueTextUtil));
        this.stepInfoList.clear();
        this.stepInfoList.addAll(arrayListI);
        notifyDataSetChanged();
    }

    public static void g0(View view, CharSequence charSequence) {
        if (view != null) {
            Context context = view.getContext();
            AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
            if (accessibilityManager.isEnabled()) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(16384);
                accessibilityEventObtain.setClassName(view.getClass().getName());
                accessibilityEventObtain.setPackageName(context.getPackageName());
                accessibilityEventObtain.getText().add(charSequence);
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
            }
        }
    }

    public int getItemCount() {
        List<com.disney.wdpro.wayfindingui.dataModels.b> list = this.stepInfoList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public int getItemViewType(int i) {
        return this.stepInfoList.get(i).p() ? g.WALKING.ordinal() : g.TRANSIT.ordinal();
    }

    public void h0(List<e> list) {
        this.stepInfoList.clear();
        f0(list);
        notifyDataSetChanged();
    }

    public boolean i0(int i) {
        this.currentStep = i;
        notifyDataSetChanged();
        return i == 1;
    }

    public void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        int i2 = this.currentStep;
        boolean z = i == i2;
        boolean z2 = i < i2;
        if (g.TRANSIT.ordinal() == getItemViewType(i)) {
            ((C0007a) g0Var).d(this.stepInfoList.get(i));
        } else {
            ((b) g0Var).d(this.stepInfoList.get(i), z, z2);
        }
    }

    public RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        return g.TRANSIT.ordinal() == i ? new C0007a(layoutInflaterFrom.inflate(h.transit_step_item, viewGroup, false)) : new b(layoutInflaterFrom.inflate(h.walking_step_item, viewGroup, false));
    }
}
