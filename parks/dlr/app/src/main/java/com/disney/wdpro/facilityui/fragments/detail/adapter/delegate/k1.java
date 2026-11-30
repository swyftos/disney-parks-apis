package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.Locale;
import javax.inject.Inject;
import jo.NdreItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001>B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\n\u0010\r\u001a\u00060\u0002R\u00020\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u00020\u00182\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ;\u0010\u001f\u001a\u00020\u00182\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b#\u0010$R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010\u0007R\"\u0010*\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/k1;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/k1$a;", "Ljo/a0;", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "<init>", "(Lcom/disney/wdpro/commons/utils/l;)V", "", ImagesContract.URL, "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "i", "(Ljava/lang/String;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "holder", "Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry;", "h", "(Ljava/lang/String;Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/k1$a;)Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry;", "e", "()Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry;", "Landroid/view/ViewGroup;", "parent", "l", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/k1$a;", "item", "", "j", "(Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/k1$a;Ljo/a0;)V", "buttonDeepLink", "identifier", "", "isEecLinkAvailable", "m", "(Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/k1$a;Ljo/a0;Ljava/lang/String;Ljava/lang/String;Z)V", "detailName", "Lcom/disney/wdpro/analytics/m;", "b", "(Ljava/lang/String;)Lcom/disney/wdpro/analytics/m;", "Lcom/disney/wdpro/commons/utils/l;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/l;", "setGlueTextUtil", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "g", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/analytics/k;", "d", "()Lcom/disney/wdpro/analytics/k;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/k;)V", "Landroid/content/Context;", "context", "Landroid/content/Context;", "f", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class k1 implements com.disney.wdpro.commons.adapter.c<a, NdreItem> {

    @Inject
    public com.disney.wdpro.analytics.k analyticsHelper;

    @Inject
    public Context context;

    @Inject
    public com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private com.disney.wdpro.commons.utils.l glueTextUtil;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/k1$a;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "itemView", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/k1;Landroid/view/ViewGroup;)V", "Landroid/widget/Button;", "availableButton", "Landroid/widget/Button;", "c", "()Landroid/widget/Button;", "setAvailableButton", "(Landroid/widget/Button;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a extends RecyclerView.g0 {

        @NotNull
        private Button availableButton;
        final /* synthetic */ k1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull k1 k1Var, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finder_detail_ndre, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "itemView");
            this.this$0 = k1Var;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(j2.ndre_button);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.availableButton = (Button) viewFindViewById;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final Button getAvailableButton() {
            return this.availableButton;
        }
    }

    @Inject
    public k1(@NotNull com.disney.wdpro.commons.utils.l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
        this.glueTextUtil = lVar;
    }

    private final DeepLinkNavigationEntry e() {
        DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(com.disney.wdpro.commons.deeplink.z.BACK.getLink()).k();
        Intrinsics.checkNotNullExpressionValue(deepLinkNavigationEntryK, "build(...)");
        return deepLinkNavigationEntryK;
    }

    private final DeepLinkNavigationEntry h(String url, a holder) {
        com.disney.wdpro.aligator.d type;
        String strName;
        Bundle bundle = new Bundle();
        com.disney.wdpro.support.activities.f context = ((RecyclerView.g0) holder).itemView.getContext();
        String lowerCase = null;
        com.disney.wdpro.support.activities.f fVar = context instanceof com.disney.wdpro.support.activities.f ? context : null;
        if (fVar != null && (type = fVar.getType()) != null && (strName = type.name()) != null) {
            lowerCase = strName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        bundle.putString("presentation", lowerCase);
        DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(url).o(bundle).k();
        Intrinsics.checkNotNullExpressionValue(deepLinkNavigationEntryK, "build(...)");
        return deepLinkNavigationEntryK;
    }

    private final IntentNavigationEntry i(String url) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(url));
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(intent).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(k1 k1Var, a aVar, NdreItem ndreItem, String str, boolean z, View view) {
        Intrinsics.checkNotNull(str);
        k1Var.m(aVar, ndreItem, str, com.disney.wdpro.facilityui.util.c.BOOK_RESERVATION.getFormattedIdentifier(), z);
    }

    @NotNull
    public final com.disney.wdpro.analytics.m b(@Nullable String detailName) {
        com.disney.wdpro.analytics.m mVarD = new com.disney.wdpro.analytics.m.a("ReserveExperience").c(AnalyticsConstants.LINK_CATEGORY, "FinderDetail").c("page.detailname", detailName).d();
        Intrinsics.checkNotNullExpressionValue(mVarD, "build(...)");
        return mVarD;
    }

    @NotNull
    public final com.disney.wdpro.analytics.k d() {
        com.disney.wdpro.analytics.k kVar = this.analyticsHelper;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
        return null;
    }

    @NotNull
    public final Context f() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.analytics.o g() {
        com.disney.wdpro.analytics.o oVar = this.crashHelper;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull final a holder, @NotNull final NdreItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
        String string = f().getString(n2.cb_finder_detail_ndre_btn_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String strC = lVar.c(string);
        com.disney.wdpro.commons.utils.l lVar2 = this.glueTextUtil;
        String string2 = f().getString(n2.cb_accessbility_ndre_button);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String strC2 = lVar2.c(string2);
        com.disney.wdpro.facilityui.fragments.detail.q finderDetailViewModel = item.getFinderDetailViewModel();
        String strS = null;
        String strS2 = finderDetailViewModel != null ? finderDetailViewModel.s() : null;
        boolean z = true;
        boolean z2 = strS2 == null || strS2.length() == 0;
        com.disney.wdpro.facilityui.fragments.detail.q finderDetailViewModel2 = item.getFinderDetailViewModel();
        String strE = finderDetailViewModel2 != null ? finderDetailViewModel2.e() : null;
        if (strE != null && strE.length() != 0) {
            z = false;
        }
        final boolean z3 = !z;
        if (!z) {
            com.disney.wdpro.commons.utils.l lVar3 = this.glueTextUtil;
            String string3 = f().getString(n2.cb_finder_detail_check_availability);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            strC = lVar3.c(string3);
            com.disney.wdpro.commons.utils.l lVar4 = this.glueTextUtil;
            String string4 = f().getString(n2.cb_finder_detail_check_availability);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            strC2 = lVar4.c(string4);
        }
        if (z2 && z) {
            holder.getAvailableButton().setVisibility(8);
            return;
        }
        com.disney.wdpro.facilityui.fragments.detail.q finderDetailViewModel3 = item.getFinderDetailViewModel();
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
        holder.getAvailableButton().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                k1.k(this.a, holder, item, str, z3, view);
            }
        });
    }

    @NotNull
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new a(this, parent);
    }

    public final void m(@NotNull a holder, @NotNull NdreItem item, @NotNull String buttonDeepLink, @NotNull String identifier, boolean isEecLinkAvailable) {
        com.disney.wdpro.support.recyclerview.e eVarC;
        com.disney.wdpro.facilityui.fragments.detail.p pVarM;
        ro.x xVarG;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(buttonDeepLink, "buttonDeepLink");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        com.disney.wdpro.facilityui.fragments.detail.q finderDetailViewModel = item.getFinderDetailViewModel();
        Intrinsics.checkNotNull(finderDetailViewModel);
        boolean zE = finderDetailViewModel.E(identifier);
        String name = null;
        if (((RecyclerView.g0) holder).itemView.getContext() instanceof com.disney.wdpro.support.recyclerview.e) {
            eVarC = com.disney.wdpro.support.recyclerview.h.c(((RecyclerView.g0) holder).itemView);
        } else {
            g().recordHandledException(new Exception(((RecyclerView.g0) holder).itemView.getContext() + " should implement RecyclerViewClickListener"));
            eVarC = null;
        }
        if (zE) {
            if (eVarC != null) {
                eVarC.onItemClicked(e(), item);
                return;
            }
            return;
        }
        if (isEecLinkAvailable) {
            if (eVarC != null) {
                eVarC.onItemClicked(h(buttonDeepLink, holder), item);
            }
        } else if (eVarC != null) {
            eVarC.onItemClicked(i(buttonDeepLink), item);
        }
        com.disney.wdpro.analytics.k kVarD = d();
        com.disney.wdpro.facilityui.fragments.detail.q finderDetailViewModel2 = item.getFinderDetailViewModel();
        if (finderDetailViewModel2 != null && (pVarM = finderDetailViewModel2.m()) != null && (xVarG = pVarM.g()) != null) {
            name = xVarG.getName();
        }
        kVarD.l(b(name));
    }
}
