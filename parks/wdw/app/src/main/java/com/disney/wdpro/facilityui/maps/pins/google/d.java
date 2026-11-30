package com.disney.wdpro.facilityui.maps.pins.google;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.collection.d0;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.facilityui.business.v;
import com.disney.wdpro.facilityui.event.i;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.k2;
import com.disney.wdpro.facilityui.m2;
import com.disney.wdpro.facilityui.maps.provider.google.x0;
import com.disney.wdpro.facilityui.o2;
import com.disney.wdpro.support.util.p;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import gp.w;
import gp.x;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class d extends md0.h<GoogleFinderClusterItem> implements com.disney.wdpro.facilityui.maps.provider.google.a<GoogleFinderClusterItem> {
    private final d0<String, BitmapDescriptor> cache;
    private y0 facilityConfig;
    private final v facilityStatusRule;
    private final c mClusterManager;
    private final TextView mClusterNumberTextView;
    private final View mClusterPinView;
    private final Context mContext;
    protected final rd0.b mIconGenerator;
    private final TextView mItemPinFacilityTypeImage;
    private final View mItemPinView;
    private final TextView mLabelTextView;
    private final TextView mNumberTextView;
    private final TextView mStackPinCountText;
    private final View mStackPinView;
    private final View mWaitTimePinView;
    private x0 onClusterCompletedListener;
    private boolean showFacilityPin;
    private final StringBuffer tempCacheKey;

    public d(Context context, GoogleMap googleMap, ld0.c<GoogleFinderClusterItem> cVar, v vVar) {
        super(context, googleMap, cVar);
        this.mContext = context;
        this.mClusterManager = (c) cVar;
        rd0.b bVar = new rd0.b(context);
        this.mIconGenerator = bVar;
        bVar.e((Drawable) null);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        View viewInflate = layoutInflaterFrom.inflate(m2.map_waittime_pin, (ViewGroup) null);
        this.mWaitTimePinView = viewInflate;
        View viewInflate2 = layoutInflaterFrom.inflate(m2.map_cluster_pin, (ViewGroup) null);
        this.mClusterPinView = viewInflate2;
        View viewInflate3 = layoutInflaterFrom.inflate(m2.map_stack_pin, (ViewGroup) null);
        this.mStackPinView = viewInflate3;
        View viewInflate4 = layoutInflaterFrom.inflate(m2.map_item_pin, (ViewGroup) null);
        this.mItemPinView = viewInflate4;
        this.mItemPinFacilityTypeImage = (TextView) viewInflate4.findViewById(k2.img_facility_type);
        this.mStackPinCountText = (TextView) viewInflate3.findViewById(k2.txt_count);
        TextView textView = (TextView) viewInflate.findViewById(k2.txt_number);
        this.mNumberTextView = textView;
        TextView textView2 = (TextView) viewInflate.findViewById(k2.txt_label);
        this.mLabelTextView = textView2;
        textView.setTypeface(com.disney.wdpro.support.font.a.d(context), 1);
        textView2.setTypeface(com.disney.wdpro.support.font.a.g(context));
        this.mClusterNumberTextView = (TextView) viewInflate2.findViewById(k2.txt_number);
        this.cache = new d0<>(50);
        this.tempCacheKey = new StringBuffer();
        this.facilityConfig = ((com.disney.wdpro.facilityui.b) context.getApplicationContext()).q().a();
        this.facilityStatusRule = vVar;
    }

    private BitmapDescriptor g0(ld0.a<GoogleFinderClusterItem> aVar) {
        this.tempCacheKey.setLength(0);
        String string = Integer.toString(aVar.getSize());
        this.mClusterNumberTextView.setText(string);
        this.mIconGenerator.g(this.mClusterPinView);
        StringBuffer stringBuffer = this.tempCacheKey;
        stringBuffer.append("clusterSize");
        stringBuffer.append(string);
        return i0(this.mIconGenerator, this.tempCacheKey.toString());
    }

    private BitmapDescriptor i0(rd0.b bVar, String str) {
        BitmapDescriptor bitmapDescriptor = (BitmapDescriptor) this.cache.get(str);
        if (bitmapDescriptor != null) {
            return bitmapDescriptor;
        }
        BitmapDescriptor bitmapDescriptorFromBitmap = BitmapDescriptorFactory.fromBitmap(bVar.c());
        this.cache.put(str, bitmapDescriptorFromBitmap);
        return bitmapDescriptorFromBitmap;
    }

    protected void Z(ld0.a<GoogleFinderClusterItem> aVar, MarkerOptions markerOptions) {
        markerOptions.icon(g0(aVar)).infoWindowAnchor(0.5f, 1.0f);
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.google.a
    public void c(@Nullable x0<GoogleFinderClusterItem> x0Var) {
        this.onClusterCompletedListener = x0Var;
    }

    protected void d0(ld0.a<GoogleFinderClusterItem> aVar, Marker marker) {
        marker.setIcon(g0(aVar));
    }

    protected boolean f0(ld0.a<GoogleFinderClusterItem> aVar) {
        return aVar.getSize() > 2;
    }

    public void h0(boolean z) {
        this.showFacilityPin = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public void Y(GoogleFinderClusterItem googleFinderClusterItem, MarkerOptions markerOptions) {
        this.tempCacheKey.setLength(0);
        x facility = googleFinderClusterItem.getFacility();
        i iVarS = this.mClusterManager.s();
        boolean z = true;
        for (x xVar : googleFinderClusterItem.m1()) {
            if (iVarS != null) {
                String strK = iVarS.k(xVar);
                boolean zH = this.facilityStatusRule.h(xVar, iVarS);
                boolean z2 = !zH;
                this.mNumberTextView.setText(strK);
                StringBuffer stringBuffer = this.tempCacheKey;
                stringBuffer.append("wait");
                stringBuffer.append(strK);
                if (zH) {
                    facility = xVar;
                    z = z2;
                    break;
                }
                z = z2;
            }
        }
        if (z || this.showFacilityPin) {
            w buildingFacilityType = facility.getBuildingFacilityType();
            if (buildingFacilityType.getType() != null) {
                String finderIcon = facility.getFinderIcon(this.mContext);
                StringBuffer stringBuffer2 = this.tempCacheKey;
                stringBuffer2.append("type");
                stringBuffer2.append(buildingFacilityType);
                if (googleFinderClusterItem.a()) {
                    if (googleFinderClusterItem.d(this.mContext)) {
                        this.tempCacheKey.append("PinStackDistinct");
                        finderIcon = p.a(gp.v.DEFAULT_HEX_ICON);
                    } else {
                        this.tempCacheKey.append("PinStack");
                    }
                }
                this.mItemPinFacilityTypeImage.setTypeface(l4.h.h(this.mContext, j2.peptasia));
                this.mItemPinFacilityTypeImage.setText(finderIcon);
            }
            this.mIconGenerator.g(this.mItemPinView);
            markerOptions.snippet(this.mContext.getString(o2.facility_pin_name) + facility.getName());
        } else {
            this.mLabelTextView.setText(m.a(this.mContext.getString(o2.common_min_wait)));
            this.mIconGenerator.g(this.mWaitTimePinView);
            markerOptions.snippet(this.mContext.getString(o2.wait_time_pin_value) + ((Object) this.mNumberTextView.getText()));
        }
        markerOptions.icon(i0(this.mIconGenerator, this.tempCacheKey.toString())).infoWindowAnchor(0.5f, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public void a0(GoogleFinderClusterItem googleFinderClusterItem, Marker marker) {
        super.a0(googleFinderClusterItem, marker);
        x0 x0Var = this.onClusterCompletedListener;
        if (x0Var != null) {
            x0Var.g(googleFinderClusterItem, marker);
        }
    }
}
