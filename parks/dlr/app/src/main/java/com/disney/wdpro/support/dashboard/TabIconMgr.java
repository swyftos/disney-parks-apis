package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.google.android.material.tabs.TabLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0018\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TabIconMgr;", "", "<init>", "()V", "selectedColor", "", "unselectedColor", "getSelectedIcon", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "item", "Lcom/disney/wdpro/support/dashboard/TodaysInfoItem;", "getUnselectedIcon", "setSelectedTabColor", "", "tabs", "Lcom/google/android/material/tabs/TabLayout;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TabIconMgr {
    public static final int $stable = 0;
    private final int selectedColor = h70.c.disney_blue;
    private final int unselectedColor = h70.c.text_light_gray;

    @Nullable
    public final Drawable getSelectedIcon(@NotNull Context context, @NotNull TodaysInfoItem item) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getSelectedIcon() != -1) {
            try {
                return l4.h.f(context.getResources(), item.getSelectedIcon(), (Resources.Theme) null);
            } catch (Exception unused) {
            }
        }
        return new r70.a(context, h70.f.peptasia, item.getIcon(), 30.0f, Integer.valueOf(this.selectedColor));
    }

    @Nullable
    public final Drawable getUnselectedIcon(@NotNull Context context, @NotNull TodaysInfoItem item) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getUnselectedIcon() != -1) {
            try {
                return l4.h.f(context.getResources(), item.getUnselectedIcon(), (Resources.Theme) null);
            } catch (Exception unused) {
            }
        }
        return new r70.a(context, h70.f.peptasia, item.getIcon(), 30.0f, Integer.valueOf(this.unselectedColor));
    }

    public final void setSelectedTabColor(@NotNull Context context, @NotNull TabLayout tabs, @NotNull TodaysInfoItem item) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getColor() != -1) {
            tabs.setSelectedTabIndicatorColor(androidx.core.content.a.getColor(context, item.getColor()));
        }
    }
}
