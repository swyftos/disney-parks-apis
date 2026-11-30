package com.disney.wdpro.hkdl.braze;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.braze.ui.contentcards.ContentCardsFragment;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.hkdl.braze.BrazeContentCardActivity;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.widget.SnowballHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import pv.h0;
import pv.i0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hkdl/braze/BrazeContentCardActivity;", "Lcom/disney/wdpro/support/activities/f;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "snowballHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "Companion", "a", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BrazeContentCardActivity extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private SnowballHeader snowballHeader;

    /* JADX INFO: renamed from: com.disney.wdpro.hkdl.braze.BrazeContentCardActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hkdl/braze/BrazeContentCardActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "", "title", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "PAGE_TITLE", "Ljava/lang/String;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent a(Context context, String title) {
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            Intrinsics.checkNotNullParameter(title, "title");
            Intent intent = new Intent(context, (Class<?>) BrazeContentCardActivity.class);
            intent.putExtra("title", title);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S1(BrazeContentCardActivity brazeContentCardActivity, View view) {
        brazeContentCardActivity.getOnBackPressedDispatcher().l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(i0.activity_braze_content_card);
        SnowballHeader snowballHeaderFindViewById = findViewById(h0.toolbar_braze_inbox);
        Intrinsics.checkNotNullExpressionValue(snowballHeaderFindViewById, "findViewById(...)");
        this.snowballHeader = snowballHeaderFindViewById;
        String stringExtra = getIntent().getStringExtra("title");
        SnowballHeader snowballHeader = null;
        if (stringExtra != null && stringExtra.length() != 0) {
            SnowballHeader snowballHeader2 = this.snowballHeader;
            if (snowballHeader2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("snowballHeader");
                snowballHeader2 = null;
            }
            snowballHeader2.setHeaderTitle(stringExtra);
        }
        SnowballHeader snowballHeader3 = this.snowballHeader;
        if (snowballHeader3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snowballHeader");
            snowballHeader3 = null;
        }
        snowballHeader3.setUpNavigationDrawer(this);
        SnowballHeader snowballHeader4 = this.snowballHeader;
        if (snowballHeader4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snowballHeader");
        } else {
            snowballHeader = snowballHeader4;
        }
        snowballHeader.getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: rv.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BrazeContentCardActivity.S1(this.a, view);
            }
        });
        if (savedInstanceState == null) {
            this.navigator.v(new ContentCardsFragment()).o(h0.fragment_container_braze_inbox).m().navigate();
        }
    }
}
