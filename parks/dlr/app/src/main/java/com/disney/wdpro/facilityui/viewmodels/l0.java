package com.disney.wdpro.facilityui.viewmodels;

import com.disney.wdpro.facility.model.CategoryListItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import org.apache.tika.metadata.OfficeOpenXMLExtended;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000f0\u000bH&¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u000eJ\u0013\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b¢\u0006\u0004\b\u0014\u0010\u000eJ\u0013\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b¢\u0006\u0004\b\u0016\u0010\u000eJ!\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00180\u00170\u000bH&¢\u0006\u0004\b\u0019\u0010\u000eJ\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000bH&¢\u0006\u0004\b\u001b\u0010\u000eJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000bH&¢\u0006\u0004\b\u001d\u0010\u000eJ\u0017\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u000bH&¢\u0006\u0004\b\u001f\u0010\u000eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001eH&¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0011\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b&\u0010'R \u0010)\u001a\b\u0012\u0004\u0012\u00020\u00130(8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R \u0010.\u001a\b\u0012\u0004\u0012\u00020\u00150-8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101¨\u00062"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/l0;", "Landroidx/lifecycle/r1;", "<init>", "()V", "Lro/x;", "item", "", "index", "", "A", "(Lro/x;I)V", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "s", "()Landroidx/lifecycle/m0;", "", "u", "Lcom/disney/wdpro/facilityui/event/e;", "r", "Lcom/disney/wdpro/facilityui/event/i;", "F", "Lcom/disney/wdpro/facilityui/event/g;", "B", "Lkotlin/Pair;", "Lro/q;", "t", "Ljava/lang/Void;", "C", "Lcom/disney/wdpro/facilityui/viewmodels/e2;", "D", "", "E", "z", "()Ljava/lang/Boolean;", "Lcom/disney/wdpro/facilityui/util/s;", "v", "()Lcom/disney/wdpro/facilityui/util/s;", "", OfficeOpenXMLExtended.WORD_PROCESSING_PREFIX, "()Ljava/lang/String;", "Landroidx/lifecycle/p0;", "waitTimes", "Landroidx/lifecycle/p0;", "y", "()Landroidx/lifecycle/p0;", "Landroidx/lifecycle/r0;", "schedules", "Landroidx/lifecycle/r0;", "x", "()Landroidx/lifecycle/r0;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class l0 extends androidx.lifecycle.r1 {

    @NotNull
    private final androidx.lifecycle.p0<com.disney.wdpro.facilityui.event.i> waitTimes = new androidx.lifecycle.p0<>();

    @NotNull
    private final androidx.lifecycle.r0<com.disney.wdpro.facilityui.event.g> schedules = new androidx.lifecycle.r0<>();

    public abstract void A(@NotNull ro.x item, int index);

    @NotNull
    public final androidx.lifecycle.m0<com.disney.wdpro.facilityui.event.g> B() {
        return this.schedules;
    }

    @NotNull
    public abstract androidx.lifecycle.m0<Void> C();

    @NotNull
    public abstract androidx.lifecycle.m0<ListError> D();

    @Nullable
    public abstract androidx.lifecycle.m0<Boolean> E();

    @NotNull
    public final androidx.lifecycle.m0<com.disney.wdpro.facilityui.event.i> F() {
        return this.waitTimes;
    }

    @NotNull
    public androidx.lifecycle.m0<com.disney.wdpro.facilityui.event.e> r() {
        return new androidx.lifecycle.r0();
    }

    @NotNull
    public abstract androidx.lifecycle.m0<CategoryListItem> s();

    @NotNull
    public abstract androidx.lifecycle.m0<Pair<ro.x, ro.q>> t();

    @NotNull
    public abstract androidx.lifecycle.m0<List<ro.x>> u();

    @NotNull
    public com.disney.wdpro.facilityui.util.s v() {
        return com.disney.wdpro.facilityui.util.s.SHOWN;
    }

    @Nullable
    public String w() {
        return null;
    }

    @NotNull
    protected final androidx.lifecycle.r0<com.disney.wdpro.facilityui.event.g> x() {
        return this.schedules;
    }

    @NotNull
    protected final androidx.lifecycle.p0<com.disney.wdpro.facilityui.event.i> y() {
        return this.waitTimes;
    }

    @Nullable
    public abstract Boolean z();
}
