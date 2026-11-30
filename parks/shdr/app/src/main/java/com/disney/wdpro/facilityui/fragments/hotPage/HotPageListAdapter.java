package com.disney.wdpro.facilityui.fragments.hotPage;

import android.content.Context;
import android.graphics.Bitmap;
import android.location.Location;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.bumptech.glide.load.MultiTransformation;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.wdpro.commons.CommonsMapConfiguration;
import com.disney.wdpro.commons.monitor.LocationMonitor;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.FacilityBaseAdapter;
import com.disney.wdpro.facilityui.adapters.FacilityBaseHolder;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.DistancesUtils;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.permission.PermissionUtils;
import com.disney.wdpro.support.permission.checker.DoubleChecker;
import com.disney.wdpro.support.util.ViewExtensionKt;
import com.disney.wdpro.support.util.glide.GlideUtilKt;
import com.disney.wdpro.tangram.util.TangramUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0006H\u0016J\u0014\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\bH\u0002J\u0012\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\u0002H\u0002J\u0014\u0010&\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010'\u001a\u00020(H\u0002J\n\u0010)\u001a\u0004\u0018\u00010*H\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/hotPage/HotPageListAdapter;", "Lcom/disney/wdpro/facilityui/adapters/FacilityBaseAdapter;", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "context", "Landroid/content/Context;", "layoutRes", "", "data", "", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "geoLocationUtil", "Lcom/disney/shdr/geo_location/GeoLocationUtil;", "mapConfiguration", "Lcom/disney/wdpro/commons/CommonsMapConfiguration;", "locationMonitor", "Lcom/disney/wdpro/commons/monitor/LocationMonitor;", "<init>", "(Landroid/content/Context;ILjava/util/List;Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;Lcom/disney/shdr/geo_location/GeoLocationUtil;Lcom/disney/wdpro/commons/CommonsMapConfiguration;Lcom/disney/wdpro/commons/monitor/LocationMonitor;)V", "getContext", "()Landroid/content/Context;", "getFacilityUIManager", "()Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "getGeoLocationUtil", "()Lcom/disney/shdr/geo_location/GeoLocationUtil;", "getMapConfiguration", "()Lcom/disney/wdpro/commons/CommonsMapConfiguration;", "convert", "", "holderFacility", "Lcom/disney/wdpro/facilityui/adapters/FacilityBaseHolder;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "getBitmapTransFormationList", "Lcom/bumptech/glide/load/Transformation;", "Landroid/graphics/Bitmap;", "getLocationString", "", "finderItem", "getLocationStringByFinderItem", "isInPark", "", "getLocation", "Landroid/location/Location;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HotPageListAdapter extends FacilityBaseAdapter<FinderItem> {
    private final Context context;
    private final FacilityUIManager facilityUIManager;
    private final GeoLocationUtil geoLocationUtil;
    private final LocationMonitor locationMonitor;
    private final CommonsMapConfiguration mapConfiguration;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotPageListAdapter(Context context, int i, List<FinderItem> data, FacilityUIManager facilityUIManager, GeoLocationUtil geoLocationUtil, CommonsMapConfiguration commonsMapConfiguration, LocationMonitor locationMonitor) {
        super(context, i, data);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(geoLocationUtil, "geoLocationUtil");
        this.context = context;
        this.facilityUIManager = facilityUIManager;
        this.geoLocationUtil = geoLocationUtil;
        this.mapConfiguration = commonsMapConfiguration;
        this.locationMonitor = locationMonitor;
    }

    private final List<Transformation<Bitmap>> getBitmapTransFormationList() {
        return CollectionsKt.mutableListOf(new CenterCrop(), new RoundedCorners((int) ViewExtensionKt.getToPx(8)));
    }

    private final Location getLocation() {
        LocationMonitor locationMonitor = this.locationMonitor;
        Location lastKnownLocation = locationMonitor != null ? locationMonitor.getLastKnownLocation(true) : null;
        if (lastKnownLocation != null) {
            return lastKnownLocation;
        }
        LocationMonitor locationMonitor2 = this.locationMonitor;
        if (locationMonitor2 != null) {
            locationMonitor2.scheduleSingleLocationUpdate(true);
        }
        LocationMonitor locationMonitor3 = this.locationMonitor;
        if (locationMonitor3 != null) {
            return locationMonitor3.getLastKnownLocation(true);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0061  */
    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    /* JADX WARN: Code duplicated, block: B:33:0x006d  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:40:0x008b  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e0 A[LOOP:0: B:41:0x00a8->B:49:0x00e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d8 A[EDGE_INSN: B:51:0x00d8->B:46:0x00d8 BREAK  A[LOOP:0: B:41:0x00a8->B:49:0x00e0], SYNTHETIC] */
    private final String getLocationString(FinderItem finderItem) {
        double user_lat;
        double d;
        double d2;
        Iterator<T> it;
        Object next;
        double d3;
        double dDistanceOfTwoPoints;
        Object obj;
        Object next2;
        double d4;
        double dDistanceOfTwoPoints2;
        Location location;
        FacilityUIManager facilityUIManager = this.facilityUIManager;
        Object obj2 = null;
        List<String> listFindInHereFacility = facilityUIManager != null ? facilityUIManager.findInHereFacility(finderItem.getId()) : null;
        FacilityUIManager facilityUIManager2 = this.facilityUIManager;
        List<FinderItem> finderItemsByIds = facilityUIManager2 != null ? facilityUIManager2.getFinderItemsByIds(listFindInHereFacility) : null;
        List<FinderItem> list = finderItemsByIds;
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (!isInPark()) {
            return getLocationStringByFinderItem((FinderItem) CollectionsKt.firstOrNull((List) finderItemsByIds));
        }
        List<FinderItem> list2 = finderItemsByIds;
        DistancesUtils distancesUtils = DistancesUtils.INSTANCE;
        double user_lat2 = distancesUtils.getUSER_LAT();
        double user_lng = TangramUtils.DEFAULT_ZERO_MARGIN;
        if (user_lat2 == TangramUtils.DEFAULT_ZERO_MARGIN) {
            Location location2 = getLocation();
            if (location2 != null) {
                user_lat = location2.getLatitude();
            } else {
                d = 0.0d;
            }
            if (distancesUtils.getUSER_LNG() == TangramUtils.DEFAULT_ZERO_MARGIN) {
                location = getLocation();
                if (location != null) {
                    user_lng = location.getLongitude();
                }
            } else {
                user_lng = distancesUtils.getUSER_LNG();
            }
            d2 = user_lng;
            it = list2.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    FinderItem finderItem2 = (FinderItem) next;
                    double latitude = finderItem2.getFacility().getLatitude();
                    double longitude = finderItem2.getFacility().getLongitude();
                    d3 = d;
                    dDistanceOfTwoPoints = distancesUtils.DistanceOfTwoPoints(d3, d2, latitude, longitude);
                    obj = next;
                    while (true) {
                        next2 = it.next();
                        FinderItem finderItem3 = (FinderItem) next2;
                        d4 = d3;
                        dDistanceOfTwoPoints2 = DistancesUtils.INSTANCE.DistanceOfTwoPoints(d4, d2, finderItem3.getFacility().getLatitude(), finderItem3.getFacility().getLongitude());
                        if (Double.compare(dDistanceOfTwoPoints, dDistanceOfTwoPoints2) > 0) {
                            dDistanceOfTwoPoints = dDistanceOfTwoPoints2;
                            obj = next2;
                        }
                        if (!it.hasNext()) {
                            break;
                        }
                        d3 = d4;
                    }
                    obj2 = obj;
                } else {
                    obj2 = next;
                }
            }
            return getLocationStringByFinderItem((FinderItem) obj2);
        }
        user_lat = distancesUtils.getUSER_LAT();
        d = user_lat;
        if (distancesUtils.getUSER_LNG() == TangramUtils.DEFAULT_ZERO_MARGIN) {
            location = getLocation();
            if (location != null) {
                user_lng = location.getLongitude();
            }
        } else {
            user_lng = distancesUtils.getUSER_LNG();
        }
        d2 = user_lng;
        it = list2.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                obj2 = next;
            } else {
                FinderItem finderItem4 = (FinderItem) next;
                double latitude2 = finderItem4.getFacility().getLatitude();
                double longitude2 = finderItem4.getFacility().getLongitude();
                d3 = d;
                dDistanceOfTwoPoints = distancesUtils.DistanceOfTwoPoints(d3, d2, latitude2, longitude2);
                obj = next;
                while (true) {
                    next2 = it.next();
                    FinderItem finderItem5 = (FinderItem) next2;
                    d4 = d3;
                    dDistanceOfTwoPoints2 = DistancesUtils.INSTANCE.DistanceOfTwoPoints(d4, d2, finderItem5.getFacility().getLatitude(), finderItem5.getFacility().getLongitude());
                    if (Double.compare(dDistanceOfTwoPoints, dDistanceOfTwoPoints2) > 0) {
                        dDistanceOfTwoPoints = dDistanceOfTwoPoints2;
                        obj = next2;
                    }
                    if (!it.hasNext()) {
                        break;
                        break;
                    }
                    d3 = d4;
                }
                obj2 = obj;
            }
        }
        return getLocationStringByFinderItem((FinderItem) obj2);
    }

    private final String getLocationStringByFinderItem(FinderItem finderItem) {
        Spanned spannedFromHtml = Html.fromHtml(finderItem != null ? finderItem.getName() : null);
        if (spannedFromHtml != null) {
            return spannedFromHtml.toString();
        }
        return null;
    }

    private final boolean isInPark() {
        return PermissionUtils.locationGranted(this.context, new DoubleChecker()) && this.geoLocationUtil.isInParkBounds(this.context);
    }

    @Override // com.disney.wdpro.facilityui.adapters.FacilityBaseAdapter
    public void convert(FacilityBaseHolder holderFacility, int position) {
        Intrinsics.checkNotNullParameter(holderFacility, "holderFacility");
        if (getData().isEmpty()) {
            return;
        }
        FinderItem finderItem = getData().get(position);
        Facility facility = finderItem.getFacility();
        AppCompatImageView appCompatImageView = (AppCompatImageView) holderFacility.getView(R.id.hotPageListItemImage);
        TextView textView = (TextView) holderFacility.getView(R.id.hotPageListItemTitle);
        TextView textView2 = (TextView) holderFacility.getView(R.id.hotPageListItemDescribe);
        ImageView imageView = (ImageView) holderFacility.getView(R.id.hotPageListItemLocationImg);
        TextView textView3 = (TextView) holderFacility.getView(R.id.hotPageListItemLocation);
        TextView textView4 = (TextView) holderFacility.getView(R.id.hotPageListItemLastText);
        GlideUtilKt.loadUriWithDisneyStyle(appCompatImageView, facility.getListImageUrl(), new MultiTransformation(getBitmapTransFormationList()));
        textView.setText(facility.getName());
        textView2.setText(Html.fromHtml(facility.getDescription()));
        String locationString = getLocationString(finderItem);
        textView3.setText(locationString);
        if (TextUtils.isEmpty(locationString)) {
            imageView.setVisibility(4);
        } else {
            imageView.setVisibility(0);
        }
        if (position == getData().size() - 1) {
            textView4.setVisibility(0);
        } else {
            textView4.setVisibility(8);
        }
    }

    public final Context getContext() {
        return this.context;
    }

    public final FacilityUIManager getFacilityUIManager() {
        return this.facilityUIManager;
    }

    public final GeoLocationUtil getGeoLocationUtil() {
        return this.geoLocationUtil;
    }

    public final CommonsMapConfiguration getMapConfiguration() {
        return this.mapConfiguration;
    }
}
