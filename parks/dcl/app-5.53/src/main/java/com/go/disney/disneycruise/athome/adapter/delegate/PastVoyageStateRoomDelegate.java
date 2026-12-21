package com.go.disney.disneycruise.athome.adapter.delegate;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.model.reservation.PastVoyageItem;
import com.go.disney.disneycruise.athome.model.reservation.ResShip;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.common.model.MediaModel;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.squareup.picasso.Picasso;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PastVoyageStateRoomDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0011\u0012B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001e\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/PastVoyageStateRoomDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/athome/adapter/delegate/PastVoyageStateRoomDelegate$ViewHolder;", "Lcom/go/disney/disneycruise/athome/model/reservation/PastVoyageItem;", "<init>", "()V", "context", "Landroid/content/Context;", "stateRoomClickListener", "Lcom/go/disney/disneycruise/athome/adapter/delegate/PastVoyageStateRoomDelegate$PastVoyageStateRoomClickListener;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "PastVoyageStateRoomClickListener", "ViewHolder", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class PastVoyageStateRoomDelegate implements Delegate<ViewHolder, PastVoyageItem> {
    public static final int $stable = 8;
    private Context context;
    private PastVoyageStateRoomClickListener stateRoomClickListener;

    /* JADX INFO: compiled from: PastVoyageStateRoomDelegate.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/PastVoyageStateRoomDelegate$PastVoyageStateRoomClickListener;", "", "onStateRoomClicked", "", "item", "Lcom/go/disney/disneycruise/athome/model/reservation/PastVoyageItem;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface PastVoyageStateRoomClickListener {
        void onStateRoomClicked(PastVoyageItem item);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.voyage_stateroom_detail_layout, parent, false);
        Context context = viewInflate.getContext();
        this.context = context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.adapter.delegate.PastVoyageStateRoomDelegate.PastVoyageStateRoomClickListener");
        this.stateRoomClickListener = (PastVoyageStateRoomClickListener) context;
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, PastVoyageItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(item);
    }

    /* JADX INFO: compiled from: PastVoyageStateRoomDelegate.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\b\u0010\u0017\u001a\u00020\u0014H\u0002R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/PastVoyageStateRoomDelegate$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/athome/adapter/delegate/PastVoyageStateRoomDelegate;Landroid/view/View;)V", "pastCruisesCard", "pastCruisesImage", "Landroid/widget/ImageView;", "stateroomNumber", "Landroid/widget/TextView;", "confirmationNumber", "guestFirstNames", "balanceParent", "Landroid/widget/LinearLayout;", "stateRoomItems", "", "Ljava/lang/Integer;", "stateRoomPosition", "bind", "", "item", "Lcom/go/disney/disneycruise/athome/model/reservation/PastVoyageItem;", "setContentDescription", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private LinearLayout balanceParent;
        private TextView confirmationNumber;
        private TextView guestFirstNames;
        private View pastCruisesCard;
        private ImageView pastCruisesImage;
        private Integer stateRoomItems;
        private Integer stateRoomPosition;
        private TextView stateroomNumber;
        final /* synthetic */ PastVoyageStateRoomDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(PastVoyageStateRoomDelegate pastVoyageStateRoomDelegate, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = pastVoyageStateRoomDelegate;
            this.stateRoomItems = 0;
            this.stateRoomPosition = 0;
            this.pastCruisesCard = view.findViewById(R.id.stateroom_parent);
            this.pastCruisesImage = (ImageView) view.findViewById(R.id.stateroom_image);
            this.stateroomNumber = (TextView) view.findViewById(R.id.stateroom_number);
            this.confirmationNumber = (TextView) view.findViewById(R.id.stateroom_confirmation_number);
            this.balanceParent = (LinearLayout) view.findViewById(R.id.stateroom_balance_parent);
            this.guestFirstNames = (TextView) view.findViewById(R.id.stateroom_guest_first_names);
        }

        public final void bind(final PastVoyageItem item) {
            Object objValueOf;
            Object objValueOf2;
            ResShip ship;
            MediaModel media;
            String url = null;
            this.stateRoomItems = item != null ? Integer.valueOf(item.getStateRoomItems()) : null;
            this.stateRoomPosition = item != null ? Integer.valueOf(item.getStateRoomPosition()) : null;
            this.balanceParent.setVisibility(8);
            this.guestFirstNames.setVisibility(8);
            Picasso picasso = Picasso.get();
            if (item != null && (ship = item.getShip()) != null && (media = ship.getMedia()) != null) {
                url = media.getUrl();
            }
            picasso.load(url).placeholder(R.drawable.stateroom_placeholder).error(R.drawable.stateroom_placeholder).fit().centerCrop().into(this.pastCruisesImage);
            TextView textView = this.stateroomNumber;
            Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            int i = R.string.stateroom_text;
            if (item == null || (objValueOf = item.getStateroom()) == null) {
                objValueOf = Integer.valueOf(R.string.empty_string);
            }
            textView.setText(context.getString(i, objValueOf));
            TextView textView2 = this.confirmationNumber;
            Context context2 = ((RecyclerView.ViewHolder) this).itemView.getContext();
            int i2 = R.string.stateroom_confirmation_no;
            if (item == null || (objValueOf2 = item.getConfirmationNumber()) == null) {
                objValueOf2 = Integer.valueOf(R.string.empty_string);
            }
            textView2.setText(context2.getString(i2, objValueOf2));
            View view = this.pastCruisesCard;
            final PastVoyageStateRoomDelegate pastVoyageStateRoomDelegate = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.PastVoyageStateRoomDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    PastVoyageStateRoomDelegate.ViewHolder.bind$lambda$0(pastVoyageStateRoomDelegate, item, view2);
                }
            });
            setContentDescription();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(PastVoyageStateRoomDelegate pastVoyageStateRoomDelegate, PastVoyageItem pastVoyageItem, View view) {
            PastVoyageStateRoomClickListener pastVoyageStateRoomClickListener;
            if (pastVoyageStateRoomDelegate.stateRoomClickListener == null || (pastVoyageStateRoomClickListener = pastVoyageStateRoomDelegate.stateRoomClickListener) == null) {
                return;
            }
            pastVoyageStateRoomClickListener.onStateRoomClicked(pastVoyageItem);
        }

        private final void setContentDescription() {
            Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            List listSplit = new Regex(Constants.NUMERAL).split(this.confirmationNumber.getText().toString(), 2);
            this.pastCruisesCard.setContentDescription(context.getString(R.string.accessibility_past_voyage_state_room, this.stateroomNumber.getText(), CollectionsKt.first(listSplit), StringsKt.replace$default((String) listSplit.get(1), "", " ", false, 4, (Object) null), this.stateRoomPosition, this.stateRoomItems));
        }
    }
}
