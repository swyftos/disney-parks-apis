package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.drawable.FontDrawable;
import com.google.android.material.tabs.TabLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardAdapter.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TabIconMgr;", "", "()V", "selectedColor", "", "unselectedColor", "getSelectedIcon", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "item", "Lcom/disney/wdpro/support/dashboard/TodaysInfoItem;", "getUnselectedIcon", "setSelectedTabColor", "", "tabs", "Lcom/google/android/material/tabs/TabLayout;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TabIconMgr {
    private final int selectedColor = R.color.disney_blue;
    private final int unselectedColor = R.color.text_light_gray;

    public final Drawable getSelectedIcon(Context context, TodaysInfoItem item) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getSelectedIcon() != -1) {
            try {
                return ResourcesCompat.getDrawable(context.getResources(), item.getSelectedIcon(), (Resources.Theme) null);
            } catch (Exception unused) {
            }
        }
        return new FontDrawable(context, R.font.peptasia, item.getIcon(), 30.0f, Integer.valueOf(this.selectedColor));
    }

    public final Drawable getUnselectedIcon(Context context, TodaysInfoItem item) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getUnselectedIcon() != -1) {
            try {
                return ResourcesCompat.getDrawable(context.getResources(), item.getUnselectedIcon(), (Resources.Theme) null);
            } catch (Exception unused) {
            }
        }
        return new FontDrawable(context, R.font.peptasia, item.getIcon(), 30.0f, Integer.valueOf(this.unselectedColor));
    }

    public final void setSelectedTabColor(Context context, TabLayout tabs, TodaysInfoItem item) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getColor() != -1) {
            tabs.setSelectedTabIndicatorColor(ContextCompat.getColor(context, item.getColor()));
        }
    }
}
