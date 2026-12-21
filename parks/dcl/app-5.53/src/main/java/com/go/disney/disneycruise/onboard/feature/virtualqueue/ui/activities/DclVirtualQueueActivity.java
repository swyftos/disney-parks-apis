package com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.activities;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.disney.wdpro.R;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.fragments.VirtualQueueDebarkationTicketFragment;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.fragments.VirtualQueueLearnMoreFragment;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DclVirtualQueueActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\t"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/activities/DclVirtualQueueActivity;", "Lcom/go/disney/disneycruise/onboard/app/DclOnBoardActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DclVirtualQueueActivity extends DclOnBoardActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String PATH = "path";
    private static final String QUEUE_NAME = "queue_name";

    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    /* JADX INFO: compiled from: DclVirtualQueueActivity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/activities/DclVirtualQueueActivity$Companion;", "", "<init>", "()V", "QUEUE_NAME", "", "PATH", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nDclVirtualQueueActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DclVirtualQueueActivity.kt\ncom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/activities/DclVirtualQueueActivity$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,54:1\n1#2:55\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NavigationEntry<?> getNavigationEntry(Context context, Uri uri) {
            String str;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intent intent = new Intent(context, (Class<?>) DclVirtualQueueActivity.class);
            intent.putExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, true);
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            String str2 = null;
            intent.putExtra(DclVirtualQueueActivity.QUEUE_NAME, (queryParameterNames == null || (str = (String) CollectionsKt.firstOrNull(queryParameterNames)) == null) ? null : uri.getQueryParameter(str));
            String host = uri.getHost();
            if (host != null) {
                str2 = host + uri.getPath();
            }
            intent.putExtra(DclVirtualQueueActivity.PATH, str2);
            IntentNavigationEntry intentNavigationEntryBuild = new IntentNavigationEntry.Builder(intent).withAnimations(new NavigationEntry.CustomAnimations(R.anim.pull_up_from_bottom, R.anim.do_nothing)).build();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryBuild, "build(...)");
            return intentNavigationEntryBuild;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setLightStatusBarMode();
        showHeader(8);
        String stringExtra = getIntent().getStringExtra(PATH);
        if (stringExtra != null) {
            int iHashCode = stringExtra.hashCode();
            if (iHashCode == 891150050) {
                if (stringExtra.equals("virtual_queue/learn_more")) {
                    addFragment(VirtualQueueLearnMoreFragment.INSTANCE.newInstance(getIntent().getStringExtra(QUEUE_NAME)));
                }
            } else if (iHashCode == 1933883828 && stringExtra.equals("virtual_queue/view_ticket")) {
                addFragment(VirtualQueueDebarkationTicketFragment.INSTANCE.newInstance(getIntent().getStringExtra(QUEUE_NAME)));
            }
        }
    }
}
