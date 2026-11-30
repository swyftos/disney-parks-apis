package com.disney.wdpro.family_and_friends_ui.adapter;

import android.content.res.Resources;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.model.ReceivedInvitationsSection;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0014¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/ReceivedInvitationsSectionAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/SectionAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/model/ReceivedInvitationsSection;", "<init>", "()V", "getText", "", "item", "resources", "Landroid/content/res/Resources;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReceivedInvitationsSectionAdapter extends SectionAdapter<ReceivedInvitationsSection> {
    public ReceivedInvitationsSectionAdapter() {
        super(0, 1, null);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.SectionAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super/*com.disney.wdpro.commons.adapter.c*/.onBindViewHolder(g0Var, gVar, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.wdpro.family_and_friends_ui.adapter.SectionAdapter
    @NotNull
    public String getText(@NotNull ReceivedInvitationsSection item, @NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(resources, "resources");
        return item.getIsLoggedUserSection() ? ProfileGlueTextUtilsKt.resolveGlueTextForRes(resources, R.array.fnf_invitation_received_section, new String[0]) : ProfileGlueTextUtilsKt.resolveGlueTextForPluralsRes(resources, item.getTextResId(), item.size(), item.getInvitationFor());
    }
}
