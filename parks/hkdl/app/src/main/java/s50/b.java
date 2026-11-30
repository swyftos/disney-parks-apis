package s50;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import b50.w;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import h4.h;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 #2\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002:\u0003\u0018$%B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Ls50/b;", "Lm60/a;", "Lcom/disney/wdpro/commons/adapter/c;", "Ls50/b$b;", "Ls50/b$c;", "Landroid/content/Context;", "context", "Ls50/a;", "actions", "<init>", "(Landroid/content/Context;Ls50/a;)V", "Landroid/view/ViewGroup;", "parent", "f", "(Landroid/view/ViewGroup;)Ls50/b$b;", "holder", "item", "", "e", "(Ls50/b$b;Ls50/b$c;)V", "Ls50/a;", "Ls40/a;", "facilityManager", "Ls40/a;", "c", "()Ls40/a;", "setFacilityManager", "(Ls40/a;)V", "Lm60/f;", "picassoUtils", "Lm60/f;", "d", "()Lm60/f;", "setPicassoUtils", "(Lm60/f;)V", "Companion", "b", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetExpeditedAccessItemAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetExpeditedAccessItemAdapter.kt\ncom/disney/wdpro/recommender/ui/get_ea/GetExpeditedAccessItemAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,213:1\n295#2,2:214\n*S KotlinDebug\n*F\n+ 1 GetExpeditedAccessItemAdapter.kt\ncom/disney/wdpro/recommender/ui/get_ea/GetExpeditedAccessItemAdapter\n*L\n92#1:214,2\n*E\n"})
public final class b extends m60.a implements com.disney.wdpro.commons.adapter.c<C0052b, c> {
    private final a actions;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: s50.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ls50/b$b;", "Lm60/c;", "Lb50/w;", "binding", "<init>", "(Lb50/w;)V", "Lb50/w;", "f", "()Lb50/w;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0052b extends m60.c {
        private final w binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public C0052b(w wVar) {
            Intrinsics.checkNotNullParameter(wVar, "binding");
            ConstraintLayout root = wVar.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = wVar;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final w getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ls50/b$c;", "Lm60/b;", "", "getViewType", "()I", "Lcom/disney/wdpro/facility/model/Facility;", "facility", "Lcom/disney/wdpro/facility/model/Facility;", "a", "()Lcom/disney/wdpro/facility/model/Facility;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends m60.b {
        private final Facility facility;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Facility getFacility() {
            return this.facility;
        }

        public int getViewType() {
            return 10071;
        }
    }

    public b(Context context, a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "actions");
        this.actions = aVar;
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        ((m40.b) applicationContext).a();
        throw null;
    }

    public final s40.a c() {
        Intrinsics.throwUninitializedPropertyAccessException("facilityManager");
        return null;
    }

    public final m60.f d() {
        Intrinsics.throwUninitializedPropertyAccessException("picassoUtils");
        return null;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C0052b holder, c item) {
        Object next;
        FacilityFacet facilityFacet;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getBinding().heightRestrictions.setVisibility(4);
        holder.getBinding().waitTimeContainer.setVisibility(4);
        holder.getBinding().redeemTimeContainer.setVisibility(8);
        holder.getBinding().mustDoContainer.setVisibility(8);
        holder.getBinding().priceContainer.setVisibility(8);
        holder.getBinding().purchaseButton.setVisibility(8);
        Facility facility = item.getFacility();
        holder.getBinding().experienceName.setText(facility.getName());
        v80.b.r(holder.getBinding().experienceName, facility.getName());
        List facets = facility.getFacets();
        Intrinsics.checkNotNullExpressionValue(facets, "getFacets(...)");
        Iterator it = facets.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            facilityFacet = (FacilityFacet) next;
            if (w40.c.b(facilityFacet.getCategory())) {
                break;
            }
        } while (!w40.c.a(facilityFacet.getCategory()));
        FacilityFacet facilityFacet2 = (FacilityFacet) next;
        if (facilityFacet2 != null) {
            holder.getBinding().heightRestrictions.setText(facilityFacet2.getValue());
            holder.getBinding().heightRestrictions.setVisibility(0);
        }
        float dimension = holder.getBinding().experienceImage.getResources().getDimension(b40.c.recommender_corner_radius_normal);
        String listImageUrl = facility.getListImageUrl();
        if (listImageUrl != null && !StringsKt.isBlank(listImageUrl)) {
            d();
            Intrinsics.checkNotNullExpressionValue(facility.getListImageUrl(), "getListImageUrl(...)");
            Intrinsics.checkNotNullExpressionValue(holder.getBinding().experienceImage, "experienceImage");
            throw null;
        }
        Drawable drawableF = h.f(holder.getBinding().experienceImage.getResources(), b40.d.option_placeholder, (Resources.Theme) null);
        Intrinsics.checkNotNull(drawableF, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
        Drawable drawableA = j4.e.a(Resources.getSystem(), ((BitmapDrawable) drawableF).getBitmap());
        Intrinsics.checkNotNullExpressionValue(drawableA, "create(...)");
        drawableA.e(true);
        drawableA.f(dimension);
        holder.getBinding().experienceImage.setImageDrawable(drawableA);
        c();
        Intrinsics.checkNotNullExpressionValue(item.getFacility().getId(), "getId(...)");
        throw null;
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C0052b onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        w wVarC = w.c(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(wVarC, "inflate(...)");
        return new C0052b(wVarC);
    }
}
