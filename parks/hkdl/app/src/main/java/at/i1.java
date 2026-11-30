package at;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import ft.NdreItem;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ls.j2;
import ls.l2;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001>B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\n\u0010\r\u001a\u00060\u0002R\u00020\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u00020\u00182\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ;\u0010\u001f\u001a\u00020\u00182\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b#\u0010$R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010\u0007R\"\u0010*\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lat/i1;", "Lcom/disney/wdpro/commons/adapter/c;", "Lat/i1$a;", "Lft/a0;", "Lbp/l;", "glueTextUtil", "<init>", "(Lbp/l;)V", "", "url", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "j", "(Ljava/lang/String;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "holder", "Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry;", "i", "(Ljava/lang/String;Lat/i1$a;)Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry;", "f", "()Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry;", "Landroid/view/ViewGroup;", "parent", "m", "(Landroid/view/ViewGroup;)Lat/i1$a;", "item", "", "k", "(Lat/i1$a;Lft/a0;)V", "buttonDeepLink", "identifier", "", "isEecLinkAvailable", "n", "(Lat/i1$a;Lft/a0;Ljava/lang/String;Ljava/lang/String;Z)V", "detailName", "Lqm/l;", "d", "(Ljava/lang/String;)Lqm/l;", "Lbp/l;", "getGlueTextUtil", "()Lbp/l;", "setGlueTextUtil", "Lqm/n;", "crashHelper", "Lqm/n;", "h", "()Lqm/n;", "setCrashHelper", "(Lqm/n;)V", "Lqm/j;", "analyticsHelper", "Lqm/j;", "e", "()Lqm/j;", "setAnalyticsHelper", "(Lqm/j;)V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "g", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i1 implements com.disney.wdpro.commons.adapter.c<a, NdreItem> {

    @Inject
    public qm.j analyticsHelper;

    @Inject
    public Context context;

    @Inject
    public qm.n crashHelper;
    private bp.l glueTextUtil;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lat/i1$a;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/view/ViewGroup;", "itemView", "<init>", "(Lat/i1;Landroid/view/ViewGroup;)V", "Landroid/widget/Button;", "availableButton", "Landroid/widget/Button;", "f", "()Landroid/widget/Button;", "setAvailableButton", "(Landroid/widget/Button;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a extends RecyclerView.f0 {
        private Button availableButton;
        final /* synthetic */ i1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(i1 i1Var, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finder_detail_ndre, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "itemView");
            this.this$0 = i1Var;
            View viewFindViewById = ((RecyclerView.f0) this).itemView.findViewById(j2.ndre_button);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.availableButton = (Button) viewFindViewById;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final Button getAvailableButton() {
            return this.availableButton;
        }
    }

    @Inject
    public i1(bp.l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
        this.glueTextUtil = lVar;
    }

    private final DeepLinkNavigationEntry f() {
        DeepLinkNavigationEntry deepLinkNavigationEntryBuild2 = new DeepLinkNavigationEntry.b(com.disney.wdpro.commons.deeplink.w.BACK.getLink()).build2();
        Intrinsics.checkNotNullExpressionValue(deepLinkNavigationEntryBuild2, "build(...)");
        return deepLinkNavigationEntryBuild2;
    }

    private final DeepLinkNavigationEntry i(String url, a holder) {
        com.disney.wdpro.aligator.d type;
        String strName;
        Bundle bundle = new Bundle();
        com.disney.wdpro.support.activities.f context = ((RecyclerView.f0) holder).itemView.getContext();
        String lowerCase = null;
        com.disney.wdpro.support.activities.f fVar = context instanceof com.disney.wdpro.support.activities.f ? context : null;
        if (fVar != null && (type = fVar.getType()) != null && (strName = type.name()) != null) {
            lowerCase = strName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        bundle.putString("presentation", lowerCase);
        DeepLinkNavigationEntry deepLinkNavigationEntryBuild2 = new DeepLinkNavigationEntry.b(url).o(bundle).build2();
        Intrinsics.checkNotNullExpressionValue(deepLinkNavigationEntryBuild2, "build(...)");
        return deepLinkNavigationEntryBuild2;
    }

    private final IntentNavigationEntry j(String url) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(url));
        IntentNavigationEntry intentNavigationEntryBuild = new IntentNavigationEntry.b(intent).build();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryBuild, "build(...)");
        return intentNavigationEntryBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(i1 i1Var, a aVar, NdreItem ndreItem, String str, boolean z, View view) {
        Intrinsics.checkNotNull(str);
        i1Var.n(aVar, ndreItem, str, gu.c.BOOK_RESERVATION.getFormattedIdentifier(), z);
    }

    public final qm.l d(String detailName) {
        qm.l lVarD = new qm.l.a("ReserveExperience").c("link.category", "FinderDetail").c("page.detailname", detailName).d();
        Intrinsics.checkNotNullExpressionValue(lVarD, "build(...)");
        return lVarD;
    }

    public final qm.j e() {
        qm.j jVar = this.analyticsHelper;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
        return null;
    }

    public final Context g() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        return null;
    }

    public final qm.n h() {
        qm.n nVar = this.crashHelper;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(final a holder, final NdreItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        bp.l lVar = this.glueTextUtil;
        String string = g().getString(n2.cb_finder_detail_ndre_btn_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String strC = lVar.c(string);
        bp.l lVar2 = this.glueTextUtil;
        String string2 = g().getString(n2.cb_accessbility_ndre_button);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String strC2 = lVar2.c(string2);
        zs.n finderDetailViewModel = item.getFinderDetailViewModel();
        String strS = null;
        String strS2 = finderDetailViewModel != null ? finderDetailViewModel.s() : null;
        boolean z = true;
        boolean z2 = strS2 == null || strS2.length() == 0;
        zs.n finderDetailViewModel2 = item.getFinderDetailViewModel();
        String strE = finderDetailViewModel2 != null ? finderDetailViewModel2.e() : null;
        if (strE != null && strE.length() != 0) {
            z = false;
        }
        final boolean z3 = !z;
        if (!z) {
            bp.l lVar3 = this.glueTextUtil;
            String string3 = g().getString(n2.cb_finder_detail_check_availability);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            strC = lVar3.c(string3);
            bp.l lVar4 = this.glueTextUtil;
            String string4 = g().getString(n2.cb_finder_detail_check_availability);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            strC2 = lVar4.c(string4);
        }
        if (z2 && z) {
            holder.getAvailableButton().setVisibility(8);
            return;
        }
        zs.n finderDetailViewModel3 = item.getFinderDetailViewModel();
        if (z) {
            if (finderDetailViewModel3 != null) {
                strS = finderDetailViewModel3.s();
            }
        } else if (finderDetailViewModel3 != null) {
            strS = finderDetailViewModel3.e();
        }
        final String str = strS;
        holder.getAvailableButton().setText(strC);
        holder.getAvailableButton().setContentDescription(strC2);
        holder.getAvailableButton().setVisibility(0);
        holder.getAvailableButton().setOnClickListener(new View.OnClickListener() { // from class: at.h1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i1.l(this.a, holder, item, str, z3, view);
            }
        });
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new a(this, parent);
    }

    public final void n(a holder, NdreItem item, String buttonDeepLink, String identifier, boolean isEecLinkAvailable) {
        t80.c cVarA;
        zs.m mVarM;
        au.x xVarG;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(buttonDeepLink, "buttonDeepLink");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        zs.n finderDetailViewModel = item.getFinderDetailViewModel();
        Intrinsics.checkNotNull(finderDetailViewModel);
        boolean zE = finderDetailViewModel.E(identifier);
        String name = null;
        if (((RecyclerView.f0) holder).itemView.getContext() instanceof t80.c) {
            cVarA = t80.d.a(((RecyclerView.f0) holder).itemView);
        } else {
            h().recordHandledException(new Exception(((RecyclerView.f0) holder).itemView.getContext() + " should implement RecyclerViewClickListener"));
            cVarA = null;
        }
        if (zE) {
            if (cVarA != null) {
                cVarA.c1(f(), item);
                return;
            }
            return;
        }
        if (isEecLinkAvailable) {
            if (cVarA != null) {
                cVarA.c1(i(buttonDeepLink, holder), item);
            }
        } else if (cVarA != null) {
            cVarA.c1(j(buttonDeepLink), item);
        }
        qm.j jVarE = e();
        zs.n finderDetailViewModel2 = item.getFinderDetailViewModel();
        if (finderDetailViewModel2 != null && (mVarM = finderDetailViewModel2.m()) != null && (xVarG = mVarM.g()) != null) {
            name = xVarG.getName();
        }
        jVarE.m(d(name));
    }
}
