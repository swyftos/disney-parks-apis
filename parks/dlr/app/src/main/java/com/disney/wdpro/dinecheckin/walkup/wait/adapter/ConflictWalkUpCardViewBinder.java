package com.disney.wdpro.dinecheckin.walkup.wait.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.monitor.ImageViewExtKt;
import com.disney.wdpro.commons.monitor.StringExtKt;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.dine.adapter.da.CacheViewHolder;
import com.disney.wdpro.dinecheckin.dine.adapter.da.WiredViewBinder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0019\u001a\u001bB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016J\u0018\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0002J\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0002J\u0018\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0002J\u0018\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0002J\u0018\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0002J\u0018\u0010\u0015\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0002J\u001a\u0010\u0016\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/ConflictWalkUpCardViewBinder;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/WiredViewBinder;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/ConflictWalkUpCardViewBinder$Model;", "copyProvider", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "actions", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/ConflictWalkUpCardViewBinder$Actions;", "<init>", "(Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/ConflictWalkUpCardViewBinder$Actions;)V", "getCopyProvider", "()Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "bind", "", "viewHolder", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/CacheViewHolder;", "recyclerModel", "displayLocationName", "setConflictingReservationCard", "setNewReservationCard", "displayWaitTime", "displayPartySize", "displayWaitTimeDisclaimer", "setLocationImage", "imageURL", "", "Model", "Actions", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConflictWalkUpCardViewBinder extends WiredViewBinder<Model> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 1505;

    @NotNull
    private final Actions actions;

    @NotNull
    private final DineCheckInCopyProvider copyProvider;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/ConflictWalkUpCardViewBinder$Actions;", "", "onConflictReservationCardSelected", "", "item", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/ConflictWalkUpCardViewBinder$Model;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Actions {
        void onConflictReservationCardSelected(@NotNull Model item);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public ConflictWalkUpCardViewBinder(@NotNull DineCheckInCopyProvider dineCheckInCopyProvider, @NotNull Actions actions) {
        super(R.layout.dine_check_in_walk_up_conflict_card_layout);
        Intrinsics.checkNotNullParameter(dineCheckInCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.copyProvider = dineCheckInCopyProvider;
        this.actions = actions;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0(ConflictWalkUpCardViewBinder conflictWalkUpCardViewBinder, Model model, View view) {
        conflictWalkUpCardViewBinder.actions.onConflictReservationCardSelected(model);
    }

    private final void displayLocationName(CacheViewHolder viewHolder, Model recyclerModel) {
        TextView textView = (TextView) viewHolder.findCachedViewById(R.id.locationNameTextView);
        if (textView != null) {
            textView.setText(recyclerModel.getLocationName());
        }
    }

    private final void displayPartySize(CacheViewHolder viewHolder, Model recyclerModel) {
        TextView textView = (TextView) viewHolder.findCachedViewById(R.id.partySizeTextView);
        if (textView != null) {
            Integer partySize = recyclerModel.getPartySize();
            textView.setText(partySize != null ? String.valueOf(partySize.intValue()) : null);
        }
        Group groupFindCachedViewById = viewHolder.findCachedViewById(R.id.partySizeGroup);
        if (groupFindCachedViewById != null) {
            ViewExtKt.setAsVisible(groupFindCachedViewById);
        }
    }

    private final void displayWaitTime(CacheViewHolder viewHolder, Model recyclerModel) {
        TextView textView = (TextView) viewHolder.findCachedViewById(R.id.waitTimeTextView);
        if (textView != null) {
            textView.setText(recyclerModel.getWaitTime());
        }
        Group groupFindCachedViewById = viewHolder.findCachedViewById(R.id.waitTimeGroup);
        if (groupFindCachedViewById != null) {
            ViewExtKt.setAsVisible(groupFindCachedViewById);
        }
    }

    private final void displayWaitTimeDisclaimer(CacheViewHolder viewHolder, Model recyclerModel) {
        TextView textView = (TextView) viewHolder.findCachedViewById(R.id.waitTimeDisclaimerTextView);
        if (textView != null) {
            textView.setText(StringExtKt.ifNullOrEmptyUse(recyclerModel.getDetailBaseParty(), this.copyProvider.getDetailBaseParty()));
        }
    }

    private final void setConflictingReservationCard(CacheViewHolder viewHolder, Model recyclerModel) {
        displayPartySize(viewHolder, recyclerModel);
        displayWaitTime(viewHolder, recyclerModel);
        TextView textView = (TextView) viewHolder.findCachedViewById(R.id.waitTimeDisclaimerTextView);
        if (textView != null) {
            ViewExtKt.setAsGone(textView);
        }
    }

    private final void setLocationImage(String imageURL, CacheViewHolder viewHolder) {
        if (imageURL == null || imageURL.length() <= 0) {
            ImageView imageView = (ImageView) viewHolder.findCachedViewById(R.id.conflictImageView);
            if (imageView != null) {
                ImageViewExtKt.loadRoundedImageFromDrawable(imageView, R.drawable.default_avatar);
                return;
            }
            return;
        }
        ImageView imageView2 = (ImageView) viewHolder.findCachedViewById(R.id.conflictImageView);
        if (imageView2 != null) {
            ImageViewExtKt.loadRoundedImageFromUrl(imageView2, imageURL);
        }
    }

    private final void setNewReservationCard(CacheViewHolder viewHolder, Model recyclerModel) {
        Group groupFindCachedViewById = viewHolder.findCachedViewById(R.id.partySizeGroup);
        if (groupFindCachedViewById != null) {
            ViewExtKt.setAsGone(groupFindCachedViewById);
        }
        displayWaitTime(viewHolder, recyclerModel);
        TextView textView = (TextView) viewHolder.findCachedViewById(R.id.waitTimeDisclaimerTextView);
        if (textView != null) {
            ViewExtKt.setAsVisible(textView);
        }
        displayWaitTimeDisclaimer(viewHolder, recyclerModel);
    }

    @NotNull
    public final DineCheckInCopyProvider getCopyProvider() {
        return this.copyProvider;
    }

    @Override // com.disney.wdpro.dinecheckin.dine.adapter.da.WiredViewBinder
    public void bind(@NotNull CacheViewHolder viewHolder, @NotNull final Model recyclerModel) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        super.bind(viewHolder, recyclerModel);
        setLocationImage(recyclerModel.getLocationImageUrl(), viewHolder);
        displayLocationName(viewHolder, recyclerModel);
        if (recyclerModel.isConflictingReservation()) {
            setConflictingReservationCard(viewHolder, recyclerModel);
        } else {
            setNewReservationCard(viewHolder, recyclerModel);
        }
        ((RecyclerView.g0) viewHolder).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.walkup.wait.adapter.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConflictWalkUpCardViewBinder.bind$lambda$0(this.a, recyclerModel, view);
            }
        });
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0011J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0011J\u0010\u0010\u0018\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\\\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0011J\u0010\u0010\u001d\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000fJ\u001a\u0010 \u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b%\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b(\u0010\u0011R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b)\u0010\u0011R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b\u000b\u0010\u0019¨\u0006+"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/ConflictWalkUpCardViewBinder$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "locationName", "locationImageUrl", "", "partySize", "detailBaseParty", "waitTime", "", "isConflictingReservation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Z)V", "getViewType", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/lang/Integer;", "component5", "component6", "component7", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Z)Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/ConflictWalkUpCardViewBinder$Model;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFacilityId", "getLocationName", "getLocationImageUrl", "Ljava/lang/Integer;", "getPartySize", "getDetailBaseParty", "getWaitTime", "Z", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements g {
        public static final int $stable = 0;

        @Nullable
        private final String detailBaseParty;

        @NotNull
        private final String facilityId;
        private final boolean isConflictingReservation;

        @Nullable
        private final String locationImageUrl;

        @NotNull
        private final String locationName;

        @Nullable
        private final Integer partySize;

        @NotNull
        private final String waitTime;

        public Model(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable Integer num, @Nullable String str4, @NotNull String str5, boolean z) {
            Intrinsics.checkNotNullParameter(str, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
            Intrinsics.checkNotNullParameter(str2, "locationName");
            Intrinsics.checkNotNullParameter(str5, "waitTime");
            this.facilityId = str;
            this.locationName = str2;
            this.locationImageUrl = str3;
            this.partySize = num;
            this.detailBaseParty = str4;
            this.waitTime = str5;
            this.isConflictingReservation = z;
        }

        public static /* synthetic */ Model copy$default(Model model, String str, String str2, String str3, Integer num, String str4, String str5, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = model.facilityId;
            }
            if ((i & 2) != 0) {
                str2 = model.locationName;
            }
            if ((i & 4) != 0) {
                str3 = model.locationImageUrl;
            }
            if ((i & 8) != 0) {
                num = model.partySize;
            }
            if ((i & 16) != 0) {
                str4 = model.detailBaseParty;
            }
            if ((i & 32) != 0) {
                str5 = model.waitTime;
            }
            if ((i & 64) != 0) {
                z = model.isConflictingReservation;
            }
            String str6 = str5;
            boolean z2 = z;
            String str7 = str4;
            String str8 = str3;
            return model.copy(str, str2, str8, num, str7, str6, z2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFacilityId() {
            return this.facilityId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLocationName() {
            return this.locationName;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLocationImageUrl() {
            return this.locationImageUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getPartySize() {
            return this.partySize;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDetailBaseParty() {
            return this.detailBaseParty;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getWaitTime() {
            return this.waitTime;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getIsConflictingReservation() {
            return this.isConflictingReservation;
        }

        @NotNull
        public final Model copy(@NotNull String facilityId, @NotNull String locationName, @Nullable String locationImageUrl, @Nullable Integer partySize, @Nullable String detailBaseParty, @NotNull String waitTime, boolean isConflictingReservation) {
            Intrinsics.checkNotNullParameter(facilityId, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
            Intrinsics.checkNotNullParameter(locationName, "locationName");
            Intrinsics.checkNotNullParameter(waitTime, "waitTime");
            return new Model(facilityId, locationName, locationImageUrl, partySize, detailBaseParty, waitTime, isConflictingReservation);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.facilityId, model.facilityId) && Intrinsics.areEqual(this.locationName, model.locationName) && Intrinsics.areEqual(this.locationImageUrl, model.locationImageUrl) && Intrinsics.areEqual(this.partySize, model.partySize) && Intrinsics.areEqual(this.detailBaseParty, model.detailBaseParty) && Intrinsics.areEqual(this.waitTime, model.waitTime) && this.isConflictingReservation == model.isConflictingReservation;
        }

        @Nullable
        public final String getDetailBaseParty() {
            return this.detailBaseParty;
        }

        @NotNull
        public final String getFacilityId() {
            return this.facilityId;
        }

        @Nullable
        public final String getLocationImageUrl() {
            return this.locationImageUrl;
        }

        @NotNull
        public final String getLocationName() {
            return this.locationName;
        }

        @Nullable
        public final Integer getPartySize() {
            return this.partySize;
        }

        public int getViewType() {
            return 1505;
        }

        @NotNull
        public final String getWaitTime() {
            return this.waitTime;
        }

        public int hashCode() {
            int iHashCode = ((this.facilityId.hashCode() * 31) + this.locationName.hashCode()) * 31;
            String str = this.locationImageUrl;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.partySize;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            String str2 = this.detailBaseParty;
            return ((((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.waitTime.hashCode()) * 31) + Boolean.hashCode(this.isConflictingReservation);
        }

        public final boolean isConflictingReservation() {
            return this.isConflictingReservation;
        }

        @NotNull
        public String toString() {
            return "Model(facilityId=" + this.facilityId + ", locationName=" + this.locationName + ", locationImageUrl=" + this.locationImageUrl + ", partySize=" + this.partySize + ", detailBaseParty=" + this.detailBaseParty + ", waitTime=" + this.waitTime + ", isConflictingReservation=" + this.isConflictingReservation + ")";
        }

        public /* synthetic */ Model(String str, String str2, String str3, Integer num, String str4, String str5, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : str4, str5, z);
        }
    }
}
