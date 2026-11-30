package com.disney.wdpro.android.mdx.fragments.my_plans.add_to_my_plans;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.RelativeLayout;
import com.disney.wdpro.support.activities.k;
import com.disney.wdpro.support.widget.SnowballHeader;
import gp.x;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \t2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/android/mdx/fragments/my_plans/add_to_my_plans/SelectDateAndTimeActivity;", "Lcom/disney/wdpro/support/activities/k;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Companion", "a", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SelectDateAndTimeActivity extends k {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String FINDER_ITEM = "finderItem";

    @NotNull
    private static final String IS_EDITION_EXTRA = "isEditionExtra";

    /* JADX INFO: renamed from: com.disney.wdpro.android.mdx.fragments.my_plans.add_to_my_plans.SelectDateAndTimeActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/android/mdx/fragments/my_plans/add_to_my_plans/SelectDateAndTimeActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lgp/x;", "finderItem", "", "isEdition", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lgp/x;Z)Landroid/content/Intent;", "", "FINDER_ITEM", "Ljava/lang/String;", "IS_EDITION_EXTRA", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent a(@NotNull Context context, @NotNull x finderItem, boolean isEdition) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(finderItem, "finderItem");
            Intent intent = new Intent(context, (Class<?>) SelectDateAndTimeActivity.class);
            intent.putExtra(SelectDateAndTimeActivity.FINDER_ITEM, (Serializable) finderItem);
            intent.putExtra(SelectDateAndTimeActivity.IS_EDITION_EXTRA, isEdition);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@Nullable Bundle savedInstanceState) {
        Bundle extras;
        RelativeLayout rightViewContainer;
        super.onCreate(savedInstanceState);
        SnowballHeader snowballHeader = getSnowballHeader();
        if (snowballHeader != null && (rightViewContainer = snowballHeader.getRightViewContainer()) != null) {
            rightViewContainer.setVisibility(0);
        }
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        x serializable = extras.getSerializable(FINDER_ITEM);
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.FinderItem");
        ((com.disney.wdpro.commons.d) this).navigator.v(e.z0(serializable, extras.getBoolean(IS_EDITION_EXTRA))).m().navigate();
    }
}
