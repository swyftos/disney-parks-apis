package com.disney.wdpro.eservices_ui.olci.base;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.r;
import com.disney.wdpro.commons.viewmodels.b;
import com.disney.wdpro.eservices_ui.olci.base.OlciViewModelBase;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.interfaces.ToolbarHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\u0012\u0010\u0005J\u0015\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010!\u001a\u0004\u0018\u00010 8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/base/OlciVMBaseFragment;", "Lcom/disney/wdpro/eservices_ui/olci/base/OlciViewModelBase;", "T", "Lcom/disney/wdpro/commons/viewmodels/b;", "<init>", "()V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "title", "contentDescription", "setTitleAndContentDescription", "(Ljava/lang/String;Ljava/lang/String;)V", "saveRoomCheckInDetails", "terms", "navigateToTermsAndConditionsFragment", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/interfaces/ToolbarHandler;", "toolbarHandler", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/interfaces/ToolbarHandler;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticContent;", "olciStaticContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticContent;", "getOlciStaticContent", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticContent;", "setOlciStaticContent", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticContent;)V", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;", "roomCheckInDetails", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;", "getRoomCheckInDetails", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;", "setRoomCheckInDetails", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;)V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OlciVMBaseFragment<T extends OlciViewModelBase> extends b<T> {
    public static final int $stable = 8;

    @Nullable
    private CheckInStaticContent olciStaticContent;

    @Nullable
    private RoomCheckInDetails roomCheckInDetails;

    @Nullable
    private ToolbarHandler toolbarHandler;

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Nullable
    protected final CheckInStaticContent getOlciStaticContent() {
        return this.olciStaticContent;
    }

    @Nullable
    protected final RoomCheckInDetails getRoomCheckInDetails() {
        return this.roomCheckInDetails;
    }

    public final void navigateToTermsAndConditionsFragment(@NotNull String terms) {
        Intrinsics.checkNotNullParameter(terms, "terms");
    }

    public void onAttach(@NotNull Context context) {
        Intent intent;
        Intent intent2;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        try {
            ToolbarHandler activity = getActivity();
            Object parcelableExtra = null;
            this.toolbarHandler = activity instanceof ToolbarHandler ? activity : null;
            r activity2 = getActivity();
            this.olciStaticContent = (CheckInStaticContent) ((activity2 == null || (intent2 = activity2.getIntent()) == null) ? null : intent2.getParcelableExtra(ResortCheckInActivity.EXTRA_OLCI_STATIC_CONTENT));
            r activity3 = getActivity();
            if (activity3 != null && (intent = activity3.getIntent()) != null) {
                parcelableExtra = intent.getParcelableExtra(ResortCheckInActivity.EXTRA_ROOM_CHECK_IN_DETAILS);
            }
            this.roomCheckInDetails = (RoomCheckInDetails) parcelableExtra;
        } catch (ClassCastException unused) {
            throw new ClassCastException("Activity must implement DismissIconHandler interface");
        }
    }

    protected final void saveRoomCheckInDetails() {
    }

    protected final void setOlciStaticContent(@Nullable CheckInStaticContent checkInStaticContent) {
        this.olciStaticContent = checkInStaticContent;
    }

    protected final void setRoomCheckInDetails(@Nullable RoomCheckInDetails roomCheckInDetails) {
        this.roomCheckInDetails = roomCheckInDetails;
    }

    public final void setTitleAndContentDescription(@Nullable String title, @Nullable String contentDescription) {
        ToolbarHandler toolbarHandler = this.toolbarHandler;
        if (toolbarHandler != null) {
            toolbarHandler.setToolbarTitleAndContentDescription(title, contentDescription);
        }
    }
}
