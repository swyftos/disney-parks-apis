package nz;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import au.x;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStory;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001bJ\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0011\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0010J'\u0010\u0012\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lnz/h;", "Landroidx/lifecycle/r1;", "", "id", "", "E", "(Ljava/lang/String;)V", "Lau/x;", "finderItem", "J", "(Lau/x;)V", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStory;", "model", "", "step", "G", "(Lau/x;Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStory;I)V", "H", "I", "Lto/b;", "Lnz/h$a;", "mediaStoryEventMutableLiveData", "Lto/b;", "Landroidx/lifecycle/m0;", "F", "()Landroidx/lifecycle/m0;", "mediaStoryEvents", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class h extends r1 {
    private final to.b<a> mediaStoryEventMutableLiveData;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lnz/h$a;", "", "<init>", "()V", "a", "Lnz/h$a$a;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {

        /* JADX INFO: renamed from: nz.h$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lnz/h$a$a;", "Lnz/h$a;", "Lau/x;", "finderItem", "Lau/x;", "a", "()Lau/x;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class C0060a extends a {
            private final x finderItem;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final x getFinderItem() {
                return this.finderItem;
            }
        }

        private a() {
        }
    }

    public final void E(String id) {
        throw null;
    }

    public final m0<a> F() {
        return this.mediaStoryEventMutableLiveData;
    }

    public final void G(x finderItem, LocationMediaStory model, int step) {
        Intrinsics.checkNotNullParameter(model, "model");
        throw null;
    }

    public final void H(x finderItem, LocationMediaStory model, int step) {
        Intrinsics.checkNotNullParameter(model, "model");
        throw null;
    }

    public final void I(x finderItem, LocationMediaStory model, int step) {
        Intrinsics.checkNotNullParameter(model, "model");
        throw null;
    }

    public final void J(x finderItem) {
        throw null;
    }
}
