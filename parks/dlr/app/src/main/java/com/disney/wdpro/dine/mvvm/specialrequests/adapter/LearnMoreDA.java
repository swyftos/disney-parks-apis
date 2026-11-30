package com.disney.wdpro.dine.mvvm.specialrequests.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.ui.R;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0007\bB\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/LearnMoreDA;", "Lcom/disney/wdpro/commons/adapter/f;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/LearnMoreRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/LearnMoreDA$ActionsListener;", "actionsListener", "<init>", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/LearnMoreDA$ActionsListener;)V", "Companion", "ActionsListener", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LearnMoreDA extends com.disney.wdpro.commons.adapter.f<LearnMoreRecyclerModel> {
    public static final int VIEW_TYPE = 305;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/LearnMoreDA$ActionsListener;", "", "onLearnMoreSelected", "", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionsListener {
        void onLearnMoreSelected();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public LearnMoreDA(@NotNull final ActionsListener actionsListener) {
        super(R.layout.dine_ui_learn_more_special_requests_recycler_item, new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.specialrequests.adapter.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                actionsListener.onLearnMoreSelected();
            }
        });
        Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }
}
