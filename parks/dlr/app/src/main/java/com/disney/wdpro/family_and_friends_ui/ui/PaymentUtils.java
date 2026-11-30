package com.disney.wdpro.family_and_friends_ui.ui;

import com.disney.wdpro.friendsservices.model.AccessClassificationType;
import com.disney.wdpro.friendsservices.model.Friend;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0007J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0007J\u0012\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\bH\u0007J\u0012\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/PaymentUtils;", "", "<init>", "()V", "PIN_LENGTH", "", "PIN_RESET_MINIMUM_AGE", "PATTERN_PIN_SEQUENTIAL_DIGITS", "", "PATTERN_PIN_REPEATED_DIGITS", "getEligibleFamilyListForPINReset", "", "Lcom/disney/wdpro/friendsservices/model/Friend;", "family", "isValidConfirmationPIN", "", "pin", "pinConfirmation", "isSequentialPIN", "isRepeatedPIN", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentUtils.kt\ncom/disney/wdpro/family_and_friends_ui/ui/PaymentUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n774#2:71\n865#2,2:72\n*S KotlinDebug\n*F\n+ 1 PaymentUtils.kt\ncom/disney/wdpro/family_and_friends_ui/ui/PaymentUtils\n*L\n33#1:71\n33#1:72,2\n*E\n"})
public final class PaymentUtils {

    @NotNull
    public static final PaymentUtils INSTANCE = new PaymentUtils();

    @NotNull
    private static final String PATTERN_PIN_REPEATED_DIGITS = "([0-9])\\1{2,}";

    @NotNull
    private static final String PATTERN_PIN_SEQUENTIAL_DIGITS = "^0(123|987)|1(234|098)|2(345|109)|3(456|210)|4(567|321)|5(678|432)|6(789|543)|7(890|654)|8(901|765)|9(012|876)$";
    public static final int PIN_LENGTH = 4;
    private static final int PIN_RESET_MINIMUM_AGE = 10;

    private PaymentUtils() {
    }

    @JvmStatic
    @NotNull
    public static final List<Friend> getEligibleFamilyListForPINReset(@Nullable List<? extends Friend> family) {
        if (family == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : family) {
            Friend friend = (Friend) obj;
            if (friend.isManaged() && AccessClassificationType.PLAN_MANAGE_VIEW_ALL == friend.getAccessClassificationTo() && friend.calculateAge() >= 10) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final boolean isRepeatedPIN(@Nullable String pin) {
        return (pin == null || pin.length() == 0 || !Pattern.compile(PATTERN_PIN_REPEATED_DIGITS).matcher(pin).find()) ? false : true;
    }

    @JvmStatic
    public static final boolean isSequentialPIN(@Nullable String pin) {
        return (pin == null || pin.length() == 0 || !Pattern.compile(PATTERN_PIN_SEQUENTIAL_DIGITS).matcher(pin).find()) ? false : true;
    }

    @JvmStatic
    public static final boolean isValidConfirmationPIN(@NotNull String pin, @NotNull String pinConfirmation) {
        Intrinsics.checkNotNullParameter(pin, "pin");
        Intrinsics.checkNotNullParameter(pinConfirmation, "pinConfirmation");
        return pin.length() > 0 && pinConfirmation.length() > 0 && Intrinsics.areEqual(pin, pinConfirmation);
    }
}
