package r20;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.facility.model.FeatureMenuModule;
import com.disney.wdpro.facility.model.FeatureMenuSignOut;
import com.disney.wdpro.mmdp.common.analytics.MmdpAnalyticsConstants;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.google.common.collect.v0;
import java.util.Map;
import js.o;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import qm.j;
import w00.k6;
import w00.m6;
import w00.o6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0018B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017¨\u0006\u0019"}, d2 = {"Lr20/c;", "Lcom/disney/wdpro/commons/adapter/c;", "Lr20/c$a;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lqm/j;", "analyticsHelper", "Ljs/o;", "featureMenuRepository", "<init>", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lqm/j;Ljs/o;)V", "holder", "item", "", "d", "(Lr20/c$a;Lcom/disney/wdpro/commons/adapter/g;)V", "Landroid/view/ViewGroup;", "parent", "f", "(Landroid/view/ViewGroup;)Lr20/c$a;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Lqm/j;", "Ljs/o;", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class c implements com.disney.wdpro.commons.adapter.c<a, g> {
    private final j analyticsHelper;
    private final o featureMenuRepository;
    private final ProfileManager profileManager;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lr20/c$a;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", "signOutButton", "Landroid/widget/TextView;", "f", "()Landroid/widget/TextView;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class a extends RecyclerView.f0 {
        private final TextView signOutButton;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(k6.signOutButton);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.signOutButton = (TextView) viewFindViewById;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final TextView getSignOutButton() {
            return this.signOutButton;
        }
    }

    public c(ProfileManager profileManager, j jVar, o oVar) {
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(oVar, "featureMenuRepository");
        this.profileManager = profileManager;
        this.analyticsHelper = jVar;
        this.featureMenuRepository = oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(c cVar, View view) {
        cVar.analyticsHelper.e("SignOut", new Map.Entry[]{v0.k(MmdpAnalyticsConstants.KEY_LINK_CATEGORY, "GlobalNavMenu")});
        cVar.profileManager.logoutUser();
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a holder, g item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getSignOutButton().setOnClickListener(new View.OnClickListener() { // from class: r20.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.e(this.a, view);
            }
        });
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup parent) {
        String string;
        FeatureMenuSignOut signOut;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(m6.more_logout_screen, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        a aVar = new a(viewInflate);
        TextView signOutButton = aVar.getSignOutButton();
        dp.g gVarA = this.featureMenuRepository.a();
        Intrinsics.checkNotNullExpressionValue(gVarA, "getFeatureMenuModule(...)");
        FeatureMenuModule featureMenuModule = (FeatureMenuModule) CollectionsKt.firstOrNull(gVarA);
        if (featureMenuModule == null || (signOut = featureMenuModule.getSignOut()) == null || (string = signOut.getTitle()) == null) {
            string = aVar.getSignOutButton().getContext().getString(o6.more_sign_out);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        signOutButton.setText(string);
        return aVar;
    }
}
