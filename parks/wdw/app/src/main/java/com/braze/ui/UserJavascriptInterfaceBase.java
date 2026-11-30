package com.braze.ui;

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
import com.disney.wdpro.analytics.f;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 B2\u00020\u0001:\u0001BB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0012\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0007J\u0012\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0007J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\tH\u0007J \u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0007J\u0012\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\tH\u0007J\u0012\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0007J\u0012\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\tH\u0007J\u0010\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\tH\u0007J\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\tH\u0007J\u0012\u0010\u001d\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\tH\u0007J\u0012\u0010\u001f\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\tH\u0007J \u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020%H\u0007J\u001a\u0010&\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\tH\u0007J\u0018\u0010(\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\t2\u0006\u0010)\u001a\u00020\tH\u0007J\u0018\u0010*\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\t2\u0006\u0010)\u001a\u00020\tH\u0007J\u0018\u0010+\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\t2\u0006\u0010)\u001a\u00020\tH\u0007J \u0010-\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\t2\u0006\u0010.\u001a\u00020\t2\u0006\u0010/\u001a\u00020\tH\u0007J\u0018\u00100\u001a\u00020\u00072\u0006\u00101\u001a\u00020\t2\u0006\u00102\u001a\u00020\tH\u0007J\u0010\u00103\u001a\u00020\u00072\u0006\u00104\u001a\u00020\tH\u0007J\u0010\u00105\u001a\u00020\u00072\u0006\u00104\u001a\u00020\tH\u0007J\u0012\u00106\u001a\u0004\u0018\u0001072\u0006\u0010\u0012\u001a\u00020\tH\u0007J\u0014\u00108\u001a\u0004\u0018\u0001092\b\u0010\u001b\u001a\u0004\u0018\u00010\tH\u0007J(\u0010:\u001a\u00020\u00072\u0006\u0010;\u001a\u00020<2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020%H\u0007J!\u0010=\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010>2\b\u0010'\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0002\u0010?J\u0012\u0010@\u001a\u0004\u0018\u00010A2\u0006\u0010\u000f\u001a\u00020\tH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/braze/ui/UserJavascriptInterfaceBase;", ResidentOffersDataFactory.EMPTY_STRING, "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "setFirstName", ResidentOffersDataFactory.EMPTY_STRING, "firstName", ResidentOffersDataFactory.EMPTY_STRING, "setLastName", "lastName", "setEmail", "email", "setGender", "genderString", "setDateOfBirth", "year", "month", "day", "setCountry", "country", "setLanguage", "language", "setHomeCity", "homeCity", "setEmailNotificationSubscriptionType", "subscriptionType", "setPushNotificationSubscriptionType", "setPhoneNumber", "phoneNumber", "setLineId", "lineId", "setCustomUserAttributeJSON", "key", "jsonStringValue", "merge", ResidentOffersDataFactory.EMPTY_STRING, "setCustomUserAttributeArray", "jsonArrayString", "addToCustomAttributeArray", "value", "removeFromCustomAttributeArray", "incrementCustomUserAttribute", "attribute", "setCustomLocationAttribute", f.KEY_LATITUDE, f.KEY_LONGITUDE, "addAlias", "alias", "label", "addToSubscriptionGroup", "subscriptionGroupId", "removeFromSubscriptionGroup", "monthFromInt", "Lcom/braze/enums/Month;", "subscriptionTypeFromJavascriptString", "Lcom/braze/enums/NotificationSubscriptionType;", "setCustomAttribute", "user", "Lcom/braze/BrazeUser;", "parseStringArrayFromJsonString", ResidentOffersDataFactory.EMPTY_STRING, "(Ljava/lang/String;)[Ljava/lang/String;", "parseGender", "Lcom/braze/enums/Gender;", "Companion", "android-sdk-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUserJavascriptInterfaceBase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserJavascriptInterfaceBase.kt\ncom/braze/ui/UserJavascriptInterfaceBase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,349:1\n1#2:350\n37#3:351\n36#3,3:352\n*S KotlinDebug\n*F\n+ 1 UserJavascriptInterfaceBase.kt\ncom/braze/ui/UserJavascriptInterfaceBase\n*L\n300#1:351\n300#1:352,3\n*E\n"})
public class UserJavascriptInterfaceBase {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final Context context;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u0006\u001a\u00020\u0007*\u00020\b2!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00070\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/braze/ui/UserJavascriptInterfaceBase$Companion;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "JS_BRIDGE_ATTRIBUTE_VALUE", ResidentOffersDataFactory.EMPTY_STRING, "runOnUser", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/braze/Braze;", "block", "Lkotlin/Function1;", "Lcom/braze/BrazeUser;", "Lkotlin/ParameterName;", "name", "user", "android-sdk-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void runOnUser(Braze braze, final Function1<? super BrazeUser, Unit> function1) throws NoWhenBranchMatchedException {
            braze.getCurrentUser(new IValueCallback() { // from class: hg.x0
                @Override // com.braze.events.IValueCallback
                public final void onSuccess(Object obj) {
                    UserJavascriptInterfaceBase.Companion.runOnUser$lambda$0(function1, (BrazeUser) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void runOnUser$lambda$0(Function1 function1, BrazeUser brazeUser) {
            Intrinsics.checkNotNullParameter(brazeUser, "it");
            function1.invoke(brazeUser);
        }

        private Companion() {
        }
    }

    public UserJavascriptInterfaceBase(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit addAlias$lambda$28(String str, String str2, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(brazeUser, "it");
        brazeUser.addAlias(str, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit addToCustomAttributeArray$lambda$21(String str, String str2, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(brazeUser, "it");
        brazeUser.addToCustomAttributeArray(str, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit addToSubscriptionGroup$lambda$29(String str, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(brazeUser, "it");
        brazeUser.addToSubscriptionGroup(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String incrementCustomUserAttribute$lambda$23(String str) {
        return "Failed to parse incrementCustomUserAttribute increment value '" + str + "'";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit incrementCustomUserAttribute$lambda$24(String str, Integer num, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(brazeUser, "it");
        brazeUser.incrementCustomUserAttribute(str, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String parseStringArrayFromJsonString$lambda$34() {
        return "Failed to parse custom attribute array";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit removeFromCustomAttributeArray$lambda$22(String str, String str2, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(brazeUser, "it");
        brazeUser.removeFromCustomAttributeArray(str, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit removeFromSubscriptionGroup$lambda$30(String str, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(brazeUser, "it");
        brazeUser.removeFromSubscriptionGroup(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setCountry$lambda$9(String str, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(brazeUser, "it");
        brazeUser.setCountry(str);
        return Unit.INSTANCE;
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
    public static final Unit setCustomLocationAttribute$lambda$27(String str, Double d, Double d2, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(brazeUser, "it");
        brazeUser.setLocationCustomAttribute(str, d.doubleValue(), d2.doubleValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomUserAttributeArray$lambda$19(String str) {
        return "Failed to set custom attribute array for key " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setCustomUserAttributeArray$lambda$20(String str, String[] strArr, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(brazeUser, "it");
        brazeUser.setCustomAttributeArray(str, strArr);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setCustomUserAttributeJSON$lambda$18(UserJavascriptInterfaceBase userJavascriptInterfaceBase, String str, String str2, boolean z, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(brazeUser, "it");
        userJavascriptInterfaceBase.setCustomAttribute(brazeUser, str, str2, z);
        return Unit.INSTANCE;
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
    public static final Unit setDateOfBirth$lambda$8(Integer num, Month month, Integer num2, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(brazeUser, "it");
        brazeUser.setDateOfBirth(num.intValue(), month, num2.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setEmail$lambda$2(String str, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(brazeUser, "it");
        brazeUser.setEmail(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setEmailNotificationSubscriptionType$lambda$12(String str) {
        return "Failed to parse email subscription type in Braze HTML in-app message javascript interface with subscription " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setEmailNotificationSubscriptionType$lambda$13(NotificationSubscriptionType notificationSubscriptionType, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(brazeUser, "it");
        brazeUser.setEmailNotificationSubscriptionType(notificationSubscriptionType);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setFirstName$lambda$0(String str, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(brazeUser, "it");
        brazeUser.setFirstName(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setGender$lambda$3(String str) {
        return "Failed to parse gender in Braze HTML in-app message javascript interface with gender: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setGender$lambda$4(Gender gender, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(brazeUser, "it");
        brazeUser.setGender(gender);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setHomeCity$lambda$11(String str, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(brazeUser, "it");
        brazeUser.setHomeCity(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setLanguage$lambda$10(String str, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(brazeUser, "it");
        brazeUser.setLanguage(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setLastName$lambda$1(String str, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(brazeUser, "it");
        brazeUser.setLastName(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setLineId$lambda$17(String str, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(brazeUser, "it");
        brazeUser.setLineId(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setPhoneNumber$lambda$16(String str, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(brazeUser, "it");
        brazeUser.setPhoneNumber(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setPushNotificationSubscriptionType$lambda$14(String str) {
        return "Failed to parse push subscription type in Braze HTML in-app message javascript interface with subscription: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setPushNotificationSubscriptionType$lambda$15(NotificationSubscriptionType notificationSubscriptionType, BrazeUser brazeUser) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(brazeUser, "it");
        brazeUser.setPushNotificationSubscriptionType(notificationSubscriptionType);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void addAlias(@NotNull final String alias, @NotNull final String label) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(alias, "alias");
        Intrinsics.checkNotNullParameter(label, "label");
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new Function1() { // from class: hg.s0
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.addAlias$lambda$28(alias, label, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void addToCustomAttributeArray(@NotNull final String key, @NotNull final String value) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new Function1() { // from class: hg.w
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.addToCustomAttributeArray$lambda$21(key, value, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void addToSubscriptionGroup(@NotNull final String subscriptionGroupId) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(subscriptionGroupId, "subscriptionGroupId");
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new Function1() { // from class: hg.f0
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.addToSubscriptionGroup$lambda$29(subscriptionGroupId, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void incrementCustomUserAttribute(@NotNull final String attribute, @NotNull final String value) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        Intrinsics.checkNotNullParameter(value, "value");
        final Integer intOrNull = StringsKt.toIntOrNull(value);
        if (intOrNull == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: hg.x
                public final Object invoke() {
                    return UserJavascriptInterfaceBase.incrementCustomUserAttribute$lambda$23(value);
                }
            }, 6, (Object) null);
        } else {
            INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new Function1() { // from class: hg.y
                public final Object invoke(Object obj) {
                    return UserJavascriptInterfaceBase.incrementCustomUserAttribute$lambda$24(attribute, intOrNull, (BrazeUser) obj);
                }
            });
        }
    }

    @Nullable
    public final Month monthFromInt(@NotNull String month) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(month, "month");
        Integer intOrNull = StringsKt.toIntOrNull(month);
        if (intOrNull == null || (iIntValue = intOrNull.intValue()) < 1 || iIntValue > 12) {
            return null;
        }
        return Month.INSTANCE.getMonth(iIntValue - 1);
    }

    @Nullable
    public final Gender parseGender(@NotNull String genderString) {
        Intrinsics.checkNotNullParameter(genderString, "genderString");
        Locale locale = Locale.US;
        Intrinsics.checkNotNullExpressionValue(locale, "US");
        String lowerCase = genderString.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Gender gender = Gender.MALE;
        if (Intrinsics.areEqual(lowerCase, gender.getKey())) {
            return gender;
        }
        Gender gender2 = Gender.FEMALE;
        if (Intrinsics.areEqual(lowerCase, gender2.getKey())) {
            return gender2;
        }
        Gender gender3 = Gender.OTHER;
        if (Intrinsics.areEqual(lowerCase, gender3.getKey())) {
            return gender3;
        }
        Gender gender4 = Gender.UNKNOWN;
        if (Intrinsics.areEqual(lowerCase, gender4.getKey())) {
            return gender4;
        }
        Gender gender5 = Gender.NOT_APPLICABLE;
        if (Intrinsics.areEqual(lowerCase, gender5.getKey())) {
            return gender5;
        }
        Gender gender6 = Gender.PREFER_NOT_TO_SAY;
        if (Intrinsics.areEqual(lowerCase, gender6.getKey())) {
            return gender6;
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public final String[] parseStringArrayFromJsonString(@Nullable String jsonArrayString) throws NoWhenBranchMatchedException {
        try {
            JSONArray jSONArray = new JSONArray(jsonArrayString);
            int length = jSONArray.length();
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArray.getString(i));
            }
            return (String[]) arrayList.toArray(new String[0]);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: hg.n0
                public final Object invoke() {
                    return UserJavascriptInterfaceBase.parseStringArrayFromJsonString$lambda$34();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void removeFromCustomAttributeArray(@NotNull final String key, @NotNull final String value) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new Function1() { // from class: hg.s
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.removeFromCustomAttributeArray$lambda$22(key, value, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void removeFromSubscriptionGroup(@NotNull final String subscriptionGroupId) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(subscriptionGroupId, "subscriptionGroupId");
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new Function1() { // from class: hg.h0
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.removeFromSubscriptionGroup$lambda$30(subscriptionGroupId, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setCountry(@Nullable final String country) throws NoWhenBranchMatchedException {
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new Function1() { // from class: hg.i0
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.setCountry$lambda$9(country, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setCustomAttribute(@NotNull BrazeUser user, @NotNull final String key, @NotNull final String jsonStringValue, boolean merge) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(jsonStringValue, "jsonStringValue");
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
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: hg.o0
                    public final Object invoke() {
                        return UserJavascriptInterfaceBase.setCustomAttribute$lambda$31(key, jsonStringValue);
                    }
                }, 6, (Object) null);
            }
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: hg.p0
                public final Object invoke() {
                    return UserJavascriptInterfaceBase.setCustomAttribute$lambda$32(key, jsonStringValue);
                }
            }, 4, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setCustomLocationAttribute(@NotNull final String attribute, @NotNull final String latitude, @NotNull final String longitude) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        Intrinsics.checkNotNullParameter(latitude, f.KEY_LATITUDE);
        Intrinsics.checkNotNullParameter(longitude, f.KEY_LONGITUDE);
        final Double doubleOrNull = StringsKt.toDoubleOrNull(latitude);
        if (doubleOrNull == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: hg.t
                public final Object invoke() {
                    return UserJavascriptInterfaceBase.setCustomLocationAttribute$lambda$25(latitude);
                }
            }, 6, (Object) null);
            return;
        }
        final Double doubleOrNull2 = StringsKt.toDoubleOrNull(longitude);
        if (doubleOrNull2 == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: hg.u
                public final Object invoke() {
                    return UserJavascriptInterfaceBase.setCustomLocationAttribute$lambda$26(longitude);
                }
            }, 6, (Object) null);
        } else {
            INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new Function1() { // from class: hg.v
                public final Object invoke(Object obj) {
                    return UserJavascriptInterfaceBase.setCustomLocationAttribute$lambda$27(attribute, doubleOrNull, doubleOrNull2, (BrazeUser) obj);
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setCustomUserAttributeArray(@NotNull final String key, @Nullable String jsonArrayString) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(key, "key");
        final String[] stringArrayFromJsonString = parseStringArrayFromJsonString(jsonArrayString);
        if (stringArrayFromJsonString == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: hg.d0
                public final Object invoke() {
                    return UserJavascriptInterfaceBase.setCustomUserAttributeArray$lambda$19(key);
                }
            }, 6, (Object) null);
        } else {
            INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new Function1() { // from class: hg.e0
                public final Object invoke(Object obj) {
                    return UserJavascriptInterfaceBase.setCustomUserAttributeArray$lambda$20(key, stringArrayFromJsonString, (BrazeUser) obj);
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setCustomUserAttributeJSON(@NotNull final String key, @NotNull final String jsonStringValue, final boolean merge) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(jsonStringValue, "jsonStringValue");
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new Function1() { // from class: hg.g0
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.setCustomUserAttributeJSON$lambda$18(this.a, key, jsonStringValue, merge, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setDateOfBirth(@NotNull final String year, @NotNull final String month, @NotNull final String day) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(year, "year");
        Intrinsics.checkNotNullParameter(month, "month");
        Intrinsics.checkNotNullParameter(day, "day");
        final Integer intOrNull = StringsKt.toIntOrNull(year);
        if (intOrNull == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: hg.v0
                public final Object invoke() {
                    return UserJavascriptInterfaceBase.setDateOfBirth$lambda$5(year);
                }
            }, 6, (Object) null);
            return;
        }
        final Month monthMonthFromInt = monthFromInt(month);
        if (monthMonthFromInt == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: hg.w0
                public final Object invoke() {
                    return UserJavascriptInterfaceBase.setDateOfBirth$lambda$6(month);
                }
            }, 6, (Object) null);
            return;
        }
        final Integer intOrNull2 = StringsKt.toIntOrNull(day);
        if (intOrNull2 == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: hg.q
                public final Object invoke() {
                    return UserJavascriptInterfaceBase.setDateOfBirth$lambda$7(day);
                }
            }, 6, (Object) null);
        } else {
            INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new Function1() { // from class: hg.r
                public final Object invoke(Object obj) {
                    return UserJavascriptInterfaceBase.setDateOfBirth$lambda$8(intOrNull, monthMonthFromInt, intOrNull2, (BrazeUser) obj);
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setEmail(@Nullable final String email) throws NoWhenBranchMatchedException {
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new Function1() { // from class: hg.r0
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.setEmail$lambda$2(email, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setEmailNotificationSubscriptionType(@NotNull final String subscriptionType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(subscriptionType, "subscriptionType");
        final NotificationSubscriptionType notificationSubscriptionTypeSubscriptionTypeFromJavascriptString = subscriptionTypeFromJavascriptString(subscriptionType);
        if (notificationSubscriptionTypeSubscriptionTypeFromJavascriptString == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: hg.p
                public final Object invoke() {
                    return UserJavascriptInterfaceBase.setEmailNotificationSubscriptionType$lambda$12(subscriptionType);
                }
            }, 6, (Object) null);
        } else {
            INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new Function1() { // from class: hg.a0
                public final Object invoke(Object obj) {
                    return UserJavascriptInterfaceBase.setEmailNotificationSubscriptionType$lambda$13(notificationSubscriptionTypeSubscriptionTypeFromJavascriptString, (BrazeUser) obj);
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setFirstName(@Nullable final String firstName) throws NoWhenBranchMatchedException {
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new Function1() { // from class: hg.j0
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.setFirstName$lambda$0(firstName, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setGender(@NotNull final String genderString) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(genderString, "genderString");
        final Gender gender = parseGender(genderString);
        if (gender == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: hg.z
                public final Object invoke() {
                    return UserJavascriptInterfaceBase.setGender$lambda$3(genderString);
                }
            }, 6, (Object) null);
        } else {
            INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new Function1() { // from class: hg.b0
                public final Object invoke(Object obj) {
                    return UserJavascriptInterfaceBase.setGender$lambda$4(gender, (BrazeUser) obj);
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setHomeCity(@Nullable final String homeCity) throws NoWhenBranchMatchedException {
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new Function1() { // from class: hg.k0
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.setHomeCity$lambda$11(homeCity, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setLanguage(@Nullable final String language) throws NoWhenBranchMatchedException {
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new Function1() { // from class: hg.c0
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.setLanguage$lambda$10(language, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setLastName(@Nullable final String lastName) throws NoWhenBranchMatchedException {
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new Function1() { // from class: hg.u0
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.setLastName$lambda$1(lastName, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setLineId(@Nullable final String lineId) throws NoWhenBranchMatchedException {
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new Function1() { // from class: hg.t0
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.setLineId$lambda$17(lineId, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setPhoneNumber(@Nullable final String phoneNumber) throws NoWhenBranchMatchedException {
        INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new Function1() { // from class: hg.m0
            public final Object invoke(Object obj) {
                return UserJavascriptInterfaceBase.setPhoneNumber$lambda$16(phoneNumber, (BrazeUser) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JavascriptInterface
    public final void setPushNotificationSubscriptionType(@NotNull final String subscriptionType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(subscriptionType, "subscriptionType");
        final NotificationSubscriptionType notificationSubscriptionTypeSubscriptionTypeFromJavascriptString = subscriptionTypeFromJavascriptString(subscriptionType);
        if (notificationSubscriptionTypeSubscriptionTypeFromJavascriptString == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: hg.l0
                public final Object invoke() {
                    return UserJavascriptInterfaceBase.setPushNotificationSubscriptionType$lambda$14(subscriptionType);
                }
            }, 6, (Object) null);
        } else {
            INSTANCE.runOnUser(Braze.INSTANCE.getInstance(this.context), new Function1() { // from class: hg.q0
                public final Object invoke(Object obj) {
                    return UserJavascriptInterfaceBase.setPushNotificationSubscriptionType$lambda$15(notificationSubscriptionTypeSubscriptionTypeFromJavascriptString, (BrazeUser) obj);
                }
            });
        }
    }

    @Nullable
    public final NotificationSubscriptionType subscriptionTypeFromJavascriptString(@Nullable String subscriptionType) {
        return NotificationSubscriptionType.INSTANCE.fromValue(subscriptionType);
    }
}
