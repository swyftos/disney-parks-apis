package com.disney.wdpro.opp.dine.ui.adapter;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.model.OpenGatingRecyclerModel;
import com.disney.wdpro.opp.dine.ui.util.SpannableUtils;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class OppGatingDA implements com.disney.wdpro.commons.adapter.c<OppGatingViewHolder, OpenGatingRecyclerModel> {
    public static final int VIEW_TYPE = 6100;
    private final Actions actions;

    public interface Actions {
        void onReserveDiningCTAClicked();
    }

    class OppGatingViewHolder extends RecyclerView.g0 {
        private Button buttonReserveDining;
        private TextView subtitleTextView1;
        private TextView subtitleTextView2;
        private TextView title;

        OppGatingViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.opp_dine_gating_view, viewGroup, false));
            if (OppGatingDA.this.actions != null) {
                Button button = (Button) ((RecyclerView.g0) this).itemView.findViewById(R.id.reserve_dining_CTA);
                this.buttonReserveDining = button;
                button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.ui.adapter.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.a.lambda$new$0(view);
                    }
                });
            }
            this.title = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_gating_title_text);
            this.subtitleTextView1 = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.gating_subtitle_1_text);
            this.subtitleTextView2 = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.gating_subtitle_2_text);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(View view) {
            OppGatingDA.this.actions.onReserveDiningCTAClicked();
        }

        private void setupSubtitle(Context context, String str, String str2, TextView textView, Typeface typeface, Typeface typeface2) {
            textView.setText(SpannableUtils.applyStyleToSubText(context, str, str2, R.style.opp_dine_gating_copy, R.style.opp_dine_gating_copy_label, typeface, typeface2), TextView.BufferType.SPANNABLE);
        }

        public void bind(OpenGatingRecyclerModel openGatingRecyclerModel) {
            this.buttonReserveDining.setText(openGatingRecyclerModel.getReserveDiningButtonText());
            this.title.setText(openGatingRecyclerModel.getGatingTitle());
            Context context = this.buttonReserveDining.getContext();
            Typeface typefaceE = com.disney.wdpro.support.font.a.e(context);
            Typeface typefaceD = com.disney.wdpro.support.font.a.d(context);
            setupSubtitle(context, openGatingRecyclerModel.getGatingSubtitleOneText(), openGatingRecyclerModel.getGatingSubtitleOneLabel(), this.subtitleTextView1, typefaceE, typefaceD);
            setupSubtitle(context, openGatingRecyclerModel.getGatingSubtitleTwoText(), openGatingRecyclerModel.getGatingSubtitleTwoLabel(), this.subtitleTextView2, typefaceE, typefaceD);
        }
    }

    public OppGatingDA(Actions actions) {
        this.actions = actions;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public OppGatingViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new OppGatingViewHolder(viewGroup);
    }

    public void onBindViewHolder(OppGatingViewHolder oppGatingViewHolder, OpenGatingRecyclerModel openGatingRecyclerModel) {
        oppGatingViewHolder.bind(openGatingRecyclerModel);
    }
}
