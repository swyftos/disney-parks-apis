package po;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import co.MapPinModel;
import co.q;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.facilityui.h2;
import com.disney.wdpro.facilityui.i2;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.support.util.r;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import l4.h;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.v;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J5\u0010\u0019\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u001e\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\b2\u0012\u0010\u001d\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u001c\"\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010$\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010%J?\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\b0(2\u0006\u0010&\u001a\u00020\u00152\b\u0010\"\u001a\u0004\u0018\u00010\b2\b\u0010#\u001a\u0004\u0018\u00010\b2\b\u0010'\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b*\u0010+J)\u0010.\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010)\u0012\u0004\u0012\u00020\b0(2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\r0,¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u0014\u00101\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00103\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00102R\u0014\u00104\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00102R\u0014\u00105\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00107\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00106R\u0014\u00108\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00106R\u0014\u00109\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00106R\u0014\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010>\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006@"}, d2 = {"Lpo/a;", "", "Landroid/content/Context;", "mContext", "<init>", "(Landroid/content/Context;)V", "Landroid/widget/TextView;", "textView", "", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "", "h", "(Landroid/widget/TextView;Ljava/lang/String;)V", "Lco/o;", "it", "d", "(Lco/o;)V", "g", "i", "pinBackgroundGradientStart", "pinBackgroundGradientEnd", "", "resource", "Landroid/view/ViewGroup;", "view", "b", "(Ljava/lang/String;Ljava/lang/String;ILandroid/view/ViewGroup;)V", "iconColor", "", "views", "c", "(Ljava/lang/String;[Landroid/widget/TextView;)V", "Landroid/graphics/Bitmap;", "originalBitmap", "gradientStartColor", "gradientEndColor", "a", "(Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;)Landroid/graphics/Bitmap;", "size", "pinIconColor", "Lkotlin/Pair;", "Landroid/view/View;", "f", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/Pair;", "Lpo/c;", "item", "e", "(Lpo/c;)Lkotlin/Pair;", "Landroid/content/Context;", "mNumberTextView", "Landroid/widget/TextView;", "mClusterNumberTextView", "mLabelTextView", "mWaitTimePinView", "Landroid/view/View;", "mClusterPinView", "mRecommenderPinView", "mItemPinView", "Ljava/lang/StringBuffer;", "tempCacheKey", "Ljava/lang/StringBuffer;", "", "showFacilityPin", "Z", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nClusterRendererHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClusterRendererHelper.kt\ncom/disney/wdpro/facilityui/maps/pins/ClusterRendererHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,237:1\n1915#2,2:238\n1#3:240\n14060#4,2:241\n*S KotlinDebug\n*F\n+ 1 ClusterRendererHelper.kt\ncom/disney/wdpro/facilityui/maps/pins/ClusterRendererHelper\n*L\n88#1:238,2\n203#1:241,2\n*E\n"})
public final class a {

    @NotNull
    private final TextView mClusterNumberTextView;

    @NotNull
    private final View mClusterPinView;

    @NotNull
    private final Context mContext;

    @NotNull
    private final View mItemPinView;

    @NotNull
    private final TextView mLabelTextView;

    @NotNull
    private final TextView mNumberTextView;

    @NotNull
    private final View mRecommenderPinView;

    @NotNull
    private final View mWaitTimePinView;
    private boolean showFacilityPin;

    @NotNull
    private final StringBuffer tempCacheKey;

    @Inject
    public a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "mContext");
        this.mContext = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        View viewInflate = layoutInflaterFrom.inflate(l2.map_waittime_pin, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.mWaitTimePinView = viewInflate;
        View viewInflate2 = layoutInflaterFrom.inflate(l2.map_item_pin, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
        this.mItemPinView = viewInflate2;
        View viewInflate3 = layoutInflaterFrom.inflate(l2.map_cluster_pin, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate3, "inflate(...)");
        this.mClusterPinView = viewInflate3;
        View viewInflate4 = layoutInflaterFrom.inflate(l2.map_item_with_text_pin, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate4, "inflate(...)");
        this.mRecommenderPinView = viewInflate4;
        View viewFindViewById = viewInflate3.findViewById(j2.txt_number);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mClusterNumberTextView = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(j2.txt_number);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.mNumberTextView = textView;
        View viewFindViewById3 = viewInflate.findViewById(j2.txt_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        this.mLabelTextView = textView2;
        textView.setTypeface(com.disney.wdpro.support.font.a.d(context), 1);
        textView2.setTypeface(com.disney.wdpro.support.font.a.g(context));
        this.tempCacheKey = new StringBuffer();
    }

    private final Bitmap a(Bitmap originalBitmap, String gradientStartColor, String gradientEndColor) {
        int width = originalBitmap.getWidth();
        int height = originalBitmap.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        LinearGradient linearGradient = null;
        canvas.drawBitmap(originalBitmap, 0.0f, 0.0f, (Paint) null);
        Paint paint = new Paint();
        Integer numJ = com.disney.wdpro.support.extensions.a.j(gradientStartColor);
        if (numJ != null) {
            int iIntValue = numJ.intValue();
            Integer numJ2 = com.disney.wdpro.support.extensions.a.j(gradientEndColor);
            if (numJ2 != null) {
                linearGradient = new LinearGradient(width, 0.0f, 0.0f, height, iIntValue, numJ2.intValue(), Shader.TileMode.CLAMP);
            }
        }
        paint.setShader(linearGradient);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawRect(0.0f, 0.0f, width, height, paint);
        return bitmapCreateBitmap;
    }

    private final void b(String pinBackgroundGradientStart, String pinBackgroundGradientEnd, int resource, ViewGroup view) {
        if (pinBackgroundGradientStart == null || pinBackgroundGradientEnd == null) {
            return;
        }
        Bitmap bitmapDecodeResource = BitmapFactoryInstrumentation.decodeResource(this.mContext.getResources(), resource);
        Resources resources = this.mContext.getResources();
        Intrinsics.checkNotNull(bitmapDecodeResource);
        view.setBackground(new BitmapDrawable(resources, a(bitmapDecodeResource, pinBackgroundGradientStart, pinBackgroundGradientEnd)));
    }

    private final void c(String iconColor, TextView... views) {
        Integer numJ;
        for (TextView textView : views) {
            if (iconColor != null && (numJ = com.disney.wdpro.support.extensions.a.j(iconColor)) != null) {
                textView.setTextColor(numJ.intValue());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void d(MapPinModel it) {
        String pinBackgroundGradientStart = it.getPinBackgroundGradientStart();
        String pinBackgroundGradientEnd = it.getPinBackgroundGradientEnd();
        int i = h2.bkg_facility_pin;
        View viewFindViewById = this.mItemPinView.findViewById(j2.pin_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        b(pinBackgroundGradientStart, pinBackgroundGradientEnd, i, (ViewGroup) viewFindViewById);
        String iconColor = it.getIconColor();
        View viewFindViewById2 = this.mItemPinView.findViewById(j2.img_facility_type);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        c(iconColor, viewFindViewById2);
        View viewFindViewById3 = this.mItemPinView.findViewById(j2.img_facility_type);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
        h((TextView) viewFindViewById3, it.getIconId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void g(MapPinModel it) {
        String pinBackgroundGradientStart = it.getPinBackgroundGradientStart();
        String pinBackgroundGradientEnd = it.getPinBackgroundGradientEnd();
        int i = h2.map_pin_curved;
        View viewFindViewById = this.mRecommenderPinView.findViewById(j2.pin_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        b(pinBackgroundGradientStart, pinBackgroundGradientEnd, i, (ViewGroup) viewFindViewById);
        String iconColor = it.getIconColor();
        View viewFindViewById2 = this.mRecommenderPinView.findViewById(j2.img_facility_type);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        View viewFindViewById3 = this.mRecommenderPinView.findViewById(j2.title);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
        c(iconColor, viewFindViewById2, viewFindViewById3);
        View viewFindViewById4 = this.mRecommenderPinView.findViewById(j2.img_facility_type);
        Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
        h((TextView) viewFindViewById4, it.getIconId());
        View viewFindViewById5 = this.mRecommenderPinView.findViewById(j2.title);
        Intrinsics.checkNotNull(viewFindViewById5, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById5).setText(it.getPinLabel());
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    private final void h(TextView textView, String value) {
        if (value == null) {
            value = null;
        } else if (r.b(value)) {
            Integer intOrNull = StringsKt.toIntOrNull(value, 16);
            if (intOrNull != null) {
                value = String.valueOf((char) intOrNull.intValue());
            } else {
                value = null;
            }
        }
        textView.setText(value);
        Context context = this.mContext;
        textView.setTypeface(context != null ? h.h(context, i2.peptasia) : null);
    }

    private final void i(MapPinModel it) {
        String pinBackgroundGradientStart = it.getPinBackgroundGradientStart();
        String pinBackgroundGradientEnd = it.getPinBackgroundGradientEnd();
        int i = h2.bkg_infowindow;
        View viewFindViewById = this.mWaitTimePinView.findViewById(j2.view_waittime);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        b(pinBackgroundGradientStart, pinBackgroundGradientEnd, i, (ViewGroup) viewFindViewById);
        c(it.getIconColor(), this.mNumberTextView, this.mLabelTextView);
        this.mNumberTextView.setText(it.getPinLabel());
        this.mLabelTextView.setText(m.a(this.mContext.getString(n2.common_min_wait)));
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0097  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a4  */
    @NotNull
    public final Pair<View, String> e(@NotNull c<MapPinModel> item) {
        boolean z;
        View view;
        Intrinsics.checkNotNullParameter(item, "item");
        MapPinModel item2 = item.getItem();
        this.tempCacheKey.setLength(0);
        if (item2 == null) {
            return new Pair<>((Object) null, this.tempCacheKey.toString());
        }
        List<MapPinModel> items = item.getItems();
        if (items != null) {
            z = false;
            for (MapPinModel mapPinModel : items) {
                if (mapPinModel.getPinType() == q.WaitTimePin) {
                    i(mapPinModel);
                    StringBuffer stringBuffer = this.tempCacheKey;
                    stringBuffer.append("wait");
                    stringBuffer.append(mapPinModel.getPinLabel());
                    z = true;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            view = this.mWaitTimePinView;
        } else {
            q pinType = item2.getPinType();
            q qVar = q.WaitTimePin;
            if (pinType == qVar) {
                i(item2);
                StringBuffer stringBuffer2 = this.tempCacheKey;
                stringBuffer2.append("wait");
                stringBuffer2.append(item2.getPinLabel());
                view = this.mWaitTimePinView;
            } else if (this.showFacilityPin) {
                this.tempCacheKey.append("type");
                if (item.d(this.mContext)) {
                    this.tempCacheKey.append("PinStackDistinct");
                    item2.k(v.DEFAULT_HEX_ICON);
                }
                d(item2);
                this.tempCacheKey.append(item2.getFacilityType());
                this.tempCacheKey.append(item2.getIconId());
                view = this.mItemPinView;
            } else {
                if (item2.getPinType() != qVar) {
                    String pinLabel = item2.getPinLabel();
                    if (pinLabel == null || pinLabel.length() == 0) {
                        this.tempCacheKey.append("type");
                        if (item.d(this.mContext)) {
                            this.tempCacheKey.append("PinStackDistinct");
                            item2.k(v.DEFAULT_HEX_ICON);
                        }
                        d(item2);
                        this.tempCacheKey.append(item2.getFacilityType());
                        this.tempCacheKey.append(item2.getIconId());
                        view = this.mItemPinView;
                    }
                }
                g(item2);
                StringBuffer stringBuffer3 = this.tempCacheKey;
                stringBuffer3.append("type");
                stringBuffer3.append(item2.getUniqueId());
                view = this.mRecommenderPinView;
            }
        }
        return new Pair<>(view, this.tempCacheKey.toString());
    }

    @NotNull
    public final Pair<View, String> f(int size, @Nullable String gradientStartColor, @Nullable String gradientEndColor, @Nullable String pinIconColor) {
        this.tempCacheKey.setLength(0);
        int i = h2.bkg_cluster_pin;
        View viewFindViewById = this.mClusterPinView.findViewById(j2.view_cluster);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        b(gradientStartColor, gradientEndColor, i, (ViewGroup) viewFindViewById);
        c(pinIconColor, this.mClusterNumberTextView);
        this.mClusterNumberTextView.setText(String.valueOf(size));
        StringBuffer stringBuffer = this.tempCacheKey;
        stringBuffer.append("clusterSize");
        stringBuffer.append(size);
        return new Pair<>(this.mClusterPinView, this.tempCacheKey.toString());
    }
}
