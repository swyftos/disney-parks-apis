package jp.tokyodisneyresort.portalapp.ui.photo.orderconfirmation;

import android.os.Bundle;
import kotlin.InterfaceC1658f;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.photo.orderconfirmation.a, reason: from toString */
/* JADX INFO: compiled from: OrderConfirmationFragmentArgs.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0086\b\u0018\u0000 \t2\u00020\u0001:\u0001\u0015B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/orderconfirmation/a;", "LN1/f;", "", "fromReorder", "fromOrderComplete", "fromOrderCompleteCdBuyButton", "<init>", "(ZZZ)V", "Landroid/os/Bundle;", "d", "()Landroid/os/Bundle;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "c", "()Z", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OrderConfirmationFragmentArgs implements InterfaceC1658f {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean fromReorder;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean fromOrderComplete;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean fromOrderCompleteCdBuyButton;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.photo.orderconfirmation.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: OrderConfirmationFragmentArgs.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/orderconfirmation/a$a;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "Ljp/tokyodisneyresort/portalapp/ui/photo/orderconfirmation/a;", "a", "(Landroid/os/Bundle;)Ljp/tokyodisneyresort/portalapp/ui/photo/orderconfirmation/a;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final OrderConfirmationFragmentArgs a(Bundle bundle) {
            C4448t.f(bundle, "bundle");
            bundle.setClassLoader(OrderConfirmationFragmentArgs.class.getClassLoader());
            return new OrderConfirmationFragmentArgs(bundle.containsKey("fromReorder") ? bundle.getBoolean("fromReorder") : false, bundle.containsKey("fromOrderComplete") ? bundle.getBoolean("fromOrderComplete") : false, bundle.containsKey("fromOrderCompleteCdBuyButton") ? bundle.getBoolean("fromOrderCompleteCdBuyButton") : false);
        }

        private Companion() {
        }
    }

    public OrderConfirmationFragmentArgs() {
        this(false, false, false, 7, null);
    }

    public static final OrderConfirmationFragmentArgs fromBundle(Bundle bundle) {
        return INSTANCE.a(bundle);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getFromOrderComplete() {
        return this.fromOrderComplete;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getFromOrderCompleteCdBuyButton() {
        return this.fromOrderCompleteCdBuyButton;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getFromReorder() {
        return this.fromReorder;
    }

    public final Bundle d() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("fromReorder", this.fromReorder);
        bundle.putBoolean("fromOrderComplete", this.fromOrderComplete);
        bundle.putBoolean("fromOrderCompleteCdBuyButton", this.fromOrderCompleteCdBuyButton);
        return bundle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderConfirmationFragmentArgs)) {
            return false;
        }
        OrderConfirmationFragmentArgs orderConfirmationFragmentArgs = (OrderConfirmationFragmentArgs) other;
        return this.fromReorder == orderConfirmationFragmentArgs.fromReorder && this.fromOrderComplete == orderConfirmationFragmentArgs.fromOrderComplete && this.fromOrderCompleteCdBuyButton == orderConfirmationFragmentArgs.fromOrderCompleteCdBuyButton;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.fromReorder) * 31) + Boolean.hashCode(this.fromOrderComplete)) * 31) + Boolean.hashCode(this.fromOrderCompleteCdBuyButton);
    }

    public String toString() {
        return "OrderConfirmationFragmentArgs(fromReorder=" + this.fromReorder + ", fromOrderComplete=" + this.fromOrderComplete + ", fromOrderCompleteCdBuyButton=" + this.fromOrderCompleteCdBuyButton + ")";
    }

    public OrderConfirmationFragmentArgs(boolean z10, boolean z11, boolean z12) {
        this.fromReorder = z10;
        this.fromOrderComplete = z11;
        this.fromOrderCompleteCdBuyButton = z12;
    }

    public /* synthetic */ OrderConfirmationFragmentArgs(boolean z10, boolean z11, boolean z12, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12);
    }
}
