package com.disney.wdpro.profile_ui.utils;

import android.content.Context;
import android.text.Html;
import android.text.SpannableString;
import android.text.SpannedString;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.widget.TextView;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.model.adapter_items.MembershipsAndPassesItem;
import com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment;
import com.disney.wdpro.profile_ui.ui.style.ClickableSpanNoUnderline;
import com.disney.wdpro.profile_ui.ui.style.URLSpanNoUnderline;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.ManagedGuestAffiliation;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.Subscription;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.disney.wdpro.support.accessibility.DisneyCheckBox;
import com.disney.wdpro.support.util.e0;
import com.google.common.base.y;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u001a\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J$\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J*\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0019H\u0007JB\u0010\u001a\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0018\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0018\u0010\u001a\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0018\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0018\u0010\"\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0018\u0010#\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020$2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010%\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u001c\u0010&\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010\u000f2\u0006\u0010)\u001a\u00020*H\u0007J\u0018\u0010+\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010,\u001a\u00020-H\u0007J3\u0010.\u001a\u00020\u000f2\b\u0010/\u001a\u0004\u0018\u00010\u000f2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000f012\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000f01H\u0007¢\u0006\u0002\u00103J\u001a\u00104\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u001a\u00105\u001a\u00020\u000f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0018\u00106\u001a\u00020\u000f2\u0006\u00107\u001a\u00020!2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0018\u00106\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u001c\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;2\b\u0010<\u001a\u0004\u0018\u00010=H\u0007J\u001a\u0010>\u001a\u00020\t2\u0006\u0010?\u001a\u00020\u000b2\b\u0010@\u001a\u0004\u0018\u00010;H\u0007J\u001a\u0010>\u001a\u00020\t2\u0006\u0010?\u001a\u00020A2\b\u0010@\u001a\u0004\u0018\u00010;H\u0007J\u0018\u0010B\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010@\u001a\u00020;H\u0002¨\u0006C"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/ProfileUtils;", "", "<init>", "()V", "mergeAddresses", "Lcom/disney/wdpro/service/model/Address;", "formAddress", "validatedAddress", "removeUnderlines", "", "textView", "Landroid/widget/TextView;", "getResourceIdentifier", "", "resourceId", "", "context", "Landroid/content/Context;", "resourceType", "getMarketingUserSelection", "", "", ProfileBaseFragment.PROFILE_ARG, "Lcom/disney/wdpro/service/model/Profile;", "marketingCodes", "", "getUserFullName", "title", "firstName", "middleName", "lastName", "suffix", "minimumProfile", "Lcom/disney/wdpro/service/model/UserMinimumProfile;", "getUserFullNameWithMeTag", "getManagedGuestFullName", "Lcom/disney/wdpro/service/model/ManagedGuestAffiliation$ManagedGuestProfile;", "initializeHomePhone", "parseDateFromString", "Ljava/util/Date;", "dateString", "format", "Ljava/text/DateFormat;", "getUserFullNameForAccessibility", "item", "Lcom/disney/wdpro/profile_ui/model/adapter_items/MembershipsAndPassesItem;", "getHomologousStringForAccessibility", "field", "entriesArray", "", "accessibilityArray", "(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "getTitleAccessibility", "getSuffixAccessibility", "getUserFullNameAccessibility", "userMinimumProfile", "fixURLSpans", "Landroid/text/SpannableString;", "text", "", "listener", "Lcom/disney/wdpro/profile_ui/ui/style/ClickableSpanNoUnderline$OnURLClickListener;", "setContentDescriptionToClickableSpan", "view", "contentDescription", "Lcom/disney/wdpro/support/accessibility/DisneyCheckBox;", "getHyperlinkAnnouncementAccessibility", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProfileUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileUtils.kt\ncom/disney/wdpro/profile_ui/utils/ProfileUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,307:1\n295#2,2:308\n106#3:310\n78#3,22:311\n1#4:333\n13805#5,2:334\n*S KotlinDebug\n*F\n+ 1 ProfileUtils.kt\ncom/disney/wdpro/profile_ui/utils/ProfileUtils\n*L\n80#1:308,2\n100#1:310\n100#1:311,22\n260#1:334,2\n*E\n"})
public final class ProfileUtils {

    @NotNull
    public static final ProfileUtils INSTANCE = new ProfileUtils();

    private ProfileUtils() {
    }

    @JvmStatic
    @NotNull
    public static final SpannableString fixURLSpans(@Nullable CharSequence text, @Nullable ClickableSpanNoUnderline.OnURLClickListener listener) {
        if (text == null || text.length() == 0) {
            return new SpannableString("");
        }
        SpannableString spannableString = new SpannableString(text);
        URLSpan[] uRLSpanArr = (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class);
        if (uRLSpanArr != null) {
            for (URLSpan uRLSpan : uRLSpanArr) {
                int spanStart = spannableString.getSpanStart(uRLSpan);
                int spanEnd = spannableString.getSpanEnd(uRLSpan);
                spannableString.removeSpan(uRLSpan);
                String url = uRLSpan.getURL();
                Intrinsics.checkNotNullExpressionValue(url, "getURL(...)");
                spannableString.setSpan(new ClickableSpanNoUnderline(url, listener), spanStart, spanEnd, 33);
            }
        }
        return spannableString;
    }

    @JvmStatic
    @NotNull
    public static final String getHomologousStringForAccessibility(@Nullable String field, @NotNull String[] entriesArray, @NotNull String[] accessibilityArray) {
        String str;
        Intrinsics.checkNotNullParameter(entriesArray, "entriesArray");
        Intrinsics.checkNotNullParameter(accessibilityArray, "accessibilityArray");
        Integer numValueOf = Integer.valueOf(ArraysKt.indexOf(entriesArray, field));
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        return (numValueOf == null || (str = accessibilityArray[numValueOf.intValue()]) == null) ? "" : str;
    }

    private final String getHyperlinkAnnouncementAccessibility(Context context, CharSequence contentDescription) {
        Intrinsics.checkNotNull(contentDescription, "null cannot be cast to non-null type kotlin.String");
        String string = context.getString(R.string.accessibility_html_link_regex);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Regex regex = new Regex(string);
        String string2 = context.getString(R.string.accessibility_announce_hyperlink);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return regex.replace((String) contentDescription, string2);
    }

    @JvmStatic
    @NotNull
    public static final String getManagedGuestFullName(@NotNull ManagedGuestAffiliation.ManagedGuestProfile profile, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(profile, ProfileBaseFragment.PROFILE_ARG);
        Intrinsics.checkNotNullParameter(context, "context");
        ManagedGuestAffiliation.ManagedGuestProfileName managedGuestProfileName = profile.getManagedGuestProfileName();
        Intrinsics.checkNotNull(managedGuestProfileName);
        return getUserFullName(managedGuestProfileName.getTitle(), managedGuestProfileName.getFirstName(), managedGuestProfileName.getMiddleName(), managedGuestProfileName.getLastName(), managedGuestProfileName.getSuffix(), context);
    }

    @JvmStatic
    @NotNull
    public static final Map<String, Boolean> getMarketingUserSelection(@NotNull Profile profile, @NotNull List<String> marketingCodes) {
        Object next;
        Intrinsics.checkNotNullParameter(profile, ProfileBaseFragment.PROFILE_ARG);
        Intrinsics.checkNotNullParameter(marketingCodes, "marketingCodes");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : marketingCodes) {
            Iterator it = profile.getSubscriptions().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!StringsKt.equals(((Subscription) next).getCode(), str, true));
            Subscription subscription = (Subscription) next;
            if (subscription != null) {
                linkedHashMap.put(str, Boolean.valueOf(subscription.isSubscribed()));
            } else {
                linkedHashMap.put(str, Boolean.FALSE);
            }
        }
        return linkedHashMap;
    }

    @JvmStatic
    public static final int getResourceIdentifier(@Nullable String resourceId, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getResourceIdentifier(resourceId, "id", context);
    }

    @JvmStatic
    @NotNull
    public static final String getSuffixAccessibility(@Nullable String suffix, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String[] stringArray = context.getResources().getStringArray(R.array.suffix);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        String[] stringArray2 = context.getResources().getStringArray(R.array.accessibility_suffix);
        Intrinsics.checkNotNullExpressionValue(stringArray2, "getStringArray(...)");
        return getHomologousStringForAccessibility(suffix, stringArray, stringArray2);
    }

    @JvmStatic
    @NotNull
    public static final String getTitleAccessibility(@Nullable String title, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String[] stringArray = context.getResources().getStringArray(R.array.titles);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        String[] stringArray2 = context.getResources().getStringArray(R.array.accessibility_titles);
        Intrinsics.checkNotNullExpressionValue(stringArray2, "getStringArray(...)");
        return getHomologousStringForAccessibility(title, stringArray, stringArray2);
    }

    @JvmStatic
    @NotNull
    public static final String getUserFullName(@Nullable String title, @Nullable String firstName, @Nullable String middleName, @Nullable String lastName, @Nullable String suffix, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getResources().getString(R.string.profile_row_full_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{y.e(title), y.e(firstName), y.e(middleName), y.e(lastName), y.e(suffix)}, 5));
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
        return new Regex("\\s+").replace(str.subSequence(i, length + 1).toString(), Constants.WHITE_SPACE_STRING);
    }

    @JvmStatic
    @NotNull
    public static final String getUserFullNameAccessibility(@NotNull UserMinimumProfile userMinimumProfile, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(userMinimumProfile, "userMinimumProfile");
        Intrinsics.checkNotNullParameter(context, "context");
        return getUserFullName(getTitleAccessibility(userMinimumProfile.getTitle(), context), userMinimumProfile.getFirstName(), userMinimumProfile.getMiddleName(), userMinimumProfile.getLastName(), getSuffixAccessibility(userMinimumProfile.getSuffix(), context), context);
    }

    @JvmStatic
    @NotNull
    public static final String getUserFullNameForAccessibility(@NotNull Context context, @NotNull MembershipsAndPassesItem item) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        String string = context.getString(R.string.fullname_with_me_label, new com.disney.wdpro.support.accessibility.d(context).f(getTitleAccessibility(item.getTitle(), context)).f(item.getFirstName()).f(item.getMiddleName()).f(item.getLastName()).f(getSuffixAccessibility(item.getSuffix(), context)));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @JvmStatic
    @NotNull
    public static final String getUserFullNameWithMeTag(@NotNull Profile profile, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(profile, ProfileBaseFragment.PROFILE_ARG);
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.fullname_with_me_label, getUserFullName(profile, context));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @JvmStatic
    public static final void initializeHomePhone(@NotNull Profile profile) {
        Intrinsics.checkNotNullParameter(profile, ProfileBaseFragment.PROFILE_ARG);
        List mutableList = CollectionsKt.toMutableList(profile.getPhones());
        if (profile.getHomePhone() == null) {
            mutableList.add(new Phone((String) null, "", "NIGHT", Boolean.FALSE));
        }
        profile.setPhones(mutableList);
    }

    @JvmStatic
    @NotNull
    public static final Address mergeAddresses(@NotNull Address formAddress, @NotNull Address validatedAddress) {
        Intrinsics.checkNotNullParameter(formAddress, "formAddress");
        Intrinsics.checkNotNullParameter(validatedAddress, "validatedAddress");
        return new Address.AddressBuilder().setAddressId(formAddress.getId()).setType(formAddress.getType()).setLine1(validatedAddress.getLine1()).setLine2(validatedAddress.getLine2()).setLine3(formAddress.getLine3()).setPostalCode(formAddress.getPostalCode()).setCity(formAddress.getCity()).setStateOrProvince(formAddress.getStateOrProvince()).setCountry(formAddress.getCountry()).build();
    }

    @JvmStatic
    @Nullable
    public static final Date parseDateFromString(@Nullable String dateString, @NotNull DateFormat format) {
        Intrinsics.checkNotNullParameter(format, "format");
        try {
            return format.parse(dateString);
        } catch (ParseException unused) {
            return null;
        }
    }

    @JvmStatic
    public static final void removeUnderlines(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        SpannableString spannableString = new SpannableString(textView.getText());
        Object[] spans = spannableString.getSpans(0, spannableString.length(), URLSpan.class);
        Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
        for (URLSpan uRLSpan : (URLSpan[]) spans) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            String url = uRLSpan.getURL();
            Intrinsics.checkNotNullExpressionValue(url, "getURL(...)");
            spannableString.setSpan(new URLSpanNoUnderline(url), spanStart, spanEnd, 0);
        }
        textView.setText(spannableString);
    }

    @JvmStatic
    public static final void setContentDescriptionToClickableSpan(@NotNull TextView view, @Nullable CharSequence contentDescription) {
        Intrinsics.checkNotNullParameter(view, "view");
        String html = Html.toHtml(new SpannedString(contentDescription));
        ProfileUtils profileUtils = INSTANCE;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Intrinsics.checkNotNull(html);
        view.setContentDescription(e0.j(profileUtils.getHyperlinkAnnouncementAccessibility(context, html)));
        view.setMovementMethod(LinkMovementMethod.getInstance());
    }

    @JvmStatic
    public static final int getResourceIdentifier(@Nullable String resourceId, @Nullable String resourceType, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getIdentifier(resourceId, resourceType, context.getPackageName());
    }

    @JvmStatic
    @NotNull
    public static final String getUserFullNameWithMeTag(@NotNull UserMinimumProfile minimumProfile, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(minimumProfile, "minimumProfile");
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.fullname_with_me_label, getUserFullName(minimumProfile, context));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @JvmStatic
    public static final void setContentDescriptionToClickableSpan(@NotNull DisneyCheckBox view, @Nullable CharSequence contentDescription) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setContentDescription(e0.j(Html.toHtml(new SpannedString(contentDescription))));
    }

    @JvmStatic
    @NotNull
    public static final String getUserFullNameAccessibility(@NotNull Profile profile, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(profile, ProfileBaseFragment.PROFILE_ARG);
        Intrinsics.checkNotNullParameter(context, "context");
        PersonName name = profile.getName();
        Intrinsics.checkNotNull(name);
        return getUserFullName(getTitleAccessibility((String) name.getTitle().h(), context), (String) name.getFirstName().h(), (String) name.getMiddleName().h(), (String) name.getLastName().h(), getSuffixAccessibility((String) name.getSuffix().h(), context), context);
    }

    @JvmStatic
    @NotNull
    public static final String getUserFullName(@NotNull Profile profile, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(profile, ProfileBaseFragment.PROFILE_ARG);
        Intrinsics.checkNotNullParameter(context, "context");
        PersonName name = profile.getName();
        Intrinsics.checkNotNull(name);
        return getUserFullName((String) name.getTitle().h(), (String) name.getFirstName().h(), (String) name.getMiddleName().h(), (String) name.getLastName().h(), (String) name.getSuffix().h(), context);
    }

    @JvmStatic
    @NotNull
    public static final String getUserFullName(@NotNull UserMinimumProfile minimumProfile, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(minimumProfile, "minimumProfile");
        Intrinsics.checkNotNullParameter(context, "context");
        return getUserFullName(minimumProfile.getTitle(), minimumProfile.getFirstName(), minimumProfile.getMiddleName(), minimumProfile.getLastName(), minimumProfile.getSuffix(), context);
    }
}
