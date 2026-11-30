package com.disney.wdpro.dine.mvvm.specialrequests;

import android.content.Context;
import com.disney.wdpro.dine.ui.R;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsResourceWrapperImpl;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsResourceWrapper;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getLearnMoreContentDescription", "", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SpecialRequestsResourceWrapperImpl implements SpecialRequestsResourceWrapper {

    @NotNull
    private final Context context;

    @Inject
    public SpecialRequestsResourceWrapperImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.disney.wdpro.dine.mvvm.specialrequests.SpecialRequestsResourceWrapper
    @NotNull
    public String getLearnMoreContentDescription() {
        String string = this.context.getString(R.string.dine_ui_learn_more_dietary_requests);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = this.context.getString(R.string.dine_accessibility_link, string);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }
}
