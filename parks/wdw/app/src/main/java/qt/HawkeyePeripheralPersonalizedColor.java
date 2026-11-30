package qt;

import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.dine.mvvm.common.adapter.DineAdapterConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: qt.h, reason: from toString */
/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001b\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001d\u0010\u0012R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u001e\u0010\u0012R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u001f\u0010\u0012R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b \u0010\u0012¨\u0006!"}, d2 = {"Lqt/h;", "", "", "red_0", "green_0", "blue_0", "red_1", "green_1", "blue_1", "red_2", "green_2", "blue_2", "<init>", "(IIIIIIIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "g", "d", "a", "h", "e", "b", "i", "f", "c", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyePeripheralPersonalizedColor {
    private final int blue_0;
    private final int blue_1;
    private final int blue_2;
    private final int green_0;
    private final int green_1;
    private final int green_2;
    private final int red_0;
    private final int red_1;
    private final int red_2;

    public HawkeyePeripheralPersonalizedColor() {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, DineAdapterConstants.CHECK_IN_ERROR_TYPE, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getBlue_0() {
        return this.blue_0;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getBlue_1() {
        return this.blue_1;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getBlue_2() {
        return this.blue_2;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getGreen_0() {
        return this.green_0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getGreen_1() {
        return this.green_1;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyePeripheralPersonalizedColor)) {
            return false;
        }
        HawkeyePeripheralPersonalizedColor hawkeyePeripheralPersonalizedColor = (HawkeyePeripheralPersonalizedColor) other;
        return this.red_0 == hawkeyePeripheralPersonalizedColor.red_0 && this.green_0 == hawkeyePeripheralPersonalizedColor.green_0 && this.blue_0 == hawkeyePeripheralPersonalizedColor.blue_0 && this.red_1 == hawkeyePeripheralPersonalizedColor.red_1 && this.green_1 == hawkeyePeripheralPersonalizedColor.green_1 && this.blue_1 == hawkeyePeripheralPersonalizedColor.blue_1 && this.red_2 == hawkeyePeripheralPersonalizedColor.red_2 && this.green_2 == hawkeyePeripheralPersonalizedColor.green_2 && this.blue_2 == hawkeyePeripheralPersonalizedColor.blue_2;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getGreen_2() {
        return this.green_2;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getRed_0() {
        return this.red_0;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getRed_1() {
        return this.red_1;
    }

    public int hashCode() {
        return (((((((((((((((Integer.hashCode(this.red_0) * 31) + Integer.hashCode(this.green_0)) * 31) + Integer.hashCode(this.blue_0)) * 31) + Integer.hashCode(this.red_1)) * 31) + Integer.hashCode(this.green_1)) * 31) + Integer.hashCode(this.blue_1)) * 31) + Integer.hashCode(this.red_2)) * 31) + Integer.hashCode(this.green_2)) * 31) + Integer.hashCode(this.blue_2);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getRed_2() {
        return this.red_2;
    }

    @NotNull
    public String toString() {
        return "HawkeyePeripheralPersonalizedColor(red_0=" + this.red_0 + ", green_0=" + this.green_0 + ", blue_0=" + this.blue_0 + ", red_1=" + this.red_1 + ", green_1=" + this.green_1 + ", blue_1=" + this.blue_1 + ", red_2=" + this.red_2 + ", green_2=" + this.green_2 + ", blue_2=" + this.blue_2 + ")";
    }

    public HawkeyePeripheralPersonalizedColor(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.red_0 = i;
        this.green_0 = i2;
        this.blue_0 = i3;
        this.red_1 = i4;
        this.green_1 = i5;
        this.blue_1 = i6;
        this.red_2 = i7;
        this.green_2 = i8;
        this.blue_2 = i9;
    }

    public /* synthetic */ HawkeyePeripheralPersonalizedColor(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0 : i, (i10 & 2) != 0 ? 0 : i2, (i10 & 4) != 0 ? 0 : i3, (i10 & 8) != 0 ? 0 : i4, (i10 & 16) != 0 ? 0 : i5, (i10 & 32) != 0 ? 0 : i6, (i10 & 64) != 0 ? 0 : i7, (i10 & RecyclerViewConstants.SELECT_ALL_CHECKBOX_ITEM) != 0 ? 0 : i8, (i10 & 256) != 0 ? 0 : i9);
    }
}
