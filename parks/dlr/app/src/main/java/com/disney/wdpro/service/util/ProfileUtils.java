package com.disney.wdpro.service.util;

import java.time.LocalDate;
import java.time.Period;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0007J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/service/util/ProfileUtils;", "", "<init>", "()V", "BIRTH_DATE_FORMAT", "", "calculateAge", "", "dateOfBirth", "calDateOfBirth", "Ljava/util/Calendar;", "Ljava/time/LocalDate;", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileUtils {

    @NotNull
    public static final String BIRTH_DATE_FORMAT = "yyyy-MM-dd";

    @NotNull
    public static final ProfileUtils INSTANCE = new ProfileUtils();

    private ProfileUtils() {
    }

    @JvmStatic
    public static final int calculateAge(@Nullable String dateOfBirth) {
        try {
            ProfileUtils profileUtils = INSTANCE;
            LocalDate localDate = LocalDate.parse(dateOfBirth);
            Intrinsics.checkNotNullExpressionValue(localDate, "parse(...)");
            return profileUtils.calculateAge(localDate);
        } catch (RuntimeException unused) {
            return 0;
        }
    }

    public final int calculateAge(@Nullable Calendar calDateOfBirth) {
        if (calDateOfBirth == null) {
            return 0;
        }
        ProfileUtils profileUtils = INSTANCE;
        LocalDate localDateOf = LocalDate.of(calDateOfBirth.get(1), calDateOfBirth.get(2) + 1, calDateOfBirth.get(5));
        Intrinsics.checkNotNullExpressionValue(localDateOf, "of(...)");
        return profileUtils.calculateAge(localDateOf);
    }

    public final int calculateAge(@NotNull LocalDate dateOfBirth) {
        Intrinsics.checkNotNullParameter(dateOfBirth, "dateOfBirth");
        return Period.between(dateOfBirth, LocalDate.now()).getYears();
    }
}
