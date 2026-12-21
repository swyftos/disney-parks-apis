package jp.tokyodisneyresort.portalapp.ui.photo.list;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.InterfaceC1658f;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.photo.list.c, reason: from toString */
/* JADX INFO: compiled from: PaymentMethodsChangeFragmentArgs.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u0000 \t2\u00020\u0001:\u0001\u0015B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0015\u0010\u001a¨\u0006\u001b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/list/c;", "LN1/f;", "Ljava/io/Serializable;", "paymentMethod", "", "fromOrderFixing", "<init>", "(Ljava/io/Serializable;Z)V", "Landroid/os/Bundle;", "c", "()Landroid/os/Bundle;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/io/Serializable;", "b", "()Ljava/io/Serializable;", "Z", "()Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaymentMethodsChangeFragmentArgs implements InterfaceC1658f {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Serializable paymentMethod;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean fromOrderFixing;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.photo.list.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PaymentMethodsChangeFragmentArgs.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/list/c$a;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "Ljp/tokyodisneyresort/portalapp/ui/photo/list/c;", "a", "(Landroid/os/Bundle;)Ljp/tokyodisneyresort/portalapp/ui/photo/list/c;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final PaymentMethodsChangeFragmentArgs a(Bundle bundle) {
            Serializable serializable;
            C4448t.f(bundle, "bundle");
            bundle.setClassLoader(PaymentMethodsChangeFragmentArgs.class.getClassLoader());
            if (!bundle.containsKey("paymentMethod")) {
                serializable = null;
            } else {
                if (!Parcelable.class.isAssignableFrom(Serializable.class) && !Serializable.class.isAssignableFrom(Serializable.class)) {
                    throw new UnsupportedOperationException(Serializable.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
                serializable = (Serializable) bundle.get("paymentMethod");
            }
            return new PaymentMethodsChangeFragmentArgs(serializable, bundle.containsKey("fromOrderFixing") ? bundle.getBoolean("fromOrderFixing") : false);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PaymentMethodsChangeFragmentArgs() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    public static final PaymentMethodsChangeFragmentArgs fromBundle(Bundle bundle) {
        return INSTANCE.a(bundle);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getFromOrderFixing() {
        return this.fromOrderFixing;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Serializable getPaymentMethod() {
        return this.paymentMethod;
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        if (Parcelable.class.isAssignableFrom(Serializable.class)) {
            bundle.putParcelable("paymentMethod", (Parcelable) this.paymentMethod);
        } else if (Serializable.class.isAssignableFrom(Serializable.class)) {
            bundle.putSerializable("paymentMethod", this.paymentMethod);
        }
        bundle.putBoolean("fromOrderFixing", this.fromOrderFixing);
        return bundle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentMethodsChangeFragmentArgs)) {
            return false;
        }
        PaymentMethodsChangeFragmentArgs paymentMethodsChangeFragmentArgs = (PaymentMethodsChangeFragmentArgs) other;
        return C4448t.a(this.paymentMethod, paymentMethodsChangeFragmentArgs.paymentMethod) && this.fromOrderFixing == paymentMethodsChangeFragmentArgs.fromOrderFixing;
    }

    public int hashCode() {
        Serializable serializable = this.paymentMethod;
        return ((serializable == null ? 0 : serializable.hashCode()) * 31) + Boolean.hashCode(this.fromOrderFixing);
    }

    public String toString() {
        return "PaymentMethodsChangeFragmentArgs(paymentMethod=" + this.paymentMethod + ", fromOrderFixing=" + this.fromOrderFixing + ")";
    }

    public PaymentMethodsChangeFragmentArgs(Serializable serializable, boolean z10) {
        this.paymentMethod = serializable;
        this.fromOrderFixing = z10;
    }

    public /* synthetic */ PaymentMethodsChangeFragmentArgs(Serializable serializable, boolean z10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : serializable, (i10 & 2) != 0 ? false : z10);
    }
}
