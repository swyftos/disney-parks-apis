package com.go.disney.disneycruise.athome.adapter.delegate;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.AtHomeDateUtils;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class VoyageHeaderDelegate implements Delegate<ViewHolder, Item> {
    private AtHomeAnalytics atHomeAnalytics;

    public VoyageHeaderDelegate(AtHomeAnalytics atHomeAnalytics) {
        this.atHomeAnalytics = atHomeAnalytics;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.voyage_header_layout, parent, false));
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, Item item) {
        holder.voyageHeaderItems = item.getVoyageHeaderItems();
        holder.voyageHeaderPosition = item.getVoyageHeaderPosition();
        holder.stateRoomItems = item.getStateRoomItems();
        holder.mVoyageName.setText(item.getSailingAsset().getProduct().getName());
        holder.mShipName.setText(item.getSailingAsset().getResShip().getName().toUpperCase());
        try {
            holder.mStartDate.setText(AtHomeDateUtils.getVoyageDisplayDate(item.getStartDate()));
            holder.mEndDate.setText(AtHomeDateUtils.getVoyageDisplayDate(item.getEndDate()));
        } catch (ParseException e) {
            this.atHomeAnalytics.recordHandledException(e);
        }
        setHeaderContentDescription(holder);
    }

    private void setHeaderContentDescription(ViewHolder holder) {
        Context context = ((RecyclerView.ViewHolder) holder).itemView.getContext();
        String[] strArr = new String[2];
        strArr[0] = holder.mStartDate.getText().toString();
        strArr[1] = holder.mEndDate.getText().toString();
        String[] strArr2 = {holder.mStartDate.getText().toString(), holder.mEndDate.getText().toString()};
        for (int i = 0; i < 2; i++) {
            try {
                new Date();
                Locale locale = Locale.US;
                strArr[i] = new SimpleDateFormat("MMMM dd yyyy", locale).format(new SimpleDateFormat("MMM.dd,yyyy", locale).parse(strArr2[i]));
            } catch (ParseException e) {
                this.atHomeAnalytics.recordHandledException(e);
                e.printStackTrace();
            }
        }
        if (holder.stateRoomItems == 1) {
            holder.voyageHeader.setContentDescription(context.getString(R.string.accessibility_voyage_header_one_stateroom, Integer.valueOf(holder.voyageHeaderPosition), Integer.valueOf(holder.voyageHeaderItems), Integer.valueOf(holder.stateRoomItems), holder.mShipName.getText().toString(), holder.mVoyageName.getText().toString(), strArr[0], strArr[1]));
        } else {
            holder.voyageHeader.setContentDescription(context.getString(R.string.accessibility_voyage_header, Integer.valueOf(holder.voyageHeaderPosition), Integer.valueOf(holder.voyageHeaderItems), Integer.valueOf(holder.stateRoomItems), holder.mShipName.getText().toString(), holder.mVoyageName.getText().toString(), strArr[0], strArr[1]));
        }
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private TextView mEndDate;
        private TextView mShipName;
        private TextView mStartDate;
        private TextView mVoyageName;
        private int stateRoomItems;
        private LinearLayout voyageHeader;
        private int voyageHeaderItems;
        private int voyageHeaderPosition;

        public ViewHolder(View itemView) {
            super(itemView);
            this.mShipName = (TextView) itemView.findViewById(R.id.ship_name);
            this.mVoyageName = (TextView) itemView.findViewById(R.id.voyage_name);
            this.mStartDate = (TextView) itemView.findViewById(R.id.start_date);
            this.mEndDate = (TextView) itemView.findViewById(R.id.end_date);
            this.voyageHeader = (LinearLayout) itemView.findViewById(R.id.voyage_header);
        }
    }
}
