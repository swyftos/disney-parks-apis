package com.disney.wdpro.myplanrevamp.utlis;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.ReminderState;
import com.disney.wdpro.facilityui.util.FinderItemUtils;
import com.disney.wdpro.facilityui.util.FinderReminderUtil;
import com.disney.wdpro.support.acp.ACPUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\"\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0001\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u001e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ(\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0014H\u0002¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/utlis/MyPlanFacilityAdapterUtils;", "", "<init>", "()V", "getCacheReminderState", "Lcom/disney/wdpro/facilityui/model/ReminderState;", "context", "Landroid/content/Context;", "time", "Lcom/disney/wdpro/commons/Time;", "buildReminderToastCopy", "", "configCopy", "defaultResId", "", "getReminderSpanMinute", "", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "isTheaterShows", "", "loadFacilityHeaderImage", "", "defaultPreviewTv", "Landroid/widget/TextView;", "imageIv", "Landroid/widget/ImageView;", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "handelImageShow", "isShowDefaultIcon", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanFacilityAdapterUtils {
    public static final MyPlanFacilityAdapterUtils INSTANCE = new MyPlanFacilityAdapterUtils();

    private MyPlanFacilityAdapterUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handelImageShow(TextView defaultPreviewTv, ImageView imageIv, FinderItem finderItem, boolean isShowDefaultIcon) {
        defaultPreviewTv.setText(finderItem.getFacilityType().getFinderIcon());
        defaultPreviewTv.setVisibility(isShowDefaultIcon ? 0 : 8);
        imageIv.setVisibility(isShowDefaultIcon ? 8 : 0);
    }

    public final String buildReminderToastCopy(Context context, String configCopy, int defaultResId) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (configCopy != null && configCopy.length() != 0) {
            return configCopy;
        }
        String string = context.getString(defaultResId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final ReminderState getCacheReminderState(Context context, Time time) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(time, "time");
        ReminderState reminderState = (ReminderState) SharedPreferenceUtility.getObject(context, FinderReminderUtil.INSTANCE.reminderStateKey(time), null, ReminderState.class);
        return reminderState == null ? new ReminderState(null, 1, null) : reminderState;
    }

    public final long getReminderSpanMinute(ACPUtils acpUtils, boolean isTheaterShows) {
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        long j = Long.parseLong(acpUtils.getFinderReminder().getReminderSpan());
        return isTheaterShows ? j + 11 : j;
    }

    public final void loadFacilityHeaderImage(final TextView defaultPreviewTv, final ImageView imageIv, final FinderItem finderItem) {
        Intrinsics.checkNotNullParameter(defaultPreviewTv, "defaultPreviewTv");
        Intrinsics.checkNotNullParameter(imageIv, "imageIv");
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        handelImageShow(defaultPreviewTv, imageIv, finderItem, true);
        Glide.with(imageIv.getContext()).load(FinderItemUtils.INSTANCE.getFacilityHeaderImage(finderItem, true)).listener(new RequestListener<Drawable>() { // from class: com.disney.wdpro.myplanrevamp.utlis.MyPlanFacilityAdapterUtils.loadFacilityHeaderImage.1
            @Override // com.bumptech.glide.request.RequestListener
            public boolean onLoadFailed(GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
                MyPlanFacilityAdapterUtils.INSTANCE.handelImageShow(defaultPreviewTv, imageIv, finderItem, true);
                return true;
            }

            @Override // com.bumptech.glide.request.RequestListener
            public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                MyPlanFacilityAdapterUtils.INSTANCE.handelImageShow(defaultPreviewTv, imageIv, finderItem, false);
                return false;
            }
        }).into(imageIv);
    }
}
