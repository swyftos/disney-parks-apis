package com.disney.wdpro.facilityui.maps.provider;

import com.disney.wdpro.midichlorian.annotations.UIEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u000bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\"\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/provider/m;", "", "Lro/x;", "finderItem", "Lcom/disney/wdpro/facilityui/maps/provider/m$a;", "b", "(Lro/x;)Lcom/disney/wdpro/facilityui/maps/provider/m$a;", "", "latitude", "longitude", "", "a", "(DDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface m {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/provider/m$a;", "", "", "travelTimeInMinutes", "<init>", "(Ljava/lang/Long;)V", "", "b", "()Z", "Ljava/lang/Long;", "a", "()Ljava/lang/Long;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {

        @Nullable
        private final Long travelTimeInMinutes;

        public a(@Nullable Long l) {
            this.travelTimeInMinutes = l;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Long getTravelTimeInMinutes() {
            return this.travelTimeInMinutes;
        }

        public final boolean b() {
            return this.travelTimeInMinutes != null;
        }
    }

    static /* synthetic */ Object c(m mVar, double d, double d2, Continuation<? super Long> continuation) {
        return null;
    }

    @Nullable
    default Object a(double d, double d2, @NotNull Continuation<? super Long> continuation) {
        return c(this, d, d2, continuation);
    }

    @UIEvent
    @NotNull
    a b(@NotNull x finderItem);
}
