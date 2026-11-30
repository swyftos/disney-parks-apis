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
import i50.NextAvailEAExperience;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \"2\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002:\u0003\u001e#$B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006%"}, d2 = {"Ls50/f;", "Lm60/a;", "Lcom/disney/wdpro/commons/adapter/c;", "Ls50/f$b;", "Ls50/f$c;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "holder", "", "g", "(Ls50/f$b;)V", "Landroid/view/ViewGroup;", "parent", "f", "(Landroid/view/ViewGroup;)Ls50/f$b;", "item", "e", "(Ls50/f$b;Ls50/f$c;)V", "Lx40/e;", "themer", "Lx40/e;", "d", "()Lx40/e;", "setThemer", "(Lx40/e;)V", "Lm60/f;", "picassoUtils", "Lm60/f;", "c", "()Lm60/f;", "setPicassoUtils", "(Lm60/f;)V", "Companion", "b", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetFlexExpeditedAccessStandbyItemAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetFlexExpeditedAccessStandbyItemAdapter.kt\ncom/disney/wdpro/recommender/ui/get_ea/GetFlexExpeditedAccessStandbyItemAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,122:1\n295#2,2:123\n*S KotlinDebug\n*F\n+ 1 GetFlexExpeditedAccessStandbyItemAdapter.kt\ncom/disney/wdpro/recommender/ui/get_ea/GetFlexExpeditedAccessStandbyItemAdapter\n*L\n80#1:123,2\n*E\n"})
public final class f extends m60.a implements com.disney.wdpro.commons.adapter.c<b, c> {
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ls50/f$b;", "Lm60/c;", "Lb50/w;", "binding", "<init>", "(Lb50/w;)V", "Lb50/w;", "f", "()Lb50/w;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends m60.c {
        private final w binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public b(w wVar) {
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

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Ls50/f$c;", "Lm60/b;", "", "getViewType", "()I", "Li50/t;", "unavailableEAExperience", "Li50/t;", "b", "()Li50/t;", "Lcom/disney/wdpro/facility/model/Facility;", "facility", "Lcom/disney/wdpro/facility/model/Facility;", "a", "()Lcom/disney/wdpro/facility/model/Facility;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends m60.b {
        private final Facility facility;
        private final NextAvailEAExperience unavailableEAExperience;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Facility getFacility() {
            return this.facility;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final NextAvailEAExperience getUnavailableEAExperience() {
            return this.unavailableEAExperience;
        }

        public int getViewType() {
            return 10077;
        }
    }

    public f(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        ((m40.b) applicationContext).a();
        throw null;
    }

    private final void g(b holder) {
        v80.b.r(holder.getBinding().heightWaitTimeAccessibilityContainer, holder.getBinding().heightRestrictions.getText().toString());
    }

    public final m60.f c() {
        Intrinsics.throwUninitializedPropertyAccessException("picassoUtils");
        return null;
    }

    public final x40.e d() {
        Intrinsics.throwUninitializedPropertyAccessException("themer");
        return null;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b holder, c item) {
        Object next;
        FacilityFacet facilityFacet;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        w binding = holder.getBinding();
        binding.heightRestrictions.setVisibility(8);
        binding.waitTimeContainer.setVisibility(8);
        binding.redeemTimeContainer.setVisibility(8);
        binding.mustDoContainer.setVisibility(8);
        binding.priceContainer.setVisibility(8);
        binding.purchaseButton.setVisibility(8);
        Facility facility = item.getFacility();
        binding.experienceName.setText(facility.getName());
        v80.b.r(binding.experienceName, facility.getName());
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
            binding.heightRestrictions.setText(facilityFacet2.getValue());
            binding.heightRestrictions.setVisibility(0);
        }
        float dimension = binding.experienceImage.getResources().getDimension(b40.c.recommender_corner_radius_normal);
        String listImageUrl = facility.getListImageUrl();
        if (listImageUrl != null && !StringsKt.isBlank(listImageUrl)) {
            c();
            Intrinsics.checkNotNullExpressionValue(facility.getListImageUrl(), "getListImageUrl(...)");
            Intrinsics.checkNotNullExpressionValue(binding.experienceImage, "experienceImage");
            throw null;
        }
        Drawable drawableF = h.f(binding.experienceImage.getResources(), b40.d.option_placeholder, (Resources.Theme) null);
        Intrinsics.checkNotNull(drawableF, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
        Drawable drawableA = j4.e.a(Resources.getSystem(), ((BitmapDrawable) drawableF).getBitmap());
        Intrinsics.checkNotNullExpressionValue(drawableA, "create(...)");
        drawableA.e(true);
        drawableA.f(dimension);
        binding.experienceImage.setImageDrawable(drawableA);
        g(holder);
        NextAvailEAExperience unavailableEAExperience = item.getUnavailableEAExperience();
        if (unavailableEAExperience != null ? Intrinsics.areEqual(unavailableEAExperience.getIsMustDo(), Boolean.TRUE) : false) {
            d();
            x40.b bVar = x40.b.CreatePartyGuestPassIcon;
            throw null;
        }
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        w wVarC = w.c(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(wVarC, "inflate(...)");
        return new b(wVarC);
    }
}
