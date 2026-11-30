package com.disney.wdpro.dine.mvvm.common.adapter.reservation;

import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\f\u001a\u0004\b\u000f\u0010\u000e\"\u0004\b\u0010\u0010\u0011R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0011R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0014\u0010\u000e\"\u0004\b\u0015\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", PassesResourceConstants.AffiliationConstants.NAME, "email", "countryCode", "phoneNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "getEmail", "setEmail", "(Ljava/lang/String;)V", "getCountryCode", "setCountryCode", "getPhoneNumber", "setPhoneNumber", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReservationContactRecyclerModel implements g {

    @Nullable
    private String countryCode;

    @Nullable
    private String email;

    @NotNull
    private final String name;

    @Nullable
    private String phoneNumber;

    public ReservationContactRecyclerModel(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str, PassesResourceConstants.AffiliationConstants.NAME);
        this.name = str;
        this.email = str2;
        this.countryCode = str3;
        this.phoneNumber = str4;
    }

    @Nullable
    public final String getCountryCode() {
        return this.countryCode;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public int getViewType() {
        return 103;
    }

    public final void setCountryCode(@Nullable String str) {
        this.countryCode = str;
    }

    public final void setEmail(@Nullable String str) {
        this.email = str;
    }

    public final void setPhoneNumber(@Nullable String str) {
        this.phoneNumber = str;
    }
}
