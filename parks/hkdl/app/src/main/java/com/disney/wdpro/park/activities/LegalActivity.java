package com.disney.wdpro.park.activities;

import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/park/activities/LegalActivity;", "Lcom/disney/wdpro/support/activities/k;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Companion", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class LegalActivity extends com.disney.wdpro.support.activities.k {
    public static final int $stable = com.disney.wdpro.support.activities.k.$stable;
    private static final String EXTRA_PENDING_NAVIGATION_KEY = "navigation";
    private static final String EXTRA_TITLE = "title";

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            setTitle(getIntent().getStringExtra(EXTRA_TITLE));
            Intent intent = getIntent();
            String str = EXTRA_PENDING_NAVIGATION_KEY;
            if (intent.hasExtra(str)) {
                ((com.disney.wdpro.commons.d) this).navigator.o(getIntent().getParcelableExtra(str));
            }
        }
    }
}
