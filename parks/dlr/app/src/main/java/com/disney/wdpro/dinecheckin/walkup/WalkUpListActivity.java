package com.disney.wdpro.dinecheckin.walkup;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.deeplink.o0;
import com.disney.wdpro.commons.monitor.KotlinExtKt;
import com.disney.wdpro.commons.monitor.ViewModelExtKt;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.checkin.BaseCheckInStackActivity;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.walkup.cancel.WalkUpListCancelFragmentArgs;
import com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragmentArgs;
import com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeFragment;
import com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeFragmentArgs;
import com.disney.wdpro.fnb.commons.k;
import java.io.Serializable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u8.n0;
import u8.o1;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 A2\u00020\u00012\u00020\u0002:\u0003ABCB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u0011\u0010\u0014\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0015¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010#\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\u0004J\u0011\u0010+\u001a\u0004\u0018\u00010(H\u0000¢\u0006\u0004\b)\u0010*J\u000f\u0010/\u001a\u00020,H\u0000¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u0010¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u0007¢\u0006\u0004\b3\u0010\u0004R(\u00106\u001a\b\u0012\u0004\u0012\u000205048\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001b\u0010@\u001a\u0002058@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?¨\u0006D"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity;", "Lcom/disney/wdpro/dinecheckin/checkin/BaseCheckInStackActivity;", "Lcom/disney/wdpro/dinecheckin/walkup/NavigatorProvider;", "<init>", "()V", "Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivityState;", "state", "", "onStateChange", "(Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivityState;)V", "setTheme", "overrideEnterTransition", "navigateToDestination", "", "getFacilityId", "()Ljava/lang/String;", "", "getPartySize", "()I", "getCompletionDeepLink", "getConfirmationNumber", "Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$Destination;", "getDestinationId", "()Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$Destination;", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "finish", "onUserInteraction", "onBackPressed", "Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$WaitTimeEntryPoint;", "getWaitTimeEntryPoint$dinecheckin_release", "()Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$WaitTimeEntryPoint;", "getWaitTimeEntryPoint", "", "getLastUserInteraction$dinecheckin_release", "()J", "getLastUserInteraction", "idleTimeLimit", "setIdleTimeLimit", "(I)V", "navigateToHostCompletionDeepLinkIfPresentThenFinish", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivityViewModel;", "activityViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getActivityViewModelFactory$dinecheckin_release", "()Lcom/disney/wdpro/fnb/commons/k;", "setActivityViewModelFactory$dinecheckin_release", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel$dinecheckin_release", "()Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivityViewModel;", "viewModel", "Companion", "Destination", "WaitTimeEntryPoint", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalkUpListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalkUpListActivity.kt\ncom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,276:1\n41#2,2:277\n29#2:279\n43#2:280\n19#2,3:281\n22#2:285\n19#3:284\n*S KotlinDebug\n*F\n+ 1 WalkUpListActivity.kt\ncom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity\n*L\n64#1:277,2\n64#1:279\n64#1:280\n45#1:281,3\n45#1:285\n45#1:284\n*E\n"})
public final class WalkUpListActivity extends BaseCheckInStackActivity implements NavigatorProvider {

    @NotNull
    private static final String WALK_UP_COMPLETION_DEEP_LINK_KEY = "WALK_UP_COMPLETION_DEEP_LINK_KEY";

    @NotNull
    private static final String WALK_UP_CONFIRMATION_NUMBER_KEY = "WALK_UP_CONFIRMATION_NUMBER_KEY";

    @NotNull
    private static final String WALK_UP_DESTINATION_ID_KEY = "WALK_UP_DESTINATION_ID_KEY";

    @NotNull
    private static final String WALK_UP_FACILITY_ID_KEY = "WALK_UP_FACILITY_ID_KEY";

    @NotNull
    private static final String WALK_UP_PARTY_SIZE_KEY = "WALK_UP_PARTY_SIZE_KEY";

    @NotNull
    private static final String WALK_UP_SESSION_KEY = "WALK_UP_SESSION_KEY";

    @NotNull
    private static final String WALK_UP_WAIT_TIME_ENTRY_POINT_KEY = "WALK_UP_WAIT_TIME_ENTRY_POINT_KEY";

    @Inject
    public k<WalkUpListActivityViewModel> activityViewModelFactory;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dinecheckin.walkup.d
        public final Object invoke() {
            return WalkUpListActivity.viewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jg\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0018\u0010\u0019JK\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0018\u0010\u001bJ3\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0018\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010 \u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0014\u0010!\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0014\u0010#\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u001eR\u0014\u0010$\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u001e¨\u0006%"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "", "partySize", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$Destination;", "destination", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK, "Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$WaitTimeEntryPoint;", "waitTimeEntryPoint", "Landroid/content/Intent;", "newIntent", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$Destination;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$WaitTimeEntryPoint;)Landroid/content/Intent;", "Lcom/disney/wdpro/aligator/NavigationEntry$b;", "customAnimations", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "newNavigationEntry", "(Landroid/content/Context;Lcom/disney/wdpro/aligator/NavigationEntry$b;Ljava/lang/Integer;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "session", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Integer;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$WaitTimeEntryPoint;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", WalkUpListActivity.WALK_UP_FACILITY_ID_KEY, "Ljava/lang/String;", WalkUpListActivity.WALK_UP_PARTY_SIZE_KEY, WalkUpListActivity.WALK_UP_CONFIRMATION_NUMBER_KEY, WalkUpListActivity.WALK_UP_DESTINATION_ID_KEY, WalkUpListActivity.WALK_UP_SESSION_KEY, WalkUpListActivity.WALK_UP_COMPLETION_DEEP_LINK_KEY, WalkUpListActivity.WALK_UP_WAIT_TIME_ENTRY_POINT_KEY, "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Intent newIntent(Context context, String facilityId, Integer partySize, String confirmationNumber, Destination destination, CheckInSession checkInSession, String completionDeepLink, WaitTimeEntryPoint waitTimeEntryPoint) {
            Intent intent = new Intent(context, (Class<?>) WalkUpListActivity.class);
            intent.putExtra(WalkUpListActivity.WALK_UP_SESSION_KEY, checkInSession);
            intent.putExtra(WalkUpListActivity.WALK_UP_FACILITY_ID_KEY, facilityId);
            intent.putExtra(WalkUpListActivity.WALK_UP_PARTY_SIZE_KEY, partySize);
            intent.putExtra(WalkUpListActivity.WALK_UP_CONFIRMATION_NUMBER_KEY, confirmationNumber);
            intent.putExtra(WalkUpListActivity.WALK_UP_DESTINATION_ID_KEY, destination);
            intent.putExtra(WalkUpListActivity.WALK_UP_COMPLETION_DEEP_LINK_KEY, completionDeepLink);
            intent.putExtra(WalkUpListActivity.WALK_UP_WAIT_TIME_ENTRY_POINT_KEY, waitTimeEntryPoint);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            return intent;
        }

        static /* synthetic */ Intent newIntent$default(Companion companion, Context context, String str, Integer num, String str2, Destination destination, CheckInSession checkInSession, String str3, WaitTimeEntryPoint waitTimeEntryPoint, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 4) != 0) {
                num = null;
            }
            if ((i & 8) != 0) {
                str2 = null;
            }
            if ((i & 32) != 0) {
                checkInSession = null;
            }
            if ((i & 64) != 0) {
                str3 = null;
            }
            if ((i & 128) != 0) {
                waitTimeEntryPoint = null;
            }
            return companion.newIntent(context, str, num, str2, destination, checkInSession, str3, waitTimeEntryPoint);
        }

        public static /* synthetic */ IntentNavigationEntry newNavigationEntry$default(Companion companion, Context context, NavigationEntry.b bVar, Integer num, int i, Object obj) {
            if ((i & 2) != 0) {
                bVar = new com.disney.wdpro.support.anim.d();
            }
            if ((i & 4) != 0) {
                num = null;
            }
            return companion.newNavigationEntry(context, bVar, num);
        }

        @JvmOverloads
        @NotNull
        public final IntentNavigationEntry newNavigationEntry(@NotNull Context context, @NotNull String str, @NotNull WaitTimeEntryPoint waitTimeEntryPoint) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
            Intrinsics.checkNotNullParameter(waitTimeEntryPoint, "waitTimeEntryPoint");
            return newNavigationEntry$default(this, context, str, null, null, null, waitTimeEntryPoint, 28, null);
        }

        private Companion() {
        }

        @JvmOverloads
        @NotNull
        public final IntentNavigationEntry newNavigationEntry(@NotNull Context context, @NotNull String str, @Nullable Integer num, @Nullable CheckInSession checkInSession, @NotNull WaitTimeEntryPoint waitTimeEntryPoint) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
            Intrinsics.checkNotNullParameter(waitTimeEntryPoint, "waitTimeEntryPoint");
            return newNavigationEntry$default(this, context, str, num, checkInSession, null, waitTimeEntryPoint, 16, null);
        }

        public static /* synthetic */ IntentNavigationEntry newNavigationEntry$default(Companion companion, Context context, String str, Integer num, CheckInSession checkInSession, String str2, WaitTimeEntryPoint waitTimeEntryPoint, int i, Object obj) {
            if ((i & 4) != 0) {
                num = 0;
            }
            return companion.newNavigationEntry(context, str, num, (i & 8) != 0 ? null : checkInSession, (i & 16) != 0 ? null : str2, waitTimeEntryPoint);
        }

        @JvmOverloads
        @NotNull
        public final IntentNavigationEntry newNavigationEntry(@NotNull Context context, @NotNull String str, @Nullable Integer num, @NotNull WaitTimeEntryPoint waitTimeEntryPoint) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
            Intrinsics.checkNotNullParameter(waitTimeEntryPoint, "waitTimeEntryPoint");
            return newNavigationEntry$default(this, context, str, num, null, null, waitTimeEntryPoint, 24, null);
        }

        @JvmOverloads
        @NotNull
        public final IntentNavigationEntry newNavigationEntry(@NotNull Context context, @NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
            Intrinsics.checkNotNullParameter(str2, CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER);
            return newNavigationEntry$default(this, context, str, str2, null, 8, null);
        }

        public static /* synthetic */ IntentNavigationEntry newNavigationEntry$default(Companion companion, Context context, String str, String str2, String str3, int i, Object obj) {
            if ((i & 8) != 0) {
                str3 = null;
            }
            return companion.newNavigationEntry(context, str, str2, str3);
        }

        @NotNull
        public final IntentNavigationEntry newNavigationEntry(@NotNull Context context, @NotNull NavigationEntry.b customAnimations, @Nullable Integer partySize) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(customAnimations, "customAnimations");
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(newIntent$default(this, context, null, partySize, null, Destination.LIST, null, null, WaitTimeEntryPoint.WALK_UP_LIST, 106, null)).withAnimations(customAnimations).withLoginCheck().m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }

        @JvmOverloads
        @NotNull
        public final IntentNavigationEntry newNavigationEntry(@NotNull Context context, @NotNull String facilityId, @Nullable Integer partySize, @Nullable CheckInSession session, @Nullable String completionDeepLink, @NotNull WaitTimeEntryPoint waitTimeEntryPoint) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(facilityId, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
            Intrinsics.checkNotNullParameter(waitTimeEntryPoint, "waitTimeEntryPoint");
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(newIntent$default(this, context, facilityId, partySize, null, Destination.WAIT_TIME, session, completionDeepLink, waitTimeEntryPoint, 8, null)).withAnimations(new com.disney.wdpro.support.anim.d()).withLoginCheck().m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }

        @JvmOverloads
        @NotNull
        public final IntentNavigationEntry newNavigationEntry(@NotNull Context context, @NotNull String facilityId, @NotNull String confirmationNumber, @Nullable String completionDeepLink) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(facilityId, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
            Intrinsics.checkNotNullParameter(confirmationNumber, CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER);
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(newIntent$default(this, context, facilityId, null, confirmationNumber, Destination.CANCEL, null, completionDeepLink, null, 164, null)).withAnimations(new com.disney.wdpro.support.anim.d()).withLoginCheck().m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$Destination;", "", "<init>", "(Ljava/lang/String;I)V", "LIST", "WAIT_TIME", "CANCEL", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Destination {
        LIST,
        WAIT_TIME,
        CANCEL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Destination> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$WaitTimeEntryPoint;", "", "<init>", "(Ljava/lang/String;I)V", "SEARCH", "WALK_UP_LIST", "RESTAURANT_DETAIL", "FINDER_MAP", "DEEP_LINK", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum WaitTimeEntryPoint {
        SEARCH,
        WALK_UP_LIST,
        RESTAURANT_DETAIL,
        FINDER_MAP,
        DEEP_LINK;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<WaitTimeEntryPoint> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Destination.values().length];
            try {
                iArr[Destination.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Destination.WAIT_TIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Destination.CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String getCompletionDeepLink() {
        return getIntent().getStringExtra(WALK_UP_COMPLETION_DEEP_LINK_KEY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String getConfirmationNumber() {
        return getIntent().getStringExtra(WALK_UP_CONFIRMATION_NUMBER_KEY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Destination getDestinationId() {
        Serializable serializableExtra = getIntent().getSerializableExtra(WALK_UP_DESTINATION_ID_KEY);
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.walkup.WalkUpListActivity.Destination");
        return (Destination) serializableExtra;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String getFacilityId() {
        return getIntent().getStringExtra(WALK_UP_FACILITY_ID_KEY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int getPartySize() {
        return getIntent().getIntExtra(WALK_UP_PARTY_SIZE_KEY, getCopyProvider().getDefaultPartySize());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    private final void navigateToDestination() throws NoWhenBranchMatchedException {
        n0 n0VarA = u8.b.a(this, R.id.walk_up_activity_nav_host_fragment);
        o1 o1VarB = n0VarA.x().b(R.navigation.walk_up_list_navigation);
        int i = WhenMappings.$EnumSwitchMapping$0[getDestinationId().ordinal()];
        if (i == 1) {
            WalkUpListFragmentArgs.Builder builder = new WalkUpListFragmentArgs.Builder(getIntent().getIntExtra(WALK_UP_PARTY_SIZE_KEY, 0));
            o1VarB.S(R.id.walkUpListFragment);
            n0VarA.e0(o1VarB, builder.build().toBundle());
            return;
        }
        if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            String facilityId = getFacilityId();
            String confirmationNumber = getConfirmationNumber();
            o1VarB.S(R.id.cancelFragment);
            if (facilityId == null || confirmationNumber == null) {
                return;
            }
            n0VarA.e0(o1VarB, new WalkUpListCancelFragmentArgs.Builder(facilityId, confirmationNumber).build().toBundle());
            return;
        }
        String facilityId2 = getFacilityId();
        int partySize = getPartySize();
        String completionDeepLink = getCompletionDeepLink();
        o1VarB.S(R.id.waitTimeFragment);
        if (facilityId2 != null) {
            WaitTimeFragmentArgs.Builder builder2 = new WaitTimeFragmentArgs.Builder(facilityId2, partySize);
            builder2.setCompletionDeepLink(completionDeepLink);
            n0VarA.e0(o1VarB, builder2.build().toBundle());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onStateChange(WalkUpListActivityState state) {
        if (state instanceof WalkUpListActivityState.IdleMaxReached) {
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void overrideEnterTransition() {
        if (getDestinationId() == Destination.CANCEL) {
            overridePendingTransition(R.anim.dine_check_in_fade_in, R.anim.do_nothing);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setTheme() {
        if (getDestinationId() != Destination.CANCEL) {
            getTheme().applyStyle(R.style.DineSwipeToDismissActivityTheme, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WalkUpListActivityViewModel viewModel_delegate$lambda$0(WalkUpListActivity walkUpListActivity) {
        return (WalkUpListActivityViewModel) v1.f(walkUpListActivity, walkUpListActivity.getActivityViewModelFactory$dinecheckin_release()).a(WalkUpListActivityViewModel.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.dinecheckin.checkin.BaseCheckInStackActivity
    public void finish() {
        super.finish();
        if (getDestinationId() == Destination.CANCEL) {
            overridePendingTransition(R.anim.do_nothing, R.anim.dine_check_in_fade_out);
        }
    }

    @NotNull
    public final k<WalkUpListActivityViewModel> getActivityViewModelFactory$dinecheckin_release() {
        k<WalkUpListActivityViewModel> kVar = this.activityViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("activityViewModelFactory");
        return null;
    }

    public final long getLastUserInteraction$dinecheckin_release() {
        return getViewModel$dinecheckin_release().getLastUserInteractionMillis();
    }

    @Override // com.disney.wdpro.dinecheckin.walkup.NavigatorProvider
    @Nullable
    public com.disney.wdpro.aligator.c getNavigator() {
        return ((com.disney.wdpro.commons.d) this).navigator;
    }

    @NotNull
    public final WalkUpListActivityViewModel getViewModel$dinecheckin_release() {
        return (WalkUpListActivityViewModel) this.viewModel.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final WaitTimeEntryPoint getWaitTimeEntryPoint$dinecheckin_release() {
        return (WaitTimeEntryPoint) getIntent().getSerializableExtra(WALK_UP_WAIT_TIME_ENTRY_POINT_KEY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void navigateToHostCompletionDeepLinkIfPresentThenFinish() {
        com.disney.wdpro.aligator.c cVar;
        String completionDeepLink = getCompletionDeepLink();
        if (completionDeepLink != null && !StringsKt.isBlank(completionDeepLink) && (cVar = ((com.disney.wdpro.commons.d) this).navigator) != null) {
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            o0.e(cVar, applicationContext, completionDeepLink);
        }
        finish();
    }

    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        getViewModel$dinecheckin_release().onActivityResult(requestCode, resultCode);
    }

    public void onBackPressed() {
        FragmentManager childFragmentManager;
        List listE0;
        Fragment fragmentJ0 = getSupportFragmentManager().J0();
        if (!(((fragmentJ0 == null || (childFragmentManager = fragmentJ0.getChildFragmentManager()) == null || (listE0 = childFragmentManager.E0()) == null) ? null : (Fragment) listE0.get(0)) instanceof WaitTimeFragment)) {
            super.onBackPressed();
        } else {
            getToolbar().show();
            getViewModel$dinecheckin_release().navigateBackToWalkUpList();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.dinecheckin.checkin.BaseCheckInStackActivity
    @SuppressLint({"SourceLockedOrientationActivity"})
    protected void onCreate(@Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        setRequestedOrientation(1);
        setTheme();
        super.onCreate(savedInstanceState);
        overrideEnterTransition();
        setContentView(R.layout.dine_check_in_walk_up_list_activity_layout);
        navigateToDestination();
        m0<WalkUpListActivityState> stateLiveData = getViewModel$dinecheckin_release().getStateLiveData();
        ViewModelExtKt.unObserve(this, stateLiveData);
        stateLiveData.observe(this, new s0() { // from class: com.disney.wdpro.dinecheckin.walkup.WalkUpListActivity$onCreate$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onStateChange((WalkUpListActivityState) t);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onUserInteraction() {
        super/*android.app.Activity*/.onUserInteraction();
        getViewModel$dinecheckin_release().onUserInteraction();
    }

    public final void setActivityViewModelFactory$dinecheckin_release(@NotNull k<WalkUpListActivityViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.activityViewModelFactory = kVar;
    }

    public final void setIdleTimeLimit(int idleTimeLimit) {
        getViewModel$dinecheckin_release().setIdleTimeLimit(idleTimeLimit);
    }
}
