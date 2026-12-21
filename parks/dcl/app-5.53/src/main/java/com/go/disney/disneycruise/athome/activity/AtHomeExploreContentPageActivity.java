package com.go.disney.disneycruise.athome.activity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.activity.OnBackPressedCallback;
import com.disney.wdpro.R;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.app.DclActivity;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.fragment.AtHomeContentPageFragment;
import com.go.disney.disneycruise.sdui.view.Template42PageFragment;
import com.go.disney.disneycruise.widget.HeaderView;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtHomeExploreContentPageActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0014R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/athome/activity/AtHomeExploreContentPageActivity;", "Lcom/go/disney/disneycruise/app/DclActivity;", "<init>", "()V", "fragment", "Lcom/go/disney/disneycruise/athome/fragment/AtHomeContentPageFragment;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AtHomeExploreContentPageActivity extends DclActivity {
    private static final String CONTENT_ID = "content-id";
    private static final String PRESENTATION = "presentation";
    private AtHomeContentPageFragment fragment;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @JvmStatic
    public static final IntentNavigationEntry getNavigationEntry(Context context, Uri uri) {
        return INSTANCE.getNavigationEntry(context, uri);
    }

    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setLightStatusBarMode();
        if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
            getSupportFragmentManager().popBackStackImmediate(getSupportFragmentManager().getBackStackEntryAt(0).getName(), 1);
        } else {
            AtHomeContentPageFragment atHomeContentPageFragmentNewInstance$default = AtHomeContentPageFragment.Companion.newInstance$default(AtHomeContentPageFragment.INSTANCE, getIntent().getStringExtra("content-id"), false, "stack", 2, null);
            this.fragment = atHomeContentPageFragmentNewInstance$default;
            Intrinsics.checkNotNull(atHomeContentPageFragmentNewInstance$default);
            addFragment(atHomeContentPageFragmentNewInstance$default);
        }
        ((HeaderView) findViewById(R$id.header_view)).setVisibility(8);
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.go.disney.disneycruise.athome.activity.AtHomeExploreContentPageActivity.onCreate.1
            {
                super(true);
            }

            public void handleOnBackPressed() {
                if (AtHomeExploreContentPageActivity.this.getSupportFragmentManager().getBackStackEntryCount() == 0) {
                    Bundle extras = AtHomeExploreContentPageActivity.this.getIntent().getExtras();
                    if (Intrinsics.areEqual("stack", extras != null ? extras.getString("presentation") : null)) {
                        AtHomeExploreContentPageActivity.this.finish();
                        return;
                    }
                }
                setEnabled(false);
                AtHomeExploreContentPageActivity.this.getOnBackPressedDispatcher().onBackPressed();
                setEnabled(true);
            }
        });
    }

    protected void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super/*androidx.activity.ComponentActivity*/.onNewIntent(intent);
    }

    /* JADX INFO: compiled from: AtHomeExploreContentPageActivity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/athome/activity/AtHomeExploreContentPageActivity$Companion;", "", "<init>", "()V", "CONTENT_ID", "", Template42PageFragment.ARG_PRESENTATION, "getNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final IntentNavigationEntry getNavigationEntry(Context context, Uri uri) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intent intent = new Intent(context, (Class<?>) AtHomeExploreContentPageActivity.class);
            String queryParameter = uri.getQueryParameter("presentation");
            if (queryParameter == null) {
                queryParameter = "stack";
            }
            String queryParameter2 = uri.getQueryParameter("content-id");
            if (queryParameter2 == null) {
                queryParameter2 = "";
            }
            intent.putExtra("content-id", queryParameter2);
            intent.putExtra("presentation", queryParameter);
            intent.putExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, true);
            IntentNavigationEntry intentNavigationEntryBuild = new IntentNavigationEntry.Builder(intent).withAnimations(new NavigationEntry.CustomAnimations(R.anim.pull_up_from_bottom, R.anim.do_nothing)).build();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryBuild, "build(...)");
            return intentNavigationEntryBuild;
        }
    }
}
