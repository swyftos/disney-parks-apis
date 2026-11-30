package com.disney.wdpro.fnb.commons.Activities;

import android.os.Bundle;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.support.widget.SnowballHeader;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/fnb/commons/Activities/FnBFinderDetailsActivity;", "Lcom/disney/wdpro/facilityui/activities/FinderDetailsActivity;", "<init>", "()V", "", "overlapToolbar", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Companion", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FnBFinderDetailsActivity extends FinderDetailsActivity {
    public static final int $stable = 8;

    @Override // com.disney.wdpro.facilityui.activities.FinderDetailsActivity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SnowballHeader header = getHeader();
        if (header != null) {
            ViewExtKt.f(header);
        }
    }

    @Override // com.disney.wdpro.facilityui.activities.FinderDetailsActivity
    public boolean overlapToolbar() {
        return true;
    }
}
