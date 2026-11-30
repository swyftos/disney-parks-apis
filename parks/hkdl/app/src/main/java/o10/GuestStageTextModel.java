package o10;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.support.dashboard.Text;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o10.i, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019¨\u0006\u001e"}, d2 = {"Lo10/i;", "", "", "guestStage", "Lcom/disney/wdpro/support/dashboard/Text;", "title", "subtitle", "primaryCta", "primaryCtaCompleted", "secondaryCta", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "Lcom/disney/wdpro/support/dashboard/Text;", "f", "()Lcom/disney/wdpro/support/dashboard/Text;", "e", "b", "c", "d", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GuestStageTextModel {
    public static final int $stable = Text.$stable;
    private final String guestStage;
    private final Text primaryCta;
    private final Text primaryCtaCompleted;
    private final Text secondaryCta;
    private final Text subtitle;
    private final Text title;

    public GuestStageTextModel(String str, Text text, Text text2, Text text3, Text text4, Text text5) {
        Intrinsics.checkNotNullParameter(str, "guestStage");
        Intrinsics.checkNotNullParameter(text, "title");
        Intrinsics.checkNotNullParameter(text2, "subtitle");
        Intrinsics.checkNotNullParameter(text3, "primaryCta");
        Intrinsics.checkNotNullParameter(text4, "primaryCtaCompleted");
        Intrinsics.checkNotNullParameter(text5, "secondaryCta");
        this.guestStage = str;
        this.title = text;
        this.subtitle = text2;
        this.primaryCta = text3;
        this.primaryCtaCompleted = text4;
        this.secondaryCta = text5;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getGuestStage() {
        return this.guestStage;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Text getPrimaryCta() {
        return this.primaryCta;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Text getPrimaryCtaCompleted() {
        return this.primaryCtaCompleted;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Text getSecondaryCta() {
        return this.secondaryCta;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Text getSubtitle() {
        return this.subtitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestStageTextModel)) {
            return false;
        }
        GuestStageTextModel guestStageTextModel = (GuestStageTextModel) other;
        return Intrinsics.areEqual(this.guestStage, guestStageTextModel.guestStage) && Intrinsics.areEqual(this.title, guestStageTextModel.title) && Intrinsics.areEqual(this.subtitle, guestStageTextModel.subtitle) && Intrinsics.areEqual(this.primaryCta, guestStageTextModel.primaryCta) && Intrinsics.areEqual(this.primaryCtaCompleted, guestStageTextModel.primaryCtaCompleted) && Intrinsics.areEqual(this.secondaryCta, guestStageTextModel.secondaryCta);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((((this.guestStage.hashCode() * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.primaryCta.hashCode()) * 31) + this.primaryCtaCompleted.hashCode()) * 31) + this.secondaryCta.hashCode();
    }

    public String toString() {
        return "GuestStageTextModel(guestStage=" + this.guestStage + ", title=" + this.title + ", subtitle=" + this.subtitle + ", primaryCta=" + this.primaryCta + ", primaryCtaCompleted=" + this.primaryCtaCompleted + ", secondaryCta=" + this.secondaryCta + ")";
    }
}
