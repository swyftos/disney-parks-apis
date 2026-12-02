package com.disney.cruise.disneycruise.activities.mble.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.activities.mble.ui.fragment.MBleLandingFragment;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.app.DclActivity;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MBleLandingActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0002¨\u0006\u000b"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/mble/ui/MBleLandingActivity;", "Lcom/go/disney/disneycruise/app/DclActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "finish", "setWindowFlags", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MBleLandingActivity extends DclActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setWindowFlags();
        addFragment(MBleLandingFragment.INSTANCE.newInstance());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super.finish();
        overridePendingTransition(R$anim.do_nothing, R$anim.pull_down_to_bottom);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setWindowFlags() {
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().clearFlags(67108864);
        getWindow().setStatusBarColor(0);
        getWindow().setFlags(512, 512);
    }

    /* JADX INFO: compiled from: MBleLandingActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/mble/ui/MBleLandingActivity$Companion;", "", "<init>", "()V", "getNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Type inference failed for: r2v6, types: [com.disney.wdpro.aligator.IntentNavigationEntry, java.lang.Object] */
        @JvmStatic
        public final IntentNavigationEntry getNavigationEntry(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            ?? Build2 = new IntentNavigationEntry.Builder(new Intent(context, (Class<?>) MBleLandingActivity.class)).withAnimations(new NavigationEntry.CustomAnimations(R$anim.pull_up_from_bottom, R$anim.do_nothing)).build2();
            Intrinsics.checkNotNullExpressionValue((Object) Build2, "build(...)");
            return Build2;
        }
    }
}
