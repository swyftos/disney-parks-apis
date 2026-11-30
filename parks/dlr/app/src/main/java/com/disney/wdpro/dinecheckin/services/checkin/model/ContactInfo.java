package com.disney.wdpro.dinecheckin.services.checkin.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/ContactInfo;", "Ljava/io/Serializable;", CheckInServiceConstantsKt.PROPERTY_PHONE_NUMBER, "", CheckInServiceConstantsKt.PROPERTY_PHONE_NUMBER_FORMATTED, CheckInServiceConstantsKt.PROPERTY_SWID, CheckInServiceConstantsKt.PROPERTY_US_PHONE_NUMBER, "", CheckInServiceConstantsKt.PROPERTY_SEND_TEXT_MESSAGE, CheckInServiceConstantsKt.PROPERTY_FIRST_NAME, CheckInServiceConstantsKt.PROPERTY_LAST_NAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getPhoneNumber", "()Ljava/lang/String;", "getFormattedPhoneNumber", "getSwid", "getUsPhoneNumber", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSendTextMessage", "getFirstName", "getLastName", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ContactInfo implements Serializable {
    public static final int $stable = 0;

    @Nullable
    private final String firstName;

    @NotNull
    private final String formattedPhoneNumber;

    @Nullable
    private final String lastName;

    @NotNull
    private final String phoneNumber;

    @Nullable
    private final Boolean sendTextMessage;

    @NotNull
    private final String swid;

    @Nullable
    private final Boolean usPhoneNumber;

    public ContactInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str4, @Nullable String str5) {
        Intrinsics.checkNotNullParameter(str, CheckInServiceConstantsKt.PROPERTY_PHONE_NUMBER);
        Intrinsics.checkNotNullParameter(str2, CheckInServiceConstantsKt.PROPERTY_PHONE_NUMBER_FORMATTED);
        Intrinsics.checkNotNullParameter(str3, CheckInServiceConstantsKt.PROPERTY_SWID);
        this.phoneNumber = str;
        this.formattedPhoneNumber = str2;
        this.swid = str3;
        this.usPhoneNumber = bool;
        this.sendTextMessage = bool2;
        this.firstName = str4;
        this.lastName = str5;
    }

    @Nullable
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    public final String getFormattedPhoneNumber() {
        return this.formattedPhoneNumber;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    @NotNull
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    @Nullable
    public final Boolean getSendTextMessage() {
        return this.sendTextMessage;
    }

    @NotNull
    public final String getSwid() {
        return this.swid;
    }

    @Nullable
    public final Boolean getUsPhoneNumber() {
        return this.usPhoneNumber;
    }

    public /* synthetic */ ContactInfo(String str, String str2, String str3, Boolean bool, Boolean bool2, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? Boolean.FALSE : bool, (i & 16) != 0 ? Boolean.FALSE : bool2, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5);
    }
}
