package com.go.disney.disneycruise.athome.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.R;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.fragment.AtHomePreferenceCenterFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtHomePreferenceCenterActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0014¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/athome/activity/AtHomePreferenceCenterActivity;", "Lcom/go/disney/disneycruise/athome/activity/AtHomeStackBaseActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "shouldOverrideTheme", "", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AtHomePreferenceCenterActivity extends AtHomeStackBaseActivity {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Override // com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Override // com.go.disney.disneycruise.app.DclActivity
    protected boolean shouldOverrideTheme() {
        return false;
    }

    @Override // com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        applySnowballBlueSystemBars();
        showHeader(8);
        Bundle bundle = new Bundle();
        bundle.putBoolean(AtHomePreferenceCenterFragment.ARG_IS_STACK, true);
        addFragment(AtHomePreferenceCenterFragment.INSTANCE.newInstance(bundle));
    }

    /* JADX INFO: compiled from: AtHomePreferenceCenterActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/athome/activity/AtHomePreferenceCenterActivity$Companion;", "", "<init>", "()V", "getNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final IntentNavigationEntry getNavigationEntry(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) AtHomePreferenceCenterActivity.class);
            intent.putExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, true);
            IntentNavigationEntry intentNavigationEntryBuild = new IntentNavigationEntry.Builder(intent).addFlags(131072).withAnimations(new NavigationEntry.CustomAnimations(R.anim.pull_up_from_bottom, R.anim.do_nothing)).build();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryBuild, "build(...)");
            return intentNavigationEntryBuild;
        }
    }
}
