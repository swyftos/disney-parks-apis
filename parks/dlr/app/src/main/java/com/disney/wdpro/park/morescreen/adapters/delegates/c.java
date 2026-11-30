package com.disney.wdpro.park.morescreen.adapters.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.facility.model.FeatureMenuModule;
import com.disney.wdpro.facility.model.FeatureMenuSignOut;
import com.disney.wdpro.park.a7;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.park.y6;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.google.common.collect.q1;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yn.n;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0018B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/park/morescreen/adapters/delegates/c;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/park/morescreen/adapters/delegates/c$a;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lyn/n;", "featureMenuRepository", "<init>", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lcom/disney/wdpro/analytics/k;Lyn/n;)V", "holder", "item", "", "b", "(Lcom/disney/wdpro/park/morescreen/adapters/delegates/c$a;Lcom/disney/wdpro/commons/adapter/g;)V", "Landroid/view/ViewGroup;", "parent", "e", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/park/morescreen/adapters/delegates/c$a;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Lcom/disney/wdpro/analytics/k;", "Lyn/n;", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c implements com.disney.wdpro.commons.adapter.c<a, g> {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final n featureMenuRepository;

    @NotNull
    private final ProfileManager profileManager;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/park/morescreen/adapters/delegates/c$a;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", "signOutButton", "Landroid/widget/TextView;", "c", "()Landroid/widget/TextView;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final TextView signOutButton;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(w6.signOutButton);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.signOutButton = (TextView) viewFindViewById;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final TextView getSignOutButton() {
            return this.signOutButton;
        }
    }

    public c(@NotNull ProfileManager profileManager, @NotNull k kVar, @NotNull n nVar) {
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(nVar, "featureMenuRepository");
        this.profileManager = profileManager;
        this.analyticsHelper = kVar;
        this.featureMenuRepository = nVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(c cVar, View view) {
        cVar.analyticsHelper.e(com.disney.wdpro.park.analytics.a.ACTION_SIGN_OUT, new Map.Entry[]{q1.m("link.category", "GlobalNavMenu")});
        cVar.profileManager.logoutUser();
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull a holder, @NotNull g item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getSignOutButton().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.morescreen.adapters.delegates.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.d(this.a, view);
            }
        });
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NotNull ViewGroup parent) {
        String string;
        FeatureMenuSignOut signOut;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(y6.more_logout_screen, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        a aVar = new a(viewInflate);
        TextView signOutButton = aVar.getSignOutButton();
        com.disney.wdpro.dash.g gVarA = this.featureMenuRepository.a();
        Intrinsics.checkNotNullExpressionValue(gVarA, "getFeatureMenuModule(...)");
        FeatureMenuModule featureMenuModule = (FeatureMenuModule) CollectionsKt.firstOrNull(gVarA);
        if (featureMenuModule == null || (signOut = featureMenuModule.getSignOut()) == null || (string = signOut.getTitle()) == null) {
            string = aVar.getSignOutButton().getContext().getString(a7.more_sign_out);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        signOutButton.setText(string);
        return aVar;
    }
}
