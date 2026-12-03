package com.braze.ui;

import Ka.a;
import Ka.l;
import Ua.s;
import android.content.Context;
import android.webkit.JavascriptInterface;
import com.braze.Braze;
import com.braze.BrazeUser;
import com.braze.enums.Gender;
import com.braze.enums.Month;
import com.braze.enums.NotificationSubscriptionType;
import com.braze.events.IValueCallback;
import com.braze.support.BrazeLogger;
import com.braze.ui.UserJavascriptInterfaceBase;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import org.json.JSONArray;
import org.json.JSONObject;
import za.G;

/* JADX INFO: compiled from: UserJavascriptInterfaceBase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 K2\u00020\u0001:\u0001KB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\f\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\nJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\nJ'\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0017\u0010\nJ\u0019\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0019\u0010\nJ\u0019\u0010\u001b\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u001b\u0010\nJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001d\u0010\nJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001e\u0010\nJ\u0019\u0010 \u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b \u0010\nJ\u0019\u0010\"\u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\"\u0010\nJ'\u0010'\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b'\u0010(J!\u0010*\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u0006H\u0007¢\u0006\u0004\b-\u0010+J\u001f\u0010.\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u0006H\u0007¢\u0006\u0004\b.\u0010+J\u001f\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u0006H\u0007¢\u0006\u0004\b0\u0010+J'\u00103\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u0006H\u0007¢\u0006\u0004\b3\u0010\u0015J\u001f\u00106\u001a\u00020\b2\u0006\u00104\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u0006H\u0007¢\u0006\u0004\b6\u0010+J\u0017\u00108\u001a\u00020\b2\u0006\u00107\u001a\u00020\u0006H\u0007¢\u0006\u0004\b8\u0010\nJ\u0017\u00109\u001a\u00020\b2\u0006\u00107\u001a\u00020\u0006H\u0007¢\u0006\u0004\b9\u0010\nJ\u0019\u0010;\u001a\u0004\u0018\u00010:2\u0006\u0010\u0012\u001a\u00020\u0006H\u0007¢\u0006\u0004\b;\u0010<J\u001b\u0010>\u001a\u0004\u0018\u00010=2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b>\u0010?J/\u0010B\u001a\u00020\b2\u0006\u0010A\u001a\u00020@2\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\bB\u0010CJ#\u0010E\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010D2\b\u0010)\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bE\u0010FJ\u0019\u0010H\u001a\u0004\u0018\u00010G2\u0006\u0010\u000f\u001a\u00020\u0006H\u0007¢\u0006\u0004\bH\u0010IR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010J¨\u0006L"}, d2 = {"Lcom/braze/ui/UserJavascriptInterfaceBase;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "firstName", "Lza/G;", "setFirstName", "(Ljava/lang/String;)V", "lastName", "setLastName", "email", "setEmail", "genderString", "setGender", "year", "month", "day", "setDateOfBirth", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "country", "setCountry", "language", "setLanguage", "homeCity", "setHomeCity", "subscriptionType", "setEmailNotificationSubscriptionType", "setPushNotificationSubscriptionType", "phoneNumber", "setPhoneNumber", "lineId", "setLineId", "key", "jsonStringValue", "", "merge", "setCustomUserAttributeJSON", "(Ljava/lang/String;Ljava/lang/String;Z)V", "jsonArrayString", "setCustomUserAttributeArray", "(Ljava/lang/String;Ljava/lang/String;)V", "value", "addToCustomAttributeArray", "removeFromCustomAttributeArray", "attribute", "incrementCustomUserAttribute", "latitude", "longitude", "setCustomLocationAttribute", "alias", "label", "addAlias", "subscriptionGroupId", "addToSubscriptionGroup", "removeFromSubscriptionGroup", "Lcom/braze/enums/Month;", "monthFromInt", "(Ljava/lang/String;)Lcom/braze/enums/Month;", "Lcom/braze/enums/NotificationSubscriptionType;", "subscriptionTypeFromJavascriptString", "(Ljava/lang/String;)Lcom/braze/enums/NotificationSubscriptionType;", "Lcom/braze/BrazeUser;", "user", "setCustomAttribute", "(Lcom/braze/BrazeUser;Ljava/lang/String;Ljava/lang/String;Z)V", "", "parseStringArrayFromJsonString", "(Ljava/lang/String;)[Ljava/lang/String;", "Lcom/braze/enums/Gender;", "parseGender", "(Ljava/lang/String;)Lcom/braze/enums/Gender;", "Landroid/content/Context;", "Companion", "android-sdk-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class UserJavascriptInterfaceBase {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Context context;

    /* JADX INFO: compiled from: UserJavascriptInterfaceBase.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u0007*\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/braze/ui/UserJavascriptInterfaceBase$Companion;", "", "<init>", "()V", "Lcom/braze/Braze;", "Lkotlin/Function1;", "Lcom/braze/BrazeUser;", "Lza/G;", "block", "runOnUser", "(Lcom/braze/Braze;LKa/l;)V", "", "JS_BRIDGE_ATTRIBUTE_VALUE", "Ljava/lang/String;", "android-sdk-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void runOnUser(Braze braze, final l<? super BrazeUser, G> lVar) throws NoWhenBranchMatchedException {
            braze.getCurrentUser(new IValueCallback() { // from class: i3.b0
                @Override // com.braze.events.IValueCallback
                public final void onSuccess(Object obj) {
                    UserJavascriptInterfaceBase.Companion.runOnUser$lambda$0(lVar, (BrazeUser) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void runOnUser$lambda$0(l lVar, BrazeUser brazeUser) {
            t.f(brazeUser, "it");
            lVar.invoke(brazeUser);
        }

        private Companion() {
        }
    }

    public UserJavascriptInterfaceBase(Context context) {
        t.f(context, "context");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G addAlias$lambda$28(String str, String str2, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        t.f(brazeUser, "it");
        brazeUser.addAlias(str, str2);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G addToCustomAttributeArray$lambda$21(String str, String str2, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        t.f(brazeUser, "it");
        brazeUser.addToCustomAttributeArray(str, str2);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G addToSubscriptionGroup$lambda$29(String str, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        t.f(brazeUser, "it");
        brazeUser.addToSubscriptionGroup(str);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String incrementCustomUserAttribute$lambda$23(String str) {
        return "Failed to parse incrementCustomUserAttribute increment value '" + str + "'";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G incrementCustomUserAttribute$lambda$24(String str, Integer num, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        t.f(brazeUser, "it");
        brazeUser.incrementCustomUserAttribute(str, num.intValue());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String parseStringArrayFromJsonString$lambda$34() {
        return "Failed to parse custom attribute array";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G removeFromCustomAttributeArray$lambda$22(String str, String str2, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        t.f(brazeUser, "it");
        brazeUser.removeFromCustomAttributeArray(str, str2);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G removeFromSubscriptionGroup$lambda$30(String str, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        t.f(brazeUser, "it");
        brazeUser.removeFromSubscriptionGroup(str);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G setCountry$lambda$9(String str, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        t.f(brazeUser, "it");
        brazeUser.setCountry(str);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomAttribute$lambda$31(String str, String str2) {
        return "Failed to parse custom attribute type for key: " + str + " and json string value: " + str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomAttribute$lambda$32(String str, String str2) {
        return "Failed to parse custom attribute type for key: " + str + " and json string value: " + str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomLocationAttribute$lambda$25(String str) {
        return "Failed to parse setCustomLocationAttribute latitude value '" + str + "'";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomLocationAttribute$lambda$26(String str) {
        return "Failed to parse setCustomLocationAttribute longitude value '" + str + "'";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G setCustomLocationAttribute$lambda$27(String str, Double d5, Double d6, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        t.f(brazeUser, "it");
        brazeUser.setLocationCustomAttribute(str, d5.doubleValue(), d6.doubleValue());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomUserAttributeArray$lambda$19(String str) {
        return "Failed to set custom attribute array for key " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G setCustomUserAttributeArray$lambda$20(String str, String[] strArr, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        t.f(brazeUser, "it");
        brazeUser.setCustomAttributeArray(str, strArr);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G setCustomUserAttributeJSON$lambda$18(UserJavascriptInterfaceBase userJavascriptInterfaceBase, String str, String str2, boolean z4, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        t.f(brazeUser, "it");
        userJavascriptInterfaceBase.setCustomAttribute(brazeUser, str, str2, z4);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setDateOfBirth$lambda$5(String str) {
        return "Failed to parse setDateOfBirth year value '" + str + "'";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setDateOfBirth$lambda$6(String str) {
        return "Failed to parse setDateOfBirth month for value " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setDateOfBirth$lambda$7(String str) {
        return "Failed to parse setDateOfBirth day value '" + str + "'";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G setDateOfBirth$lambda$8(Integer num, Month month, Integer num2, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        t.f(brazeUser, "it");
        brazeUser.setDateOfBirth(num.intValue(), month, num2.intValue());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G setEmail$lambda$2(String str, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        t.f(brazeUser, "it");
        brazeUser.setEmail(str);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setEmailNotificationSubscriptionType$lambda$12(String str) {
        return "Failed to parse email subscription type in Braze HTML in-app message javascript interface with subscription " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G setEmailNotificationSubscriptionType$lambda$13(NotificationSubscriptionType notificationSubscriptionType, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        t.f(brazeUser, "it");
        brazeUser.setEmailNotificationSubscriptionType(notificationSubscriptionType);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G setFirstName$lambda$0(String str, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        t.f(brazeUser, "it");
        brazeUser.setFirstName(str);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setGender$lambda$3(String str) {
        return "Failed to parse gender in Braze HTML in-app message javascript interface with gender: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G setGender$lambda$4(Gender gender, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        t.f(brazeUser, "it");
        brazeUser.setGender(gender);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G setHomeCity$lambda$11(String str, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        t.f(brazeUser, "it");
        brazeUser.setHomeCity(str);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G setLanguage$lambda$10(String str, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        t.f(brazeUser, "it");
        brazeUser.setLanguage(str);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G setLastName$lambda$1(String str, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        t.f(brazeUser, "it");
        brazeUser.setLastName(str);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G setLineId$lambda$17(String str, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        t.f(brazeUser, "it");
        brazeUser.setLineId(str);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G setPhoneNumber$lambda$16(String str, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        t.f(brazeUser, "it");
        brazeUser.setPhoneNumber(str);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setPushNotificationSubscriptionType$lambda$14(String str) {
        return "Failed to parse push subscription type in Braze HTML in-app message javascript interface with subscription: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G setPushNotificationSubscriptionType$lambda$15(NotificationSubscriptionType notificationSubscriptionType, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        t.f(brazeUser, "it");
        brazeUser.setPushNotificationSubscriptionType(notificationSubscriptionType);
        return G.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void addAlias(final String alias, final String label) throws NoWhenBranchMatchedException {
        t.f(alias, "alias");
        t.f(label, "label");
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new l() { // from class: i3.W
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.addAlias$lambda$28(alias, label, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void addToCustomAttributeArray(final String key, final String value) throws NoWhenBranchMatchedException {
        t.f(key, "key");
        t.f(value, "value");
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new l() { // from class: i3.z
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.addToCustomAttributeArray$lambda$21(key, value, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void addToSubscriptionGroup(final String subscriptionGroupId) throws NoWhenBranchMatchedException {
        t.f(subscriptionGroupId, "subscriptionGroupId");
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new l() { // from class: i3.I
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.addToSubscriptionGroup$lambda$29(subscriptionGroupId, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void incrementCustomUserAttribute(final String attribute, final String value) throws NoWhenBranchMatchedException {
        t.f(attribute, "attribute");
        t.f(value, "value");
        final Integer numP = s.p(value);
        if (numP == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new a() { // from class: i3.A
                public final Object invoke() {
                    return UserJavascriptInterfaceBase.incrementCustomUserAttribute$lambda$23(value);
                }
            }, 6, (Object) null);
        } else {
            INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new l() { // from class: i3.B
                public final Object invoke(Object obj) {
                    return UserJavascriptInterfaceBase.incrementCustomUserAttribute$lambda$24(attribute, numP, (BrazeUser) obj);
                }
            });
        }
    }

    public final Month monthFromInt(String month) {
        int iIntValue;
        t.f(month, "month");
        Integer numP = s.p(month);
        if (numP == null || (iIntValue = numP.intValue()) < 1 || iIntValue > 12) {
            return null;
        }
        return Month.INSTANCE.getMonth(iIntValue - 1);
    }

    public final Gender parseGender(String genderString) {
        t.f(genderString, "genderString");
        Locale locale = Locale.US;
        t.e(locale, "US");
        String lowerCase = genderString.toLowerCase(locale);
        t.e(lowerCase, "toLowerCase(...)");
        Gender gender = Gender.MALE;
        if (t.a(lowerCase, gender.getKey())) {
            return gender;
        }
        Gender gender2 = Gender.FEMALE;
        if (t.a(lowerCase, gender2.getKey())) {
            return gender2;
        }
        Gender gender3 = Gender.OTHER;
        if (t.a(lowerCase, gender3.getKey())) {
            return gender3;
        }
        Gender gender4 = Gender.UNKNOWN;
        if (t.a(lowerCase, gender4.getKey())) {
            return gender4;
        }
        Gender gender5 = Gender.NOT_APPLICABLE;
        if (t.a(lowerCase, gender5.getKey())) {
            return gender5;
        }
        Gender gender6 = Gender.PREFER_NOT_TO_SAY;
        if (t.a(lowerCase, gender6.getKey())) {
            return gender6;
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String[] parseStringArrayFromJsonString(String jsonArrayString) throws NoWhenBranchMatchedException {
        try {
            JSONArray jSONArray = new JSONArray(jsonArrayString);
            int length = jSONArray.length();
            ArrayList arrayList = new ArrayList(length);
            for (int i5 = 0; i5 < length; i5++) {
                arrayList.add(jSONArray.getString(i5));
            }
            return (String[]) arrayList.toArray(new String[0]);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new a() { // from class: i3.Q
                public final Object invoke() {
                    return UserJavascriptInterfaceBase.parseStringArrayFromJsonString$lambda$34();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void removeFromCustomAttributeArray(final String key, final String value) throws NoWhenBranchMatchedException {
        t.f(key, "key");
        t.f(value, "value");
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new l() { // from class: i3.v
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.removeFromCustomAttributeArray$lambda$22(key, value, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void removeFromSubscriptionGroup(final String subscriptionGroupId) throws NoWhenBranchMatchedException {
        t.f(subscriptionGroupId, "subscriptionGroupId");
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new l() { // from class: i3.K
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.removeFromSubscriptionGroup$lambda$30(subscriptionGroupId, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setCountry(final String country) throws NoWhenBranchMatchedException {
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new l() { // from class: i3.L
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.setCountry$lambda$9(country, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setCustomAttribute(BrazeUser user, final String key, final String jsonStringValue, boolean merge) throws NoWhenBranchMatchedException {
        t.f(user, "user");
        t.f(key, "key");
        t.f(jsonStringValue, "jsonStringValue");
        try {
            Object obj = new JSONObject(jsonStringValue).get("value");
            if (obj instanceof String) {
                user.setCustomUserAttribute(key, (String) obj);
                return;
            }
            if (obj instanceof Boolean) {
                user.setCustomUserAttribute(key, ((Boolean) obj).booleanValue());
                return;
            }
            if (obj instanceof Integer) {
                user.setCustomUserAttribute(key, ((Number) obj).intValue());
                return;
            }
            if (obj instanceof Double) {
                user.setCustomUserAttribute(key, ((Number) obj).doubleValue());
            } else if (obj instanceof JSONObject) {
                user.setCustomUserAttribute(key, (JSONObject) obj, merge);
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new a() { // from class: i3.S
                    public final Object invoke() {
                        return UserJavascriptInterfaceBase.setCustomAttribute$lambda$31(key, jsonStringValue);
                    }
                }, 6, (Object) null);
            }
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new a() { // from class: i3.T
                public final Object invoke() {
                    return UserJavascriptInterfaceBase.setCustomAttribute$lambda$32(key, jsonStringValue);
                }
            }, 4, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setCustomLocationAttribute(final String attribute, final String latitude, final String longitude) throws NoWhenBranchMatchedException {
        t.f(attribute, "attribute");
        t.f(latitude, "latitude");
        t.f(longitude, "longitude");
        final Double dN = s.n(latitude);
        if (dN == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new a() { // from class: i3.w
                public final Object invoke() {
                    return UserJavascriptInterfaceBase.setCustomLocationAttribute$lambda$25(latitude);
                }
            }, 6, (Object) null);
            return;
        }
        final Double dN2 = s.n(longitude);
        if (dN2 == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new a() { // from class: i3.x
                public final Object invoke() {
                    return UserJavascriptInterfaceBase.setCustomLocationAttribute$lambda$26(longitude);
                }
            }, 6, (Object) null);
        } else {
            INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new l() { // from class: i3.y
                public final Object invoke(Object obj) {
                    return UserJavascriptInterfaceBase.setCustomLocationAttribute$lambda$27(attribute, dN, dN2, (BrazeUser) obj);
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setCustomUserAttributeArray(final String key, String jsonArrayString) throws NoWhenBranchMatchedException {
        t.f(key, "key");
        final String[] stringArrayFromJsonString = parseStringArrayFromJsonString(jsonArrayString);
        if (stringArrayFromJsonString == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new a() { // from class: i3.G
                public final Object invoke() {
                    return UserJavascriptInterfaceBase.setCustomUserAttributeArray$lambda$19(key);
                }
            }, 6, (Object) null);
        } else {
            INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new l() { // from class: i3.H
                public final Object invoke(Object obj) {
                    return UserJavascriptInterfaceBase.setCustomUserAttributeArray$lambda$20(key, stringArrayFromJsonString, (BrazeUser) obj);
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setCustomUserAttributeJSON(final String key, final String jsonStringValue, final boolean merge) throws NoWhenBranchMatchedException {
        t.f(key, "key");
        t.f(jsonStringValue, "jsonStringValue");
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new l() { // from class: i3.J
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.setCustomUserAttributeJSON$lambda$18(this.f17687a, key, jsonStringValue, merge, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setDateOfBirth(final String year, final String month, final String day) throws NoWhenBranchMatchedException {
        t.f(year, "year");
        t.f(month, "month");
        t.f(day, "day");
        final Integer numP = s.p(year);
        if (numP == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new a() { // from class: i3.Z
                public final Object invoke() {
                    return UserJavascriptInterfaceBase.setDateOfBirth$lambda$5(year);
                }
            }, 6, (Object) null);
            return;
        }
        final Month monthMonthFromInt = monthFromInt(month);
        if (monthMonthFromInt == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new a() { // from class: i3.a0
                public final Object invoke() {
                    return UserJavascriptInterfaceBase.setDateOfBirth$lambda$6(month);
                }
            }, 6, (Object) null);
            return;
        }
        final Integer numP2 = s.p(day);
        if (numP2 == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new a() { // from class: i3.t
                public final Object invoke() {
                    return UserJavascriptInterfaceBase.setDateOfBirth$lambda$7(day);
                }
            }, 6, (Object) null);
        } else {
            INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new l() { // from class: i3.u
                public final Object invoke(Object obj) {
                    return UserJavascriptInterfaceBase.setDateOfBirth$lambda$8(numP, monthMonthFromInt, numP2, (BrazeUser) obj);
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setEmail(final String email) throws NoWhenBranchMatchedException {
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new l() { // from class: i3.V
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.setEmail$lambda$2(email, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setEmailNotificationSubscriptionType(final String subscriptionType) throws NoWhenBranchMatchedException {
        t.f(subscriptionType, "subscriptionType");
        final NotificationSubscriptionType notificationSubscriptionTypeSubscriptionTypeFromJavascriptString = subscriptionTypeFromJavascriptString(subscriptionType);
        if (notificationSubscriptionTypeSubscriptionTypeFromJavascriptString == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new a() { // from class: i3.s
                public final Object invoke() {
                    return UserJavascriptInterfaceBase.setEmailNotificationSubscriptionType$lambda$12(subscriptionType);
                }
            }, 6, (Object) null);
        } else {
            INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new l() { // from class: i3.D
                public final Object invoke(Object obj) {
                    return UserJavascriptInterfaceBase.setEmailNotificationSubscriptionType$lambda$13(notificationSubscriptionTypeSubscriptionTypeFromJavascriptString, (BrazeUser) obj);
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setFirstName(final String firstName) throws NoWhenBranchMatchedException {
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new l() { // from class: i3.M
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.setFirstName$lambda$0(firstName, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setGender(final String genderString) throws NoWhenBranchMatchedException {
        t.f(genderString, "genderString");
        final Gender gender = parseGender(genderString);
        if (gender == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new a() { // from class: i3.C
                public final Object invoke() {
                    return UserJavascriptInterfaceBase.setGender$lambda$3(genderString);
                }
            }, 6, (Object) null);
        } else {
            INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new l() { // from class: i3.E
                public final Object invoke(Object obj) {
                    return UserJavascriptInterfaceBase.setGender$lambda$4(gender, (BrazeUser) obj);
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setHomeCity(final String homeCity) throws NoWhenBranchMatchedException {
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new l() { // from class: i3.N
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.setHomeCity$lambda$11(homeCity, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setLanguage(final String language) throws NoWhenBranchMatchedException {
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new l() { // from class: i3.F
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.setLanguage$lambda$10(language, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setLastName(final String lastName) throws NoWhenBranchMatchedException {
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new l() { // from class: i3.Y
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.setLastName$lambda$1(lastName, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setLineId(final String lineId) throws NoWhenBranchMatchedException {
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new l() { // from class: i3.X
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.setLineId$lambda$17(lineId, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setPhoneNumber(final String phoneNumber) throws NoWhenBranchMatchedException {
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new l() { // from class: i3.P
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.setPhoneNumber$lambda$16(phoneNumber, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setPushNotificationSubscriptionType(final String subscriptionType) throws NoWhenBranchMatchedException {
        t.f(subscriptionType, "subscriptionType");
        final NotificationSubscriptionType notificationSubscriptionTypeSubscriptionTypeFromJavascriptString = subscriptionTypeFromJavascriptString(subscriptionType);
        if (notificationSubscriptionTypeSubscriptionTypeFromJavascriptString == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new a() { // from class: i3.O
                public final Object invoke() {
                    return UserJavascriptInterfaceBase.setPushNotificationSubscriptionType$lambda$14(subscriptionType);
                }
            }, 6, (Object) null);
        } else {
            INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new l() { // from class: i3.U
                public final Object invoke(Object obj) {
                    return UserJavascriptInterfaceBase.setPushNotificationSubscriptionType$lambda$15(notificationSubscriptionTypeSubscriptionTypeFromJavascriptString, (BrazeUser) obj);
                }
            });
        }
    }

    public final NotificationSubscriptionType subscriptionTypeFromJavascriptString(String subscriptionType) {
        return NotificationSubscriptionType.INSTANCE.fromValue(subscriptionType);
    }
}
