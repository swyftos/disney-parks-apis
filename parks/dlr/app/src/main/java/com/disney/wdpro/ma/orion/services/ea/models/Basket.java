package com.disney.wdpro.ma.orion.services.ea.models;

import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/Basket;", "", "id", "", "expirationDateTime", "Ljava/time/LocalDateTime;", "<init>", "(Ljava/lang/String;Ljava/time/LocalDateTime;)V", "getId", "()Ljava/lang/String;", "getExpirationDateTime", "()Ljava/time/LocalDateTime;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Basket {

    @NotNull
    private final LocalDateTime expirationDateTime;

    @NotNull
    private final String id;

    public Basket(@NotNull String str, @NotNull LocalDateTime localDateTime) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(localDateTime, "expirationDateTime");
        this.id = str;
        this.expirationDateTime = localDateTime;
    }

    public static /* synthetic */ Basket copy$default(Basket basket, String str, LocalDateTime localDateTime, int i, Object obj) {
        if ((i & 1) != 0) {
            str = basket.id;
        }
        if ((i & 2) != 0) {
            localDateTime = basket.expirationDateTime;
        }
        return basket.copy(str, localDateTime);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDateTime getExpirationDateTime() {
        return this.expirationDateTime;
    }

    @NotNull
    public final Basket copy(@NotNull String id, @NotNull LocalDateTime expirationDateTime) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(expirationDateTime, "expirationDateTime");
        return new Basket(id, expirationDateTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Basket)) {
            return false;
        }
        Basket basket = (Basket) other;
        return Intrinsics.areEqual(this.id, basket.id) && Intrinsics.areEqual(this.expirationDateTime, basket.expirationDateTime);
    }

    @NotNull
    public final LocalDateTime getExpirationDateTime() {
        return this.expirationDateTime;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + this.expirationDateTime.hashCode();
    }

    @NotNull
    public String toString() {
        return "Basket(id=" + this.id + ", expirationDateTime=" + this.expirationDateTime + ")";
    }
}
