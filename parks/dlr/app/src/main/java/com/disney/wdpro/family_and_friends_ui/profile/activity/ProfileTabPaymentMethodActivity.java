package com.disney.wdpro.family_and_friends_ui.profile.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.m;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationConfig;
import com.disney.wdpro.profile_ui.ui.anim.SlidingUpAnimation;
import com.disney.wdpro.support.recyclerview.e;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u00012\u00020\u0002:\u0001\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u00020\u00072\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/profile/activity/ProfileTabPaymentMethodActivity;", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ProfileFoundationConfig;", "Lcom/disney/wdpro/support/recyclerview/e;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "Lcom/disney/wdpro/commons/adapter/g;", "recyclerViewType", "onItemClicked", "(Lcom/disney/wdpro/aligator/NavigationEntry;Lcom/disney/wdpro/commons/adapter/g;)V", "Lcom/disney/wdpro/analytics/m;", "analyticsModel", "onAnalyticsModelFired", "(Lcom/disney/wdpro/analytics/m;)V", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileTabPaymentMethodActivity extends ProfileFoundationConfig implements e {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/profile/activity/ProfileTabPaymentMethodActivity$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "createIntent", "(Landroid/content/Context;)Landroid/content/Intent;", "Lcom/disney/wdpro/aligator/IntentNavigationEntry$b;", "navigationEntryBuilder", "(Landroid/content/Context;)Lcom/disney/wdpro/aligator/IntentNavigationEntry$b;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Intent(context, (Class<?>) ProfileTabPaymentMethodActivity.class);
        }

        @JvmStatic
        @NotNull
        public final IntentNavigationEntry.b navigationEntryBuilder(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            IntentNavigationEntry.b bVarWithAnimations = new IntentNavigationEntry.b(createIntent(context)).withLoginCheck().withAnimations(new SlidingUpAnimation());
            Intrinsics.checkNotNullExpressionValue(bVarWithAnimations, "withAnimations(...)");
            return bVarWithAnimations;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final IntentNavigationEntry.b navigationEntryBuilder(@NotNull Context context) {
        return INSTANCE.navigationEntryBuilder(context);
    }

    public void onAnalyticsModelFired(@Nullable m analyticsModel) {
    }

    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((ProfileFoundationConfig) this).snowballHeader = findViewById(R.id.snowball_header);
        if (savedInstanceState == null) {
            getNavigator().v(new ProfileTabPaymentMethodFragment()).m().navigate();
        }
    }

    public void onItemClicked(@NotNull NavigationEntry<?> navigationEntry, @NotNull g recyclerViewType) {
        Intrinsics.checkNotNullParameter(navigationEntry, "navigationEntry");
        Intrinsics.checkNotNullParameter(recyclerViewType, "recyclerViewType");
        getNavigator().o(navigationEntry);
    }
}
