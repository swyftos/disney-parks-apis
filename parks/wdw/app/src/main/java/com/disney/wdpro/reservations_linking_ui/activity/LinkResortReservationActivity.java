package com.disney.wdpro.reservations_linking_ui.activity;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.family_and_friends_ui.ui.activity.AddGuestActivity;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.AddGuestFragment;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.recommender.ui.create_party.SelectAllAdapter;
import com.disney.wdpro.reservations_linking_ui.fragment.f;
import com.disney.wdpro.reservations_linking_ui.fragment.k;
import com.disney.wdpro.reservations_linking_ui.fragment.l;
import com.disney.wdpro.reservations_linking_ui.fragment.m;
import com.disney.wdpro.reservations_linking_ui.fragment.n;
import com.disney.wdpro.reservations_linking_ui.model.e;
import com.disney.wdpro.reservations_linking_ui.model.i;
import com.disney.wdpro.support.anim.g;
import com.google.common.base.p;
import com.google.common.collect.t1;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t60.a;

/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 S2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001TB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u0007J#\u0010\u001f\u001a\u00020\n2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00160\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010\u0007J%\u0010%\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u00192\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00160#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u0019\u0010+\u001a\u00020\n2\b\u0010*\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\nH\u0016¢\u0006\u0004\b-\u0010\u0007J\u0019\u00100\u001a\u00020\n2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\nH\u0016¢\u0006\u0004\b2\u0010\u0007J)\u00108\u001a\u00020\n2\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u0002032\b\u00107\u001a\u0004\u0018\u000106H\u0014¢\u0006\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0018\u0010B\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010G\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010I\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010K\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001e\u0010O\u001a\n\u0012\u0004\u0012\u00020N\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010Q\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010R¨\u0006U"}, d2 = {"Lcom/disney/wdpro/reservations_linking_ui/activity/LinkResortReservationActivity;", "Lt60/a;", "Lcom/disney/wdpro/reservations_linking_ui/fragment/k$c;", "Lcom/disney/wdpro/reservations_linking_ui/fragment/m$a;", "Lcom/disney/wdpro/reservations_linking_ui/fragment/l$c;", "Lcom/disney/wdpro/reservations_linking_ui/fragment/f$b;", "<init>", "()V", "Lcom/disney/wdpro/reservations_linking_ui/model/m;", "resortReservationCheck", "", "m1", "(Lcom/disney/wdpro/reservations_linking_ui/model/m;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "L0", "", "reservationNumber", "j0", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/friendsservices/model/Friend;", "R", "()Lcom/disney/wdpro/friendsservices/model/Friend;", "Lcom/disney/wdpro/reservations_linking_ui/model/e;", "E0", "()Lcom/disney/wdpro/reservations_linking_ui/model/e;", "F0", "", "matchedResults", "y0", "(Ljava/util/Map;)V", "G", "guest", "", "matchedFriends", "O", "(Lcom/disney/wdpro/reservations_linking_ui/model/e;Ljava/util/List;)V", "", "l0", "()Z", "friend", "i", "(Lcom/disney/wdpro/friendsservices/model/Friend;)V", "H", "Landroidx/fragment/app/Fragment;", "fragment", "M0", "(Landroidx/fragment/app/Fragment;)V", "x", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Ls60/k;", "reservationsLinkingConfiguration", "Ls60/k;", "l1", "()Ls60/k;", "setReservationsLinkingConfiguration", "(Ls60/k;)V", "Lcom/disney/wdpro/friendsservices/model/Profile;", l.PROFILE, "Lcom/disney/wdpro/friendsservices/model/Profile;", "Lcom/disney/wdpro/reservations_linking_ui/model/i;", "resortReservationDetails", "Lcom/disney/wdpro/reservations_linking_ui/model/i;", "lastName", "Ljava/lang/String;", "guestToMatch", "Lcom/disney/wdpro/reservations_linking_ui/model/e;", "friendToBeMatched", "Lcom/disney/wdpro/friendsservices/model/Friend;", "Lcom/google/common/base/p;", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "successNavigationEntry", "Lcom/google/common/base/p;", "pendingUpdate", "Z", "Companion", "a", "reservations-linking-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinkResortReservationActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkResortReservationActivity.kt\ncom/disney/wdpro/reservations_linking_ui/activity/LinkResortReservationActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,248:1\n1#2:249\n*E\n"})
public class LinkResortReservationActivity extends a implements k.c, m.a, l.c, f.b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int MODIFY_RESERVATION_CODE = 2;

    @NotNull
    public static final String RESORT_RESERVATION_CHECK_EXTRA = "LinkResortReservationActivity.resortReservationCheckExtra";

    @NotNull
    private static final String SUCCESS_NAVIGATION_ENTRY_EXTRA = "LinkResortReservationActivity.SuccessNavigationEntryExtra";

    @Nullable
    private Friend friendToBeMatched;

    @Nullable
    private e guestToMatch;

    @Nullable
    private String lastName;
    private boolean pendingUpdate;

    @Nullable
    private Profile profile;

    @Inject
    public s60.k reservationsLinkingConfiguration;

    @Nullable
    private i resortReservationDetails;

    @Nullable
    private p<IntentNavigationEntry> successNavigationEntry;

    /* JADX INFO: renamed from: com.disney.wdpro.reservations_linking_ui.activity.LinkResortReservationActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/reservations_linking_ui/activity/LinkResortReservationActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "a", "(Landroid/content/Context;)Landroid/content/Intent;", "Lcom/disney/wdpro/reservations_linking_ui/model/m;", "resortReservationCheck", "b", "(Landroid/content/Context;Lcom/disney/wdpro/reservations_linking_ui/model/m;)Landroid/content/Intent;", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "successNavigationEntry", "c", "(Landroid/content/Context;Lcom/disney/wdpro/aligator/IntentNavigationEntry;)Landroid/content/Intent;", "", "RESORT_RESERVATION_CHECK_EXTRA", "Ljava/lang/String;", "", "MODIFY_RESERVATION_CODE", "I", "SUCCESS_NAVIGATION_ENTRY_EXTRA", "reservations-linking-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent a(@Nullable Context context) {
            return new Intent(context, (Class<?>) LinkResortReservationActivity.class);
        }

        @NotNull
        public final Intent b(@Nullable Context context, @Nullable com.disney.wdpro.reservations_linking_ui.model.m resortReservationCheck) {
            Intent intent = new Intent(context, (Class<?>) LinkResortReservationActivity.class);
            intent.putExtra(LinkResortReservationActivity.RESORT_RESERVATION_CHECK_EXTRA, resortReservationCheck);
            return intent;
        }

        @JvmStatic
        @NotNull
        public final Intent c(@Nullable Context context, @Nullable IntentNavigationEntry successNavigationEntry) {
            Intent intent = new Intent(context, (Class<?>) LinkResortReservationActivity.class);
            intent.putExtra(LinkResortReservationActivity.SUCCESS_NAVIGATION_ENTRY_EXTRA, (Parcelable) successNavigationEntry);
            return intent;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent j1(@Nullable Context context) {
        return INSTANCE.a(context);
    }

    @JvmStatic
    @NotNull
    public static final Intent k1(@Nullable Context context, @Nullable IntentNavigationEntry intentNavigationEntry) {
        return INSTANCE.c(context, intentNavigationEntry);
    }

    private final void m1(com.disney.wdpro.reservations_linking_ui.model.m resortReservationCheck) {
        this.profile = resortReservationCheck.a();
        this.resortReservationDetails = resortReservationCheck.c();
        this.lastName = resortReservationCheck.b();
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.l.c
    @Nullable
    /* JADX INFO: renamed from: E0, reason: from getter */
    public e getGuestToMatch() {
        return this.guestToMatch;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.l.c
    public void F0() {
        this.friendToBeMatched = null;
        this.guestToMatch = null;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.l.c
    public void G() {
        ((d) this).navigator.v(n.s0(this.resortReservationDetails, this.lastName, this.profile)).withAnimations(new g()).navigate();
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.f.b
    public void H() {
        this.pendingUpdate = false;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.k.c
    public void L0(@NotNull com.disney.wdpro.reservations_linking_ui.model.m resortReservationCheck) {
        Intrinsics.checkNotNullParameter(resortReservationCheck, "resortReservationCheck");
        m1(resortReservationCheck);
        c cVar = ((d) this).navigator;
        i iVar = this.resortReservationDetails;
        cVar.v(l.m0(iVar != null ? iVar.l() : null, this.profile)).withAnimations(new g()).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.reservations_linking_ui.fragment.f.b
    public void M0(@Nullable Fragment fragment) {
        FragmentNavigationEntry fragmentNavigationEntryK = ((d) this).navigator.v(AddGuestFragment.Companion.newInstance(new ArrayList())).m().k();
        c cVar = ((d) this).navigator;
        AddGuestActivity.Companion companion = AddGuestActivity.Companion;
        Intrinsics.checkNotNull(fragmentNavigationEntryK);
        cVar.w(companion.createIntent(this, fragmentNavigationEntryK)).r(fragment).v(SelectAllAdapter.VIEW_TYPE).withAnimations(new com.disney.wdpro.support.anim.f()).navigate();
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.l.c
    public void O(@NotNull e guest, @NotNull List<? extends Friend> matchedFriends) {
        Intrinsics.checkNotNullParameter(guest, "guest");
        Intrinsics.checkNotNullParameter(matchedFriends, "matchedFriends");
        ((d) this).analyticsHelper.e("SelectGuest", new Map.Entry[]{t1.m("Link.category", "ResortClaim")});
        this.guestToMatch = guest;
        i iVar = this.resortReservationDetails;
        if (iVar != null) {
            ((d) this).navigator.v(f.INSTANCE.a(guest, matchedFriends, iVar.l().size())).withAnimations(new g()).navigate();
        }
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.l.c
    @Nullable
    /* JADX INFO: renamed from: R, reason: from getter */
    public Friend getFriendToBeMatched() {
        return this.friendToBeMatched;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.f.b
    public void i(@Nullable Friend friend) {
        this.friendToBeMatched = friend;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.reservations_linking_ui.fragment.m.a
    public void j0(@NotNull String reservationNumber) {
        Intrinsics.checkNotNullParameter(reservationNumber, "reservationNumber");
        setResult(2);
        onDismiss();
        p<IntentNavigationEntry> pVar = this.successNavigationEntry;
        if (pVar == null) {
            IntentNavigationEntry intentNavigationEntryA = l1().a(reservationNumber);
            if (intentNavigationEntryA != null) {
                ((d) this).navigator.o(intentNavigationEntryA);
                return;
            }
            return;
        }
        if (pVar == null || !pVar.d()) {
            return;
        }
        c cVar = ((d) this).navigator;
        p<IntentNavigationEntry> pVar2 = this.successNavigationEntry;
        cVar.o(pVar2 != null ? (IntentNavigationEntry) pVar2.c() : null);
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.l.c
    /* JADX INFO: renamed from: l0, reason: from getter */
    public boolean getPendingUpdate() {
        return this.pendingUpdate;
    }

    @NotNull
    public final s60.k l1() {
        s60.k kVar = this.reservationsLinkingConfiguration;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("reservationsLinkingConfiguration");
        return null;
    }

    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        this.pendingUpdate = resultCode == -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.reservations_linking_ui.di.ReservationsLinkingComponentProvider");
        ((u60.p) application).f().b(this);
        if (getIntent().hasExtra(SUCCESS_NAVIGATION_ENTRY_EXTRA)) {
            this.successNavigationEntry = p.b(getIntent().getParcelableExtra(SUCCESS_NAVIGATION_ENTRY_EXTRA));
        }
        if (!getIntent().hasExtra(RESORT_RESERVATION_CHECK_EXTRA)) {
            ((d) this).navigator.v(k.m0()).m().navigate();
            return;
        }
        com.disney.wdpro.reservations_linking_ui.model.m mVar = (com.disney.wdpro.reservations_linking_ui.model.m) getIntent().getSerializableExtra(RESORT_RESERVATION_CHECK_EXTRA);
        if (mVar != null) {
            m1(mVar);
        }
        c cVar = ((d) this).navigator;
        i iVar = this.resortReservationDetails;
        cVar.v(l.m0(iVar != null ? iVar.l() : null, this.profile)).m().withAnimations(new g()).navigate();
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.f.b
    public void x() {
        ((d) this).navigator.j();
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.l.c
    public void y0(@NotNull Map<e, ? extends Friend> matchedResults) {
        Intrinsics.checkNotNullParameter(matchedResults, "matchedResults");
        ((d) this).navigator.v(n.t0(this.resortReservationDetails, this.lastName, this.profile, matchedResults)).withAnimations(new g()).navigate();
    }
}
