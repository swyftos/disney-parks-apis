package mn;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.park.s6;
import com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;
import com.disney.wdpro.profile_ui.model.adapter_items.LinkMembershipItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u30.c;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u001b\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lmn/b;", "Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "Lu30/c;", "mepEnvironment", "<init>", "(Lu30/c;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "getLinkAnnualPassIntent", "(Landroid/content/Context;)Landroid/content/Intent;", "getResetPinIntent", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getMagicBandsNavigationEntry", "(Landroid/content/Context;)Lcom/disney/wdpro/aligator/NavigationEntry;", "getLinkMainEntrancePassIntent", "getSignInCancelNavigationEntry", "Lu30/c;", "Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "profileNavEntriesBuilderProvider", "Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements ProfilePluginProvider {

    @NotNull
    private final c mepEnvironment;
    private ProfileNavEntriesBuilderProvider profileNavEntriesBuilderProvider;

    public b(@NotNull c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "mepEnvironment");
        this.mepEnvironment = cVar;
    }

    @Nullable
    public Intent getLinkAnnualPassIntent(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Nullable
    public Intent getLinkMainEntrancePassIntent(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(this.mepEnvironment.getMepLinkURL()));
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            return intent;
        }
        return null;
    }

    @NotNull
    public /* bridge */ LinkMembershipItem getLinkMembershipItem() {
        return super.getLinkMembershipItem();
    }

    @Nullable
    public NavigationEntry<?> getMagicBandsNavigationEntry(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Nullable
    public Intent getResetPinIntent(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Nullable
    public /* bridge */ Intent getShowQRIntent(@NotNull Context context) {
        return super.getShowQRIntent(context);
    }

    @NotNull
    public NavigationEntry<?> getSignInCancelNavigationEntry(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.profileNavEntriesBuilderProvider == null) {
            ProfileUIComponentProvider applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider");
            this.profileNavEntriesBuilderProvider = applicationContext.getProfileUiComponent().getProfileConfiguration().getProfileNavEntriesBuilderProvider();
        }
        ProfileNavEntriesBuilderProvider profileNavEntriesBuilderProvider = this.profileNavEntriesBuilderProvider;
        if (profileNavEntriesBuilderProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileNavEntriesBuilderProvider");
            profileNavEntriesBuilderProvider = null;
        }
        IntentNavigationEntry.b navigationEntryForProfileLanding = profileNavEntriesBuilderProvider.getNavigationEntryForProfileLanding(context, (NavigationEntry) null);
        int i = s6.do_nothing;
        IntentNavigationEntry intentNavigationEntryM = navigationEntryForProfileLanding.withAnimations(new NavigationEntry.b(i, i)).q().o().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }
}
