package com.disney.id.android.core.guest;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.logging.LogCategory;
import com.disney.id.android.core.logging.Stumper;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;

/* JADX INFO: compiled from: GuestHolder.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0016R\"\u0010\u0004\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0006`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/id/android/core/guest/IdentityGuestHolder;", "Lcom/disney/id/android/core/guest/GuestHolder;", "<init>", "()V", "guest", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/disney/id/android/core/guest/Guest;", "Landroidx/lifecycle/AtomicReference;", "get", "set", "", "guestObject", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class IdentityGuestHolder implements GuestHolder {
    private static final String TAG = "IdentityGuestHolder";
    private final AtomicReference<Guest> guest = new AtomicReference<>(null);
    public static final int $stable = 8;

    @Override // com.disney.id.android.core.guest.GuestHolder
    public Guest get() {
        Guest guest = this.guest.get();
        if (guest != null) {
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Returning Guest from Memory", LogCategory.GUEST, null, 8, null);
            return guest;
        }
        Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "No Guest Found", LogCategory.GUEST, null, 8, null);
        return guest;
    }

    @Override // com.disney.id.android.core.guest.GuestHolder
    public void set(Guest guestObject) {
        if (guestObject != null) {
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Storing Guest in Memory", LogCategory.GUEST, null, 8, null);
        } else {
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Removing Guest from Memory", LogCategory.GUEST, null, 8, null);
        }
        this.guest.set(guestObject);
    }
}
