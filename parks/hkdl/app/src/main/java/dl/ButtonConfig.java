package dl;

import android.view.View;
import androidx.lifecycle.m0;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.views.HyperionButton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: dl.a, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u00158\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R(\u0010 \u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\f\u0010\u001f¨\u0006!"}, d2 = {"Ldl/a;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "title", "Lcom/disney/wdpro/support/views/HyperionButton$b;", "Lcom/disney/wdpro/support/views/HyperionButton$b;", "c", "()Lcom/disney/wdpro/support/views/HyperionButton$b;", "type", "Landroidx/lifecycle/m0;", "Landroidx/lifecycle/m0;", "isEnabled", "()Landroidx/lifecycle/m0;", "Lkotlin/Function1;", "Landroid/view/View;", C4Constants.LogDomain.DEFAULT, "Lkotlin/ExtensionFunctionType;", "d", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "onClick", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ButtonConfig {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String title;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final HyperionButton.b type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final m0<Boolean> isEnabled;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final Function1<View, Unit> onClick;

    public final Function1<View, Unit> a() {
        return this.onClick;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final HyperionButton.b getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ButtonConfig)) {
            return false;
        }
        ButtonConfig buttonConfig = (ButtonConfig) other;
        return Intrinsics.areEqual(this.title, buttonConfig.title) && this.type == buttonConfig.type && Intrinsics.areEqual(this.isEnabled, buttonConfig.isEnabled) && Intrinsics.areEqual(this.onClick, buttonConfig.onClick);
    }

    public int hashCode() {
        return (((((this.title.hashCode() * 31) + this.type.hashCode()) * 31) + this.isEnabled.hashCode()) * 31) + this.onClick.hashCode();
    }

    public String toString() {
        return "ButtonConfig(title=" + this.title + ", type=" + this.type + ", isEnabled=" + this.isEnabled + ", onClick=" + this.onClick + ")";
    }
}
