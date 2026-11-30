package com.disney.wdpro.dine.mvvm.common.cta;

import android.content.Context;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.views.j;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/cta/ModifyReservationCTA;", "Lcom/disney/wdpro/support/views/j;", "", "modifyLabel", "<init>", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getNavigationEntry", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "", "textResource", "()I", "iconStringResource", "Landroid/content/Context;", "context", "text", "(Landroid/content/Context;)Ljava/lang/String;", "Ljava/lang/String;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ModifyReservationCTA extends j {

    @Nullable
    private final String modifyLabel;

    /* JADX WARN: Illegal instructions before constructor call */
    public ModifyReservationCTA() {
        String str = null;
        this(str, 1, str);
    }

    @Nullable
    public NavigationEntry<?> getNavigationEntry() {
        return null;
    }

    public int iconStringResource() {
        return R.string.icon_guest_entered_schedule_item;
    }

    @Nullable
    public String text(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.modifyLabel;
    }

    public int textResource() {
        return R.string.modify;
    }

    public ModifyReservationCTA(@Nullable String str) {
        this.modifyLabel = str;
    }

    public /* synthetic */ ModifyReservationCTA(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }
}
