package vt;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.collection.d0;
import au.w;
import au.x;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.MarkerOptions;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.baidu.clusterutil.clustering.Cluster;
import com.disney.wdpro.baidu.clusterutil.clustering.view.DefaultClusterRenderer;
import com.disney.wdpro.baidu.clusterutil.ui.IconGenerator;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.maps.pins.baidu.BaiduFinderClusterItem;
import ls.i2;
import ls.j2;
import ls.l2;
import ls.n2;
import qs.v;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class g extends DefaultClusterRenderer<BaiduFinderClusterItem> {
    private final BaiduMap baiduMap;
    private final d0<String, BitmapDescriptor> cache;
    private final y0 facilityConfig;
    private final v facilityStatusRule;
    private final qt.j facilityTypeContainer;
    private final e mClusterManager;
    private final TextView mClusterNumberTextView;
    private final View mClusterPinView;
    private final Context mContext;
    protected final IconGenerator mIconGenerator;
    private final TextView mItemPinFacilityTypeIcon;
    private final View mItemPinView;
    private final TextView mLabelTextView;
    private final TextView mNumberTextView;
    private final View mWaitTimePinView;
    private boolean showFacilityPin;
    private final StringBuffer tempCacheKey;

    public g(Context context, BaiduMap baiduMap, e eVar, v vVar) {
        super(context, baiduMap, eVar);
        this.mContext = context;
        this.mClusterManager = eVar;
        IconGenerator iconGenerator = new IconGenerator(context);
        this.mIconGenerator = iconGenerator;
        iconGenerator.setBackground(null);
        this.baiduMap = baiduMap;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        View viewInflate = layoutInflaterFrom.inflate(l2.map_waittime_pin, (ViewGroup) null);
        this.mWaitTimePinView = viewInflate;
        View viewInflate2 = layoutInflaterFrom.inflate(l2.map_cluster_pin, (ViewGroup) null);
        this.mClusterPinView = viewInflate2;
        View viewInflate3 = layoutInflaterFrom.inflate(l2.map_item_pin, (ViewGroup) null);
        this.mItemPinView = viewInflate3;
        this.mItemPinFacilityTypeIcon = (TextView) viewInflate3.findViewById(j2.img_facility_type);
        TextView textView = (TextView) viewInflate.findViewById(j2.txt_number);
        this.mNumberTextView = textView;
        TextView textView2 = (TextView) viewInflate.findViewById(j2.txt_label);
        this.mLabelTextView = textView2;
        textView.setTypeface(com.disney.wdpro.support.font.a.c(context), 1);
        textView2.setTypeface(com.disney.wdpro.support.font.a.e(context));
        this.mClusterNumberTextView = (TextView) viewInflate2.findViewById(j2.txt_number);
        this.cache = new d0<>(50);
        this.tempCacheKey = new StringBuffer();
        ls.a aVarK = ((ls.b) context.getApplicationContext()).k();
        this.facilityTypeContainer = aVarK.f();
        this.facilityStatusRule = vVar;
        this.facilityConfig = aVarK.e();
    }

    private BitmapDescriptor q(IconGenerator iconGenerator, String str) {
        BitmapDescriptor bitmapDescriptor = (BitmapDescriptor) this.cache.get(str);
        if (bitmapDescriptor != null) {
            return bitmapDescriptor;
        }
        BitmapDescriptor bitmapDescriptorFromBitmap = BitmapDescriptorFactory.fromBitmap(iconGenerator.makeIcon());
        this.cache.put(str, bitmapDescriptorFromBitmap);
        return bitmapDescriptorFromBitmap;
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.view.DefaultClusterRenderer
    protected void onBeforeClusterRendered(Cluster<BaiduFinderClusterItem> cluster, MarkerOptions markerOptions) {
        this.tempCacheKey.setLength(0);
        String string = Integer.toString(cluster.getSize());
        this.mClusterNumberTextView.setText(string);
        this.mIconGenerator.setContentView(this.mClusterPinView);
        StringBuffer stringBuffer = this.tempCacheKey;
        stringBuffer.append("clusterSize");
        stringBuffer.append(string);
        markerOptions.icon(q(this.mIconGenerator, this.tempCacheKey.toString())).anchor(0.5f, 1.0f);
    }

    public void p(boolean z) {
        this.showFacilityPin = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.wdpro.baidu.clusterutil.clustering.view.DefaultClusterRenderer
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void onBeforeClusterItemRendered(BaiduFinderClusterItem baiduFinderClusterItem, MarkerOptions markerOptions) {
        this.tempCacheKey.setLength(0);
        x xVarX = baiduFinderClusterItem.X();
        ws.i iVarN = this.mClusterManager.n();
        boolean z = true;
        for (x xVar : baiduFinderClusterItem.o1()) {
            if (iVarN != null) {
                String strJ = iVarN.j(xVar);
                boolean zH = this.facilityStatusRule.h(xVar, iVarN);
                boolean z2 = !zH;
                this.mNumberTextView.setText(strJ);
                StringBuffer stringBuffer = this.tempCacheKey;
                stringBuffer.append("wait");
                stringBuffer.append(strJ);
                this.mClusterManager.A(baiduFinderClusterItem, xVar.getId());
                if (zH) {
                    xVarX = xVar;
                    z = z2;
                    break;
                }
                z = z2;
            }
        }
        if (z || this.showFacilityPin) {
            w wVarF1 = xVarX.F1();
            if (wVarF1.getType() != null) {
                String strM1 = xVarX.M1(this.mContext);
                this.tempCacheKey.append(UXProxyConstants.FlowControl.TYPE_KEY);
                if (baiduFinderClusterItem.a()) {
                    if (baiduFinderClusterItem.c(this.mContext)) {
                        strM1 = v80.m.a("e302");
                        this.tempCacheKey.append("PinStackDistinct");
                    } else {
                        this.tempCacheKey.append("PinStack");
                    }
                }
                this.mItemPinFacilityTypeIcon.setTypeface(h4.h.h(this.mContext, i2.peptasia));
                this.mItemPinFacilityTypeIcon.setText(strM1);
                this.tempCacheKey.append(wVarF1);
                this.tempCacheKey.append(strM1);
            }
            this.mIconGenerator.setContentView(this.mItemPinView);
        } else {
            this.mLabelTextView.setText(bp.m.a(this.mContext.getString(n2.common_min_wait)));
            this.mIconGenerator.setContentView(this.mWaitTimePinView);
        }
        markerOptions.icon(q(this.mIconGenerator, this.tempCacheKey.toString())).anchor(0.5f, 1.0f);
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.view.DefaultClusterRenderer
    protected boolean shouldRenderAsCluster(Cluster<BaiduFinderClusterItem> cluster) {
        return cluster.getSize() > 2 && this.baiduMap.getMapStatus().zoom < this.baiduMap.getMaxZoomLevel();
    }
}
