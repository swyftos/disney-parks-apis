package com.disney.wdpro.mmdp.manage.ptr;

import android.content.Context;
import android.util.AttributeSet;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyHeader;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000e\u001a\u00020\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u0007H\u0014J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u000fH\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/ptr/MmdpManagePullToRefresh;", "Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrDisneyHeader;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ptrDateFormat", "Ljava/text/SimpleDateFormat;", "lastUpdate", "Ljava/util/Date;", "initCustomAttributes", "", "getPrepareRefreshMessage", "getRefreshBeginMessage", "", "onRefreshComplete", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpManagePullToRefresh extends PtrDisneyHeader {

    @NotNull
    public static final String PULL_TO_REFRESH_FORMAT = "MMM d, yyyy 'at' HH:mm a";

    @Nullable
    private Date lastUpdate;

    @NotNull
    private final SimpleDateFormat ptrDateFormat;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MmdpManagePullToRefresh(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    protected int getPrepareRefreshMessage() {
        return R.string.mmdp_manage_passes_ptr_prepare_message;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    protected String getRefreshBeginMessage() {
        Date date = this.lastUpdate;
        return getResources().getString(R.string.mmdp_manage_passes_ptr_last_updated, date != null ? this.ptrDateFormat.format(date) : null);
    }

    protected void initCustomAttributes() {
        this.lastUpdate = new Date();
    }

    protected void onRefreshComplete() {
        this.lastUpdate = new Date();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MmdpManagePullToRefresh(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MmdpManagePullToRefresh(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.ptrDateFormat = new SimpleDateFormat(PULL_TO_REFRESH_FORMAT, Locale.US);
    }

    public /* synthetic */ MmdpManagePullToRefresh(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
