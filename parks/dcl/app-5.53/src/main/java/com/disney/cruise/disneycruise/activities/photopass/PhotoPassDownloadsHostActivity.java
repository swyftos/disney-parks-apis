package com.disney.cruise.disneycruise.activities.photopass;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoPassDownloadsHostActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0014¨\u0006\f"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/photopass/PhotoPassDownloadsHostActivity;", "Lcom/go/disney/disneycruise/app/navigation/DclBaseActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class PhotoPassDownloadsHostActivity extends DclBaseActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.activity_photopass_downloads_host);
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction().replace(R$id.photopass_downloads_fragment_container, DclDownloadsFragment.Companion.newInstance(getIntent().getBooleanExtra("START_DOWNLOAD", false)), "DclDownloadsFragment").commit();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super/*androidx.activity.ComponentActivity*/.onNewIntent(intent);
        setIntent(intent);
        if (intent.getBooleanExtra("START_DOWNLOAD", false)) {
            DclDownloadsFragment dclDownloadsFragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("DclDownloadsFragment");
            DclDownloadsFragment dclDownloadsFragment = dclDownloadsFragmentFindFragmentByTag instanceof DclDownloadsFragment ? dclDownloadsFragmentFindFragmentByTag : null;
            if (dclDownloadsFragment != null) {
                dclDownloadsFragment.handleStartDownloadRequest();
            }
        }
    }

    /* JADX INFO: compiled from: PhotoPassDownloadsHostActivity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/photopass/PhotoPassDownloadsHostActivity$Companion;", "", "<init>", "()V", "START_DOWNLOAD", "", "FRAGMENT_TAG", "newInstance", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "startDownload", "", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ Intent newInstance$default(Companion companion, Context context, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return companion.newInstance(context, z);
        }

        public final Intent newInstance(Context context, boolean startDownload) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) PhotoPassDownloadsHostActivity.class);
            intent.putExtra("START_DOWNLOAD", startDownload);
            intent.addFlags(603979776);
            return intent;
        }
    }
}
