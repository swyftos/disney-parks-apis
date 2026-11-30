package com.disney.wdpro.photopasslib.gallery.ui.model;

import android.os.Parcel;
import java.util.Date;
import kn0.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\u000b*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/model/DateParceler;", "Lkn0/a;", "Ljava/util/Date;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "create", "(Landroid/os/Parcel;)Ljava/util/Date;", "", "flags", "", "write", "(Ljava/util/Date;Landroid/os/Parcel;I)V", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DateParceler implements a<Date> {
    public static final int $stable = 0;

    @NotNull
    public static final DateParceler INSTANCE = new DateParceler();

    private DateParceler() {
    }

    @NotNull
    public Date create(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        return new Date(parcel.readLong());
    }

    @NotNull
    public /* bridge */ Date[] newArray(int i) {
        return (Date[]) a.a.a(this, i);
    }

    public void write(@NotNull Date date, @NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeLong(date.getTime());
    }
}
