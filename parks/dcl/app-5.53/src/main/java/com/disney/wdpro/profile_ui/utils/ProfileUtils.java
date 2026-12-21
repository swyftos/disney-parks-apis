package com.disney.wdpro.profile_ui.utils;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.disney.wdpro.profile_ui.R$array;
import com.disney.wdpro.profile_ui.R$string;
import com.disney.wdpro.service.model.ManagedGuestAffiliation;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Profile;
import com.google.common.base.Strings;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;

/* JADX INFO: compiled from: ProfileUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\f\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J5\u0010\u0019\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001d\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001d\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001e\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/ProfileUtils;", "", "<init>", "()V", "", "title", "firstName", "middleName", "lastName", "suffix", "Landroid/content/Context;", "context", "getUserFullName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)Ljava/lang/String;", "Lcom/disney/wdpro/service/model/Profile;", Guest.PROFILE, "(Lcom/disney/wdpro/service/model/Profile;Landroid/content/Context;)Ljava/lang/String;", "getUserFullNameWithMeTag", "Lcom/disney/wdpro/service/model/ManagedGuestAffiliation$ManagedGuestProfile;", "getManagedGuestFullName", "(Lcom/disney/wdpro/service/model/ManagedGuestAffiliation$ManagedGuestProfile;Landroid/content/Context;)Ljava/lang/String;", "field", "", "entriesArray", "accessibilityArray", "getHomologousStringForAccessibility", "(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "getTitleAccessibility", "(Ljava/lang/String;Landroid/content/Context;)Ljava/lang/String;", "getSuffixAccessibility", "getUserFullNameAccessibility", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nProfileUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileUtils.kt\ncom/disney/wdpro/profile_ui/utils/ProfileUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,307:1\n288#2,2:308\n107#3:310\n79#3,22:311\n1#4:333\n13309#5,2:334\n*S KotlinDebug\n*F\n+ 1 ProfileUtils.kt\ncom/disney/wdpro/profile_ui/utils/ProfileUtils\n*L\n80#1:308,2\n100#1:310\n100#1:311,22\n260#1:334,2\n*E\n"})
public final class ProfileUtils {
    public static final ProfileUtils INSTANCE = new ProfileUtils();

    private ProfileUtils() {
    }

    @JvmStatic
    public static final String getUserFullName(String title, String firstName, String middleName, String lastName, String suffix, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getResources().getString(R$string.profile_row_full_name);
        Intrinsics.checkNotNullExpressionValue(string, "context.resources.getStr…ng.profile_row_full_name)");
        String str = String.format(string, Arrays.copyOf(new Object[]{Strings.nullToEmpty(title), Strings.nullToEmpty(firstName), Strings.nullToEmpty(middleName), Strings.nullToEmpty(lastName), Strings.nullToEmpty(suffix)}, 5));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.compare(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        return new Regex("\\s+").replace(str.subSequence(i, length + 1).toString(), " ");
    }

    @JvmStatic
    public static final String getUserFullName(Profile profile, Context context) {
        Intrinsics.checkNotNullParameter(profile, Guest.PROFILE);
        Intrinsics.checkNotNullParameter(context, "context");
        PersonName name = profile.getName();
        Intrinsics.checkNotNull(name);
        return getUserFullName((String) name.getTitle().orNull(), (String) name.getFirstName().orNull(), (String) name.getMiddleName().orNull(), (String) name.getLastName().orNull(), (String) name.getSuffix().orNull(), context);
    }

    @JvmStatic
    public static final String getUserFullNameWithMeTag(Profile profile, Context context) {
        Intrinsics.checkNotNullParameter(profile, Guest.PROFILE);
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R$string.fullname_with_me_label, getUserFullName(profile, context));
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…llName(profile, context))");
        return string;
    }

    @JvmStatic
    public static final String getManagedGuestFullName(ManagedGuestAffiliation.ManagedGuestProfile profile, Context context) {
        Intrinsics.checkNotNullParameter(profile, Guest.PROFILE);
        Intrinsics.checkNotNullParameter(context, "context");
        ManagedGuestAffiliation.ManagedGuestProfileName managedGuestProfileName = profile.getManagedGuestProfileName();
        Intrinsics.checkNotNull(managedGuestProfileName);
        return getUserFullName(managedGuestProfileName.getTitle(), managedGuestProfileName.getFirstName(), managedGuestProfileName.getMiddleName(), managedGuestProfileName.getLastName(), managedGuestProfileName.getSuffix(), context);
    }

    @JvmStatic
    public static final String getHomologousStringForAccessibility(String field, String[] entriesArray, String[] accessibilityArray) {
        String str;
        Intrinsics.checkNotNullParameter(entriesArray, "entriesArray");
        Intrinsics.checkNotNullParameter(accessibilityArray, "accessibilityArray");
        Integer numValueOf = Integer.valueOf(ArraysKt.indexOf(entriesArray, field));
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        return (numValueOf == null || (str = accessibilityArray[numValueOf.intValue()]) == null) ? "" : str;
    }

    @JvmStatic
    public static final String getTitleAccessibility(String title, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String[] stringArray = context.getResources().getStringArray(R$array.titles);
        Intrinsics.checkNotNullExpressionValue(stringArray, "context.resources.getStringArray(R.array.titles)");
        String[] stringArray2 = context.getResources().getStringArray(R$array.accessibility_titles);
        Intrinsics.checkNotNullExpressionValue(stringArray2, "context.resources.getStr…ray.accessibility_titles)");
        return getHomologousStringForAccessibility(title, stringArray, stringArray2);
    }

    @JvmStatic
    public static final String getSuffixAccessibility(String suffix, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String[] stringArray = context.getResources().getStringArray(R$array.suffix);
        Intrinsics.checkNotNullExpressionValue(stringArray, "context.resources.getStringArray(R.array.suffix)");
        String[] stringArray2 = context.getResources().getStringArray(R$array.accessibility_suffix);
        Intrinsics.checkNotNullExpressionValue(stringArray2, "context.resources.getStr…ray.accessibility_suffix)");
        return getHomologousStringForAccessibility(suffix, stringArray, stringArray2);
    }

    @JvmStatic
    public static final String getUserFullNameAccessibility(Profile profile, Context context) {
        Intrinsics.checkNotNullParameter(profile, Guest.PROFILE);
        Intrinsics.checkNotNullParameter(context, "context");
        PersonName name = profile.getName();
        Intrinsics.checkNotNull(name);
        return getUserFullName(getTitleAccessibility((String) name.getTitle().orNull(), context), (String) name.getFirstName().orNull(), (String) name.getMiddleName().orNull(), (String) name.getLastName().orNull(), getSuffixAccessibility((String) name.getSuffix().orNull(), context), context);
    }
}
