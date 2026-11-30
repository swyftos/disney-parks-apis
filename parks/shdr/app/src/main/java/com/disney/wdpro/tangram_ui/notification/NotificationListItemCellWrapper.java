package com.disney.wdpro.tangram_ui.notification;

import android.graphics.Color;
import android.view.View;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.structure.StructuralCell;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram_ui.R;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\"\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/tangram_ui/notification/NotificationListItemCellWrapper;", "Lcom/disney/wdpro/tangram/structure/StructuralCell;", "Lcom/disney/wdpro/tangram_ui/notification/NotificationItemView;", "<init>", "()V", "initView", "", "view", "parseCellViewData", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "getColorWithAlpha", "", "color", "parseCellViewStyle", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "onClickHandle", "", "targetView", "Landroid/view/View;", "eventType", "", "CustomNotificationData", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NotificationListItemCellWrapper extends StructuralCell<NotificationItemView> {

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÂ\u0003J!\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\b\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/tangram_ui/notification/NotificationListItemCellWrapper$CustomNotificationData;", "", "_date", "Ljava/util/Date;", "_backgroundColor", "", "<init>", "(Ljava/util/Date;Ljava/lang/String;)V", "getDate", "getGetDate", "()Ljava/util/Date;", "getBackgroundColor", "getGetBackgroundColor", "()Ljava/lang/String;", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final /* data */ class CustomNotificationData {

        @SerializedName("backgroundColor")
        private final String _backgroundColor;

        @SerializedName(RtspHeaders.DATE)
        private final Date _date;

        /* JADX WARN: Multi-variable type inference failed */
        public CustomNotificationData() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public CustomNotificationData(Date date, String str) {
            this._date = date;
            this._backgroundColor = str;
        }

        public /* synthetic */ CustomNotificationData(Date date, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : date, (i & 2) != 0 ? null : str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        private final Date get_date() {
            return this._date;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        private final String get_backgroundColor() {
            return this._backgroundColor;
        }

        public static /* synthetic */ CustomNotificationData copy$default(CustomNotificationData customNotificationData, Date date, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                date = customNotificationData._date;
            }
            if ((i & 2) != 0) {
                str = customNotificationData._backgroundColor;
            }
            return customNotificationData.copy(date, str);
        }

        public final CustomNotificationData copy(Date _date, String _backgroundColor) {
            return new CustomNotificationData(_date, _backgroundColor);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CustomNotificationData)) {
                return false;
            }
            CustomNotificationData customNotificationData = (CustomNotificationData) other;
            return Intrinsics.areEqual(this._date, customNotificationData._date) && Intrinsics.areEqual(this._backgroundColor, customNotificationData._backgroundColor);
        }

        public final String getGetBackgroundColor() {
            return this._backgroundColor;
        }

        public final Date getGetDate() {
            return this._date;
        }

        public int hashCode() {
            Date date = this._date;
            int iHashCode = (date == null ? 0 : date.hashCode()) * 31;
            String str = this._backgroundColor;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "CustomNotificationData(_date=" + this._date + ", _backgroundColor=" + this._backgroundColor + ")";
        }
    }

    private final String getColorWithAlpha(String color) {
        color.length();
        String strSubstring = color.substring(7);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = color.substring(1, 7);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return "#" + strSubstring + strSubstring2;
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void initView(NotificationItemView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        view.setOnClickListener(this);
    }

    @Override // com.disney.wdpro.tangram.structure.BaseCell, com.disney.wdpro.tangram.support.CellClickHandle
    public boolean onClickHandle(View targetView, BaseData baseData, int eventType) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        handleClickAndTrackEvents(targetView, baseData, eventType);
        return true;
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewData(NotificationItemView view, BaseData baseData) {
        String getBackgroundColor;
        Date getDate;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(baseData, "baseData");
        view.getTitleTextView().setText(baseData.getSubTitle());
        view.getSubTitleTextView().setText(baseData.getText());
        Glide.with(view.getContext()).load(baseData.getImage()).apply((BaseRequestOptions<?>) RequestOptions.bitmapTransform(new CircleCrop())).into(view.getImageView());
        JsonElement customDataJsonElement = baseData.getCustomDataJsonElement();
        CustomNotificationData customNotificationData = (CustomNotificationData) (customDataJsonElement == null ? null : TangramUtils.gson.fromJson(customDataJsonElement.toString(), CustomNotificationData.class));
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(view.getContext().getString(R.string.valid_date_format), Locale.getDefault(Locale.Category.FORMAT));
        if (customNotificationData != null && (getDate = customNotificationData.getGetDate()) != null) {
            view.getDateTextView().setText(simpleDateFormat.format(getDate));
        }
        if (customNotificationData == null || (getBackgroundColor = customNotificationData.getGetBackgroundColor()) == null) {
            return;
        }
        view.getLayoutRootView().setBackgroundColor(Color.parseColor(getColorWithAlpha(getBackgroundColor)));
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewStyle(NotificationItemView view, SimpleStyle simpleStyle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(simpleStyle, "simpleStyle");
    }
}
