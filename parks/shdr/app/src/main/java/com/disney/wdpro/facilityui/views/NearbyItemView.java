package com.disney.wdpro.facilityui.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.Html;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.fragments.detail.constant.FacilityDisplayInType;
import com.disney.wdpro.facilityui.manager.FacetCategoryConfig;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.FacetCategory;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.NearbyFacility;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import com.disney.wdpro.facilityui.util.FinderDistanceUtil;
import com.disney.wdpro.facilityui.util.FinderItemUtils;
import com.disney.wdpro.facilityui.util.PropertyUtil;
import com.disney.wdpro.support.widget.CircleImageView;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import java.text.SimpleDateFormat;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0019H\u0002JN\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010&\u001a\u00020'2\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010:\u001a\u00020'2\u0006\u0010;\u001a\u00020<H\u0002J\u0010\u0010=\u001a\u00020'2\u0006\u0010;\u001a\u00020<H\u0002J\u0010\u0010>\u001a\u00020'2\u0006\u0010;\u001a\u00020<H\u0002J\u0010\u0010?\u001a\u00020'2\u0006\u0010;\u001a\u00020<H\u0002J\u0010\u0010@\u001a\u00020'2\u0006\u0010;\u001a\u00020<H\u0002J\u0010\u0010A\u001a\u00020)2\u0006\u0010;\u001a\u00020<H\u0002J\u0010\u0010B\u001a\u00020)2\u0006\u0010;\u001a\u00020<H\u0002J\u0010\u0010C\u001a\u00020)2\u0006\u0010D\u001a\u00020EH\u0002J1\u0010F\u001a\u00020)2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020E2\b\u0010J\u001a\u0004\u0018\u00010K2\b\u0010L\u001a\u0004\u0018\u00010MH\u0002¢\u0006\u0002\u0010NJ)\u0010O\u001a\u00020E2\u0006\u0010G\u001a\u00020H2\b\u0010J\u001a\u0004\u0018\u00010K2\b\u0010L\u001a\u0004\u0018\u00010MH\u0002¢\u0006\u0002\u0010PJ\u0018\u0010Q\u001a\u00020E2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010J\u001a\u00020KH\u0002J\u0010\u0010R\u001a\u00020)2\u0006\u0010S\u001a\u00020'H\u0002J\u0010\u0010T\u001a\u00020)2\u0006\u0010S\u001a\u00020'H\u0002J\u0010\u0010U\u001a\u00020)2\u0006\u0010V\u001a\u00020EH\u0002J8\u0010W\u001a\u00020)2\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020Y2\u0006\u00102\u001a\u0002032\u0006\u0010G\u001a\u00020H2\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020^H\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006_"}, d2 = {"Lcom/disney/wdpro/facilityui/views/NearbyItemView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "geoLocationUtil", "Lcom/disney/shdr/geo_location/GeoLocationUtil;", "titleTextView", "Landroid/widget/TextView;", "defaultImageView", "Landroid/widget/ImageView;", "defaultFontImageView", "locationTextView", "locationsTextView", "distanceTextView", "imageView", "Lcom/disney/wdpro/support/widget/CircleImageView;", "dividerView", "Landroid/view/View;", "dpaLayout", "Landroid/widget/LinearLayout;", "couponLayout", "dspLayout", "showTimeLayout", "statusLayout", "Landroid/widget/RelativeLayout;", "waitTimeLayout", "timeSlotText", "showTimeTextView", "statusTextView", "waitTimeTextView", "isNearbyFacility", "", "initViews", "", "view", "initDataBindingView", "nearbyItemEntity", "Lcom/disney/wdpro/facilityui/model/NearbyFacility;", "facetCategoryConfig", "Lcom/disney/wdpro/facilityui/manager/FacetCategoryConfig;", "facilityLocationRule", "Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;", "facilityStatusRule", "Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;", "time", "Lcom/disney/wdpro/commons/Time;", "schedulesAndWaitTimesWrapper", "Lcom/disney/wdpro/facilityui/model/SchedulesAndWaitTimesWrapper;", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "shouldShowLocation", "type", "Lcom/disney/wdpro/facilityui/model/FacilityType;", "shouldShowHeight", "shouldShowDinningFacet", "shouldShowLocalImage", "isGuestService", "loadLocalImage", "loadFontIcon", "loadImage", "url", "", "setSubTextView", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "subText", "distance", "", "displayInType", "Lcom/disney/wdpro/facilityui/fragments/detail/constant/FacilityDisplayInType;", "(Lcom/disney/wdpro/facilityui/model/FinderItem;Ljava/lang/String;Ljava/lang/Double;Lcom/disney/wdpro/facilityui/fragments/detail/constant/FacilityDisplayInType;)V", "getDistance", "(Lcom/disney/wdpro/facilityui/model/FinderItem;Ljava/lang/Double;Lcom/disney/wdpro/facilityui/fragments/detail/constant/FacilityDisplayInType;)Ljava/lang/String;", "getFormatDistance", "setDPALayoutVisibility", "isVisible", "setCouponLayoutVisibility", "setDSPTextView", "text", "setShowTimeAndStatusInfo", "showTimes", "", "statusString", "waitTimes", "Lcom/disney/wdpro/facilityui/event/WaitTimesEvent;", "schedules", "Lcom/disney/wdpro/facilityui/event/SchedulesEvent;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NearbyItemView extends FrameLayout {
    private LinearLayout couponLayout;
    private TextView defaultFontImageView;
    private ImageView defaultImageView;
    private TextView distanceTextView;
    private View dividerView;
    private LinearLayout dpaLayout;
    private LinearLayout dspLayout;
    private GeoLocationUtil geoLocationUtil;
    private CircleImageView imageView;
    private boolean isNearbyFacility;
    private TextView locationTextView;
    private TextView locationsTextView;
    private LinearLayout showTimeLayout;
    private TextView showTimeTextView;
    private RelativeLayout statusLayout;
    private TextView statusTextView;
    private TextView timeSlotText;
    private TextView titleTextView;
    private LinearLayout waitTimeLayout;
    private TextView waitTimeTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyItemView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(getContext(), R.layout.nearby_item_layout, this);
        Intrinsics.checkNotNull(viewInflate);
        initViews(viewInflate);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(getContext(), R.layout.nearby_item_layout, this);
        Intrinsics.checkNotNull(viewInflate);
        initViews(viewInflate);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(getContext(), R.layout.nearby_item_layout, this);
        Intrinsics.checkNotNull(viewInflate);
        initViews(viewInflate);
    }

    private final String getDistance(FinderItem finderItem, Double distance, FacilityDisplayInType displayInType) {
        if (distance == null) {
            return "";
        }
        if (displayInType != FacilityDisplayInType.HOT_PAGE) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return getFormatDistance(context, distance.doubleValue());
        }
        Context context2 = getContext();
        GeoLocationUtil geoLocationUtil = this.geoLocationUtil;
        if (geoLocationUtil == null) {
            Intrinsics.throwUninitializedPropertyAccessException("geoLocationUtil");
            geoLocationUtil = null;
        }
        if (!FinderDistanceUtil.shouldShowDistance(finderItem, context2, geoLocationUtil)) {
            return "";
        }
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        return getFormatDistance(context3, distance.doubleValue());
    }

    private final String getFormatDistance(Context context, double distance) {
        return this.isNearbyFacility ? FinderDistanceUtil.getNearbyFacilityFormatDistance(context, distance) : FinderDistanceUtil.getFormatDistance(context, distance);
    }

    private final void initViews(View view) {
        this.titleTextView = (TextView) view.findViewById(R.id.titleTextView);
        this.defaultImageView = (ImageView) view.findViewById(R.id.defaultImageView);
        this.defaultFontImageView = (TextView) view.findViewById(R.id.defaultFontImageView);
        this.imageView = (CircleImageView) view.findViewById(R.id.imageView);
        this.locationTextView = (TextView) view.findViewById(R.id.locationTextView);
        this.locationsTextView = (TextView) view.findViewById(R.id.locationsTextView);
        this.distanceTextView = (TextView) view.findViewById(R.id.distanceTextView);
        this.timeSlotText = (TextView) view.findViewById(R.id.timeSlotText);
        this.showTimeTextView = (TextView) view.findViewById(R.id.showTimeTextView);
        this.dividerView = view.findViewById(R.id.dividerView);
        this.dpaLayout = (LinearLayout) view.findViewById(R.id.dpaLayout);
        this.couponLayout = (LinearLayout) view.findViewById(R.id.couponLayout);
        this.dspLayout = (LinearLayout) view.findViewById(R.id.dspLayout);
        this.showTimeLayout = (LinearLayout) view.findViewById(R.id.showTimeLayout);
        this.waitTimeLayout = (LinearLayout) view.findViewById(R.id.waitTimeLayout);
        this.statusLayout = (RelativeLayout) view.findViewById(R.id.statusLayout);
        this.statusTextView = (TextView) view.findViewById(R.id.statusTextView);
        this.waitTimeTextView = (TextView) view.findViewById(R.id.waitTimeTextView);
    }

    private final boolean isGuestService(FacilityType type) {
        return type.isGuestService();
    }

    private final void loadFontIcon(FacilityType type) {
        ImageView imageView = this.defaultImageView;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultImageView");
            imageView = null;
        }
        imageView.setVisibility(8);
        TextView textView2 = this.defaultFontImageView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultFontImageView");
            textView2 = null;
        }
        textView2.setVisibility(0);
        TextView textView3 = this.defaultFontImageView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultFontImageView");
        } else {
            textView = textView3;
        }
        textView.setText(type.getFinderIcon());
    }

    private final void loadImage(String url) {
        if (url.length() > 0) {
            RequestCreator requestCreatorConfig = Picasso.get().load(url).config(Bitmap.Config.RGB_565);
            CircleImageView circleImageView = this.imageView;
            if (circleImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageView");
                circleImageView = null;
            }
            requestCreatorConfig.into(circleImageView, new Callback() { // from class: com.disney.wdpro.facilityui.views.NearbyItemView.loadImage.1
                @Override // com.squareup.picasso.Callback
                public void onError(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // com.squareup.picasso.Callback
                public void onSuccess() {
                    TextView textView = NearbyItemView.this.defaultFontImageView;
                    CircleImageView circleImageView2 = null;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("defaultFontImageView");
                        textView = null;
                    }
                    textView.setVisibility(8);
                    ImageView imageView = NearbyItemView.this.defaultImageView;
                    if (imageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("defaultImageView");
                        imageView = null;
                    }
                    imageView.setVisibility(8);
                    CircleImageView circleImageView3 = NearbyItemView.this.imageView;
                    if (circleImageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("imageView");
                    } else {
                        circleImageView2 = circleImageView3;
                    }
                    circleImageView2.setVisibility(0);
                }
            });
        }
    }

    private final void loadLocalImage(FacilityType type) {
        ImageView imageView = this.defaultImageView;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultImageView");
            imageView = null;
        }
        imageView.setVisibility(0);
        TextView textView = this.defaultFontImageView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultFontImageView");
            textView = null;
        }
        textView.setVisibility(8);
        int title = type.getTitle();
        if (title == R.string.facility_type_shopping) {
            ImageView imageView3 = this.defaultImageView;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultImageView");
            } else {
                imageView2 = imageView3;
            }
            imageView2.setBackground(getContext().getDrawable(R.drawable.shop));
            return;
        }
        if (title == R.string.facility_type_dining) {
            ImageView imageView4 = this.defaultImageView;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultImageView");
            } else {
                imageView2 = imageView4;
            }
            imageView2.setBackground(getContext().getDrawable(R.drawable.restaurant));
        }
    }

    private final void setCouponLayoutVisibility(boolean isVisible) {
        LinearLayout linearLayout = this.couponLayout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("couponLayout");
            linearLayout = null;
        }
        linearLayout.setVisibility(isVisible ? 0 : 8);
    }

    private final void setDPALayoutVisibility(boolean isVisible) {
        LinearLayout linearLayout = this.dpaLayout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dpaLayout");
            linearLayout = null;
        }
        linearLayout.setVisibility(isVisible ? 0 : 8);
    }

    private final void setDSPTextView(String text) {
        TextView textView = null;
        if (TextUtils.isEmpty(text)) {
            LinearLayout linearLayout = this.dspLayout;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dspLayout");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
            TextView textView2 = this.timeSlotText;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timeSlotText");
            } else {
                textView = textView2;
            }
            textView.setVisibility(8);
            return;
        }
        LinearLayout linearLayout2 = this.dspLayout;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dspLayout");
            linearLayout2 = null;
        }
        linearLayout2.setVisibility(0);
        TextView textView3 = this.timeSlotText;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeSlotText");
            textView3 = null;
        }
        textView3.setVisibility(0);
        TextView textView4 = this.timeSlotText;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeSlotText");
        } else {
            textView = textView4;
        }
        textView.setText(getContext().getString(R.string.dsp_time_notice, text));
    }

    private final void setShowTimeAndStatusInfo(CharSequence showTimes, CharSequence statusString, FacilityStatusRule facilityStatusRule, FinderItem finderItem, WaitTimesEvent waitTimes, SchedulesEvent schedules) {
        RelativeLayout relativeLayout;
        LinearLayout linearLayout;
        TextView textView;
        TextView textView2;
        LinearLayout linearLayout2 = this.showTimeLayout;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showTimeLayout");
            linearLayout2 = null;
        }
        TextView textView3 = this.showTimeTextView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showTimeTextView");
            textView3 = null;
        }
        FinderAdapterUtils.setENTInfoOrHide(linearLayout2, textView3, getContext(), showTimes);
        RelativeLayout relativeLayout2 = this.statusLayout;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusLayout");
            relativeLayout = null;
        } else {
            relativeLayout = relativeLayout2;
        }
        LinearLayout linearLayout3 = this.waitTimeLayout;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waitTimeLayout");
            linearLayout = null;
        } else {
            linearLayout = linearLayout3;
        }
        TextView textView4 = this.statusTextView;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusTextView");
            textView = null;
        } else {
            textView = textView4;
        }
        TextView textView5 = this.waitTimeTextView;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waitTimeTextView");
            textView2 = null;
        } else {
            textView2 = textView5;
        }
        FinderAdapterUtils.setStatusTextOrHide(facilityStatusRule, relativeLayout, linearLayout, textView, textView2, statusString, finderItem, waitTimes, schedules);
    }

    private final void setSubTextView(FinderItem finderItem, String subText, Double distance, FacilityDisplayInType displayInType) {
        TextView textView = this.locationTextView;
        View view = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationTextView");
            textView = null;
        }
        textView.post(new Runnable() { // from class: com.disney.wdpro.facilityui.views.NearbyItemView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                NearbyItemView.setSubTextView$lambda$1(this.f$0);
            }
        });
        TextView textView2 = this.locationTextView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationTextView");
            textView2 = null;
        }
        FinderAdapterUtils.setTextOrHide(textView2, subText);
        String distance2 = getDistance(finderItem, distance, displayInType);
        TextView textView3 = this.distanceTextView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("distanceTextView");
            textView3 = null;
        }
        textView3.setText(distance2);
        View view2 = this.dividerView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dividerView");
        } else {
            view = view2;
        }
        view.setVisibility((TextUtils.isEmpty(distance2) || TextUtils.isEmpty(subText)) ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setSubTextView$lambda$1(NearbyItemView nearbyItemView) {
        if (nearbyItemView.locationTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationTextView");
        }
        TextView textView = nearbyItemView.locationTextView;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationTextView");
            textView = null;
        }
        if (textView.getLineCount() <= 1) {
            TextView textView3 = nearbyItemView.locationsTextView;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationsTextView");
                textView3 = null;
            }
            textView3.setVisibility(8);
            TextView textView4 = nearbyItemView.locationTextView;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationTextView");
                textView4 = null;
            }
            TextView textView5 = nearbyItemView.locationTextView;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationTextView");
            } else {
                textView2 = textView5;
            }
            textView4.setText(textView2.getText());
            return;
        }
        TextView textView6 = nearbyItemView.locationTextView;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationTextView");
            textView6 = null;
        }
        textView6.setVisibility(8);
        TextView textView7 = nearbyItemView.locationsTextView;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationsTextView");
            textView7 = null;
        }
        textView7.setVisibility(0);
        TextView textView8 = nearbyItemView.locationsTextView;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationsTextView");
            textView8 = null;
        }
        TextView textView9 = nearbyItemView.locationTextView;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationTextView");
        } else {
            textView2 = textView9;
        }
        textView8.setText(textView2.getText());
    }

    private final boolean shouldShowDinningFacet(FacilityType type) {
        return type.getTitle() == R.string.facility_type_dining;
    }

    private final boolean shouldShowHeight(FacilityType type) {
        return type.getTitle() == R.string.facility_type_attractions;
    }

    private final boolean shouldShowLocalImage(FacilityType type) {
        return type.getTitle() == R.string.facility_type_shopping || type.getTitle() == R.string.facility_type_dining;
    }

    private final boolean shouldShowLocation(FacilityType type) {
        return type.getTitle() == R.string.facility_type_restrooms || type.getTitle() == R.string.facility_type_photopass || !type.isGuestService();
    }

    public final void initDataBindingView(NearbyFacility nearbyItemEntity, FacetCategoryConfig facetCategoryConfig, FacilityLocationRule facilityLocationRule, FacilityStatusRule facilityStatusRule, Time time, SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper, FacilityUIManager facilityUIManager, boolean isNearbyFacility, GeoLocationUtil geoLocationUtil) {
        Intrinsics.checkNotNullParameter(nearbyItemEntity, "nearbyItemEntity");
        Intrinsics.checkNotNullParameter(facetCategoryConfig, "facetCategoryConfig");
        Intrinsics.checkNotNullParameter(facilityLocationRule, "facilityLocationRule");
        Intrinsics.checkNotNullParameter(facilityStatusRule, "facilityStatusRule");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(schedulesAndWaitTimesWrapper, "schedulesAndWaitTimesWrapper");
        Intrinsics.checkNotNullParameter(facilityUIManager, "facilityUIManager");
        Intrinsics.checkNotNullParameter(geoLocationUtil, "geoLocationUtil");
        this.isNearbyFacility = isNearbyFacility;
        this.geoLocationUtil = geoLocationUtil;
        List<FacilityFacet> listFindFacetsByFacilityId = facilityUIManager.findFacetsByFacilityId(nearbyItemEntity.getFacilityId());
        FinderItem finderItem = facilityUIManager.getFinderItem(nearbyItemEntity.getFacilityId());
        if (finderItem != null) {
            FacilityType facilityType = finderItem.getFacilityType();
            Intrinsics.checkNotNullExpressionValue(facilityType, "getFacilityType(...)");
            if (shouldShowLocalImage(facilityType)) {
                FacilityType facilityType2 = finderItem.getFacilityType();
                Intrinsics.checkNotNullExpressionValue(facilityType2, "getFacilityType(...)");
                loadLocalImage(facilityType2);
            } else {
                FacilityType facilityType3 = finderItem.getFacilityType();
                Intrinsics.checkNotNullExpressionValue(facilityType3, "getFacilityType(...)");
                loadFontIcon(facilityType3);
            }
            loadImage(FinderItemUtils.INSTANCE.getFacilityHeaderImage(finderItem, true));
            TextView textView = this.titleTextView;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleTextView");
                textView = null;
            }
            textView.setText(Html.fromHtml(finderItem.getName()));
            FacilityType facilityType4 = finderItem.getFacilityType();
            Intrinsics.checkNotNullExpressionValue(facilityType4, "getFacilityType(...)");
            String value = "";
            if (shouldShowHeight(facilityType4)) {
                List<FacilityFacet> listFilterByCategory = FacilityFacet.filterByCategory(listFindFacetsByFacilityId, facetCategoryConfig.getFacetValueByType(FacetCategory.FacetCategoryTypes.HEIGHT));
                if (listFilterByCategory != null && listFilterByCategory.size() > 0) {
                    value = listFilterByCategory.get(0).getValue();
                }
                Intrinsics.checkNotNull(value);
                setSubTextView(finderItem, value, nearbyItemEntity.getDistance(), nearbyItemEntity.getDisplayInType());
            } else {
                FacilityType facilityType5 = finderItem.getFacilityType();
                Intrinsics.checkNotNullExpressionValue(facilityType5, "getFacilityType(...)");
                if (shouldShowDinningFacet(facilityType5)) {
                    List<FacilityFacet> listFilterByCategory2 = FacilityFacet.filterByCategory(listFindFacetsByFacilityId, facetCategoryConfig.getFacetValueByType(FacetCategory.FacetCategoryTypes.CUISINE));
                    if (listFilterByCategory2 != null && listFilterByCategory2.size() > 0) {
                        value = listFilterByCategory2.get(0).getValue();
                    }
                    Intrinsics.checkNotNull(value);
                    setSubTextView(finderItem, value, nearbyItemEntity.getDistance(), nearbyItemEntity.getDisplayInType());
                } else {
                    FacilityType facilityType6 = finderItem.getFacilityType();
                    Intrinsics.checkNotNullExpressionValue(facilityType6, "getFacilityType(...)");
                    if (shouldShowLocation(facilityType6)) {
                        String locationString = facilityLocationRule.getLocationString(finderItem);
                        Intrinsics.checkNotNullExpressionValue(locationString, "getLocationString(...)");
                        setSubTextView(finderItem, locationString, nearbyItemEntity.getDistance(), nearbyItemEntity.getDisplayInType());
                    } else {
                        FacilityType facilityType7 = finderItem.getFacilityType();
                        Intrinsics.checkNotNullExpressionValue(facilityType7, "getFacilityType(...)");
                        if (isGuestService(facilityType7)) {
                            setSubTextView(finderItem, "", nearbyItemEntity.getDistance(), nearbyItemEntity.getDisplayInType());
                        }
                    }
                }
            }
            setDPALayoutVisibility(PropertyUtil.isDPAFacilityForMap(facilityUIManager, finderItem));
            setCouponLayoutVisibility(PropertyUtil.isCouponFacilityForMap(facilityUIManager, finderItem));
            String dSPTimeSlot = PropertyUtil.getDSPTimeSlot(finderItem.getId(), getContext());
            Intrinsics.checkNotNullExpressionValue(dSPTimeSlot, "getDSPTimeSlot(...)");
            setDSPTextView(dSPTimeSlot);
            SimpleDateFormat serviceDateFormatter = time.getServiceDateFormatter();
            Intrinsics.checkNotNullExpressionValue(serviceDateFormatter, "getServiceDateFormatter(...)");
            List<Schedule> listFindByFacilityIdAndDate = facilityUIManager.findByFacilityIdAndDate(finderItem.getId(), serviceDateFormatter.format(Time.getNow()));
            Intrinsics.checkNotNullExpressionValue(listFindByFacilityIdAndDate, "findByFacilityIdAndDate(...)");
            SchedulesEvent schedulesEvent = new SchedulesEvent(finderItem.getAlternativeId(), listFindByFacilityIdAndDate);
            CharSequence listStatus = facilityStatusRule.getListStatus(finderItem, listFindFacetsByFacilityId, schedulesAndWaitTimesWrapper.getWaitTimesEvent(), schedulesEvent);
            Intrinsics.checkNotNullExpressionValue(listStatus, "getListStatus(...)");
            CharSequence listShowTime = facilityStatusRule.getListShowTime(finderItem, listFindFacetsByFacilityId, schedulesAndWaitTimesWrapper.getWaitTimesEvent(), schedulesEvent, TextUtils.isEmpty(listStatus));
            Intrinsics.checkNotNullExpressionValue(listShowTime, "getListShowTime(...)");
            WaitTimesEvent waitTimesEvent = schedulesAndWaitTimesWrapper.getWaitTimesEvent();
            Intrinsics.checkNotNullExpressionValue(waitTimesEvent, "getWaitTimesEvent(...)");
            setShowTimeAndStatusInfo(listShowTime, listStatus, facilityStatusRule, finderItem, waitTimesEvent, schedulesEvent);
        }
    }
}
