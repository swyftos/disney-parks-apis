package com.go.disney.disneycruise.athome.adapter.delegate;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.model.reservation.Balance;
import com.go.disney.disneycruise.athome.model.reservation.Invoice;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.ItemStateroom;
import com.go.disney.disneycruise.athome.model.reservation.Media;
import com.go.disney.disneycruise.athome.model.reservation.Medias;
import com.go.disney.disneycruise.athome.model.reservation.ResProfile;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.MediaUtils;
import com.go.disney.disneycruise.athome.utils.ReservationUtils;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UpcomingVoyageStateRoomDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0014\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u000e\u001a\u00020\u000f2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J \u0010\u0014\u001a\u00020\u000f2\f\u0010\u0015\u001a\b\u0018\u00010\u0002R\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u0016R\u0018\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/UpcomingVoyageStateRoomDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/athome/adapter/delegate/UpcomingVoyageStateRoomDelegate$ViewHolder;", "Lcom/go/disney/disneycruise/athome/model/reservation/Item;", "<init>", "()V", "profiles", "", "Lcom/go/disney/disneycruise/athome/model/reservation/ResProfile;", "[Lcom/go/disney/disneycruise/athome/model/reservation/ResProfile;", "context", "Landroid/content/Context;", "stateRoomClickListener", "Lcom/go/disney/disneycruise/athome/adapter/delegate/ReservationStateRoomDelegate$StateRoomClickListener;", "setProfiles", "", "([Lcom/go/disney/disneycruise/athome/model/reservation/ResProfile;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "holder", "item", "ViewHolder", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class UpcomingVoyageStateRoomDelegate implements Delegate<ViewHolder, Item> {
    public static final int $stable = 8;
    private Context context;
    private ResProfile[] profiles;
    private ReservationStateRoomDelegate.StateRoomClickListener stateRoomClickListener;

    public final void setProfiles(ResProfile[] profiles) {
        this.profiles = profiles;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.voyage_stateroom_detail_layout, parent, false);
        Context context = viewInflate.getContext();
        this.context = context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.adapter.delegate.ReservationStateRoomDelegate.StateRoomClickListener");
        this.stateRoomClickListener = (ReservationStateRoomDelegate.StateRoomClickListener) context;
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, Item item) {
        if (holder != null) {
            holder.bind(item);
        }
    }

    /* JADX INFO: compiled from: UpcomingVoyageStateRoomDelegate.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\b\u0010\u0018\u001a\u00020\u0015H\u0002R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0012R\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/UpcomingVoyageStateRoomDelegate$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/athome/adapter/delegate/UpcomingVoyageStateRoomDelegate;Landroid/view/View;)V", "stateroomCard", "stateroomImage", "Landroid/widget/ImageView;", "stateroomNumber", "Landroid/widget/TextView;", "guestFirstNames", "confirmationNumber", "balanceParent", "Landroid/widget/LinearLayout;", "balanceDue", "stateRoomItems", "", "Ljava/lang/Integer;", "stateRoomPosition", "bind", "", "item", "Lcom/go/disney/disneycruise/athome/model/reservation/Item;", "setContentDescription", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private TextView balanceDue;
        private LinearLayout balanceParent;
        private TextView confirmationNumber;
        private TextView guestFirstNames;
        private Integer stateRoomItems;
        private Integer stateRoomPosition;
        private View stateroomCard;
        private ImageView stateroomImage;
        private TextView stateroomNumber;
        final /* synthetic */ UpcomingVoyageStateRoomDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(UpcomingVoyageStateRoomDelegate upcomingVoyageStateRoomDelegate, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = upcomingVoyageStateRoomDelegate;
            this.stateRoomItems = 0;
            this.stateRoomPosition = 0;
            this.stateroomCard = view.findViewById(R.id.stateroom_parent);
            this.stateroomImage = (ImageView) view.findViewById(R.id.stateroom_image);
            this.stateroomNumber = (TextView) view.findViewById(R.id.stateroom_number);
            this.guestFirstNames = (TextView) view.findViewById(R.id.stateroom_guest_first_names);
            this.confirmationNumber = (TextView) view.findViewById(R.id.stateroom_confirmation_number);
            this.balanceParent = (LinearLayout) view.findViewById(R.id.stateroom_balance_parent);
            this.balanceDue = (TextView) view.findViewById(R.id.stateroom_balance_due);
        }

        public final void bind(final Item item) {
            String url;
            RequestCreator requestCreatorLoad;
            Object objValueOf;
            Object objValueOf2;
            Invoice invoice;
            ItemStateroom itemStateroom;
            ItemStateroom itemStateroom2;
            ItemStateroom itemStateroom3;
            Medias medias;
            Media standardFinderThumb;
            Balance balance = null;
            this.stateRoomItems = item != null ? Integer.valueOf(item.getStateRoomItems()) : null;
            this.stateRoomPosition = item != null ? Integer.valueOf(item.getStateRoomPosition()) : null;
            if (item == null || (itemStateroom3 = item.getItemStateroom()) == null || (medias = itemStateroom3.getMedias()) == null || (standardFinderThumb = medias.getStandardFinderThumb()) == null || (url = standardFinderThumb.getUrl()) == null) {
                url = "";
            }
            String resizedImageUrl = MediaUtils.INSTANCE.getResizedImageUrl(url, (item == null || (itemStateroom2 = item.getItemStateroom()) == null) ? null : itemStateroom2.getMedia());
            Picasso picasso = Picasso.get();
            if (!TextUtils.isEmpty(resizedImageUrl)) {
                requestCreatorLoad = picasso.load(resizedImageUrl);
            } else {
                requestCreatorLoad = picasso.load(R.drawable.stateroom_placeholder);
            }
            requestCreatorLoad.placeholder(R.drawable.stateroom_placeholder).error(R.drawable.stateroom_placeholder).fit().centerCrop().into(this.stateroomImage);
            TextView textView = this.stateroomNumber;
            Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            int i = R.string.stateroom_text;
            if (item == null || (itemStateroom = item.getItemStateroom()) == null || (objValueOf = itemStateroom.getNumber()) == null) {
                objValueOf = Integer.valueOf(R.string.empty_string);
            }
            textView.setText(context.getString(i, objValueOf));
            this.guestFirstNames.setText(ReservationUtils.getGJEGuestName(this.this$0.profiles, item != null ? item.getGuests() : null));
            TextView textView2 = this.confirmationNumber;
            Context context2 = ((RecyclerView.ViewHolder) this).itemView.getContext();
            int i2 = R.string.stateroom_confirmation_no;
            if (item == null || (objValueOf2 = item.getConfirmationNumber()) == null) {
                objValueOf2 = Integer.valueOf(R.string.empty_string);
            }
            textView2.setText(context2.getString(i2, objValueOf2));
            if (ReservationUtils.isShowBalance(item).booleanValue()) {
                this.balanceParent.setVisibility(0);
                TextView textView3 = this.balanceDue;
                if (item != null && (invoice = item.getInvoice()) != null) {
                    balance = invoice.getBalance();
                }
                textView3.setText(ReservationUtils.getBalanceDue(balance));
            } else {
                this.balanceParent.setVisibility(8);
            }
            View view = this.stateroomCard;
            final UpcomingVoyageStateRoomDelegate upcomingVoyageStateRoomDelegate = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.UpcomingVoyageStateRoomDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UpcomingVoyageStateRoomDelegate.ViewHolder.bind$lambda$0(upcomingVoyageStateRoomDelegate, item, view2);
                }
            });
            setContentDescription();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(UpcomingVoyageStateRoomDelegate upcomingVoyageStateRoomDelegate, Item item, View view) {
            ReservationStateRoomDelegate.StateRoomClickListener stateRoomClickListener;
            if (upcomingVoyageStateRoomDelegate.stateRoomClickListener == null || (stateRoomClickListener = upcomingVoyageStateRoomDelegate.stateRoomClickListener) == null) {
                return;
            }
            stateRoomClickListener.onStateRoomClicked(upcomingVoyageStateRoomDelegate.profiles, item);
        }

        private final void setContentDescription() {
            Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            List listSplit = new Regex(Constants.NUMERAL).split(this.confirmationNumber.getText().toString(), 2);
            if (this.balanceDue.getText().toString().length() == 0) {
                this.stateroomCard.setContentDescription(context.getString(R.string.accessibility_state_room_no_balance, this.stateroomNumber.getText(), this.guestFirstNames.getText(), CollectionsKt.first(listSplit), StringsKt.replace$default((String) listSplit.get(1), "", " ", false, 4, (Object) null), this.stateRoomPosition, this.stateRoomItems));
            } else {
                this.stateroomCard.setContentDescription(context.getString(R.string.accessibility_state_room_with_balance, this.stateroomNumber.getText(), this.guestFirstNames.getText(), CollectionsKt.first(listSplit), StringsKt.replace$default((String) listSplit.get(1), "", " ", false, 4, (Object) null), this.balanceDue.getText(), this.stateRoomPosition, this.stateRoomItems));
            }
        }
    }
}
