package com.disney.wdpro.family_and_friends_ui.util;

import android.content.Context;
import android.content.res.Resources;
import android.widget.ImageView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.ui.view.AlertDialogFragment;
import com.disney.wdpro.friendsservices.model.PersonName;
import com.disney.wdpro.friendsservices.model.dto.FriendDTO;
import com.disney.wdpro.profile_ui.utils.ProfileUtils;
import com.disney.wdpro.support.accessibility.d;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.MatchResult;
import p000kotlin.text.Regex;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007J\u0014\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007J:\u0010\r\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0007J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0005H\u0007J\u0010\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\bH\u0007J\"\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00052\u0006\u0010 \u001a\u00020\bH\u0007J \u0010!\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005H\u0007J\u0018\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005H\u0007J\u0018\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020*2\u0006\u0010\u001a\u001a\u00020\bH\u0007J\u0018\u0010+\u001a\u00020\u00052\u0006\u0010)\u001a\u00020*2\u0006\u0010,\u001a\u00020-H\u0007J\u0010\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u000200H\u0007J\u001a\u00101\u001a\u00020\u00052\u0006\u0010/\u001a\u0002002\b\u00102\u001a\u0004\u0018\u00010\u0005H\u0007J\u001a\u00103\u001a\u00020\u00052\u0006\u0010/\u001a\u0002002\b\u00102\u001a\u0004\u0018\u00010\u0005H\u0007J\u0010\u00104\u001a\u00020\u001c2\u0006\u00105\u001a\u000206H\u0007J\u0010\u00107\u001a\u00020\u001c2\u0006\u00105\u001a\u000206H\u0007J\u0014\u00108\u001a\u0004\u0018\u00010\u00052\b\u00109\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/util/FriendUtils;", "", "<init>", "()V", "ADULT_MINIMUM_AGE_STRING", "", "INFANT_AGE_STRING", "ADULT_MINIMUM_AGE", "", "CANNOT_HAVE_DISNEY_ACCOUNT_AGE", "ADULT_TICKET_AGE", "INFANT_AGE", "UNAVAILABLE_AGE", "getUserFullName", "personName", "Lcom/disney/wdpro/friendsservices/model/PersonName;", "friendDTO", "Lcom/disney/wdpro/friendsservices/model/dto/FriendDTO;", AlertDialogFragment.TITLE, "firstName", "middleName", "lastName", "suffix", "convertAgeToInt", "ageString", "convertAgeToString", "age", "loadAvatar", "", "imageView", "Landroid/widget/ImageView;", "avatarUrl", ComposeSessionReplayConstants.CSS.PLACEHOLDER, "calculateBirthdayFromAge", "currentBirthday", "dateFormat", "getCalendarFromDatePickerString", "Ljava/util/Calendar;", "date", "format", "getAgeText", "context", "Landroid/content/Context;", "getGuestFullNameForAccessibility", "uiFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "getEmailInvitationCaption", "res", "Landroid/content/res/Resources;", "getEmailHint", "guestName", "getSharePlansButtonText", "setMultipleErrorMessagesForFirstName", "field", "Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;", "setMultipleErrorMessagesForLastName", "getXidFromSelfLink", "selfLink", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFriendUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendUtils.kt\ncom/disney/wdpro/family_and_friends_ui/util/FriendUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,216:1\n774#2:217\n865#2,2:218\n*S KotlinDebug\n*F\n+ 1 FriendUtils.kt\ncom/disney/wdpro/family_and_friends_ui/util/FriendUtils\n*L\n76#1:217\n76#1:218,2\n*E\n"})
public final class FriendUtils {
    public static final int ADULT_MINIMUM_AGE = 18;

    @NotNull
    public static final String ADULT_MINIMUM_AGE_STRING = "18+";
    public static final int ADULT_TICKET_AGE = 10;
    public static final int CANNOT_HAVE_DISNEY_ACCOUNT_AGE = 13;
    public static final int INFANT_AGE = 0;

    @NotNull
    public static final String INFANT_AGE_STRING = "Infant";

    @NotNull
    public static final FriendUtils INSTANCE = new FriendUtils();
    public static final int UNAVAILABLE_AGE = -1;

    private FriendUtils() {
    }

    @JvmStatic
    @NotNull
    public static final String calculateBirthdayFromAge(@NotNull String age, @NotNull String currentBirthday, @NotNull String dateFormat) {
        Intrinsics.checkNotNullParameter(age, "age");
        Intrinsics.checkNotNullParameter(currentBirthday, "currentBirthday");
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(dateFormat, locale);
        Calendar calendar = Calendar.getInstance(locale);
        if (currentBirthday.length() != 0) {
            try {
                calendar.setTime(simpleDateFormat.parse(currentBirthday));
            } catch (ParseException unused) {
            }
        }
        calendar.set(1, Calendar.getInstance(Locale.US).get(1) - convertAgeToInt(age));
        String str = simpleDateFormat.format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @JvmStatic
    public static final int convertAgeToInt(@NotNull String ageString) {
        Intrinsics.checkNotNullParameter(ageString, "ageString");
        if (Intrinsics.areEqual(ageString, ADULT_MINIMUM_AGE_STRING)) {
            return 18;
        }
        if (Intrinsics.areEqual(ageString, INFANT_AGE_STRING)) {
            return 0;
        }
        Integer numValueOf = Integer.valueOf(ageString);
        Intrinsics.checkNotNullExpressionValue(numValueOf, "valueOf(...)");
        return numValueOf.intValue();
    }

    @JvmStatic
    @NotNull
    public static final String convertAgeToString(int age) {
        if (age >= 18) {
            return ADULT_MINIMUM_AGE_STRING;
        }
        return age == 0 ? INFANT_AGE_STRING : String.valueOf(age);
    }

    @JvmStatic
    @NotNull
    public static final String getAgeText(@NotNull Context context, int age) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (age >= 18) {
            return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, R.array.fnf_friend_item_age_18, new String[0]);
        }
        return age == 0 ? ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, R.array.fnf_friend_item_age_infant, new String[0]) : ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, R.array.fnf_friend_item_age, String.valueOf(age));
    }

    @JvmStatic
    @NotNull
    public static final Calendar getCalendarFromDatePickerString(@NotNull String date, @NotNull String format) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(format, "format");
        Locale locale = Locale.US;
        Calendar calendar = Calendar.getInstance(locale);
        try {
            calendar.setTime(new SimpleDateFormat(format, locale).parse(date));
        } catch (ParseException unused) {
        }
        Intrinsics.checkNotNullExpressionValue(calendar, "apply(...)");
        return calendar;
    }

    @JvmStatic
    @NotNull
    public static final String getEmailHint(@NotNull Resources res, @Nullable String guestName) {
        Intrinsics.checkNotNullParameter(res, "res");
        String[] stringArray = res.getStringArray(R.array.fnf_guest_invitation_email_hint_dynamic);
        if (guestName == null) {
            guestName = ProfileGlueTextUtilsKt.asProfileGlueText(res.getStringArray(R.array.fnf_guest), new String[0]);
        }
        return ProfileGlueTextUtilsKt.asProfileGlueText(stringArray, guestName);
    }

    @JvmStatic
    @NotNull
    public static final String getEmailInvitationCaption(@NotNull Resources res) {
        Intrinsics.checkNotNullParameter(res, "res");
        return ProfileGlueTextUtilsKt.asProfileGlueText(res.getStringArray(R.array.fnf_scan_a_code_acceptance_msg), new String[0]);
    }

    @JvmStatic
    @NotNull
    public static final String getGuestFullNameForAccessibility(@NotNull Context context, @NotNull UIFriend uiFriend) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uiFriend, "uiFriend");
        d dVar = new d(context);
        String title = uiFriend.getTitle();
        String[] stringArray = context.getResources().getStringArray(R.array.titles);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        String[] stringArray2 = context.getResources().getStringArray(R.array.accessibility_titles);
        Intrinsics.checkNotNullExpressionValue(stringArray2, "getStringArray(...)");
        dVar.f(ProfileUtils.getHomologousStringForAccessibility(title, stringArray, stringArray2));
        dVar.f(uiFriend.getFirstName());
        dVar.f(uiFriend.getMiddleName());
        dVar.f(uiFriend.getLastName());
        String suffix = uiFriend.getSuffix();
        String[] stringArray3 = context.getResources().getStringArray(R.array.suffix);
        Intrinsics.checkNotNullExpressionValue(stringArray3, "getStringArray(...)");
        String[] stringArray4 = context.getResources().getStringArray(R.array.accessibility_suffix);
        Intrinsics.checkNotNullExpressionValue(stringArray4, "getStringArray(...)");
        dVar.f(ProfileUtils.getHomologousStringForAccessibility(suffix, stringArray3, stringArray4));
        String strN = dVar.n();
        Intrinsics.checkNotNullExpressionValue(strN, "build(...)");
        return strN;
    }

    @JvmStatic
    @NotNull
    public static final String getSharePlansButtonText(@NotNull Resources res, @Nullable String guestName) {
        Intrinsics.checkNotNullParameter(res, "res");
        String[] stringArray = res.getStringArray(R.array.fnf_share_planning_with_dynamic);
        if (guestName == null) {
            guestName = ProfileGlueTextUtilsKt.asProfileGlueText(res.getStringArray(R.array.fnf_guest), new String[0]);
        }
        return ProfileGlueTextUtilsKt.asProfileGlueText(stringArray, guestName);
    }

    @JvmStatic
    @Nullable
    public static final String getUserFullName(@Nullable PersonName personName) {
        if (personName != null) {
            return getUserFullName(personName.getTitle(), personName.getFirstName(), personName.getMiddleName(), personName.getLastName(), personName.getSuffix());
        }
        return null;
    }

    @JvmStatic
    @Nullable
    public static final String getXidFromSelfLink(@Nullable String selfLink) {
        MatchResult matchResultFind$default;
        List<String> groupValues;
        if (selfLink == null || (matchResultFind$default = Regex.find$default(new Regex("guest/(.*?)/profile"), selfLink, 0, 2, null)) == null || (groupValues = matchResultFind$default.getGroupValues()) == null) {
            return null;
        }
        return groupValues.get(1);
    }

    @JvmStatic
    public static final void loadAvatar(@NotNull ImageView imageView, @Nullable String avatarUrl, int placeholder) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        StringExKt.loadInto(avatarUrl, imageView, placeholder);
    }

    @JvmStatic
    public static final void setMultipleErrorMessagesForFirstName(@NotNull AbstractFloatLabelTextField field) {
        Intrinsics.checkNotNullParameter(field, "field");
        com.disney.wdpro.support.input.validation.d dVar = new com.disney.wdpro.support.input.validation.d(field.getContext().getString(R.string.regex_name_min_char));
        dVar.setErrorMessage(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(field.getContext(), R.array.reg_first_name_min_char, new String[0]));
        field.addValidator(dVar);
        com.disney.wdpro.support.input.validation.d dVar2 = new com.disney.wdpro.support.input.validation.d(field.getContext().getString(R.string.regex_name));
        dVar2.setErrorMessage(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(field.getContext(), R.array.reg_first_name_invalid, new String[0]));
        field.addValidator(dVar2);
    }

    @JvmStatic
    public static final void setMultipleErrorMessagesForLastName(@NotNull AbstractFloatLabelTextField field) {
        Intrinsics.checkNotNullParameter(field, "field");
        com.disney.wdpro.support.input.validation.d dVar = new com.disney.wdpro.support.input.validation.d(field.getContext().getString(R.string.regex_name_min_char));
        dVar.setErrorMessage(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(field.getContext(), R.array.reg_last_name_min_char, new String[0]));
        field.addValidator(dVar);
        com.disney.wdpro.support.input.validation.d dVar2 = new com.disney.wdpro.support.input.validation.d(field.getContext().getString(R.string.regex_name));
        dVar2.setErrorMessage(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(field.getContext(), R.array.reg_last_name_invalid, new String[0]));
        field.addValidator(dVar2);
    }

    @JvmStatic
    @Nullable
    public static final String getUserFullName(@Nullable FriendDTO friendDTO) {
        if (friendDTO != null) {
            return getUserFullName(friendDTO.getTitle(), friendDTO.getFirstName(), friendDTO.getMiddleName(), friendDTO.getLastName(), friendDTO.getSuffix());
        }
        return null;
    }

    @JvmStatic
    @NotNull
    public static final String getUserFullName(@Nullable String title, @Nullable String firstName, @Nullable String middleName, @Nullable String lastName, @Nullable String suffix) {
        List listListOfNotNull = CollectionsKt.listOfNotNull(new String[]{title, firstName, middleName, lastName, suffix});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOfNotNull) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, Constants.WHITE_SPACE_STRING, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }
}
