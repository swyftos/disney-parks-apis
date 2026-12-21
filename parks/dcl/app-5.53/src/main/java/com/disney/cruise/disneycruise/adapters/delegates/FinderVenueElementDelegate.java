package com.disney.cruise.disneycruise.adapters.delegates;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$drawable;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$integer;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.model.FinderVenueInfo;
import com.disney.cruise.disneycruise.model.ScheduleTime;
import com.disney.cruise.disneycruise.utils.Utils;
import com.disney.wdpro.support.widget.CircleImageView;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.squareup.picasso.Picasso;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class FinderVenueElementDelegate implements Delegate<ViewHolder, FinderVenueInfo> {
    private OnFinderVenueClickListener onFinderVenueClickListener;

    public interface OnFinderVenueClickListener {
        void onFinderVenueClicked(FinderVenueInfo finderVenueInfo);
    }

    public FinderVenueElementDelegate(OnFinderVenueClickListener onFinderVenueClickListener) {
        this.onFinderVenueClickListener = onFinderVenueClickListener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }

    public void onBindViewHolder(ViewHolder viewHolder, FinderVenueInfo finderVenueInfo) {
        viewHolder.bind(finderVenueInfo);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView areaTextView;
        private CircleImageView circleImageView;
        private TextView displayHoursTextView;
        private TextView titleTextView;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.finder_venue_element, viewGroup, false));
            this.titleTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.title);
            this.circleImageView = (CircleImageView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.venue_image);
            this.areaTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.area);
            this.displayHoursTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.display_hours);
        }

        public void bind(final FinderVenueInfo finderVenueInfo) {
            List<ScheduleTime> scheduleTimeList = finderVenueInfo.getScheduleTimeList();
            this.titleTextView.setText(finderVenueInfo.getName());
            updateAreaVisibility(finderVenueInfo);
            this.displayHoursTextView.setText(finderVenueInfo.getShowtimesText());
            this.displayHoursTextView.setContentDescription(finderVenueInfo.getShowtimesText().replace("-", "to"));
            if (finderVenueInfo.isTheatre() || scheduleTimeList.size() > ((RecyclerView.ViewHolder) this).itemView.getResources().getInteger(R$integer.operating_hours_max_number_of_lines)) {
                this.displayHoursTextView.setEllipsize(TextUtils.TruncateAt.END);
            } else {
                this.displayHoursTextView.setEllipsize(null);
            }
            if (finderVenueInfo.isPastVenueDate()) {
                setAlphaInViews(Utils.UNAVAILABLE_ALPHA_COLOR);
                ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(null);
            } else {
                setAlphaInViews(Utils.AVAILABLE_ALPHA_COLOR);
                if (FinderVenueElementDelegate.this.onFinderVenueClickListener != null) {
                    ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.FinderVenueElementDelegate$ViewHolder$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.lambda$bind$0(finderVenueInfo, view);
                        }
                    });
                }
            }
            Picasso.get().load(finderVenueInfo.getThumbnailUrl()).placeholder(R$drawable.venue_placeholder).into(this.circleImageView);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$0(FinderVenueInfo finderVenueInfo, View view) {
            FinderVenueElementDelegate.this.onFinderVenueClickListener.onFinderVenueClicked(finderVenueInfo);
        }

        private void updateAreaVisibility(final FinderVenueInfo finderVenueInfo) {
            if (!TextUtils.isEmpty(finderVenueInfo.getArea())) {
                this.areaTextView.setVisibility(0);
                this.areaTextView.setText(finderVenueInfo.getArea());
            } else {
                this.areaTextView.setVisibility(8);
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        private void setAlphaInViews(float alpha) {
            this.titleTextView.setAlpha(alpha);
            this.areaTextView.setAlpha(alpha);
            this.displayHoursTextView.setAlpha(alpha);
            this.circleImageView.setAlpha(alpha);
        }
    }
}
